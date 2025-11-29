package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import androidx.appcompat.widget.C0275x;
import p006b.p007a.C0845a;
import p006b.p007a.C0847c;
import p006b.p007a.C0849e;
import p006b.p007a.p008k.p009a.C0855a;
import p006b.p028g.p029d.C0999a;

/* renamed from: androidx.appcompat.widget.g */
/* loaded from: classes.dex */
public final class C0229g {

    /* renamed from: a */
    private static final PorterDuff.Mode f1144a = PorterDuff.Mode.SRC_IN;

    /* renamed from: b */
    private static C0229g f1145b;

    /* renamed from: c */
    private C0275x f1146c;

    /* renamed from: androidx.appcompat.widget.g$a */
    /* loaded from: classes.dex */
    public class C0230a implements C0275x.AbstractC0280e {

        /* renamed from: a */
        private final int[] f1147a = {C0849e.f4290S, C0849e.f4288Q, C0849e.f4292a};

        /* renamed from: b */
        private final int[] f1148b = {C0849e.f4306o, C0849e.f4273B, C0849e.f4311t, C0849e.f4307p, C0849e.f4308q, C0849e.f4310s, C0849e.f4309r};

        /* renamed from: c */
        private final int[] f1149c = {C0849e.f4287P, C0849e.f4289R, C0849e.f4302k, C0849e.f4280I, C0849e.f4281J, C0849e.f4283L, C0849e.f4285N, C0849e.f4282K, C0849e.f4284M, C0849e.f4286O};

        /* renamed from: d */
        private final int[] f1150d = {C0849e.f4314w, C0849e.f4300i, C0849e.f4313v};

        /* renamed from: e */
        private final int[] f1151e = {C0849e.f4279H, C0849e.f4291T};

        /* renamed from: f */
        private final int[] f1152f = {C0849e.f4294c, C0849e.f4298g, C0849e.f4295d, C0849e.f4299h};

        C0230a() {
        }

        /* renamed from: f */
        private boolean m1179f(int[] iArr, int i) {
            for (int i2 : iArr) {
                if (i2 == i) {
                    return true;
                }
            }
            return false;
        }

        /* renamed from: g */
        private ColorStateList m1180g(Context context) {
            return m1181h(context, 0);
        }

        /* renamed from: h */
        private ColorStateList m1181h(Context context, int i) {
            int m1099c = C0211b0.m1099c(context, C0845a.f4247w);
            return new ColorStateList(new int[][]{C0211b0.f1084b, C0211b0.f1087e, C0211b0.f1085c, C0211b0.f1091i}, new int[]{C0211b0.m1098b(context, C0845a.f4245u), C0999a.m5761c(m1099c, i), C0999a.m5761c(m1099c, i), i});
        }

        /* renamed from: i */
        private ColorStateList m1182i(Context context) {
            return m1181h(context, C0211b0.m1099c(context, C0845a.f4244t));
        }

        /* renamed from: j */
        private ColorStateList m1183j(Context context) {
            return m1181h(context, C0211b0.m1099c(context, C0845a.f4245u));
        }

        /* renamed from: k */
        private ColorStateList m1184k(Context context) {
            int[][] iArr = new int[3];
            int[] iArr2 = new int[3];
            int i = C0845a.f4250z;
            ColorStateList m1101e = C0211b0.m1101e(context, i);
            if (m1101e == null || !m1101e.isStateful()) {
                iArr[0] = C0211b0.f1084b;
                iArr2[0] = C0211b0.m1098b(context, i);
                iArr[1] = C0211b0.f1088f;
                iArr2[1] = C0211b0.m1099c(context, C0845a.f4246v);
                iArr[2] = C0211b0.f1091i;
                iArr2[2] = C0211b0.m1099c(context, i);
            } else {
                iArr[0] = C0211b0.f1084b;
                iArr2[0] = m1101e.getColorForState(iArr[0], 0);
                iArr[1] = C0211b0.f1088f;
                iArr2[1] = C0211b0.m1099c(context, C0845a.f4246v);
                iArr[2] = C0211b0.f1091i;
                iArr2[2] = m1101e.getDefaultColor();
            }
            return new ColorStateList(iArr, iArr2);
        }

        /* renamed from: l */
        private void m1185l(Drawable drawable, int i, PorterDuff.Mode mode) {
            if (C0257r.m1400a(drawable)) {
                drawable = drawable.mutate();
            }
            if (mode == null) {
                mode = C0229g.f1144a;
            }
            drawable.setColorFilter(C0229g.m1172e(i, mode));
        }

        /* JADX WARN: Removed duplicated region for block: B:15:0x0061 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0046  */
        @Override // androidx.appcompat.widget.C0275x.AbstractC0280e
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public boolean mo1695a(Context context, int i, Drawable drawable) {
            int i2;
            boolean z;
            PorterDuff.Mode mode = C0229g.f1144a;
            int i3 = 16842801;
            if (m1179f(this.f1147a, i)) {
                i3 = C0845a.f4248x;
            } else if (m1179f(this.f1149c, i)) {
                i3 = C0845a.f4246v;
            } else if (m1179f(this.f1150d, i)) {
                mode = PorterDuff.Mode.MULTIPLY;
            } else if (i == C0849e.f4312u) {
                i3 = 16842800;
                i2 = Math.round(40.8f);
                z = true;
                if (!z) {
                    return false;
                }
                if (C0257r.m1400a(drawable)) {
                    drawable = drawable.mutate();
                }
                drawable.setColorFilter(C0229g.m1172e(C0211b0.m1099c(context, i3), mode));
                if (i2 != -1) {
                    drawable.setAlpha(i2);
                }
                return true;
            } else if (i != C0849e.f4303l) {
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

        @Override // androidx.appcompat.widget.C0275x.AbstractC0280e
        /* renamed from: b */
        public PorterDuff.Mode mo1696b(int i) {
            if (i == C0849e.f4277F) {
                return PorterDuff.Mode.MULTIPLY;
            }
            return null;
        }

        @Override // androidx.appcompat.widget.C0275x.AbstractC0280e
        /* renamed from: c */
        public Drawable mo1697c(C0275x c0275x, Context context, int i) {
            if (i == C0849e.f4301j) {
                return new LayerDrawable(new Drawable[]{c0275x.mo1889j(context, C0849e.f4300i), c0275x.mo1889j(context, C0849e.f4302k)});
            }
            return null;
        }

        @Override // androidx.appcompat.widget.C0275x.AbstractC0280e
        /* renamed from: d */
        public ColorStateList mo1698d(Context context, int i) {
            if (i == C0849e.f4304m) {
                return C0855a.m4859c(context, C0847c.f4256e);
            }
            if (i == C0849e.f4278G) {
                return C0855a.m4859c(context, C0847c.f4259h);
            }
            if (i == C0849e.f4277F) {
                return m1184k(context);
            }
            if (i == C0849e.f4297f) {
                return m1183j(context);
            }
            if (i == C0849e.f4293b) {
                return m1180g(context);
            }
            if (i == C0849e.f4296e) {
                return m1182i(context);
            }
            if (i == C0849e.f4275D || i == C0849e.f4276E) {
                return C0855a.m4859c(context, C0847c.f4258g);
            }
            if (m1179f(this.f1148b, i)) {
                return C0211b0.m1101e(context, C0845a.f4248x);
            }
            if (m1179f(this.f1151e, i)) {
                return C0855a.m4859c(context, C0847c.f4255d);
            }
            if (m1179f(this.f1152f, i)) {
                return C0855a.m4859c(context, C0847c.f4254c);
            }
            if (i != C0849e.f4272A) {
                return null;
            }
            return C0855a.m4859c(context, C0847c.f4257f);
        }

        @Override // androidx.appcompat.widget.C0275x.AbstractC0280e
        /* renamed from: e */
        public boolean mo1699e(Context context, int i, Drawable drawable) {
            Drawable findDrawableByLayerId;
            int m1099c;
            if (i == C0849e.f4274C) {
                LayerDrawable layerDrawable = (LayerDrawable) drawable;
                Drawable findDrawableByLayerId2 = layerDrawable.findDrawableByLayerId(16908288);
                int i2 = C0845a.f4248x;
                m1185l(findDrawableByLayerId2, C0211b0.m1099c(context, i2), C0229g.f1144a);
                m1185l(layerDrawable.findDrawableByLayerId(16908303), C0211b0.m1099c(context, i2), C0229g.f1144a);
                findDrawableByLayerId = layerDrawable.findDrawableByLayerId(16908301);
                m1099c = C0211b0.m1099c(context, C0845a.f4246v);
            } else if (i != C0849e.f4316y && i != C0849e.f4315x && i != C0849e.f4317z) {
                return false;
            } else {
                LayerDrawable layerDrawable2 = (LayerDrawable) drawable;
                m1185l(layerDrawable2.findDrawableByLayerId(16908288), C0211b0.m1098b(context, C0845a.f4248x), C0229g.f1144a);
                Drawable findDrawableByLayerId3 = layerDrawable2.findDrawableByLayerId(16908303);
                int i3 = C0845a.f4246v;
                m1185l(findDrawableByLayerId3, C0211b0.m1099c(context, i3), C0229g.f1144a);
                findDrawableByLayerId = layerDrawable2.findDrawableByLayerId(16908301);
                m1099c = C0211b0.m1099c(context, i3);
            }
            m1185l(findDrawableByLayerId, m1099c, C0229g.f1144a);
            return true;
        }
    }

    /* renamed from: b */
    public static synchronized C0229g m1171b() {
        C0229g c0229g;
        synchronized (C0229g.class) {
            if (f1145b == null) {
                m1173h();
            }
            c0229g = f1145b;
        }
        return c0229g;
    }

    /* renamed from: e */
    public static synchronized PorterDuffColorFilter m1172e(int i, PorterDuff.Mode mode) {
        PorterDuffColorFilter m1476l;
        synchronized (C0229g.class) {
            m1476l = C0275x.m1476l(i, mode);
        }
        return m1476l;
    }

    /* renamed from: h */
    public static synchronized void m1173h() {
        synchronized (C0229g.class) {
            if (f1145b == null) {
                C0229g c0229g = new C0229g();
                f1145b = c0229g;
                c0229g.f1146c = C0275x.m1474h();
                f1145b.f1146c.mo1895u(new C0230a());
            }
        }
    }

    /* renamed from: i */
    public static void m1174i(Drawable drawable, C0226e0 c0226e0, int[] iArr) {
        C0275x.m1482w(drawable, c0226e0, iArr);
    }

    /* renamed from: c */
    public synchronized Drawable mo1691c(Context context, int i) {
        return this.f1146c.mo1889j(context, i);
    }

    /* renamed from: d */
    public synchronized Drawable mo1692d(Context context, int i, boolean z) {
        return this.f1146c.mo1890k(context, i, z);
    }

    /* renamed from: f */
    public synchronized ColorStateList mo1693f(Context context, int i) {
        return this.f1146c.mo1891m(context, i);
    }

    /* renamed from: g */
    public synchronized void mo1694g(Context context) {
        this.f1146c.mo1893s(context);
    }
}
