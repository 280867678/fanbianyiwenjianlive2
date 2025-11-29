package com.seven.movie.home.mvp.presenter;

import com.jess.arms.mvp.IView;
import com.seven.movie.commonsdk.core.EventBusHub.UP_PLAYER;
import com.seven.movie.commonservice.ad.bean.PVideoAddr;
import com.seven.movie.commonservice.ad.bean.PVideoDetail;
import com.seven.movie.commonservice.ad.bean.ResourceEntity;
import com.seven.movie.commonservice.cache.entity.ISessionUser;
import com.seven.movie.commonservice.cache.entity.SessionUser;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.operation.bean.PlayLog;
import com.seven.movie.commonservice.user.service.FeedBackServiceBizService;
import com.seven.movie.commonservice.user.service.FeedBackServiceBizService.DefaultImpls;
import com.seven.movie.home.mvp.ui.utils.PlayerTransform;
import com.seven.movie.home.mvp.ui.view.VideoPlayerView;
import com.seven.movie.player.mvp.ui.widget.listener.PlayerStatesAdapter;
import com.seven.movie.player.mvp.ui.widget.log.RecordPlayerLog;
import com.seven.movie.player.mvp.ui.widget.player.FinishScreenListener;
import com.seven.movie.player.mvp.ui.widget.player.UpPlayerVideoView;
import com.shuyu.gsyvideoplayer.GSYVideoManager;
import com.shuyu.gsyvideoplayer.model.PlayRecord;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.simple.eventbus.EventBus;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000=\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\b\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\u0005\u001a\u00020\u0006H\u0016J\n\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016J\b\u0010\t\u001a\u00020\nH\u0016J\b\u0010\u000b\u001a\u00020\u0003H\u0016J\u0018\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0003H\u0016J\u0012\u0010\u0010\u001a\u00020\u00032\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0016J\b\u0010\u0013\u001a\u00020\rH\u0016J\b\u0010\u0014\u001a\u00020\rH\u0016J\b\u0010\u0015\u001a\u00020\rH\u0016J\u0010\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0018H\u0016¨\u0006\u0019¸\u0006\u0000"}, d2 = {"com/seven/movie/home/mvp/presenter/ColumnUpPresenter$setPlayerListener$1$1", "Lcom/seven/movie/player/mvp/ui/widget/listener/PlayerStatesAdapter;", "checkPlayerStateCanPlay", "", "doCheckDoubleSpeed", "fetchVideoInfo", "", "getPlayLog", "Lcom/seven/movie/commonservice/operation/bean/PlayLog;", "getPlayerVideoDetail", "Lcom/seven/movie/commonservice/ad/bean/PVideoDetail;", "isCanPlay", "onBackClick", "", "isFullScreen", "isLockLand", "onCheckClarity", "resolution", "Lcom/seven/movie/commonservice/ad/bean/ResourceEntity;", "onCollectClick", "onErrorClick", "onRefresh", "provideResource", "resolutionType", "", "module_home_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class ColumnUpPresenter$setPlayerListener$$inlined$apply$lambda$1 extends PlayerStatesAdapter {
    final /* synthetic */ boolean $isFree$inlined;
    final /* synthetic */ int $playPosition$inlined;
    final /* synthetic */ VideoPlayerView $this_apply;
    final /* synthetic */ ColumnUpPresenter this$0;

    public boolean isCanPlay() {
        return false;
    }

    ColumnUpPresenter$setPlayerListener$$inlined$apply$lambda$1(VideoPlayerView videoPlayerView, ColumnUpPresenter columnUpPresenter, boolean z, int i) {
        this.$this_apply = videoPlayerView;
        this.this$0 = columnUpPresenter;
        this.$isFree$inlined = z;
        this.$playPosition$inlined = i;
    }

    @NotNull
    public String provideResource(int i) {
        PlayerTransform playerTransform = PlayerTransform.INSTANCE;
        PVideoAddr pVideoAddr = this.this$0.getPVideoAddr();
        Intrinsics.checkNotNull(pVideoAddr);
        i = playerTransform.provideUrl(i, pVideoAddr);
        this.$this_apply.doPlay(this.$isFree$inlined);
        PVideoDetail access$getVideoDetail$p = ColumnUpPresenter.access$getVideoDetail$p(this.this$0);
        if (access$getVideoDetail$p != null) {
            ColumnUpPresenter.access$addHistory(this.this$0, access$getVideoDetail$p.getId(), this.$playPosition$inlined / 1000);
        }
        return i != 0 ? i : "";
    }

    public boolean checkPlayerStateCanPlay() {
        if (!isCanPlay()) {
            if (!this.$isFree$inlined) {
                return false;
            }
        }
        return true;
    }

    @NotNull
    public String fetchVideoInfo() {
        PVideoAddr pVideoAddr = this.this$0.getPVideoAddr();
        if (pVideoAddr != null) {
            String pVideoAddr2 = pVideoAddr.toString();
            if (pVideoAddr2 != null) {
                return pVideoAddr2;
            }
        }
        return "";
    }

    public void onBackClick(boolean z, boolean z2) {
        if (!z2 && z) {
            z = this.$this_apply.getVideoView();
            if (z) {
                z.setFinishScreen(new FinishScreenListener() {
                    public void finishScreen() {
                        this.$this_apply.addPlayerView();
                    }
                });
            }
            EventBus.getDefault().post(this.$this_apply.getVideoView(), UP_PLAYER.FINISH_SCREEN);
        }
    }

    public boolean onCheckClarity(@Nullable ResourceEntity resourceEntity) {
        PlayerTransform playerTransform = PlayerTransform.INSTANCE;
        Intrinsics.checkNotNull(resourceEntity);
        resourceEntity = playerTransform.checkClarity(resourceEntity);
        if (resourceEntity == null) {
            UpPlayerVideoView videoView = this.$this_apply.getVideoView();
            if (videoView != null) {
                videoView.showPromotionShareDialog("邀请好友注册解锁该画质影片");
            }
        }
        return resourceEntity;
    }

    public void onRefresh() {
        super.onRefresh();
        ColumnUpPresenter.access$onPlay(this.this$0, this.$this_apply);
    }

    public void onCollectClick() {
        boolean z;
        super.onCollectClick();
        if (ColumnUpPresenter.access$getVideoDetail$p(this.this$0) == null) {
            z = false;
        } else {
            PVideoDetail access$getVideoDetail$p = ColumnUpPresenter.access$getVideoDetail$p(this.this$0);
            Intrinsics.checkNotNull(access$getVideoDetail$p);
            z = access$getVideoDetail$p.isIsLike();
        }
        ISessionUser iSessionUser = SessionManager.getDefault();
        Intrinsics.checkNotNullExpressionValue(iSessionUser, "MMKVSessionManager.getDefault()");
        SessionUser sessionUser = iSessionUser.getSessionUser();
        Intrinsics.checkNotNull(sessionUser);
        Intrinsics.checkNotNullExpressionValue(sessionUser, "MMKVSessionManager.getDefault().sessionUser!!");
        if (sessionUser.isLogin()) {
            PVideoDetail access$getVideoDetail$p2 = ColumnUpPresenter.access$getVideoDetail$p(this.this$0);
            Intrinsics.checkNotNull(access$getVideoDetail$p2);
            int type = access$getVideoDetail$p2.getType();
            if (type >= 3) {
                type++;
            }
            this.this$0.doCollect(z, type);
            access$getVideoDetail$p2 = ColumnUpPresenter.access$getVideoDetail$p(this.this$0);
            if (access$getVideoDetail$p2 != null) {
                access$getVideoDetail$p2.setIsLike(z ^ 1);
            }
            return;
        }
        UpPlayerVideoView videoView = this.$this_apply.getVideoView();
        if (videoView != null) {
            videoView.showUserLoadingDialog();
        }
    }

    public void onErrorClick() {
        super.onErrorClick();
        IView access$getMRootView$p = ColumnUpPresenter.access$getMRootView$p(this.this$0);
        Intrinsics.checkNotNullExpressionValue(access$getMRootView$p, "mRootView");
        if (access$getMRootView$p.getHActivity() != null) {
            PVideoDetail access$getVideoDetail$p = ColumnUpPresenter.access$getVideoDetail$p(this.this$0);
            int id = access$getVideoDetail$p != null ? access$getVideoDetail$p.getId() : 0;
            access$getVideoDetail$p = ColumnUpPresenter.access$getVideoDetail$p(this.this$0);
            String name = access$getVideoDetail$p != null ? access$getVideoDetail$p.getName() : null;
            FeedBackServiceBizService access$getFeedBackServiceBizService$p = ColumnUpPresenter.access$getFeedBackServiceBizService$p(this.this$0);
            if (name == null) {
                name = "";
            }
            DefaultImpls.validateWorkOrder$default(access$getFeedBackServiceBizService$p, 7, "影片", true, id, name, null, 0, RecordPlayerLog.INSTANCE.fetchPlayerLog(), 96, null);
        }
    }

    public boolean doCheckDoubleSpeed() {
        ISessionUser iSessionUser = SessionManager.getDefault();
        Intrinsics.checkNotNullExpressionValue(iSessionUser, "MMKVSessionManager.getDefault()");
        SessionUser sessionUser = iSessionUser.getSessionUser();
        if (sessionUser != null && sessionUser.isDoubleSpeedPlay()) {
            return true;
        }
        UpPlayerVideoView videoView = this.$this_apply.getVideoView();
        if (videoView != null) {
            videoView.showPromotionShareDialog("邀请好友注册享受倍速播放视频");
        }
        return false;
    }

    @Nullable
    public PlayLog getPlayLog() {
        PVideoDetail access$getVideoDetail$p = ColumnUpPresenter.access$getVideoDetail$p(this.this$0);
        if (access$getVideoDetail$p == null) {
            return null;
        }
        PlayRecord playRecord = GSYVideoManager.instance().playRecord();
        String str = "GSYVideoManager.instance().playRecord()";
        Intrinsics.checkNotNullExpressionValue(playRecord, str);
        long playDuration = (long) playRecord.getPlayDuration();
        playRecord = GSYVideoManager.instance().playRecord();
        Intrinsics.checkNotNullExpressionValue(playRecord, str);
        return access$getVideoDetail$p.toPlayLog(playDuration, playRecord.getStartTime(), "");
    }

    @NotNull
    public PVideoDetail getPlayerVideoDetail() {
        PVideoDetail access$getVideoDetail$p = ColumnUpPresenter.access$getVideoDetail$p(this.this$0);
        return access$getVideoDetail$p != null ? access$getVideoDetail$p : new PVideoDetail();
    }
}
