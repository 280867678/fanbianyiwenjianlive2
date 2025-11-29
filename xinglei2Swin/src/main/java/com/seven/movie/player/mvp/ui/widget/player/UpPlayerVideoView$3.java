package com.seven.movie.player.mvp.ui.widget.player;

import com.shuyu.gsyvideoplayer.listener.VideoAllCallBack;
import com.shuyu.gsyvideoplayer.listener.VideoAllCallBack.-CC;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J/\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0016\u0010\u0006\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\b0\u0007\"\u0004\u0018\u00010\bH\u0016¢\u0006\u0002\u0010\t¨\u0006\n"}, d2 = {"com/seven/movie/player/mvp/ui/widget/player/UpPlayerVideoView$3", "Lcom/shuyu/gsyvideoplayer/listener/VideoAllCallBack;", "onAutoComplete", "", "url", "", "objects", "", "", "(Ljava/lang/String;[Ljava/lang/Object;)V", "module_player_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class UpPlayerVideoView$3 implements VideoAllCallBack {
    final /* synthetic */ UpPlayerVideoView this$0;

    public /* synthetic */ void onClickBlank(String str, Object... objArr) {
        -CC.$default$onClickBlank(this, str, objArr);
    }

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

    public /* synthetic */ void onPlayError(String str, Object... objArr) {
        -CC.$default$onPlayError(this, str, objArr);
    }

    public /* synthetic */ void onPrepared(String str, Object... objArr) {
        -CC.$default$onPrepared(this, str, objArr);
    }

    public /* synthetic */ void onQuitFullscreen(String str, Object... objArr) {
        -CC.$default$onQuitFullscreen(this, str, objArr);
    }

    public /* synthetic */ void onQuitSmallWidget(String str, Object... objArr) {
        -CC.$default$onQuitSmallWidget(this, str, objArr);
    }

    public /* synthetic */ void onStartPrepared(String str, Object... objArr) {
        -CC.$default$onStartPrepared(this, str, objArr);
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

    UpPlayerVideoView$3(UpPlayerVideoView upPlayerVideoView) {
        this.this$0 = upPlayerVideoView;
    }

    public void onAutoComplete(@Nullable String str, @NotNull Object... objArr) {
        Intrinsics.checkNotNullParameter(objArr, "objects");
        -CC.$default$onAutoComplete(this, str, Arrays.copyOf(objArr, objArr.length));
        this.this$0.setAutoComplete(1);
    }
}
