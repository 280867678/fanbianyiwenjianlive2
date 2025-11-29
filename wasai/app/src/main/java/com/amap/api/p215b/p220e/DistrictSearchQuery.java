package com.amap.api.p215b.p220e;

import android.os.Parcel;
import android.os.Parcelable;
import com.amap.api.p215b.p216a.C2325co;

/* renamed from: com.amap.api.b.e.d */
/* loaded from: classes.dex */
public class DistrictSearchQuery implements Parcelable, Cloneable {
    public static final Parcelable.Creator<DistrictSearchQuery> CREATOR = new Parcelable.Creator<DistrictSearchQuery>() { // from class: com.amap.api.b.e.d.1
        /* renamed from: a */
        public DistrictSearchQuery createFromParcel(Parcel parcel) {
            DistrictSearchQuery dVar = new DistrictSearchQuery();
            dVar.m12995a(parcel.readString());
            dVar.m12992b(parcel.readString());
            dVar.m12996a(parcel.readInt());
            dVar.m12993b(parcel.readInt());
            boolean z = false;
            dVar.m12991b(parcel.readByte() == 1);
            dVar.m12994a(parcel.readByte() == 1);
            if (parcel.readByte() == 1) {
                z = true;
            }
            dVar.m12990c(z);
            return dVar;
        }

        /* renamed from: a */
        public DistrictSearchQuery[] newArray(int i) {
            return new DistrictSearchQuery[i];
        }
    };

    /* renamed from: c */
    private String f11532c;

    /* renamed from: d */
    private String f11533d;

    /* renamed from: a */
    private int f11530a = 1;

    /* renamed from: b */
    private int f11531b = 20;

    /* renamed from: e */
    private boolean f11534e = true;

    /* renamed from: f */
    private boolean f11535f = false;

    /* renamed from: g */
    private boolean f11536g = false;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* renamed from: a */
    public void m12994a(boolean z) {
        this.f11536g = z;
    }

    /* renamed from: a */
    public void m12996a(int i) {
        this.f11530a = i;
    }

    /* renamed from: b */
    public void m12993b(int i) {
        this.f11531b = i;
    }

    /* renamed from: a */
    public void m12995a(String str) {
        this.f11532c = str;
    }

    /* renamed from: b */
    public void m12992b(String str) {
        this.f11533d = str;
    }

    /* renamed from: b */
    public void m12991b(boolean z) {
        this.f11534e = z;
    }

    /* renamed from: c */
    public void m12990c(boolean z) {
        this.f11535f = z;
    }

    public int hashCode() {
        int i = 1231;
        int i2 = ((this.f11536g ? 1231 : 1237) + 31) * 31;
        String str = this.f11532c;
        int i3 = 0;
        int hashCode = (i2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f11533d;
        if (str2 != null) {
            i3 = str2.hashCode();
        }
        int i4 = (((((hashCode + i3) * 31) + this.f11530a) * 31) + this.f11531b) * 31;
        if (!this.f11534e) {
            i = 1237;
        }
        return i4 + i;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        DistrictSearchQuery dVar = (DistrictSearchQuery) obj;
        if (this.f11536g != dVar.f11536g) {
            return false;
        }
        String str = this.f11532c;
        if (str == null) {
            if (dVar.f11532c != null) {
                return false;
            }
        } else if (!str.equals(dVar.f11532c)) {
            return false;
        }
        return this.f11530a == dVar.f11530a && this.f11531b == dVar.f11531b && this.f11534e == dVar.f11534e;
    }

    /* renamed from: a */
    public DistrictSearchQuery clone() {
        try {
            super.clone();
        } catch (CloneNotSupportedException e) {
            C2325co.m13318a(e, "DistrictSearchQuery", "clone");
        }
        DistrictSearchQuery dVar = new DistrictSearchQuery();
        dVar.m12995a(this.f11532c);
        dVar.m12992b(this.f11533d);
        dVar.m12996a(this.f11530a);
        dVar.m12993b(this.f11531b);
        dVar.m12991b(this.f11534e);
        dVar.m12994a(this.f11536g);
        dVar.m12990c(this.f11535f);
        return dVar;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f11532c);
        parcel.writeString(this.f11533d);
        parcel.writeInt(this.f11530a);
        parcel.writeInt(this.f11531b);
        parcel.writeByte(this.f11534e ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f11536g ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f11535f ? (byte) 1 : (byte) 0);
    }
}
