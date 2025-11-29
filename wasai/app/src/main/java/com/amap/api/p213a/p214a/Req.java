package com.amap.api.p213a.p214a;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.wifi.ScanResult;
import android.net.wifi.WifiInfo;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import java.util.ArrayList;
import org.slf4j.Marker;

@SuppressLint({"NewApi"})
/* renamed from: com.amap.api.a.a.kz */
/* loaded from: classes.dex */
public final class Req {

    /* renamed from: J */
    public static String f10558J;

    /* renamed from: L */
    public static String f10559L;

    /* renamed from: a */
    public String f10573a = "1";

    /* renamed from: b */
    public short f10574b = 0;

    /* renamed from: c */
    public String f10575c = null;

    /* renamed from: d */
    public String f10576d = null;

    /* renamed from: e */
    public String f10577e = null;

    /* renamed from: f */
    public String f10578f = null;

    /* renamed from: g */
    public String f10579g = null;

    /* renamed from: h */
    public String f10580h = null;

    /* renamed from: i */
    public String f10581i = null;

    /* renamed from: j */
    public String f10582j = null;

    /* renamed from: k */
    public String f10583k = null;

    /* renamed from: l */
    public String f10584l = null;

    /* renamed from: m */
    public String f10585m = null;

    /* renamed from: n */
    public String f10586n = null;

    /* renamed from: o */
    public String f10587o = null;

    /* renamed from: p */
    public String f10588p = null;

    /* renamed from: q */
    public String f10589q = null;

    /* renamed from: r */
    public String f10590r = null;

    /* renamed from: s */
    public String f10591s = null;

    /* renamed from: t */
    public String f10592t = null;

    /* renamed from: u */
    public String f10593u = null;

    /* renamed from: v */
    public String f10594v = null;

    /* renamed from: w */
    public String f10595w = null;

    /* renamed from: x */
    public String f10596x = null;

    /* renamed from: y */
    public String f10597y = null;

    /* renamed from: z */
    public int f10598z = 0;

    /* renamed from: A */
    public String f10560A = null;

    /* renamed from: B */
    public String f10561B = null;

    /* renamed from: C */
    public ArrayList<Cgi> f10562C = new ArrayList<>();

    /* renamed from: D */
    public String f10563D = null;

    /* renamed from: E */
    public String f10564E = null;

    /* renamed from: F */
    public ArrayList<ScanResult> f10565F = new ArrayList<>();

    /* renamed from: G */
    public String f10566G = null;

    /* renamed from: H */
    public String f10567H = null;

    /* renamed from: I */
    public byte[] f10568I = null;

    /* renamed from: N */
    private byte[] f10571N = null;

    /* renamed from: O */
    private int f10572O = 0;

    /* renamed from: K */
    public String f10569K = null;

    /* renamed from: M */
    public String f10570M = null;

    /* renamed from: a */
    private String m14137a(String str, int i) {
        String[] split = this.f10561B.split("\\*")[i].split(",");
        if ("lac".equals(str)) {
            return split[0];
        }
        if ("cellid".equals(str)) {
            return split[1];
        }
        if ("signal".equals(str)) {
            return split[2];
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:5:0x000d, code lost:
        if (r0.length != 6) goto L_0x000f;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private byte[] m14138a(java.lang.String r7) {
        /*
            r6 = this;
            java.lang.String r0 = ":"
            java.lang.String[] r0 = r7.split(r0)
            r1 = 6
            byte[] r2 = new byte[r1]
            r3 = 0
            if (r0 == 0) goto L_0x000f
            int r4 = r0.length     // Catch: Throwable -> 0x003f
            if (r4 == r1) goto L_0x001c
        L_0x000f:
            java.lang.String[] r0 = new java.lang.String[r1]     // Catch: Throwable -> 0x003f
            r1 = 0
        L_0x0012:
            int r4 = r0.length     // Catch: Throwable -> 0x003f
            if (r1 >= r4) goto L_0x001c
            java.lang.String r4 = "0"
            r0[r1] = r4     // Catch: Throwable -> 0x003f
            int r1 = r1 + 1
            goto L_0x0012
        L_0x001c:
            r1 = 0
        L_0x001d:
            int r4 = r0.length     // Catch: Throwable -> 0x003f
            if (r1 >= r4) goto L_0x0059
            r4 = r0[r1]     // Catch: Throwable -> 0x003f
            int r4 = r4.length()     // Catch: Throwable -> 0x003f
            r5 = 2
            if (r4 <= r5) goto L_0x0031
            r4 = r0[r1]     // Catch: Throwable -> 0x003f
            java.lang.String r4 = r4.substring(r3, r5)     // Catch: Throwable -> 0x003f
            r0[r1] = r4     // Catch: Throwable -> 0x003f
        L_0x0031:
            r4 = r0[r1]     // Catch: Throwable -> 0x003f
            r5 = 16
            int r4 = java.lang.Integer.parseInt(r4, r5)     // Catch: Throwable -> 0x003f
            byte r4 = (byte) r4     // Catch: Throwable -> 0x003f
            r2[r1] = r4     // Catch: Throwable -> 0x003f
            int r1 = r1 + 1
            goto L_0x001d
        L_0x003f:
            r0 = move-exception
            java.lang.String r1 = "Req"
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "getMacBa "
            r2.<init>(r3)
            r2.append(r7)
            java.lang.String r7 = r2.toString()
            com.amap.api.p213a.p214a.C2184lb.m14130a(r0, r1, r7)
            java.lang.String r7 = "00:00:00:00:00:00"
            byte[] r2 = r6.m14138a(r7)
        L_0x0059:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amap.api.p213a.p214a.Req.m14138a(java.lang.String):byte[]");
    }

    /* renamed from: b */
    private String m14135b(String str) {
        String str2 = this.f10560A;
        if (!str2.contains(str + ">")) {
            return "0";
        }
        String str3 = this.f10560A;
        int indexOf = str3.indexOf(str + ">");
        String str4 = this.f10560A;
        return this.f10560A.substring(indexOf + str.length() + 1, str4.indexOf("</" + str));
    }

    /* renamed from: b */
    private void m14136b() {
        if (TextUtils.isEmpty(this.f10573a)) {
            this.f10573a = "";
        }
        if (TextUtils.isEmpty(this.f10575c)) {
            this.f10575c = "";
        }
        if (TextUtils.isEmpty(this.f10576d)) {
            this.f10576d = "";
        }
        if (TextUtils.isEmpty(this.f10577e)) {
            this.f10577e = "";
        }
        if (TextUtils.isEmpty(this.f10578f)) {
            this.f10578f = "";
        }
        if (TextUtils.isEmpty(this.f10579g)) {
            this.f10579g = "";
        }
        if (TextUtils.isEmpty(this.f10580h)) {
            this.f10580h = "";
        }
        if (TextUtils.isEmpty(this.f10581i)) {
            this.f10581i = "";
        }
        if (TextUtils.isEmpty(this.f10582j) || (!"0".equals(this.f10582j) && !"2".equals(this.f10582j))) {
            this.f10582j = "0";
        }
        if (TextUtils.isEmpty(this.f10583k) || (!"0".equals(this.f10583k) && !"1".equals(this.f10583k))) {
            this.f10583k = "0";
        }
        if (TextUtils.isEmpty(this.f10584l)) {
            this.f10584l = "";
        }
        if (TextUtils.isEmpty(this.f10585m)) {
            this.f10585m = "";
        }
        if (TextUtils.isEmpty(this.f10586n)) {
            this.f10586n = "";
        }
        if (TextUtils.isEmpty(this.f10587o)) {
            this.f10587o = "";
        }
        if (TextUtils.isEmpty(this.f10588p)) {
            this.f10588p = "";
        }
        if (TextUtils.isEmpty(this.f10589q)) {
            this.f10589q = "";
        }
        if (TextUtils.isEmpty(this.f10590r)) {
            this.f10590r = "";
        }
        if (TextUtils.isEmpty(this.f10591s)) {
            this.f10591s = "";
        }
        if (TextUtils.isEmpty(this.f10592t)) {
            this.f10592t = "";
        }
        if (TextUtils.isEmpty(this.f10593u)) {
            this.f10593u = "";
        }
        if (TextUtils.isEmpty(this.f10594v)) {
            this.f10594v = "";
        }
        if (TextUtils.isEmpty(this.f10595w)) {
            this.f10595w = "";
        }
        if (TextUtils.isEmpty(this.f10596x)) {
            this.f10596x = "";
        }
        if (TextUtils.isEmpty(this.f10597y) || (!"1".equals(this.f10597y) && !"2".equals(this.f10597y))) {
            this.f10597y = "0";
        }
        if (!CgiManager.m14231a(this.f10598z)) {
            this.f10598z = 0;
        }
        if (TextUtils.isEmpty(this.f10560A)) {
            this.f10560A = "";
        }
        if (TextUtils.isEmpty(this.f10561B)) {
            this.f10561B = "";
        }
        if (TextUtils.isEmpty(this.f10564E)) {
            this.f10564E = "";
        }
        if (TextUtils.isEmpty(this.f10566G)) {
            this.f10566G = "";
        }
        if (TextUtils.isEmpty(this.f10567H)) {
            this.f10567H = "";
        }
        if (TextUtils.isEmpty(f10558J)) {
            f10558J = "";
        }
        if (this.f10568I == null) {
            this.f10568I = new byte[0];
        }
    }

    /* renamed from: a */
    public final void m14139a(Context context, boolean z, boolean z2, CgiManager kuVar, WifiManagerWrapper kvVar, ConnectivityManager connectivityManager, String str) {
        String str2;
        NetworkInfo networkInfo;
        String str3;
        String str4;
        String str5;
        ArrayList<ScanResult> arrayList;
        int i;
        String str6 = "0";
        String f = AppInfo.m15053f(context);
        int f2 = C2187le.m14080f();
        String str7 = "";
        String str8 = "";
        this.f10569K = str;
        String str9 = "api_serverSDK_130905";
        String str10 = "S128DF1572465B890OE3F7A13167KLEI";
        if (!z2) {
            str9 = "UC_nlp_20131029";
            str10 = "BKZCHMBBSSUK7U8GLUKHBB56CCFF78U";
        }
        StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = new StringBuilder();
        int c = kuVar.m14207c();
        int d = kuVar.m14202d();
        TelephonyManager e = kuVar.m14200e();
        ArrayList<Cgi> a = kuVar.m14232a();
        ArrayList<Cgi> b = kuVar.m14212b();
        ArrayList<ScanResult> a2 = kvVar.m14183a();
        if (d == 2) {
            str6 = "1";
        }
        if (e != null) {
            if (TextUtils.isEmpty(C2184lb.f10666d)) {
                try {
                    C2184lb.f10666d = DeviceInfo.m14981v(context);
                } catch (Throwable th) {
                    str2 = "0";
                    C2184lb.m14130a(th, "Aps", "getApsReq part4");
                }
            }
            str2 = "0";
            if (TextUtils.isEmpty(C2184lb.f10666d)) {
                C2184lb.f10666d = "888888888888888";
            }
            if (TextUtils.isEmpty(C2184lb.f10667e)) {
                try {
                    C2184lb.f10667e = e.getSubscriberId();
                } catch (SecurityException unused) {
                } catch (Throwable th2) {
                    C2184lb.m14130a(th2, "Aps", "getApsReq part2");
                }
            }
            if (TextUtils.isEmpty(C2184lb.f10667e)) {
                C2184lb.f10667e = "888888888888888";
            }
        } else {
            str2 = "0";
        }
        try {
            networkInfo = connectivityManager.getActiveNetworkInfo();
        } catch (Throwable th3) {
            C2184lb.m14130a(th3, "Aps", "getApsReq part");
            networkInfo = null;
        }
        WifiInfo f3 = kvVar.m14172f();
        boolean a3 = WifiManagerWrapper.m14180a(f3);
        if (C2187le.m14103a(networkInfo) != -1) {
            str7 = C2187le.m14091b(e);
            str8 = (!a3 || !kvVar.m14173e()) ? "1" : "2";
        }
        if (!a.isEmpty()) {
            StringBuilder sb3 = new StringBuilder();
            switch (d) {
                case 1:
                    str4 = str7;
                    Cgi ktVar = a.get(0);
                    str3 = "0";
                    sb3.delete(0, sb3.length());
                    sb3.append("<mcc>");
                    sb3.append(ktVar.f10482a);
                    sb3.append("</mcc>");
                    sb3.append("<mnc>");
                    sb3.append(ktVar.f10483b);
                    sb3.append("</mnc>");
                    sb3.append("<lac>");
                    sb3.append(ktVar.f10484c);
                    sb3.append("</lac>");
                    sb3.append("<cellid>");
                    sb3.append(ktVar.f10485d);
                    sb3.append("</cellid>");
                    sb3.append("<signal>");
                    sb3.append(ktVar.f10491j);
                    sb3.append("</signal>");
                    String sb4 = sb3.toString();
                    int i2 = 1;
                    while (i2 < a.size()) {
                        Cgi ktVar2 = a.get(i2);
                        sb.append(ktVar2.f10484c);
                        sb.append(",");
                        sb.append(ktVar2.f10485d);
                        sb.append(",");
                        sb.append(ktVar2.f10491j);
                        if (i2 < a.size() - 1) {
                            sb.append(Marker.ANY_MARKER);
                        }
                        i2++;
                        sb4 = sb4;
                    }
                    str5 = sb4;
                    break;
                case 2:
                    Cgi ktVar3 = a.get(0);
                    str4 = str7;
                    sb3.delete(0, sb3.length());
                    sb3.append("<mcc>");
                    sb3.append(ktVar3.f10482a);
                    sb3.append("</mcc>");
                    sb3.append("<sid>");
                    sb3.append(ktVar3.f10488g);
                    sb3.append("</sid>");
                    sb3.append("<nid>");
                    sb3.append(ktVar3.f10489h);
                    sb3.append("</nid>");
                    sb3.append("<bid>");
                    sb3.append(ktVar3.f10490i);
                    sb3.append("</bid>");
                    if (ktVar3.f10487f > 0 && ktVar3.f10486e > 0) {
                        sb3.append("<lon>");
                        sb3.append(ktVar3.f10487f);
                        sb3.append("</lon>");
                        sb3.append("<lat>");
                        sb3.append(ktVar3.f10486e);
                        sb3.append("</lat>");
                    }
                    sb3.append("<signal>");
                    sb3.append(ktVar3.f10491j);
                    sb3.append("</signal>");
                    str5 = sb3.toString();
                    str3 = "0";
                    break;
                default:
                    str4 = str7;
                    str3 = "0";
                    str5 = "";
                    break;
            }
            sb3.delete(0, sb3.length());
        } else {
            str4 = str7;
            str3 = "0";
            str5 = "";
        }
        if ((c & 4) != 4 || b.isEmpty()) {
            this.f10562C.clear();
        } else {
            this.f10562C.clear();
            this.f10562C.addAll(b);
        }
        if (kvVar.m14173e()) {
            if (a3) {
                sb2.append(kvVar.m14172f().getBSSID());
                sb2.append(",");
                int rssi = kvVar.m14172f().getRssi();
                if (rssi < -128 || rssi > 127) {
                    rssi = 0;
                }
                sb2.append(rssi);
                sb2.append(",");
                String ssid = f3.getSSID();
                try {
                    i = f3.getSSID().getBytes("UTF-8").length;
                } catch (Exception unused2) {
                    i = 32;
                }
                if (i >= 32) {
                    ssid = "unkwn";
                }
                sb2.append(ssid.replace(Marker.ANY_MARKER, "."));
            }
            if (!(a2 == null || (arrayList = this.f10565F) == null)) {
                arrayList.clear();
                this.f10565F.addAll(a2);
            }
        } else {
            kvVar.m14178b();
            ArrayList<ScanResult> arrayList2 = this.f10565F;
            if (arrayList2 != null) {
                arrayList2.clear();
            }
        }
        this.f10574b = !z ? (short) 2 : (short) 0;
        this.f10575c = str9;
        this.f10576d = str10;
        this.f10578f = C2187le.m14086d();
        this.f10579g = "android" + C2187le.m14083e();
        this.f10580h = C2187le.m14093b(context);
        this.f10581i = str6;
        this.f10582j = "0";
        this.f10583k = "0";
        this.f10584l = str3;
        this.f10585m = "0";
        this.f10586n = str2;
        this.f10587o = f;
        this.f10588p = C2184lb.f10666d;
        this.f10589q = C2184lb.f10667e;
        this.f10591s = String.valueOf(f2);
        this.f10592t = C2187le.m14085d(context);
        this.f10594v = "4.3.0";
        this.f10595w = null;
        this.f10593u = "";
        this.f10596x = str4;
        this.f10597y = str8;
        this.f10598z = c;
        this.f10560A = str5;
        this.f10561B = sb.toString();
        this.f10563D = kuVar.m14196i();
        this.f10566G = WifiManagerWrapper.m14169i();
        this.f10564E = sb2.toString();
        try {
            if (TextUtils.isEmpty(f10558J)) {
                f10558J = DeviceInfo.m14995h(context);
            }
        } catch (Throwable unused3) {
        }
        try {
            if (TextUtils.isEmpty(f10559L)) {
                f10559L = DeviceInfo.m15002b(context);
            }
        } catch (Throwable unused4) {
        }
        sb.delete(0, sb.length());
        sb2.delete(0, sb2.length());
    }

    /* JADX WARN: Can't wrap try/catch for region: R(23:77|82|245|83|84|87|(8:90|(1:92)(5:(1:95)|96|(1:98)|100|(2:102|(2:104|115)(4:105|(3:107|(1:287)(2:109|286)|111)|285|112))(1:(2:114|115)))|93|96|(0)|98|100|(0)(0))|116|(15:241|120|121|123|(1:157)(6:126|(1:128)|129|(3:131|(1:290)(7:133|(3:145|(1:147)|148)(6:139|(3:141|(1:143)|144)|150|(1:153)|154|289)|149|150|(1:153)|154|289)|155)|288|156)|158|(1:160)(11:162|243|163|164|165|166|167|(3:(1:171)|172|173)|169|172|173)|161|176|(1:178)(8:179|(1:181)(1:182)|183|(1:185)|186|(9:188|279|189|190|192|(1:194)|196|(2:200|292)(1:293)|201)|291|202)|203|264|204|(1:206)|(22:208|212|213|281|214|(1:216)|217|218|(3:277|220|221)|222|224|262|225|226|247|227|228|(1:230)(1:231)|232|(1:234)|235|236)(22:209|210|213|281|214|(0)|217|218|(0)|222|224|262|225|226|247|227|228|(0)(0)|232|(0)|235|236))|122|123|(0)|157|158|(0)(0)|161|176|(0)(0)|203|264|204|(0)|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:211:0x0604, code lost:
        r0[r14] = 0;
        r2 = 1;
     */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0331  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0388  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x03be A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:160:0x04b5  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x04ba  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x053b  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0540  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x05f0  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x05f3 A[Catch: Throwable -> 0x0604, TryCatch #13 {Throwable -> 0x0604, blocks: (B:204:0x05e3, B:208:0x05f3, B:209:0x05f7), top: B:264:0x05e3 }] */
    /* JADX WARN: Removed duplicated region for block: B:209:0x05f7 A[Catch: Throwable -> 0x0604, TRY_LEAVE, TryCatch #13 {Throwable -> 0x0604, blocks: (B:204:0x05e3, B:208:0x05f3, B:209:0x05f7), top: B:264:0x05e3 }] */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0616 A[Catch: Throwable -> 0x0637, TryCatch #23 {Throwable -> 0x0637, blocks: (B:214:0x060e, B:216:0x0616, B:217:0x0620), top: B:281:0x060e }] */
    /* JADX WARN: Removed duplicated region for block: B:230:0x0653  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x0655  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x0663  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x0627 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01ec A[Catch: Throwable -> 0x0204, TryCatch #14 {Throwable -> 0x0204, blocks: (B:67:0x01e4, B:69:0x01ec, B:70:0x01ef), top: B:265:0x01e4 }] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01ef A[Catch: Throwable -> 0x0204, TRY_LEAVE, TryCatch #14 {Throwable -> 0x0204, blocks: (B:67:0x01e4, B:69:0x01ec, B:70:0x01ef), top: B:265:0x01e4 }] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0217 A[Catch: Throwable -> 0x022f, TryCatch #15 {Throwable -> 0x022f, blocks: (B:75:0x020f, B:77:0x0217, B:78:0x021a), top: B:266:0x020f }] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x021a A[Catch: Throwable -> 0x022f, TRY_LEAVE, TryCatch #15 {Throwable -> 0x022f, blocks: (B:75:0x020f, B:77:0x0217, B:78:0x021a), top: B:266:0x020f }] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x028e  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x02bf  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x031f A[ADDED_TO_REGION] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final byte[] m14140a() {
        /*
            Method dump skipped, instructions count: 1695
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.amap.api.p213a.p214a.Req.m14140a():byte[]");
    }
}
