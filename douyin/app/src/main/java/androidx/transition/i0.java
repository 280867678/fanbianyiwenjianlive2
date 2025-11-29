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
/* loaded from: classes.dex */
public class i0 {

    /* renamed from: a  reason: collision with root package name */
    private static final m0 f2005a;

    /* renamed from: b  reason: collision with root package name */
    private static final String f2006b = "ViewUtils";

    /* renamed from: c  reason: collision with root package name */
    private static Field f2007c = null;

    /* renamed from: d  reason: collision with root package name */
    private static boolean f2008d = false;
    private static final int e = 12;
    static final Property<View, Float> f;
    static final Property<View, Rect> g;

    /* compiled from: ViewUtils.java */
    /* loaded from: classes.dex */
    static class a extends Property<View, Float> {
        a(Class cls, String str) {
            super(cls, str);
        }

        /* renamed from: a */
        public Float get(View view) {
            return Float.valueOf(i0.c(view));
        }

        /* renamed from: a */
        public void set(View view, Float f) {
            i0.a(view, f.floatValue());
        }
    }

    /* compiled from: ViewUtils.java */
    /* loaded from: classes.dex */
    static class b extends Property<View, Rect> {
        b(Class cls, String str) {
            super(cls, str);
        }

        /* renamed from: a */
        public Rect get(View view) {
            return ViewCompat.q(view);
        }

        /* renamed from: a */
        public void set(View view, Rect rect) {
            ViewCompat.a(view, rect);
        }
    }

    static {
        int i = Build.VERSION.SDK_INT;
        if (i >= 22) {
            f2005a = new l0();
        } else if (i >= 21) {
            f2005a = new k0();
        } else if (i >= 19) {
            f2005a = new j0();
        } else {
            f2005a = new m0();
        }
        f = new a(Float.class, "translationAlpha");
        g = new b(Rect.class, "clipBounds");
    }

    private i0() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(@NonNull View view, float f2) {
        f2005a.a(view, f2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static h0 b(@NonNull View view) {
        if (Build.VERSION.SDK_INT >= 18) {
            return new g0(view);
        }
        return f0.c(view);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static float c(@NonNull View view) {
        return f2005a.b(view);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static q0 d(@NonNull View view) {
        if (Build.VERSION.SDK_INT >= 18) {
            return new p0(view);
        }
        return new o0(view.getWindowToken());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void e(@NonNull View view) {
        f2005a.c(view);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(@NonNull View view) {
        f2005a.a(view);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void c(@NonNull View view, @NonNull Matrix matrix) {
        f2005a.c(view, matrix);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(@NonNull View view, int i) {
        a();
        Field field = f2007c;
        if (field != null) {
            try {
                f2007c.setInt(view, i | (field.getInt(view) & (-13)));
            } catch (IllegalAccessException unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void b(@NonNull View view, @NonNull Matrix matrix) {
        f2005a.b(view, matrix);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(@NonNull View view, @Nullable Matrix matrix) {
        f2005a.a(view, matrix);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(@NonNull View view, int i, int i2, int i3, int i4) {
        f2005a.a(view, i, i2, i3, i4);
    }

    private static void a() {
        if (!f2008d) {
            try {
                f2007c = View.class.getDeclaredField("mViewFlags");
                f2007c.setAccessible(true);
            } catch (NoSuchFieldException unused) {
                Log.i(f2006b, "fetchViewFlagsField: ");
            }
            f2008d = true;
        }
    }
}
