package com.gen.mh.webapp_extensions.views.player.custom;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils.TruncateAt;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.RelativeLayout.LayoutParams;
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
import com.gen.mh.webapp_extensions.views.player.BasePlayerDialogView;
import com.gen.mh.webapp_extensions.views.player.IPlayer;
import com.gen.mh.webapp_extensions.views.player.PlayerControllerCallBack;
import com.gen.mh.webapp_extensions.views.player.PlayerLoadingView;
import com.gen.mh.webapp_extensions.views.player.custom.CustomClarityChoiceView.ClarityChoiceViewCallback;
import com.gen.mh.webapp_extensions.views.player.custom.CustomPlayerDialogFrameLayout.Callback;
import com.gen.mh.webapp_extensions.views.player.custom.CustomVideoSettingView.VideoSettingCallback;
import com.gen.mh.webapp_extensions.views.player.custom.CustomVideoSpeedPlayView.VideoSpeedPlayCallback;
import com.seven.movie.player.mvp.ui.widget.player.HVideoView;
import com.shuyu.gsyvideoplayer.listener.GSYVideoShotListener;
import com.shuyu.gsyvideoplayer.utils.CommonUtil;
import com.shuyu.gsyvideoplayer.utils.GSYVideoType;
import com.shuyu.gsyvideoplayer.video.HVideoPlayer;
import com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import timber.log.Timber;

public class HlwPlayerView extends HVideoPlayer implements IPlayer {
    public static int SEEK_MAX_TIME = 720000;
    boolean adModel = false;
    private String adsUrl;
    private RelativeLayout blackMask;
    long currentPosition = 0;
    private String headerVodUrl;
    private ImageView imgError;
    private ImageView imgSetting;
    private ImageView imgShare;
    boolean isLocalMode = false;
    private boolean isMiniSize = false;
    private boolean isNeedRestSpeed = false;
    private boolean isNoNetWork = false;
    private boolean isNoVip = false;
    private boolean isNoVolume = false;
    boolean isShowAds;
    private ImageView ivAds;
    private ImageView ivAdsClose;
    private ImageView ivBack;
    private ImageView ivLogo;
    private ImageView ivOtherAds;
    private ImageView ivOtherAdsClose;
    private ImageView ivSeekBack;
    private ImageView ivSeekTo;
    int lastPosition = 0;
    private LinearLayout layoutProgress;
    private LinearLayout layoutSkip;
    private LinearLayout llNoNetwork;
    private LinearLayout llNoVip;
    private LinearLayout llVideoFast;
    boolean lockProgress;
    private boolean mOpenPreView1 = false;
    RelativeLayout mPreviewLayout;
    protected PlayerStatesListener mStatesListener;
    long noNetworkCurrentPosition = 0;
    boolean otherAdsModel = false;
    private String otherAdsUrl;
    private LinearLayout phoneInfoLayout;
    private CustomPlayerDialogFrameLayout playerDialogFrameLayout;
    int playerState = -1;
    private int resolutionPosition = 1;
    List<ResourceEntity> resourceList;
    private RelativeLayout rlAds;
    private RelativeLayout rlError;
    private RelativeLayout rlLeft;
    private RelativeLayout rlOtherAds;
    private RelativeLayout rlRight;
    long showTime = -1;
    int startTime = 0;
    private LinearLayout titleLayout;
    private RelativeLayout topLayout;
    private TextView tvNotLoginDesc;
    private TextView tvPlayerNoVip;
    private TextView tvRefresh;
    private TextView tvResolution;
    private TextView tvSpeed;
    private ImageView tvVolume;
    boolean useLastSeek = false;
    boolean verticalScreen = true;
    VideoInfo videoInfo = new VideoInfo();
    private VideoPhoneView videoPhoneView;
    int watchTime = 0;

    public void changeTextureViewShowType() {
    }

    public float getVolume() {
        return 0.0f;
    }

    public boolean isPlaying() {
        return false;
    }

    public StandardGSYVideoPlayer provideView() {
        return this;
    }

    public void setControl(boolean z) {
    }

    public void setCover(String str) {
    }

    public void setLoopPlay(boolean z) {
    }

    public void setPlayerControllerCallBack(PlayerControllerCallBack playerControllerCallBack) {
    }

    public void setResolution(String str) {
    }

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
        String str = "";
        this.adsUrl = str;
        this.otherAdsUrl = str;
        this.isShowAds = false;
    }

    public int getLayoutId() {
        return R.layout.custom_view_video_player;
    }

    protected void init(Context context) {
        super.init(context);
        initView();
        setupView();
    }

    public void onPrepared() {
        super.onPrepared();
        Timber.tag(HVideoView.TAG).i("onPrepared", new Object[0]);
        setSeekMaxTime((float) SEEK_MAX_TIME);
        this.verticalScreen = getCurrentVideoHeight() > getCurrentVideoWidth();
        if (this.hasHeaderAdPlay) {
            this.layoutSkip.setVisibility(0);
            View view = this.layoutSkip;
            AnimationUtil.doAction(view, "translationX", (float) (-view.getWidth()), 0.0f, 500);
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

    public void onAutoCompletion() {
        if (this.hasHeaderAdPlay) {
            if (this.layoutSkip.getVisibility() == 0) {
                View view = this.layoutSkip;
                AnimationUtil.doAction(view, "translationX", 0.0f, (float) (-view.getWidth()), 500);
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

    public boolean getVerticalScreen() {
        return this.verticalScreen;
    }

    protected void changeUiToPreparingShow() {
        super.changeUiToPreparingShow();
        View view = this.mLoadingProgressBar;
        if (view != null && (view instanceof PlayerLoadingView)) {
            ((PlayerLoadingView) view).setVisibility(0);
        }
    }

    protected void touchSurfaceMoveFullLogic(float f, float f2) {
        super.touchSurfaceMoveFullLogic(f, f2);
        if (this.mIfCurrentIsFullscreen == null || this.mLockCurScreen != null) {
            this.mChangeVolume = false;
            this.mBrightness = false;
            if (this.lockProgress != null || this.mLockCurScreen != null) {
                this.mChangePosition = false;
            }
        }
    }

    public void showMask(boolean z) {
        this.blackMask.setVisibility(z ? false : true);
    }

    protected void showProgressDialog(float f, String str, int i, String str2, int i2) {
        if (this.mPreviewLayout.getVisibility() == null) {
            return;
        }
        if (i2 != 0) {
            showMask(Float.MIN_VALUE);
            this.llVideoFast.setVisibility(0);
            i = (i * 100) / i2;
            this.llVideoFast.findViewById(R.id.img_pre).setVisibility(8);
            TextView textView = (TextView) this.llVideoFast.findViewById(R.id.tv_video_fast_time);
            textView.setVisibility(0);
            ((SeekBar) this.llVideoFast.findViewById(R.id.fast_progress)).setProgress(i);
            textView.setText(str);
            this.mProgressBar.setProgress(i);
            this.mCurrentTimeTextView.setText(str);
        }
    }

    protected void dismissProgressDialog() {
        this.llVideoFast.setVisibility(8);
        showMask(false);
    }

    protected void showVolumeDialog(float f, int i) {
        showMask(Float.MIN_VALUE);
        this.llVideoFast.setVisibility(0);
        ImageView imageView = (ImageView) this.llVideoFast.findViewById(R.id.img_pre);
        imageView.setImageResource(R.mipmap.playpage_ic_volume_big);
        imageView.setVisibility(0);
        this.llVideoFast.findViewById(R.id.tv_video_fast_time).setVisibility(8);
        ((SeekBar) this.llVideoFast.findViewById(R.id.fast_progress)).setProgress(i);
    }

    protected void dismissVolumeDialog() {
        this.llVideoFast.setVisibility(8);
        showMask(false);
    }

    protected void showBrightnessDialog(float f) {
        showMask(true);
        this.llVideoFast.setVisibility(0);
        ImageView imageView = (ImageView) this.llVideoFast.findViewById(R.id.img_pre);
        imageView.setImageResource(R.mipmap.playpage_ic_luminance_big);
        imageView.setVisibility(0);
        this.llVideoFast.findViewById(R.id.tv_video_fast_time).setVisibility(8);
        ((SeekBar) this.llVideoFast.findViewById(R.id.fast_progress)).setProgress((int) (f * 100.0f));
    }

    protected void dismissBrightnessDialog() {
        this.llVideoFast.setVisibility(8);
        showMask(false);
    }

    public boolean getChangeProgress() {
        return this.mChangePosition;
    }

    protected void touchDoubleUp() {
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

    public void onVideoResume() {
        super.onVideoResume();
        Timber.tag(HVideoView.TAG).i("onVideoResume", new Object[0]);
    }

    public void setLogo(String str) {
        SelectionSpec.getInstance().imageEngine.load(this.mContext, this.ivLogo, str);
    }

    public void onVideoReset() {
        super.onVideoReset();
        Timber.tag(HVideoView.TAG).i("onVideoReset", new Object[0]);
    }

    public void onVideoPause() {
        super.onVideoPause();
        isLockLand();
        RelativeLayout relativeLayout = this.mThumbImageViewLayout;
        if (!(relativeLayout == null || this.isLocalMode || this.mTextureView == null || relativeLayout.getVisibility() != 4)) {
            setThumbImageView(new ImageView(getContext()));
            this.mThumbImageView.setClickable(false);
            this.mThumbImageViewLayout.setVisibility(0);
            this.mTextureView.taskShotPic(new GSYVideoShotListener() {
                public void getBitmap(Bitmap bitmap) {
                    if (bitmap != null) {
                        ((ImageView) HlwPlayerView.this.mThumbImageView).setImageBitmap(bitmap);
                    }
                }
            }, false);
        }
        Timber.tag(HVideoView.TAG).i("onVideoPause", new Object[0]);
    }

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
        this.mThumbImageViewLayout.setOnTouchListener(new HlwPlayerView$2(this));
        setDismissControlTime(5000);
        getBackButton().setImageResource(R.drawable.video_back);
        setNeedLockFull(true);
        getBackButton().setOnClickListener(new HlwPlayerView$3(this));
        this.ivSeekBack.setOnClickListener(new HOnClickListener() {
            public void onMultiClick(View view) {
                HlwPlayerView.this.seekBack();
            }
        });
        this.ivSeekTo.setOnClickListener(new HOnClickListener() {
            public void onMultiClick(View view) {
                HlwPlayerView.this.seekTo();
            }
        });
        this.tvPlayerNoVip.setOnClickListener(new HlwPlayerView$6(this));
        this.ivBack.setOnClickListener(new HlwPlayerView$7(this));
        this.ivAdsClose.setOnClickListener(new HlwPlayerView$8(this));
        this.tvRefresh.setOnClickListener(new HlwPlayerView$9(this));
        this.ivAds.setOnClickListener(new HOnClickListener() {
            public void onMultiClick(View view) {
                HlwPlayerView.this.mStatesListener.onAdsCLick();
            }
        });
        this.ivOtherAds.setOnClickListener(new HOnClickListener() {
            public void onMultiClick(View view) {
                HlwPlayerView.this.mStatesListener.onOtherAdsCLick();
            }
        });
        this.tvSpeed.setOnClickListener(new HlwPlayerView$12(this));
        this.ivOtherAdsClose.setOnClickListener(new HOnClickListener() {
            public void onMultiClick(View view) {
                HlwPlayerView.this.ivOtherAdsClose.setSelected(false);
                view = HlwPlayerView.this;
                view.setViewShowState(view.rlOtherAds, 8);
            }
        });
        this.imgShare.setOnClickListener(new HlwPlayerView$14(this));
        this.imgError.setOnClickListener(new HlwPlayerView$15(this));
        this.imgSetting.setOnClickListener(new HlwPlayerView$16(this));
        this.layoutSkip.setOnClickListener(new -$$Lambda$HlwPlayerView$xjBgIfPqqAhID9tSNd2aKdO2mYU(this));
    }

    public /* synthetic */ void lambda$setupView$0$HlwPlayerView(View view) {
        this.layoutSkip.setVisibility(8);
        onAutoCompletion();
    }

    protected void setViewShowState(View view, int i) {
        if (view != null) {
            Object obj = view.getVisibility() == i ? 1 : null;
            super.setViewShowState(view, i);
            if (!(obj != null || this.isMiniSize || getCurrentState() == 1)) {
                if (getCurrentState() != 3) {
                    view = view.getId();
                    if (view == R.id.layout_top) {
                        if (i == 0) {
                            this.mTopContainer.setAnimation(AnimationUtil.moveTop2Self(150));
                            ((TextView) this.titleLayout.findViewById(R.id.tv_video_network)).setText(NetworkUtils.getNetText());
                        } else {
                            this.mTopContainer.setAnimation(AnimationUtil.moveSelf2Top(150));
                        }
                    } else if (view == R.id.layout_bottom) {
                        if (i == 0) {
                            this.mBottomContainer.setAnimation(AnimationUtil.moveBottom2Self(150));
                        } else {
                            this.mBottomContainer.setAnimation(AnimationUtil.moveSelf2Bottom(150));
                        }
                    }
                }
            }
        }
    }

    public void speedOnClickBack() {
        startSpeedUI();
    }

    private void startSpeedUI() {
        hideAllWidget();
        BasePlayerDialogView customVideoSpeedPlayView = new CustomVideoSpeedPlayView(getActivityContext());
        customVideoSpeedPlayView.setPlayerDialogCallback(new VideoSpeedPlayCallback() {
            public void speedPlay(float f, float f2, String str, int i) {
                HlwPlayerView.this.onVideoSpeedPlay(f, f2, str);
                HlwPlayerView.this.mStatesListener.onSpeedChange(i);
                HlwPlayerView.this.playerDialogFrameLayout.dismissView();
            }
        });
        this.playerDialogFrameLayout.addContentView(customVideoSpeedPlayView);
        this.playerDialogFrameLayout.setCallback(new Callback() {
            public void showControlWidget() {
                HlwPlayerView.this.onClickUiToggle();
            }
        });
        this.playerDialogFrameLayout.setCanceledOnTouchOutside(true);
        this.playerDialogFrameLayout.show();
    }

    private void startSettingUI() {
        hideAllWidget();
        BasePlayerDialogView customVideoSettingView = new CustomVideoSettingView(getActivityContext(), this.videoInfo.isLike(), this.isLocalMode);
        customVideoSettingView.setPlayerDialogCallback(new VideoSettingCallback() {
            public void onCollect(boolean z) {
                HlwPlayerView.this.mStatesListener.onCollectClick(z);
            }

            public void onChangeSize(int i) {
                i = i == 1 ? -4 : i == 2 ? 4 : 0;
                GSYVideoType.setShowType(i);
                HlwPlayerView.this.changeTextureViewShowType();
                if (HlwPlayerView.this.mTextureView != 0) {
                    HlwPlayerView.this.mTextureView.requestLayout();
                }
            }
        });
        this.playerDialogFrameLayout.addContentView(customVideoSettingView);
        this.playerDialogFrameLayout.setCallback(new Callback() {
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

    public void onVideoSpeedPlay(float f, float f2, String str) {
        super.onVideoSpeedPlay(f);
        this.tvSpeed.setText(str);
    }

    public int getEnlargeImageRes() {
        return R.mipmap.play_ic_screen_full;
    }

    public int getShrinkImageRes() {
        return R.mipmap.icon_player_closefull;
    }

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

    public void setPreViewList(String str, List list, int i) {
        ImageView imageView = (ImageView) this.mPreviewLayout.findViewById(R.id.preview_image);
        ((TextView) this.mPreviewLayout.findViewById(R.id.tv_preview_time)).setText(CommonUtil.stringForTime(i));
        PreviewUtils.startPreView(str, list, imageView);
    }

    public void showPreViewFrame(SeekBar seekBar, int i) {
        float dimension = getResources().getDimension(R.dimen.seekbarEx);
        float width = ((((float) seekBar.getWidth()) - (dimension * 2.0f)) / 100.0f) * ((float) i);
        i = (i * getDuration()) / 100;
        int[] iArr = new int[2];
        seekBar.getLocationInWindow(iArr);
        float dimension2 = getResources().getDimension(isIfCurrentIsFullscreen() ? R.dimen.land_preview_with : R.dimen.preview_with);
        float f = ((((float) iArr[0]) + dimension) + width) - (dimension2 / 2.0f);
        PlayerStatesListener playerStatesListener = this.mStatesListener;
        if (playerStatesListener != null) {
            playerStatesListener.requestPreview(i, getDuration());
        }
        LayoutParams layoutParams = (LayoutParams) this.mPreviewLayout.getLayoutParams();
        if (f < ((float) iArr[0])) {
            f = (float) iArr[0];
        }
        if (f > ((float) (iArr[0] + seekBar.getWidth())) - dimension2) {
            f = ((float) (iArr[0] + seekBar.getWidth())) - dimension2;
        }
        layoutParams.leftMargin = (int) f;
        this.mPreviewLayout.setLayoutParams(layoutParams);
    }

    public void onStartTrackingTouch(SeekBar seekBar) {
        super.onStartTrackingTouch(seekBar);
        cancelDismissControlViewTimer();
        if (this.mStatesListener.isCanPreview()) {
            ImageView imageView = (ImageView) this.mPreviewLayout.findViewById(R.id.preview_image);
            float dimension = getResources().getDimension(R.dimen.preview_with);
            if (isIfCurrentIsFullscreen()) {
                dimension = getResources().getDimension(R.dimen.land_preview_with);
            }
            LayoutParams layoutParams = (LayoutParams) imageView.getLayoutParams();
            layoutParams.width = (int) dimension;
            double d = (double) layoutParams.width;
            Double.isNaN(d);
            layoutParams.height = (int) (d / 1.77d);
            imageView.setLayoutParams(layoutParams);
            this.mPreviewLayout.setVisibility(0);
            showMask(true);
            showPreViewFrame(seekBar, seekBar.getProgress());
        }
    }

    public void onStopTrackingTouch(SeekBar seekBar) {
        super.onStopTrackingTouch(seekBar);
        startDismissControlViewTimer();
        seekBar = (seekBar.getProgress() * getDuration()) / 100;
        this.mCurrentTimeTextView.setText(CommonUtil.stringForTime(seekBar));
        this.startTime = seekBar;
        if (this.mStatesListener.isCanPreview() != null) {
            this.mPreviewLayout.setVisibility(8);
            showMask(null);
        }
    }

    public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        super.onProgressChanged(seekBar, i, z);
        if (z && this.mStatesListener.isCanPreview()) {
            showPreViewFrame(seekBar, i);
        }
    }

    protected void setProgressAndTime(int i, int i2, int i3, int i4) {
        if (!this.mChangePosition) {
            super.setProgressAndTime(i, i2, i3, i4);
            if (!(this.mCurrentState == 7 || i3 == i4)) {
                if (i3 - this.startTime >= 1000) {
                    this.watchTime += 1000;
                    this.startTime = i3;
                }
                if (this.isLocalMode == 0 && this.isMiniSize == 0) {
                    i3 = this.showTime;
                    if (i3 != -1 && ((long) this.watchTime) >= i3 && this.ivOtherAdsClose.isSelected() != 0 && getCurrentState() == 2) {
                        this.isShowAds = true;
                        updateOtherAds(0);
                        if (this.mCurrentState == 6) {
                            this.mProgressBar.setProgress(100);
                        }
                    }
                }
                this.isShowAds = false;
                updateOtherAds(8);
                if (this.mCurrentState == 6) {
                    this.mProgressBar.setProgress(100);
                }
            }
        }
    }

    public void seekTo() {
        int currentPositionWhenPlaying = getCurrentPositionWhenPlaying() + 15000;
        if (currentPositionWhenPlaying < getDuration()) {
            seekTo((long) currentPositionWhenPlaying);
        }
    }

    public void seekBack() {
        int currentPositionWhenPlaying = getCurrentPositionWhenPlaying() - 15000;
        if (currentPositionWhenPlaying >= 0) {
            seekTo((long) currentPositionWhenPlaying);
        }
    }

    public void showResolution() {
        BasePlayerDialogView customClarityChoiceView = new CustomClarityChoiceView(this.mContext, this.resolutionPosition);
        customClarityChoiceView.setData(this.resourceList);
        customClarityChoiceView.setPlayerDialogCallback(new ClarityChoiceViewCallback() {
            public void onChoiceClarity(int i) {
                ResourceEntity resourceEntity = (ResourceEntity) HlwPlayerView.this.resourceList.get(i);
                if (resourceEntity.getResolution() != HlwPlayerView.this.resolutionPosition) {
                    if (!StringUtils.isNotEmpty(resourceEntity.getUrl()) || resourceEntity.isCallback()) {
                        PlayerStatesListener playerStatesListener = HlwPlayerView.this.mStatesListener;
                        if (playerStatesListener != null) {
                            playerStatesListener.onClarityClick(resourceEntity);
                        }
                    } else {
                        HlwPlayerView.this.clarityOnClickBack(resourceEntity.getResolution());
                    }
                }
            }
        });
        this.playerDialogFrameLayout.addContentView(customClarityChoiceView);
        this.playerDialogFrameLayout.hasNoTitle().setCanceledOnTouchOutside(true).show();
    }

    public void clarityOnClickBack(int i) {
        if (this.playerDialogFrameLayout.getContentView() instanceof CustomClarityChoiceView) {
            this.playerDialogFrameLayout.dismissView();
        }
        if (this.mStatesListener != null) {
            this.resolutionPosition = i;
            if (getCurrentPositionWhenPlaying() != 0) {
                this.currentPosition = (long) getCurrentPositionWhenPlaying();
            }
            onVideoReset();
            setUp(this.mStatesListener.provideResource(i), this.mCache, this.mCachePath, this.mTitle);
            setSeekOnStart(this.currentPosition);
            startPlayLogic();
            this.tvResolution.setText(ResolutionUtils.getResourceByResolution(this.resourceList, i).getName());
            ToastUtils.showShort(String.format("已成功切换到%s", new Object[]{r0.getName()}));
            this.mStatesListener.onClarityChange(i);
        }
    }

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
        showTopInfo(this.verticalScreen ^ true);
    }

    public void release() {
        super.release();
        RelativeLayout relativeLayout = this.mThumbImageViewLayout;
        if (relativeLayout != null) {
            relativeLayout.removeAllViews();
        }
        relativeLayout = this.rlAds;
        if (relativeLayout != null) {
            relativeLayout.setVisibility(8);
        }
        VideoPhoneView videoPhoneView = this.videoPhoneView;
        if (videoPhoneView != null) {
            videoPhoneView.destroyView();
        }
    }

    public void quiteFullScreen() {
        this.isMiniSize = false;
        setViewShowState(this.mFullscreenButton, 0);
        setViewShowState(this.ivLogo, 0);
        int i = (getCurrentState() == 5 && this.mStartButton.isSelected()) ? 0 : 8;
        updateAdsState(i);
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
        int i;
        int i2 = 0;
        this.titleLayout.setVisibility(z ? 0 : 8);
        this.phoneInfoLayout.setVisibility(z ? 0 : 8);
        ImageView imageView = this.imgSetting;
        if (!z) {
            if (!this.isLocalMode) {
                i = 8;
                imageView.setVisibility(i);
                imageView = this.imgError;
                if (z || this.isLocalMode) {
                    i2 = 8;
                }
                imageView.setVisibility(i2);
            }
        }
        i = 0;
        imageView.setVisibility(i);
        imageView = this.imgError;
        i2 = 8;
        imageView.setVisibility(i2);
    }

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

    public void startClick(OnClickListener onClickListener) {
        getFullscreenButton().setOnClickListener(onClickListener);
    }

    public void hideAllWidget() {
        super.hideAllWidget();
        setViewShowState(this.tvVolume, 4);
        if (this.isMiniSize) {
            setViewShowState(this.ivLogo, 8);
        }
    }

    public void onClickUiToggle() {
        if (!this.isMiniSize) {
            super.onClickUiToggle();
        }
    }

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

    public void clickStartIcon() {
        super.clickStartIcon();
    }

    protected void changeUiToCompleteShow() {
        super.changeUiToCompleteShow();
        View view = this.mLoadingProgressBar;
        if (view instanceof PlayerLoadingView) {
            ((PlayerLoadingView) view).setVisibility(8);
        }
    }

    protected void changeUiToPauseShow() {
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
        this.mThumbImageViewLayout.setOnClickListener(new HlwPlayerView$23(this));
    }

    protected void changeUiToPauseClear() {
        super.changeUiToPauseClear();
    }

    protected void changeUiToPlayingBufferingShow() {
        super.changeUiToPlayingBufferingShow();
        setViewShowState(this.tvVolume, 0);
        View view = this.mLoadingProgressBar;
        if (view instanceof PlayerLoadingView) {
            ((PlayerLoadingView) view).setVisibility(0);
        }
    }

    protected void changeUiToPlayingBufferingClear() {
        super.changeUiToPlayingBufferingClear();
        setViewShowState(this.tvVolume, 4);
    }

    protected void changeUiToPlayingShow() {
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

    protected void changeUiToPlayingClear() {
        super.changeUiToPlayingClear();
        setViewShowState(this.tvVolume, 4);
    }

    @SuppressLint({"MissingPermission"})
    protected void setStateAndUi(int i) {
        super.setStateAndUi(i);
        if (i == 2) {
            i = this.mThumbImageViewLayout;
            if (i != 0) {
                i.setVisibility(4);
            }
        }
        if (this.isMiniSize != 0) {
            hideAllWidget();
        }
        if ((getCurrentState() == 6 || getCurrentState() == 7) && NetworkUtils.isConnected() == 0 && this.isLocalMode == 0) {
            onNoNetwork();
        }
    }

    public void setLastPosition(int i) {
        this.lastPosition = i;
    }

    public int getCurPosition() {
        if (!isInPlayingState()) {
            return -1;
        }
        if (this.hasHeaderAdPlay || getCurrentState() == 6) {
            return 0;
        }
        return getCurrentPositionWhenPlaying();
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

    public void setStatusListener(PlayerStatesListener playerStatesListener) {
        this.mStatesListener = playerStatesListener;
    }

    public void setResolutions(List<ResourceEntity> list, String str, File file) {
        setResourcesList(list, str, file);
    }

    public void toggleLock() {
        lockTouchLogic();
    }

    public int getPlayResolution() {
        List arrayList = new ArrayList();
        List arrayList2 = new ArrayList();
        int i = 1;
        while (true) {
            int i2 = 0;
            if (i > 4) {
                break;
            }
            while (i2 < this.resourceList.size()) {
                int resolution = ((ResourceEntity) this.resourceList.get(i2)).getResolution();
                if (resolution == i && StringUtils.isNotEmpty(((ResourceEntity) this.resourceList.get(i2)).getUrl())) {
                    int i3 = this.resolutionPosition;
                    if (resolution < i3) {
                        arrayList.add(Integer.valueOf(i));
                    } else if (resolution <= i3) {
                        return i3;
                    } else {
                        arrayList2.add(Integer.valueOf(i));
                    }
                }
                i2++;
            }
            i++;
        }
        if (!arrayList.isEmpty()) {
            this.resolutionPosition = ((Integer) arrayList.get(arrayList.size() - 1)).intValue();
            return this.resolutionPosition;
        } else if (arrayList2.isEmpty()) {
            if (!this.isLocalMode) {
                ToastUtils.showShort("获取分辨率出错，请重试");
            }
            return 0;
        } else {
            this.resolutionPosition = ((Integer) arrayList2.get(0)).intValue();
            return this.resolutionPosition;
        }
    }

    public void setResourcesList(List<ResourceEntity> list, String str, File file) {
        setTitle(str);
        resetParams();
        this.resourceList = list;
        if (this.resourceList.size() > null) {
            str = getPlayResolution();
            if (str != null) {
                playUrl(this.mStatesListener.provideResource(str), true, file);
                for (int i = 0; i < list.size(); i++) {
                    if (((ResourceEntity) list.get(i)).getResolution() == str) {
                        this.tvResolution.setText(((ResourceEntity) list.get(i)).getName());
                        break;
                    }
                }
                this.ivOtherAdsClose.setSelected(true);
                this.isNoVip = null;
                onNormal();
                this.tvResolution.setOnClickListener(new HlwPlayerView$24(this));
            }
        }
    }

    public void playUrl(String str, boolean z, File file) {
        if (StringUtils.isNotEmpty(this.headerVodUrl) && this.lastPosition == 0) {
            List arrayList = new ArrayList();
            arrayList.add(this.headerVodUrl);
            arrayList.add(str);
            setupTwoMovie(arrayList, z, file);
            return;
        }
        setUp(str, z, file, "");
        startPlayLogic();
    }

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
        this.currentPosition = 0;
        this.startTime = 0;
        this.watchTime = 0;
        this.isShowAds = false;
    }

    public void setTitle(String str) {
        TextView textView = (TextView) this.titleLayout.findViewById(R.id.tv_video_title);
        textView.setText(str);
        textView.setEllipsize(TruncateAt.MARQUEE);
        textView.setSingleLine(true);
        textView.setSelected(true);
    }

    public void onNoNetwork() {
        if (getCurrentPositionWhenPlaying() > 0) {
            this.noNetworkCurrentPosition = (long) getCurrentPositionWhenPlaying();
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
        view = this.mStatesListener;
        if (view != null) {
            view.jumpToVip();
        }
    }

    public void setAdsUrl(String str) {
        this.adModel = true;
        this.adsUrl = str;
        ((RoundCornerImageView) this.ivAds).setRadiusDp(6.0f);
        try {
            SelectionSpec.getInstance().imageEngine.load(this.mContext, this.ivAds, str);
        } catch (String str2) {
            str2.printStackTrace();
        }
    }

    public void setOtherAdsUrl(String str, long j) {
        this.otherAdsModel = true;
        this.otherAdsUrl = str;
        ((RoundCornerImageView) this.ivOtherAds).setRadiusDp(6.0f);
        try {
            SelectionSpec.getInstance().imageEngine.load(this.mContext, this.ivOtherAds, str);
            this.showTime = j * 1000;
        } catch (String str2) {
            str2.printStackTrace();
        }
    }

    public void setVideoInfo(VideoInfo videoInfo) {
        this.videoInfo = videoInfo;
        videoInfo = (videoInfo.getPreviewBean().getpVideoAddr() == null || videoInfo.getPreviewBean().getpVideoAddr().getThumbnail() == null) ? null : true;
        this.mOpenPreView1 = videoInfo;
    }

    public void setCollection(boolean z) {
        resetCollectState(z);
    }

    public void setHeaderVodUrl(String str) {
        this.headerVodUrl = str;
    }

    public void setNotLoginDescVisible(boolean z) {
        this.tvNotLoginDesc.setVisibility(z ? false : true);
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
