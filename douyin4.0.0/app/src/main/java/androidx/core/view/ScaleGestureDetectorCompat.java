package androidx.core.view;

import android.os.Build;
import android.view.ScaleGestureDetector;

/* renamed from: androidx.core.view.ab */
/* loaded from: classes.dex */
public final class ScaleGestureDetectorCompat {
    private ScaleGestureDetectorCompat() {
    }

    @Deprecated
    /* renamed from: a */
    public static void m38616a(Object obj, boolean z) {
        m38618a((ScaleGestureDetector) obj, z);
    }

    /* renamed from: a */
    public static void m38618a(ScaleGestureDetector scaleGestureDetector, boolean z) {
        if (Build.VERSION.SDK_INT >= 19) {
            scaleGestureDetector.setQuickScaleEnabled(z);
        }
    }

    @Deprecated
    /* renamed from: a */
    public static boolean m38617a(Object obj) {
        return m38619a((ScaleGestureDetector) obj);
    }

    /* renamed from: a */
    public static boolean m38619a(ScaleGestureDetector scaleGestureDetector) {
        if (Build.VERSION.SDK_INT >= 19) {
            return scaleGestureDetector.isQuickScaleEnabled();
        }
        return false;
    }
}
