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
    public static final String f10504a = "";

    /* renamed from: b */
    public int f10505b;

    /* renamed from: c */
    public boolean f10506c;

    /* renamed from: d */
    public String f10507d;

    /* renamed from: e */
    public String f10508e;

    /* renamed from: f */
    public List<BaseMedia> f10509f;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public AlbumEntity() {
        this.f10505b = 0;
        this.f10509f = new ArrayList();
        this.f10506c = false;
    }

    /* renamed from: a */
    public static AlbumEntity m27951a() {
        AlbumEntity albumEntity = new AlbumEntity();
        albumEntity.f10507d = "";
        albumEntity.f10506c = true;
        return albumEntity;
    }

    /* renamed from: b */
    public boolean m27950b() {
        List<BaseMedia> list = this.f10509f;
        return list != null && list.size() > 0;
    }

    public String toString() {
        return "AlbumEntity{mCount=" + this.f10505b + ", mBucketName='" + this.f10508e + "', mImageList=" + this.f10509f + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f10507d);
        parcel.writeInt(this.f10505b);
        parcel.writeString(this.f10508e);
        parcel.writeList(this.f10509f);
        parcel.writeByte(this.f10506c ? (byte) 1 : (byte) 0);
    }

    protected AlbumEntity(Parcel parcel) {
        this.f10507d = parcel.readString();
        this.f10505b = parcel.readInt();
        this.f10508e = parcel.readString();
        this.f10509f = new ArrayList();
        parcel.readList(this.f10509f, BaseMedia.class.getClassLoader());
        this.f10506c = parcel.readByte() != 0;
    }
}
