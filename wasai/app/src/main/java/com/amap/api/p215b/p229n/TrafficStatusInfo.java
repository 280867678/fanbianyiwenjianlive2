package com.amap.api.p215b.p229n;

import android.os.Parcel;
import android.os.Parcelable;
import com.amap.api.p215b.p219d.LatLonPoint;
import java.util.List;

/* renamed from: com.amap.api.b.n.c */
/* loaded from: classes.dex */
public class TrafficStatusInfo implements Parcelable {
    public static final Parcelable.Creator<TrafficStatusInfo> CREATOR = new Parcelable.Creator<TrafficStatusInfo>() { // from class: com.amap.api.b.n.c.1
        /* renamed from: a */
        public TrafficStatusInfo createFromParcel(Parcel parcel) {
            return new TrafficStatusInfo(parcel);
        }

        /* renamed from: a */
        public TrafficStatusInfo[] newArray(int i) {
            return new TrafficStatusInfo[i];
        }
    };

    /* renamed from: a */
    private String f11765a;

    /* renamed from: b */
    private String f11766b;

    /* renamed from: c */
    private String f11767c;

    /* renamed from: d */
    private int f11768d;

    /* renamed from: e */
    private float f11769e;

    /* renamed from: f */
    private String f11770f;

    /* renamed from: g */
    private List<LatLonPoint> f11771g;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public TrafficStatusInfo() {
    }

    protected TrafficStatusInfo(Parcel parcel) {
        this.f11765a = parcel.readString();
        this.f11766b = parcel.readString();
        this.f11767c = parcel.readString();
        this.f11768d = parcel.readInt();
        this.f11769e = parcel.readFloat();
        this.f11770f = parcel.readString();
        this.f11771g = parcel.readArrayList(TrafficStatusInfo.class.getClassLoader());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f11765a);
        parcel.writeString(this.f11766b);
        parcel.writeString(this.f11767c);
        parcel.writeInt(this.f11768d);
        parcel.writeFloat(this.f11769e);
        parcel.writeString(this.f11770f);
        parcel.writeTypedList(this.f11771g);
    }
}
