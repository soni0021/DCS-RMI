// Remote contract shared by client and server.
import java.io.FileInputStream;
import java.io.ObjectInputStream;
import java.rmi.*;
import java.rmi.registry.*;
public interface RmiInterface extends Remote {
	// Upload raw file bytes to a destination path on server.
	public void uploadFileToServer(byte[] mybyte, String serverpath, int length) throws RemoteException;
	// Download file bytes from server path.
	public byte[] downloadFileFromServer(String servername) throws RemoteException;
	// List names of files/directories inside a server directory.
	public String[] listFiles(String serverpath) throws RemoteException;
	// Create a directory tree on server.
	public boolean createDirectory(String serverpath) throws RemoteException;
	// Remove file or directory tree from server.
	public boolean removeDirectoryOrFile(String serverpath) throws RemoteException;
}
