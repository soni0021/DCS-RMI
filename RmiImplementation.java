// Server-side implementation of all remote file operations exposed through RMI.
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;

public class RmiImplementation extends UnicastRemoteObject implements RmiInterface, Serializable{

	protected RmiImplementation(String s) throws RemoteException {
		File storageDir = new File (s);
		// Ensure the default storage root exists when server starts.
		storageDir.mkdir();
	}
	
	public void uploadFileToServer(byte[] mydata, String serverpath, int length) throws RemoteException {
			
    	try {
    		File serverpathfile = new File(serverpath);
    		FileOutputStream out=new FileOutputStream(serverpathfile);
    		byte [] data=mydata;
			
    		out.write(data);
			out.flush();
	    	out.close();
	 
		} catch (IOException e) {
			
			e.printStackTrace();
		}
    	
    	System.out.println("Done writing data...");
		
	}
	
	public byte[] downloadFileFromServer(String serverpath) throws RemoteException {
					
		byte [] mydata;	
		
			// Entire file is loaded into memory and sent as one byte array.
			File serverpathfile = new File(serverpath);			
			mydata=new byte[(int) serverpathfile.length()];
			FileInputStream in;
			try {
				in = new FileInputStream(serverpathfile);
				try {
					in.read(mydata, 0, mydata.length);
				} catch (IOException e) {
					
					e.printStackTrace();
				}						
				try {
					in.close();
				} catch (IOException e) {
				
					e.printStackTrace();
				}
				
			} catch (FileNotFoundException e) {
				
				e.printStackTrace();
			}		
			
			return mydata;
				 
	}

	
	public String[] listFiles(String serverpath) throws RemoteException {
		File serverpathdir = new File(serverpath);
		return serverpathdir.list();
		
	}

    public boolean createDirectory(String serverpath) throws RemoteException {
        File serverpathdir = new File(serverpath);
        return serverpathdir.mkdirs();  // creates parent directories too
    }


    public boolean removeDirectoryOrFile(String serverpath) throws RemoteException {
        File file = new File(serverpath);
        // Unified delete endpoint for both rm and rmdir client commands.
        return deleteRecursively(file);
    }


    private boolean deleteRecursively(File file) {
        if (file.isDirectory()) {
            File[] allContents = file.listFiles();
            if (allContents != null) {
            	// Depth-first cleanup of child files/directories.
                for (File f : allContents) {
                    deleteRecursively(f);
                }
            }
        }
        return file.delete();
    }

	
}
