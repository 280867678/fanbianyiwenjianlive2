package androidx.constraintlayout.motion.widget;

import android.os.Build;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import androidx.constraintlayout.motion.p016a.CurveFit;
import androidx.constraintlayout.widget.ConstraintAttribute;
import androidx.core.app.NotificationCompat;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.text.DecimalFormat;
import java.util.Arrays;

/* renamed from: androidx.constraintlayout.motion.widget.u */
/* loaded from: classes.dex */
public abstract class SplineSet {

    /* renamed from: d */
    private static final String f2619d = "SplineSet";

    /* renamed from: a */
    protected CurveFit f2620a;

    /* renamed from: b */
    protected int[] f2621b = new int[10];

    /* renamed from: c */
    protected float[] f2622c = new float[10];

    /* renamed from: e */
    private int f2623e;

    /* renamed from: f */
    private String f2624f;

    /* renamed from: a */
    public abstract void mo41506a(View view, float f);

    public String toString() {
        String str = this.f2624f;
        DecimalFormat decimalFormat = new DecimalFormat("##.##");
        for (int i = 0; i < this.f2623e; i++) {
            str = str + "[" + this.f2621b[i] + " , " + decimalFormat.format(this.f2622c[i]) + "] ";
        }
        return str;
    }

    /* renamed from: a */
    public void m41517a(String str) {
        this.f2624f = str;
    }

    /* renamed from: a */
    public float m41518a(float f) {
        return (float) this.f2620a.mo42050a(f, 0);
    }

    /* renamed from: b */
    public float m41515b(float f) {
        return (float) this.f2620a.mo42046b(f, 0);
    }

    /* renamed from: a */
    public CurveFit m41519a() {
        return this.f2620a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static SplineSet m41516a(String str, SparseArray<ConstraintAttribute> sparseArray) {
        return new C0348b(str, sparseArray);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: b */
    public static SplineSet m41514b(String str) {
        char c;
        switch (str.hashCode()) {
            case -1249320806:
                if (str.equals("rotationX")) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            case -1249320805:
                if (str.equals("rotationY")) {
                    c = 4;
                    break;
                }
                c = 65535;
                break;
            case -1225497657:
                if (str.equals("translationX")) {
                    c = '\f';
                    break;
                }
                c = 65535;
                break;
            case -1225497656:
                if (str.equals("translationY")) {
                    c = '\r';
                    break;
                }
                c = 65535;
                break;
            case -1225497655:
                if (str.equals("translationZ")) {
                    c = 14;
                    break;
                }
                c = 65535;
                break;
            case -1001078227:
                if (str.equals(NotificationCompat.f4168al)) {
                    c = 15;
                    break;
                }
                c = 65535;
                break;
            case -908189618:
                if (str.equals("scaleX")) {
                    c = '\b';
                    break;
                }
                c = 65535;
                break;
            case -908189617:
                if (str.equals("scaleY")) {
                    c = '\t';
                    break;
                }
                c = 65535;
                break;
            case -797520672:
                if (str.equals("waveVariesBy")) {
                    c = 11;
                    break;
                }
                c = 65535;
                break;
            case -760884510:
                if (str.equals("transformPivotX")) {
                    c = 5;
                    break;
                }
                c = 65535;
                break;
            case -760884509:
                if (str.equals("transformPivotY")) {
                    c = 6;
                    break;
                }
                c = 65535;
                break;
            case -40300674:
                if (str.equals("rotation")) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case -4379043:
                if (str.equals("elevation")) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case 37232917:
                if (str.equals("transitionPathRotate")) {
                    c = 7;
                    break;
                }
                c = 65535;
                break;
            case 92909918:
                if (str.equals("alpha")) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case 156108012:
                if (str.equals("waveOffset")) {
                    c = '\n';
                    break;
                }
                c = 65535;
                break;
            default:
                c = 65535;
                break;
        }
        switch (c) {
            case 0:
                return new C0347a();
            case 1:
                return new C0349c();
            case 2:
                return new C0354h();
            case 3:
                return new C0355i();
            case 4:
                return new C0356j();
            case 5:
                return new C0351e();
            case 6:
                return new C0352f();
            case 7:
                return new C0350d();
            case '\b':
                return new C0357k();
            case '\t':
                return new C0358l();
            case '\n':
                return new C0347a();
            case 11:
                return new C0347a();
            case '\f':
                return new C0360n();
            case '\r':
                return new C0361o();
            case 14:
                return new C0362p();
            case 15:
                return new C0353g();
            default:
                return null;
        }
    }

    /* renamed from: a */
    public void mo41512a(int i, float f) {
        int[] iArr = this.f2621b;
        if (iArr.length < this.f2623e + 1) {
            this.f2621b = Arrays.copyOf(iArr, iArr.length * 2);
            float[] fArr = this.f2622c;
            this.f2622c = Arrays.copyOf(fArr, fArr.length * 2);
        }
        int[] iArr2 = this.f2621b;
        int i2 = this.f2623e;
        iArr2[i2] = i;
        this.f2622c[i2] = f;
        this.f2623e = i2 + 1;
    }

    /* renamed from: a */
    public void mo41513a(int i) {
        int i2 = this.f2623e;
        if (i2 != 0) {
            C0359m.m41509a(this.f2621b, this.f2622c, 0, i2 - 1);
            int i3 = 1;
            for (int i4 = 1; i4 < this.f2623e; i4++) {
                int[] iArr = this.f2621b;
                if (iArr[i4 - 1] != iArr[i4]) {
                    i3++;
                }
            }
            double[] dArr = new double[i3];
            double[][] dArr2 = (double[][]) Array.newInstance(double.class, i3, 1);
            int i5 = 0;
            for (int i6 = 0; i6 < this.f2623e; i6++) {
                if (i6 > 0) {
                    int[] iArr2 = this.f2621b;
                    if (iArr2[i6] == iArr2[i6 - 1]) {
                    }
                }
                dArr[i5] = this.f2621b[i6] * 0.01d;
                dArr2[i5][0] = this.f2622c[i6];
                i5++;
            }
            this.f2620a = CurveFit.m42072a(i, dArr, dArr2);
        }
    }

    /* compiled from: SplineSet.java */
    /* renamed from: androidx.constraintlayout.motion.widget.u$c */
    /* loaded from: classes.dex */
    static class C0349c extends SplineSet {
        C0349c() {
        }

        @Override // androidx.constraintlayout.motion.widget.SplineSet
        /* renamed from: a */
        public void mo41506a(View view, float f) {
            if (Build.VERSION.SDK_INT >= 21) {
                view.setElevation(m41518a(f));
            }
        }
    }

    /* compiled from: SplineSet.java */
    /* renamed from: androidx.constraintlayout.motion.widget.u$a */
    /* loaded from: classes.dex */
    static class C0347a extends SplineSet {
        C0347a() {
        }

        @Override // androidx.constraintlayout.motion.widget.SplineSet
        /* renamed from: a */
        public void mo41506a(View view, float f) {
            view.setAlpha(m41518a(f));
        }
    }

    /* compiled from: SplineSet.java */
    /* renamed from: androidx.constraintlayout.motion.widget.u$h */
    /* loaded from: classes.dex */
    static class C0354h extends SplineSet {
        C0354h() {
        }

        @Override // androidx.constraintlayout.motion.widget.SplineSet
        /* renamed from: a */
        public void mo41506a(View view, float f) {
            view.setRotation(m41518a(f));
        }
    }

    /* compiled from: SplineSet.java */
    /* renamed from: androidx.constraintlayout.motion.widget.u$i */
    /* loaded from: classes.dex */
    static class C0355i extends SplineSet {
        C0355i() {
        }

        @Override // androidx.constraintlayout.motion.widget.SplineSet
        /* renamed from: a */
        public void mo41506a(View view, float f) {
            view.setRotationX(m41518a(f));
        }
    }

    /* compiled from: SplineSet.java */
    /* renamed from: androidx.constraintlayout.motion.widget.u$j */
    /* loaded from: classes.dex */
    static class C0356j extends SplineSet {
        C0356j() {
        }

        @Override // androidx.constraintlayout.motion.widget.SplineSet
        /* renamed from: a */
        public void mo41506a(View view, float f) {
            view.setRotationY(m41518a(f));
        }
    }

    /* compiled from: SplineSet.java */
    /* renamed from: androidx.constraintlayout.motion.widget.u$e */
    /* loaded from: classes.dex */
    static class C0351e extends SplineSet {
        C0351e() {
        }

        @Override // androidx.constraintlayout.motion.widget.SplineSet
        /* renamed from: a */
        public void mo41506a(View view, float f) {
            view.setPivotX(m41518a(f));
        }
    }

    /* compiled from: SplineSet.java */
    /* renamed from: androidx.constraintlayout.motion.widget.u$f */
    /* loaded from: classes.dex */
    static class C0352f extends SplineSet {
        C0352f() {
        }

        @Override // androidx.constraintlayout.motion.widget.SplineSet
        /* renamed from: a */
        public void mo41506a(View view, float f) {
            view.setPivotY(m41518a(f));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SplineSet.java */
    /* renamed from: androidx.constraintlayout.motion.widget.u$d */
    /* loaded from: classes.dex */
    public static class C0350d extends SplineSet {
        @Override // androidx.constraintlayout.motion.widget.SplineSet
        /* renamed from: a */
        public void mo41506a(View view, float f) {
        }

        C0350d() {
        }

        /* renamed from: a */
        public void m41510a(View view, float f, double d, double d2) {
            view.setRotation(m41518a(f) + ((float) Math.toDegrees(Math.atan2(d2, d))));
        }
    }

    /* compiled from: SplineSet.java */
    /* renamed from: androidx.constraintlayout.motion.widget.u$k */
    /* loaded from: classes.dex */
    static class C0357k extends SplineSet {
        C0357k() {
        }

        @Override // androidx.constraintlayout.motion.widget.SplineSet
        /* renamed from: a */
        public void mo41506a(View view, float f) {
            view.setScaleX(m41518a(f));
        }
    }

    /* compiled from: SplineSet.java */
    /* renamed from: androidx.constraintlayout.motion.widget.u$l */
    /* loaded from: classes.dex */
    static class C0358l extends SplineSet {
        C0358l() {
        }

        @Override // androidx.constraintlayout.motion.widget.SplineSet
        /* renamed from: a */
        public void mo41506a(View view, float f) {
            view.setScaleY(m41518a(f));
        }
    }

    /* compiled from: SplineSet.java */
    /* renamed from: androidx.constraintlayout.motion.widget.u$n */
    /* loaded from: classes.dex */
    static class C0360n extends SplineSet {
        C0360n() {
        }

        @Override // androidx.constraintlayout.motion.widget.SplineSet
        /* renamed from: a */
        public void mo41506a(View view, float f) {
            view.setTranslationX(m41518a(f));
        }
    }

    /* compiled from: SplineSet.java */
    /* renamed from: androidx.constraintlayout.motion.widget.u$o */
    /* loaded from: classes.dex */
    static class C0361o extends SplineSet {
        C0361o() {
        }

        @Override // androidx.constraintlayout.motion.widget.SplineSet
        /* renamed from: a */
        public void mo41506a(View view, float f) {
            view.setTranslationY(m41518a(f));
        }
    }

    /* compiled from: SplineSet.java */
    /* renamed from: androidx.constraintlayout.motion.widget.u$p */
    /* loaded from: classes.dex */
    static class C0362p extends SplineSet {
        C0362p() {
        }

        @Override // androidx.constraintlayout.motion.widget.SplineSet
        /* renamed from: a */
        public void mo41506a(View view, float f) {
            if (Build.VERSION.SDK_INT >= 21) {
                view.setTranslationZ(m41518a(f));
            }
        }
    }

    /* compiled from: SplineSet.java */
    /* renamed from: androidx.constraintlayout.motion.widget.u$b */
    /* loaded from: classes.dex */
    static class C0348b extends SplineSet {

        /* renamed from: d */
        String f2625d;

        /* renamed from: e */
        SparseArray<ConstraintAttribute> f2626e;

        /* renamed from: f */
        float[] f2627f;

        public C0348b(String str, SparseArray<ConstraintAttribute> sparseArray) {
            this.f2625d = str.split(",")[1];
            this.f2626e = sparseArray;
        }

        @Override // androidx.constraintlayout.motion.widget.SplineSet
        /* renamed from: a */
        public void mo41513a(int i) {
            int size = this.f2626e.size();
            int b = this.f2626e.valueAt(0).m40717b();
            double[] dArr = new double[size];
            this.f2627f = new float[b];
            double[][] dArr2 = (double[][]) Array.newInstance(double.class, size, b);
            for (int i2 = 0; i2 < size; i2++) {
                dArr[i2] = this.f2626e.keyAt(i2) * 0.01d;
                this.f2626e.valueAt(i2).m40718a(this.f2627f);
                int i3 = 0;
                while (true) {
                    float[] fArr = this.f2627f;
                    if (i3 < fArr.length) {
                        dArr2[i2][i3] = fArr[i3];
                        i3++;
                    }
                }
            }
            this.f2620a = CurveFit.m42072a(i, dArr, dArr2);
        }

        @Override // androidx.constraintlayout.motion.widget.SplineSet
        /* renamed from: a */
        public void mo41512a(int i, float f) {
            throw new RuntimeException("don't call for custom attribute call setPoint(pos, ConstraintAttribute)");
        }

        /* renamed from: a */
        public void m41511a(int i, ConstraintAttribute constraintAttribute) {
            this.f2626e.append(i, constraintAttribute);
        }

        @Override // androidx.constraintlayout.motion.widget.SplineSet
        /* renamed from: a */
        public void mo41506a(View view, float f) {
            this.f2620a.mo42048a(f, this.f2627f);
            this.f2626e.valueAt(0).m40723a(view, this.f2627f);
        }
    }

    /* compiled from: SplineSet.java */
    /* renamed from: androidx.constraintlayout.motion.widget.u$g */
    /* loaded from: classes.dex */
    static class C0353g extends SplineSet {

        /* renamed from: d */
        boolean f2628d = false;

        C0353g() {
        }

        @Override // androidx.constraintlayout.motion.widget.SplineSet
        /* renamed from: a */
        public void mo41506a(View view, float f) {
            if (view instanceof MotionLayout) {
                ((MotionLayout) view).setProgress(m41518a(f));
            } else if (!this.f2628d) {
                Method method = null;
                try {
                    method = view.getClass().getMethod("setProgress", Float.TYPE);
                } catch (NoSuchMethodException unused) {
                    this.f2628d = true;
                }
                if (method != null) {
                    try {
                        method.invoke(view, Float.valueOf(m41518a(f)));
                    } catch (IllegalAccessException e) {
                        Log.e(SplineSet.f2619d, "unable to setProgress", e);
                    } catch (InvocationTargetException e2) {
                        Log.e(SplineSet.f2619d, "unable to setProgress", e2);
                    }
                }
            }
        }
    }

    /* compiled from: SplineSet.java */
    /* renamed from: androidx.constraintlayout.motion.widget.u$m */
    /* loaded from: classes.dex */
    private static class C0359m {
        private C0359m() {
        }

        /* renamed from: a */
        static void m41509a(int[] iArr, float[] fArr, int i, int i2) {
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
                    int b = m41508b(iArr, fArr, i5, i6);
                    int i7 = i3 + 1;
                    iArr2[i3] = b - 1;
                    int i8 = i7 + 1;
                    iArr2[i7] = i5;
                    int i9 = i8 + 1;
                    iArr2[i8] = i6;
                    i3 = i9 + 1;
                    iArr2[i9] = b + 1;
                }
            }
        }

        /* renamed from: b */
        private static int m41508b(int[] iArr, float[] fArr, int i, int i2) {
            int i3 = iArr[i2];
            int i4 = i;
            while (i < i2) {
                if (iArr[i] <= i3) {
                    m41507c(iArr, fArr, i4, i);
                    i4++;
                }
                i++;
            }
            m41507c(iArr, fArr, i4, i2);
            return i4;
        }

        /* renamed from: c */
        private static void m41507c(int[] iArr, float[] fArr, int i, int i2) {
            int i3 = iArr[i];
            iArr[i] = iArr[i2];
            iArr[i2] = i3;
            float f = fArr[i];
            fArr[i] = fArr[i2];
            fArr[i2] = f;
        }
    }
}
