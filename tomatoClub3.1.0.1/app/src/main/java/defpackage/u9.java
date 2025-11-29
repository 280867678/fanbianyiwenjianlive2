package defpackage;

import android.os.Build;
import android.view.animation.Interpolator;

/* compiled from: PathInterpolatorCompat.java */
/* renamed from: u9  reason: default package */
/* loaded from: classes.dex */
public class u9 {
    public static Interpolator a(float f, float f2, float f3, float f4) {
        if (Build.VERSION.SDK_INT >= 21) {
            return v9.a(f, f2, f3, f4);
        }
        return w9.a(f, f2, f3, f4);
    }
}
