package com.hex.wanshiwu.v2.nidongde.engine.wowoshequ.model.response.search;

import com.google.gson.annotations.SerializedName;
import com.lody.virtual.server.p371pm.VUserManagerService;

/* renamed from: com.hex.wanshiwu.v2.nidongde.engine.wowoshequ.model.response.search.Datum */
/* loaded from: classes2.dex */
public class Datum {
    @SerializedName("classifyName")
    public String mClassifyName;
    @SerializedName(VUserManagerService.ATTR_ID)
    public Long mId;
    @SerializedName("playNum")
    public String mPlayNum;
    @SerializedName("sst")
    public String mSst;
    @SerializedName("starName")
    public String mStarName;
    @SerializedName("tags")
    public String mTags;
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

    public String getClassifyName() {
        return this.mClassifyName;
    }

    public Long getId() {
        return this.mId;
    }

    public String getPlayNum() {
        return this.mPlayNum;
    }

    public String getSst() {
        return this.mSst;
    }

    public String getStarName() {
        return this.mStarName;
    }

    public String getTags() {
        return this.mTags;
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

    public void setClassifyName(String str) {
        this.mClassifyName = str;
    }

    public void setId(Long l) {
        this.mId = l;
    }

    public void setPlayNum(String str) {
        this.mPlayNum = str;
    }

    public void setSst(String str) {
        this.mSst = str;
    }

    public void setStarName(String str) {
        this.mStarName = str;
    }

    public void setTags(String str) {
        this.mTags = str;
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
