package androidx.constraintlayout.motion.utils;

import androidx.constraintlayout.motion.widget.KeyCycleOscillator;
import androidx.constraintlayout.motion.widget.SplineSet;

/* loaded from: classes.dex */
public class VelocityMatrix {

    /* renamed from: a */
    public float f1652a;

    /* renamed from: b */
    public float f1653b;

    /* renamed from: c */
    public float f1654c;

    /* renamed from: d */
    public float f1655d;

    /* renamed from: e */
    public float f1656e;

    /* renamed from: f */
    public float f1657f;

    /* renamed from: a */
    public void m41370a() {
        this.f1656e = 0.0f;
        this.f1655d = 0.0f;
        this.f1654c = 0.0f;
        this.f1653b = 0.0f;
        this.f1652a = 0.0f;
    }

    /* renamed from: b */
    public void m41363b(SplineSet splineSet, SplineSet splineSet2, float f) {
        if (splineSet != null) {
            this.f1654c = splineSet.m40992b(f);
        }
        if (splineSet2 != null) {
            this.f1655d = splineSet2.m40992b(f);
        }
    }

    /* renamed from: a */
    public void m41366a(SplineSet splineSet, float f) {
        if (splineSet != null) {
            this.f1656e = splineSet.m40992b(f);
            this.f1657f = splineSet.m40995a(f);
        }
    }

    /* renamed from: b */
    public void m41364b(KeyCycleOscillator keyCycleOscillator, KeyCycleOscillator keyCycleOscillator2, float f) {
        if (keyCycleOscillator != null) {
            this.f1654c = keyCycleOscillator.m41278b(f);
        }
        if (keyCycleOscillator2 != null) {
            this.f1655d = keyCycleOscillator2.m41278b(f);
        }
    }

    /* renamed from: a */
    public void m41365a(SplineSet splineSet, SplineSet splineSet2, float f) {
        if (splineSet != null) {
            this.f1652a = splineSet.m40992b(f);
        }
        if (splineSet2 != null) {
            this.f1653b = splineSet2.m40992b(f);
        }
    }

    /* renamed from: a */
    public void m41368a(KeyCycleOscillator keyCycleOscillator, float f) {
        if (keyCycleOscillator != null) {
            this.f1656e = keyCycleOscillator.m41278b(f);
        }
    }

    /* renamed from: a */
    public void m41367a(KeyCycleOscillator keyCycleOscillator, KeyCycleOscillator keyCycleOscillator2, float f) {
        if (keyCycleOscillator != null || keyCycleOscillator2 != null) {
            if (keyCycleOscillator == null) {
                this.f1652a = keyCycleOscillator.m41278b(f);
            }
            if (keyCycleOscillator2 == null) {
                this.f1653b = keyCycleOscillator2.m41278b(f);
            }
        }
    }

    /* renamed from: a */
    public void m41369a(float f, float f2, int i, int i2, float[] fArr) {
        float f3;
        float f4 = fArr[0];
        float f5 = fArr[1];
        float f6 = (f2 - 0.5f) * 2.0f;
        float f7 = f4 + this.f1654c;
        float f8 = f5 + this.f1655d;
        float f9 = f7 + (this.f1652a * (f - 0.5f) * 2.0f);
        float f10 = f8 + (this.f1653b * f6);
        float radians = (float) Math.toRadians(this.f1656e);
        double radians2 = (float) Math.toRadians(this.f1657f);
        double d = i2 * f6;
        fArr[0] = f9 + (((float) ((((-i) * f3) * Math.sin(radians2)) - (Math.cos(radians2) * d))) * radians);
        fArr[1] = f10 + (radians * ((float) (((i * f3) * Math.cos(radians2)) - (d * Math.sin(radians2)))));
    }
}
