package com.flurry.sdk;

import android.location.Location;
import android.os.Build;
import android.support.annotation.NonNull;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.flurry.sdk.iv */
/* loaded from: classes.dex */
public final class C1374iv extends AbstractC1393jm {

    /* renamed from: a */
    public final int f3069a;

    /* renamed from: b */
    public boolean f3070b;

    /* renamed from: c */
    public boolean f3071c;

    /* renamed from: d */
    public final Location f3072d;

    public C1374iv(int i, boolean z, boolean z2, @NonNull Location location) {
        this.f3069a = i;
        this.f3070b = z;
        this.f3071c = z2;
        this.f3072d = location;
    }

    @Override // com.flurry.sdk.AbstractC1393jm, com.flurry.sdk.AbstractC1396jp
    /* renamed from: a */
    public final JSONObject mo19326a() throws JSONException {
        Location location;
        double d;
        boolean z;
        double d2;
        JSONObject a = super.mo19326a();
        a.put("fl.report.location.enabled", this.f3070b);
        if (this.f3070b) {
            a.put("fl.location.permission.status", this.f3071c);
            if (this.f3071c && (location = this.f3072d) != null) {
                boolean z2 = false;
                double d3 = 0.0d;
                if (Build.VERSION.SDK_INT >= 26) {
                    d3 = location.getVerticalAccuracyMeters();
                    d2 = this.f3072d.getBearingAccuracyDegrees();
                    d = this.f3072d.getSpeedAccuracyMetersPerSecond();
                    z2 = this.f3072d.hasBearingAccuracy();
                    z = this.f3072d.hasSpeedAccuracy();
                } else {
                    d2 = 0.0d;
                    d = 0.0d;
                    z = false;
                }
                a.put("fl.precision.value", this.f3069a);
                a.put("fl.latitude.value", this.f3072d.getLatitude());
                a.put("fl.longitude.value", this.f3072d.getLongitude());
                a.put("fl.horizontal.accuracy.value", this.f3072d.getAccuracy());
                a.put("fl.time.epoch.value", this.f3072d.getTime());
                if (Build.VERSION.SDK_INT >= 17) {
                    a.put("fl.time.uptime.value", TimeUnit.NANOSECONDS.toMillis(this.f3072d.getElapsedRealtimeNanos()));
                }
                a.put("fl.altitude.value", this.f3072d.getAltitude());
                a.put("fl.vertical.accuracy.value", d3);
                a.put("fl.bearing.value", this.f3072d.getBearing());
                a.put("fl.speed.value", this.f3072d.getSpeed());
                a.put("fl.bearing.accuracy.available", z2);
                a.put("fl.speed.accuracy.available", z);
                a.put("fl.bearing.accuracy.degrees", d2);
                a.put("fl.speed.accuracy.meters.per.sec", d);
            }
        }
        return a;
    }
}
