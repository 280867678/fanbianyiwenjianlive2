package androidx.appcompat.app;

import android.annotation.SuppressLint;
import android.content.Context;
import android.location.Location;
import android.location.LocationManager;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresPermission;
import androidx.annotation.VisibleForTesting;
import androidx.core.content.PermissionChecker;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.Calendar;

/* compiled from: TwilightManager.java */
/* loaded from: classes.dex */
class l {

    /* renamed from: d  reason: collision with root package name */
    private static final String f106d = "TwilightManager";
    private static final int e = 6;
    private static final int f = 22;
    private static l g;

    /* renamed from: a  reason: collision with root package name */
    private final Context f107a;

    /* renamed from: b  reason: collision with root package name */
    private final LocationManager f108b;

    /* renamed from: c  reason: collision with root package name */
    private final a f109c = new a();

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: TwilightManager.java */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        boolean f110a;

        /* renamed from: b  reason: collision with root package name */
        long f111b;

        /* renamed from: c  reason: collision with root package name */
        long f112c;

        /* renamed from: d  reason: collision with root package name */
        long f113d;
        long e;
        long f;

        a() {
        }
    }

    @VisibleForTesting
    l(@NonNull Context context, @NonNull LocationManager locationManager) {
        this.f107a = context;
        this.f108b = locationManager;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static l a(@NonNull Context context) {
        if (g == null) {
            Context applicationContext = context.getApplicationContext();
            g = new l(applicationContext, (LocationManager) applicationContext.getSystemService(FirebaseAnalytics.b.p));
        }
        return g;
    }

    @SuppressLint({"MissingPermission"})
    private Location b() {
        Location location = null;
        Location a2 = PermissionChecker.b(this.f107a, "android.permission.ACCESS_COARSE_LOCATION") == 0 ? a("network") : null;
        if (PermissionChecker.b(this.f107a, "android.permission.ACCESS_FINE_LOCATION") == 0) {
            location = a("gps");
        }
        return (location == null || a2 == null) ? location != null ? location : a2 : location.getTime() > a2.getTime() ? location : a2;
    }

    private boolean c() {
        return this.f109c.f > System.currentTimeMillis();
    }

    @VisibleForTesting
    static void a(l lVar) {
        g = lVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean a() {
        a aVar = this.f109c;
        if (c()) {
            return aVar.f110a;
        }
        Location b2 = b();
        if (b2 != null) {
            a(b2);
            return aVar.f110a;
        }
        Log.i(f106d, "Could not get last known location. This is probably because the app does not have any location permissions. Falling back to hardcoded sunrise/sunset values.");
        int i = Calendar.getInstance().get(11);
        return i < 6 || i >= 22;
    }

    @RequiresPermission(anyOf = {"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"})
    private Location a(String str) {
        try {
            if (this.f108b.isProviderEnabled(str)) {
                return this.f108b.getLastKnownLocation(str);
            }
            return null;
        } catch (Exception e2) {
            Log.d(f106d, "Failed to get last known location", e2);
            return null;
        }
    }

    private void a(@NonNull Location location) {
        long j;
        a aVar = this.f109c;
        long currentTimeMillis = System.currentTimeMillis();
        k a2 = k.a();
        a2.a(currentTimeMillis - 86400000, location.getLatitude(), location.getLongitude());
        long j2 = a2.f103a;
        a2.a(currentTimeMillis, location.getLatitude(), location.getLongitude());
        boolean z = a2.f105c == 1;
        long j3 = a2.f104b;
        long j4 = a2.f103a;
        a2.a(86400000 + currentTimeMillis, location.getLatitude(), location.getLongitude());
        long j5 = a2.f104b;
        if (j3 == -1 || j4 == -1) {
            j = 43200000 + currentTimeMillis;
        } else {
            j = (currentTimeMillis > j4 ? 0 + j5 : currentTimeMillis > j3 ? 0 + j4 : 0 + j3) + 60000;
        }
        aVar.f110a = z;
        aVar.f111b = j2;
        aVar.f112c = j3;
        aVar.f113d = j4;
        aVar.e = j5;
        aVar.f = j;
    }
}
