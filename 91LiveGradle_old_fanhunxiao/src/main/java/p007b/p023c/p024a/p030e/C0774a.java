package p007b.p023c.p024a.p030e;

import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.NetworkInterface;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Enumeration;

/* renamed from: b.c.a.e.a */
public class C0774a {
    /* renamed from: a */
    public static Boolean m689a(String str, int i) {
        try {
            Socket socket = new Socket();
            socket.bind(new InetSocketAddress(str, i));
            socket.close();
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* renamed from: a */
    public static boolean m690a(int i) {
        new Socket();
        ArrayList arrayList = new ArrayList();
        try {
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
            while (networkInterfaces.hasMoreElements()) {
                Enumeration<InetAddress> inetAddresses = networkInterfaces.nextElement().getInetAddresses();
                while (inetAddresses.hasMoreElements()) {
                    arrayList.add(inetAddresses.nextElement().getHostAddress());
                }
            }
            int i2 = 0;
            boolean z = false;
            while (i2 < arrayList.size() && (z = m689a((String) arrayList.get(i2), i).booleanValue())) {
                i2++;
            }
            return z;
        } catch (Exception unused) {
        }
    }
}
