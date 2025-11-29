package tencent.p705w;

import java.util.LinkedHashMap;
import tencent.p020a0.ConstraintAttribute;
import tencent.p020a0.ConstraintSet;
import tencent.p674v.Easing;

/* renamed from: tencent.w.o */
/* loaded from: classes.dex */
public class MotionPaths implements Comparable<MotionPaths> {

    /* renamed from: o */
    public static String[] f22992o = {"position", "x", "y", "width", "height", "pathRotate"};

    /* renamed from: a */
    public Easing f22993a;

    /* renamed from: b */
    public int f22994b;

    /* renamed from: c */
    public float f22995c;

    /* renamed from: d */
    public float f22996d;

    /* renamed from: e */
    public float f22997e;

    /* renamed from: f */
    public float f22998f;

    /* renamed from: g */
    public float f22999g;

    /* renamed from: h */
    public float f23000h;

    /* renamed from: i */
    public float f23001i;

    /* renamed from: j */
    public int f23002j;

    /* renamed from: k */
    public LinkedHashMap<String, ConstraintAttribute> f23003k;

    /* renamed from: l */
    public int f23004l;

    /* renamed from: m */
    public double[] f23005m;

    /* renamed from: n */
    public double[] f23006n;

    public MotionPaths() {
        this.f22994b = 0;
        this.f23001i = Float.NaN;
        this.f23002j = -1;
        this.f23003k = new LinkedHashMap<>();
        this.f23004l = 0;
        this.f23005m = new double[18];
        this.f23006n = new double[18];
    }

    /* renamed from: a */
    public void m2012a(ConstraintSet.C0814a aVar) {
        this.f22993a = Easing.m2976c(aVar.f5161c.f5231c);
        ConstraintSet.C0816c cVar = aVar.f5161c;
        this.f23002j = cVar.f5232d;
        this.f23001i = cVar.f5235g;
        this.f22994b = cVar.f5233e;
        float f = aVar.f5160b.f5240e;
        for (String str : aVar.f5164f.keySet()) {
            ConstraintAttribute aVar2 = aVar.f5164f.get(str);
            if (aVar2.f5125b != ConstraintAttribute.EnumC0811a.STRING_TYPE) {
                this.f23003k.put(str, aVar2);
            }
        }
    }

    /* renamed from: b */
    public final boolean m2011b(float f, float f2) {
        return (Float.isNaN(f) || Float.isNaN(f2)) ? Float.isNaN(f) != Float.isNaN(f2) : Math.abs(f - f2) > 1.0E-6f;
    }

    @Override // java.lang.Comparable
    public int compareTo(MotionPaths oVar) {
        return Float.compare(this.f22996d, oVar.f22996d);
    }

    /* renamed from: f */
    public void m2010f(int[] iArr, double[] dArr, float[] fArr, int i) {
        float f = this.f22997e;
        float f2 = this.f22998f;
        float f3 = this.f22999g;
        float f4 = this.f23000h;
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
        fArr[i] = (f3 / 2.0f) + f + 0.0f;
        fArr[i + 1] = (f4 / 2.0f) + f2 + 0.0f;
    }

    /* renamed from: g */
    public void m2009g(float f, float f2, float f3, float f4) {
        this.f22997e = f;
        this.f22998f = f2;
        this.f22999g = f3;
        this.f23000h = f4;
    }

    /* renamed from: h */
    public void m2008h(float f, float f2, float[] fArr, int[] iArr, double[] dArr, double[] dArr2) {
        float f3 = 0.0f;
        float f4 = 0.0f;
        float f5 = 0.0f;
        float f6 = 0.0f;
        for (int i = 0; i < iArr.length; i++) {
            float f7 = (float) dArr[i];
            double d = dArr2[i];
            int i2 = iArr[i];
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
        float f8 = f3 - ((0.0f * f4) / 2.0f);
        float f9 = f5 - ((0.0f * f6) / 2.0f);
        fArr[0] = (((f4 * 1.0f) + f8) * f) + ((1.0f - f) * f8) + 0.0f;
        fArr[1] = (((f6 * 1.0f) + f9) * f2) + ((1.0f - f2) * f9) + 0.0f;
    }

    public MotionPaths(int i, int i2, KeyPosition hVar, MotionPaths oVar, MotionPaths oVar2) {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        int i3;
        this.f22994b = 0;
        this.f23001i = Float.NaN;
        this.f23002j = -1;
        this.f23003k = new LinkedHashMap<>();
        this.f23004l = 0;
        this.f23005m = new double[18];
        this.f23006n = new double[18];
        int i4 = hVar.f22908m;
        if (i4 == 1) {
            float f8 = hVar.f22840a / 100.0f;
            this.f22995c = f8;
            this.f22994b = hVar.f22903h;
            float f9 = Float.isNaN(hVar.f22904i) ? f8 : hVar.f22904i;
            float f10 = Float.isNaN(hVar.f22905j) ? f8 : hVar.f22905j;
            float f11 = oVar2.f22999g - oVar.f22999g;
            float f12 = oVar2.f23000h - oVar.f23000h;
            this.f22996d = this.f22995c;
            f8 = !Float.isNaN(hVar.f22906k) ? hVar.f22906k : f8;
            float f13 = oVar.f22997e;
            float f14 = oVar.f22999g;
            float f15 = oVar.f22998f;
            float f16 = oVar.f23000h;
            float f17 = ((oVar2.f22999g / 2.0f) + oVar2.f22997e) - ((f14 / 2.0f) + f13);
            float f18 = ((oVar2.f23000h / 2.0f) + oVar2.f22998f) - ((f16 / 2.0f) + f15);
            float f19 = f17 * f8;
            float f20 = (f11 * f9) / 2.0f;
            this.f22997e = (int) ((f13 + f19) - f20);
            float f21 = f8 * f18;
            float f22 = (f12 * f10) / 2.0f;
            this.f22998f = (int) ((f15 + f21) - f22);
            this.f22999g = (int) (f14 + f);
            this.f23000h = (int) (f16 + f2);
            float f23 = Float.isNaN(hVar.f22907l) ? 0.0f : hVar.f22907l;
            this.f23004l = 1;
            float f24 = (int) ((oVar.f22997e + f19) - f20);
            this.f22997e = f24;
            float f25 = (int) ((oVar.f22998f + f21) - f22);
            this.f22998f = f25;
            this.f22997e = f24 + ((-f18) * f23);
            this.f22998f = f25 + (f17 * f23);
            this.f22993a = Easing.m2976c(hVar.f22901f);
            this.f23002j = hVar.f22902g;
        } else if (i4 != 2) {
            float f26 = hVar.f22840a / 100.0f;
            this.f22995c = f26;
            this.f22994b = hVar.f22903h;
            float f27 = Float.isNaN(hVar.f22904i) ? f26 : hVar.f22904i;
            float f28 = Float.isNaN(hVar.f22905j) ? f26 : hVar.f22905j;
            float f29 = oVar2.f22999g;
            float f30 = oVar.f22999g;
            float f31 = f29 - f30;
            float f32 = oVar2.f23000h;
            float f33 = oVar.f23000h;
            float f34 = f32 - f33;
            this.f22996d = this.f22995c;
            float f35 = oVar.f22997e;
            float f36 = oVar.f22998f;
            float f37 = ((f29 / 2.0f) + oVar2.f22997e) - ((f30 / 2.0f) + f35);
            float f38 = ((f32 / 2.0f) + oVar2.f22998f) - ((f33 / 2.0f) + f36);
            float f39 = (f31 * f27) / 2.0f;
            this.f22997e = (int) (((f37 * f26) + f35) - f39);
            float f40 = (f34 * f28) / 2.0f;
            this.f22998f = (int) (((f38 * f26) + f36) - f40);
            this.f22999g = (int) (f30 + f5);
            this.f23000h = (int) (f33 + f6);
            float f41 = Float.isNaN(hVar.f22906k) ? f26 : hVar.f22906k;
            float f42 = Float.isNaN(Float.NaN) ? 0.0f : Float.NaN;
            f26 = !Float.isNaN(hVar.f22907l) ? hVar.f22907l : f26;
            if (Float.isNaN(Float.NaN)) {
                i3 = 2;
                f7 = 0.0f;
            } else {
                f7 = Float.NaN;
                i3 = 2;
            }
            this.f23004l = i3;
            this.f22997e = (int) (((f7 * f38) + ((f41 * f37) + oVar.f22997e)) - f39);
            this.f22998f = (int) (((f38 * f26) + ((f37 * f42) + oVar.f22998f)) - f40);
            this.f22993a = Easing.m2976c(hVar.f22901f);
            this.f23002j = hVar.f22902g;
        } else {
            float f43 = hVar.f22840a / 100.0f;
            this.f22995c = f43;
            this.f22994b = hVar.f22903h;
            float f44 = Float.isNaN(hVar.f22904i) ? f43 : hVar.f22904i;
            float f45 = Float.isNaN(hVar.f22905j) ? f43 : hVar.f22905j;
            float f46 = oVar2.f22999g;
            float f47 = f46 - oVar.f22999g;
            float f48 = oVar2.f23000h;
            float f49 = f48 - oVar.f23000h;
            this.f22996d = this.f22995c;
            float f50 = oVar.f22997e;
            float f51 = oVar.f22998f;
            float f52 = (f46 / 2.0f) + oVar2.f22997e;
            float f53 = (f48 / 2.0f) + oVar2.f22998f;
            float f54 = f47 * f44;
            this.f22997e = (int) ((((f52 - ((f3 / 2.0f) + f50)) * f43) + f50) - (f54 / 2.0f));
            float f55 = f49 * f45;
            this.f22998f = (int) ((((f53 - ((f4 / 2.0f) + f51)) * f43) + f51) - (f55 / 2.0f));
            this.f22999g = (int) (f3 + f54);
            this.f23000h = (int) (f4 + f55);
            this.f23004l = 3;
            if (!Float.isNaN(hVar.f22906k)) {
                this.f22997e = (int) (hVar.f22906k * ((int) (i - this.f22999g)));
            }
            if (!Float.isNaN(hVar.f22907l)) {
                this.f22998f = (int) (hVar.f22907l * ((int) (i2 - this.f23000h)));
            }
            this.f22993a = Easing.m2976c(hVar.f22901f);
            this.f23002j = hVar.f22902g;
        }
    }
}
