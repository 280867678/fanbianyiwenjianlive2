package com.bilibili.boxing.model.entity;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class AlbumEntity implements Parcelable {
    public static final Parcelable.Creator<AlbumEntity> CREATOR = new a();
    public static final String t0 = "";
    public int o0;
    public boolean p0;
    public String q0;
    public String r0;
    public List<BaseMedia> s0;

    /* loaded from: classes.dex */
    static class a implements Parcelable.Creator<AlbumEntity> {
        a() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AlbumEntity createFromParcel(Parcel parcel) {
            return new AlbumEntity(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AlbumEntity[] newArray(int i) {
            return new AlbumEntity[i];
        }
    }

    public AlbumEntity() {
        this.o0 = 0;
        this.s0 = new ArrayList();
        this.p0 = false;
    }

    public static AlbumEntity b() {
        AlbumEntity albumEntity = new AlbumEntity();
        albumEntity.q0 = "";
        albumEntity.p0 = true;
        return albumEntity;
    }

    public boolean a() {
        List<BaseMedia> list = this.s0;
        return list != null && list.size() > 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return "AlbumEntity{mCount=" + this.o0 + ", mBucketName='" + this.r0 + "', mImageList=" + this.s0 + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.q0);
        parcel.writeInt(this.o0);
        parcel.writeString(this.r0);
        parcel.writeList(this.s0);
        parcel.writeByte(this.p0 ? (byte) 1 : (byte) 0);
    }

    protected AlbumEntity(Parcel parcel) {
        this.q0 = parcel.readString();
        this.o0 = parcel.readInt();
        this.r0 = parcel.readString();
        this.s0 = new ArrayList();
        parcel.readList(this.s0, BaseMedia.class.getClassLoader());
        this.p0 = parcel.readByte() != 0;
    }
}
