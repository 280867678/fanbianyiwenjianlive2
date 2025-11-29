package com.seven.movie.lvideo.mvp.view;

public interface LVideoView$LVideoActionCallBack {
    void onCompletion(boolean z);

    void onPlayError();

    void onPlayNow();

    void showCatonChangeLine();

    void startTrackingTouch();

    void stopTrackingTouch();

    void touchDoubleUp(float f, float f2);
}
