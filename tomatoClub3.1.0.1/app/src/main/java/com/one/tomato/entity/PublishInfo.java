package com.one.tomato.entity;

import android.os.Parcel;
import android.os.Parcelable;
import com.luck.picture.lib.entity.LocalMedia;
import java.util.ArrayList;
import org.xutils.common.Callback;

/* loaded from: classes.dex */
public class PublishInfo implements Parcelable {
    public static final Parcelable.Creator<PublishInfo> CREATOR = new Parcelable.Creator<PublishInfo>() { // from class: com.one.tomato.entity.PublishInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PublishInfo createFromParcel(Parcel parcel) {
            return new PublishInfo(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PublishInfo[] newArray(int i) {
            return new PublishInfo[i];
        }
    };
    private Callback.Cancelable callback;
    private CircleList circleList;
    private String description;
    private String imgUrl;
    private int postType;
    private ArrayList<LocalMedia> selectList;
    private ArrayList<Tag> tagList;
    private String title;
    private String videoUrl;

    public PublishInfo() {
        this.description = "";
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public CircleList getCircleList() {
        return this.circleList;
    }

    public String getDescription() {
        return this.description;
    }

    public String getImgUrl() {
        return this.imgUrl;
    }

    public int getPostType() {
        return this.postType;
    }

    public ArrayList<LocalMedia> getSelectList() {
        return this.selectList;
    }

    public ArrayList<Tag> getTagList() {
        return this.tagList;
    }

    public String getTitle() {
        return this.title;
    }

    public String getVideoUrl() {
        return this.videoUrl;
    }

    public void setCircleList(CircleList circleList) {
        this.circleList = circleList;
    }

    public void setDescription(String str) {
        this.description = str;
    }

    public void setImgUrl(String str) {
        this.imgUrl = str;
    }

    public void setPostType(int i) {
        this.postType = i;
    }

    public void setSelectList(ArrayList<LocalMedia> arrayList) {
        this.selectList = arrayList;
    }

    public void setTagList(ArrayList<Tag> arrayList) {
        this.tagList = arrayList;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public void setVideoUrl(String str) {
        this.videoUrl = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.postType);
        parcel.writeParcelable(this.circleList, i);
        parcel.writeString(this.title);
        parcel.writeString(this.description);
        parcel.writeTypedList(this.selectList);
        parcel.writeString(this.imgUrl);
        parcel.writeString(this.videoUrl);
        parcel.writeTypedList(this.tagList);
    }

    protected PublishInfo(Parcel parcel) {
        this.description = "";
        this.postType = parcel.readInt();
        this.circleList = (CircleList) parcel.readParcelable(CircleList.class.getClassLoader());
        this.title = parcel.readString();
        this.description = parcel.readString();
        this.selectList = parcel.createTypedArrayList(LocalMedia.CREATOR);
        this.imgUrl = parcel.readString();
        this.videoUrl = parcel.readString();
        this.tagList = parcel.createTypedArrayList(Tag.CREATOR);
    }
}
