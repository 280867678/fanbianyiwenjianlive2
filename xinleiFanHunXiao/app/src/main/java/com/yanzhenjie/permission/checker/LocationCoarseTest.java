package com.yanzhenjie.permission.checker;

import android.content.Context;
import android.location.LocationManager;

/* loaded from: classes14.dex */
class LocationCoarseTest implements PermissionTest {
    private Context mContext;

    /* JADX INFO: Access modifiers changed from: package-private */
    public LocationCoarseTest(Context context) {
        this.mContext = context;
    }

    @Override // com.yanzhenjie.permission.checker.PermissionTest
    public boolean test() throws Throwable {
        LocationManager locationManager = (LocationManager) this.mContext.getSystemService("location");
        if (!locationManager.getProviders(true).contains("network") && this.mContext.getPackageManager().hasSystemFeature("android.hardware.location.network")) {
            return !locationManager.isProviderEnabled("network");
        }
        return true;
    }
}
