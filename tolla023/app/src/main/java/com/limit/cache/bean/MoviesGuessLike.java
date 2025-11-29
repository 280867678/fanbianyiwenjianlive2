package com.limit.cache.bean;

import java.util.List;

/* loaded from: classes.dex */
public class MoviesGuessLike {
    private long click_num;
    private String click_num_str;
    private String cover;
    private String gif;

    /* renamed from: id */
    private int f23099id;
    private String score;
    private String tag_ids;
    private List<VideoTag> tags;
    private String title;

    public long getClick_num() {
        return this.click_num;
    }

    public String getClick_num_str() {
        return this.click_num_str;
    }

    public String getCover() {
        return this.cover;
    }

    public String getGif() {
        return this.gif;
    }

    public int getId() {
        return this.f23099id;
    }

    public String getScore() {
        return this.score;
    }

    public String getTag_ids() {
        return this.tag_ids;
    }

    public List<VideoTag> getTags() {
        return this.tags;
    }

    public String getTitle() {
        return this.title;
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

    public void setGif(String str) {
        this.gif = str;
    }

    public void setId(int i) {
        this.f23099id = i;
    }

    public void setScore(String str) {
        this.score = str;
    }

    public void setTag_ids(String str) {
        this.tag_ids = str;
    }

    public void setTags(List<VideoTag> list) {
        this.tags = list;
    }

    public void setTitle(String str) {
        this.title = str;
    }
}
