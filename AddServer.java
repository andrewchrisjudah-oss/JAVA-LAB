import java.rmi.Naming;

import java.rmi.server.UnicastRemoteObject;

public class AddServer {

public static void main(String[] args) {

try {

AddImpl obj = new AddImpl();

// Exporting the object manually

Add stub = (Add) UnicastRemoteObject.exportObject(obj, 0);

Naming.rebind("AddService", stub);

System.out.println("Server is ready...");

} catch (Exception e) {

System.out.println(e);

}}

}