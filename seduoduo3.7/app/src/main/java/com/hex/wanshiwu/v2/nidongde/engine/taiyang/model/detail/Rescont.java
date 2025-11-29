package com.hex.wanshiwu.v2.nidongde.engine.taiyang.model.detail;

import com.google.gson.annotations.SerializedName;
import com.hex.wanshiwu.v2.nidongde.videolist.NiDongDeListActivity;
import com.lody.virtual.server.p371pm.VUserManagerService;
import java.util.List;

/* renamed from: com.hex.wanshiwu.v2.nidongde.engine.taiyang.model.detail.Rescont */
/* loaded from: classes2.dex */
public class Rescont {
    @SerializedName("artist")
    public Long mArtist;
    @SerializedName("auther")
    public String mAuther;
    @SerializedName("auther_no")
    public Object mAutherNo;
    @SerializedName("authername")
    public String mAuthername;
    @SerializedName("created_at")
    public String mCreatedAt;
    @SerializedName("ext")
    public String mExt;
    @SerializedName(VUserManagerService.ATTR_ID)
    public Long mId;
    @SerializedName("introduction")
    public String mIntroduction;
    @SerializedName("is_like")
    public Long mIsLike;
    @SerializedName("is_vip")
    public Long mIsVip;
    @SerializedName("labls")
    public List<Labl> mLabls;
    @SerializedName("pageviews")
    public Long mPageviews;
    @SerializedName("playtimes")
    public String mPlaytimes;
    @SerializedName("short_video_path")
    public String mShortVideoPath;
    @SerializedName("sort_id")
    public Long mSortId;
    @SerializedName(NiDongDeListActivity.TITLE)
    public String mTitle;
    @SerializedName("videopath")
    public String mVideopath;

    public Long getArtist() {
        return this.mArtist;
    }

    public String getAuther() {
        return this.mAuther;
    }

    public Object getAutherNo() {
        return this.mAutherNo;
    }

    public String getAuthername() {
        return this.mAuthername;
    }

    public String getCreatedAt() {
        return this.mCreatedAt;
    }

    public String getExt() {
        return this.mExt;
    }

    public Long getId() {
        return this.mId;
    }

    public String getIntroduction() {
        return this.mIntroduction;
    }

    public Long getIsLike() {
        return this.mIsLike;
    }

    public Long getIsVip() {
        return this.mIsVip;
    }

    public List<Labl> getLabls() {
        return this.mLabls;
    }

    public Long getPageviews() {
        return this.mPageviews;
    }

    public String getPlaytimes() {
        return this.mPlaytimes;
    }

    public String getShortVideoPath() {
        return this.mShortVideoPath;
    }

    public Long getSortId() {
        return this.mSortId;
    }

    public String getTitle() {
        return this.mTitle;
    }

    public String getVideopath() {
        return this.mVideopath;
    }

    public void setArtist(Long l) {
        this.mArtist = l;
    }

    public void setAuther(String str) {
        this.mAuther = str;
    }

    public void setAutherNo(Object obj) {
        this.mAutherNo = obj;
    }

    public void setAuthername(String str) {
        this.mAuthername = str;
    }

    public void setCreatedAt(String str) {
        this.mCreatedAt = str;
    }

    public void setExt(String str) {
        this.mExt = str;
    }

    public void setId(Long l) {
        this.mId = l;
    }

    public void setIntroduction(String str) {
        this.mIntroduction = str;
    }

    public void setIsLike(Long l) {
        this.mIsLike = l;
    }

    public void setIsVip(Long l) {
        this.mIsVip = l;
    }

    public void setLabls(List<Labl> list) {
        this.mLabls = list;
    }

    public void setPageviews(Long l) {
        this.mPageviews = l;
    }

    public void setPlaytimes(String str) {
        this.mPlaytimes = str;
    }

    public void setShortVideoPath(String str) {
        this.mShortVideoPath = str;
    }

    public void setSortId(Long l) {
        this.mSortId = l;
    }

    public void setTitle(String str) {
        this.mTitle = str;
    }

    public void setVideopath(String str) {
        this.mVideopath = str;
    }
}
