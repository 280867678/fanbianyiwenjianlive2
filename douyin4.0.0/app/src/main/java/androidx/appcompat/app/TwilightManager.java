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

/* renamed from: androidx.appcompat.app.l */
/* loaded from: classes.dex */
class TwilightManager {

    /* renamed from: a */
    private static final String f387a = "TwilightManager";

    /* renamed from: b */
    private static final int f388b = 6;

    /* renamed from: c */
    private static final int f389c = 22;

    /* renamed from: d */
    private static TwilightManager f390d;

    /* renamed from: e */
    private final Context f391e;

    /* renamed from: f */
    private final LocationManager f392f;

    /* renamed from: g */
    private final C0120a f393g = new C0120a();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static TwilightManager m43563a(@NonNull Context context) {
        if (f390d == null) {
            Context applicationContext = context.getApplicationContext();
            f390d = new TwilightManager(applicationContext, (LocationManager) applicationContext.getSystemService(FirebaseAnalytics.C4375b.f24953p));
        }
        return f390d;
    }

    @VisibleForTesting
    /* renamed from: a */
    static void m43561a(TwilightManager lVar) {
        f390d = lVar;
    }

    @VisibleForTesting
    TwilightManager(@NonNull Context context, @NonNull LocationManager locationManager) {
        this.f391e = context;
        this.f392f = locationManager;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean m43564a() {
        C0120a aVar = this.f393g;
        if (m43558c()) {
            return aVar.f394a;
        }
        Location b = m43559b();
        if (b != null) {
            m43562a(b);
            return aVar.f394a;
        }
        Log.i(f387a, "Could not get last known location. This is probably because the app does not have any location permissions. Falling back to hardcoded sunrise/sunset values.");
        int i = Calendar.getInstance().get(11);
        return i < 6 || i >= 22;
    }

    @SuppressLint({"MissingPermission"})
    /* renamed from: b */
    private Location m43559b() {
        Location location = null;
        Location a = PermissionChecker.m39744a(this.f391e, "android.permission.ACCESS_COARSE_LOCATION") == 0 ? m43560a("network") : null;
        if (PermissionChecker.m39744a(this.f391e, "android.permission.ACCESS_FINE_LOCATION") == 0) {
            location = m43560a("gps");
        }
        return (location == null || a == null) ? location != null ? location : a : location.getTime() > a.getTime() ? location : a;
    }

    @RequiresPermission(anyOf = {"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"})
    /* renamed from: a */
    private Location m43560a(String str) {
        try {
            if (this.f392f.isProviderEnabled(str)) {
                return this.f392f.getLastKnownLocation(str);
            }
            return null;
        } catch (Exception e) {
            Log.d(f387a, "Failed to get last known location", e);
            return null;
        }
    }

    /* renamed from: c */
    private boolean m43558c() {
        return this.f393g.f399f > System.currentTimeMillis();
    }

    /* renamed from: a */
    private void m43562a(@NonNull Location location) {
        long j;
        C0120a aVar = this.f393g;
        long currentTimeMillis = System.currentTimeMillis();
        TwilightCalculator a = TwilightCalculator.m43566a();
        a.m43565a(currentTimeMillis - 86400000, location.getLatitude(), location.getLongitude());
        long j2 = a.f384c;
        a.m43565a(currentTimeMillis, location.getLatitude(), location.getLongitude());
        boolean z = a.f386e == 1;
        long j3 = a.f385d;
        long j4 = a.f384c;
        a.m43565a(86400000 + currentTimeMillis, location.getLatitude(), location.getLongitude());
        long j5 = a.f385d;
        if (j3 == -1 || j4 == -1) {
            j = 43200000 + currentTimeMillis;
        } else {
            j = (currentTimeMillis > j4 ? 0 + j5 : currentTimeMillis > j3 ? 0 + j4 : 0 + j3) + 60000;
        }
        aVar.f394a = z;
        aVar.f395b = j2;
        aVar.f396c = j3;
        aVar.f397d = j4;
        aVar.f398e = j5;
        aVar.f399f = j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: TwilightManager.java */
    /* renamed from: androidx.appcompat.app.l$a */
    /* loaded from: classes.dex */
    public static class C0120a {

        /* renamed from: a */
        boolean f394a;

        /* renamed from: b */
        long f395b;

        /* renamed from: c */
        long f396c;

        /* renamed from: d */
        long f397d;

        /* renamed from: e */
        long f398e;

        /* renamed from: f */
        long f399f;

        C0120a() {
        }
    }
}
