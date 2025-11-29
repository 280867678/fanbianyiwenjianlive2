package com.seven.movie.commondata.entity.req;

/* loaded from: classes10.dex */
public class QPosterFlow {
    public static final int POSTER_FLOW_MORE_PLAY = 2;
    public static final int POSTER_FLOW_NEWEST = 0;
    public static final int POSTER_FLOW_ORDER = 1;
    public static final int POSTER_FLOW_RANDOM = 3;
    private int flowType;
    private int plateId;
    private int playNum;
    private int[] positions;
    private long upTime;
    private int videoInfoId;

    public int getFlowType() {
        return this.flowType;
    }

    public void setFlowType(int i) {
        this.flowType = i;
    }

    public int getPlateId() {
        return this.plateId;
    }

    public void setPlateId(int i) {
        this.plateId = i;
    }

    public int getPlayNum() {
        return this.playNum;
    }

    public void setPlayNum(int i) {
        this.playNum = i;
    }

    public long getUpTime() {
        return this.upTime;
    }

    public void setUpTime(long j) {
        this.upTime = j;
    }

    public int getVideoInfoId() {
        return this.videoInfoId;
    }

    public void setVideoInfoId(int i) {
        this.videoInfoId = i;
    }

    public int[] getPositions() {
        return this.positions;
    }

    public void setPositions(int[] iArr) {
        this.positions = iArr;
    }
}
