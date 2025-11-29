package com.amap.api.p215b.p229n;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* renamed from: com.amap.api.b.n.d */
/* loaded from: classes.dex */
public class TrafficStatusResult implements Parcelable {
    public static final Parcelable.Creator<TrafficStatusResult> CREATOR = new Parcelable.Creator<TrafficStatusResult>() { // from class: com.amap.api.b.n.d.1
        /* renamed from: a */
        public TrafficStatusResult createFromParcel(Parcel parcel) {
            return new TrafficStatusResult(parcel);
        }

        /* renamed from: a */
        public TrafficStatusResult[] newArray(int i) {
            return new TrafficStatusResult[i];
        }
    };

    /* renamed from: a */
    private String f11772a;

    /* renamed from: b */
    private TrafficStatusEvaluation f11773b;

    /* renamed from: c */
    private List<TrafficStatusInfo> f11774c;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public TrafficStatusResult() {
    }

    protected TrafficStatusResult(Parcel parcel) {
        this.f11772a = parcel.readString();
        this.f11773b = (TrafficStatusEvaluation) parcel.readParcelable(TrafficStatusEvaluation.class.getClassLoader());
        this.f11774c = parcel.createTypedArrayList(TrafficStatusInfo.CREATOR);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f11772a);
        parcel.writeParcelable(this.f11773b, i);
        parcel.writeTypedList(this.f11774c);
    }
}
