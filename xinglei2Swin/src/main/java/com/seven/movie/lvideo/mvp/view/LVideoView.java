package com.seven.movie.lvideo.mvp.view;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.ImageView.ScaleType;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.RelativeLayout.LayoutParams;
import android.widget.SeekBar;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.request.target.CustomViewTarget;
import com.bumptech.glide.request.transition.Transition;
import com.common.use.util.AnimatorUtils;
import com.common.use.util.StringUtils;
import com.common.use.util.ToastUtils;
import com.danikula.videocache.proxy.ProxyCacheDefaultManager;
import com.jess.arms.http.imageloader.glide.GlideApp;
import com.jess.arms.utils.ArmsUtils;
import com.seven.movie.commonres.image.HImageConfig;
import com.seven.movie.commonres.utils.AnimationUtil;
import com.seven.movie.commonsdk.core.EventBusHub.PLAY_SCREEN;
import com.seven.movie.commonservice.dialog.service.AuditListener;
import com.seven.movie.commonservice.lvideo.LVideoManager;
import com.seven.movie.commonservice.player.PlayerManager;
import com.seven.movie.lvideo.R;
import com.seven.movie.lvideo.mvp.mgr.LVideoPlayerManager;
import com.seven.movie.player.mvp.ui.widget.AuditNewView;
import com.seven.movie.player.mvp.ui.widget.BasePlayerDialogView;
import com.seven.movie.player.mvp.ui.widget.PlayerDialogFrameLayout;
import com.shuyu.gsyvideoplayer.GSYVideoManager;
import com.shuyu.gsyvideoplayer.utils.CommonUtil;
import com.shuyu.gsyvideoplayer.utils.GSYVideoType;
import com.shuyu.gsyvideoplayer.video.HVideoPlayer;
import com.video.ipfs.IPFSManager;
import java.util.ArrayList;
import org.jetbrains.annotations.NotNull;
import org.simple.eventbus.EventBus;

public class LVideoView extends HVideoPlayer {
    private static final String PLAY_TAG = "LVIDEO";
    private static final String TAG = "LVideoView";
    private boolean hasLoadingAnimation;
    private ImageView imgStart;
    private boolean isFirstLoop;
    private boolean isLoopPlay;
    public RelativeLayout layoutSeek;
    private LinearLayout llTimeContainer;
    private ImageView mCoverImage;
    private String playTypeTag;
    private PlayerDialogFrameLayout playerDialogFrameLayout;
    private int sRotate;
    private int totalTime;
    private boolean verticalScreen;
    private LVideoView$LVideoActionCallBack videoActionCallBack;
    private View viewVideoLoading;

    protected boolean backFromFull(Context context) {
        return false;
    }

    protected void changeUiToCompleteClear() {
    }

    protected void changeUiToPreparingShow() {
    }

    public LVideoView(Context context) {
        super(context);
        this.playTypeTag = "LVideo";
        this.hasLoadingAnimation = null;
        this.isFirstLoop = true;
        this.isLoopPlay = true;
    }

    public LVideoView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.playTypeTag = "LVideo";
        this.hasLoadingAnimation = null;
        this.isFirstLoop = true;
    }

    public int getLayoutId() {
        return R.layout.view_video_little;
    }

    protected void init(Context context) {
        super.init(context);
        GSYVideoType.setShowType(0);
        this.imgStart = (ImageView) findViewById(R.id.img_start);
        this.mCoverImage = (ImageView) findViewById(R.id.img_thumb);
        this.viewVideoLoading = findViewById(R.id.view_loading);
        this.playerDialogFrameLayout = (PlayerDialogFrameLayout) findViewById(R.id.player_dialog_container);
        this.imgStart.setOnClickListener(new LVideoView$1(this));
        this.llTimeContainer = (LinearLayout) findViewById(R.id.ll_lv_time_container);
        if (this.mThumbImageViewLayout != null) {
            int i = this.mCurrentState;
            if (i == -1 || i == 0 || i == 7) {
                this.mThumbImageViewLayout.setVisibility(0);
            }
        }
        initViewSeek();
        setProgressBarLocal();
    }

    protected void resolveUIState(int i) {
        super.resolveUIState(i);
        if (i == 2) {
            GSYVideoManager.instance().playRecord().setLooper(true);
        }
    }

    public void initViewSeek() {
        this.layoutSeek = (RelativeLayout) findViewById(R.id.view_seek);
        this.layoutSeek.setOnTouchListener(new LVideoView$2(this));
    }

    public void seekToBottom() {
        LayoutParams layoutParams = (LayoutParams) this.layoutSeek.getLayoutParams();
        layoutParams.height = ArmsUtils.dip2px(getContext(), 30.0f);
        layoutParams.bottomMargin = ArmsUtils.dip2px(getContext(), 0.0f);
        this.layoutSeek.setPadding(0, 0, 0, ArmsUtils.dip2px(getContext(), 25.0f));
        this.layoutSeek.setLayoutParams(layoutParams);
    }

    public void onPrepared() {
        super.onPrepared();
        int i = 0;
        if (this.hasLoadingAnimation) {
            this.mCoverImage.setVisibility(0);
            this.viewVideoLoading.setVisibility(0);
        } else {
            this.mCoverImage.setVisibility(8);
            this.viewVideoLoading.setVisibility(8);
        }
        if (LVideoPlayerManager.SHOW_FULL) {
            this.verticalScreen = getCurrentVideoHeight() > getCurrentVideoWidth();
            if (this.verticalScreen) {
                i = 4;
            }
            GSYVideoType.setShowType(i);
            changeTextureViewShowType();
        }
    }

    protected void changeUiToNormal() {
        super.changeUiToNormal();
    }

    protected void changeUiToPlayingBufferingShow() {
        showLoading();
    }

    protected void changeUiToCompleteShow() {
        if (!this.isLoopPlay) {
            this.imgStart.setVisibility(0);
        }
    }

    protected void touchDoubleUp(MotionEvent motionEvent) {
        LVideoView$LVideoActionCallBack lVideoView$LVideoActionCallBack = this.videoActionCallBack;
        if (lVideoView$LVideoActionCallBack != null) {
            lVideoView$LVideoActionCallBack.touchDoubleUp(motionEvent.getX(), motionEvent.getY());
        }
    }

    protected void changeUiToPauseShow() {
        this.imgStart.setVisibility(0);
    }

    protected void changeUiToPlayingShow() {
        this.imgStart.setVisibility(8);
        if (this.hasLoadingAnimation) {
            startPlayNowAnimation();
            hiddenLoading();
        }
        LVideoView$LVideoActionCallBack lVideoView$LVideoActionCallBack = this.videoActionCallBack;
        if (lVideoView$LVideoActionCallBack != null) {
            lVideoView$LVideoActionCallBack.onPlayNow();
        }
    }

    protected void changeUiToError() {
        super.changeUiToError();
        setViewShowState(this.mThumbImageViewLayout, 0);
        ToastUtils.showShort("播放失败");
        LVideoView$LVideoActionCallBack lVideoView$LVideoActionCallBack = this.videoActionCallBack;
        if (lVideoView$LVideoActionCallBack != null) {
            lVideoView$LVideoActionCallBack.onPlayError();
        }
    }

    protected void onClickUiToggle() {
        super.onClickUiToggle();
        start();
    }

    private void startPlayNowAnimation() {
        if (this.isFirstLoop) {
            AnimationUtil.doActionListener(this.mCoverImage, AnimatorUtils.ALPHA, 1.0f, 0.0f, 500, new LVideoView$3(this));
            return;
        }
        hiddenThumbImage();
    }

    public void onAutoCompletion() {
        onFinish(true);
    }

    public void onCompletion() {
        onFinish(false);
    }

    private void onFinish(boolean z) {
        if (z) {
            super.onAutoCompletion();
        } else {
            super.onCompletion();
        }
        changeUiToNormal();
        ProxyCacheDefaultManager.getInstance().clearMemCache();
        this.isFirstLoop = false;
        showThumbImage();
        if (this.isLoopPlay) {
            new Handler().postDelayed(new LVideoView$4(this), 0);
            return;
        }
        LVideoView$LVideoActionCallBack lVideoView$LVideoActionCallBack = this.videoActionCallBack;
        if (lVideoView$LVideoActionCallBack != null) {
            lVideoView$LVideoActionCallBack.onCompletion(z);
        }
    }

    public void uiToPlayingShow() {
        super.changeUiToPlayingShow();
    }

    public void loadImage(String str) {
        showThumbImage();
        GlideApp.with(this.mContext).load(new HImageConfig(this.mContext).getImgUrl(str)).placeholder(R.mipmap.iv_player_img_default).error(R.mipmap.iv_player_img_default).fallback(R.mipmap.iv_player_img_default).into(new CustomViewTarget<ImageView, Drawable>(this.mCoverImage) {
            public void onLoadFailed(@Nullable Drawable drawable) {
            }

            protected void onResourceCleared(@Nullable Drawable drawable) {
            }

            public void onResourceReady(@NonNull Drawable drawable, @Nullable Transition<? super Drawable> transition) {
                transition = ((BitmapDrawable) drawable).getBitmap();
                if (LVideoPlayerManager.SHOW_FULL) {
                    LVideoView.this.mCoverImage.setScaleType(transition.getWidth() < transition.getHeight() ? ScaleType.CENTER_CROP : ScaleType.FIT_CENTER);
                }
                LVideoView.this.mCoverImage.setImageDrawable(drawable);
            }
        });
    }

    public String getKey() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.playTypeTag);
        stringBuilder.append(TAG);
        stringBuilder.append(this.mPlayPosition);
        stringBuilder.append(this.mPlayTag);
        return stringBuilder.toString();
    }

    public void setRotate(int i) {
        super.setRotate(i);
        this.sRotate = i;
    }

    public void start() {
        setRotate(this.sRotate);
        clickStartIcon();
    }

    public void playUrl(int i, String str, String str2) {
        PlayerManager.getInstance().onRelease();
        EventBus.getDefault().post("", PLAY_SCREEN.CLOSE_VIDEO);
        setNeedShowWifiTip(false);
        if (StringUtils.isNotEmpty(str2)) {
            IPFSManager.getInstance().addMovie(str2, str);
        }
        GSYVideoManager.instance().playRecord().setLooper(false);
        prepare(String.valueOf(i), str);
        start();
    }

    public void prepare(String str, String str2) {
        this.playTypeTag = str;
        setPlayTag(PLAY_TAG);
        setUp(str2, true, "");
        setRotateViewAuto(false);
        setLockLand(false);
        setNeedLockFull(false);
        setShowFullAnimation(false);
        setReleaseWhenLossAudio(false);
        setIsTouchWiget(false);
    }

    protected void setProgressAndTime(int i, int i2, int i3, int i4) {
        super.setProgressAndTime(i, i2, i3, i4);
        this.totalTime = i4;
        this.mProgressBar.setProgress(i);
    }

    public void onStartTrackingTouch(SeekBar seekBar) {
        super.onStartTrackingTouch(seekBar);
        this.llTimeContainer.setVisibility(0);
        onVideoPause();
        seekBar = this.videoActionCallBack;
        if (seekBar != null) {
            seekBar.startTrackingTouch();
        }
    }

    public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        super.onProgressChanged(seekBar, i, z);
        if (z) {
            this.mCurrentTimeTextView.setText(CommonUtil.stringForTime((this.totalTime * i) / 100));
        }
    }

    public void onStopTrackingTouch(SeekBar seekBar) {
        super.onStopTrackingTouch(seekBar);
        this.llTimeContainer.setVisibility(8);
        onVideoResume(null);
        seekBar = this.videoActionCallBack;
        if (seekBar != null) {
            seekBar.stopTrackingTouch();
        }
    }

    public void setProgressBarLocal() {
        if (!LVideoManager.getInstance().isFullScreenPlay()) {
            LayoutParams layoutParams = (LayoutParams) this.layoutSeek.getLayoutParams();
            layoutParams.bottomMargin = ArmsUtils.dip2px(getContext(), 50.0f);
            this.layoutSeek.setLayoutParams(layoutParams);
        }
    }

    private void showLoading() {
        if (this.hasLoadingAnimation) {
            this.viewVideoLoading.setVisibility(0);
            this.viewVideoLoading.startAnimation(AnimationUtils.loadAnimation(getContext(), R.anim.scale_loading));
        }
    }

    private void hiddenLoading() {
        if (this.hasLoadingAnimation) {
            this.viewVideoLoading.clearAnimation();
            this.viewVideoLoading.setVisibility(4);
        }
    }

    private void showThumbImage() {
        if (this.hasLoadingAnimation) {
            post(new LVideoView$6(this));
        }
    }

    private void hiddenThumbImage() {
        if (this.hasLoadingAnimation) {
            post(new LVideoView$7(this));
        }
    }

    public void showPlayingBufferTimeout() {
        super.showPlayingBufferTimeout();
        LVideoView$LVideoActionCallBack lVideoView$LVideoActionCallBack = this.videoActionCallBack;
        if (lVideoView$LVideoActionCallBack != null) {
            lVideoView$LVideoActionCallBack.showCatonChangeLine();
        }
    }

    public void reviewReasonView(Activity activity, int i, final AuditListener auditListener) {
        hideAllWidget();
        BasePlayerDialogView auditNewView = new AuditNewView(activity, i);
        auditNewView.setRightOnClickListener(new AuditListener() {
            public void isSelectData(boolean z) {
            }

            public void getAuditData(@NotNull ArrayList<Integer> arrayList) {
                auditListener.getAuditData(arrayList);
            }

            public void dismiss() {
                LVideoView.this.playerDialogFrameLayout.dismissView();
            }
        });
        this.playerDialogFrameLayout.addContentView(auditNewView);
        this.playerDialogFrameLayout.setCanceledOnTouchOutside(1);
        this.playerDialogFrameLayout.showFull().show();
    }

    public void onPlayErrorInfo(int i, String str) {
        super.onPlayErrorInfo(i, str);
    }

    public void onChangePlay() {
        int currentPositionWhenPlaying = getCurrentPositionWhenPlaying();
        onVideoReset();
        setSeekOnStart((long) currentPositionWhenPlaying);
        startPlayLogic();
    }

    public void setHasLoadingAnimation(boolean z) {
        this.hasLoadingAnimation = z;
    }

    public void setLoopPlay(boolean z) {
        this.isLoopPlay = z;
        GSYVideoManager.instance().playRecord().setLooper(z);
    }

    public void setVideoActionCallBack(LVideoView$LVideoActionCallBack lVideoView$LVideoActionCallBack) {
        this.videoActionCallBack = lVideoView$LVideoActionCallBack;
    }

    public boolean isFirstLoop() {
        return this.isFirstLoop;
    }

    public String getOriginUrl() {
        return this.mOriginUrl;
    }
}
