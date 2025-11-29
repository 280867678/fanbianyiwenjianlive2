package p006b.p058q;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.os.Build;
import android.util.Property;
import android.view.View;
import p006b.p028g.p038l.C1132w;

/* renamed from: b.q.c0 */
/* loaded from: classes.dex */
public class C1267c0 {

    /* renamed from: a */
    private static final C1287i0 f6168a;

    /* renamed from: b */
    static final Property<View, Float> f6169b;

    /* renamed from: c */
    static final Property<View, Rect> f6170c;

    /* renamed from: b.q.c0$a */
    /* loaded from: classes.dex */
    static class C1268a extends Property<View, Float> {
        C1268a(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a */
        public Float get(View view) {
            return Float.valueOf(C1267c0.m6857c(view));
        }

        @Override // android.util.Property
        /* renamed from: b */
        public void set(View view, Float f) {
            C1267c0.m6861g(view, f.floatValue());
        }
    }

    /* renamed from: b.q.c0$b */
    /* loaded from: classes.dex */
    static class C1269b extends Property<View, Rect> {
        C1269b(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a */
        public Rect get(View view) {
            return C1132w.m6332u(view);
        }

        @Override // android.util.Property
        /* renamed from: b */
        public void set(View view, Rect rect) {
            C1132w.m6333u0(view, rect);
        }
    }

    static {
        int i = Build.VERSION.SDK_INT;
        f6168a = i >= 29 ? new C1285h0() : i >= 23 ? new C1283g0() : i >= 22 ? new C1281f0() : i >= 21 ? new C1279e0() : i >= 19 ? new C1273d0() : new C1287i0();
        f6169b = new C1268a(Float.class, "translationAlpha");
        f6170c = new C1269b(Rect.class, "clipBounds");
    }

    /* renamed from: a */
    public static void m6855a(View view) {
        f6168a.mo6419a(view);
    }

    /* renamed from: b */
    public static AbstractC1254b0 m6856b(View view) {
        return Build.VERSION.SDK_INT >= 18 ? new C1252a0(view) : C1322z.m7075e(view);
    }

    /* renamed from: c */
    public static float m6857c(View view) {
        return f6168a.mo6420c(view);
    }

    /* renamed from: d */
    public static AbstractC1304m0 m6858d(View view) {
        return Build.VERSION.SDK_INT >= 18 ? new C1296l0(view) : new C1294k0(view.getWindowToken());
    }

    /* renamed from: e */
    public static void m6859e(View view) {
        f6168a.mo6421d(view);
    }

    /* renamed from: f */
    public static void m6860f(View view, int i, int i2, int i3, int i4) {
        f6168a.mo6426e(view, i, i2, i3, i4);
    }

    /* renamed from: g */
    public static void m6861g(View view, float f) {
        f6168a.mo6422f(view, f);
    }

    /* renamed from: h */
    public static void m6862h(View view, int i) {
        f6168a.mo6428g(view, i);
    }

    /* renamed from: i */
    public static void m6863i(View view, Matrix matrix) {
        f6168a.mo6424h(view, matrix);
    }

    /* renamed from: j */
    public static void m6864j(View view, Matrix matrix) {
        f6168a.mo6425i(view, matrix);
    }
}
