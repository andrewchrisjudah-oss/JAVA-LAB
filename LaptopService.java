import java.rmi.Remote;
import java.rmi.RemoteException;

public interface LaptopService extends Remote {

    void checkLaptop(String brand, ClientCallback callback) throws RemoteException;
}
   