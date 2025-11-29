package com.seven.movie.player.mvp.p099ui.activity;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.Handler;
import androidx.annotation.NonNull;
import butterknife.BindView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.common.use.util.StringUtils;
import com.common.use.util.ToastUtils;
import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.utils.ArmsUtils;
import com.okdl.movie.download.M3U8ParallelDloader;
import com.seven.movie.common.base.HLWBaseActivity;
import com.seven.movie.commonres.helper.CommonInterface;
import com.seven.movie.commonres.utils.CommonUtils;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.cache.bean.DownloadData;
import com.seven.movie.commonservice.cache.entity.SessionUser;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.content.bean.VideoListBean;
import com.seven.movie.commonservice.operation.bean.PlayLog;
import com.seven.movie.commonservice.p069ad.bean.PVideoDetail;
import com.seven.movie.commonservice.p069ad.bean.ResourceEntity;
import com.seven.movie.player.C5252R;
import com.seven.movie.player.mvp.contract.LocalPlayerContract;
import com.seven.movie.player.mvp.model.VideoInfo;
import com.seven.movie.player.mvp.p099ui.widget.listener.PlayerStatesListener;
import com.seven.movie.player.mvp.p099ui.widget.player.HVideoView;
import com.seven.movie.player.mvp.p099ui.widget.player.HVideoViewNew;
import com.seven.movie.player.mvp.presenter.LocalPlayerPresenter;
import com.seven.movie.player.mvp.uitls.ResolutionUtils;
import com.seven.movie.player.p098di.component.DaggerLocalPlayerComponent;
import com.slzhibo.library.utils.ConstantUtils;
import java.io.File;
import me.jessyan.autosize.internal.CancelAdapt;
import org.simple.eventbus.EventBus;
import org.simple.eventbus.Subscriber;
import timber.log.Timber;

@Route(path = RouterHub.APP_LOCAL_PLAYER)
/* renamed from: com.seven.movie.player.mvp.ui.activity.LocalPlayerActivity */
/* loaded from: classes2.dex */
public class LocalPlayerActivity extends HLWBaseActivity<LocalPlayerPresenter> implements LocalPlayerContract.View, CancelAdapt, PlayerStatesListener {
    private DownloadData data;
    @BindView(2131427588)
    HVideoViewNew hVideoView;
    private String m3u8TaskId;
    private String nextM3u8TaskId;

    @Override // com.seven.movie.player.mvp.p099ui.widget.listener.PlayerStatesListener
    public void autoComplete() {
    }

    @Override // com.seven.movie.player.mvp.p099ui.widget.listener.PlayerStatesListener
    public void buyVideo(int i) {
    }

    @Override // com.seven.movie.player.mvp.p099ui.widget.listener.PlayerStatesListener
    public boolean checkPlayerStateCanPlay() {
        return true;
    }

    @Override // com.seven.movie.player.mvp.p099ui.widget.listener.PlayerStatesListener
    public void freeWatchVideo(String str) {
    }

    @Override // com.seven.movie.player.mvp.p099ui.widget.listener.PlayerStatesListener
    public PlayLog getMyPlayLog() {
        return null;
    }

    @Override // com.seven.movie.player.mvp.p099ui.widget.listener.PlayerStatesListener
    public PVideoDetail getVideoMyDetail() {
        return null;
    }

    @Override // com.seven.movie.player.mvp.p099ui.widget.listener.PlayerStatesListener
    public boolean isCanPlay() {
        return true;
    }

    @Override // com.seven.movie.player.mvp.p099ui.widget.listener.PlayerStatesListener
    public void onAdsCLick() {
    }

    @Override // com.seven.movie.player.mvp.p099ui.widget.listener.PlayerStatesListener
    public void onBuffingUpdate(int i) {
    }

    @Override // com.seven.movie.player.mvp.p099ui.widget.listener.PlayerStatesListener
    public boolean onCheckClarity(ResourceEntity resourceEntity) {
        return false;
    }

    @Override // com.seven.movie.player.mvp.p099ui.widget.listener.PlayerStatesListener
    public void onCollectClick() {
    }

    @Override // com.seven.movie.player.mvp.p099ui.widget.listener.PlayerStatesListener
    public void onEpisodeClick(VideoListBean videoListBean, int i) {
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
    public void onTabClick(int i, CommonInterface.TabClickCallBack tabClickCallBack) {
    }

    @Override // com.seven.movie.player.mvp.p099ui.widget.listener.PlayerStatesListener
    public void onThrowingOnClick() {
    }

    @Override // com.seven.movie.player.mvp.p099ui.widget.listener.PlayerStatesListener
    public void onTryPlay() {
    }

    @Override // com.jess.arms.base.delegate.IActivity
    public void setupActivityComponent(@NonNull AppComponent appComponent) {
        DaggerLocalPlayerComponent.builder().appComponent(appComponent).view(this).build().inject(this);
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected int getLayoutId() {
        return C5252R.C5259layout.activity_local_player;
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected void initTitleBarView() {
        this.mTitleBarView.hasNoTitle();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseActivity
    public void initWidget() {
        super.initWidget();
        ArmsUtils.setFullScreen(this);
        ArmsUtils.hideNavKey(this);
        Bundle extras = getIntent().getExtras();
        this.m3u8TaskId = extras.getString(EventBusHub.DOWN.DOWNLOAD_KEY);
        this.data = (DownloadData) extras.getSerializable(EventBusHub.DOWN.DOWNLOAD_DATA);
        this.nextM3u8TaskId = ((LocalPlayerPresenter) this.mPresenter).mCacheService.getNextCompleteTaskId((int) this.data.getVideoInfoId(), this.data.getSortNum());
        playerInit();
    }

    @SuppressLint({"SourceLockedOrientationActivity"})
    public void playerInit() {
        setRequestedOrientation(0);
        this.hVideoView.setSeekMaxTime(HVideoView.SEEK_MAX_TIME);
        this.hVideoView.setLocalMode(true);
        this.hVideoView.onLocalModel();
        this.hVideoView.setStatusListener(this);
        this.hVideoView.setRotate(this.data.getRotate());
        this.hVideoView.setNextVisible(CommonUtils.isEpisode(this.data.getType()));
        this.hVideoView.tvCheckNext(StringUtils.isNotEmpty(this.nextM3u8TaskId));
        VideoInfo videoInfo = new VideoInfo();
        videoInfo.setVideoType(this.data.getType());
        this.hVideoView.setVideoInfo(videoInfo);
        this.hVideoView.setIvLogo();
        new Handler().postDelayed(new Runnable() { // from class: com.seven.movie.player.mvp.ui.activity.-$$Lambda$LocalPlayerActivity$U9YKaWXJOP3boboIiSGvoQlaqmA
            @Override // java.lang.Runnable
            public final void run() {
                LocalPlayerActivity.this.lambda$playerInit$0$LocalPlayerActivity();
            }
        }, 300L);
    }

    public /* synthetic */ void lambda$playerInit$0$LocalPlayerActivity() {
        String videoTitle = this.data.getVideoTitle();
        if (this.data.getType() == 22 || this.data.getType() == 23) {
            videoTitle = videoTitle + ConstantUtils.PLACEHOLDER_STR_ONE + this.data.getSortNum();
        } else if (this.data.getType() == 24) {
            videoTitle = this.data.getPeriod() + "期 " + this.data.getSubTitle();
        }
        File file = new File(M3U8ParallelDloader.with().getRootPath());
        Timber.tag("DDD").mo18i("play cache:" + file.getAbsolutePath(), new Object[0]);
        this.hVideoView.setResourceAndPlay(ResolutionUtils.createSupportResource(this.data.getQuality(), this.data.getVideoUrl(), this.data.getDownloadSize()), videoTitle, file, false);
        this.hVideoView.setSeekOnStart(this.data.getWatchSize() < 0 ? 0L : this.data.getWatchSize());
    }

    @Subscriber(tag = EventBusHub.SYS_MSG.MUSIC_VOLUME_CHANGED)
    public void onVolumeChange(int i) {
        this.hVideoView.toggleVolume(i == 0);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        this.hVideoView.onVideoPause();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        this.hVideoView.onVideoResume(false);
        this.hVideoView.hideAllWidget();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseActivity, com.jess.arms.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        HVideoViewNew hVideoViewNew = this.hVideoView;
        if (hVideoViewNew != null) {
            hVideoViewNew.release();
            this.hVideoView = null;
        }
        EventBus.getDefault().post("", EventBusHub.REQUEST_ORIENTATION_PORTRAIT);
        super.onDestroy();
    }

    @Override // com.seven.movie.player.mvp.p099ui.widget.listener.PlayerStatesListener
    public void setStatus(int i) {
        int currentPositionWhenPlaying;
        HVideoViewNew hVideoViewNew = this.hVideoView;
        if (hVideoViewNew != null && (currentPositionWhenPlaying = hVideoViewNew.getCurrentPositionWhenPlaying()) != 0) {
            ((LocalPlayerPresenter) this.mPresenter).mCacheService.setWatchSize(this.m3u8TaskId, currentPositionWhenPlaying);
        }
    }

    @Override // com.seven.movie.player.mvp.p099ui.widget.listener.PlayerStatesListener
    public void onBackClick(boolean z, boolean z2) {
        onBackPressed();
    }

    @Override // com.seven.movie.player.mvp.p099ui.widget.listener.PlayerStatesListener
    public boolean onCheckDoubleSpeed() {
        SessionUser sessionUser = SessionManager.getDefault().getSessionUser();
        if (sessionUser != null && sessionUser.isDoubleSpeedPlay()) {
            return true;
        }
        this.hVideoView.showPromotionShareDialog("邀请好友注册享受倍速播放视频");
        return false;
    }

    @Override // com.seven.movie.player.mvp.p099ui.widget.listener.PlayerStatesListener
    public String provideResource(int i) {
        return this.data.getVideoUrl();
    }

    @Override // com.seven.movie.player.mvp.p099ui.widget.listener.PlayerStatesListener
    public String fetchVideoInfo() {
        return this.data.toString();
    }

    @Override // com.seven.movie.player.mvp.p099ui.widget.listener.PlayerStatesListener
    public void onTvNext() {
        DownloadData dataByTaskId;
        if (!StringUtils.isNotEmpty(this.nextM3u8TaskId) || (dataByTaskId = ((LocalPlayerPresenter) this.mPresenter).mCacheService.getDataByTaskId(this.nextM3u8TaskId)) == null) {
            ToastUtils.showShort("没有更多视频了");
            return;
        }
        this.data = dataByTaskId;
        this.m3u8TaskId = this.nextM3u8TaskId;
        this.nextM3u8TaskId = ((LocalPlayerPresenter) this.mPresenter).mCacheService.getNextCompleteTaskId((int) this.data.getVideoInfoId(), this.data.getSortNum());
        playerInit();
    }
}
