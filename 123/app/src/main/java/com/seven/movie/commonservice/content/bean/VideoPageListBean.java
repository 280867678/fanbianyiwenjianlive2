package com.seven.movie.commonservice.content.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes10.dex */
public class VideoPageListBean implements Parcelable {
    public static final Parcelable.Creator<VideoPageListBean> CREATOR = new Parcelable.Creator<VideoPageListBean>() { // from class: com.seven.movie.commonservice.content.bean.VideoPageListBean.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public VideoPageListBean createFromParcel(Parcel parcel) {
            return new VideoPageListBean(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public VideoPageListBean[] newArray(int i) {
            return new VideoPageListBean[i];
        }
    };
    private int currentPage;
    private int isShow;
    private int pageSize;
    private String tabName;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    protected VideoPageListBean(Parcel parcel) {
        this.currentPage = parcel.readInt();
        this.isShow = parcel.readInt();
        this.pageSize = parcel.readInt();
        this.tabName = parcel.readString();
    }

    public int getCurrentPage() {
        return this.currentPage;
    }

    public void setCurrentPage(int i) {
        this.currentPage = i;
    }

    public int getIsShow() {
        return this.isShow;
    }

    public void setIsShow(int i) {
        this.isShow = i;
    }

    public int getPageSize() {
        return this.pageSize;
    }

    public void setPageSize(int i) {
        this.pageSize = i;
    }

    public String getTabName() {
        return this.tabName;
    }

    public void setTabName(String str) {
        this.tabName = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.currentPage);
        parcel.writeInt(this.isShow);
        parcel.writeInt(this.pageSize);
        parcel.writeString(this.tabName);
    }
}
