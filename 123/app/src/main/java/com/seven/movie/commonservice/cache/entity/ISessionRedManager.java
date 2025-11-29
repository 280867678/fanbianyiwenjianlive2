package com.seven.movie.commonservice.cache.entity;

import androidx.annotation.Nullable;

/* loaded from: classes10.dex */
public interface ISessionRedManager {
    @Nullable
    SessionRedManager getSessionRedManager();

    boolean isBuyRedPoint();

    boolean isFeedbackRedPoint();

    boolean isMessageRedPoint();

    boolean isOutSideMessageRedPoint();

    boolean isOutSideRedPoint();

    boolean isOutSideVipRedPoint();

    boolean isRechargeOutSideRedPoint();

    boolean isRechargeRedPoint();

    void setBuyRedPoint(boolean z);

    void setFeedbackRedPoint(boolean z);

    void setMessageRedPoint(boolean z);

    void setOutSideMessageRedPoint(boolean z);

    void setOutSideRedPoint(boolean z);

    void setOutSideVipRedPoint(boolean z);

    void setRechargeOutSideRedPoint(boolean z);

    void setRechargeRedPoint(boolean z);

    void setSessionRedManager(SessionRedManager sessionRedManager);
}
