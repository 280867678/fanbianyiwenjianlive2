package androidx.core.location;

import android.location.GnssStatus;
import androidx.core.util.Preconditions;

/* loaded from: classes.dex */
public class GnssStatusWrapper extends GnssStatusCompat {

    /* renamed from: a */
    public final GnssStatus f3341a;

    public GnssStatusWrapper(GnssStatus gnssStatus) {
        Preconditions.m39784a(gnssStatus);
        this.f3341a = gnssStatus;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GnssStatusWrapper)) {
            return false;
        }
        return this.f3341a.equals(((GnssStatusWrapper) obj).f3341a);
    }

    public int hashCode() {
        return this.f3341a.hashCode();
    }
}
