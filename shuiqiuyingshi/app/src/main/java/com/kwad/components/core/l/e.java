package com.kwad.components.core.l;

import android.app.Activity;
import android.os.Build;
import android.view.Window;
import com.kwad.sdk.utils.am;
import com.kwad.sdk.utils.q;
import com.uc.crashsdk.export.LogType;

/* loaded from: classes6.dex */
public final class e {
    public static void a(Activity activity, int i, boolean z) {
        a(activity, 0, true, true);
    }

    private static void a(Activity activity, int i, boolean z, boolean z2) {
        if (!a()) {
            return;
        }
        b(activity, i, z);
    }

    public static boolean a() {
        return Build.VERSION.SDK_INT >= 23;
    }

    private static boolean a(Activity activity, boolean z) {
        try {
            int intValue = ((Integer) q.a("android.view.MiuiWindowManager$LayoutParams", "EXTRA_FLAG_STATUS_BAR_DARK_MODE")).intValue();
            q.a((Object) activity.getWindow(), "setExtraFlags", Integer.valueOf(intValue), Integer.valueOf(intValue));
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    private static void b(Activity activity, int i, boolean z) {
        Window window = activity.getWindow();
        int i2 = Build.VERSION.SDK_INT;
        int i3 = LogType.UNEXP_ANR;
        if (i2 < 21) {
            if (Build.VERSION.SDK_INT < 19) {
                return;
            }
            window.getDecorView().setSystemUiVisibility(LogType.UNEXP_ANR);
            return;
        }
        if (z && Build.VERSION.SDK_INT >= 23) {
            i3 = 9472;
            window.clearFlags(67108864);
            window.addFlags(Integer.MIN_VALUE);
            if (am.b()) {
                a(activity, true);
            } else if (am.c()) {
                k.a(activity, true);
            }
        }
        window.getDecorView().setSystemUiVisibility(i3);
        window.setStatusBarColor(i);
        window.setNavigationBarColor(window.getNavigationBarColor());
    }
}
