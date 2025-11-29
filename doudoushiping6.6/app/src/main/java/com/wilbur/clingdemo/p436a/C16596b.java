package com.wilbur.clingdemo.p436a;

import android.os.Build;
import android.util.Log;
import com.wilbur.clingdemo.Application;
import com.xiaomi.mipush.sdk.C16737c;
import java.math.BigInteger;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.security.MessageDigest;
import java.util.Enumeration;
import java.util.UUID;
import org.fourthline.cling.model.meta.Device;
import org.fourthline.cling.model.types.UDN;
import org.fourthline.cling.support.model.item.Item;

/* renamed from: com.wilbur.clingdemo.a.b */
/* loaded from: classes5.dex */
public class C16596b {

    /* renamed from: a */
    public static final String f52138a = "object.item.audioItem";

    /* renamed from: b */
    public static final String f52139b = "object.item.videoItem";

    /* renamed from: c */
    public static final String f52140c = "object.item.imageItem";

    /* renamed from: d */
    private static final String f52141d = "UpnpUtil";

    /* renamed from: a */
    public static boolean m22301a(Device device) {
        return m22298b(device) && !m22294d(device);
    }

    /* renamed from: b */
    public static boolean m22298b(Device device) {
        return "urn:schemas-upnp-org:device:MediaServer:1".equalsIgnoreCase(device.getType().getType());
    }

    /* renamed from: c */
    public static boolean m22296c(Device device) {
        return "urn:schemas-upnp-org:device:MediaRenderer:1".equalsIgnoreCase(device.getType().getType());
    }

    /* renamed from: a */
    public static boolean m22300a(Item item) {
        String id = item.getId();
        return id != null && id.contains(f52138a);
    }

    /* renamed from: b */
    public static boolean m22297b(Item item) {
        String id = item.getId();
        return id != null && id.contains(f52139b);
    }

    /* renamed from: c */
    public static boolean m22295c(Item item) {
        String id = item.getId();
        return id != null && id.contains(f52140c);
    }

    /* renamed from: d */
    public static boolean m22294d(Device device) {
        try {
            String url = device.getDetails().getBaseURL().toString();
            String substring = url.substring(7, url.length());
            m22302a(substring.substring(0, substring.indexOf(C16737c.f52579I)));
            return false;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    /* renamed from: a */
    public static boolean m22302a(String str) {
        String str2;
        if (str == null) {
            return false;
        }
        try {
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
            while (networkInterfaces.hasMoreElements()) {
                Enumeration<InetAddress> inetAddresses = networkInterfaces.nextElement().getInetAddresses();
                while (inetAddresses.hasMoreElements()) {
                    InetAddress nextElement = inetAddresses.nextElement();
                    if (!nextElement.isLoopbackAddress() && (str2 = nextElement.getHostAddress().toString()) != null && str.equals(str2)) {
                        return true;
                    }
                }
            }
            return false;
        } catch (SocketException e) {
            e.printStackTrace();
            return false;
        }
    }

    /* renamed from: b */
    public static UDN m22299b(String str) {
        StringBuilder sb = new StringBuilder();
        Log.d(f52141d, "host:" + Application.getHostName() + " ip:" + Application.getHostAddress());
        if (!(Application.getHostName() == null || Application.getHostAddress() == null)) {
            sb.append(Application.getHostName());
            sb.append(Application.getHostAddress());
        }
        sb.append(Build.MODEL);
        sb.append(Build.MANUFACTURER);
        try {
            return new UDN(new UUID(new BigInteger(-1, MessageDigest.getInstance("MD5").digest(sb.toString().getBytes())).longValue(), str.hashCode()));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    /* renamed from: a */
    public static String m22303a() throws SocketException {
        Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
        String str = "";
        loop0: while (true) {
            if (!networkInterfaces.hasMoreElements()) {
                break;
            }
            NetworkInterface nextElement = networkInterfaces.nextElement();
            if (nextElement.getName().toLowerCase().equals("eth0") || nextElement.getName().toLowerCase().equals(C16597c.f52142a)) {
                Enumeration<InetAddress> inetAddresses = nextElement.getInetAddresses();
                while (inetAddresses.hasMoreElements()) {
                    InetAddress nextElement2 = inetAddresses.nextElement();
                    if (!nextElement2.isLoopbackAddress()) {
                        str = nextElement2.getHostAddress().toString();
                        if (!str.contains("::")) {
                            Log.e(f52141d, str);
                            break loop0;
                        }
                    }
                }
                continue;
            }
        }
        return str;
    }
}
