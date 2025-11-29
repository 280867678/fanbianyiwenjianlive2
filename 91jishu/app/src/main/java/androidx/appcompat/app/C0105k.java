package androidx.appcompat.app;

import android.annotation.SuppressLint;
import android.content.Context;
import android.location.Location;
import android.location.LocationManager;
import android.util.Log;
import androidx.core.content.C0466c;
import java.util.Calendar;

/* renamed from: androidx.appcompat.app.k */
/* loaded from: classes.dex */
class C0105k {

    /* renamed from: a */
    private static C0105k f367a;

    /* renamed from: b */
    private final Context f368b;

    /* renamed from: c */
    private final LocationManager f369c;

    /* renamed from: d */
    private final C0106a f370d = new C0106a();

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.appcompat.app.k$a */
    /* loaded from: classes.dex */
    public static class C0106a {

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

        C0106a() {
        }
    }

    C0105k(Context context, LocationManager locationManager) {
        this.f368b = context;
        this.f369c = locationManager;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static C0105k m26271a(Context context) {
        if (f367a == null) {
            Context applicationContext = context.getApplicationContext();
            f367a = new C0105k(applicationContext, (LocationManager) applicationContext.getSystemService("location"));
        }
        return f367a;
    }

    @SuppressLint({"MissingPermission"})
    /* renamed from: b */
    private Location m26270b() {
        Location location = null;
        Location m26269c = C0466c.m24637b(this.f368b, "android.permission.ACCESS_COARSE_LOCATION") == 0 ? m26269c("network") : null;
        if (C0466c.m24637b(this.f368b, "android.permission.ACCESS_FINE_LOCATION") == 0) {
            location = m26269c("gps");
        }
        return (location == null || m26269c == null) ? location != null ? location : m26269c : location.getTime() > m26269c.getTime() ? location : m26269c;
    }

    /* renamed from: c */
    private Location m26269c(String str) {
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
    private boolean m26267e() {
        return this.f370d.f376f > System.currentTimeMillis();
    }

    /* renamed from: f */
    private void m26266f(Location location) {
        long j;
        C0106a c0106a = this.f370d;
        long currentTimeMillis = System.currentTimeMillis();
        C0104j m26272b = C0104j.m26272b();
        m26272b.m26273a(currentTimeMillis - 86400000, location.getLatitude(), location.getLongitude());
        long j2 = m26272b.f364b;
        m26272b.m26273a(currentTimeMillis, location.getLatitude(), location.getLongitude());
        boolean z = m26272b.f366d == 1;
        long j3 = m26272b.f365c;
        long j4 = m26272b.f364b;
        boolean z2 = z;
        m26272b.m26273a(86400000 + currentTimeMillis, location.getLatitude(), location.getLongitude());
        long j5 = m26272b.f365c;
        if (j3 == -1 || j4 == -1) {
            j = 43200000 + currentTimeMillis;
        } else {
            j = (currentTimeMillis > j4 ? 0 + j5 : currentTimeMillis > j3 ? 0 + j4 : 0 + j3) + 60000;
        }
        c0106a.f371a = z2;
        c0106a.f372b = j2;
        c0106a.f373c = j3;
        c0106a.f374d = j4;
        c0106a.f375e = j5;
        c0106a.f376f = j;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public boolean m26268d() {
        C0106a c0106a = this.f370d;
        if (m26267e()) {
            return c0106a.f371a;
        }
        Location m26270b = m26270b();
        if (m26270b != null) {
            m26266f(m26270b);
            return c0106a.f371a;
        }
        Log.i("TwilightManager", "Could not get last known location. This is probably because the app does not have any location permissions. Falling back to hardcoded sunrise/sunset values.");
        int i = Calendar.getInstance().get(11);
        return i < 6 || i >= 22;
    }
}
