package com.yanzhenjie.permission.checker;

import android.content.Context;
import android.location.LocationManager;
import java.util.List;

class LocationFineTest implements PermissionTest {
    private Context mContext;

    LocationFineTest(Context context) {
        this.mContext = context;
    }

    public boolean test() throws Throwable {
        LocationManager locationManager = (LocationManager) this.mContext.getSystemService("location");
        List providers = locationManager.getProviders(true);
        String str = "gps";
        boolean contains = providers.contains(str);
        boolean contains2 = providers.contains("passive");
        if (!contains) {
            if (!contains2) {
                if (this.mContext.getPackageManager().hasSystemFeature("android.hardware.location.gps")) {
                    return locationManager.isProviderEnabled(str) ^ true;
                }
                return true;
            }
        }
        return true;
    }
}
