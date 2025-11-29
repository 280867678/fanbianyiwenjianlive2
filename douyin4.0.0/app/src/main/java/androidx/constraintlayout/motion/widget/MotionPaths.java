package androidx.constraintlayout.motion.widget;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.constraintlayout.motion.p016a.Easing;
import androidx.constraintlayout.widget.ConstraintAttribute;
import androidx.constraintlayout.widget.ConstraintSet;
import java.util.Arrays;
import java.util.LinkedHashMap;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: androidx.constraintlayout.motion.widget.r */
/* loaded from: classes.dex */
public class MotionPaths implements Comparable<MotionPaths> {

    /* renamed from: a */
    public static final String f2522a = "MotionPaths";

    /* renamed from: b */
    public static final boolean f2523b = false;

    /* renamed from: c */
    public static final boolean f2524c = false;

    /* renamed from: d */
    static final int f2525d = 0;

    /* renamed from: e */
    static final int f2526e = 1;

    /* renamed from: f */
    static final int f2527f = 2;

    /* renamed from: g */
    static final int f2528g = 3;

    /* renamed from: h */
    static final int f2529h = 4;

    /* renamed from: i */
    static final int f2530i = 5;

    /* renamed from: j */
    static final int f2531j = 1;

    /* renamed from: k */
    static final int f2532k = 2;

    /* renamed from: l */
    static final int f2533l = 3;

    /* renamed from: m */
    static String[] f2534m = {"position", "x", "y", "width", "height", "pathRotate"};

    /* renamed from: A */
    double[] f2535A;

    /* renamed from: B */
    double[] f2536B;

    /* renamed from: n */
    Easing f2537n;

    /* renamed from: o */
    int f2538o;

    /* renamed from: p */
    float f2539p;

    /* renamed from: q */
    float f2540q;

    /* renamed from: r */
    float f2541r;

    /* renamed from: s */
    float f2542s;

    /* renamed from: t */
    float f2543t;

    /* renamed from: u */
    float f2544u;

    /* renamed from: v */
    float f2545v;

    /* renamed from: w */
    float f2546w;

    /* renamed from: x */
    int f2547x;

    /* renamed from: y */
    LinkedHashMap<String, ConstraintAttribute> f2548y;

    /* renamed from: z */
    int f2549z;

    /* renamed from: a */
    private static final float m41647a(float f, float f2, float f3, float f4, float f5, float f6) {
        return (((f5 - f3) * f2) - ((f6 - f4) * f)) + f3;
    }

    /* renamed from: b */
    private static final float m41635b(float f, float f2, float f3, float f4, float f5, float f6) {
        return ((f5 - f3) * f) + ((f6 - f4) * f2) + f4;
    }

    public MotionPaths() {
        this.f2538o = 0;
        this.f2545v = Float.NaN;
        this.f2546w = Float.NaN;
        this.f2547x = Key.f2195a;
        this.f2548y = new LinkedHashMap<>();
        this.f2549z = 0;
        this.f2535A = new double[18];
        this.f2536B = new double[18];
    }

    /* renamed from: a */
    void m41643a(KeyPosition kVar, MotionPaths rVar, MotionPaths rVar2) {
        float f = kVar.f2214b / 100.0f;
        this.f2539p = f;
        this.f2538o = kVar.f2344B;
        float f2 = Float.isNaN(kVar.f2345C) ? f : kVar.f2345C;
        float f3 = Float.isNaN(kVar.f2346D) ? f : kVar.f2346D;
        float f4 = rVar2.f2543t;
        float f5 = rVar.f2543t;
        float f6 = rVar2.f2544u;
        float f7 = rVar.f2544u;
        this.f2540q = this.f2539p;
        float f8 = rVar.f2541r;
        float f9 = rVar.f2542s;
        float f10 = (rVar2.f2541r + (f4 / 2.0f)) - ((f5 / 2.0f) + f8);
        float f11 = (rVar2.f2542s + (f6 / 2.0f)) - (f9 + (f7 / 2.0f));
        float f12 = (f4 - f5) * f2;
        float f13 = f12 / 2.0f;
        this.f2541r = (int) ((f8 + (f10 * f)) - f13);
        float f14 = (f6 - f7) * f3;
        float f15 = f14 / 2.0f;
        this.f2542s = (int) ((f9 + (f11 * f)) - f15);
        this.f2543t = (int) (f5 + f12);
        this.f2544u = (int) (f7 + f14);
        float f16 = Float.isNaN(kVar.f2347E) ? f : kVar.f2347E;
        float f17 = 0.0f;
        float f18 = Float.isNaN(kVar.f2350H) ? 0.0f : kVar.f2350H;
        if (!Float.isNaN(kVar.f2348F)) {
            f = kVar.f2348F;
        }
        if (!Float.isNaN(kVar.f2349G)) {
            f17 = kVar.f2349G;
        }
        this.f2549z = 2;
        this.f2541r = (int) (((rVar.f2541r + (f16 * f10)) + (f17 * f11)) - f13);
        this.f2542s = (int) (((rVar.f2542s + (f10 * f18)) + (f11 * f)) - f15);
        this.f2537n = Easing.m42070a(kVar.f2354z);
        this.f2547x = kVar.f2343A;
    }

    public MotionPaths(int i, int i2, KeyPosition kVar, MotionPaths rVar, MotionPaths rVar2) {
        this.f2538o = 0;
        this.f2545v = Float.NaN;
        this.f2546w = Float.NaN;
        this.f2547x = Key.f2195a;
        this.f2548y = new LinkedHashMap<>();
        this.f2549z = 0;
        this.f2535A = new double[18];
        this.f2536B = new double[18];
        switch (kVar.f2351L) {
            case 1:
                m41634b(kVar, rVar, rVar2);
                return;
            case 2:
                m41645a(i, i2, kVar, rVar, rVar2);
                return;
            default:
                m41643a(kVar, rVar, rVar2);
                return;
        }
    }

    /* renamed from: a */
    void m41645a(int i, int i2, KeyPosition kVar, MotionPaths rVar, MotionPaths rVar2) {
        float f = kVar.f2214b / 100.0f;
        this.f2539p = f;
        this.f2538o = kVar.f2344B;
        float f2 = Float.isNaN(kVar.f2345C) ? f : kVar.f2345C;
        float f3 = Float.isNaN(kVar.f2346D) ? f : kVar.f2346D;
        float f4 = rVar2.f2543t;
        float f5 = rVar.f2543t;
        float f6 = rVar2.f2544u;
        float f7 = rVar.f2544u;
        this.f2540q = this.f2539p;
        float f8 = rVar.f2541r;
        float f9 = rVar.f2542s;
        float f10 = rVar2.f2541r + (f4 / 2.0f);
        float f11 = rVar2.f2542s + (f6 / 2.0f);
        float f12 = (f4 - f5) * f2;
        this.f2541r = (int) ((f8 + ((f10 - ((f5 / 2.0f) + f8)) * f)) - (f12 / 2.0f));
        float f13 = (f6 - f7) * f3;
        this.f2542s = (int) ((f9 + ((f11 - (f9 + (f7 / 2.0f))) * f)) - (f13 / 2.0f));
        this.f2543t = (int) (f5 + f12);
        this.f2544u = (int) (f7 + f13);
        this.f2549z = 3;
        if (!Float.isNaN(kVar.f2347E)) {
            this.f2541r = (int) (kVar.f2347E * ((int) (i - this.f2543t)));
        }
        if (!Float.isNaN(kVar.f2348F)) {
            this.f2542s = (int) (kVar.f2348F * ((int) (i2 - this.f2544u)));
        }
        this.f2537n = Easing.m42070a(kVar.f2354z);
        this.f2547x = kVar.f2343A;
    }

    /* renamed from: b */
    void m41634b(KeyPosition kVar, MotionPaths rVar, MotionPaths rVar2) {
        float f;
        float f2;
        float f3 = kVar.f2214b / 100.0f;
        this.f2539p = f3;
        this.f2538o = kVar.f2344B;
        float f4 = Float.isNaN(kVar.f2345C) ? f3 : kVar.f2345C;
        float f5 = Float.isNaN(kVar.f2346D) ? f3 : kVar.f2346D;
        float f6 = rVar2.f2543t - rVar.f2543t;
        float f7 = rVar2.f2544u - rVar.f2544u;
        this.f2540q = this.f2539p;
        if (!Float.isNaN(kVar.f2347E)) {
            f3 = kVar.f2347E;
        }
        float f8 = rVar.f2541r;
        float f9 = rVar.f2543t;
        float f10 = rVar.f2542s;
        float f11 = rVar.f2544u;
        float f12 = (rVar2.f2541r + (rVar2.f2543t / 2.0f)) - ((f9 / 2.0f) + f8);
        float f13 = (rVar2.f2542s + (rVar2.f2544u / 2.0f)) - ((f11 / 2.0f) + f10);
        float f14 = f12 * f3;
        float f15 = (f6 * f4) / 2.0f;
        this.f2541r = (int) ((f8 + f14) - f15);
        float f16 = f3 * f13;
        float f17 = (f7 * f5) / 2.0f;
        this.f2542s = (int) ((f10 + f16) - f17);
        this.f2543t = (int) (f9 + f);
        this.f2544u = (int) (f11 + f2);
        float f18 = Float.isNaN(kVar.f2348F) ? 0.0f : kVar.f2348F;
        this.f2549z = 1;
        this.f2541r = (int) ((rVar.f2541r + f14) - f15);
        this.f2542s = (int) ((rVar.f2542s + f16) - f17);
        this.f2541r += (-f13) * f18;
        this.f2542s += f12 * f18;
        this.f2537n = Easing.m42070a(kVar.f2354z);
        this.f2547x = kVar.f2343A;
    }

    /* renamed from: a */
    private boolean m41649a(float f, float f2) {
        return (Float.isNaN(f) || Float.isNaN(f2)) ? Float.isNaN(f) != Float.isNaN(f2) : Math.abs(f - f2) > 1.0E-6f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m41641a(MotionPaths rVar, boolean[] zArr, String[] strArr, boolean z) {
        zArr[0] = zArr[0] | m41649a(this.f2540q, rVar.f2540q);
        zArr[1] = zArr[1] | m41649a(this.f2541r, rVar.f2541r) | z;
        zArr[2] = z | m41649a(this.f2542s, rVar.f2542s) | zArr[2];
        zArr[3] = zArr[3] | m41649a(this.f2543t, rVar.f2543t);
        zArr[4] = m41649a(this.f2544u, rVar.f2544u) | zArr[4];
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m41636a(int[] iArr, double[] dArr, float[] fArr, int i) {
        float f = this.f2541r;
        float f2 = this.f2542s;
        float f3 = this.f2543t;
        float f4 = this.f2544u;
        for (int i2 = 0; i2 < iArr.length; i2++) {
            float f5 = (float) dArr[i2];
            switch (iArr[i2]) {
                case 1:
                    f = f5;
                    break;
                case 2:
                    f2 = f5;
                    break;
                case 3:
                    f3 = f5;
                    break;
                case 4:
                    f4 = f5;
                    break;
            }
        }
        fArr[i] = f + (f3 / 2.0f) + 0.0f;
        fArr[i + 1] = f2 + (f4 / 2.0f) + 0.0f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m41632b(int[] iArr, double[] dArr, float[] fArr, int i) {
        float f = this.f2541r;
        float f2 = this.f2542s;
        float f3 = this.f2543t;
        float f4 = this.f2544u;
        for (int i2 = 0; i2 < iArr.length; i2++) {
            float f5 = (float) dArr[i2];
            switch (iArr[i2]) {
                case 3:
                    f3 = f5;
                    break;
                case 4:
                    f4 = f5;
                    break;
            }
        }
        fArr[i] = f3;
        fArr[i + 1] = f4;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m41644a(View view, int[] iArr, double[] dArr, double[] dArr2, double[] dArr3) {
        float f = this.f2541r;
        float f2 = this.f2542s;
        float f3 = this.f2543t;
        float f4 = this.f2544u;
        if (iArr.length != 0 && this.f2535A.length <= iArr[iArr.length - 1]) {
            int i = iArr[iArr.length - 1] + 1;
            this.f2535A = new double[i];
            this.f2536B = new double[i];
        }
        Arrays.fill(this.f2535A, Double.NaN);
        for (int i2 = 0; i2 < iArr.length; i2++) {
            this.f2535A[iArr[i2]] = dArr[i2];
            this.f2536B[iArr[i2]] = dArr2[i2];
        }
        float f5 = Float.NaN;
        float f6 = f;
        float f7 = f2;
        float f8 = f3;
        float f9 = f4;
        int i3 = 0;
        float f10 = Float.NaN;
        float f11 = 0.0f;
        float f12 = 0.0f;
        float f13 = 0.0f;
        float f14 = 0.0f;
        while (true) {
            double[] dArr4 = this.f2535A;
            if (i3 < dArr4.length) {
                double d = 0.0d;
                if (Double.isNaN(dArr4[i3])) {
                    if (dArr3 == null) {
                        f13 = f13;
                    } else if (dArr3[i3] == 0.0d) {
                        f13 = f13;
                    }
                    i3++;
                }
                if (dArr3 != null) {
                    d = dArr3[i3];
                }
                if (!Double.isNaN(this.f2535A[i3])) {
                    d = this.f2535A[i3] + d;
                }
                float f15 = (float) d;
                f13 = f13;
                float f16 = (float) this.f2536B[i3];
                switch (i3) {
                    case 1:
                        f13 = f13;
                        f6 = f15;
                        f11 = f16;
                        continue;
                        i3++;
                    case 2:
                        f7 = f15;
                        f13 = f16;
                        continue;
                        i3++;
                    case 3:
                        f13 = f13;
                        f8 = f15;
                        f12 = f16;
                        continue;
                        i3++;
                    case 4:
                        f13 = f13;
                        f9 = f15;
                        f14 = f16;
                        continue;
                        i3++;
                    case 5:
                        f13 = f13;
                        f10 = f15;
                        continue;
                        i3++;
                }
                i3++;
            } else {
                if (!Float.isNaN(f10)) {
                    if (Float.isNaN(Float.NaN)) {
                        f5 = 0.0f;
                    }
                    view.setRotation((float) (f5 + f10 + Math.toDegrees(Math.atan2(f13 + (f14 / 2.0f), f11 + (f12 / 2.0f)))));
                } else if (!Float.isNaN(Float.NaN)) {
                    view.setRotation(Float.NaN);
                }
                float f17 = f6 + 0.5f;
                int i4 = (int) f17;
                float f18 = f7 + 0.5f;
                int i5 = (int) f18;
                int i6 = (int) (f17 + f8);
                int i7 = (int) (f18 + f9);
                int i8 = i6 - i4;
                int i9 = i7 - i5;
                if ((i8 == view.getMeasuredWidth() && i9 == view.getMeasuredHeight()) ? false : true) {
                    view.measure(View.MeasureSpec.makeMeasureSpec(i8, 1073741824), View.MeasureSpec.makeMeasureSpec(i9, 1073741824));
                }
                view.layout(i4, i5, i6, i7);
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public void m41631c(int[] iArr, double[] dArr, float[] fArr, int i) {
        float f = this.f2541r;
        float f2 = this.f2542s;
        float f3 = this.f2543t;
        float f4 = this.f2544u;
        for (int i2 = 0; i2 < iArr.length; i2++) {
            float f5 = (float) dArr[i2];
            switch (iArr[i2]) {
                case 1:
                    f = f5;
                    break;
                case 2:
                    f2 = f5;
                    break;
                case 3:
                    f3 = f5;
                    break;
                case 4:
                    f4 = f5;
                    break;
            }
        }
        float f6 = f3 + f;
        float f7 = f4 + f2;
        Float.isNaN(Float.NaN);
        Float.isNaN(Float.NaN);
        int i3 = i + 1;
        fArr[i] = f + 0.0f;
        int i4 = i3 + 1;
        fArr[i3] = f2 + 0.0f;
        int i5 = i4 + 1;
        fArr[i4] = f6 + 0.0f;
        int i6 = i5 + 1;
        fArr[i5] = f2 + 0.0f;
        int i7 = i6 + 1;
        fArr[i6] = f6 + 0.0f;
        int i8 = i7 + 1;
        fArr[i7] = f7 + 0.0f;
        fArr[i8] = f + 0.0f;
        fArr[i8 + 1] = f7 + 0.0f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m41646a(float f, float f2, float[] fArr, int[] iArr, double[] dArr, double[] dArr2) {
        float f3 = 0.0f;
        float f4 = 0.0f;
        float f5 = 0.0f;
        float f6 = 0.0f;
        for (int i = 0; i < iArr.length; i++) {
            float f7 = (float) dArr[i];
            double d = dArr2[i];
            switch (iArr[i]) {
                case 1:
                    f3 = f7;
                    break;
                case 2:
                    f5 = f7;
                    break;
                case 3:
                    f4 = f7;
                    break;
                case 4:
                    f6 = f7;
                    break;
            }
        }
        float f8 = f3 - ((0.0f * f4) / 2.0f);
        float f9 = f5 - ((0.0f * f6) / 2.0f);
        fArr[0] = (f8 * (1.0f - f)) + (((f4 * 1.0f) + f8) * f) + 0.0f;
        fArr[1] = (f9 * (1.0f - f2)) + (((f6 * 1.0f) + f9) * f2) + 0.0f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m41637a(double[] dArr, int[] iArr) {
        float[] fArr = {this.f2540q, this.f2541r, this.f2542s, this.f2543t, this.f2544u, this.f2545v};
        int i = 0;
        for (int i2 = 0; i2 < iArr.length; i2++) {
            if (iArr[i2] < fArr.length) {
                i++;
                dArr[i] = fArr[iArr[i2]];
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean m41639a(String str) {
        return this.f2548y.containsKey(str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public int m41633b(String str) {
        return this.f2548y.get(str).m40717b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public int m41638a(String str, double[] dArr, int i) {
        ConstraintAttribute constraintAttribute = this.f2548y.get(str);
        if (constraintAttribute.m40717b() == 1) {
            dArr[i] = constraintAttribute.m40714c();
            return 1;
        }
        int b = constraintAttribute.m40717b();
        float[] fArr = new float[b];
        constraintAttribute.m40718a(fArr);
        for (int i2 = 0; i2 < b; i2++) {
            i++;
            dArr[i] = fArr[i2];
        }
        return b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m41648a(float f, float f2, float f3, float f4) {
        this.f2541r = f;
        this.f2542s = f2;
        this.f2543t = f3;
        this.f2544u = f4;
    }

    /* renamed from: a */
    public int compareTo(@NonNull MotionPaths rVar) {
        return Float.compare(this.f2540q, rVar.f2540q);
    }

    /* renamed from: a */
    public void m41640a(ConstraintSet.C0422a aVar) {
        this.f2537n = Easing.m42070a(aVar.f3815c.f3943c);
        this.f2547x = aVar.f3815c.f3944d;
        this.f2545v = aVar.f3815c.f3947g;
        this.f2538o = aVar.f3815c.f3945e;
        this.f2546w = aVar.f3814b.f3952e;
        for (String str : aVar.f3818f.keySet()) {
            ConstraintAttribute constraintAttribute = aVar.f3818f.get(str);
            if (constraintAttribute.m40728a() != ConstraintAttribute.AttributeType.STRING_TYPE) {
                this.f2548y.put(str, constraintAttribute);
            }
        }
    }
}
