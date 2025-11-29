package androidx.constraintlayout.motion.widget;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintAttribute;
import androidx.constraintlayout.widget.c;
import b.c.a.a.c;
import java.util.Arrays;
import java.util.LinkedHashMap;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: MotionPaths.java */
/* loaded from: classes.dex */
public class r implements Comparable<r> {
    public static final String D0 = "MotionPaths";
    public static final boolean E0 = false;
    public static final boolean F0 = false;
    static final int G0 = 0;
    static final int H0 = 1;
    static final int I0 = 2;
    static final int J0 = 3;
    static final int K0 = 4;
    static final int L0 = 5;
    static final int M0 = 1;
    static final int N0 = 2;
    static final int O0 = 3;
    static String[] P0 = {"position", "x", "y", "width", "height", "pathRotate"};
    int A0;
    double[] B0;
    double[] C0;
    c o0;
    int p0;
    float q0;
    float r0;
    float s0;
    float t0;
    float u0;
    float v0;
    float w0;
    float x0;
    int y0;
    LinkedHashMap<String, ConstraintAttribute> z0;

    public r() {
        this.p0 = 0;
        this.w0 = Float.NaN;
        this.x0 = Float.NaN;
        this.y0 = e.f;
        this.z0 = new LinkedHashMap<>();
        this.A0 = 0;
        this.B0 = new double[18];
        this.C0 = new double[18];
    }

    private static final float a(float f, float f2, float f3, float f4, float f5, float f6) {
        return (((f5 - f3) * f2) - ((f6 - f4) * f)) + f3;
    }

    private static final float b(float f, float f2, float f3, float f4, float f5, float f6) {
        return ((f5 - f3) * f) + ((f6 - f4) * f2) + f4;
    }

    void a(k kVar, r rVar, r rVar2) {
        float f = kVar.f355a / 100.0f;
        this.q0 = f;
        this.p0 = kVar.C;
        float f2 = Float.isNaN(kVar.D) ? f : kVar.D;
        float f3 = Float.isNaN(kVar.E) ? f : kVar.E;
        float f4 = rVar2.u0;
        float f5 = rVar.u0;
        float f6 = rVar2.v0;
        float f7 = rVar.v0;
        this.r0 = this.q0;
        float f8 = rVar.s0;
        float f9 = rVar.t0;
        float f10 = (rVar2.s0 + (f4 / 2.0f)) - ((f5 / 2.0f) + f8);
        float f11 = (rVar2.t0 + (f6 / 2.0f)) - (f9 + (f7 / 2.0f));
        float f12 = (f4 - f5) * f2;
        float f13 = f12 / 2.0f;
        this.s0 = (int) ((f8 + (f10 * f)) - f13);
        float f14 = (f6 - f7) * f3;
        float f15 = f14 / 2.0f;
        this.t0 = (int) ((f9 + (f11 * f)) - f15);
        this.u0 = (int) (f5 + f12);
        this.v0 = (int) (f7 + f14);
        float f16 = Float.isNaN(kVar.F) ? f : kVar.F;
        float f17 = 0.0f;
        float f18 = Float.isNaN(kVar.I) ? 0.0f : kVar.I;
        if (!Float.isNaN(kVar.G)) {
            f = kVar.G;
        }
        if (!Float.isNaN(kVar.H)) {
            f17 = kVar.H;
        }
        this.A0 = 2;
        this.s0 = (int) (((rVar.s0 + (f16 * f10)) + (f17 * f11)) - f13);
        this.t0 = (int) (((rVar.t0 + (f10 * f18)) + (f11 * f)) - f15);
        this.o0 = c.a(kVar.A);
        this.y0 = kVar.B;
    }

    void b(k kVar, r rVar, r rVar2) {
        float f;
        float f2;
        float f3 = kVar.f355a / 100.0f;
        this.q0 = f3;
        this.p0 = kVar.C;
        float f4 = Float.isNaN(kVar.D) ? f3 : kVar.D;
        float f5 = Float.isNaN(kVar.E) ? f3 : kVar.E;
        float f6 = rVar2.u0 - rVar.u0;
        float f7 = rVar2.v0 - rVar.v0;
        this.r0 = this.q0;
        if (!Float.isNaN(kVar.F)) {
            f3 = kVar.F;
        }
        float f8 = rVar.s0;
        float f9 = rVar.u0;
        float f10 = rVar.t0;
        float f11 = rVar.v0;
        float f12 = (rVar2.s0 + (rVar2.u0 / 2.0f)) - ((f9 / 2.0f) + f8);
        float f13 = (rVar2.t0 + (rVar2.v0 / 2.0f)) - ((f11 / 2.0f) + f10);
        float f14 = f12 * f3;
        float f15 = (f6 * f4) / 2.0f;
        this.s0 = (int) ((f8 + f14) - f15);
        float f16 = f3 * f13;
        float f17 = (f7 * f5) / 2.0f;
        this.t0 = (int) ((f10 + f16) - f17);
        this.u0 = (int) (f9 + f);
        this.v0 = (int) (f11 + f2);
        float f18 = Float.isNaN(kVar.G) ? 0.0f : kVar.G;
        this.A0 = 1;
        this.s0 = (int) ((rVar.s0 + f14) - f15);
        this.t0 = (int) ((rVar.t0 + f16) - f17);
        this.s0 += (-f13) * f18;
        this.t0 += f12 * f18;
        this.o0 = c.a(kVar.A);
        this.y0 = kVar.B;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void c(int[] iArr, double[] dArr, float[] fArr, int i) {
        float f = this.s0;
        float f2 = this.t0;
        float f3 = this.u0;
        float f4 = this.v0;
        for (int i2 = 0; i2 < iArr.length; i2++) {
            float f5 = (float) dArr[i2];
            int i3 = iArr[i2];
            if (i3 != 0) {
                if (i3 == 1) {
                    f = f5;
                } else if (i3 == 2) {
                    f2 = f5;
                } else if (i3 == 3) {
                    f3 = f5;
                } else if (i3 == 4) {
                    f4 = f5;
                }
            }
        }
        float f6 = f3 + f;
        float f7 = f4 + f2;
        Float.isNaN(Float.NaN);
        Float.isNaN(Float.NaN);
        int i4 = i + 1;
        fArr[i] = f + 0.0f;
        int i5 = i4 + 1;
        fArr[i4] = f2 + 0.0f;
        int i6 = i5 + 1;
        fArr[i5] = f6 + 0.0f;
        int i7 = i6 + 1;
        fArr[i6] = f2 + 0.0f;
        int i8 = i7 + 1;
        fArr[i7] = f6 + 0.0f;
        int i9 = i8 + 1;
        fArr[i8] = f7 + 0.0f;
        fArr[i9] = f + 0.0f;
        fArr[i9 + 1] = f7 + 0.0f;
    }

    public r(int i, int i2, k kVar, r rVar, r rVar2) {
        this.p0 = 0;
        this.w0 = Float.NaN;
        this.x0 = Float.NaN;
        this.y0 = e.f;
        this.z0 = new LinkedHashMap<>();
        this.A0 = 0;
        this.B0 = new double[18];
        this.C0 = new double[18];
        int i3 = kVar.J;
        if (i3 == 1) {
            b(kVar, rVar, rVar2);
        } else if (i3 != 2) {
            a(kVar, rVar, rVar2);
        } else {
            a(i, i2, kVar, rVar, rVar2);
        }
    }

    void a(int i, int i2, k kVar, r rVar, r rVar2) {
        float f = kVar.f355a / 100.0f;
        this.q0 = f;
        this.p0 = kVar.C;
        float f2 = Float.isNaN(kVar.D) ? f : kVar.D;
        float f3 = Float.isNaN(kVar.E) ? f : kVar.E;
        float f4 = rVar2.u0;
        float f5 = rVar.u0;
        float f6 = rVar2.v0;
        float f7 = rVar.v0;
        this.r0 = this.q0;
        float f8 = rVar.s0;
        float f9 = rVar.t0;
        float f10 = rVar2.s0 + (f4 / 2.0f);
        float f11 = rVar2.t0 + (f6 / 2.0f);
        float f12 = (f4 - f5) * f2;
        this.s0 = (int) ((f8 + ((f10 - ((f5 / 2.0f) + f8)) * f)) - (f12 / 2.0f));
        float f13 = (f6 - f7) * f3;
        this.t0 = (int) ((f9 + ((f11 - (f9 + (f7 / 2.0f))) * f)) - (f13 / 2.0f));
        this.u0 = (int) (f5 + f12);
        this.v0 = (int) (f7 + f13);
        this.A0 = 3;
        if (!Float.isNaN(kVar.F)) {
            this.s0 = (int) (kVar.F * ((int) (i - this.u0)));
        }
        if (!Float.isNaN(kVar.G)) {
            this.t0 = (int) (kVar.G * ((int) (i2 - this.v0)));
        }
        this.o0 = c.a(kVar.A);
        this.y0 = kVar.B;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(int[] iArr, double[] dArr, float[] fArr, int i) {
        float f = this.s0;
        float f2 = this.t0;
        float f3 = this.u0;
        float f4 = this.v0;
        for (int i2 = 0; i2 < iArr.length; i2++) {
            float f5 = (float) dArr[i2];
            int i3 = iArr[i2];
            if (i3 == 1) {
                f = f5;
            } else if (i3 == 2) {
                f2 = f5;
            } else if (i3 == 3) {
                f3 = f5;
            } else if (i3 == 4) {
                f4 = f5;
            }
        }
        fArr[i] = f + (f3 / 2.0f) + 0.0f;
        fArr[i + 1] = f2 + (f4 / 2.0f) + 0.0f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean b(String str) {
        return this.z0.containsKey(str);
    }

    private boolean a(float f, float f2) {
        return (Float.isNaN(f) || Float.isNaN(f2)) ? Float.isNaN(f) != Float.isNaN(f2) : Math.abs(f - f2) > 1.0E-6f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(r rVar, boolean[] zArr, String[] strArr, boolean z) {
        zArr[0] = zArr[0] | a(this.r0, rVar.r0);
        zArr[1] = zArr[1] | a(this.s0, rVar.s0) | z;
        zArr[2] = z | a(this.t0, rVar.t0) | zArr[2];
        zArr[3] = zArr[3] | a(this.u0, rVar.u0);
        zArr[4] = a(this.v0, rVar.v0) | zArr[4];
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(int[] iArr, double[] dArr, float[] fArr, int i) {
        float f = this.u0;
        float f2 = this.v0;
        for (int i2 = 0; i2 < iArr.length; i2++) {
            float f3 = (float) dArr[i2];
            int i3 = iArr[i2];
            if (!(i3 == 1 || i3 == 2)) {
                if (i3 == 3) {
                    f = f3;
                } else if (i3 == 4) {
                    f2 = f3;
                }
            }
        }
        fArr[i] = f;
        fArr[i + 1] = f2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(View view, int[] iArr, double[] dArr, double[] dArr2, double[] dArr3) {
        float f = this.s0;
        float f2 = this.t0;
        float f3 = this.u0;
        float f4 = this.v0;
        if (iArr.length != 0 && this.B0.length <= iArr[iArr.length - 1]) {
            int i = iArr[iArr.length - 1] + 1;
            this.B0 = new double[i];
            this.C0 = new double[i];
        }
        Arrays.fill(this.B0, Double.NaN);
        for (int i2 = 0; i2 < iArr.length; i2++) {
            this.B0[iArr[i2]] = dArr[i2];
            this.C0[iArr[i2]] = dArr2[i2];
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
            double[] dArr4 = this.B0;
            if (i3 >= dArr4.length) {
                break;
            }
            double d2 = 0.0d;
            if (!Double.isNaN(dArr4[i3]) || !(dArr3 == null || dArr3[i3] == 0.0d)) {
                if (dArr3 != null) {
                    d2 = dArr3[i3];
                }
                if (!Double.isNaN(this.B0[i3])) {
                    d2 = this.B0[i3] + d2;
                }
                float f15 = (float) d2;
                float f16 = (float) this.C0[i3];
                if (i3 != 0) {
                    if (i3 == 1) {
                        f11 = f16;
                        f6 = f15;
                    } else if (i3 == 2) {
                        f13 = f16;
                        f7 = f15;
                    } else if (i3 == 3) {
                        f12 = f16;
                        f8 = f15;
                    } else if (i3 == 4) {
                        f14 = f16;
                        f9 = f15;
                    } else if (i3 == 5) {
                        f10 = f15;
                    }
                }
            }
            i3++;
        }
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
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(float f, float f2, float[] fArr, int[] iArr, double[] dArr, double[] dArr2) {
        float f3 = 0.0f;
        float f4 = 0.0f;
        float f5 = 0.0f;
        float f6 = 0.0f;
        for (int i = 0; i < iArr.length; i++) {
            float f7 = (float) dArr[i];
            double d2 = dArr2[i];
            int i2 = iArr[i];
            if (i2 != 0) {
                if (i2 == 1) {
                    f3 = f7;
                } else if (i2 == 2) {
                    f5 = f7;
                } else if (i2 == 3) {
                    f4 = f7;
                } else if (i2 == 4) {
                    f6 = f7;
                }
            }
        }
        float f8 = f3 - ((0.0f * f4) / 2.0f);
        float f9 = f5 - ((0.0f * f6) / 2.0f);
        fArr[0] = (f8 * (1.0f - f)) + (((f4 * 1.0f) + f8) * f) + 0.0f;
        fArr[1] = (f9 * (1.0f - f2)) + (((f6 * 1.0f) + f9) * f2) + 0.0f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(double[] dArr, int[] iArr) {
        float[] fArr = {this.r0, this.s0, this.t0, this.u0, this.v0, this.w0};
        int i = 0;
        for (int i2 = 0; i2 < iArr.length; i2++) {
            if (iArr[i2] < fArr.length) {
                i++;
                dArr[i] = fArr[iArr[i2]];
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int a(String str) {
        return this.z0.get(str).c();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int a(String str, double[] dArr, int i) {
        ConstraintAttribute constraintAttribute = this.z0.get(str);
        if (constraintAttribute.c() == 1) {
            dArr[i] = constraintAttribute.b();
            return 1;
        }
        int c2 = constraintAttribute.c();
        float[] fArr = new float[c2];
        constraintAttribute.a(fArr);
        for (int i2 = 0; i2 < c2; i2++) {
            i++;
            dArr[i] = fArr[i2];
        }
        return c2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(float f, float f2, float f3, float f4) {
        this.s0 = f;
        this.t0 = f2;
        this.u0 = f3;
        this.v0 = f4;
    }

    /* renamed from: a */
    public int compareTo(@NonNull r rVar) {
        return Float.compare(this.r0, rVar.r0);
    }

    public void a(c.a aVar) {
        this.o0 = b.c.a.a.c.a(aVar.f600c.f608c);
        c.C0012c cVar = aVar.f600c;
        this.y0 = cVar.f609d;
        this.w0 = cVar.g;
        this.p0 = cVar.e;
        this.x0 = aVar.f599b.e;
        for (String str : aVar.f.keySet()) {
            ConstraintAttribute constraintAttribute = aVar.f.get(str);
            if (constraintAttribute.a() != ConstraintAttribute.AttributeType.STRING_TYPE) {
                this.z0.put(str, constraintAttribute);
            }
        }
    }
}
