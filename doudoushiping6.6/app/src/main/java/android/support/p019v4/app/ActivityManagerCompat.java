package android.support.p019v4.app;

import android.app.ActivityManager;
import android.os.Build;
import android.support.annotation.AbstractC0208af;

/* renamed from: android.support.v4.app.ActivityManagerCompat */
/* loaded from: classes3.dex */
public final class ActivityManagerCompat {
    private ActivityManagerCompat() {
    }

    public static boolean isLowRamDevice(@AbstractC0208af ActivityManager activityManager) {
        if (Build.VERSION.SDK_INT >= 19) {
            return activityManager.isLowRamDevice();
        }
        return false;
    }
}
