package tencent.p740x3;

import android.location.Location;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* renamed from: tencent.x3.b6 */
/* loaded from: classes.dex */
public final class C6354b6 extends AbstractC6601t6 {

    /* renamed from: b */
    public boolean f24139b;

    /* renamed from: c */
    public boolean f24140c;

    /* renamed from: d */
    public final Location f24141d;

    public C6354b6(int i, boolean z, boolean z2, Location location) {
        this.f24139b = z;
        this.f24140c = z2;
        this.f24141d = location;
    }

    @Override // tencent.p740x3.AbstractC6601t6
    /* renamed from: a */
    public final JSONObject mo1463a() {
        Location location;
        JSONObject a = super.mo1463a();
        a.put("fl.report.location.enabled", this.f24139b);
        if (this.f24139b) {
            a.put("fl.location.permission.status", this.f24140c);
            if (this.f24140c && (location = this.f24141d) != null) {
                boolean hasBearingAccuracy = this.f24141d.hasBearingAccuracy();
                boolean hasSpeedAccuracy = this.f24141d.hasSpeedAccuracy();
                a.put("fl.precision.value", -1);
                a.put("fl.latitude.value", this.f24141d.getLatitude());
                a.put("fl.longitude.value", this.f24141d.getLongitude());
                a.put("fl.horizontal.accuracy.value", this.f24141d.getAccuracy());
                a.put("fl.time.epoch.value", this.f24141d.getTime());
                a.put("fl.time.uptime.value", TimeUnit.NANOSECONDS.toMillis(this.f24141d.getElapsedRealtimeNanos()));
                a.put("fl.altitude.value", this.f24141d.getAltitude());
                a.put("fl.vertical.accuracy.value", location.getVerticalAccuracyMeters());
                a.put("fl.bearing.value", this.f24141d.getBearing());
                a.put("fl.speed.value", this.f24141d.getSpeed());
                a.put("fl.bearing.accuracy.available", hasBearingAccuracy);
                a.put("fl.speed.accuracy.available", hasSpeedAccuracy);
                a.put("fl.bearing.accuracy.degrees", this.f24141d.getBearingAccuracyDegrees());
                a.put("fl.speed.accuracy.meters.per.sec", this.f24141d.getSpeedAccuracyMetersPerSecond());
            }
        }
        return a;
    }
}
