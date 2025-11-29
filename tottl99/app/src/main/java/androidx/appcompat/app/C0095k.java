package androidx.appcompat.app;

import android.annotation.SuppressLint;
import android.content.Context;
import android.location.Location;
import android.location.LocationManager;
import android.util.Log;
import androidx.core.content.C0455c;
import java.util.Calendar;

/* renamed from: androidx.appcompat.app.k */
/* loaded from: classes.dex */
class C0095k {

    /* renamed from: a */
    private static C0095k f367a;

    /* renamed from: b */
    private final Context f368b;

    /* renamed from: c */
    private final LocationManager f369c;

    /* renamed from: d */
    private final C0096a f370d = new C0096a();

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.appcompat.app.k$a */
    /* loaded from: classes.dex */
    public static class C0096a {

        /* renamed from: a */
        boolean f371a;

        /* renamed from: b */
        long f372b;

        /* renamed from: c */
        long f373c;

        /* renamed from: d */
        long f374d;

        /* renamed from: e */
        long f375e;

        /* renamed from: f */
        long f376f;

        C0096a() {
        }
    }

    C0095k(Context context, LocationManager locationManager) {
        this.f368b = context;
        this.f369c = locationManager;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static C0095k m416a(Context context) {
        if (f367a == null) {
            Context applicationContext = context.getApplicationContext();
            f367a = new C0095k(applicationContext, (LocationManager) applicationContext.getSystemService("location"));
        }
        return f367a;
    }

    @SuppressLint({"MissingPermission"})
    /* renamed from: b */
    private Location m417b() {
        Location location = null;
        Location m418c = C0455c.m2476b(this.f368b, "android.permission.ACCESS_COARSE_LOCATION") == 0 ? m418c("network") : null;
        if (C0455c.m2476b(this.f368b, "android.permission.ACCESS_FINE_LOCATION") == 0) {
            location = m418c("gps");
        }
        return (location == null || m418c == null) ? location != null ? location : m418c : location.getTime() > m418c.getTime() ? location : m418c;
    }

    /* renamed from: c */
    private Location m418c(String str) {
        try {
            if (!this.f369c.isProviderEnabled(str)) {
                return null;
            }
            return this.f369c.getLastKnownLocation(str);
        } catch (Exception e) {
            Log.d("TwilightManager", "Failed to get last known location", e);
            return null;
        }
    }

    /* renamed from: e */
    private boolean m419e() {
        return this.f370d.f376f > System.currentTimeMillis();
    }

    /* renamed from: f */
    private void m420f(Location location) {
        long j;
        C0096a c0096a = this.f370d;
        long currentTimeMillis = System.currentTimeMillis();
        C0094j m414b = C0094j.m414b();
        m414b.mo406a(currentTimeMillis - 86400000, location.getLatitude(), location.getLongitude());
        long j2 = m414b.f364b;
        m414b.mo406a(currentTimeMillis, location.getLatitude(), location.getLongitude());
        boolean z = m414b.f366d == 1;
        long j3 = m414b.f365c;
        long j4 = m414b.f364b;
        boolean z2 = z;
        m414b.mo406a(86400000 + currentTimeMillis, location.getLatitude(), location.getLongitude());
        long j5 = m414b.f365c;
        if (j3 == -1 || j4 == -1) {
            j = 43200000 + currentTimeMillis;
        } else {
            j = (currentTimeMillis > j4 ? 0 + j5 : currentTimeMillis > j3 ? 0 + j4 : 0 + j3) + 60000;
        }
        c0096a.f371a = z2;
        c0096a.f372b = j2;
        c0096a.f373c = j3;
        c0096a.f374d = j4;
        c0096a.f375e = j5;
        c0096a.f376f = j;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public boolean mo407d() {
        C0096a c0096a = this.f370d;
        if (m419e()) {
            return c0096a.f371a;
        }
        Location m417b = m417b();
        if (m417b != null) {
            m420f(m417b);
            return c0096a.f371a;
        }
        Log.i("TwilightManager", "Could not get last known location. This is probably because the app does not have any location permissions. Falling back to hardcoded sunrise/sunset values.");
        int i = Calendar.getInstance().get(11);
        return i < 6 || i >= 22;
    }
}
