package com.seven.movie.player.mvp.ui.widget.listener;

import com.seven.movie.commonres.helper.CommonInterface.TabClickCallBack;
import com.seven.movie.commonservice.ad.bean.PVideoDetail;
import com.seven.movie.commonservice.content.bean.VideoListBean;
import com.seven.movie.commonservice.operation.bean.PlayLog;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\b&\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\b\u0010\b\u001a\u00020\tH&J\u0012\u0010\n\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0016J\n\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0016J\n\u0010\u000f\u001a\u0004\u0018\u00010\u000eH&J\n\u0010\u0010\u001a\u0004\u0018\u00010\u0011H&J\n\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016J\b\u0010\u0013\u001a\u00020\u0004H\u0016J\u0018\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\tH\u0016J\u0010\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u0007H\u0016J\b\u0010\u0019\u001a\u00020\tH\u0016J\b\u0010\u001a\u001a\u00020\u0004H\u0016J\u001a\u0010\u001b\u001a\u00020\u00042\b\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u001e\u001a\u00020\u0007H\u0016J\b\u0010\u001f\u001a\u00020\u0004H\u0016J\b\u0010 \u001a\u00020\u0004H\u0016J\u0010\u0010!\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020\u0007H\u0016J\b\u0010#\u001a\u00020\u0004H\u0016J\b\u0010$\u001a\u00020\u0004H\u0016J\b\u0010%\u001a\u00020\u0004H\u0016J\u001a\u0010&\u001a\u00020\u00042\u0006\u0010'\u001a\u00020\u00072\b\u0010(\u001a\u0004\u0018\u00010)H\u0016J\b\u0010*\u001a\u00020\u0004H\u0016J\b\u0010+\u001a\u00020\u0004H\u0016J\b\u0010,\u001a\u00020\u0004H\u0016J\u0010\u0010-\u001a\u00020\u00042\u0006\u0010.\u001a\u00020\u0007H\u0016¨\u0006/"}, d2 = {"Lcom/seven/movie/player/mvp/ui/widget/listener/PlayerStatesAdapter;", "Lcom/seven/movie/player/mvp/ui/widget/listener/PlayerStatesListener;", "()V", "autoComplete", "", "buyVideo", "videoId", "", "doCheckDoubleSpeed", "", "freeWatchVideo", "freeAddr", "", "getMyPlayLog", "Lcom/seven/movie/commonservice/operation/bean/PlayLog;", "getPlayLog", "getPlayerVideoDetail", "Lcom/seven/movie/commonservice/ad/bean/PVideoDetail;", "getVideoMyDetail", "onAdsCLick", "onBackClick", "isFullScreen", "isLockLand", "onBuffingUpdate", "currentTime", "onCheckDoubleSpeed", "onCollectClick", "onEpisodeClick", "bean", "Lcom/seven/movie/commonservice/content/bean/VideoListBean;", "pageIndex", "onErrorClick", "onOtherAdsCLick", "onPrepared", "duration", "onReadyPlayClick", "onRefresh", "onShareClick", "onTabClick", "tabId", "clickCallBack", "Lcom/seven/movie/commonres/helper/CommonInterface$TabClickCallBack;", "onThrowingOnClick", "onTryPlay", "onTvNext", "setStatus", "state", "module_player_hlwRelease"}, k = 1, mv = {1, 4, 0})
public abstract class PlayerStatesAdapter implements PlayerStatesListener {
    public void autoComplete() {
    }

    public void buyVideo(int i) {
    }

    public abstract boolean doCheckDoubleSpeed();

    public void freeWatchVideo(@Nullable String str) {
    }

    @Nullable
    public abstract PlayLog getPlayLog();

    @Nullable
    public abstract PVideoDetail getPlayerVideoDetail();

    public void onAdsCLick() {
    }

    public void onBackClick(boolean z, boolean z2) {
    }

    public void onBuffingUpdate(int i) {
    }

    public void onCollectClick() {
    }

    public void onEpisodeClick(@Nullable VideoListBean videoListBean, int i) {
    }

    public void onErrorClick() {
    }

    public void onOtherAdsCLick() {
    }

    public void onPrepared(int i) {
    }

    public void onReadyPlayClick() {
    }

    public void onRefresh() {
    }

    public void onShareClick() {
    }

    public void onTabClick(int i, @Nullable TabClickCallBack tabClickCallBack) {
    }

    public void onThrowingOnClick() {
    }

    public void onTryPlay() {
    }

    public void onTvNext() {
    }

    public void setStatus(int i) {
    }

    public boolean onCheckDoubleSpeed() {
        return doCheckDoubleSpeed();
    }

    @Nullable
    public PlayLog getMyPlayLog() {
        return getPlayLog();
    }

    @Nullable
    public PVideoDetail getVideoMyDetail() {
        return getPlayerVideoDetail();
    }
}
