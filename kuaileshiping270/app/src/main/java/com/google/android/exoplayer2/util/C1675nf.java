package com.google.android.exoplayer2.util;

import android.location.Location;
import android.os.Build;
import androidx.annotation.NonNull;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.google.android.exoplayer2.util.nf */
/* loaded from: classes6.dex */
public final class C1675nf extends AbstractC1358eg {
    public final int OooO0O0;
    public boolean OooO0OO;
    public boolean OooO0Oo;
    public final Location OooO0o0;

    public C1675nf(int i, boolean z, boolean z2, @NonNull Location location) {
        this.OooO0O0 = i;
        this.OooO0OO = z;
        this.OooO0Oo = z2;
        this.OooO0o0 = location;
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1358eg, com.google.android.exoplayer2.util.AbstractC1465hg
    /* renamed from: a */
    public final JSONObject mo939a() throws JSONException {
        Location location;
        double d;
        boolean z;
        double d2;
        JSONObject a = super.mo939a();
        a.put("fl.report.location.enabled", this.OooO0OO);
        if (this.OooO0OO) {
            a.put("fl.location.permission.status", this.OooO0Oo);
            if (this.OooO0Oo && (location = this.OooO0o0) != null) {
                boolean z2 = false;
                double d3 = 0.0d;
                if (Build.VERSION.SDK_INT >= 26) {
                    d3 = location.getVerticalAccuracyMeters();
                    d2 = this.OooO0o0.getBearingAccuracyDegrees();
                    d = this.OooO0o0.getSpeedAccuracyMetersPerSecond();
                    z2 = this.OooO0o0.hasBearingAccuracy();
                    z = this.OooO0o0.hasSpeedAccuracy();
                } else {
                    d2 = 0.0d;
                    d = 0.0d;
                    z = false;
                }
                a.put("fl.precision.value", this.OooO0O0);
                a.put("fl.latitude.value", this.OooO0o0.getLatitude());
                a.put("fl.longitude.value", this.OooO0o0.getLongitude());
                a.put("fl.horizontal.accuracy.value", this.OooO0o0.getAccuracy());
                a.put("fl.time.epoch.value", this.OooO0o0.getTime());
                if (Build.VERSION.SDK_INT >= 17) {
                    a.put("fl.time.uptime.value", TimeUnit.NANOSECONDS.toMillis(this.OooO0o0.getElapsedRealtimeNanos()));
                }
                a.put("fl.altitude.value", this.OooO0o0.getAltitude());
                a.put("fl.vertical.accuracy.value", d3);
                a.put("fl.bearing.value", this.OooO0o0.getBearing());
                a.put("fl.speed.value", this.OooO0o0.getSpeed());
                a.put("fl.bearing.accuracy.available", z2);
                a.put("fl.speed.accuracy.available", z);
                a.put("fl.bearing.accuracy.degrees", d2);
                a.put("fl.speed.accuracy.meters.per.sec", d);
            }
        }
        return a;
    }
}
