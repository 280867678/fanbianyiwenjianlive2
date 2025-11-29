package androidx.core.location;

import android.annotation.SuppressLint;
import android.location.GnssStatus;
import android.location.GpsStatus;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: classes.dex */
public abstract class GnssStatusCompat {

    /* loaded from: classes.dex */
    public static abstract class Callback {
        /* renamed from: a */
        public void m39907a() {
        }

        /* renamed from: a */
        public void m39906a(@IntRange(from = 0) int i) {
        }

        /* renamed from: a */
        public void m39905a(@NonNull GnssStatusCompat gnssStatusCompat) {
        }

        /* renamed from: b */
        public void m39904b() {
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface ConstellationType {
    }

    @NonNull
    /* renamed from: a */
    public static GnssStatusCompat m39909a(@NonNull GnssStatus gnssStatus) {
        return new GnssStatusWrapper(gnssStatus);
    }

    @NonNull
    @SuppressLint({"ReferencesDeprecated"})
    /* renamed from: a */
    public static GnssStatusCompat m39908a(@NonNull GpsStatus gpsStatus) {
        return new GpsStatusWrapper(gpsStatus);
    }
}
