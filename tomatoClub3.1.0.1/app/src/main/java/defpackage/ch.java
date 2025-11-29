package defpackage;

import android.app.Activity;
import android.os.Build;
import android.view.Window;

/* compiled from: ImmersiveManage.java */
/* renamed from: ch  reason: default package */
/* loaded from: classes.dex */
public class ch {
    public static void a(Activity activity, int i, int i2, boolean z) {
        if (Build.VERSION.SDK_INT >= 23) {
            a(activity, false, false, i, i2, z);
        }
    }

    public static void a(Activity activity, boolean z, boolean z2, int i, int i2, boolean z3) {
        try {
            Window window = activity.getWindow();
            if (Build.VERSION.SDK_INT >= 19 && Build.VERSION.SDK_INT < 21) {
                window.setFlags(67108864, 67108864);
            } else if (Build.VERSION.SDK_INT >= 21) {
                boolean z4 = false;
                if (z && z2) {
                    window.clearFlags(201326592);
                    if (i == 0) {
                        z4 = true;
                    }
                    dh.c(activity, z, z2, z4, z3);
                    window.addFlags(Integer.MIN_VALUE);
                } else if (!z && !z2) {
                    window.requestFeature(1);
                    window.clearFlags(201326592);
                    if (i == 0) {
                        z4 = true;
                    }
                    dh.c(activity, z, z2, z4, z3);
                    window.addFlags(Integer.MIN_VALUE);
                } else if (!z && z2) {
                    window.requestFeature(1);
                    window.clearFlags(201326592);
                    if (i == 0) {
                        z4 = true;
                    }
                    dh.c(activity, z, z2, z4, z3);
                    window.addFlags(Integer.MIN_VALUE);
                } else {
                    return;
                }
                window.setStatusBarColor(i);
                window.setNavigationBarColor(i2);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
