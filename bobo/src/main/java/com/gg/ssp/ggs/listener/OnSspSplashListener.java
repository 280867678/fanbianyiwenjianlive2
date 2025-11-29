package com.gg.ssp.ggs.listener;

import com.gg.ssp.ggs.entity.SspError;

public interface OnSspSplashListener {
    void onClicked();

    void onDismissed();

    void onError(SspError sspError);

    void onLoad();

    void onTick(long j);
}
