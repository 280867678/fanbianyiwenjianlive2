package com.p232b;

import com.amap.api.location.AMapLocation;
import com.autonavi.aps.amapapi.model.AMapLocationServer;
import com.tencent.imsdk.BaseConstants;

/* renamed from: com.b.bt */
/* loaded from: classes.dex */
public final class LocFilter {

    /* renamed from: a */
    AMapLocationServer f12647a = null;

    /* renamed from: b */
    long f12648b = 0;

    /* renamed from: c */
    long f12649c = 0;

    /* renamed from: h */
    private boolean f12654h = true;

    /* renamed from: d */
    int f12650d = 0;

    /* renamed from: e */
    long f12651e = 0;

    /* renamed from: f */
    AMapLocation f12652f = null;

    /* renamed from: g */
    long f12653g = 0;

    /* renamed from: b */
    private AMapLocationServer m12359b(AMapLocationServer aMapLocationServer) {
        int i;
        if (C2613cu.m11995a(aMapLocationServer)) {
            if (!this.f12654h || !C2605cl.m12138b(aMapLocationServer.getTime())) {
                i = this.f12650d;
            } else if (aMapLocationServer.getLocationType() == 5 || aMapLocationServer.getLocationType() == 6) {
                i = 4;
            }
            aMapLocationServer.setLocationType(i);
        }
        return aMapLocationServer;
    }

    /* renamed from: a */
    public final AMapLocation m12362a(AMapLocation aMapLocation) {
        if (!C2613cu.m11998a(aMapLocation)) {
            return aMapLocation;
        }
        long b = C2613cu.m11989b() - this.f12653g;
        this.f12653g = C2613cu.m11989b();
        if (b > 5000) {
            return aMapLocation;
        }
        AMapLocation aMapLocation2 = this.f12652f;
        if (aMapLocation2 == null) {
            this.f12652f = aMapLocation;
            return aMapLocation;
        } else if (1 != aMapLocation2.getLocationType() && !"gps".equalsIgnoreCase(this.f12652f.getProvider())) {
            this.f12652f = aMapLocation;
            return aMapLocation;
        } else if (this.f12652f.getAltitude() == aMapLocation.getAltitude() && this.f12652f.getLongitude() == aMapLocation.getLongitude()) {
            this.f12652f = aMapLocation;
            return aMapLocation;
        } else {
            long abs = Math.abs(aMapLocation.getTime() - this.f12652f.getTime());
            if (BaseConstants.DEFAULT_MSG_TIMEOUT < abs) {
                this.f12652f = aMapLocation;
                return aMapLocation;
            } else if (C2613cu.m11997a(aMapLocation, this.f12652f) > (((this.f12652f.getSpeed() + aMapLocation.getSpeed()) * ((float) abs)) / 2000.0f) + ((this.f12652f.getAccuracy() + aMapLocation.getAccuracy()) * 2.0f) + 3000.0f) {
                return this.f12652f;
            } else {
                this.f12652f = aMapLocation;
                return aMapLocation;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:62:0x0116, code lost:
        if (r11 < com.tencent.imsdk.BaseConstants.DEFAULT_MSG_TIMEOUT) goto L_0x00fb;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0129, code lost:
        if ((r9 - r2) > com.tencent.imsdk.BaseConstants.DEFAULT_MSG_TIMEOUT) goto L_0x00d1;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.autonavi.aps.amapapi.model.AMapLocationServer m12361a(com.autonavi.aps.amapapi.model.AMapLocationServer r21) {
        /*
            Method dump skipped, instructions count: 300
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p232b.LocFilter.m12361a(com.autonavi.aps.amapapi.model.AMapLocationServer):com.autonavi.aps.amapapi.model.AMapLocationServer");
    }

    /* renamed from: a */
    public final void m12363a() {
        this.f12647a = null;
        this.f12648b = 0L;
        this.f12649c = 0L;
        this.f12652f = null;
        this.f12653g = 0L;
    }

    /* renamed from: a */
    public final void m12360a(boolean z) {
        this.f12654h = z;
    }
}
