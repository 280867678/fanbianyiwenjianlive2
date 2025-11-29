package androidx.appcompat.app;

import android.annotation.SuppressLint;
import android.content.Context;
import android.location.Location;
import android.location.LocationManager;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import androidx.core.content.PermissionChecker;
import com.lody.virtual.server.accounts.VAccountManagerService;
import java.util.Calendar;

/* loaded from: classes.dex */
public class TwilightManager {

    /* renamed from: a */
    public static TwilightManager f358a;

    /* renamed from: b */
    public final Context f359b;

    /* renamed from: c */
    public final LocationManager f360c;

    /* renamed from: d */
    public final TwilightState f361d = new TwilightState();

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class TwilightState {

        /* renamed from: a */
        public boolean f362a;

        /* renamed from: b */
        public long f363b;

        /* renamed from: c */
        public long f364c;

        /* renamed from: d */
        public long f365d;

        /* renamed from: e */
        public long f366e;

        /* renamed from: f */
        public long f367f;
    }

    @VisibleForTesting
    public TwilightManager(@NonNull Context context, @NonNull LocationManager locationManager) {
        this.f359b = context;
        this.f360c = locationManager;
    }

    /* renamed from: a */
    public static TwilightManager m42524a(@NonNull Context context) {
        if (f358a == null) {
            Context applicationContext = context.getApplicationContext();
            f358a = new TwilightManager(applicationContext, (LocationManager) applicationContext.getSystemService("location"));
        }
        return f358a;
    }

    /* renamed from: b */
    public boolean m42521b() {
        TwilightState twilightState = this.f361d;
        if (m42520c()) {
            return twilightState.f362a;
        }
        Location a = m42525a();
        if (a != null) {
            m42523a(a);
            return twilightState.f362a;
        }
        Log.i("TwilightManager", "Could not get last known location. This is probably because the app does not have any location permissions. Falling back to hardcoded sunrise/sunset values.");
        int i = Calendar.getInstance().get(11);
        return i < 6 || i >= 22;
    }

    /* renamed from: c */
    public final boolean m42520c() {
        return this.f361d.f367f > System.currentTimeMillis();
    }

    @SuppressLint({"MissingPermission"})
    /* renamed from: a */
    public final Location m42525a() {
        Location location = null;
        Location a = PermissionChecker.m40127a(this.f359b, "android.permission.ACCESS_COARSE_LOCATION") == 0 ? m42522a("network") : null;
        if (PermissionChecker.m40127a(this.f359b, "android.permission.ACCESS_FINE_LOCATION") == 0) {
            location = m42522a("gps");
        }
        return (location == null || a == null) ? location != null ? location : a : location.getTime() > a.getTime() ? location : a;
    }

    /* renamed from: a */
    public final Location m42522a(String str) {
        try {
            if (this.f360c.isProviderEnabled(str)) {
                return this.f360c.getLastKnownLocation(str);
            }
            return null;
        } catch (Exception e) {
            Log.d("TwilightManager", "Failed to get last known location", e);
            return null;
        }
    }

    /* renamed from: a */
    public final void m42523a(@NonNull Location location) {
        long j;
        TwilightState twilightState = this.f361d;
        long currentTimeMillis = System.currentTimeMillis();
        TwilightCalculator a = TwilightCalculator.m42527a();
        a.m42526a(currentTimeMillis - 86400000, location.getLatitude(), location.getLongitude());
        long j2 = a.f355b;
        a.m42526a(currentTimeMillis, location.getLatitude(), location.getLongitude());
        boolean z = a.f357d == 1;
        long j3 = a.f356c;
        long j4 = a.f355b;
        boolean z2 = z;
        a.m42526a(86400000 + currentTimeMillis, location.getLatitude(), location.getLongitude());
        long j5 = a.f356c;
        if (j3 == -1 || j4 == -1) {
            j = VAccountManagerService.CHECK_IN_TIME + currentTimeMillis;
        } else {
            j = (currentTimeMillis > j4 ? 0 + j5 : currentTimeMillis > j3 ? 0 + j4 : 0 + j3) + 60000;
        }
        twilightState.f362a = z2;
        twilightState.f363b = j2;
        twilightState.f364c = j3;
        twilightState.f365d = j4;
        twilightState.f366e = j5;
        twilightState.f367f = j;
    }
}
