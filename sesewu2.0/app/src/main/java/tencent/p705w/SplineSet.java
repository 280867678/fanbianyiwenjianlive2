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
import tencent.p020a0.ConstraintAttribute;
import tencent.p583s1.outline;
import tencent.p674v.CurveFit;

/* renamed from: tencent.w.q */
/* loaded from: classes.dex */
public abstract class SplineSet {

    /* renamed from: a */
    public CurveFit f23046a;

    /* renamed from: b */
    public int[] f23047b = new int[10];

    /* renamed from: c */
    public float[] f23048c = new float[10];

    /* renamed from: d */
    public int f23049d;

    /* renamed from: e */
    public String f23050e;

    /* compiled from: SplineSet.java */
    /* renamed from: tencent.w.q$a */
    /* loaded from: classes.dex */
    public static class C6004a extends SplineSet {
        @Override // tencent.p705w.SplineSet
        /* renamed from: c */
        public void mo1988c(View view, float f) {
            view.setAlpha((float) this.f23046a.mo2971b(f, 0));
        }
    }

    /* compiled from: SplineSet.java */
    /* renamed from: tencent.w.q$b */
    /* loaded from: classes.dex */
    public static class C6005b extends SplineSet {

        /* renamed from: f */
        public SparseArray<ConstraintAttribute> f23051f;

        /* renamed from: g */
        public float[] f23052g;

        public C6005b(String str, SparseArray<ConstraintAttribute> sparseArray) {
            String str2 = str.split(",")[1];
            this.f23051f = sparseArray;
        }

        @Override // tencent.p705w.SplineSet
        /* renamed from: b */
        public void mo1990b(int i, float f) {
            throw new RuntimeException("don't call for custom attribute call setPoint(pos, ConstraintAttribute)");
        }

        @Override // tencent.p705w.SplineSet
        /* renamed from: c */
        public void mo1988c(View view, float f) {
            this.f23046a.mo2969d(f, this.f23052g);
            this.f23051f.valueAt(0).m9953g(view, this.f23052g);
        }

        @Override // tencent.p705w.SplineSet
        /* renamed from: d */
        public void mo1989d(int i) {
            float[] fArr;
            int size = this.f23051f.size();
            int d = this.f23051f.valueAt(0).m9956d();
            double[] dArr = new double[size];
            this.f23052g = new float[d];
            double[][] dArr2 = (double[][]) Array.newInstance(double.class, size, d);
            for (int i2 = 0; i2 < size; i2++) {
                dArr[i2] = this.f23051f.keyAt(i2) * 0.01d;
                this.f23051f.valueAt(i2).m9957c(this.f23052g);
                int i3 = 0;
                while (true) {
                    if (i3 < this.f23052g.length) {
                        dArr2[i2][i3] = fArr[i3];
                        i3++;
                    }
                }
            }
            this.f23046a = CurveFit.m2977a(i, dArr, dArr2);
        }
    }

    /* compiled from: SplineSet.java */
    /* renamed from: tencent.w.q$c */
    /* loaded from: classes.dex */
    public static class C6006c extends SplineSet {
        @Override // tencent.p705w.SplineSet
        /* renamed from: c */
        public void mo1988c(View view, float f) {
            view.setElevation((float) this.f23046a.mo2971b(f, 0));
        }
    }

    /* compiled from: SplineSet.java */
    /* renamed from: tencent.w.q$d */
    /* loaded from: classes.dex */
    public static class C6007d extends SplineSet {
        @Override // tencent.p705w.SplineSet
        /* renamed from: c */
        public void mo1988c(View view, float f) {
        }
    }

    /* compiled from: SplineSet.java */
    /* renamed from: tencent.w.q$e */
    /* loaded from: classes.dex */
    public static class C6008e extends SplineSet {
        @Override // tencent.p705w.SplineSet
        /* renamed from: c */
        public void mo1988c(View view, float f) {
            view.setPivotX((float) this.f23046a.mo2971b(f, 0));
        }
    }

    /* compiled from: SplineSet.java */
    /* renamed from: tencent.w.q$f */
    /* loaded from: classes.dex */
    public static class C6009f extends SplineSet {
        @Override // tencent.p705w.SplineSet
        /* renamed from: c */
        public void mo1988c(View view, float f) {
            view.setPivotY((float) this.f23046a.mo2971b(f, 0));
        }
    }

    /* compiled from: SplineSet.java */
    /* renamed from: tencent.w.q$g */
    /* loaded from: classes.dex */
    public static class C6010g extends SplineSet {

        /* renamed from: f */
        public boolean f23053f = false;

        @Override // tencent.p705w.SplineSet
        /* renamed from: c */
        public void mo1988c(View view, float f) {
            if (view instanceof MotionLayout) {
                ((MotionLayout) view).setProgress((float) this.f23046a.mo2971b(f, 0));
            } else if (!this.f23053f) {
                Method method = null;
                try {
                    method = view.getClass().getMethod("setProgress", Float.TYPE);
                } catch (NoSuchMethodException unused) {
                    this.f23053f = true;
                }
                if (method != null) {
                    try {
                        method.invoke(view, Float.valueOf((float) this.f23046a.mo2971b(f, 0)));
                    } catch (IllegalAccessException e) {
                        Log.e("SplineSet", "unable to setProgress", e);
                    } catch (InvocationTargetException e2) {
                        Log.e("SplineSet", "unable to setProgress", e2);
                    }
                }
            }
        }
    }

    /* compiled from: SplineSet.java */
    /* renamed from: tencent.w.q$h */
    /* loaded from: classes.dex */
    public static class C6011h extends SplineSet {
        @Override // tencent.p705w.SplineSet
        /* renamed from: c */
        public void mo1988c(View view, float f) {
            view.setRotation((float) this.f23046a.mo2971b(f, 0));
        }
    }

    /* compiled from: SplineSet.java */
    /* renamed from: tencent.w.q$i */
    /* loaded from: classes.dex */
    public static class C6012i extends SplineSet {
        @Override // tencent.p705w.SplineSet
        /* renamed from: c */
        public void mo1988c(View view, float f) {
            view.setRotationX((float) this.f23046a.mo2971b(f, 0));
        }
    }

    /* compiled from: SplineSet.java */
    /* renamed from: tencent.w.q$j */
    /* loaded from: classes.dex */
    public static class C6013j extends SplineSet {
        @Override // tencent.p705w.SplineSet
        /* renamed from: c */
        public void mo1988c(View view, float f) {
            view.setRotationY((float) this.f23046a.mo2971b(f, 0));
        }
    }

    /* compiled from: SplineSet.java */
    /* renamed from: tencent.w.q$k */
    /* loaded from: classes.dex */
    public static class C6014k extends SplineSet {
        @Override // tencent.p705w.SplineSet
        /* renamed from: c */
        public void mo1988c(View view, float f) {
            view.setScaleX((float) this.f23046a.mo2971b(f, 0));
        }
    }

    /* compiled from: SplineSet.java */
    /* renamed from: tencent.w.q$l */
    /* loaded from: classes.dex */
    public static class C6015l extends SplineSet {
        @Override // tencent.p705w.SplineSet
        /* renamed from: c */
        public void mo1988c(View view, float f) {
            view.setScaleY((float) this.f23046a.mo2971b(f, 0));
        }
    }

    /* compiled from: SplineSet.java */
    /* renamed from: tencent.w.q$m */
    /* loaded from: classes.dex */
    public static class C6016m extends SplineSet {
        @Override // tencent.p705w.SplineSet
        /* renamed from: c */
        public void mo1988c(View view, float f) {
            view.setTranslationX((float) this.f23046a.mo2971b(f, 0));
        }
    }

    /* compiled from: SplineSet.java */
    /* renamed from: tencent.w.q$n */
    /* loaded from: classes.dex */
    public static class C6017n extends SplineSet {
        @Override // tencent.p705w.SplineSet
        /* renamed from: c */
        public void mo1988c(View view, float f) {
            view.setTranslationY((float) this.f23046a.mo2971b(f, 0));
        }
    }

    /* compiled from: SplineSet.java */
    /* renamed from: tencent.w.q$o */
    /* loaded from: classes.dex */
    public static class C6018o extends SplineSet {
        @Override // tencent.p705w.SplineSet
        /* renamed from: c */
        public void mo1988c(View view, float f) {
            view.setTranslationZ((float) this.f23046a.mo2971b(f, 0));
        }
    }

    /* renamed from: a */
    public float m1991a(float f) {
        return (float) this.f23046a.mo2971b(f, 0);
    }

    /* renamed from: b */
    public void mo1990b(int i, float f) {
        int[] iArr = this.f23047b;
        if (iArr.length < this.f23049d + 1) {
            this.f23047b = Arrays.copyOf(iArr, iArr.length * 2);
            float[] fArr = this.f23048c;
            this.f23048c = Arrays.copyOf(fArr, fArr.length * 2);
        }
        int[] iArr2 = this.f23047b;
        int i2 = this.f23049d;
        iArr2[i2] = i;
        this.f23048c[i2] = f;
        this.f23049d = i2 + 1;
    }

    /* renamed from: c */
    public abstract void mo1988c(View view, float f);

    /* renamed from: d */
    public void mo1989d(int i) {
        int i2 = this.f23049d;
        if (i2 != 0) {
            int[] iArr = this.f23047b;
            float[] fArr = this.f23048c;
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
                            float f = fArr[i9];
                            fArr[i9] = fArr[i8];
                            fArr[i8] = f;
                            i9++;
                        }
                        i8++;
                    }
                    int i11 = iArr[i9];
                    iArr[i9] = iArr[i6];
                    iArr[i6] = i11;
                    float f2 = fArr[i9];
                    fArr[i9] = fArr[i6];
                    fArr[i6] = f2;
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
            for (int i16 = 1; i16 < this.f23049d; i16++) {
                int[] iArr3 = this.f23047b;
                if (iArr3[i16 - 1] != iArr3[i16]) {
                    i15++;
                }
            }
            double[] dArr = new double[i15];
            double[][] dArr2 = (double[][]) Array.newInstance(double.class, i15, 1);
            int i17 = 0;
            for (int i18 = 0; i18 < this.f23049d; i18++) {
                if (i18 > 0) {
                    int[] iArr4 = this.f23047b;
                    if (iArr4[i18] == iArr4[i18 - 1]) {
                    }
                }
                dArr[i17] = this.f23047b[i18] * 0.01d;
                dArr2[i17][0] = this.f23048c[i18];
                i17++;
            }
            this.f23046a = CurveFit.m2977a(i, dArr, dArr2);
        }
    }

    public String toString() {
        String str = this.f23050e;
        DecimalFormat decimalFormat = new DecimalFormat("##.##");
        for (int i = 0; i < this.f23049d; i++) {
            StringBuilder V = outline.m3644V(str, "[");
            V.append(this.f23047b[i]);
            V.append(" , ");
            V.append(decimalFormat.format(this.f23048c[i]));
            V.append("] ");
            str = V.toString();
        }
        return str;
    }
}
