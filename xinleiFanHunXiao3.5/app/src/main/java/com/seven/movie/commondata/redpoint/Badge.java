package com.seven.movie.commondata.redpoint;

import java.io.Serializable;

/* loaded from: classes10.dex */
public class Badge implements Serializable {
    private int category;
    private int count;
    private int displayMode;
    private int groupId;

    public int getCategory() {
        return this.category;
    }

    public void setCategory(int i) {
        this.category = i;
    }

    public int getCount() {
        return this.count;
    }

    public void setCount(int i) {
        this.count = i;
    }

    public int getDisplayMode() {
        return this.displayMode;
    }

    public void setDisplayMode(int i) {
        this.displayMode = i;
    }

    public int getGroupId() {
        return this.groupId;
    }

    public void setGroupId(int i) {
        this.groupId = i;
    }

    public String toString() {
        return "Badge{groupId=" + this.groupId + ", category=" + this.category + ", count=" + this.count + ", displayMode=" + this.displayMode + '}';
    }
}
