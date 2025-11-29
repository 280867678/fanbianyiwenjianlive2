package com.kwad.sdk.utils;

import android.content.Context;
import android.location.Location;
import android.location.LocationManager;
import androidx.core.content.ContextCompat;
import com.kwad.sdk.service.ServiceProvider;

/* loaded from: classes6.dex */
public final class p {

    /* renamed from: a  reason: collision with root package name */
    private static boolean f3775a;

    /* renamed from: b  reason: collision with root package name */
    private static Location f3776b;

    public static Location a(Context context) {
        if (!an.a() || an.b() == null) {
            if (f3775a || f3776b != null || context == null) {
                return f3776b;
            }
            if (!an.a() && !((com.kwad.sdk.service.kwai.f) ServiceProvider.a(com.kwad.sdk.service.kwai.f.class)).a(64L)) {
                try {
                    LocationManager locationManager = (LocationManager) context.getSystemService("location");
                    if (locationManager.isProviderEnabled("gps")) {
                        f3776b = a(context, locationManager);
                    }
                    if (f3776b == null && locationManager.isProviderEnabled("network")) {
                        f3776b = b(context, locationManager);
                    }
                    if (f3776b == null && locationManager.isProviderEnabled("passive")) {
                        f3776b = c(context, locationManager);
                    }
                    return f3776b;
                } catch (Exception e) {
                    f3775a = true;
                    com.kwad.sdk.core.d.b.b(e);
                }
            }
            return null;
        }
        return an.b();
    }

    private static Location a(Context context, LocationManager locationManager) {
        try {
            if (ContextCompat.checkSelfPermission(context, "android.permission.ACCESS_FINE_LOCATION") != 0) {
                return null;
            }
            Location lastKnownLocation = locationManager.getLastKnownLocation("gps");
            if (lastKnownLocation == null) {
                f3775a = true;
            }
            return lastKnownLocation;
        } catch (Exception e) {
            f3775a = true;
            com.kwad.sdk.core.d.b.b(e);
            return null;
        }
    }

    private static Location b(Context context, LocationManager locationManager) {
        try {
            if (ContextCompat.checkSelfPermission(context, "android.permission.ACCESS_FINE_LOCATION") != 0 && ContextCompat.checkSelfPermission(context, "android.permission.ACCESS_COARSE_LOCATION") != 0) {
                return null;
            }
            Location lastKnownLocation = locationManager.getLastKnownLocation("network");
            if (lastKnownLocation == null) {
                f3775a = true;
            }
            return lastKnownLocation;
        } catch (Exception e) {
            f3775a = true;
            com.kwad.sdk.core.d.b.b(e);
            return null;
        }
    }

    private static Location c(Context context, LocationManager locationManager) {
        try {
            if (ContextCompat.checkSelfPermission(context, "android.permission.ACCESS_COARSE_LOCATION") != 0) {
                return null;
            }
            Location lastKnownLocation = locationManager.getLastKnownLocation("passive");
            if (lastKnownLocation == null) {
                f3775a = true;
            }
            return lastKnownLocation;
        } catch (Exception e) {
            f3775a = true;
            com.kwad.sdk.core.d.b.b(e);
            return null;
        }
    }
}
