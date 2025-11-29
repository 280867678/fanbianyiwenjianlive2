package androidx.constraintlayout.motion.widget;

import android.os.Build;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import androidx.constraintlayout.motion.utils.CurveFit;
import androidx.constraintlayout.widget.ConstraintAttribute;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.text.DecimalFormat;
import java.util.Arrays;

/* loaded from: classes.dex */
public abstract class SplineSet {

    /* renamed from: a */
    public CurveFit f2020a;

    /* renamed from: b */
    public int[] f2021b = new int[10];

    /* renamed from: c */
    public float[] f2022c = new float[10];

    /* renamed from: d */
    public int f2023d;

    /* renamed from: e */
    public String f2024e;

    /* loaded from: classes.dex */
    static class AlphaSet extends SplineSet {
        @Override // androidx.constraintlayout.motion.widget.SplineSet
        /* renamed from: a */
        public void mo40983a(View view, float f) {
            view.setAlpha(m40995a(f));
        }
    }

    /* loaded from: classes.dex */
    static class ElevationSet extends SplineSet {
        @Override // androidx.constraintlayout.motion.widget.SplineSet
        /* renamed from: a */
        public void mo40983a(View view, float f) {
            if (Build.VERSION.SDK_INT >= 21) {
                view.setElevation(m40995a(f));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class PathRotate extends SplineSet {
        @Override // androidx.constraintlayout.motion.widget.SplineSet
        /* renamed from: a */
        public void mo40983a(View view, float f) {
        }

        /* renamed from: a */
        public void m40987a(View view, float f, double d, double d2) {
            view.setRotation(m40995a(f) + ((float) Math.toDegrees(Math.atan2(d2, d))));
        }
    }

    /* loaded from: classes.dex */
    static class PivotXset extends SplineSet {
        @Override // androidx.constraintlayout.motion.widget.SplineSet
        /* renamed from: a */
        public void mo40983a(View view, float f) {
            view.setPivotX(m40995a(f));
        }
    }

    /* loaded from: classes.dex */
    static class PivotYset extends SplineSet {
        @Override // androidx.constraintlayout.motion.widget.SplineSet
        /* renamed from: a */
        public void mo40983a(View view, float f) {
            view.setPivotY(m40995a(f));
        }
    }

    /* loaded from: classes.dex */
    static class ProgressSet extends SplineSet {

        /* renamed from: f */
        public boolean f2028f = false;

        @Override // androidx.constraintlayout.motion.widget.SplineSet
        /* renamed from: a */
        public void mo40983a(View view, float f) {
            if (view instanceof MotionLayout) {
                ((MotionLayout) view).setProgress(m40995a(f));
            } else if (!this.f2028f) {
                Method method = null;
                try {
                    method = view.getClass().getMethod("setProgress", Float.TYPE);
                } catch (NoSuchMethodException unused) {
                    this.f2028f = true;
                }
                if (method != null) {
                    try {
                        method.invoke(view, Float.valueOf(m40995a(f)));
                    } catch (IllegalAccessException e) {
                        Log.e("SplineSet", "unable to setProgress", e);
                    } catch (InvocationTargetException e2) {
                        Log.e("SplineSet", "unable to setProgress", e2);
                    }
                }
            }
        }
    }

    /* loaded from: classes.dex */
    static class RotationSet extends SplineSet {
        @Override // androidx.constraintlayout.motion.widget.SplineSet
        /* renamed from: a */
        public void mo40983a(View view, float f) {
            view.setRotation(m40995a(f));
        }
    }

    /* loaded from: classes.dex */
    static class RotationXset extends SplineSet {
        @Override // androidx.constraintlayout.motion.widget.SplineSet
        /* renamed from: a */
        public void mo40983a(View view, float f) {
            view.setRotationX(m40995a(f));
        }
    }

    /* loaded from: classes.dex */
    static class RotationYset extends SplineSet {
        @Override // androidx.constraintlayout.motion.widget.SplineSet
        /* renamed from: a */
        public void mo40983a(View view, float f) {
            view.setRotationY(m40995a(f));
        }
    }

    /* loaded from: classes.dex */
    static class ScaleXset extends SplineSet {
        @Override // androidx.constraintlayout.motion.widget.SplineSet
        /* renamed from: a */
        public void mo40983a(View view, float f) {
            view.setScaleX(m40995a(f));
        }
    }

    /* loaded from: classes.dex */
    static class ScaleYset extends SplineSet {
        @Override // androidx.constraintlayout.motion.widget.SplineSet
        /* renamed from: a */
        public void mo40983a(View view, float f) {
            view.setScaleY(m40995a(f));
        }
    }

    /* loaded from: classes.dex */
    private static class Sort {
        /* renamed from: a */
        public static void m40986a(int[] iArr, float[] fArr, int i, int i2) {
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
                    int b = m40985b(iArr, fArr, i5, i6);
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
        public static int m40985b(int[] iArr, float[] fArr, int i, int i2) {
            int i3 = iArr[i2];
            int i4 = i;
            while (i < i2) {
                if (iArr[i] <= i3) {
                    m40984c(iArr, fArr, i4, i);
                    i4++;
                }
                i++;
            }
            m40984c(iArr, fArr, i4, i2);
            return i4;
        }

        /* renamed from: c */
        public static void m40984c(int[] iArr, float[] fArr, int i, int i2) {
            int i3 = iArr[i];
            iArr[i] = iArr[i2];
            iArr[i2] = i3;
            float f = fArr[i];
            fArr[i] = fArr[i2];
            fArr[i2] = f;
        }
    }

    /* loaded from: classes.dex */
    static class TranslationXset extends SplineSet {
        @Override // androidx.constraintlayout.motion.widget.SplineSet
        /* renamed from: a */
        public void mo40983a(View view, float f) {
            view.setTranslationX(m40995a(f));
        }
    }

    /* loaded from: classes.dex */
    static class TranslationYset extends SplineSet {
        @Override // androidx.constraintlayout.motion.widget.SplineSet
        /* renamed from: a */
        public void mo40983a(View view, float f) {
            view.setTranslationY(m40995a(f));
        }
    }

    /* loaded from: classes.dex */
    static class TranslationZset extends SplineSet {
        @Override // androidx.constraintlayout.motion.widget.SplineSet
        /* renamed from: a */
        public void mo40983a(View view, float f) {
            if (Build.VERSION.SDK_INT >= 21) {
                view.setTranslationZ(m40995a(f));
            }
        }
    }

    /* renamed from: a */
    public float m40995a(float f) {
        return (float) this.f2020a.mo41387a(f, 0);
    }

    /* renamed from: a */
    public abstract void mo40983a(View view, float f);

    /* renamed from: b */
    public void m40991b(String str) {
        this.f2024e = str;
    }

    public String toString() {
        String str = this.f2024e;
        DecimalFormat decimalFormat = new DecimalFormat("##.##");
        for (int i = 0; i < this.f2023d; i++) {
            str = str + "[" + this.f2021b[i] + " , " + decimalFormat.format(this.f2022c[i]) + "] ";
        }
        return str;
    }

    /* renamed from: a */
    public static SplineSet m40993a(String str, SparseArray<ConstraintAttribute> sparseArray) {
        return new CustomSet(str, sparseArray);
    }

    /* renamed from: b */
    public float m40992b(float f) {
        return (float) this.f2020a.mo41383b(f, 0);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: a */
    public static SplineSet m40994a(String str) {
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
                if (str.equals("progress")) {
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
                return new AlphaSet();
            case 1:
                return new ElevationSet();
            case 2:
                return new RotationSet();
            case 3:
                return new RotationXset();
            case 4:
                return new RotationYset();
            case 5:
                return new PivotXset();
            case 6:
                return new PivotYset();
            case 7:
                return new PathRotate();
            case '\b':
                return new ScaleXset();
            case '\t':
                return new ScaleYset();
            case '\n':
                return new AlphaSet();
            case 11:
                return new AlphaSet();
            case '\f':
                return new TranslationXset();
            case '\r':
                return new TranslationYset();
            case 14:
                return new TranslationZset();
            case 15:
                return new ProgressSet();
            default:
                return null;
        }
    }

    /* loaded from: classes.dex */
    static class CustomSet extends SplineSet {

        /* renamed from: f */
        public String f2025f;

        /* renamed from: g */
        public SparseArray<ConstraintAttribute> f2026g;

        /* renamed from: h */
        public float[] f2027h;

        public CustomSet(String str, SparseArray<ConstraintAttribute> sparseArray) {
            this.f2025f = str.split(",")[1];
            this.f2026g = sparseArray;
        }

        @Override // androidx.constraintlayout.motion.widget.SplineSet
        /* renamed from: a */
        public void mo40990a(int i) {
            int size = this.f2026g.size();
            int c = this.f2026g.valueAt(0).m40545c();
            double[] dArr = new double[size];
            this.f2027h = new float[c];
            double[][] dArr2 = (double[][]) Array.newInstance(double.class, size, c);
            for (int i2 = 0; i2 < size; i2++) {
                dArr[i2] = this.f2026g.keyAt(i2) * 0.01d;
                this.f2026g.valueAt(i2).m40547a(this.f2027h);
                int i3 = 0;
                while (true) {
                    float[] fArr = this.f2027h;
                    if (i3 < fArr.length) {
                        dArr2[i2][i3] = fArr[i3];
                        i3++;
                    }
                }
            }
            this.f2020a = CurveFit.m41396a(i, dArr, dArr2);
        }

        @Override // androidx.constraintlayout.motion.widget.SplineSet
        /* renamed from: a */
        public void mo40989a(int i, float f) {
            throw new RuntimeException("don't call for custom attribute call setPoint(pos, ConstraintAttribute)");
        }

        /* renamed from: a */
        public void m40988a(int i, ConstraintAttribute constraintAttribute) {
            this.f2026g.append(i, constraintAttribute);
        }

        @Override // androidx.constraintlayout.motion.widget.SplineSet
        /* renamed from: a */
        public void mo40983a(View view, float f) {
            this.f2020a.mo41385a(f, this.f2027h);
            this.f2026g.valueAt(0).m40550a(view, this.f2027h);
        }
    }

    /* renamed from: a */
    public void mo40989a(int i, float f) {
        int[] iArr = this.f2021b;
        if (iArr.length < this.f2023d + 1) {
            this.f2021b = Arrays.copyOf(iArr, iArr.length * 2);
            float[] fArr = this.f2022c;
            this.f2022c = Arrays.copyOf(fArr, fArr.length * 2);
        }
        int[] iArr2 = this.f2021b;
        int i2 = this.f2023d;
        iArr2[i2] = i;
        this.f2022c[i2] = f;
        this.f2023d = i2 + 1;
    }

    /* renamed from: a */
    public void mo40990a(int i) {
        int i2 = this.f2023d;
        if (i2 != 0) {
            Sort.m40986a(this.f2021b, this.f2022c, 0, i2 - 1);
            int i3 = 1;
            for (int i4 = 1; i4 < this.f2023d; i4++) {
                int[] iArr = this.f2021b;
                if (iArr[i4 - 1] != iArr[i4]) {
                    i3++;
                }
            }
            double[] dArr = new double[i3];
            double[][] dArr2 = (double[][]) Array.newInstance(double.class, i3, 1);
            int i5 = 0;
            for (int i6 = 0; i6 < this.f2023d; i6++) {
                if (i6 > 0) {
                    int[] iArr2 = this.f2021b;
                    if (iArr2[i6] == iArr2[i6 - 1]) {
                    }
                }
                dArr[i5] = this.f2021b[i6] * 0.01d;
                dArr2[i5][0] = this.f2022c[i6];
                i5++;
            }
            this.f2020a = CurveFit.m41396a(i, dArr, dArr2);
        }
    }
}
