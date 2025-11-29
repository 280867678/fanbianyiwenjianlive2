package com.pgl.sys.ces.a;

import android.content.Context;
import android.net.wifi.ScanResult;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import com.pgl.sys.ces.out.ISdkLite;
import d.i.a.b.d;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class f {

    /* loaded from: classes.dex */
    static class a implements Comparator<Object> {
        a() {
        }

        /* renamed from: ًًٌٌٌُُُِِّّّْْْٜٟٕٜٜٖٕٟٕٟٝٔٔٗٝٛٛٙٛٓٔ٘ٗٔ  reason: not valid java name and contains not printable characters */
        private static int m4599(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1999003827;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًًًًٍٍٍٍَُُِِّْْْٜٜٕٟٕٝ٘ٚ٘٘ٚٚٗ٘ٓٔ٘ٔٔٗٞٝ  reason: not valid java name and contains not printable characters */
        private static String m4600(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 33247));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 54412));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 18528));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            int abs = Math.abs(((ScanResult) obj).level);
            int abs2 = Math.abs(((ScanResult) obj2).level);
            if (abs > abs2) {
                return 1;
            }
            return abs == abs2 ? 0 : -1;
        }
    }

    public static String a(Context context) {
        String str;
        String intern = m4597("樕舽\ue510\uffc1樓").intern();
        try {
            WifiInfo connectionInfo = ((WifiManager) context.getSystemService(m4597("樹艨\ue557ﾖ").intern())).getConnectionInfo();
            String bssid = connectionInfo.getBSSID();
            String trim = bssid == null ? "" : bssid.trim();
            String ssid = connectionInfo.getSSID();
            String replace = (ssid == null ? "" : ssid.trim()).replace(' ', ' ').replace('\'', ' ').replace('\"', ' ');
            String num = Integer.toString(connectionInfo.getIpAddress());
            str = trim + intern + replace + intern + (num == null ? "" : num.trim()) + intern;
        } catch (Throwable unused) {
            str = null;
        }
        return str == null ? "" : str.trim();
    }

    public static String b(Context context) {
        String str;
        List<ScanResult> scanResults;
        String intern = m4597("樑").intern();
        String intern2 = m4597("橬").intern();
        JSONArray jSONArray = new JSONArray();
        if (context == null) {
            d.a(m4597("樍艮\ue55fﾋ樫艹\ue545\uffdf樇良\ue542ﾋ樯良\ue552ﾚ橮艨\ue542\uffdf樠艴\ue55dﾓ橠舯\ue51f").intern());
            return jSONArray.toString();
        }
        try {
            scanResults = ((WifiManager) context.getSystemService(m4597("樹艨\ue557ﾖ").intern())).getScanResults();
        } catch (Throwable unused) {
            str = null;
        }
        if (scanResults != null && scanResults.size() > 0) {
            Collections.sort(scanResults, new a());
            for (int i2 = 0; i2 < scanResults.size() && i2 < 10; i2++) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put(m4597("樽色").intern(), scanResults.get(i2).SSID.replaceAll(intern2, intern));
                    jSONObject.put(m4597("樬色").intern(), scanResults.get(i2).BSSID.replaceAll(intern2, intern));
                    jSONArray.put(jSONObject);
                } catch (JSONException unused2) {
                }
            }
            str = jSONArray.toString();
            return str == null ? m4597("樕艜").intern() : str.trim();
        }
        d.a(m4597("標艨\ue557ﾖ樂艨\ue542ﾋ橮艨\ue542\uffdf樠艴\ue55dﾓ").intern());
        return jSONArray.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
    @android.annotation.SuppressLint({"MissingPermission"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String c(android.content.Context r6) {
        /*
            java.lang.String r0 = ""
            r1 = 0
            java.lang.String r2 = "樢艮\ue552ﾞ樺艨\ue55eﾑ"
            java.lang.String r2 = m4597(r2)     // Catch: all -> 0x00a4
            java.lang.String r2 = r2.intern()     // Catch: all -> 0x00a4
            java.lang.Object r6 = r6.getSystemService(r2)     // Catch: all -> 0x00a4
            android.location.LocationManager r6 = (android.location.LocationManager) r6     // Catch: all -> 0x00a4
            java.lang.String r2 = "権艱\ue542"
            java.lang.String r2 = m4597(r2)     // Catch: all -> 0x00a4
            java.lang.String r2 = r2.intern()     // Catch: all -> 0x00a4
            android.location.Location r2 = r6.getLastKnownLocation(r2)     // Catch: all -> 0x00a4
            java.lang.String r3 = "橢"
            java.lang.String r3 = m4597(r3)
            java.lang.String r3 = r3.intern()
            if (r2 == 0) goto L_0x004c
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: all -> 0x00a4
            r6.<init>()     // Catch: all -> 0x00a4
            r6.append(r0)     // Catch: all -> 0x00a4
            double r4 = r2.getLongitude()     // Catch: all -> 0x00a4
            r6.append(r4)     // Catch: all -> 0x00a4
            r6.append(r3)     // Catch: all -> 0x00a4
            double r2 = r2.getLatitude()     // Catch: all -> 0x00a4
            r6.append(r2)     // Catch: all -> 0x00a4
        L_0x0046:
            java.lang.String r6 = r6.toString()     // Catch: all -> 0x00a4
        L_0x004a:
            r1 = r6
            goto L_0x00a5
        L_0x004c:
            java.lang.String r2 = "樠艤\ue545ﾈ模艳\ue55a"
            java.lang.String r2 = m4597(r2)     // Catch: all -> 0x00a4
            java.lang.String r2 = r2.intern()     // Catch: all -> 0x00a4
            android.location.Location r2 = r6.getLastKnownLocation(r2)     // Catch: all -> 0x00a4
            if (r2 == 0) goto L_0x0076
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: all -> 0x00a4
            r6.<init>()     // Catch: all -> 0x00a4
            r6.append(r0)     // Catch: all -> 0x00a4
            double r4 = r2.getLongitude()     // Catch: all -> 0x00a4
            r6.append(r4)     // Catch: all -> 0x00a4
            r6.append(r3)     // Catch: all -> 0x00a4
            double r2 = r2.getLatitude()     // Catch: all -> 0x00a4
            r6.append(r2)     // Catch: all -> 0x00a4
            goto L_0x0046
        L_0x0076:
            java.lang.String r2 = "樾艠\ue542ﾌ樧艷\ue554"
            java.lang.String r2 = m4597(r2)     // Catch: all -> 0x00a4
            java.lang.String r2 = r2.intern()     // Catch: all -> 0x00a4
            android.location.Location r6 = r6.getLastKnownLocation(r2)     // Catch: all -> 0x00a4
            if (r6 == 0) goto L_0x00a5
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: all -> 0x00a4
            r2.<init>()     // Catch: all -> 0x00a4
            r2.append(r0)     // Catch: all -> 0x00a4
            double r4 = r6.getLongitude()     // Catch: all -> 0x00a4
            r2.append(r4)     // Catch: all -> 0x00a4
            r2.append(r3)     // Catch: all -> 0x00a4
            double r3 = r6.getLatitude()     // Catch: all -> 0x00a4
            r2.append(r3)     // Catch: all -> 0x00a4
            java.lang.String r6 = r2.toString()     // Catch: all -> 0x00a4
            goto L_0x004a
        L_0x00a4:
        L_0x00a5:
            if (r1 != 0) goto L_0x00a8
            goto L_0x00ac
        L_0x00a8:
            java.lang.String r0 = r1.trim()
        L_0x00ac:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pgl.sys.ces.a.f.c(android.content.Context):java.lang.String");
    }

    /* renamed from: ًًًٌٌٌٍٍََّّٖٜٜٕٟٕٕٜٜٜٜٔٛٙٔٞٝٓٛٗٔٗٚٚٙٞٙٚ  reason: not valid java name and contains not printable characters */
    private static String m4597(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 27214));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 33281));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 58673));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًٌٍٍَُّّّْٟٖٜٕٜٖٜٞٗٗٓٚٞٙٔ٘ٓٞٓٔٞٔٞٚٙٝٞٗٗ  reason: not valid java name and contains not printable characters */
    private static int m4598(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1798703112;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }
}
