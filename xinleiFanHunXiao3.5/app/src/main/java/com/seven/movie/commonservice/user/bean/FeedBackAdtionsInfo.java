package com.seven.movie.commonservice.user.bean;

import java.util.List;

/* loaded from: classes10.dex */
public class FeedBackAdtionsInfo {
    private String content;
    private long submitTime;
    private List<String> submitType;
    private String videoTitle;

    public long getSubmitTime() {
        return this.submitTime;
    }

    public void setSubmitTime(long j) {
        this.submitTime = j;
    }

    public String getVideoTitle() {
        return this.videoTitle;
    }

    public void setVideoTitle(String str) {
        this.videoTitle = str;
    }

    public String getContent() {
        return this.content;
    }

    public void setContent(String str) {
        this.content = str;
    }

    public List<String> getSubmitType() {
        return this.submitType;
    }

    public void setSubmitType(List<String> list) {
        this.submitType = list;
    }
}
