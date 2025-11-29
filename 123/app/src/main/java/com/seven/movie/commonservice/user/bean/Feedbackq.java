package com.seven.movie.commonservice.user.bean;

import java.util.List;

/* loaded from: classes10.dex */
public class Feedbackq {
    private String content;
    private String dimension;
    private int duration;
    private Long episodeId;
    private List<String> imgs;
    private String model;
    private String playUrl;
    private int rotate;
    private long size;
    private int sortNum;
    private String typeList;
    private int videoId;
    private String videoName;
    private String videoRes;
    private String videoSize;
    private String vodPath;

    public int getDuration() {
        return this.duration;
    }

    public void setDuration(int i) {
        this.duration = i;
    }

    public String getDimension() {
        return this.dimension;
    }

    public void setDimension(String str) {
        this.dimension = str;
    }

    public long getSize() {
        return this.size;
    }

    public void setSize(long j) {
        this.size = j;
    }

    public int getRotate() {
        return this.rotate;
    }

    public void setRotate(int i) {
        this.rotate = i;
    }

    public String getVodPath() {
        return this.vodPath;
    }

    public void setVodPath(String str) {
        this.vodPath = str;
    }

    public List<String> getImgs() {
        return this.imgs;
    }

    public void setImgs(List<String> list) {
        this.imgs = list;
    }

    public int getSortNum() {
        return this.sortNum;
    }

    public void setSortNum(int i) {
        this.sortNum = i;
    }

    public String getVideoName() {
        return this.videoName;
    }

    public void setVideoName(String str) {
        this.videoName = str;
    }

    public Long getEpisodeId() {
        return this.episodeId;
    }

    public void setEpisodeId(Long l) {
        this.episodeId = l;
    }

    public String getPlayUrl() {
        return this.playUrl;
    }

    public void setPlayUrl(String str) {
        this.playUrl = str;
    }

    public String getVideoSize() {
        return this.videoSize;
    }

    public void setVideoSize(String str) {
        this.videoSize = str;
    }

    public String getVideoRes() {
        return this.videoRes;
    }

    public void setVideoRes(String str) {
        this.videoRes = str;
    }

    public String getContent() {
        return this.content;
    }

    public void setContent(String str) {
        this.content = str;
    }

    public String getModel() {
        return this.model;
    }

    public void setModel(String str) {
        this.model = str;
    }

    public String getTypeList() {
        return this.typeList;
    }

    public void setTypeList(String str) {
        this.typeList = str;
    }

    public int getVideoId() {
        return this.videoId;
    }

    public void setVideoId(int i) {
        this.videoId = i;
    }
}
