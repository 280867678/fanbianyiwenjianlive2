package com.one.cucumber.entity;

import com.flyco.tablayout.p170a.AbstractC5151a;

/* loaded from: classes4.dex */
public class TabEntity implements AbstractC5151a {
    public int selectedIcon;
    public String title;
    public int unSelectedIcon;

    public TabEntity(String str, int i, int i2) {
        this.title = str;
        this.selectedIcon = i;
        this.unSelectedIcon = i2;
    }

    @Override // com.flyco.tablayout.p170a.AbstractC5151a
    public String getTabTitle() {
        return this.title;
    }

    @Override // com.flyco.tablayout.p170a.AbstractC5151a
    public int getTabSelectedIcon() {
        return this.selectedIcon;
    }

    @Override // com.flyco.tablayout.p170a.AbstractC5151a
    public int getTabUnselectedIcon() {
        return this.unSelectedIcon;
    }
}
