package com.amap.api.maps.model.particle;

import com.autonavi.amap.mapcore.AMapNativeParticleSystem;
import java.util.Random;

/* loaded from: classes.dex */
public class RandomVelocityBetweenTwoConstants extends VelocityGenerate {

    /* renamed from: a */
    private float f12244a;

    /* renamed from: b */
    private float f12245b;

    /* renamed from: c */
    private float f12246c;

    /* renamed from: d */
    private float f12247d;

    /* renamed from: e */
    private float f12248e;

    /* renamed from: f */
    private float f12249f;

    /* renamed from: g */
    private Random f12250g = new Random();

    public RandomVelocityBetweenTwoConstants(float f, float f2, float f3, float f4, float f5, float f6) {
        this.f12244a = f;
        this.f12245b = f2;
        this.f12246c = f3;
        this.f12247d = f4;
        this.f12248e = f5;
        this.f12249f = f6;
        createNativeInstace();
    }

    @Override // com.autonavi.amap.mapcore.AbstractNativeInstance
    public void createNativeInstace() {
        try {
            this.nativeInstance = AMapNativeParticleSystem.nativeCreateRandomVelocityBetweenTwoConstants(this.f12244a, this.f12245b, this.f12246c, this.f12247d, this.f12248e, this.f12249f);
        } catch (Throwable unused) {
        }
    }

    @Override // com.amap.api.maps.model.particle.VelocityGenerate
    public float getX() {
        float nextFloat = this.f12250g.nextFloat();
        float f = this.f12247d;
        float f2 = this.f12244a;
        return (nextFloat * (f - f2)) + f2;
    }

    @Override // com.amap.api.maps.model.particle.VelocityGenerate
    public float getY() {
        float nextFloat = this.f12250g.nextFloat();
        float f = this.f12248e;
        float f2 = this.f12245b;
        return (nextFloat * (f - f2)) + f2;
    }

    @Override // com.amap.api.maps.model.particle.VelocityGenerate
    public float getZ() {
        float nextFloat = this.f12250g.nextFloat();
        float f = this.f12249f;
        float f2 = this.f12246c;
        return (nextFloat * (f - f2)) + f2;
    }
}
