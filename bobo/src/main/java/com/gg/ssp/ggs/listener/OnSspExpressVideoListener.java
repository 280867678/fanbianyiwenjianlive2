package com.gg.ssp.ggs.listener;

import com.gg.ssp.ggs.entity.SspError;

public interface OnSspExpressVideoListener {
    void onClicked();

    void onError(SspError sspError);

    void onFinish();

    void onSkip();

    void onTick(long j);

    void onTimerFinish();
}
