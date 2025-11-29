package com.niming.weipa.model;

/* loaded from: classes2.dex */
public class TabClickItemModel {
    private boolean isSelected;
    private String title;

    public TabClickItemModel() {
    }

    public TabClickItemModel(String str, boolean z) {
        this.title = str;
        this.isSelected = z;
    }

    public String getTitle() {
        return this.title;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public boolean isSelected() {
        return this.isSelected;
    }

    public void setSelected(boolean z) {
        this.isSelected = z;
    }
}
