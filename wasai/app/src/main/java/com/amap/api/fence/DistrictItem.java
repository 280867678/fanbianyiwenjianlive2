package com.amap.api.fence;

import android.os.Parcel;
import android.os.Parcelable;
import com.amap.api.location.DPoint;
import java.util.List;

/* loaded from: classes.dex */
public class DistrictItem implements Parcelable {
    public static final Parcelable.Creator<DistrictItem> CREATOR = new Parcelable.Creator<DistrictItem>() { // from class: com.amap.api.fence.DistrictItem.1
        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ DistrictItem createFromParcel(Parcel parcel) {
            return new DistrictItem(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ DistrictItem[] newArray(int i) {
            return new DistrictItem[i];
        }
    };

    /* renamed from: a */
    private String f11775a;

    /* renamed from: b */
    private String f11776b;

    /* renamed from: c */
    private String f11777c;

    /* renamed from: d */
    private List<DPoint> f11778d;

    public DistrictItem() {
        this.f11775a = "";
        this.f11776b = null;
        this.f11777c = null;
        this.f11778d = null;
    }

    protected DistrictItem(Parcel parcel) {
        this.f11775a = "";
        this.f11776b = null;
        this.f11777c = null;
        this.f11778d = null;
        this.f11775a = parcel.readString();
        this.f11776b = parcel.readString();
        this.f11777c = parcel.readString();
        this.f11778d = parcel.createTypedArrayList(DPoint.CREATOR);
    }

    public static Parcelable.Creator<DistrictItem> getCreator() {
        return CREATOR;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getAdcode() {
        return this.f11777c;
    }

    public String getCitycode() {
        return this.f11776b;
    }

    public String getDistrictName() {
        return this.f11775a;
    }

    public List<DPoint> getPolyline() {
        return this.f11778d;
    }

    public void setAdcode(String str) {
        this.f11777c = str;
    }

    public void setCitycode(String str) {
        this.f11776b = str;
    }

    public void setDistrictName(String str) {
        this.f11775a = str;
    }

    public void setPolyline(List<DPoint> list) {
        this.f11778d = list;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f11775a);
        parcel.writeString(this.f11776b);
        parcel.writeString(this.f11777c);
        parcel.writeTypedList(this.f11778d);
    }
}
