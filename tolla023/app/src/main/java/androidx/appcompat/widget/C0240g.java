package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import androidx.appcompat.widget.C0286x;
import p006b.p007a.C0871a;
import p006b.p007a.C0873c;
import p006b.p007a.C0875e;
import p006b.p007a.p008k.p009a.C0881a;
import p006b.p028g.p029d.C1025a;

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
        private final int[] f1147a = {C0875e.f4281S, C0875e.f4279Q, C0875e.f4283a};

        /* renamed from: b */
        private final int[] f1148b = {C0875e.f4297o, C0875e.f4264B, C0875e.f4302t, C0875e.f4298p, C0875e.f4299q, C0875e.f4301s, C0875e.f4300r};

        /* renamed from: c */
        private final int[] f1149c = {C0875e.f4278P, C0875e.f4280R, C0875e.f4293k, C0875e.f4271I, C0875e.f4272J, C0875e.f4274L, C0875e.f4276N, C0875e.f4273K, C0875e.f4275M, C0875e.f4277O};

        /* renamed from: d */
        private final int[] f1150d = {C0875e.f4305w, C0875e.f4291i, C0875e.f4304v};

        /* renamed from: e */
        private final int[] f1151e = {C0875e.f4270H, C0875e.f4282T};

        /* renamed from: f */
        private final int[] f1152f = {C0875e.f4285c, C0875e.f4289g, C0875e.f4286d, C0875e.f4290h};

        C0241a() {
        }

        /* renamed from: f */
        private boolean m26763f(int[] iArr, int i) {
            for (int i2 : iArr) {
                if (i2 == i) {
                    return true;
                }
            }
            return false;
        }

        /* renamed from: g */
        private ColorStateList m26762g(Context context) {
            return m26761h(context, 0);
        }

        /* renamed from: h */
        private ColorStateList m26761h(Context context, int i) {
            int m26831c = C0222b0.m26831c(context, C0871a.f4238w);
            return new ColorStateList(new int[][]{C0222b0.f1084b, C0222b0.f1087e, C0222b0.f1085c, C0222b0.f1091i}, new int[]{C0222b0.m26832b(context, C0871a.f4236u), C1025a.m23069c(m26831c, i), C1025a.m23069c(m26831c, i), i});
        }

        /* renamed from: i */
        private ColorStateList m26760i(Context context) {
            return m26761h(context, C0222b0.m26831c(context, C0871a.f4235t));
        }

        /* renamed from: j */
        private ColorStateList m26759j(Context context) {
            return m26761h(context, C0222b0.m26831c(context, C0871a.f4236u));
        }

        /* renamed from: k */
        private ColorStateList m26758k(Context context) {
            int[][] iArr = new int[3];
            int[] iArr2 = new int[3];
            int i = C0871a.f4241z;
            ColorStateList m26829e = C0222b0.m26829e(context, i);
            if (m26829e == null || !m26829e.isStateful()) {
                iArr[0] = C0222b0.f1084b;
                iArr2[0] = C0222b0.m26832b(context, i);
                iArr[1] = C0222b0.f1088f;
                iArr2[1] = C0222b0.m26831c(context, C0871a.f4237v);
                iArr[2] = C0222b0.f1091i;
                iArr2[2] = C0222b0.m26831c(context, i);
            } else {
                iArr[0] = C0222b0.f1084b;
                iArr2[0] = m26829e.getColorForState(iArr[0], 0);
                iArr[1] = C0222b0.f1088f;
                iArr2[1] = C0222b0.m26831c(context, C0871a.f4237v);
                iArr[2] = C0222b0.f1091i;
                iArr2[2] = m26829e.getDefaultColor();
            }
            return new ColorStateList(iArr, iArr2);
        }

        /* renamed from: l */
        private void m26757l(Drawable drawable, int i, PorterDuff.Mode mode) {
            if (C0268r.m26580a(drawable)) {
                drawable = drawable.mutate();
            }
            if (mode == null) {
                mode = C0240g.f1144a;
            }
            drawable.setColorFilter(C0240g.m26768e(i, mode));
        }

        /* JADX WARN: Removed duplicated region for block: B:15:0x0061 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0046  */
        @Override // androidx.appcompat.widget.C0286x.AbstractC0291e
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public boolean mo26486a(Context context, int i, Drawable drawable) {
            int i2;
            boolean z;
            PorterDuff.Mode mode = C0240g.f1144a;
            int i3 = 16842801;
            if (m26763f(this.f1147a, i)) {
                i3 = C0871a.f4239x;
            } else if (m26763f(this.f1149c, i)) {
                i3 = C0871a.f4237v;
            } else if (m26763f(this.f1150d, i)) {
                mode = PorterDuff.Mode.MULTIPLY;
            } else if (i == C0875e.f4303u) {
                i3 = 16842800;
                i2 = Math.round(40.8f);
                z = true;
                if (!z) {
                    return false;
                }
                if (C0268r.m26580a(drawable)) {
                    drawable = drawable.mutate();
                }
                drawable.setColorFilter(C0240g.m26768e(C0222b0.m26831c(context, i3), mode));
                if (i2 != -1) {
                    drawable.setAlpha(i2);
                }
                return true;
            } else if (i != C0875e.f4294l) {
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
        public PorterDuff.Mode mo26485b(int i) {
            if (i == C0875e.f4268F) {
                return PorterDuff.Mode.MULTIPLY;
            }
            return null;
        }

        @Override // androidx.appcompat.widget.C0286x.AbstractC0291e
        /* renamed from: c */
        public Drawable mo26484c(C0286x c0286x, Context context, int i) {
            if (i == C0875e.f4292j) {
                return new LayerDrawable(new Drawable[]{c0286x.m26504j(context, C0875e.f4291i), c0286x.m26504j(context, C0875e.f4293k)});
            }
            return null;
        }

        @Override // androidx.appcompat.widget.C0286x.AbstractC0291e
        /* renamed from: d */
        public ColorStateList mo26483d(Context context, int i) {
            if (i == C0875e.f4295m) {
                return C0881a.m23786c(context, C0873c.f4247e);
            }
            if (i == C0875e.f4269G) {
                return C0881a.m23786c(context, C0873c.f4250h);
            }
            if (i == C0875e.f4268F) {
                return m26758k(context);
            }
            if (i == C0875e.f4288f) {
                return m26759j(context);
            }
            if (i == C0875e.f4284b) {
                return m26762g(context);
            }
            if (i == C0875e.f4287e) {
                return m26760i(context);
            }
            if (i == C0875e.f4266D || i == C0875e.f4267E) {
                return C0881a.m23786c(context, C0873c.f4249g);
            }
            if (m26763f(this.f1148b, i)) {
                return C0222b0.m26829e(context, C0871a.f4239x);
            }
            if (m26763f(this.f1151e, i)) {
                return C0881a.m23786c(context, C0873c.f4246d);
            }
            if (m26763f(this.f1152f, i)) {
                return C0881a.m23786c(context, C0873c.f4245c);
            }
            if (i != C0875e.f4263A) {
                return null;
            }
            return C0881a.m23786c(context, C0873c.f4248f);
        }

        @Override // androidx.appcompat.widget.C0286x.AbstractC0291e
        /* renamed from: e */
        public boolean mo26482e(Context context, int i, Drawable drawable) {
            Drawable findDrawableByLayerId;
            int m26831c;
            if (i == C0875e.f4265C) {
                LayerDrawable layerDrawable = (LayerDrawable) drawable;
                Drawable findDrawableByLayerId2 = layerDrawable.findDrawableByLayerId(16908288);
                int i2 = C0871a.f4239x;
                m26757l(findDrawableByLayerId2, C0222b0.m26831c(context, i2), C0240g.f1144a);
                m26757l(layerDrawable.findDrawableByLayerId(16908303), C0222b0.m26831c(context, i2), C0240g.f1144a);
                findDrawableByLayerId = layerDrawable.findDrawableByLayerId(16908301);
                m26831c = C0222b0.m26831c(context, C0871a.f4237v);
            } else if (i != C0875e.f4307y && i != C0875e.f4306x && i != C0875e.f4308z) {
                return false;
            } else {
                LayerDrawable layerDrawable2 = (LayerDrawable) drawable;
                m26757l(layerDrawable2.findDrawableByLayerId(16908288), C0222b0.m26832b(context, C0871a.f4239x), C0240g.f1144a);
                Drawable findDrawableByLayerId3 = layerDrawable2.findDrawableByLayerId(16908303);
                int i3 = C0871a.f4237v;
                m26757l(findDrawableByLayerId3, C0222b0.m26831c(context, i3), C0240g.f1144a);
                findDrawableByLayerId = layerDrawable2.findDrawableByLayerId(16908301);
                m26831c = C0222b0.m26831c(context, i3);
            }
            m26757l(findDrawableByLayerId, m26831c, C0240g.f1144a);
            return true;
        }
    }

    /* renamed from: b */
    public static synchronized C0240g m26771b() {
        C0240g c0240g;
        synchronized (C0240g.class) {
            if (f1145b == null) {
                m26765h();
            }
            c0240g = f1145b;
        }
        return c0240g;
    }

    /* renamed from: e */
    public static synchronized PorterDuffColorFilter m26768e(int i, PorterDuff.Mode mode) {
        PorterDuffColorFilter m26502l;
        synchronized (C0240g.class) {
            m26502l = C0286x.m26502l(i, mode);
        }
        return m26502l;
    }

    /* renamed from: h */
    public static synchronized void m26765h() {
        synchronized (C0240g.class) {
            if (f1145b == null) {
                C0240g c0240g = new C0240g();
                f1145b = c0240g;
                c0240g.f1146c = C0286x.m26506h();
                f1145b.f1146c.m26493u(new C0241a());
            }
        }
    }

    /* renamed from: i */
    public static void m26764i(Drawable drawable, C0237e0 c0237e0, int[] iArr) {
        C0286x.m26491w(drawable, c0237e0, iArr);
    }

    /* renamed from: c */
    public synchronized Drawable m26770c(Context context, int i) {
        return this.f1146c.m26504j(context, i);
    }

    /* renamed from: d */
    public synchronized Drawable m26769d(Context context, int i, boolean z) {
        return this.f1146c.m26503k(context, i, z);
    }

    /* renamed from: f */
    public synchronized ColorStateList m26767f(Context context, int i) {
        return this.f1146c.m26501m(context, i);
    }

    /* renamed from: g */
    public synchronized void m26766g(Context context) {
        this.f1146c.m26495s(context);
    }
}
