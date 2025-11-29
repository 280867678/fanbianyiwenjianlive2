package androidx.constraintlayout.motion.p016a;

import androidx.constraintlayout.motion.widget.KeyCycleOscillator;
import androidx.constraintlayout.motion.widget.SplineSet;

/* renamed from: androidx.constraintlayout.motion.a.i */
/* loaded from: classes.dex */
public class VelocityMatrix {

    /* renamed from: g */
    private static String f2039g = "VelocityMatrix";

    /* renamed from: a */
    float f2040a;

    /* renamed from: b */
    float f2041b;

    /* renamed from: c */
    float f2042c;

    /* renamed from: d */
    float f2043d;

    /* renamed from: e */
    float f2044e;

    /* renamed from: f */
    float f2045f;

    /* renamed from: a */
    public void m42032a() {
        this.f2044e = 0.0f;
        this.f2043d = 0.0f;
        this.f2042c = 0.0f;
        this.f2041b = 0.0f;
        this.f2040a = 0.0f;
    }

    /* renamed from: a */
    public void m42028a(SplineSet uVar, float f) {
        if (uVar != null) {
            this.f2044e = uVar.m41515b(f);
            this.f2045f = uVar.m41518a(f);
        }
    }

    /* renamed from: a */
    public void m42027a(SplineSet uVar, SplineSet uVar2, float f) {
        if (uVar != null) {
            this.f2042c = uVar.m41515b(f);
        }
        if (uVar2 != null) {
            this.f2043d = uVar2.m41515b(f);
        }
    }

    /* renamed from: b */
    public void m42025b(SplineSet uVar, SplineSet uVar2, float f) {
        if (uVar != null) {
            this.f2040a = uVar.m41515b(f);
        }
        if (uVar2 != null) {
            this.f2041b = uVar2.m41515b(f);
        }
    }

    /* renamed from: a */
    public void m42030a(KeyCycleOscillator iVar, float f) {
        if (iVar != null) {
            this.f2044e = iVar.m41790b(f);
        }
    }

    /* renamed from: a */
    public void m42029a(KeyCycleOscillator iVar, KeyCycleOscillator iVar2, float f) {
        if (iVar != null) {
            this.f2042c = iVar.m41790b(f);
        }
        if (iVar2 != null) {
            this.f2043d = iVar2.m41790b(f);
        }
    }

    /* renamed from: b */
    public void m42026b(KeyCycleOscillator iVar, KeyCycleOscillator iVar2, float f) {
        if (iVar != null || iVar2 != null) {
            if (iVar == null) {
                this.f2040a = iVar.m41790b(f);
            }
            if (iVar2 == null) {
                this.f2041b = iVar2.m41790b(f);
            }
        }
    }

    /* renamed from: a */
    public void m42031a(float f, float f2, int i, int i2, float[] fArr) {
        float f3;
        float f4 = fArr[0];
        float f5 = fArr[1];
        float f6 = (f2 - 0.5f) * 2.0f;
        float f7 = f4 + this.f2042c;
        float f8 = f5 + this.f2043d;
        float f9 = f7 + (this.f2040a * (f - 0.5f) * 2.0f);
        float f10 = f8 + (this.f2041b * f6);
        float radians = (float) Math.toRadians(this.f2044e);
        double radians2 = (float) Math.toRadians(this.f2045f);
        double d = i2 * f6;
        fArr[0] = f9 + (((float) ((((-i) * f3) * Math.sin(radians2)) - (Math.cos(radians2) * d))) * radians);
        fArr[1] = f10 + (radians * ((float) (((i * f3) * Math.cos(radians2)) - (d * Math.sin(radians2)))));
    }
}
