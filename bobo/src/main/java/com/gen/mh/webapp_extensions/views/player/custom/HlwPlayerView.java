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
import com.shuyu.gsyvideoplayer.listener.GSYVideoShotListener;
import com.shuyu.gsyvideoplayer.utils.CommonUtil;
import com.shuyu.gsyvideoplayer.utils.GSYVideoType;
import com.shuyu.gsyvideoplayer.video.HVideoPlayer;
import com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import org.objectweb.asm.Opcodes;
import timber.log.Timber;

public class HlwPlayerView extends HVideoPlayer implements IPlayer {
    public static int SEEK_MAX_TIME = 720000;
    boolean adModel = false;
    private String adsUrl = "";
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
    boolean isShowAds = false;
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
    private String otherAdsUrl = "";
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

    @Override // com.gen.mh.webapp_extensions.views.player.IPlayer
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
    public void setLogo(String str) {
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

    @Override // com.gen.mh.webapp_extensions.views.player.IPlayer
    public /* bridge */ /* synthetic */ View getFullscreenButton() {
        return HlwPlayerView.super.getFullscreenButton();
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

    public int getLayoutId() {
        return R.layout.custom_view_video_player;
    }

    /* access modifiers changed from: protected */
    public void init(Context context) {
        HlwPlayerView.super.init(context);
        initView();
        setupView();
    }

    public void onPrepared() {
        HlwPlayerView.super.onPrepared();
        Timber.tag("HVideoView").i("onPrepared", new Object[0]);
        setSeekMaxTime((float) SEEK_MAX_TIME);
        this.verticalScreen = getCurrentVideoHeight() > getCurrentVideoWidth();
        if (this.hasHeaderAdPlay) {
            this.layoutSkip.setVisibility(0);
            LinearLayout linearLayout = this.layoutSkip;
            AnimationUtil.doAction(linearLayout, "translationX", (float) (-linearLayout.getWidth()), 0.0f, 500);
            return;
        }
        showHeaderAdUI(false);
        boolean z = this.isLocalMode;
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
                LinearLayout linearLayout = this.layoutSkip;
                AnimationUtil.doAction(linearLayout, "translationX", 0.0f, (float) (-linearLayout.getWidth()), 500);
            }
            HlwPlayerView.super.onAutoCompletion();
            return;
        }
        HlwPlayerView.super.onAutoCompletion();
        release();
        if (!this.isMiniSize) {
            setStateAndUi(6);
        }
    }

    @Override // com.gen.mh.webapp_extensions.views.player.IPlayer
    public boolean getVerticalScreen() {
        return this.verticalScreen;
    }

    /* access modifiers changed from: protected */
    public void changeUiToPreparingShow() {
        HlwPlayerView.super.changeUiToPreparingShow();
        if (this.mLoadingProgressBar != null && (this.mLoadingProgressBar instanceof PlayerLoadingView)) {
            ((PlayerLoadingView) this.mLoadingProgressBar).setVisibility(0);
        }
    }

    /* access modifiers changed from: protected */
    public void touchSurfaceMoveFullLogic(float f, float f2) {
        HlwPlayerView.super.touchSurfaceMoveFullLogic(f, f2);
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

    /* access modifiers changed from: protected */
    public void showProgressDialog(float f, String str, int i, String str2, int i2) {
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

    /* access modifiers changed from: protected */
    public void dismissProgressDialog() {
        this.llVideoFast.setVisibility(8);
        showMask(false);
    }

    /* access modifiers changed from: protected */
    public void showVolumeDialog(float f, int i) {
        showMask(true);
        this.llVideoFast.setVisibility(0);
        ImageView imageView = (ImageView) this.llVideoFast.findViewById(R.id.img_pre);
        imageView.setImageResource(R.mipmap.playpage_ic_volume_big);
        imageView.setVisibility(0);
        this.llVideoFast.findViewById(R.id.tv_video_fast_time).setVisibility(8);
        ((SeekBar) this.llVideoFast.findViewById(R.id.fast_progress)).setProgress(i);
    }

    /* access modifiers changed from: protected */
    public void dismissVolumeDialog() {
        this.llVideoFast.setVisibility(8);
        showMask(false);
    }

    /* access modifiers changed from: protected */
    public void showBrightnessDialog(float f) {
        showMask(true);
        this.llVideoFast.setVisibility(0);
        ImageView imageView = (ImageView) this.llVideoFast.findViewById(R.id.img_pre);
        imageView.setImageResource(R.mipmap.playpage_ic_luminance_big);
        imageView.setVisibility(0);
        this.llVideoFast.findViewById(R.id.tv_video_fast_time).setVisibility(8);
        ((SeekBar) this.llVideoFast.findViewById(R.id.fast_progress)).setProgress((int) (f * 100.0f));
    }

    /* access modifiers changed from: protected */
    public void dismissBrightnessDialog() {
        this.llVideoFast.setVisibility(8);
        showMask(false);
    }

    public boolean getChangeProgress() {
        return this.mChangePosition;
    }

    /* access modifiers changed from: protected */
    public void touchDoubleUp() {
        if (this.mStatesListener != null && !this.mLockCurScreen) {
            if (this.rlAds.getVisibility() == 0) {
                this.mStartButton.setSelected(false);
                setViewShowState(this.rlAds, 8);
            }
            if (this.mStatesListener.isCanPlay()) {
                HlwPlayerView.super.touchDoubleUp();
            }
        }
    }

    @Override // com.gen.mh.webapp_extensions.views.player.IPlayer
    public void onVideoResume() {
        HlwPlayerView.super.onVideoResume();
        Timber.tag("HVideoView").i("onVideoResume", new Object[0]);
    }

    @Override // com.gen.mh.webapp_extensions.views.player.IPlayer
    public void onVideoReset() {
        HlwPlayerView.super.onVideoReset();
        Timber.tag("HVideoView").i("onVideoReset", new Object[0]);
    }

    @Override // com.gen.mh.webapp_extensions.views.player.IPlayer
    public void onVideoPause() {
        HlwPlayerView.super.onVideoPause();
        isLockLand();
        if (this.mThumbImageViewLayout != null && !this.isLocalMode && this.mTextureView != null && this.mThumbImageViewLayout.getVisibility() == 4) {
            setThumbImageView(new ImageView(getContext()));
            this.mThumbImageView.setClickable(false);
            this.mThumbImageViewLayout.setVisibility(0);
            this.mTextureView.taskShotPic(new GSYVideoShotListener() {
                /* class com.gen.mh.webapp_extensions.views.player.custom.HlwPlayerView.AnonymousClass1 */

                public void getBitmap(Bitmap bitmap) {
                    if (bitmap != null) {
                        ((ImageView) HlwPlayerView.this.mThumbImageView).setImageBitmap(bitmap);
                    }
                }
            }, false);
        }
        Timber.tag("HVideoView").i("onVideoPause", new Object[0]);
    }

    public void onVideoSizeChanged() {
        HlwPlayerView.super.onVideoSizeChanged();
        Timber.tag("HVideoView").i("onVideoSizeChanged", new Object[0]);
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

    /* JADX DEBUG: Multi-variable search result rejected for r0v5, resolved type: android.widget.ImageView */
    /* JADX DEBUG: Multi-variable search result rejected for r0v6, resolved type: android.widget.ImageView */
    /* JADX DEBUG: Multi-variable search result rejected for r0v11, resolved type: android.widget.ImageView */
    /* JADX DEBUG: Multi-variable search result rejected for r0v12, resolved type: android.widget.ImageView */
    /* JADX DEBUG: Multi-variable search result rejected for r0v14, resolved type: android.widget.ImageView */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3, types: [android.view.View$OnClickListener, com.gen.mh.webapp_extensions.views.player.custom.HlwPlayerView$4] */
    /* JADX WARN: Type inference failed for: r1v4, types: [android.view.View$OnClickListener, com.gen.mh.webapp_extensions.views.player.custom.HlwPlayerView$5] */
    /* JADX WARN: Type inference failed for: r1v9, types: [com.gen.mh.webapp_extensions.views.player.custom.HlwPlayerView$10, android.view.View$OnClickListener] */
    /* JADX WARN: Type inference failed for: r1v10, types: [com.gen.mh.webapp_extensions.views.player.custom.HlwPlayerView$11, android.view.View$OnClickListener] */
    /* JADX WARN: Type inference failed for: r1v12, types: [com.gen.mh.webapp_extensions.views.player.custom.HlwPlayerView$13, android.view.View$OnClickListener] */
    /* JADX WARNING: Unknown variable types count: 5 */
    public void setupView() {
        this.mThumbImageViewLayout.setOnTouchListener(new View.OnTouchListener() {
            /* class com.gen.mh.webapp_extensions.views.player.custom.HlwPlayerView.AnonymousClass2 */

            public boolean onTouch(View view, MotionEvent motionEvent) {
                return HlwPlayerView.this.findViewById(R.id.surface_container).dispatchTouchEvent(motionEvent);
            }
        });
        setDismissControlTime(5000);
        getBackButton().setImageResource(R.drawable.video_back);
        setNeedLockFull(true);
        getBackButton().setOnClickListener(new View.OnClickListener() {
            /* class com.gen.mh.webapp_extensions.views.player.custom.HlwPlayerView.AnonymousClass3 */

            public void onClick(View view) {
                if (HlwPlayerView.this.mStatesListener != null) {
                    HlwPlayerView.this.mStatesListener.onBackClick(HlwPlayerView.this.isIfCurrentIsFullscreen(), HlwPlayerView.this.isLockLand());
                }
            }
        });
        this.ivSeekBack.setOnClickListener(new HOnClickListener() {
            /* class com.gen.mh.webapp_extensions.views.player.custom.HlwPlayerView.AnonymousClass4 */

            public void onMultiClick(View view) {
                HlwPlayerView.this.seekBack();
            }
        });
        this.ivSeekTo.setOnClickListener(new HOnClickListener() {
            /* class com.gen.mh.webapp_extensions.views.player.custom.HlwPlayerView.AnonymousClass5 */

            public void onMultiClick(View view) {
                HlwPlayerView.this.seekTo();
            }
        });
        this.tvPlayerNoVip.setOnClickListener(new View.OnClickListener() {
            /* class com.gen.mh.webapp_extensions.views.player.custom.HlwPlayerView.AnonymousClass6 */

            public void onClick(View view) {
                HlwPlayerView.this.jumpVip(view);
            }
        });
        this.ivBack.setOnClickListener(new View.OnClickListener() {
            /* class com.gen.mh.webapp_extensions.views.player.custom.HlwPlayerView.AnonymousClass7 */

            public void onClick(View view) {
                if (HlwPlayerView.this.mStatesListener != null) {
                    HlwPlayerView.this.mStatesListener.onBackClick(HlwPlayerView.this.isIfCurrentIsFullscreen(), HlwPlayerView.this.isLockLand());
                }
            }
        });
        this.ivAdsClose.setOnClickListener(new View.OnClickListener() {
            /* class com.gen.mh.webapp_extensions.views.player.custom.HlwPlayerView.AnonymousClass8 */

            public void onClick(View view) {
                HlwPlayerView.this.mStartButton.setSelected(false);
                HlwPlayerView hlwPlayerView = HlwPlayerView.this;
                hlwPlayerView.setViewShowState(hlwPlayerView.rlAds, 8);
            }
        });
        this.tvRefresh.setOnClickListener(new View.OnClickListener() {
            /* class com.gen.mh.webapp_extensions.views.player.custom.HlwPlayerView.AnonymousClass9 */

            public void onClick(View view) {
                if (HlwPlayerView.this.mStatesListener != null) {
                    HlwPlayerView hlwPlayerView = HlwPlayerView.this;
                    hlwPlayerView.useLastSeek = true;
                    hlwPlayerView.mStatesListener.onRefresh(HlwPlayerView.this.noNetworkCurrentPosition);
                }
            }
        });
        this.ivAds.setOnClickListener(new HOnClickListener() {
            /* class com.gen.mh.webapp_extensions.views.player.custom.HlwPlayerView.AnonymousClass10 */

            public void onMultiClick(View view) {
                HlwPlayerView.this.mStatesListener.onAdsCLick();
            }
        });
        this.ivOtherAds.setOnClickListener(new HOnClickListener() {
            /* class com.gen.mh.webapp_extensions.views.player.custom.HlwPlayerView.AnonymousClass11 */

            public void onMultiClick(View view) {
                HlwPlayerView.this.mStatesListener.onOtherAdsCLick();
            }
        });
        this.tvSpeed.setOnClickListener(new View.OnClickListener() {
            /* class com.gen.mh.webapp_extensions.views.player.custom.HlwPlayerView.AnonymousClass12 */

            public void onClick(View view) {
                HlwPlayerView.this.mStatesListener.onSpeedClick();
            }
        });
        this.ivOtherAdsClose.setOnClickListener(new HOnClickListener() {
            /* class com.gen.mh.webapp_extensions.views.player.custom.HlwPlayerView.AnonymousClass13 */

            public void onMultiClick(View view) {
                HlwPlayerView.this.ivOtherAdsClose.setSelected(false);
                HlwPlayerView hlwPlayerView = HlwPlayerView.this;
                hlwPlayerView.setViewShowState(hlwPlayerView.rlOtherAds, 8);
            }
        });
        this.imgShare.setOnClickListener(new View.OnClickListener() {
            /* class com.gen.mh.webapp_extensions.views.player.custom.HlwPlayerView.AnonymousClass14 */

            public void onClick(View view) {
                HlwPlayerView.this.mStatesListener.onShareClick();
            }
        });
        this.imgError.setOnClickListener(new View.OnClickListener() {
            /* class com.gen.mh.webapp_extensions.views.player.custom.HlwPlayerView.AnonymousClass15 */

            public void onClick(View view) {
                HlwPlayerView.this.mStatesListener.onErrorClick();
            }
        });
        this.imgSetting.setOnClickListener(new View.OnClickListener() {
            /* class com.gen.mh.webapp_extensions.views.player.custom.HlwPlayerView.AnonymousClass16 */

            public void onClick(View view) {
                HlwPlayerView.this.startSettingUI();
            }
        });
        this.layoutSkip.setOnClickListener(new View.OnClickListener() {
            /* class com.gen.mh.webapp_extensions.views.player.custom.$$Lambda$HlwPlayerView$xjBgIfPqqAhID9tSNd2aKdO2mYU */

            public final void onClick(View view) {
                HlwPlayerView.this.lambda$setupView$0$HlwPlayerView(view);
            }
        });
    }

    public /* synthetic */ void lambda$setupView$0$HlwPlayerView(View view) {
        this.layoutSkip.setVisibility(8);
        onAutoCompletion();
    }

    /* access modifiers changed from: protected */
    public void setViewShowState(View view, int i) {
        if (view != null) {
            boolean z = view.getVisibility() == i;
            HlwPlayerView.super.setViewShowState(view, i);
            if (!z && !this.isMiniSize && getCurrentState() != 1 && getCurrentState() != 3) {
                int id = view.getId();
                if (id == R.id.layout_top) {
                    if (i == 0) {
                        this.mTopContainer.setAnimation(AnimationUtil.moveTop2Self(Opcodes.FCMPG));
                        ((TextView) this.titleLayout.findViewById(R.id.tv_video_network)).setText(NetworkUtils.getNetText());
                        return;
                    }
                    this.mTopContainer.setAnimation(AnimationUtil.moveSelf2Top(Opcodes.FCMPG));
                } else if (id != R.id.layout_bottom) {
                } else {
                    if (i == 0) {
                        this.mBottomContainer.setAnimation(AnimationUtil.moveBottom2Self(Opcodes.FCMPG));
                    } else {
                        this.mBottomContainer.setAnimation(AnimationUtil.moveSelf2Bottom(Opcodes.FCMPG));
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
        customVideoSpeedPlayView.setPlayerDialogCallback(new CustomVideoSpeedPlayView.VideoSpeedPlayCallback() {
            /* class com.gen.mh.webapp_extensions.views.player.custom.HlwPlayerView.AnonymousClass17 */

            @Override // com.gen.mh.webapp_extensions.views.player.custom.CustomVideoSpeedPlayView.VideoSpeedPlayCallback
            public void speedPlay(float f, float f2, String str, int i) {
                HlwPlayerView.this.onVideoSpeedPlay(f, f2, str);
                HlwPlayerView.this.mStatesListener.onSpeedChange(i);
                HlwPlayerView.this.playerDialogFrameLayout.dismissView();
            }
        });
        this.playerDialogFrameLayout.addContentView(customVideoSpeedPlayView);
        this.playerDialogFrameLayout.setCallback(new CustomPlayerDialogFrameLayout.Callback() {
            /* class com.gen.mh.webapp_extensions.views.player.custom.HlwPlayerView.AnonymousClass18 */

            @Override // com.gen.mh.webapp_extensions.views.player.custom.CustomPlayerDialogFrameLayout.Callback
            public void showControlWidget() {
                HlwPlayerView.this.onClickUiToggle();
            }
        });
        this.playerDialogFrameLayout.setCanceledOnTouchOutside(true);
        this.playerDialogFrameLayout.show();
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void startSettingUI() {
        hideAllWidget();
        CustomVideoSettingView customVideoSettingView = new CustomVideoSettingView(getActivityContext(), this.videoInfo.isLike(), this.isLocalMode);
        customVideoSettingView.setPlayerDialogCallback(new CustomVideoSettingView.VideoSettingCallback() {
            /* class com.gen.mh.webapp_extensions.views.player.custom.HlwPlayerView.AnonymousClass19 */

            @Override // com.gen.mh.webapp_extensions.views.player.custom.CustomVideoSettingView.VideoSettingCallback
            public void onCollect(boolean z) {
                HlwPlayerView.this.mStatesListener.onCollectClick(z);
            }

            @Override // com.gen.mh.webapp_extensions.views.player.custom.CustomVideoSettingView.VideoSettingCallback
            public void onChangeSize(int i) {
                GSYVideoType.setShowType(i == 1 ? -4 : i == 2 ? 4 : 0);
                HlwPlayerView.this.changeTextureViewShowType();
                if (HlwPlayerView.this.mTextureView != null) {
                    HlwPlayerView.this.mTextureView.requestLayout();
                }
            }
        });
        this.playerDialogFrameLayout.addContentView(customVideoSettingView);
        this.playerDialogFrameLayout.setCallback(new CustomPlayerDialogFrameLayout.Callback() {
            /* class com.gen.mh.webapp_extensions.views.player.custom.HlwPlayerView.AnonymousClass20 */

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
        HlwPlayerView.super.onVideoSpeedPlay(f);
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

    @Override // com.gen.mh.webapp_extensions.views.player.IPlayer
    public void setPreViewList(String str, List list, int i) {
        ((TextView) this.mPreviewLayout.findViewById(R.id.tv_preview_time)).setText(CommonUtil.stringForTime(i));
        PreviewUtils.startPreView(str, list, (ImageView) this.mPreviewLayout.findViewById(R.id.preview_image));
    }

    public void showPreViewFrame(SeekBar seekBar, int i) {
        float dimension = getResources().getDimension(R.dimen.seekbarEx);
        float width = ((((float) seekBar.getWidth()) - (dimension * 2.0f)) / 100.0f) * ((float) i);
        int duration = (i * getDuration()) / 100;
        int[] iArr = new int[2];
        seekBar.getLocationInWindow(iArr);
        float dimension2 = getResources().getDimension(isIfCurrentIsFullscreen() ? R.dimen.land_preview_with : R.dimen.preview_with);
        float f = ((((float) iArr[0]) + dimension) + width) - (dimension2 / 2.0f);
        PlayerStatesListener playerStatesListener = this.mStatesListener;
        if (playerStatesListener != null) {
            playerStatesListener.requestPreview(duration, getDuration());
        }
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.mPreviewLayout.getLayoutParams();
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
        HlwPlayerView.super.onStartTrackingTouch(seekBar);
        cancelDismissControlViewTimer();
        if (this.mStatesListener.isCanPreview()) {
            ImageView imageView = (ImageView) this.mPreviewLayout.findViewById(R.id.preview_image);
            float dimension = getResources().getDimension(R.dimen.preview_with);
            if (isIfCurrentIsFullscreen()) {
                dimension = getResources().getDimension(R.dimen.land_preview_with);
            }
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) imageView.getLayoutParams();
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
        HlwPlayerView.super.onStopTrackingTouch(seekBar);
        startDismissControlViewTimer();
        int progress = (seekBar.getProgress() * getDuration()) / 100;
        this.mCurrentTimeTextView.setText(CommonUtil.stringForTime(progress));
        this.startTime = progress;
        if (this.mStatesListener.isCanPreview()) {
            this.mPreviewLayout.setVisibility(8);
            showMask(false);
        }
    }

    public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        HlwPlayerView.super.onProgressChanged(seekBar, i, z);
        if (z && this.mStatesListener.isCanPreview()) {
            showPreViewFrame(seekBar, i);
        }
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x0058  */
    /* JADX WARNING: Removed duplicated region for block: B:29:? A[RETURN, SYNTHETIC] */
    public void setProgressAndTime(int i, int i2, int i3, int i4) {
        if (!this.mChangePosition) {
            HlwPlayerView.super.setProgressAndTime(i, i2, i3, i4);
            if (this.mCurrentState != 7 && i3 != i4) {
                if (i3 - this.startTime >= 1000) {
                    this.watchTime += 1000;
                    this.startTime = i3;
                }
                if (!this.isLocalMode && !this.isMiniSize) {
                    long j = this.showTime;
                    if (j != -1 && ((long) this.watchTime) >= j && this.ivOtherAdsClose.isSelected() && getCurrentState() == 2) {
                        this.isShowAds = true;
                        updateOtherAds(0);
                        if (this.mCurrentState != 6) {
                            this.mProgressBar.setProgress(100);
                            return;
                        }
                        return;
                    }
                }
                this.isShowAds = false;
                updateOtherAds(8);
                if (this.mCurrentState != 6) {
                }
            }
        }
    }

    public void seekTo() {
        int duration = getDuration();
        int currentPositionWhenPlaying = getCurrentPositionWhenPlaying() + 15000;
        if (currentPositionWhenPlaying < duration) {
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
        CustomClarityChoiceView customClarityChoiceView = new CustomClarityChoiceView(this.mContext, this.resolutionPosition);
        customClarityChoiceView.setData(this.resourceList);
        customClarityChoiceView.setPlayerDialogCallback(new CustomClarityChoiceView.ClarityChoiceViewCallback() {
            /* class com.gen.mh.webapp_extensions.views.player.custom.HlwPlayerView.AnonymousClass22 */

            @Override // com.gen.mh.webapp_extensions.views.player.custom.CustomClarityChoiceView.ClarityChoiceViewCallback
            public void onChoiceClarity(int i) {
                ResourceEntity resourceEntity = HlwPlayerView.this.resourceList.get(i);
                if (resourceEntity.getResolution() == HlwPlayerView.this.resolutionPosition) {
                    return;
                }
                if (StringUtils.isNotEmpty(resourceEntity.getUrl()) && !resourceEntity.isCallback()) {
                    HlwPlayerView.this.clarityOnClickBack(resourceEntity.getResolution());
                } else if (HlwPlayerView.this.mStatesListener != null) {
                    HlwPlayerView.this.mStatesListener.onClarityClick(resourceEntity);
                }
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
                this.currentPosition = (long) getCurrentPositionWhenPlaying();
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

    @Override // com.gen.mh.webapp_extensions.views.player.IPlayer
    public void release() {
        HlwPlayerView.super.release();
        if (this.mThumbImageViewLayout != null) {
            this.mThumbImageViewLayout.removeAllViews();
        }
        RelativeLayout relativeLayout = this.rlAds;
        if (relativeLayout != null) {
            relativeLayout.setVisibility(8);
        }
        VideoPhoneView videoPhoneView2 = this.videoPhoneView;
        if (videoPhoneView2 != null) {
            videoPhoneView2.destroyView();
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

    @Override // com.gen.mh.webapp_extensions.views.player.IPlayer
    public void setIfCurrentIsFullscreen(boolean z) {
        HlwPlayerView.super.setIfCurrentIsFullscreen(z);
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

    @Override // com.gen.mh.webapp_extensions.views.player.IPlayer
    public void hideAllWidget() {
        HlwPlayerView.super.hideAllWidget();
        setViewShowState(this.tvVolume, 4);
        if (this.isMiniSize) {
            setViewShowState(this.ivLogo, 8);
        }
    }

    @Override // com.gen.mh.webapp_extensions.views.player.IPlayer
    public void onClickUiToggle() {
        if (!this.isMiniSize) {
            HlwPlayerView.super.onClickUiToggle();
        }
    }

    /* access modifiers changed from: protected */
    public void updateStartImage() {
        if (this.mStartButton instanceof ImageView) {
            ImageView imageView = (ImageView) this.mStartButton;
            if (this.mCurrentState == 2) {
                this.mStartButton.setSelected(true);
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
        HlwPlayerView.super.clickStartIcon();
    }

    /* access modifiers changed from: protected */
    public void changeUiToCompleteShow() {
        HlwPlayerView.super.changeUiToCompleteShow();
        if (this.mLoadingProgressBar instanceof PlayerLoadingView) {
            ((PlayerLoadingView) this.mLoadingProgressBar).setVisibility(8);
        }
    }

    /* access modifiers changed from: protected */
    public void changeUiToPauseShow() {
        HlwPlayerView.super.changeUiToPauseShow();
        if (this.mLoadingProgressBar instanceof PlayerLoadingView) {
            ((PlayerLoadingView) this.mLoadingProgressBar).setVisibility(8);
        }
        this.mStartButton.setSelected(true);
        if (!this.isMiniSize && this.playerState == 2) {
            updateAdsState(0);
        }
        this.playerState = getCurrentState();
        this.mThumbImageViewLayout.setOnClickListener(new View.OnClickListener() {
            /* class com.gen.mh.webapp_extensions.views.player.custom.HlwPlayerView.AnonymousClass23 */

            public void onClick(View view) {
            }
        });
    }

    /* access modifiers changed from: protected */
    public void changeUiToPauseClear() {
        HlwPlayerView.super.changeUiToPauseClear();
    }

    /* access modifiers changed from: protected */
    public void changeUiToPlayingBufferingShow() {
        HlwPlayerView.super.changeUiToPlayingBufferingShow();
        setViewShowState(this.tvVolume, 0);
        if (this.mLoadingProgressBar instanceof PlayerLoadingView) {
            ((PlayerLoadingView) this.mLoadingProgressBar).setVisibility(0);
        }
    }

    /* access modifiers changed from: protected */
    public void changeUiToPlayingBufferingClear() {
        HlwPlayerView.super.changeUiToPlayingBufferingClear();
        setViewShowState(this.tvVolume, 4);
    }

    /* access modifiers changed from: protected */
    public void changeUiToPlayingShow() {
        HlwPlayerView.super.changeUiToPlayingShow();
        this.playerState = getCurrentState();
        setViewShowState(this.tvVolume, 0);
        if (this.isMiniSize) {
            hideAllWidget();
        }
        if (this.mLoadingProgressBar instanceof PlayerLoadingView) {
            ((PlayerLoadingView) this.mLoadingProgressBar).setVisibility(8);
        }
    }

    /* access modifiers changed from: protected */
    public void changeUiToPlayingClear() {
        HlwPlayerView.super.changeUiToPlayingClear();
        setViewShowState(this.tvVolume, 4);
    }

    /* access modifiers changed from: protected */
    @SuppressLint({"MissingPermission"})
    public void setStateAndUi(int i) {
        HlwPlayerView.super.setStateAndUi(i);
        if (i == 2 && this.mThumbImageViewLayout != null) {
            this.mThumbImageViewLayout.setVisibility(4);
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
            this.tvResolution.setOnClickListener(new View.OnClickListener() {
                /* class com.gen.mh.webapp_extensions.views.player.custom.HlwPlayerView.AnonymousClass24 */

                public void onClick(View view) {
                    if (HlwPlayerView.this.mStatesListener != null && !HlwPlayerView.this.isLocalMode) {
                        HlwPlayerView.this.showResolution();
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

    @Override // com.gen.mh.webapp_extensions.views.player.IPlayer
    public boolean setUp(String str, boolean z, String str2) {
        this.ivOtherAdsClose.setSelected(true);
        return HlwPlayerView.super.setUp(str, z, str2);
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
        textView.setEllipsize(TextUtils.TruncateAt.MARQUEE);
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

    public void setVideoInfo(VideoInfo videoInfo2) {
        this.videoInfo = videoInfo2;
        this.mOpenPreView1 = (videoInfo2.getPreviewBean().getpVideoAddr() == null || videoInfo2.getPreviewBean().getpVideoAddr().getThumbnail() == null) ? false : true;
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
