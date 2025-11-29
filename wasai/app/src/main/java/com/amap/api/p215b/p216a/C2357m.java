package com.amap.api.p215b.p216a;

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
/* renamed from: com.amap.api.b.a.m */
/* loaded from: classes.dex */
public class C2357m {

    /* renamed from: a */
    static String f11391a = "";

    /* renamed from: b */
    static String f11392b = "";

    /* renamed from: c */
    public static boolean f11393c = false;

    /* renamed from: d */
    static String f11394d = "";

    /* renamed from: e */
    static boolean f11395e = false;

    /* renamed from: f */
    static int f11396f = -1;

    /* renamed from: g */
    static String f11397g = "";

    /* renamed from: h */
    static String f11398h = "";

    /* renamed from: i */
    private static String f11399i = null;

    /* renamed from: j */
    private static boolean f11400j = false;

    /* renamed from: k */
    private static String f11401k = "";

    /* renamed from: l */
    private static String f11402l = "";

    /* renamed from: m */
    private static String f11403m = "";

    /* renamed from: n */
    private static String f11404n = "";

    /* renamed from: o */
    private static String f11405o = "";

    /* renamed from: p */
    private static String f11406p = "";

    /* renamed from: q */
    private static boolean f11407q = false;

    /* renamed from: r */
    private static String f11408r = "";

    /* renamed from: a */
    public static String m13191a() {
        return f11399i;
    }

    /* renamed from: a */
    public static String m13190a(Context context) {
        try {
            if (!TextUtils.isEmpty(f11394d)) {
                return f11394d;
            }
            C2366r a = C2376z.m13061a();
            if (!C2245ar.m13581a(context, a)) {
                return "";
            }
            Class a2 = C2245ar.m13580a(context, a, C2369s.m13075c("WY29tLmFtYXAuYXBpLmFpdW5ldC5OZXRSZXVlc3RQYXJhbQ"));
            if (a2 != null) {
                f11394d = (String) a2.getMethod("getAdiuExtras", new Class[0]).invoke(a2, new Object[0]);
            }
            return f11394d;
        } catch (Throwable th) {
            C2226ae.m13664c(th, "dI", "aiuEx");
            return "";
        }
    }

    /* renamed from: b */
    public static String m13186b(final Context context) {
        try {
            if (!TextUtils.isEmpty(f11392b)) {
                return f11392b;
            }
            C2366r a = C2376z.m13061a();
            if (a == null) {
                return null;
            }
            if (!C2245ar.m13581a(context, a)) {
                return "";
            }
            final Class a2 = C2245ar.m13580a(context, a, C2369s.m13075c("WY29tLmFtYXAuYXBpLmFpdW5ldC5OZXRSZXVlc3RQYXJhbQ"));
            if (a2 == null) {
                return f11392b;
            }
            String str = (String) a2.getMethod("getADIU", Context.class).invoke(a2, context);
            if (!TextUtils.isEmpty(str)) {
                f11392b = str;
                return str;
            } else if (f11400j) {
                return "";
            } else {
                f11400j = true;
                C2226ae.m13665c().submit(new Runnable() { // from class: com.amap.api.b.a.m.1
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            Map map = (Map) a2.getMethod("getGetParams", new Class[0]).invoke(a2, new Object[0]);
                            if (map != null) {
                                String str2 = (String) a2.getMethod("getPostParam", String.class, String.class, String.class, String.class).invoke(a2, C2357m.m13179h(context), C2357m.m13165v(context), C2357m.m13174m(context), C2357m.m13164w(context));
                                if (!TextUtils.isEmpty(str2)) {
                                    a2.getMethod("parseResult", Context.class, String.class).invoke(a2, context, new String(C2278bh.m13430a().m13429a(new C2277bg(str2.getBytes(), map))));
                                }
                            }
                        } catch (Throwable th) {
                            C2226ae.m13664c(th, "dI", "aiun");
                        }
                    }
                });
                return "";
            }
        } catch (Throwable th) {
            C2226ae.m13664c(th, "dI", "aiu");
            return "";
        }
    }

    /* renamed from: c */
    public static String m13184c(Context context) {
        try {
            return m13197A(context);
        } catch (Throwable th) {
            th.printStackTrace();
            return "";
        }
    }

    /* renamed from: d */
    public static String m13183d(Context context) {
        try {
            return m13194D(context);
        } catch (Throwable th) {
            th.printStackTrace();
            return "";
        }
    }

    /* renamed from: e */
    public static int m13182e(Context context) {
        try {
            return m13193E(context);
        } catch (Throwable th) {
            th.printStackTrace();
            return -1;
        }
    }

    /* renamed from: f */
    public static int m13181f(Context context) {
        try {
            return m13196B(context);
        } catch (Throwable th) {
            th.printStackTrace();
            return -1;
        }
    }

    /* renamed from: g */
    public static String m13180g(Context context) {
        try {
            return m13161z(context);
        } catch (Throwable th) {
            th.printStackTrace();
            return "";
        }
    }

    /* renamed from: b */
    public static void m13187b() {
        try {
            if (Build.VERSION.SDK_INT > 14) {
                TrafficStats.class.getDeclaredMethod("setThreadStatsTag", Integer.TYPE).invoke(null, 40964);
            }
        } catch (Throwable th) {
            C2226ae.m13664c(th, "dI", "sag");
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:32:0x008a
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:90)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:52)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:44)
        */
    /* renamed from: y */
    private static java.lang.String m13162y(android.content.Context r8) {
        /*
            r0 = 0
            java.lang.String r1 = "android.permission.READ_EXTERNAL_STORAGE"
            boolean r8 = com.amap.api.p215b.p216a.C2369s.m13090a(r8, r1)     // Catch: Throwable -> 0x009c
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
        throw new UnsupportedOperationException("Method not decompiled: com.amap.api.p215b.p216a.C2357m.m13162y(android.content.Context):java.lang.String");
    }

    /* renamed from: h */
    public static String m13179h(Context context) {
        if (f11391a != null && !"".equals(f11391a)) {
            return f11391a;
        }
        if (m13189a(context, "android.permission.WRITE_SETTINGS")) {
            f11391a = Settings.System.getString(context.getContentResolver(), "mqBRboGZkQPcAkyk");
        }
        if (f11391a != null && !"".equals(f11391a)) {
            return f11391a;
        }
        try {
            f11391a = m13162y(context);
        } catch (Throwable unused) {
        }
        String str = f11391a;
        return str == null ? "" : str;
    }

    /* renamed from: i */
    public static String m13178i(Context context) {
        if (!TextUtils.isEmpty(f11402l)) {
            return f11402l;
        }
        if (!m13189a(context, C2369s.m13075c("WYW5kcm9pZC5wZXJtaXNzaW9uLlJFQURfUEhPTkVfU1RBVEU="))) {
            return "";
        }
        if (Build.VERSION.SDK_INT >= 26) {
            return (String) C2369s.m13086a(Build.class, "MZ2V0U2VyaWFs", new Class[0]).invoke(Build.class, new Object[0]);
        }
        if (Build.VERSION.SDK_INT >= 9) {
            f11402l = Build.SERIAL;
        }
        String str = f11402l;
        return str == null ? "" : str;
    }

    /* renamed from: j */
    public static String m13177j(Context context) {
        if (!TextUtils.isEmpty(f11401k)) {
            return f11401k;
        }
        try {
            f11401k = Settings.Secure.getString(context.getContentResolver(), C2369s.m13075c(new String(C2376z.m13060a(13))));
            return f11401k == null ? "" : f11401k;
        } catch (Throwable unused) {
            return f11401k;
        }
    }

    /* renamed from: a */
    private static boolean m13189a(Context context, String str) {
        return context != null && context.checkCallingOrSelfPermission(str) == 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k */
    public static String m13176k(Context context) {
        WifiManager wifiManager;
        if (context != null) {
            try {
                if (m13189a(context, C2369s.m13075c("WYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19XSUZJX1NUQVRF")) && (wifiManager = (WifiManager) context.getSystemService("wifi")) != null && wifiManager.isWifiEnabled()) {
                    return wifiManager.getConnectionInfo().getBSSID();
                }
                return "";
            } catch (Throwable th) {
                C2222ab.m13687a(th, "dI", "gcW");
                return "";
            }
        }
        return "";
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: l */
    public static String m13175l(Context context) {
        StringBuilder sb = new StringBuilder();
        if (context != null) {
            try {
            } catch (Throwable th) {
                C2226ae.m13664c(th, "dI", "gWs");
            }
            if (m13189a(context, C2369s.m13075c("WYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19XSUZJX1NUQVRF"))) {
                WifiManager wifiManager = (WifiManager) context.getSystemService("wifi");
                if (wifiManager == null) {
                    return "";
                }
                if (wifiManager.isWifiEnabled()) {
                    List<ScanResult> scanResults = wifiManager.getScanResults();
                    if (!(scanResults == null || scanResults.size() == 0)) {
                        List<ScanResult> a = m13188a(scanResults);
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
    public static String m13174m(Context context) {
        try {
        } catch (Throwable th) {
            C2226ae.m13664c(th, "dI", "gDc");
        }
        if (f11403m != null && !"".equals(f11403m)) {
            return f11403m;
        }
        if (!m13189a(context, C2369s.m13075c("WYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19XSUZJX1NUQVRF"))) {
            return f11403m;
        }
        WifiManager wifiManager = (WifiManager) context.getSystemService("wifi");
        if (wifiManager == null) {
            return "";
        }
        f11403m = wifiManager.getConnectionInfo().getMacAddress();
        if (C2369s.m13075c("YMDI6MDA6MDA6MDA6MDA6MDA").equals(f11403m) || C2369s.m13075c("YMDA6MDA6MDA6MDA6MDA6MDA").equals(f11403m)) {
            f11403m = m13185c();
        }
        return f11403m;
    }

    /* renamed from: c */
    private static String m13185c() {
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
            C2226ae.m13664c(e, "dI", "gMr");
            return "";
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: n */
    public static String[] m13173n(Context context) {
        try {
        } catch (Throwable th) {
            C2222ab.m13687a(th, "dI", "cf");
        }
        if (m13189a(context, C2369s.m13075c("WYW5kcm9pZC5wZXJtaXNzaW9uLlJFQURfUEhPTkVfU1RBVEU=")) && m13189a(context, C2369s.m13075c("EYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19DT0FSU0VfTE9DQVRJT04="))) {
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
    public static String m13172o(Context context) {
        TelephonyManager F;
        try {
            if (!m13189a(context, C2369s.m13075c("WYW5kcm9pZC5wZXJtaXNzaW9uLlJFQURfUEhPTkVfU1RBVEU=")) || (F = m13192F(context)) == null) {
                return "";
            }
            String networkOperator = F.getNetworkOperator();
            if (!TextUtils.isEmpty(networkOperator) && networkOperator.length() >= 3) {
                return networkOperator.substring(0, 3);
            }
            return "";
        } catch (Throwable th) {
            C2226ae.m13664c(th, "dI1", "gNC");
            return "";
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: p */
    public static String m13171p(Context context) {
        TelephonyManager F;
        try {
            if (!m13189a(context, C2369s.m13075c("WYW5kcm9pZC5wZXJtaXNzaW9uLlJFQURfUEhPTkVfU1RBVEU=")) || (F = m13192F(context)) == null) {
                return "";
            }
            String networkOperator = F.getNetworkOperator();
            if (!TextUtils.isEmpty(networkOperator) && networkOperator.length() >= 3) {
                return networkOperator.substring(3);
            }
            return "";
        } catch (Throwable th) {
            C2226ae.m13664c(th, "dI", "gNC");
            return "";
        }
    }

    /* renamed from: q */
    public static int m13170q(Context context) {
        try {
            return m13193E(context);
        } catch (Throwable th) {
            C2226ae.m13664c(th, "dI", "gNT");
            return -1;
        }
    }

    /* renamed from: r */
    public static int m13169r(Context context) {
        try {
            return m13196B(context);
        } catch (Throwable th) {
            C2222ab.m13687a(th, "dI", "gAT");
            return -1;
        }
    }

    /* renamed from: s */
    public static NetworkInfo m13168s(Context context) {
        ConnectivityManager C;
        if (m13189a(context, C2369s.m13075c("AYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19ORVRXT1JLX1NUQVRF")) && (C = m13195C(context)) != null) {
            return C.getActiveNetworkInfo();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: t */
    public static String m13167t(Context context) {
        try {
            NetworkInfo s = m13168s(context);
            if (s == null) {
                return null;
            }
            return s.getExtraInfo();
        } catch (Throwable th) {
            C2226ae.m13664c(th, "dI", "gne");
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: u */
    public static String m13166u(Context context) {
        StringBuilder sb;
        try {
        } catch (Throwable th) {
            C2226ae.m13664c(th, "dI", "gR");
        }
        if (f11404n != null && !"".equals(f11404n)) {
            return f11404n;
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
        f11404n = sb.toString();
        return f11404n;
    }

    /* renamed from: v */
    public static String m13165v(Context context) {
        try {
        } catch (Throwable th) {
            C2226ae.m13664c(th, "dI", "gd");
        }
        if (f11405o != null && !"".equals(f11405o)) {
            return f11405o;
        }
        if (!m13189a(context, C2369s.m13075c("WYW5kcm9pZC5wZXJtaXNzaW9uLlJFQURfUEhPTkVfU1RBVEU="))) {
            return f11405o;
        }
        TelephonyManager F = m13192F(context);
        if (F == null) {
            return "";
        }
        Method a = C2369s.m13086a(F.getClass(), "QZ2V0RGV2aWNlSWQ", new Class[0]);
        if (Build.VERSION.SDK_INT >= 26) {
            a = C2369s.m13086a(F.getClass(), "QZ2V0SW1laQ==", new Class[0]);
        }
        if (a != null) {
            f11405o = (String) a.invoke(F, new Object[0]);
        }
        if (f11405o == null) {
            f11405o = "";
        }
        return f11405o;
    }

    /* renamed from: w */
    public static String m13164w(Context context) {
        try {
            return m13161z(context);
        } catch (Throwable th) {
            C2222ab.m13687a(th, "dI", "gSd");
            return "";
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: x */
    public static String m13163x(Context context) {
        try {
            return m13197A(context);
        } catch (Throwable th) {
            C2226ae.m13664c(th, "dI", "gNNa");
            return "";
        }
    }

    /* renamed from: z */
    private static String m13161z(Context context) throws InvocationTargetException, IllegalAccessException {
        String str = f11408r;
        if (str != null && !"".equals(str)) {
            return f11408r;
        }
        if (!m13189a(context, C2369s.m13075c("WYW5kcm9pZC5wZXJtaXNzaW9uLlJFQURfUEhPTkVfU1RBVEU="))) {
            return f11408r;
        }
        TelephonyManager F = m13192F(context);
        if (F == null) {
            return "";
        }
        Method a = C2369s.m13086a(F.getClass(), "UZ2V0U3Vic2NyaWJlcklk", new Class[0]);
        if (a != null) {
            f11408r = (String) a.invoke(F, new Object[0]);
        }
        if (f11408r == null) {
            f11408r = "";
        }
        return f11408r;
    }

    /* renamed from: A */
    private static String m13197A(Context context) {
        if (!m13189a(context, C2369s.m13075c("WYW5kcm9pZC5wZXJtaXNzaW9uLlJFQURfUEhPTkVfU1RBVEU="))) {
            return null;
        }
        TelephonyManager F = m13192F(context);
        if (F == null) {
            return "";
        }
        String simOperatorName = F.getSimOperatorName();
        return TextUtils.isEmpty(simOperatorName) ? F.getNetworkOperatorName() : simOperatorName;
    }

    /* renamed from: B */
    private static int m13196B(Context context) {
        ConnectivityManager C;
        NetworkInfo activeNetworkInfo;
        if (context == null || !m13189a(context, C2369s.m13075c("AYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19ORVRXT1JLX1NUQVRF")) || (C = m13195C(context)) == null || (activeNetworkInfo = C.getActiveNetworkInfo()) == null) {
            return -1;
        }
        return activeNetworkInfo.getType();
    }

    /* renamed from: C */
    private static ConnectivityManager m13195C(Context context) {
        return (ConnectivityManager) context.getSystemService("connectivity");
    }

    /* renamed from: D */
    private static String m13194D(Context context) {
        String w = m13164w(context);
        if (w == null || w.length() < 5) {
            return "";
        }
        return w.substring(3, 5);
    }

    /* renamed from: E */
    private static int m13193E(Context context) {
        TelephonyManager F;
        if (m13189a(context, C2369s.m13075c("WYW5kcm9pZC5wZXJtaXNzaW9uLlJFQURfUEhPTkVfU1RBVEU=")) && (F = m13192F(context)) != null) {
            return F.getNetworkType();
        }
        return -1;
    }

    /* renamed from: F */
    private static TelephonyManager m13192F(Context context) {
        return (TelephonyManager) context.getSystemService("phone");
    }

    /* renamed from: a */
    private static List<ScanResult> m13188a(List<ScanResult> list) {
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
}
