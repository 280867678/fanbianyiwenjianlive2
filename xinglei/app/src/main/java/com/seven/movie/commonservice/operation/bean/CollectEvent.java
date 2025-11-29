package com.seven.movie.commonservice.operation.bean;

/* loaded from: classes10.dex */
public class CollectEvent {
    public static final int C_EVENT_MOVIE_MODULE = 8;
    public static final int C_EVENT_PROMOTE = 10;
    public static final int C_EVENT_SHARE = 12;
    private String data;
    private long gmtCreate;
    private int logType;

    public int getLogType() {
        return this.logType;
    }

    public void setLogType(int i) {
        this.logType = i;
    }

    public long getGmtCreate() {
        return this.gmtCreate;
    }

    public void setGmtCreate(long j) {
        this.gmtCreate = j;
    }

    public String getData() {
        return this.data;
    }

    public void setData(String str) {
        this.data = str;
    }
}
