package com.gen.mh.webapp_extensions.views.player.custom;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import com.common.use.delayclick.HOnClickListener;
import com.common.use.util.NetworkUtils;
import com.common.use.util.StringUtils;
import com.common.use.util.ToastUtils;
import com.gen.mh.webapp_extensions.R;
import com.gen.mh.webapp_extensions.matisse.internal.entity.SelectionSpec;
import com.gen.mh.webapp_extensions.utils.AnimationUtil;
import com.gen.mh.webapp_extensions.utils.DeviceUtils;
import com.gen.mh.webapp_extensions.views.RoundCornerImageView;
import com.gen.mh.webapp_extensions.views.VideoPhoneView;
import com.gen.mh.webapp_extensions.views.player.IPlayer;
import com.gen.mh.webapp_extensions.views.player.PlayerControllerCallBack;
import com.gen.mh.webapp_extensions.views.player.PlayerLoadingView;
import com.gen.mh.webapp_extensions.views.player.custom.CustomClarityChoiceView;
import com.gen.mh.webapp_extensions.views.player.custom.CustomPlayerDialogFrameLayout;
import com.gen.mh.webapp_extensions.views.player.custom.CustomVideoSettingView;
import com.gen.mh.webapp_extensions.views.player.custom.CustomVideoSpeedPlayView;
import com.seven.movie.player.mvp.ui.widget.player.HVideoView;
import com.shuyu.gsyvideoplayer.listener.GSYVideoShotListener;
import com.shuyu.gsyvideoplayer.utils.CommonUtil;
import com.shuyu.gsyvideoplayer.utils.GSYVideoType;
import com.shuyu.gsyvideoplayer.video.HVideoPlayer;
import com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer;
import com.shuyu.gsyvideoplayer.video.base.GSYTextureRenderView;
import com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import timber.log.Timber;

/* loaded from: classes7.dex */
public class HlwPlayerView extends HVideoPlayer implements IPlayer {
    public static int SEEK_MAX_TIME = 720000;
    private RelativeLayout blackMask;
    private String headerVodUrl;
    private ImageView imgError;
    private ImageView imgSetting;
    private ImageView imgShare;
    private ImageView ivAds;
    private ImageView ivAdsClose;
    private ImageView ivBack;
    private ImageView ivLogo;
    private ImageView ivOtherAds;
    private ImageView ivOtherAdsClose;
    private ImageView ivSeekBack;
    private ImageView ivSeekTo;
    private LinearLayout layoutProgress;
    private LinearLayout layoutSkip;
    private LinearLayout llNoNetwork;
    private LinearLayout llNoVip;
    private LinearLayout llVideoFast;
    boolean lockProgress;
    RelativeLayout mPreviewLayout;
    protected PlayerStatesListener mStatesListener;
    private LinearLayout phoneInfoLayout;
    private CustomPlayerDialogFrameLayout playerDialogFrameLayout;
    List<ResourceEntity> resourceList;
    private RelativeLayout rlAds;
    private RelativeLayout rlError;
    private RelativeLayout rlLeft;
    private RelativeLayout rlOtherAds;
    private RelativeLayout rlRight;
    private LinearLayout titleLayout;
    private RelativeLayout topLayout;
    private TextView tvNotLoginDesc;
    private TextView tvPlayerNoVip;
    private TextView tvRefresh;
    private TextView tvResolution;
    private TextView tvSpeed;
    private ImageView tvVolume;
    private VideoPhoneView videoPhoneView;
    private boolean isMiniSize = false;
    private int resolutionPosition = 1;
    private boolean isNoVolume = false;
    private boolean isNoVip = false;
    private boolean isNoNetWork = false;
    boolean adModel = false;
    boolean otherAdsModel = false;
    int lastPosition = 0;
    boolean useLastSeek = false;
    boolean isLocalMode = false;
    private boolean isNeedRestSpeed = false;
    long currentPosition = 0;
    long noNetworkCurrentPosition = 0;
    long showTime = -1;
    VideoInfo videoInfo = new VideoInfo();
    private boolean mOpenPreView1 = false;
    boolean verticalScreen = true;
    int startTime = 0;
    int watchTime = 0;
    int playerState = -1;
    private String adsUrl = "";
    private String otherAdsUrl = "";
    boolean isShowAds = false;

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYTextureRenderView, com.gen.mh.webapp_extensions.views.player.IPlayer
    public void changeTextureViewShowType() {
    }

    @Override // com.gen.mh.webapp_extensions.views.player.IPlayer
    public float getVolume() {
        return 0.0f;
    }

    @Override // com.gen.mh.webapp_extensions.views.player.IPlayer
    public boolean isPlaying() {
        return false;
    }

    @Override // com.gen.mh.webapp_extensions.views.player.IPlayer
    public StandardGSYVideoPlayer provideView() {
        return this;
    }

    @Override // com.gen.mh.webapp_extensions.views.player.IPlayer
    public void setControl(boolean z) {
    }

    @Override // com.gen.mh.webapp_extensions.views.player.IPlayer
    public void setCover(String str) {
    }

    @Override // com.gen.mh.webapp_extensions.views.player.IPlayer
    public void setLoopPlay(boolean z) {
    }

    @Override // com.gen.mh.webapp_extensions.views.player.IPlayer
    public void setPlayerControllerCallBack(PlayerControllerCallBack playerControllerCallBack) {
    }

    @Override // com.gen.mh.webapp_extensions.views.player.IPlayer
    public void setResolution(String str) {
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, com.gen.mh.webapp_extensions.views.player.IPlayer
    public /* bridge */ /* synthetic */ View getFullscreenButton() {
        return super.getFullscreenButton();
    }

    public void setAdModel(boolean z) {
        this.adModel = z;
    }

    public void setOtherAdModel(boolean z) {
        this.otherAdsModel = z;
    }

    public void setLocalMode(boolean z) {
        this.isLocalMode = z;
    }

    public HlwPlayerView(Context context) {
        super(context);
    }

    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    public int getLayoutId() {
        return R.layout.custom_view_video_player;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.HVideoPlayer, com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    public void init(Context context) {
        super.init(context);
        initView();
        setupView();
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, com.shuyu.gsyvideoplayer.video.base.GSYVideoView, com.shuyu.gsyvideoplayer.listener.GSYMediaPlayerListener
    public void onPrepared() {
        super.onPrepared();
        Timber.tag(HVideoView.TAG).i("onPrepared", new Object[0]);
        setSeekMaxTime(SEEK_MAX_TIME);
        this.verticalScreen = getCurrentVideoHeight() > getCurrentVideoWidth();
        if (this.hasHeaderAdPlay) {
            this.layoutSkip.setVisibility(0);
            LinearLayout linearLayout = this.layoutSkip;
            AnimationUtil.doAction(linearLayout, "translationX", -linearLayout.getWidth(), 0.0f, 500);
            return;
        }
        showHeaderAdUI(false);
        if (this.isNeedRestSpeed) {
            this.isNeedRestSpeed = false;
            onVideoSpeedPlay(1.0f, 0.0f, "倍速");
            CustomVideoSpeedPlayView.videoPlaySpeedType = 2;
        }
        PlayerStatesListener playerStatesListener = this.mStatesListener;
        if (playerStatesListener != null) {
            playerStatesListener.onPrepared(getDuration());
            this.mStatesListener.sendVideoScreen(this.verticalScreen);
        }
        showTopInfo(isIfCurrentIsFullscreen());
    }

    public int getPlayerState() {
        return this.playerState;
    }

    @Override // com.shuyu.gsyvideoplayer.video.HVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, com.shuyu.gsyvideoplayer.video.base.GSYVideoView, com.shuyu.gsyvideoplayer.listener.GSYMediaPlayerListener
    public void onAutoCompletion() {
        if (this.hasHeaderAdPlay) {
            if (this.layoutSkip.getVisibility() == 0) {
                LinearLayout linearLayout = this.layoutSkip;
                AnimationUtil.doAction(linearLayout, "translationX", 0.0f, -linearLayout.getWidth(), 500);
            }
            super.onAutoCompletion();
            return;
        }
        super.onAutoCompletion();
        release();
        if (!this.isMiniSize) {
            setStateAndUi(6);
        }
    }

    @Override // com.gen.mh.webapp_extensions.views.player.IPlayer
    public boolean getVerticalScreen() {
        return this.verticalScreen;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public void changeUiToPreparingShow() {
        super.changeUiToPreparingShow();
        View view = this.mLoadingProgressBar;
        if (view != null && (view instanceof PlayerLoadingView)) {
            ((PlayerLoadingView) view).setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public void touchSurfaceMoveFullLogic(float f, float f2) {
        super.touchSurfaceMoveFullLogic(f, f2);
        if (!this.mIfCurrentIsFullscreen || this.mLockCurScreen) {
            this.mChangeVolume = false;
            this.mBrightness = false;
            if (this.lockProgress || this.mLockCurScreen) {
                this.mChangePosition = false;
            }
        }
    }

    public void showMask(boolean z) {
        this.blackMask.setVisibility(z ? 0 : 8);
    }

    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    protected void showProgressDialog(float f, String str, int i, String str2, int i2) {
        if (this.mPreviewLayout.getVisibility() != 0 && i2 != 0) {
            showMask(true);
            this.llVideoFast.setVisibility(0);
            int i3 = (i * 100) / i2;
            this.llVideoFast.findViewById(R.id.img_pre).setVisibility(8);
            TextView textView = (TextView) this.llVideoFast.findViewById(R.id.tv_video_fast_time);
            textView.setVisibility(0);
            ((SeekBar) this.llVideoFast.findViewById(R.id.fast_progress)).setProgress(i3);
            textView.setText(str);
            this.mProgressBar.setProgress(i3);
            this.mCurrentTimeTextView.setText(str);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    protected void dismissProgressDialog() {
        this.llVideoFast.setVisibility(8);
        showMask(false);
    }

    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    protected void showVolumeDialog(float f, int i) {
        showMask(true);
        this.llVideoFast.setVisibility(0);
        ImageView imageView = (ImageView) this.llVideoFast.findViewById(R.id.img_pre);
        imageView.setImageResource(R.mipmap.playpage_ic_volume_big);
        imageView.setVisibility(0);
        this.llVideoFast.findViewById(R.id.tv_video_fast_time).setVisibility(8);
        ((SeekBar) this.llVideoFast.findViewById(R.id.fast_progress)).setProgress(i);
    }

    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    protected void dismissVolumeDialog() {
        this.llVideoFast.setVisibility(8);
        showMask(false);
    }

    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    protected void showBrightnessDialog(float f) {
        showMask(true);
        this.llVideoFast.setVisibility(0);
        ImageView imageView = (ImageView) this.llVideoFast.findViewById(R.id.img_pre);
        imageView.setImageResource(R.mipmap.playpage_ic_luminance_big);
        imageView.setVisibility(0);
        this.llVideoFast.findViewById(R.id.tv_video_fast_time).setVisibility(8);
        ((SeekBar) this.llVideoFast.findViewById(R.id.fast_progress)).setProgress((int) (f * 100.0f));
    }

    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    protected void dismissBrightnessDialog() {
        this.llVideoFast.setVisibility(8);
        showMask(false);
    }

    public boolean getChangeProgress() {
        return this.mChangePosition;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.HVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public void touchDoubleUp() {
        if (this.mStatesListener != null && !this.mLockCurScreen) {
            if (this.rlAds.getVisibility() == 0) {
                this.mStartButton.setSelected(false);
                setViewShowState(this.rlAds, 8);
            }
            if (this.mStatesListener.isCanPlay()) {
                super.touchDoubleUp();
            }
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoView, com.shuyu.gsyvideoplayer.listener.GSYMediaPlayerListener, com.gen.mh.webapp_extensions.views.player.IPlayer
    public void onVideoResume() {
        super.onVideoResume();
        Timber.tag(HVideoView.TAG).i("onVideoResume", new Object[0]);
    }

    @Override // com.gen.mh.webapp_extensions.views.player.IPlayer
    public void setLogo(String str) {
        SelectionSpec.getInstance().imageEngine.load(this.mContext, this.ivLogo, str);
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoView, com.gen.mh.webapp_extensions.views.player.IPlayer
    public void onVideoReset() {
        super.onVideoReset();
        Timber.tag(HVideoView.TAG).i("onVideoReset", new Object[0]);
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoView, com.shuyu.gsyvideoplayer.listener.GSYMediaPlayerListener, com.gen.mh.webapp_extensions.views.player.IPlayer
    public void onVideoPause() {
        super.onVideoPause();
        isLockLand();
        RelativeLayout relativeLayout = this.mThumbImageViewLayout;
        if (relativeLayout != null && !this.isLocalMode && this.mTextureView != null && relativeLayout.getVisibility() == 4) {
            setThumbImageView(new ImageView(getContext()));
            this.mThumbImageView.setClickable(false);
            this.mThumbImageViewLayout.setVisibility(0);
            this.mTextureView.taskShotPic(new GSYVideoShotListener() { // from class: com.gen.mh.webapp_extensions.views.player.custom.HlwPlayerView.1
                @Override // com.shuyu.gsyvideoplayer.listener.GSYVideoShotListener
                public void getBitmap(Bitmap bitmap) {
                    if (bitmap != null) {
                        ((ImageView) ((GSYVideoControlView) HlwPlayerView.this).mThumbImageView).setImageBitmap(bitmap);
                    }
                }
            }, false);
        }
        Timber.tag(HVideoView.TAG).i("onVideoPause", new Object[0]);
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoView, com.shuyu.gsyvideoplayer.listener.GSYMediaPlayerListener
    public void onVideoSizeChanged() {
        super.onVideoSizeChanged();
        Timber.tag(HVideoView.TAG).i("onVideoSizeChanged", new Object[0]);
    }

    public void initView() {
        this.tvVolume = (ImageView) findViewById(R.id.tv_player_volume);
        this.ivSeekTo = (ImageView) findViewById(R.id.iv_player_seek_to);
        this.ivSeekBack = (ImageView) findViewById(R.id.iv_player_seek_back);
        this.ivLogo = (ImageView) findViewById(R.id.iv_play_logo);
        this.tvResolution = (TextView) findViewById(R.id.tv_player_resolution);
        this.rlError = (RelativeLayout) findViewById(R.id.rl_error);
        this.llNoVip = (LinearLayout) findViewById(R.id.ll_no_vip);
        this.tvPlayerNoVip = (TextView) findViewById(R.id.tv_player_no_vip);
        this.tvNotLoginDesc = (TextView) findViewById(R.id.tv_login_desc);
        this.llNoNetwork = (LinearLayout) findViewById(R.id.ll_no_network);
        this.ivBack = (ImageView) findViewById(R.id.iv_back);
        this.rlAds = (RelativeLayout) findViewById(R.id.rl_ads);
        this.ivAds = (ImageView) findViewById(R.id.iv_ads);
        this.ivAdsClose = (ImageView) findViewById(R.id.iv_ads_close);
        this.tvRefresh = (TextView) findViewById(R.id.tv_player_no_network);
        this.tvSpeed = (TextView) findViewById(R.id.tv_player_speed);
        this.playerDialogFrameLayout = (CustomPlayerDialogFrameLayout) findViewById(R.id.player_dialog_container);
        this.rlOtherAds = (RelativeLayout) findViewById(R.id.rl_other_ads);
        this.ivOtherAds = (ImageView) findViewById(R.id.iv_other_ads);
        this.ivOtherAdsClose = (ImageView) findViewById(R.id.iv_ads_other_close);
        this.rlLeft = (RelativeLayout) findViewById(R.id.rl_left_container);
        this.rlRight = (RelativeLayout) findViewById(R.id.rl_right_container);
        this.llVideoFast = (LinearLayout) findViewById(R.id.ll_video_fast);
        this.layoutSkip = (LinearLayout) findViewById(R.id.layout_skip);
        this.layoutProgress = (LinearLayout) findViewById(R.id.layout_progress);
        this.blackMask = (RelativeLayout) findViewById(R.id.black_mask);
        this.topLayout = (RelativeLayout) findViewById(R.id.top_layout);
        this.titleLayout = (LinearLayout) findViewById(R.id.title_layout);
        this.imgShare = (ImageView) findViewById(R.id.img_share);
        this.imgError = (ImageView) findViewById(R.id.img_error);
        this.imgSetting = (ImageView) findViewById(R.id.img_setting);
        this.phoneInfoLayout = (LinearLayout) findViewById(R.id.ll_player_video_phone_info);
        this.mPreviewLayout = (RelativeLayout) findViewById(R.id.preview_layout);
        this.videoPhoneView = new VideoPhoneView((TextView) this.phoneInfoLayout.findViewById(R.id.tv_player_video_time), this.mContext);
        this.videoPhoneView.startTimerGetInfo();
    }

    public void setupView() {
        this.mThumbImageViewLayout.setOnTouchListener(new View.OnTouchListener() { // from class: com.gen.mh.webapp_extensions.views.player.custom.HlwPlayerView.2
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                return HlwPlayerView.this.findViewById(R.id.surface_container).dispatchTouchEvent(motionEvent);
            }
        });
        setDismissControlTime(5000);
        getBackButton().setImageResource(R.drawable.video_back);
        setNeedLockFull(true);
        getBackButton().setOnClickListener(new View.OnClickListener() { // from class: com.gen.mh.webapp_extensions.views.player.custom.HlwPlayerView.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                HlwPlayerView hlwPlayerView = HlwPlayerView.this;
                PlayerStatesListener playerStatesListener = hlwPlayerView.mStatesListener;
                if (playerStatesListener != null) {
                    playerStatesListener.onBackClick(hlwPlayerView.isIfCurrentIsFullscreen(), HlwPlayerView.this.isLockLand());
                }
            }
        });
        this.ivSeekBack.setOnClickListener(new HOnClickListener() { // from class: com.gen.mh.webapp_extensions.views.player.custom.HlwPlayerView.4
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(View view) {
                HlwPlayerView.this.seekBack();
            }
        });
        this.ivSeekTo.setOnClickListener(new HOnClickListener() { // from class: com.gen.mh.webapp_extensions.views.player.custom.HlwPlayerView.5
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(View view) {
                HlwPlayerView.this.seekTo();
            }
        });
        this.tvPlayerNoVip.setOnClickListener(new View.OnClickListener() { // from class: com.gen.mh.webapp_extensions.views.player.custom.HlwPlayerView.6
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                HlwPlayerView.this.jumpVip(view);
            }
        });
        this.ivBack.setOnClickListener(new View.OnClickListener() { // from class: com.gen.mh.webapp_extensions.views.player.custom.HlwPlayerView.7
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                HlwPlayerView hlwPlayerView = HlwPlayerView.this;
                PlayerStatesListener playerStatesListener = hlwPlayerView.mStatesListener;
                if (playerStatesListener != null) {
                    playerStatesListener.onBackClick(hlwPlayerView.isIfCurrentIsFullscreen(), HlwPlayerView.this.isLockLand());
                }
            }
        });
        this.ivAdsClose.setOnClickListener(new View.OnClickListener() { // from class: com.gen.mh.webapp_extensions.views.player.custom.HlwPlayerView.8
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ((GSYVideoControlView) HlwPlayerView.this).mStartButton.setSelected(false);
                HlwPlayerView hlwPlayerView = HlwPlayerView.this;
                hlwPlayerView.setViewShowState(hlwPlayerView.rlAds, 8);
            }
        });
        this.tvRefresh.setOnClickListener(new View.OnClickListener() { // from class: com.gen.mh.webapp_extensions.views.player.custom.HlwPlayerView.9
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                HlwPlayerView hlwPlayerView = HlwPlayerView.this;
                PlayerStatesListener playerStatesListener = hlwPlayerView.mStatesListener;
                if (playerStatesListener != null) {
                    hlwPlayerView.useLastSeek = true;
                    playerStatesListener.onRefresh(hlwPlayerView.noNetworkCurrentPosition);
                }
            }
        });
        this.ivAds.setOnClickListener(new HOnClickListener() { // from class: com.gen.mh.webapp_extensions.views.player.custom.HlwPlayerView.10
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(View view) {
                HlwPlayerView.this.mStatesListener.onAdsCLick();
            }
        });
        this.ivOtherAds.setOnClickListener(new HOnClickListener() { // from class: com.gen.mh.webapp_extensions.views.player.custom.HlwPlayerView.11
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(View view) {
                HlwPlayerView.this.mStatesListener.onOtherAdsCLick();
            }
        });
        this.tvSpeed.setOnClickListener(new View.OnClickListener() { // from class: com.gen.mh.webapp_extensions.views.player.custom.HlwPlayerView.12
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                HlwPlayerView.this.mStatesListener.onSpeedClick();
            }
        });
        this.ivOtherAdsClose.setOnClickListener(new HOnClickListener() { // from class: com.gen.mh.webapp_extensions.views.player.custom.HlwPlayerView.13
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(View view) {
                HlwPlayerView.this.ivOtherAdsClose.setSelected(false);
                HlwPlayerView hlwPlayerView = HlwPlayerView.this;
                hlwPlayerView.setViewShowState(hlwPlayerView.rlOtherAds, 8);
            }
        });
        this.imgShare.setOnClickListener(new View.OnClickListener() { // from class: com.gen.mh.webapp_extensions.views.player.custom.HlwPlayerView.14
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                HlwPlayerView.this.mStatesListener.onShareClick();
            }
        });
        this.imgError.setOnClickListener(new View.OnClickListener() { // from class: com.gen.mh.webapp_extensions.views.player.custom.HlwPlayerView.15
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                HlwPlayerView.this.mStatesListener.onErrorClick();
            }
        });
        this.imgSetting.setOnClickListener(new View.OnClickListener() { // from class: com.gen.mh.webapp_extensions.views.player.custom.HlwPlayerView.16
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                HlwPlayerView.this.startSettingUI();
            }
        });
        this.layoutSkip.setOnClickListener(new View.OnClickListener() { // from class: com.gen.mh.webapp_extensions.views.player.custom.-$$Lambda$HlwPlayerView$xjBgIfPqqAhID9tSNd2aKdO2mYU
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HlwPlayerView.this.lambda$setupView$0$HlwPlayerView(view);
            }
        });
    }

    public /* synthetic */ void lambda$setupView$0$HlwPlayerView(View view) {
        this.layoutSkip.setVisibility(8);
        onAutoCompletion();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public void setViewShowState(View view, int i) {
        if (view != null) {
            boolean z = view.getVisibility() == i;
            super.setViewShowState(view, i);
            if (!z && !this.isMiniSize && getCurrentState() != 1 && getCurrentState() != 3) {
                int id = view.getId();
                if (id == R.id.layout_top) {
                    if (i == 0) {
                        this.mTopContainer.setAnimation(AnimationUtil.moveTop2Self(150));
                        ((TextView) this.titleLayout.findViewById(R.id.tv_video_network)).setText(NetworkUtils.getNetText());
                        return;
                    }
                    this.mTopContainer.setAnimation(AnimationUtil.moveSelf2Top(150));
                } else if (id != R.id.layout_bottom) {
                } else {
                    if (i == 0) {
                        this.mBottomContainer.setAnimation(AnimationUtil.moveBottom2Self(150));
                    } else {
                        this.mBottomContainer.setAnimation(AnimationUtil.moveSelf2Bottom(150));
                    }
                }
            }
        }
    }

    @Override // com.gen.mh.webapp_extensions.views.player.IPlayer
    public void speedOnClickBack() {
        startSpeedUI();
    }

    private void startSpeedUI() {
        hideAllWidget();
        CustomVideoSpeedPlayView customVideoSpeedPlayView = new CustomVideoSpeedPlayView(getActivityContext());
        customVideoSpeedPlayView.setPlayerDialogCallback(new CustomVideoSpeedPlayView.VideoSpeedPlayCallback() { // from class: com.gen.mh.webapp_extensions.views.player.custom.HlwPlayerView.17
            @Override // com.gen.mh.webapp_extensions.views.player.custom.CustomVideoSpeedPlayView.VideoSpeedPlayCallback
            public void speedPlay(float f, float f2, String str, int i) {
                HlwPlayerView.this.onVideoSpeedPlay(f, f2, str);
                HlwPlayerView.this.mStatesListener.onSpeedChange(i);
                HlwPlayerView.this.playerDialogFrameLayout.dismissView();
            }
        });
        this.playerDialogFrameLayout.addContentView(customVideoSpeedPlayView);
        this.playerDialogFrameLayout.setCallback(new CustomPlayerDialogFrameLayout.Callback() { // from class: com.gen.mh.webapp_extensions.views.player.custom.HlwPlayerView.18
            @Override // com.gen.mh.webapp_extensions.views.player.custom.CustomPlayerDialogFrameLayout.Callback
            public void showControlWidget() {
                HlwPlayerView.this.onClickUiToggle();
            }
        });
        this.playerDialogFrameLayout.setCanceledOnTouchOutside(true);
        this.playerDialogFrameLayout.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startSettingUI() {
        hideAllWidget();
        CustomVideoSettingView customVideoSettingView = new CustomVideoSettingView(getActivityContext(), this.videoInfo.isLike(), this.isLocalMode);
        customVideoSettingView.setPlayerDialogCallback(new CustomVideoSettingView.VideoSettingCallback() { // from class: com.gen.mh.webapp_extensions.views.player.custom.HlwPlayerView.19
            @Override // com.gen.mh.webapp_extensions.views.player.custom.CustomVideoSettingView.VideoSettingCallback
            public void onCollect(boolean z) {
                HlwPlayerView.this.mStatesListener.onCollectClick(z);
            }

            @Override // com.gen.mh.webapp_extensions.views.player.custom.CustomVideoSettingView.VideoSettingCallback
            public void onChangeSize(int i) {
                GSYVideoType.setShowType(i == 1 ? -4 : i == 2 ? 4 : 0);
                HlwPlayerView.this.changeTextureViewShowType();
                if (((GSYTextureRenderView) HlwPlayerView.this).mTextureView != null) {
                    ((GSYTextureRenderView) HlwPlayerView.this).mTextureView.requestLayout();
                }
            }
        });
        this.playerDialogFrameLayout.addContentView(customVideoSettingView);
        this.playerDialogFrameLayout.setCallback(new CustomPlayerDialogFrameLayout.Callback() { // from class: com.gen.mh.webapp_extensions.views.player.custom.HlwPlayerView.20
            @Override // com.gen.mh.webapp_extensions.views.player.custom.CustomPlayerDialogFrameLayout.Callback
            public void showControlWidget() {
                HlwPlayerView.this.onClickUiToggle();
            }
        });
        this.playerDialogFrameLayout.setCanceledOnTouchOutside(true);
        this.playerDialogFrameLayout.show();
    }

    public void resetCollectState(boolean z) {
        this.videoInfo.setLike(z);
        if (this.playerDialogFrameLayout.getContentView() != null && (this.playerDialogFrameLayout.getContentView() instanceof CustomVideoSettingView) && this.playerDialogFrameLayout.isShowing()) {
            ((CustomVideoSettingView) this.playerDialogFrameLayout.getContentView()).collectChange(z);
        }
    }

    @Override // com.gen.mh.webapp_extensions.views.player.IPlayer
    public void onVideoSpeedPlay(float f, float f2, String str) {
        super.onVideoSpeedPlay(f);
        this.tvSpeed.setText(str);
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public int getEnlargeImageRes() {
        return R.mipmap.play_ic_screen_full;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public int getShrinkImageRes() {
        return R.mipmap.icon_player_closefull;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public void lockTouchLogic() {
        if (this.mLockCurScreen) {
            this.mLockScreen.setImageResource(R.mipmap.playpage_ic_open);
            this.mLockCurScreen = false;
        } else {
            this.mLockScreen.setImageResource(R.mipmap.playpage_ic_locking);
            this.mLockCurScreen = true;
            hideAllWidget();
        }
        setLockLand(this.mLockCurScreen);
    }

    @Override // com.gen.mh.webapp_extensions.views.player.IPlayer
    public void setPreViewList(String str, List list, int i) {
        ((TextView) this.mPreviewLayout.findViewById(R.id.tv_preview_time)).setText(CommonUtil.stringForTime(i));
        PreviewUtils.startPreView(str, list, (ImageView) this.mPreviewLayout.findViewById(R.id.preview_image));
    }

    public void showPreViewFrame(SeekBar seekBar, int i) {
        float dimension = getResources().getDimension(R.dimen.seekbarEx);
        float width = ((seekBar.getWidth() - (dimension * 2.0f)) / 100.0f) * i;
        int duration = (i * getDuration()) / 100;
        int[] iArr = new int[2];
        seekBar.getLocationInWindow(iArr);
        float dimension2 = getResources().getDimension(isIfCurrentIsFullscreen() ? R.dimen.land_preview_with : R.dimen.preview_with);
        float f = ((iArr[0] + dimension) + width) - (dimension2 / 2.0f);
        PlayerStatesListener playerStatesListener = this.mStatesListener;
        if (playerStatesListener != null) {
            playerStatesListener.requestPreview(duration, getDuration());
        }
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.mPreviewLayout.getLayoutParams();
        if (f < iArr[0]) {
            f = iArr[0];
        }
        if (f > (iArr[0] + seekBar.getWidth()) - dimension2) {
            f = (iArr[0] + seekBar.getWidth()) - dimension2;
        }
        layoutParams.leftMargin = (int) f;
        this.mPreviewLayout.setLayoutParams(layoutParams);
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, android.widget.SeekBar.OnSeekBarChangeListener
    public void onStartTrackingTouch(SeekBar seekBar) {
        super.onStartTrackingTouch(seekBar);
        cancelDismissControlViewTimer();
        if (this.mStatesListener.isCanPreview()) {
            ImageView imageView = (ImageView) this.mPreviewLayout.findViewById(R.id.preview_image);
            float dimension = getResources().getDimension(R.dimen.preview_with);
            if (isIfCurrentIsFullscreen()) {
                dimension = getResources().getDimension(R.dimen.land_preview_with);
            }
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) imageView.getLayoutParams();
            layoutParams.width = (int) dimension;
            double d = layoutParams.width;
            Double.isNaN(d);
            layoutParams.height = (int) (d / 1.77d);
            imageView.setLayoutParams(layoutParams);
            this.mPreviewLayout.setVisibility(0);
            showMask(true);
            showPreViewFrame(seekBar, seekBar.getProgress());
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, android.widget.SeekBar.OnSeekBarChangeListener
    public void onStopTrackingTouch(SeekBar seekBar) {
        super.onStopTrackingTouch(seekBar);
        startDismissControlViewTimer();
        int progress = (seekBar.getProgress() * getDuration()) / 100;
        this.mCurrentTimeTextView.setText(CommonUtil.stringForTime(progress));
        this.startTime = progress;
        if (this.mStatesListener.isCanPreview()) {
            this.mPreviewLayout.setVisibility(8);
            showMask(false);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, android.widget.SeekBar.OnSeekBarChangeListener
    public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        super.onProgressChanged(seekBar, i, z);
        if (z && this.mStatesListener.isCanPreview()) {
            showPreViewFrame(seekBar, i);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:31:? A[RETURN, SYNTHETIC] */
    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void setProgressAndTime(int r3, int r4, int r5, int r6) {
        /*
            r2 = this;
            boolean r0 = r2.mChangePosition
            if (r0 == 0) goto L_0x0005
            return
        L_0x0005:
            super.setProgressAndTime(r3, r4, r5, r6)
            int r3 = r2.mCurrentState
            r4 = 7
            if (r3 == r4) goto L_0x005f
            if (r5 == r6) goto L_0x005f
            int r3 = r2.startTime
            int r3 = r5 - r3
            r4 = 1000(0x3e8, float:1.401E-42)
            if (r3 < r4) goto L_0x001e
            int r3 = r2.watchTime
            int r3 = r3 + r4
            r2.watchTime = r3
            r2.startTime = r5
        L_0x001e:
            boolean r3 = r2.isLocalMode
            r4 = 0
            if (r3 != 0) goto L_0x004c
            boolean r3 = r2.isMiniSize
            if (r3 != 0) goto L_0x004c
            long r5 = r2.showTime
            r0 = -1
            int r3 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r3 == 0) goto L_0x004c
            int r3 = r2.watchTime
            long r0 = (long) r3
            int r3 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r3 < 0) goto L_0x004c
            android.widget.ImageView r3 = r2.ivOtherAdsClose
            boolean r3 = r3.isSelected()
            if (r3 == 0) goto L_0x004c
            int r3 = r2.getCurrentState()
            r5 = 2
            if (r3 != r5) goto L_0x004c
            r3 = 1
            r2.isShowAds = r3
            r2.updateOtherAds(r4)
            goto L_0x0053
        L_0x004c:
            r2.isShowAds = r4
            r3 = 8
            r2.updateOtherAds(r3)
        L_0x0053:
            int r3 = r2.mCurrentState
            r4 = 6
            if (r3 != r4) goto L_0x005f
            android.widget.SeekBar r3 = r2.mProgressBar
            r4 = 100
            r3.setProgress(r4)
        L_0x005f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.gen.mh.webapp_extensions.views.player.custom.HlwPlayerView.setProgressAndTime(int, int, int, int):void");
    }

    public void seekTo() {
        int duration = getDuration();
        int currentPositionWhenPlaying = getCurrentPositionWhenPlaying() + 15000;
        if (currentPositionWhenPlaying < duration) {
            seekTo(currentPositionWhenPlaying);
        }
    }

    public void seekBack() {
        int currentPositionWhenPlaying = getCurrentPositionWhenPlaying() - 15000;
        if (currentPositionWhenPlaying >= 0) {
            seekTo(currentPositionWhenPlaying);
        }
    }

    public void showResolution() {
        CustomClarityChoiceView customClarityChoiceView = new CustomClarityChoiceView(this.mContext, this.resolutionPosition);
        customClarityChoiceView.setData(this.resourceList);
        customClarityChoiceView.setPlayerDialogCallback(new CustomClarityChoiceView.ClarityChoiceViewCallback() { // from class: com.gen.mh.webapp_extensions.views.player.custom.HlwPlayerView.22
            @Override // com.gen.mh.webapp_extensions.views.player.custom.CustomClarityChoiceView.ClarityChoiceViewCallback
            public void onChoiceClarity(int i) {
                ResourceEntity resourceEntity = HlwPlayerView.this.resourceList.get(i);
                if (resourceEntity.getResolution() == HlwPlayerView.this.resolutionPosition) {
                    return;
                }
                if (!StringUtils.isNotEmpty(resourceEntity.getUrl()) || resourceEntity.isCallback()) {
                    PlayerStatesListener playerStatesListener = HlwPlayerView.this.mStatesListener;
                    if (playerStatesListener != null) {
                        playerStatesListener.onClarityClick(resourceEntity);
                        return;
                    }
                    return;
                }
                HlwPlayerView.this.clarityOnClickBack(resourceEntity.getResolution());
            }
        });
        this.playerDialogFrameLayout.addContentView(customClarityChoiceView);
        this.playerDialogFrameLayout.hasNoTitle().setCanceledOnTouchOutside(true).show();
    }

    @Override // com.gen.mh.webapp_extensions.views.player.IPlayer
    public void clarityOnClickBack(int i) {
        if (this.playerDialogFrameLayout.getContentView() instanceof CustomClarityChoiceView) {
            this.playerDialogFrameLayout.dismissView();
        }
        if (this.mStatesListener != null) {
            this.resolutionPosition = i;
            if (getCurrentPositionWhenPlaying() != 0) {
                this.currentPosition = getCurrentPositionWhenPlaying();
            }
            onVideoReset();
            setUp(this.mStatesListener.provideResource(i), this.mCache, this.mCachePath, this.mTitle);
            setSeekOnStart(this.currentPosition);
            startPlayLogic();
            ResourceEntity resourceByResolution = ResolutionUtils.getResourceByResolution(this.resourceList, i);
            this.tvResolution.setText(resourceByResolution.getName());
            ToastUtils.showShort(String.format("已成功切换到%s", resourceByResolution.getName()));
            this.mStatesListener.onClarityChange(i);
        }
    }

    @Override // com.gen.mh.webapp_extensions.views.player.IPlayer
    public void onFullScreen() {
        int i = 0;
        this.isMiniSize = false;
        setViewShowState(this.mLockScreen, 0);
        setViewShowState(this.mFullscreenButton, 8);
        setViewShowState(this.ivLogo, 0);
        if (getCurrentState() != 5 || !this.mStartButton.isSelected()) {
            i = 8;
        }
        updateAdsState(i);
        if (this.ivOtherAdsClose.isSelected()) {
            updateOtherAds(this.rlAds.getVisibility());
        }
        getBackButton().setImageResource(R.drawable.video_back);
        this.ivBack.setImageResource(R.drawable.video_back);
        this.playerDialogFrameLayout.displayInScreenOrientation(true);
        showTopInfo(!this.verticalScreen);
    }

    @Override // com.shuyu.gsyvideoplayer.video.HVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoView, com.gen.mh.webapp_extensions.views.player.IPlayer
    public void release() {
        super.release();
        RelativeLayout relativeLayout = this.mThumbImageViewLayout;
        if (relativeLayout != null) {
            relativeLayout.removeAllViews();
        }
        RelativeLayout relativeLayout2 = this.rlAds;
        if (relativeLayout2 != null) {
            relativeLayout2.setVisibility(8);
        }
        VideoPhoneView videoPhoneView = this.videoPhoneView;
        if (videoPhoneView != null) {
            videoPhoneView.destroyView();
        }
    }

    @Override // com.gen.mh.webapp_extensions.views.player.IPlayer
    public void quiteFullScreen() {
        this.isMiniSize = false;
        setViewShowState(this.mFullscreenButton, 0);
        setViewShowState(this.ivLogo, 0);
        updateAdsState((getCurrentState() != 5 || !this.mStartButton.isSelected()) ? 8 : 0);
        if (this.ivOtherAdsClose.isSelected()) {
            updateOtherAds(this.rlOtherAds.getVisibility());
        }
        getBackButton().setImageResource(R.drawable.video_back);
        this.ivBack.setImageResource(R.drawable.video_back);
        setViewShowState(this.mLockScreen, 8);
        showTopInfo(false);
        this.mFullscreenButton.setImageResource(getEnlargeImageRes());
        this.playerDialogFrameLayout.displayInScreenOrientation(false);
        if (this.isNoVip || this.isNoNetWork) {
            setViewShowState(this.rlError, 0);
            setViewShowState(this.ivLogo, 8);
        }
    }

    public void showTopInfo(boolean z) {
        int i = 0;
        this.titleLayout.setVisibility(z ? 0 : 8);
        this.phoneInfoLayout.setVisibility(z ? 0 : 8);
        this.imgSetting.setVisibility((z || this.isLocalMode) ? 0 : 8);
        ImageView imageView = this.imgError;
        if (z || this.isLocalMode) {
            i = 8;
        }
        imageView.setVisibility(i);
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoView, com.gen.mh.webapp_extensions.views.player.IPlayer
    public void setIfCurrentIsFullscreen(boolean z) {
        super.setIfCurrentIsFullscreen(z);
        this.mFullscreenButton.setVisibility(z ? 8 : 0);
        int dpToPixel = (int) DeviceUtils.dpToPixel(getContext(), 30.0f);
        if (z) {
            getFullscreenButton().setImageResource(getShrinkImageRes());
            if (!this.verticalScreen) {
                this.rlLeft.setPadding(dpToPixel, 0, 0, 0);
                this.rlRight.setPadding(0, 0, dpToPixel, 0);
                return;
            }
            return;
        }
        getFullscreenButton().setImageResource(getEnlargeImageRes());
        this.rlLeft.setPadding(0, 0, 0, 0);
        this.rlRight.setPadding(0, 0, 0, 0);
    }

    @Override // com.gen.mh.webapp_extensions.views.player.IPlayer
    public void startClick(View.OnClickListener onClickListener) {
        getFullscreenButton().setOnClickListener(onClickListener);
    }

    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, com.gen.mh.webapp_extensions.views.player.IPlayer
    public void hideAllWidget() {
        super.hideAllWidget();
        setViewShowState(this.tvVolume, 4);
        if (this.isMiniSize) {
            setViewShowState(this.ivLogo, 8);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.HVideoPlayer, com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, com.gen.mh.webapp_extensions.views.player.IPlayer
    public void onClickUiToggle() {
        if (!this.isMiniSize) {
            super.onClickUiToggle();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer
    protected void updateStartImage() {
        View view = this.mStartButton;
        if (view instanceof ImageView) {
            ImageView imageView = (ImageView) view;
            if (this.mCurrentState == 2) {
                view.setSelected(true);
                updateAdsState(8);
                imageView.setImageResource(R.mipmap.icon_player_pause_big);
            } else {
                imageView.setImageResource(R.mipmap.icon_player_play_big);
                this.mStartButton.setSelected(false);
            }
        }
        PlayerStatesListener playerStatesListener = this.mStatesListener;
        if (playerStatesListener != null) {
            playerStatesListener.setStatus(this.mCurrentState);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public void clickStartIcon() {
        super.clickStartIcon();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public void changeUiToCompleteShow() {
        super.changeUiToCompleteShow();
        View view = this.mLoadingProgressBar;
        if (view instanceof PlayerLoadingView) {
            ((PlayerLoadingView) view).setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public void changeUiToPauseShow() {
        super.changeUiToPauseShow();
        View view = this.mLoadingProgressBar;
        if (view instanceof PlayerLoadingView) {
            ((PlayerLoadingView) view).setVisibility(8);
        }
        this.mStartButton.setSelected(true);
        if (!this.isMiniSize && this.playerState == 2) {
            updateAdsState(0);
        }
        this.playerState = getCurrentState();
        this.mThumbImageViewLayout.setOnClickListener(new View.OnClickListener() { // from class: com.gen.mh.webapp_extensions.views.player.custom.HlwPlayerView.23
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer
    public void changeUiToPauseClear() {
        super.changeUiToPauseClear();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public void changeUiToPlayingBufferingShow() {
        super.changeUiToPlayingBufferingShow();
        setViewShowState(this.tvVolume, 0);
        View view = this.mLoadingProgressBar;
        if (view instanceof PlayerLoadingView) {
            ((PlayerLoadingView) view).setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer
    public void changeUiToPlayingBufferingClear() {
        super.changeUiToPlayingBufferingClear();
        setViewShowState(this.tvVolume, 4);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public void changeUiToPlayingShow() {
        super.changeUiToPlayingShow();
        this.playerState = getCurrentState();
        setViewShowState(this.tvVolume, 0);
        if (this.isMiniSize) {
            hideAllWidget();
        }
        View view = this.mLoadingProgressBar;
        if (view instanceof PlayerLoadingView) {
            ((PlayerLoadingView) view).setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer
    public void changeUiToPlayingClear() {
        super.changeUiToPlayingClear();
        setViewShowState(this.tvVolume, 4);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    @SuppressLint({"MissingPermission"})
    public void setStateAndUi(int i) {
        RelativeLayout relativeLayout;
        super.setStateAndUi(i);
        if (i == 2 && (relativeLayout = this.mThumbImageViewLayout) != null) {
            relativeLayout.setVisibility(4);
        }
        if (this.isMiniSize) {
            hideAllWidget();
        }
        if ((getCurrentState() == 6 || getCurrentState() == 7) && !NetworkUtils.isConnected() && !this.isLocalMode) {
            onNoNetwork();
        }
    }

    public void setLastPosition(int i) {
        this.lastPosition = i;
    }

    @Override // com.gen.mh.webapp_extensions.views.player.IPlayer
    public int getCurPosition() {
        if (!isInPlayingState()) {
            return -1;
        }
        if (!this.hasHeaderAdPlay && getCurrentState() != 6) {
            return getCurrentPositionWhenPlaying();
        }
        return 0;
    }

    public void updateOtherAds(int i) {
        if (this.otherAdsModel) {
            if (i == 0) {
                if (this.ivOtherAds.getDrawable() == null) {
                    try {
                        SelectionSpec.getInstance().imageEngine.load(getContext(), this.ivOtherAds, this.otherAdsUrl);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
                PlayerAdsSizeLayoutUtils.onLayoutOtherAds(isIfCurrentIsFullscreen(), getContext(), this.rlOtherAds);
            }
            setViewShowState(this.rlOtherAds, i);
        }
    }

    public void updateAdsState(int i) {
        if (this.adModel) {
            if (i == 0) {
                if (this.rlOtherAds.getVisibility() == 0) {
                    updateOtherAds(8);
                }
                if (this.ivAds.getDrawable() == null) {
                    try {
                        SelectionSpec.getInstance().imageEngine.load(getContext(), this.ivAds, this.adsUrl);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
                PlayerAdsSizeLayoutUtils.onLayout(isIfCurrentIsFullscreen(), this.verticalScreen, getContext(), this.rlAds);
            } else if (this.isShowAds && getCurrentState() == 2) {
                updateOtherAds(0);
            }
            setViewShowState(this.rlAds, i);
        }
    }

    @Override // com.gen.mh.webapp_extensions.views.player.IPlayer
    public void setStatusListener(PlayerStatesListener playerStatesListener) {
        this.mStatesListener = playerStatesListener;
    }

    @Override // com.gen.mh.webapp_extensions.views.player.IPlayer
    public void setResolutions(List<ResourceEntity> list, String str, File file) {
        setResourcesList(list, str, file);
    }

    @Override // com.gen.mh.webapp_extensions.views.player.IPlayer
    public void toggleLock() {
        lockTouchLogic();
    }

    public int getPlayResolution() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i = 1;
        while (true) {
            if (i <= 4) {
                for (int i2 = 0; i2 < this.resourceList.size(); i2++) {
                    int resolution = this.resourceList.get(i2).getResolution();
                    if (resolution == i && StringUtils.isNotEmpty(this.resourceList.get(i2).getUrl())) {
                        int i3 = this.resolutionPosition;
                        if (resolution < i3) {
                            arrayList.add(Integer.valueOf(i));
                        } else if (resolution <= i3) {
                            return i3;
                        } else {
                            arrayList2.add(Integer.valueOf(i));
                        }
                    }
                }
                i++;
            } else if (!arrayList.isEmpty()) {
                this.resolutionPosition = ((Integer) arrayList.get(arrayList.size() - 1)).intValue();
                return this.resolutionPosition;
            } else if (!arrayList2.isEmpty()) {
                this.resolutionPosition = ((Integer) arrayList2.get(0)).intValue();
                return this.resolutionPosition;
            } else {
                if (!this.isLocalMode) {
                    ToastUtils.showShort("获取分辨率出错，请重试");
                }
                return 0;
            }
        }
    }

    public void setResourcesList(List<ResourceEntity> list, String str, File file) {
        int playResolution;
        setTitle(str);
        resetParams();
        this.resourceList = list;
        if (this.resourceList.size() > 0 && (playResolution = getPlayResolution()) != 0) {
            playUrl(this.mStatesListener.provideResource(playResolution), true, file);
            int i = 0;
            while (true) {
                if (i >= list.size()) {
                    break;
                } else if (list.get(i).getResolution() == playResolution) {
                    this.tvResolution.setText(list.get(i).getName());
                    break;
                } else {
                    i++;
                }
            }
            this.ivOtherAdsClose.setSelected(true);
            this.isNoVip = false;
            onNormal();
            this.tvResolution.setOnClickListener(new View.OnClickListener() { // from class: com.gen.mh.webapp_extensions.views.player.custom.HlwPlayerView.24
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    HlwPlayerView hlwPlayerView = HlwPlayerView.this;
                    if (hlwPlayerView.mStatesListener != null && !hlwPlayerView.isLocalMode) {
                        hlwPlayerView.showResolution();
                    }
                }
            });
        }
    }

    public void playUrl(String str, boolean z, File file) {
        if (!StringUtils.isNotEmpty(this.headerVodUrl) || this.lastPosition != 0) {
            setUp(str, z, file, "");
            startPlayLogic();
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.headerVodUrl);
        arrayList.add(str);
        setupTwoMovie(arrayList, z, file);
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, com.shuyu.gsyvideoplayer.video.base.GSYVideoView, com.gen.mh.webapp_extensions.views.player.IPlayer
    public boolean setUp(String str, boolean z, String str2) {
        this.ivOtherAdsClose.setSelected(true);
        return super.setUp(str, z, str2);
    }

    public void resetParams() {
        this.isNoVip = false;
        this.isNoNetWork = false;
        this.playerState = -1;
        onNormal();
        updateOtherAds(8);
        onVideoReset();
        showHeaderAdUI(true);
        GSYVideoType.setShowType(0);
        this.playerDialogFrameLayout.dismissView(false);
        this.isNoVolume = this.mAudioManager.getStreamVolume(3) == 0;
        this.isNeedRestSpeed = true;
        this.currentPosition = 0L;
        this.startTime = 0;
        this.watchTime = 0;
        this.isShowAds = false;
    }

    public void setTitle(String str) {
        TextView textView = (TextView) this.titleLayout.findViewById(R.id.tv_video_title);
        textView.setText(str);
        textView.setEllipsize(TextUtils.TruncateAt.MARQUEE);
        textView.setSingleLine(true);
        textView.setSelected(true);
    }

    public void onNoNetwork() {
        if (getCurrentPositionWhenPlaying() > 0) {
            this.noNetworkCurrentPosition = getCurrentPositionWhenPlaying();
        }
        if (!this.isLocalMode) {
            onVideoReset();
            this.isNoNetWork = true;
            setViewShowState(this.llNoVip, this.isNoVip ? 0 : 8);
            setViewShowState(this.llNoNetwork, 0);
            if (!this.isMiniSize) {
                setViewShowState(this.rlError, 0);
                setViewShowState(this.ivLogo, 8);
            }
        }
    }

    public void onNormal() {
        setViewShowState(this.llNoVip, 8);
        setViewShowState(this.llNoNetwork, 8);
        setViewShowState(this.rlError, 8);
        if (!this.isMiniSize) {
            setViewShowState(this.ivLogo, 0);
        }
    }

    public void jumpVip(View view) {
        PlayerStatesListener playerStatesListener = this.mStatesListener;
        if (playerStatesListener != null) {
            playerStatesListener.jumpToVip();
        }
    }

    @Override // com.gen.mh.webapp_extensions.views.player.IPlayer
    public void setAdsUrl(String str) {
        this.adModel = true;
        this.adsUrl = str;
        ((RoundCornerImageView) this.ivAds).setRadiusDp(6.0f);
        try {
            SelectionSpec.getInstance().imageEngine.load(this.mContext, this.ivAds, str);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.gen.mh.webapp_extensions.views.player.IPlayer
    public void setOtherAdsUrl(String str, long j) {
        this.otherAdsModel = true;
        this.otherAdsUrl = str;
        ((RoundCornerImageView) this.ivOtherAds).setRadiusDp(6.0f);
        try {
            SelectionSpec.getInstance().imageEngine.load(this.mContext, this.ivOtherAds, str);
            this.showTime = j * 1000;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void setVideoInfo(VideoInfo videoInfo) {
        this.videoInfo = videoInfo;
        this.mOpenPreView1 = (videoInfo.getPreviewBean().getpVideoAddr() == null || videoInfo.getPreviewBean().getpVideoAddr().getThumbnail() == null) ? false : true;
    }

    @Override // com.gen.mh.webapp_extensions.views.player.IPlayer
    public void setCollection(boolean z) {
        resetCollectState(z);
    }

    @Override // com.gen.mh.webapp_extensions.views.player.IPlayer
    public void setHeaderVodUrl(String str) {
        this.headerVodUrl = str;
    }

    public void setNotLoginDescVisible(boolean z) {
        this.tvNotLoginDesc.setVisibility(z ? 0 : 8);
    }

    public void showHeaderAdUI(boolean z) {
        this.layoutSkip.setVisibility(4);
        int i = 0;
        this.layoutProgress.setVisibility(!z ? 0 : 8);
        this.ivSeekBack.setVisibility(!z ? 0 : 8);
        this.ivSeekTo.setVisibility(!z ? 0 : 8);
        this.tvSpeed.setVisibility(!z ? 0 : 8);
        TextView textView = this.tvResolution;
        if (z) {
            i = 8;
        }
        textView.setVisibility(i);
    }
}
