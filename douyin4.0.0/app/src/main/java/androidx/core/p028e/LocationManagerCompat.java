package androidx.core.p028e;

import android.location.LocationManager;
import android.os.Build;
import androidx.annotation.NonNull;

/* renamed from: androidx.core.e.a */
/* loaded from: classes.dex */
public final class LocationManagerCompat {
    /* renamed from: a */
    public static boolean m39567a(@NonNull LocationManager locationManager) {
        if (Build.VERSION.SDK_INT >= 28) {
            return locationManager.isLocationEnabled();
        }
        return locationManager.isProviderEnabled("network") || locationManager.isProviderEnabled("gps");
    }

    private LocationManagerCompat() {
    }
}
