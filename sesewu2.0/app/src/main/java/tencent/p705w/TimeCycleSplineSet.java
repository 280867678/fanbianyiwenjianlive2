package tencent.p705w;

import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import androidx.constraintlayout.motion.widget.MotionLayout;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.text.DecimalFormat;
import java.util.Arrays;
import java.util.HashMap;
import tencent.p020a0.ConstraintAttribute;
import tencent.p583s1.outline;
import tencent.p674v.CurveFit;

/* renamed from: tencent.w.r */
/* loaded from: classes.dex */
public abstract class TimeCycleSplineSet {

    /* renamed from: a */
    public CurveFit f23054a;

    /* renamed from: e */
    public int f23058e;

    /* renamed from: f */
    public String f23059f;

    /* renamed from: i */
    public long f23062i;

    /* renamed from: b */
    public int f23055b = 0;

    /* renamed from: c */
    public int[] f23056c = new int[10];

    /* renamed from: d */
    public float[][] f23057d = (float[][]) Array.newInstance(float.class, 10, 3);

    /* renamed from: g */
    public float[] f23060g = new float[3];

    /* renamed from: h */
    public boolean f23061h = false;

    /* renamed from: j */
    public float f23063j = Float.NaN;

    /* compiled from: TimeCycleSplineSet.java */
    /* renamed from: tencent.w.r$a */
    /* loaded from: classes.dex */
    public static class C6019a extends TimeCycleSplineSet {
        @Override // tencent.p705w.TimeCycleSplineSet
        /* renamed from: d */
        public boolean mo1983d(View view, float f, long j, KeyCache dVar) {
            view.setAlpha(m1986b(f, j, view, dVar));
            return this.f23061h;
        }
    }

    /* compiled from: TimeCycleSplineSet.java */
    /* renamed from: tencent.w.r$b */
    /* loaded from: classes.dex */
    public static class C6020b extends TimeCycleSplineSet {

        /* renamed from: k */
        public SparseArray<ConstraintAttribute> f23064k;

        /* renamed from: l */
        public SparseArray<float[]> f23065l = new SparseArray<>();

        /* renamed from: m */
        public float[] f23066m;

        /* renamed from: n */
        public float[] f23067n;

        public C6020b(String str, SparseArray<ConstraintAttribute> sparseArray) {
            String str2 = str.split(",")[1];
            this.f23064k = sparseArray;
        }

        @Override // tencent.p705w.TimeCycleSplineSet
        /* renamed from: c */
        public void mo1985c(int i, float f, float f2, int i2, float f3) {
            throw new RuntimeException("don't call for custom attribute call setPoint(pos, ConstraintAttribute,...)");
        }

        @Override // tencent.p705w.TimeCycleSplineSet
        /* renamed from: d */
        public boolean mo1983d(View view, float f, long j, KeyCache dVar) {
            this.f23054a.mo2969d(f, this.f23066m);
            float[] fArr = this.f23066m;
            float f2 = fArr[fArr.length - 2];
            float f3 = fArr[fArr.length - 1];
            float f4 = (float) (((((j - this.f23062i) * 1.0E-9d) * f2) + this.f23063j) % 1.0d);
            this.f23063j = f4;
            this.f23062i = j;
            float a = m1987a(f4);
            this.f23061h = false;
            int i = 0;
            while (true) {
                float[] fArr2 = this.f23067n;
                if (i >= fArr2.length) {
                    break;
                }
                boolean z = this.f23061h;
                float[] fArr3 = this.f23066m;
                this.f23061h = z | (((double) fArr3[i]) != 0.0d);
                fArr2[i] = (fArr3[i] * a) + f3;
                i++;
            }
            this.f23064k.valueAt(0).m9953g(view, this.f23067n);
            if (f2 != 0.0f) {
                this.f23061h = true;
            }
            return this.f23061h;
        }

        @Override // tencent.p705w.TimeCycleSplineSet
        /* renamed from: e */
        public void mo1984e(int i) {
            float[] fArr;
            int size = this.f23064k.size();
            int d = this.f23064k.valueAt(0).m9956d();
            double[] dArr = new double[size];
            int i2 = d + 2;
            this.f23066m = new float[i2];
            this.f23067n = new float[d];
            double[][] dArr2 = (double[][]) Array.newInstance(double.class, size, i2);
            for (int i3 = 0; i3 < size; i3++) {
                int keyAt = this.f23064k.keyAt(i3);
                float[] valueAt = this.f23065l.valueAt(i3);
                dArr[i3] = keyAt * 0.01d;
                this.f23064k.valueAt(i3).m9957c(this.f23066m);
                int i4 = 0;
                while (true) {
                    if (i4 < this.f23066m.length) {
                        dArr2[i3][i4] = fArr[i4];
                        i4++;
                    }
                }
                dArr2[i3][d] = valueAt[0];
                dArr2[i3][d + 1] = valueAt[1];
            }
            this.f23054a = CurveFit.m2977a(i, dArr, dArr2);
        }
    }

    /* compiled from: TimeCycleSplineSet.java */
    /* renamed from: tencent.w.r$c */
    /* loaded from: classes.dex */
    public static class C6021c extends TimeCycleSplineSet {
        @Override // tencent.p705w.TimeCycleSplineSet
        /* renamed from: d */
        public boolean mo1983d(View view, float f, long j, KeyCache dVar) {
            view.setElevation(m1986b(f, j, view, dVar));
            return this.f23061h;
        }
    }

    /* compiled from: TimeCycleSplineSet.java */
    /* renamed from: tencent.w.r$d */
    /* loaded from: classes.dex */
    public static class C6022d extends TimeCycleSplineSet {
        @Override // tencent.p705w.TimeCycleSplineSet
        /* renamed from: d */
        public boolean mo1983d(View view, float f, long j, KeyCache dVar) {
            return this.f23061h;
        }
    }

    /* compiled from: TimeCycleSplineSet.java */
    /* renamed from: tencent.w.r$e */
    /* loaded from: classes.dex */
    public static class C6023e extends TimeCycleSplineSet {

        /* renamed from: k */
        public boolean f23068k = false;

        @Override // tencent.p705w.TimeCycleSplineSet
        /* renamed from: d */
        public boolean mo1983d(View view, float f, long j, KeyCache dVar) {
            if (view instanceof MotionLayout) {
                ((MotionLayout) view).setProgress(m1986b(f, j, view, dVar));
            } else if (this.f23068k) {
                return false;
            } else {
                Method method = null;
                try {
                    method = view.getClass().getMethod("setProgress", Float.TYPE);
                } catch (NoSuchMethodException unused) {
                    this.f23068k = true;
                }
                Method method2 = method;
                if (method2 != null) {
                    try {
                        method2.invoke(view, Float.valueOf(m1986b(f, j, view, dVar)));
                    } catch (IllegalAccessException e) {
                        Log.e("SplineSet", "unable to setProgress", e);
                    } catch (InvocationTargetException e2) {
                        Log.e("SplineSet", "unable to setProgress", e2);
                    }
                }
            }
            return this.f23061h;
        }
    }

    /* compiled from: TimeCycleSplineSet.java */
    /* renamed from: tencent.w.r$f */
    /* loaded from: classes.dex */
    public static class C6024f extends TimeCycleSplineSet {
        @Override // tencent.p705w.TimeCycleSplineSet
        /* renamed from: d */
        public boolean mo1983d(View view, float f, long j, KeyCache dVar) {
            view.setRotation(m1986b(f, j, view, dVar));
            return this.f23061h;
        }
    }

    /* compiled from: TimeCycleSplineSet.java */
    /* renamed from: tencent.w.r$g */
    /* loaded from: classes.dex */
    public static class C6025g extends TimeCycleSplineSet {
        @Override // tencent.p705w.TimeCycleSplineSet
        /* renamed from: d */
        public boolean mo1983d(View view, float f, long j, KeyCache dVar) {
            view.setRotationX(m1986b(f, j, view, dVar));
            return this.f23061h;
        }
    }

    /* compiled from: TimeCycleSplineSet.java */
    /* renamed from: tencent.w.r$h */
    /* loaded from: classes.dex */
    public static class C6026h extends TimeCycleSplineSet {
        @Override // tencent.p705w.TimeCycleSplineSet
        /* renamed from: d */
        public boolean mo1983d(View view, float f, long j, KeyCache dVar) {
            view.setRotationY(m1986b(f, j, view, dVar));
            return this.f23061h;
        }
    }

    /* compiled from: TimeCycleSplineSet.java */
    /* renamed from: tencent.w.r$i */
    /* loaded from: classes.dex */
    public static class C6027i extends TimeCycleSplineSet {
        @Override // tencent.p705w.TimeCycleSplineSet
        /* renamed from: d */
        public boolean mo1983d(View view, float f, long j, KeyCache dVar) {
            view.setScaleX(m1986b(f, j, view, dVar));
            return this.f23061h;
        }
    }

    /* compiled from: TimeCycleSplineSet.java */
    /* renamed from: tencent.w.r$j */
    /* loaded from: classes.dex */
    public static class C6028j extends TimeCycleSplineSet {
        @Override // tencent.p705w.TimeCycleSplineSet
        /* renamed from: d */
        public boolean mo1983d(View view, float f, long j, KeyCache dVar) {
            view.setScaleY(m1986b(f, j, view, dVar));
            return this.f23061h;
        }
    }

    /* compiled from: TimeCycleSplineSet.java */
    /* renamed from: tencent.w.r$k */
    /* loaded from: classes.dex */
    public static class C6029k extends TimeCycleSplineSet {
        @Override // tencent.p705w.TimeCycleSplineSet
        /* renamed from: d */
        public boolean mo1983d(View view, float f, long j, KeyCache dVar) {
            view.setTranslationX(m1986b(f, j, view, dVar));
            return this.f23061h;
        }
    }

    /* compiled from: TimeCycleSplineSet.java */
    /* renamed from: tencent.w.r$l */
    /* loaded from: classes.dex */
    public static class C6030l extends TimeCycleSplineSet {
        @Override // tencent.p705w.TimeCycleSplineSet
        /* renamed from: d */
        public boolean mo1983d(View view, float f, long j, KeyCache dVar) {
            view.setTranslationY(m1986b(f, j, view, dVar));
            return this.f23061h;
        }
    }

    /* compiled from: TimeCycleSplineSet.java */
    /* renamed from: tencent.w.r$m */
    /* loaded from: classes.dex */
    public static class C6031m extends TimeCycleSplineSet {
        @Override // tencent.p705w.TimeCycleSplineSet
        /* renamed from: d */
        public boolean mo1983d(View view, float f, long j, KeyCache dVar) {
            view.setTranslationZ(m1986b(f, j, view, dVar));
            return this.f23061h;
        }
    }

    /* renamed from: a */
    public float m1987a(float f) {
        float abs;
        switch (this.f23055b) {
            case 1:
                return Math.signum(f * 6.2831855f);
            case 2:
                abs = Math.abs(f);
                break;
            case 3:
                return (((f * 2.0f) + 1.0f) % 2.0f) - 1.0f;
            case 4:
                abs = ((f * 2.0f) + 1.0f) % 2.0f;
                break;
            case 5:
                return (float) Math.cos(f * 6.2831855f);
            case 6:
                float abs2 = 1.0f - Math.abs(((f * 4.0f) % 4.0f) - 2.0f);
                abs = abs2 * abs2;
                break;
            default:
                return (float) Math.sin(f * 6.2831855f);
        }
        return 1.0f - abs;
    }

    /* renamed from: b */
    public float m1986b(float f, long j, View view, KeyCache dVar) {
        this.f23054a.mo2969d(f, this.f23060g);
        float[] fArr = this.f23060g;
        boolean z = true;
        float f2 = fArr[1];
        int i = (f2 > 0.0f ? 1 : (f2 == 0.0f ? 0 : -1));
        if (i == 0) {
            this.f23061h = false;
            return fArr[2];
        }
        if (Float.isNaN(this.f23063j)) {
            String str = this.f23059f;
            float f3 = Float.NaN;
            if (dVar.f22860a.containsKey(view)) {
                HashMap<String, float[]> hashMap = dVar.f22860a.get(view);
                if (hashMap.containsKey(str)) {
                    float[] fArr2 = hashMap.get(str);
                    if (fArr2.length > 0) {
                        f3 = fArr2[0];
                    }
                }
            }
            this.f23063j = f3;
            if (Float.isNaN(f3)) {
                this.f23063j = 0.0f;
            }
        }
        float f4 = (float) (((((j - this.f23062i) * 1.0E-9d) * f2) + this.f23063j) % 1.0d);
        this.f23063j = f4;
        String str2 = this.f23059f;
        if (!dVar.f22860a.containsKey(view)) {
            HashMap<String, float[]> hashMap2 = new HashMap<>();
            hashMap2.put(str2, new float[]{f4});
            dVar.f22860a.put(view, hashMap2);
        } else {
            HashMap<String, float[]> hashMap3 = dVar.f22860a.get(view);
            if (!hashMap3.containsKey(str2)) {
                hashMap3.put(str2, new float[]{f4});
                dVar.f22860a.put(view, hashMap3);
            } else {
                float[] fArr3 = hashMap3.get(str2);
                if (fArr3.length <= 0) {
                    fArr3 = Arrays.copyOf(fArr3, 1);
                }
                fArr3[0] = f4;
                hashMap3.put(str2, fArr3);
            }
        }
        this.f23062i = j;
        float f5 = this.f23060g[0];
        float a = (m1987a(this.f23063j) * f5) + this.f23060g[2];
        if (f5 == 0.0f && i == 0) {
            z = false;
        }
        this.f23061h = z;
        return a;
    }

    /* renamed from: c */
    public void mo1985c(int i, float f, float f2, int i2, float f3) {
        int[] iArr = this.f23056c;
        int i3 = this.f23058e;
        iArr[i3] = i;
        float[][] fArr = this.f23057d;
        fArr[i3][0] = f;
        fArr[i3][1] = f2;
        fArr[i3][2] = f3;
        this.f23055b = Math.max(this.f23055b, i2);
        this.f23058e++;
    }

    /* renamed from: d */
    public abstract boolean mo1983d(View view, float f, long j, KeyCache dVar);

    /* renamed from: e */
    public void mo1984e(int i) {
        int i2 = this.f23058e;
        if (i2 == 0) {
            StringBuilder T = outline.m3646T("Error no points added to ");
            T.append(this.f23059f);
            Log.e("SplineSet", T.toString());
            return;
        }
        int[] iArr = this.f23056c;
        float[][] fArr = this.f23057d;
        int[] iArr2 = new int[iArr.length + 10];
        iArr2[0] = i2 - 1;
        iArr2[1] = 0;
        int i3 = 2;
        while (i3 > 0) {
            int i4 = i3 - 1;
            int i5 = iArr2[i4];
            i3 = i4 - 1;
            int i6 = iArr2[i3];
            if (i5 < i6) {
                int i7 = iArr[i6];
                int i8 = i5;
                int i9 = i8;
                while (i8 < i6) {
                    if (iArr[i8] <= i7) {
                        int i10 = iArr[i9];
                        iArr[i9] = iArr[i8];
                        iArr[i8] = i10;
                        float[] fArr2 = fArr[i9];
                        fArr[i9] = fArr[i8];
                        fArr[i8] = fArr2;
                        i9++;
                    }
                    i8++;
                }
                int i11 = iArr[i9];
                iArr[i9] = iArr[i6];
                iArr[i6] = i11;
                float[] fArr3 = fArr[i9];
                fArr[i9] = fArr[i6];
                fArr[i6] = fArr3;
                int i12 = i3 + 1;
                iArr2[i3] = i9 - 1;
                int i13 = i12 + 1;
                iArr2[i12] = i5;
                int i14 = i13 + 1;
                iArr2[i13] = i6;
                i3 = i14 + 1;
                iArr2[i14] = i9 + 1;
            }
        }
        int i15 = 1;
        int i16 = 0;
        while (true) {
            int[] iArr3 = this.f23056c;
            if (i15 >= iArr3.length) {
                break;
            }
            if (iArr3[i15] != iArr3[i15 - 1]) {
                i16++;
            }
            i15++;
        }
        if (i16 == 0) {
            i16 = 1;
        }
        double[] dArr = new double[i16];
        double[][] dArr2 = (double[][]) Array.newInstance(double.class, i16, 3);
        int i17 = 0;
        for (int i18 = 0; i18 < this.f23058e; i18++) {
            if (i18 > 0) {
                int[] iArr4 = this.f23056c;
                if (iArr4[i18] == iArr4[i18 - 1]) {
                }
            }
            dArr[i17] = this.f23056c[i18] * 0.01d;
            double[] dArr3 = dArr2[i17];
            float[][] fArr4 = this.f23057d;
            dArr3[0] = fArr4[i18][0];
            dArr2[i17][1] = fArr4[i18][1];
            dArr2[i17][2] = fArr4[i18][2];
            i17++;
        }
        this.f23054a = CurveFit.m2977a(i, dArr, dArr2);
    }

    public String toString() {
        String str = this.f23059f;
        DecimalFormat decimalFormat = new DecimalFormat("##.##");
        for (int i = 0; i < this.f23058e; i++) {
            StringBuilder V = outline.m3644V(str, "[");
            V.append(this.f23056c[i]);
            V.append(" , ");
            V.append(decimalFormat.format(this.f23057d[i]));
            V.append("] ");
            str = V.toString();
        }
        return str;
    }
}
