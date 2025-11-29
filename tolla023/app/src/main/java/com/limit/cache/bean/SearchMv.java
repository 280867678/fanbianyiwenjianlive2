package com.limit.cache.bean;

import java.util.List;

/* loaded from: classes.dex */
public class SearchMv {
    private String avatar;
    private long click_num;
    private String click_num_str;
    private String cover;
    private String icon;

    /* renamed from: id */
    private int f23124id;
    private String score;
    private List<VideoTag> tags;
    private String title;
    private String uname;

    public String getAvatar() {
        return this.avatar;
    }

    public long getClick_num() {
        return this.click_num;
    }

    public String getClick_num_str() {
        return this.click_num_str;
    }

    public String getCover() {
        return this.cover;
    }

    public String getIcon() {
        return this.icon;
    }

    public int getId() {
        return this.f23124id;
    }

    public String getScore() {
        return this.score;
    }

    public List<VideoTag> getTags() {
        return this.tags;
    }

    public String getTitle() {
        return this.title;
    }

    public String getUname() {
        return this.uname;
    }

    public void setClick_num(long j) {
        this.click_num = j;
    }

    public void setClick_num_str(String str) {
        this.click_num_str = str;
    }

    public void setCover(String str) {
        this.cover = str;
    }

    public void setId(int i) {
        this.f23124id = i;
    }

    public void setScore(String str) {
        this.score = str;
    }

    public void setTags(List<VideoTag> list) {
        this.tags = list;
    }

    public void setTitle(String str) {
        this.title = str;
    }
}
