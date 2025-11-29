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

/* renamed from: androidx.appcompat.app.k */
/* loaded from: classes.dex */
class TwilightManager {

    /* renamed from: a */
    private static final String f386a = "TwilightManager";

    /* renamed from: b */
    private static final int f387b = 6;

    /* renamed from: c */
    private static final int f388c = 22;

    /* renamed from: d */
    private static TwilightManager f389d;

    /* renamed from: e */
    private final Context f390e;

    /* renamed from: f */
    private final LocationManager f391f;

    /* renamed from: g */
    private final C0116a f392g = new C0116a();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static TwilightManager m38639a(@NonNull Context context) {
        if (f389d == null) {
            Context applicationContext = context.getApplicationContext();
            f389d = new TwilightManager(applicationContext, (LocationManager) applicationContext.getSystemService(FirebaseAnalytics.C4012b.f22927p));
        }
        return f389d;
    }

    @VisibleForTesting
    /* renamed from: a */
    static void m38637a(TwilightManager kVar) {
        f389d = kVar;
    }

    @VisibleForTesting
    TwilightManager(@NonNull Context context, @NonNull LocationManager locationManager) {
        this.f390e = context;
        this.f391f = locationManager;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean m38640a() {
        C0116a aVar = this.f392g;
        if (m38634c()) {
            return aVar.f393a;
        }
        Location b = m38635b();
        if (b != null) {
            m38638a(b);
            return aVar.f393a;
        }
        Log.i(f386a, "Could not get last known location. This is probably because the app does not have any location permissions. Falling back to hardcoded sunrise/sunset values.");
        int i = Calendar.getInstance().get(11);
        return i < 6 || i >= 22;
    }

    @SuppressLint({"MissingPermission"})
    /* renamed from: b */
    private Location m38635b() {
        Location location = null;
        Location a = PermissionChecker.m35947a(this.f390e, "android.permission.ACCESS_COARSE_LOCATION") == 0 ? m38636a("network") : null;
        if (PermissionChecker.m35947a(this.f390e, "android.permission.ACCESS_FINE_LOCATION") == 0) {
            location = m38636a("gps");
        }
        return (location == null || a == null) ? location != null ? location : a : location.getTime() > a.getTime() ? location : a;
    }

    @RequiresPermission(anyOf = {"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"})
    /* renamed from: a */
    private Location m38636a(String str) {
        try {
            if (this.f391f.isProviderEnabled(str)) {
                return this.f391f.getLastKnownLocation(str);
            }
            return null;
        } catch (Exception e) {
            Log.d(f386a, "Failed to get last known location", e);
            return null;
        }
    }

    /* renamed from: c */
    private boolean m38634c() {
        return this.f392g.f398f > System.currentTimeMillis();
    }

    /* renamed from: a */
    private void m38638a(@NonNull Location location) {
        long j;
        C0116a aVar = this.f392g;
        long currentTimeMillis = System.currentTimeMillis();
        TwilightCalculator a = TwilightCalculator.m38642a();
        a.m38641a(currentTimeMillis - 86400000, location.getLatitude(), location.getLongitude());
        long j2 = a.f383c;
        a.m38641a(currentTimeMillis, location.getLatitude(), location.getLongitude());
        boolean z = a.f385e == 1;
        long j3 = a.f384d;
        long j4 = a.f383c;
        a.m38641a(86400000 + currentTimeMillis, location.getLatitude(), location.getLongitude());
        long j5 = a.f384d;
        if (j3 == -1 || j4 == -1) {
            j = 43200000 + currentTimeMillis;
        } else {
            j = (currentTimeMillis > j4 ? 0 + j5 : currentTimeMillis > j3 ? 0 + j4 : 0 + j3) + 60000;
        }
        aVar.f393a = z;
        aVar.f394b = j2;
        aVar.f395c = j3;
        aVar.f396d = j4;
        aVar.f397e = j5;
        aVar.f398f = j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: TwilightManager.java */
    /* renamed from: androidx.appcompat.app.k$a */
    /* loaded from: classes.dex */
    public static class C0116a {

        /* renamed from: a */
        boolean f393a;

        /* renamed from: b */
        long f394b;

        /* renamed from: c */
        long f395c;

        /* renamed from: d */
        long f396d;

        /* renamed from: e */
        long f397e;

        /* renamed from: f */
        long f398f;

        C0116a() {
        }
    }
}
