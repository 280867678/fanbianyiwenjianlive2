package com.seven.movie.commonservice.user.bean;

/* loaded from: classes10.dex */
public class Messageq {
    public static final int MESSAGE_APPLY_MOVIE = 8;
    public static final int MESSAGE_COMMENT = 5;
    public static final int MESSAGE_FANS = 6;
    public static final int MESSAGE_FEEDBACK = 2;
    public static final int MESSAGE_LIKE = 4;
    public static final int MESSAGE_REWARD = 7;
    public static final int MESSAGE_SYSTEM = 1;
    public static final int MESSAGE_USER = 3;
    private long fetchTime;
    private int msgType;

    public long getFetchTime() {
        return this.fetchTime;
    }

    public void setFetchTime(long j) {
        this.fetchTime = j;
    }

    public int getMsgType() {
        return this.msgType;
    }

    public void setMsgType(int i) {
        this.msgType = i;
    }
}
