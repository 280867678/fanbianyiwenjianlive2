package com.luck.picture.lib.entity;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class EventEntity implements Parcelable {
    public static final Parcelable.Creator<EventEntity> CREATOR = new Parcelable.Creator<EventEntity>() { // from class: com.luck.picture.lib.entity.EventEntity.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public EventEntity createFromParcel(Parcel parcel) {
            return new EventEntity(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public EventEntity[] newArray(int i2) {
            return new EventEntity[i2];
        }
    };
    public List<LocalMedia> medias;
    public int position;
    public int what;

    public EventEntity() {
        this.medias = new ArrayList();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        parcel.writeInt(this.what);
        parcel.writeInt(this.position);
        parcel.writeTypedList(this.medias);
    }

    public EventEntity(int i2) {
        this.medias = new ArrayList();
        this.what = i2;
    }

    public EventEntity(int i2, List<LocalMedia> list) {
        this.medias = new ArrayList();
        this.what = i2;
        this.medias = list;
    }

    public EventEntity(int i2, int i3) {
        this.medias = new ArrayList();
        this.what = i2;
        this.position = i3;
    }

    public EventEntity(int i2, List<LocalMedia> list, int i3) {
        this.medias = new ArrayList();
        this.what = i2;
        this.position = i3;
        this.medias = list;
    }

    public EventEntity(Parcel parcel) {
        this.medias = new ArrayList();
        this.what = parcel.readInt();
        this.position = parcel.readInt();
        this.medias = parcel.createTypedArrayList(LocalMedia.CREATOR);
    }
}
