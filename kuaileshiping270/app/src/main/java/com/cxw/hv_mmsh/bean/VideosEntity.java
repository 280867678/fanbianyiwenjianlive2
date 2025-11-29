package com.cxw.hv_mmsh.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes5.dex */
public final class VideosEntity implements Parcelable {
    public static final Parcelable.Creator<VideosEntity> CREATOR = new Creator();
    public final String domain;
    public final int total;
    @SerializedName(alternate = {"data"}, value = "list")
    public final List<Video> video;

    /* loaded from: classes5.dex */
    public static class Creator implements Parcelable.Creator<VideosEntity> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final VideosEntity createFromParcel(Parcel parcel) {
            C1907tw.OooO0o0(parcel, "in");
            String readString = parcel.readString();
            int readInt = parcel.readInt();
            int readInt2 = parcel.readInt();
            ArrayList arrayList = new ArrayList(readInt2);
            while (readInt2 != 0) {
                arrayList.add(Video.CREATOR.createFromParcel(parcel));
                readInt2--;
            }
            return new VideosEntity(readString, readInt, arrayList);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final VideosEntity[] newArray(int i) {
            return new VideosEntity[i];
        }
    }

    public VideosEntity(String str, int i, List<Video> list) {
        C1907tw.OooO0o0(str, "domain");
        C1907tw.OooO0o0(list, "video");
        this.domain = str;
        this.total = i;
        this.video = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ VideosEntity copy$default(VideosEntity videosEntity, String str, int i, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = videosEntity.domain;
        }
        if ((i2 & 2) != 0) {
            i = videosEntity.total;
        }
        if ((i2 & 4) != 0) {
            list = videosEntity.video;
        }
        return videosEntity.copy(str, i, list);
    }

    public final String component1() {
        return this.domain;
    }

    public final int component2() {
        return this.total;
    }

    public final List<Video> component3() {
        return this.video;
    }

    public final VideosEntity copy(String str, int i, List<Video> list) {
        C1907tw.OooO0o0(str, "domain");
        C1907tw.OooO0o0(list, "video");
        return new VideosEntity(str, i, list);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VideosEntity)) {
            return false;
        }
        VideosEntity videosEntity = (VideosEntity) obj;
        return C1907tw.OooO00o(this.domain, videosEntity.domain) && this.total == videosEntity.total && C1907tw.OooO00o(this.video, videosEntity.video);
    }

    public final String getDomain() {
        return this.domain;
    }

    public final int getTotal() {
        return this.total;
    }

    public final List<Video> getVideo() {
        return this.video;
    }

    public int hashCode() {
        String str = this.domain;
        int i = 0;
        int hashCode = (((str != null ? str.hashCode() : 0) * 31) + this.total) * 31;
        List<Video> list = this.video;
        if (list != null) {
            i = list.hashCode();
        }
        return hashCode + i;
    }

    public String toString() {
        return "VideosEntity(domain=" + this.domain + ", total=" + this.total + ", video=" + this.video + ")";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C1907tw.OooO0o0(parcel, "parcel");
        parcel.writeString(this.domain);
        parcel.writeInt(this.total);
        List<Video> list = this.video;
        parcel.writeInt(list.size());
        for (Video video : list) {
            video.writeToParcel(parcel, 0);
        }
    }
}
