package android.support.p019v4.view;

import android.os.Build;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0248v;
import android.view.View;
import android.view.Window;

/* renamed from: android.support.v4.view.WindowCompat */
/* loaded from: classes3.dex */
public final class WindowCompat {
    public static final int FEATURE_ACTION_BAR = 8;
    public static final int FEATURE_ACTION_BAR_OVERLAY = 9;
    public static final int FEATURE_ACTION_MODE_OVERLAY = 10;

    private WindowCompat() {
    }

    @AbstractC0208af
    public static <T extends View> T requireViewById(@AbstractC0208af Window window, @AbstractC0248v int i) {
        if (Build.VERSION.SDK_INT >= 28) {
            return (T) window.requireViewById(i);
        }
        T t = (T) window.findViewById(i);
        if (t != null) {
            return t;
        }
        throw new IllegalArgumentException("ID does not reference a View inside this Window");
    }
}
