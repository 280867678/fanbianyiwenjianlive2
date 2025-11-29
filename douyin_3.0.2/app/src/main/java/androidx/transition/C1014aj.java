package androidx.transition;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.util.Property;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import java.lang.reflect.Field;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ViewUtils.java */
/* renamed from: androidx.transition.aj */
/* loaded from: classes.dex */
public class C1014aj {

    /* renamed from: a */
    static final Property<View, Float> f7362a;

    /* renamed from: b */
    static final Property<View, Rect> f7363b;

    /* renamed from: c */
    private static final ViewUtilsBase f7364c;

    /* renamed from: d */
    private static final String f7365d = "ViewUtils";

    /* renamed from: e */
    private static Field f7366e = null;

    /* renamed from: f */
    private static boolean f7367f = false;

    /* renamed from: g */
    private static final int f7368g = 12;

    static {
        if (Build.VERSION.SDK_INT >= 22) {
            f7364c = new ViewUtilsApi22();
        } else if (Build.VERSION.SDK_INT >= 21) {
            f7364c = new ViewUtilsApi21();
        } else if (Build.VERSION.SDK_INT >= 19) {
            f7364c = new ViewUtilsApi19();
        } else {
            f7364c = new ViewUtilsBase();
        }
        f7362a = new Property<View, Float>(Float.class, "translationAlpha") { // from class: androidx.transition.aj.1
            /* renamed from: a */
            public Float get(View view) {
                return Float.valueOf(C1014aj.m31505c(view));
            }

            /* renamed from: a */
            public void set(View view, Float f) {
                C1014aj.m31511a(view, f.floatValue());
            }
        };
        f7363b = new Property<View, Rect>(Rect.class, "clipBounds") { // from class: androidx.transition.aj.2
            /* renamed from: a */
            public Rect get(View view) {
                return ViewCompat.m35271ah(view);
            }

            /* renamed from: a */
            public void set(View view, Rect rect) {
                ViewCompat.m35301a(view, rect);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static ViewOverlayImpl m31512a(@NonNull View view) {
        if (Build.VERSION.SDK_INT >= 18) {
            return new ViewOverlayApi18(view);
        }
        return ViewOverlayApi14.m31526d(view);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static WindowIdImpl m31507b(@NonNull View view) {
        if (Build.VERSION.SDK_INT >= 18) {
            return new WindowIdApi18(view);
        }
        return new WindowIdApi14(view.getWindowToken());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m31511a(@NonNull View view, float f) {
        f7364c.mo31490a(view, f);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public static float m31505c(@NonNull View view) {
        return f7364c.mo31491a(view);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public static void m31503d(@NonNull View view) {
        f7364c.mo31487b(view);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public static void m31502e(@NonNull View view) {
        f7364c.mo31485c(view);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m31510a(@NonNull View view, int i) {
        m31513a();
        Field field = f7366e;
        if (field != null) {
            try {
                f7366e.setInt(view, i | (field.getInt(view) & (-13)));
            } catch (IllegalAccessException unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m31508a(@NonNull View view, @NonNull Matrix matrix) {
        f7364c.mo31488a(view, matrix);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static void m31506b(@NonNull View view, @NonNull Matrix matrix) {
        f7364c.mo31486b(view, matrix);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public static void m31504c(@NonNull View view, @Nullable Matrix matrix) {
        f7364c.mo31484c(view, matrix);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m31509a(@NonNull View view, int i, int i2, int i3, int i4) {
        f7364c.mo31489a(view, i, i2, i3, i4);
    }

    /* renamed from: a */
    private static void m31513a() {
        if (!f7367f) {
            try {
                f7366e = View.class.getDeclaredField("mViewFlags");
                f7366e.setAccessible(true);
            } catch (NoSuchFieldException unused) {
                Log.i(f7365d, "fetchViewFlagsField: ");
            }
            f7367f = true;
        }
    }

    private C1014aj() {
    }
}
