package com.hex.wanshiwu.v2.nidongde.engine.sebo.model.search;

import com.google.gson.annotations.SerializedName;
import com.lody.virtual.server.p371pm.VUserManagerService;

/* renamed from: com.hex.wanshiwu.v2.nidongde.engine.sebo.model.search.Row */
/* loaded from: classes2.dex */
public class Row {
    @SerializedName(VUserManagerService.ATTR_ID)
    public Long mId;
    @SerializedName("label")
    public String mLabel;
    @SerializedName("movieName")
    public String mMovieName;
    @SerializedName("moviePhoto")
    public String mMoviePhoto;
    @SerializedName("movieTime")
    public Long mMovieTime;
    @SerializedName("playTimes")
    public Long mPlayTimes;
    @SerializedName("totalSitcom")
    public Long mTotalSitcom;

    public Long getId() {
        return this.mId;
    }

    public String getLabel() {
        return this.mLabel;
    }

    public String getMovieName() {
        return this.mMovieName;
    }

    public String getMoviePhoto() {
        return this.mMoviePhoto;
    }

    public Long getMovieTime() {
        return this.mMovieTime;
    }

    public Long getPlayTimes() {
        return this.mPlayTimes;
    }

    public Long getTotalSitcom() {
        return this.mTotalSitcom;
    }

    public void setId(Long l) {
        this.mId = l;
    }

    public void setLabel(String str) {
        this.mLabel = str;
    }

    public void setMovieName(String str) {
        this.mMovieName = str;
    }

    public void setMoviePhoto(String str) {
        this.mMoviePhoto = str;
    }

    public void setMovieTime(Long l) {
        this.mMovieTime = l;
    }

    public void setPlayTimes(Long l) {
        this.mPlayTimes = l;
    }

    public void setTotalSitcom(Long l) {
        this.mTotalSitcom = l;
    }
}
