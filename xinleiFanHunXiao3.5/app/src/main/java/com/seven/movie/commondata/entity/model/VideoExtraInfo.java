package com.seven.movie.commondata.entity.model;

import com.seven.movie.commonservice.content.bean.VideoListBean;
import com.seven.movie.commonservice.p069ad.bean.PVideoAddr;

/* loaded from: classes10.dex */
public class VideoExtraInfo {
    int pageIndex;
    int position;
    String type;
    VideoListBean vList;
    PVideoAddr videoAddr;
    int videoId;
    String videoTitle;

    public String getType() {
        return this.type;
    }

    public void setType(String str) {
        this.type = str;
    }

    public int getVideoId() {
        return this.videoId;
    }

    public void setVideoId(int i) {
        this.videoId = i;
    }

    public int getPosition() {
        return this.position;
    }

    public void setPosition(int i) {
        this.position = i;
    }

    public PVideoAddr getVideoAddr() {
        return this.videoAddr;
    }

    public void setVideoAddr(PVideoAddr pVideoAddr) {
        this.videoAddr = pVideoAddr;
    }

    public String getVideoTitle() {
        return this.videoTitle;
    }

    public void setVideoTitle(String str) {
        this.videoTitle = str;
    }

    public int getPageIndex() {
        return this.pageIndex;
    }

    public void setPageIndex(int i) {
        this.pageIndex = i;
    }

    public VideoListBean getvList() {
        return this.vList;
    }

    public void setvList(VideoListBean videoListBean) {
        this.vList = videoListBean;
    }
}
