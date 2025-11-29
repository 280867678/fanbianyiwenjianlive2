package com.seven.movie.smallweb.mvp.model.entity;

/* loaded from: classes4.dex */
public class MultiTypeData {
    public static final int MULTI_TYPE_DATA = 1;
    public static final int MULTI_TYPE_NO_DATA = 2;
    private Object data;
    private int posterType;

    public int getPosterType() {
        return this.posterType;
    }

    public void setPosterType(int i) {
        this.posterType = i;
    }

    public Object getData() {
        return this.data;
    }

    public void setData(Object obj) {
        this.data = obj;
    }
}
