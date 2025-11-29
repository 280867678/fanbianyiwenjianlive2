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
public class C1175aj {

    /* renamed from: a */
    static final Property<View, Float> f8748a;

    /* renamed from: b */
    static final Property<View, Rect> f8749b;

    /* renamed from: c */
    private static final ViewUtilsBase f8750c;

    /* renamed from: d */
    private static final String f8751d = "ViewUtils";

    /* renamed from: e */
    private static Field f8752e = null;

    /* renamed from: f */
    private static boolean f8753f = false;

    /* renamed from: g */
    private static final int f8754g = 12;

    static {
        if (Build.VERSION.SDK_INT >= 22) {
            f8750c = new ViewUtilsApi22();
        } else if (Build.VERSION.SDK_INT >= 21) {
            f8750c = new ViewUtilsApi21();
        } else if (Build.VERSION.SDK_INT >= 19) {
            f8750c = new ViewUtilsApi19();
        } else {
            f8750c = new ViewUtilsBase();
        }
        f8748a = new Property<View, Float>(Float.class, "translationAlpha") { // from class: androidx.transition.aj.1
            /* renamed from: a */
            public Float get(View view) {
                return Float.valueOf(C1175aj.m35491c(view));
            }

            /* renamed from: a */
            public void set(View view, Float f) {
                C1175aj.m35497a(view, f.floatValue());
            }
        };
        f8749b = new Property<View, Rect>(Rect.class, "clipBounds") { // from class: androidx.transition.aj.2
            /* renamed from: a */
            public Rect get(View view) {
                return ViewCompat.m39032aj(view);
            }

            /* renamed from: a */
            public void set(View view, Rect rect) {
                ViewCompat.m39068a(view, rect);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static ViewOverlayImpl m35498a(@NonNull View view) {
        if (Build.VERSION.SDK_INT >= 18) {
            return new ViewOverlayApi18(view);
        }
        return ViewOverlayApi14.m35512d(view);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static WindowIdImpl m35493b(@NonNull View view) {
        if (Build.VERSION.SDK_INT >= 18) {
            return new WindowIdApi18(view);
        }
        return new WindowIdApi14(view.getWindowToken());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m35497a(@NonNull View view, float f) {
        f8750c.mo35476a(view, f);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public static float m35491c(@NonNull View view) {
        return f8750c.mo35477a(view);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public static void m35489d(@NonNull View view) {
        f8750c.mo35473b(view);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public static void m35488e(@NonNull View view) {
        f8750c.mo35471c(view);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m35496a(@NonNull View view, int i) {
        m35499a();
        Field field = f8752e;
        if (field != null) {
            try {
                f8752e.setInt(view, i | (field.getInt(view) & (-13)));
            } catch (IllegalAccessException unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m35494a(@NonNull View view, @NonNull Matrix matrix) {
        f8750c.mo35474a(view, matrix);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static void m35492b(@NonNull View view, @NonNull Matrix matrix) {
        f8750c.mo35472b(view, matrix);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public static void m35490c(@NonNull View view, @Nullable Matrix matrix) {
        f8750c.mo35470c(view, matrix);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m35495a(@NonNull View view, int i, int i2, int i3, int i4) {
        f8750c.mo35475a(view, i, i2, i3, i4);
    }

    /* renamed from: a */
    private static void m35499a() {
        if (!f8753f) {
            try {
                f8752e = View.class.getDeclaredField("mViewFlags");
                f8752e.setAccessible(true);
            } catch (NoSuchFieldException unused) {
                Log.i(f8751d, "fetchViewFlagsField: ");
            }
            f8753f = true;
        }
    }

    private C1175aj() {
    }
}
