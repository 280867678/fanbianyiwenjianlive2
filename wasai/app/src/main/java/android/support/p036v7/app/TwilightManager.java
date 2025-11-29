package android.support.p036v7.app;

import android.annotation.SuppressLint;
import android.content.Context;
import android.location.Location;
import android.location.LocationManager;
import android.support.p025v4.content.PermissionChecker;
import android.util.Log;
import cn.jiguang.internal.JConstants;
import java.util.Calendar;

/* renamed from: android.support.v7.app.k */
/* loaded from: classes.dex */
class TwilightManager {

    /* renamed from: a */
    private static TwilightManager f2896a;

    /* renamed from: b */
    private final Context f2897b;

    /* renamed from: c */
    private final LocationManager f2898c;

    /* renamed from: d */
    private final C0566a f2899d = new C0566a();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static TwilightManager m23227a(Context context) {
        if (f2896a == null) {
            Context applicationContext = context.getApplicationContext();
            f2896a = new TwilightManager(applicationContext, (LocationManager) applicationContext.getSystemService("location"));
        }
        return f2896a;
    }

    TwilightManager(Context context, LocationManager locationManager) {
        this.f2897b = context;
        this.f2898c = locationManager;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean m23228a() {
        C0566a aVar = this.f2899d;
        if (m23223c()) {
            return aVar.f2900a;
        }
        Location b = m23224b();
        if (b != null) {
            m23226a(b);
            return aVar.f2900a;
        }
        Log.i("TwilightManager", "Could not get last known location. This is probably because the app does not have any location permissions. Falling back to hardcoded sunrise/sunset values.");
        int i = Calendar.getInstance().get(11);
        return i < 6 || i >= 22;
    }

    @SuppressLint({"MissingPermission"})
    /* renamed from: b */
    private Location m23224b() {
        Location location = null;
        Location a = PermissionChecker.m24383a(this.f2897b, "android.permission.ACCESS_COARSE_LOCATION") == 0 ? m23225a("network") : null;
        if (PermissionChecker.m24383a(this.f2897b, "android.permission.ACCESS_FINE_LOCATION") == 0) {
            location = m23225a("gps");
        }
        return (location == null || a == null) ? location != null ? location : a : location.getTime() > a.getTime() ? location : a;
    }

    /* renamed from: a */
    private Location m23225a(String str) {
        try {
            if (this.f2898c.isProviderEnabled(str)) {
                return this.f2898c.getLastKnownLocation(str);
            }
            return null;
        } catch (Exception e) {
            Log.d("TwilightManager", "Failed to get last known location", e);
            return null;
        }
    }

    /* renamed from: c */
    private boolean m23223c() {
        return this.f2899d.f2905f > System.currentTimeMillis();
    }

    /* renamed from: a */
    private void m23226a(Location location) {
        long j;
        C0566a aVar = this.f2899d;
        long currentTimeMillis = System.currentTimeMillis();
        TwilightCalculator a = TwilightCalculator.m23230a();
        a.m23229a(currentTimeMillis - JConstants.DAY, location.getLatitude(), location.getLongitude());
        long j2 = a.f2893a;
        a.m23229a(currentTimeMillis, location.getLatitude(), location.getLongitude());
        boolean z = a.f2895c == 1;
        long j3 = a.f2894b;
        long j4 = a.f2893a;
        a.m23229a(JConstants.DAY + currentTimeMillis, location.getLatitude(), location.getLongitude());
        long j5 = a.f2894b;
        if (j3 == -1 || j4 == -1) {
            j = 43200000 + currentTimeMillis;
        } else {
            j = (currentTimeMillis > j4 ? 0 + j5 : currentTimeMillis > j3 ? 0 + j4 : 0 + j3) + JConstants.MIN;
        }
        aVar.f2900a = z;
        aVar.f2901b = j2;
        aVar.f2902c = j3;
        aVar.f2903d = j4;
        aVar.f2904e = j5;
        aVar.f2905f = j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: TwilightManager.java */
    /* renamed from: android.support.v7.app.k$a */
    /* loaded from: classes.dex */
    public static class C0566a {

        /* renamed from: a */
        boolean f2900a;

        /* renamed from: b */
        long f2901b;

        /* renamed from: c */
        long f2902c;

        /* renamed from: d */
        long f2903d;

        /* renamed from: e */
        long f2904e;

        /* renamed from: f */
        long f2905f;

        C0566a() {
        }
    }
}
