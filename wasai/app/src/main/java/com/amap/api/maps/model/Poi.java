package com.amap.api.maps.model;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public class Poi implements Parcelable {
    public static final PoiCreator CREATOR = new PoiCreator();

    /* renamed from: a */
    private final String f12124a;

    /* renamed from: b */
    private final LatLng f12125b;

    /* renamed from: c */
    private final String f12126c;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public Poi(String str, LatLng latLng, String str2) {
        this.f12124a = str;
        this.f12125b = latLng;
        this.f12126c = str2;
    }

    public String getName() {
        return this.f12124a;
    }

    public LatLng getCoordinate() {
        return this.f12125b;
    }

    public String getPoiId() {
        return this.f12126c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof Poi)) {
            return false;
        }
        Poi poi = (Poi) obj;
        return poi.getName().equals(this.f12124a) && poi.getCoordinate().equals(this.f12125b) && poi.getPoiId().equals(this.f12126c);
    }

    public String toString() {
        return "poiid " + this.f12126c + " name:" + this.f12124a + "  coordinate:" + this.f12125b.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f12124a);
        parcel.writeParcelable(this.f12125b, i);
        parcel.writeString(this.f12126c);
    }

    public int hashCode() {
        return super.hashCode();
    }
}
