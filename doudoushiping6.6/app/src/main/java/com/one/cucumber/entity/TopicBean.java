package com.one.cucumber.entity;

import java.io.Serializable;

/* loaded from: classes3.dex */
public class TopicBean implements Serializable {
    private int browCnt;
    private String content;
    private int count;
    private String cover;

    /* renamed from: id */
    private int f29560id;
    private int rank;
    private String topicName;

    public int getCount() {
        return this.count;
    }

    public void setCount(int i) {
        this.count = i;
    }

    public String getContent() {
        return this.content;
    }

    public void setContent(String str) {
        this.content = str;
    }

    public int getRank() {
        return this.rank;
    }

    public void setRank(int i) {
        this.rank = i;
    }

    public String getCover() {
        return this.cover;
    }

    public void setCover(String str) {
        this.cover = str;
    }

    public String getTopicName() {
        return this.topicName;
    }

    public void setTopicName(String str) {
        this.topicName = str;
    }

    public int getId() {
        return this.f29560id;
    }

    public void setId(int i) {
        this.f29560id = i;
    }

    public int getBrowCnt() {
        return this.browCnt;
    }

    public void setBrowCnt(int i) {
        this.browCnt = i;
    }
}
