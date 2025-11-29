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
import java.util.Arrays;
import p006b.p021e.p022a.p023a.AbstractC0951b;

/* renamed from: androidx.constraintlayout.motion.widget.r */
/* loaded from: classes.dex */
public abstract class AbstractC0357r {

    /* renamed from: a */
    protected AbstractC0951b f1768a;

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
    public static class C0358a extends AbstractC0357r {
        C0358a() {
        }

        @Override // androidx.constraintlayout.motion.widget.AbstractC0357r
        /* renamed from: f */
        public void mo26029f(View view, float f) {
            view.setAlpha(m26041a(f));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.constraintlayout.motion.widget.r$b */
    /* loaded from: classes.dex */
    public static class C0359b extends AbstractC0357r {

        /* renamed from: f */
        String f1773f;

        /* renamed from: g */
        SparseArray<C0402a> f1774g;

        /* renamed from: h */
        float[] f1775h;

        public C0359b(String str, SparseArray<C0402a> sparseArray) {
            this.f1773f = str.split(",")[1];
            this.f1774g = sparseArray;
        }

        @Override // androidx.constraintlayout.motion.widget.AbstractC0357r
        /* renamed from: e */
        public void mo26036e(int i, float f) {
            throw new RuntimeException("don't call for custom attribute call setPoint(pos, ConstraintAttribute)");
        }

        @Override // androidx.constraintlayout.motion.widget.AbstractC0357r
        /* renamed from: f */
        public void mo26029f(View view, float f) {
            this.f1768a.mo23538e(f, this.f1775h);
            this.f1774g.valueAt(0).m25925i(view, this.f1775h);
        }

        @Override // androidx.constraintlayout.motion.widget.AbstractC0357r
        /* renamed from: h */
        public void mo26035h(int i) {
            int size = this.f1774g.size();
            int m25928f = this.f1774g.valueAt(0).m25928f();
            double[] dArr = new double[size];
            this.f1775h = new float[m25928f];
            double[][] dArr2 = (double[][]) Array.newInstance(double.class, size, m25928f);
            for (int i2 = 0; i2 < size; i2++) {
                dArr[i2] = this.f1774g.keyAt(i2) * 0.01d;
                this.f1774g.valueAt(i2).m25929e(this.f1775h);
                int i3 = 0;
                while (true) {
                    float[] fArr = this.f1775h;
                    if (i3 < fArr.length) {
                        dArr2[i2][i3] = fArr[i3];
                        i3++;
                    }
                }
            }
            this.f1768a = AbstractC0951b.m23547a(i, dArr, dArr2);
        }

        /* renamed from: i */
        public void m26034i(int i, C0402a c0402a) {
            this.f1774g.append(i, c0402a);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.constraintlayout.motion.widget.r$c */
    /* loaded from: classes.dex */
    public static class C0360c extends AbstractC0357r {
        C0360c() {
        }

        @Override // androidx.constraintlayout.motion.widget.AbstractC0357r
        /* renamed from: f */
        public void mo26029f(View view, float f) {
            if (Build.VERSION.SDK_INT >= 21) {
                view.setElevation(m26041a(f));
            }
        }
    }

    /* renamed from: androidx.constraintlayout.motion.widget.r$d */
    /* loaded from: classes.dex */
    public static class C0361d extends AbstractC0357r {
        C0361d() {
        }

        @Override // androidx.constraintlayout.motion.widget.AbstractC0357r
        /* renamed from: f */
        public void mo26029f(View view, float f) {
        }

        /* renamed from: i */
        public void m26033i(View view, float f, double d, double d2) {
            view.setRotation(m26041a(f) + ((float) Math.toDegrees(Math.atan2(d2, d))));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.constraintlayout.motion.widget.r$e */
    /* loaded from: classes.dex */
    public static class C0362e extends AbstractC0357r {
        C0362e() {
        }

        @Override // androidx.constraintlayout.motion.widget.AbstractC0357r
        /* renamed from: f */
        public void mo26029f(View view, float f) {
            view.setPivotX(m26041a(f));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.constraintlayout.motion.widget.r$f */
    /* loaded from: classes.dex */
    public static class C0363f extends AbstractC0357r {
        C0363f() {
        }

        @Override // androidx.constraintlayout.motion.widget.AbstractC0357r
        /* renamed from: f */
        public void mo26029f(View view, float f) {
            view.setPivotY(m26041a(f));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.constraintlayout.motion.widget.r$g */
    /* loaded from: classes.dex */
    public static class C0364g extends AbstractC0357r {

        /* renamed from: f */
        boolean f1776f = false;

        C0364g() {
        }

        @Override // androidx.constraintlayout.motion.widget.AbstractC0357r
        /* renamed from: f */
        public void mo26029f(View view, float f) {
            if (view instanceof MotionLayout) {
                ((MotionLayout) view).setProgress(m26041a(f));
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
                    method.invoke(view, Float.valueOf(m26041a(f)));
                } catch (IllegalAccessException | InvocationTargetException e) {
                    Log.e("SplineSet", "unable to setProgress", e);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.constraintlayout.motion.widget.r$h */
    /* loaded from: classes.dex */
    public static class C0365h extends AbstractC0357r {
        C0365h() {
        }

        @Override // androidx.constraintlayout.motion.widget.AbstractC0357r
        /* renamed from: f */
        public void mo26029f(View view, float f) {
            view.setRotation(m26041a(f));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.constraintlayout.motion.widget.r$i */
    /* loaded from: classes.dex */
    public static class C0366i extends AbstractC0357r {
        C0366i() {
        }

        @Override // androidx.constraintlayout.motion.widget.AbstractC0357r
        /* renamed from: f */
        public void mo26029f(View view, float f) {
            view.setRotationX(m26041a(f));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.constraintlayout.motion.widget.r$j */
    /* loaded from: classes.dex */
    public static class C0367j extends AbstractC0357r {
        C0367j() {
        }

        @Override // androidx.constraintlayout.motion.widget.AbstractC0357r
        /* renamed from: f */
        public void mo26029f(View view, float f) {
            view.setRotationY(m26041a(f));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.constraintlayout.motion.widget.r$k */
    /* loaded from: classes.dex */
    public static class C0368k extends AbstractC0357r {
        C0368k() {
        }

        @Override // androidx.constraintlayout.motion.widget.AbstractC0357r
        /* renamed from: f */
        public void mo26029f(View view, float f) {
            view.setScaleX(m26041a(f));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.constraintlayout.motion.widget.r$l */
    /* loaded from: classes.dex */
    public static class C0369l extends AbstractC0357r {
        C0369l() {
        }

        @Override // androidx.constraintlayout.motion.widget.AbstractC0357r
        /* renamed from: f */
        public void mo26029f(View view, float f) {
            view.setScaleY(m26041a(f));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.constraintlayout.motion.widget.r$m */
    /* loaded from: classes.dex */
    public static class C0370m {
        /* renamed from: a */
        static void m26032a(int[] iArr, float[] fArr, int i, int i2) {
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
                    int m26031b = m26031b(iArr, fArr, i5, i6);
                    int i7 = i3 + 1;
                    iArr2[i3] = m26031b - 1;
                    int i8 = i7 + 1;
                    iArr2[i7] = i5;
                    int i9 = i8 + 1;
                    iArr2[i8] = i6;
                    i3 = i9 + 1;
                    iArr2[i9] = m26031b + 1;
                }
            }
        }

        /* renamed from: b */
        private static int m26031b(int[] iArr, float[] fArr, int i, int i2) {
            int i3 = iArr[i2];
            int i4 = i;
            while (i < i2) {
                if (iArr[i] <= i3) {
                    m26030c(iArr, fArr, i4, i);
                    i4++;
                }
                i++;
            }
            m26030c(iArr, fArr, i4, i2);
            return i4;
        }

        /* renamed from: c */
        private static void m26030c(int[] iArr, float[] fArr, int i, int i2) {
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
    public static class C0371n extends AbstractC0357r {
        C0371n() {
        }

        @Override // androidx.constraintlayout.motion.widget.AbstractC0357r
        /* renamed from: f */
        public void mo26029f(View view, float f) {
            view.setTranslationX(m26041a(f));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.constraintlayout.motion.widget.r$o */
    /* loaded from: classes.dex */
    public static class C0372o extends AbstractC0357r {
        C0372o() {
        }

        @Override // androidx.constraintlayout.motion.widget.AbstractC0357r
        /* renamed from: f */
        public void mo26029f(View view, float f) {
            view.setTranslationY(m26041a(f));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.constraintlayout.motion.widget.r$p */
    /* loaded from: classes.dex */
    public static class C0373p extends AbstractC0357r {
        C0373p() {
        }

        @Override // androidx.constraintlayout.motion.widget.AbstractC0357r
        /* renamed from: f */
        public void mo26029f(View view, float f) {
            if (Build.VERSION.SDK_INT >= 21) {
                view.setTranslationZ(m26041a(f));
            }
        }
    }

    /* renamed from: c */
    public static AbstractC0357r m26039c(String str, SparseArray<C0402a> sparseArray) {
        return new C0359b(str, sparseArray);
    }

    /* renamed from: d */
    public static AbstractC0357r m26038d(String str) {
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
                return new C0366i();
            case 1:
                return new C0367j();
            case 2:
                return new C0371n();
            case 3:
                return new C0372o();
            case 4:
                return new C0373p();
            case 5:
                return new C0364g();
            case 6:
                return new C0368k();
            case 7:
                return new C0369l();
            case '\b':
                return new C0358a();
            case '\t':
                return new C0362e();
            case '\n':
                return new C0363f();
            case 11:
                return new C0365h();
            case '\f':
                return new C0360c();
            case '\r':
                return new C0361d();
            case 14:
                return new C0358a();
            case 15:
                return new C0358a();
            default:
                return null;
        }
    }

    /* renamed from: a */
    public float m26041a(float f) {
        return (float) this.f1768a.mo23540c(f, 0);
    }

    /* renamed from: b */
    public float m26040b(float f) {
        return (float) this.f1768a.mo23537f(f, 0);
    }

    /* renamed from: e */
    public void mo26036e(int i, float f) {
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
    public abstract void mo26029f(View view, float f);

    /* renamed from: g */
    public void m26037g(String str) {
        this.f1772e = str;
    }

    /* renamed from: h */
    public void mo26035h(int i) {
        int i2 = this.f1771d;
        if (i2 == 0) {
            return;
        }
        C0370m.m26032a(this.f1769b, this.f1770c, 0, i2 - 1);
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
        this.f1768a = AbstractC0951b.m23547a(i, dArr, dArr2);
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
