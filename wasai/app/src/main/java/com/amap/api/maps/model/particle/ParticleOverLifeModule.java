package com.amap.api.maps.model.particle;

import android.os.Parcel;
import android.os.Parcelable;
import com.autonavi.amap.mapcore.AMapNativeParticleSystem;
import com.autonavi.amap.mapcore.AbstractNativeInstance;

/* loaded from: classes.dex */
public class ParticleOverLifeModule extends AbstractNativeInstance implements Parcelable {
    public static final Parcelable.Creator<ParticleOverLifeModule> CREATOR = new Parcelable.Creator<ParticleOverLifeModule>() { // from class: com.amap.api.maps.model.particle.ParticleOverLifeModule.1
        /* renamed from: a */
        public ParticleOverLifeModule createFromParcel(Parcel parcel) {
            return new ParticleOverLifeModule(parcel);
        }

        /* renamed from: a */
        public ParticleOverLifeModule[] newArray(int i) {
            return new ParticleOverLifeModule[i];
        }
    };

    /* renamed from: b */
    private RotationOverLife f12212b;

    /* renamed from: c */
    private SizeOverLife f12213c;

    /* renamed from: d */
    private ColorGenerate f12214d;

    /* renamed from: a */
    private VelocityGenerate f12211a = null;

    /* renamed from: e */
    private boolean f12215e = false;

    /* renamed from: f */
    private boolean f12216f = false;

    /* renamed from: g */
    private boolean f12217g = false;

    /* renamed from: h */
    private boolean f12218h = false;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    protected ParticleOverLifeModule(Parcel parcel) {
        this.nativeInstance = parcel.readLong();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.nativeInstance);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.autonavi.amap.mapcore.AbstractNativeInstance
    public void finalize() throws Throwable {
        super.finalize();
        if (this.nativeInstance != 0) {
            AMapNativeParticleSystem.nativeReleaseParticleOverLifeModule(this.nativeInstance);
            this.nativeInstance = 0L;
        }
    }

    public ParticleOverLifeModule() {
        createNativeInstace();
    }

    @Override // com.autonavi.amap.mapcore.AbstractNativeInstance
    public void createNativeInstace() {
        try {
            this.nativeInstance = AMapNativeParticleSystem.nativeCreateParticleOverLifeModule();
            if (this.f12215e) {
                setVelocityOverLife(this.f12211a);
                this.f12215e = false;
            }
            if (this.f12216f) {
                setRotateOverLife(this.f12212b);
                this.f12216f = false;
            }
            if (this.f12217g) {
                setSizeOverLife(this.f12213c);
                this.f12217g = false;
            }
            if (this.f12218h) {
                setColorGenerate(this.f12214d);
                this.f12218h = false;
            }
        } catch (Throwable unused) {
        }
    }

    public void setVelocityOverLife(VelocityGenerate velocityGenerate) {
        this.f12211a = velocityGenerate;
        if (this.nativeInstance != 0) {
            VelocityGenerate velocityGenerate2 = this.f12211a;
            if (velocityGenerate2 != null) {
                if (velocityGenerate2.getNativeInstance() == 0) {
                    this.f12211a.createNativeInstace();
                }
                AMapNativeParticleSystem.nativeSetOverLifeItem(this.nativeInstance, this.f12211a.getNativeInstance(), 0);
                return;
            }
            AMapNativeParticleSystem.nativeSetOverLifeItem(this.nativeInstance, 0L, 0);
            return;
        }
        this.f12215e = true;
    }

    public void setRotateOverLife(RotationOverLife rotationOverLife) {
        this.f12212b = rotationOverLife;
        if (this.nativeInstance != 0) {
            RotationOverLife rotationOverLife2 = this.f12212b;
            if (rotationOverLife2 != null) {
                if (rotationOverLife2.getNativeInstance() == 0) {
                    this.f12212b.createNativeInstace();
                }
                AMapNativeParticleSystem.nativeSetOverLifeItem(this.nativeInstance, this.f12212b.getNativeInstance(), 1);
                return;
            }
            AMapNativeParticleSystem.nativeSetOverLifeItem(this.nativeInstance, 0L, 1);
            return;
        }
        this.f12216f = true;
    }

    public void setSizeOverLife(SizeOverLife sizeOverLife) {
        this.f12213c = sizeOverLife;
        if (this.nativeInstance != 0) {
            SizeOverLife sizeOverLife2 = this.f12213c;
            if (sizeOverLife2 != null) {
                if (sizeOverLife2.getNativeInstance() == 0) {
                    this.f12213c.createNativeInstace();
                }
                AMapNativeParticleSystem.nativeSetOverLifeItem(this.nativeInstance, this.f12213c.getNativeInstance(), 2);
                return;
            }
            AMapNativeParticleSystem.nativeSetOverLifeItem(this.nativeInstance, 0L, 2);
            return;
        }
        this.f12217g = true;
    }

    public void setColorGenerate(ColorGenerate colorGenerate) {
        this.f12214d = colorGenerate;
        if (this.nativeInstance != 0) {
            ColorGenerate colorGenerate2 = this.f12214d;
            if (colorGenerate2 != null) {
                if (colorGenerate2.getNativeInstance() == 0) {
                    this.f12214d.createNativeInstace();
                }
                AMapNativeParticleSystem.nativeSetOverLifeItem(this.nativeInstance, this.f12214d.getNativeInstance(), 3);
                return;
            }
            AMapNativeParticleSystem.nativeSetOverLifeItem(this.nativeInstance, 0L, 3);
            return;
        }
        this.f12218h = true;
    }
}
