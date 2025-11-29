package com.one.tomato.entity;

import android.os.Parcel;
import android.os.Parcelable;
import com.luck.picture.lib.entity.LocalMedia;
import com.one.tomato.entity.db.Tag;
import java.util.ArrayList;
import org.xutils.common.Callback;

/* loaded from: classes3.dex */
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
    private int downPrice;
    private String imgUrl;
    private boolean isOriginal;
    private int postType;
    private int price;
    private int publishTopicFlag;
    private ArrayList<LocalMedia> selectList;
    private ArrayList<Tag> tagList;
    private String title;
    private int topicCommentId;
    private int topicId;
    private String topicName;
    private String videoCover;
    private String videoUrl;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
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
        this.isOriginal = parcel.readByte() != 0;
        this.price = parcel.readInt();
        this.downPrice = parcel.readInt();
        this.topicId = parcel.readInt();
        this.topicName = parcel.readString();
        this.publishTopicFlag = parcel.readInt();
        this.videoCover = parcel.readString();
        this.topicCommentId = parcel.readInt();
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
        parcel.writeByte(this.isOriginal ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.price);
        parcel.writeInt(this.downPrice);
        parcel.writeInt(this.topicId);
        parcel.writeString(this.topicName);
        parcel.writeInt(this.publishTopicFlag);
        parcel.writeString(this.videoCover);
        parcel.writeInt(this.topicCommentId);
    }

    public int getTopicCommentId() {
        return this.topicCommentId;
    }

    public void setTopicCommentId(int i) {
        this.topicCommentId = i;
    }

    public String getVideoCover() {
        return this.videoCover;
    }

    public void setVideoCover(String str) {
        this.videoCover = str;
    }

    public String getTopicName() {
        return this.topicName;
    }

    public void setTopicName(String str) {
        this.topicName = str;
    }

    public int getTopicId() {
        return this.topicId;
    }

    public void setTopicId(int i) {
        this.topicId = i;
    }

    public int getPrice() {
        return this.price;
    }

    public void setPrice(int i) {
        this.price = i;
    }

    public int getDownPrice() {
        return this.downPrice;
    }

    public void setDownPrice(int i) {
        this.downPrice = i;
    }

    public int getPostType() {
        return this.postType;
    }

    public void setPostType(int i) {
        this.postType = i;
    }

    public String getDescription() {
        return this.description;
    }

    public void setDescription(String str) {
        this.description = str;
    }

    public String getImgUrl() {
        return this.imgUrl;
    }

    public void setImgUrl(String str) {
        this.imgUrl = str;
    }

    public String getVideoUrl() {
        return this.videoUrl;
    }

    public void setVideoUrl(String str) {
        this.videoUrl = str;
    }

    public ArrayList<LocalMedia> getSelectList() {
        return this.selectList;
    }

    public void setSelectList(ArrayList<LocalMedia> arrayList) {
        this.selectList = arrayList;
    }

    public PublishInfo() {
        this.description = "";
    }

    public CircleList getCircleList() {
        return this.circleList;
    }

    public void setCircleList(CircleList circleList) {
        this.circleList = circleList;
    }

    public String getTitle() {
        return this.title;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public ArrayList<Tag> getTagList() {
        return this.tagList;
    }

    public void setTagList(ArrayList<Tag> arrayList) {
        this.tagList = arrayList;
    }

    public boolean isOriginal() {
        return this.isOriginal;
    }

    public void setOriginal(boolean z) {
        this.isOriginal = z;
    }

    public int getPublishTopicFlag() {
        return this.publishTopicFlag;
    }

    public void setPublishTopicFlag(int i) {
        this.publishTopicFlag = i;
    }
}
