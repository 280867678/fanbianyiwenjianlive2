package com.one.tomato.mvp.p080ui.cinema.controll;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import com.dueeeke.videoplayer.controller.BaseVideoController;
import com.dueeeke.videoplayer.player.AbstractPlayer;
import com.dueeeke.videoplayer.player.BaseIjkVideoView;
import com.dueeeke.videoplayer.player.IjkVideoView;
import com.dueeeke.videoplayer.player.ProgressManager;
import com.dueeeke.videoplayer.util.PlayerUtils;
import com.one.tomato.utils.CrashHandler;
import com.one.tomato.utils.DataUploadUtil;
import com.one.tomato.utils.PostUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.one.tomato.mvp.ui.cinema.controll.PostVideoIjkPlayView */
/* compiled from: PostVideoIjkPlayView.kt */
public final class PostVideoIjkPlayView extends IjkVideoView {
    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public PostVideoIjkPlayView(Context context) {
        super(context);
        Intrinsics.checkParameterIsNotNull(context, "context");
        this.mOrientationEventListener.disable();
    }

    public final void setmPlayerContainerBackGraoundColor(int i) {
        this.mPlayerContainer.setBackgroundColor(i);
    }

    public final void setmPlayerContainerBackGraound(Drawable drawable) {
        FrameLayout frameLayout;
        if (drawable != null && (frameLayout = this.mPlayerContainer) != null) {
            frameLayout.setBackground(drawable);
        }
    }

    /* access modifiers changed from: protected */
    @Override // com.dueeeke.videoplayer.player.BaseIjkVideoView
    public void startPlay() {
        super.startPlay();
    }

    /* access modifiers changed from: protected */
    @Override // com.dueeeke.videoplayer.player.BaseIjkVideoView
    public boolean checkNetwork() {
        BaseVideoController baseVideoController;
        if (!PostUtils.INSTANCE.is4GVideoPlay() && PlayerUtils.getNetworkType(getContext()) == 4 && !BaseIjkVideoView.IS_PLAY_ON_MOBILE_NETWORK && (baseVideoController = this.mVideoController) != null) {
            if (baseVideoController != null) {
                baseVideoController.showStatusView();
            }
            PostUtils.INSTANCE.set4GVideoPlay(true);
        }
        return false;
    }

    public final String getCurrentUrl() {
        return getUrl();
    }

    public final ProgressManager getProgressManger() {
        return this.mProgressManager;
    }

    @Override // com.dueeeke.videoplayer.player.BaseIjkVideoView, com.dueeeke.videoplayer.listener.PlayerEventListener
    public void onError(String str) {
        super.onError(str);
        String str2 = "error: " + str + " url:" + getUrl();
        AbstractPlayer abstractPlayer = this.mMediaPlayer;
        DataUploadUtil.uploadPlayError(str2, 0, "PostVideoIjkPlayView", abstractPlayer != null ? (int) abstractPlayer.getCurrentPosition() : 0);
        CrashHandler.getInstance().handleException("url = " + getUrl() + "\n" + str, 15);
    }

    public final void switchDefinition() {
        addDisplay();
        getCurrentPosition();
        startPrepare(true);
    }
}
