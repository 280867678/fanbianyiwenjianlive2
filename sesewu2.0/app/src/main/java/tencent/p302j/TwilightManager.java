package tencent.p302j;

import android.content.Context;
import android.location.Location;
import android.location.LocationManager;
import android.util.Log;

/* renamed from: tencent.j.s */
/* loaded from: classes.dex */
public class TwilightManager {

    /* renamed from: d */
    public static TwilightManager f11107d;

    /* renamed from: a */
    public final Context f11108a;

    /* renamed from: b */
    public final LocationManager f11109b;

    /* renamed from: c */
    public final C2526a f11110c = new C2526a();

    /* compiled from: TwilightManager.java */
    /* renamed from: tencent.j.s$a */
    /* loaded from: classes.dex */
    public static class C2526a {

        /* renamed from: a */
        public boolean f11111a;

        /* renamed from: b */
        public long f11112b;
    }

    public TwilightManager(Context context, LocationManager locationManager) {
        this.f11108a = context;
        this.f11109b = locationManager;
    }

    /* renamed from: a */
    public final Location m7975a(String str) {
        try {
            if (this.f11109b.isProviderEnabled(str)) {
                return this.f11109b.getLastKnownLocation(str);
            }
            return null;
        } catch (Exception e) {
            Log.d("TwilightManager", "Failed to get last known location", e);
            return null;
        }
    }
}
