package com.seven.movie.commonservice.cache.entity;

/* loaded from: classes10.dex */
public class SessionRedManager {
    private boolean RechargeOutSideRedPoint;
    private boolean RechargeRedPoint;
    private boolean buyRedPoint;
    private boolean feedbackRedPoint;
    private boolean messageRedPoint;
    private boolean outSideMessageRedPoint;
    private boolean outSideRedPoint;
    private boolean outSideVipRedPoint;

    public boolean isOutSideRedPoint() {
        return this.outSideRedPoint;
    }

    public void setOutSideRedPoint(boolean z) {
        this.outSideRedPoint = z;
    }

    public boolean isOutSideMessageRedPoint() {
        return this.outSideMessageRedPoint;
    }

    public void setOutSideMessageRedPoint(boolean z) {
        this.outSideMessageRedPoint = z;
    }

    public boolean isOutSideVipRedPoint() {
        return this.outSideVipRedPoint;
    }

    public void setOutSideVipRedPoint(boolean z) {
        this.outSideVipRedPoint = z;
    }

    public boolean isBuyRedPoint() {
        return this.buyRedPoint;
    }

    public void setBuyRedPoint(boolean z) {
        this.buyRedPoint = z;
    }

    public boolean isRechargeOutSideRedPoint() {
        return this.RechargeOutSideRedPoint;
    }

    public void setRechargeOutSideRedPoint(boolean z) {
        this.RechargeOutSideRedPoint = z;
    }

    public boolean isRechargeRedPoint() {
        return this.RechargeRedPoint;
    }

    public void setRechargeRedPoint(boolean z) {
        this.RechargeRedPoint = z;
    }

    public boolean isMessageRedPoint() {
        return this.messageRedPoint;
    }

    public void setMessageRedPoint(boolean z) {
        this.messageRedPoint = z;
    }

    public boolean isFeedbackRedPoint() {
        return this.feedbackRedPoint;
    }

    public void setFeedbackRedPoint(boolean z) {
        this.feedbackRedPoint = z;
    }
}
