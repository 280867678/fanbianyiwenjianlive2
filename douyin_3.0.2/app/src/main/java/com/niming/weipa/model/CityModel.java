package com.niming.weipa.model;

/* loaded from: classes2.dex */
public class CityModel {
    private boolean isSelected;
    private String name;

    public String getName() {
        return this.name;
    }

    public void setName(String str) {
        this.name = str;
    }

    public boolean isSelected() {
        return this.isSelected;
    }

    public void setSelected(boolean z) {
        this.isSelected = z;
    }

    public CityModel(String str, boolean z) {
        this.name = str;
        this.isSelected = z;
    }
}
