package com.yanzhenjie.permission.checker;

import android.content.Context;
import android.location.LocationManager;

class LocationCoarseTest implements PermissionTest {
    private Context mContext;

    LocationCoarseTest(Context context) {
        this.mContext = context;
    }

    public boolean test() throws Throwable {
        LocationManager locationManager = (LocationManager) this.mContext.getSystemService("location");
        String str = "network";
        if (!locationManager.getProviders(true).contains(str) && this.mContext.getPackageManager().hasSystemFeature("android.hardware.location.network")) {
            return locationManager.isProviderEnabled(str) ^ true;
        }
        return true;
    }
}
