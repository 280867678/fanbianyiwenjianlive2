package com.amap.api.p215b.p220e;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* renamed from: com.amap.api.b.e.b */
/* loaded from: classes.dex */
public final class DistrictResult implements Parcelable {

    /* renamed from: a */
    public Parcelable.Creator<DistrictResult> f11526a;

    /* renamed from: b */
    private DistrictSearchQuery f11527b;

    /* renamed from: c */
    private ArrayList<DistrictItem> f11528c;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public DistrictResult() {
        this.f11528c = new ArrayList<>();
        this.f11526a = new Parcelable.Creator<DistrictResult>() { // from class: com.amap.api.b.e.b.1
            /* renamed from: a */
            public DistrictResult createFromParcel(Parcel parcel) {
                return new DistrictResult(parcel);
            }

            /* renamed from: a */
            public DistrictResult[] newArray(int i) {
                return new DistrictResult[i];
            }
        };
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.f11527b, i);
        parcel.writeTypedList(this.f11528c);
    }

    protected DistrictResult(Parcel parcel) {
        this.f11528c = new ArrayList<>();
        this.f11526a = new Parcelable.Creator<DistrictResult>() { // from class: com.amap.api.b.e.b.1
            /* renamed from: a */
            public DistrictResult createFromParcel(Parcel parcel2) {
                return new DistrictResult(parcel2);
            }

            /* renamed from: a */
            public DistrictResult[] newArray(int i) {
                return new DistrictResult[i];
            }
        };
        this.f11527b = (DistrictSearchQuery) parcel.readParcelable(DistrictSearchQuery.class.getClassLoader());
        this.f11528c = parcel.createTypedArrayList(DistrictItem.CREATOR);
    }

    public int hashCode() {
        DistrictSearchQuery dVar = this.f11527b;
        int i = 0;
        int hashCode = ((dVar == null ? 0 : dVar.hashCode()) + 31) * 31;
        ArrayList<DistrictItem> arrayList = this.f11528c;
        if (arrayList != null) {
            i = arrayList.hashCode();
        }
        return hashCode + i;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        DistrictResult bVar = (DistrictResult) obj;
        DistrictSearchQuery dVar = this.f11527b;
        if (dVar == null) {
            if (bVar.f11527b != null) {
                return false;
            }
        } else if (!dVar.equals(bVar.f11527b)) {
            return false;
        }
        ArrayList<DistrictItem> arrayList = this.f11528c;
        if (arrayList == null) {
            if (bVar.f11528c != null) {
                return false;
            }
        } else if (!arrayList.equals(bVar.f11528c)) {
            return false;
        }
        return true;
    }

    public String toString() {
        return "DistrictResult [mDisQuery=" + this.f11527b + ", mDistricts=" + this.f11528c + "]";
    }
}
