package com.amap.api.maps.model.particle;

import android.os.Parcel;
import android.os.Parcelable;
import com.amap.api.maps.model.BitmapDescriptor;

/* loaded from: classes.dex */
public class ParticleOverlayOptions implements Parcelable, Cloneable {
    public static final Parcelable.Creator<ParticleOverlayOptions> CREATOR = new Parcelable.Creator<ParticleOverlayOptions>() { // from class: com.amap.api.maps.model.particle.ParticleOverlayOptions.1
        /* renamed from: a */
        public ParticleOverlayOptions createFromParcel(Parcel parcel) {
            return new ParticleOverlayOptions(parcel);
        }

        /* renamed from: a */
        public ParticleOverlayOptions[] newArray(int i) {
            return new ParticleOverlayOptions[i];
        }
    };

    /* renamed from: a */
    private BitmapDescriptor f12220a;

    /* renamed from: b */
    private float f12221b;

    /* renamed from: c */
    private int f12222c;

    /* renamed from: d */
    private boolean f12223d;

    /* renamed from: e */
    private long f12224e;

    /* renamed from: f */
    private long f12225f;

    /* renamed from: g */
    private ParticleEmissionModule f12226g;

    /* renamed from: h */
    private ParticleShapeModule f12227h;

    /* renamed from: i */
    private VelocityGenerate f12228i;

    /* renamed from: j */
    private ColorGenerate f12229j;

    /* renamed from: k */
    private ParticleOverLifeModule f12230k;

    /* renamed from: l */
    private int f12231l;

    /* renamed from: m */
    private int f12232m;

    /* renamed from: n */
    private boolean f12233n;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ParticleOverlayOptions() {
        this.f12221b = 1.0f;
        this.f12222c = 100;
        this.f12223d = true;
        this.f12224e = 5000L;
        this.f12225f = 5000L;
        this.f12228i = null;
        this.f12231l = 32;
        this.f12232m = 32;
        this.f12233n = true;
    }

    protected ParticleOverlayOptions(Parcel parcel) {
        this.f12221b = 1.0f;
        this.f12222c = 100;
        boolean z = true;
        this.f12223d = true;
        this.f12224e = 5000L;
        this.f12225f = 5000L;
        this.f12228i = null;
        this.f12231l = 32;
        this.f12232m = 32;
        this.f12233n = true;
        this.f12220a = (BitmapDescriptor) parcel.readParcelable(BitmapDescriptor.class.getClassLoader());
        this.f12221b = parcel.readFloat();
        this.f12222c = parcel.readInt();
        this.f12223d = parcel.readByte() != 0;
        this.f12224e = parcel.readLong();
        this.f12225f = parcel.readLong();
        this.f12231l = parcel.readInt();
        this.f12232m = parcel.readInt();
        this.f12233n = parcel.readByte() == 0 ? false : z;
    }

    public ParticleOverlayOptions icon(BitmapDescriptor bitmapDescriptor) {
        try {
            this.f12220a = bitmapDescriptor;
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return this;
    }

    public BitmapDescriptor getIcon() {
        return this.f12220a;
    }

    public int getMaxParticles() {
        return this.f12222c;
    }

    public ParticleOverlayOptions setMaxParticles(int i) {
        this.f12222c = i;
        return this;
    }

    public boolean isLoop() {
        return this.f12223d;
    }

    public ParticleOverlayOptions setLoop(boolean z) {
        this.f12223d = z;
        return this;
    }

    public long getDuration() {
        return this.f12224e;
    }

    public ParticleOverlayOptions setDuration(long j) {
        this.f12224e = j;
        return this;
    }

    public long getParticleLifeTime() {
        return this.f12225f;
    }

    public ParticleOverlayOptions setParticleLifeTime(long j) {
        this.f12225f = j;
        return this;
    }

    public ParticleEmissionModule getParticleEmissionModule() {
        return this.f12226g;
    }

    public ParticleOverlayOptions setParticleEmissionModule(ParticleEmissionModule particleEmissionModule) {
        this.f12226g = particleEmissionModule;
        return this;
    }

    public ParticleShapeModule getParticleShapeModule() {
        return this.f12227h;
    }

    public ParticleOverlayOptions setParticleShapeModule(ParticleShapeModule particleShapeModule) {
        this.f12227h = particleShapeModule;
        return this;
    }

    public VelocityGenerate getParticleStartSpeed() {
        return this.f12228i;
    }

    public ParticleOverlayOptions setParticleStartSpeed(VelocityGenerate velocityGenerate) {
        this.f12228i = velocityGenerate;
        return this;
    }

    public ParticleOverlayOptions setParticleStartColor(ColorGenerate colorGenerate) {
        this.f12229j = colorGenerate;
        return this;
    }

    public ColorGenerate getParticleStartColor() {
        return this.f12229j;
    }

    public ParticleOverlayOptions setParticleOverLifeModule(ParticleOverLifeModule particleOverLifeModule) {
        this.f12230k = particleOverLifeModule;
        return this;
    }

    public ParticleOverLifeModule getParticleOverLifeModule() {
        return this.f12230k;
    }

    public ParticleOverlayOptions setStartParticleSize(int i, int i2) {
        this.f12231l = i;
        this.f12232m = i2;
        return this;
    }

    public int getStartParticleW() {
        return this.f12231l;
    }

    public int getstartParticleH() {
        return this.f12232m;
    }

    public ParticleOverlayOptions zIndex(float f) {
        this.f12221b = f;
        return this;
    }

    public float getZIndex() {
        return this.f12221b;
    }

    public ParticleOverlayOptions setVisible(boolean z) {
        this.f12233n = z;
        return this;
    }

    public boolean isVisibile() {
        return this.f12233n;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.f12220a, i);
        parcel.writeFloat(this.f12221b);
        parcel.writeInt(this.f12222c);
        parcel.writeByte(this.f12223d ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.f12224e);
        parcel.writeLong(this.f12225f);
        parcel.writeInt(this.f12231l);
        parcel.writeInt(this.f12232m);
        parcel.writeByte(this.f12233n ? (byte) 1 : (byte) 0);
    }
}
