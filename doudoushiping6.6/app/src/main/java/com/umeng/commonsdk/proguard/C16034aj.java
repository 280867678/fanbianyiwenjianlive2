package com.umeng.commonsdk.proguard;

import android.content.Context;
import android.location.Location;
import android.location.LocationManager;
import com.umeng.commonsdk.p406a.C15963a;
import com.umeng.commonsdk.statistics.p407a.C16115d;
import com.umeng.commonsdk.statistics.p407a.C16138j;
import com.umeng.socialize.p418c.C16310c;

/* renamed from: com.umeng.commonsdk.proguard.aj */
/* loaded from: classes5.dex */
public class C16034aj {

    /* renamed from: a */
    private static final String f49800a = "UMSysLocation";

    /* renamed from: c */
    private static final int f49801c = 10000;

    /* renamed from: b */
    private LocationManager f49802b;

    /* renamed from: d */
    private Context f49803d;

    /* renamed from: e */
    private AbstractC16040an f49804e;

    private C16034aj() {
    }

    public C16034aj(Context context) {
        if (context == null) {
            C16115d.m23949e("Context参数不能为null");
            return;
        }
        this.f49803d = context.getApplicationContext();
        this.f49802b = (LocationManager) context.getApplicationContext().getSystemService(C16310c.f50908v);
    }

    /* renamed from: a */
    public synchronized void m24415a(AbstractC16040an anVar) {
        Location location;
        C16138j.m23900a(f49800a, "getSystemLocation");
        if (!(anVar == null || this.f49803d == null)) {
            this.f49804e = anVar;
            if (!C15963a.m24730f(this.f49803d, "android.permission.ACCESS_COARSE_LOCATION") && !C15963a.m24730f(this.f49803d, "android.permission.ACCESS_FINE_LOCATION")) {
                if (this.f49804e != null) {
                    this.f49804e.mo24410a(null);
                }
                return;
            }
            if (this.f49802b != null) {
                boolean isProviderEnabled = this.f49802b.isProviderEnabled("gps");
                boolean isProviderEnabled2 = this.f49802b.isProviderEnabled("network");
                if (isProviderEnabled || isProviderEnabled2) {
                    C16138j.m23900a(f49800a, "getLastKnownLocation(LocationManager.PASSIVE_PROVIDER)");
                    if (C15963a.m24730f(this.f49803d, "android.permission.ACCESS_FINE_LOCATION")) {
                        location = this.f49802b.getLastKnownLocation("passive");
                    } else if (C15963a.m24730f(this.f49803d, "android.permission.ACCESS_COARSE_LOCATION")) {
                        location = this.f49802b.getLastKnownLocation("network");
                    }
                    this.f49804e.mo24410a(location);
                }
                location = null;
                this.f49804e.mo24410a(location);
            }
        }
    }

    /* renamed from: a */
    public synchronized void m24416a() {
        C16138j.m23900a(f49800a, "destroy");
        if (this.f49802b != null) {
            this.f49802b = null;
        }
    }
}
