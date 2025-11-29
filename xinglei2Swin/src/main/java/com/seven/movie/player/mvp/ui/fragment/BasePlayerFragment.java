package com.seven.movie.player.mvp.ui.fragment;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.LinearLayout.LayoutParams;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import butterknife.BindView;
import butterknife.OnClick;
import com.common.use.util.NetworkUtils.NetworkType;
import com.jess.arms.di.component.AppComponent;
import com.jess.arms.mvp.IPresenter;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.common.base.HLWBaseFragment;
import com.seven.movie.commonsdk.core.EventBusHub.PLAY_SCREEN;
import com.seven.movie.commonservice.ad.bean.PVideoAddr;
import com.seven.movie.commonservice.player.bean.AddressInfoq;
import com.seven.movie.player.R;
import com.seven.movie.player.mvp.model.VideoInfo;
import com.seven.movie.player.mvp.ui.playercontroller.AnimEndCallBack;
import com.seven.movie.player.mvp.ui.playercontroller.IPlayerSizeAnimation;
import com.seven.movie.player.mvp.ui.playercontroller.IVideoViewController;
import com.seven.movie.player.mvp.ui.playercontroller.PlayerSizeAnimationImpl;
import com.seven.movie.player.mvp.ui.playercontroller.page.PlayerPageManager;
import com.seven.movie.player.mvp.ui.widget.listener.PlayerStatesListener;
import com.seven.movie.player.mvp.ui.widget.player.HVideoView;
import com.seven.movie.player.mvp.ui.widget.player.HVideoViewNew;
import com.seven.movie.player.mvp.uitls.PlayerShareUtils;
import com.shuyu.gsyvideoplayer.utils.OrientationUtils;
import com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer;
import com.shuyu.gsyvideoplayer.video.base.GSYVideoView;
import org.simple.eventbus.EventBus;
import org.simple.eventbus.Subscriber;

public abstract class BasePlayerFragment<P extends IPresenter> extends HLWBaseFragment<P> implements IVideoViewController, PlayerStatesListener {
    protected View bottomView;
    @BindView(2131427477)
    View controlLayer0;
    @BindView(2131427478)
    View controlLayer1;
    public HVideoViewNew hVideoView;
    protected boolean isOpenComment;
    protected boolean isUILoadFinish = false;
    @BindView(2131427469)
    ImageView ivClose;
    @BindView(2131427925)
    ImageView ivPlay;
    float layoutHeight = 0.0f;
    float layoutWidth = 0.0f;
    @BindView(2131428000)
    RelativeLayout llCardView;
    @BindView(2131427802)
    public LinearLayout llPlayerBottom;
    OrientationUtils orientationUtils;
    int playType = 0;
    protected boolean playerIsActivity;
    IPlayerSizeAnimation playerSizeAnimation;
    @BindView(2131428033)
    ProgressBar progressBar;
    int sizeType = 0;
    int statusHeight = 0;
    @BindView(2131428142)
    public TextView titleLabel0;
    @BindView(2131428257)
    View tvToVip;
    @BindView(2131428388)
    View vStatus;
    protected int videoCommentId;
    @BindView(2131428392)
    View videoContainer;
    @BindView(2131428393)
    View videoElement;
    int videoId;

    public abstract int initBottomView();

    public abstract void initPlayer();

    @Subscriber(tag = "net_on_disconnected")
    public void noNetWork(NetworkType networkType) {
    }

    @Subscriber(tag = "net_on_connected")
    public void onNetWork(NetworkType networkType) {
    }

    public abstract void onPlayerPrepared(int i);

    public void onViewDidAppear() {
    }

    public Fragment provideFragment() {
        return this;
    }

    public String provideResource(int i) {
        return "";
    }

    public void setPortraitScreenListener() {
    }

    public void setupFragmentComponent(@NonNull AppComponent appComponent) {
    }

    protected boolean useLoadingView() {
        return false;
    }

    public boolean isNoVip() {
        return this.hVideoView.isNoVip();
    }

    public View provideTargetView() {
        return this.llPlayerBottom;
    }

    public View provideClose() {
        return this.ivClose;
    }

    public View provideVipBtn() {
        return this.tvToVip;
    }

    public View provideNoVipClose() {
        return findViewById(R.id.close_btn_1);
    }

    public View providePause() {
        return this.ivPlay;
    }

    public View provideContent() {
        return this.llPlayerBottom;
    }

    public int provideStatusHeight(Context context) {
        if (this.statusHeight == 0) {
            float dpToPixel = DeviceUtils.dpToPixel(context, 26.0f);
            context = (float) DeviceUtils.getStatuBarHeight(context);
            if (dpToPixel > context) {
                context = dpToPixel;
            }
            this.statusHeight = (int) context;
        }
        return this.statusHeight;
    }

    public int getCurrentStatusHeight() {
        return this.vStatus.getMeasuredHeight();
    }

    public void setLockLand(boolean z) {
        z = this.hVideoView;
        if (z) {
            z.lockTouchLogic();
        }
    }

    public View initView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(R.layout.fragment_base_player, viewGroup, false);
    }

    public void initWidget() {
        super.initWidget();
        initPlayer();
        this.playerSizeAnimation = new PlayerSizeAnimationImpl(getActivity());
        this.orientationUtils = new OrientationUtils(getActivity(), this.hVideoView);
        this.hVideoView.getFullscreenButton().setOnClickListener(new BasePlayerFragment$1(this));
        this.ivPlay.setOnClickListener(new -$$Lambda$BasePlayerFragment$ipkfUkaRS9aCrz51fgezUn55YeM(this));
        this.hVideoView.setStatusListener(this);
        this.bottomView = View.inflate(getContext(), initBottomView(), this.llPlayerBottom);
        this.hVideoView.setGSYVideoProgressListener(new BasePlayerFragment$2(this));
        this.tvToVip.setOnClickListener(new BasePlayerFragment$3(this));
        this.hVideoView.setSeekMaxTime((float) HVideoView.SEEK_MAX_TIME);
    }

    public /* synthetic */ void lambda$initWidget$0$BasePlayerFragment(View view) {
        this.hVideoView.clickStartIcon();
    }

    public void setStatus(int i) {
        ImageView imageView = this.ivPlay;
        if (imageView != null) {
            if (i == 2) {
                imageView.setSelected(1);
            } else {
                imageView.setSelected(0);
            }
        }
    }

    public void onBackClick(boolean z, boolean z2) {
        if (!z2) {
            if (this.playerIsActivity) {
                if (z) {
                    this.orientationUtils.resolveByClick();
                } else {
                    getActivity().onBackPressed();
                }
                return;
            }
            z2 = "";
            if (z) {
                EventBus.getDefault().post(z2, PLAY_SCREEN.FULL_TO_NORMAL);
            } else {
                EventBus.getDefault().post(z2, PLAY_SCREEN.MINI_SIZE);
            }
        }
    }

    public void onPrepared(int i) {
        onPlayerPrepared(i);
    }

    @OnClick({2131427469, 2131427470})
    public void closeVideo(View view) {
        EventBus.getDefault().post(PLAY_SCREEN.CLOSE_VIDEO_BTN, PLAY_SCREEN.CLOSE_VIDEO);
    }

    public boolean isLockLand() {
        GSYBaseVideoPlayer gSYBaseVideoPlayer = this.hVideoView;
        if (gSYBaseVideoPlayer == null) {
            return true;
        }
        return gSYBaseVideoPlayer.isLockLand();
    }

    public boolean isVertical() {
        return this.hVideoView.getVerticalScreen();
    }

    public void onNormalSize() {
        if (this.sizeType != 1) {
            this.playerSizeAnimation.miniSizeToNormal(this.layoutHeight, this.layoutWidth, this.videoContainer, this.videoElement, new -$$Lambda$BasePlayerFragment$uR4X0oGMZblVp4C0P8FejHaAzUQ(this));
            this.sizeType = 1;
        }
        GSYVideoView gSYVideoView = this.hVideoView;
        if (gSYVideoView != null && gSYVideoView.isIfCurrentIsFullscreen()) {
            this.hVideoView.setIfCurrentIsFullscreen(false);
            this.hVideoView.quiteFullScreen();
            setPortraitScreenListener();
        }
        this.llPlayerBottom.setVisibility(0);
    }

    public /* synthetic */ void lambda$onNormalSize$1$BasePlayerFragment() {
        HVideoViewNew hVideoViewNew = this.hVideoView;
        if (hVideoViewNew != null) {
            hVideoViewNew.onNormalSize();
        }
    }

    public void onMiniSize(AnimEndCallBack animEndCallBack) {
        if (this.sizeType != 3) {
            this.hVideoView.onMiniSize();
            this.playerSizeAnimation.miniSize(this.videoContainer, this.videoElement, animEndCallBack);
            this.sizeType = 3;
            if (this.hVideoView.isNoVip() != null) {
                this.controlLayer0.setVisibility(8);
                this.controlLayer1.setVisibility(0);
                return;
            }
            this.controlLayer0.setVisibility(0);
            this.controlLayer1.setVisibility(8);
        } else if (animEndCallBack != null) {
            animEndCallBack.onAnimEnd();
        }
    }

    protected void noVip() {
        this.controlLayer0.setVisibility(8);
        this.controlLayer1.setVisibility(0);
    }

    @Subscriber(tag = "music_volume_changed")
    public void onVolumeChange(int i) {
        this.hVideoView.toggleVolume(i == 0 ? 1 : 0);
    }

    public void portraitModel() {
        updateLayoutSize(DeviceUtils.getScreenWidth(getContext()), (DeviceUtils.getScreenWidth(getContext()) * 9.0f) / 16.0f);
        showStatusView(provideStatusHeight(getContext()));
        onViewWillAppear();
        onNormalSize();
    }

    @SuppressLint({"SourceLockedOrientationActivity"})
    public void onViewWillDisappear() {
        Activity activity = getActivity();
        activity.runOnUiThread(new -$$Lambda$BasePlayerFragment$FQae5sT7h4CLMOTrFgxypHdW7EY(activity));
    }

    public void updateLayoutSize(float f, float f2) {
        this.layoutHeight = f2;
        this.layoutWidth = f;
        f = (f2 != DeviceUtils.getScreenHeight(this.videoContainer.getContext()) || this.hVideoView.getVerticalScreen() == null) ? 0.0f : Float.MIN_VALUE;
        LayoutParams layoutParams = (LayoutParams) this.videoContainer.getLayoutParams();
        if (f != null) {
            layoutParams.height = -1;
        } else {
            layoutParams.height = (int) f2;
        }
        layoutParams.width = -1;
        this.videoContainer.setLayoutParams(layoutParams);
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.videoElement.getLayoutParams();
        if (f != null) {
            layoutParams2.height = -1;
        } else {
            layoutParams2.height = (int) f2;
        }
        layoutParams2.width = -1;
        this.videoElement.setLayoutParams(layoutParams2);
        this.controlLayer0.setVisibility(8);
        this.controlLayer1.setVisibility(8);
        this.sizeType = 0;
    }

    public void updateLayoutSize(float f) {
        this.videoElement.getHeight();
        float width = (float) this.videoElement.getWidth();
        float dpToPixel = width - DeviceUtils.dpToPixel(getContext(), 125.0f);
        LayoutParams layoutParams = (LayoutParams) this.videoContainer.getLayoutParams();
        if (f != 1.0f) {
            width = DeviceUtils.dpToPixel(getContext(), 125.0f) + (dpToPixel * f);
        }
        layoutParams.width = (int) width;
        dpToPixel = (width / 16.0f) * 9.0f;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("p:");
        stringBuilder.append(f);
        stringBuilder.append(" newWidth:");
        stringBuilder.append(width);
        stringBuilder.append("//");
        stringBuilder.append(this.videoContainer.getHeight());
        Log.e("Width_Height", stringBuilder.toString());
        f = (int) dpToPixel;
        layoutParams.height = f;
        this.videoContainer.setLayoutParams(layoutParams);
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.videoElement.getLayoutParams();
        layoutParams2.height = f;
        layoutParams2.width = -1;
        this.videoElement.setLayoutParams(layoutParams2);
    }

    public void onStartPlay(AddressInfoq addressInfoq) {
        if (this.videoId != addressInfoq.getVodId()) {
            this.progressBar.setProgress(0);
            this.videoId = addressInfoq.getVodId();
            this.playType = addressInfoq.getPlayType();
        }
    }

    public void setVideoResources(PVideoAddr pVideoAddr, String str) {
        if (PlayerPageManager.getInstance().getPlayerStatus() != 0) {
            this.hVideoView.setResourceAndPlay(pVideoAddr.getVideoRes(), str);
            this.titleLabel0.setText(str);
            if (this.sizeType == 3) {
                this.controlLayer0.setVisibility(null);
                this.controlLayer1.setVisibility(8);
            }
        }
    }

    public void setVideoInfo(VideoInfo videoInfo) {
        this.hVideoView.setVideoInfo(videoInfo);
    }

    public VideoInfo getVideoInfo() {
        return this.hVideoView.getVideoInfo();
    }

    public void setAdsUrl(String str) {
        this.hVideoView.setAdsUrl(str);
    }

    public void setOtherAdsUrl(String str, long j) {
        this.hVideoView.setOtherAdsUrl(str, j);
    }

    public void onViewWillAppear() {
        this.vStatus.setVisibility(0);
        this.progressBar.setVisibility(4);
    }

    public void onCloseVideo() {
        String str = "onCloseVideo";
        Log.e(str, str);
        if (PlayerShareUtils.INSTANCE.getMPlayer() != null) {
            this.hVideoView = null;
        } else {
            this.hVideoView.release();
        }
    }

    public void onViewNormal() {
        if (this.hVideoView.isIfCurrentIsFullscreen()) {
            if (this.orientationUtils.getIsLand() == 0) {
                this.orientationUtils.setIsLand(1);
            }
            this.orientationUtils.backToProtVideo();
            this.hVideoView.setIfCurrentIsFullscreen(false);
            this.hVideoView.quiteFullScreen();
            setPortraitScreenListener();
        }
    }

    public void onFullSize() {
        this.hVideoView.setIfCurrentIsFullscreen(true);
        this.hVideoView.onFullScreen();
        this.llPlayerBottom.setVisibility(8);
    }

    public void showStatusView(int i) {
        LayoutParams layoutParams = (LayoutParams) this.vStatus.getLayoutParams();
        layoutParams.height = i;
        this.vStatus.setLayoutParams(layoutParams);
    }

    public void setStatusAlpha(int i) {
        this.vStatus.setAlpha((float) i);
    }

    public void onViewDidDisappear() {
        GSYVideoView gSYVideoView = this.hVideoView;
        if (gSYVideoView != null && !gSYVideoView.isIfCurrentIsFullscreen()) {
            this.progressBar.setVisibility(0);
        }
    }

    public void onPause() {
        super.onPause();
    }

    public void onResume() {
        super.onResume();
    }

    public void onDestroy() {
        super.onDestroy();
        HVideoView hVideoView = this.hVideoView;
        if (hVideoView != null) {
            hVideoView.onDestroy();
            this.hVideoView.release();
            this.hVideoView = null;
        }
    }
}
