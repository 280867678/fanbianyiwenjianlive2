package com.niming.weipa.model;

/* loaded from: classes2.dex */
public class LabelModel {
    private int id;
    private boolean selected;
    private String title;
    private int video_count;

    public int getId() {
        return this.id;
    }

    public String getTitle() {
        return this.title;
    }

    public int getVideo_count() {
        return this.video_count;
    }

    public boolean isSelected() {
        return this.selected;
    }

    public void setId(int i) {
        this.id = i;
    }

    public void setSelected(boolean z) {
        this.selected = z;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public void setVideo_count(int i) {
        this.video_count = i;
    }
}
