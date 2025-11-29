package androidx.constraintlayout.motion.widget;

import android.os.Build;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import androidx.constraintlayout.widget.C0391a;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.text.DecimalFormat;
import p006b.p021e.p022a.p023a.AbstractC0925b;

/* renamed from: androidx.constraintlayout.motion.widget.s */
/* loaded from: classes.dex */
public abstract class AbstractC0363s {

    /* renamed from: a */
    private static float f1777a = 6.2831855f;

    /* renamed from: b */
    protected AbstractC0925b f1778b;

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
    static class C0364a extends AbstractC0363s {
        C0364a() {
        }

        @Override // androidx.constraintlayout.motion.widget.AbstractC0363s
        /* renamed from: f */
        public boolean mo2294f(View view, float f, long j, C0310e c0310e) {
            view.setAlpha(mo2292b(f, j, view, c0310e));
            return this.f1785i;
        }
    }

    /* renamed from: androidx.constraintlayout.motion.widget.s$b */
    /* loaded from: classes.dex */
    static class C0365b extends AbstractC0363s {

        /* renamed from: l */
        String f1788l;

        /* renamed from: m */
        SparseArray<C0391a> f1789m;

        /* renamed from: n */
        SparseArray<float[]> f1790n = new SparseArray<>();

        /* renamed from: o */
        float[] f1791o;

        /* renamed from: p */
        float[] f1792p;

        public C0365b(String str, SparseArray<C0391a> sparseArray) {
            this.f1788l = str.split(",")[1];
            this.f1789m = sparseArray;
        }

        @Override // androidx.constraintlayout.motion.widget.AbstractC0363s
        /* renamed from: e */
        public void mo2293e(int i, float f, float f2, int i2, float f3) {
            throw new RuntimeException("don't call for custom attribute call setPoint(pos, ConstraintAttribute,...)");
        }

        @Override // androidx.constraintlayout.motion.widget.AbstractC0363s
        /* renamed from: f */
        public boolean mo2294f(View view, float f, long j, C0310e c0310e) {
            this.f1778b.mo5414e(f, this.f1791o);
            float[] fArr = this.f1791o;
            float f2 = fArr[fArr.length - 2];
            float f3 = fArr[fArr.length - 1];
            long j2 = j - this.f1786j;
            if (Float.isNaN(this.f1787k)) {
                float mo2169a = c0310e.mo2169a(view, this.f1788l, 0);
                this.f1787k = mo2169a;
                if (Float.isNaN(mo2169a)) {
                    this.f1787k = 0.0f;
                }
            }
            float f4 = (float) ((this.f1787k + ((j2 * 1.0E-9d) * f2)) % 1.0d);
            this.f1787k = f4;
            this.f1786j = j;
            float mo2291a = mo2291a(f4);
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
                fArr2[i] = (fArr3[i] * mo2291a) + f3;
                i++;
            }
            this.f1789m.valueAt(0).mo2444i(view, this.f1792p);
            if (f2 != 0.0f) {
                this.f1785i = true;
            }
            return this.f1785i;
        }

        @Override // androidx.constraintlayout.motion.widget.AbstractC0363s
        /* renamed from: i */
        public void mo2297i(int i) {
            int size = this.f1789m.size();
            int mo2443f = this.f1789m.valueAt(0).mo2443f();
            double[] dArr = new double[size];
            int i2 = mo2443f + 2;
            this.f1791o = new float[i2];
            this.f1792p = new float[mo2443f];
            double[][] dArr2 = (double[][]) Array.newInstance(double.class, size, i2);
            for (int i3 = 0; i3 < size; i3++) {
                int keyAt = this.f1789m.keyAt(i3);
                float[] valueAt = this.f1790n.valueAt(i3);
                dArr[i3] = keyAt * 0.01d;
                this.f1789m.valueAt(i3).mo2442e(this.f1791o);
                int i4 = 0;
                while (true) {
                    float[] fArr = this.f1791o;
                    if (i4 < fArr.length) {
                        dArr2[i3][i4] = fArr[i4];
                        i4++;
                    }
                }
                dArr2[i3][mo2443f] = valueAt[0];
                dArr2[i3][mo2443f + 1] = valueAt[1];
            }
            this.f1778b = AbstractC0925b.m5178a(i, dArr, dArr2);
        }

        /* renamed from: j */
        public void mo2299j(int i, C0391a c0391a, float f, int i2, float f2) {
            this.f1789m.append(i, c0391a);
            this.f1790n.append(i, new float[]{f, f2});
            this.f1779c = Math.max(this.f1779c, i2);
        }
    }

    /* renamed from: androidx.constraintlayout.motion.widget.s$c */
    /* loaded from: classes.dex */
    static class C0366c extends AbstractC0363s {
        C0366c() {
        }

        @Override // androidx.constraintlayout.motion.widget.AbstractC0363s
        /* renamed from: f */
        public boolean mo2294f(View view, float f, long j, C0310e c0310e) {
            if (Build.VERSION.SDK_INT >= 21) {
                view.setElevation(mo2292b(f, j, view, c0310e));
            }
            return this.f1785i;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.constraintlayout.motion.widget.s$d */
    /* loaded from: classes.dex */
    public static class C0367d extends AbstractC0363s {
        C0367d() {
        }

        @Override // androidx.constraintlayout.motion.widget.AbstractC0363s
        /* renamed from: f */
        public boolean mo2294f(View view, float f, long j, C0310e c0310e) {
            return this.f1785i;
        }

        /* renamed from: j */
        public boolean mo2300j(View view, C0310e c0310e, float f, long j, double d, double d2) {
            view.setRotation(mo2292b(f, j, view, c0310e) + ((float) Math.toDegrees(Math.atan2(d2, d))));
            return this.f1785i;
        }
    }

    /* renamed from: androidx.constraintlayout.motion.widget.s$e */
    /* loaded from: classes.dex */
    static class C0368e extends AbstractC0363s {

        /* renamed from: l */
        boolean f1793l = false;

        C0368e() {
        }

        @Override // androidx.constraintlayout.motion.widget.AbstractC0363s
        /* renamed from: f */
        public boolean mo2294f(View view, float f, long j, C0310e c0310e) {
            if (view instanceof MotionLayout) {
                ((MotionLayout) view).setProgress(mo2292b(f, j, view, c0310e));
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
                        method2.invoke(view, Float.valueOf(mo2292b(f, j, view, c0310e)));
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
    static class C0369f extends AbstractC0363s {
        C0369f() {
        }

        @Override // androidx.constraintlayout.motion.widget.AbstractC0363s
        /* renamed from: f */
        public boolean mo2294f(View view, float f, long j, C0310e c0310e) {
            view.setRotation(mo2292b(f, j, view, c0310e));
            return this.f1785i;
        }
    }

    /* renamed from: androidx.constraintlayout.motion.widget.s$g */
    /* loaded from: classes.dex */
    static class C0370g extends AbstractC0363s {
        C0370g() {
        }

        @Override // androidx.constraintlayout.motion.widget.AbstractC0363s
        /* renamed from: f */
        public boolean mo2294f(View view, float f, long j, C0310e c0310e) {
            view.setRotationX(mo2292b(f, j, view, c0310e));
            return this.f1785i;
        }
    }

    /* renamed from: androidx.constraintlayout.motion.widget.s$h */
    /* loaded from: classes.dex */
    static class C0371h extends AbstractC0363s {
        C0371h() {
        }

        @Override // androidx.constraintlayout.motion.widget.AbstractC0363s
        /* renamed from: f */
        public boolean mo2294f(View view, float f, long j, C0310e c0310e) {
            view.setRotationY(mo2292b(f, j, view, c0310e));
            return this.f1785i;
        }
    }

    /* renamed from: androidx.constraintlayout.motion.widget.s$i */
    /* loaded from: classes.dex */
    static class C0372i extends AbstractC0363s {
        C0372i() {
        }

        @Override // androidx.constraintlayout.motion.widget.AbstractC0363s
        /* renamed from: f */
        public boolean mo2294f(View view, float f, long j, C0310e c0310e) {
            view.setScaleX(mo2292b(f, j, view, c0310e));
            return this.f1785i;
        }
    }

    /* renamed from: androidx.constraintlayout.motion.widget.s$j */
    /* loaded from: classes.dex */
    static class C0373j extends AbstractC0363s {
        C0373j() {
        }

        @Override // androidx.constraintlayout.motion.widget.AbstractC0363s
        /* renamed from: f */
        public boolean mo2294f(View view, float f, long j, C0310e c0310e) {
            view.setScaleY(mo2292b(f, j, view, c0310e));
            return this.f1785i;
        }
    }

    /* renamed from: androidx.constraintlayout.motion.widget.s$k */
    /* loaded from: classes.dex */
    private static class C0374k {
        /* renamed from: a */
        static void m2090a(int[] iArr, float[][] fArr, int i, int i2) {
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
                    int m2091b = m2091b(iArr, fArr, i5, i6);
                    int i7 = i3 + 1;
                    iArr2[i3] = m2091b - 1;
                    int i8 = i7 + 1;
                    iArr2[i7] = i5;
                    int i9 = i8 + 1;
                    iArr2[i8] = i6;
                    i3 = i9 + 1;
                    iArr2[i9] = m2091b + 1;
                }
            }
        }

        /* renamed from: b */
        private static int m2091b(int[] iArr, float[][] fArr, int i, int i2) {
            int i3 = iArr[i2];
            int i4 = i;
            while (i < i2) {
                if (iArr[i] <= i3) {
                    m2092c(iArr, fArr, i4, i);
                    i4++;
                }
                i++;
            }
            m2092c(iArr, fArr, i4, i2);
            return i4;
        }

        /* renamed from: c */
        private static void m2092c(int[] iArr, float[][] fArr, int i, int i2) {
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
    static class C0375l extends AbstractC0363s {
        C0375l() {
        }

        @Override // androidx.constraintlayout.motion.widget.AbstractC0363s
        /* renamed from: f */
        public boolean mo2294f(View view, float f, long j, C0310e c0310e) {
            view.setTranslationX(mo2292b(f, j, view, c0310e));
            return this.f1785i;
        }
    }

    /* renamed from: androidx.constraintlayout.motion.widget.s$m */
    /* loaded from: classes.dex */
    static class C0376m extends AbstractC0363s {
        C0376m() {
        }

        @Override // androidx.constraintlayout.motion.widget.AbstractC0363s
        /* renamed from: f */
        public boolean mo2294f(View view, float f, long j, C0310e c0310e) {
            view.setTranslationY(mo2292b(f, j, view, c0310e));
            return this.f1785i;
        }
    }

    /* renamed from: androidx.constraintlayout.motion.widget.s$n */
    /* loaded from: classes.dex */
    static class C0377n extends AbstractC0363s {
        C0377n() {
        }

        @Override // androidx.constraintlayout.motion.widget.AbstractC0363s
        /* renamed from: f */
        public boolean mo2294f(View view, float f, long j, C0310e c0310e) {
            if (Build.VERSION.SDK_INT >= 21) {
                view.setTranslationZ(mo2292b(f, j, view, c0310e));
            }
            return this.f1785i;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public static AbstractC0363s m2067c(String str, SparseArray<C0391a> sparseArray) {
        return new C0365b(str, sparseArray);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public static AbstractC0363s m2068d(String str, long j) {
        AbstractC0363s c0370g;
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
                c0370g = new C0370g();
                break;
            case 1:
                c0370g = new C0371h();
                break;
            case 2:
                c0370g = new C0375l();
                break;
            case 3:
                c0370g = new C0376m();
                break;
            case 4:
                c0370g = new C0377n();
                break;
            case 5:
                c0370g = new C0368e();
                break;
            case 6:
                c0370g = new C0372i();
                break;
            case 7:
                c0370g = new C0373j();
                break;
            case '\b':
                c0370g = new C0369f();
                break;
            case '\t':
                c0370g = new C0366c();
                break;
            case '\n':
                c0370g = new C0367d();
                break;
            case 11:
                c0370g = new C0364a();
                break;
            default:
                return null;
        }
        c0370g.mo2295g(j);
        return c0370g;
    }

    /* renamed from: a */
    protected float mo2291a(float f) {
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
    public float mo2292b(float f, long j, View view, C0310e c0310e) {
        this.f1778b.mo5414e(f, this.f1784h);
        float[] fArr = this.f1784h;
        float f2 = fArr[1];
        int i = (f2 > 0.0f ? 1 : (f2 == 0.0f ? 0 : -1));
        if (i == 0) {
            this.f1785i = false;
            return fArr[2];
        }
        if (Float.isNaN(this.f1787k)) {
            float mo2169a = c0310e.mo2169a(view, this.f1783g, 0);
            this.f1787k = mo2169a;
            if (Float.isNaN(mo2169a)) {
                this.f1787k = 0.0f;
            }
        }
        float f3 = (float) ((this.f1787k + (((j - this.f1786j) * 1.0E-9d) * f2)) % 1.0d);
        this.f1787k = f3;
        c0310e.mo2170b(view, this.f1783g, 0, f3);
        this.f1786j = j;
        float f4 = this.f1784h[0];
        float mo2291a = (mo2291a(this.f1787k) * f4) + this.f1784h[2];
        this.f1785i = (f4 == 0.0f && i == 0) ? false : true;
        return mo2291a;
    }

    /* renamed from: e */
    public void mo2293e(int i, float f, float f2, int i2, float f3) {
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
    public abstract boolean mo2294f(View view, float f, long j, C0310e c0310e);

    /* renamed from: g */
    protected void mo2295g(long j) {
        this.f1786j = j;
    }

    /* renamed from: h */
    public void mo2296h(String str) {
        this.f1783g = str;
    }

    /* renamed from: i */
    public void mo2297i(int i) {
        int i2 = this.f1782f;
        if (i2 == 0) {
            Log.e("SplineSet", "Error no points added to " + this.f1783g);
            return;
        }
        C0374k.m2090a(this.f1780d, this.f1781e, 0, i2 - 1);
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
        this.f1778b = AbstractC0925b.m5178a(i, dArr, dArr2);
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
