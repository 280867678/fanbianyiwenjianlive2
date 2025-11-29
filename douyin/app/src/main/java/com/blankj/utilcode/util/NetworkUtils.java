package com.blankj.utilcode.util;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.wifi.ScanResult;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.text.format.Formatter;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresPermission;
import com.blankj.utilcode.util.g1;
import java.lang.reflect.Method;
import java.net.InetAddress;
import java.net.InterfaceAddress;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.CopyOnWriteArraySet;

/* loaded from: classes.dex */
public final class NetworkUtils {

    /* renamed from: a  reason: collision with root package name */
    private static final long f3490a = 3000;

    /* renamed from: b  reason: collision with root package name */
    private static final Set<g1.b<k>> f3491b = new CopyOnWriteArraySet();

    /* renamed from: c  reason: collision with root package name */
    private static Timer f3492c;

    /* renamed from: d  reason: collision with root package name */
    private static k f3493d;

    /* loaded from: classes.dex */
    public static final class NetworkChangedReceiver extends BroadcastReceiver {

        /* renamed from: a  reason: collision with root package name */
        private NetworkType f3494a;

        /* renamed from: b  reason: collision with root package name */
        private Set<j> f3495b = new HashSet();

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: classes.dex */
        public class a implements Runnable {
            final /* synthetic */ j o0;

            a(j jVar) {
                this.o0 = jVar;
            }

            @Override // java.lang.Runnable
            @RequiresPermission("android.permission.ACCESS_NETWORK_STATE")
            public void run() {
                int size = NetworkChangedReceiver.this.f3495b.size();
                NetworkChangedReceiver.this.f3495b.add(this.o0);
                if (size == 0 && NetworkChangedReceiver.this.f3495b.size() == 1) {
                    NetworkChangedReceiver.this.f3494a = NetworkUtils.m();
                    g1.a().registerReceiver(NetworkChangedReceiver.b(), new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: classes.dex */
        public class b implements Runnable {
            final /* synthetic */ j o0;

            b(j jVar) {
                this.o0 = jVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                int size = NetworkChangedReceiver.this.f3495b.size();
                NetworkChangedReceiver.this.f3495b.remove(this.o0);
                if (size == 1 && NetworkChangedReceiver.this.f3495b.size() == 0) {
                    g1.a().unregisterReceiver(NetworkChangedReceiver.b());
                }
            }
        }

        /* loaded from: classes.dex */
        class c implements Runnable {
            c() {
            }

            @Override // java.lang.Runnable
            @RequiresPermission("android.permission.ACCESS_NETWORK_STATE")
            public void run() {
                NetworkType m = NetworkUtils.m();
                if (NetworkChangedReceiver.this.f3494a != m) {
                    NetworkChangedReceiver.this.f3494a = m;
                    if (m == NetworkType.NETWORK_NO) {
                        for (j jVar : NetworkChangedReceiver.this.f3495b) {
                            jVar.a();
                        }
                        return;
                    }
                    for (j jVar2 : NetworkChangedReceiver.this.f3495b) {
                        jVar2.a(m);
                    }
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* loaded from: classes.dex */
        public static class d {

            /* renamed from: a  reason: collision with root package name */
            private static final NetworkChangedReceiver f3496a = new NetworkChangedReceiver();

            private d() {
            }
        }

        void c(j jVar) {
            if (jVar != null) {
                i1.a((Runnable) new b(jVar));
            }
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if ("android.net.conn.CONNECTIVITY_CHANGE".equals(intent.getAction())) {
                i1.a(new c(), 1000L);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static NetworkChangedReceiver b() {
            return d.f3496a;
        }

        @RequiresPermission("android.permission.ACCESS_NETWORK_STATE")
        void b(j jVar) {
            if (jVar != null) {
                i1.a((Runnable) new a(jVar));
            }
        }

        boolean a(j jVar) {
            if (jVar == null) {
                return false;
            }
            return this.f3495b.contains(jVar);
        }
    }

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

    /* loaded from: classes.dex */
    static class a extends g1.f<Boolean> {
        a(g1.b bVar) {
            super(bVar);
        }

        @Override // com.blankj.utilcode.util.b1.g
        @RequiresPermission("android.permission.INTERNET")
        public Boolean b() {
            return Boolean.valueOf(NetworkUtils.t());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class b extends g1.f<Boolean> {
        final /* synthetic */ String D0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(g1.b bVar, String str) {
            super(bVar);
            this.D0 = str;
        }

        @Override // com.blankj.utilcode.util.b1.g
        @RequiresPermission("android.permission.INTERNET")
        public Boolean b() {
            return Boolean.valueOf(NetworkUtils.c(this.D0));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class c extends g1.f<Boolean> {
        final /* synthetic */ String D0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(g1.b bVar, String str) {
            super(bVar);
            this.D0 = str;
        }

        @Override // com.blankj.utilcode.util.b1.g
        @RequiresPermission("android.permission.INTERNET")
        public Boolean b() {
            return Boolean.valueOf(NetworkUtils.b(this.D0));
        }
    }

    /* loaded from: classes.dex */
    static class d extends g1.f<Boolean> {
        d(g1.b bVar) {
            super(bVar);
        }

        @Override // com.blankj.utilcode.util.b1.g
        @RequiresPermission(allOf = {"android.permission.ACCESS_WIFI_STATE", "android.permission.INTERNET"})
        public Boolean b() {
            return Boolean.valueOf(NetworkUtils.z());
        }
    }

    /* loaded from: classes.dex */
    static class e extends g1.f<String> {
        final /* synthetic */ boolean D0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(g1.b bVar, boolean z) {
            super(bVar);
            this.D0 = z;
        }

        @Override // com.blankj.utilcode.util.b1.g
        @RequiresPermission("android.permission.INTERNET")
        public String b() {
            return NetworkUtils.a(this.D0);
        }
    }

    /* loaded from: classes.dex */
    static class f extends g1.f<String> {
        final /* synthetic */ String D0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(g1.b bVar, String str) {
            super(bVar);
            this.D0 = str;
        }

        @Override // com.blankj.utilcode.util.b1.g
        @RequiresPermission("android.permission.INTERNET")
        public String b() {
            return NetworkUtils.a(this.D0);
        }
    }

    /* loaded from: classes.dex */
    static class g implements Runnable {
        final /* synthetic */ g1.b o0;

        g(g1.b bVar) {
            this.o0 = bVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (NetworkUtils.f3491b.isEmpty()) {
                NetworkUtils.f3491b.add(this.o0);
                NetworkUtils.C();
                return;
            }
            this.o0.a(NetworkUtils.f3493d);
            NetworkUtils.f3491b.add(this.o0);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class h extends TimerTask {

        /* loaded from: classes.dex */
        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                for (g1.b bVar : NetworkUtils.f3491b) {
                    bVar.a(NetworkUtils.f3493d);
                }
            }
        }

        h() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        @RequiresPermission(allOf = {"android.permission.ACCESS_WIFI_STATE", "android.permission.CHANGE_WIFI_STATE", "android.permission.ACCESS_COARSE_LOCATION"})
        public void run() {
            NetworkUtils.D();
            k q = NetworkUtils.q();
            if (!NetworkUtils.b(NetworkUtils.f3493d.f3497a, q.f3497a)) {
                k unused = NetworkUtils.f3493d = q;
                i1.a((Runnable) new a());
            }
        }
    }

    /* loaded from: classes.dex */
    static class i implements Runnable {
        final /* synthetic */ g1.b o0;

        i(g1.b bVar) {
            this.o0 = bVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            NetworkUtils.f3491b.remove(this.o0);
            if (NetworkUtils.f3491b.isEmpty()) {
                NetworkUtils.E();
            }
        }
    }

    /* loaded from: classes.dex */
    public interface j {
        void a();

        void a(NetworkType networkType);
    }

    /* loaded from: classes.dex */
    public static final class k {

        /* renamed from: a  reason: collision with root package name */
        private List<ScanResult> f3497a = new ArrayList();

        /* renamed from: b  reason: collision with root package name */
        private List<ScanResult> f3498b = new ArrayList();

        public List<ScanResult> b() {
            return this.f3498b;
        }

        private static List<ScanResult> b(List<ScanResult> list) {
            ScanResult scanResult;
            if (list == null || list.isEmpty()) {
                return new ArrayList();
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(list.size());
            for (ScanResult scanResult2 : list) {
                if (!TextUtils.isEmpty(scanResult2.SSID) && ((scanResult = (ScanResult) linkedHashMap.get(scanResult2.SSID)) == null || scanResult.level < scanResult2.level)) {
                    linkedHashMap.put(scanResult2.SSID, scanResult2);
                }
            }
            return new ArrayList(linkedHashMap.values());
        }

        public List<ScanResult> a() {
            return this.f3497a;
        }

        public void a(List<ScanResult> list) {
            this.f3497a = list;
            this.f3498b = b(list);
        }
    }

    private NetworkUtils() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    @RequiresPermission("android.permission.ACCESS_NETWORK_STATE")
    public static boolean A() {
        NetworkInfo activeNetworkInfo;
        ConnectivityManager connectivityManager = (ConnectivityManager) g1.a().getSystemService("connectivity");
        return (connectivityManager == null || (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) == null || activeNetworkInfo.getType() != 1) ? false : true;
    }

    public static void B() {
        g1.a().startActivity(new Intent("android.settings.WIRELESS_SETTINGS").setFlags(268435456));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void C() {
        f3493d = new k();
        f3492c = new Timer();
        f3492c.schedule(new h(), 0L, f3490a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @RequiresPermission(allOf = {"android.permission.ACCESS_WIFI_STATE", "android.permission.CHANGE_WIFI_STATE"})
    public static void D() {
        if (p()) {
            ((WifiManager) g1.a().getSystemService("wifi")).startScan();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void E() {
        Timer timer = f3492c;
        if (timer != null) {
            timer.cancel();
            f3492c = null;
        }
    }

    @RequiresPermission("android.permission.ACCESS_NETWORK_STATE")
    private static NetworkInfo f() {
        ConnectivityManager connectivityManager = (ConnectivityManager) g1.a().getSystemService("connectivity");
        if (connectivityManager == null) {
            return null;
        }
        return connectivityManager.getActiveNetworkInfo();
    }

    public static String g() {
        try {
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
            new LinkedList();
            while (networkInterfaces.hasMoreElements()) {
                NetworkInterface nextElement = networkInterfaces.nextElement();
                if (nextElement.isUp() && !nextElement.isLoopback()) {
                    List<InterfaceAddress> interfaceAddresses = nextElement.getInterfaceAddresses();
                    int size = interfaceAddresses.size();
                    for (int i2 = 0; i2 < size; i2++) {
                        InetAddress broadcast = interfaceAddresses.get(i2).getBroadcast();
                        if (broadcast != null) {
                            return broadcast.getHostAddress();
                        }
                    }
                    continue;
                }
            }
            return "";
        } catch (SocketException e2) {
            e2.printStackTrace();
            return "";
        }
    }

    @RequiresPermission("android.permission.ACCESS_WIFI_STATE")
    public static String h() {
        WifiManager wifiManager = (WifiManager) g1.a().getSystemService("wifi");
        return wifiManager == null ? "" : Formatter.formatIpAddress(wifiManager.getDhcpInfo().gateway);
    }

    @RequiresPermission("android.permission.ACCESS_WIFI_STATE")
    public static String i() {
        WifiManager wifiManager = (WifiManager) g1.a().getSystemService("wifi");
        return wifiManager == null ? "" : Formatter.formatIpAddress(wifiManager.getDhcpInfo().ipAddress);
    }

    public static boolean j() {
        TelephonyManager telephonyManager;
        try {
            telephonyManager = (TelephonyManager) g1.a().getSystemService("phone");
        } catch (Exception e2) {
            e2.printStackTrace();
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

    @RequiresPermission("android.permission.ACCESS_WIFI_STATE")
    public static String k() {
        WifiManager wifiManager = (WifiManager) g1.a().getSystemService("wifi");
        return wifiManager == null ? "" : Formatter.formatIpAddress(wifiManager.getDhcpInfo().netmask);
    }

    public static String l() {
        TelephonyManager telephonyManager = (TelephonyManager) g1.a().getSystemService("phone");
        return telephonyManager == null ? "" : telephonyManager.getNetworkOperatorName();
    }

    @RequiresPermission("android.permission.ACCESS_NETWORK_STATE")
    public static NetworkType m() {
        if (x()) {
            return NetworkType.NETWORK_ETHERNET;
        }
        NetworkInfo f2 = f();
        if (f2 == null || !f2.isAvailable()) {
            return NetworkType.NETWORK_NO;
        }
        if (f2.getType() == 1) {
            return NetworkType.NETWORK_WIFI;
        }
        if (f2.getType() != 0) {
            return NetworkType.NETWORK_UNKNOWN;
        }
        switch (f2.getSubtype()) {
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
                String subtypeName = f2.getSubtypeName();
                if (subtypeName.equalsIgnoreCase("TD-SCDMA") || subtypeName.equalsIgnoreCase("WCDMA") || subtypeName.equalsIgnoreCase("CDMA2000")) {
                    return NetworkType.NETWORK_3G;
                }
                return NetworkType.NETWORK_UNKNOWN;
            case 20:
                return NetworkType.NETWORK_5G;
        }
    }

    @RequiresPermission("android.permission.ACCESS_WIFI_STATE")
    public static String n() {
        WifiInfo connectionInfo;
        WifiManager wifiManager = (WifiManager) g1.a().getApplicationContext().getSystemService("wifi");
        if (wifiManager == null || (connectionInfo = wifiManager.getConnectionInfo()) == null) {
            return "";
        }
        String ssid = connectionInfo.getSSID();
        return TextUtils.isEmpty(ssid) ? "" : (ssid.length() > 2 && ssid.charAt(0) == '\"' && ssid.charAt(ssid.length() - 1) == '\"') ? ssid.substring(1, ssid.length() - 1) : ssid;
    }

    @RequiresPermission("android.permission.ACCESS_WIFI_STATE")
    public static String o() {
        WifiManager wifiManager = (WifiManager) g1.a().getSystemService("wifi");
        return wifiManager == null ? "" : Formatter.formatIpAddress(wifiManager.getDhcpInfo().serverAddress);
    }

    @RequiresPermission("android.permission.ACCESS_WIFI_STATE")
    public static boolean p() {
        WifiManager wifiManager = (WifiManager) g1.a().getSystemService("wifi");
        if (wifiManager == null) {
            return false;
        }
        return wifiManager.isWifiEnabled();
    }

    @RequiresPermission(allOf = {"android.permission.ACCESS_WIFI_STATE", "android.permission.ACCESS_COARSE_LOCATION"})
    public static k q() {
        List<ScanResult> scanResults;
        k kVar = new k();
        if (p() && (scanResults = ((WifiManager) g1.a().getSystemService("wifi")).getScanResults()) != null) {
            kVar.a(scanResults);
        }
        return kVar;
    }

    @RequiresPermission("android.permission.ACCESS_NETWORK_STATE")
    public static boolean r() {
        NetworkInfo f2 = f();
        return f2 != null && f2.isAvailable() && f2.getSubtype() == 13;
    }

    @RequiresPermission("android.permission.ACCESS_NETWORK_STATE")
    public static boolean s() {
        NetworkInfo f2 = f();
        return f2 != null && f2.isAvailable() && f2.getSubtype() == 20;
    }

    @RequiresPermission("android.permission.INTERNET")
    public static boolean t() {
        return u() || c((String) null);
    }

    @RequiresPermission("android.permission.INTERNET")
    public static boolean u() {
        return b("");
    }

    @RequiresPermission("android.permission.INTERNET")
    public static boolean v() {
        return c("");
    }

    @RequiresPermission("android.permission.ACCESS_NETWORK_STATE")
    public static boolean w() {
        NetworkInfo f2 = f();
        return f2 != null && f2.isConnected();
    }

    @RequiresPermission("android.permission.ACCESS_NETWORK_STATE")
    private static boolean x() {
        NetworkInfo networkInfo;
        NetworkInfo.State state;
        ConnectivityManager connectivityManager = (ConnectivityManager) g1.a().getSystemService("connectivity");
        if (connectivityManager == null || (networkInfo = connectivityManager.getNetworkInfo(9)) == null || (state = networkInfo.getState()) == null) {
            return false;
        }
        return state == NetworkInfo.State.CONNECTED || state == NetworkInfo.State.CONNECTING;
    }

    @RequiresPermission("android.permission.ACCESS_NETWORK_STATE")
    public static boolean y() {
        NetworkInfo f2 = f();
        return f2 != null && f2.isAvailable() && f2.getType() == 0;
    }

    @RequiresPermission(allOf = {"android.permission.ACCESS_WIFI_STATE", "android.permission.INTERNET"})
    public static boolean z() {
        return p() && t();
    }

    @RequiresPermission("android.permission.INTERNET")
    public static g1.f<Boolean> b(@NonNull g1.b<Boolean> bVar) {
        if (bVar != null) {
            return i1.a((g1.f) new a(bVar));
        }
        throw new NullPointerException("Argument 'consumer' of type Utils.Consumer<Boolean> (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    @RequiresPermission("android.permission.INTERNET")
    public static g1.f<Boolean> c(String str, @NonNull g1.b<Boolean> bVar) {
        if (bVar != null) {
            return i1.a((g1.f) new b(bVar, str));
        }
        throw new NullPointerException("Argument 'consumer' of type Utils.Consumer<Boolean> (#1 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    @RequiresPermission("android.permission.INTERNET")
    public static void d(g1.b<Boolean> bVar) {
        c("", bVar);
    }

    @RequiresPermission(allOf = {"android.permission.ACCESS_WIFI_STATE", "android.permission.INTERNET"})
    public static g1.f<Boolean> e(@NonNull g1.b<Boolean> bVar) {
        if (bVar != null) {
            return i1.a((g1.f) new d(bVar));
        }
        throw new NullPointerException("Argument 'consumer' of type Utils.Consumer<Boolean> (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public static void f(g1.b<k> bVar) {
        if (bVar != null) {
            i1.a((Runnable) new i(bVar));
        }
    }

    public static g1.f<String> a(boolean z, @NonNull g1.b<String> bVar) {
        if (bVar != null) {
            return i1.a((g1.f) new e(bVar, z));
        }
        throw new NullPointerException("Argument 'consumer' of type Utils.Consumer<String> (#1 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    @RequiresPermission("android.permission.INTERNET")
    public static g1.f b(String str, @NonNull g1.b<Boolean> bVar) {
        if (bVar != null) {
            return i1.a((g1.f) new c(bVar, str));
        }
        throw new NullPointerException("Argument 'consumer' of type Utils.Consumer<Boolean> (#1 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    @RequiresPermission("android.permission.INTERNET")
    public static boolean c(String str) {
        if (TextUtils.isEmpty(str)) {
            str = "223.5.5.5";
        }
        return y0.a(String.format("ping -c 1 %s", str), false).f3652a == 0;
    }

    @RequiresPermission("android.permission.INTERNET")
    public static String a(boolean z) {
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
        } catch (SocketException e2) {
            e2.printStackTrace();
            return "";
        }
    }

    @RequiresPermission("android.permission.INTERNET")
    public static boolean b(String str) {
        if (TextUtils.isEmpty(str)) {
            str = "www.baidu.com";
        }
        try {
            return InetAddress.getByName(str) != null;
        } catch (UnknownHostException e2) {
            e2.printStackTrace();
            return false;
        }
    }

    @RequiresPermission("android.permission.INTERNET")
    public static void c(g1.b<Boolean> bVar) {
        b("", bVar);
    }

    public static void c(j jVar) {
        NetworkChangedReceiver.b().c(jVar);
    }

    @RequiresPermission("android.permission.CHANGE_WIFI_STATE")
    public static void b(boolean z) {
        WifiManager wifiManager = (WifiManager) g1.a().getSystemService("wifi");
        if (wifiManager != null && z != wifiManager.isWifiEnabled()) {
            wifiManager.setWifiEnabled(z);
        }
    }

    @RequiresPermission("android.permission.ACCESS_NETWORK_STATE")
    public static void b(j jVar) {
        NetworkChangedReceiver.b().b(jVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean b(List<ScanResult> list, List<ScanResult> list2) {
        if (list == null && list2 == null) {
            return true;
        }
        if (list == null || list2 == null || list.size() != list2.size()) {
            return false;
        }
        for (int i2 = 0; i2 < list.size(); i2++) {
            if (!a(list.get(i2), list2.get(i2))) {
                return false;
            }
        }
        return true;
    }

    @RequiresPermission("android.permission.INTERNET")
    public static g1.f<String> a(String str, @NonNull g1.b<String> bVar) {
        if (bVar != null) {
            return i1.a((g1.f) new f(bVar, str));
        }
        throw new NullPointerException("Argument 'consumer' of type Utils.Consumer<String> (#1 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    @RequiresPermission("android.permission.INTERNET")
    public static String a(String str) {
        try {
            return InetAddress.getByName(str).getHostAddress();
        } catch (UnknownHostException e2) {
            e2.printStackTrace();
            return "";
        }
    }

    public static boolean a(j jVar) {
        return NetworkChangedReceiver.b().a(jVar);
    }

    @RequiresPermission(allOf = {"android.permission.ACCESS_WIFI_STATE", "android.permission.CHANGE_WIFI_STATE", "android.permission.ACCESS_COARSE_LOCATION"})
    public static void a(g1.b<k> bVar) {
        if (bVar != null) {
            i1.a((Runnable) new g(bVar));
        }
    }

    private static boolean a(ScanResult scanResult, ScanResult scanResult2) {
        return scanResult != null && scanResult2 != null && i1.a((CharSequence) scanResult.BSSID, (CharSequence) scanResult2.BSSID) && i1.a((CharSequence) scanResult.SSID, (CharSequence) scanResult2.SSID) && i1.a((CharSequence) scanResult.capabilities, (CharSequence) scanResult2.capabilities) && scanResult.level == scanResult2.level;
    }
}
