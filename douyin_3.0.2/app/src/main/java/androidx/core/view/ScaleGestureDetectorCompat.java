package androidx.core.view;

import android.os.Build;
import android.view.ScaleGestureDetector;

/* renamed from: androidx.core.view.aa */
/* loaded from: classes.dex */
public final class ScaleGestureDetectorCompat {
    private ScaleGestureDetectorCompat() {
    }

    @Deprecated
    /* renamed from: a */
    public static void m34864a(Object obj, boolean z) {
        m34866a((ScaleGestureDetector) obj, z);
    }

    /* renamed from: a */
    public static void m34866a(ScaleGestureDetector scaleGestureDetector, boolean z) {
        if (Build.VERSION.SDK_INT >= 19) {
            scaleGestureDetector.setQuickScaleEnabled(z);
        }
    }

    @Deprecated
    /* renamed from: a */
    public static boolean m34865a(Object obj) {
        return m34867a((ScaleGestureDetector) obj);
    }

    /* renamed from: a */
    public static boolean m34867a(ScaleGestureDetector scaleGestureDetector) {
        if (Build.VERSION.SDK_INT >= 19) {
            return scaleGestureDetector.isQuickScaleEnabled();
        }
        return false;
    }
}
