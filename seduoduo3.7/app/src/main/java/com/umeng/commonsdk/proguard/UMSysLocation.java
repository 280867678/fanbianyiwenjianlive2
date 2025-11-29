package com.umeng.commonsdk.proguard;

import android.content.Context;
import android.location.Location;
import android.location.LocationManager;
import android.os.Build;
import com.umeng.commonsdk.statistics.common.MLog;
import com.umeng.commonsdk.statistics.common.ULog;
import com.umeng.commonsdk.utils.UMUtils;

/* renamed from: com.umeng.commonsdk.proguard.a */
/* loaded from: classes2.dex */
public class UMSysLocation {

    /* renamed from: a */
    public LocationManager f34499a;

    /* renamed from: b */
    public Context f34500b;

    /* renamed from: c */
    public UMSysLocationListener f34501c;

    public UMSysLocation() {
    }

    /* renamed from: a */
    public synchronized void m6960a(UMSysLocationListener cVar) {
        boolean z;
        boolean z2;
        Location location;
        ULog.m6601b("UMSysLocation", "getSystemLocation");
        if (!(cVar == null || this.f34500b == null)) {
            this.f34501c = cVar;
            boolean a = UMUtils.m6330a(this.f34500b, "android.permission.ACCESS_COARSE_LOCATION");
            boolean a2 = UMUtils.m6330a(this.f34500b, "android.permission.ACCESS_FINE_LOCATION");
            if (!a && !a2) {
                if (this.f34501c != null) {
                    this.f34501c.mo6878a(null);
                }
                return;
            }
            if (this.f34499a != null) {
                if (Build.VERSION.SDK_INT >= 21) {
                    z2 = this.f34499a.isProviderEnabled("gps");
                    z = this.f34499a.isProviderEnabled("network");
                } else {
                    z2 = a2 ? this.f34499a.isProviderEnabled("gps") : false;
                    z = a ? this.f34499a.isProviderEnabled("network") : false;
                }
                if (z2 || z) {
                    ULog.m6601b("UMSysLocation", "getLastKnownLocation(LocationManager.PASSIVE_PROVIDER)");
                    if (a2) {
                        location = this.f34499a.getLastKnownLocation("passive");
                    } else if (a) {
                        location = this.f34499a.getLastKnownLocation("network");
                    }
                    this.f34501c.mo6878a(location);
                }
                location = null;
                this.f34501c.mo6878a(location);
            }
        }
    }

    public UMSysLocation(Context context) {
        if (context == null) {
            MLog.m6627b("Context参数不能为null");
            return;
        }
        this.f34500b = context.getApplicationContext();
        this.f34499a = (LocationManager) context.getApplicationContext().getSystemService("location");
    }

    /* renamed from: a */
    public synchronized void m6961a() {
        ULog.m6601b("UMSysLocation", "destroy");
        if (this.f34499a != null) {
            this.f34499a = null;
        }
    }
}
