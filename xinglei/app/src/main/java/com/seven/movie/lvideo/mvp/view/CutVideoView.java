package com.seven.movie.lvideo.mvp.view;

import android.content.Context;
import android.util.AttributeSet;

/* loaded from: classes14.dex */
public class CutVideoView extends LVideoView {
    public CutVideoView(Context context) {
        super(context);
        initView();
    }

    public CutVideoView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        initView();
    }

    public void initView() {
        initlayoutSeek();
        setLoopPlay(true);
    }

    public void initlayoutSeek() {
        this.layoutSeek.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.lvideo.mvp.view.LVideoView, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public void setProgressAndTime(int i, int i2, int i3, int i4) {
        super.setProgressAndTime(i, i2, i3, i4);
    }

    public void playUrl(String str) {
        setNeedShowWifiTip(false);
        setUpLazy(str, false, null, null, "");
        setRotateViewAuto(false);
        setLockLand(false);
        setNeedLockFull(false);
        setShowFullAnimation(false);
        setReleaseWhenLossAudio(false);
        setIsTouchWiget(false);
        start();
    }
}
