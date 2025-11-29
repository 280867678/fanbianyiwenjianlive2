package com.seven.movie.commonservice.user.bean;

/* loaded from: classes10.dex */
public class FeedBackMessageInfo {
    private FeedBackAdtionsInfo additions;
    private String content;
    private String noticeUrl;
    private long sendTime;
    private String title;

    public String getTitles() {
        return this.title;
    }

    public void setTitles(String str) {
        this.title = str;
    }

    public String getContent() {
        return this.content;
    }

    public void setContent(String str) {
        this.content = str;
    }

    public long getSendTime() {
        return this.sendTime;
    }

    public void setSendTime(long j) {
        this.sendTime = j;
    }

    public String getNoticeUrl() {
        return this.noticeUrl;
    }

    public void setNoticeUrl(String str) {
        this.noticeUrl = str;
    }

    public FeedBackAdtionsInfo getAdditions() {
        return this.additions;
    }

    public void setAdditions(FeedBackAdtionsInfo feedBackAdtionsInfo) {
        this.additions = feedBackAdtionsInfo;
    }
}
