package com.one.cucumber.entity;

import com.chad.library.adapter.base.entity.MultiItemEntity;

/* loaded from: classes4.dex */
public class PayMovieMultiType<T> implements MultiItemEntity {
    public static final int TYPE_NORMAL = 1;
    public static final int TYPE_SMALL = 2;
    private T data;
    private int itemType;

    public T getData() {
        return this.data;
    }

    public void setData(T t) {
        this.data = t;
    }

    @Override // com.chad.library.adapter.base.entity.MultiItemEntity
    public int getItemType() {
        return this.itemType;
    }

    public void setItemType(int i) {
        this.itemType = i;
    }
}
