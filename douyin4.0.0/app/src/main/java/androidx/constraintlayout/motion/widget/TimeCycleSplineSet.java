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

/* renamed from: androidx.constraintlayout.motion.widget.v */
/* loaded from: classes.dex */
public abstract class TimeCycleSplineSet {

    /* renamed from: h */
    private static final String f2629h = "SplineSet";

    /* renamed from: l */
    private static final int f2630l = 0;

    /* renamed from: m */
    private static final int f2631m = 1;

    /* renamed from: n */
    private static final int f2632n = 2;

    /* renamed from: o */
    private static float f2633o = 6.2831855f;

    /* renamed from: a */
    protected CurveFit f2634a;

    /* renamed from: f */
    long f2639f;

    /* renamed from: i */
    private int f2641i;

    /* renamed from: j */
    private String f2642j;

    /* renamed from: b */
    protected int f2635b = 0;

    /* renamed from: c */
    protected int[] f2636c = new int[10];

    /* renamed from: d */
    protected float[][] f2637d = (float[][]) Array.newInstance(float.class, 10, 3);

    /* renamed from: k */
    private float[] f2643k = new float[3];

    /* renamed from: e */
    protected boolean f2638e = false;

    /* renamed from: g */
    float f2640g = Float.NaN;

    /* renamed from: a */
    public abstract boolean mo41491a(View view, float f, long j, KeyCache gVar);

    public String toString() {
        String str = this.f2642j;
        DecimalFormat decimalFormat = new DecimalFormat("##.##");
        for (int i = 0; i < this.f2641i; i++) {
            str = str + "[" + this.f2636c[i] + " , " + decimalFormat.format(this.f2637d[i]) + "] ";
        }
        return str;
    }

    /* renamed from: a */
    public void m41501a(String str) {
        this.f2642j = str;
    }

    /* renamed from: a */
    public float m41503a(float f, long j, View view, KeyCache gVar) {
        this.f2634a.mo42048a(f, this.f2643k);
        float[] fArr = this.f2643k;
        float f2 = fArr[1];
        boolean z = false;
        int i = (f2 > 0.0f ? 1 : (f2 == 0.0f ? 0 : -1));
        if (i == 0) {
            this.f2638e = false;
            return fArr[2];
        }
        if (Float.isNaN(this.f2640g)) {
            this.f2640g = gVar.m41837a(view, this.f2642j, 0);
            if (Float.isNaN(this.f2640g)) {
                this.f2640g = 0.0f;
            }
        }
        this.f2640g = (float) ((this.f2640g + (((j - this.f2639f) * 1.0E-9d) * f2)) % 1.0d);
        gVar.m41836a(view, this.f2642j, 0, this.f2640g);
        this.f2639f = j;
        float f3 = this.f2643k[0];
        float a = (m41504a(this.f2640g) * f3) + this.f2643k[2];
        if (!(f3 == 0.0f && i == 0)) {
            z = true;
        }
        this.f2638e = z;
        return a;
    }

    /* renamed from: a */
    protected float m41504a(float f) {
        switch (this.f2635b) {
            case 1:
                return Math.signum(f * f2633o);
            case 2:
                return 1.0f - Math.abs(f);
            case 3:
                return (((f * 2.0f) + 1.0f) % 2.0f) - 1.0f;
            case 4:
                return 1.0f - (((f * 2.0f) + 1.0f) % 2.0f);
            case 5:
                return (float) Math.cos(f * f2633o);
            case 6:
                float abs = 1.0f - Math.abs(((f * 4.0f) % 4.0f) - 2.0f);
                return 1.0f - (abs * abs);
            default:
                return (float) Math.sin(f * f2633o);
        }
    }

    /* renamed from: a */
    public CurveFit m41505a() {
        return this.f2634a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static TimeCycleSplineSet m41499a(String str, SparseArray<ConstraintAttribute> sparseArray) {
        return new C0364b(str, sparseArray);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: a */
    public static TimeCycleSplineSet m41500a(String str, long j) {
        char c;
        TimeCycleSplineSet vVar;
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
                    c = '\b';
                    break;
                }
                c = 65535;
                break;
            case -1225497656:
                if (str.equals("translationY")) {
                    c = '\t';
                    break;
                }
                c = 65535;
                break;
            case -1225497655:
                if (str.equals("translationZ")) {
                    c = '\n';
                    break;
                }
                c = 65535;
                break;
            case -1001078227:
                if (str.equals(NotificationCompat.f4168al)) {
                    c = 11;
                    break;
                }
                c = 65535;
                break;
            case -908189618:
                if (str.equals("scaleX")) {
                    c = 6;
                    break;
                }
                c = 65535;
                break;
            case -908189617:
                if (str.equals("scaleY")) {
                    c = 7;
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
                    c = 5;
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
            default:
                c = 65535;
                break;
        }
        switch (c) {
            case 0:
                vVar = new C0363a();
                break;
            case 1:
                vVar = new C0365c();
                break;
            case 2:
                vVar = new C0368f();
                break;
            case 3:
                vVar = new C0369g();
                break;
            case 4:
                vVar = new C0370h();
                break;
            case 5:
                vVar = new C0366d();
                break;
            case 6:
                vVar = new C0371i();
                break;
            case 7:
                vVar = new C0372j();
                break;
            case '\b':
                vVar = new C0374l();
                break;
            case '\t':
                vVar = new C0375m();
                break;
            case '\n':
                vVar = new C0376n();
                break;
            case 11:
                vVar = new C0367e();
                break;
            default:
                return null;
        }
        vVar.m41502a(j);
        return vVar;
    }

    /* renamed from: a */
    protected void m41502a(long j) {
        this.f2639f = j;
    }

    /* renamed from: a */
    public void mo41497a(int i, float f, float f2, int i2, float f3) {
        int[] iArr = this.f2636c;
        int i3 = this.f2641i;
        iArr[i3] = i;
        float[][] fArr = this.f2637d;
        fArr[i3][0] = f;
        fArr[i3][1] = f2;
        fArr[i3][2] = f3;
        this.f2635b = Math.max(this.f2635b, i2);
        this.f2641i++;
    }

    /* renamed from: a */
    public void mo41498a(int i) {
        int i2 = this.f2641i;
        if (i2 == 0) {
            Log.e(f2629h, "Error no points added to " + this.f2642j);
            return;
        }
        C0373k.m41494a(this.f2636c, this.f2637d, 0, i2 - 1);
        int i3 = 1;
        int i4 = 0;
        while (true) {
            int[] iArr = this.f2636c;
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
        for (int i6 = 0; i6 < this.f2641i; i6++) {
            if (i6 > 0) {
                int[] iArr2 = this.f2636c;
                if (iArr2[i6] == iArr2[i6 - 1]) {
                }
            }
            dArr[i5] = this.f2636c[i6] * 0.01d;
            double[] dArr3 = dArr2[i5];
            float[][] fArr = this.f2637d;
            dArr3[0] = fArr[i6][0];
            dArr2[i5][1] = fArr[i6][1];
            dArr2[i5][2] = fArr[i6][2];
            i5++;
        }
        this.f2634a = CurveFit.m42072a(i, dArr, dArr2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: TimeCycleSplineSet.java */
    /* renamed from: androidx.constraintlayout.motion.widget.v$c */
    /* loaded from: classes.dex */
    public static class C0365c extends TimeCycleSplineSet {
        C0365c() {
        }

        @Override // androidx.constraintlayout.motion.widget.TimeCycleSplineSet
        /* renamed from: a */
        public boolean mo41491a(View view, float f, long j, KeyCache gVar) {
            if (Build.VERSION.SDK_INT >= 21) {
                view.setElevation(m41503a(f, j, view, gVar));
            }
            return this.f2638e;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: TimeCycleSplineSet.java */
    /* renamed from: androidx.constraintlayout.motion.widget.v$a */
    /* loaded from: classes.dex */
    public static class C0363a extends TimeCycleSplineSet {
        C0363a() {
        }

        @Override // androidx.constraintlayout.motion.widget.TimeCycleSplineSet
        /* renamed from: a */
        public boolean mo41491a(View view, float f, long j, KeyCache gVar) {
            view.setAlpha(m41503a(f, j, view, gVar));
            return this.f2638e;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: TimeCycleSplineSet.java */
    /* renamed from: androidx.constraintlayout.motion.widget.v$f */
    /* loaded from: classes.dex */
    public static class C0368f extends TimeCycleSplineSet {
        C0368f() {
        }

        @Override // androidx.constraintlayout.motion.widget.TimeCycleSplineSet
        /* renamed from: a */
        public boolean mo41491a(View view, float f, long j, KeyCache gVar) {
            view.setRotation(m41503a(f, j, view, gVar));
            return this.f2638e;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: TimeCycleSplineSet.java */
    /* renamed from: androidx.constraintlayout.motion.widget.v$g */
    /* loaded from: classes.dex */
    public static class C0369g extends TimeCycleSplineSet {
        C0369g() {
        }

        @Override // androidx.constraintlayout.motion.widget.TimeCycleSplineSet
        /* renamed from: a */
        public boolean mo41491a(View view, float f, long j, KeyCache gVar) {
            view.setRotationX(m41503a(f, j, view, gVar));
            return this.f2638e;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: TimeCycleSplineSet.java */
    /* renamed from: androidx.constraintlayout.motion.widget.v$h */
    /* loaded from: classes.dex */
    public static class C0370h extends TimeCycleSplineSet {
        C0370h() {
        }

        @Override // androidx.constraintlayout.motion.widget.TimeCycleSplineSet
        /* renamed from: a */
        public boolean mo41491a(View view, float f, long j, KeyCache gVar) {
            view.setRotationY(m41503a(f, j, view, gVar));
            return this.f2638e;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: TimeCycleSplineSet.java */
    /* renamed from: androidx.constraintlayout.motion.widget.v$d */
    /* loaded from: classes.dex */
    public static class C0366d extends TimeCycleSplineSet {
        C0366d() {
        }

        @Override // androidx.constraintlayout.motion.widget.TimeCycleSplineSet
        /* renamed from: a */
        public boolean mo41491a(View view, float f, long j, KeyCache gVar) {
            return this.f2638e;
        }

        /* renamed from: a */
        public boolean m41495a(View view, KeyCache gVar, float f, long j, double d, double d2) {
            view.setRotation(m41503a(f, j, view, gVar) + ((float) Math.toDegrees(Math.atan2(d2, d))));
            return this.f2638e;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: TimeCycleSplineSet.java */
    /* renamed from: androidx.constraintlayout.motion.widget.v$i */
    /* loaded from: classes.dex */
    public static class C0371i extends TimeCycleSplineSet {
        C0371i() {
        }

        @Override // androidx.constraintlayout.motion.widget.TimeCycleSplineSet
        /* renamed from: a */
        public boolean mo41491a(View view, float f, long j, KeyCache gVar) {
            view.setScaleX(m41503a(f, j, view, gVar));
            return this.f2638e;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: TimeCycleSplineSet.java */
    /* renamed from: androidx.constraintlayout.motion.widget.v$j */
    /* loaded from: classes.dex */
    public static class C0372j extends TimeCycleSplineSet {
        C0372j() {
        }

        @Override // androidx.constraintlayout.motion.widget.TimeCycleSplineSet
        /* renamed from: a */
        public boolean mo41491a(View view, float f, long j, KeyCache gVar) {
            view.setScaleY(m41503a(f, j, view, gVar));
            return this.f2638e;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: TimeCycleSplineSet.java */
    /* renamed from: androidx.constraintlayout.motion.widget.v$l */
    /* loaded from: classes.dex */
    public static class C0374l extends TimeCycleSplineSet {
        C0374l() {
        }

        @Override // androidx.constraintlayout.motion.widget.TimeCycleSplineSet
        /* renamed from: a */
        public boolean mo41491a(View view, float f, long j, KeyCache gVar) {
            view.setTranslationX(m41503a(f, j, view, gVar));
            return this.f2638e;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: TimeCycleSplineSet.java */
    /* renamed from: androidx.constraintlayout.motion.widget.v$m */
    /* loaded from: classes.dex */
    public static class C0375m extends TimeCycleSplineSet {
        C0375m() {
        }

        @Override // androidx.constraintlayout.motion.widget.TimeCycleSplineSet
        /* renamed from: a */
        public boolean mo41491a(View view, float f, long j, KeyCache gVar) {
            view.setTranslationY(m41503a(f, j, view, gVar));
            return this.f2638e;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: TimeCycleSplineSet.java */
    /* renamed from: androidx.constraintlayout.motion.widget.v$n */
    /* loaded from: classes.dex */
    public static class C0376n extends TimeCycleSplineSet {
        C0376n() {
        }

        @Override // androidx.constraintlayout.motion.widget.TimeCycleSplineSet
        /* renamed from: a */
        public boolean mo41491a(View view, float f, long j, KeyCache gVar) {
            if (Build.VERSION.SDK_INT >= 21) {
                view.setTranslationZ(m41503a(f, j, view, gVar));
            }
            return this.f2638e;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: TimeCycleSplineSet.java */
    /* renamed from: androidx.constraintlayout.motion.widget.v$b */
    /* loaded from: classes.dex */
    public static class C0364b extends TimeCycleSplineSet {

        /* renamed from: h */
        String f2644h;

        /* renamed from: i */
        SparseArray<ConstraintAttribute> f2645i;

        /* renamed from: j */
        SparseArray<float[]> f2646j = new SparseArray<>();

        /* renamed from: k */
        float[] f2647k;

        /* renamed from: l */
        float[] f2648l;

        public C0364b(String str, SparseArray<ConstraintAttribute> sparseArray) {
            this.f2644h = str.split(",")[1];
            this.f2645i = sparseArray;
        }

        @Override // androidx.constraintlayout.motion.widget.TimeCycleSplineSet
        /* renamed from: a */
        public void mo41498a(int i) {
            int size = this.f2645i.size();
            int b = this.f2645i.valueAt(0).m40717b();
            double[] dArr = new double[size];
            int i2 = b + 2;
            this.f2647k = new float[i2];
            this.f2648l = new float[b];
            double[][] dArr2 = (double[][]) Array.newInstance(double.class, size, i2);
            for (int i3 = 0; i3 < size; i3++) {
                int keyAt = this.f2645i.keyAt(i3);
                float[] valueAt = this.f2646j.valueAt(i3);
                dArr[i3] = keyAt * 0.01d;
                this.f2645i.valueAt(i3).m40718a(this.f2647k);
                int i4 = 0;
                while (true) {
                    float[] fArr = this.f2647k;
                    if (i4 < fArr.length) {
                        dArr2[i3][i4] = fArr[i4];
                        i4++;
                    }
                }
                dArr2[i3][b] = valueAt[0];
                dArr2[i3][b + 1] = valueAt[1];
            }
            this.f2634a = CurveFit.m42072a(i, dArr, dArr2);
        }

        @Override // androidx.constraintlayout.motion.widget.TimeCycleSplineSet
        /* renamed from: a */
        public void mo41497a(int i, float f, float f2, int i2, float f3) {
            throw new RuntimeException("don't call for custom attribute call setPoint(pos, ConstraintAttribute,...)");
        }

        /* renamed from: a */
        public void m41496a(int i, ConstraintAttribute constraintAttribute, float f, int i2, float f2) {
            this.f2645i.append(i, constraintAttribute);
            this.f2646j.append(i, new float[]{f, f2});
            this.f2635b = Math.max(this.f2635b, i2);
        }

        @Override // androidx.constraintlayout.motion.widget.TimeCycleSplineSet
        /* renamed from: a */
        public boolean mo41491a(View view, float f, long j, KeyCache gVar) {
            this.f2634a.mo42048a(f, this.f2647k);
            float[] fArr = this.f2647k;
            float f2 = fArr[fArr.length - 2];
            float f3 = fArr[fArr.length - 1];
            long j2 = j - this.f2639f;
            if (Float.isNaN(this.f2640g)) {
                this.f2640g = gVar.m41837a(view, this.f2644h, 0);
                if (Float.isNaN(this.f2640g)) {
                    this.f2640g = 0.0f;
                }
            }
            this.f2640g = (float) ((this.f2640g + ((j2 * 1.0E-9d) * f2)) % 1.0d);
            this.f2639f = j;
            float a = m41504a(this.f2640g);
            this.f2638e = false;
            for (int i = 0; i < this.f2648l.length; i++) {
                this.f2638e |= ((double) this.f2647k[i]) != 0.0d;
                this.f2648l[i] = (this.f2647k[i] * a) + f3;
            }
            this.f2645i.valueAt(0).m40723a(view, this.f2648l);
            if (f2 != 0.0f) {
                this.f2638e = true;
            }
            return this.f2638e;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: TimeCycleSplineSet.java */
    /* renamed from: androidx.constraintlayout.motion.widget.v$e */
    /* loaded from: classes.dex */
    public static class C0367e extends TimeCycleSplineSet {

        /* renamed from: h */
        boolean f2649h = false;

        C0367e() {
        }

        @Override // androidx.constraintlayout.motion.widget.TimeCycleSplineSet
        /* renamed from: a */
        public boolean mo41491a(View view, float f, long j, KeyCache gVar) {
            if (view instanceof MotionLayout) {
                ((MotionLayout) view).setProgress(m41503a(f, j, view, gVar));
            } else if (this.f2649h) {
                return false;
            } else {
                Method method = null;
                try {
                    method = view.getClass().getMethod("setProgress", Float.TYPE);
                } catch (NoSuchMethodException unused) {
                    this.f2649h = true;
                }
                if (method != null) {
                    try {
                        method.invoke(view, Float.valueOf(m41503a(f, j, view, gVar)));
                    } catch (IllegalAccessException e) {
                        Log.e(TimeCycleSplineSet.f2629h, "unable to setProgress", e);
                    } catch (InvocationTargetException e2) {
                        Log.e(TimeCycleSplineSet.f2629h, "unable to setProgress", e2);
                    }
                }
            }
            return this.f2638e;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: TimeCycleSplineSet.java */
    /* renamed from: androidx.constraintlayout.motion.widget.v$k */
    /* loaded from: classes.dex */
    public static class C0373k {
        private C0373k() {
        }

        /* renamed from: a */
        static void m41494a(int[] iArr, float[][] fArr, int i, int i2) {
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
                    int b = m41493b(iArr, fArr, i5, i6);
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
        private static int m41493b(int[] iArr, float[][] fArr, int i, int i2) {
            int i3 = iArr[i2];
            int i4 = i;
            while (i < i2) {
                if (iArr[i] <= i3) {
                    m41492c(iArr, fArr, i4, i);
                    i4++;
                }
                i++;
            }
            m41492c(iArr, fArr, i4, i2);
            return i4;
        }

        /* renamed from: c */
        private static void m41492c(int[] iArr, float[][] fArr, int i, int i2) {
            int i3 = iArr[i];
            iArr[i] = iArr[i2];
            iArr[i2] = i3;
            float[] fArr2 = fArr[i];
            fArr[i] = fArr[i2];
            fArr[i2] = fArr2;
        }
    }
}
