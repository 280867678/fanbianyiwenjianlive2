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
import java.util.Arrays;
import p006b.p021e.p022a.p023a.AbstractC0925b;

/* renamed from: androidx.constraintlayout.motion.widget.r */
/* loaded from: classes.dex */
public abstract class AbstractC0346r {

    /* renamed from: a */
    protected AbstractC0925b f1768a;

    /* renamed from: b */
    protected int[] f1769b = new int[10];

    /* renamed from: c */
    protected float[] f1770c = new float[10];

    /* renamed from: d */
    private int f1771d;

    /* renamed from: e */
    private String f1772e;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.constraintlayout.motion.widget.r$a */
    /* loaded from: classes.dex */
    public static class C0347a extends AbstractC0346r {
        C0347a() {
        }

        @Override // androidx.constraintlayout.motion.widget.AbstractC0346r
        /* renamed from: f */
        public void mo2285f(View view, float f) {
            view.setAlpha(mo2282a(f));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.constraintlayout.motion.widget.r$b */
    /* loaded from: classes.dex */
    public static class C0348b extends AbstractC0346r {

        /* renamed from: f */
        String f1773f;

        /* renamed from: g */
        SparseArray<C0391a> f1774g;

        /* renamed from: h */
        float[] f1775h;

        public C0348b(String str, SparseArray<C0391a> sparseArray) {
            this.f1773f = str.split(",")[1];
            this.f1774g = sparseArray;
        }

        @Override // androidx.constraintlayout.motion.widget.AbstractC0346r
        /* renamed from: e */
        public void mo2284e(int i, float f) {
            throw new RuntimeException("don't call for custom attribute call setPoint(pos, ConstraintAttribute)");
        }

        @Override // androidx.constraintlayout.motion.widget.AbstractC0346r
        /* renamed from: f */
        public void mo2285f(View view, float f) {
            this.f1768a.mo5414e(f, this.f1775h);
            this.f1774g.valueAt(0).mo2444i(view, this.f1775h);
        }

        @Override // androidx.constraintlayout.motion.widget.AbstractC0346r
        /* renamed from: h */
        public void mo2287h(int i) {
            int size = this.f1774g.size();
            int mo2443f = this.f1774g.valueAt(0).mo2443f();
            double[] dArr = new double[size];
            this.f1775h = new float[mo2443f];
            double[][] dArr2 = (double[][]) Array.newInstance(double.class, size, mo2443f);
            for (int i2 = 0; i2 < size; i2++) {
                dArr[i2] = this.f1774g.keyAt(i2) * 0.01d;
                this.f1774g.valueAt(i2).mo2442e(this.f1775h);
                int i3 = 0;
                while (true) {
                    float[] fArr = this.f1775h;
                    if (i3 < fArr.length) {
                        dArr2[i2][i3] = fArr[i3];
                        i3++;
                    }
                }
            }
            this.f1768a = AbstractC0925b.m5178a(i, dArr, dArr2);
        }

        /* renamed from: i */
        public void mo2289i(int i, C0391a c0391a) {
            this.f1774g.append(i, c0391a);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.constraintlayout.motion.widget.r$c */
    /* loaded from: classes.dex */
    public static class C0349c extends AbstractC0346r {
        C0349c() {
        }

        @Override // androidx.constraintlayout.motion.widget.AbstractC0346r
        /* renamed from: f */
        public void mo2285f(View view, float f) {
            if (Build.VERSION.SDK_INT >= 21) {
                view.setElevation(mo2282a(f));
            }
        }
    }

    /* renamed from: androidx.constraintlayout.motion.widget.r$d */
    /* loaded from: classes.dex */
    public static class C0350d extends AbstractC0346r {
        C0350d() {
        }

        @Override // androidx.constraintlayout.motion.widget.AbstractC0346r
        /* renamed from: f */
        public void mo2285f(View view, float f) {
        }

        /* renamed from: i */
        public void mo2290i(View view, float f, double d, double d2) {
            view.setRotation(mo2282a(f) + ((float) Math.toDegrees(Math.atan2(d2, d))));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.constraintlayout.motion.widget.r$e */
    /* loaded from: classes.dex */
    public static class C0351e extends AbstractC0346r {
        C0351e() {
        }

        @Override // androidx.constraintlayout.motion.widget.AbstractC0346r
        /* renamed from: f */
        public void mo2285f(View view, float f) {
            view.setPivotX(mo2282a(f));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.constraintlayout.motion.widget.r$f */
    /* loaded from: classes.dex */
    public static class C0352f extends AbstractC0346r {
        C0352f() {
        }

        @Override // androidx.constraintlayout.motion.widget.AbstractC0346r
        /* renamed from: f */
        public void mo2285f(View view, float f) {
            view.setPivotY(mo2282a(f));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.constraintlayout.motion.widget.r$g */
    /* loaded from: classes.dex */
    public static class C0353g extends AbstractC0346r {

        /* renamed from: f */
        boolean f1776f = false;

        C0353g() {
        }

        @Override // androidx.constraintlayout.motion.widget.AbstractC0346r
        /* renamed from: f */
        public void mo2285f(View view, float f) {
            if (view instanceof MotionLayout) {
                ((MotionLayout) view).setProgress(mo2282a(f));
            } else if (this.f1776f) {
            } else {
                Method method = null;
                try {
                    method = view.getClass().getMethod("setProgress", Float.TYPE);
                } catch (NoSuchMethodException unused) {
                    this.f1776f = true;
                }
                if (method == null) {
                    return;
                }
                try {
                    method.invoke(view, Float.valueOf(mo2282a(f)));
                } catch (IllegalAccessException | InvocationTargetException e) {
                    Log.e("SplineSet", "unable to setProgress", e);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.constraintlayout.motion.widget.r$h */
    /* loaded from: classes.dex */
    public static class C0354h extends AbstractC0346r {
        C0354h() {
        }

        @Override // androidx.constraintlayout.motion.widget.AbstractC0346r
        /* renamed from: f */
        public void mo2285f(View view, float f) {
            view.setRotation(mo2282a(f));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.constraintlayout.motion.widget.r$i */
    /* loaded from: classes.dex */
    public static class C0355i extends AbstractC0346r {
        C0355i() {
        }

        @Override // androidx.constraintlayout.motion.widget.AbstractC0346r
        /* renamed from: f */
        public void mo2285f(View view, float f) {
            view.setRotationX(mo2282a(f));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.constraintlayout.motion.widget.r$j */
    /* loaded from: classes.dex */
    public static class C0356j extends AbstractC0346r {
        C0356j() {
        }

        @Override // androidx.constraintlayout.motion.widget.AbstractC0346r
        /* renamed from: f */
        public void mo2285f(View view, float f) {
            view.setRotationY(mo2282a(f));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.constraintlayout.motion.widget.r$k */
    /* loaded from: classes.dex */
    public static class C0357k extends AbstractC0346r {
        C0357k() {
        }

        @Override // androidx.constraintlayout.motion.widget.AbstractC0346r
        /* renamed from: f */
        public void mo2285f(View view, float f) {
            view.setScaleX(mo2282a(f));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.constraintlayout.motion.widget.r$l */
    /* loaded from: classes.dex */
    public static class C0358l extends AbstractC0346r {
        C0358l() {
        }

        @Override // androidx.constraintlayout.motion.widget.AbstractC0346r
        /* renamed from: f */
        public void mo2285f(View view, float f) {
            view.setScaleY(mo2282a(f));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.constraintlayout.motion.widget.r$m */
    /* loaded from: classes.dex */
    public static class C0359m {
        /* renamed from: a */
        static void m2061a(int[] iArr, float[] fArr, int i, int i2) {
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
                    int m2062b = m2062b(iArr, fArr, i5, i6);
                    int i7 = i3 + 1;
                    iArr2[i3] = m2062b - 1;
                    int i8 = i7 + 1;
                    iArr2[i7] = i5;
                    int i9 = i8 + 1;
                    iArr2[i8] = i6;
                    i3 = i9 + 1;
                    iArr2[i9] = m2062b + 1;
                }
            }
        }

        /* renamed from: b */
        private static int m2062b(int[] iArr, float[] fArr, int i, int i2) {
            int i3 = iArr[i2];
            int i4 = i;
            while (i < i2) {
                if (iArr[i] <= i3) {
                    m2063c(iArr, fArr, i4, i);
                    i4++;
                }
                i++;
            }
            m2063c(iArr, fArr, i4, i2);
            return i4;
        }

        /* renamed from: c */
        private static void m2063c(int[] iArr, float[] fArr, int i, int i2) {
            int i3 = iArr[i];
            iArr[i] = iArr[i2];
            iArr[i2] = i3;
            float f = fArr[i];
            fArr[i] = fArr[i2];
            fArr[i2] = f;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.constraintlayout.motion.widget.r$n */
    /* loaded from: classes.dex */
    public static class C0360n extends AbstractC0346r {
        C0360n() {
        }

        @Override // androidx.constraintlayout.motion.widget.AbstractC0346r
        /* renamed from: f */
        public void mo2285f(View view, float f) {
            view.setTranslationX(mo2282a(f));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.constraintlayout.motion.widget.r$o */
    /* loaded from: classes.dex */
    public static class C0361o extends AbstractC0346r {
        C0361o() {
        }

        @Override // androidx.constraintlayout.motion.widget.AbstractC0346r
        /* renamed from: f */
        public void mo2285f(View view, float f) {
            view.setTranslationY(mo2282a(f));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.constraintlayout.motion.widget.r$p */
    /* loaded from: classes.dex */
    public static class C0362p extends AbstractC0346r {
        C0362p() {
        }

        @Override // androidx.constraintlayout.motion.widget.AbstractC0346r
        /* renamed from: f */
        public void mo2285f(View view, float f) {
            if (Build.VERSION.SDK_INT >= 21) {
                view.setTranslationZ(mo2282a(f));
            }
        }
    }

    /* renamed from: c */
    public static AbstractC0346r m2037c(String str, SparseArray<C0391a> sparseArray) {
        return new C0348b(str, sparseArray);
    }

    /* renamed from: d */
    public static AbstractC0346r m2038d(String str) {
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
            case -797520672:
                if (str.equals("waveVariesBy")) {
                    c = '\b';
                    break;
                }
                break;
            case -760884510:
                if (str.equals("transformPivotX")) {
                    c = '\t';
                    break;
                }
                break;
            case -760884509:
                if (str.equals("transformPivotY")) {
                    c = '\n';
                    break;
                }
                break;
            case -40300674:
                if (str.equals("rotation")) {
                    c = 11;
                    break;
                }
                break;
            case -4379043:
                if (str.equals("elevation")) {
                    c = '\f';
                    break;
                }
                break;
            case 37232917:
                if (str.equals("transitionPathRotate")) {
                    c = '\r';
                    break;
                }
                break;
            case 92909918:
                if (str.equals("alpha")) {
                    c = 14;
                    break;
                }
                break;
            case 156108012:
                if (str.equals("waveOffset")) {
                    c = 15;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                return new C0355i();
            case 1:
                return new C0356j();
            case 2:
                return new C0360n();
            case 3:
                return new C0361o();
            case 4:
                return new C0362p();
            case 5:
                return new C0353g();
            case 6:
                return new C0357k();
            case 7:
                return new C0358l();
            case '\b':
                return new C0347a();
            case '\t':
                return new C0351e();
            case '\n':
                return new C0352f();
            case 11:
                return new C0354h();
            case '\f':
                return new C0349c();
            case '\r':
                return new C0350d();
            case 14:
                return new C0347a();
            case 15:
                return new C0347a();
            default:
                return null;
        }
    }

    /* renamed from: a */
    public float mo2282a(float f) {
        return (float) this.f1768a.mo5412c(f, 0);
    }

    /* renamed from: b */
    public float mo2283b(float f) {
        return (float) this.f1768a.mo5415f(f, 0);
    }

    /* renamed from: e */
    public void mo2284e(int i, float f) {
        int[] iArr = this.f1769b;
        if (iArr.length < this.f1771d + 1) {
            this.f1769b = Arrays.copyOf(iArr, iArr.length * 2);
            float[] fArr = this.f1770c;
            this.f1770c = Arrays.copyOf(fArr, fArr.length * 2);
        }
        int[] iArr2 = this.f1769b;
        int i2 = this.f1771d;
        iArr2[i2] = i;
        this.f1770c[i2] = f;
        this.f1771d = i2 + 1;
    }

    /* renamed from: f */
    public abstract void mo2285f(View view, float f);

    /* renamed from: g */
    public void mo2286g(String str) {
        this.f1772e = str;
    }

    /* renamed from: h */
    public void mo2287h(int i) {
        int i2 = this.f1771d;
        if (i2 == 0) {
            return;
        }
        C0359m.m2061a(this.f1769b, this.f1770c, 0, i2 - 1);
        int i3 = 1;
        for (int i4 = 1; i4 < this.f1771d; i4++) {
            int[] iArr = this.f1769b;
            if (iArr[i4 - 1] != iArr[i4]) {
                i3++;
            }
        }
        double[] dArr = new double[i3];
        double[][] dArr2 = (double[][]) Array.newInstance(double.class, i3, 1);
        int i5 = 0;
        for (int i6 = 0; i6 < this.f1771d; i6++) {
            if (i6 > 0) {
                int[] iArr2 = this.f1769b;
                if (iArr2[i6] == iArr2[i6 - 1]) {
                }
            }
            dArr[i5] = this.f1769b[i6] * 0.01d;
            dArr2[i5][0] = this.f1770c[i6];
            i5++;
        }
        this.f1768a = AbstractC0925b.m5178a(i, dArr, dArr2);
    }

    public String toString() {
        String str = this.f1772e;
        DecimalFormat decimalFormat = new DecimalFormat("##.##");
        for (int i = 0; i < this.f1771d; i++) {
            str = str + "[" + this.f1769b[i] + " , " + decimalFormat.format(this.f1770c[i]) + "] ";
        }
        return str;
    }
}
