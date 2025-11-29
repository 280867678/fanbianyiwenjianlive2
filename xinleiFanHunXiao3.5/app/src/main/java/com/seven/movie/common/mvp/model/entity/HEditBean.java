package com.seven.movie.common.mvp.model.entity;

/* loaded from: classes10.dex */
public class HEditBean<T> {
    private T data;
    private boolean isSelect;

    public boolean isSelect() {
        return this.isSelect;
    }

    public void setSelect(boolean z) {
        this.isSelect = z;
    }

    public T getData() {
        return this.data;
    }

    public void setData(T t) {
        this.data = t;
    }
}
