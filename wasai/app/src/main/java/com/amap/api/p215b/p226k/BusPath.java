package com.amap.api.p215b.p226k;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.amap.api.b.k.a */
/* loaded from: classes.dex */
public class BusPath extends Path implements Parcelable {
    public static final Parcelable.Creator<BusPath> CREATOR = new Parcelable.Creator<BusPath>() { // from class: com.amap.api.b.k.a.1
        /* renamed from: a */
        public BusPath[] newArray(int i) {
            return null;
        }

        /* renamed from: a */
        public BusPath createFromParcel(Parcel parcel) {
            return new BusPath(parcel);
        }
    };

    /* renamed from: a */
    private float f11591a;

    /* renamed from: b */
    private boolean f11592b;

    /* renamed from: c */
    private float f11593c;

    /* renamed from: d */
    private float f11594d;

    /* renamed from: e */
    private List<BusStep> f11595e;

    @Override // com.amap.api.p215b.p226k.Path, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.amap.api.p215b.p226k.Path, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeFloat(this.f11591a);
        parcel.writeBooleanArray(new boolean[]{this.f11592b});
        parcel.writeFloat(this.f11593c);
        parcel.writeFloat(this.f11594d);
        parcel.writeTypedList(this.f11595e);
    }

    public BusPath(Parcel parcel) {
        super(parcel);
        this.f11595e = new ArrayList();
        this.f11591a = parcel.readFloat();
        boolean[] zArr = new boolean[1];
        parcel.readBooleanArray(zArr);
        this.f11592b = zArr[0];
        this.f11593c = parcel.readFloat();
        this.f11594d = parcel.readFloat();
        this.f11595e = parcel.createTypedArrayList(BusStep.CREATOR);
    }

    public BusPath() {
        this.f11595e = new ArrayList();
    }
}
