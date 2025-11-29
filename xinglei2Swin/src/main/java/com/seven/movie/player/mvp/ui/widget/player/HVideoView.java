package com.seven.movie.player.mvp.ui.widget.player;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.DialogInterface.OnCancelListener;
import android.content.DialogInterface.OnDismissListener;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Handler;
import android.text.SpannableString;
import android.text.TextUtils.TruncateAt;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.View.OnClickListener;
import android.view.View.OnLongClickListener;
import android.view.WindowManager;
import android.view.animation.Animation;
import android.view.animation.Animation.AnimationListener;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.RelativeLayout.LayoutParams;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import com.airbnb.lottie.LottieAnimationView;
import com.common.use.delayclick.HOnClickListener;
import com.common.use.util.ArrayUtils;
import com.common.use.util.NetworkUtils;
import com.common.use.util.NetworkUtils.NetworkType;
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
import com.seven.movie.commonservice.ad.bean.IpfsMapBean;
import com.seven.movie.commonservice.ad.bean.PVideoDetail;
import com.seven.movie.commonservice.ad.bean.PVideoDetail.HeaderVodInfo;
import com.seven.movie.commonservice.ad.bean.ResourceEntity;
import com.seven.movie.commonservice.ad.bean.VideoType;
import com.seven.movie.commonservice.cache.entity.SessionBrand;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.operation.service.OperationManager;
import com.seven.movie.player.R;
import com.seven.movie.player.mvp.model.VideoInfo;
import com.seven.movie.player.mvp.presenter.ClingDeviceCtl;
import com.seven.movie.player.mvp.presenter.ClingDeviceCtl.IDeviceCtlListener;
import com.seven.movie.player.mvp.presenter.ClingDeviceCtl.IScreenCtlListener;
import com.seven.movie.player.mvp.ui.widget.BasePlayerDialogView;
import com.seven.movie.player.mvp.ui.widget.ClarityChoiceView;
import com.seven.movie.player.mvp.ui.widget.PlayerDialogFrameLayout;
import com.seven.movie.player.mvp.ui.widget.PlayerDialogFrameLayout.Callback;
import com.seven.movie.player.mvp.ui.widget.PlayerUserLineView;
import com.seven.movie.player.mvp.ui.widget.PlayerUserLineView.IChangeLineCallback;
import com.seven.movie.player.mvp.ui.widget.TipTopCommonView;
import com.seven.movie.player.mvp.ui.widget.VideoSettingView;
import com.seven.movie.player.mvp.ui.widget.VideoSettingView.VideoSettingCallback;
import com.seven.movie.player.mvp.ui.widget.VideoSpeedPlayView;
import com.seven.movie.player.mvp.ui.widget.VideoSpeedPlayView.VideoSpeedPlayCallback;
import com.seven.movie.player.mvp.ui.widget.listener.ChangeUserNetLine;
import com.seven.movie.player.mvp.ui.widget.listener.PlayerStatesListener;
import com.seven.movie.player.mvp.ui.widget.log.RecordPlayerLog;
import com.seven.movie.player.mvp.uitls.AnimationUtil;
import com.seven.movie.player.mvp.uitls.PlayerAdsSizeLayoutUtils;
import com.seven.movie.player.mvp.uitls.PreviewUtils;
import com.shuyu.gsyvideoplayer.GSYVideoManager;
import com.shuyu.gsyvideoplayer.listener.GSYVideoShotListener;
import com.shuyu.gsyvideoplayer.utils.CommonUtil;
import com.shuyu.gsyvideoplayer.utils.GSYVideoType;
import com.shuyu.gsyvideoplayer.video.HVideoPlayer;
import com.shuyu.gsyvideoplayer.video.base.GSYVideoView;
import com.video.ipfs.IPFSManager;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.simple.eventbus.EventBus;
import org.simple.eventbus.Subscriber;
import timber.log.Timber;
import timber.log.Timber.Tree;

public class HVideoView extends HVideoPlayer implements IPlayerLifeController {
    public static final int PLAY_COMPLETE = 2;
    public static final int PLAY_START = 1;
    public static int SEEK_MAX_TIME = 720000;
    public static final String TAG = "HVideoView";
    boolean adModel = true;
    private RelativeLayout blackMask;
    long currentPosition = 0;
    public FrameLayout flClingCastContainer;
    HeaderVodInfo headerVodInfo;
    public ImageView imgClingTV;
    private ImageView imgError;
    protected ImageView imgSetting;
    private ImageView imgShare;
    protected ImageView imgUserLine;
    private IpfsMapBean ipfsMapBean;
    protected boolean isLocalMode = false;
    protected boolean isMiniSize = false;
    private boolean isNeedRestSpeed = false;
    protected boolean isNoNetWork = false;
    protected boolean isNoResolution = false;
    protected boolean isNoVip = false;
    private boolean isNoVolume = false;
    protected boolean isNormal = false;
    boolean isPaused = false;
    boolean isShowAds = false;
    boolean isShowPauseAd = true;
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
    int lastPosition = 0;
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
    protected boolean mOpenPreView = false;
    RelativeLayout mPreviewLayout;
    public PlayerStatesListener mStatesListener;
    private VideoPhoneView mVideoPhoneView;
    protected int mainVideoRotate;
    boolean otherAdsModel = true;
    private LinearLayout phoneInfoLayout;
    public PlayerDialogFrameLayout playerDialogFrameLayout;
    int playerState = -1;
    private int resolutionPosition = 1;
    public List<ResourceEntity> resourceList = new ArrayList();
    int ringerMode;
    protected RelativeLayout rlAds;
    public RelativeLayout rlError;
    private RelativeLayout rlLeft;
    private RelativeLayout rlOtherAds;
    private RelativeLayout rlRight;
    private RoundLinearLayout rllLongTouchContainer;
    long showTime = -1;
    int startTime = 0;
    private TextView textError;
    private LinearLayout titleLayout;
    private RelativeLayout topLayout;
    protected LinearLayout topTipContainer;
    TopTipShowRunnable topTipShowRunnable = new TopTipShowRunnable(this.topTipContainer);
    private TextView tvNotLoginDesc;
    private TextView tvPlayerNoVip;
    public TextView tvRefresh;
    protected TextView tvResolution;
    protected TextView tvSpeed;
    private TextView tvTextShare;
    private ImageView tvVolume;
    boolean useLastSeek = false;
    boolean verticalFullInLandMode;
    boolean verticalScreen = false;
    private PVideoDetail videoDetail;
    VideoInfo videoInfo = new VideoInfo();
    public Handler viewHandler = new Handler();
    private List<Runnable> viewRunnableQueue = new ArrayList();
    int watchTime = 0;

    static class TopTipShowRunnable implements Runnable {
        private LinearLayout topTipContainer;

        public TopTipShowRunnable(LinearLayout linearLayout) {
            this.topTipContainer = linearLayout;
        }

        public void run() {
            LinearLayout linearLayout = this.topTipContainer;
            if (linearLayout != null) {
                linearLayout.removeAllViews();
            }
        }
    }

    public void initReadyPlay(String str, String str2, String str3) {
    }

    public void playSuccess() {
    }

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

    public int getLayoutId() {
        return R.layout.view_video_player;
    }

    protected void init(Context context) {
        super.init(context);
        initView();
        setupView();
        EventBus.getDefault().register(this);
    }

    @SuppressLint({"SourceLockedOrientationActivity"})
    public void onPrepared() {
        String str;
        Tree tag;
        StringBuilder stringBuilder;
        int i;
        PlayerStatesListener playerStatesListener;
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
        boolean z = (this.videoInfo.getPreviewBean() == null || this.videoInfo.getPreviewBean().getpVideoAddr() == null || this.videoInfo.getPreviewBean().getpVideoAddr().getThumbnail() == null) ? false : true;
        this.mOpenPreView = z;
        int i2 = this.mRotate;
        if (i2 != 90) {
            if (i2 != 270) {
                this.verticalScreen = getCurrentVideoHeight() > getCurrentVideoWidth();
                str = TAG;
                tag = Timber.tag(str);
                stringBuilder = new StringBuilder();
                stringBuilder.append("onPrepared mRotate:");
                stringBuilder.append(this.mRotate);
                stringBuilder.append(", width:");
                stringBuilder.append(getCurrentVideoWidth());
                stringBuilder.append(",height:");
                stringBuilder.append(getCurrentVideoHeight());
                stringBuilder.append(",isIfCurrentIsFullscreen:");
                stringBuilder.append(isIfCurrentIsFullscreen());
                stringBuilder.append(",verticalScreen:");
                stringBuilder.append(this.verticalScreen);
                stringBuilder.append(",isNormal:");
                stringBuilder.append(this.isNormal);
                tag.i(stringBuilder.toString(), new Object[0]);
                if (this.hasHeaderAdPlay) {
                    showHeaderAdUI(false);
                    if (this.isLocalMode) {
                        if (!this.verticalScreen) {
                            i = this.mRotate;
                            if (i != 90) {
                                if (i == 270) {
                                    AppManager.getAppManager().getTopActivity().setRequestedOrientation(6);
                                    setIfCurrentIsFullscreen(true);
                                }
                            }
                        }
                        AppManager.getAppManager().getTopActivity().setRequestedOrientation(1);
                    }
                    if (isIfCurrentIsFullscreen() && this.verticalScreen && !this.isNormal) {
                        Timber.tag(str).i("onPrepared portrait full", new Object[0]);
                        this.verticalFullInLandMode = AppManager.getAppManager().getTopActivity().getRequestedOrientation() != 0;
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
                    playerStatesListener = this.mStatesListener;
                    if (playerStatesListener != null) {
                        playerStatesListener.onPrepared(getDuration());
                    }
                    return;
                }
                this.layoutSkip.setVisibility(0);
                View view = this.layoutSkip;
                AnimationUtil.doAction(view, "translationX", (float) (-view.getWidth()), 0.0f, 500);
            }
        }
        this.verticalScreen = getCurrentVideoWidth() > getCurrentVideoHeight();
        str = TAG;
        tag = Timber.tag(str);
        stringBuilder = new StringBuilder();
        stringBuilder.append("onPrepared mRotate:");
        stringBuilder.append(this.mRotate);
        stringBuilder.append(", width:");
        stringBuilder.append(getCurrentVideoWidth());
        stringBuilder.append(",height:");
        stringBuilder.append(getCurrentVideoHeight());
        stringBuilder.append(",isIfCurrentIsFullscreen:");
        stringBuilder.append(isIfCurrentIsFullscreen());
        stringBuilder.append(",verticalScreen:");
        stringBuilder.append(this.verticalScreen);
        stringBuilder.append(",isNormal:");
        stringBuilder.append(this.isNormal);
        tag.i(stringBuilder.toString(), new Object[0]);
        if (this.hasHeaderAdPlay) {
            showHeaderAdUI(false);
            if (this.isLocalMode) {
                if (this.verticalScreen) {
                    i = this.mRotate;
                    if (i != 90) {
                        if (i == 270) {
                            AppManager.getAppManager().getTopActivity().setRequestedOrientation(6);
                            setIfCurrentIsFullscreen(true);
                        }
                    }
                }
                AppManager.getAppManager().getTopActivity().setRequestedOrientation(1);
            }
            Timber.tag(str).i("onPrepared portrait full", new Object[0]);
            if (AppManager.getAppManager().getTopActivity().getRequestedOrientation() != 0) {
            }
            this.verticalFullInLandMode = AppManager.getAppManager().getTopActivity().getRequestedOrientation() != 0;
            if (this.mLockCurScreen) {
                lockTouchLogic();
            }
            AppManager.getAppManager().getTopActivity().setRequestedOrientation(1);
            if (this.isNeedRestSpeed) {
                this.isNeedRestSpeed = false;
                onVideoSpeedPlay(1.0f, 0.0f, "倍速");
                VideoSpeedPlayView.videoPlaySpeedType = 2;
            }
            playerStatesListener = this.mStatesListener;
            if (playerStatesListener != null) {
                playerStatesListener.onPrepared(getDuration());
            }
            return;
        }
        this.layoutSkip.setVisibility(0);
        View view2 = this.layoutSkip;
        AnimationUtil.doAction(view2, "translationX", (float) (-view2.getWidth()), 0.0f, 500);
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
        setStateAndUi(6);
        PlayerStatesListener playerStatesListener = this.mStatesListener;
        if (playerStatesListener != null) {
            playerStatesListener.autoComplete();
        }
        recordPlayLog();
    }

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

    public void setHeaderVodInfo(HeaderVodInfo headerVodInfo) {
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
        List arrayList = new ArrayList();
        arrayList.add(SessionManager.getDefault().getVideoHost(this.headerVodInfo.getVodHeaderUrl()));
        arrayList.add(str);
        setupTwoMovie(arrayList, z, file);
    }

    protected void prepareVideo() {
        if (StringUtils.isEmpty(this.mUrl)) {
            this.mPlayerErrorInfo = "n:10，p:10";
            changeUiToError();
            return;
        }
        super.prepareVideo();
    }

    protected void changeUiToPreparingShow() {
        super.changeUiToPreparingShow();
        View view = this.mLoadingProgressBar;
        if (view != null && (view instanceof LoadingView)) {
            ((LoadingView) view).startLoading();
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
        imageView.setImageResource(R.mipmap.player_ic_volume_big);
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
        imageView.setImageResource(R.mipmap.player_ic_luminance_big);
        imageView.setVisibility(0);
        this.llVideoFast.findViewById(R.id.tv_video_fast_time).setVisibility(8);
        ((SeekBar) this.llVideoFast.findViewById(R.id.fast_progress)).setProgress((int) (f * 100.0f));
    }

    protected void dismissBrightnessDialog() {
        this.llVideoFast.setVisibility(8);
        showMask(false);
    }

    protected void showLongTouchDialog() {
        super.showLongTouchDialog();
        this.rllLongTouchContainer.setVisibility(0);
        this.lavLongTouchSpeedPlay.playAnimation();
        onVideoSpeedPlay(4.0f);
    }

    protected void dismissLongTouchDialog() {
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
        Timber.tag(TAG).i("onVideoResume", new Object[0]);
    }

    public void onVideoResume(boolean z) {
        Dialog dialog = this.loginDialog;
        if (dialog != null && dialog.isShowing()) {
            this.loginDialog.dismiss();
        }
        super.onVideoResume(z);
    }

    public void onVideoReset() {
        super.onVideoReset();
        Timber.tag(TAG).i("onVideoReset", new Object[0]);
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
                        ((ImageView) HVideoView.this.mThumbImageView).setImageBitmap(bitmap);
                    }
                }
            }, false);
        }
        Timber.tag(TAG).i("onVideoPause", new Object[0]);
    }

    public void onVideoSizeChanged() {
        super.onVideoSizeChanged();
        Timber.tag(TAG).i("onVideoSizeChanged", new Object[0]);
    }

    public void initView() {
        this.layoutMain = (RelativeLayout) findViewById(R.id.layout_main);
        this.tvVolume = (ImageView) findViewById(R.id.tv_player_volume);
        this.ivSeekTo = (ImageView) findViewById(R.id.iv_player_seek_to);
        this.ivSeekBack = (ImageView) findViewById(R.id.iv_player_seek_back);
        this.ivLogo = (ImageView) findViewById(R.id.iv_play_logo);
        this.tvResolution = (TextView) findViewById(R.id.tv_player_resolution);
        this.rlError = (RelativeLayout) findViewById(R.id.rl_error);
        this.llNoVip = (LinearLayout) findViewById(R.id.ll_no_vip);
        this.tvPlayerNoVip = (TextView) findViewById(R.id.tv_player_no_vip);
        this.tvTextShare = (TextView) findViewById(R.id.text_share);
        this.tvNotLoginDesc = (TextView) findViewById(R.id.tv_login_desc);
        this.llNoNetwork = (LinearLayout) findViewById(R.id.ll_no_network);
        this.textError = (TextView) findViewById(R.id.text_error);
        this.ivBack = (ImageView) findViewById(R.id.iv_back);
        this.rlAds = (RelativeLayout) findViewById(R.id.rl_ads);
        this.ivAds = (ImageView) findViewById(R.id.iv_ads);
        this.ivAdsClose = (ImageView) findViewById(R.id.iv_ads_close);
        this.tvRefresh = (TextView) findViewById(R.id.tv_player_no_network);
        this.tvSpeed = (TextView) findViewById(R.id.tv_player_speed);
        this.playerDialogFrameLayout = (PlayerDialogFrameLayout) findViewById(R.id.player_dialog_container);
        this.flClingCastContainer = (FrameLayout) findViewById(R.id.fl_cling_cast_container);
        this.topTipContainer = (LinearLayout) findViewById(R.id.layout_top_tip_container);
        this.rlOtherAds = (RelativeLayout) findViewById(R.id.rl_other_ads);
        this.ivOtherAds = (ImageView) findViewById(R.id.iv_other_ads);
        this.ivOtherAdsClose = (ImageView) findViewById(R.id.iv_ads_other_close);
        this.rlLeft = (RelativeLayout) findViewById(R.id.rl_left_container);
        this.rlRight = (RelativeLayout) findViewById(R.id.rl_right_container);
        this.llVideoFast = (LinearLayout) findViewById(R.id.ll_video_fast);
        this.layoutSkip = (LinearLayout) findViewById(R.id.layout_skip);
        this.blackMask = (RelativeLayout) findViewById(R.id.black_mask);
        this.topLayout = (RelativeLayout) findViewById(R.id.top_layout);
        this.titleLayout = (LinearLayout) findViewById(R.id.title_layout);
        this.imgShare = (ImageView) findViewById(R.id.img_share);
        this.imgClingTV = (ImageView) findViewById(R.id.img_cling_tv);
        this.imgError = (ImageView) findViewById(R.id.img_error);
        this.imgUserLine = (ImageView) findViewById(R.id.img_user_line);
        this.imgSetting = (ImageView) findViewById(R.id.img_setting);
        this.phoneInfoLayout = (LinearLayout) findViewById(R.id.ll_player_video_phone_info);
        this.mVideoPhoneView = new VideoPhoneView((BatteryView) this.phoneInfoLayout.findViewById(R.id.bv_player_video_battery), (TextView) this.phoneInfoLayout.findViewById(R.id.tv_player_video_time), this.mContext);
        this.mVideoPhoneView.startTimerGetInfo();
        this.mPreviewLayout = (RelativeLayout) findViewById(R.id.preview_layout);
        this.layoutProgress = (LinearLayout) findViewById(R.id.layout_progress);
        this.rllLongTouchContainer = (RoundLinearLayout) findViewById(R.id.rll_video_player_long_touch_container);
        this.lavLongTouchSpeedPlay = (LottieAnimationView) findViewById(R.id.lav_video_player_long_touch);
    }

    public /* synthetic */ boolean lambda$setupView$0$HVideoView(View view, MotionEvent motionEvent) {
        return findViewById(R.id.surface_container).dispatchTouchEvent(motionEvent);
    }

    public void setupView() {
        this.mThumbImageViewLayout.setOnTouchListener(new -$$Lambda$HVideoView$MDHpS_XlUi2xP80bHohEU-SOoxQ());
        setDismissControlTime(5000);
        setNeedLockFull(true);
        getBackButton().setOnClickListener(new -$$Lambda$HVideoView$yPZb5zZsG3hzcmR7M_nwGla2zQQ());
        this.ivSeekBack.setOnClickListener(new HOnClickListener() {
            public void onMultiClick(View view) {
                HVideoView.this.seekBack();
            }
        });
        this.ivSeekTo.setOnClickListener(new HOnClickListener() {
            public void onMultiClick(View view) {
                HVideoView.this.seekTo();
            }
        });
        this.tvVolume.setOnClickListener(new -$$Lambda$HVideoView$T2XZ2nsQs_X4V9uikdrnpNxNNYo());
        this.tvPlayerNoVip.setOnClickListener(-$$Lambda$HVideoView$gCAIOqn04rwkGtGklEGHfAe7SCg.INSTANCE);
        this.tvTextShare.setVisibility(ChannelInfoMgr.getPaySwitch() ? 0 : 8);
        this.tvTextShare.setOnClickListener(new -$$Lambda$HVideoView$0kaHIXUnepxKt-Lmq7WZRyzPkr4());
        this.ivBack.setOnClickListener(new -$$Lambda$HVideoView$1j6PEJrtSxVAH_3IKHmKU3ZTWdI());
        this.ivAdsClose.setOnClickListener(new -$$Lambda$HVideoView$hqQOXC0kMcIU6pn7kT3P2WlnVJQ());
        this.tvRefresh.setOnClickListener(new -$$Lambda$HVideoView$rdqW_mILo3UrSJ5M5c92pOks2Dc());
        this.ivAds.setOnClickListener(new HOnClickListener() {
            public void onMultiClick(View view) {
                if (HVideoView.this.mLockCurScreen == null) {
                    HVideoView.this.mStatesListener.onAdsCLick();
                }
            }
        });
        this.ivOtherAds.setOnClickListener(new HOnClickListener() {
            public void onMultiClick(View view) {
                if (HVideoView.this.mLockCurScreen == null) {
                    HVideoView.this.mStatesListener.onOtherAdsCLick();
                }
            }
        });
        this.tvSpeed.setOnClickListener(new -$$Lambda$HVideoView$-ScJ0Pc1UInO1dfw2e4Fb3RXG2s());
        this.ivOtherAdsClose.setOnClickListener(new HOnClickListener() {
            public void onMultiClick(View view) {
                HVideoView.this.ivOtherAdsClose.setSelected(false);
                view = HVideoView.this;
                view.setViewShowState(view.rlOtherAds, 8);
            }
        });
        this.imgShare.setOnClickListener(new -$$Lambda$HVideoView$LCF_XFc8KLi_71rgfr7bKVWhTAU());
        this.imgClingTV.setOnClickListener(new HOnClickListener() {
            public void onMultiClick(View view) {
                HVideoView.this.initCast();
                if (HVideoView.this.videoDetail != null) {
                    view = HVideoView.this.videoDetail.getName();
                } else {
                    view = HVideoView.this.mTitle;
                }
                GSYVideoView gSYVideoView = HVideoView.this;
                gSYVideoView.currentPosition = (long) gSYVideoView.getCurrentPositionWhenPlaying();
                HVideoView hVideoView = HVideoView.this;
                hVideoView.mClingDeviceCtl.setMVideoUrl(hVideoView.mUrl);
                HVideoView.this.mClingDeviceCtl.setVideoName(view);
                view = HVideoView.this;
                view.mClingDeviceCtl.setTotalTime(view.getDuration());
                view = HVideoView.this;
                view.mClingDeviceCtl.setCurrentPlayTime(view.currentPosition);
                view = HVideoView.this;
                view.mClingDeviceCtl.showConnectView(view.mIfCurrentIsFullscreen);
            }
        });
        this.imgError.setOnClickListener(new -$$Lambda$HVideoView$3xRysImSCHjehYZbkjXAjlNwJYY());
        this.imgUserLine.setOnClickListener(new -$$Lambda$HVideoView$zOfXedqeGnqZRRxD7pVxMzuuu68());
        this.imgSetting.setOnClickListener(new -$$Lambda$HVideoView$cMcZHOkuXHcPuhePCPJmQ8BSLBw());
        this.layoutSkip.setOnClickListener(new -$$Lambda$HVideoView$t0jIh9aAqy_Rzs4t_1wjdFIzREo());
    }

    public /* synthetic */ void lambda$setupView$1$HVideoView(View view) {
        view = this.mStatesListener;
        if (view != null) {
            view.onBackClick(isIfCurrentIsFullscreen(), isLockLand());
        }
    }

    public /* synthetic */ void lambda$setupView$2$HVideoView(View view) {
        clickVolume();
    }

    public /* synthetic */ void lambda$setupView$4$HVideoView(View view) {
        jumpVip(view);
    }

    public /* synthetic */ void lambda$setupView$5$HVideoView(View view) {
        view = this.mStatesListener;
        if (view != null) {
            view.onBackClick(isIfCurrentIsFullscreen(), isLockLand());
        }
    }

    public /* synthetic */ void lambda$setupView$6$HVideoView(View view) {
        this.mStartButton.setSelected(false);
        setViewShowState(this.rlAds, 8);
    }

    public /* synthetic */ void lambda$setupView$7$HVideoView(View view) {
        view = this.mStatesListener;
        if (view != null) {
            this.useLastSeek = true;
            if (this.isNoNetWork) {
                ToastUtils.showShort("网络不稳定，请确认链接到网络后再重试");
            } else {
                view.onRefresh();
            }
        }
    }

    public /* synthetic */ void lambda$setupView$8$HVideoView(View view) {
        if (isInPlayingState() != null) {
            view = this.mStatesListener;
            if (!(view == null || view.onCheckDoubleSpeed() == null)) {
                startSpeedUI();
            }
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

    private void initCast() {
        this.mClingDeviceCtl = new ClingDeviceCtl(getContext(), this.flClingCastContainer, this);
        this.mClingDeviceCtl.setDeviceCtlListener(new IDeviceCtlListener() {
            public void rePlay(int i) {
                i *= 1000;
                HVideoView.this.mSeekOnStart = (long) i;
                HVideoView.this.mPlayPosition = i;
                HVideoView.this.clickStartIcon();
            }

            public void showCastView() {
                super.release();
                if (HVideoView.this.mThumbImageViewLayout != null) {
                    HVideoView.this.mThumbImageViewLayout.removeAllViews();
                }
                RelativeLayout relativeLayout = HVideoView.this.rlAds;
                if (relativeLayout != null) {
                    relativeLayout.setVisibility(8);
                }
                HVideoView.this.mVideoPhoneView.destroyView();
                HVideoView.this.headerVodInfo = null;
            }
        });
        this.mClingDeviceCtl.setScreenCtlListener(new IScreenCtlListener() {
            public void toFullScreen() {
                HVideoView.this.getFullscreenButton().performClick();
            }

            public void toBack() {
                GSYVideoView gSYVideoView = HVideoView.this;
                PlayerStatesListener playerStatesListener = gSYVideoView.mStatesListener;
                if (playerStatesListener != null) {
                    playerStatesListener.onBackClick(gSYVideoView.isIfCurrentIsFullscreen(), HVideoView.this.isLockLand());
                }
            }
        });
    }

    protected void changeUiToError() {
        super.changeUiToError();
        setViewShowState(this.rlError, 0);
        setViewShowState(this.llNoNetwork, 0);
        CharSequence string = getResources().getString(R.string.hplayer_no_network);
        if (StringUtils.isNotEmpty(this.mPlayerErrorInfo)) {
            this.textError.setText(String.format("%s(%s)", new Object[]{string, this.mPlayerErrorInfo}));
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
            getBackButton().setImageResource(isIfCurrentIsFullscreen() ? R.mipmap.common_nav_back_white_shadow : R.mipmap.player_ic_arrow_down);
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
                            this.mVideoPhoneView.getSystemInfo();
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

    private void startSpeedUI() {
        hideAllWidget();
        BasePlayerDialogView videoSpeedPlayView = new VideoSpeedPlayView(getActivityContext());
        videoSpeedPlayView.setPlayerDialogCallback(new VideoSpeedPlayCallback() {
            public void speedPlay(float f, float f2, String str, String str2) {
                HVideoView.this.onVideoSpeedPlay(f, f2, str);
                HVideoView.this.playerDialogFrameLayout.dismissView();
                HVideoView.this.showTopTip((CharSequence) str2);
            }
        });
        this.playerDialogFrameLayout.addContentView(videoSpeedPlayView);
        this.playerDialogFrameLayout.setCallback(new Callback() {
            public void showControlWidget() {
                HVideoView.this.onClickUiToggle();
            }
        });
        this.playerDialogFrameLayout.setCanceledOnTouchOutside(true);
        this.playerDialogFrameLayout.show();
    }

    public void startSettingUI() {
        hideAllWidget();
        BasePlayerDialogView videoSettingView = new VideoSettingView(getActivityContext(), this.videoInfo.isLike(), this.isLocalMode, this.videoInfo.getVideoType());
        videoSettingView.setPlayerDialogCallback(new VideoSettingCallback() {
            public void isNotLoading() {
                HVideoView.this.playerDialogFrameLayout.dismissView();
                HVideoView.this.showUserLoadingDialog();
            }

            public void onCollect() {
                VideoInfo videoInfo = HVideoView.this.videoInfo;
                videoInfo.setLike(videoInfo.isLike() ^ 1);
                HVideoView.this.mStatesListener.onCollectClick();
            }

            public void onChangeSize(int i) {
                i = i == 1 ? -4 : i == 2 ? 4 : 0;
                GSYVideoType.setShowType(i);
                HVideoView.this.changeTextureViewShowType();
                if (HVideoView.this.mTextureView != 0) {
                    HVideoView.this.mTextureView.requestLayout();
                }
            }
        });
        this.playerDialogFrameLayout.addContentView(videoSettingView);
        this.playerDialogFrameLayout.setCallback(new Callback() {
            public void showControlWidget() {
                HVideoView.this.onClickUiToggle();
            }
        });
        this.playerDialogFrameLayout.setCanceledOnTouchOutside(true);
        this.playerDialogFrameLayout.show();
    }

    public void showUserLineView() {
        hideAllWidget();
        BasePlayerDialogView playerUserLineView = new PlayerUserLineView(getActivityContext());
        playerUserLineView.initRecyclerView(this.mOriginUrl);
        playerUserLineView.setPlayerDialogCallback(new IChangeLineCallback() {
            public void changeNormalLine() {
                HVideoView.this.changeUserLine(0);
            }

            public void changeVipLine() {
                HVideoView.this.changeUserLine(1);
            }

            public void changeSVipLine() {
                HVideoView.this.changeUserLine(2);
            }

            public void changeIPFS() {
                IPFSManager.getInstance().changeIpfs();
                HVideoView.this.changeUserLine(3);
            }

            public void changeCDN() {
                IPFSManager.getInstance().changeCdn(HVideoView.this.mOriginUrl);
                HVideoView.this.changeUserLine(4);
            }
        });
        this.playerDialogFrameLayout.addContentView(playerUserLineView);
        this.playerDialogFrameLayout.setCallback(new Callback() {
            public void showControlWidget() {
                HVideoView.this.onClickUiToggle();
            }
        });
        this.playerDialogFrameLayout.setCanceledOnTouchOutside(true);
        this.playerDialogFrameLayout.show();
    }

    private void changeUserLine(int i) {
        this.playerDialogFrameLayout.dismissView();
        new ChangeUserNetLine(i, this, this.mLoadingProgressBar, getGSYVideoManager(), this.viewHandler, this.viewRunnableQueue).changeLine();
        this.currentPosition = (long) getCurrentPositionWhenPlaying();
        onVideoReset();
        setSeekOnStart(this.currentPosition);
        startPlayLogic();
    }

    public void resetCollectState() {
        VideoInfo videoInfo = this.videoInfo;
        videoInfo.setLike(videoInfo.isLike() ^ 1);
        if (this.playerDialogFrameLayout.getContentView() != null && (this.playerDialogFrameLayout.getContentView() instanceof VideoSettingView)) {
            ((VideoSettingView) this.playerDialogFrameLayout.getContentView()).collectChange();
        }
    }

    public void onVideoSpeedPlay(float f, float f2, String str) {
        f2 = this.mCurrentState;
        if (f2 == 2 || f2 == 5 || f2 == 3 || f2 == 1) {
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
            view = AnimationUtil.moveTop2Self(300);
            view.setAnimationListener(new AnimationListener() {
                public void onAnimationRepeat(Animation animation) {
                }

                public void onAnimationStart(Animation animation) {
                }

                public void onAnimationEnd(Animation animation) {
                    animation = HVideoView.this;
                    Handler handler = animation.viewHandler;
                    if (handler != null) {
                        handler.postDelayed(animation.topTipShowRunnable, j);
                    }
                }
            });
            this.topTipContainer.startAnimation(view);
        }
    }

    public void showTopTip(View view) {
        showTopTip(view, 3000);
    }

    public void showTopTip(CharSequence charSequence) {
        if (!StringUtils.isEmpty(charSequence)) {
            View tipTopCommonView = new TipTopCommonView(getContext());
            tipTopCommonView.setTip(charSequence);
            showTopTip(tipTopCommonView);
        }
    }

    public int getEnlargeImageRes() {
        return R.mipmap.player_ic_fullscreen;
    }

    public int getShrinkImageRes() {
        return R.mipmap.player_ic_fullscreen;
    }

    public void lockTouchLogic() {
        if (this.mLockCurScreen) {
            this.mLockScreen.setImageResource(R.mipmap.player_ic_open);
            this.mLockCurScreen = false;
        } else {
            this.mLockScreen.setImageResource(R.mipmap.player_ic_locking);
            this.mLockCurScreen = true;
            hideAllWidget();
        }
        setLockLand(this.mLockCurScreen);
    }

    private void showPreView(final long j, int i) {
        final ImageView imageView = (ImageView) this.mPreviewLayout.findViewById(R.id.preview_image);
        ((TextView) this.mPreviewLayout.findViewById(R.id.tv_preview_time)).setText(CommonUtil.stringForTime((int) j));
        new Thread() {
            public void run() {
                super.run();
                PreviewUtils.startPrview(HVideoView.this.videoInfo.getPreviewBean(), (int) j, imageView, false);
            }
        }.start();
    }

    public void showPreViewFrame(SeekBar seekBar, int i) {
        float dimension = getResources().getDimension(R.dimen.seekbarEx);
        float width = ((((float) seekBar.getWidth()) - (dimension * 2.0f)) / 100.0f) * ((float) i);
        i = (i * getDuration()) / 100;
        int[] iArr = new int[2];
        seekBar.getLocationInWindow(iArr);
        float dimension2 = getResources().getDimension(isIfCurrentIsFullscreen() ? R.dimen.land_preview_with : R.dimen.preview_with);
        float f = ((((float) iArr[0]) + dimension) + width) - (dimension2 / 2.0f);
        showPreView((long) i, getDuration());
        LayoutParams layoutParams = (LayoutParams) this.mPreviewLayout.getLayoutParams();
        if (f < ((float) iArr[0])) {
            f = (float) iArr[0];
        }
        if (f > ((float) (iArr[0] + seekBar.getWidth())) - dimension2) {
            f = ((float) (iArr[0] + seekBar.getWidth())) - dimension2;
        }
        layoutParams.leftMargin = (int) f;
        this.mPreviewLayout.setPadding(0, 0, 0, (int) getResources().getDimension(R.dimen.margin_bottom));
        if (isIfCurrentIsFullscreen() != null) {
            this.mPreviewLayout.setPadding(0, 0, 0, (int) getResources().getDimension(R.dimen.land_margin_bottom));
        }
        this.mPreviewLayout.setLayoutParams(layoutParams);
    }

    public void onStartTrackingTouch(SeekBar seekBar) {
        super.onStartTrackingTouch(seekBar);
        cancelDismissControlViewTimer();
        if (this.mOpenPreView) {
            CardView cardView = (CardView) this.mPreviewLayout.findViewById(R.id.cv_preview);
            float dimension = getResources().getDimension(R.dimen.preview_with);
            if (isIfCurrentIsFullscreen()) {
                dimension = getResources().getDimension(R.dimen.land_preview_with);
            }
            LayoutParams layoutParams = (LayoutParams) cardView.getLayoutParams();
            layoutParams.width = (int) dimension;
            double d = (double) layoutParams.width;
            Double.isNaN(d);
            layoutParams.height = (int) (d / 1.77d);
            cardView.setLayoutParams(layoutParams);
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
        if (this.mOpenPreView != null) {
            this.mPreviewLayout.setVisibility(8);
            showMask(null);
        }
    }

    public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        super.onProgressChanged(seekBar, i, z);
        if (z && this.mOpenPreView) {
            showPreViewFrame(seekBar, i);
        }
        i = (i * getDuration()) / 100;
        if (i > 0) {
            this.mCurrentTimeTextView.setText(CommonUtil.stringForTime(i));
        }
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    protected void setProgressAndTime(int r5, int r6, int r7, int r8) {
        /*
        r4 = this;
        r0 = r4.mStatesListener;
        if (r0 == 0) goto L_0x0007;
    L_0x0004:
        r0.onBuffingUpdate(r7);
    L_0x0007:
        r0 = r4.mChangePosition;
        if (r0 == 0) goto L_0x000c;
    L_0x000b:
        return;
    L_0x000c:
        super.setProgressAndTime(r5, r6, r7, r8);
        r5 = r4.mRotate;
        r6 = 90;
        r0 = 1;
        r1 = 0;
        if (r5 == r6) goto L_0x002a;
    L_0x0017:
        r6 = 270; // 0x10e float:3.78E-43 double:1.334E-321;
        if (r5 != r6) goto L_0x001c;
    L_0x001b:
        goto L_0x002a;
    L_0x001c:
        r5 = r4.getCurrentVideoHeight();
        r6 = r4.getCurrentVideoWidth();
        if (r5 <= r6) goto L_0x0028;
    L_0x0026:
        r5 = 1;
        goto L_0x0035;
    L_0x0028:
        r5 = 0;
        goto L_0x0035;
    L_0x002a:
        r5 = r4.getCurrentVideoWidth();
        r6 = r4.getCurrentVideoHeight();
        if (r5 <= r6) goto L_0x0028;
    L_0x0034:
        goto L_0x0026;
    L_0x0035:
        r6 = "HVideoView";
        r6 = timber.log.Timber.tag(r6);
        r2 = new java.lang.StringBuilder;
        r2.<init>();
        r3 = "setProgressAndTime mRotate:";
        r2.append(r3);
        r3 = r4.mRotate;
        r2.append(r3);
        r3 = ", width:";
        r2.append(r3);
        r3 = r4.getCurrentVideoWidth();
        r2.append(r3);
        r3 = ",height:";
        r2.append(r3);
        r3 = r4.getCurrentVideoHeight();
        r2.append(r3);
        r3 = ",isIfCurrentIsFullscreen:";
        r2.append(r3);
        r3 = r4.isIfCurrentIsFullscreen();
        r2.append(r3);
        r3 = "，verticalFullInLandMode：";
        r2.append(r3);
        r3 = r4.verticalFullInLandMode;
        r2.append(r3);
        r2 = r2.toString();
        r3 = new java.lang.Object[r1];
        r6.i(r2, r3);
        r6 = r4.hasHeaderAdPlay;
        if (r6 != 0) goto L_0x0099;
    L_0x0086:
        r6 = r4.verticalScreen;
        if (r5 == r6) goto L_0x0099;
    L_0x008a:
        if (r5 == 0) goto L_0x0094;
    L_0x008c:
        r6 = r4.isIfCurrentIsFullscreen();
        if (r6 == 0) goto L_0x0094;
    L_0x0092:
        r6 = 1;
        goto L_0x0095;
    L_0x0094:
        r6 = 0;
    L_0x0095:
        r4.verticalFullInLandMode = r6;
        r4.verticalScreen = r5;
    L_0x0099:
        r5 = r4.mCurrentState;
        r6 = 7;
        if (r5 == r6) goto L_0x00f2;
    L_0x009e:
        if (r7 == r8) goto L_0x00f2;
    L_0x00a0:
        r5 = r4.hasHeaderAdPlay;
        if (r5 != 0) goto L_0x00f2;
    L_0x00a4:
        r5 = r4.startTime;
        r5 = r7 - r5;
        r6 = 1000; // 0x3e8 float:1.401E-42 double:4.94E-321;
        if (r5 < r6) goto L_0x00b3;
    L_0x00ac:
        r5 = r4.watchTime;
        r5 = r5 + r6;
        r4.watchTime = r5;
        r4.startTime = r7;
    L_0x00b3:
        r5 = r4.isLocalMode;
        if (r5 != 0) goto L_0x00df;
    L_0x00b7:
        r5 = r4.isMiniSize;
        if (r5 != 0) goto L_0x00df;
    L_0x00bb:
        r5 = r4.showTime;
        r7 = -1;
        r2 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1));
        if (r2 == 0) goto L_0x00df;
    L_0x00c3:
        r7 = r4.watchTime;
        r7 = (long) r7;
        r2 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1));
        if (r2 < 0) goto L_0x00df;
    L_0x00ca:
        r5 = r4.ivOtherAdsClose;
        r5 = r5.isSelected();
        if (r5 == 0) goto L_0x00df;
    L_0x00d2:
        r5 = r4.getCurrentState();
        r6 = 2;
        if (r5 != r6) goto L_0x00df;
    L_0x00d9:
        r4.isShowAds = r0;
        r4.updateOtherAds(r1);
        goto L_0x00e6;
    L_0x00df:
        r4.isShowAds = r1;
        r5 = 8;
        r4.updateOtherAds(r5);
    L_0x00e6:
        r5 = r4.mCurrentState;
        r6 = 6;
        if (r5 != r6) goto L_0x00f2;
    L_0x00eb:
        r5 = r4.mProgressBar;
        r6 = 100;
        r5.setProgress(r6);
    L_0x00f2:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.seven.movie.player.mvp.ui.widget.player.HVideoView.setProgressAndTime(int, int, int, int):void");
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
        if (isInPlayingState()) {
            hideAllWidget();
            BasePlayerDialogView clarityChoiceView = new ClarityChoiceView(this.mContext, this.resolutionPosition);
            clarityChoiceView.setData(this.resourceList);
            clarityChoiceView.setPlayerDialogCallback(new -$$Lambda$HVideoView$mqg97aSO16SsXlVFqh-kniErWr4());
            this.playerDialogFrameLayout.addContentView(clarityChoiceView);
            this.playerDialogFrameLayout.hasNoTitle().setCanceledOnTouchOutside(true).show();
        }
    }

    public /* synthetic */ void lambda$showResolution$14$HVideoView(int i) {
        ResourceEntity resourceEntity = (ResourceEntity) this.resourceList.get(i);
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
                    this.currentPosition = (long) getCurrentPositionWhenPlaying();
                }
                onVideoReset();
                String provideResource = this.mStatesListener.provideResource(resourceEntity.getResolution());
                IPFSManager.getInstance().addMovie(getMovieLabel(), provideResource);
                setUp(provideResource, this.mCache, this.mCachePath, this.mTitle);
                startPlayLogic();
                setSeekOnStart(this.currentPosition);
                this.tvResolution.setText(resourceEntity.getName());
                CharSequence spannableString = new SpannableString(String.format("已成功切换到%s", new Object[]{resourceEntity.getName()}));
                spannableString.setSpan(new ForegroundColorSpan(ArmsUtils.getColor(getContext(), R.color.color_theme2)), 6, spannableString.length(), 34);
                spannableString.setSpan(new StyleSpan(1), 6, spannableString.length(), 34);
                showTopTip(spannableString);
            }
        }
        this.playerDialogFrameLayout.dismissView();
    }

    public void clickVolume() {
        this.isNoVolume ^= 1;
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
            getBackButton().setImageResource(R.mipmap.common_nav_back_white_shadow);
            this.ivBack.setImageResource(R.mipmap.common_nav_back_white_shadow);
        }
        this.playerDialogFrameLayout.displayInScreenOrientation(true);
        showTopInfo(this.verticalScreen ^ true);
        ClingDeviceCtl clingDeviceCtl = this.mClingDeviceCtl;
        if (clingDeviceCtl != null) {
            clingDeviceCtl.showHorizontalView();
        }
    }

    public void quiteFullScreen() {
        this.isMiniSize = false;
        this.verticalFullInLandMode = false;
        setViewShowState(this.mFullscreenButton, 0);
        setViewShowState(this.ivLogo, 0);
        if (!this.isNormal) {
            getBackButton().setImageResource(R.mipmap.player_ic_arrow_down);
            this.ivBack.setImageResource(R.mipmap.player_ic_arrow_down);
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
        int i;
        ImageView imageView;
        LinearLayout linearLayout = this.titleLayout;
        int i2 = 8;
        if (!z) {
            if (!this.isLocalMode) {
                i = 8;
                linearLayout.setVisibility(i);
                linearLayout = this.phoneInfoLayout;
                i = (z || this.isLocalMode) ? 8 : 0;
                linearLayout.setVisibility(i);
                imageView = this.imgSetting;
                if (!z) {
                    if (this.isLocalMode) {
                        i = 8;
                        imageView.setVisibility(i);
                        imageView = this.imgShare;
                        if (!z) {
                            if (!this.isLocalMode) {
                                i = 8;
                                imageView.setVisibility(i);
                                imageView = this.imgError;
                                if (!z) {
                                    if (!this.isLocalMode) {
                                        i2 = 0;
                                    }
                                }
                                imageView.setVisibility(i2);
                            }
                        }
                        i = 0;
                        imageView.setVisibility(i);
                        imageView = this.imgError;
                        if (z) {
                            if (!this.isLocalMode) {
                                i2 = 0;
                            }
                        }
                        imageView.setVisibility(i2);
                    }
                }
                i = 0;
                imageView.setVisibility(i);
                imageView = this.imgShare;
                if (z) {
                    if (!this.isLocalMode) {
                        i = 8;
                        imageView.setVisibility(i);
                        imageView = this.imgError;
                        if (z) {
                            if (!this.isLocalMode) {
                                i2 = 0;
                            }
                        }
                        imageView.setVisibility(i2);
                    }
                }
                i = 0;
                imageView.setVisibility(i);
                imageView = this.imgError;
                if (z) {
                    if (!this.isLocalMode) {
                        i2 = 0;
                    }
                }
                imageView.setVisibility(i2);
            }
        }
        i = 0;
        linearLayout.setVisibility(i);
        linearLayout = this.phoneInfoLayout;
        if (z) {
        }
        linearLayout.setVisibility(i);
        imageView = this.imgSetting;
        if (z) {
            if (this.isLocalMode) {
                i = 8;
                imageView.setVisibility(i);
                imageView = this.imgShare;
                if (z) {
                    if (!this.isLocalMode) {
                        i = 8;
                        imageView.setVisibility(i);
                        imageView = this.imgError;
                        if (z) {
                            if (!this.isLocalMode) {
                                i2 = 0;
                            }
                        }
                        imageView.setVisibility(i2);
                    }
                }
                i = 0;
                imageView.setVisibility(i);
                imageView = this.imgError;
                if (z) {
                    if (!this.isLocalMode) {
                        i2 = 0;
                    }
                }
                imageView.setVisibility(i2);
            }
        }
        i = 0;
        imageView.setVisibility(i);
        imageView = this.imgShare;
        if (z) {
            if (!this.isLocalMode) {
                i = 8;
                imageView.setVisibility(i);
                imageView = this.imgError;
                if (z) {
                    if (!this.isLocalMode) {
                        i2 = 0;
                    }
                }
                imageView.setVisibility(i2);
            }
        }
        i = 0;
        imageView.setVisibility(i);
        imageView = this.imgError;
        if (z) {
            if (!this.isLocalMode) {
                i2 = 0;
            }
        }
        imageView.setVisibility(i2);
    }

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
        relativeLayout = this.rlAds;
        if (relativeLayout != null) {
            relativeLayout.setVisibility(8);
        }
        this.mVideoPhoneView.destroyView();
        this.headerVodInfo = null;
    }

    public void onNormalSize() {
        this.isMiniSize = false;
        setViewShowState(this.ivLogo, 0);
        if (getCurrentState() == 6) {
            changeUiToCompleteShow();
        }
        int i = (getCurrentState() == 5 && this.mStartButton.isSelected()) ? 0 : 8;
        updateAdsState(i);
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

    public void hideAllWidget() {
        super.hideAllWidget();
        setViewShowState(this.tvVolume, 4);
        if (this.isMiniSize) {
            setViewShowState(this.ivLogo, 8);
        }
    }

    protected void onClickUiToggle() {
        if (this.mIfCurrentIsFullscreen) {
            ImmersionBar.with((Activity) getContext()).fullScreen(true).init();
        }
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
                imageView.setImageResource(R.mipmap.player_ic_pause);
            } else {
                imageView.setImageResource(R.mipmap.player_ic_play);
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

    protected void changeUiToNormal() {
        super.changeUiToNormal();
    }

    protected void changeUiToCompleteShow() {
        super.changeUiToCompleteShow();
        View view = this.mLoadingProgressBar;
        if (view instanceof LoadingView) {
            ((LoadingView) view).releaseLoading();
        }
    }

    protected void changeUiToPauseShow() {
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
        this.mThumbImageViewLayout.setOnClickListener(new OnClickListener() {
            public void onClick(View view) {
            }
        });
    }

    protected void changeUiToPauseClear() {
        super.changeUiToPauseClear();
    }

    protected void changeUiToPlayingBufferingShow() {
        super.changeUiToPlayingBufferingShow();
        setViewShowState(this.tvVolume, 0);
        setViewShowState(this.ivCover, 8);
        View view = this.mLoadingProgressBar;
        if (view instanceof LoadingView) {
            ((LoadingView) view).startLoading();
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
        setViewShowState(this.ivCover, 8);
        if (this.isMiniSize) {
            hideAllWidget();
        }
        View view = this.mLoadingProgressBar;
        if (view instanceof LoadingView) {
            ((LoadingView) view).releaseLoading();
        }
    }

    protected void changeUiToPlayingClear() {
        super.changeUiToPlayingClear();
        setViewShowState(this.tvVolume, 4);
    }

    @SuppressLint({"MissingPermission"})
    public void setStateAndUi(int i) {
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
            onNoNetwork(0);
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
                PlayerAdsSizeLayoutUtils.onLayoutOtherAds(isIfCurrentIsFullscreen(), getContext(), this.rlOtherAds);
            }
            setViewShowState(this.rlOtherAds, i);
        }
    }

    public void updateAdsState(int i) {
        if (!this.adModel) {
            return;
        }
        if (!this.mLockCurScreen) {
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

    public void setStatusListener(PlayerStatesListener playerStatesListener) {
        this.mStatesListener = playerStatesListener;
    }

    public void updateVideoAddr(List<ResourceEntity> list) {
        Collections.reverse(list);
        this.resourceList = list;
    }

    public int getPlayResolution() {
        if (ArrayUtils.isEmpty(this.resourceList)) {
            return 0;
        }
        int resolution;
        String str = "";
        if (!this.isLocalMode) {
            PVideoDetail pVideoDetail = this.videoDetail;
            if (pVideoDetail != null) {
                str = pVideoDetail.getDefaultSharpness();
            }
        }
        VideoType videoType = new VideoType();
        if (this.isLocalMode) {
            resolution = ((ResourceEntity) this.resourceList.get(0)).getResolution();
        } else {
            resolution = videoType.choiceResolution(this.resourceList, str);
        }
        if (resolution != 0) {
            return resolution;
        }
        if (!this.isLocalMode) {
            ToastUtils.showShort("获取分辨率出错，请重试");
            onNoResolution(null);
        }
        return 0;
    }

    public void setResourceAndPlay(List<ResourceEntity> list, String str, File file, boolean z) {
        setTitle(str);
        resetParams();
        Collections.reverse(list);
        this.resourceList = list;
        if (this.resourceList.size() > null) {
            str = getPlayResolution();
            this.resolutionPosition = str;
            if (str != null) {
                int i;
                this.isNoResolution = false;
                for (i = 0; i < list.size(); i++) {
                    if (((ResourceEntity) list.get(i)).getResolution() == str) {
                        this.tvResolution.setText(((ResourceEntity) list.get(i)).getName());
                        break;
                    }
                }
                this.ivOtherAdsClose.setSelected(true);
                this.isNoVip = false;
                i = this.lastPosition;
                if (i > 0) {
                    setSeekOnStart((long) i);
                    this.lastPosition = 0;
                }
                onNormal();
                this.tvResolution.setOnClickListener(new -$$Lambda$HVideoView$yMQTKOTt05g6k6BWtZAxZ594yW4());
                playUrl(z ? ((ResourceEntity) list.get(getResolution(list, str))).getUrl() : this.mStatesListener.provideResource(str), true, file);
            }
        }
    }

    public /* synthetic */ void lambda$setResourceAndPlay$15$HVideoView(View view) {
        if (this.mStatesListener != null && this.isLocalMode == null) {
            showResolution();
        }
    }

    public int getResolution(List<ResourceEntity> list, int i) {
        for (int i2 = 0; i2 < list.size(); i2++) {
            if (((ResourceEntity) list.get(i2)).getResolution() == i) {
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
        this.currentPosition = 0;
        this.startTime = 0;
        this.watchTime = 0;
        this.isShowAds = false;
    }

    public void setResourceAndPlay(List<ResourceEntity> list, String str) {
        setResourceAndPlay(list, str, null, false);
    }

    public void setTitle(String str) {
        TextView textView = (TextView) this.titleLayout.findViewById(R.id.tv_video_title);
        textView.setText(str);
        textView.setEllipsize(TruncateAt.MARQUEE);
        textView.setSingleLine(true);
        textView.setSelected(true);
        this.mTitle = str;
    }

    public void onNoNetwork(String str) {
        if (this.isLocalMode == null) {
            onVideoReset();
            this.isNoNetWork = true;
            String string = getResources().getString(R.string.hplayer_no_network);
            this.textError.setText(String.format("%s(%s)", new Object[]{string, "n:103,p:-10000"}));
            if (this.isMiniSize == null) {
                setViewShowState(this.llNoVip, this.isNoVip ? 0 : 8);
                setViewShowState(this.llNoNetwork, 0);
                setViewShowState(this.rlError, 0);
                setViewShowState(this.ivLogo, 8);
            }
        }
    }

    public void onNoResolution(String str) {
        if (this.isLocalMode == null) {
            onVideoReset();
            this.isNoResolution = true;
            String string = getResources().getString(R.string.hplayer_no_network);
            this.textError.setText(String.format("%s(%s)", new Object[]{string, "n:170,p:-10000"}));
            if (this.isMiniSize == null) {
                setViewShowState(this.llNoNetwork, 0);
                setViewShowState(this.rlError, 0);
                setViewShowState(this.ivLogo, 8);
            }
        }
    }

    public void onNoVip() {
        this.isNoVip = true;
        setViewShowState(this.llNoVip, 0);
        setViewShowState(this.llNoNetwork, 8);
        setViewShowState(this.rlError, 0);
        setViewShowState(this.ivLogo, 8);
        if (!this.isMiniSize) {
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

    public void onNormal(boolean z) {
        if (z) {
            this.isNoNetWork = false;
            int i = 8;
            setViewShowState(this.llNoVip, this.isNoVip ? 0 : 8);
            setViewShowState(this.llNoNetwork, 8);
            View view = this.rlError;
            if (this.isNoVip) {
                i = 0;
            }
            setViewShowState(view, i);
            if (!this.isNoVip) {
                int i2 = this.mCurrentState;
                if ((i2 == 7 || i2 == 0) && this.mStatesListener.checkPlayerStateCanPlay()) {
                    if (!this.hasHeaderAdPlay) {
                        i2 = this.lastPosition;
                        if (i2 > 0) {
                            setSeekOnStart((long) i2);
                            this.lastPosition = 0;
                        }
                    }
                    startPlayLogic();
                }
            }
        }
    }

    public void jumpVip(View view) {
        EventBus.getDefault().post("", EventBusHub.JUMP_TO_VIP);
    }

    public void setAdsUrl(String str) {
        this.adModel = true;
        HImageConfig hImageConfig = new HImageConfig(getContext());
        hImageConfig.providerPlaceholderPosterHorizontal();
        hImageConfig.loadRounderImage(this.ivAds, str, 6);
    }

    public void setOtherAdsUrl(String str, long j) {
        this.otherAdsModel = true;
        new HImageConfig(getContext()).loadRounderImage(this.ivOtherAds, str, 6);
        this.showTime = j * 1000;
    }

    public void toggleVolume(boolean z) {
        this.isNoVolume = z;
        toggleVolume();
        this.tvVolume.setImageResource(z ? R.mipmap.player_ic_volume_close : R.mipmap.player_ic_volume_open);
    }

    public void toggleVolume() {
        this.tvVolume.setImageResource(this.isNoVolume ? R.mipmap.player_ic_volume_close : R.mipmap.player_ic_volume_open);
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

    public void setOnLongClickListener(@Nullable OnLongClickListener onLongClickListener) {
        super.setOnLongClickListener(onLongClickListener);
    }

    public void setVideoInfo(VideoInfo videoInfo) {
        this.videoInfo = videoInfo;
    }

    public VideoInfo getVideoInfo() {
        return this.videoInfo;
    }

    public void setNotLoginDescVisible(boolean z) {
        this.tvNotLoginDesc.setVisibility(z ? false : true);
    }

    @Subscriber(tag = "net_wifi_connected")
    public void onNetWorkConWifi(NetworkType networkType) {
        this.isNoNetWork = null;
    }

    @Subscriber(tag = "net_mobile_connected")
    public void onNetWorkConMobile(NetworkType networkType) {
        this.isNoNetWork = null;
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
            this.loginDialog.setLeftOnClickListener(new -$$Lambda$HVideoView$x3TvrrH8EtcoPH2z5t7RK0FpX6U());
            this.loginDialog.setRightOnClickListener(new -$$Lambda$HVideoView$U8lh26qPc1b3kM1MfeETR9Vap2k());
            this.loginDialog.setOnCancelListener(new OnCancelListener() {
                public void onCancel(DialogInterface dialogInterface) {
                    dialogInterface = HVideoView.this;
                    if (!dialogInterface.isPaused) {
                        dialogInterface.onVideoResume();
                    }
                }
            });
            this.loginDialog.setOnDismissListener(new OnDismissListener() {
                public void onDismiss(DialogInterface dialogInterface) {
                    HVideoView.this.isShowPauseAd = true;
                }
            });
        }
        this.loginDialog.show();
    }

    public /* synthetic */ void lambda$showUserLoadingDialog$16$HVideoView(View view) {
        if (this.isPaused == null) {
            onVideoResume();
        }
    }

    public /* synthetic */ void lambda$showUserLoadingDialog$17$HVideoView(View view) {
        view = new Bundle();
        view.putInt("type", 1);
        Utils.navigation(this.mContext, RouterHub.USER_NEW_LOGIN_ACTIVITY, view);
    }

    public boolean checkUserPermission(String str) {
        if (SessionManager.getDefault().isFreePlayPermissions()) {
            return true;
        }
        showPromotionShareDialog(str);
        return null;
    }

    public void showPromotionShareDialog(String str) {
        this.isShowPauseAd = false;
        this.isPaused = getPlayerState() == 5;
        super.onVideoPause();
        if (this.jumpDialog == null) {
            this.jumpDialog = new JumpDialog(getContext(), true, false);
            this.jumpDialog.setRightText("立即分享");
            this.jumpDialog.onCancelClickListener(new OnClickListener() {
                public void onClick(View view) {
                    view = HVideoView.this;
                    if (!view.isPaused) {
                        view.onVideoResume();
                    }
                }
            });
            this.jumpDialog.onConfirmClickListener(new OnClickListener() {
                public void onClick(View view) {
                    StartActivityUtils.userPromotion();
                }
            });
            this.jumpDialog.onTipCliclistener(null, ChannelInfoMgr.getPaySwitch(), new OnClickListener() {
                public void onClick(View view) {
                    EventBus.getDefault().post("", EventBusHub.JUMP_TO_VIP);
                }
            });
            this.jumpDialog.setOnCancelListener(new OnCancelListener() {
                public void onCancel(DialogInterface dialogInterface) {
                    dialogInterface = HVideoView.this;
                    if (!dialogInterface.isPaused) {
                        dialogInterface.onVideoResume();
                    }
                }
            });
            this.jumpDialog.setOnDismissListener(new OnDismissListener() {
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
        if (ipfsMapBean == null) {
            return "";
        }
        return ipfsMapBean.getLabel(this.resolutionPosition);
    }

    public void setVideoDetail(PVideoDetail pVideoDetail) {
        this.videoDetail = pVideoDetail;
    }

    public void setNormal(boolean z) {
        this.isNormal = z;
    }
}
