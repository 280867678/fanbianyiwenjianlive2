package com.seven.movie.common.hview;

import com.seven.movie.common.hview.PosterViewHelper.AnonymousClass8;
import com.shuyu.gsyvideoplayer.listener.VideoAllCallBack;
import com.shuyu.gsyvideoplayer.listener.VideoAllCallBack.-CC;

class PosterViewHelper$8$1 implements VideoAllCallBack {
    boolean isStart = null;
    final /* synthetic */ AnonymousClass8 this$1;

    public /* synthetic */ void onClickBlankFullscreen(String str, Object... objArr) {
        -CC.$default$onClickBlankFullscreen(this, str, objArr);
    }

    public /* synthetic */ void onClickResume(String str, Object... objArr) {
        -CC.$default$onClickResume(this, str, objArr);
    }

    public /* synthetic */ void onClickResumeFullscreen(String str, Object... objArr) {
        -CC.$default$onClickResumeFullscreen(this, str, objArr);
    }

    public /* synthetic */ void onClickSeekbar(String str, Object... objArr) {
        -CC.$default$onClickSeekbar(this, str, objArr);
    }

    public /* synthetic */ void onClickSeekbarFullscreen(String str, Object... objArr) {
        -CC.$default$onClickSeekbarFullscreen(this, str, objArr);
    }

    public /* synthetic */ void onClickStartError(String str, Object... objArr) {
        -CC.$default$onClickStartError(this, str, objArr);
    }

    public /* synthetic */ void onClickStartIcon(String str, Object... objArr) {
        -CC.$default$onClickStartIcon(this, str, objArr);
    }

    public /* synthetic */ void onClickStartThumb(String str, Object... objArr) {
        -CC.$default$onClickStartThumb(this, str, objArr);
    }

    public /* synthetic */ void onClickStop(String str, Object... objArr) {
        -CC.$default$onClickStop(this, str, objArr);
    }

    public /* synthetic */ void onClickStopFullscreen(String str, Object... objArr) {
        -CC.$default$onClickStopFullscreen(this, str, objArr);
    }

    public /* synthetic */ void onComplete(String str, Object... objArr) {
        -CC.$default$onComplete(this, str, objArr);
    }

    public /* synthetic */ void onEnterFullscreen(String str, Object... objArr) {
        -CC.$default$onEnterFullscreen(this, str, objArr);
    }

    public /* synthetic */ void onEnterSmallWidget(String str, Object... objArr) {
        -CC.$default$onEnterSmallWidget(this, str, objArr);
    }

    public /* synthetic */ void onQuitFullscreen(String str, Object... objArr) {
        -CC.$default$onQuitFullscreen(this, str, objArr);
    }

    public /* synthetic */ void onQuitSmallWidget(String str, Object... objArr) {
        -CC.$default$onQuitSmallWidget(this, str, objArr);
    }

    public void onStartPrepared(String str, Object... objArr) {
    }

    public /* synthetic */ void onTouchScreenSeekLight(String str, Object... objArr) {
        -CC.$default$onTouchScreenSeekLight(this, str, objArr);
    }

    public /* synthetic */ void onTouchScreenSeekPosition(String str, Object... objArr) {
        -CC.$default$onTouchScreenSeekPosition(this, str, objArr);
    }

    public /* synthetic */ void onTouchScreenSeekVolume(String str, Object... objArr) {
        -CC.$default$onTouchScreenSeekVolume(this, str, objArr);
    }

    PosterViewHelper$8$1(AnonymousClass8 anonymousClass8) {
        this.this$1 = anonymousClass8;
    }

    public void onPrepared(String str, Object... objArr) {
        this.isStart = true;
        str = this.this$1.val$prePlayer;
        if (str != null) {
            str.onPlayStart();
        }
    }

    public void onPlayError(String str, Object... objArr) {
        this.isStart = null;
    }

    public void onClickBlank(String str, Object... objArr) {
        str = this.this$1.this$0;
        PosterViewHelper.access$300(str, PosterViewHelper.access$200(str));
    }

    public void onAutoComplete(String str, Object... objArr) {
        str = this.this$1.val$prePlayer;
        if (str != null && this.isStart != null) {
            this.isStart = null;
            str.onPlayComplete();
        }
    }
}
