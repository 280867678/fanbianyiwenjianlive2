package androidx.core.app;

import android.app.ActivityManager;
import android.os.Build;
import androidx.annotation.NonNull;

/* compiled from: ActivityManagerCompat.java */
/* loaded from: classes.dex */
public final class b {
    private b() {
    }

    public static boolean a(@NonNull ActivityManager activityManager) {
        if (Build.VERSION.SDK_INT >= 19) {
            return activityManager.isLowRamDevice();
        }
        return false;
    }
}
