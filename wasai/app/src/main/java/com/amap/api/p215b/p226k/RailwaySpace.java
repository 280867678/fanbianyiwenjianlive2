package com.amap.api.p215b.p226k;

import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: com.amap.api.b.k.n */
/* loaded from: classes.dex */
public class RailwaySpace implements Parcelable {
    public static final Parcelable.Creator<RailwaySpace> CREATOR = new Parcelable.Creator<RailwaySpace>() { // from class: com.amap.api.b.k.n.1
        /* renamed from: a */
        public RailwaySpace createFromParcel(Parcel parcel) {
            return new RailwaySpace(parcel);
        }

        /* renamed from: a */
        public RailwaySpace[] newArray(int i) {
            return new RailwaySpace[i];
        }
    };

    /* renamed from: a */
    private String f11685a;

    /* renamed from: b */
    private float f11686b;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f11685a);
        parcel.writeFloat(this.f11686b);
    }

    protected RailwaySpace(Parcel parcel) {
        this.f11685a = parcel.readString();
        this.f11686b = parcel.readFloat();
    }
}
