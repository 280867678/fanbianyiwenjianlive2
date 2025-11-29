package com.seven.movie.player.mvp.p099ui.widget.listener;

import com.alipay.sdk.widget.C1065j;
import com.amazonaws.mobileconnectors.p024s3.transferutility.TransferTable;
import com.seven.movie.commonres.helper.CommonInterface;
import com.seven.movie.commonservice.content.bean.VideoListBean;
import com.seven.movie.commonservice.operation.bean.PlayLog;
import com.seven.movie.commonservice.p069ad.bean.PVideoDetail;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\b&\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\b\u0010\b\u001a\u00020\tH&J\u0012\u0010\n\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0016J\n\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0016J\n\u0010\u000f\u001a\u0004\u0018\u00010\u000eH&J\n\u0010\u0010\u001a\u0004\u0018\u00010\u0011H&J\n\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016J\b\u0010\u0013\u001a\u00020\u0004H\u0016J\u0018\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\tH\u0016J\u0010\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u0007H\u0016J\b\u0010\u0019\u001a\u00020\tH\u0016J\b\u0010\u001a\u001a\u00020\u0004H\u0016J\u001a\u0010\u001b\u001a\u00020\u00042\b\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u001e\u001a\u00020\u0007H\u0016J\b\u0010\u001f\u001a\u00020\u0004H\u0016J\b\u0010 \u001a\u00020\u0004H\u0016J\u0010\u0010!\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020\u0007H\u0016J\b\u0010#\u001a\u00020\u0004H\u0016J\b\u0010$\u001a\u00020\u0004H\u0016J\b\u0010%\u001a\u00020\u0004H\u0016J\u001a\u0010&\u001a\u00020\u00042\u0006\u0010'\u001a\u00020\u00072\b\u0010(\u001a\u0004\u0018\u00010)H\u0016J\b\u0010*\u001a\u00020\u0004H\u0016J\b\u0010+\u001a\u00020\u0004H\u0016J\b\u0010,\u001a\u00020\u0004H\u0016J\u0010\u0010-\u001a\u00020\u00042\u0006\u0010.\u001a\u00020\u0007H\u0016¨\u0006/"}, m104d2 = {"Lcom/seven/movie/player/mvp/ui/widget/listener/PlayerStatesAdapter;", "Lcom/seven/movie/player/mvp/ui/widget/listener/PlayerStatesListener;", "()V", "autoComplete", "", "buyVideo", "videoId", "", "doCheckDoubleSpeed", "", "freeWatchVideo", "freeAddr", "", "getMyPlayLog", "Lcom/seven/movie/commonservice/operation/bean/PlayLog;", "getPlayLog", "getPlayerVideoDetail", "Lcom/seven/movie/commonservice/ad/bean/PVideoDetail;", "getVideoMyDetail", "onAdsCLick", "onBackClick", "isFullScreen", "isLockLand", "onBuffingUpdate", "currentTime", "onCheckDoubleSpeed", "onCollectClick", "onEpisodeClick", "bean", "Lcom/seven/movie/commonservice/content/bean/VideoListBean;", "pageIndex", "onErrorClick", "onOtherAdsCLick", "onPrepared", "duration", "onReadyPlayClick", C1065j.f696e, "onShareClick", "onTabClick", "tabId", "clickCallBack", "Lcom/seven/movie/commonres/helper/CommonInterface$TabClickCallBack;", "onThrowingOnClick", "onTryPlay", "onTvNext", "setStatus", TransferTable.COLUMN_STATE, "module_player_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.player.mvp.ui.widget.listener.PlayerStatesAdapter */
/* loaded from: classes3.dex */
public abstract class PlayerStatesAdapter implements PlayerStatesListener {
    @Override // com.seven.movie.player.mvp.p099ui.widget.listener.PlayerStatesListener
    public void autoComplete() {
    }

    @Override // com.seven.movie.player.mvp.p099ui.widget.listener.PlayerStatesListener
    public void buyVideo(int i) {
    }

    public abstract boolean doCheckDoubleSpeed();

    @Override // com.seven.movie.player.mvp.p099ui.widget.listener.PlayerStatesListener
    public void freeWatchVideo(@Nullable String str) {
    }

    @Nullable
    public abstract PlayLog getPlayLog();

    @Nullable
    public abstract PVideoDetail getPlayerVideoDetail();

    @Override // com.seven.movie.player.mvp.p099ui.widget.listener.PlayerStatesListener
    public void onAdsCLick() {
    }

    @Override // com.seven.movie.player.mvp.p099ui.widget.listener.PlayerStatesListener
    public void onBackClick(boolean z, boolean z2) {
    }

    @Override // com.seven.movie.player.mvp.p099ui.widget.listener.PlayerStatesListener
    public void onBuffingUpdate(int i) {
    }

    @Override // com.seven.movie.player.mvp.p099ui.widget.listener.PlayerStatesListener
    public void onCollectClick() {
    }

    @Override // com.seven.movie.player.mvp.p099ui.widget.listener.PlayerStatesListener
    public void onEpisodeClick(@Nullable VideoListBean videoListBean, int i) {
    }

    @Override // com.seven.movie.player.mvp.p099ui.widget.listener.PlayerStatesListener
    public void onErrorClick() {
    }

    @Override // com.seven.movie.player.mvp.p099ui.widget.listener.PlayerStatesListener
    public void onOtherAdsCLick() {
    }

    @Override // com.seven.movie.player.mvp.p099ui.widget.listener.PlayerStatesListener
    public void onPrepared(int i) {
    }

    @Override // com.seven.movie.player.mvp.p099ui.widget.listener.PlayerStatesListener
    public void onReadyPlayClick() {
    }

    @Override // com.seven.movie.player.mvp.p099ui.widget.listener.PlayerStatesListener
    public void onRefresh() {
    }

    @Override // com.seven.movie.player.mvp.p099ui.widget.listener.PlayerStatesListener
    public void onShareClick() {
    }

    @Override // com.seven.movie.player.mvp.p099ui.widget.listener.PlayerStatesListener
    public void onTabClick(int i, @Nullable CommonInterface.TabClickCallBack tabClickCallBack) {
    }

    @Override // com.seven.movie.player.mvp.p099ui.widget.listener.PlayerStatesListener
    public void onThrowingOnClick() {
    }

    @Override // com.seven.movie.player.mvp.p099ui.widget.listener.PlayerStatesListener
    public void onTryPlay() {
    }

    @Override // com.seven.movie.player.mvp.p099ui.widget.listener.PlayerStatesListener
    public void onTvNext() {
    }

    @Override // com.seven.movie.player.mvp.p099ui.widget.listener.PlayerStatesListener
    public void setStatus(int i) {
    }

    @Override // com.seven.movie.player.mvp.p099ui.widget.listener.PlayerStatesListener
    public boolean onCheckDoubleSpeed() {
        return doCheckDoubleSpeed();
    }

    @Override // com.seven.movie.player.mvp.p099ui.widget.listener.PlayerStatesListener
    @Nullable
    public PlayLog getMyPlayLog() {
        return getPlayLog();
    }

    @Override // com.seven.movie.player.mvp.p099ui.widget.listener.PlayerStatesListener
    @Nullable
    public PVideoDetail getVideoMyDetail() {
        return getPlayerVideoDetail();
    }
}
