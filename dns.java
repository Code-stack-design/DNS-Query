import java.net.*;

public class DNSLookup {
    public static void main(String[] args) throws UnknownHostException {
        String host = "www.kame.net";

        InetAddress[] addresses = InetAddress.getAllByName(host);
        System.out.println("IP addresses for " + host + ":");
        for (InetAddress addr : addresses) {
            System.out.println(addr.getHostAddress());
        }
    }
}
