package com.amap.api.p215b.p226k;

import android.os.Parcel;
import android.os.Parcelable;
import com.amap.api.p215b.p219d.LatLonPoint;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.amap.api.b.k.r */
/* loaded from: classes.dex */
public class RideStep implements Parcelable {
    public static final Parcelable.Creator<RideStep> CREATOR = new Parcelable.Creator<RideStep>() { // from class: com.amap.api.b.k.r.1
        /* renamed from: a */
        public RideStep createFromParcel(Parcel parcel) {
            return new RideStep(parcel);
        }

        /* renamed from: a */
        public RideStep[] newArray(int i) {
            return new RideStep[i];
        }
    };

    /* renamed from: a */
    private String f11698a;

    /* renamed from: b */
    private String f11699b;

    /* renamed from: c */
    private String f11700c;

    /* renamed from: d */
    private float f11701d;

    /* renamed from: e */
    private float f11702e;

    /* renamed from: f */
    private List<LatLonPoint> f11703f;

    /* renamed from: g */
    private String f11704g;

    /* renamed from: h */
    private String f11705h;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public RideStep() {
        this.f11703f = new ArrayList();
    }

    protected RideStep(Parcel parcel) {
        this.f11703f = new ArrayList();
        this.f11698a = parcel.readString();
        this.f11699b = parcel.readString();
        this.f11700c = parcel.readString();
        this.f11701d = parcel.readFloat();
        this.f11702e = parcel.readFloat();
        this.f11703f = parcel.createTypedArrayList(LatLonPoint.CREATOR);
        this.f11704g = parcel.readString();
        this.f11705h = parcel.readString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f11698a);
        parcel.writeString(this.f11699b);
        parcel.writeString(this.f11700c);
        parcel.writeFloat(this.f11701d);
        parcel.writeFloat(this.f11702e);
        parcel.writeTypedList(this.f11703f);
        parcel.writeString(this.f11704g);
        parcel.writeString(this.f11705h);
    }
}
