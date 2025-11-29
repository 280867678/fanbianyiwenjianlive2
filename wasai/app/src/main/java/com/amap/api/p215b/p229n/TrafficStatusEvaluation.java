package com.amap.api.p215b.p229n;

import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: com.amap.api.b.n.b */
/* loaded from: classes.dex */
public class TrafficStatusEvaluation implements Parcelable {
    public static final Parcelable.Creator<TrafficStatusEvaluation> CREATOR = new Parcelable.Creator<TrafficStatusEvaluation>() { // from class: com.amap.api.b.n.b.1
        /* renamed from: a */
        public TrafficStatusEvaluation createFromParcel(Parcel parcel) {
            return new TrafficStatusEvaluation(parcel);
        }

        /* renamed from: a */
        public TrafficStatusEvaluation[] newArray(int i) {
            return new TrafficStatusEvaluation[i];
        }
    };

    /* renamed from: a */
    private String f11759a;

    /* renamed from: b */
    private String f11760b;

    /* renamed from: c */
    private String f11761c;

    /* renamed from: d */
    private String f11762d;

    /* renamed from: e */
    private String f11763e;

    /* renamed from: f */
    private String f11764f;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public TrafficStatusEvaluation() {
    }

    protected TrafficStatusEvaluation(Parcel parcel) {
        this.f11759a = parcel.readString();
        this.f11760b = parcel.readString();
        this.f11761c = parcel.readString();
        this.f11762d = parcel.readString();
        this.f11763e = parcel.readString();
        this.f11764f = parcel.readString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f11759a);
        parcel.writeString(this.f11760b);
        parcel.writeString(this.f11761c);
        parcel.writeString(this.f11762d);
        parcel.writeString(this.f11763e);
        parcel.writeString(this.f11764f);
    }
}
