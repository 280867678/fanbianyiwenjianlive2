package com.flurry.sdk;

import android.location.Location;
import android.os.Build;
import android.support.annotation.NonNull;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class iv extends jm {

    /* renamed from: a  reason: collision with root package name */
    public final int f2242a;

    /* renamed from: b  reason: collision with root package name */
    public boolean f2243b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f2244c;

    /* renamed from: d  reason: collision with root package name */
    public final Location f2245d;

    public iv(int i2, boolean z, boolean z2, @NonNull Location location) {
        this.f2242a = i2;
        this.f2243b = z;
        this.f2244c = z2;
        this.f2245d = location;
    }

    @Override // com.flurry.sdk.jm, com.flurry.sdk.jp
    public final JSONObject a() throws JSONException {
        Location location;
        double d2;
        boolean z;
        double d3;
        JSONObject a2 = super.a();
        a2.put("fl.report.location.enabled", this.f2243b);
        if (this.f2243b) {
            a2.put("fl.location.permission.status", this.f2244c);
            if (this.f2244c && (location = this.f2245d) != null) {
                boolean z2 = false;
                double d4 = 0.0d;
                if (Build.VERSION.SDK_INT >= 26) {
                    d4 = location.getVerticalAccuracyMeters();
                    d3 = this.f2245d.getBearingAccuracyDegrees();
                    d2 = this.f2245d.getSpeedAccuracyMetersPerSecond();
                    z2 = this.f2245d.hasBearingAccuracy();
                    z = this.f2245d.hasSpeedAccuracy();
                } else {
                    d3 = 0.0d;
                    d2 = 0.0d;
                    z = false;
                }
                a2.put("fl.precision.value", this.f2242a);
                a2.put("fl.latitude.value", this.f2245d.getLatitude());
                a2.put("fl.longitude.value", this.f2245d.getLongitude());
                a2.put("fl.horizontal.accuracy.value", this.f2245d.getAccuracy());
                a2.put("fl.time.epoch.value", this.f2245d.getTime());
                if (Build.VERSION.SDK_INT >= 17) {
                    a2.put("fl.time.uptime.value", TimeUnit.NANOSECONDS.toMillis(this.f2245d.getElapsedRealtimeNanos()));
                }
                a2.put("fl.altitude.value", this.f2245d.getAltitude());
                a2.put("fl.vertical.accuracy.value", d4);
                a2.put("fl.bearing.value", this.f2245d.getBearing());
                a2.put("fl.speed.value", this.f2245d.getSpeed());
                a2.put("fl.bearing.accuracy.available", z2);
                a2.put("fl.speed.accuracy.available", z);
                a2.put("fl.bearing.accuracy.degrees", d3);
                a2.put("fl.speed.accuracy.meters.per.sec", d2);
            }
        }
        return a2;
    }
}
