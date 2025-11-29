package com.p232b;

import android.content.Context;
import android.text.TextUtils;
import com.amap.api.location.AMapLocation;
import com.tencent.imsdk.BaseConstants;
import java.util.List;
import org.json.JSONObject;

/* renamed from: com.b.da */
/* loaded from: classes.dex */
public final class LastLocationManager {

    /* renamed from: b */
    static LastLocationInfo f13093b;

    /* renamed from: e */
    static C2674p f13094e;

    /* renamed from: g */
    static long f13095g;

    /* renamed from: a */
    String f13096a = null;

    /* renamed from: c */
    LastLocationInfo f13097c = null;

    /* renamed from: d */
    LastLocationInfo f13098d = null;

    /* renamed from: f */
    long f13099f = 0;

    /* renamed from: h */
    boolean f13100h = false;

    /* renamed from: i */
    private Context f13101i;

    public LastLocationManager(Context context) {
        this.f13101i = context.getApplicationContext();
    }

    /* renamed from: e */
    private void m11871e() {
        if (f13093b == null || C2613cu.m11989b() - f13095g > 180000) {
            LastLocationInfo f = m11870f();
            f13095g = C2613cu.m11989b();
            if (f != null && C2613cu.m11998a(f.m12238a())) {
                f13093b = f;
            }
        }
    }

    /* renamed from: f */
    private LastLocationInfo m11870f() {
        LastLocationInfo ccVar;
        Throwable th;
        byte[] d;
        byte[] d2;
        String str = null;
        if (this.f13101i == null) {
            return null;
        }
        m11877a();
        try {
        } catch (Throwable th2) {
            th = th2;
            ccVar = null;
        }
        if (f13094e == null) {
            return null;
        }
        List b = f13094e.m11624b("_id=1", LastLocationInfo.class);
        if (b == null || b.size() <= 0) {
            ccVar = null;
        } else {
            ccVar = (LastLocationInfo) b.get(0);
            try {
                byte[] b2 = C2643di.m11789b(ccVar.m12232c());
                str = (b2 == null || b2.length <= 0 || (d2 = C2591ca.m12261d(b2, this.f13096a)) == null || d2.length <= 0) ? null : new String(d2, "UTF-8");
                byte[] b3 = C2643di.m11789b(ccVar.m12234b());
                if (b3 != null && b3.length > 0 && (d = C2591ca.m12261d(b3, this.f13096a)) != null && d.length > 0) {
                    str = new String(d, "UTF-8");
                }
                ccVar.m12235a(str);
            } catch (Throwable th3) {
                th = th3;
                C2607cm.m12093a(th, "LastLocationManager", "readLastFix");
                return ccVar;
            }
        }
        if (!TextUtils.isEmpty(str)) {
            AMapLocation aMapLocation = new AMapLocation("");
            C2607cm.m12098a(aMapLocation, new JSONObject(str));
            if (C2613cu.m11981b(aMapLocation)) {
                ccVar.m12236a(aMapLocation);
            }
        }
        return ccVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x004f, code lost:
        if (com.p232b.C2613cu.m11993a(com.p232b.LastLocationManager.f13093b.m12234b(), r9) != false) goto L_0x0051;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.amap.api.location.AMapLocation m11875a(com.amap.api.location.AMapLocation r8, java.lang.String r9, long r10) {
        /*
            r7 = this;
            if (r8 != 0) goto L_0x0003
            return r8
        L_0x0003:
            int r0 = r8.getErrorCode()
            if (r0 == 0) goto L_0x0079
            int r0 = r8.getLocationType()
            r1 = 1
            if (r0 == r1) goto L_0x0079
            int r0 = r8.getErrorCode()
            r2 = 7
            if (r0 != r2) goto L_0x0018
            goto L_0x0079
        L_0x0018:
            r7.m11871e()     // Catch: Throwable -> 0x0071
            com.b.cc r0 = com.p232b.LastLocationManager.f13093b     // Catch: Throwable -> 0x0071
            if (r0 == 0) goto L_0x0070
            com.b.cc r0 = com.p232b.LastLocationManager.f13093b     // Catch: Throwable -> 0x0071
            com.amap.api.location.AMapLocation r0 = r0.m12238a()     // Catch: Throwable -> 0x0071
            if (r0 != 0) goto L_0x0028
            goto L_0x0070
        L_0x0028:
            r0 = 0
            boolean r2 = android.text.TextUtils.isEmpty(r9)     // Catch: Throwable -> 0x0071
            if (r2 == 0) goto L_0x0045
            long r2 = com.p232b.C2613cu.m11989b()     // Catch: Throwable -> 0x0071
            com.b.cc r9 = com.p232b.LastLocationManager.f13093b     // Catch: Throwable -> 0x0071
            long r4 = r9.m12231d()     // Catch: Throwable -> 0x0071
            long r2 = r2 - r4
            r4 = 0
            int r9 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r9 < 0) goto L_0x0052
            int r9 = (r2 > r10 ? 1 : (r2 == r10 ? 0 : -1))
            if (r9 > 0) goto L_0x0052
            goto L_0x0051
        L_0x0045:
            com.b.cc r10 = com.p232b.LastLocationManager.f13093b     // Catch: Throwable -> 0x0071
            java.lang.String r10 = r10.m12234b()     // Catch: Throwable -> 0x0071
            boolean r9 = com.p232b.C2613cu.m11993a(r10, r9)     // Catch: Throwable -> 0x0071
            if (r9 == 0) goto L_0x0052
        L_0x0051:
            r0 = 1
        L_0x0052:
            if (r0 == 0) goto L_0x0079
            com.b.cc r9 = com.p232b.LastLocationManager.f13093b     // Catch: Throwable -> 0x0071
            com.amap.api.location.AMapLocation r9 = r9.m12238a()     // Catch: Throwable -> 0x0071
            r10 = 9
            r9.setLocationType(r10)     // Catch: Throwable -> 0x006b
            r9.setFixLastLocation(r1)     // Catch: Throwable -> 0x006b
            java.lang.String r8 = r8.getLocationDetail()     // Catch: Throwable -> 0x006b
            r9.setLocationDetail(r8)     // Catch: Throwable -> 0x006b
            r8 = r9
            goto L_0x0079
        L_0x006b:
            r8 = move-exception
            r6 = r9
            r9 = r8
            r8 = r6
            goto L_0x0072
        L_0x0070:
            return r8
        L_0x0071:
            r9 = move-exception
        L_0x0072:
            java.lang.String r10 = "LastLocationManager"
            java.lang.String r11 = "fixLastLocation"
            com.p232b.C2607cm.m12093a(r9, r10, r11)
        L_0x0079:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p232b.LastLocationManager.m11875a(com.amap.api.location.AMapLocation, java.lang.String, long):com.amap.api.location.AMapLocation");
    }

    /* renamed from: a */
    public final void m11877a() {
        if (!this.f13100h) {
            try {
                if (this.f13096a == null) {
                    this.f13096a = C2591ca.m12268a("MD5", C2641dh.m11799v(this.f13101i));
                }
                if (f13094e == null) {
                    f13094e = new C2674p(this.f13101i, C2674p.m11635a((Class<? extends AbstractC2673o>) SdCardDbCreator.class), C2613cu.m11956i());
                }
            } catch (Throwable th) {
                C2607cm.m12093a(th, "LastLocationManager", "<init>:DBOperation");
            }
            this.f13100h = true;
        }
    }

    /* renamed from: a */
    public final boolean m11876a(AMapLocation aMapLocation, String str) {
        if (this.f13101i != null && aMapLocation != null && C2613cu.m11998a(aMapLocation) && aMapLocation.getLocationType() != 2 && !aMapLocation.isMock() && !aMapLocation.isFixLastLocation()) {
            LastLocationInfo ccVar = new LastLocationInfo();
            ccVar.m12236a(aMapLocation);
            if (aMapLocation.getLocationType() == 1) {
                ccVar.m12235a((String) null);
            } else {
                ccVar.m12235a(str);
            }
            try {
                f13093b = ccVar;
                f13095g = C2613cu.m11989b();
                this.f13097c = ccVar;
                if (this.f13098d != null && C2613cu.m11997a(this.f13098d.m12238a(), ccVar.m12238a()) <= 500.0f) {
                    return false;
                }
                if (C2613cu.m11989b() - this.f13099f > BaseConstants.DEFAULT_MSG_TIMEOUT) {
                    return true;
                }
            } catch (Throwable th) {
                C2607cm.m12093a(th, "LastLocationManager", "setLastFix");
            }
        }
        return false;
    }

    /* renamed from: b */
    public final AMapLocation m11874b() {
        m11871e();
        LastLocationInfo ccVar = f13093b;
        if (ccVar != null && C2613cu.m11998a(ccVar.m12238a())) {
            return f13093b.m12238a();
        }
        return null;
    }

    /* renamed from: c */
    public final void m11873c() {
        try {
            m11872d();
            this.f13099f = 0L;
            this.f13100h = false;
            this.f13097c = null;
            this.f13098d = null;
        } catch (Throwable th) {
            C2607cm.m12093a(th, "LastLocationManager", "destroy");
        }
    }

    /* renamed from: d */
    public final void m11872d() {
        String str;
        try {
            m11877a();
            if (!(this.f13097c == null || !C2613cu.m11998a(this.f13097c.m12238a()) || f13094e == null || this.f13097c == this.f13098d || this.f13097c.m12231d() != 0)) {
                String str2 = this.f13097c.m12238a().toStr();
                String b = this.f13097c.m12234b();
                this.f13098d = this.f13097c;
                String str3 = null;
                if (!TextUtils.isEmpty(str2)) {
                    str = C2643di.m11788b(C2591ca.m12262c(str2.getBytes("UTF-8"), this.f13096a));
                    if (!TextUtils.isEmpty(b)) {
                        str3 = C2643di.m11788b(C2591ca.m12262c(b.getBytes("UTF-8"), this.f13096a));
                    }
                } else {
                    str = null;
                }
                if (!TextUtils.isEmpty(str)) {
                    LastLocationInfo ccVar = new LastLocationInfo();
                    ccVar.m12233b(str);
                    ccVar.m12237a(C2613cu.m11989b());
                    ccVar.m12235a(str3);
                    f13094e.m11631a(ccVar, "_id=1");
                    this.f13099f = C2613cu.m11989b();
                    if (f13093b != null) {
                        f13093b.m12237a(C2613cu.m11989b());
                    }
                }
            }
        } catch (Throwable th) {
            C2607cm.m12093a(th, "LastLocationManager", "saveLastFix");
        }
    }
}
