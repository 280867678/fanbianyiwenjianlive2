package com.hex.wanshiwu.v2.nidongde.engine.sebo.model.home;

import com.google.gson.annotations.Expose;

/* renamed from: com.hex.wanshiwu.v2.nidongde.engine.sebo.model.home.Movie */
/* loaded from: classes2.dex */
public class Movie {
    @Expose

    /* renamed from: id */
    public Long f29668id;
    @Expose
    public String movieName;
    @Expose
    public String moviePhoto;
    @Expose
    public Double movieScore;
    @Expose
    public Long movieTime;
    @Expose
    public Long movieType;
    @Expose
    public String name;
    @Expose
    public String networkUrl;
    @Expose
    public Long playTimes;
    @Expose
    public Long totalSitcom;
    @Expose
    public String uploadUrl;

    public Long getId() {
        return this.f29668id;
    }

    public String getMovieName() {
        return this.movieName;
    }

    public String getMoviePhoto() {
        return this.moviePhoto;
    }

    public Double getMovieScore() {
        return this.movieScore;
    }

    public Long getMovieTime() {
        return this.movieTime;
    }

    public Long getMovieType() {
        return this.movieType;
    }

    public String getName() {
        return this.name;
    }

    public String getNetworkUrl() {
        return this.networkUrl;
    }

    public Long getPlayTimes() {
        return this.playTimes;
    }

    public Long getTotalSitcom() {
        return this.totalSitcom;
    }

    public String getUploadUrl() {
        return this.uploadUrl;
    }

    public void setId(Long l) {
        this.f29668id = l;
    }

    public void setMovieName(String str) {
        this.movieName = str;
    }

    public void setMoviePhoto(String str) {
        this.moviePhoto = str;
    }

    public void setMovieScore(Double d) {
        this.movieScore = d;
    }

    public void setMovieTime(Long l) {
        this.movieTime = l;
    }

    public void setMovieType(Long l) {
        this.movieType = l;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setNetworkUrl(String str) {
        this.networkUrl = str;
    }

    public void setPlayTimes(Long l) {
        this.playTimes = l;
    }

    public void setTotalSitcom(Long l) {
        this.totalSitcom = l;
    }

    public void setUploadUrl(String str) {
        this.uploadUrl = str;
    }
}
