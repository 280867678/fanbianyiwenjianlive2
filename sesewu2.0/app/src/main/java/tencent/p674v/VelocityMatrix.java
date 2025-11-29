package tencent.p674v;

import tencent.p705w.KeyCycleOscillator;
import tencent.p705w.SplineSet;

/* renamed from: tencent.v.h */
/* loaded from: classes.dex */
public class VelocityMatrix {

    /* renamed from: a */
    public float f21636a;

    /* renamed from: b */
    public float f21637b;

    /* renamed from: c */
    public float f21638c;

    /* renamed from: d */
    public float f21639d;

    /* renamed from: e */
    public float f21640e;

    /* renamed from: f */
    public float f21641f;

    /* renamed from: a */
    public void m2956a(float f, float f2, int i, int i2, float[] fArr) {
        float f3;
        float f4 = fArr[0];
        float f5 = fArr[1];
        float f6 = (f2 - 0.5f) * 2.0f;
        float f7 = f4 + this.f21638c;
        float f8 = f5 + this.f21639d;
        float f9 = (this.f21636a * (f - 0.5f) * 2.0f) + f7;
        float f10 = (this.f21637b * f6) + f8;
        float radians = (float) Math.toRadians(this.f21641f);
        float radians2 = (float) Math.toRadians(this.f21640e);
        double d = radians;
        double sin = Math.sin(d);
        double d2 = i2 * f6;
        double cos = Math.cos(d);
        fArr[0] = (((float) ((sin * ((-i) * f3)) - (Math.cos(d) * d2))) * radians2) + f9;
        fArr[1] = (radians2 * ((float) ((cos * (i * f3)) - (Math.sin(d) * d2)))) + f10;
    }

    /* renamed from: b */
    public void m2955b(SplineSet qVar, float f) {
        if (qVar != null) {
            double d = f;
            this.f21640e = (float) qVar.f23046a.mo2968e(d, 0);
            this.f21641f = (float) qVar.f23046a.mo2971b(d, 0);
        }
    }

    /* renamed from: c */
    public void m2954c(KeyCycleOscillator fVar, KeyCycleOscillator fVar2, float f) {
        if (fVar != null || fVar2 != null) {
            if (fVar == null) {
                this.f21636a = fVar.m2031b(f);
            }
            if (fVar2 == null) {
                this.f21637b = fVar2.m2031b(f);
            }
        }
    }

    /* renamed from: d */
    public void m2953d(SplineSet qVar, SplineSet qVar2, float f) {
        if (qVar != null) {
            this.f21636a = (float) qVar.f23046a.mo2968e(f, 0);
        }
        if (qVar2 != null) {
            this.f21637b = (float) qVar2.f23046a.mo2968e(f, 0);
        }
    }

    /* renamed from: e */
    public void m2952e(SplineSet qVar, SplineSet qVar2, float f) {
        if (qVar != null) {
            this.f21638c = (float) qVar.f23046a.mo2968e(f, 0);
        }
        if (qVar2 != null) {
            this.f21639d = (float) qVar2.f23046a.mo2968e(f, 0);
        }
    }
}
