// Bootstraps the RMI server and binds the remote object in a local registry.

import java.io.Serializable;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class RMIServer implements Serializable{
	
	static int portnumber;
	static String start = "start";

	public static void main(String[] args) {
		
		try{
			if(start.equals(args[0]))
		    {
				// Port is passed as: java RMIServer start <port>
				portnumber = Integer.parseInt(args[1]);
				
			}
			// Create registry in-process so no separate rmiregistry command is required.
			Registry reg = LocateRegistry.createRegistry(portnumber);   //Creates and exports a Registry instance on the local host that accepts requests 
																		//on the specified port.

			// Server storage lives inside the current project directory.
			String storagePath = System.getProperty("user.dir") + "/ServerStorage";
			RmiImplementation imp = new RmiImplementation(storagePath);

			// The client looks up this exact key: "remoteObject".
			reg.bind("remoteObject", imp);
			System.out.println("Server is ready.");
			System.out.println(portnumber);
		}
		catch(Exception e){
			System.out.println("Server failed: " + e);
		}
	}
}
