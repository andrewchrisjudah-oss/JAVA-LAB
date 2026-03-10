import java.rmi.server.UnicastRemoteObject;
import java.rmi.RemoteException;
import java.util.HashMap;

public class LaptopServiceImpl extends UnicastRemoteObject implements LaptopService {

    HashMap<String, String> laptopDB;

    protected LaptopServiceImpl() throws RemoteException {
        super();

        laptopDB = new HashMap<>();

        laptopDB.put("Dell", "Dell i7, 16GB RAM, 512GB SSD");
        laptopDB.put("HP", "HP i5, 8GB RAM, 1TB HDD");
        laptopDB.put("Lenovo", "Lenovo i7, 16GB RAM, 1TB SSD");
    }

    public void checkLaptop(String brand, ClientCallback callback) throws RemoteException {

        String result;

        if(laptopDB.containsKey(brand)) {
            result = "Specification Found: " + laptopDB.get(brand);
        } else {
            result = "Laptop brand not available.";
        }

        // Callback to client
        callback.sendResult(result);
    }
}