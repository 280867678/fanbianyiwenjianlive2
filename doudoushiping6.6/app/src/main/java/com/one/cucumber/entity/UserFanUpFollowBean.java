package com.one.cucumber.entity;

/* loaded from: classes4.dex */
public class UserFanUpFollowBean {
    private long attentionCnt;
    private long fansCnt;
    private long likeCnt;
    private long uploadCnt;

    public long getAttentionCnt() {
        return this.attentionCnt;
    }

    public void setAttentionCnt(long j) {
        this.attentionCnt = j;
    }

    public long getFansCnt() {
        return this.fansCnt;
    }

    public void setFansCnt(long j) {
        this.fansCnt = j;
    }

    public long getUploadCnt() {
        return this.uploadCnt;
    }

    public void setUploadCnt(long j) {
        this.uploadCnt = j;
    }

    public long getLikeCnt() {
        return this.likeCnt;
    }

    public void setLikeCnt(long j) {
        this.likeCnt = j;
    }

    public String toString() {
        return "UserFanUpFollowBean{attentionCnt=" + this.attentionCnt + ", fansCnt=" + this.fansCnt + ", uploadCnt=" + this.uploadCnt + ", likeCnt=" + this.likeCnt + '}';
    }
}
