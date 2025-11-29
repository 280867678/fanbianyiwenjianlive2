package com.seven.movie.player.mvp.ui.activity;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.Handler;
import androidx.annotation.NonNull;
import butterknife.BindView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.common.use.util.StringUtils;
import com.common.use.util.ToastUtils;
import com.jess.arms.di.component.AppComponent;
import com.jess.arms.utils.ArmsUtils;
import com.okdl.movie.download.M3U8ParallelDloader;
import com.seven.movie.common.base.HLWBaseActivity;
import com.seven.movie.commonres.helper.CommonInterface.TabClickCallBack;
import com.seven.movie.commonres.utils.CommonUtils;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.EventBusHub.DOWN;
import com.seven.movie.commonservice.ad.bean.PVideoDetail;
import com.seven.movie.commonservice.ad.bean.ResourceEntity;
import com.seven.movie.commonservice.cache.bean.DownloadData;
import com.seven.movie.commonservice.cache.entity.SessionUser;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.content.bean.VideoListBean;
import com.seven.movie.commonservice.operation.bean.PlayLog;
import com.seven.movie.player.R;
import com.seven.movie.player.di.component.DaggerLocalPlayerComponent;
import com.seven.movie.player.mvp.contract.LocalPlayerContract$View;
import com.seven.movie.player.mvp.model.VideoInfo;
import com.seven.movie.player.mvp.presenter.LocalPlayerPresenter;
import com.seven.movie.player.mvp.ui.widget.listener.PlayerStatesListener;
import com.seven.movie.player.mvp.ui.widget.player.HVideoView;
import com.seven.movie.player.mvp.ui.widget.player.HVideoViewNew;
import com.seven.movie.player.mvp.uitls.ResolutionUtils;
import com.slzhibo.library.utils.ConstantUtils;
import java.io.File;
import me.jessyan.autosize.internal.CancelAdapt;
import org.simple.eventbus.EventBus;
import org.simple.eventbus.Subscriber;
import timber.log.Timber;
import timber.log.Timber.Tree;

@Route(path = "/player/LocalPlayerActivity")
public class LocalPlayerActivity extends HLWBaseActivity<LocalPlayerPresenter> implements LocalPlayerContract$View, CancelAdapt, PlayerStatesListener {
    private DownloadData data;
    @BindView(2131427588)
    HVideoViewNew hVideoView;
    private String m3u8TaskId;
    private String nextM3u8TaskId;

    public void autoComplete() {
    }

    public void buyVideo(int i) {
    }

    public boolean checkPlayerStateCanPlay() {
        return true;
    }

    public void freeWatchVideo(String str) {
    }

    public PlayLog getMyPlayLog() {
        return null;
    }

    public PVideoDetail getVideoMyDetail() {
        return null;
    }

    public boolean isCanPlay() {
        return true;
    }

    public void onAdsCLick() {
    }

    public void onBuffingUpdate(int i) {
    }

    public boolean onCheckClarity(ResourceEntity resourceEntity) {
        return false;
    }

    public void onCollectClick() {
    }

    public void onEpisodeClick(VideoListBean videoListBean, int i) {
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

    public void onTabClick(int i, TabClickCallBack tabClickCallBack) {
    }

    public void onThrowingOnClick() {
    }

    public void onTryPlay() {
    }

    public void setupActivityComponent(@NonNull AppComponent appComponent) {
        DaggerLocalPlayerComponent.builder().appComponent(appComponent).view(this).build().inject(this);
    }

    protected int getLayoutId() {
        return R.layout.activity_local_player;
    }

    protected void initTitleBarView() {
        this.mTitleBarView.hasNoTitle();
    }

    protected void initWidget() {
        super.initWidget();
        ArmsUtils.setFullScreen(this);
        ArmsUtils.hideNavKey(this);
        Bundle extras = getIntent().getExtras();
        this.m3u8TaskId = extras.getString(DOWN.DOWNLOAD_KEY);
        this.data = (DownloadData) extras.getSerializable(DOWN.DOWNLOAD_DATA);
        this.nextM3u8TaskId = ((LocalPlayerPresenter) this.mPresenter).mCacheService.getNextCompleteTaskId((int) this.data.getVideoInfoId(), this.data.getSortNum());
        playerInit();
    }

    @SuppressLint({"SourceLockedOrientationActivity"})
    public void playerInit() {
        setRequestedOrientation(0);
        this.hVideoView.setSeekMaxTime((float) HVideoView.SEEK_MAX_TIME);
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
        new Handler().postDelayed(new -$$Lambda$LocalPlayerActivity$U9YKaWXJOP3boboIiSGvoQlaqmA(), 300);
    }

    public /* synthetic */ void lambda$playerInit$0$LocalPlayerActivity() {
        File file;
        Tree tag;
        StringBuilder stringBuilder;
        String videoTitle = this.data.getVideoTitle();
        if (this.data.getType() != 22) {
            if (this.data.getType() != 23) {
                if (this.data.getType() == 24) {
                    StringBuilder stringBuilder2 = new StringBuilder();
                    stringBuilder2.append(this.data.getPeriod());
                    stringBuilder2.append("期 ");
                    stringBuilder2.append(this.data.getSubTitle());
                    videoTitle = stringBuilder2.toString();
                }
                file = new File(M3U8ParallelDloader.with().getRootPath());
                tag = Timber.tag("DDD");
                stringBuilder = new StringBuilder();
                stringBuilder.append("play cache:");
                stringBuilder.append(file.getAbsolutePath());
                tag.i(stringBuilder.toString(), new Object[0]);
                this.hVideoView.setResourceAndPlay(ResolutionUtils.createSupportResource(this.data.getQuality(), this.data.getVideoUrl(), this.data.getDownloadSize()), videoTitle, file, false);
                this.hVideoView.setSeekOnStart(this.data.getWatchSize() >= 0 ? 0 : (long) this.data.getWatchSize());
            }
        }
        StringBuilder stringBuilder3 = new StringBuilder();
        stringBuilder3.append(videoTitle);
        stringBuilder3.append(ConstantUtils.PLACEHOLDER_STR_ONE);
        stringBuilder3.append(this.data.getSortNum());
        videoTitle = stringBuilder3.toString();
        file = new File(M3U8ParallelDloader.with().getRootPath());
        tag = Timber.tag("DDD");
        stringBuilder = new StringBuilder();
        stringBuilder.append("play cache:");
        stringBuilder.append(file.getAbsolutePath());
        tag.i(stringBuilder.toString(), new Object[0]);
        this.hVideoView.setResourceAndPlay(ResolutionUtils.createSupportResource(this.data.getQuality(), this.data.getVideoUrl(), this.data.getDownloadSize()), videoTitle, file, false);
        if (this.data.getWatchSize() >= 0) {
        }
        this.hVideoView.setSeekOnStart(this.data.getWatchSize() >= 0 ? 0 : (long) this.data.getWatchSize());
    }

    @Subscriber(tag = "music_volume_changed")
    public void onVolumeChange(int i) {
        this.hVideoView.toggleVolume(i == 0 ? 1 : 0);
    }

    protected void onPause() {
        super.onPause();
        this.hVideoView.onVideoPause();
    }

    protected void onResume() {
        super.onResume();
        this.hVideoView.onVideoResume(false);
        this.hVideoView.hideAllWidget();
    }

    public void onBackPressed() {
        super.onBackPressed();
    }

    protected void onDestroy() {
        HVideoView hVideoView = this.hVideoView;
        if (hVideoView != null) {
            hVideoView.release();
            this.hVideoView = null;
        }
        EventBus.getDefault().post("", EventBusHub.REQUEST_ORIENTATION_PORTRAIT);
        super.onDestroy();
    }

    public void setStatus(int i) {
        i = this.hVideoView;
        if (i != 0) {
            i = i.getCurrentPositionWhenPlaying();
            if (i != 0) {
                ((LocalPlayerPresenter) this.mPresenter).mCacheService.setWatchSize(this.m3u8TaskId, i);
            }
        }
    }

    public void onBackClick(boolean z, boolean z2) {
        onBackPressed();
    }

    public boolean onCheckDoubleSpeed() {
        SessionUser sessionUser = SessionManager.getDefault().getSessionUser();
        if (sessionUser != null && sessionUser.isDoubleSpeedPlay()) {
            return true;
        }
        this.hVideoView.showPromotionShareDialog("邀请好友注册享受倍速播放视频");
        return false;
    }

    public String provideResource(int i) {
        return this.data.getVideoUrl();
    }

    public String fetchVideoInfo() {
        return this.data.toString();
    }

    public void onTvNext() {
        if (StringUtils.isNotEmpty(this.nextM3u8TaskId)) {
            DownloadData dataByTaskId = ((LocalPlayerPresenter) this.mPresenter).mCacheService.getDataByTaskId(this.nextM3u8TaskId);
            if (dataByTaskId != null) {
                this.data = dataByTaskId;
                this.m3u8TaskId = this.nextM3u8TaskId;
                this.nextM3u8TaskId = ((LocalPlayerPresenter) this.mPresenter).mCacheService.getNextCompleteTaskId((int) this.data.getVideoInfoId(), this.data.getSortNum());
                playerInit();
                return;
            }
        }
        ToastUtils.showShort("没有更多视频了");
    }
}
