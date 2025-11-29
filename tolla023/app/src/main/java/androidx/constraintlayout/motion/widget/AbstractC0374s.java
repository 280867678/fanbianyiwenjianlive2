package androidx.constraintlayout.motion.widget;

import android.os.Build;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import androidx.constraintlayout.widget.C0402a;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.text.DecimalFormat;
import p006b.p021e.p022a.p023a.AbstractC0951b;

/* renamed from: androidx.constraintlayout.motion.widget.s */
/* loaded from: classes.dex */
public abstract class AbstractC0374s {

    /* renamed from: a */
    private static float f1777a = 6.2831855f;

    /* renamed from: b */
    protected AbstractC0951b f1778b;

    /* renamed from: f */
    private int f1782f;

    /* renamed from: g */
    private String f1783g;

    /* renamed from: j */
    long f1786j;

    /* renamed from: c */
    protected int f1779c = 0;

    /* renamed from: d */
    protected int[] f1780d = new int[10];

    /* renamed from: e */
    protected float[][] f1781e = (float[][]) Array.newInstance(float.class, 10, 3);

    /* renamed from: h */
    private float[] f1784h = new float[3];

    /* renamed from: i */
    protected boolean f1785i = false;

    /* renamed from: k */
    float f1787k = Float.NaN;

    /* renamed from: androidx.constraintlayout.motion.widget.s$a */
    /* loaded from: classes.dex */
    static class C0375a extends AbstractC0374s {
        C0375a() {
        }

        @Override // androidx.constraintlayout.motion.widget.AbstractC0374s
        /* renamed from: f */
        public boolean mo26015f(View view, float f, long j, C0321e c0321e) {
            view.setAlpha(m26027b(f, j, view, c0321e));
            return this.f1785i;
        }
    }

    /* renamed from: androidx.constraintlayout.motion.widget.s$b */
    /* loaded from: classes.dex */
    static class C0376b extends AbstractC0374s {

        /* renamed from: l */
        String f1788l;

        /* renamed from: m */
        SparseArray<C0402a> f1789m;

        /* renamed from: n */
        SparseArray<float[]> f1790n = new SparseArray<>();

        /* renamed from: o */
        float[] f1791o;

        /* renamed from: p */
        float[] f1792p;

        public C0376b(String str, SparseArray<C0402a> sparseArray) {
            this.f1788l = str.split(",")[1];
            this.f1789m = sparseArray;
        }

        @Override // androidx.constraintlayout.motion.widget.AbstractC0374s
        /* renamed from: e */
        public void mo26022e(int i, float f, float f2, int i2, float f3) {
            throw new RuntimeException("don't call for custom attribute call setPoint(pos, ConstraintAttribute,...)");
        }

        @Override // androidx.constraintlayout.motion.widget.AbstractC0374s
        /* renamed from: f */
        public boolean mo26015f(View view, float f, long j, C0321e c0321e) {
            this.f1778b.mo23538e(f, this.f1791o);
            float[] fArr = this.f1791o;
            float f2 = fArr[fArr.length - 2];
            float f3 = fArr[fArr.length - 1];
            long j2 = j - this.f1786j;
            if (Float.isNaN(this.f1787k)) {
                float m26280a = c0321e.m26280a(view, this.f1788l, 0);
                this.f1787k = m26280a;
                if (Float.isNaN(m26280a)) {
                    this.f1787k = 0.0f;
                }
            }
            float f4 = (float) ((this.f1787k + ((j2 * 1.0E-9d) * f2)) % 1.0d);
            this.f1787k = f4;
            this.f1786j = j;
            float m26028a = m26028a(f4);
            this.f1785i = false;
            int i = 0;
            while (true) {
                float[] fArr2 = this.f1792p;
                if (i >= fArr2.length) {
                    break;
                }
                boolean z = this.f1785i;
                float[] fArr3 = this.f1791o;
                this.f1785i = z | (((double) fArr3[i]) != 0.0d);
                fArr2[i] = (fArr3[i] * m26028a) + f3;
                i++;
            }
            this.f1789m.valueAt(0).m25925i(view, this.f1792p);
            if (f2 != 0.0f) {
                this.f1785i = true;
            }
            return this.f1785i;
        }

        @Override // androidx.constraintlayout.motion.widget.AbstractC0374s
        /* renamed from: i */
        public void mo26021i(int i) {
            int size = this.f1789m.size();
            int m25928f = this.f1789m.valueAt(0).m25928f();
            double[] dArr = new double[size];
            int i2 = m25928f + 2;
            this.f1791o = new float[i2];
            this.f1792p = new float[m25928f];
            double[][] dArr2 = (double[][]) Array.newInstance(double.class, size, i2);
            for (int i3 = 0; i3 < size; i3++) {
                int keyAt = this.f1789m.keyAt(i3);
                float[] valueAt = this.f1790n.valueAt(i3);
                dArr[i3] = keyAt * 0.01d;
                this.f1789m.valueAt(i3).m25929e(this.f1791o);
                int i4 = 0;
                while (true) {
                    float[] fArr = this.f1791o;
                    if (i4 < fArr.length) {
                        dArr2[i3][i4] = fArr[i4];
                        i4++;
                    }
                }
                dArr2[i3][m25928f] = valueAt[0];
                dArr2[i3][m25928f + 1] = valueAt[1];
            }
            this.f1778b = AbstractC0951b.m23547a(i, dArr, dArr2);
        }

        /* renamed from: j */
        public void m26020j(int i, C0402a c0402a, float f, int i2, float f2) {
            this.f1789m.append(i, c0402a);
            this.f1790n.append(i, new float[]{f, f2});
            this.f1779c = Math.max(this.f1779c, i2);
        }
    }

    /* renamed from: androidx.constraintlayout.motion.widget.s$c */
    /* loaded from: classes.dex */
    static class C0377c extends AbstractC0374s {
        C0377c() {
        }

        @Override // androidx.constraintlayout.motion.widget.AbstractC0374s
        /* renamed from: f */
        public boolean mo26015f(View view, float f, long j, C0321e c0321e) {
            if (Build.VERSION.SDK_INT >= 21) {
                view.setElevation(m26027b(f, j, view, c0321e));
            }
            return this.f1785i;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.constraintlayout.motion.widget.s$d */
    /* loaded from: classes.dex */
    public static class C0378d extends AbstractC0374s {
        C0378d() {
        }

        @Override // androidx.constraintlayout.motion.widget.AbstractC0374s
        /* renamed from: f */
        public boolean mo26015f(View view, float f, long j, C0321e c0321e) {
            return this.f1785i;
        }

        /* renamed from: j */
        public boolean m26019j(View view, C0321e c0321e, float f, long j, double d, double d2) {
            view.setRotation(m26027b(f, j, view, c0321e) + ((float) Math.toDegrees(Math.atan2(d2, d))));
            return this.f1785i;
        }
    }

    /* renamed from: androidx.constraintlayout.motion.widget.s$e */
    /* loaded from: classes.dex */
    static class C0379e extends AbstractC0374s {

        /* renamed from: l */
        boolean f1793l = false;

        C0379e() {
        }

        @Override // androidx.constraintlayout.motion.widget.AbstractC0374s
        /* renamed from: f */
        public boolean mo26015f(View view, float f, long j, C0321e c0321e) {
            if (view instanceof MotionLayout) {
                ((MotionLayout) view).setProgress(m26027b(f, j, view, c0321e));
            } else if (this.f1793l) {
                return false;
            } else {
                Method method = null;
                try {
                    method = view.getClass().getMethod("setProgress", Float.TYPE);
                } catch (NoSuchMethodException unused) {
                    this.f1793l = true;
                }
                Method method2 = method;
                if (method2 != null) {
                    try {
                        method2.invoke(view, Float.valueOf(m26027b(f, j, view, c0321e)));
                    } catch (IllegalAccessException | InvocationTargetException e) {
                        Log.e("SplineSet", "unable to setProgress", e);
                    }
                }
            }
            return this.f1785i;
        }
    }

    /* renamed from: androidx.constraintlayout.motion.widget.s$f */
    /* loaded from: classes.dex */
    static class C0380f extends AbstractC0374s {
        C0380f() {
        }

        @Override // androidx.constraintlayout.motion.widget.AbstractC0374s
        /* renamed from: f */
        public boolean mo26015f(View view, float f, long j, C0321e c0321e) {
            view.setRotation(m26027b(f, j, view, c0321e));
            return this.f1785i;
        }
    }

    /* renamed from: androidx.constraintlayout.motion.widget.s$g */
    /* loaded from: classes.dex */
    static class C0381g extends AbstractC0374s {
        C0381g() {
        }

        @Override // androidx.constraintlayout.motion.widget.AbstractC0374s
        /* renamed from: f */
        public boolean mo26015f(View view, float f, long j, C0321e c0321e) {
            view.setRotationX(m26027b(f, j, view, c0321e));
            return this.f1785i;
        }
    }

    /* renamed from: androidx.constraintlayout.motion.widget.s$h */
    /* loaded from: classes.dex */
    static class C0382h extends AbstractC0374s {
        C0382h() {
        }

        @Override // androidx.constraintlayout.motion.widget.AbstractC0374s
        /* renamed from: f */
        public boolean mo26015f(View view, float f, long j, C0321e c0321e) {
            view.setRotationY(m26027b(f, j, view, c0321e));
            return this.f1785i;
        }
    }

    /* renamed from: androidx.constraintlayout.motion.widget.s$i */
    /* loaded from: classes.dex */
    static class C0383i extends AbstractC0374s {
        C0383i() {
        }

        @Override // androidx.constraintlayout.motion.widget.AbstractC0374s
        /* renamed from: f */
        public boolean mo26015f(View view, float f, long j, C0321e c0321e) {
            view.setScaleX(m26027b(f, j, view, c0321e));
            return this.f1785i;
        }
    }

    /* renamed from: androidx.constraintlayout.motion.widget.s$j */
    /* loaded from: classes.dex */
    static class C0384j extends AbstractC0374s {
        C0384j() {
        }

        @Override // androidx.constraintlayout.motion.widget.AbstractC0374s
        /* renamed from: f */
        public boolean mo26015f(View view, float f, long j, C0321e c0321e) {
            view.setScaleY(m26027b(f, j, view, c0321e));
            return this.f1785i;
        }
    }

    /* renamed from: androidx.constraintlayout.motion.widget.s$k */
    /* loaded from: classes.dex */
    private static class C0385k {
        /* renamed from: a */
        static void m26018a(int[] iArr, float[][] fArr, int i, int i2) {
            int[] iArr2 = new int[iArr.length + 10];
            iArr2[0] = i2;
            iArr2[1] = i;
            int i3 = 2;
            while (i3 > 0) {
                int i4 = i3 - 1;
                int i5 = iArr2[i4];
                i3 = i4 - 1;
                int i6 = iArr2[i3];
                if (i5 < i6) {
                    int m26017b = m26017b(iArr, fArr, i5, i6);
                    int i7 = i3 + 1;
                    iArr2[i3] = m26017b - 1;
                    int i8 = i7 + 1;
                    iArr2[i7] = i5;
                    int i9 = i8 + 1;
                    iArr2[i8] = i6;
                    i3 = i9 + 1;
                    iArr2[i9] = m26017b + 1;
                }
            }
        }

        /* renamed from: b */
        private static int m26017b(int[] iArr, float[][] fArr, int i, int i2) {
            int i3 = iArr[i2];
            int i4 = i;
            while (i < i2) {
                if (iArr[i] <= i3) {
                    m26016c(iArr, fArr, i4, i);
                    i4++;
                }
                i++;
            }
            m26016c(iArr, fArr, i4, i2);
            return i4;
        }

        /* renamed from: c */
        private static void m26016c(int[] iArr, float[][] fArr, int i, int i2) {
            int i3 = iArr[i];
            iArr[i] = iArr[i2];
            iArr[i2] = i3;
            float[] fArr2 = fArr[i];
            fArr[i] = fArr[i2];
            fArr[i2] = fArr2;
        }
    }

    /* renamed from: androidx.constraintlayout.motion.widget.s$l */
    /* loaded from: classes.dex */
    static class C0386l extends AbstractC0374s {
        C0386l() {
        }

        @Override // androidx.constraintlayout.motion.widget.AbstractC0374s
        /* renamed from: f */
        public boolean mo26015f(View view, float f, long j, C0321e c0321e) {
            view.setTranslationX(m26027b(f, j, view, c0321e));
            return this.f1785i;
        }
    }

    /* renamed from: androidx.constraintlayout.motion.widget.s$m */
    /* loaded from: classes.dex */
    static class C0387m extends AbstractC0374s {
        C0387m() {
        }

        @Override // androidx.constraintlayout.motion.widget.AbstractC0374s
        /* renamed from: f */
        public boolean mo26015f(View view, float f, long j, C0321e c0321e) {
            view.setTranslationY(m26027b(f, j, view, c0321e));
            return this.f1785i;
        }
    }

    /* renamed from: androidx.constraintlayout.motion.widget.s$n */
    /* loaded from: classes.dex */
    static class C0388n extends AbstractC0374s {
        C0388n() {
        }

        @Override // androidx.constraintlayout.motion.widget.AbstractC0374s
        /* renamed from: f */
        public boolean mo26015f(View view, float f, long j, C0321e c0321e) {
            if (Build.VERSION.SDK_INT >= 21) {
                view.setTranslationZ(m26027b(f, j, view, c0321e));
            }
            return this.f1785i;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public static AbstractC0374s m26026c(String str, SparseArray<C0402a> sparseArray) {
        return new C0376b(str, sparseArray);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public static AbstractC0374s m26025d(String str, long j) {
        AbstractC0374s c0381g;
        str.hashCode();
        char c = 65535;
        switch (str.hashCode()) {
            case -1249320806:
                if (str.equals("rotationX")) {
                    c = 0;
                    break;
                }
                break;
            case -1249320805:
                if (str.equals("rotationY")) {
                    c = 1;
                    break;
                }
                break;
            case -1225497657:
                if (str.equals("translationX")) {
                    c = 2;
                    break;
                }
                break;
            case -1225497656:
                if (str.equals("translationY")) {
                    c = 3;
                    break;
                }
                break;
            case -1225497655:
                if (str.equals("translationZ")) {
                    c = 4;
                    break;
                }
                break;
            case -1001078227:
                if (str.equals("progress")) {
                    c = 5;
                    break;
                }
                break;
            case -908189618:
                if (str.equals("scaleX")) {
                    c = 6;
                    break;
                }
                break;
            case -908189617:
                if (str.equals("scaleY")) {
                    c = 7;
                    break;
                }
                break;
            case -40300674:
                if (str.equals("rotation")) {
                    c = '\b';
                    break;
                }
                break;
            case -4379043:
                if (str.equals("elevation")) {
                    c = '\t';
                    break;
                }
                break;
            case 37232917:
                if (str.equals("transitionPathRotate")) {
                    c = '\n';
                    break;
                }
                break;
            case 92909918:
                if (str.equals("alpha")) {
                    c = 11;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                c0381g = new C0381g();
                break;
            case 1:
                c0381g = new C0382h();
                break;
            case 2:
                c0381g = new C0386l();
                break;
            case 3:
                c0381g = new C0387m();
                break;
            case 4:
                c0381g = new C0388n();
                break;
            case 5:
                c0381g = new C0379e();
                break;
            case 6:
                c0381g = new C0383i();
                break;
            case 7:
                c0381g = new C0384j();
                break;
            case '\b':
                c0381g = new C0380f();
                break;
            case '\t':
                c0381g = new C0377c();
                break;
            case '\n':
                c0381g = new C0378d();
                break;
            case 11:
                c0381g = new C0375a();
                break;
            default:
                return null;
        }
        c0381g.m26024g(j);
        return c0381g;
    }

    /* renamed from: a */
    protected float m26028a(float f) {
        float abs;
        switch (this.f1779c) {
            case 1:
                return Math.signum(f * f1777a);
            case 2:
                abs = Math.abs(f);
                break;
            case 3:
                return (((f * 2.0f) + 1.0f) % 2.0f) - 1.0f;
            case 4:
                abs = ((f * 2.0f) + 1.0f) % 2.0f;
                break;
            case 5:
                return (float) Math.cos(f * f1777a);
            case 6:
                float abs2 = 1.0f - Math.abs(((f * 4.0f) % 4.0f) - 2.0f);
                abs = abs2 * abs2;
                break;
            default:
                return (float) Math.sin(f * f1777a);
        }
        return 1.0f - abs;
    }

    /* renamed from: b */
    public float m26027b(float f, long j, View view, C0321e c0321e) {
        this.f1778b.mo23538e(f, this.f1784h);
        float[] fArr = this.f1784h;
        float f2 = fArr[1];
        int i = (f2 > 0.0f ? 1 : (f2 == 0.0f ? 0 : -1));
        if (i == 0) {
            this.f1785i = false;
            return fArr[2];
        }
        if (Float.isNaN(this.f1787k)) {
            float m26280a = c0321e.m26280a(view, this.f1783g, 0);
            this.f1787k = m26280a;
            if (Float.isNaN(m26280a)) {
                this.f1787k = 0.0f;
            }
        }
        float f3 = (float) ((this.f1787k + (((j - this.f1786j) * 1.0E-9d) * f2)) % 1.0d);
        this.f1787k = f3;
        c0321e.m26279b(view, this.f1783g, 0, f3);
        this.f1786j = j;
        float f4 = this.f1784h[0];
        float m26028a = (m26028a(this.f1787k) * f4) + this.f1784h[2];
        this.f1785i = (f4 == 0.0f && i == 0) ? false : true;
        return m26028a;
    }

    /* renamed from: e */
    public void mo26022e(int i, float f, float f2, int i2, float f3) {
        int[] iArr = this.f1780d;
        int i3 = this.f1782f;
        iArr[i3] = i;
        float[][] fArr = this.f1781e;
        fArr[i3][0] = f;
        fArr[i3][1] = f2;
        fArr[i3][2] = f3;
        this.f1779c = Math.max(this.f1779c, i2);
        this.f1782f++;
    }

    /* renamed from: f */
    public abstract boolean mo26015f(View view, float f, long j, C0321e c0321e);

    /* renamed from: g */
    protected void m26024g(long j) {
        this.f1786j = j;
    }

    /* renamed from: h */
    public void m26023h(String str) {
        this.f1783g = str;
    }

    /* renamed from: i */
    public void mo26021i(int i) {
        int i2 = this.f1782f;
        if (i2 == 0) {
            Log.e("SplineSet", "Error no points added to " + this.f1783g);
            return;
        }
        C0385k.m26018a(this.f1780d, this.f1781e, 0, i2 - 1);
        int i3 = 1;
        int i4 = 0;
        while (true) {
            int[] iArr = this.f1780d;
            if (i3 >= iArr.length) {
                break;
            }
            if (iArr[i3] != iArr[i3 - 1]) {
                i4++;
            }
            i3++;
        }
        if (i4 == 0) {
            i4 = 1;
        }
        double[] dArr = new double[i4];
        double[][] dArr2 = (double[][]) Array.newInstance(double.class, i4, 3);
        int i5 = 0;
        for (int i6 = 0; i6 < this.f1782f; i6++) {
            if (i6 > 0) {
                int[] iArr2 = this.f1780d;
                if (iArr2[i6] == iArr2[i6 - 1]) {
                }
            }
            dArr[i5] = this.f1780d[i6] * 0.01d;
            double[] dArr3 = dArr2[i5];
            float[][] fArr = this.f1781e;
            dArr3[0] = fArr[i6][0];
            dArr2[i5][1] = fArr[i6][1];
            dArr2[i5][2] = fArr[i6][2];
            i5++;
        }
        this.f1778b = AbstractC0951b.m23547a(i, dArr, dArr2);
    }

    public String toString() {
        String str = this.f1783g;
        DecimalFormat decimalFormat = new DecimalFormat("##.##");
        for (int i = 0; i < this.f1782f; i++) {
            str = str + "[" + this.f1780d[i] + " , " + decimalFormat.format(this.f1781e[i]) + "] ";
        }
        return str;
    }
}
