package com.amap.api.maps.model.particle;

import com.autonavi.amap.mapcore.AMapNativeParticleSystem;
import java.util.Random;

/* loaded from: classes.dex */
public class RandomColorBetWeenTwoConstants extends ColorGenerate {

    /* renamed from: a */
    private float f12234a;

    /* renamed from: b */
    private float f12235b;

    /* renamed from: c */
    private float f12236c;

    /* renamed from: d */
    private float f12237d;

    /* renamed from: e */
    private float f12238e;

    /* renamed from: f */
    private float f12239f;

    /* renamed from: g */
    private float f12240g;

    /* renamed from: h */
    private float f12241h;

    /* renamed from: i */
    private float[] f12242i = {1.0f, 1.0f, 1.0f, 1.0f};

    /* renamed from: j */
    private Random f12243j = new Random();

    public RandomColorBetWeenTwoConstants(float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8) {
        this.f12234a = f / 255.0f;
        this.f12235b = f2 / 255.0f;
        this.f12236c = f3 / 255.0f;
        this.f12237d = f4 / 255.0f;
        this.f12238e = f5 / 255.0f;
        this.f12239f = f6 / 255.0f;
        this.f12240g = f7 / 255.0f;
        this.f12241h = f8 / 255.0f;
        createNativeInstace();
    }

    @Override // com.autonavi.amap.mapcore.AbstractNativeInstance
    public void createNativeInstace() {
        try {
            this.nativeInstance = AMapNativeParticleSystem.nativeCreateRandomColorBetWeenTwoConstants(this.f12234a, this.f12235b, this.f12236c, this.f12237d, this.f12238e, this.f12239f, this.f12240g, this.f12241h);
        } catch (Throwable unused) {
        }
    }

    @Override // com.amap.api.maps.model.particle.ColorGenerate
    public float[] getColor() {
        float[] fArr = this.f12242i;
        float nextFloat = this.f12243j.nextFloat();
        float f = this.f12238e;
        float f2 = this.f12234a;
        fArr[0] = (nextFloat * (f - f2)) + f2;
        float[] fArr2 = this.f12242i;
        float nextFloat2 = this.f12243j.nextFloat();
        float f3 = this.f12239f;
        float f4 = this.f12235b;
        fArr2[1] = (nextFloat2 * (f3 - f4)) + f4;
        float[] fArr3 = this.f12242i;
        float nextFloat3 = this.f12243j.nextFloat();
        float f5 = this.f12240g;
        float f6 = this.f12236c;
        fArr3[2] = (nextFloat3 * (f5 - f6)) + f6;
        float[] fArr4 = this.f12242i;
        float nextFloat4 = this.f12243j.nextFloat();
        float f7 = this.f12241h;
        float f8 = this.f12237d;
        fArr4[3] = (nextFloat4 * (f7 - f8)) + f8;
        return this.f12242i;
    }
}
