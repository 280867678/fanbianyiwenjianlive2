package androidx.core.view;

import android.os.Build;
import android.view.View;
import android.view.Window;
import androidx.annotation.IdRes;
import androidx.annotation.NonNull;

/* renamed from: androidx.core.view.am */
/* loaded from: classes.dex */
public final class WindowCompat {

    /* renamed from: a */
    public static final int f5395a = 8;

    /* renamed from: b */
    public static final int f5396b = 9;

    /* renamed from: c */
    public static final int f5397c = 10;

    private WindowCompat() {
    }

    @NonNull
    /* renamed from: a */
    public static <T extends View> T m38543a(@NonNull Window window, @IdRes int i) {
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
