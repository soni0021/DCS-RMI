// Command-line RMI client: resolves remote object and executes file commands.

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.net.MalformedURLException;
import java.rmi.NotBoundException;
import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;


public class RMIClient implements Serializable {

	public static void main(String[] args) {
		
		String environment;
		String hostname;
		int portnumber;
		String clientpath;
		String serverpath;
		String upload = "upload";
		String download = "download";
		String dir= "dir";
		String mkdir= "mkdir";
		String rmdir= "rmdir";
		String rm= "rm";
		String shutdown= "shutdown";
		
		
		try{
						
			// SERVER_PORT format: <host>:<port> (example: 127.0.0.1:2000)
			environment = System.getenv("SERVER_PORT");
			System.out.println(environment);
			
			hostname = environment.split(":")[0];
			
			portnumber = Integer.parseInt(environment.split(":")[1]);
			System.out.println("seeking connection on:" + environment);
			
			// Lookup must match the server bind name.
			Registry myreg = LocateRegistry.getRegistry(hostname, portnumber);				
			RmiInterface inter = (RmiInterface)myreg.lookup("remoteObject");
			
			//to upload a file
			if(upload.equals(args[0]))
			{
				clientpath= args[1];
				serverpath = args[2];
				
				File clientpathfile = new File(clientpath);
				byte [] mydata = new byte[(int) clientpathfile.length()];
				FileInputStream in=new FileInputStream(clientpathfile);	
					System.out.println("uploading to server...");		
				 in.read(mydata, 0, mydata.length);
				 // File content is sent as raw bytes over RMI.
				 inter.uploadFileToServer(mydata, serverpath, (int) clientpathfile.length());
				 
				 in.close();
			}
			//to download a file
			if(download.equals(args[0]))
			{
				serverpath = args[1];
				clientpath= args[2];

				// Read remote bytes and write them to local client path.
				byte [] mydata = inter.downloadFileFromServer(serverpath);
				System.out.println("downloading...");
				File clientpathfile = new File(clientpath);
				FileOutputStream out=new FileOutputStream(clientpathfile);				
	    		out.write(mydata);
				out.flush();
		    	out.close();
			}
			
			//to list all the files in a directory
			if(dir.equals(args[0]))
			{
				serverpath = args[1];
				String[] filelist = inter.listFiles(serverpath);
				for (String i: filelist)
				{
					System.out.println(i);
				}
			}
			
			//to create a new directory
			if(mkdir.equals(args[0]))
			{
				serverpath = args[1];
				boolean bool = inter.createDirectory(serverpath);
				 System.out.println("directory created :" + bool);
			}
			
			//to remove/delete a directory
			if(rmdir.equals(args[0]) || rm.equals(args[0]))
			{
				serverpath = args[1];
				// Server handles both files and directories recursively.
				boolean bool = inter.removeDirectoryOrFile(serverpath);
				 System.out.println("directory deleted :" + bool);
			}
			//to shutdown the client
			if(shutdown.equals(args[0]))
			{
				System.exit(0);
				System.out.println("Client has shutdown. Close the console");
			}
			
		}
		catch(Exception e)
		{
			e.printStackTrace();
			System.out.println("error with connection or command. Check your hostname or command");
		}				
		}
		
	}

