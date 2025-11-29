package com.gen.p031mh.webapp_extensions.views.player;

import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.gen.p031mh.webapp_extensions.C1989R;
import com.gen.p031mh.webapp_extensions.matisse.internal.entity.SelectionSpec;
import com.gen.p031mh.webapp_extensions.utils.AnimationUtil;
import com.gen.p031mh.webapp_extensions.utils.DeviceUtils;
import com.gen.p031mh.webapp_extensions.views.SeekOrBackButton;
import com.gen.p031mh.webapp_extensions.views.player.PlayerLoadingView;
import com.gen.p031mh.webapp_extensions.views.player.custom.PlayerStatesListener;
import com.gen.p031mh.webapp_extensions.views.player.custom.ResourceEntity;
import com.gen.p031mh.webapps.utils.Logger;
import com.shuyu.gsyvideoplayer.C6069R;
import com.shuyu.gsyvideoplayer.utils.GSYVideoType;
import com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer;
import com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView;
import java.io.File;
import java.util.List;

/* renamed from: com.gen.mh.webapp_extensions.views.player.CommonPlayerView */
/* loaded from: classes7.dex */
public class CommonPlayerView extends StandardGSYVideoPlayer implements IPlayer {
    ImageView fullScreen2;
    private boolean isLoopPlay;
    SeekOrBackButton ivBackTo;
    ImageView ivFullScreen;
    ImageView ivLogo;
    SeekOrBackButton ivSeekTo;
    ImageView ivSetting;
    LinearLayout llError;
    RelativeLayout mSurface;
    PlayerControllerCallBack playerControllerCallBack;
    RelativeLayout rlRootTop;
    float startX;
    TextView tvError;
    boolean isControl = true;
    private boolean isNeedRestSpeed = false;
    int offsetSecond = 15000;
    float speed = 0.0f;

    @Override // com.gen.p031mh.webapp_extensions.views.player.IPlayer
    public void clarityOnClickBack(int i) {
    }

    @Override // com.gen.p031mh.webapp_extensions.views.player.IPlayer
    public int getCurPosition() {
        return 0;
    }

    @Override // com.gen.p031mh.webapp_extensions.views.player.IPlayer
    public boolean getVerticalScreen() {
        return false;
    }

    @Override // com.gen.p031mh.webapp_extensions.views.player.IPlayer
    public void onFullScreen() {
    }

    @Override // com.gen.p031mh.webapp_extensions.views.player.IPlayer
    public StandardGSYVideoPlayer provideView() {
        return this;
    }

    @Override // com.gen.p031mh.webapp_extensions.views.player.IPlayer
    public void quiteFullScreen() {
    }

    @Override // com.gen.p031mh.webapp_extensions.views.player.IPlayer
    public void setAdsUrl(String str) {
    }

    @Override // com.gen.p031mh.webapp_extensions.views.player.IPlayer
    public void setCollection(boolean z) {
    }

    @Override // com.gen.p031mh.webapp_extensions.views.player.IPlayer
    public void setHeaderVodUrl(String str) {
    }

    @Override // com.gen.p031mh.webapp_extensions.views.player.IPlayer
    public void setOtherAdsUrl(String str, long j) {
    }

    @Override // com.gen.p031mh.webapp_extensions.views.player.IPlayer
    public void setPreViewList(String str, List list, int i) {
    }

    @Override // com.gen.p031mh.webapp_extensions.views.player.IPlayer
    public void setResolution(String str) {
    }

    @Override // com.gen.p031mh.webapp_extensions.views.player.IPlayer
    public void setResolutions(List<ResourceEntity> list, String str, File file) {
    }

    @Override // com.gen.p031mh.webapp_extensions.views.player.IPlayer
    public void setStatusListener(PlayerStatesListener playerStatesListener) {
    }

    @Override // com.gen.p031mh.webapp_extensions.views.player.IPlayer
    public void speedOnClickBack() {
    }

    @Override // com.gen.p031mh.webapp_extensions.views.player.IPlayer
    public void toggleLock() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public void touchSurfaceMoveFullLogic(float f, float f2) {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public void touchSurfaceUp() {
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, com.gen.p031mh.webapp_extensions.views.player.IPlayer
    public /* bridge */ /* synthetic */ View getFullscreenButton() {
        return super.getFullscreenButton();
    }

    @Override // com.gen.p031mh.webapp_extensions.views.player.IPlayer
    public void setPlayerControllerCallBack(PlayerControllerCallBack playerControllerCallBack) {
        this.playerControllerCallBack = playerControllerCallBack;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYTextureRenderView, com.gen.p031mh.webapp_extensions.views.player.IPlayer
    public void changeTextureViewShowType() {
        super.changeTextureViewShowType();
    }

    public CommonPlayerView(Context context) {
        super(context);
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, com.shuyu.gsyvideoplayer.video.base.GSYVideoView, com.shuyu.gsyvideoplayer.listener.GSYMediaPlayerListener
    public void onPrepared() {
        super.onPrepared();
        float f = this.speed;
        if (f != 0.0f) {
            super.onVideoSpeedPlay(f);
            this.speed = 0.0f;
        }
        if (this.isNeedRestSpeed && VideoSpeedPlayView.videoPlaySpeedType != 1) {
            this.isNeedRestSpeed = false;
            onVideoSpeedPlay(1.0f, 0.0f, "倍速");
            VideoSpeedPlayView.videoPlaySpeedType = 1;
        }
    }

    @Override // com.gen.p031mh.webapp_extensions.views.player.IPlayer
    public void setCover(String str) {
        if (this.mThumbImageViewLayout != null) {
            ImageView imageView = new ImageView(getContext());
            setThumbImageView(imageView);
            this.mThumbImageView.setClickable(false);
            this.mThumbImageViewLayout.setVisibility(0);
            try {
                SelectionSpec.getInstance().imageEngine.load(imageView.getContext(), imageView, Uri.parse(str));
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer
    protected void updateStartImage() {
        View view = this.mStartButton;
        if (view != null && (view instanceof ImageView)) {
            ImageView imageView = (ImageView) view;
            int i = this.mCurrentState;
            if (i == 2) {
                imageView.setImageResource(C1989R.mipmap.icon_player_pause_big);
            } else if (i == 5) {
                imageView.setImageResource(C1989R.mipmap.icon_player_play_big);
            } else {
                imageView.setImageResource(C6069R.C6072drawable.empty_drawable);
            }
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, com.gen.p031mh.webapp_extensions.views.player.IPlayer
    public void onClickUiToggle() {
        super.onClickUiToggle();
    }

    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    public int getLayoutId() {
        return C1989R.C1994layout.web_sdk_player_view;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public int getEnlargeImageRes() {
        return C1989R.mipmap.play_ic_screen_full;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public int getShrinkImageRes() {
        return C1989R.mipmap.icon_player_closefull;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    public void init(Context context) {
        super.init(context);
        initView();
        setupView();
    }

    private void initView() {
        this.ivSetting = (ImageView) findViewById(C1989R.C1993id.iv_player_setting);
        this.ivLogo = (ImageView) findViewById(C1989R.C1993id.iv_play_logo);
        this.rlRootTop = (RelativeLayout) findViewById(C1989R.C1993id.layout_root_top);
        this.ivFullScreen = (ImageView) findViewById(C1989R.C1993id.fullscreen);
        this.llError = (LinearLayout) findViewById(C1989R.C1993id.ll_player_error);
        this.tvError = (TextView) findViewById(C1989R.C1993id.tv_player_error_re_try);
        this.fullScreen2 = (ImageView) findViewById(C1989R.C1993id.fullscreen_2);
        this.mSurface = (RelativeLayout) findViewById(C1989R.C1993id.surface_container);
        this.ivSeekTo = (SeekOrBackButton) findViewById(C1989R.C1993id.iv_player_seek_to);
        this.ivBackTo = (SeekOrBackButton) findViewById(C1989R.C1993id.iv_player_back_to);
    }

    private void setupView() {
        getBackButton().setOnClickListener(new View.OnClickListener() { // from class: com.gen.mh.webapp_extensions.views.player.CommonPlayerView.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                CommonPlayerView commonPlayerView = CommonPlayerView.this;
                PlayerControllerCallBack playerControllerCallBack = commonPlayerView.playerControllerCallBack;
                if (playerControllerCallBack != null) {
                    playerControllerCallBack.onBackClick(commonPlayerView.isIfCurrentIsFullscreen());
                }
            }
        });
        this.ivSetting.setOnClickListener(new View.OnClickListener() { // from class: com.gen.mh.webapp_extensions.views.player.CommonPlayerView.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                PlayerControllerCallBack playerControllerCallBack = CommonPlayerView.this.playerControllerCallBack;
                if (playerControllerCallBack != null) {
                    playerControllerCallBack.showSetting();
                }
            }
        });
        ((PlayerLoadingView) this.mLoadingProgressBar).setViewVisibilityChangeListener(new PlayerLoadingView.ViewVisibilityChangeListener() { // from class: com.gen.mh.webapp_extensions.views.player.CommonPlayerView.3
            @Override // com.gen.p031mh.webapp_extensions.views.player.PlayerLoadingView.ViewVisibilityChangeListener
            public void onVisibilityChange(int i) {
                if (i == 0) {
                    ((GSYVideoControlView) CommonPlayerView.this).mStartButton.setVisibility(4);
                } else {
                    ((GSYVideoControlView) CommonPlayerView.this).mStartButton.setVisibility(0);
                }
            }
        });
        this.tvError.setOnClickListener(new View.OnClickListener() { // from class: com.gen.mh.webapp_extensions.views.player.CommonPlayerView.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                PlayerControllerCallBack playerControllerCallBack = CommonPlayerView.this.playerControllerCallBack;
                if (playerControllerCallBack != null) {
                    playerControllerCallBack.reTry();
                }
            }
        });
        this.fullScreen2.setOnClickListener(new View.OnClickListener() { // from class: com.gen.mh.webapp_extensions.views.player.CommonPlayerView.5
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
            }
        });
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoView, com.gen.p031mh.webapp_extensions.views.player.IPlayer
    public void setIfCurrentIsFullscreen(boolean z) {
        super.setIfCurrentIsFullscreen(z);
        int dpToPixel = (int) DeviceUtils.dpToPixel(getContext(), 30.0f);
        if (z) {
            this.fullScreen2.setVisibility(0);
            this.llError.setPadding(0, dpToPixel * 2, 0, 0);
            this.ivFullScreen.setImageResource(getShrinkImageRes());
            this.rlRootTop.setPadding(dpToPixel, 0, dpToPixel, 0);
            this.mBottomContainer.setPadding(dpToPixel, 0, dpToPixel, 0);
            return;
        }
        this.fullScreen2.setVisibility(8);
        this.llError.setPadding(0, 0, 0, 0);
        this.ivFullScreen.setImageResource(getEnlargeImageRes());
        this.rlRootTop.setPadding(0, 0, 0, 0);
        this.mBottomContainer.setPadding(0, 0, 0, 0);
    }

    @Override // com.gen.p031mh.webapp_extensions.views.player.IPlayer
    public void onVideoSpeedPlay(float f, float f2, String str) {
        this.speed = f;
        if (getCurrentState() == 2) {
            super.onVideoSpeedPlay(f);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    protected void touchSurfaceDown(float f, float f2) {
        Logger.m1534i("touchSurfaceDown:" + f);
        this.startX = f;
    }

    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, com.gen.p031mh.webapp_extensions.views.player.IPlayer
    public void hideAllWidget() {
        super.hideAllWidget();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public void setViewShowState(View view, int i) {
        if (view != null) {
            if (!(view.getVisibility() == i)) {
                int id = view.getId();
                super.setViewShowState(view, i);
                if (!this.isControl) {
                    this.mTopContainer.setVisibility(8);
                    this.mBottomContainer.setVisibility(8);
                    this.mStartButton.setVisibility(8);
                } else if (id == C1989R.C1993id.layout_top) {
                    if (i == 0) {
                        this.mTopContainer.setAnimation(AnimationUtil.moveTop2Self(150));
                    } else {
                        this.mTopContainer.setAnimation(AnimationUtil.moveSelf2Top(150));
                    }
                } else if (id == C1989R.C1993id.layout_bottom) {
                    if (i == 0) {
                        this.mBottomContainer.setAnimation(AnimationUtil.moveBottom2Self(150));
                    } else {
                        this.mBottomContainer.setAnimation(AnimationUtil.moveSelf2Bottom(150));
                    }
                    this.mStartButton.setVisibility(i);
                }
                if (getCurrentState() == 1 || getCurrentState() == 3) {
                }
            }
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, com.shuyu.gsyvideoplayer.video.base.GSYVideoView, com.shuyu.gsyvideoplayer.listener.GSYMediaPlayerListener
    public void onAutoCompletion() {
        super.onAutoCompletion();
        if (this.isLoopPlay) {
            new Handler().postDelayed(new Runnable() { // from class: com.gen.mh.webapp_extensions.views.player.CommonPlayerView.6
                @Override // java.lang.Runnable
                public void run() {
                    CommonPlayerView.this.startPlayLogic();
                }
            }, 0L);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public void changeUiToNormal() {
        super.changeUiToNormal();
        Log.e(CommonPlayerView.class.getName(), "changeUiToNormal");
        this.mStartButton.setVisibility(8);
        LinearLayout linearLayout = this.llError;
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public void changeUiToError() {
        super.changeUiToError();
        Log.e(CommonPlayerView.class.getName(), "changeUiToError");
        LinearLayout linearLayout = this.llError;
        if (linearLayout != null) {
            linearLayout.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public void touchDoubleUp() {
        RelativeLayout relativeLayout = this.mSurface;
        if (relativeLayout == null) {
            return;
        }
        if (relativeLayout.getWidth() / 2 < this.startX) {
            goSeekPlay();
        } else {
            goBackPlay();
        }
    }

    private void goSeekPlay() {
        int currentPositionWhenPlaying = getCurrentPositionWhenPlaying();
        if (this.offsetSecond + currentPositionWhenPlaying <= getDuration()) {
            seekTo(currentPositionWhenPlaying + this.offsetSecond);
            this.ivSeekTo.setVisibility(0);
            this.ivSeekTo.postDelayed(new Runnable() { // from class: com.gen.mh.webapp_extensions.views.player.CommonPlayerView.7
                @Override // java.lang.Runnable
                public void run() {
                    CommonPlayerView.this.ivSeekTo.setVisibility(8);
                }
            }, 3000L);
        }
    }

    private void goBackPlay() {
        int currentPositionWhenPlaying = getCurrentPositionWhenPlaying();
        int i = this.offsetSecond;
        if (currentPositionWhenPlaying - i > 0) {
            seekTo(currentPositionWhenPlaying - i);
        }
        this.ivBackTo.setVisibility(0);
        this.ivBackTo.postDelayed(new Runnable() { // from class: com.gen.mh.webapp_extensions.views.player.CommonPlayerView.8
            @Override // java.lang.Runnable
            public void run() {
                CommonPlayerView.this.ivBackTo.setVisibility(8);
            }
        }, 3000L);
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, com.shuyu.gsyvideoplayer.video.base.GSYVideoView, com.gen.p031mh.webapp_extensions.views.player.IPlayer
    public boolean setUp(String str, boolean z, String str2) {
        this.isNeedRestSpeed = true;
        VideoScaleView.videoPlaySaleType = 1;
        GSYVideoType.setShowType(0);
        return super.setUp(str, z, str2);
    }

    @Override // com.gen.p031mh.webapp_extensions.views.player.IPlayer
    public void setLogo(String str) {
        SelectionSpec.getInstance().imageEngine.load(this.ivLogo.getContext(), this.ivLogo, Uri.parse(str));
        this.ivLogo.setVisibility(0);
    }

    @Override // com.gen.p031mh.webapp_extensions.views.player.IPlayer
    public void setControl(boolean z) {
        this.isControl = z;
    }

    @Override // com.gen.p031mh.webapp_extensions.views.player.IPlayer
    public boolean isPlaying() {
        return getCurrentState() == 2;
    }

    @Override // com.gen.p031mh.webapp_extensions.views.player.IPlayer
    public float getVolume() {
        return this.mAudioManager.getStreamVolume(3) / this.mAudioManager.getStreamMaxVolume(3);
    }

    @Override // com.gen.p031mh.webapp_extensions.views.player.IPlayer
    public void startClick(View.OnClickListener onClickListener) {
        getFullscreenButton().setOnClickListener(onClickListener);
        this.fullScreen2.setOnClickListener(onClickListener);
    }

    @Override // com.gen.p031mh.webapp_extensions.views.player.IPlayer
    public void setLoopPlay(boolean z) {
        this.isLoopPlay = z;
    }
}
