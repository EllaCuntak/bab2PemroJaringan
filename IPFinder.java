import java.net.*;
public class IPFinder {
    public static void main(String[] args) {
        try {
            InetAddress address = InetAddress.getByName("www.polinema.ac.id");
            System.out.println("Nama Host : " + address.getHostName());
            System.out.println("Alamat IP : " + address.getHostAddress());
        } catch (UnknownHostException e) {
            System.out.println("Host tidak ditemukan: " + e.getMessage());
        }
    }
}