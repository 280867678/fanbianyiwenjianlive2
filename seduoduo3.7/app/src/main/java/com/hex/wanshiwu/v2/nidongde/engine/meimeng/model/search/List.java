package com.hex.wanshiwu.v2.nidongde.engine.meimeng.model.search;

/* renamed from: com.hex.wanshiwu.v2.nidongde.engine.meimeng.model.search.List */
/* loaded from: classes2.dex */
public class List {
    public long clickNum;
    public String clickNumStr;
    public String cover;

    /* renamed from: id */
    public long f29650id;
    public String score;
    public String tagIds;
    public java.util.List<Tag> tags;
    public String title;

    public long getClickNum() {
        return this.clickNum;
    }

    public String getClickNumStr() {
        return this.clickNumStr;
    }

    public String getCover() {
        return this.cover;
    }

    public long getId() {
        return this.f29650id;
    }

    public String getScore() {
        return this.score;
    }

    public String getTagIds() {
        return this.tagIds;
    }

    public java.util.List<Tag> getTags() {
        return this.tags;
    }

    public String getTitle() {
        return this.title;
    }

    public void setClickNum(long j) {
        this.clickNum = j;
    }

    public void setClickNumStr(String str) {
        this.clickNumStr = str;
    }

    public void setCover(String str) {
        this.cover = str;
    }

    public void setId(long j) {
        this.f29650id = j;
    }

    public void setScore(String str) {
        this.score = str;
    }

    public void setTagIds(String str) {
        this.tagIds = str;
    }

    public void setTags(java.util.List<Tag> list) {
        this.tags = list;
    }

    public void setTitle(String str) {
        this.title = str;
    }
}
