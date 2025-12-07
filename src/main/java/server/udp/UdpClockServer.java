package server.udp;

import java.net.*;
import java.time.LocalTime;

public class UdpClockServer {
    private static final int PORT = 9876;
    public static void main(String[] args) {
        LocalTime startUTC = LocalTime.of(6,0); // example start
        try (DatagramSocket socket = new DatagramSocket(PORT)) {
            System.out.println("UDP Clock Server listening on " + PORT);
            byte[] buf = new byte[256];
            while (true) {
                DatagramPacket packet = new DatagramPacket(buf, buf.length);
                socket.receive(packet);
                String msg = new String(packet.getData(), 0, packet.getLength()).trim();
                // expect "name;offset"
                String[] parts = msg.split(";");
                String name = parts[0];
                int offset = Integer.parseInt(parts[1]);
                String localStart = TimeUtils.computeLocalStart(startUTC, offset);
                String resp = "START_AT;" + localStart;
                byte[] out = resp.getBytes();
                DatagramPacket outp = new DatagramPacket(out, out.length, packet.getAddress(), packet.getPort());
                socket.send(outp);
                System.out.println("Sent to " + name + " -> " + localStart);
            }
        } catch (Exception e) { e.printStackTrace(); }
    }
}
