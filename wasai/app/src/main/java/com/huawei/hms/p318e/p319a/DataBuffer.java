package com.huawei.hms.p318e.p319a;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: com.huawei.hms.e.a.f */
/* loaded from: classes.dex */
public class DataBuffer implements Parcelable {
    public static final Parcelable.Creator<DataBuffer> CREATOR = new Parcelable.Creator<DataBuffer>() { // from class: com.huawei.hms.e.a.f.1
        /* renamed from: a */
        public DataBuffer createFromParcel(Parcel parcel) {
            return new DataBuffer(parcel);
        }

        /* renamed from: a */
        public DataBuffer[] newArray(int i) {
            return new DataBuffer[i];
        }
    };

    /* renamed from: a */
    public String f15572a;

    /* renamed from: b */
    public Bundle f15573b;

    /* renamed from: c */
    private int f15574c;

    /* renamed from: d */
    private Bundle f15575d;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    private DataBuffer(Parcel parcel) {
        this.f15573b = null;
        this.f15574c = 1;
        this.f15575d = null;
        m9031a(parcel);
    }

    public DataBuffer() {
        this.f15573b = null;
        this.f15574c = 1;
        this.f15575d = null;
    }

    public DataBuffer(String str, int i) {
        this.f15573b = null;
        this.f15574c = 1;
        this.f15575d = null;
        this.f15572a = str;
        this.f15574c = i;
    }

    /* renamed from: a */
    private static ClassLoader m9030a(Class cls) {
        return cls.getClassLoader();
    }

    /* renamed from: a */
    public DataBuffer m9032a(Bundle bundle) {
        this.f15575d = bundle;
        return this;
    }

    /* renamed from: a */
    public Bundle m9033a() {
        return this.f15575d;
    }

    /* renamed from: b */
    public int m9029b() {
        return this.f15575d == null ? 0 : 1;
    }

    /* renamed from: a */
    private void m9031a(Parcel parcel) {
        this.f15574c = parcel.readInt();
        this.f15572a = parcel.readString();
        this.f15573b = parcel.readBundle(m9030a(Bundle.class));
        this.f15575d = parcel.readBundle(m9030a(Bundle.class));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f15574c);
        parcel.writeString(this.f15572a);
        parcel.writeBundle(this.f15573b);
        parcel.writeBundle(this.f15575d);
    }

    /* renamed from: c */
    public int m9028c() {
        return this.f15574c;
    }
}
