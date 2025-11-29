package androidx.core.location;

import android.location.GpsSatellite;
import android.location.GpsStatus;
import androidx.core.util.Preconditions;
import java.util.Iterator;

/* loaded from: classes.dex */
public class GpsStatusWrapper extends GnssStatusCompat {

    /* renamed from: a */
    public final GpsStatus f3342a;

    /* renamed from: c */
    public Iterator<GpsSatellite> f3344c;

    /* renamed from: b */
    public int f3343b = -1;

    /* renamed from: d */
    public int f3345d = -1;

    /* renamed from: e */
    public GpsSatellite f3346e = null;

    public GpsStatusWrapper(GpsStatus gpsStatus) {
        Preconditions.m39784a(gpsStatus);
        this.f3342a = gpsStatus;
        this.f3344c = this.f3342a.getSatellites().iterator();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GpsStatusWrapper)) {
            return false;
        }
        return this.f3342a.equals(((GpsStatusWrapper) obj).f3342a);
    }

    public int hashCode() {
        return this.f3342a.hashCode();
    }
}
