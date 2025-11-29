package com.amap.api.maps.model.particle;

import com.autonavi.amap.mapcore.AMapNativeParticleSystem;

/* loaded from: classes.dex */
public class RectParticleShape extends ParticleShapeModule {

    /* renamed from: a */
    private final float f12251a;

    /* renamed from: b */
    private final float f12252b;

    /* renamed from: c */
    private final float f12253c;

    /* renamed from: d */
    private final float f12254d;

    @Override // com.amap.api.maps.model.particle.ParticleShapeModule
    public float[] getPoint() {
        return null;
    }

    public RectParticleShape(float f, float f2, float f3, float f4, boolean z) {
        this.f12251a = f;
        this.f12252b = f2;
        this.f12253c = f3;
        this.f12254d = f4;
        this.isUseRatio = z;
        createNativeInstace();
    }

    @Override // com.autonavi.amap.mapcore.AbstractNativeInstance
    public void createNativeInstace() {
        try {
            this.nativeInstance = AMapNativeParticleSystem.nativeCreateRectParticleShape(this.f12251a, this.f12252b, this.f12253c, this.f12254d, this.isUseRatio);
        } catch (Throwable unused) {
        }
    }
}
