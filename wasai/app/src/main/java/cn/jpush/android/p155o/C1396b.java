package cn.jpush.android.p155o;

import android.annotation.SuppressLint;
import android.content.Context;
import android.location.Location;
import android.location.LocationManager;
import cn.jpush.android.cache.C1352a;
import cn.jpush.android.helper.Logger;
import cn.jpush.android.local.JPushConstants;
import cn.jpush.android.p141ad.C1320a;

/* renamed from: cn.jpush.android.o.b */
/* loaded from: classes.dex */
public class C1396b {
    @SuppressLint({"MissingPermission"})
    /* renamed from: a */
    public static Location m18279a(Context context, LocationManager locationManager) {
        if (locationManager == null || !m18278b(context, locationManager)) {
            return null;
        }
        Location lastKnownLocation = locationManager.getLastKnownLocation("gps");
        Location lastKnownLocation2 = locationManager.getLastKnownLocation("network");
        Location lastKnownLocation3 = locationManager.getLastKnownLocation("passive");
        Logger.m18390v("GeoLocHelper", "gpsLocation:" + lastKnownLocation);
        Logger.m18390v("GeoLocHelper", "netLocation:" + lastKnownLocation2);
        Logger.m18390v("GeoLocHelper", "passLocation:" + lastKnownLocation3);
        long j = 0;
        long time = lastKnownLocation == null ? 0L : lastKnownLocation.getTime();
        long time2 = lastKnownLocation2 == null ? 0L : lastKnownLocation2.getTime();
        if (lastKnownLocation3 != null) {
            j = lastKnownLocation3.getTime();
        }
        if (time > time2) {
            if (time > j) {
                return lastKnownLocation;
            }
        } else if (time2 > j) {
            return lastKnownLocation2;
        }
        return lastKnownLocation3;
    }

    /* renamed from: b */
    public static boolean m18278b(Context context, LocationManager locationManager) {
        if (!C1320a.m18657b(context, "android.permission.ACCESS_FINE_LOCATION")) {
            Logger.m18388w("GeoLocHelper", "Require the permissionandroid.permission.ACCESS_FINE_LOCATION");
            Logger.m18397dd("GeoLocHelper", "No location permission!");
            return false;
        } else if (!JPushConstants.canGetLbsInBackGround(context)) {
            Logger.m18387ww("GeoLocHelper", "can not get lbs in background");
            return false;
        } else if (!C1352a.m18451n(context)) {
            Logger.m18387ww("GeoLocHelper", "lbs is disable by user");
            return false;
        } else {
            if (locationManager != null) {
                try {
                    if (!locationManager.isProviderEnabled("gps") && !locationManager.isProviderEnabled("network")) {
                        if (!locationManager.isProviderEnabled("passive")) {
                            return false;
                        }
                    }
                    return true;
                } catch (IllegalArgumentException unused) {
                    Logger.m18387ww("GeoLocHelper", "The provider [gps] is illegal argument!");
                    return false;
                } catch (SecurityException unused2) {
                    Logger.m18387ww("GeoLocHelper", "No suitable permission is present when get GPS_PROVIDER!");
                } catch (Throwable th) {
                    Logger.m18387ww("GeoLocHelper", "Check GPS enable failed:" + th);
                    return false;
                }
            }
            return false;
        }
    }
}
