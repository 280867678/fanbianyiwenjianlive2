package androidx.core.e;

import android.location.LocationManager;
import android.os.Build;
import androidx.annotation.NonNull;

/* compiled from: LocationManagerCompat.java */
/* loaded from: classes.dex */
public final class a {
    private a() {
    }

    public static boolean a(@NonNull LocationManager locationManager) {
        if (Build.VERSION.SDK_INT >= 28) {
            return locationManager.isLocationEnabled();
        }
        return locationManager.isProviderEnabled("network") || locationManager.isProviderEnabled("gps");
    }
}
