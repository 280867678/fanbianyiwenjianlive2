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
import java.util.Arrays;

/* compiled from: SplineSet.java */
/* loaded from: classes.dex */
public abstract class u {
    private static final String f = "SplineSet";

    /* renamed from: a  reason: collision with root package name */
    protected b.c.a.a.b f410a;

    /* renamed from: b  reason: collision with root package name */
    protected int[] f411b = new int[10];

    /* renamed from: c  reason: collision with root package name */
    protected float[] f412c = new float[10];

    /* renamed from: d  reason: collision with root package name */
    private int f413d;
    private String e;

    /* compiled from: SplineSet.java */
    /* loaded from: classes.dex */
    static class a extends u {
        a() {
        }

        @Override // androidx.constraintlayout.motion.widget.u
        public void a(View view, float f) {
            view.setAlpha(a(f));
        }
    }

    /* compiled from: SplineSet.java */
    /* loaded from: classes.dex */
    static class c extends u {
        c() {
        }

        @Override // androidx.constraintlayout.motion.widget.u
        public void a(View view, float f) {
            if (Build.VERSION.SDK_INT >= 21) {
                view.setElevation(a(f));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SplineSet.java */
    /* loaded from: classes.dex */
    public static class d extends u {
        d() {
        }

        @Override // androidx.constraintlayout.motion.widget.u
        public void a(View view, float f) {
        }

        public void a(View view, float f, double d2, double d3) {
            view.setRotation(a(f) + ((float) Math.toDegrees(Math.atan2(d3, d2))));
        }
    }

    /* compiled from: SplineSet.java */
    /* loaded from: classes.dex */
    static class e extends u {
        e() {
        }

        @Override // androidx.constraintlayout.motion.widget.u
        public void a(View view, float f) {
            view.setPivotX(a(f));
        }
    }

    /* compiled from: SplineSet.java */
    /* loaded from: classes.dex */
    static class f extends u {
        f() {
        }

        @Override // androidx.constraintlayout.motion.widget.u
        public void a(View view, float f) {
            view.setPivotY(a(f));
        }
    }

    /* compiled from: SplineSet.java */
    /* loaded from: classes.dex */
    static class g extends u {
        boolean g = false;

        g() {
        }

        @Override // androidx.constraintlayout.motion.widget.u
        public void a(View view, float f) {
            if (view instanceof MotionLayout) {
                ((MotionLayout) view).setProgress(a(f));
            } else if (!this.g) {
                Method method = null;
                try {
                    method = view.getClass().getMethod("setProgress", Float.TYPE);
                } catch (NoSuchMethodException unused) {
                    this.g = true;
                }
                if (method != null) {
                    try {
                        method.invoke(view, Float.valueOf(a(f)));
                    } catch (IllegalAccessException e) {
                        Log.e(u.f, "unable to setProgress", e);
                    } catch (InvocationTargetException e2) {
                        Log.e(u.f, "unable to setProgress", e2);
                    }
                }
            }
        }
    }

    /* compiled from: SplineSet.java */
    /* loaded from: classes.dex */
    static class h extends u {
        h() {
        }

        @Override // androidx.constraintlayout.motion.widget.u
        public void a(View view, float f) {
            view.setRotation(a(f));
        }
    }

    /* compiled from: SplineSet.java */
    /* loaded from: classes.dex */
    static class i extends u {
        i() {
        }

        @Override // androidx.constraintlayout.motion.widget.u
        public void a(View view, float f) {
            view.setRotationX(a(f));
        }
    }

    /* compiled from: SplineSet.java */
    /* loaded from: classes.dex */
    static class j extends u {
        j() {
        }

        @Override // androidx.constraintlayout.motion.widget.u
        public void a(View view, float f) {
            view.setRotationY(a(f));
        }
    }

    /* compiled from: SplineSet.java */
    /* loaded from: classes.dex */
    static class k extends u {
        k() {
        }

        @Override // androidx.constraintlayout.motion.widget.u
        public void a(View view, float f) {
            view.setScaleX(a(f));
        }
    }

    /* compiled from: SplineSet.java */
    /* loaded from: classes.dex */
    static class l extends u {
        l() {
        }

        @Override // androidx.constraintlayout.motion.widget.u
        public void a(View view, float f) {
            view.setScaleY(a(f));
        }
    }

    /* compiled from: SplineSet.java */
    /* loaded from: classes.dex */
    private static class m {
        private m() {
        }

        static void a(int[] iArr, float[] fArr, int i, int i2) {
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

        private static int b(int[] iArr, float[] fArr, int i, int i2) {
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

        private static void c(int[] iArr, float[] fArr, int i, int i2) {
            int i3 = iArr[i];
            iArr[i] = iArr[i2];
            iArr[i2] = i3;
            float f = fArr[i];
            fArr[i] = fArr[i2];
            fArr[i2] = f;
        }
    }

    /* compiled from: SplineSet.java */
    /* loaded from: classes.dex */
    static class n extends u {
        n() {
        }

        @Override // androidx.constraintlayout.motion.widget.u
        public void a(View view, float f) {
            view.setTranslationX(a(f));
        }
    }

    /* compiled from: SplineSet.java */
    /* loaded from: classes.dex */
    static class o extends u {
        o() {
        }

        @Override // androidx.constraintlayout.motion.widget.u
        public void a(View view, float f) {
            view.setTranslationY(a(f));
        }
    }

    /* compiled from: SplineSet.java */
    /* loaded from: classes.dex */
    static class p extends u {
        p() {
        }

        @Override // androidx.constraintlayout.motion.widget.u
        public void a(View view, float f) {
            if (Build.VERSION.SDK_INT >= 21) {
                view.setTranslationZ(a(f));
            }
        }
    }

    public abstract void a(View view, float f2);

    public void a(String str) {
        this.e = str;
    }

    public float b(float f2) {
        return (float) this.f410a.b(f2, 0);
    }

    public String toString() {
        String str = this.e;
        DecimalFormat decimalFormat = new DecimalFormat("##.##");
        for (int i2 = 0; i2 < this.f413d; i2++) {
            str = str + "[" + this.f411b[i2] + " , " + decimalFormat.format(this.f412c[i2]) + "] ";
        }
        return str;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static u b(String str) {
        char c2;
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
                    c2 = '\f';
                    break;
                }
                c2 = 65535;
                break;
            case -1225497656:
                if (str.equals("translationY")) {
                    c2 = '\r';
                    break;
                }
                c2 = 65535;
                break;
            case -1225497655:
                if (str.equals("translationZ")) {
                    c2 = 14;
                    break;
                }
                c2 = 65535;
                break;
            case -1001078227:
                if (str.equals(NotificationCompat.l0)) {
                    c2 = 15;
                    break;
                }
                c2 = 65535;
                break;
            case -908189618:
                if (str.equals("scaleX")) {
                    c2 = '\b';
                    break;
                }
                c2 = 65535;
                break;
            case -908189617:
                if (str.equals("scaleY")) {
                    c2 = '\t';
                    break;
                }
                c2 = 65535;
                break;
            case -797520672:
                if (str.equals("waveVariesBy")) {
                    c2 = 11;
                    break;
                }
                c2 = 65535;
                break;
            case -760884510:
                if (str.equals("transformPivotX")) {
                    c2 = 5;
                    break;
                }
                c2 = 65535;
                break;
            case -760884509:
                if (str.equals("transformPivotY")) {
                    c2 = 6;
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
                    c2 = 7;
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
            case 156108012:
                if (str.equals("waveOffset")) {
                    c2 = '\n';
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
                return new a();
            case 1:
                return new c();
            case 2:
                return new h();
            case 3:
                return new i();
            case 4:
                return new j();
            case 5:
                return new e();
            case 6:
                return new f();
            case 7:
                return new d();
            case '\b':
                return new k();
            case '\t':
                return new l();
            case '\n':
                return new a();
            case 11:
                return new a();
            case '\f':
                return new n();
            case '\r':
                return new o();
            case 14:
                return new p();
            case 15:
                return new g();
            default:
                return null;
        }
    }

    public float a(float f2) {
        return (float) this.f410a.a(f2, 0);
    }

    public b.c.a.a.b a() {
        return this.f410a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static u a(String str, SparseArray<ConstraintAttribute> sparseArray) {
        return new b(str, sparseArray);
    }

    public void a(int i2, float f2) {
        int[] iArr = this.f411b;
        if (iArr.length < this.f413d + 1) {
            this.f411b = Arrays.copyOf(iArr, iArr.length * 2);
            float[] fArr = this.f412c;
            this.f412c = Arrays.copyOf(fArr, fArr.length * 2);
        }
        int[] iArr2 = this.f411b;
        int i3 = this.f413d;
        iArr2[i3] = i2;
        this.f412c[i3] = f2;
        this.f413d = i3 + 1;
    }

    public void a(int i2) {
        int i3 = this.f413d;
        if (i3 != 0) {
            m.a(this.f411b, this.f412c, 0, i3 - 1);
            int i4 = 1;
            for (int i5 = 1; i5 < this.f413d; i5++) {
                int[] iArr = this.f411b;
                if (iArr[i5 - 1] != iArr[i5]) {
                    i4++;
                }
            }
            double[] dArr = new double[i4];
            double[][] dArr2 = (double[][]) Array.newInstance(double.class, i4, 1);
            int i6 = 0;
            for (int i7 = 0; i7 < this.f413d; i7++) {
                if (i7 > 0) {
                    int[] iArr2 = this.f411b;
                    if (iArr2[i7] == iArr2[i7 - 1]) {
                    }
                }
                dArr[i6] = this.f411b[i7] * 0.01d;
                dArr2[i6][0] = this.f412c[i7];
                i6++;
            }
            this.f410a = b.c.a.a.b.a(i2, dArr, dArr2);
        }
    }

    /* compiled from: SplineSet.java */
    /* loaded from: classes.dex */
    static class b extends u {
        String g;
        SparseArray<ConstraintAttribute> h;
        float[] i;

        public b(String str, SparseArray<ConstraintAttribute> sparseArray) {
            this.g = str.split(",")[1];
            this.h = sparseArray;
        }

        @Override // androidx.constraintlayout.motion.widget.u
        public void a(int i) {
            int size = this.h.size();
            int c2 = this.h.valueAt(0).c();
            double[] dArr = new double[size];
            this.i = new float[c2];
            double[][] dArr2 = (double[][]) Array.newInstance(double.class, size, c2);
            for (int i2 = 0; i2 < size; i2++) {
                dArr[i2] = this.h.keyAt(i2) * 0.01d;
                this.h.valueAt(i2).a(this.i);
                int i3 = 0;
                while (true) {
                    float[] fArr = this.i;
                    if (i3 < fArr.length) {
                        dArr2[i2][i3] = fArr[i3];
                        i3++;
                    }
                }
            }
            this.f410a = b.c.a.a.b.a(i, dArr, dArr2);
        }

        @Override // androidx.constraintlayout.motion.widget.u
        public void a(int i, float f) {
            throw new RuntimeException("don't call for custom attribute call setPoint(pos, ConstraintAttribute)");
        }

        public void a(int i, ConstraintAttribute constraintAttribute) {
            this.h.append(i, constraintAttribute);
        }

        @Override // androidx.constraintlayout.motion.widget.u
        public void a(View view, float f) {
            this.f410a.a(f, this.i);
            this.h.valueAt(0).a(view, this.i);
        }
    }
}
