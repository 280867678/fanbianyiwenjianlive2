package b.c.a.e;

import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.NetworkInterface;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Enumeration;

/* loaded from: classes2.dex */
public class a {
    public static Boolean a(String str, int i) {
        try {
            try {
                Socket socket = new Socket();
                socket.bind(new InetSocketAddress(str, i));
                socket.close();
                return true;
            } catch (Exception e) {
                e.printStackTrace();
                return false;
            }
        } catch (Throwable unused) {
            return false;
        }
    }

    public static boolean a(int i) {
        boolean z;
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
            z = false;
            for (int i2 = 0; i2 < arrayList.size() && (z = a((String) arrayList.get(i2), i).booleanValue()); i2++) {
            }
        } catch (Exception unused) {
        }
        return z;
    }
}
