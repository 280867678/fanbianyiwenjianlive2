package com.blankj.utilcode.util;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.support.annotation.RequiresPermission;
import com.bumptech.glide.manager.DefaultConnectivityMonitorFactory;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Set;
import p067e.blankj.utilcode.util.LogUtils;

/* loaded from: classes.dex */
public final class NetworkUtils {

    /* loaded from: classes.dex */
    public static final class NetworkChangedReceiver extends BroadcastReceiver {

        /* renamed from: a */
        public NetworkType f311a;

        /* renamed from: b */
        public Set<AbstractC0581a> f312b = new HashSet();

        /* renamed from: com.blankj.utilcode.util.NetworkUtils$NetworkChangedReceiver$a */
        /* loaded from: classes.dex */
        public class RunnableC0577a implements Runnable {

            /* renamed from: b */
            public final /* synthetic */ AbstractC0581a f313b;

            public RunnableC0577a(AbstractC0581a aVar) {
                this.f313b = aVar;
            }

            @Override // java.lang.Runnable
            @SuppressLint({"MissingPermission"})
            public void run() {
                int size = NetworkChangedReceiver.this.f312b.size();
                NetworkChangedReceiver.this.f312b.add(this.f313b);
                if (size == 0 && NetworkChangedReceiver.this.f312b.size() == 1) {
                    NetworkChangedReceiver.this.f311a = NetworkUtils.m21365b();
                    Utils.m21318c().registerReceiver(NetworkChangedReceiver.m21357b(), new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
                }
            }
        }

        /* renamed from: com.blankj.utilcode.util.NetworkUtils$NetworkChangedReceiver$b */
        /* loaded from: classes.dex */
        public class RunnableC0578b implements Runnable {

            /* renamed from: b */
            public final /* synthetic */ AbstractC0581a f315b;

            public RunnableC0578b(AbstractC0581a aVar) {
                this.f315b = aVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                int size = NetworkChangedReceiver.this.f312b.size();
                NetworkChangedReceiver.this.f312b.remove(this.f315b);
                if (size == 1 && NetworkChangedReceiver.this.f312b.size() == 0) {
                    Utils.m21318c().unregisterReceiver(NetworkChangedReceiver.m21357b());
                }
            }
        }

        /* renamed from: com.blankj.utilcode.util.NetworkUtils$NetworkChangedReceiver$c */
        /* loaded from: classes.dex */
        public class RunnableC0579c implements Runnable {
            public RunnableC0579c() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NetworkType b = NetworkUtils.m21365b();
                if (NetworkChangedReceiver.this.f311a != b) {
                    LogUtils.m10312a(b);
                    NetworkChangedReceiver.this.f311a = b;
                    if (b == NetworkType.NETWORK_NO) {
                        for (AbstractC0581a aVar : NetworkChangedReceiver.this.f312b) {
                            aVar.m21354a();
                        }
                        return;
                    }
                    for (AbstractC0581a aVar2 : NetworkChangedReceiver.this.f312b) {
                        aVar2.m21353a(b);
                    }
                }
            }
        }

        /* renamed from: com.blankj.utilcode.util.NetworkUtils$NetworkChangedReceiver$d */
        /* loaded from: classes.dex */
        public static class C0580d {

            /* renamed from: a */
            public static final NetworkChangedReceiver f318a = new NetworkChangedReceiver();
        }

        @Override // android.content.BroadcastReceiver
        @SuppressLint({"MissingPermission"})
        public void onReceive(Context context, Intent intent) {
            if ("android.net.conn.CONNECTIVITY_CHANGE".equals(intent.getAction())) {
                Utils.m21320a(new RunnableC0579c(), 1000L);
            }
        }

        public void registerListener(AbstractC0581a aVar) {
            if (aVar != null) {
                Utils.m21321a(new RunnableC0577a(aVar));
            }
        }

        public void unregisterListener(AbstractC0581a aVar) {
            if (aVar != null) {
                Utils.m21321a(new RunnableC0578b(aVar));
            }
        }

        /* renamed from: b */
        public static NetworkChangedReceiver m21357b() {
            return C0580d.f318a;
        }
    }

    /* loaded from: classes.dex */
    public enum NetworkType {
        NETWORK_ETHERNET,
        NETWORK_WIFI,
        NETWORK_4G,
        NETWORK_3G,
        NETWORK_2G,
        NETWORK_UNKNOWN,
        NETWORK_NO
    }

    /* renamed from: com.blankj.utilcode.util.NetworkUtils$a */
    /* loaded from: classes.dex */
    public interface AbstractC0581a {
        /* renamed from: a */
        void m21354a();

        /* renamed from: a */
        void m21353a(NetworkType networkType);
    }

    @RequiresPermission(DefaultConnectivityMonitorFactory.NETWORK_PERMISSION)
    /* renamed from: a */
    public static NetworkInfo m21367a() {
        ConnectivityManager connectivityManager = (ConnectivityManager) Utils.m21318c().getSystemService("connectivity");
        if (connectivityManager == null) {
            return null;
        }
        return connectivityManager.getActiveNetworkInfo();
    }

    @RequiresPermission(DefaultConnectivityMonitorFactory.NETWORK_PERMISSION)
    /* renamed from: b */
    public static NetworkType m21365b() {
        if (m21363d()) {
            return NetworkType.NETWORK_ETHERNET;
        }
        NetworkInfo a = m21367a();
        if (a == null || !a.isAvailable()) {
            return NetworkType.NETWORK_NO;
        }
        if (a.getType() == 1) {
            return NetworkType.NETWORK_WIFI;
        }
        if (a.getType() != 0) {
            return NetworkType.NETWORK_UNKNOWN;
        }
        switch (a.getSubtype()) {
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
                String subtypeName = a.getSubtypeName();
                if (subtypeName.equalsIgnoreCase("TD-SCDMA") || subtypeName.equalsIgnoreCase("WCDMA") || subtypeName.equalsIgnoreCase("CDMA2000")) {
                    return NetworkType.NETWORK_3G;
                }
                return NetworkType.NETWORK_UNKNOWN;
        }
    }

    @RequiresPermission(DefaultConnectivityMonitorFactory.NETWORK_PERMISSION)
    /* renamed from: c */
    public static boolean m21364c() {
        NetworkInfo a = m21367a();
        return a != null && a.isConnected();
    }

    @RequiresPermission(DefaultConnectivityMonitorFactory.NETWORK_PERMISSION)
    /* renamed from: d */
    public static boolean m21363d() {
        NetworkInfo networkInfo;
        NetworkInfo.State state;
        ConnectivityManager connectivityManager = (ConnectivityManager) Utils.m21318c().getSystemService("connectivity");
        if (connectivityManager == null || (networkInfo = connectivityManager.getNetworkInfo(9)) == null || (state = networkInfo.getState()) == null) {
            return false;
        }
        return state == NetworkInfo.State.CONNECTED || state == NetworkInfo.State.CONNECTING;
    }

    @RequiresPermission(DefaultConnectivityMonitorFactory.NETWORK_PERMISSION)
    /* renamed from: e */
    public static boolean m21362e() {
        NetworkInfo a = m21367a();
        return a != null && a.isAvailable() && a.getType() == 0;
    }

    @RequiresPermission(DefaultConnectivityMonitorFactory.NETWORK_PERMISSION)
    /* renamed from: f */
    public static boolean m21361f() {
        NetworkInfo activeNetworkInfo;
        ConnectivityManager connectivityManager = (ConnectivityManager) Utils.m21318c().getSystemService("connectivity");
        return (connectivityManager == null || (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) == null || activeNetworkInfo.getType() != 1) ? false : true;
    }

    public static void registerNetworkStatusChangedListener(AbstractC0581a aVar) {
        NetworkChangedReceiver.m21357b().registerListener(aVar);
    }

    public static void unregisterNetworkStatusChangedListener(AbstractC0581a aVar) {
        NetworkChangedReceiver.m21357b().unregisterListener(aVar);
    }

    @RequiresPermission("android.permission.INTERNET")
    /* renamed from: a */
    public static String m21366a(boolean z) {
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
}
