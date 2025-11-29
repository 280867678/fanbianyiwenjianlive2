package com.niming.weipa.model;

import java.io.Serializable;

/* loaded from: classes2.dex */
public class FeedbackReply implements Serializable {
    public static final int TYPE_BOOT = 3;
    public static final int TYPE_IMG = 2;
    public static final int TYPE_NOTICE = 4;
    public static final int TYPE_TXT = 1;
    private String content;
    private String created_at;
    private String feed_id;
    private int type;
    private String user_id;

    public String getUser_id() {
        return this.user_id;
    }

    public void setUser_id(String str) {
        this.user_id = str;
    }

    public String getFeed_id() {
        return this.feed_id;
    }

    public void setFeed_id(String str) {
        this.feed_id = str;
    }

    public String getContent() {
        return this.content;
    }

    public void setContent(String str) {
        this.content = str;
    }

    public int getType() {
        return this.type;
    }

    public void setType(int i) {
        this.type = i;
    }

    public String getCreated_at() {
        return this.created_at;
    }

    public void setCreated_at(String str) {
        this.created_at = str;
    }
}
