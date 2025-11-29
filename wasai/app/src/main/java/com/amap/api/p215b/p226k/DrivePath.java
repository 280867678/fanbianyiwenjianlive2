package com.amap.api.p215b.p226k;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.amap.api.b.k.i */
/* loaded from: classes.dex */
public class DrivePath extends Path implements Parcelable {
    public static final Parcelable.Creator<DrivePath> CREATOR = new Parcelable.Creator<DrivePath>() { // from class: com.amap.api.b.k.i.1
        /* renamed from: a */
        public DrivePath[] newArray(int i) {
            return null;
        }

        /* renamed from: a */
        public DrivePath createFromParcel(Parcel parcel) {
            return new DrivePath(parcel);
        }
    };

    /* renamed from: a */
    private String f11660a;

    /* renamed from: b */
    private float f11661b;

    /* renamed from: c */
    private float f11662c;

    /* renamed from: d */
    private int f11663d;

    /* renamed from: e */
    private List<DriveStep> f11664e;

    @Override // com.amap.api.p215b.p226k.Path, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.amap.api.p215b.p226k.Path, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.f11660a);
        parcel.writeFloat(this.f11661b);
        parcel.writeFloat(this.f11662c);
        parcel.writeTypedList(this.f11664e);
        parcel.writeInt(this.f11663d);
    }

    public DrivePath(Parcel parcel) {
        super(parcel);
        this.f11664e = new ArrayList();
        this.f11660a = parcel.readString();
        this.f11661b = parcel.readFloat();
        this.f11662c = parcel.readFloat();
        this.f11664e = parcel.createTypedArrayList(DriveStep.CREATOR);
        this.f11663d = parcel.readInt();
    }

    public DrivePath() {
        this.f11664e = new ArrayList();
    }
}
