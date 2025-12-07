package main.java.server.rmi;

import java.rmi.registry.LocateRegistry;
import java.rmi.Naming;

public class ServerMain {
    public static void main(String[] args) {
        try {
            LocateRegistry.createRegistry(1099);
            server.rmi.ContestServiceImpl impl = new server.rmi.ContestServiceImpl();
            Naming.rebind("rmi://localhost/ContestService", impl);
            System.out.println("RMI server ready at rmi://localhost/ContestService");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
