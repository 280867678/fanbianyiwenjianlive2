package p006b.p058q;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.os.Build;
import android.util.Property;
import android.view.View;
import p006b.p028g.p038l.C1158w;

/* renamed from: b.q.c0 */
/* loaded from: classes.dex */
public class C1293c0 {

    /* renamed from: a */
    private static final C1313i0 f6161a;

    /* renamed from: b */
    static final Property<View, Float> f6162b;

    /* renamed from: c */
    static final Property<View, Rect> f6163c;

    /* renamed from: b.q.c0$a */
    /* loaded from: classes.dex */
    static class C1294a extends Property<View, Float> {
        C1294a(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a */
        public Float get(View view) {
            return Float.valueOf(C1293c0.m22137c(view));
        }

        @Override // android.util.Property
        /* renamed from: b */
        public void set(View view, Float f) {
            C1293c0.m22133g(view, f.floatValue());
        }
    }

    /* renamed from: b.q.c0$b */
    /* loaded from: classes.dex */
    static class C1295b extends Property<View, Rect> {
        C1295b(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a */
        public Rect get(View view) {
            return C1158w.m22561u(view);
        }

        @Override // android.util.Property
        /* renamed from: b */
        public void set(View view, Rect rect) {
            C1158w.m22560u0(view, rect);
        }
    }

    static {
        int i = Build.VERSION.SDK_INT;
        f6161a = i >= 29 ? new C1311h0() : i >= 23 ? new C1309g0() : i >= 22 ? new C1307f0() : i >= 21 ? new C1305e0() : i >= 19 ? new C1299d0() : new C1313i0();
        f6162b = new C1294a(Float.class, "translationAlpha");
        f6163c = new C1295b(Rect.class, "clipBounds");
    }

    /* renamed from: a */
    public static void m22139a(View view) {
        f6161a.mo22102a(view);
    }

    /* renamed from: b */
    public static AbstractC1280b0 m22138b(View view) {
        return Build.VERSION.SDK_INT >= 18 ? new C1278a0(view) : C1348z.m21992e(view);
    }

    /* renamed from: c */
    public static float m22137c(View view) {
        return f6161a.mo22100c(view);
    }

    /* renamed from: d */
    public static AbstractC1330m0 m22136d(View view) {
        return Build.VERSION.SDK_INT >= 18 ? new C1322l0(view) : new C1320k0(view.getWindowToken());
    }

    /* renamed from: e */
    public static void m22135e(View view) {
        f6161a.mo22099d(view);
    }

    /* renamed from: f */
    public static void m22134f(View view, int i, int i2, int i3, int i4) {
        f6161a.mo22098e(view, i, i2, i3, i4);
    }

    /* renamed from: g */
    public static void m22133g(View view, float f) {
        f6161a.mo22097f(view, f);
    }

    /* renamed from: h */
    public static void m22132h(View view, int i) {
        f6161a.mo22096g(view, i);
    }

    /* renamed from: i */
    public static void m22131i(View view, Matrix matrix) {
        f6161a.mo22095h(view, matrix);
    }

    /* renamed from: j */
    public static void m22130j(View view, Matrix matrix) {
        f6161a.mo22094i(view, matrix);
    }
}
