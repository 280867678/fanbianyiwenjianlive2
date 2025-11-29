package com.seven.movie.pay.mvp.model.entity.req;

/* loaded from: classes2.dex */
public class MultiTypePayData {
    public static final int MULTI_TYPE_BALANCE_DETAIL = 1;
    public static final int MULTI_TYPE_TITLE = 11;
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
