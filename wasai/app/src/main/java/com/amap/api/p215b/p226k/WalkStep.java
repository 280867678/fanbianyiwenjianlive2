package com.amap.api.p215b.p226k;

import android.os.Parcel;
import android.os.Parcelable;
import com.amap.api.p215b.p219d.LatLonPoint;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.amap.api.b.k.ag */
/* loaded from: classes.dex */
public class WalkStep implements Parcelable {
    public static final Parcelable.Creator<WalkStep> CREATOR = new Parcelable.Creator<WalkStep>() { // from class: com.amap.api.b.k.ag.1
        /* renamed from: a */
        public WalkStep[] newArray(int i) {
            return null;
        }

        /* renamed from: a */
        public WalkStep createFromParcel(Parcel parcel) {
            return new WalkStep(parcel);
        }
    };

    /* renamed from: a */
    private String f11629a;

    /* renamed from: b */
    private String f11630b;

    /* renamed from: c */
    private String f11631c;

    /* renamed from: d */
    private float f11632d;

    /* renamed from: e */
    private float f11633e;

    /* renamed from: f */
    private List<LatLonPoint> f11634f;

    /* renamed from: g */
    private String f11635g;

    /* renamed from: h */
    private String f11636h;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f11629a);
        parcel.writeString(this.f11630b);
        parcel.writeString(this.f11631c);
        parcel.writeFloat(this.f11632d);
        parcel.writeFloat(this.f11633e);
        parcel.writeTypedList(this.f11634f);
        parcel.writeString(this.f11635g);
        parcel.writeString(this.f11636h);
    }

    public WalkStep(Parcel parcel) {
        this.f11634f = new ArrayList();
        this.f11629a = parcel.readString();
        this.f11630b = parcel.readString();
        this.f11631c = parcel.readString();
        this.f11632d = parcel.readFloat();
        this.f11633e = parcel.readFloat();
        this.f11634f = parcel.createTypedArrayList(LatLonPoint.CREATOR);
        this.f11635g = parcel.readString();
        this.f11636h = parcel.readString();
    }

    public WalkStep() {
        this.f11634f = new ArrayList();
    }
}
