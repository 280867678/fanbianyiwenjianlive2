package com.p232b;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.TrafficStats;
import android.net.wifi.ScanResult;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.provider.Settings;
import android.telephony.CellLocation;
import android.telephony.TelephonyManager;
import android.telephony.cdma.CdmaCellLocation;
import android.telephony.gsm.GsmCellLocation;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.NetworkInterface;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import org.apache.mina.proxy.handlers.socks.SocksProxyConstants;
import org.slf4j.Marker;

/* compiled from: DeviceInfo.java */
/* renamed from: com.b.dh */
/* loaded from: classes.dex */
public final class C2641dh {

    /* renamed from: a */
    static String f13200a = "";

    /* renamed from: b */
    static String f13201b = "";

    /* renamed from: c */
    public static boolean f13202c = false;

    /* renamed from: d */
    static String f13203d = "";

    /* renamed from: e */
    static boolean f13204e = false;

    /* renamed from: f */
    static int f13205f = -1;

    /* renamed from: g */
    static String f13206g = "";

    /* renamed from: h */
    static String f13207h = "";

    /* renamed from: i */
    private static String f13208i = null;

    /* renamed from: j */
    private static boolean f13209j = false;

    /* renamed from: k */
    private static String f13210k = "";

    /* renamed from: l */
    private static String f13211l = "";

    /* renamed from: m */
    private static String f13212m = "";

    /* renamed from: n */
    private static String f13213n = "";

    /* renamed from: o */
    private static String f13214o = "";

    /* renamed from: p */
    private static String f13215p = "";

    /* renamed from: q */
    private static boolean f13216q = false;

    /* renamed from: r */
    private static String f13217r = "";

    /* renamed from: A */
    private static String m11831A(Context context) {
        if (!m11824a(context, C2653do.m11714c("WYW5kcm9pZC5wZXJtaXNzaW9uLlJFQURfUEhPTkVfU1RBVEU="))) {
            return null;
        }
        TelephonyManager E = m11827E(context);
        if (E == null) {
            return "";
        }
        String simOperatorName = E.getSimOperatorName();
        return TextUtils.isEmpty(simOperatorName) ? E.getNetworkOperatorName() : simOperatorName;
    }

    /* renamed from: B */
    private static int m11830B(Context context) {
        ConnectivityManager C;
        NetworkInfo activeNetworkInfo;
        if (context == null || !m11824a(context, C2653do.m11714c("AYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19ORVRXT1JLX1NUQVRF")) || (C = m11829C(context)) == null || (activeNetworkInfo = C.getActiveNetworkInfo()) == null) {
            return -1;
        }
        return activeNetworkInfo.getType();
    }

    /* renamed from: C */
    private static ConnectivityManager m11829C(Context context) {
        return (ConnectivityManager) context.getSystemService("connectivity");
    }

    /* renamed from: D */
    private static int m11828D(Context context) {
        TelephonyManager E;
        if (m11824a(context, C2653do.m11714c("WYW5kcm9pZC5wZXJtaXNzaW9uLlJFQURfUEhPTkVfU1RBVEU=")) && (E = m11827E(context)) != null) {
            return E.getNetworkType();
        }
        return -1;
    }

    /* renamed from: E */
    private static TelephonyManager m11827E(Context context) {
        return (TelephonyManager) context.getSystemService("phone");
    }

    /* renamed from: a */
    public static String m11826a() {
        return f13208i;
    }

    /* renamed from: a */
    public static String m11825a(Context context) {
        try {
            if (!TextUtils.isEmpty(f13203d)) {
                return f13203d;
            }
            C2651dn a = C2658f.m11699a();
            if (!C2684x.m11586b(context, a)) {
                return "";
            }
            Class a2 = C2684x.m11593a(context, a, C2653do.m11714c("WY29tLmFtYXAuYXBpLmFpdW5ldC5OZXRSZXVlc3RQYXJhbQ"));
            if (a2 != null) {
                f13203d = (String) a2.getMethod("getAdiuExtras", new Class[0]).invoke(a2, new Object[0]);
            }
            return f13203d;
        } catch (Throwable th) {
            C2664k.m11672b(th, "dI", "aiuEx");
            return "";
        }
    }

    /* renamed from: a */
    private static List<ScanResult> m11822a(List<ScanResult> list) {
        int size = list.size();
        for (int i = 0; i < size - 1; i++) {
            for (int i2 = 1; i2 < size - i; i2++) {
                int i3 = i2 - 1;
                if (list.get(i3).level > list.get(i2).level) {
                    list.set(i3, list.get(i2));
                    list.set(i2, list.get(i3));
                }
            }
        }
        return list;
    }

    /* renamed from: a */
    public static void m11823a(String str) {
        f13208i = str;
    }

    /* renamed from: a */
    private static boolean m11824a(Context context, String str) {
        return context != null && context.checkCallingOrSelfPermission(str) == 0;
    }

    /* renamed from: b */
    public static String m11820b(final Context context) {
        try {
            if (!TextUtils.isEmpty(f13201b)) {
                return f13201b;
            }
            C2651dn a = C2658f.m11699a();
            if (a == null) {
                return null;
            }
            if (!C2684x.m11586b(context, a)) {
                return "";
            }
            final Class a2 = C2684x.m11593a(context, a, C2653do.m11714c("WY29tLmFtYXAuYXBpLmFpdW5ldC5OZXRSZXVlc3RQYXJhbQ"));
            if (a2 == null) {
                return f13201b;
            }
            String str = (String) a2.getMethod("getADIU", Context.class).invoke(a2, context);
            if (!TextUtils.isEmpty(str)) {
                f13201b = str;
                return str;
            } else if (f13209j) {
                return "";
            } else {
                f13209j = true;
                C2664k.m11670d().submit(new Runnable() { // from class: com.b.dh.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        try {
                            Map map = (Map) a2.getMethod("getGetParams", new Class[0]).invoke(a2, new Object[0]);
                            if (map != null) {
                                String str2 = (String) a2.getMethod("getPostParam", String.class, String.class, String.class, String.class).invoke(a2, C2641dh.m11813h(context), C2641dh.m11799v(context), C2641dh.m11808m(context), C2641dh.m11798w(context));
                                if (!TextUtils.isEmpty(str2)) {
                                    C2539ao.m12470a();
                                    a2.getMethod("parseResult", Context.class, String.class).invoke(a2, context, new String(C2539ao.m12469a(new C2538an(str2.getBytes(), map))));
                                }
                            }
                        } catch (Throwable th) {
                            C2664k.m11672b(th, "dI", "aiun");
                        }
                    }
                });
                return "";
            }
        } catch (Throwable th) {
            C2664k.m11672b(th, "dI", "aiu");
            return "";
        }
    }

    /* renamed from: b */
    public static void m11821b() {
        try {
            if (Build.VERSION.SDK_INT > 14) {
                TrafficStats.class.getDeclaredMethod("setThreadStatsTag", Integer.TYPE).invoke(null, 40964);
            }
        } catch (Throwable th) {
            C2664k.m11672b(th, "dI", "sag");
        }
    }

    /* renamed from: c */
    private static String m11819c() {
        try {
            for (NetworkInterface networkInterface : Collections.list(NetworkInterface.getNetworkInterfaces())) {
                if (networkInterface.getName().equalsIgnoreCase("wlan0")) {
                    byte[] bArr = null;
                    if (Build.VERSION.SDK_INT >= 9) {
                        bArr = networkInterface.getHardwareAddress();
                    }
                    if (bArr == null) {
                        return "";
                    }
                    StringBuilder sb = new StringBuilder();
                    for (byte b : bArr) {
                        String upperCase = Integer.toHexString(b & SocksProxyConstants.NO_ACCEPTABLE_AUTH_METHOD).toUpperCase();
                        if (upperCase.length() == 1) {
                            sb.append("0");
                        }
                        sb.append(upperCase);
                        sb.append(":");
                    }
                    if (sb.length() > 0) {
                        sb.deleteCharAt(sb.length() - 1);
                    }
                    return sb.toString();
                }
            }
            return "";
        } catch (Exception e) {
            C2664k.m11672b(e, "dI", "gMr");
            return "";
        }
    }

    /* renamed from: c */
    public static String m11818c(Context context) {
        try {
            return m11831A(context);
        } catch (Throwable th) {
            th.printStackTrace();
            return "";
        }
    }

    /* renamed from: d */
    public static String m11817d(Context context) {
        try {
            String w = m11798w(context);
            if (w != null && w.length() >= 5) {
                return w.substring(3, 5);
            }
            return "";
        } catch (Throwable th) {
            th.printStackTrace();
            return "";
        }
    }

    /* renamed from: e */
    public static int m11816e(Context context) {
        try {
            return m11828D(context);
        } catch (Throwable th) {
            th.printStackTrace();
            return -1;
        }
    }

    /* renamed from: f */
    public static int m11815f(Context context) {
        try {
            return m11830B(context);
        } catch (Throwable th) {
            th.printStackTrace();
            return -1;
        }
    }

    /* renamed from: g */
    public static String m11814g(Context context) {
        try {
            return m11795z(context);
        } catch (Throwable th) {
            th.printStackTrace();
            return "";
        }
    }

    /* renamed from: h */
    public static String m11813h(Context context) {
        if (f13200a != null && !"".equals(f13200a)) {
            return f13200a;
        }
        if (m11824a(context, "android.permission.WRITE_SETTINGS")) {
            f13200a = Settings.System.getString(context.getContentResolver(), "mqBRboGZkQPcAkyk");
        }
        if (f13200a != null && !"".equals(f13200a)) {
            return f13200a;
        }
        try {
            f13200a = m11796y(context);
        } catch (Throwable unused) {
        }
        String str = f13200a;
        return str == null ? "" : str;
    }

    /* renamed from: i */
    public static String m11812i(Context context) {
        if (!TextUtils.isEmpty(f13211l)) {
            return f13211l;
        }
        if (!m11824a(context, C2653do.m11714c("WYW5kcm9pZC5wZXJtaXNzaW9uLlJFQURfUEhPTkVfU1RBVEU="))) {
            return "";
        }
        if (Build.VERSION.SDK_INT >= 26) {
            return (String) C2653do.m11725a(Build.class, "MZ2V0U2VyaWFs", new Class[0]).invoke(Build.class, new Object[0]);
        }
        if (Build.VERSION.SDK_INT >= 9) {
            f13211l = Build.SERIAL;
        }
        String str = f13211l;
        return str == null ? "" : str;
    }

    /* renamed from: j */
    public static String m11811j(Context context) {
        if (!TextUtils.isEmpty(f13210k)) {
            return f13210k;
        }
        try {
            String string = Settings.Secure.getString(context.getContentResolver(), C2653do.m11714c(new String(C2658f.m11698a(13))));
            f13210k = string;
            return string == null ? "" : f13210k;
        } catch (Throwable unused) {
            return f13210k;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k */
    public static String m11810k(Context context) {
        WifiManager wifiManager;
        if (context == null) {
            return "";
        }
        try {
            return (m11824a(context, C2653do.m11714c("WYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19XSUZJX1NUQVRF")) && (wifiManager = (WifiManager) context.getSystemService("wifi")) != null && wifiManager.isWifiEnabled()) ? wifiManager.getConnectionInfo().getBSSID() : "";
        } catch (Throwable th) {
            C2660h.m11693a(th, "dI", "gcW");
            return "";
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: l */
    public static String m11809l(Context context) {
        StringBuilder sb = new StringBuilder();
        if (context != null) {
            try {
            } catch (Throwable th) {
                C2664k.m11672b(th, "dI", "gWs");
            }
            if (m11824a(context, C2653do.m11714c("WYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19XSUZJX1NUQVRF"))) {
                WifiManager wifiManager = (WifiManager) context.getSystemService("wifi");
                if (wifiManager == null) {
                    return "";
                }
                if (wifiManager.isWifiEnabled()) {
                    List<ScanResult> scanResults = wifiManager.getScanResults();
                    if (!(scanResults == null || scanResults.size() == 0)) {
                        List<ScanResult> a = m11822a(scanResults);
                        boolean z = true;
                        for (int i = 0; i < a.size() && i < 7; i++) {
                            ScanResult scanResult = a.get(i);
                            if (z) {
                                z = false;
                            } else {
                                sb.append(";");
                            }
                            sb.append(scanResult.BSSID);
                        }
                    }
                    return sb.toString();
                }
                return sb.toString();
            }
        }
        return sb.toString();
    }

    /* renamed from: m */
    public static String m11808m(Context context) {
        try {
        } catch (Throwable th) {
            C2664k.m11672b(th, "dI", "gDc");
        }
        if ((f13212m == null || "".equals(f13212m)) && m11824a(context, C2653do.m11714c("WYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19XSUZJX1NUQVRF"))) {
            WifiManager wifiManager = (WifiManager) context.getSystemService("wifi");
            if (wifiManager == null) {
                return "";
            }
            f13212m = wifiManager.getConnectionInfo().getMacAddress();
            if (C2653do.m11714c("YMDI6MDA6MDA6MDA6MDA6MDA").equals(f13212m) || C2653do.m11714c("YMDA6MDA6MDA6MDA6MDA6MDA").equals(f13212m)) {
                f13212m = m11819c();
            }
            return f13212m;
        }
        return f13212m;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: n */
    public static String[] m11807n(Context context) {
        try {
        } catch (Throwable th) {
            C2660h.m11693a(th, "dI", "cf");
        }
        if (m11824a(context, C2653do.m11714c("WYW5kcm9pZC5wZXJtaXNzaW9uLlJFQURfUEhPTkVfU1RBVEU=")) && m11824a(context, C2653do.m11714c("EYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19DT0FSU0VfTE9DQVRJT04="))) {
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
            if (telephonyManager == null) {
                return new String[]{"", ""};
            }
            CellLocation cellLocation = telephonyManager.getCellLocation();
            if (cellLocation instanceof GsmCellLocation) {
                GsmCellLocation gsmCellLocation = (GsmCellLocation) cellLocation;
                int cid = gsmCellLocation.getCid();
                int lac = gsmCellLocation.getLac();
                return new String[]{lac + "||" + cid, "gsm"};
            }
            if (cellLocation instanceof CdmaCellLocation) {
                CdmaCellLocation cdmaCellLocation = (CdmaCellLocation) cellLocation;
                int systemId = cdmaCellLocation.getSystemId();
                int networkId = cdmaCellLocation.getNetworkId();
                int baseStationId = cdmaCellLocation.getBaseStationId();
                return new String[]{systemId + "||" + networkId + "||" + baseStationId, "cdma"};
            }
            return new String[]{"", ""};
        }
        return new String[]{"", ""};
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: o */
    public static String m11806o(Context context) {
        TelephonyManager E;
        try {
            if (!m11824a(context, C2653do.m11714c("WYW5kcm9pZC5wZXJtaXNzaW9uLlJFQURfUEhPTkVfU1RBVEU=")) || (E = m11827E(context)) == null) {
                return "";
            }
            String networkOperator = E.getNetworkOperator();
            if (!TextUtils.isEmpty(networkOperator) && networkOperator.length() >= 3) {
                return networkOperator.substring(0, 3);
            }
            return "";
        } catch (Throwable th) {
            C2664k.m11672b(th, "dI1", "gNC");
            return "";
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: p */
    public static String m11805p(Context context) {
        TelephonyManager E;
        try {
            if (!m11824a(context, C2653do.m11714c("WYW5kcm9pZC5wZXJtaXNzaW9uLlJFQURfUEhPTkVfU1RBVEU=")) || (E = m11827E(context)) == null) {
                return "";
            }
            String networkOperator = E.getNetworkOperator();
            if (!TextUtils.isEmpty(networkOperator) && networkOperator.length() >= 3) {
                return networkOperator.substring(3);
            }
            return "";
        } catch (Throwable th) {
            C2664k.m11672b(th, "dI", "gNC");
            return "";
        }
    }

    /* renamed from: q */
    public static int m11804q(Context context) {
        try {
            return m11828D(context);
        } catch (Throwable th) {
            C2664k.m11672b(th, "dI", "gNT");
            return -1;
        }
    }

    /* renamed from: r */
    public static int m11803r(Context context) {
        try {
            return m11830B(context);
        } catch (Throwable th) {
            C2660h.m11693a(th, "dI", "gAT");
            return -1;
        }
    }

    /* renamed from: s */
    public static NetworkInfo m11802s(Context context) {
        ConnectivityManager C;
        if (m11824a(context, C2653do.m11714c("AYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19ORVRXT1JLX1NUQVRF")) && (C = m11829C(context)) != null) {
            return C.getActiveNetworkInfo();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: t */
    public static String m11801t(Context context) {
        try {
            NetworkInfo s = m11802s(context);
            if (s == null) {
                return null;
            }
            return s.getExtraInfo();
        } catch (Throwable th) {
            C2664k.m11672b(th, "dI", "gne");
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: u */
    public static String m11800u(Context context) {
        StringBuilder sb;
        try {
        } catch (Throwable th) {
            C2664k.m11672b(th, "dI", "gR");
        }
        if (f13213n != null && !"".equals(f13213n)) {
            return f13213n;
        }
        DisplayMetrics displayMetrics = new DisplayMetrics();
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        if (windowManager == null) {
            return "";
        }
        windowManager.getDefaultDisplay().getMetrics(displayMetrics);
        int i = displayMetrics.widthPixels;
        int i2 = displayMetrics.heightPixels;
        if (i2 > i) {
            sb = new StringBuilder();
            sb.append(i);
            sb.append(Marker.ANY_MARKER);
            sb.append(i2);
        } else {
            sb = new StringBuilder();
            sb.append(i2);
            sb.append(Marker.ANY_MARKER);
            sb.append(i);
        }
        f13213n = sb.toString();
        return f13213n;
    }

    /* renamed from: v */
    public static String m11799v(Context context) {
        try {
        } catch (Throwable th) {
            C2664k.m11672b(th, "dI", "gd");
        }
        if ((f13214o == null || "".equals(f13214o)) && m11824a(context, C2653do.m11714c("WYW5kcm9pZC5wZXJtaXNzaW9uLlJFQURfUEhPTkVfU1RBVEU="))) {
            TelephonyManager E = m11827E(context);
            if (E == null) {
                return "";
            }
            Method a = C2653do.m11725a(E.getClass(), "QZ2V0RGV2aWNlSWQ", new Class[0]);
            if (Build.VERSION.SDK_INT >= 26) {
                a = C2653do.m11725a(E.getClass(), "QZ2V0SW1laQ==", new Class[0]);
            }
            if (a != null) {
                f13214o = (String) a.invoke(E, new Object[0]);
            }
            if (f13214o == null) {
                f13214o = "";
            }
            return f13214o;
        }
        return f13214o;
    }

    /* renamed from: w */
    public static String m11798w(Context context) {
        try {
            return m11795z(context);
        } catch (Throwable th) {
            C2660h.m11693a(th, "dI", "gSd");
            return "";
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: x */
    public static String m11797x(Context context) {
        try {
            return m11831A(context);
        } catch (Throwable th) {
            C2664k.m11672b(th, "dI", "gNNa");
            return "";
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:32:0x008a
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:90)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:52)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:44)
        */
    /* renamed from: y */
    private static java.lang.String m11796y(android.content.Context r8) {
        /*
            r0 = 0
            java.lang.String r1 = "android.permission.READ_EXTERNAL_STORAGE"
            boolean r8 = com.p232b.C2653do.m11729a(r8, r1)     // Catch: Throwable -> 0x009c
            if (r8 == 0) goto L_0x008f
            java.lang.String r8 = "mounted"
            java.lang.String r1 = android.os.Environment.getExternalStorageState()     // Catch: Throwable -> 0x009c
            boolean r8 = r8.equals(r1)     // Catch: Throwable -> 0x009c
            if (r8 == 0) goto L_0x008f
            java.io.File r8 = android.os.Environment.getExternalStorageDirectory()     // Catch: Throwable -> 0x009c
            java.lang.String r8 = r8.getAbsolutePath()     // Catch: Throwable -> 0x009c
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: Throwable -> 0x009c
            r1.<init>()     // Catch: Throwable -> 0x009c
            r1.append(r8)     // Catch: Throwable -> 0x009c
            java.lang.String r8 = "/.UTSystemConfig/Global/Alvin2.xml"
            r1.append(r8)     // Catch: Throwable -> 0x009c
            java.lang.String r8 = r1.toString()     // Catch: Throwable -> 0x009c
            java.io.File r1 = new java.io.File     // Catch: Throwable -> 0x009c
            r1.<init>(r8)     // Catch: Throwable -> 0x009c
            org.xmlpull.v1.XmlPullParser r8 = android.util.Xml.newPullParser()     // Catch: Throwable -> 0x009c
            int r2 = r8.getEventType()     // Catch: Throwable -> 0x009c
            java.io.FileInputStream r3 = new java.io.FileInputStream     // Catch: Throwable -> 0x009c
            r3.<init>(r1)     // Catch: Throwable -> 0x009c
            java.lang.String r0 = "utf-8"
            r8.setInput(r3, r0)     // Catch: Throwable -> 0x008d
            r0 = 0
            r1 = 0
        L_0x0047:
            r4 = 1
            if (r4 == r2) goto L_0x0088
            if (r2 == 0) goto L_0x0083
            switch(r2) {
                case 2: goto L_0x005c;
                case 3: goto L_0x005a;
                case 4: goto L_0x0050;
                default: goto L_0x004f;
            }     // Catch: Throwable -> 0x008d
        L_0x004f:
            goto L_0x0083
        L_0x0050:
            if (r1 == 0) goto L_0x0083
            java.lang.String r8 = r8.getText()     // Catch: Throwable -> 0x008d
            r3.close()     // Catch: Throwable -> 0x0059
        L_0x0059:
            return r8
        L_0x005a:
            r1 = 0
            goto L_0x0083
        L_0x005c:
            int r2 = r8.getAttributeCount()     // Catch: Throwable -> 0x008d
            if (r2 <= 0) goto L_0x0083
            int r2 = r8.getAttributeCount()     // Catch: Throwable -> 0x008d
            r5 = r1
            r1 = 0
        L_0x0068:
            if (r1 >= r2) goto L_0x0082
            java.lang.String r6 = r8.getAttributeValue(r1)     // Catch: Throwable -> 0x008d
            java.lang.String r7 = "UTDID2"
            boolean r7 = r7.equals(r6)     // Catch: Throwable -> 0x008d
            if (r7 != 0) goto L_0x007e
            java.lang.String r7 = "UTDID"
            boolean r6 = r7.equals(r6)     // Catch: Throwable -> 0x008d
            if (r6 == 0) goto L_0x007f
        L_0x007e:
            r5 = 1
        L_0x007f:
            int r1 = r1 + 1
            goto L_0x0068
        L_0x0082:
            r1 = r5
        L_0x0083:
            int r2 = r8.next()     // Catch: Throwable -> 0x008d
            goto L_0x0047
        L_0x0088:
            r0 = r3
            goto L_0x008f
        L_0x008a:
            r8 = move-exception
            r0 = r3
            goto L_0x0096
        L_0x008d:
            r0 = r3
            goto L_0x009c
        L_0x008f:
            if (r0 == 0) goto L_0x009f
        L_0x0091:
            r0.close()     // Catch: Throwable -> 0x009f
            goto L_0x009f
        L_0x0095:
            r8 = move-exception
        L_0x0096:
            if (r0 == 0) goto L_0x009b
            r0.close()     // Catch: Throwable -> 0x009b
        L_0x009b:
            throw r8
        L_0x009c:
            if (r0 == 0) goto L_0x009f
            goto L_0x0091
        L_0x009f:
            java.lang.String r8 = ""
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p232b.C2641dh.m11796y(android.content.Context):java.lang.String");
    }

    /* renamed from: z */
    private static String m11795z(Context context) throws InvocationTargetException, IllegalAccessException {
        String str = f13217r;
        if ((str == null || "".equals(str)) && m11824a(context, C2653do.m11714c("WYW5kcm9pZC5wZXJtaXNzaW9uLlJFQURfUEhPTkVfU1RBVEU="))) {
            TelephonyManager E = m11827E(context);
            if (E == null) {
                return "";
            }
            Method a = C2653do.m11725a(E.getClass(), "UZ2V0U3Vic2NyaWJlcklk", new Class[0]);
            if (a != null) {
                f13217r = (String) a.invoke(E, new Object[0]);
            }
            if (f13217r == null) {
                f13217r = "";
            }
            return f13217r;
        }
        return f13217r;
    }
}
