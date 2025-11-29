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

/* loaded from: classes.dex */
public abstract class TimeCycleSplineSet {

    /* renamed from: a */
    public static float f2029a = 6.2831855f;

    /* renamed from: b */
    public CurveFit f2030b;

    /* renamed from: f */
    public int f2034f;

    /* renamed from: g */
    public String f2035g;

    /* renamed from: j */
    public long f2038j;

    /* renamed from: c */
    public int f2031c = 0;

    /* renamed from: d */
    public int[] f2032d = new int[10];

    /* renamed from: e */
    public float[][] f2033e = (float[][]) Array.newInstance(float.class, 10, 3);

    /* renamed from: h */
    public float[] f2036h = new float[3];

    /* renamed from: i */
    public boolean f2037i = false;

    /* renamed from: k */
    public float f2039k = Float.NaN;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class AlphaSet extends TimeCycleSplineSet {
        @Override // androidx.constraintlayout.motion.widget.TimeCycleSplineSet
        /* renamed from: a */
        public boolean mo40969a(View view, float f, long j, KeyCache keyCache) {
            view.setAlpha(m40981a(f, j, view, keyCache));
            return this.f2037i;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class ElevationSet extends TimeCycleSplineSet {
        @Override // androidx.constraintlayout.motion.widget.TimeCycleSplineSet
        /* renamed from: a */
        public boolean mo40969a(View view, float f, long j, KeyCache keyCache) {
            if (Build.VERSION.SDK_INT >= 21) {
                view.setElevation(m40981a(f, j, view, keyCache));
            }
            return this.f2037i;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class PathRotate extends TimeCycleSplineSet {
        @Override // androidx.constraintlayout.motion.widget.TimeCycleSplineSet
        /* renamed from: a */
        public boolean mo40969a(View view, float f, long j, KeyCache keyCache) {
            return this.f2037i;
        }

        /* renamed from: a */
        public boolean m40973a(View view, KeyCache keyCache, float f, long j, double d, double d2) {
            view.setRotation(m40981a(f, j, view, keyCache) + ((float) Math.toDegrees(Math.atan2(d2, d))));
            return this.f2037i;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class ProgressSet extends TimeCycleSplineSet {

        /* renamed from: l */
        public boolean f2045l = false;

        @Override // androidx.constraintlayout.motion.widget.TimeCycleSplineSet
        /* renamed from: a */
        public boolean mo40969a(View view, float f, long j, KeyCache keyCache) {
            if (view instanceof MotionLayout) {
                ((MotionLayout) view).setProgress(m40981a(f, j, view, keyCache));
            } else if (this.f2045l) {
                return false;
            } else {
                Method method = null;
                try {
                    method = view.getClass().getMethod("setProgress", Float.TYPE);
                } catch (NoSuchMethodException unused) {
                    this.f2045l = true;
                }
                Method method2 = method;
                if (method2 != null) {
                    try {
                        method2.invoke(view, Float.valueOf(m40981a(f, j, view, keyCache)));
                    } catch (IllegalAccessException e) {
                        Log.e("SplineSet", "unable to setProgress", e);
                    } catch (InvocationTargetException e2) {
                        Log.e("SplineSet", "unable to setProgress", e2);
                    }
                }
            }
            return this.f2037i;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class RotationSet extends TimeCycleSplineSet {
        @Override // androidx.constraintlayout.motion.widget.TimeCycleSplineSet
        /* renamed from: a */
        public boolean mo40969a(View view, float f, long j, KeyCache keyCache) {
            view.setRotation(m40981a(f, j, view, keyCache));
            return this.f2037i;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class RotationXset extends TimeCycleSplineSet {
        @Override // androidx.constraintlayout.motion.widget.TimeCycleSplineSet
        /* renamed from: a */
        public boolean mo40969a(View view, float f, long j, KeyCache keyCache) {
            view.setRotationX(m40981a(f, j, view, keyCache));
            return this.f2037i;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class RotationYset extends TimeCycleSplineSet {
        @Override // androidx.constraintlayout.motion.widget.TimeCycleSplineSet
        /* renamed from: a */
        public boolean mo40969a(View view, float f, long j, KeyCache keyCache) {
            view.setRotationY(m40981a(f, j, view, keyCache));
            return this.f2037i;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class ScaleXset extends TimeCycleSplineSet {
        @Override // androidx.constraintlayout.motion.widget.TimeCycleSplineSet
        /* renamed from: a */
        public boolean mo40969a(View view, float f, long j, KeyCache keyCache) {
            view.setScaleX(m40981a(f, j, view, keyCache));
            return this.f2037i;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class ScaleYset extends TimeCycleSplineSet {
        @Override // androidx.constraintlayout.motion.widget.TimeCycleSplineSet
        /* renamed from: a */
        public boolean mo40969a(View view, float f, long j, KeyCache keyCache) {
            view.setScaleY(m40981a(f, j, view, keyCache));
            return this.f2037i;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class Sort {
        /* renamed from: a */
        public static void m40972a(int[] iArr, float[][] fArr, int i, int i2) {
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
                    int b = m40971b(iArr, fArr, i5, i6);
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
        public static int m40971b(int[] iArr, float[][] fArr, int i, int i2) {
            int i3 = iArr[i2];
            int i4 = i;
            while (i < i2) {
                if (iArr[i] <= i3) {
                    m40970c(iArr, fArr, i4, i);
                    i4++;
                }
                i++;
            }
            m40970c(iArr, fArr, i4, i2);
            return i4;
        }

        /* renamed from: c */
        public static void m40970c(int[] iArr, float[][] fArr, int i, int i2) {
            int i3 = iArr[i];
            iArr[i] = iArr[i2];
            iArr[i2] = i3;
            float[] fArr2 = fArr[i];
            fArr[i] = fArr[i2];
            fArr[i2] = fArr2;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class TranslationXset extends TimeCycleSplineSet {
        @Override // androidx.constraintlayout.motion.widget.TimeCycleSplineSet
        /* renamed from: a */
        public boolean mo40969a(View view, float f, long j, KeyCache keyCache) {
            view.setTranslationX(m40981a(f, j, view, keyCache));
            return this.f2037i;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class TranslationYset extends TimeCycleSplineSet {
        @Override // androidx.constraintlayout.motion.widget.TimeCycleSplineSet
        /* renamed from: a */
        public boolean mo40969a(View view, float f, long j, KeyCache keyCache) {
            view.setTranslationY(m40981a(f, j, view, keyCache));
            return this.f2037i;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class TranslationZset extends TimeCycleSplineSet {
        @Override // androidx.constraintlayout.motion.widget.TimeCycleSplineSet
        /* renamed from: a */
        public boolean mo40969a(View view, float f, long j, KeyCache keyCache) {
            if (Build.VERSION.SDK_INT >= 21) {
                view.setTranslationZ(m40981a(f, j, view, keyCache));
            }
            return this.f2037i;
        }
    }

    /* renamed from: a */
    public void m40979a(String str) {
        this.f2035g = str;
    }

    /* renamed from: a */
    public abstract boolean mo40969a(View view, float f, long j, KeyCache keyCache);

    public String toString() {
        String str = this.f2035g;
        DecimalFormat decimalFormat = new DecimalFormat("##.##");
        for (int i = 0; i < this.f2034f; i++) {
            str = str + "[" + this.f2032d[i] + " , " + decimalFormat.format(this.f2033e[i]) + "] ";
        }
        return str;
    }

    /* renamed from: a */
    public float m40981a(float f, long j, View view, KeyCache keyCache) {
        this.f2030b.mo41385a(f, this.f2036h);
        float[] fArr = this.f2036h;
        float f2 = fArr[1];
        boolean z = false;
        int i = (f2 > 0.0f ? 1 : (f2 == 0.0f ? 0 : -1));
        if (i == 0) {
            this.f2037i = false;
            return fArr[2];
        }
        if (Float.isNaN(this.f2039k)) {
            this.f2039k = keyCache.m41324a(view, this.f2035g, 0);
            if (Float.isNaN(this.f2039k)) {
                this.f2039k = 0.0f;
            }
        }
        this.f2039k = (float) ((this.f2039k + (((j - this.f2038j) * 1.0E-9d) * f2)) % 1.0d);
        keyCache.m41323a(view, this.f2035g, 0, this.f2039k);
        this.f2038j = j;
        float f3 = this.f2036h[0];
        float a = (m40982a(this.f2039k) * f3) + this.f2036h[2];
        if (!(f3 == 0.0f && i == 0)) {
            z = true;
        }
        this.f2037i = z;
        return a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class CustomSet extends TimeCycleSplineSet {

        /* renamed from: l */
        public String f2040l;

        /* renamed from: m */
        public SparseArray<ConstraintAttribute> f2041m;

        /* renamed from: n */
        public SparseArray<float[]> f2042n = new SparseArray<>();

        /* renamed from: o */
        public float[] f2043o;

        /* renamed from: p */
        public float[] f2044p;

        public CustomSet(String str, SparseArray<ConstraintAttribute> sparseArray) {
            this.f2040l = str.split(",")[1];
            this.f2041m = sparseArray;
        }

        @Override // androidx.constraintlayout.motion.widget.TimeCycleSplineSet
        /* renamed from: a */
        public void mo40976a(int i) {
            int size = this.f2041m.size();
            int c = this.f2041m.valueAt(0).m40545c();
            double[] dArr = new double[size];
            int i2 = c + 2;
            this.f2043o = new float[i2];
            this.f2044p = new float[c];
            double[][] dArr2 = (double[][]) Array.newInstance(double.class, size, i2);
            for (int i3 = 0; i3 < size; i3++) {
                int keyAt = this.f2041m.keyAt(i3);
                float[] valueAt = this.f2042n.valueAt(i3);
                dArr[i3] = keyAt * 0.01d;
                this.f2041m.valueAt(i3).m40547a(this.f2043o);
                int i4 = 0;
                while (true) {
                    float[] fArr = this.f2043o;
                    if (i4 < fArr.length) {
                        dArr2[i3][i4] = fArr[i4];
                        i4++;
                    }
                }
                dArr2[i3][c] = valueAt[0];
                dArr2[i3][c + 1] = valueAt[1];
            }
            this.f2030b = CurveFit.m41396a(i, dArr, dArr2);
        }

        @Override // androidx.constraintlayout.motion.widget.TimeCycleSplineSet
        /* renamed from: a */
        public void mo40975a(int i, float f, float f2, int i2, float f3) {
            throw new RuntimeException("don't call for custom attribute call setPoint(pos, ConstraintAttribute,...)");
        }

        /* renamed from: a */
        public void m40974a(int i, ConstraintAttribute constraintAttribute, float f, int i2, float f2) {
            this.f2041m.append(i, constraintAttribute);
            this.f2042n.append(i, new float[]{f, f2});
            this.f2031c = Math.max(this.f2031c, i2);
        }

        @Override // androidx.constraintlayout.motion.widget.TimeCycleSplineSet
        /* renamed from: a */
        public boolean mo40969a(View view, float f, long j, KeyCache keyCache) {
            this.f2030b.mo41385a(f, this.f2043o);
            float[] fArr = this.f2043o;
            float f2 = fArr[fArr.length - 2];
            float f3 = fArr[fArr.length - 1];
            this.f2039k = (float) ((this.f2039k + (((j - this.f2038j) * 1.0E-9d) * f2)) % 1.0d);
            this.f2038j = j;
            float a = m40982a(this.f2039k);
            this.f2037i = false;
            for (int i = 0; i < this.f2044p.length; i++) {
                this.f2037i |= ((double) this.f2043o[i]) != 0.0d;
                this.f2044p[i] = (this.f2043o[i] * a) + f3;
            }
            this.f2041m.valueAt(0).m40550a(view, this.f2044p);
            if (f2 != 0.0f) {
                this.f2037i = true;
            }
            return this.f2037i;
        }
    }

    /* renamed from: a */
    public float m40982a(float f) {
        float abs;
        switch (this.f2031c) {
            case 1:
                return Math.signum(f * f2029a);
            case 2:
                abs = Math.abs(f);
                break;
            case 3:
                return (((f * 2.0f) + 1.0f) % 2.0f) - 1.0f;
            case 4:
                abs = ((f * 2.0f) + 1.0f) % 2.0f;
                break;
            case 5:
                return (float) Math.cos(f * f2029a);
            case 6:
                float abs2 = 1.0f - Math.abs(((f * 4.0f) % 4.0f) - 2.0f);
                abs = abs2 * abs2;
                break;
            default:
                return (float) Math.sin(f * f2029a);
        }
        return 1.0f - abs;
    }

    /* renamed from: a */
    public static TimeCycleSplineSet m40977a(String str, SparseArray<ConstraintAttribute> sparseArray) {
        return new CustomSet(str, sparseArray);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: a */
    public static TimeCycleSplineSet m40978a(String str, long j) {
        char c;
        TimeCycleSplineSet timeCycleSplineSet;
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
                if (str.equals("progress")) {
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
                timeCycleSplineSet = new AlphaSet();
                break;
            case 1:
                timeCycleSplineSet = new ElevationSet();
                break;
            case 2:
                timeCycleSplineSet = new RotationSet();
                break;
            case 3:
                timeCycleSplineSet = new RotationXset();
                break;
            case 4:
                timeCycleSplineSet = new RotationYset();
                break;
            case 5:
                timeCycleSplineSet = new PathRotate();
                break;
            case 6:
                timeCycleSplineSet = new ScaleXset();
                break;
            case 7:
                timeCycleSplineSet = new ScaleYset();
                break;
            case '\b':
                timeCycleSplineSet = new TranslationXset();
                break;
            case '\t':
                timeCycleSplineSet = new TranslationYset();
                break;
            case '\n':
                timeCycleSplineSet = new TranslationZset();
                break;
            case 11:
                timeCycleSplineSet = new ProgressSet();
                break;
            default:
                return null;
        }
        timeCycleSplineSet.m40980a(j);
        return timeCycleSplineSet;
    }

    /* renamed from: a */
    public void m40980a(long j) {
        this.f2038j = j;
    }

    /* renamed from: a */
    public void mo40975a(int i, float f, float f2, int i2, float f3) {
        int[] iArr = this.f2032d;
        int i3 = this.f2034f;
        iArr[i3] = i;
        float[][] fArr = this.f2033e;
        fArr[i3][0] = f;
        fArr[i3][1] = f2;
        fArr[i3][2] = f3;
        this.f2031c = Math.max(this.f2031c, i2);
        this.f2034f++;
    }

    /* renamed from: a */
    public void mo40976a(int i) {
        int i2 = this.f2034f;
        if (i2 == 0) {
            Log.e("SplineSet", "Error no points added to " + this.f2035g);
            return;
        }
        Sort.m40972a(this.f2032d, this.f2033e, 0, i2 - 1);
        int i3 = 1;
        int i4 = 0;
        while (true) {
            int[] iArr = this.f2032d;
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
        for (int i6 = 0; i6 < this.f2034f; i6++) {
            if (i6 > 0) {
                int[] iArr2 = this.f2032d;
                if (iArr2[i6] == iArr2[i6 - 1]) {
                }
            }
            dArr[i5] = this.f2032d[i6] * 0.01d;
            double[] dArr3 = dArr2[i5];
            float[][] fArr = this.f2033e;
            dArr3[0] = fArr[i6][0];
            dArr2[i5][1] = fArr[i6][1];
            dArr2[i5][2] = fArr[i6][2];
            i5++;
        }
        this.f2030b = CurveFit.m41396a(i, dArr, dArr2);
    }
}
