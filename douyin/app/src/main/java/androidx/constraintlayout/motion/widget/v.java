package androidx.constraintlayout.motion.widget;

import android.os.Build;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintAttribute;
import androidx.core.app.NotificationCompat;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.text.DecimalFormat;

/* compiled from: TimeCycleSplineSet.java */
/* loaded from: classes.dex */
public abstract class v {
    private static final String k = "SplineSet";
    private static final int l = 0;
    private static final int m = 1;
    private static final int n = 2;
    private static float o = 6.2831855f;

    /* renamed from: a  reason: collision with root package name */
    protected b.c.a.a.b f414a;
    private int e;
    private String f;
    long i;

    /* renamed from: b  reason: collision with root package name */
    protected int f415b = 0;

    /* renamed from: c  reason: collision with root package name */
    protected int[] f416c = new int[10];

    /* renamed from: d  reason: collision with root package name */
    protected float[][] f417d = (float[][]) Array.newInstance(float.class, 10, 3);
    private float[] g = new float[3];
    protected boolean h = false;
    float j = Float.NaN;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: TimeCycleSplineSet.java */
    /* loaded from: classes.dex */
    public static class a extends v {
        a() {
        }

        @Override // androidx.constraintlayout.motion.widget.v
        public boolean a(View view, float f, long j, androidx.constraintlayout.motion.widget.g gVar) {
            view.setAlpha(a(f, j, view, gVar));
            return this.h;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: TimeCycleSplineSet.java */
    /* loaded from: classes.dex */
    public static class c extends v {
        c() {
        }

        @Override // androidx.constraintlayout.motion.widget.v
        public boolean a(View view, float f, long j, androidx.constraintlayout.motion.widget.g gVar) {
            if (Build.VERSION.SDK_INT >= 21) {
                view.setElevation(a(f, j, view, gVar));
            }
            return this.h;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: TimeCycleSplineSet.java */
    /* loaded from: classes.dex */
    public static class d extends v {
        d() {
        }

        @Override // androidx.constraintlayout.motion.widget.v
        public boolean a(View view, float f, long j, androidx.constraintlayout.motion.widget.g gVar) {
            return this.h;
        }

        public boolean a(View view, androidx.constraintlayout.motion.widget.g gVar, float f, long j, double d2, double d3) {
            view.setRotation(a(f, j, view, gVar) + ((float) Math.toDegrees(Math.atan2(d3, d2))));
            return this.h;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: TimeCycleSplineSet.java */
    /* loaded from: classes.dex */
    public static class e extends v {
        boolean p = false;

        e() {
        }

        @Override // androidx.constraintlayout.motion.widget.v
        public boolean a(View view, float f, long j, androidx.constraintlayout.motion.widget.g gVar) {
            if (view instanceof MotionLayout) {
                ((MotionLayout) view).setProgress(a(f, j, view, gVar));
            } else if (this.p) {
                return false;
            } else {
                Method method = null;
                try {
                    method = view.getClass().getMethod("setProgress", Float.TYPE);
                } catch (NoSuchMethodException unused) {
                    this.p = true;
                }
                if (method != null) {
                    try {
                        method.invoke(view, Float.valueOf(a(f, j, view, gVar)));
                    } catch (IllegalAccessException e) {
                        Log.e(v.k, "unable to setProgress", e);
                    } catch (InvocationTargetException e2) {
                        Log.e(v.k, "unable to setProgress", e2);
                    }
                }
            }
            return this.h;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: TimeCycleSplineSet.java */
    /* loaded from: classes.dex */
    public static class f extends v {
        f() {
        }

        @Override // androidx.constraintlayout.motion.widget.v
        public boolean a(View view, float f, long j, androidx.constraintlayout.motion.widget.g gVar) {
            view.setRotation(a(f, j, view, gVar));
            return this.h;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: TimeCycleSplineSet.java */
    /* loaded from: classes.dex */
    public static class g extends v {
        g() {
        }

        @Override // androidx.constraintlayout.motion.widget.v
        public boolean a(View view, float f, long j, androidx.constraintlayout.motion.widget.g gVar) {
            view.setRotationX(a(f, j, view, gVar));
            return this.h;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: TimeCycleSplineSet.java */
    /* loaded from: classes.dex */
    public static class h extends v {
        h() {
        }

        @Override // androidx.constraintlayout.motion.widget.v
        public boolean a(View view, float f, long j, androidx.constraintlayout.motion.widget.g gVar) {
            view.setRotationY(a(f, j, view, gVar));
            return this.h;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: TimeCycleSplineSet.java */
    /* loaded from: classes.dex */
    public static class i extends v {
        i() {
        }

        @Override // androidx.constraintlayout.motion.widget.v
        public boolean a(View view, float f, long j, androidx.constraintlayout.motion.widget.g gVar) {
            view.setScaleX(a(f, j, view, gVar));
            return this.h;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: TimeCycleSplineSet.java */
    /* loaded from: classes.dex */
    public static class j extends v {
        j() {
        }

        @Override // androidx.constraintlayout.motion.widget.v
        public boolean a(View view, float f, long j, androidx.constraintlayout.motion.widget.g gVar) {
            view.setScaleY(a(f, j, view, gVar));
            return this.h;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: TimeCycleSplineSet.java */
    /* loaded from: classes.dex */
    public static class k {
        private k() {
        }

        static void a(int[] iArr, float[][] fArr, int i, int i2) {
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
                    int b2 = b(iArr, fArr, i5, i6);
                    int i7 = i3 + 1;
                    iArr2[i3] = b2 - 1;
                    int i8 = i7 + 1;
                    iArr2[i7] = i5;
                    int i9 = i8 + 1;
                    iArr2[i8] = i6;
                    i3 = i9 + 1;
                    iArr2[i9] = b2 + 1;
                }
            }
        }

        private static int b(int[] iArr, float[][] fArr, int i, int i2) {
            int i3 = iArr[i2];
            int i4 = i;
            while (i < i2) {
                if (iArr[i] <= i3) {
                    c(iArr, fArr, i4, i);
                    i4++;
                }
                i++;
            }
            c(iArr, fArr, i4, i2);
            return i4;
        }

        private static void c(int[] iArr, float[][] fArr, int i, int i2) {
            int i3 = iArr[i];
            iArr[i] = iArr[i2];
            iArr[i2] = i3;
            float[] fArr2 = fArr[i];
            fArr[i] = fArr[i2];
            fArr[i2] = fArr2;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: TimeCycleSplineSet.java */
    /* loaded from: classes.dex */
    public static class l extends v {
        l() {
        }

        @Override // androidx.constraintlayout.motion.widget.v
        public boolean a(View view, float f, long j, androidx.constraintlayout.motion.widget.g gVar) {
            view.setTranslationX(a(f, j, view, gVar));
            return this.h;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: TimeCycleSplineSet.java */
    /* loaded from: classes.dex */
    public static class m extends v {
        m() {
        }

        @Override // androidx.constraintlayout.motion.widget.v
        public boolean a(View view, float f, long j, androidx.constraintlayout.motion.widget.g gVar) {
            view.setTranslationY(a(f, j, view, gVar));
            return this.h;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: TimeCycleSplineSet.java */
    /* loaded from: classes.dex */
    public static class n extends v {
        n() {
        }

        @Override // androidx.constraintlayout.motion.widget.v
        public boolean a(View view, float f, long j, androidx.constraintlayout.motion.widget.g gVar) {
            if (Build.VERSION.SDK_INT >= 21) {
                view.setTranslationZ(a(f, j, view, gVar));
            }
            return this.h;
        }
    }

    public void a(String str) {
        this.f = str;
    }

    public abstract boolean a(View view, float f2, long j2, androidx.constraintlayout.motion.widget.g gVar);

    public String toString() {
        String str = this.f;
        DecimalFormat decimalFormat = new DecimalFormat("##.##");
        for (int i2 = 0; i2 < this.e; i2++) {
            str = str + "[" + this.f416c[i2] + " , " + decimalFormat.format(this.f417d[i2]) + "] ";
        }
        return str;
    }

    public float a(float f2, long j2, View view, androidx.constraintlayout.motion.widget.g gVar) {
        this.f414a.a(f2, this.g);
        float[] fArr = this.g;
        float f3 = fArr[1];
        boolean z = false;
        int i2 = (f3 > 0.0f ? 1 : (f3 == 0.0f ? 0 : -1));
        if (i2 == 0) {
            this.h = false;
            return fArr[2];
        }
        if (Float.isNaN(this.j)) {
            this.j = gVar.a(view, this.f, 0);
            if (Float.isNaN(this.j)) {
                this.j = 0.0f;
            }
        }
        this.j = (float) ((this.j + (((j2 - this.i) * 1.0E-9d) * f3)) % 1.0d);
        gVar.a(view, this.f, 0, this.j);
        this.i = j2;
        float f4 = this.g[0];
        float a2 = (a(this.j) * f4) + this.g[2];
        if (!(f4 == 0.0f && i2 == 0)) {
            z = true;
        }
        this.h = z;
        return a2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: TimeCycleSplineSet.java */
    /* loaded from: classes.dex */
    public static class b extends v {
        String p;
        SparseArray<ConstraintAttribute> q;
        SparseArray<float[]> r = new SparseArray<>();
        float[] s;
        float[] t;

        public b(String str, SparseArray<ConstraintAttribute> sparseArray) {
            this.p = str.split(",")[1];
            this.q = sparseArray;
        }

        @Override // androidx.constraintlayout.motion.widget.v
        public void a(int i) {
            int size = this.q.size();
            int c2 = this.q.valueAt(0).c();
            double[] dArr = new double[size];
            int i2 = c2 + 2;
            this.s = new float[i2];
            this.t = new float[c2];
            double[][] dArr2 = (double[][]) Array.newInstance(double.class, size, i2);
            for (int i3 = 0; i3 < size; i3++) {
                int keyAt = this.q.keyAt(i3);
                float[] valueAt = this.r.valueAt(i3);
                dArr[i3] = keyAt * 0.01d;
                this.q.valueAt(i3).a(this.s);
                int i4 = 0;
                while (true) {
                    float[] fArr = this.s;
                    if (i4 < fArr.length) {
                        dArr2[i3][i4] = fArr[i4];
                        i4++;
                    }
                }
                dArr2[i3][c2] = valueAt[0];
                dArr2[i3][c2 + 1] = valueAt[1];
            }
            this.f414a = b.c.a.a.b.a(i, dArr, dArr2);
        }

        @Override // androidx.constraintlayout.motion.widget.v
        public void a(int i, float f, float f2, int i2, float f3) {
            throw new RuntimeException("don't call for custom attribute call setPoint(pos, ConstraintAttribute,...)");
        }

        public void a(int i, ConstraintAttribute constraintAttribute, float f, int i2, float f2) {
            this.q.append(i, constraintAttribute);
            this.r.append(i, new float[]{f, f2});
            this.f415b = Math.max(this.f415b, i2);
        }

        @Override // androidx.constraintlayout.motion.widget.v
        public boolean a(View view, float f, long j, androidx.constraintlayout.motion.widget.g gVar) {
            this.f414a.a(f, this.s);
            float[] fArr = this.s;
            float f2 = fArr[fArr.length - 2];
            float f3 = fArr[fArr.length - 1];
            long j2 = j - this.i;
            if (Float.isNaN(this.j)) {
                this.j = gVar.a(view, this.p, 0);
                if (Float.isNaN(this.j)) {
                    this.j = 0.0f;
                }
            }
            this.j = (float) ((this.j + ((j2 * 1.0E-9d) * f2)) % 1.0d);
            this.i = j;
            float a2 = a(this.j);
            this.h = false;
            for (int i = 0; i < this.t.length; i++) {
                this.h |= ((double) this.s[i]) != 0.0d;
                this.t[i] = (this.s[i] * a2) + f3;
            }
            this.q.valueAt(0).a(view, this.t);
            if (f2 != 0.0f) {
                this.h = true;
            }
            return this.h;
        }
    }

    protected float a(float f2) {
        float abs;
        switch (this.f415b) {
            case 1:
                return Math.signum(f2 * o);
            case 2:
                abs = Math.abs(f2);
                break;
            case 3:
                return (((f2 * 2.0f) + 1.0f) % 2.0f) - 1.0f;
            case 4:
                abs = ((f2 * 2.0f) + 1.0f) % 2.0f;
                break;
            case 5:
                return (float) Math.cos(f2 * o);
            case 6:
                float abs2 = 1.0f - Math.abs(((f2 * 4.0f) % 4.0f) - 2.0f);
                abs = abs2 * abs2;
                break;
            default:
                return (float) Math.sin(f2 * o);
        }
        return 1.0f - abs;
    }

    public b.c.a.a.b a() {
        return this.f414a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static v a(String str, SparseArray<ConstraintAttribute> sparseArray) {
        return new b(str, sparseArray);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static v a(String str, long j2) {
        char c2;
        v vVar;
        switch (str.hashCode()) {
            case -1249320806:
                if (str.equals("rotationX")) {
                    c2 = 3;
                    break;
                }
                c2 = 65535;
                break;
            case -1249320805:
                if (str.equals("rotationY")) {
                    c2 = 4;
                    break;
                }
                c2 = 65535;
                break;
            case -1225497657:
                if (str.equals("translationX")) {
                    c2 = '\b';
                    break;
                }
                c2 = 65535;
                break;
            case -1225497656:
                if (str.equals("translationY")) {
                    c2 = '\t';
                    break;
                }
                c2 = 65535;
                break;
            case -1225497655:
                if (str.equals("translationZ")) {
                    c2 = '\n';
                    break;
                }
                c2 = 65535;
                break;
            case -1001078227:
                if (str.equals(NotificationCompat.l0)) {
                    c2 = 11;
                    break;
                }
                c2 = 65535;
                break;
            case -908189618:
                if (str.equals("scaleX")) {
                    c2 = 6;
                    break;
                }
                c2 = 65535;
                break;
            case -908189617:
                if (str.equals("scaleY")) {
                    c2 = 7;
                    break;
                }
                c2 = 65535;
                break;
            case -40300674:
                if (str.equals("rotation")) {
                    c2 = 2;
                    break;
                }
                c2 = 65535;
                break;
            case -4379043:
                if (str.equals("elevation")) {
                    c2 = 1;
                    break;
                }
                c2 = 65535;
                break;
            case 37232917:
                if (str.equals("transitionPathRotate")) {
                    c2 = 5;
                    break;
                }
                c2 = 65535;
                break;
            case 92909918:
                if (str.equals("alpha")) {
                    c2 = 0;
                    break;
                }
                c2 = 65535;
                break;
            default:
                c2 = 65535;
                break;
        }
        switch (c2) {
            case 0:
                vVar = new a();
                break;
            case 1:
                vVar = new c();
                break;
            case 2:
                vVar = new f();
                break;
            case 3:
                vVar = new g();
                break;
            case 4:
                vVar = new h();
                break;
            case 5:
                vVar = new d();
                break;
            case 6:
                vVar = new i();
                break;
            case 7:
                vVar = new j();
                break;
            case '\b':
                vVar = new l();
                break;
            case '\t':
                vVar = new m();
                break;
            case '\n':
                vVar = new n();
                break;
            case 11:
                vVar = new e();
                break;
            default:
                return null;
        }
        vVar.a(j2);
        return vVar;
    }

    protected void a(long j2) {
        this.i = j2;
    }

    public void a(int i2, float f2, float f3, int i3, float f4) {
        int[] iArr = this.f416c;
        int i4 = this.e;
        iArr[i4] = i2;
        float[][] fArr = this.f417d;
        fArr[i4][0] = f2;
        fArr[i4][1] = f3;
        fArr[i4][2] = f4;
        this.f415b = Math.max(this.f415b, i3);
        this.e++;
    }

    public void a(int i2) {
        int i3 = this.e;
        if (i3 == 0) {
            Log.e(k, "Error no points added to " + this.f);
            return;
        }
        k.a(this.f416c, this.f417d, 0, i3 - 1);
        int i4 = 1;
        int i5 = 0;
        while (true) {
            int[] iArr = this.f416c;
            if (i4 >= iArr.length) {
                break;
            }
            if (iArr[i4] != iArr[i4 - 1]) {
                i5++;
            }
            i4++;
        }
        if (i5 == 0) {
            i5 = 1;
        }
        double[] dArr = new double[i5];
        double[][] dArr2 = (double[][]) Array.newInstance(double.class, i5, 3);
        int i6 = 0;
        for (int i7 = 0; i7 < this.e; i7++) {
            if (i7 > 0) {
                int[] iArr2 = this.f416c;
                if (iArr2[i7] == iArr2[i7 - 1]) {
                }
            }
            dArr[i6] = this.f416c[i7] * 0.01d;
            double[] dArr3 = dArr2[i6];
            float[][] fArr = this.f417d;
            dArr3[0] = fArr[i7][0];
            dArr2[i6][1] = fArr[i7][1];
            dArr2[i6][2] = fArr[i7][2];
            i6++;
        }
        this.f414a = b.c.a.a.b.a(i2, dArr, dArr2);
    }
}
