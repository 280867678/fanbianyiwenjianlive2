package com.one.tomato.entity;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.j256.ormlite.field.DatabaseFieldConfigLoader;

/* loaded from: classes3.dex */
public class TopicHomeBean implements Parcelable {
    public static final Parcelable.Creator<TopicHomeBean> CREATOR = new Parcelable.Creator<TopicHomeBean>() { // from class: com.one.tomato.entity.TopicHomeBean.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public TopicHomeBean createFromParcel(Parcel parcel) {
            return new TopicHomeBean(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public TopicHomeBean[] newArray(int i) {
            return new TopicHomeBean[i];
        }
    };
    private String appId;
    private String begTime;
    private int commentTimes;
    private int createId;
    private String createName;
    private String createTime;
    private String downTime;
    private String endTime;
    private int replyTimes;
    private String score;
    private String sort;
    private String topicCoverUrl;
    private String topicDesc;
    @SerializedName(DatabaseFieldConfigLoader.FIELD_NAME_ID)
    private int topicId;
    private String topicName;
    private String topicState;
    private String updateTime;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    protected TopicHomeBean(Parcel parcel) {
        this.appId = parcel.readString();
        this.begTime = parcel.readString();
        this.commentTimes = parcel.readInt();
        this.createId = parcel.readInt();
        this.createName = parcel.readString();
        this.createTime = parcel.readString();
        this.downTime = parcel.readString();
        this.endTime = parcel.readString();
        this.topicId = parcel.readInt();
        this.replyTimes = parcel.readInt();
        this.score = parcel.readString();
        this.sort = parcel.readString();
        this.topicCoverUrl = parcel.readString();
        this.topicDesc = parcel.readString();
        this.topicName = parcel.readString();
        this.topicState = parcel.readString();
        this.updateTime = parcel.readString();
    }

    public String getAppId() {
        return this.appId;
    }

    public void setAppId(String str) {
        this.appId = str;
    }

    public String getBegTime() {
        return this.begTime;
    }

    public void setBegTime(String str) {
        this.begTime = str;
    }

    public int getCommentTimes() {
        return this.commentTimes;
    }

    public void setCommentTimes(int i) {
        this.commentTimes = i;
    }

    public int getCreateId() {
        return this.createId;
    }

    public void setCreateId(int i) {
        this.createId = i;
    }

    public String getCreateName() {
        return this.createName;
    }

    public void setCreateName(String str) {
        this.createName = str;
    }

    public String getCreateTime() {
        return this.createTime;
    }

    public void setCreateTime(String str) {
        this.createTime = str;
    }

    public String getDownTime() {
        return this.downTime;
    }

    public void setDownTime(String str) {
        this.downTime = str;
    }

    public String getEndTime() {
        return this.endTime;
    }

    public void setEndTime(String str) {
        this.endTime = str;
    }

    public int getTopicId() {
        return this.topicId;
    }

    public void setTopicId(int i) {
        this.topicId = i;
    }

    public int getReplyTimes() {
        return this.replyTimes;
    }

    public void setReplyTimes(int i) {
        this.replyTimes = i;
    }

    public String getScore() {
        return this.score;
    }

    public void setScore(String str) {
        this.score = str;
    }

    public String getSort() {
        return this.sort;
    }

    public void setSort(String str) {
        this.sort = str;
    }

    public String getTopicCoverUrl() {
        return this.topicCoverUrl;
    }

    public void setTopicCoverUrl(String str) {
        this.topicCoverUrl = str;
    }

    public String getTopicDesc() {
        return this.topicDesc;
    }

    public void setTopicDesc(String str) {
        this.topicDesc = str;
    }

    public String getTopicName() {
        return this.topicName;
    }

    public void setTopicName(String str) {
        this.topicName = str;
    }

    public String getTopicState() {
        return this.topicState;
    }

    public void setTopicState(String str) {
        this.topicState = str;
    }

    public String getUpdateTime() {
        return this.updateTime;
    }

    public void setUpdateTime(String str) {
        this.updateTime = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.appId);
        parcel.writeString(this.begTime);
        parcel.writeInt(this.commentTimes);
        parcel.writeInt(this.createId);
        parcel.writeString(this.createName);
        parcel.writeString(this.createTime);
        parcel.writeString(this.downTime);
        parcel.writeString(this.endTime);
        parcel.writeInt(this.topicId);
        parcel.writeInt(this.replyTimes);
        parcel.writeString(this.score);
        parcel.writeString(this.sort);
        parcel.writeString(this.topicCoverUrl);
        parcel.writeString(this.topicDesc);
        parcel.writeString(this.topicName);
        parcel.writeString(this.topicState);
        parcel.writeString(this.updateTime);
    }
}
