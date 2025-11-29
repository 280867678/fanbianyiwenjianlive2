package com.umeng.commonsdk.proguard;

import android.content.Context;
import android.location.Location;
import android.location.LocationManager;
import com.umeng.commonsdk.statistics.common.MLog;
import com.umeng.commonsdk.statistics.common.ULog;
import com.umeng.commonsdk.utils.UMUtils;

/* renamed from: com.umeng.commonsdk.proguard.a */
/* loaded from: classes.dex */
public class UMSysLocation {

    /* renamed from: a */
    private static final String f4192a = "UMSysLocation";

    /* renamed from: c */
    private static final int f4193c = 10000;

    /* renamed from: b */
    private LocationManager f4194b;

    /* renamed from: d */
    private Context f4195d;

    /* renamed from: e */
    private UMSysLocationListener f4196e;

    private UMSysLocation() {
    }

    /* renamed from: a */
    public synchronized void m10777a(UMSysLocationListener cVar) {
        Context context;
        Location location;
        ULog.m10325i(f4192a, "getSystemLocation");
        if (!(cVar == null || (context = this.f4195d) == null)) {
            this.f4196e = cVar;
            boolean checkPermission = UMUtils.checkPermission(context, "android.permission.ACCESS_COARSE_LOCATION");
            boolean checkPermission2 = UMUtils.checkPermission(this.f4195d, "android.permission.ACCESS_FINE_LOCATION");
            if (!checkPermission && !checkPermission2) {
                UMSysLocationListener cVar2 = this.f4196e;
                if (cVar2 != null) {
                    cVar2.mo10673a(null);
                }
                return;
            }
            LocationManager locationManager = this.f4194b;
            if (locationManager != null) {
                boolean isProviderEnabled = locationManager.isProviderEnabled("gps");
                boolean isProviderEnabled2 = this.f4194b.isProviderEnabled("network");
                if (isProviderEnabled || isProviderEnabled2) {
                    ULog.m10325i(f4192a, "getLastKnownLocation(LocationManager.PASSIVE_PROVIDER)");
                    if (checkPermission2) {
                        location = this.f4194b.getLastKnownLocation("passive");
                    } else if (checkPermission) {
                        location = this.f4194b.getLastKnownLocation("network");
                    }
                    this.f4196e.mo10673a(location);
                }
                location = null;
                this.f4196e.mo10673a(location);
            }
        }
    }

    public UMSysLocation(Context context) {
        if (context == null) {
            MLog.m10364e("Context参数不能为null");
            return;
        }
        this.f4195d = context.getApplicationContext();
        this.f4194b = (LocationManager) context.getApplicationContext().getSystemService("location");
    }

    /* renamed from: a */
    public synchronized void m10778a() {
        ULog.m10325i(f4192a, "destroy");
        if (this.f4194b != null) {
            this.f4194b = null;
        }
    }
}
