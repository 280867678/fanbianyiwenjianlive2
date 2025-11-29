package com.hex.wanshiwu.v2.nidongde.engine.hongxing.model.response.detail;

import java.util.List;

/* renamed from: com.hex.wanshiwu.v2.nidongde.engine.hongxing.model.response.detail.Recommend */
/* loaded from: classes2.dex */
public class Recommend {
    public String createdAt;
    public String duration;

    /* renamed from: id */
    public long f29607id;
    public long isHd;
    public long likeNum;
    public long playNum;
    public String score;
    public String subtitle;
    public String thumb;
    public String title;
    public List<String> videoTag;

    public String getCreatedAt() {
        return this.createdAt;
    }

    public String getDuration() {
        return this.duration;
    }

    public long getId() {
        return this.f29607id;
    }

    public long getIsHd() {
        return this.isHd;
    }

    public long getLikeNum() {
        return this.likeNum;
    }

    public long getPlayNum() {
        return this.playNum;
    }

    public String getScore() {
        return this.score;
    }

    public String getSubtitle() {
        return this.subtitle;
    }

    public String getThumb() {
        return this.thumb;
    }

    public String getTitle() {
        return this.title;
    }

    public List<String> getVideoTag() {
        return this.videoTag;
    }

    public void setCreatedAt(String str) {
        this.createdAt = str;
    }

    public void setDuration(String str) {
        this.duration = str;
    }

    public void setId(long j) {
        this.f29607id = j;
    }

    public void setIsHd(long j) {
        this.isHd = j;
    }

    public void setLikeNum(long j) {
        this.likeNum = j;
    }

    public void setPlayNum(long j) {
        this.playNum = j;
    }

    public void setScore(String str) {
        this.score = str;
    }

    public void setSubtitle(String str) {
        this.subtitle = str;
    }

    public void setThumb(String str) {
        this.thumb = str;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public void setVideoTag(List<String> list) {
        this.videoTag = list;
    }
}
