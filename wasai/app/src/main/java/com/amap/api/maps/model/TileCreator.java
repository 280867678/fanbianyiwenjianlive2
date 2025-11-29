package com.amap.api.maps.model;

import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: com.amap.api.maps.model.b */
/* loaded from: classes.dex */
class TileCreator implements Parcelable.Creator<Tile> {
    /* renamed from: a */
    public Tile createFromParcel(Parcel parcel) {
        return new Tile(parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.createByteArray());
    }

    /* renamed from: a */
    public Tile[] newArray(int i) {
        return new Tile[i];
    }
}
