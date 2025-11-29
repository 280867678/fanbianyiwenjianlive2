package com.hex.wanshiwu.v2.nidongde.engine.wowoshequ.model.response.home;

import com.google.gson.annotations.SerializedName;
import com.lody.virtual.server.p371pm.VUserManagerService;

/* renamed from: com.hex.wanshiwu.v2.nidongde.engine.wowoshequ.model.response.home.Datum */
/* loaded from: classes2.dex */
public class Datum {
    @SerializedName("briefContent")
    public String mBriefContent;
    @SerializedName("classifyId")
    public Long mClassifyId;
    @SerializedName("classifyName")
    public String mClassifyName;
    @SerializedName("createTime")
    public Long mCreateTime;
    @SerializedName(VUserManagerService.ATTR_ID)
    public Long mId;
    @SerializedName("playNum")
    public String mPlayNum;
    @SerializedName("pushTime")
    public Long mPushTime;
    @SerializedName("starId")
    public Long mStarId;
    @SerializedName("videoCover")
    public String mVideoCover;
    @SerializedName("videoCoverType")
    public Long mVideoCoverType;
    @SerializedName("videoName")
    public String mVideoName;
    @SerializedName("videoType")
    public Long mVideoType;
    @SerializedName("videoUrl")
    public String mVideoUrl;

    public String getBriefContent() {
        return this.mBriefContent;
    }

    public Long getClassifyId() {
        return this.mClassifyId;
    }

    public String getClassifyName() {
        return this.mClassifyName;
    }

    public Long getCreateTime() {
        return this.mCreateTime;
    }

    public Long getId() {
        return this.mId;
    }

    public String getPlayNum() {
        return this.mPlayNum;
    }

    public Long getPushTime() {
        return this.mPushTime;
    }

    public Long getStarId() {
        return this.mStarId;
    }

    public String getVideoCover() {
        return this.mVideoCover;
    }

    public Long getVideoCoverType() {
        return this.mVideoCoverType;
    }

    public String getVideoName() {
        return this.mVideoName;
    }

    public Long getVideoType() {
        return this.mVideoType;
    }

    public String getVideoUrl() {
        return this.mVideoUrl;
    }

    public void setBriefContent(String str) {
        this.mBriefContent = str;
    }

    public void setClassifyId(Long l) {
        this.mClassifyId = l;
    }

    public void setClassifyName(String str) {
        this.mClassifyName = str;
    }

    public void setCreateTime(Long l) {
        this.mCreateTime = l;
    }

    public void setId(Long l) {
        this.mId = l;
    }

    public void setPlayNum(String str) {
        this.mPlayNum = str;
    }

    public void setPushTime(Long l) {
        this.mPushTime = l;
    }

    public void setStarId(Long l) {
        this.mStarId = l;
    }

    public void setVideoCover(String str) {
        this.mVideoCover = str;
    }

    public void setVideoCoverType(Long l) {
        this.mVideoCoverType = l;
    }

    public void setVideoName(String str) {
        this.mVideoName = str;
    }

    public void setVideoType(Long l) {
        this.mVideoType = l;
    }

    public void setVideoUrl(String str) {
        this.mVideoUrl = str;
    }
}
