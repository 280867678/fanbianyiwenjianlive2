package com.basics.frame.bean;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;
import p423f.p437x.p439c.C7234l;

/* loaded from: classes.dex */
public final class VideoLocalBean implements Parcelable {
    public static final Parcelable.Creator<VideoLocalBean> CREATOR = new Creator();
    private final int position;
    private final List<ShortVideoBean> videoList;

    /* loaded from: classes.dex */
    public static final class Creator implements Parcelable.Creator<VideoLocalBean> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        /* renamed from: createFromParcel */
        public final VideoLocalBean mo33087createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            C7234l.m30617e(parcel, "parcel");
            int readInt = parcel.readInt();
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int readInt2 = parcel.readInt();
                ArrayList arrayList2 = new ArrayList(readInt2);
                for (int i = 0; i != readInt2; i++) {
                    arrayList2.add(ShortVideoBean.CREATOR.createFromParcel(parcel));
                }
                arrayList = arrayList2;
            }
            return new VideoLocalBean(readInt, arrayList);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        /* renamed from: newArray */
        public final VideoLocalBean[] mo33088newArray(int i) {
            return new VideoLocalBean[i];
        }
    }

    public VideoLocalBean(int i, List<ShortVideoBean> list) {
        this.position = i;
        this.videoList = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ VideoLocalBean copy$default(VideoLocalBean videoLocalBean, int i, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = videoLocalBean.position;
        }
        if ((i2 & 2) != 0) {
            list = videoLocalBean.videoList;
        }
        return videoLocalBean.copy(i, list);
    }

    public final int component1() {
        return this.position;
    }

    public final List<ShortVideoBean> component2() {
        return this.videoList;
    }

    public final VideoLocalBean copy(int i, List<ShortVideoBean> list) {
        return new VideoLocalBean(i, list);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VideoLocalBean)) {
            return false;
        }
        VideoLocalBean videoLocalBean = (VideoLocalBean) obj;
        return this.position == videoLocalBean.position && C7234l.m30613a(this.videoList, videoLocalBean.videoList);
    }

    public final int getPosition() {
        return this.position;
    }

    public final List<ShortVideoBean> getVideoList() {
        return this.videoList;
    }

    public int hashCode() {
        int i = this.position * 31;
        List<ShortVideoBean> list = this.videoList;
        return i + (list == null ? 0 : list.hashCode());
    }

    public String toString() {
        return "VideoLocalBean(position=" + this.position + ", videoList=" + this.videoList + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C7234l.m30617e(parcel, "out");
        parcel.writeInt(this.position);
        List<ShortVideoBean> list = this.videoList;
        if (list == null) {
            parcel.writeInt(0);
            return;
        }
        parcel.writeInt(1);
        parcel.writeInt(list.size());
        for (ShortVideoBean shortVideoBean : list) {
            shortVideoBean.writeToParcel(parcel, i);
        }
    }
}
