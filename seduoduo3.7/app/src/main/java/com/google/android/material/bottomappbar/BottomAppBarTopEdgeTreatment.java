package com.google.android.material.bottomappbar;

import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import com.google.android.material.shape.EdgeTreatment;
import com.google.android.material.shape.ShapePath;

/* loaded from: classes.dex */
public class BottomAppBarTopEdgeTreatment extends EdgeTreatment implements Cloneable {

    /* renamed from: a */
    public float f22348a;

    /* renamed from: b */
    public float f22349b;

    /* renamed from: c */
    public float f22350c;

    /* renamed from: d */
    public float f22351d;

    /* renamed from: f */
    public float f22353f = -1.0f;

    /* renamed from: e */
    public float f22352e = 0.0f;

    public BottomAppBarTopEdgeTreatment(float f, float f2, float f3) {
        this.f22349b = f;
        this.f22348a = f2;
        m21531a(f3);
    }

    @Override // com.google.android.material.shape.EdgeTreatment
    /* renamed from: a */
    public void mo20006a(float f, float f2, float f3, @NonNull ShapePath shapePath) {
        float f4;
        float f5;
        float f6 = this.f22350c;
        if (f6 == 0.0f) {
            shapePath.m20057a(f, 0.0f);
            return;
        }
        float f7 = ((this.f22349b * 2.0f) + f6) / 2.0f;
        float f8 = f3 * this.f22348a;
        float f9 = f2 + this.f22352e;
        float f10 = (this.f22351d * f3) + ((1.0f - f3) * f7);
        if (f10 / f7 >= 1.0f) {
            shapePath.m20057a(f, 0.0f);
            return;
        }
        float f11 = this.f22353f;
        float f12 = f11 * f3;
        boolean z = f11 == -1.0f || Math.abs((f11 * 2.0f) - f6) < 0.1f;
        if (!z) {
            f5 = 1.75f;
            f4 = 0.0f;
        } else {
            f4 = f10;
            f5 = 0.0f;
        }
        float f13 = f7 + f8;
        float f14 = f4 + f8;
        float sqrt = (float) Math.sqrt((f13 * f13) - (f14 * f14));
        float f15 = f9 - sqrt;
        float f16 = f9 + sqrt;
        float degrees = (float) Math.toDegrees(Math.atan(sqrt / f14));
        float f17 = (90.0f - degrees) + f5;
        shapePath.m20057a(f15, 0.0f);
        float f18 = f8 * 2.0f;
        shapePath.m20055a(f15 - f8, 0.0f, f15 + f8, f18, 270.0f, degrees);
        if (z) {
            shapePath.m20055a(f9 - f7, (-f7) - f4, f9 + f7, f7 - f4, 180.0f - f17, (f17 * 2.0f) - 180.0f);
        } else {
            float f19 = this.f22349b;
            float f20 = f12 * 2.0f;
            float f21 = f9 - f7;
            shapePath.m20055a(f21, -(f12 + f19), f21 + f19 + f20, f19 + f12, 180.0f - f17, ((f17 * 2.0f) - 180.0f) / 2.0f);
            float f22 = f9 + f7;
            float f23 = this.f22349b;
            shapePath.m20057a(f22 - ((f23 / 2.0f) + f12), f23 + f12);
            float f24 = this.f22349b;
            shapePath.m20055a(f22 - (f20 + f24), -(f12 + f24), f22, f24 + f12, 90.0f, f17 - 90.0f);
        }
        shapePath.m20055a(f16 - f8, 0.0f, f16 + f8, f18, 270.0f - degrees, degrees);
        shapePath.m20057a(f, 0.0f);
    }

    /* renamed from: b */
    public void m21530b(float f) {
        this.f22353f = f;
    }

    /* renamed from: c */
    public float m21529c() {
        return this.f22351d;
    }

    /* renamed from: d */
    public void m21526d(float f) {
        this.f22348a = f;
    }

    /* renamed from: e */
    public void m21524e(float f) {
        this.f22350c = f;
    }

    /* renamed from: f */
    public void m21522f(float f) {
        this.f22352e = f;
    }

    /* renamed from: g */
    public float m21521g() {
        return this.f22350c;
    }

    /* renamed from: h */
    public float m21520h() {
        return this.f22352e;
    }

    /* renamed from: c */
    public void m21528c(float f) {
        this.f22349b = f;
    }

    /* renamed from: d */
    public float m21527d() {
        return this.f22353f;
    }

    /* renamed from: e */
    public float m21525e() {
        return this.f22349b;
    }

    /* renamed from: f */
    public float m21523f() {
        return this.f22348a;
    }

    /* renamed from: a */
    public void m21531a(@FloatRange(from = 0.0d) float f) {
        if (f >= 0.0f) {
            this.f22351d = f;
            return;
        }
        throw new IllegalArgumentException("cradleVerticalOffset must be positive.");
    }
}
