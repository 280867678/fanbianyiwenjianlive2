package com.seven.movie.commonservice.systemsetting.bean;

import kotlin.Metadata;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u001a\u0010\f\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\b¨\u0006\u000f"}, m104d2 = {"Lcom/seven/movie/commonservice/systemsetting/bean/RewardConfigp;", "", "()V", "rate", "", "getRate", "()I", "setRate", "(I)V", "singleUpperLimit", "getSingleUpperLimit", "setSingleUpperLimit", "timeLimit", "getTimeLimit", "setTimeLimit", "CommonService_release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes10.dex */
public final class RewardConfigp {
    private int rate;
    private int singleUpperLimit = 500000;
    private int timeLimit;

    public final int getRate() {
        return this.rate;
    }

    public final void setRate(int i) {
        this.rate = i;
    }

    public final int getSingleUpperLimit() {
        return this.singleUpperLimit;
    }

    public final void setSingleUpperLimit(int i) {
        this.singleUpperLimit = i;
    }

    public final int getTimeLimit() {
        return this.timeLimit;
    }

    public final void setTimeLimit(int i) {
        this.timeLimit = i;
    }
}
