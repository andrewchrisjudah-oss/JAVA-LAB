import java.rmi.Remote;
import java.rmi.RemoteException;

public interface ClientCallback extends Remote {

    void sendResult(String message) throws RemoteException;
}