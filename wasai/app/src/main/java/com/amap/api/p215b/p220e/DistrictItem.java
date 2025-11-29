package com.amap.api.p215b.p220e;

import android.os.Parcel;
import android.os.Parcelable;
import com.amap.api.p215b.p219d.LatLonPoint;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* renamed from: com.amap.api.b.e.a */
/* loaded from: classes.dex */
public final class DistrictItem implements Parcelable {
    public static final Parcelable.Creator<DistrictItem> CREATOR = new Parcelable.Creator<DistrictItem>() { // from class: com.amap.api.b.e.a.1
        /* renamed from: a */
        public DistrictItem createFromParcel(Parcel parcel) {
            return new DistrictItem(parcel);
        }

        /* renamed from: a */
        public DistrictItem[] newArray(int i) {
            return new DistrictItem[i];
        }
    };

    /* renamed from: a */
    private String f11519a;

    /* renamed from: b */
    private String f11520b;

    /* renamed from: c */
    private String f11521c;

    /* renamed from: d */
    private LatLonPoint f11522d;

    /* renamed from: e */
    private String f11523e;

    /* renamed from: f */
    private List<DistrictItem> f11524f;

    /* renamed from: g */
    private String[] f11525g;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f11519a);
        parcel.writeString(this.f11520b);
        parcel.writeString(this.f11521c);
        parcel.writeParcelable(this.f11522d, i);
        parcel.writeString(this.f11523e);
        parcel.writeTypedList(this.f11524f);
        parcel.writeInt(this.f11525g.length);
        parcel.writeStringArray(this.f11525g);
    }

    public DistrictItem() {
        this.f11524f = new ArrayList();
        this.f11525g = new String[0];
    }

    public DistrictItem(Parcel parcel) {
        this.f11524f = new ArrayList();
        this.f11525g = new String[0];
        this.f11519a = parcel.readString();
        this.f11520b = parcel.readString();
        this.f11521c = parcel.readString();
        this.f11522d = (LatLonPoint) parcel.readParcelable(LatLonPoint.class.getClassLoader());
        this.f11523e = parcel.readString();
        this.f11524f = parcel.createTypedArrayList(CREATOR);
        this.f11525g = new String[parcel.readInt()];
        parcel.readStringArray(this.f11525g);
    }

    public int hashCode() {
        String str = this.f11520b;
        int i = 0;
        int hashCode = ((str == null ? 0 : str.hashCode()) + 31) * 31;
        LatLonPoint bVar = this.f11522d;
        int hashCode2 = (hashCode + (bVar == null ? 0 : bVar.hashCode())) * 31;
        String str2 = this.f11519a;
        int hashCode3 = (((hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + Arrays.hashCode(this.f11525g)) * 31;
        List<DistrictItem> list = this.f11524f;
        int hashCode4 = (hashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        String str3 = this.f11523e;
        int hashCode5 = (hashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f11521c;
        if (str4 != null) {
            i = str4.hashCode();
        }
        return hashCode5 + i;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        DistrictItem aVar = (DistrictItem) obj;
        String str = this.f11520b;
        if (str == null) {
            if (aVar.f11520b != null) {
                return false;
            }
        } else if (!str.equals(aVar.f11520b)) {
            return false;
        }
        LatLonPoint bVar = this.f11522d;
        if (bVar == null) {
            if (aVar.f11522d != null) {
                return false;
            }
        } else if (!bVar.equals(aVar.f11522d)) {
            return false;
        }
        String str2 = this.f11519a;
        if (str2 == null) {
            if (aVar.f11519a != null) {
                return false;
            }
        } else if (!str2.equals(aVar.f11519a)) {
            return false;
        }
        if (!Arrays.equals(this.f11525g, aVar.f11525g)) {
            return false;
        }
        List<DistrictItem> list = this.f11524f;
        if (list == null) {
            if (aVar.f11524f != null) {
                return false;
            }
        } else if (!list.equals(aVar.f11524f)) {
            return false;
        }
        String str3 = this.f11523e;
        if (str3 == null) {
            if (aVar.f11523e != null) {
                return false;
            }
        } else if (!str3.equals(aVar.f11523e)) {
            return false;
        }
        String str4 = this.f11521c;
        if (str4 == null) {
            if (aVar.f11521c != null) {
                return false;
            }
        } else if (!str4.equals(aVar.f11521c)) {
            return false;
        }
        return true;
    }

    public String toString() {
        return "DistrictItem [mCitycode=" + this.f11519a + ", mAdcode=" + this.f11520b + ", mName=" + this.f11521c + ", mCenter=" + this.f11522d + ", mLevel=" + this.f11523e + ", mDistricts=" + this.f11524f + "]";
    }
}
