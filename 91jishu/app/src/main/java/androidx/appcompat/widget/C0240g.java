package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import androidx.appcompat.widget.C0286x;
import p006b.p007a.C0863a;
import p006b.p007a.C0865c;
import p006b.p007a.C0867e;
import p006b.p007a.p008k.p009a.C0873a;
import p006b.p028g.p029d.C1017a;

/* renamed from: androidx.appcompat.widget.g */
/* loaded from: classes.dex */
public final class C0240g {

    /* renamed from: a */
    private static final PorterDuff.Mode f1144a = PorterDuff.Mode.SRC_IN;

    /* renamed from: b */
    private static C0240g f1145b;

    /* renamed from: c */
    private C0286x f1146c;

    /* renamed from: androidx.appcompat.widget.g$a */
    /* loaded from: classes.dex */
    public class C0241a implements C0286x.AbstractC0291e {

        /* renamed from: a */
        private final int[] f1147a = {C0867e.f4296S, C0867e.f4294Q, C0867e.f4298a};

        /* renamed from: b */
        private final int[] f1148b = {C0867e.f4312o, C0867e.f4279B, C0867e.f4317t, C0867e.f4313p, C0867e.f4314q, C0867e.f4316s, C0867e.f4315r};

        /* renamed from: c */
        private final int[] f1149c = {C0867e.f4293P, C0867e.f4295R, C0867e.f4308k, C0867e.f4286I, C0867e.f4287J, C0867e.f4289L, C0867e.f4291N, C0867e.f4288K, C0867e.f4290M, C0867e.f4292O};

        /* renamed from: d */
        private final int[] f1150d = {C0867e.f4320w, C0867e.f4306i, C0867e.f4319v};

        /* renamed from: e */
        private final int[] f1151e = {C0867e.f4285H, C0867e.f4297T};

        /* renamed from: f */
        private final int[] f1152f = {C0867e.f4300c, C0867e.f4304g, C0867e.f4301d, C0867e.f4305h};

        C0241a() {
        }

        /* renamed from: f */
        private boolean m25728f(int[] iArr, int i) {
            for (int i2 : iArr) {
                if (i2 == i) {
                    return true;
                }
            }
            return false;
        }

        /* renamed from: g */
        private ColorStateList m25727g(Context context) {
            return m25726h(context, 0);
        }

        /* renamed from: h */
        private ColorStateList m25726h(Context context, int i) {
            int m25796c = C0222b0.m25796c(context, C0863a.f4253w);
            return new ColorStateList(new int[][]{C0222b0.f1084b, C0222b0.f1087e, C0222b0.f1085c, C0222b0.f1091i}, new int[]{C0222b0.m25797b(context, C0863a.f4251u), C1017a.m22024c(m25796c, i), C1017a.m22024c(m25796c, i), i});
        }

        /* renamed from: i */
        private ColorStateList m25725i(Context context) {
            return m25726h(context, C0222b0.m25796c(context, C0863a.f4250t));
        }

        /* renamed from: j */
        private ColorStateList m25724j(Context context) {
            return m25726h(context, C0222b0.m25796c(context, C0863a.f4251u));
        }

        /* renamed from: k */
        private ColorStateList m25723k(Context context) {
            int[][] iArr = new int[3];
            int[] iArr2 = new int[3];
            int i = C0863a.f4256z;
            ColorStateList m25794e = C0222b0.m25794e(context, i);
            if (m25794e == null || !m25794e.isStateful()) {
                iArr[0] = C0222b0.f1084b;
                iArr2[0] = C0222b0.m25797b(context, i);
                iArr[1] = C0222b0.f1088f;
                iArr2[1] = C0222b0.m25796c(context, C0863a.f4252v);
                iArr[2] = C0222b0.f1091i;
                iArr2[2] = C0222b0.m25796c(context, i);
            } else {
                iArr[0] = C0222b0.f1084b;
                iArr2[0] = m25794e.getColorForState(iArr[0], 0);
                iArr[1] = C0222b0.f1088f;
                iArr2[1] = C0222b0.m25796c(context, C0863a.f4252v);
                iArr[2] = C0222b0.f1091i;
                iArr2[2] = m25794e.getDefaultColor();
            }
            return new ColorStateList(iArr, iArr2);
        }

        /* renamed from: l */
        private void m25722l(Drawable drawable, int i, PorterDuff.Mode mode) {
            if (C0268r.m25545a(drawable)) {
                drawable = drawable.mutate();
            }
            if (mode == null) {
                mode = C0240g.f1144a;
            }
            drawable.setColorFilter(C0240g.m25733e(i, mode));
        }

        /* JADX WARN: Removed duplicated region for block: B:15:0x0061 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0046  */
        @Override // androidx.appcompat.widget.C0286x.AbstractC0291e
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public boolean mo25451a(Context context, int i, Drawable drawable) {
            int i2;
            boolean z;
            PorterDuff.Mode mode = C0240g.f1144a;
            int i3 = 16842801;
            if (m25728f(this.f1147a, i)) {
                i3 = C0863a.f4254x;
            } else if (m25728f(this.f1149c, i)) {
                i3 = C0863a.f4252v;
            } else if (m25728f(this.f1150d, i)) {
                mode = PorterDuff.Mode.MULTIPLY;
            } else if (i == C0867e.f4318u) {
                i3 = 16842800;
                i2 = Math.round(40.8f);
                z = true;
                if (!z) {
                    return false;
                }
                if (C0268r.m25545a(drawable)) {
                    drawable = drawable.mutate();
                }
                drawable.setColorFilter(C0240g.m25733e(C0222b0.m25796c(context, i3), mode));
                if (i2 != -1) {
                    drawable.setAlpha(i2);
                }
                return true;
            } else if (i != C0867e.f4309l) {
                i2 = -1;
                z = false;
                i3 = 0;
                if (!z) {
                }
            }
            i2 = -1;
            z = true;
            if (!z) {
            }
        }

        @Override // androidx.appcompat.widget.C0286x.AbstractC0291e
        /* renamed from: b */
        public PorterDuff.Mode mo25450b(int i) {
            if (i == C0867e.f4283F) {
                return PorterDuff.Mode.MULTIPLY;
            }
            return null;
        }

        @Override // androidx.appcompat.widget.C0286x.AbstractC0291e
        /* renamed from: c */
        public Drawable mo25449c(C0286x c0286x, Context context, int i) {
            if (i == C0867e.f4307j) {
                return new LayerDrawable(new Drawable[]{c0286x.m25469j(context, C0867e.f4306i), c0286x.m25469j(context, C0867e.f4308k)});
            }
            return null;
        }

        @Override // androidx.appcompat.widget.C0286x.AbstractC0291e
        /* renamed from: d */
        public ColorStateList mo25448d(Context context, int i) {
            if (i == C0867e.f4310m) {
                return C0873a.m22741c(context, C0865c.f4262e);
            }
            if (i == C0867e.f4284G) {
                return C0873a.m22741c(context, C0865c.f4265h);
            }
            if (i == C0867e.f4283F) {
                return m25723k(context);
            }
            if (i == C0867e.f4303f) {
                return m25724j(context);
            }
            if (i == C0867e.f4299b) {
                return m25727g(context);
            }
            if (i == C0867e.f4302e) {
                return m25725i(context);
            }
            if (i == C0867e.f4281D || i == C0867e.f4282E) {
                return C0873a.m22741c(context, C0865c.f4264g);
            }
            if (m25728f(this.f1148b, i)) {
                return C0222b0.m25794e(context, C0863a.f4254x);
            }
            if (m25728f(this.f1151e, i)) {
                return C0873a.m22741c(context, C0865c.f4261d);
            }
            if (m25728f(this.f1152f, i)) {
                return C0873a.m22741c(context, C0865c.f4260c);
            }
            if (i != C0867e.f4278A) {
                return null;
            }
            return C0873a.m22741c(context, C0865c.f4263f);
        }

        @Override // androidx.appcompat.widget.C0286x.AbstractC0291e
        /* renamed from: e */
        public boolean mo25447e(Context context, int i, Drawable drawable) {
            Drawable findDrawableByLayerId;
            int m25796c;
            if (i == C0867e.f4280C) {
                LayerDrawable layerDrawable = (LayerDrawable) drawable;
                Drawable findDrawableByLayerId2 = layerDrawable.findDrawableByLayerId(16908288);
                int i2 = C0863a.f4254x;
                m25722l(findDrawableByLayerId2, C0222b0.m25796c(context, i2), C0240g.f1144a);
                m25722l(layerDrawable.findDrawableByLayerId(16908303), C0222b0.m25796c(context, i2), C0240g.f1144a);
                findDrawableByLayerId = layerDrawable.findDrawableByLayerId(16908301);
                m25796c = C0222b0.m25796c(context, C0863a.f4252v);
            } else if (i != C0867e.f4322y && i != C0867e.f4321x && i != C0867e.f4323z) {
                return false;
            } else {
                LayerDrawable layerDrawable2 = (LayerDrawable) drawable;
                m25722l(layerDrawable2.findDrawableByLayerId(16908288), C0222b0.m25797b(context, C0863a.f4254x), C0240g.f1144a);
                Drawable findDrawableByLayerId3 = layerDrawable2.findDrawableByLayerId(16908303);
                int i3 = C0863a.f4252v;
                m25722l(findDrawableByLayerId3, C0222b0.m25796c(context, i3), C0240g.f1144a);
                findDrawableByLayerId = layerDrawable2.findDrawableByLayerId(16908301);
                m25796c = C0222b0.m25796c(context, i3);
            }
            m25722l(findDrawableByLayerId, m25796c, C0240g.f1144a);
            return true;
        }
    }

    /* renamed from: b */
    public static synchronized C0240g m25736b() {
        C0240g c0240g;
        synchronized (C0240g.class) {
            if (f1145b == null) {
                m25730h();
            }
            c0240g = f1145b;
        }
        return c0240g;
    }

    /* renamed from: e */
    public static synchronized PorterDuffColorFilter m25733e(int i, PorterDuff.Mode mode) {
        PorterDuffColorFilter m25467l;
        synchronized (C0240g.class) {
            m25467l = C0286x.m25467l(i, mode);
        }
        return m25467l;
    }

    /* renamed from: h */
    public static synchronized void m25730h() {
        synchronized (C0240g.class) {
            if (f1145b == null) {
                C0240g c0240g = new C0240g();
                f1145b = c0240g;
                c0240g.f1146c = C0286x.m25471h();
                f1145b.f1146c.m25458u(new C0241a());
            }
        }
    }

    /* renamed from: i */
    public static void m25729i(Drawable drawable, C0237e0 c0237e0, int[] iArr) {
        C0286x.m25456w(drawable, c0237e0, iArr);
    }

    /* renamed from: c */
    public synchronized Drawable m25735c(Context context, int i) {
        return this.f1146c.m25469j(context, i);
    }

    /* renamed from: d */
    public synchronized Drawable m25734d(Context context, int i, boolean z) {
        return this.f1146c.m25468k(context, i, z);
    }

    /* renamed from: f */
    public synchronized ColorStateList m25732f(Context context, int i) {
        return this.f1146c.m25466m(context, i);
    }

    /* renamed from: g */
    public synchronized void m25731g(Context context) {
        this.f1146c.m25460s(context);
    }
}
