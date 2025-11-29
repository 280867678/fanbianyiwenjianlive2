package com.amap.api.p213a.p214a;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.wifi.WifiManager;
import android.text.TextUtils;
import com.autonavi.amap.mapcore.Inner_3dMap_location;
import com.autonavi.amap.mapcore.Inner_3dMap_locationOption;
import com.tencent.connect.common.Constants;

/* renamed from: com.amap.api.a.a.kp */
/* loaded from: classes.dex */
public final class MapNetLocation {

    /* renamed from: a */
    Context f10459a;

    /* renamed from: e */
    private WifiManagerWrapper f10463e;

    /* renamed from: f */
    private CgiManager f10464f;

    /* renamed from: h */
    private LocNetManager f10466h;

    /* renamed from: i */
    private ConnectivityManager f10467i;

    /* renamed from: j */
    private Req f10468j;

    /* renamed from: l */
    private Inner_3dMap_locationOption f10470l;

    /* renamed from: g */
    private C2179a f10465g = null;

    /* renamed from: b */
    boolean f10460b = false;

    /* renamed from: k */
    private StringBuilder f10469k = new StringBuilder();

    /* renamed from: c */
    String f10461c = null;

    /* renamed from: m */
    private MapLocationModel f10471m = null;

    /* renamed from: d */
    long f10462d = 0;

    /* renamed from: n */
    private final String f10472n = "\"status\":\"0\"";

    /* renamed from: o */
    private final String f10473o = "</body></html>";

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: MapNetLocation.java */
    /* renamed from: com.amap.api.a.a.kp$a */
    /* loaded from: classes.dex */
    public class C2179a extends BroadcastReceiver {
        private C2179a() {
        }

        /* synthetic */ C2179a(MapNetLocation kpVar, byte b) {
            this();
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            if (context != null && intent != null) {
                try {
                    String action = intent.getAction();
                    if (!TextUtils.isEmpty(action)) {
                        if (action.equals("android.net.wifi.SCAN_RESULTS")) {
                            if (MapNetLocation.this.f10463e != null) {
                                MapNetLocation.this.f10463e.m14176c();
                            }
                        } else if (action.equals("android.net.wifi.WIFI_STATE_CHANGED") && MapNetLocation.this.f10463e != null) {
                            MapNetLocation.this.f10463e.m14174d();
                        }
                    }
                } catch (Throwable th) {
                    C2184lb.m14130a(th, "MapNetLocation", "onReceive");
                }
            }
        }
    }

    public MapNetLocation(Context context) {
        this.f10459a = null;
        this.f10463e = null;
        this.f10464f = null;
        this.f10466h = null;
        this.f10467i = null;
        this.f10468j = null;
        this.f10470l = null;
        try {
            this.f10459a = context.getApplicationContext();
            C2187le.m14093b(this.f10459a);
            m14253a(this.f10459a);
            this.f10470l = new Inner_3dMap_locationOption();
            if (this.f10463e == null) {
                this.f10463e = new WifiManagerWrapper(this.f10459a, (WifiManager) C2187le.m14104a(this.f10459a, "wifi"));
                this.f10463e.m14179a(this.f10460b);
            }
            if (this.f10464f == null) {
                this.f10464f = new CgiManager(this.f10459a);
            }
            if (this.f10466h == null) {
                this.f10466h = LocNetManager.m14155a(this.f10459a);
            }
            if (this.f10467i == null) {
                this.f10467i = (ConnectivityManager) C2187le.m14104a(this.f10459a, "connectivity");
            }
            this.f10468j = new Req();
            m14248c();
        } catch (Throwable th) {
            C2184lb.m14130a(th, "MapNetLocation", "<init>");
        }
    }

    /* renamed from: a */
    private static MapLocationModel m14252a(MapLocationModel knVar, String... strArr) {
        if (strArr == null || strArr.length == 0) {
            return MapLocFilter.m14293a().m14292a(knVar);
        }
        if (strArr[0].equals("shake")) {
            return MapLocFilter.m14293a().m14292a(knVar);
        }
        if (!strArr[0].equals("fusion")) {
            return knVar;
        }
        MapLocFilter.m14293a();
        return MapLocFilter.m14291b(knVar);
    }

    /* renamed from: a */
    private void m14253a(Context context) {
        try {
            if (context.checkCallingOrSelfPermission(C2109gm.m14871c("EYW5kcm9pZC5wZXJtaXNzaW9uLldSSVRFX1NFQ1VSRV9TRVRUSU5HUw==")) == 0) {
                this.f10460b = true;
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    private boolean m14254a(long j) {
        if (C2187le.m14097b() - j < 800) {
            long j2 = 0;
            if (C2180kr.m14243a(this.f10471m)) {
                j2 = C2187le.m14111a() - this.f10471m.getTime();
            }
            if (j2 <= 10000) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: c */
    private void m14248c() {
        try {
            if (this.f10465g == null) {
                this.f10465g = new C2179a(this, (byte) 0);
            }
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.net.wifi.WIFI_STATE_CHANGED");
            intentFilter.addAction("android.net.wifi.SCAN_RESULTS");
            this.f10459a.registerReceiver(this.f10465g, intentFilter);
            this.f10463e.m14177b(false);
            this.f10464f.m14199f();
        } catch (Throwable th) {
            C2184lb.m14130a(th, "MapNetLocation", "initBroadcastListener");
        }
    }

    /* renamed from: d */
    private MapLocationModel m14247d() throws Exception {
        String str;
        StringBuilder sb;
        MapLocationModel knVar = new MapLocationModel("");
        WifiManagerWrapper kvVar = this.f10463e;
        if (kvVar == null || !kvVar.m14171g()) {
            try {
                if (this.f10468j == null) {
                    this.f10468j = new Req();
                }
                this.f10468j.m14139a(this.f10459a, this.f10470l.isNeedAddress(), this.f10470l.isOffset(), this.f10464f, this.f10463e, this.f10467i, this.f10461c);
                MapParser kqVar = new MapParser();
                byte[] bArr = null;
                String str2 = "";
                try {
                    try {
                        ResponseEntity a = this.f10466h.m14153a(this.f10466h.m14154a(this.f10459a, this.f10468j.m14140a(), C2184lb.m14132a()));
                        if (a != null) {
                            bArr = a.f10314a;
                            str2 = a.f10316c;
                        }
                        if (bArr == null || bArr.length == 0) {
                            knVar.setErrorCode(4);
                            this.f10469k.append("please check the network");
                            if (!TextUtils.isEmpty(str2)) {
                                StringBuilder sb2 = this.f10469k;
                                sb2.append(" #csid:" + str2);
                            }
                            knVar.setLocationDetail(this.f10469k.toString());
                            return knVar;
                        }
                        String str3 = new String(bArr, "UTF-8");
                        if (str3.contains("\"status\":\"0\"")) {
                            return kqVar.m14246a(str3, this.f10459a, a);
                        }
                        if (str3.contains("</body></html>")) {
                            knVar.setErrorCode(5);
                            WifiManagerWrapper kvVar2 = this.f10463e;
                            if (kvVar2 == null || !kvVar2.m14181a(this.f10467i)) {
                                sb = this.f10469k;
                                str = "request may be intercepted";
                            } else {
                                sb = this.f10469k;
                                str = "make sure you are logged in to the network";
                            }
                            sb.append(str);
                            if (!TextUtils.isEmpty(str2)) {
                                StringBuilder sb3 = this.f10469k;
                                sb3.append(" #csid:" + str2);
                            }
                            knVar.setLocationDetail(this.f10469k.toString());
                            return knVar;
                        }
                        byte[] a2 = C2183kw.m14157a(bArr);
                        if (a2 == null) {
                            knVar.setErrorCode(5);
                            this.f10469k.append("decrypt response data error");
                            if (!TextUtils.isEmpty(str2)) {
                                StringBuilder sb4 = this.f10469k;
                                sb4.append(" #csid:" + str2);
                            }
                            knVar.setLocationDetail(this.f10469k.toString());
                            return knVar;
                        }
                        MapLocationModel a3 = kqVar.m14245a(a2);
                        if (a3 == null) {
                            MapLocationModel knVar2 = new MapLocationModel("");
                            knVar2.setErrorCode(5);
                            this.f10469k.append("location is null");
                            if (!TextUtils.isEmpty(str2)) {
                                StringBuilder sb5 = this.f10469k;
                                sb5.append(" #csid:" + str2);
                            }
                            knVar2.setLocationDetail(this.f10469k.toString());
                            return knVar2;
                        }
                        this.f10461c = a3.m14277a();
                        if (a3.getErrorCode() != 0) {
                            if (!TextUtils.isEmpty(str2)) {
                                a3.setLocationDetail(a3.getLocationDetail() + " #csid:" + str2);
                            }
                            return a3;
                        } else if (C2180kr.m14243a(a3)) {
                            a3.m14269e();
                            if (a3.getErrorCode() == 0 && a3.getLocationType() == 0) {
                                if ("-5".equals(a3.m14271d()) || "1".equals(a3.m14271d()) || "2".equals(a3.m14271d()) || Constants.VIA_REPORT_TYPE_MAKE_FRIEND.equals(a3.m14271d()) || "24".equals(a3.m14271d()) || "-1".equals(a3.m14271d())) {
                                    a3.setLocationType(5);
                                } else {
                                    a3.setLocationType(6);
                                }
                                this.f10469k.append(a3.m14271d());
                                if (!TextUtils.isEmpty(str2)) {
                                    StringBuilder sb6 = this.f10469k;
                                    sb6.append(" #csid:" + str2);
                                }
                                a3.setLocationDetail(this.f10469k.toString());
                            }
                            return a3;
                        } else {
                            String b = a3.m14275b();
                            a3.setErrorCode(6);
                            StringBuilder sb7 = this.f10469k;
                            StringBuilder sb8 = new StringBuilder("location faile retype:");
                            sb8.append(a3.m14271d());
                            sb8.append(" rdesc:");
                            if (b == null) {
                                b = "null";
                            }
                            sb8.append(b);
                            sb7.append(sb8.toString());
                            if (!TextUtils.isEmpty(str2)) {
                                StringBuilder sb9 = this.f10469k;
                                sb9.append(" #csid:" + str2);
                            }
                            a3.setLocationDetail(this.f10469k.toString());
                            return a3;
                        }
                    } catch (Throwable th) {
                        C2184lb.m14130a(th, "MapNetLocation", "getApsLoc req");
                        knVar.setErrorCode(4);
                        this.f10469k.append("please check the network");
                        knVar.setLocationDetail(this.f10469k.toString());
                        return knVar;
                    }
                } catch (Throwable th2) {
                    C2184lb.m14130a(th2, "MapNetLocation", "getApsLoc buildV4Dot2");
                    knVar.setErrorCode(3);
                    StringBuilder sb10 = this.f10469k;
                    sb10.append("buildV4Dot2 error " + th2.getMessage());
                    knVar.setLocationDetail(this.f10469k.toString());
                    return knVar;
                }
            } catch (Throwable th3) {
                C2184lb.m14130a(th3, "MapNetLocation", "getApsLoc");
                StringBuilder sb11 = this.f10469k;
                sb11.append("get parames error:" + th3.getMessage());
                knVar.setErrorCode(3);
                knVar.setLocationDetail(this.f10469k.toString());
                return knVar;
            }
        } else {
            knVar.setErrorCode(15);
            return knVar;
        }
    }

    /* renamed from: a */
    public final Inner_3dMap_location m14255a() {
        if (this.f10469k.length() > 0) {
            StringBuilder sb = this.f10469k;
            sb.delete(0, sb.length());
        }
        if (m14254a(this.f10462d) && C2180kr.m14243a(this.f10471m)) {
            return this.f10471m;
        }
        this.f10462d = C2187le.m14097b();
        if (this.f10459a == null) {
            this.f10469k.append("context is null");
            Inner_3dMap_location inner_3dMap_location = new Inner_3dMap_location("");
            inner_3dMap_location.setErrorCode(1);
            inner_3dMap_location.setLocationDetail(this.f10469k.toString());
            return inner_3dMap_location;
        }
        try {
            this.f10464f.m14199f();
        } catch (Throwable th) {
            C2184lb.m14130a(th, "MapNetLocation", "getLocation getCgiListParam");
        }
        try {
            this.f10463e.m14177b(true);
        } catch (Throwable th2) {
            C2184lb.m14130a(th2, "MapNetLocation", "getLocation getScanResultsParam");
        }
        try {
            this.f10471m = m14247d();
            this.f10471m = m14252a(this.f10471m, new String[0]);
        } catch (Throwable th3) {
            C2184lb.m14130a(th3, "MapNetLocation", "getLocation getScanResultsParam");
        }
        return this.f10471m;
    }

    /* renamed from: a */
    public final void m14250a(Inner_3dMap_locationOption inner_3dMap_locationOption) {
        this.f10470l = inner_3dMap_locationOption;
        if (this.f10470l == null) {
            this.f10470l = new Inner_3dMap_locationOption();
        }
        try {
            WifiManagerWrapper kvVar = this.f10463e;
            this.f10470l.isWifiActiveScan();
            kvVar.m14175c(this.f10470l.isWifiScan());
        } catch (Throwable unused) {
        }
        try {
            this.f10466h.m14156a(this.f10470l.getHttpTimeOut(), this.f10470l.getLocationProtocol().equals(Inner_3dMap_locationOption.Inner_3dMap_Enum_LocationProtocol.HTTPS));
        } catch (Throwable unused2) {
        }
    }

    /* renamed from: b */
    public final void m14249b() {
        this.f10460b = false;
        this.f10461c = null;
        try {
            if (!(this.f10459a == null || this.f10465g == null)) {
                this.f10459a.unregisterReceiver(this.f10465g);
            }
            if (this.f10464f != null) {
                this.f10464f.m14198g();
            }
            if (this.f10463e != null) {
                this.f10463e.m14170h();
            }
            this.f10465g = null;
        } catch (Throwable unused) {
            this.f10465g = null;
        }
    }
}
