package android.support.transition;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.os.Build;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.support.p019v4.view.ViewCompat;
import android.util.Log;
import android.util.Property;
import android.view.View;
import java.lang.reflect.Field;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: android.support.transition.at */
/* loaded from: classes3.dex */
public class C0633at {

    /* renamed from: a */
    static final Property<View, Float> f2672a;

    /* renamed from: b */
    static final Property<View, Rect> f2673b;

    /* renamed from: c */
    private static final AbstractC0641az f2674c;

    /* renamed from: d */
    private static final String f2675d = "ViewUtils";

    /* renamed from: e */
    private static Field f2676e = null;

    /* renamed from: f */
    private static boolean f2677f = false;

    /* renamed from: g */
    private static final int f2678g = 12;

    C0633at() {
    }

    static {
        if (Build.VERSION.SDK_INT >= 22) {
            f2674c = new C0640ay();
        } else if (Build.VERSION.SDK_INT >= 21) {
            f2674c = new C0639ax();
        } else if (Build.VERSION.SDK_INT >= 19) {
            f2674c = new C0638aw();
        } else if (Build.VERSION.SDK_INT >= 18) {
            f2674c = new C0637av();
        } else {
            f2674c = new C0636au();
        }
        f2672a = new Property<View, Float>(Float.class, "translationAlpha") { // from class: android.support.transition.at.1
            /* renamed from: a */
            public Float get(View view) {
                return Float.valueOf(C0633at.m70605c(view));
            }

            /* renamed from: a */
            public void set(View view, Float f) {
                C0633at.m70611a(view, f.floatValue());
            }
        };
        f2673b = new Property<View, Rect>(Rect.class, "clipBounds") { // from class: android.support.transition.at.2
            /* renamed from: a */
            public Rect get(View view) {
                return ViewCompat.getClipBounds(view);
            }

            /* renamed from: a */
            public void set(View view, Rect rect) {
                ViewCompat.setClipBounds(view, rect);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static AbstractC0632as m70612a(@AbstractC0208af View view) {
        return f2674c.mo70591a(view);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static AbstractC0647bd m70607b(@AbstractC0208af View view) {
        return f2674c.mo70587b(view);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m70611a(@AbstractC0208af View view, float f) {
        f2674c.mo70590a(view, f);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public static float m70605c(@AbstractC0208af View view) {
        return f2674c.mo70585c(view);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public static void m70603d(@AbstractC0208af View view) {
        f2674c.mo70583d(view);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public static void m70602e(@AbstractC0208af View view) {
        f2674c.mo70582e(view);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m70610a(@AbstractC0208af View view, int i) {
        m70613a();
        Field field = f2676e;
        if (field != null) {
            try {
                f2676e.setInt(view, i | (field.getInt(view) & (-13)));
            } catch (IllegalAccessException unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m70608a(@AbstractC0208af View view, @AbstractC0208af Matrix matrix) {
        f2674c.mo70588a(view, matrix);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static void m70606b(@AbstractC0208af View view, @AbstractC0208af Matrix matrix) {
        f2674c.mo70586b(view, matrix);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public static void m70604c(@AbstractC0208af View view, @AbstractC0209ag Matrix matrix) {
        f2674c.mo70584c(view, matrix);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m70609a(@AbstractC0208af View view, int i, int i2, int i3, int i4) {
        f2674c.mo70589a(view, i, i2, i3, i4);
    }

    /* renamed from: a */
    private static void m70613a() {
        if (!f2677f) {
            try {
                f2676e = View.class.getDeclaredField("mViewFlags");
                f2676e.setAccessible(true);
            } catch (NoSuchFieldException unused) {
                Log.i(f2675d, "fetchViewFlagsField: ");
            }
            f2677f = true;
        }
    }
}
