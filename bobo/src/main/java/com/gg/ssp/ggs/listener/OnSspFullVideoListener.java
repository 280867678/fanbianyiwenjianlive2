package com.gg.ssp.ggs.listener;

import com.gg.ssp.ggs.entity.SspError;

public interface OnSspFullVideoListener {
    void onClicked();

    void onClose();

    void onComplete();

    void onError(SspError sspError);

    void onSkip();

    void onStart();
}
