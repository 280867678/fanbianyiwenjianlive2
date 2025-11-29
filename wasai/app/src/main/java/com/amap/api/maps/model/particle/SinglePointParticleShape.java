package com.amap.api.maps.model.particle;

import com.autonavi.amap.mapcore.AMapNativeParticleSystem;

/* loaded from: classes.dex */
public class SinglePointParticleShape extends ParticleShapeModule {

    /* renamed from: a */
    float[] f12255a;

    public SinglePointParticleShape(float f, float f2, float f3, boolean z) {
        this.f12255a = new float[3];
        float[] fArr = this.f12255a;
        fArr[0] = f;
        fArr[1] = f2;
        fArr[2] = f3;
        this.isUseRatio = z;
        createNativeInstace();
    }

    @Override // com.autonavi.amap.mapcore.AbstractNativeInstance
    public void createNativeInstace() {
        try {
            this.nativeInstance = AMapNativeParticleSystem.nativeCreateSinglePointParticleShape(this.f12255a[0], this.f12255a[1], this.f12255a[2], this.isUseRatio);
        } catch (Throwable unused) {
        }
    }

    public SinglePointParticleShape(float f, float f2, float f3) {
        this(f, f2, f3, false);
    }

    @Override // com.amap.api.maps.model.particle.ParticleShapeModule
    public float[] getPoint() {
        return this.f12255a;
    }
}
