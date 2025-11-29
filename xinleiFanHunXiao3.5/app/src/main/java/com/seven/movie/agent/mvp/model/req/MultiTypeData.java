package com.seven.movie.agent.mvp.model.req;

/* loaded from: classes9.dex */
public class MultiTypeData {
    public static final int MULTI_TYPE_DATA = 1;
    public static final int MULTI_TYPE_GAME = 5;
    public static final int MULTI_TYPE_GAME_AD = 6;
    public static final int MULTI_TYPE_NO_DATA = 2;
    public static final int MULTI_TYPE_QUOTA_BALANCE = 3;
    public static final int MULTI_TYPE_QUOTA_OTHER = 4;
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
