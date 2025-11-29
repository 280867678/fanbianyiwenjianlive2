package android.support.p014d;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.os.Build;
import android.support.p025v4.view.ViewCompat;
import android.util.Log;
import android.util.Property;
import android.view.View;
import java.lang.reflect.Field;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: android.support.d.ad */
/* loaded from: classes.dex */
public class ViewUtils {

    /* renamed from: a */
    static final Property<View, Float> f646a;

    /* renamed from: b */
    static final Property<View, Rect> f647b;

    /* renamed from: c */
    private static final ViewUtilsBase f648c;

    /* renamed from: d */
    private static Field f649d;

    /* renamed from: e */
    private static boolean f650e;

    static {
        if (Build.VERSION.SDK_INT >= 22) {
            f648c = new ViewUtilsApi22();
        } else if (Build.VERSION.SDK_INT >= 21) {
            f648c = new ViewUtilsApi21();
        } else if (Build.VERSION.SDK_INT >= 19) {
            f648c = new ViewUtilsApi19();
        } else {
            f648c = new ViewUtilsBase();
        }
        f646a = new Property<View, Float>(Float.class, "translationAlpha") { // from class: android.support.d.ad.1
            /* renamed from: a */
            public Float get(View view) {
                return Float.valueOf(ViewUtils.m25801c(view));
            }

            /* renamed from: a */
            public void set(View view, Float f) {
                ViewUtils.m25807a(view, f.floatValue());
            }
        };
        f647b = new Property<View, Rect>(Rect.class, "clipBounds") { // from class: android.support.d.ad.2
            /* renamed from: a */
            public Rect get(View view) {
                return ViewCompat.m23649y(view);
            }

            /* renamed from: a */
            public void set(View view, Rect rect) {
                ViewCompat.m23693a(view, rect);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static ViewOverlayImpl m25808a(View view) {
        if (Build.VERSION.SDK_INT >= 18) {
            return new ViewOverlayApi18(view);
        }
        return ViewOverlayApi14.m25816d(view);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static WindowIdImpl m25803b(View view) {
        if (Build.VERSION.SDK_INT >= 18) {
            return new WindowIdApi18(view);
        }
        return new WindowIdApi14(view.getWindowToken());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m25807a(View view, float f) {
        f648c.mo25788a(view, f);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public static float m25801c(View view) {
        return f648c.mo25789a(view);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public static void m25800d(View view) {
        f648c.mo25785b(view);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public static void m25799e(View view) {
        f648c.mo25783c(view);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m25806a(View view, int i) {
        m25809a();
        Field field = f649d;
        if (field != null) {
            try {
                f649d.setInt(view, i | (field.getInt(view) & (-13)));
            } catch (IllegalAccessException unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m25804a(View view, Matrix matrix) {
        f648c.mo25786a(view, matrix);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static void m25802b(View view, Matrix matrix) {
        f648c.mo25784b(view, matrix);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m25805a(View view, int i, int i2, int i3, int i4) {
        f648c.mo25787a(view, i, i2, i3, i4);
    }

    /* renamed from: a */
    private static void m25809a() {
        if (!f650e) {
            try {
                f649d = View.class.getDeclaredField("mViewFlags");
                f649d.setAccessible(true);
            } catch (NoSuchFieldException unused) {
                Log.i("ViewUtils", "fetchViewFlagsField: ");
            }
            f650e = true;
        }
    }
}
