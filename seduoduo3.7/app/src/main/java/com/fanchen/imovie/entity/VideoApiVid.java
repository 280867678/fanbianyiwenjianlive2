package com.fanchen.imovie.entity;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public class VideoApiVid implements Parcelable {
    public static final Parcelable.Creator<VideoApiVid> CREATOR = new Parcelable.Creator<VideoApiVid>() { // from class: com.fanchen.imovie.entity.VideoApiVid.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public VideoApiVid createFromParcel(Parcel parcel) {
            return new VideoApiVid(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public VideoApiVid[] newArray(int i) {
            return new VideoApiVid[i];
        }
    };

    /* renamed from: a */
    public String f12817a;

    /* renamed from: b */
    public String f12818b;

    /* renamed from: c */
    public String f12819c;

    public VideoApiVid() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f12817a);
        parcel.writeString(this.f12818b);
        parcel.writeString(this.f12819c);
    }

    public VideoApiVid(Parcel parcel) {
        this.f12817a = parcel.readString();
        this.f12818b = parcel.readString();
        this.f12819c = parcel.readString();
    }
}
