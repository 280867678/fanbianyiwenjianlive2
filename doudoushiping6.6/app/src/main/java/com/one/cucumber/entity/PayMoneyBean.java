package com.one.cucumber.entity;

import com.chad.library.adapter.base.entity.MultiItemEntity;

/* loaded from: classes4.dex */
public class PayMoneyBean implements MultiItemEntity {
    public static final int LONG = 2;
    public static final int SHORT = 1;
    private boolean checked;
    private int itemType;
    private int num;

    public PayMoneyBean(int i) {
        this.itemType = i;
    }

    public int getNum() {
        return this.num;
    }

    public void setNum(int i) {
        this.num = i;
    }

    public boolean isChecked() {
        return this.checked;
    }

    public void setChecked(boolean z) {
        this.checked = z;
    }

    @Override // com.chad.library.adapter.base.entity.MultiItemEntity
    public int getItemType() {
        return this.itemType;
    }
}
