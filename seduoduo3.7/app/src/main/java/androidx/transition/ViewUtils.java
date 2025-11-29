package androidx.transition;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.os.Build;
import android.util.Property;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;

/* loaded from: classes.dex */
public class ViewUtils {

    /* renamed from: a */
    public static final ViewUtilsBase f6168a;

    /* renamed from: b */
    public static final Property<View, Float> f6169b;

    /* renamed from: c */
    public static final Property<View, Rect> f6170c;

    static {
        int i = Build.VERSION.SDK_INT;
        if (i >= 29) {
            f6168a = new ViewUtilsApi29();
        } else if (i >= 23) {
            f6168a = new ViewUtilsApi23();
        } else if (i >= 22) {
            f6168a = new ViewUtilsApi22();
        } else if (i >= 21) {
            f6168a = new ViewUtilsApi21();
        } else if (i >= 19) {
            f6168a = new ViewUtilsApi19();
        } else {
            f6168a = new ViewUtilsBase();
        }
        f6169b = new Property<View, Float>(Float.class, "translationAlpha") { // from class: androidx.transition.ViewUtils.1
            /* renamed from: a */
            public Float get(View view) {
                return Float.valueOf(ViewUtils.m36433c(view));
            }

            /* renamed from: a */
            public void set(View view, Float f) {
                ViewUtils.m36439a(view, f.floatValue());
            }
        };
        f6170c = new Property<View, Rect>(Rect.class, "clipBounds") { // from class: androidx.transition.ViewUtils.2
            /* renamed from: a */
            public Rect get(View view) {
                return ViewCompat.m39598k(view);
            }

            /* renamed from: a */
            public void set(View view, Rect rect) {
                ViewCompat.m39645a(view, rect);
            }
        };
    }

    /* renamed from: a */
    public static void m36439a(@NonNull View view, float f) {
        f6168a.mo36423a(view, f);
    }

    /* renamed from: b */
    public static ViewOverlayImpl m36435b(@NonNull View view) {
        if (Build.VERSION.SDK_INT >= 18) {
            return new ViewOverlayApi18(view);
        }
        return ViewOverlayApi14.m36451c(view);
    }

    /* renamed from: c */
    public static float m36433c(@NonNull View view) {
        return f6168a.mo36419b(view);
    }

    /* renamed from: d */
    public static WindowIdImpl m36431d(@NonNull View view) {
        if (Build.VERSION.SDK_INT >= 18) {
            return new WindowIdApi18(view);
        }
        return new WindowIdApi14(view.getWindowToken());
    }

    /* renamed from: e */
    public static void m36430e(@NonNull View view) {
        f6168a.mo36417c(view);
    }

    /* renamed from: a */
    public static void m36440a(@NonNull View view) {
        f6168a.mo36424a(view);
    }

    /* renamed from: c */
    public static void m36432c(@NonNull View view, @NonNull Matrix matrix) {
        f6168a.mo36416c(view, matrix);
    }

    /* renamed from: a */
    public static void m36438a(@NonNull View view, int i) {
        f6168a.mo36422a(view, i);
    }

    /* renamed from: a */
    public static void m36436a(@NonNull View view, @Nullable Matrix matrix) {
        f6168a.mo36420a(view, matrix);
    }

    /* renamed from: b */
    public static void m36434b(@NonNull View view, @NonNull Matrix matrix) {
        f6168a.mo36418b(view, matrix);
    }

    /* renamed from: a */
    public static void m36437a(@NonNull View view, int i, int i2, int i3, int i4) {
        f6168a.mo36421a(view, i, i2, i3, i4);
    }
}
