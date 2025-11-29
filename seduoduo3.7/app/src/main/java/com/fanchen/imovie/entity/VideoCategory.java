package com.fanchen.imovie.entity;

/* loaded from: classes.dex */
public class VideoCategory {
    public boolean hot;
    public int position;
    public String title;
    public int type;
    public String url;
    public String jxUrl = "https://jx.618g.com/?url=";
    public boolean success = true;
    public boolean isFree = false;
    public String icon = "";
    public String channels = "";

    public String getJxUrl() {
        return "";
    }

    public int getPosition() {
        return this.position;
    }

    public String getTitle() {
        return this.title;
    }

    public int getType() {
        return this.type;
    }

    public String getUrl() {
        return this.url;
    }

    public boolean isHot() {
        return this.hot;
    }

    public boolean isSuccess() {
        return this.success;
    }

    public void setHot(boolean z) {
        this.hot = z;
    }

    public void setPosition(int i) {
        this.position = i;
    }

    public void setSuccess(boolean z) {
        this.success = z;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public void setType(int i) {
        this.type = i;
    }

    public void setUrl(String str) {
        this.url = str;
    }
}
