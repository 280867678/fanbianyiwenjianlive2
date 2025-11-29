package com.p232b;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.location.LocationManager;
import android.net.ConnectivityManager;
import android.net.wifi.ScanResult;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.text.TextUtils;
import com.amap.api.location.AMapLocationClientOption;
import com.autonavi.amap.mapcore.tools.GLMapStaticValue;
import com.autonavi.aps.amapapi.model.AMapLocationServer;
import com.tencent.connect.common.Constants;
import java.util.ArrayList;

@SuppressLint({"NewApi"})
/* renamed from: com.b.br */
/* loaded from: classes.dex */
public final class Aps {

    /* renamed from: D */
    static int f12580D = -1;

    /* renamed from: H */
    public static boolean f12581H = true;

    /* renamed from: M */
    private static boolean f12582M = false;

    /* renamed from: O */
    private static int f12583O = -1;

    /* renamed from: a */
    Context f12596a = null;

    /* renamed from: b */
    ConnectivityManager f12597b = null;

    /* renamed from: c */
    C2589bz f12598c = null;

    /* renamed from: d */
    C2586bx f12599d = null;

    /* renamed from: e */
    C2592cb f12600e = null;

    /* renamed from: f */
    ConnectionServiceManager f12601f = null;

    /* renamed from: g */
    Parser f12602g = null;

    /* renamed from: h */
    ArrayList<ScanResult> f12603h = new ArrayList<>();

    /* renamed from: i */
    C2579a f12604i = null;

    /* renamed from: j */
    AMapLocationClientOption f12605j = new AMapLocationClientOption();

    /* renamed from: k */
    AMapLocationServer f12606k = null;

    /* renamed from: l */
    long f12607l = 0;

    /* renamed from: K */
    private int f12592K = 0;

    /* renamed from: m */
    C2604ck f12608m = null;

    /* renamed from: n */
    boolean f12609n = false;

    /* renamed from: L */
    private String f12593L = null;

    /* renamed from: o */
    C2602ch f12610o = null;

    /* renamed from: p */
    StringBuilder f12611p = new StringBuilder();

    /* renamed from: q */
    boolean f12612q = true;

    /* renamed from: r */
    boolean f12613r = true;

    /* renamed from: s */
    AMapLocationClientOption.GeoLanguage f12614s = AMapLocationClientOption.GeoLanguage.DEFAULT;

    /* renamed from: t */
    boolean f12615t = true;

    /* renamed from: u */
    boolean f12616u = false;

    /* renamed from: v */
    WifiInfo f12617v = null;

    /* renamed from: w */
    boolean f12618w = true;

    /* renamed from: N */
    private String f12594N = null;

    /* renamed from: x */
    StringBuilder f12619x = null;

    /* renamed from: y */
    boolean f12620y = false;

    /* renamed from: z */
    public boolean f12621z = false;

    /* renamed from: A */
    int f12584A = 12;

    /* renamed from: P */
    private boolean f12595P = true;

    /* renamed from: B */
    AmapSensorManager f12585B = null;

    /* renamed from: C */
    boolean f12586C = false;

    /* renamed from: E */
    LocFilter f12587E = null;

    /* renamed from: F */
    String f12588F = null;

    /* renamed from: G */
    CoManager f12589G = null;

    /* renamed from: I */
    IntentFilter f12590I = null;

    /* renamed from: J */
    LocationManager f12591J = null;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Aps.java */
    /* renamed from: com.b.br$a */
    /* loaded from: classes.dex */
    public class C2579a extends BroadcastReceiver {
        C2579a() {
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            if (context != null && intent != null) {
                try {
                    String action = intent.getAction();
                    if (!TextUtils.isEmpty(action)) {
                        if (action.equals("android.net.wifi.SCAN_RESULTS")) {
                            if (Aps.this.f12598c != null) {
                                Aps.this.f12598c.m12283d();
                            }
                        } else if (action.equals("android.net.wifi.WIFI_STATE_CHANGED") && Aps.this.f12598c != null) {
                            Aps.this.f12598c.m12282e();
                        }
                    }
                } catch (Throwable th) {
                    C2607cm.m12093a(th, "Aps", "onReceive");
                }
            }
        }
    }

    /* renamed from: a */
    private static AMapLocationServer m12397a(int i, String str) {
        AMapLocationServer aMapLocationServer = new AMapLocationServer("");
        aMapLocationServer.setErrorCode(i);
        aMapLocationServer.setLocationDetail(str);
        if (i == 15) {
            ReportUtil.m12041a((String) null, 2151);
        }
        return aMapLocationServer;
    }

    /* renamed from: a */
    private AMapLocationServer m12393a(AMapLocationServer aMapLocationServer, C2548at atVar) {
        if (atVar != null) {
            try {
                if (!(atVar.f12514a == null || atVar.f12514a.length == 0)) {
                    Parser cjVar = new Parser();
                    String str = new String(atVar.f12514a, "UTF-8");
                    if (str.contains("\"status\":\"0\"")) {
                        AMapLocationServer a = cjVar.m12161a(str, this.f12596a, atVar);
                        a.m12633h(this.f12619x.toString());
                        return a;
                    } else if (!str.contains("</body></html>")) {
                        return null;
                    } else {
                        aMapLocationServer.setErrorCode(5);
                        if (this.f12598c == null || !this.f12598c.m12290a(this.f12597b)) {
                            this.f12611p.append("请求可能被劫持了#0502");
                            ReportUtil.m12041a((String) null, 2052);
                        } else {
                            this.f12611p.append("您连接的是一个需要登录的网络，请确认已经登入网络#0501");
                            ReportUtil.m12041a((String) null, 2051);
                        }
                        aMapLocationServer.setLocationDetail(this.f12611p.toString());
                        return aMapLocationServer;
                    }
                }
            } catch (Throwable th) {
                aMapLocationServer.setErrorCode(4);
                C2607cm.m12093a(th, "Aps", "checkResponseEntity");
                StringBuilder sb = this.f12611p;
                sb.append("check response exception ex is" + th.getMessage() + "#0403");
                aMapLocationServer.setLocationDetail(this.f12611p.toString());
                return aMapLocationServer;
            }
        }
        aMapLocationServer.setErrorCode(4);
        this.f12611p.append("网络异常,请求异常#0403");
        aMapLocationServer.m12633h(this.f12619x.toString());
        aMapLocationServer.setLocationDetail(this.f12611p.toString());
        if (atVar != null) {
            ReportUtil.m12041a(atVar.f12517d, 2041);
        }
        return aMapLocationServer;
    }

    @SuppressLint({"NewApi"})
    /* renamed from: a */
    private AMapLocationServer m12389a(boolean z, boolean z2) {
        int i;
        StringBuilder sb;
        String str;
        AMapLocationServer aMapLocationServer = new AMapLocationServer("");
        try {
            if (this.f12608m == null) {
                this.f12608m = new C2604ck();
            }
            if (this.f12605j == null) {
                this.f12605j = new AMapLocationClientOption();
            }
            this.f12608m.m12158a(this.f12596a, this.f12605j.isNeedAddress(), this.f12605j.isOffset(), this.f12599d, this.f12598c, this.f12597b, this.f12589G != null ? this.f12589G.m12298b() : null, this.f12588F);
            byte[] a = this.f12608m.m12159a();
            this.f12607l = C2613cu.m11989b();
            try {
                C2607cm.m12089c(this.f12596a);
                C2603ci a2 = this.f12610o.m12173a(this.f12596a, a, C2607cm.m12104a(), z2);
                DnsManager.m12190a(this.f12596a).m12189a(a2);
                C2548at a3 = this.f12610o.m12172a(a2);
                DnsManager.m12190a(this.f12596a).m12191a();
                String str2 = "";
                if (a3 != null) {
                    DnsManager.m12190a(this.f12596a).m12186b();
                    aMapLocationServer.m12651a(this.f12610o.m12177a());
                    if (!TextUtils.isEmpty(a3.f12516c)) {
                        StringBuilder sb2 = this.f12611p;
                        sb2.append("#csid:" + a3.f12516c);
                    }
                    str2 = a3.f12517d;
                    aMapLocationServer.m12633h(this.f12619x.toString());
                }
                if (!z) {
                    AMapLocationServer a4 = m12393a(aMapLocationServer, a3);
                    if (a4 != null) {
                        return a4;
                    }
                    byte[] a5 = C2591ca.m12267a(a3.f12514a);
                    if (a5 == null) {
                        aMapLocationServer.setErrorCode(5);
                        this.f12611p.append("解密数据失败#0503");
                        aMapLocationServer.setLocationDetail(this.f12611p.toString());
                        ReportUtil.m12041a(str2, 2053);
                        return aMapLocationServer;
                    }
                    aMapLocationServer = this.f12602g.m12163a(aMapLocationServer, a5);
                    if (!C2613cu.m11995a(aMapLocationServer)) {
                        this.f12593L = aMapLocationServer.m12647b();
                        ReportUtil.m12041a(str2, !TextUtils.isEmpty(this.f12593L) ? 2062 : 2061);
                        aMapLocationServer.setErrorCode(6);
                        StringBuilder sb3 = this.f12611p;
                        StringBuilder sb4 = new StringBuilder("location faile retype:");
                        sb4.append(aMapLocationServer.m12642d());
                        sb4.append(" rdesc:");
                        sb4.append(TextUtils.isEmpty(this.f12593L) ? "" : this.f12593L);
                        sb4.append("#0601");
                        sb3.append(sb4.toString());
                        aMapLocationServer.m12633h(this.f12619x.toString());
                        aMapLocationServer.setLocationDetail(this.f12611p.toString());
                        return aMapLocationServer;
                    }
                    if (aMapLocationServer.getErrorCode() == 0 && aMapLocationServer.getLocationType() == 0) {
                        if ("-5".equals(aMapLocationServer.m12642d()) || "1".equals(aMapLocationServer.m12642d()) || "2".equals(aMapLocationServer.m12642d()) || Constants.VIA_REPORT_TYPE_MAKE_FRIEND.equals(aMapLocationServer.m12642d()) || "24".equals(aMapLocationServer.m12642d()) || "-1".equals(aMapLocationServer.m12642d())) {
                            aMapLocationServer.setLocationType(5);
                        } else {
                            aMapLocationServer.setLocationType(6);
                        }
                    }
                    aMapLocationServer.setOffset(this.f12613r);
                    aMapLocationServer.m12648a(this.f12612q);
                    aMapLocationServer.m12637f(String.valueOf(this.f12614s));
                }
                aMapLocationServer.m12639e("new");
                aMapLocationServer.setLocationDetail(this.f12611p.toString());
                this.f12588F = aMapLocationServer.m12652a();
                return aMapLocationServer;
            } catch (Throwable th) {
                DnsManager.m12190a(this.f12596a).m12184c();
                C2607cm.m12093a(th, "Aps", "getApsLoc req");
                ReportUtil.m12038a("/mobile/binary", th);
                if (!C2613cu.m11970d(this.f12596a)) {
                    sb = this.f12611p;
                    str = "网络异常，未连接到网络，请连接网络#0401";
                } else {
                    if (th instanceof C2626dc) {
                        C2626dc dcVar = (C2626dc) th;
                        if (dcVar.m11867a().contains("网络异常状态码")) {
                            StringBuilder sb5 = this.f12611p;
                            sb5.append("网络异常，状态码错误#0404");
                            sb5.append(dcVar.m11862e());
                            i = 4;
                            AMapLocationServer a6 = m12397a(i, this.f12611p.toString());
                            a6.m12633h(this.f12619x.toString());
                            return a6;
                        } else if (dcVar.m11862e() == 23 || Math.abs((C2613cu.m11989b() - this.f12607l) - this.f12605j.getHttpTimeOut()) < 500) {
                            sb = this.f12611p;
                            str = "网络异常，连接超时#0402";
                        }
                    }
                    sb = this.f12611p;
                    str = "网络异常,请求异常#0403";
                }
                sb.append(str);
                i = 4;
                AMapLocationServer a62 = m12397a(i, this.f12611p.toString());
                a62.m12633h(this.f12619x.toString());
                return a62;
            }
        } catch (Throwable th2) {
            StringBuilder sb6 = this.f12611p;
            sb6.append("get parames error:" + th2.getMessage() + "#0301");
            ReportUtil.m12041a((String) null, 2031);
            i = 3;
        }
    }

    /* renamed from: a */
    private StringBuilder m12391a(StringBuilder sb) {
        if (sb == null) {
            sb = new StringBuilder(700);
        } else {
            sb.delete(0, sb.length());
        }
        sb.append(this.f12599d.m12312l());
        sb.append(this.f12598c.m12278i());
        return sb;
    }

    /* renamed from: b */
    public static void m12387b(Context context) {
        try {
            if (f12583O == -1 || C2605cl.m12125h(context)) {
                f12583O = 1;
                C2605cl.m12144a(context);
            }
        } catch (Throwable th) {
            C2607cm.m12093a(th, "Aps", "initAuth");
        }
    }

    /* renamed from: b */
    private void m12386b(AMapLocationServer aMapLocationServer) {
        if (aMapLocationServer != null) {
            this.f12606k = aMapLocationServer;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0047  */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void m12376l() {
        /*
            r8 = this;
            com.b.ch r0 = r8.f12610o
            if (r0 == 0) goto L_0x004b
            com.amap.api.location.AMapLocationClientOption r0 = r8.f12605j     // Catch: Throwable -> 0x004b
            if (r0 != 0) goto L_0x000f
            com.amap.api.location.AMapLocationClientOption r0 = new com.amap.api.location.AMapLocationClientOption     // Catch: Throwable -> 0x004b
            r0.<init>()     // Catch: Throwable -> 0x004b
            r8.f12605j = r0     // Catch: Throwable -> 0x004b
        L_0x000f:
            com.amap.api.location.AMapLocationClientOption r0 = r8.f12605j     // Catch: Throwable -> 0x004b
            com.amap.api.location.AMapLocationClientOption$GeoLanguage r0 = r0.getGeoLanguage()     // Catch: Throwable -> 0x004b
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L_0x002f
            int[] r0 = com.p232b.Aps.C25781.f12622a     // Catch: Throwable -> 0x004b
            com.amap.api.location.AMapLocationClientOption r3 = r8.f12605j     // Catch: Throwable -> 0x004b
            com.amap.api.location.AMapLocationClientOption$GeoLanguage r3 = r3.getGeoLanguage()     // Catch: Throwable -> 0x004b
            int r3 = r3.ordinal()     // Catch: Throwable -> 0x004b
            r0 = r0[r3]     // Catch: Throwable -> 0x004b
            switch(r0) {
                case 1: goto L_0x002f;
                case 2: goto L_0x002d;
                case 3: goto L_0x002b;
                default: goto L_0x002a;
            }     // Catch: Throwable -> 0x004b
        L_0x002a:
            goto L_0x002f
        L_0x002b:
            r0 = 2
            goto L_0x0030
        L_0x002d:
            r0 = 1
            goto L_0x0030
        L_0x002f:
            r0 = 0
        L_0x0030:
            com.b.ch r3 = r8.f12610o     // Catch: Throwable -> 0x004b
            com.amap.api.location.AMapLocationClientOption r4 = r8.f12605j     // Catch: Throwable -> 0x004b
            long r4 = r4.getHttpTimeOut()     // Catch: Throwable -> 0x004b
            com.amap.api.location.AMapLocationClientOption r6 = r8.f12605j     // Catch: Throwable -> 0x004b
            com.amap.api.location.AMapLocationClientOption$AMapLocationProtocol r6 = r6.getLocationProtocol()     // Catch: Throwable -> 0x004b
            com.amap.api.location.AMapLocationClientOption$AMapLocationProtocol r7 = com.amap.api.location.AMapLocationClientOption.AMapLocationProtocol.HTTPS     // Catch: Throwable -> 0x004b
            boolean r6 = r6.equals(r7)     // Catch: Throwable -> 0x004b
            if (r6 == 0) goto L_0x0047
            goto L_0x0048
        L_0x0047:
            r1 = 0
        L_0x0048:
            r3.m12176a(r4, r1, r0)     // Catch: Throwable -> 0x004b
        L_0x004b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p232b.Aps.m12376l():void");
    }

    /* renamed from: m */
    private void m12375m() {
        try {
            if (this.f12604i == null) {
                this.f12604i = new C2579a();
            }
            if (this.f12590I == null) {
                this.f12590I = new IntentFilter();
                this.f12590I.addAction("android.net.wifi.WIFI_STATE_CHANGED");
                this.f12590I.addAction("android.net.wifi.SCAN_RESULTS");
            }
            this.f12596a.registerReceiver(this.f12604i, this.f12590I);
        } catch (Throwable th) {
            C2607cm.m12093a(th, "Aps", "initBroadcastListener");
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:78:0x01d5, code lost:
        if (r11.f12618w == false) goto L_0x021c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0219, code lost:
        if (r11.f12618w == false) goto L_0x021c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x021c, code lost:
        r1 = "cgi";
     */
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private java.lang.String m12374n() {
        /*
            Method dump skipped, instructions count: 788
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p232b.Aps.m12374n():java.lang.String");
    }

    /* renamed from: o */
    private boolean m12373o() {
        this.f12603h = this.f12598c.m12286b();
        ArrayList<ScanResult> arrayList = this.f12603h;
        return arrayList == null || arrayList.size() <= 0;
    }

    /* renamed from: a */
    public final AMapLocationServer m12398a(double d, double d2) {
        try {
            String a = this.f12610o.m12174a(this.f12596a, d, d2);
            if (!a.contains("\"status\":\"1\"")) {
                return null;
            }
            AMapLocationServer a2 = this.f12602g.m12162a(a);
            a2.setLatitude(d);
            a2.setLongitude(d2);
            return a2;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: a */
    public final AMapLocationServer m12392a(AMapLocationServer aMapLocationServer, String... strArr) {
        this.f12587E.m12360a(this.f12615t);
        if (strArr == null || strArr.length == 0 || strArr[0].equals("shake")) {
            return this.f12587E.m12361a(aMapLocationServer);
        }
        if (strArr[0].equals("fusion")) {
            LocFilter btVar = this.f12587E;
        }
        return aMapLocationServer;
    }

    /* renamed from: a */
    public final AMapLocationServer m12390a(boolean z) {
        int i;
        String str;
        if (this.f12596a == null) {
            this.f12611p.append("context is null#0101");
            ReportUtil.m12041a((String) null, (int) GLMapStaticValue.MAP_PARAMETERNAME_SATELLITE);
            i = 1;
        } else if (this.f12598c.m12279h()) {
            i = 15;
            str = "networkLocation has been mocked!#1502";
            return m12397a(i, str);
        } else {
            m12399a();
            if (TextUtils.isEmpty(this.f12594N)) {
                i = this.f12584A;
            } else {
                AMapLocationServer a = m12389a(false, z);
                if (C2613cu.m11995a(a)) {
                    this.f12600e.m12253a(this.f12619x.toString());
                    this.f12600e.m12255a(this.f12599d.m12322c());
                    m12386b(a);
                }
                return a;
            }
        }
        str = this.f12611p.toString();
        return m12397a(i, str);
    }

    /* renamed from: a */
    public final void m12399a() {
        this.f12610o = C2602ch.m12175a(this.f12596a);
        m12376l();
        if (this.f12597b == null) {
            this.f12597b = (ConnectivityManager) C2613cu.m12003a(this.f12596a, "connectivity");
        }
        if (this.f12608m == null) {
            this.f12608m = new C2604ck();
        }
    }

    /* renamed from: a */
    public final void m12396a(Context context) {
        try {
            if (this.f12596a == null) {
                this.f12587E = new LocFilter();
                this.f12596a = context.getApplicationContext();
                C2605cl.m12131e(this.f12596a);
                C2613cu.m11984b(this.f12596a);
                if (this.f12598c == null) {
                    this.f12598c = new C2589bz(this.f12596a, (WifiManager) C2613cu.m12003a(this.f12596a, "wifi"));
                }
                if (this.f12599d == null) {
                    this.f12599d = new C2586bx(this.f12596a);
                }
                if (this.f12600e == null) {
                    this.f12600e = new C2592cb();
                }
                if (this.f12602g == null) {
                    this.f12602g = new Parser();
                }
                if (this.f12589G == null) {
                    this.f12589G = new CoManager(this.f12596a);
                }
            }
        } catch (Throwable th) {
            C2607cm.m12093a(th, "Aps", "initBase");
        }
    }

    /* renamed from: a */
    public final void m12395a(AMapLocationClientOption aMapLocationClientOption) {
        boolean z;
        boolean z2;
        this.f12605j = aMapLocationClientOption;
        if (this.f12605j == null) {
            this.f12605j = new AMapLocationClientOption();
        }
        C2589bz bzVar = this.f12598c;
        if (bzVar != null) {
            this.f12605j.isWifiActiveScan();
            boolean isWifiScan = this.f12605j.isWifiScan();
            boolean isMockEnable = this.f12605j.isMockEnable();
            AMapLocationClientOption aMapLocationClientOption2 = this.f12605j;
            bzVar.m12287a(isWifiScan, isMockEnable, AMapLocationClientOption.isOpenAlwaysScanWifi());
        }
        m12376l();
        C2592cb cbVar = this.f12600e;
        if (cbVar != null) {
            cbVar.m12256a(this.f12605j);
        }
        Parser cjVar = this.f12602g;
        if (cjVar != null) {
            cjVar.m12165a(this.f12605j);
        }
        AMapLocationClientOption.GeoLanguage geoLanguage = AMapLocationClientOption.GeoLanguage.DEFAULT;
        boolean z3 = true;
        try {
            geoLanguage = this.f12605j.getGeoLanguage();
            z2 = this.f12605j.isNeedAddress();
        } catch (Throwable unused) {
            z2 = true;
        }
        try {
            z = this.f12605j.isOffset();
            try {
                z3 = this.f12605j.isLocationCacheEnable();
                this.f12616u = this.f12605j.isOnceLocationLatest();
                this.f12586C = this.f12605j.isSensorEnable();
                if (!(z == this.f12613r && z2 == this.f12612q && z3 == this.f12615t && geoLanguage == this.f12614s)) {
                    if (this.f12600e != null) {
                        this.f12600e.m12260a();
                    }
                    m12386b((AMapLocationServer) null);
                    this.f12595P = false;
                    if (this.f12587E != null) {
                        this.f12587E.m12363a();
                    }
                }
            } catch (Throwable unused2) {
            }
        } catch (Throwable unused3) {
            z = true;
            this.f12613r = z;
            this.f12612q = z2;
            this.f12615t = z3;
            this.f12614s = geoLanguage;
        }
        this.f12613r = z;
        this.f12612q = z2;
        this.f12615t = z3;
        this.f12614s = geoLanguage;
    }

    /* renamed from: a */
    public final void m12394a(AMapLocationServer aMapLocationServer) {
        if (C2613cu.m11995a(aMapLocationServer)) {
            this.f12600e.m12249a(this.f12594N, this.f12619x, aMapLocationServer, this.f12596a, true);
        }
    }

    /* renamed from: b */
    public final void m12388b() {
        if (this.f12585B == null) {
            this.f12585B = new AmapSensorManager(this.f12596a);
        }
        if (this.f12601f == null) {
            this.f12601f = new ConnectionServiceManager(this.f12596a);
        }
        m12375m();
        this.f12598c.m12285b(false);
        this.f12603h = this.f12598c.m12286b();
        this.f12599d.m12327a(false, m12373o());
        this.f12600e.m12259a(this.f12596a);
        this.f12601f.m12369b();
        try {
            if (this.f12596a.checkCallingOrSelfPermission(C2653do.m11714c("EYW5kcm9pZC5wZXJtaXNzaW9uLldSSVRFX1NFQ1VSRV9TRVRUSU5HUw==")) == 0) {
                this.f12609n = true;
            }
        } catch (Throwable unused) {
        }
        this.f12621z = true;
    }

    /* renamed from: c */
    public final void m12385c() {
        if (this.f12611p.length() > 0) {
            StringBuilder sb = this.f12611p;
            sb.delete(0, sb.length());
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(17:6|(1:10)|11|(1:13)(2:15|(4:17|(1:19)(1:20)|21|(2:23|(11:34|(2:36|(1:38)(1:39))|95|40|(6:45|47|97|50|53|(2:55|(2:57|58)(2:59|60))(2:61|(2:63|64)(12:65|(1:70)(1:67)|71|(1:73)(2:74|(2:76|(1:78)))|79|(1:81)|82|(1:86)|87|(1:92)(1:91)|93|94)))|46|47|97|50|53|(0)(0))(4:27|(1:31)|32|33))))|14|(1:25)|34|(0)|95|40|(7:42|45|47|97|50|53|(0)(0))|46|47|97|50|53|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00b4, code lost:
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00b5, code lost:
        com.p232b.C2607cm.m12093a(r0, "Aps", "getLocation getScanResultsParam");
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00c6, code lost:
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00c7, code lost:
        com.p232b.C2607cm.m12093a(r0, "Aps", "getLocation getCgiListParam");
     */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0101  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.autonavi.aps.amapapi.model.AMapLocationServer m12384d() throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 518
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p232b.Aps.m12384d():com.autonavi.aps.amapapi.model.AMapLocationServer");
    }

    /* renamed from: e */
    public final void m12383e() {
        try {
            m12396a(this.f12596a);
            m12395a(this.f12605j);
            Context context = this.f12596a;
            m12379i();
            m12394a(m12389a(true, true));
        } catch (Throwable th) {
            C2607cm.m12093a(th, "Aps", "doFusionLocation");
        }
    }

    @SuppressLint({"NewApi"})
    /* renamed from: f */
    public final void m12382f() {
        this.f12588F = null;
        this.f12620y = false;
        this.f12621z = false;
        CoManager byVar = this.f12589G;
        if (byVar != null) {
            byVar.m12296c();
        }
        ConnectionServiceManager bsVar = this.f12601f;
        if (bsVar != null) {
            bsVar.m12372a();
        }
        C2592cb cbVar = this.f12600e;
        if (cbVar != null) {
            cbVar.m12244b(this.f12596a);
        }
        LocFilter btVar = this.f12587E;
        if (btVar != null) {
            btVar.m12363a();
        }
        if (this.f12602g != null) {
            this.f12602g = null;
        }
        C2613cu.m11962g();
        try {
            if (!(this.f12596a == null || this.f12604i == null)) {
                this.f12596a.unregisterReceiver(this.f12604i);
            }
        } catch (Throwable th) {
            try {
                C2607cm.m12093a(th, "Aps", "destroy");
            } finally {
                this.f12604i = null;
            }
        }
        C2586bx bxVar = this.f12599d;
        if (bxVar != null) {
            bxVar.m12316h();
        }
        C2589bz bzVar = this.f12598c;
        if (bzVar != null) {
            bzVar.m12277j();
        }
        ArrayList<ScanResult> arrayList = this.f12603h;
        if (arrayList != null) {
            arrayList.clear();
        }
        AmapSensorManager buVar = this.f12585B;
        if (buVar != null) {
            buVar.m12353f();
        }
        DnsManager.m12183d();
        this.f12606k = null;
        this.f12596a = null;
        this.f12619x = null;
        this.f12591J = null;
    }

    /* renamed from: g */
    public final void m12381g() {
        try {
            if (this.f12601f != null) {
                this.f12601f.m12368c();
            }
        } catch (Throwable th) {
            C2607cm.m12093a(th, "Aps", "bindAMapService");
        }
    }

    /* renamed from: h */
    public final void m12380h() {
        try {
            if (this.f12601f != null) {
                this.f12601f.m12367d();
            }
        } catch (Throwable th) {
            C2607cm.m12093a(th, "Aps", "bindOtherService");
        }
    }

    /* renamed from: i */
    public final void m12379i() {
        try {
        } catch (Throwable th) {
            C2607cm.m12093a(th, "Aps", "initFirstLocateParam");
        }
        if (!this.f12620y) {
            if (this.f12594N != null) {
                this.f12594N = null;
            }
            if (this.f12619x != null) {
                this.f12619x.delete(0, this.f12619x.length());
            }
            if (this.f12616u) {
                m12375m();
            }
            this.f12598c.m12285b(this.f12616u);
            this.f12603h = this.f12598c.m12286b();
            this.f12599d.m12327a(true, m12373o());
            this.f12594N = m12374n();
            if (!TextUtils.isEmpty(this.f12594N)) {
                this.f12619x = m12391a(this.f12619x);
            }
            this.f12620y = true;
        }
    }

    /* renamed from: j */
    public final AMapLocationServer m12378j() {
        int i;
        String sb;
        if (this.f12598c.m12279h()) {
            i = 15;
            sb = "networkLocation has been mocked!#1502";
        } else if (TextUtils.isEmpty(this.f12594N)) {
            i = this.f12584A;
            sb = this.f12611p.toString();
        } else {
            AMapLocationServer a = this.f12600e.m12257a(this.f12596a, this.f12594N, this.f12619x, true);
            if (C2613cu.m11995a(a)) {
                m12386b(a);
            }
            return a;
        }
        return m12397a(i, sb);
    }

    /* renamed from: k */
    public final void m12377k() {
        CoManager byVar = this.f12589G;
        if (byVar != null) {
            byVar.m12305a();
        }
    }
}
