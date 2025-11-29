package a.b.c;

import android.content.Context;
import android.location.Location;
import android.location.LocationManager;
import android.util.Log;

/* loaded from: classes.dex */
public class v {

    /* renamed from: d  reason: collision with root package name */
    public static v f97d;

    /* renamed from: a  reason: collision with root package name */
    public final Context f98a;

    /* renamed from: b  reason: collision with root package name */
    public final LocationManager f99b;

    /* renamed from: c  reason: collision with root package name */
    public final a f100c = new a();

    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public boolean f101a;

        /* renamed from: b  reason: collision with root package name */
        public long f102b;
    }

    public v(Context context, LocationManager locationManager) {
        this.f98a = context;
        this.f99b = locationManager;
    }

    public final Location a(String str) {
        try {
            if (this.f99b.isProviderEnabled(str)) {
                return this.f99b.getLastKnownLocation(str);
            }
            return null;
        } catch (Exception e2) {
            Log.d("TwilightManager", "Failed to get last known location", e2);
            return null;
        }
    }
}
