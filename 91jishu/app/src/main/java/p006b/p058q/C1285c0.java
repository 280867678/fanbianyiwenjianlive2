package p006b.p058q;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.os.Build;
import android.util.Property;
import android.view.View;
import p006b.p028g.p038l.C1150w;

/* renamed from: b.q.c0 */
/* loaded from: classes.dex */
public class C1285c0 {

    /* renamed from: a */
    private static final C1305i0 f6174a;

    /* renamed from: b */
    static final Property<View, Float> f6175b;

    /* renamed from: c */
    static final Property<View, Rect> f6176c;

    /* renamed from: b.q.c0$a */
    /* loaded from: classes.dex */
    static class C1286a extends Property<View, Float> {
        C1286a(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a */
        public Float get(View view) {
            return Float.valueOf(C1285c0.m21092c(view));
        }

        @Override // android.util.Property
        /* renamed from: b */
        public void set(View view, Float f) {
            C1285c0.m21088g(view, f.floatValue());
        }
    }

    /* renamed from: b.q.c0$b */
    /* loaded from: classes.dex */
    static class C1287b extends Property<View, Rect> {
        C1287b(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a */
        public Rect get(View view) {
            return C1150w.m21516u(view);
        }

        @Override // android.util.Property
        /* renamed from: b */
        public void set(View view, Rect rect) {
            C1150w.m21515u0(view, rect);
        }
    }

    static {
        int i = Build.VERSION.SDK_INT;
        f6174a = i >= 29 ? new C1303h0() : i >= 23 ? new C1301g0() : i >= 22 ? new C1299f0() : i >= 21 ? new C1297e0() : i >= 19 ? new C1291d0() : new C1305i0();
        f6175b = new C1286a(Float.class, "translationAlpha");
        f6176c = new C1287b(Rect.class, "clipBounds");
    }

    /* renamed from: a */
    public static void m21094a(View view) {
        f6174a.mo21057a(view);
    }

    /* renamed from: b */
    public static AbstractC1272b0 m21093b(View view) {
        return Build.VERSION.SDK_INT >= 18 ? new C1270a0(view) : C1340z.m20947e(view);
    }

    /* renamed from: c */
    public static float m21092c(View view) {
        return f6174a.mo21055c(view);
    }

    /* renamed from: d */
    public static AbstractC1322m0 m21091d(View view) {
        return Build.VERSION.SDK_INT >= 18 ? new C1314l0(view) : new C1312k0(view.getWindowToken());
    }

    /* renamed from: e */
    public static void m21090e(View view) {
        f6174a.mo21054d(view);
    }

    /* renamed from: f */
    public static void m21089f(View view, int i, int i2, int i3, int i4) {
        f6174a.mo21053e(view, i, i2, i3, i4);
    }

    /* renamed from: g */
    public static void m21088g(View view, float f) {
        f6174a.mo21052f(view, f);
    }

    /* renamed from: h */
    public static void m21087h(View view, int i) {
        f6174a.mo21051g(view, i);
    }

    /* renamed from: i */
    public static void m21086i(View view, Matrix matrix) {
        f6174a.mo21050h(view, matrix);
    }

    /* renamed from: j */
    public static void m21085j(View view, Matrix matrix) {
        f6174a.mo21049i(view, matrix);
    }
}
