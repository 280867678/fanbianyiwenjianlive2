package com.amap.api.p215b.p226k;

import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: com.amap.api.b.k.d */
/* loaded from: classes.dex */
public class DistanceItem implements Parcelable {
    public static final Parcelable.Creator<DistanceItem> CREATOR = new Parcelable.Creator<DistanceItem>() { // from class: com.amap.api.b.k.d.1
        /* renamed from: a */
        public DistanceItem createFromParcel(Parcel parcel) {
            return new DistanceItem(parcel);
        }

        /* renamed from: a */
        public DistanceItem[] newArray(int i) {
            return new DistanceItem[i];
        }
    };

    /* renamed from: a */
    public final int f11646a;

    /* renamed from: b */
    public final int f11647b;

    /* renamed from: c */
    public final int f11648c;

    /* renamed from: d */
    private int f11649d;

    /* renamed from: e */
    private int f11650e;

    /* renamed from: f */
    private float f11651f;

    /* renamed from: g */
    private float f11652g;

    /* renamed from: h */
    private String f11653h;

    /* renamed from: i */
    private int f11654i;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f11649d);
        parcel.writeInt(this.f11650e);
        parcel.writeFloat(this.f11651f);
        parcel.writeFloat(this.f11652g);
        parcel.writeString(this.f11653h);
        parcel.writeInt(this.f11654i);
    }

    public DistanceItem() {
        this.f11646a = 1;
        this.f11647b = 2;
        this.f11648c = 3;
        this.f11649d = 1;
        this.f11650e = 1;
        this.f11651f = 0.0f;
        this.f11652g = 0.0f;
    }

    protected DistanceItem(Parcel parcel) {
        this.f11646a = 1;
        this.f11647b = 2;
        this.f11648c = 3;
        this.f11649d = 1;
        this.f11650e = 1;
        this.f11651f = 0.0f;
        this.f11652g = 0.0f;
        this.f11649d = parcel.readInt();
        this.f11650e = parcel.readInt();
        this.f11651f = parcel.readFloat();
        this.f11652g = parcel.readFloat();
        this.f11653h = parcel.readString();
        this.f11654i = parcel.readInt();
    }
}
