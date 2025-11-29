package com.one.tomato.entity;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.chad.library.adapter.base.entity.MultiItemEntity;
import com.one.tomato.entity.db.AdPage;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class PostList implements Parcelable, MultiItemEntity {
    public static final Parcelable.Creator<PostList> CREATOR = new Parcelable.Creator<PostList>() { // from class: com.one.tomato.entity.PostList.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PostList createFromParcel(Parcel parcel) {
            return new PostList(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PostList[] newArray(int i) {
            return new PostList[i];
        }
    };
    public static final int POST_TYPE_AD = 9;
    private String articleHash;
    private String avatar;
    private int blackFlag;
    private int commentTimes;
    private String createTime;
    private String createTimeStr;
    private String description;
    private int favorTimes;
    private int goodNum;
    private int groupId;
    private String groupName;
    private int id;
    private int ifAllFlag;
    private int isAttention;
    private int isFavor;
    private int isThumbUp;
    private int memberId;
    private int msgType;
    private String name;
    private AdPage page;
    private int picNum;
    private int postType;
    private String random;
    private String secImageUrl;
    private String secVideoCover;
    private String secVideoUrl;
    private String sex;
    private String shareTimes;
    private String size;
    private ArrayList<Tag> tagList;
    private boolean tagMistakeReport;
    private int tipFlag;
    private String title;
    private int videoCommentTimes;
    private String videoTime;
    private int viewCount;

    public PostList(int i) {
        this.id = i;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        PostList postList;
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        return (obj instanceof PostList) && (this == (postList = (PostList) obj) || this.id == postList.getId());
    }

    public String getArticleHash() {
        return this.articleHash;
    }

    public String getAvatar() {
        return this.avatar;
    }

    public int getBlackFlag() {
        return this.blackFlag;
    }

    public int getCommentTimes() {
        if (this.commentTimes < 0) {
            this.commentTimes = 0;
        }
        return this.commentTimes;
    }

    public String getCreateTime() {
        return this.createTime;
    }

    public String getCreateTimeStr() {
        return this.createTimeStr;
    }

    public String getDescription() {
        return this.description;
    }

    public int getFavorTimes() {
        if (this.favorTimes < 0) {
            this.favorTimes = 0;
        }
        return this.favorTimes;
    }

    public int getGoodNum() {
        if (this.goodNum < 0) {
            this.goodNum = 0;
        }
        return this.goodNum;
    }

    public int getGroupId() {
        return this.groupId;
    }

    public String getGroupName() {
        return this.groupName;
    }

    public int getId() {
        return this.id;
    }

    public int getIfAllFlag() {
        return this.ifAllFlag;
    }

    public int getIsAttention() {
        return this.isAttention;
    }

    public int getIsFavor() {
        return this.isFavor;
    }

    public int getIsThumbUp() {
        return this.isThumbUp;
    }

    @Override // com.chad.library.adapter.base.entity.MultiItemEntity
    public int getItemType() {
        return 0;
    }

    public int getMemberId() {
        return this.memberId;
    }

    public int getMsgType() {
        return this.msgType;
    }

    public String getName() {
        return this.name;
    }

    public AdPage getPage() {
        return this.page;
    }

    public int getPicNum() {
        return this.picNum;
    }

    public int getPostType() {
        return this.postType;
    }

    public String getRandom() {
        return this.random;
    }

    public String getSecImageUrl() {
        return this.secImageUrl;
    }

    public String getSecVideoCover() {
        return this.secVideoCover;
    }

    public String getSecVideoUrl() {
        return this.secVideoUrl;
    }

    public String getSex() {
        if (TextUtils.isEmpty(this.sex)) {
            this.sex = "1";
        }
        return this.sex;
    }

    public String getShareTimes() {
        return this.shareTimes;
    }

    public String getSize() {
        return this.size;
    }

    public ArrayList<Tag> getTagList() {
        return this.tagList;
    }

    public int getTipFlag() {
        return this.tipFlag;
    }

    public String getTitle() {
        return this.title;
    }

    public int getVideoCommentTimes() {
        if (this.videoCommentTimes < 0) {
            this.videoCommentTimes = 0;
        }
        return this.videoCommentTimes;
    }

    public String getVideoTime() {
        return this.videoTime;
    }

    public int getViewCount() {
        return this.viewCount;
    }

    public int hashCode() {
        return this.id;
    }

    public boolean isAd() {
        return this.postType == 9;
    }

    public boolean isTagMistakeReport() {
        return this.tagMistakeReport;
    }

    public void setArticleHash(String str) {
        this.articleHash = str;
    }

    public void setAvatar(String str) {
        this.avatar = str;
    }

    public void setBlackFlag(int i) {
        this.blackFlag = i;
    }

    public void setCommentTimes(int i) {
        this.commentTimes = i;
    }

    public void setCreateTime(String str) {
        this.createTime = str;
    }

    public void setCreateTimeStr(String str) {
        this.createTimeStr = str;
    }

    public void setDescription(String str) {
        this.description = str;
    }

    public void setFavorTimes(int i) {
        this.favorTimes = i;
    }

    public void setGoodNum(int i) {
        this.goodNum = i;
    }

    public void setGroupId(int i) {
        this.groupId = i;
    }

    public void setGroupName(String str) {
        this.groupName = str;
    }

    public void setId(int i) {
        this.id = i;
    }

    public void setIfAllFlag(int i) {
        this.ifAllFlag = i;
    }

    public void setIsAttention(int i) {
        this.isAttention = i;
    }

    public void setIsFavor(int i) {
        this.isFavor = i;
    }

    public void setIsThumbUp(int i) {
        this.isThumbUp = i;
    }

    public void setMemberId(int i) {
        this.memberId = i;
    }

    public void setMsgType(int i) {
        this.msgType = i;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setPage(AdPage adPage) {
        this.page = adPage;
    }

    public void setPicNum(int i) {
        this.picNum = i;
    }

    public void setPostType(int i) {
        this.postType = i;
    }

    public void setRandom(String str) {
        this.random = str;
    }

    public void setSecImageUrl(String str) {
        this.secImageUrl = str;
    }

    public void setSecVideoCover(String str) {
        this.secVideoCover = str;
    }

    public void setSecVideoUrl(String str) {
        this.secVideoUrl = str;
    }

    public void setSex(String str) {
        this.sex = str;
    }

    public void setShareTimes(String str) {
        this.shareTimes = str;
    }

    public void setSize(String str) {
        this.size = str;
    }

    public void setTagList(ArrayList<Tag> arrayList) {
        this.tagList = arrayList;
    }

    public void setTagMistakeReport(boolean z) {
        this.tagMistakeReport = z;
    }

    public void setTipFlag(int i) {
        this.tipFlag = i;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public void setVideoCommentTimes(int i) {
        this.videoCommentTimes = i;
    }

    public void setVideoTime(String str) {
        this.videoTime = str;
    }

    public void setViewCount(int i) {
        this.viewCount = i;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.id);
        parcel.writeInt(this.postType);
        parcel.writeString(this.title);
        parcel.writeInt(this.memberId);
        parcel.writeString(this.name);
        parcel.writeString(this.avatar);
        parcel.writeString(this.sex);
        parcel.writeInt(this.groupId);
        parcel.writeString(this.groupName);
        parcel.writeString(this.description);
        parcel.writeInt(this.viewCount);
        parcel.writeInt(this.goodNum);
        parcel.writeString(this.secImageUrl);
        parcel.writeString(this.secVideoUrl);
        parcel.writeString(this.secVideoCover);
        parcel.writeString(this.articleHash);
        parcel.writeString(this.random);
        parcel.writeInt(this.favorTimes);
        parcel.writeInt(this.picNum);
        parcel.writeString(this.videoTime);
        parcel.writeInt(this.commentTimes);
        parcel.writeInt(this.videoCommentTimes);
        parcel.writeString(this.createTime);
        parcel.writeString(this.createTimeStr);
        parcel.writeInt(this.isFavor);
        parcel.writeInt(this.isThumbUp);
        parcel.writeInt(this.tipFlag);
        parcel.writeString(this.size);
        parcel.writeInt(this.blackFlag);
        parcel.writeInt(this.isAttention);
        parcel.writeString(this.shareTimes);
        parcel.writeInt(this.ifAllFlag);
        parcel.writeInt(this.msgType);
        parcel.writeByte(this.tagMistakeReport ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.page, i);
        parcel.writeTypedList(this.tagList);
    }

    protected PostList(Parcel parcel) {
        this.id = parcel.readInt();
        this.postType = parcel.readInt();
        this.title = parcel.readString();
        this.memberId = parcel.readInt();
        this.name = parcel.readString();
        this.avatar = parcel.readString();
        this.sex = parcel.readString();
        this.groupId = parcel.readInt();
        this.groupName = parcel.readString();
        this.description = parcel.readString();
        this.viewCount = parcel.readInt();
        this.goodNum = parcel.readInt();
        this.secImageUrl = parcel.readString();
        this.secVideoUrl = parcel.readString();
        this.secVideoCover = parcel.readString();
        this.articleHash = parcel.readString();
        this.random = parcel.readString();
        this.favorTimes = parcel.readInt();
        this.picNum = parcel.readInt();
        this.videoTime = parcel.readString();
        this.commentTimes = parcel.readInt();
        this.videoCommentTimes = parcel.readInt();
        this.createTime = parcel.readString();
        this.createTimeStr = parcel.readString();
        this.isFavor = parcel.readInt();
        this.isThumbUp = parcel.readInt();
        this.tipFlag = parcel.readInt();
        this.size = parcel.readString();
        this.blackFlag = parcel.readInt();
        this.isAttention = parcel.readInt();
        this.shareTimes = parcel.readString();
        this.ifAllFlag = parcel.readInt();
        this.msgType = parcel.readInt();
        this.tagMistakeReport = parcel.readByte() != 0;
        this.page = (AdPage) parcel.readParcelable(AdPage.class.getClassLoader());
        this.tagList = parcel.createTypedArrayList(Tag.CREATOR);
    }

    public PostList() {
    }
}
