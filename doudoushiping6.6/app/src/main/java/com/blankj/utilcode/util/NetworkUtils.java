package com.blankj.utilcode.util;

import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0215am;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.text.format.Formatter;
import android.util.Log;
import com.blankj.utilcode.util.C3642au;
import com.blankj.utilcode.util.Utils;
import com.sensorsdata.analytics.android.sdk.AopConstants;
import com.umeng.socialize.net.dplus.C16398a;
import java.lang.reflect.Method;
import java.net.InetAddress;
import java.net.InterfaceAddress;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes2.dex */
public final class NetworkUtils {

    /* loaded from: classes2.dex */
    public enum NetworkType {
        NETWORK_ETHERNET,
        NETWORK_WIFI,
        NETWORK_4G,
        NETWORK_3G,
        NETWORK_2G,
        NETWORK_UNKNOWN
    }

    private NetworkUtils() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    /* renamed from: a */
    public static void m60046a() {
        Utils.m59791a().startActivity(new Intent("android.settings.WIRELESS_SETTINGS").setFlags(C16398a.f51297ad));
    }

    @AbstractC0215am(m72225a = "android.permission.ACCESS_NETWORK_STATE")
    /* renamed from: b */
    public static boolean m60040b() {
        NetworkInfo t = m60014t();
        return t != null && t.isConnected();
    }

    @AbstractC0215am(m72225a = "android.permission.INTERNET")
    /* renamed from: a */
    public static Utils.AbstractRunnableC3605e<Boolean> m60045a(@AbstractC0208af Utils.AbstractC3602b<Boolean> bVar) {
        if (bVar != null) {
            return Utils.m59788a((Utils.AbstractRunnableC3605e) new Utils.AbstractRunnableC3605e<Boolean>(bVar) { // from class: com.blankj.utilcode.util.NetworkUtils.1
                @AbstractC0215am(m72225a = "android.permission.INTERNET")
                /* renamed from: a */
                public Boolean mo59018b() {
                    return Boolean.valueOf(NetworkUtils.m60035c());
                }
            });
        }
        throw new NullPointerException("Argument 'callback' of type Utils.Callback<Boolean> (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    @AbstractC0215am(m72225a = "android.permission.INTERNET")
    /* renamed from: c */
    public static boolean m60035c() {
        return m60029e() || m60044a((String) null);
    }

    @AbstractC0215am(m72225a = "android.permission.INTERNET")
    /* renamed from: b */
    public static void m60039b(Utils.AbstractC3602b<Boolean> bVar) {
        m60043a("", bVar);
    }

    @AbstractC0215am(m72225a = "android.permission.INTERNET")
    /* renamed from: a */
    public static Utils.AbstractRunnableC3605e<Boolean> m60043a(final String str, @AbstractC0208af Utils.AbstractC3602b<Boolean> bVar) {
        if (bVar != null) {
            return Utils.m59788a((Utils.AbstractRunnableC3605e) new Utils.AbstractRunnableC3605e<Boolean>(bVar) { // from class: com.blankj.utilcode.util.NetworkUtils.2
                @AbstractC0215am(m72225a = "android.permission.INTERNET")
                /* renamed from: a */
                public Boolean mo59018b() {
                    return Boolean.valueOf(NetworkUtils.m60044a(str));
                }
            });
        }
        throw new NullPointerException("Argument 'callback' of type Utils.Callback<Boolean> (#1 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    @AbstractC0215am(m72225a = "android.permission.INTERNET")
    /* renamed from: d */
    public static boolean m60031d() {
        return m60044a("");
    }

    @AbstractC0215am(m72225a = "android.permission.INTERNET")
    /* renamed from: a */
    public static boolean m60044a(String str) {
        if (TextUtils.isEmpty(str)) {
            str = "223.5.5.5";
        }
        boolean z = true;
        C3642au.C3644a a = C3642au.m59031a(String.format("ping -c 1 %s", str), false);
        if (a.f10965a != 0) {
            z = false;
        }
        if (a.f10967c != null) {
            Log.d("NetworkUtils", "isAvailableByPing() called" + a.f10967c);
        }
        if (a.f10966b != null) {
            Log.d("NetworkUtils", "isAvailableByPing() called" + a.f10966b);
        }
        return z;
    }

    @AbstractC0215am(m72225a = "android.permission.INTERNET")
    /* renamed from: c */
    public static void m60034c(Utils.AbstractC3602b<Boolean> bVar) {
        m60037b("", bVar);
    }

    @AbstractC0215am(m72225a = "android.permission.INTERNET")
    /* renamed from: b */
    public static Utils.AbstractRunnableC3605e m60037b(final String str, @AbstractC0208af Utils.AbstractC3602b<Boolean> bVar) {
        if (bVar != null) {
            return Utils.m59788a((Utils.AbstractRunnableC3605e) new Utils.AbstractRunnableC3605e<Boolean>(bVar) { // from class: com.blankj.utilcode.util.NetworkUtils.3
                @AbstractC0215am(m72225a = "android.permission.INTERNET")
                /* renamed from: a */
                public Boolean mo59018b() {
                    return Boolean.valueOf(NetworkUtils.m60038b(str));
                }
            });
        }
        throw new NullPointerException("Argument 'callback' of type Utils.Callback<Boolean> (#1 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    @AbstractC0215am(m72225a = "android.permission.INTERNET")
    /* renamed from: e */
    public static boolean m60029e() {
        return m60038b("");
    }

    @AbstractC0215am(m72225a = "android.permission.INTERNET")
    /* renamed from: b */
    public static boolean m60038b(String str) {
        if (TextUtils.isEmpty(str)) {
            str = "www.baidu.com";
        }
        try {
            return InetAddress.getByName(str) != null;
        } catch (UnknownHostException e) {
            e.printStackTrace();
            return false;
        }
    }

    /* renamed from: f */
    public static boolean m60028f() {
        TelephonyManager telephonyManager;
        try {
            telephonyManager = (TelephonyManager) Utils.m59791a().getSystemService("phone");
        } catch (Exception e) {
            Log.e("NetworkUtils", "getMobileDataEnabled: ", e);
        }
        if (telephonyManager == null) {
            return false;
        }
        if (Build.VERSION.SDK_INT >= 26) {
            return telephonyManager.isDataEnabled();
        }
        Method declaredMethod = telephonyManager.getClass().getDeclaredMethod("getDataEnabled", new Class[0]);
        if (declaredMethod != null) {
            return ((Boolean) declaredMethod.invoke(telephonyManager, new Object[0])).booleanValue();
        }
        return false;
    }

    @AbstractC0215am(m72225a = "android.permission.ACCESS_NETWORK_STATE")
    /* renamed from: g */
    public static boolean m60027g() {
        NetworkInfo t = m60014t();
        return t != null && t.isAvailable() && t.getType() == 0;
    }

    @AbstractC0215am(m72225a = "android.permission.ACCESS_NETWORK_STATE")
    /* renamed from: h */
    public static boolean m60026h() {
        NetworkInfo t = m60014t();
        return t != null && t.isAvailable() && t.getSubtype() == 13;
    }

    @AbstractC0215am(m72225a = "android.permission.ACCESS_WIFI_STATE")
    /* renamed from: i */
    public static boolean m60025i() {
        WifiManager wifiManager = (WifiManager) Utils.m59791a().getSystemService(AopConstants.WIFI);
        if (wifiManager == null) {
            return false;
        }
        return wifiManager.isWifiEnabled();
    }

    @AbstractC0215am(m72225a = "android.permission.CHANGE_WIFI_STATE")
    /* renamed from: a */
    public static void m60042a(boolean z) {
        WifiManager wifiManager = (WifiManager) Utils.m59791a().getSystemService(AopConstants.WIFI);
        if (wifiManager != null && z != wifiManager.isWifiEnabled()) {
            wifiManager.setWifiEnabled(z);
        }
    }

    @AbstractC0215am(m72225a = "android.permission.ACCESS_NETWORK_STATE")
    /* renamed from: j */
    public static boolean m60024j() {
        NetworkInfo activeNetworkInfo;
        ConnectivityManager connectivityManager = (ConnectivityManager) Utils.m59791a().getSystemService("connectivity");
        return (connectivityManager == null || (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) == null || activeNetworkInfo.getType() != 1) ? false : true;
    }

    @AbstractC0215am(m72224b = {"android.permission.ACCESS_WIFI_STATE", "android.permission.INTERNET"})
    /* renamed from: k */
    public static boolean m60023k() {
        return m60025i() && m60035c();
    }

    @AbstractC0215am(m72224b = {"android.permission.ACCESS_WIFI_STATE", "android.permission.INTERNET"})
    /* renamed from: d */
    public static Utils.AbstractRunnableC3605e<Boolean> m60030d(@AbstractC0208af Utils.AbstractC3602b<Boolean> bVar) {
        if (bVar != null) {
            return Utils.m59788a((Utils.AbstractRunnableC3605e) new Utils.AbstractRunnableC3605e<Boolean>(bVar) { // from class: com.blankj.utilcode.util.NetworkUtils.4
                @AbstractC0215am(m72224b = {"android.permission.ACCESS_WIFI_STATE", "android.permission.INTERNET"})
                /* renamed from: a */
                public Boolean mo59018b() {
                    return Boolean.valueOf(NetworkUtils.m60023k());
                }
            });
        }
        throw new NullPointerException("Argument 'callback' of type Utils.Callback<Boolean> (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: l */
    public static String m60022l() {
        TelephonyManager telephonyManager = (TelephonyManager) Utils.m59791a().getSystemService("phone");
        return telephonyManager == null ? "" : telephonyManager.getNetworkOperatorName();
    }

    @AbstractC0215am(m72225a = "android.permission.ACCESS_NETWORK_STATE")
    /* renamed from: m */
    public static NetworkType m60021m() {
        if (m60015s()) {
            return NetworkType.NETWORK_ETHERNET;
        }
        NetworkInfo t = m60014t();
        if (t != null && t.isAvailable()) {
            if (t.getType() != 1) {
                if (t.getType() == 0) {
                    switch (t.getSubtype()) {
                        case 1:
                        case 2:
                        case 4:
                        case 7:
                        case 11:
                        case 16:
                            return NetworkType.NETWORK_2G;
                        case 3:
                        case 5:
                        case 6:
                        case 8:
                        case 9:
                        case 10:
                        case 12:
                        case 14:
                        case 15:
                        case 17:
                            return NetworkType.NETWORK_3G;
                        case 13:
                        case 18:
                            return NetworkType.NETWORK_4G;
                        default:
                            String subtypeName = t.getSubtypeName();
                            if (subtypeName.equalsIgnoreCase("TD-SCDMA") || subtypeName.equalsIgnoreCase("WCDMA") || subtypeName.equalsIgnoreCase("CDMA2000")) {
                                return NetworkType.NETWORK_3G;
                            }
                            break;
                    }
                }
            } else {
                return NetworkType.NETWORK_WIFI;
            }
        }
        return NetworkType.NETWORK_UNKNOWN;
    }

    @AbstractC0215am(m72225a = "android.permission.ACCESS_NETWORK_STATE")
    /* renamed from: s */
    private static boolean m60015s() {
        NetworkInfo networkInfo;
        NetworkInfo.State state;
        ConnectivityManager connectivityManager = (ConnectivityManager) Utils.m59791a().getSystemService("connectivity");
        if (connectivityManager == null || (networkInfo = connectivityManager.getNetworkInfo(9)) == null || (state = networkInfo.getState()) == null) {
            return false;
        }
        return state == NetworkInfo.State.CONNECTED || state == NetworkInfo.State.CONNECTING;
    }

    @AbstractC0215am(m72225a = "android.permission.ACCESS_NETWORK_STATE")
    /* renamed from: t */
    private static NetworkInfo m60014t() {
        ConnectivityManager connectivityManager = (ConnectivityManager) Utils.m59791a().getSystemService("connectivity");
        if (connectivityManager == null) {
            return null;
        }
        return connectivityManager.getActiveNetworkInfo();
    }

    /* renamed from: a */
    public static Utils.AbstractRunnableC3605e<String> m60041a(final boolean z, @AbstractC0208af Utils.AbstractC3602b<String> bVar) {
        if (bVar != null) {
            return Utils.m59788a((Utils.AbstractRunnableC3605e) new Utils.AbstractRunnableC3605e<String>(bVar) { // from class: com.blankj.utilcode.util.NetworkUtils.5
                @AbstractC0215am(m72225a = "android.permission.INTERNET")
                /* renamed from: a */
                public String mo59018b() {
                    return NetworkUtils.m60036b(z);
                }
            });
        }
        throw new NullPointerException("Argument 'callback' of type Utils.Callback<String> (#1 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    @AbstractC0215am(m72225a = "android.permission.INTERNET")
    /* renamed from: b */
    public static String m60036b(boolean z) {
        try {
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
            LinkedList linkedList = new LinkedList();
            while (networkInterfaces.hasMoreElements()) {
                NetworkInterface nextElement = networkInterfaces.nextElement();
                if (nextElement.isUp() && !nextElement.isLoopback()) {
                    Enumeration<InetAddress> inetAddresses = nextElement.getInetAddresses();
                    while (inetAddresses.hasMoreElements()) {
                        linkedList.addFirst(inetAddresses.nextElement());
                    }
                }
            }
            Iterator it2 = linkedList.iterator();
            while (it2.hasNext()) {
                InetAddress inetAddress = (InetAddress) it2.next();
                if (!inetAddress.isLoopbackAddress()) {
                    String hostAddress = inetAddress.getHostAddress();
                    boolean z2 = hostAddress.indexOf(58) < 0;
                    if (z) {
                        if (z2) {
                            return hostAddress;
                        }
                    } else if (!z2) {
                        int indexOf = hostAddress.indexOf(37);
                        if (indexOf < 0) {
                            return hostAddress.toUpperCase();
                        }
                        return hostAddress.substring(0, indexOf).toUpperCase();
                    }
                }
            }
            return "";
        } catch (SocketException e) {
            e.printStackTrace();
            return "";
        }
    }

    /* renamed from: n */
    public static String m60020n() {
        try {
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
            new LinkedList();
            while (networkInterfaces.hasMoreElements()) {
                NetworkInterface nextElement = networkInterfaces.nextElement();
                if (nextElement.isUp() && !nextElement.isLoopback()) {
                    List<InterfaceAddress> interfaceAddresses = nextElement.getInterfaceAddresses();
                    int size = interfaceAddresses.size();
                    for (int i = 0; i < size; i++) {
                        InetAddress broadcast = interfaceAddresses.get(i).getBroadcast();
                        if (broadcast != null) {
                            return broadcast.getHostAddress();
                        }
                    }
                    continue;
                }
            }
            return "";
        } catch (SocketException e) {
            e.printStackTrace();
            return "";
        }
    }

    @AbstractC0215am(m72225a = "android.permission.INTERNET")
    /* renamed from: c */
    public static Utils.AbstractRunnableC3605e<String> m60032c(final String str, @AbstractC0208af Utils.AbstractC3602b<String> bVar) {
        if (bVar != null) {
            return Utils.m59788a((Utils.AbstractRunnableC3605e) new Utils.AbstractRunnableC3605e<String>(bVar) { // from class: com.blankj.utilcode.util.NetworkUtils.6
                @AbstractC0215am(m72225a = "android.permission.INTERNET")
                /* renamed from: a */
                public String mo59018b() {
                    return NetworkUtils.m60033c(str);
                }
            });
        }
        throw new NullPointerException("Argument 'callback' of type Utils.Callback<String> (#1 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    @AbstractC0215am(m72225a = "android.permission.INTERNET")
    /* renamed from: c */
    public static String m60033c(String str) {
        try {
            return InetAddress.getByName(str).getHostAddress();
        } catch (UnknownHostException e) {
            e.printStackTrace();
            return "";
        }
    }

    @AbstractC0215am(m72225a = "android.permission.ACCESS_WIFI_STATE")
    /* renamed from: o */
    public static String m60019o() {
        WifiManager wifiManager = (WifiManager) Utils.m59791a().getSystemService(AopConstants.WIFI);
        return wifiManager == null ? "" : Formatter.formatIpAddress(wifiManager.getDhcpInfo().ipAddress);
    }

    @AbstractC0215am(m72225a = "android.permission.ACCESS_WIFI_STATE")
    /* renamed from: p */
    public static String m60018p() {
        WifiManager wifiManager = (WifiManager) Utils.m59791a().getSystemService(AopConstants.WIFI);
        return wifiManager == null ? "" : Formatter.formatIpAddress(wifiManager.getDhcpInfo().gateway);
    }

    @AbstractC0215am(m72225a = "android.permission.ACCESS_WIFI_STATE")
    /* renamed from: q */
    public static String m60017q() {
        WifiManager wifiManager = (WifiManager) Utils.m59791a().getSystemService(AopConstants.WIFI);
        return wifiManager == null ? "" : Formatter.formatIpAddress(wifiManager.getDhcpInfo().netmask);
    }

    @AbstractC0215am(m72225a = "android.permission.ACCESS_WIFI_STATE")
    /* renamed from: r */
    public static String m60016r() {
        WifiManager wifiManager = (WifiManager) Utils.m59791a().getSystemService(AopConstants.WIFI);
        return wifiManager == null ? "" : Formatter.formatIpAddress(wifiManager.getDhcpInfo().serverAddress);
    }
}
