package com.seven.movie.user.mvp.model.entity;

/* loaded from: classes5.dex */
public class FeedBackBean {
    private String content;
    private boolean isResponse;
    private String responseContent;
    private String responseTime;
    private String responseType;
    private String time;
    private String title;

    public String getResponseType() {
        return this.responseType;
    }

    public void setResponseType(String str) {
        this.responseType = str;
    }

    public boolean isResponse() {
        return this.isResponse;
    }

    public void setResponse(boolean z) {
        this.isResponse = z;
    }

    public String getTitle() {
        return this.title;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public String getContent() {
        return this.content;
    }

    public void setContent(String str) {
        this.content = str;
    }

    public String getTime() {
        return this.time;
    }

    public void setTime(String str) {
        this.time = str;
    }

    public String getResponseContent() {
        return this.responseContent;
    }

    public void setResponseContent(String str) {
        this.responseContent = str;
    }

    public String getResponseTime() {
        return this.responseTime;
    }

    public void setResponseTime(String str) {
        this.responseTime = str;
    }
}
