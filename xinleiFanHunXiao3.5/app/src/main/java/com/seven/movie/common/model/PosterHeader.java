package com.seven.movie.common.model;

/* loaded from: classes10.dex */
public class PosterHeader {
    private boolean hasMore;
    private int moduleId;
    private int moduleType;
    private String title;

    public String getTitle() {
        return this.title;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public boolean isHasMore() {
        return this.hasMore;
    }

    public void setHasMore(boolean z) {
        this.hasMore = z;
    }

    public int getModuleId() {
        return this.moduleId;
    }

    public void setModuleId(int i) {
        this.moduleId = i;
    }

    public int getModuleType() {
        return this.moduleType;
    }

    public void setModuleType(int i) {
        this.moduleType = i;
    }

    public String toString() {
        return "PosterHeader{title='" + this.title + "'}";
    }
}
