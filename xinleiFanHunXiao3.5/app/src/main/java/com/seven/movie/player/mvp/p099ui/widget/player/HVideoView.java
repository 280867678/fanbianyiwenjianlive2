package com.seven.movie.player.mvp.p099ui.widget.player;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Handler;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import android.view.animation.Animation;
import android.view.animation.TranslateAnimation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import com.airbnb.lottie.LottieAnimationView;
import com.common.use.delayclick.HOnClickListener;
import com.common.use.util.ArrayUtils;
import com.common.use.util.NetworkUtils;
import com.common.use.util.StringUtils;
import com.common.use.util.ToastUtils;
import com.flyco.roundview.RoundLinearLayout;
import com.gyf.immersionbar.ImmersionBar;
import com.jess.arms.integration.AppManager;
import com.jess.arms.utils.ArmsUtils;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.common.data.ChannelInfoMgr;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commonres.image.HImageConfig;
import com.seven.movie.commonres.loading.LoadingView;
import com.seven.movie.commonres.view.VideoPhoneView;
import com.seven.movie.commonres.widget.BatteryView;
import com.seven.movie.commonres.widget.dialog.JumpDialog;
import com.seven.movie.commonres.widget.dialog.LoginDialog;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonsdk.utils.Utils;
import com.seven.movie.commonservice.cache.entity.SessionBrand;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.operation.service.OperationManager;
import com.seven.movie.commonservice.p069ad.bean.IpfsMapBean;
import com.seven.movie.commonservice.p069ad.bean.PVideoDetail;
import com.seven.movie.commonservice.p069ad.bean.ResourceEntity;
import com.seven.movie.commonservice.p069ad.bean.VideoType;
import com.seven.movie.player.C5255R;
import com.seven.movie.player.mvp.model.VideoInfo;
import com.seven.movie.player.mvp.p099ui.widget.ClarityChoiceView;
import com.seven.movie.player.mvp.p099ui.widget.PlayerDialogFrameLayout;
import com.seven.movie.player.mvp.p099ui.widget.PlayerUserLineView;
import com.seven.movie.player.mvp.p099ui.widget.TipTopCommonView;
import com.seven.movie.player.mvp.p099ui.widget.VideoSettingView;
import com.seven.movie.player.mvp.p099ui.widget.VideoSpeedPlayView;
import com.seven.movie.player.mvp.p099ui.widget.listener.ChangeUserNetLine;
import com.seven.movie.player.mvp.p099ui.widget.listener.PlayerStatesListener;
import com.seven.movie.player.mvp.p099ui.widget.log.RecordPlayerLog;
import com.seven.movie.player.mvp.presenter.ClingDeviceCtl;
import com.seven.movie.player.mvp.uitls.AnimationUtil;
import com.seven.movie.player.mvp.uitls.PlayerAdsSizeLayoutUtils;
import com.seven.movie.player.mvp.uitls.PreviewUtils;
import com.shuyu.gsyvideoplayer.GSYVideoManager;
import com.shuyu.gsyvideoplayer.listener.GSYVideoShotListener;
import com.shuyu.gsyvideoplayer.utils.CommonUtil;
import com.shuyu.gsyvideoplayer.utils.GSYVideoType;
import com.shuyu.gsyvideoplayer.video.HVideoPlayer;
import com.shuyu.gsyvideoplayer.video.base.GSYTextureRenderView;
import com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView;
import com.shuyu.gsyvideoplayer.video.base.GSYVideoView;
import com.video.ipfs.IPFSManager;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.simple.eventbus.EventBus;
import org.simple.eventbus.Subscriber;
import timber.log.Timber;

/* renamed from: com.seven.movie.player.mvp.ui.widget.player.HVideoView */
/* loaded from: classes.dex */
public class HVideoView extends HVideoPlayer implements IPlayerLifeController {
    public static final int PLAY_COMPLETE = 2;
    public static final int PLAY_START = 1;
    public static int SEEK_MAX_TIME = 720000;
    public static final String TAG = "HVideoView";
    private RelativeLayout blackMask;
    public FrameLayout flClingCastContainer;
    PVideoDetail.HeaderVodInfo headerVodInfo;
    public ImageView imgClingTV;
    private ImageView imgError;
    protected ImageView imgSetting;
    private ImageView imgShare;
    protected ImageView imgUserLine;
    private IpfsMapBean ipfsMapBean;
    private ImageView ivAds;
    private ImageView ivAdsClose;
    public ImageView ivBack;
    protected ImageView ivCover;
    private ImageView ivLogo;
    private ImageView ivOtherAds;
    private ImageView ivOtherAdsClose;
    protected ImageView ivSeekBack;
    protected ImageView ivSeekTo;
    protected JumpDialog jumpDialog;
    private LottieAnimationView lavLongTouchSpeedPlay;
    public RelativeLayout layoutMain;
    private LinearLayout layoutProgress;
    private LinearLayout layoutSkip;
    public LinearLayout llNoNetwork;
    private LinearLayout llNoVip;
    private LinearLayout llVideoFast;
    boolean lockProgress;
    protected LoginDialog loginDialog;
    public ClingDeviceCtl mClingDeviceCtl;
    RelativeLayout mPreviewLayout;
    public PlayerStatesListener mStatesListener;
    private VideoPhoneView mVideoPhoneView;
    protected int mainVideoRotate;
    private LinearLayout phoneInfoLayout;
    public PlayerDialogFrameLayout playerDialogFrameLayout;
    int ringerMode;
    protected RelativeLayout rlAds;
    public RelativeLayout rlError;
    private RelativeLayout rlLeft;
    private RelativeLayout rlOtherAds;
    private RelativeLayout rlRight;
    private RoundLinearLayout rllLongTouchContainer;
    private TextView textError;
    private LinearLayout titleLayout;
    private RelativeLayout topLayout;
    private TextView tvNotLoginDesc;
    private TextView tvPlayerNoVip;
    public TextView tvRefresh;
    protected TextView tvResolution;
    protected TextView tvSpeed;
    private TextView tvTextShare;
    private ImageView tvVolume;
    boolean verticalFullInLandMode;
    private PVideoDetail videoDetail;
    protected boolean isMiniSize = false;
    public List<ResourceEntity> resourceList = new ArrayList();
    private int resolutionPosition = 1;
    private boolean isNoVolume = false;
    protected boolean isNoVip = false;
    protected boolean isNoNetWork = false;
    protected boolean isNoResolution = false;
    boolean adModel = true;
    boolean otherAdsModel = true;
    int lastPosition = 0;
    boolean useLastSeek = false;
    protected boolean isLocalMode = false;
    private boolean isNeedRestSpeed = false;
    long currentPosition = 0;
    long showTime = -1;
    VideoInfo videoInfo = new VideoInfo();
    protected boolean mOpenPreView = false;
    boolean verticalScreen = false;
    boolean isShowAds = false;
    boolean isShowPauseAd = true;
    boolean isPaused = false;
    protected boolean isNormal = false;
    public Handler viewHandler = new Handler();
    private List<Runnable> viewRunnableQueue = new ArrayList();
    int startTime = 0;
    int watchTime = 0;
    int playerState = -1;
    protected LinearLayout topTipContainer;
    TopTipShowRunnable topTipShowRunnable = new TopTipShowRunnable(this.topTipContainer);

    public void initReadyPlay(String str, String str2, String str3) {
    }

    public void playSuccess() {
    }

    @Override // com.seven.movie.player.mvp.p099ui.widget.player.IPlayerLifeController
    public void refreshData(List<ResourceEntity> list, int i) {
    }

    public void setNextVisible(boolean z) {
    }

    public void tvCheckNext(boolean z) {
    }

    public boolean isNoVip() {
        return this.isNoVip;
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

    public HVideoView(Context context, Boolean bool) {
        super(context, bool);
    }

    public HVideoView(Context context) {
        super(context);
    }

    public HVideoView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    public int getLayoutId() {
        return C5255R.C5262layout.view_video_player;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.HVideoPlayer, com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    public void init(Context context) {
        super.init(context);
        initView();
        setupView();
        EventBus.getDefault().register(this);
    }

    @Override // com.shuyu.gsyvideoplayer.video.HVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, com.shuyu.gsyvideoplayer.video.base.GSYVideoView, com.shuyu.gsyvideoplayer.listener.GSYMediaPlayerListener
    @SuppressLint({"SourceLockedOrientationActivity"})
    public void onPrepared() {
        int i;
        if (this.hasHeaderAdPlay) {
            this.mainVideoRotate = this.mRotate;
            this.mRotate = 0;
        } else {
            this.mRotate = this.mainVideoRotate;
            if (this.mRotate != 0) {
                GSYVideoType.setShowType(4);
            } else {
                GSYVideoType.setShowType(0);
            }
        }
        super.onPrepared();
        this.mOpenPreView = (this.videoInfo.getPreviewBean() == null || this.videoInfo.getPreviewBean().getpVideoAddr() == null || this.videoInfo.getPreviewBean().getpVideoAddr().getThumbnail() == null) ? false : true;
        int i2 = this.mRotate;
        if (i2 == 90 || i2 == 270) {
            this.verticalScreen = getCurrentVideoWidth() > getCurrentVideoHeight();
        } else {
            this.verticalScreen = getCurrentVideoHeight() > getCurrentVideoWidth();
        }
        Timber.Tree tag = Timber.tag(TAG);
        tag.mo18i("onPrepared mRotate:" + this.mRotate + ", width:" + getCurrentVideoWidth() + ",height:" + getCurrentVideoHeight() + ",isIfCurrentIsFullscreen:" + isIfCurrentIsFullscreen() + ",verticalScreen:" + this.verticalScreen + ",isNormal:" + this.isNormal, new Object[0]);
        if (this.hasHeaderAdPlay) {
            this.layoutSkip.setVisibility(0);
            LinearLayout linearLayout = this.layoutSkip;
            AnimationUtil.doAction(linearLayout, "translationX", -linearLayout.getWidth(), 0.0f, 500);
            return;
        }
        this.layoutSkip.setVisibility(8);
        showHeaderAdUI(false);
        if (this.isLocalMode) {
            if (this.verticalScreen || (i = this.mRotate) == 90 || i == 270) {
                AppManager.getAppManager().getTopActivity().setRequestedOrientation(1);
            } else {
                AppManager.getAppManager().getTopActivity().setRequestedOrientation(6);
                setIfCurrentIsFullscreen(true);
            }
        }
        if (isIfCurrentIsFullscreen() && this.verticalScreen && !this.isNormal) {
            Timber.tag(TAG).mo18i("onPrepared portrait full", new Object[0]);
            this.verticalFullInLandMode = AppManager.getAppManager().getTopActivity().getRequestedOrientation() == 0;
            if (this.mLockCurScreen) {
                lockTouchLogic();
            }
            AppManager.getAppManager().getTopActivity().setRequestedOrientation(1);
        }
        if (this.isNeedRestSpeed) {
            this.isNeedRestSpeed = false;
            onVideoSpeedPlay(1.0f, 0.0f, "倍速");
            VideoSpeedPlayView.videoPlaySpeedType = 2;
        }
        PlayerStatesListener playerStatesListener = this.mStatesListener;
        if (playerStatesListener != null) {
            playerStatesListener.onPrepared(getDuration());
        }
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
        setStateAndUi(6);
        PlayerStatesListener playerStatesListener = this.mStatesListener;
        if (playerStatesListener != null) {
            playerStatesListener.autoComplete();
        }
        recordPlayLog();
    }

    @Override // com.shuyu.gsyvideoplayer.video.HVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, com.shuyu.gsyvideoplayer.video.base.GSYVideoView, com.shuyu.gsyvideoplayer.listener.GSYMediaPlayerListener
    public void onCompletion() {
        super.onCompletion();
        setStateAndUi(6);
        recordPlayLog();
    }

    private void recordPlayLog() {
        if (this.mStatesListener != null && GSYVideoManager.instance().playRecord().getPlayDuration() != 0 && this.mStatesListener.getMyPlayLog() != null && this.mStatesListener.getVideoMyDetail() != null && !this.mStatesListener.getVideoMyDetail().isPaidVideo()) {
            OperationManager.getInstance().recordPlayLog(this.mStatesListener.getMyPlayLog());
        }
    }

    public boolean getVerticalScreen() {
        return this.verticalScreen && !this.verticalFullInLandMode;
    }

    public int getResolutionPosition() {
        return this.resolutionPosition;
    }

    public void setResolutionPosition(int i) {
        this.resolutionPosition = i;
    }

    public void setHeaderVodInfo(PVideoDetail.HeaderVodInfo headerVodInfo) {
        this.headerVodInfo = headerVodInfo;
    }

    public void playUrl(String str, boolean z, File file) {
        IPFSManager.getInstance().addMovie(getMovieLabel(), str);
        if (this.headerVodInfo == null || this.lastPosition != 0) {
            setUp(str, z, file, this.mTitle);
            startPlayLogic();
            playSuccess();
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(SessionManager.getDefault().getVideoHost(this.headerVodInfo.getVodHeaderUrl()));
        arrayList.add(str);
        setupTwoMovie(arrayList, z, file);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    public void prepareVideo() {
        if (StringUtils.isEmpty(this.mUrl)) {
            this.mPlayerErrorInfo = "n:10，p:10";
            changeUiToError();
            return;
        }
        super.prepareVideo();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public void changeUiToPreparingShow() {
        super.changeUiToPreparingShow();
        View view = this.mLoadingProgressBar;
        if (view != null && (view instanceof LoadingView)) {
            ((LoadingView) view).startLoading();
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

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public void showProgressDialog(float f, String str, int i, String str2, int i2) {
        if (this.mPreviewLayout.getVisibility() != 0 && i2 != 0) {
            showMask(true);
            this.llVideoFast.setVisibility(0);
            int i3 = (i * 100) / i2;
            this.llVideoFast.findViewById(C5255R.C5260id.img_pre).setVisibility(8);
            TextView textView = (TextView) this.llVideoFast.findViewById(C5255R.C5260id.tv_video_fast_time);
            textView.setVisibility(0);
            ((SeekBar) this.llVideoFast.findViewById(C5255R.C5260id.fast_progress)).setProgress(i3);
            textView.setText(str);
            this.mProgressBar.setProgress(i3);
            this.mCurrentTimeTextView.setText(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public void dismissProgressDialog() {
        this.llVideoFast.setVisibility(8);
        showMask(false);
    }

    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    protected void showVolumeDialog(float f, int i) {
        showMask(true);
        this.llVideoFast.setVisibility(0);
        ImageView imageView = (ImageView) this.llVideoFast.findViewById(C5255R.C5260id.img_pre);
        imageView.setImageResource(C5255R.mipmap.player_ic_volume_big);
        imageView.setVisibility(0);
        this.llVideoFast.findViewById(C5255R.C5260id.tv_video_fast_time).setVisibility(8);
        ((SeekBar) this.llVideoFast.findViewById(C5255R.C5260id.fast_progress)).setProgress(i);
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
        ImageView imageView = (ImageView) this.llVideoFast.findViewById(C5255R.C5260id.img_pre);
        imageView.setImageResource(C5255R.mipmap.player_ic_luminance_big);
        imageView.setVisibility(0);
        this.llVideoFast.findViewById(C5255R.C5260id.tv_video_fast_time).setVisibility(8);
        ((SeekBar) this.llVideoFast.findViewById(C5255R.C5260id.fast_progress)).setProgress((int) (f * 100.0f));
    }

    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    protected void dismissBrightnessDialog() {
        this.llVideoFast.setVisibility(8);
        showMask(false);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public void showLongTouchDialog() {
        super.showLongTouchDialog();
        this.rllLongTouchContainer.setVisibility(0);
        this.lavLongTouchSpeedPlay.playAnimation();
        onVideoSpeedPlay(4.0f);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public void dismissLongTouchDialog() {
        super.dismissLongTouchDialog();
        this.rllLongTouchContainer.setVisibility(8);
        this.lavLongTouchSpeedPlay.cancelAnimation();
        if (this.mCurrentState == 2) {
            onVideoSpeedPlay(VideoSpeedPlayView.getVideoSpeed());
        }
    }

    public boolean getChangeProgress() {
        return this.mChangePosition;
    }

    public void lockProgressChange(boolean z) {
        this.lockProgress = z;
    }

    @Override // com.shuyu.gsyvideoplayer.video.HVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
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

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoView, com.shuyu.gsyvideoplayer.listener.GSYMediaPlayerListener, com.gen.p031mh.webapp_extensions.views.player.IPlayer
    public void onVideoResume() {
        super.onVideoResume();
        Timber.tag(TAG).mo18i("onVideoResume", new Object[0]);
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoView, com.shuyu.gsyvideoplayer.listener.GSYMediaPlayerListener
    public void onVideoResume(boolean z) {
        LoginDialog loginDialog = this.loginDialog;
        if (loginDialog != null && loginDialog.isShowing()) {
            this.loginDialog.dismiss();
        }
        super.onVideoResume(z);
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoView, com.gen.p031mh.webapp_extensions.views.player.IPlayer
    public void onVideoReset() {
        super.onVideoReset();
        Timber.tag(TAG).mo18i("onVideoReset", new Object[0]);
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoView, com.shuyu.gsyvideoplayer.listener.GSYMediaPlayerListener, com.gen.p031mh.webapp_extensions.views.player.IPlayer
    public void onVideoPause() {
        super.onVideoPause();
        isLockLand();
        RelativeLayout relativeLayout = this.mThumbImageViewLayout;
        if (relativeLayout != null && !this.isLocalMode && this.mTextureView != null && relativeLayout.getVisibility() == 4) {
            setThumbImageView(new ImageView(getContext()));
            this.mThumbImageView.setClickable(false);
            this.mThumbImageViewLayout.setVisibility(0);
            this.mTextureView.taskShotPic(new GSYVideoShotListener() { // from class: com.seven.movie.player.mvp.ui.widget.player.HVideoView.1
                @Override // com.shuyu.gsyvideoplayer.listener.GSYVideoShotListener
                public void getBitmap(Bitmap bitmap) {
                    if (bitmap != null) {
                        ((ImageView) ((GSYVideoControlView) HVideoView.this).mThumbImageView).setImageBitmap(bitmap);
                    }
                }
            }, false);
        }
        Timber.tag(TAG).mo18i("onVideoPause", new Object[0]);
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoView, com.shuyu.gsyvideoplayer.listener.GSYMediaPlayerListener
    public void onVideoSizeChanged() {
        super.onVideoSizeChanged();
        Timber.tag(TAG).mo18i("onVideoSizeChanged", new Object[0]);
    }

    @Override // com.seven.movie.player.mvp.p099ui.widget.player.IPlayerLifeController
    public void initView() {
        this.layoutMain = (RelativeLayout) findViewById(C5255R.C5260id.layout_main);
        this.tvVolume = (ImageView) findViewById(C5255R.C5260id.tv_player_volume);
        this.ivSeekTo = (ImageView) findViewById(C5255R.C5260id.iv_player_seek_to);
        this.ivSeekBack = (ImageView) findViewById(C5255R.C5260id.iv_player_seek_back);
        this.ivLogo = (ImageView) findViewById(C5255R.C5260id.iv_play_logo);
        this.tvResolution = (TextView) findViewById(C5255R.C5260id.tv_player_resolution);
        this.rlError = (RelativeLayout) findViewById(C5255R.C5260id.rl_error);
        this.llNoVip = (LinearLayout) findViewById(C5255R.C5260id.ll_no_vip);
        this.tvPlayerNoVip = (TextView) findViewById(C5255R.C5260id.tv_player_no_vip);
        this.tvTextShare = (TextView) findViewById(C5255R.C5260id.text_share);
        this.tvNotLoginDesc = (TextView) findViewById(C5255R.C5260id.tv_login_desc);
        this.llNoNetwork = (LinearLayout) findViewById(C5255R.C5260id.ll_no_network);
        this.textError = (TextView) findViewById(C5255R.C5260id.text_error);
        this.ivBack = (ImageView) findViewById(C5255R.C5260id.iv_back);
        this.rlAds = (RelativeLayout) findViewById(C5255R.C5260id.rl_ads);
        this.ivAds = (ImageView) findViewById(C5255R.C5260id.iv_ads);
        this.ivAdsClose = (ImageView) findViewById(C5255R.C5260id.iv_ads_close);
        this.tvRefresh = (TextView) findViewById(C5255R.C5260id.tv_player_no_network);
        this.tvSpeed = (TextView) findViewById(C5255R.C5260id.tv_player_speed);
        this.playerDialogFrameLayout = (PlayerDialogFrameLayout) findViewById(C5255R.C5260id.player_dialog_container);
        this.flClingCastContainer = (FrameLayout) findViewById(C5255R.C5260id.fl_cling_cast_container);
        this.topTipContainer = (LinearLayout) findViewById(C5255R.C5260id.layout_top_tip_container);
        this.rlOtherAds = (RelativeLayout) findViewById(C5255R.C5260id.rl_other_ads);
        this.ivOtherAds = (ImageView) findViewById(C5255R.C5260id.iv_other_ads);
        this.ivOtherAdsClose = (ImageView) findViewById(C5255R.C5260id.iv_ads_other_close);
        this.rlLeft = (RelativeLayout) findViewById(C5255R.C5260id.rl_left_container);
        this.rlRight = (RelativeLayout) findViewById(C5255R.C5260id.rl_right_container);
        this.llVideoFast = (LinearLayout) findViewById(C5255R.C5260id.ll_video_fast);
        this.layoutSkip = (LinearLayout) findViewById(C5255R.C5260id.layout_skip);
        this.blackMask = (RelativeLayout) findViewById(C5255R.C5260id.black_mask);
        this.topLayout = (RelativeLayout) findViewById(C5255R.C5260id.top_layout);
        this.titleLayout = (LinearLayout) findViewById(C5255R.C5260id.title_layout);
        this.imgShare = (ImageView) findViewById(C5255R.C5260id.img_share);
        this.imgClingTV = (ImageView) findViewById(C5255R.C5260id.img_cling_tv);
        this.imgError = (ImageView) findViewById(C5255R.C5260id.img_error);
        this.imgUserLine = (ImageView) findViewById(C5255R.C5260id.img_user_line);
        this.imgSetting = (ImageView) findViewById(C5255R.C5260id.img_setting);
        this.phoneInfoLayout = (LinearLayout) findViewById(C5255R.C5260id.ll_player_video_phone_info);
        this.mVideoPhoneView = new VideoPhoneView((BatteryView) this.phoneInfoLayout.findViewById(C5255R.C5260id.bv_player_video_battery), (TextView) this.phoneInfoLayout.findViewById(C5255R.C5260id.tv_player_video_time), this.mContext);
        this.mVideoPhoneView.startTimerGetInfo();
        this.mPreviewLayout = (RelativeLayout) findViewById(C5255R.C5260id.preview_layout);
        this.layoutProgress = (LinearLayout) findViewById(C5255R.C5260id.layout_progress);
        this.rllLongTouchContainer = (RoundLinearLayout) findViewById(C5255R.C5260id.rll_video_player_long_touch_container);
        this.lavLongTouchSpeedPlay = (LottieAnimationView) findViewById(C5255R.C5260id.lav_video_player_long_touch);
    }

    public /* synthetic */ boolean lambda$setupView$0$HVideoView(View view, MotionEvent motionEvent) {
        return findViewById(C5255R.C5260id.surface_container).dispatchTouchEvent(motionEvent);
    }

    @Override // com.seven.movie.player.mvp.p099ui.widget.player.IPlayerLifeController
    public void setupView() {
        this.mThumbImageViewLayout.setOnTouchListener(new View.OnTouchListener() { // from class: com.seven.movie.player.mvp.ui.widget.player.-$$Lambda$HVideoView$MDHpS_XlUi2xP80bHohEU-SOoxQ
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return HVideoView.this.lambda$setupView$0$HVideoView(view, motionEvent);
            }
        });
        setDismissControlTime(5000);
        setNeedLockFull(true);
        getBackButton().setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.player.mvp.ui.widget.player.-$$Lambda$HVideoView$yPZb5zZsG3hzcmR7M_nwGla2zQQ
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HVideoView.this.lambda$setupView$1$HVideoView(view);
            }
        });
        this.ivSeekBack.setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.player.mvp.ui.widget.player.HVideoView.2
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(View view) {
                HVideoView.this.seekBack();
            }
        });
        this.ivSeekTo.setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.player.mvp.ui.widget.player.HVideoView.3
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(View view) {
                HVideoView.this.seekTo();
            }
        });
        this.tvVolume.setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.player.mvp.ui.widget.player.-$$Lambda$HVideoView$T2XZ2nsQs_X4V9uikdrnpNxNNYo
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HVideoView.this.lambda$setupView$2$HVideoView(view);
            }
        });
        this.tvPlayerNoVip.setOnClickListener($$Lambda$HVideoView$gCAIOqn04rwkGtGklEGHfAe7SCg.INSTANCE);
        this.tvTextShare.setVisibility(ChannelInfoMgr.getPaySwitch() ? 0 : 8);
        this.tvTextShare.setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.player.mvp.ui.widget.player.-$$Lambda$HVideoView$0kaHIXUnepxKt-Lmq7WZRyzPkr4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HVideoView.this.lambda$setupView$4$HVideoView(view);
            }
        });
        this.ivBack.setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.player.mvp.ui.widget.player.-$$Lambda$HVideoView$1j6PEJrtSxVAH_3IKHmKU3ZTWdI
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HVideoView.this.lambda$setupView$5$HVideoView(view);
            }
        });
        this.ivAdsClose.setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.player.mvp.ui.widget.player.-$$Lambda$HVideoView$hqQOXC0kMcIU6pn7kT3P2WlnVJQ
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HVideoView.this.lambda$setupView$6$HVideoView(view);
            }
        });
        this.tvRefresh.setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.player.mvp.ui.widget.player.-$$Lambda$HVideoView$rdqW_mILo3UrSJ5M5c92pOks2Dc
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HVideoView.this.lambda$setupView$7$HVideoView(view);
            }
        });
        this.ivAds.setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.player.mvp.ui.widget.player.HVideoView.4
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(View view) {
                if (!((GSYVideoControlView) HVideoView.this).mLockCurScreen) {
                    HVideoView.this.mStatesListener.onAdsCLick();
                }
            }
        });
        this.ivOtherAds.setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.player.mvp.ui.widget.player.HVideoView.5
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(View view) {
                if (!((GSYVideoControlView) HVideoView.this).mLockCurScreen) {
                    HVideoView.this.mStatesListener.onOtherAdsCLick();
                }
            }
        });
        this.tvSpeed.setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.player.mvp.ui.widget.player.-$$Lambda$HVideoView$-ScJ0Pc1UInO1dfw2e4Fb3RXG2s
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HVideoView.this.lambda$setupView$8$HVideoView(view);
            }
        });
        this.ivOtherAdsClose.setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.player.mvp.ui.widget.player.HVideoView.6
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(View view) {
                HVideoView.this.ivOtherAdsClose.setSelected(false);
                HVideoView hVideoView = HVideoView.this;
                hVideoView.setViewShowState(hVideoView.rlOtherAds, 8);
            }
        });
        this.imgShare.setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.player.mvp.ui.widget.player.-$$Lambda$HVideoView$LCF_XFc8KLi_71rgfr7bKVWhTAU
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HVideoView.this.lambda$setupView$9$HVideoView(view);
            }
        });
        this.imgClingTV.setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.player.mvp.ui.widget.player.HVideoView.7
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(View view) {
                HVideoView.this.initCast();
                String name = HVideoView.this.videoDetail != null ? HVideoView.this.videoDetail.getName() : ((GSYVideoView) HVideoView.this).mTitle;
                HVideoView hVideoView = HVideoView.this;
                hVideoView.currentPosition = hVideoView.getCurrentPositionWhenPlaying();
                HVideoView hVideoView2 = HVideoView.this;
                hVideoView2.mClingDeviceCtl.setMVideoUrl(((GSYVideoView) hVideoView2).mUrl);
                HVideoView.this.mClingDeviceCtl.setVideoName(name);
                HVideoView hVideoView3 = HVideoView.this;
                hVideoView3.mClingDeviceCtl.setTotalTime(hVideoView3.getDuration());
                HVideoView hVideoView4 = HVideoView.this;
                hVideoView4.mClingDeviceCtl.setCurrentPlayTime(hVideoView4.currentPosition);
                HVideoView hVideoView5 = HVideoView.this;
                hVideoView5.mClingDeviceCtl.showConnectView(((GSYVideoView) hVideoView5).mIfCurrentIsFullscreen);
            }
        });
        this.imgError.setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.player.mvp.ui.widget.player.-$$Lambda$HVideoView$3xRysImSCHjehYZbkjXAjlNwJYY
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HVideoView.this.lambda$setupView$10$HVideoView(view);
            }
        });
        this.imgUserLine.setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.player.mvp.ui.widget.player.-$$Lambda$HVideoView$zOfXedqeGnqZRRxD7pVxMzuuu68
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HVideoView.this.lambda$setupView$11$HVideoView(view);
            }
        });
        this.imgSetting.setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.player.mvp.ui.widget.player.-$$Lambda$HVideoView$cMcZHOkuXHcPuhePCPJmQ8BSLBw
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HVideoView.this.lambda$setupView$12$HVideoView(view);
            }
        });
        this.layoutSkip.setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.player.mvp.ui.widget.player.-$$Lambda$HVideoView$t0jIh9aAqy_Rzs4t_1wjdFIzREo
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HVideoView.this.lambda$setupView$13$HVideoView(view);
            }
        });
    }

    public /* synthetic */ void lambda$setupView$1$HVideoView(View view) {
        PlayerStatesListener playerStatesListener = this.mStatesListener;
        if (playerStatesListener != null) {
            playerStatesListener.onBackClick(isIfCurrentIsFullscreen(), isLockLand());
        }
    }

    public /* synthetic */ void lambda$setupView$2$HVideoView(View view) {
        clickVolume();
    }

    public /* synthetic */ void lambda$setupView$5$HVideoView(View view) {
        PlayerStatesListener playerStatesListener = this.mStatesListener;
        if (playerStatesListener != null) {
            playerStatesListener.onBackClick(isIfCurrentIsFullscreen(), isLockLand());
        }
    }

    public /* synthetic */ void lambda$setupView$6$HVideoView(View view) {
        this.mStartButton.setSelected(false);
        setViewShowState(this.rlAds, 8);
    }

    public /* synthetic */ void lambda$setupView$7$HVideoView(View view) {
        PlayerStatesListener playerStatesListener = this.mStatesListener;
        if (playerStatesListener != null) {
            this.useLastSeek = true;
            if (this.isNoNetWork) {
                ToastUtils.showShort("网络不稳定，请确认链接到网络后再重试");
            } else {
                playerStatesListener.onRefresh();
            }
        }
    }

    public /* synthetic */ void lambda$setupView$8$HVideoView(View view) {
        PlayerStatesListener playerStatesListener;
        if (isInPlayingState() && (playerStatesListener = this.mStatesListener) != null && playerStatesListener.onCheckDoubleSpeed()) {
            startSpeedUI();
        }
    }

    public /* synthetic */ void lambda$setupView$9$HVideoView(View view) {
        this.mStatesListener.onShareClick();
    }

    public /* synthetic */ void lambda$setupView$10$HVideoView(View view) {
        this.mStatesListener.onErrorClick();
    }

    public /* synthetic */ void lambda$setupView$11$HVideoView(View view) {
        showUserLineView();
    }

    public /* synthetic */ void lambda$setupView$12$HVideoView(View view) {
        startSettingUI();
    }

    public /* synthetic */ void lambda$setupView$13$HVideoView(View view) {
        this.layoutSkip.setVisibility(8);
        onAutoCompletion();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initCast() {
        this.mClingDeviceCtl = new ClingDeviceCtl(getContext(), this.flClingCastContainer, this);
        this.mClingDeviceCtl.setDeviceCtlListener(new ClingDeviceCtl.IDeviceCtlListener() { // from class: com.seven.movie.player.mvp.ui.widget.player.HVideoView.8
            @Override // com.seven.movie.player.mvp.presenter.ClingDeviceCtl.IDeviceCtlListener
            public void rePlay(int i) {
                int i2 = i * 1000;
                ((GSYVideoView) HVideoView.this).mSeekOnStart = i2;
                ((GSYVideoView) HVideoView.this).mPlayPosition = i2;
                HVideoView.this.clickStartIcon();
            }

            @Override // com.seven.movie.player.mvp.presenter.ClingDeviceCtl.IDeviceCtlListener
            public void showCastView() {
                HVideoView.super.release();
                if (((GSYVideoControlView) HVideoView.this).mThumbImageViewLayout != null) {
                    ((GSYVideoControlView) HVideoView.this).mThumbImageViewLayout.removeAllViews();
                }
                RelativeLayout relativeLayout = HVideoView.this.rlAds;
                if (relativeLayout != null) {
                    relativeLayout.setVisibility(8);
                }
                HVideoView.this.mVideoPhoneView.destroyView();
                HVideoView.this.headerVodInfo = null;
            }
        });
        this.mClingDeviceCtl.setScreenCtlListener(new ClingDeviceCtl.IScreenCtlListener() { // from class: com.seven.movie.player.mvp.ui.widget.player.HVideoView.9
            @Override // com.seven.movie.player.mvp.presenter.ClingDeviceCtl.IScreenCtlListener
            public void toFullScreen() {
                HVideoView.this.getFullscreenButton().performClick();
            }

            @Override // com.seven.movie.player.mvp.presenter.ClingDeviceCtl.IScreenCtlListener
            public void toBack() {
                HVideoView hVideoView = HVideoView.this;
                PlayerStatesListener playerStatesListener = hVideoView.mStatesListener;
                if (playerStatesListener != null) {
                    playerStatesListener.onBackClick(hVideoView.isIfCurrentIsFullscreen(), HVideoView.this.isLockLand());
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public void changeUiToError() {
        super.changeUiToError();
        setViewShowState(this.rlError, 0);
        setViewShowState(this.llNoNetwork, 0);
        String string = getResources().getString(C5255R.string.hplayer_no_network);
        if (StringUtils.isNotEmpty(this.mPlayerErrorInfo)) {
            this.textError.setText(String.format("%s(%s)", string, this.mPlayerErrorInfo));
        } else {
            this.textError.setText(string);
        }
        PVideoDetail pVideoDetail = this.videoDetail;
        if (pVideoDetail != null && this.mStatesListener != null) {
            RecordPlayerLog.INSTANCE.recordPlayerLog(pVideoDetail.getId(), this.mStatesListener.fetchVideoInfo());
        }
    }

    public void drawBackView() {
        if (!this.isNormal) {
            getBackButton().setImageResource(isIfCurrentIsFullscreen() ? C5255R.mipmap.common_nav_back_white_shadow : C5255R.mipmap.player_ic_arrow_down);
        }
    }

    public void setIvLogo() {
        SessionBrand sessionBrand = SessionManager.getDefault().getSessionBrand();
        if (sessionBrand != null && StringUtils.isNotEmpty(sessionBrand.getWatermark())) {
            new HImageConfig(getContext()).loadImg(this.ivLogo, sessionBrand.getWatermark());
        }
    }

    public void showHeaderAdUI(boolean z) {
        this.layoutSkip.setVisibility(4);
        int i = 0;
        this.layoutProgress.setVisibility(!z ? 0 : 8);
        this.tvSpeed.setVisibility(!z ? 0 : 8);
        this.tvResolution.setVisibility(!z ? 0 : 8);
        ImageView imageView = this.imgClingTV;
        if (z) {
            i = 8;
        }
        imageView.setVisibility(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public void setViewShowState(View view, int i) {
        if (view != null) {
            boolean z = view.getVisibility() == i;
            super.setViewShowState(view, i);
            if (!z && !this.isMiniSize && getCurrentState() != 1 && getCurrentState() != 3) {
                int id = view.getId();
                if (id == C5255R.C5260id.layout_top) {
                    if (i == 0) {
                        this.mTopContainer.setAnimation(AnimationUtil.moveTop2Self(150));
                        this.mVideoPhoneView.getSystemInfo();
                        ((TextView) this.titleLayout.findViewById(C5255R.C5260id.tv_video_network)).setText(NetworkUtils.getNetText());
                        return;
                    }
                    this.mTopContainer.setAnimation(AnimationUtil.moveSelf2Top(150));
                } else if (id != C5255R.C5260id.layout_bottom) {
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

    private void startSpeedUI() {
        hideAllWidget();
        VideoSpeedPlayView videoSpeedPlayView = new VideoSpeedPlayView(getActivityContext());
        videoSpeedPlayView.setPlayerDialogCallback(new VideoSpeedPlayView.VideoSpeedPlayCallback() { // from class: com.seven.movie.player.mvp.ui.widget.player.HVideoView.10
            @Override // com.seven.movie.player.mvp.p099ui.widget.VideoSpeedPlayView.VideoSpeedPlayCallback
            public void speedPlay(float f, float f2, String str, String str2) {
                HVideoView.this.onVideoSpeedPlay(f, f2, str);
                HVideoView.this.playerDialogFrameLayout.dismissView();
                HVideoView.this.showTopTip(str2);
            }
        });
        this.playerDialogFrameLayout.addContentView(videoSpeedPlayView);
        this.playerDialogFrameLayout.setCallback(new PlayerDialogFrameLayout.Callback() { // from class: com.seven.movie.player.mvp.ui.widget.player.HVideoView.11
            @Override // com.seven.movie.player.mvp.p099ui.widget.PlayerDialogFrameLayout.Callback
            public void showControlWidget() {
                HVideoView.this.onClickUiToggle();
            }
        });
        this.playerDialogFrameLayout.setCanceledOnTouchOutside(true);
        this.playerDialogFrameLayout.show();
    }

    public void startSettingUI() {
        hideAllWidget();
        VideoSettingView videoSettingView = new VideoSettingView(getActivityContext(), this.videoInfo.isLike(), this.isLocalMode, this.videoInfo.getVideoType());
        videoSettingView.setPlayerDialogCallback(new VideoSettingView.VideoSettingCallback() { // from class: com.seven.movie.player.mvp.ui.widget.player.HVideoView.12
            @Override // com.seven.movie.player.mvp.p099ui.widget.VideoSettingView.VideoSettingCallback
            public void isNotLoading() {
                HVideoView.this.playerDialogFrameLayout.dismissView();
                HVideoView.this.showUserLoadingDialog();
            }

            @Override // com.seven.movie.player.mvp.p099ui.widget.VideoSettingView.VideoSettingCallback
            public void onCollect() {
                VideoInfo videoInfo = HVideoView.this.videoInfo;
                videoInfo.setLike(!videoInfo.isLike());
                HVideoView.this.mStatesListener.onCollectClick();
            }

            @Override // com.seven.movie.player.mvp.p099ui.widget.VideoSettingView.VideoSettingCallback
            public void onChangeSize(int i) {
                GSYVideoType.setShowType(i == 1 ? -4 : i == 2 ? 4 : 0);
                HVideoView.this.changeTextureViewShowType();
                if (((GSYTextureRenderView) HVideoView.this).mTextureView != null) {
                    ((GSYTextureRenderView) HVideoView.this).mTextureView.requestLayout();
                }
            }
        });
        this.playerDialogFrameLayout.addContentView(videoSettingView);
        this.playerDialogFrameLayout.setCallback(new PlayerDialogFrameLayout.Callback() { // from class: com.seven.movie.player.mvp.ui.widget.player.HVideoView.13
            @Override // com.seven.movie.player.mvp.p099ui.widget.PlayerDialogFrameLayout.Callback
            public void showControlWidget() {
                HVideoView.this.onClickUiToggle();
            }
        });
        this.playerDialogFrameLayout.setCanceledOnTouchOutside(true);
        this.playerDialogFrameLayout.show();
    }

    public void showUserLineView() {
        hideAllWidget();
        PlayerUserLineView playerUserLineView = new PlayerUserLineView(getActivityContext());
        playerUserLineView.initRecyclerView(this.mOriginUrl);
        playerUserLineView.setPlayerDialogCallback(new PlayerUserLineView.IChangeLineCallback() { // from class: com.seven.movie.player.mvp.ui.widget.player.HVideoView.14
            @Override // com.seven.movie.player.mvp.p099ui.widget.PlayerUserLineView.IChangeLineCallback
            public void changeNormalLine() {
                HVideoView.this.changeUserLine(0);
            }

            @Override // com.seven.movie.player.mvp.p099ui.widget.PlayerUserLineView.IChangeLineCallback
            public void changeVipLine() {
                HVideoView.this.changeUserLine(1);
            }

            @Override // com.seven.movie.player.mvp.p099ui.widget.PlayerUserLineView.IChangeLineCallback
            public void changeSVipLine() {
                HVideoView.this.changeUserLine(2);
            }

            @Override // com.seven.movie.player.mvp.p099ui.widget.PlayerUserLineView.IChangeLineCallback
            public void changeIPFS() {
                IPFSManager.getInstance().changeIpfs();
                HVideoView.this.changeUserLine(3);
            }

            @Override // com.seven.movie.player.mvp.p099ui.widget.PlayerUserLineView.IChangeLineCallback
            public void changeCDN() {
                IPFSManager.getInstance().changeCdn(((GSYVideoView) HVideoView.this).mOriginUrl);
                HVideoView.this.changeUserLine(4);
            }
        });
        this.playerDialogFrameLayout.addContentView(playerUserLineView);
        this.playerDialogFrameLayout.setCallback(new PlayerDialogFrameLayout.Callback() { // from class: com.seven.movie.player.mvp.ui.widget.player.HVideoView.15
            @Override // com.seven.movie.player.mvp.p099ui.widget.PlayerDialogFrameLayout.Callback
            public void showControlWidget() {
                HVideoView.this.onClickUiToggle();
            }
        });
        this.playerDialogFrameLayout.setCanceledOnTouchOutside(true);
        this.playerDialogFrameLayout.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void changeUserLine(int i) {
        this.playerDialogFrameLayout.dismissView();
        new ChangeUserNetLine(i, this, this.mLoadingProgressBar, getGSYVideoManager(), this.viewHandler, this.viewRunnableQueue).changeLine();
        this.currentPosition = getCurrentPositionWhenPlaying();
        onVideoReset();
        setSeekOnStart(this.currentPosition);
        startPlayLogic();
    }

    public void resetCollectState() {
        VideoInfo videoInfo = this.videoInfo;
        videoInfo.setLike(!videoInfo.isLike());
        if (this.playerDialogFrameLayout.getContentView() != null && (this.playerDialogFrameLayout.getContentView() instanceof VideoSettingView)) {
            ((VideoSettingView) this.playerDialogFrameLayout.getContentView()).collectChange();
        }
    }

    public void onVideoSpeedPlay(float f, float f2, String str) {
        int i = this.mCurrentState;
        if (i == 2 || i == 5 || i == 3 || i == 1) {
            super.onVideoSpeedPlay(f);
        }
        this.tvSpeed.setText(str);
    }

    public void showTopTip(View view, final long j) {
        if (view != null) {
            this.topTipContainer.removeAllViews();
            this.topTipContainer.setAlpha(1.0f);
            this.viewHandler.removeCallbacks(this.topTipShowRunnable);
            this.topTipContainer.addView(view);
            TranslateAnimation moveTop2Self = AnimationUtil.moveTop2Self(300);
            moveTop2Self.setAnimationListener(new Animation.AnimationListener() { // from class: com.seven.movie.player.mvp.ui.widget.player.HVideoView.16
                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationRepeat(Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationStart(Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationEnd(Animation animation) {
                    HVideoView hVideoView = HVideoView.this;
                    Handler handler = hVideoView.viewHandler;
                    if (handler != null) {
                        handler.postDelayed(hVideoView.topTipShowRunnable, j);
                    }
                }
            });
            this.topTipContainer.startAnimation(moveTop2Self);
        }
    }

    public void showTopTip(View view) {
        showTopTip(view, 3000L);
    }

    public void showTopTip(CharSequence charSequence) {
        if (!StringUtils.isEmpty(charSequence)) {
            TipTopCommonView tipTopCommonView = new TipTopCommonView(getContext());
            tipTopCommonView.setTip(charSequence);
            showTopTip(tipTopCommonView);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.seven.movie.player.mvp.ui.widget.player.HVideoView$TopTipShowRunnable */
    /* loaded from: classes3.dex */
    public static class TopTipShowRunnable implements Runnable {
        private LinearLayout topTipContainer;

        public TopTipShowRunnable(LinearLayout linearLayout) {
            this.topTipContainer = linearLayout;
        }

        @Override // java.lang.Runnable
        public void run() {
            LinearLayout linearLayout = this.topTipContainer;
            if (linearLayout != null) {
                linearLayout.removeAllViews();
            }
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public int getEnlargeImageRes() {
        return C5255R.mipmap.player_ic_fullscreen;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public int getShrinkImageRes() {
        return C5255R.mipmap.player_ic_fullscreen;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public void lockTouchLogic() {
        if (this.mLockCurScreen) {
            this.mLockScreen.setImageResource(C5255R.mipmap.player_ic_open);
            this.mLockCurScreen = false;
        } else {
            this.mLockScreen.setImageResource(C5255R.mipmap.player_ic_locking);
            this.mLockCurScreen = true;
            hideAllWidget();
        }
        setLockLand(this.mLockCurScreen);
    }

    private void showPreView(final long j, int i) {
        final ImageView imageView = (ImageView) this.mPreviewLayout.findViewById(C5255R.C5260id.preview_image);
        ((TextView) this.mPreviewLayout.findViewById(C5255R.C5260id.tv_preview_time)).setText(CommonUtil.stringForTime((int) j));
        new Thread() { // from class: com.seven.movie.player.mvp.ui.widget.player.HVideoView.17
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                super.run();
                PreviewUtils.startPrview(HVideoView.this.videoInfo.getPreviewBean(), (int) j, imageView, false);
            }
        }.start();
    }

    public void showPreViewFrame(SeekBar seekBar, int i) {
        float dimension = getResources().getDimension(C5255R.dimen.seekbarEx);
        float width = ((seekBar.getWidth() - (dimension * 2.0f)) / 100.0f) * i;
        int duration = (i * getDuration()) / 100;
        int[] iArr = new int[2];
        seekBar.getLocationInWindow(iArr);
        float dimension2 = getResources().getDimension(isIfCurrentIsFullscreen() ? C5255R.dimen.land_preview_with : C5255R.dimen.preview_with);
        float f = ((iArr[0] + dimension) + width) - (dimension2 / 2.0f);
        showPreView(duration, getDuration());
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.mPreviewLayout.getLayoutParams();
        if (f < iArr[0]) {
            f = iArr[0];
        }
        if (f > (iArr[0] + seekBar.getWidth()) - dimension2) {
            f = (iArr[0] + seekBar.getWidth()) - dimension2;
        }
        layoutParams.leftMargin = (int) f;
        this.mPreviewLayout.setPadding(0, 0, 0, (int) getResources().getDimension(C5255R.dimen.margin_bottom));
        if (isIfCurrentIsFullscreen()) {
            this.mPreviewLayout.setPadding(0, 0, 0, (int) getResources().getDimension(C5255R.dimen.land_margin_bottom));
        }
        this.mPreviewLayout.setLayoutParams(layoutParams);
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, android.widget.SeekBar.OnSeekBarChangeListener
    public void onStartTrackingTouch(SeekBar seekBar) {
        super.onStartTrackingTouch(seekBar);
        cancelDismissControlViewTimer();
        if (this.mOpenPreView) {
            CardView cardView = (CardView) this.mPreviewLayout.findViewById(C5255R.C5260id.cv_preview);
            float dimension = getResources().getDimension(C5255R.dimen.preview_with);
            if (isIfCurrentIsFullscreen()) {
                dimension = getResources().getDimension(C5255R.dimen.land_preview_with);
            }
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) cardView.getLayoutParams();
            layoutParams.width = (int) dimension;
            double d = layoutParams.width;
            Double.isNaN(d);
            layoutParams.height = (int) (d / 1.77d);
            cardView.setLayoutParams(layoutParams);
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
        if (this.mOpenPreView) {
            this.mPreviewLayout.setVisibility(8);
            showMask(false);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, android.widget.SeekBar.OnSeekBarChangeListener
    public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        super.onProgressChanged(seekBar, i, z);
        if (z && this.mOpenPreView) {
            showPreViewFrame(seekBar, i);
        }
        int duration = (i * getDuration()) / 100;
        if (duration > 0) {
            this.mCurrentTimeTextView.setText(CommonUtil.stringForTime(duration));
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:57:? A[RETURN, SYNTHETIC] */
    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void setProgressAndTime(int i, int i2, int i3, int i4) {
        PlayerStatesListener playerStatesListener = this.mStatesListener;
        if (playerStatesListener != null) {
            playerStatesListener.onBuffingUpdate(i3);
        }
        if (!this.mChangePosition) {
            super.setProgressAndTime(i, i2, i3, i4);
            int i5 = this.mRotate;
            boolean z = i5 == 90 || i5 == 270 ? getCurrentVideoWidth() > getCurrentVideoHeight() : getCurrentVideoHeight() > getCurrentVideoWidth();
            Timber.tag(TAG).mo18i("setProgressAndTime mRotate:" + this.mRotate + ", width:" + getCurrentVideoWidth() + ",height:" + getCurrentVideoHeight() + ",isIfCurrentIsFullscreen:" + isIfCurrentIsFullscreen() + "，verticalFullInLandMode：" + this.verticalFullInLandMode, new Object[0]);
            if (!this.hasHeaderAdPlay && z != this.verticalScreen) {
                this.verticalFullInLandMode = z && isIfCurrentIsFullscreen();
                this.verticalScreen = z;
            }
            if (this.mCurrentState != 7 && i3 != i4 && !this.hasHeaderAdPlay) {
                if (i3 - this.startTime >= 1000) {
                    this.watchTime += 1000;
                    this.startTime = i3;
                }
                if (!this.isLocalMode && !this.isMiniSize) {
                    long j = this.showTime;
                    if (j != -1 && this.watchTime >= j && this.ivOtherAdsClose.isSelected() && getCurrentState() == 2) {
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

    @Override // com.seven.movie.player.mvp.p099ui.widget.player.IPlayerLifeController
    public void seekTo() {
        int duration = getDuration();
        int currentPositionWhenPlaying = getCurrentPositionWhenPlaying() + 15000;
        if (currentPositionWhenPlaying < duration) {
            seekTo(currentPositionWhenPlaying);
        }
    }

    @Override // com.seven.movie.player.mvp.p099ui.widget.player.IPlayerLifeController
    public void seekBack() {
        int currentPositionWhenPlaying = getCurrentPositionWhenPlaying() - 15000;
        if (currentPositionWhenPlaying >= 0) {
            seekTo(currentPositionWhenPlaying);
        }
    }

    @Override // com.seven.movie.player.mvp.p099ui.widget.player.IPlayerLifeController
    public void showResolution() {
        if (isInPlayingState()) {
            hideAllWidget();
            ClarityChoiceView clarityChoiceView = new ClarityChoiceView(this.mContext, this.resolutionPosition);
            clarityChoiceView.setData(this.resourceList);
            clarityChoiceView.setPlayerDialogCallback(new ClarityChoiceView.ClarityChoiceViewCallback() { // from class: com.seven.movie.player.mvp.ui.widget.player.-$$Lambda$HVideoView$mqg97aSO16SsXlVFqh-kniErWr4
                @Override // com.seven.movie.player.mvp.p099ui.widget.ClarityChoiceView.ClarityChoiceViewCallback
                public final void onChoiceClarity(int i) {
                    HVideoView.this.lambda$showResolution$14$HVideoView(i);
                }
            });
            this.playerDialogFrameLayout.addContentView(clarityChoiceView);
            this.playerDialogFrameLayout.hasNoTitle().setCanceledOnTouchOutside(true).show();
        }
    }

    public /* synthetic */ void lambda$showResolution$14$HVideoView(int i) {
        ResourceEntity resourceEntity = this.resourceList.get(i);
        if (resourceEntity.getUrl() == null) {
            ToastUtils.showShort("很抱歉，影片无此清晰度");
            return;
        }
        if (resourceEntity.getResolution() != this.resolutionPosition) {
            if (!this.mStatesListener.onCheckClarity(resourceEntity)) {
                this.playerDialogFrameLayout.dismissView();
                return;
            } else if (this.mStatesListener != null) {
                this.resolutionPosition = resourceEntity.getResolution();
                SessionManager.getDefault().putCommonCache(VideoType.CACHE_RESOLUTION_TYPE, this.resolutionPosition);
                if (getCurrentPositionWhenPlaying() != 0) {
                    this.currentPosition = getCurrentPositionWhenPlaying();
                }
                onVideoReset();
                String provideResource = this.mStatesListener.provideResource(resourceEntity.getResolution());
                IPFSManager.getInstance().addMovie(getMovieLabel(), provideResource);
                setUp(provideResource, this.mCache, this.mCachePath, this.mTitle);
                startPlayLogic();
                setSeekOnStart(this.currentPosition);
                this.tvResolution.setText(resourceEntity.getName());
                SpannableString spannableString = new SpannableString(String.format("已成功切换到%s", resourceEntity.getName()));
                spannableString.setSpan(new ForegroundColorSpan(ArmsUtils.getColor(getContext(), C5255R.C5258color.color_theme2)), 6, spannableString.length(), 34);
                spannableString.setSpan(new StyleSpan(1), 6, spannableString.length(), 34);
                showTopTip(spannableString);
            }
        }
        this.playerDialogFrameLayout.dismissView();
    }

    @Override // com.seven.movie.player.mvp.p099ui.widget.player.IPlayerLifeController
    public void clickVolume() {
        this.isNoVolume = !this.isNoVolume;
        if (this.isNoVolume) {
            if (this.mAudioManager.getStreamVolume(3) != 0) {
                this.ringerMode = this.mAudioManager.getStreamVolume(3);
            } else {
                this.ringerMode = 7;
            }
            this.mAudioManager.setStreamVolume(3, 0, 0);
        } else {
            this.mAudioManager.setStreamVolume(3, this.ringerMode, 0);
        }
        toggleVolume();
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
        if (!this.isNormal) {
            getBackButton().setImageResource(C5255R.mipmap.common_nav_back_white_shadow);
            this.ivBack.setImageResource(C5255R.mipmap.common_nav_back_white_shadow);
        }
        this.playerDialogFrameLayout.displayInScreenOrientation(true);
        showTopInfo(!this.verticalScreen);
        ClingDeviceCtl clingDeviceCtl = this.mClingDeviceCtl;
        if (clingDeviceCtl != null) {
            clingDeviceCtl.showHorizontalView();
        }
    }

    @Override // com.seven.movie.player.mvp.p099ui.widget.player.IPlayerLifeController
    public void quiteFullScreen() {
        this.isMiniSize = false;
        this.verticalFullInLandMode = false;
        setViewShowState(this.mFullscreenButton, 0);
        setViewShowState(this.ivLogo, 0);
        if (!this.isNormal) {
            getBackButton().setImageResource(C5255R.mipmap.player_ic_arrow_down);
            this.ivBack.setImageResource(C5255R.mipmap.player_ic_arrow_down);
        }
        setViewShowState(this.mLockScreen, 8);
        showTopInfo(false);
        this.mFullscreenButton.setImageResource(getEnlargeImageRes());
        this.playerDialogFrameLayout.displayInScreenOrientation(false);
        if (this.isNoVip || this.isNoNetWork) {
            setViewShowState(this.rlError, 0);
            setViewShowState(this.ivLogo, 8);
        }
        ClingDeviceCtl clingDeviceCtl = this.mClingDeviceCtl;
        if (clingDeviceCtl != null) {
            clingDeviceCtl.showVerticalView();
        }
    }

    public void showTopInfo(boolean z) {
        int i = 8;
        this.titleLayout.setVisibility((z || this.isLocalMode) ? 0 : 8);
        this.phoneInfoLayout.setVisibility((!z || this.isLocalMode) ? 8 : 0);
        this.imgSetting.setVisibility((z || this.isLocalMode) ? 0 : 8);
        this.imgShare.setVisibility((z || this.isLocalMode) ? 0 : 8);
        ImageView imageView = this.imgError;
        if (!z && !this.isLocalMode) {
            i = 0;
        }
        imageView.setVisibility(i);
    }

    @Override // com.shuyu.gsyvideoplayer.video.HVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoView, com.gen.p031mh.webapp_extensions.views.player.IPlayer
    public void release() {
        super.release();
        ClingDeviceCtl clingDeviceCtl = this.mClingDeviceCtl;
        if (clingDeviceCtl != null) {
            clingDeviceCtl.release();
        }
        RelativeLayout relativeLayout = this.mThumbImageViewLayout;
        if (relativeLayout != null) {
            relativeLayout.removeAllViews();
        }
        RelativeLayout relativeLayout2 = this.rlAds;
        if (relativeLayout2 != null) {
            relativeLayout2.setVisibility(8);
        }
        this.mVideoPhoneView.destroyView();
        this.headerVodInfo = null;
    }

    @Override // com.seven.movie.player.mvp.p099ui.widget.player.IPlayerLifeController
    public void onNormalSize() {
        this.isMiniSize = false;
        setViewShowState(this.ivLogo, 0);
        if (getCurrentState() == 6) {
            changeUiToCompleteShow();
        }
        updateAdsState((getCurrentState() != 5 || !this.mStartButton.isSelected()) ? 8 : 0);
        if (this.ivOtherAdsClose.isSelected()) {
            updateOtherAds(this.rlOtherAds.getVisibility());
        }
        if (this.isNoVip || this.isNoNetWork || this.isNoResolution) {
            setViewShowState(this.llNoNetwork, 0);
            setViewShowState(this.rlError, 0);
            setViewShowState(this.ivLogo, 8);
        }
        if (this.hasHeaderAdPlay) {
            this.layoutSkip.setVisibility(0);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoView, com.gen.p031mh.webapp_extensions.views.player.IPlayer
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

    @Override // com.seven.movie.player.mvp.p099ui.widget.player.IPlayerLifeController
    public void onMiniSize() {
        this.isMiniSize = true;
        hideAllWidget();
        setViewShowState(this.ivLogo, 8);
        updateAdsState(8);
        updateOtherAds(8);
        setViewShowState(this.rlError, 8);
        if (this.hasHeaderAdPlay) {
            this.layoutSkip.setVisibility(8);
        }
        WindowManager.LayoutParams attributes = ((Activity) this.mContext).getWindow().getAttributes();
        attributes.screenBrightness = -1.0f;
        ((Activity) this.mContext).getWindow().setAttributes(attributes);
    }

    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, com.gen.p031mh.webapp_extensions.views.player.IPlayer
    public void hideAllWidget() {
        super.hideAllWidget();
        setViewShowState(this.tvVolume, 4);
        if (this.isMiniSize) {
            setViewShowState(this.ivLogo, 8);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.HVideoPlayer, com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, com.gen.p031mh.webapp_extensions.views.player.IPlayer
    public void onClickUiToggle() {
        if (this.mIfCurrentIsFullscreen) {
            ImmersionBar.with((Activity) getContext()).fullScreen(true).init();
        }
        if (!this.isMiniSize) {
            super.onClickUiToggle();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer
    public void updateStartImage() {
        View view = this.mStartButton;
        if (view instanceof ImageView) {
            ImageView imageView = (ImageView) view;
            if (this.mCurrentState == 2) {
                view.setSelected(true);
                updateAdsState(8);
                imageView.setImageResource(C5255R.mipmap.player_ic_pause);
            } else {
                imageView.setImageResource(C5255R.mipmap.player_ic_play);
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
    public void changeUiToNormal() {
        super.changeUiToNormal();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public void changeUiToCompleteShow() {
        super.changeUiToCompleteShow();
        View view = this.mLoadingProgressBar;
        if (view instanceof LoadingView) {
            ((LoadingView) view).releaseLoading();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public void changeUiToPauseShow() {
        super.changeUiToPauseShow();
        View view = this.mLoadingProgressBar;
        if (view instanceof LoadingView) {
            ((LoadingView) view).releaseLoading();
        }
        this.mStartButton.setSelected(true);
        if (!this.isMiniSize && this.playerState == 2) {
            updateAdsState(0);
        }
        this.playerState = getCurrentState();
        this.mThumbImageViewLayout.setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.player.mvp.ui.widget.player.HVideoView.18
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
        setViewShowState(this.ivCover, 8);
        View view = this.mLoadingProgressBar;
        if (view instanceof LoadingView) {
            ((LoadingView) view).startLoading();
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
        setViewShowState(this.ivCover, 8);
        if (this.isMiniSize) {
            hideAllWidget();
        }
        View view = this.mLoadingProgressBar;
        if (view instanceof LoadingView) {
            ((LoadingView) view).releaseLoading();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer
    public void changeUiToPlayingClear() {
        super.changeUiToPlayingClear();
        setViewShowState(this.tvVolume, 4);
    }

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
            onNoNetwork(null);
        }
    }

    public void setLastPosition(int i) {
        this.lastPosition = i;
    }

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
                PlayerAdsSizeLayoutUtils.onLayoutOtherAds(isIfCurrentIsFullscreen(), getContext(), this.rlOtherAds);
            }
            setViewShowState(this.rlOtherAds, i);
        }
    }

    public void updateAdsState(int i) {
        if (this.adModel && !this.mLockCurScreen) {
            if (i == 0) {
                if (this.rlOtherAds.getVisibility() == 0) {
                    updateOtherAds(8);
                }
                PlayerAdsSizeLayoutUtils.onLayout(isIfCurrentIsFullscreen(), this.verticalScreen, getContext(), this.rlAds);
            } else if (this.isShowAds && getCurrentState() == 2) {
                updateOtherAds(0);
            }
            if (this.isShowPauseAd) {
                setViewShowState(this.rlAds, i);
            }
        }
    }

    @Override // com.seven.movie.player.mvp.p099ui.widget.player.IPlayerLifeController
    public void setStatusListener(PlayerStatesListener playerStatesListener) {
        this.mStatesListener = playerStatesListener;
    }

    public void updateVideoAddr(List<ResourceEntity> list) {
        Collections.reverse(list);
        this.resourceList = list;
    }

    public int getPlayResolution() {
        int i;
        PVideoDetail pVideoDetail;
        if (ArrayUtils.isEmpty(this.resourceList)) {
            return 0;
        }
        String str = "";
        if (!this.isLocalMode && (pVideoDetail = this.videoDetail) != null) {
            str = pVideoDetail.getDefaultSharpness();
        }
        VideoType videoType = new VideoType();
        if (this.isLocalMode) {
            i = this.resourceList.get(0).getResolution();
        } else {
            i = videoType.choiceResolution(this.resourceList, str);
        }
        if (i != 0) {
            return i;
        }
        if (!this.isLocalMode) {
            ToastUtils.showShort("获取分辨率出错，请重试");
            onNoResolution(null);
        }
        return 0;
    }

    @Override // com.seven.movie.player.mvp.p099ui.widget.player.IPlayerLifeController
    public void setResourceAndPlay(List<ResourceEntity> list, String str, File file, boolean z) {
        setTitle(str);
        resetParams();
        Collections.reverse(list);
        this.resourceList = list;
        if (this.resourceList.size() > 0) {
            int playResolution = getPlayResolution();
            this.resolutionPosition = playResolution;
            if (playResolution != 0) {
                this.isNoResolution = false;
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
                int i2 = this.lastPosition;
                if (i2 > 0) {
                    setSeekOnStart(i2);
                    this.lastPosition = 0;
                }
                onNormal();
                this.tvResolution.setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.player.mvp.ui.widget.player.-$$Lambda$HVideoView$yMQTKOTt05g6k6BWtZAxZ594yW4
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        HVideoView.this.lambda$setResourceAndPlay$15$HVideoView(view);
                    }
                });
                playUrl(z ? list.get(getResolution(list, playResolution)).getUrl() : this.mStatesListener.provideResource(playResolution), true, file);
            }
        }
    }

    public /* synthetic */ void lambda$setResourceAndPlay$15$HVideoView(View view) {
        if (this.mStatesListener != null && !this.isLocalMode) {
            showResolution();
        }
    }

    public int getResolution(List<ResourceEntity> list, int i) {
        for (int i2 = 0; i2 < list.size(); i2++) {
            if (list.get(i2).getResolution() == i) {
                return i2;
            }
        }
        return 0;
    }

    public void resetParams() {
        this.verticalFullInLandMode = false;
        this.hasHeaderAdPlay = false;
        this.isNoVip = false;
        this.isNoNetWork = false;
        this.playerState = -1;
        showHeaderAdUI(true);
        onNormal();
        updateOtherAds(8);
        onVideoReset();
        GSYVideoType.setShowType(0);
        this.playerDialogFrameLayout.dismissView(false);
        this.isNoVolume = this.mAudioManager.getStreamVolume(3) == 0;
        this.isNeedRestSpeed = true;
        this.currentPosition = 0L;
        this.startTime = 0;
        this.watchTime = 0;
        this.isShowAds = false;
    }

    @Override // com.seven.movie.player.mvp.p099ui.widget.player.IPlayerLifeController
    public void setResourceAndPlay(List<ResourceEntity> list, String str) {
        setResourceAndPlay(list, str, null, false);
    }

    public void setTitle(String str) {
        TextView textView = (TextView) this.titleLayout.findViewById(C5255R.C5260id.tv_video_title);
        textView.setText(str);
        textView.setEllipsize(TextUtils.TruncateAt.MARQUEE);
        textView.setSingleLine(true);
        textView.setSelected(true);
        this.mTitle = str;
    }

    @Override // com.seven.movie.player.mvp.p099ui.widget.player.IPlayerLifeController
    public void onNoNetwork(String str) {
        if (!this.isLocalMode) {
            onVideoReset();
            this.isNoNetWork = true;
            this.textError.setText(String.format("%s(%s)", getResources().getString(C5255R.string.hplayer_no_network), "n:103,p:-10000"));
            if (!this.isMiniSize) {
                setViewShowState(this.llNoVip, this.isNoVip ? 0 : 8);
                setViewShowState(this.llNoNetwork, 0);
                setViewShowState(this.rlError, 0);
                setViewShowState(this.ivLogo, 8);
            }
        }
    }

    public void onNoResolution(String str) {
        if (!this.isLocalMode) {
            onVideoReset();
            this.isNoResolution = true;
            this.textError.setText(String.format("%s(%s)", getResources().getString(C5255R.string.hplayer_no_network), "n:170,p:-10000"));
            if (!this.isMiniSize) {
                setViewShowState(this.llNoNetwork, 0);
                setViewShowState(this.rlError, 0);
                setViewShowState(this.ivLogo, 8);
            }
        }
    }

    @Override // com.seven.movie.player.mvp.p099ui.widget.player.IPlayerLifeController
    public void onNoVip() {
        this.isNoVip = true;
        setViewShowState(this.llNoVip, 0);
        setViewShowState(this.llNoNetwork, 8);
        setViewShowState(this.rlError, 0);
        setViewShowState(this.ivLogo, 8);
        if (this.isMiniSize) {
        }
    }

    @Override // com.seven.movie.player.mvp.p099ui.widget.player.IPlayerLifeController
    public void onNormal() {
        setViewShowState(this.llNoVip, 8);
        setViewShowState(this.llNoNetwork, 8);
        setViewShowState(this.rlError, 8);
        if (!this.isMiniSize) {
            setViewShowState(this.ivLogo, 0);
        }
    }

    public void onNormal(boolean z) {
        int i;
        if (z) {
            this.isNoNetWork = false;
            int i2 = 8;
            setViewShowState(this.llNoVip, this.isNoVip ? 0 : 8);
            setViewShowState(this.llNoNetwork, 8);
            RelativeLayout relativeLayout = this.rlError;
            if (this.isNoVip) {
                i2 = 0;
            }
            setViewShowState(relativeLayout, i2);
            if (!this.isNoVip) {
                int i3 = this.mCurrentState;
                if ((i3 == 7 || i3 == 0) && this.mStatesListener.checkPlayerStateCanPlay()) {
                    if (!this.hasHeaderAdPlay && (i = this.lastPosition) > 0) {
                        setSeekOnStart(i);
                        this.lastPosition = 0;
                    }
                    startPlayLogic();
                }
            }
        }
    }

    @Override // com.seven.movie.player.mvp.p099ui.widget.player.IPlayerLifeController
    /* renamed from: jumpVip */
    public void lambda$setupView$4$HVideoView(View view) {
        EventBus.getDefault().post("", EventBusHub.JUMP_TO_VIP);
    }

    @Override // com.seven.movie.player.mvp.p099ui.widget.player.IPlayerLifeController
    public void setAdsUrl(String str) {
        this.adModel = true;
        HImageConfig hImageConfig = new HImageConfig(getContext());
        hImageConfig.providerPlaceholderPosterHorizontal();
        hImageConfig.loadRounderImage(this.ivAds, str, 6);
    }

    @Override // com.seven.movie.player.mvp.p099ui.widget.player.IPlayerLifeController
    public void setOtherAdsUrl(String str, long j) {
        this.otherAdsModel = true;
        new HImageConfig(getContext()).loadRounderImage(this.ivOtherAds, str, 6);
        this.showTime = j * 1000;
    }

    @Override // com.seven.movie.player.mvp.p099ui.widget.player.IPlayerLifeController
    public void toggleVolume(boolean z) {
        this.isNoVolume = z;
        toggleVolume();
        this.tvVolume.setImageResource(z ? C5255R.mipmap.player_ic_volume_close : C5255R.mipmap.player_ic_volume_open);
    }

    public void toggleVolume() {
        this.tvVolume.setImageResource(this.isNoVolume ? C5255R.mipmap.player_ic_volume_close : C5255R.mipmap.player_ic_volume_open);
    }

    public void onLocalModel() {
        setIfCurrentIsFullscreen(true);
        setAdModel(false);
        onFullScreen();
        setLocalModelUI();
    }

    public void setLocalModelUI() {
        this.imgShare.setVisibility(8);
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, android.view.View
    public void setOnLongClickListener(@Nullable View.OnLongClickListener onLongClickListener) {
        super.setOnLongClickListener(onLongClickListener);
    }

    public void setVideoInfo(VideoInfo videoInfo) {
        this.videoInfo = videoInfo;
    }

    public VideoInfo getVideoInfo() {
        return this.videoInfo;
    }

    public void setNotLoginDescVisible(boolean z) {
        this.tvNotLoginDesc.setVisibility(z ? 0 : 8);
    }

    @Subscriber(tag = EventBusHub.SYS_MSG.NET_WIFI_CONNECTED)
    public void onNetWorkConWifi(NetworkUtils.NetworkType networkType) {
        this.isNoNetWork = false;
    }

    @Subscriber(tag = EventBusHub.SYS_MSG.NET_MOBILE_CONNECTED)
    public void onNetWorkConMobile(NetworkUtils.NetworkType networkType) {
        this.isNoNetWork = false;
    }

    public void showUserLoadingDialog() {
        boolean z = false;
        this.isShowPauseAd = false;
        if (getPlayerState() == 5) {
            z = true;
        }
        this.isPaused = z;
        super.onVideoPause();
        if (this.loginDialog == null) {
            this.loginDialog = new LoginDialog(getContext());
            this.loginDialog.setText("使用此功能，请先登录");
            this.loginDialog.setLeftOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.player.mvp.ui.widget.player.-$$Lambda$HVideoView$x3TvrrH8EtcoPH2z5t7RK0FpX6U
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    HVideoView.this.lambda$showUserLoadingDialog$16$HVideoView(view);
                }
            });
            this.loginDialog.setRightOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.player.mvp.ui.widget.player.-$$Lambda$HVideoView$U8lh26qPc1b3kM1MfeETR9Vap2k
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    HVideoView.this.lambda$showUserLoadingDialog$17$HVideoView(view);
                }
            });
            this.loginDialog.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.seven.movie.player.mvp.ui.widget.player.HVideoView.19
                @Override // android.content.DialogInterface.OnCancelListener
                public void onCancel(DialogInterface dialogInterface) {
                    HVideoView hVideoView = HVideoView.this;
                    if (!hVideoView.isPaused) {
                        hVideoView.onVideoResume();
                    }
                }
            });
            this.loginDialog.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.seven.movie.player.mvp.ui.widget.player.HVideoView.20
                @Override // android.content.DialogInterface.OnDismissListener
                public void onDismiss(DialogInterface dialogInterface) {
                    HVideoView.this.isShowPauseAd = true;
                }
            });
        }
        this.loginDialog.show();
    }

    public /* synthetic */ void lambda$showUserLoadingDialog$16$HVideoView(View view) {
        if (!this.isPaused) {
            onVideoResume();
        }
    }

    public /* synthetic */ void lambda$showUserLoadingDialog$17$HVideoView(View view) {
        Bundle bundle = new Bundle();
        bundle.putInt("type", 1);
        Utils.navigation(this.mContext, RouterHub.USER_NEW_LOGIN_ACTIVITY, bundle);
    }

    public boolean checkUserPermission(String str) {
        if (SessionManager.getDefault().isFreePlayPermissions()) {
            return true;
        }
        showPromotionShareDialog(str);
        return false;
    }

    public void showPromotionShareDialog(String str) {
        this.isShowPauseAd = false;
        this.isPaused = getPlayerState() == 5;
        super.onVideoPause();
        if (this.jumpDialog == null) {
            this.jumpDialog = new JumpDialog(getContext(), true, false);
            this.jumpDialog.setRightText("立即分享");
            this.jumpDialog.onCancelClickListener(new View.OnClickListener() { // from class: com.seven.movie.player.mvp.ui.widget.player.HVideoView.21
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    HVideoView hVideoView = HVideoView.this;
                    if (!hVideoView.isPaused) {
                        hVideoView.onVideoResume();
                    }
                }
            });
            this.jumpDialog.onConfirmClickListener(new View.OnClickListener() { // from class: com.seven.movie.player.mvp.ui.widget.player.HVideoView.22
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    StartActivityUtils.userPromotion();
                }
            });
            this.jumpDialog.onTipCliclistener(null, ChannelInfoMgr.getPaySwitch(), new View.OnClickListener() { // from class: com.seven.movie.player.mvp.ui.widget.player.HVideoView.23
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    EventBus.getDefault().post("", EventBusHub.JUMP_TO_VIP);
                }
            });
            this.jumpDialog.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.seven.movie.player.mvp.ui.widget.player.HVideoView.24
                @Override // android.content.DialogInterface.OnCancelListener
                public void onCancel(DialogInterface dialogInterface) {
                    HVideoView hVideoView = HVideoView.this;
                    if (!hVideoView.isPaused) {
                        hVideoView.onVideoResume();
                    }
                }
            });
            this.jumpDialog.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.seven.movie.player.mvp.ui.widget.player.HVideoView.25
                @Override // android.content.DialogInterface.OnDismissListener
                public void onDismiss(DialogInterface dialogInterface) {
                    HVideoView.this.isShowPauseAd = true;
                }
            });
        }
        this.jumpDialog.setOnlyContent(str);
        this.jumpDialog.show();
    }

    public void onDestroy() {
        EventBus.getDefault().unregister(this);
    }

    public void setIpfsMapBean(IpfsMapBean ipfsMapBean) {
        this.ipfsMapBean = ipfsMapBean;
    }

    public String getMovieLabel() {
        IpfsMapBean ipfsMapBean = this.ipfsMapBean;
        return ipfsMapBean == null ? "" : ipfsMapBean.getLabel(this.resolutionPosition);
    }

    public void setVideoDetail(PVideoDetail pVideoDetail) {
        this.videoDetail = pVideoDetail;
    }

    public void setNormal(boolean z) {
        this.isNormal = z;
    }
}
