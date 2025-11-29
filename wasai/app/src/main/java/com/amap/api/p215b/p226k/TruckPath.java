package com.amap.api.p215b.p226k;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* renamed from: com.amap.api.b.k.ab */
/* loaded from: classes.dex */
public class TruckPath implements Parcelable {
    public static final Parcelable.Creator<TruckPath> CREATOR = new Parcelable.Creator<TruckPath>() { // from class: com.amap.api.b.k.ab.1
        /* renamed from: a */
        public TruckPath createFromParcel(Parcel parcel) {
            return new TruckPath(parcel);
        }

        /* renamed from: a */
        public TruckPath[] newArray(int i) {
            return new TruckPath[i];
        }
    };

    /* renamed from: a */
    private float f11602a;

    /* renamed from: b */
    private long f11603b;

    /* renamed from: c */
    private String f11604c;

    /* renamed from: d */
    private float f11605d;

    /* renamed from: e */
    private float f11606e;

    /* renamed from: f */
    private int f11607f;

    /* renamed from: g */
    private int f11608g;

    /* renamed from: h */
    private List<TruckStep> f11609h;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public TruckPath() {
    }

    protected TruckPath(Parcel parcel) {
        this.f11602a = parcel.readFloat();
        this.f11603b = parcel.readLong();
        this.f11604c = parcel.readString();
        this.f11605d = parcel.readFloat();
        this.f11606e = parcel.readFloat();
        this.f11607f = parcel.readInt();
        this.f11608g = parcel.readInt();
        this.f11609h = parcel.createTypedArrayList(TruckStep.CREATOR);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeFloat(this.f11602a);
        parcel.writeLong(this.f11603b);
        parcel.writeString(this.f11604c);
        parcel.writeFloat(this.f11605d);
        parcel.writeFloat(this.f11606e);
        parcel.writeInt(this.f11607f);
        parcel.writeInt(this.f11608g);
        parcel.writeTypedList(this.f11609h);
    }
}
