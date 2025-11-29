package com.seven.movie.player.mvp.p099ui.fragment;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import butterknife.BindView;
import butterknife.OnClick;
import com.common.use.delayclick.HOnClickListener;
import com.common.use.util.NetworkUtils;
import com.jess.arms.mvp.IPresenter;
import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.common.base.HLWBaseFragment;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonservice.p069ad.bean.PVideoAddr;
import com.seven.movie.commonservice.player.bean.AddressInfoq;
import com.seven.movie.player.C5255R;
import com.seven.movie.player.mvp.model.VideoInfo;
import com.seven.movie.player.mvp.p099ui.playercontroller.AnimEndCallBack;
import com.seven.movie.player.mvp.p099ui.playercontroller.IPlayerSizeAnimation;
import com.seven.movie.player.mvp.p099ui.playercontroller.IVideoViewController;
import com.seven.movie.player.mvp.p099ui.playercontroller.PlayerSizeAnimationImpl;
import com.seven.movie.player.mvp.p099ui.playercontroller.page.PlayerPageManager;
import com.seven.movie.player.mvp.p099ui.widget.listener.PlayerStatesListener;
import com.seven.movie.player.mvp.p099ui.widget.player.HVideoView;
import com.seven.movie.player.mvp.p099ui.widget.player.HVideoViewNew;
import com.seven.movie.player.mvp.uitls.PlayerShareUtils;
import com.shuyu.gsyvideoplayer.listener.GSYVideoProgressListener;
import com.shuyu.gsyvideoplayer.utils.OrientationUtils;
import org.simple.eventbus.EventBus;
import org.simple.eventbus.Subscriber;

/* renamed from: com.seven.movie.player.mvp.ui.fragment.BasePlayerFragment */
/* loaded from: classes.dex */
public abstract class BasePlayerFragment<P extends IPresenter> extends HLWBaseFragment<P> implements IVideoViewController, PlayerStatesListener {
    protected View bottomView;
    @BindView(2131427477)
    View controlLayer0;
    @BindView(2131427478)
    View controlLayer1;
    public HVideoViewNew hVideoView;
    protected boolean isOpenComment;
    @BindView(2131427469)
    ImageView ivClose;
    @BindView(2131427929)
    ImageView ivPlay;
    @BindView(2131428004)
    RelativeLayout llCardView;
    @BindView(2131427806)
    public LinearLayout llPlayerBottom;
    OrientationUtils orientationUtils;
    protected boolean playerIsActivity;
    IPlayerSizeAnimation playerSizeAnimation;
    @BindView(2131428038)
    ProgressBar progressBar;
    @BindView(2131428147)
    public TextView titleLabel0;
    @BindView(2131428262)
    View tvToVip;
    @BindView(2131428394)
    View vStatus;
    protected int videoCommentId;
    @BindView(2131428398)
    View videoContainer;
    @BindView(2131428399)
    View videoElement;
    int videoId;
    int playType = 0;
    int sizeType = 0;
    float layoutHeight = 0.0f;
    float layoutWidth = 0.0f;
    int statusHeight = 0;
    protected boolean isUILoadFinish = false;

    public abstract int initBottomView();

    public abstract void initPlayer();

    @Subscriber(tag = EventBusHub.SYS_MSG.NET_ON_DISCONNECTED)
    public void noNetWork(NetworkUtils.NetworkType networkType) {
    }

    @Subscriber(tag = EventBusHub.SYS_MSG.NET_ON_CONNECTED)
    public void onNetWork(NetworkUtils.NetworkType networkType) {
    }

    public abstract void onPlayerPrepared(int i);

    @Override // com.seven.movie.player.mvp.p099ui.playercontroller.IVideoViewController
    public void onViewDidAppear() {
    }

    @Override // com.seven.movie.player.mvp.p099ui.playercontroller.IVideoViewController
    public Fragment provideFragment() {
        return this;
    }

    @Override // com.seven.movie.player.mvp.p099ui.widget.listener.PlayerStatesListener
    public String provideResource(int i) {
        return "";
    }

    public void setPortraitScreenListener() {
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public void setupFragmentComponent(@NonNull AppComponent appComponent) {
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment
    protected boolean useLoadingView() {
        return false;
    }

    @Override // com.seven.movie.player.mvp.p099ui.playercontroller.IVideoViewController
    public boolean isNoVip() {
        return this.hVideoView.isNoVip();
    }

    @Override // com.seven.movie.player.mvp.p099ui.playercontroller.IVideoViewController
    public View provideTargetView() {
        return this.llPlayerBottom;
    }

    @Override // com.seven.movie.player.mvp.p099ui.playercontroller.IVideoViewController
    public View provideClose() {
        return this.ivClose;
    }

    @Override // com.seven.movie.player.mvp.p099ui.playercontroller.IVideoViewController
    public View provideVipBtn() {
        return this.tvToVip;
    }

    @Override // com.seven.movie.player.mvp.p099ui.playercontroller.IVideoViewController
    public View provideNoVipClose() {
        return findViewById(C5255R.C5260id.close_btn_1);
    }

    @Override // com.seven.movie.player.mvp.p099ui.playercontroller.IVideoViewController
    public View providePause() {
        return this.ivPlay;
    }

    @Override // com.seven.movie.player.mvp.p099ui.playercontroller.IVideoViewController
    public View provideContent() {
        return this.llPlayerBottom;
    }

    @Override // com.seven.movie.player.mvp.p099ui.playercontroller.IVideoViewController
    public int provideStatusHeight(Context context) {
        if (this.statusHeight == 0) {
            float dpToPixel = DeviceUtils.dpToPixel(context, 26.0f);
            float statuBarHeight = DeviceUtils.getStatuBarHeight(context);
            if (dpToPixel > statuBarHeight) {
                statuBarHeight = dpToPixel;
            }
            this.statusHeight = (int) statuBarHeight;
        }
        return this.statusHeight;
    }

    @Override // com.seven.movie.player.mvp.p099ui.playercontroller.IVideoViewController
    public int getCurrentStatusHeight() {
        return this.vStatus.getMeasuredHeight();
    }

    @Override // com.seven.movie.player.mvp.p099ui.playercontroller.IVideoViewController
    public void setLockLand(boolean z) {
        HVideoViewNew hVideoViewNew = this.hVideoView;
        if (hVideoViewNew != null) {
            hVideoViewNew.lockTouchLogic();
        }
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public View initView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(C5255R.C5262layout.fragment_base_player, viewGroup, false);
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.base.BaseFragment, com.jess.arms.base.delegate.IFragment
    public void initWidget() {
        super.initWidget();
        initPlayer();
        this.playerSizeAnimation = new PlayerSizeAnimationImpl(getActivity());
        this.orientationUtils = new OrientationUtils(getActivity(), this.hVideoView);
        this.hVideoView.getFullscreenButton().setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.player.mvp.ui.fragment.BasePlayerFragment.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                BasePlayerFragment basePlayerFragment = BasePlayerFragment.this;
                if (basePlayerFragment.playerIsActivity) {
                    basePlayerFragment.orientationUtils.resolveByClick();
                } else if (basePlayerFragment.hVideoView.getVerticalScreen()) {
                    EventBus.getDefault().post("", EventBusHub.PLAY_SCREEN.NORMAL_TO_FULL);
                } else {
                    BasePlayerFragment.this.orientationUtils.resolveByClick();
                }
            }
        });
        this.ivPlay.setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.player.mvp.ui.fragment.-$$Lambda$BasePlayerFragment$ipkfUkaRS9aCrz51fgezUn55YeM
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BasePlayerFragment.this.lambda$initWidget$0$BasePlayerFragment(view);
            }
        });
        this.hVideoView.setStatusListener(this);
        this.bottomView = View.inflate(getContext(), initBottomView(), this.llPlayerBottom);
        this.hVideoView.setGSYVideoProgressListener(new GSYVideoProgressListener() { // from class: com.seven.movie.player.mvp.ui.fragment.BasePlayerFragment.2
            @Override // com.shuyu.gsyvideoplayer.listener.GSYVideoProgressListener
            public void onProgress(int i, int i2, int i3, int i4) {
                if (BasePlayerFragment.this.hVideoView != null) {
                    if (!NetworkUtils.isConnected() && i3 != 0) {
                        BasePlayerFragment.this.hVideoView.setLastPosition(i3);
                    }
                    BasePlayerFragment.this.progressBar.setProgress(i);
                }
            }
        });
        this.tvToVip.setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.player.mvp.ui.fragment.BasePlayerFragment.3
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(View view) {
                StartActivityUtils.userPromotion();
            }
        });
        this.hVideoView.setSeekMaxTime(HVideoView.SEEK_MAX_TIME);
    }

    public /* synthetic */ void lambda$initWidget$0$BasePlayerFragment(View view) {
        this.hVideoView.clickStartIcon();
    }

    @Override // com.seven.movie.player.mvp.p099ui.widget.listener.PlayerStatesListener
    public void setStatus(int i) {
        ImageView imageView = this.ivPlay;
        if (imageView != null) {
            if (i == 2) {
                imageView.setSelected(true);
            } else {
                imageView.setSelected(false);
            }
        }
    }

    @Override // com.seven.movie.player.mvp.p099ui.widget.listener.PlayerStatesListener
    public void onBackClick(boolean z, boolean z2) {
        if (!z2) {
            if (this.playerIsActivity) {
                if (z) {
                    this.orientationUtils.resolveByClick();
                } else {
                    getActivity().onBackPressed();
                }
            } else if (z) {
                EventBus.getDefault().post("", EventBusHub.PLAY_SCREEN.FULL_TO_NORMAL);
            } else {
                EventBus.getDefault().post("", EventBusHub.PLAY_SCREEN.MINI_SIZE);
            }
        }
    }

    @Override // com.seven.movie.player.mvp.p099ui.widget.listener.PlayerStatesListener
    public void onPrepared(int i) {
        onPlayerPrepared(i);
    }

    @OnClick({2131427469, 2131427470})
    public void closeVideo(View view) {
        EventBus.getDefault().post(EventBusHub.PLAY_SCREEN.CLOSE_VIDEO_BTN, EventBusHub.PLAY_SCREEN.CLOSE_VIDEO);
    }

    @Override // com.seven.movie.player.mvp.p099ui.playercontroller.IVideoViewController
    public boolean isLockLand() {
        HVideoViewNew hVideoViewNew = this.hVideoView;
        if (hVideoViewNew == null) {
            return true;
        }
        return hVideoViewNew.isLockLand();
    }

    @Override // com.seven.movie.player.mvp.p099ui.playercontroller.IVideoViewController
    public boolean isVertical() {
        return this.hVideoView.getVerticalScreen();
    }

    @Override // com.seven.movie.player.mvp.p099ui.playercontroller.IVideoViewController
    public void onNormalSize() {
        if (this.sizeType != 1) {
            this.playerSizeAnimation.miniSizeToNormal(this.layoutHeight, this.layoutWidth, this.videoContainer, this.videoElement, new AnimEndCallBack() { // from class: com.seven.movie.player.mvp.ui.fragment.-$$Lambda$BasePlayerFragment$uR4X0oGMZblVp4C0P8FejHaAzUQ
                @Override // com.seven.movie.player.mvp.p099ui.playercontroller.AnimEndCallBack
                public final void onAnimEnd() {
                    BasePlayerFragment.this.lambda$onNormalSize$1$BasePlayerFragment();
                }
            });
            this.sizeType = 1;
        }
        HVideoViewNew hVideoViewNew = this.hVideoView;
        if (hVideoViewNew != null && hVideoViewNew.isIfCurrentIsFullscreen()) {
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

    @Override // com.seven.movie.player.mvp.p099ui.playercontroller.IVideoViewController
    public void onMiniSize(AnimEndCallBack animEndCallBack) {
        if (this.sizeType != 3) {
            this.hVideoView.onMiniSize();
            this.playerSizeAnimation.miniSize(this.videoContainer, this.videoElement, animEndCallBack);
            this.sizeType = 3;
            if (this.hVideoView.isNoVip()) {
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

    /* JADX INFO: Access modifiers changed from: protected */
    public void noVip() {
        this.controlLayer0.setVisibility(8);
        this.controlLayer1.setVisibility(0);
    }

    @Override // com.seven.movie.player.mvp.p099ui.playercontroller.IVideoViewController
    @Subscriber(tag = EventBusHub.SYS_MSG.MUSIC_VOLUME_CHANGED)
    public void onVolumeChange(int i) {
        this.hVideoView.toggleVolume(i == 0);
    }

    public void portraitModel() {
        updateLayoutSize(DeviceUtils.getScreenWidth(getContext()), (DeviceUtils.getScreenWidth(getContext()) * 9.0f) / 16.0f);
        showStatusView(provideStatusHeight(getContext()));
        onViewWillAppear();
        onNormalSize();
    }

    @Override // com.seven.movie.player.mvp.p099ui.playercontroller.IVideoViewController
    @SuppressLint({"SourceLockedOrientationActivity"})
    public void onViewWillDisappear() {
        final FragmentActivity activity = getActivity();
        activity.runOnUiThread(new Runnable() { // from class: com.seven.movie.player.mvp.ui.fragment.-$$Lambda$BasePlayerFragment$FQae5sT7h4CLMOTrFgxypHdW7EY
            @Override // java.lang.Runnable
            public final void run() {
                activity.setRequestedOrientation(1);
            }
        });
    }

    @Override // com.seven.movie.player.mvp.p099ui.playercontroller.IVideoViewController
    public void updateLayoutSize(float f, float f2) {
        this.layoutHeight = f2;
        this.layoutWidth = f;
        boolean z = f2 == DeviceUtils.getScreenHeight(this.videoContainer.getContext()) && this.hVideoView.getVerticalScreen();
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.videoContainer.getLayoutParams();
        if (z) {
            layoutParams.height = -1;
        } else {
            layoutParams.height = (int) f2;
        }
        layoutParams.width = -1;
        this.videoContainer.setLayoutParams(layoutParams);
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.videoElement.getLayoutParams();
        if (z) {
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

    @Override // com.seven.movie.player.mvp.p099ui.playercontroller.IVideoViewController
    public void updateLayoutSize(float f) {
        this.videoElement.getHeight();
        float width = this.videoElement.getWidth();
        float dpToPixel = width - DeviceUtils.dpToPixel(getContext(), 125.0f);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.videoContainer.getLayoutParams();
        if (f != 1.0f) {
            width = DeviceUtils.dpToPixel(getContext(), 125.0f) + (dpToPixel * f);
        }
        layoutParams.width = (int) width;
        Log.e("Width_Height", "p:" + f + " newWidth:" + width + "//" + this.videoContainer.getHeight());
        int i = (int) ((width / 16.0f) * 9.0f);
        layoutParams.height = i;
        this.videoContainer.setLayoutParams(layoutParams);
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.videoElement.getLayoutParams();
        layoutParams2.height = i;
        layoutParams2.width = -1;
        this.videoElement.setLayoutParams(layoutParams2);
    }

    @Override // com.seven.movie.player.mvp.p099ui.playercontroller.IVideoViewController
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
                this.controlLayer0.setVisibility(0);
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

    @Override // com.seven.movie.player.mvp.p099ui.playercontroller.IVideoViewController
    public void onViewWillAppear() {
        this.vStatus.setVisibility(0);
        this.progressBar.setVisibility(4);
    }

    @Override // com.seven.movie.player.mvp.p099ui.playercontroller.IVideoViewController
    public void onCloseVideo() {
        Log.e("onCloseVideo", "onCloseVideo");
        if (PlayerShareUtils.INSTANCE.getMPlayer() != null) {
            this.hVideoView = null;
        } else {
            this.hVideoView.release();
        }
    }

    @Override // com.seven.movie.player.mvp.p099ui.playercontroller.IVideoViewController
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

    @Override // com.seven.movie.player.mvp.p099ui.playercontroller.IVideoViewController
    public void onFullSize() {
        this.hVideoView.setIfCurrentIsFullscreen(true);
        this.hVideoView.onFullScreen();
        this.llPlayerBottom.setVisibility(8);
    }

    @Override // com.seven.movie.player.mvp.p099ui.playercontroller.IVideoViewController
    public void showStatusView(int i) {
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.vStatus.getLayoutParams();
        layoutParams.height = i;
        this.vStatus.setLayoutParams(layoutParams);
    }

    @Override // com.seven.movie.player.mvp.p099ui.playercontroller.IVideoViewController
    public void setStatusAlpha(int i) {
        this.vStatus.setAlpha(i);
    }

    @Override // com.seven.movie.player.mvp.p099ui.playercontroller.IVideoViewController
    public void onViewDidDisappear() {
        HVideoViewNew hVideoViewNew = this.hVideoView;
        if (hVideoViewNew != null && !hVideoViewNew.isIfCurrentIsFullscreen()) {
            this.progressBar.setVisibility(0);
        }
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.base.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        HVideoViewNew hVideoViewNew = this.hVideoView;
        if (hVideoViewNew != null) {
            hVideoViewNew.onDestroy();
            this.hVideoView.release();
            this.hVideoView = null;
        }
    }
}
