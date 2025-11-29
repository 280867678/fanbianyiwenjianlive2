package com.amap.api.p215b.p226k;

import android.os.Parcel;
import android.os.Parcelable;
import com.amap.api.p215b.p219d.LatLonPoint;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.amap.api.b.k.z */
/* loaded from: classes.dex */
public class TMC implements Parcelable {
    public static final Parcelable.Creator<TMC> CREATOR = new Parcelable.Creator<TMC>() { // from class: com.amap.api.b.k.z.1
        /* renamed from: a */
        public TMC[] newArray(int i) {
            return null;
        }

        /* renamed from: a */
        public TMC createFromParcel(Parcel parcel) {
            return new TMC(parcel);
        }
    };

    /* renamed from: a */
    private int f11750a;

    /* renamed from: b */
    private String f11751b;

    /* renamed from: c */
    private List<LatLonPoint> f11752c;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f11750a);
        parcel.writeString(this.f11751b);
        parcel.writeTypedList(this.f11752c);
    }

    public TMC(Parcel parcel) {
        this.f11752c = new ArrayList();
        this.f11750a = parcel.readInt();
        this.f11751b = parcel.readString();
        this.f11752c = parcel.createTypedArrayList(LatLonPoint.CREATOR);
    }

    public TMC() {
        this.f11752c = new ArrayList();
    }
}
