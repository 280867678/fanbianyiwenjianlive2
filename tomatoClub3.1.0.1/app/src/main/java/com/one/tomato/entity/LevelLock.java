package com.one.tomato.entity;

/* loaded from: classes.dex */
public class LevelLock {
    private String content;
    private int icon;
    private String title;
    private boolean unlock;

    public String getContent() {
        return this.content;
    }

    public int getIcon() {
        return this.icon;
    }

    public String getTitle() {
        return this.title;
    }

    public boolean isUnlock() {
        return this.unlock;
    }

    public void setContent(String str) {
        this.content = str;
    }

    public void setIcon(int i) {
        this.icon = i;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public void setUnlock(boolean z) {
        this.unlock = z;
    }
}
