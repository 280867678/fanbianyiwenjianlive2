package com.video.ipfs.utils;

import java.net.InetAddress;
import java.net.NetworkInterface;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.LinkedList;

public final class NetworkUtils {
    public static String getIPAddress(boolean z) {
        try {
            Enumeration networkInterfaces = NetworkInterface.getNetworkInterfaces();
            LinkedList linkedList = new LinkedList();
            while (networkInterfaces.hasMoreElements()) {
                NetworkInterface networkInterface = (NetworkInterface) networkInterfaces.nextElement();
                if (networkInterface.isUp()) {
                    if (!networkInterface.isLoopback()) {
                        Enumeration inetAddresses = networkInterface.getInetAddresses();
                        while (inetAddresses.hasMoreElements()) {
                            linkedList.addFirst(inetAddresses.nextElement());
                        }
                    }
                }
            }
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                InetAddress inetAddress = (InetAddress) it.next();
                if (!inetAddress.isLoopbackAddress()) {
                    String hostAddress = inetAddress.getHostAddress();
                    Object obj = hostAddress.indexOf(58) < 0 ? 1 : null;
                    if (z) {
                        if (obj != null) {
                            return hostAddress;
                        }
                    } else if (obj == null) {
                        z = hostAddress.indexOf(true);
                        if (z >= false) {
                            z = hostAddress.toUpperCase();
                        } else {
                            z = hostAddress.substring(0, z).toUpperCase();
                        }
                        return z;
                    }
                }
            }
        } catch (boolean z2) {
            z2.printStackTrace();
        }
        return "";
    }
}
