package com.luck.picture.lib.entity;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class EventEntity implements Parcelable {
    public static final Parcelable.Creator<EventEntity> CREATOR = new a();
    public int a;
    public int b;
    public List<LocalMedia> c;

    /* loaded from: classes.dex */
    static class a implements Parcelable.Creator<EventEntity> {
        a() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public EventEntity createFromParcel(Parcel parcel) {
            return new EventEntity(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public EventEntity[] newArray(int i) {
            return new EventEntity[i];
        }
    }

    public EventEntity() {
        this.c = new ArrayList();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.a);
        parcel.writeInt(this.b);
        parcel.writeTypedList(this.c);
    }

    public EventEntity(int i) {
        this.c = new ArrayList();
        this.a = i;
    }

    public EventEntity(int i, List<LocalMedia> list) {
        this.c = new ArrayList();
        this.a = i;
        this.c = list;
    }

    public EventEntity(int i, List<LocalMedia> list, int i2) {
        this.c = new ArrayList();
        this.a = i;
        this.b = i2;
        this.c = list;
    }

    protected EventEntity(Parcel parcel) {
        this.c = new ArrayList();
        this.a = parcel.readInt();
        this.b = parcel.readInt();
        this.c = parcel.createTypedArrayList(LocalMedia.CREATOR);
    }
}
