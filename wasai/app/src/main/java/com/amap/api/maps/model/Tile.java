package com.amap.api.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.autonavi.p231ae.gmap.maploader.Pools;

/* loaded from: classes.dex */
public final class Tile implements Parcelable {
    public static final TileCreator CREATOR = new TileCreator();

    /* renamed from: b */
    private static final Pools.SynchronizedPool<Tile> f12185b = new Pools.SynchronizedPool<>(18);

    /* renamed from: a */
    private final int f12186a;
    public final byte[] data;
    public final int height;
    public final int width;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public static Tile obtain(int i, int i2, byte[] bArr) {
        Tile acquire = f12185b.acquire();
        return acquire != null ? acquire : new Tile(i, i2, bArr);
    }

    public void recycle() {
        f12185b.release(this);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Tile(int i, int i2, int i3, byte[] bArr) {
        this.f12186a = i;
        this.width = i2;
        this.height = i3;
        this.data = bArr;
    }

    public Tile(int i, int i2, byte[] bArr) {
        this(1, i, i2, bArr);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f12186a);
        parcel.writeInt(this.width);
        parcel.writeInt(this.height);
        parcel.writeByteArray(this.data);
    }
}
