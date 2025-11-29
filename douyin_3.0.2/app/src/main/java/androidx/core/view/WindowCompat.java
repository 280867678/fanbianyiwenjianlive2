package androidx.core.view;

import android.os.Build;
import android.view.View;
import android.view.Window;
import androidx.annotation.IdRes;
import androidx.annotation.NonNull;

/* renamed from: androidx.core.view.al */
/* loaded from: classes.dex */
public final class WindowCompat {

    /* renamed from: a */
    public static final int f3989a = 8;

    /* renamed from: b */
    public static final int f3990b = 9;

    /* renamed from: c */
    public static final int f3991c = 10;

    private WindowCompat() {
    }

    @NonNull
    /* renamed from: a */
    public static <T extends View> T m34791a(@NonNull Window window, @IdRes int i) {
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
