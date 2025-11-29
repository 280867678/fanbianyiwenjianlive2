package com.blankj.utilcode.util;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.text.format.Formatter;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresPermission;
import com.blankj.utilcode.util.C1973bg;
import java.lang.reflect.Method;
import java.net.InetAddress;
import java.net.InterfaceAddress;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;

/* loaded from: classes.dex */
public final class NetworkUtils {

    /* loaded from: classes.dex */
    public enum NetworkType {
        NETWORK_ETHERNET,
        NETWORK_WIFI,
        NETWORK_5G,
        NETWORK_4G,
        NETWORK_3G,
        NETWORK_2G,
        NETWORK_UNKNOWN,
        NETWORK_NO
    }

    /* renamed from: com.blankj.utilcode.util.NetworkUtils$a */
    /* loaded from: classes.dex */
    public interface AbstractC1890a {
        /* renamed from: a */
        void m31262a();

        /* renamed from: a */
        void m31261a(NetworkType networkType);
    }

    private NetworkUtils() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    /* renamed from: a */
    public static void m31315a() {
        C1973bg.m29992a().startActivity(new Intent("android.settings.WIRELESS_SETTINGS").setFlags(268435456));
    }

    @RequiresPermission("android.permission.ACCESS_NETWORK_STATE")
    /* renamed from: b */
    public static boolean m31308b() {
        NetworkInfo v = m31278v();
        return v != null && v.isConnected();
    }

    @RequiresPermission("android.permission.INTERNET")
    /* renamed from: a */
    public static C1973bg.AbstractC1979f<Boolean> m31313a(@NonNull C1973bg.AbstractC1975b<Boolean> bVar) {
        if (bVar != null) {
            return UtilsBridge.m29935a((C1973bg.AbstractC1979f) new C1973bg.AbstractC1979f<Boolean>(bVar) { // from class: com.blankj.utilcode.util.NetworkUtils.1
                @RequiresPermission("android.permission.INTERNET")
                /* renamed from: a */
                public Boolean mo30186b() {
                    return Boolean.valueOf(NetworkUtils.m31302c());
                }
            });
        }
        throw new NullPointerException("Argument 'consumer' of type Utils.Consumer<Boolean> (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    @RequiresPermission("android.permission.INTERNET")
    /* renamed from: c */
    public static boolean m31302c() {
        return m31295e() || m31312a((String) null);
    }

    @RequiresPermission("android.permission.INTERNET")
    /* renamed from: b */
    public static void m31306b(C1973bg.AbstractC1975b<Boolean> bVar) {
        m31311a("", bVar);
    }

    @RequiresPermission("android.permission.INTERNET")
    /* renamed from: a */
    public static C1973bg.AbstractC1979f<Boolean> m31311a(final String str, @NonNull C1973bg.AbstractC1975b<Boolean> bVar) {
        if (bVar != null) {
            return UtilsBridge.m29935a((C1973bg.AbstractC1979f) new C1973bg.AbstractC1979f<Boolean>(bVar) { // from class: com.blankj.utilcode.util.NetworkUtils.2
                @RequiresPermission("android.permission.INTERNET")
                /* renamed from: a */
                public Boolean mo30186b() {
                    return Boolean.valueOf(NetworkUtils.m31312a(str));
                }
            });
        }
        throw new NullPointerException("Argument 'consumer' of type Utils.Consumer<Boolean> (#1 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    @RequiresPermission("android.permission.INTERNET")
    /* renamed from: d */
    public static boolean m31297d() {
        return m31312a("");
    }

    @RequiresPermission("android.permission.INTERNET")
    /* renamed from: a */
    public static boolean m31312a(String str) {
        if (TextUtils.isEmpty(str)) {
            str = "223.5.5.5";
        }
        return ShellUtils.m30322a(String.format("ping -c 1 %s", str), false).f12700a == 0;
    }

    @RequiresPermission("android.permission.INTERNET")
    /* renamed from: c */
    public static void m31300c(C1973bg.AbstractC1975b<Boolean> bVar) {
        m31304b("", bVar);
    }

    @RequiresPermission("android.permission.INTERNET")
    /* renamed from: b */
    public static C1973bg.AbstractC1979f m31304b(final String str, @NonNull C1973bg.AbstractC1975b<Boolean> bVar) {
        if (bVar != null) {
            return UtilsBridge.m29935a((C1973bg.AbstractC1979f) new C1973bg.AbstractC1979f<Boolean>(bVar) { // from class: com.blankj.utilcode.util.NetworkUtils.3
                @RequiresPermission("android.permission.INTERNET")
                /* renamed from: a */
                public Boolean mo30186b() {
                    return Boolean.valueOf(NetworkUtils.m31305b(str));
                }
            });
        }
        throw new NullPointerException("Argument 'consumer' of type Utils.Consumer<Boolean> (#1 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    @RequiresPermission("android.permission.INTERNET")
    /* renamed from: e */
    public static boolean m31295e() {
        return m31305b("");
    }

    @RequiresPermission("android.permission.INTERNET")
    /* renamed from: b */
    public static boolean m31305b(String str) {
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
    public static boolean m31294f() {
        TelephonyManager telephonyManager;
        try {
            telephonyManager = (TelephonyManager) C1973bg.m29992a().getSystemService("phone");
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

    @RequiresPermission("android.permission.ACCESS_NETWORK_STATE")
    /* renamed from: g */
    public static boolean m31293g() {
        NetworkInfo v = m31278v();
        return v != null && v.isAvailable() && v.getType() == 0;
    }

    @RequiresPermission("android.permission.ACCESS_NETWORK_STATE")
    /* renamed from: h */
    public static boolean m31292h() {
        NetworkInfo v = m31278v();
        return v != null && v.isAvailable() && v.getSubtype() == 13;
    }

    @RequiresPermission("android.permission.ACCESS_NETWORK_STATE")
    /* renamed from: i */
    public static boolean m31291i() {
        NetworkInfo v = m31278v();
        return v != null && v.isAvailable() && v.getSubtype() == 20;
    }

    @RequiresPermission("android.permission.ACCESS_WIFI_STATE")
    /* renamed from: j */
    public static boolean m31290j() {
        WifiManager wifiManager = (WifiManager) C1973bg.m29992a().getSystemService("wifi");
        if (wifiManager == null) {
            return false;
        }
        return wifiManager.isWifiEnabled();
    }

    @RequiresPermission("android.permission.CHANGE_WIFI_STATE")
    /* renamed from: a */
    public static void m31310a(boolean z) {
        WifiManager wifiManager = (WifiManager) C1973bg.m29992a().getSystemService("wifi");
        if (wifiManager != null && z != wifiManager.isWifiEnabled()) {
            wifiManager.setWifiEnabled(z);
        }
    }

    @RequiresPermission("android.permission.ACCESS_NETWORK_STATE")
    /* renamed from: k */
    public static boolean m31289k() {
        NetworkInfo activeNetworkInfo;
        ConnectivityManager connectivityManager = (ConnectivityManager) C1973bg.m29992a().getSystemService("connectivity");
        return (connectivityManager == null || (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) == null || activeNetworkInfo.getType() != 1) ? false : true;
    }

    @RequiresPermission(allOf = {"android.permission.ACCESS_WIFI_STATE", "android.permission.INTERNET"})
    /* renamed from: l */
    public static boolean m31288l() {
        return m31290j() && m31302c();
    }

    @RequiresPermission(allOf = {"android.permission.ACCESS_WIFI_STATE", "android.permission.INTERNET"})
    /* renamed from: d */
    public static C1973bg.AbstractC1979f<Boolean> m31296d(@NonNull C1973bg.AbstractC1975b<Boolean> bVar) {
        if (bVar != null) {
            return UtilsBridge.m29935a((C1973bg.AbstractC1979f) new C1973bg.AbstractC1979f<Boolean>(bVar) { // from class: com.blankj.utilcode.util.NetworkUtils.4
                @RequiresPermission(allOf = {"android.permission.ACCESS_WIFI_STATE", "android.permission.INTERNET"})
                /* renamed from: a */
                public Boolean mo30186b() {
                    return Boolean.valueOf(NetworkUtils.m31288l());
                }
            });
        }
        throw new NullPointerException("Argument 'consumer' of type Utils.Consumer<Boolean> (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: m */
    public static String m31287m() {
        TelephonyManager telephonyManager = (TelephonyManager) C1973bg.m29992a().getSystemService("phone");
        return telephonyManager == null ? "" : telephonyManager.getNetworkOperatorName();
    }

    @RequiresPermission("android.permission.ACCESS_NETWORK_STATE")
    /* renamed from: n */
    public static NetworkType m31286n() {
        if (m31279u()) {
            return NetworkType.NETWORK_ETHERNET;
        }
        NetworkInfo v = m31278v();
        if (v == null || !v.isAvailable()) {
            return NetworkType.NETWORK_NO;
        }
        if (v.getType() == 1) {
            return NetworkType.NETWORK_WIFI;
        }
        if (v.getType() != 0) {
            return NetworkType.NETWORK_UNKNOWN;
        }
        switch (v.getSubtype()) {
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
            case 19:
            default:
                String subtypeName = v.getSubtypeName();
                if (subtypeName.equalsIgnoreCase("TD-SCDMA") || subtypeName.equalsIgnoreCase("WCDMA") || subtypeName.equalsIgnoreCase("CDMA2000")) {
                    return NetworkType.NETWORK_3G;
                }
                return NetworkType.NETWORK_UNKNOWN;
            case 20:
                return NetworkType.NETWORK_5G;
        }
    }

    @RequiresPermission("android.permission.ACCESS_NETWORK_STATE")
    /* renamed from: u */
    private static boolean m31279u() {
        NetworkInfo networkInfo;
        NetworkInfo.State state;
        ConnectivityManager connectivityManager = (ConnectivityManager) C1973bg.m29992a().getSystemService("connectivity");
        if (connectivityManager == null || (networkInfo = connectivityManager.getNetworkInfo(9)) == null || (state = networkInfo.getState()) == null) {
            return false;
        }
        return state == NetworkInfo.State.CONNECTED || state == NetworkInfo.State.CONNECTING;
    }

    @RequiresPermission("android.permission.ACCESS_NETWORK_STATE")
    /* renamed from: v */
    private static NetworkInfo m31278v() {
        ConnectivityManager connectivityManager = (ConnectivityManager) C1973bg.m29992a().getSystemService("connectivity");
        if (connectivityManager == null) {
            return null;
        }
        return connectivityManager.getActiveNetworkInfo();
    }

    /* renamed from: a */
    public static C1973bg.AbstractC1979f<String> m31309a(final boolean z, @NonNull C1973bg.AbstractC1975b<String> bVar) {
        if (bVar != null) {
            return UtilsBridge.m29935a((C1973bg.AbstractC1979f) new C1973bg.AbstractC1979f<String>(bVar) { // from class: com.blankj.utilcode.util.NetworkUtils.5
                @RequiresPermission("android.permission.INTERNET")
                /* renamed from: a */
                public String mo30186b() {
                    return NetworkUtils.m31303b(z);
                }
            });
        }
        throw new NullPointerException("Argument 'consumer' of type Utils.Consumer<String> (#1 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    @RequiresPermission("android.permission.INTERNET")
    /* renamed from: b */
    public static String m31303b(boolean z) {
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
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                InetAddress inetAddress = (InetAddress) it.next();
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

    /* renamed from: o */
    public static String m31285o() {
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

    @RequiresPermission("android.permission.INTERNET")
    /* renamed from: c */
    public static C1973bg.AbstractC1979f<String> m31298c(final String str, @NonNull C1973bg.AbstractC1975b<String> bVar) {
        if (bVar != null) {
            return UtilsBridge.m29935a((C1973bg.AbstractC1979f) new C1973bg.AbstractC1979f<String>(bVar) { // from class: com.blankj.utilcode.util.NetworkUtils.6
                @RequiresPermission("android.permission.INTERNET")
                /* renamed from: a */
                public String mo30186b() {
                    return NetworkUtils.m31299c(str);
                }
            });
        }
        throw new NullPointerException("Argument 'consumer' of type Utils.Consumer<String> (#1 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    @RequiresPermission("android.permission.INTERNET")
    /* renamed from: c */
    public static String m31299c(String str) {
        try {
            return InetAddress.getByName(str).getHostAddress();
        } catch (UnknownHostException e) {
            e.printStackTrace();
            return "";
        }
    }

    @RequiresPermission("android.permission.ACCESS_WIFI_STATE")
    /* renamed from: p */
    public static String m31284p() {
        WifiManager wifiManager = (WifiManager) C1973bg.m29992a().getSystemService("wifi");
        return wifiManager == null ? "" : Formatter.formatIpAddress(wifiManager.getDhcpInfo().ipAddress);
    }

    @RequiresPermission("android.permission.ACCESS_WIFI_STATE")
    /* renamed from: q */
    public static String m31283q() {
        WifiManager wifiManager = (WifiManager) C1973bg.m29992a().getSystemService("wifi");
        return wifiManager == null ? "" : Formatter.formatIpAddress(wifiManager.getDhcpInfo().gateway);
    }

    @RequiresPermission("android.permission.ACCESS_WIFI_STATE")
    /* renamed from: r */
    public static String m31282r() {
        WifiManager wifiManager = (WifiManager) C1973bg.m29992a().getSystemService("wifi");
        return wifiManager == null ? "" : Formatter.formatIpAddress(wifiManager.getDhcpInfo().netmask);
    }

    @RequiresPermission("android.permission.ACCESS_WIFI_STATE")
    /* renamed from: s */
    public static String m31281s() {
        WifiManager wifiManager = (WifiManager) C1973bg.m29992a().getSystemService("wifi");
        return wifiManager == null ? "" : Formatter.formatIpAddress(wifiManager.getDhcpInfo().serverAddress);
    }

    @RequiresPermission("android.permission.ACCESS_WIFI_STATE")
    /* renamed from: t */
    public static String m31280t() {
        WifiInfo connectionInfo;
        WifiManager wifiManager = (WifiManager) C1973bg.m29992a().getApplicationContext().getSystemService("wifi");
        if (wifiManager == null || (connectionInfo = wifiManager.getConnectionInfo()) == null) {
            return "";
        }
        String ssid = connectionInfo.getSSID();
        return TextUtils.isEmpty(ssid) ? "" : (ssid.length() > 2 && ssid.charAt(0) == '\"' && ssid.charAt(ssid.length() - 1) == '\"') ? ssid.substring(1, ssid.length() - 1) : ssid;
    }

    /* renamed from: a */
    public static void m31314a(AbstractC1890a aVar) {
        NetworkChangedReceiver.m31267b().m31268a(aVar);
    }

    /* renamed from: b */
    public static boolean m31307b(AbstractC1890a aVar) {
        return NetworkChangedReceiver.m31267b().m31265b(aVar);
    }

    /* renamed from: c */
    public static void m31301c(AbstractC1890a aVar) {
        NetworkChangedReceiver.m31267b().m31264c(aVar);
    }

    /* loaded from: classes.dex */
    public static final class NetworkChangedReceiver extends BroadcastReceiver {

        /* renamed from: a */
        private NetworkType f12393a;

        /* renamed from: b */
        private Set<AbstractC1890a> f12394b = new HashSet();

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public static NetworkChangedReceiver m31267b() {
            return C1889a.f12400a;
        }

        /* renamed from: a */
        void m31268a(final AbstractC1890a aVar) {
            if (aVar != null) {
                UtilsBridge.m29926a(new Runnable() { // from class: com.blankj.utilcode.util.NetworkUtils.NetworkChangedReceiver.1
                    @Override // java.lang.Runnable
                    @SuppressLint({"MissingPermission"})
                    public void run() {
                        int size = NetworkChangedReceiver.this.f12394b.size();
                        NetworkChangedReceiver.this.f12394b.add(aVar);
                        if (size == 0 && NetworkChangedReceiver.this.f12394b.size() == 1) {
                            NetworkChangedReceiver.this.f12393a = NetworkUtils.m31286n();
                            C1973bg.m29992a().registerReceiver(NetworkChangedReceiver.m31267b(), new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
                        }
                    }
                });
            }
        }

        /* renamed from: b */
        boolean m31265b(AbstractC1890a aVar) {
            if (aVar == null) {
                return false;
            }
            return this.f12394b.contains(aVar);
        }

        /* renamed from: c */
        void m31264c(final AbstractC1890a aVar) {
            if (aVar != null) {
                UtilsBridge.m29926a(new Runnable() { // from class: com.blankj.utilcode.util.NetworkUtils.NetworkChangedReceiver.2
                    @Override // java.lang.Runnable
                    public void run() {
                        int size = NetworkChangedReceiver.this.f12394b.size();
                        NetworkChangedReceiver.this.f12394b.remove(aVar);
                        if (size == 1 && NetworkChangedReceiver.this.f12394b.size() == 0) {
                            C1973bg.m29992a().unregisterReceiver(NetworkChangedReceiver.m31267b());
                        }
                    }
                });
            }
        }

        @Override // android.content.BroadcastReceiver
        @SuppressLint({"MissingPermission"})
        public void onReceive(Context context, Intent intent) {
            if ("android.net.conn.CONNECTIVITY_CHANGE".equals(intent.getAction())) {
                UtilsBridge.m29925a(new Runnable() { // from class: com.blankj.utilcode.util.NetworkUtils.NetworkChangedReceiver.3
                    @Override // java.lang.Runnable
                    public void run() {
                        NetworkType n = NetworkUtils.m31286n();
                        if (NetworkChangedReceiver.this.f12393a != n) {
                            NetworkChangedReceiver.this.f12393a = n;
                            if (n == NetworkType.NETWORK_NO) {
                                for (AbstractC1890a aVar : NetworkChangedReceiver.this.f12394b) {
                                    aVar.m31262a();
                                }
                                return;
                            }
                            for (AbstractC1890a aVar2 : NetworkChangedReceiver.this.f12394b) {
                                aVar2.m31261a(n);
                            }
                        }
                    }
                }, 1000L);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: com.blankj.utilcode.util.NetworkUtils$NetworkChangedReceiver$a */
        /* loaded from: classes.dex */
        public static class C1889a {

            /* renamed from: a */
            private static final NetworkChangedReceiver f12400a = new NetworkChangedReceiver();

            private C1889a() {
            }
        }
    }
}
