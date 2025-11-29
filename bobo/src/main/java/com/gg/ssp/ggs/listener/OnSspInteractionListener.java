package com.gg.ssp.ggs.listener;

import com.gg.ssp.ggs.entity.SspError;

public interface OnSspInteractionListener {
    void onClicked();

    void onError(SspError sspError);

    void onReceiv();
}
