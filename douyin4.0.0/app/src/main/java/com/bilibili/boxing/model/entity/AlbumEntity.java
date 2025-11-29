package com.bilibili.boxing.model.entity;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class AlbumEntity implements Parcelable {
    public static final Parcelable.Creator<AlbumEntity> CREATOR = new Parcelable.Creator<AlbumEntity>() { // from class: com.bilibili.boxing.model.entity.AlbumEntity.1
        /* renamed from: a */
        public AlbumEntity createFromParcel(Parcel parcel) {
            return new AlbumEntity(parcel);
        }

        /* renamed from: a */
        public AlbumEntity[] newArray(int i) {
            return new AlbumEntity[i];
        }
    };

    /* renamed from: a */
    public static final String f12036a = "";

    /* renamed from: b */
    public int f12037b;

    /* renamed from: c */
    public boolean f12038c;

    /* renamed from: d */
    public String f12039d;

    /* renamed from: e */
    public String f12040e;

    /* renamed from: f */
    public List<BaseMedia> f12041f;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public AlbumEntity() {
        this.f12037b = 0;
        this.f12041f = new ArrayList();
        this.f12038c = false;
    }

    /* renamed from: a */
    public static AlbumEntity m31797a() {
        AlbumEntity albumEntity = new AlbumEntity();
        albumEntity.f12039d = "";
        albumEntity.f12038c = true;
        return albumEntity;
    }

    /* renamed from: b */
    public boolean m31796b() {
        List<BaseMedia> list = this.f12041f;
        return list != null && list.size() > 0;
    }

    public String toString() {
        return "AlbumEntity{mCount=" + this.f12037b + ", mBucketName='" + this.f12040e + "', mImageList=" + this.f12041f + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f12039d);
        parcel.writeInt(this.f12037b);
        parcel.writeString(this.f12040e);
        parcel.writeList(this.f12041f);
        parcel.writeByte(this.f12038c ? (byte) 1 : (byte) 0);
    }

    protected AlbumEntity(Parcel parcel) {
        this.f12039d = parcel.readString();
        this.f12037b = parcel.readInt();
        this.f12040e = parcel.readString();
        this.f12041f = new ArrayList();
        parcel.readList(this.f12041f, BaseMedia.class.getClassLoader());
        this.f12038c = parcel.readByte() != 0;
    }
}
