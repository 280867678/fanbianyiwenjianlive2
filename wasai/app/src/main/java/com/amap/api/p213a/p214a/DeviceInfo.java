package com.amap.api.p213a.p214a;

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

/* renamed from: com.amap.api.a.a.ge */
/* loaded from: classes.dex */
public class DeviceInfo {

    /* renamed from: a */
    static String f9902a = "";

    /* renamed from: b */
    static String f9903b = "";

    /* renamed from: c */
    public static boolean f9904c = false;

    /* renamed from: d */
    static String f9905d = "";

    /* renamed from: e */
    static boolean f9906e = false;

    /* renamed from: f */
    static int f9907f = -1;

    /* renamed from: g */
    static String f9908g = "";

    /* renamed from: h */
    static String f9909h = "";

    /* renamed from: i */
    private static String f9910i = null;

    /* renamed from: j */
    private static boolean f9911j = false;

    /* renamed from: k */
    private static String f9912k = "";

    /* renamed from: l */
    private static String f9913l = "";

    /* renamed from: m */
    private static String f9914m = "";

    /* renamed from: n */
    private static String f9915n = "";

    /* renamed from: o */
    private static String f9916o = "";

    /* renamed from: p */
    private static String f9917p = "";

    /* renamed from: q */
    private static boolean f9918q = false;

    /* renamed from: r */
    private static String f9919r = "";

    /* renamed from: a */
    public static String m15007a() {
        return f9910i;
    }

    /* renamed from: a */
    public static String m15006a(Context context) {
        try {
            if (!TextUtils.isEmpty(f9905d)) {
                return f9905d;
            }
            SDKInfo a = ConstConfig.m14852a();
            if (!InstanceFactory.m14704a(context, a)) {
                return "";
            }
            Class a2 = InstanceFactory.m14703a(context, a, C2109gm.m14871c("WY29tLmFtYXAuYXBpLmFpdW5ldC5OZXRSZXVlc3RQYXJhbQ"));
            if (a2 != null) {
                f9905d = (String) a2.getMethod("getAdiuExtras", new Class[0]).invoke(a2, new Object[0]);
            }
            return f9905d;
        } catch (Throwable th) {
            SDKLogHandler.m14807c(th, "dI", "aiuEx");
            return "";
        }
    }

    /* renamed from: b */
    public static String m15002b(final Context context) {
        try {
            if (!TextUtils.isEmpty(f9903b)) {
                return f9903b;
            }
            SDKInfo a = ConstConfig.m14852a();
            if (a == null) {
                return null;
            }
            if (!InstanceFactory.m14704a(context, a)) {
                return "";
            }
            final Class a2 = InstanceFactory.m14703a(context, a, C2109gm.m14871c("WY29tLmFtYXAuYXBpLmFpdW5ldC5OZXRSZXVlc3RQYXJhbQ"));
            if (a2 == null) {
                return f9903b;
            }
            String str = (String) a2.getMethod("getADIU", Context.class).invoke(a2, context);
            if (!TextUtils.isEmpty(str)) {
                f9903b = str;
                return str;
            } else if (f9911j) {
                return "";
            } else {
                f9911j = true;
                SDKLogHandler.m14806d().submit(new Runnable() { // from class: com.amap.api.a.a.ge.1
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            Map map = (Map) a2.getMethod("getGetParams", new Class[0]).invoke(a2, new Object[0]);
                            if (map != null) {
                                String str2 = (String) a2.getMethod("getPostParam", String.class, String.class, String.class, String.class).invoke(a2, DeviceInfo.m14995h(context), DeviceInfo.m14981v(context), DeviceInfo.m14990m(context), DeviceInfo.m14980w(context));
                                if (!TextUtils.isEmpty(str2)) {
                                    a2.getMethod("parseResult", Context.class, String.class).invoke(a2, context, new String(BaseNetManager.m14428a().m14427a(new ADIURequest(str2.getBytes(), map))));
                                }
                            }
                        } catch (Throwable th) {
                            SDKLogHandler.m14807c(th, "dI", "aiun");
                        }
                    }
                });
                return "";
            }
        } catch (Throwable th) {
            SDKLogHandler.m14807c(th, "dI", "aiu");
            return "";
        }
    }

    /* renamed from: c */
    public static String m15000c(Context context) {
        try {
            return m15013A(context);
        } catch (Throwable th) {
            th.printStackTrace();
            return "";
        }
    }

    /* renamed from: d */
    public static String m14999d(Context context) {
        try {
            return m15010D(context);
        } catch (Throwable th) {
            th.printStackTrace();
            return "";
        }
    }

    /* renamed from: e */
    public static int m14998e(Context context) {
        try {
            return m15009E(context);
        } catch (Throwable th) {
            th.printStackTrace();
            return -1;
        }
    }

    /* renamed from: f */
    public static int m14997f(Context context) {
        try {
            return m15012B(context);
        } catch (Throwable th) {
            th.printStackTrace();
            return -1;
        }
    }

    /* renamed from: g */
    public static String m14996g(Context context) {
        try {
            return m14977z(context);
        } catch (Throwable th) {
            th.printStackTrace();
            return "";
        }
    }

    /* renamed from: b */
    public static void m15003b() {
        try {
            if (Build.VERSION.SDK_INT > 14) {
                TrafficStats.class.getDeclaredMethod("setThreadStatsTag", Integer.TYPE).invoke(null, 40964);
            }
        } catch (Throwable th) {
            SDKLogHandler.m14807c(th, "dI", "sag");
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:32:0x008a
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:90)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:52)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:44)
        */
    /* renamed from: y */
    private static java.lang.String m14978y(android.content.Context r8) {
        /*
            r0 = 0
            java.lang.String r1 = "android.permission.READ_EXTERNAL_STORAGE"
            boolean r8 = com.amap.api.p213a.p214a.C2109gm.m14887a(r8, r1)     // Catch: Throwable -> 0x009c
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
        throw new UnsupportedOperationException("Method not decompiled: com.amap.api.p213a.p214a.DeviceInfo.m14978y(android.content.Context):java.lang.String");
    }

    /* renamed from: h */
    public static String m14995h(Context context) {
        if (f9902a != null && !"".equals(f9902a)) {
            return f9902a;
        }
        if (m15005a(context, "android.permission.WRITE_SETTINGS")) {
            f9902a = Settings.System.getString(context.getContentResolver(), "mqBRboGZkQPcAkyk");
        }
        if (f9902a != null && !"".equals(f9902a)) {
            return f9902a;
        }
        try {
            f9902a = m14978y(context);
        } catch (Throwable unused) {
        }
        String str = f9902a;
        return str == null ? "" : str;
    }

    /* renamed from: i */
    public static String m14994i(Context context) {
        if (!TextUtils.isEmpty(f9913l)) {
            return f9913l;
        }
        if (!m15005a(context, C2109gm.m14871c("WYW5kcm9pZC5wZXJtaXNzaW9uLlJFQURfUEhPTkVfU1RBVEU="))) {
            return "";
        }
        if (Build.VERSION.SDK_INT >= 26) {
            return (String) C2109gm.m14883a(Build.class, "MZ2V0U2VyaWFs", new Class[0]).invoke(Build.class, new Object[0]);
        }
        if (Build.VERSION.SDK_INT >= 9) {
            f9913l = Build.SERIAL;
        }
        String str = f9913l;
        return str == null ? "" : str;
    }

    /* renamed from: j */
    public static String m14993j(Context context) {
        if (!TextUtils.isEmpty(f9912k)) {
            return f9912k;
        }
        try {
            f9912k = Settings.Secure.getString(context.getContentResolver(), C2109gm.m14871c(new String(ConstConfig.m14851a(13))));
            return f9912k == null ? "" : f9912k;
        } catch (Throwable unused) {
            return f9912k;
        }
    }

    /* renamed from: a */
    private static boolean m15005a(Context context, String str) {
        return context != null && context.checkCallingOrSelfPermission(str) == 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k */
    public static String m14992k(Context context) {
        WifiManager wifiManager;
        if (context != null) {
            try {
                if (m15005a(context, C2109gm.m14871c("WYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19XSUZJX1NUQVRF")) && (wifiManager = (WifiManager) context.getSystemService("wifi")) != null && wifiManager.isWifiEnabled()) {
                    return wifiManager.getConnectionInfo().getBSSID();
                }
                return "";
            } catch (Throwable th) {
                BasicLogHandler.m14831a(th, "dI", "gcW");
                return "";
            }
        }
        return "";
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: l */
    public static String m14991l(Context context) {
        StringBuilder sb = new StringBuilder();
        if (context != null) {
            try {
            } catch (Throwable th) {
                SDKLogHandler.m14807c(th, "dI", "gWs");
            }
            if (m15005a(context, C2109gm.m14871c("WYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19XSUZJX1NUQVRF"))) {
                WifiManager wifiManager = (WifiManager) context.getSystemService("wifi");
                if (wifiManager == null) {
                    return "";
                }
                if (wifiManager.isWifiEnabled()) {
                    List<ScanResult> scanResults = wifiManager.getScanResults();
                    if (!(scanResults == null || scanResults.size() == 0)) {
                        List<ScanResult> a = m15004a(scanResults);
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
    public static String m14990m(Context context) {
        try {
        } catch (Throwable th) {
            SDKLogHandler.m14807c(th, "dI", "gDc");
        }
        if (f9914m != null && !"".equals(f9914m)) {
            return f9914m;
        }
        if (!m15005a(context, C2109gm.m14871c("WYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19XSUZJX1NUQVRF"))) {
            return f9914m;
        }
        WifiManager wifiManager = (WifiManager) context.getSystemService("wifi");
        if (wifiManager == null) {
            return "";
        }
        f9914m = wifiManager.getConnectionInfo().getMacAddress();
        if (C2109gm.m14871c("YMDI6MDA6MDA6MDA6MDA6MDA").equals(f9914m) || C2109gm.m14871c("YMDA6MDA6MDA6MDA6MDA6MDA").equals(f9914m)) {
            f9914m = m15001c();
        }
        return f9914m;
    }

    /* renamed from: c */
    private static String m15001c() {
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
            SDKLogHandler.m14807c(e, "dI", "gMr");
            return "";
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: n */
    public static String[] m14989n(Context context) {
        try {
        } catch (Throwable th) {
            BasicLogHandler.m14831a(th, "dI", "cf");
        }
        if (m15005a(context, C2109gm.m14871c("WYW5kcm9pZC5wZXJtaXNzaW9uLlJFQURfUEhPTkVfU1RBVEU=")) && m15005a(context, C2109gm.m14871c("EYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19DT0FSU0VfTE9DQVRJT04="))) {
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
    public static String m14988o(Context context) {
        TelephonyManager F;
        try {
            if (!m15005a(context, C2109gm.m14871c("WYW5kcm9pZC5wZXJtaXNzaW9uLlJFQURfUEhPTkVfU1RBVEU=")) || (F = m15008F(context)) == null) {
                return "";
            }
            String networkOperator = F.getNetworkOperator();
            if (!TextUtils.isEmpty(networkOperator) && networkOperator.length() >= 3) {
                return networkOperator.substring(0, 3);
            }
            return "";
        } catch (Throwable th) {
            SDKLogHandler.m14807c(th, "dI1", "gNC");
            return "";
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: p */
    public static String m14987p(Context context) {
        TelephonyManager F;
        try {
            if (!m15005a(context, C2109gm.m14871c("WYW5kcm9pZC5wZXJtaXNzaW9uLlJFQURfUEhPTkVfU1RBVEU=")) || (F = m15008F(context)) == null) {
                return "";
            }
            String networkOperator = F.getNetworkOperator();
            if (!TextUtils.isEmpty(networkOperator) && networkOperator.length() >= 3) {
                return networkOperator.substring(3);
            }
            return "";
        } catch (Throwable th) {
            SDKLogHandler.m14807c(th, "dI", "gNC");
            return "";
        }
    }

    /* renamed from: q */
    public static int m14986q(Context context) {
        try {
            return m15009E(context);
        } catch (Throwable th) {
            SDKLogHandler.m14807c(th, "dI", "gNT");
            return -1;
        }
    }

    /* renamed from: r */
    public static int m14985r(Context context) {
        try {
            return m15012B(context);
        } catch (Throwable th) {
            BasicLogHandler.m14831a(th, "dI", "gAT");
            return -1;
        }
    }

    /* renamed from: s */
    public static NetworkInfo m14984s(Context context) {
        ConnectivityManager C;
        if (m15005a(context, C2109gm.m14871c("AYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19ORVRXT1JLX1NUQVRF")) && (C = m15011C(context)) != null) {
            return C.getActiveNetworkInfo();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: t */
    public static String m14983t(Context context) {
        try {
            NetworkInfo s = m14984s(context);
            if (s == null) {
                return null;
            }
            return s.getExtraInfo();
        } catch (Throwable th) {
            SDKLogHandler.m14807c(th, "dI", "gne");
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: u */
    public static String m14982u(Context context) {
        StringBuilder sb;
        try {
        } catch (Throwable th) {
            SDKLogHandler.m14807c(th, "dI", "gR");
        }
        if (f9915n != null && !"".equals(f9915n)) {
            return f9915n;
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
        f9915n = sb.toString();
        return f9915n;
    }

    /* renamed from: v */
    public static String m14981v(Context context) {
        try {
        } catch (Throwable th) {
            SDKLogHandler.m14807c(th, "dI", "gd");
        }
        if (f9916o != null && !"".equals(f9916o)) {
            return f9916o;
        }
        if (!m15005a(context, C2109gm.m14871c("WYW5kcm9pZC5wZXJtaXNzaW9uLlJFQURfUEhPTkVfU1RBVEU="))) {
            return f9916o;
        }
        TelephonyManager F = m15008F(context);
        if (F == null) {
            return "";
        }
        Method a = C2109gm.m14883a(F.getClass(), "QZ2V0RGV2aWNlSWQ", new Class[0]);
        if (Build.VERSION.SDK_INT >= 26) {
            a = C2109gm.m14883a(F.getClass(), "QZ2V0SW1laQ==", new Class[0]);
        }
        if (a != null) {
            f9916o = (String) a.invoke(F, new Object[0]);
        }
        if (f9916o == null) {
            f9916o = "";
        }
        return f9916o;
    }

    /* renamed from: w */
    public static String m14980w(Context context) {
        try {
            return m14977z(context);
        } catch (Throwable th) {
            BasicLogHandler.m14831a(th, "dI", "gSd");
            return "";
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: x */
    public static String m14979x(Context context) {
        try {
            return m15013A(context);
        } catch (Throwable th) {
            SDKLogHandler.m14807c(th, "dI", "gNNa");
            return "";
        }
    }

    /* renamed from: z */
    private static String m14977z(Context context) throws InvocationTargetException, IllegalAccessException {
        String str = f9919r;
        if (str != null && !"".equals(str)) {
            return f9919r;
        }
        if (!m15005a(context, C2109gm.m14871c("WYW5kcm9pZC5wZXJtaXNzaW9uLlJFQURfUEhPTkVfU1RBVEU="))) {
            return f9919r;
        }
        TelephonyManager F = m15008F(context);
        if (F == null) {
            return "";
        }
        Method a = C2109gm.m14883a(F.getClass(), "UZ2V0U3Vic2NyaWJlcklk", new Class[0]);
        if (a != null) {
            f9919r = (String) a.invoke(F, new Object[0]);
        }
        if (f9919r == null) {
            f9919r = "";
        }
        return f9919r;
    }

    /* renamed from: A */
    private static String m15013A(Context context) {
        if (!m15005a(context, C2109gm.m14871c("WYW5kcm9pZC5wZXJtaXNzaW9uLlJFQURfUEhPTkVfU1RBVEU="))) {
            return null;
        }
        TelephonyManager F = m15008F(context);
        if (F == null) {
            return "";
        }
        String simOperatorName = F.getSimOperatorName();
        return TextUtils.isEmpty(simOperatorName) ? F.getNetworkOperatorName() : simOperatorName;
    }

    /* renamed from: B */
    private static int m15012B(Context context) {
        ConnectivityManager C;
        NetworkInfo activeNetworkInfo;
        if (context == null || !m15005a(context, C2109gm.m14871c("AYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19ORVRXT1JLX1NUQVRF")) || (C = m15011C(context)) == null || (activeNetworkInfo = C.getActiveNetworkInfo()) == null) {
            return -1;
        }
        return activeNetworkInfo.getType();
    }

    /* renamed from: C */
    private static ConnectivityManager m15011C(Context context) {
        return (ConnectivityManager) context.getSystemService("connectivity");
    }

    /* renamed from: D */
    private static String m15010D(Context context) {
        String w = m14980w(context);
        if (w == null || w.length() < 5) {
            return "";
        }
        return w.substring(3, 5);
    }

    /* renamed from: E */
    private static int m15009E(Context context) {
        TelephonyManager F;
        if (m15005a(context, C2109gm.m14871c("WYW5kcm9pZC5wZXJtaXNzaW9uLlJFQURfUEhPTkVfU1RBVEU=")) && (F = m15008F(context)) != null) {
            return F.getNetworkType();
        }
        return -1;
    }

    /* renamed from: F */
    private static TelephonyManager m15008F(Context context) {
        return (TelephonyManager) context.getSystemService("phone");
    }

    /* renamed from: a */
    private static List<ScanResult> m15004a(List<ScanResult> list) {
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
