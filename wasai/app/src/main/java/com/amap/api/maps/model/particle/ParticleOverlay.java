package com.amap.api.maps.model.particle;

import com.amap.api.p213a.p214a.IParticleLatyer;

/* loaded from: classes.dex */
public class ParticleOverlay {

    /* renamed from: a */
    private IParticleLatyer f12219a;

    public ParticleOverlay(IParticleLatyer ckVar) {
        this.f12219a = ckVar;
    }

    public void setVisible(boolean z) {
        try {
            this.f12219a.setVisible(z);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void destroy() {
        try {
            this.f12219a.destroy();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void setStartParticleSize(int i, int i2) {
        try {
            this.f12219a.mo15837a(i, i2);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void setMaxParticles(int i) {
        try {
            this.f12219a.mo15838a(i);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void setDuration(long j) {
        try {
            this.f12219a.mo15836a(j);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void setParticleLifeTime(long j) {
        try {
            this.f12219a.mo15824b(j);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void setParticleStartSpeed(VelocityGenerate velocityGenerate) {
        try {
            this.f12219a.mo15828a(velocityGenerate);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void setLoop(boolean z) {
        try {
            this.f12219a.mo15827a(z);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void setParticleShapeModule(ParticleShapeModule particleShapeModule) {
        try {
            this.f12219a.mo15829a(particleShapeModule);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void setParticleEmission(ParticleEmissionModule particleEmissionModule) {
        try {
            this.f12219a.mo15832a(particleEmissionModule);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public int getCurrentParticleNum() {
        try {
            return this.f12219a.mo15825b();
        } catch (Throwable th) {
            th.printStackTrace();
            return 0;
        }
    }

    public void setParticleOverLifeModule(ParticleOverLifeModule particleOverLifeModule) {
        try {
            this.f12219a.mo15831a(particleOverLifeModule);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void setStartColor(ColorGenerate colorGenerate) {
        try {
            this.f12219a.mo15833a(colorGenerate);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
