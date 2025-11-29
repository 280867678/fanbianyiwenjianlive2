package com.seven.movie.lvideo.mvp.view;

import android.animation.Animator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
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
import com.jess.arms.http.imageloader.glide.GlideRequest;
import com.jess.arms.utils.ArmsUtils;
import com.seven.movie.commonres.image.HImageConfig;
import com.seven.movie.commonres.utils.AnimationUtil;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonservice.dialog.service.AuditListener;
import com.seven.movie.commonservice.lvideo.LVideoManager;
import com.seven.movie.commonservice.player.PlayerManager;
import com.seven.movie.lvideo.C4717R;
import com.seven.movie.lvideo.mvp.mgr.LVideoPlayerManager;
import com.seven.movie.player.mvp.p099ui.widget.AuditNewView;
import com.seven.movie.player.mvp.p099ui.widget.PlayerDialogFrameLayout;
import com.shuyu.gsyvideoplayer.GSYVideoManager;
import com.shuyu.gsyvideoplayer.utils.CommonUtil;
import com.shuyu.gsyvideoplayer.utils.GSYVideoType;
import com.shuyu.gsyvideoplayer.video.HVideoPlayer;
import com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView;
import com.video.ipfs.IPFSManager;
import java.util.ArrayList;
import org.jetbrains.annotations.NotNull;
import org.simple.eventbus.EventBus;

/* loaded from: classes14.dex */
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
    private LVideoActionCallBack videoActionCallBack;
    private View viewVideoLoading;

    /* loaded from: classes14.dex */
    public interface LVideoActionCallBack {
        void onCompletion(boolean z);

        void onPlayError();

        void onPlayNow();

        void onReloadAndPlay();

        void showCatonChangeLine();

        void startTrackingTouch();

        void stopTrackingTouch();

        void touchDoubleUp(float f, float f2);
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    protected boolean backFromFull(Context context) {
        return false;
    }

    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer
    protected void changeUiToCompleteClear() {
    }

    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    protected void changeUiToPreparingShow() {
    }

    public LVideoView(Context context) {
        super(context);
        this.playTypeTag = "LVideo";
        this.hasLoadingAnimation = false;
        this.isFirstLoop = true;
        this.isLoopPlay = true;
    }

    public LVideoView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.playTypeTag = "LVideo";
        this.hasLoadingAnimation = false;
        this.isFirstLoop = true;
    }

    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    public int getLayoutId() {
        return C4717R.C4724layout.view_video_little;
    }

    @Override // com.shuyu.gsyvideoplayer.video.HVideoPlayer, com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    protected void init(Context context) {
        int i;
        super.init(context);
        GSYVideoType.setShowType(0);
        this.imgStart = (ImageView) findViewById(C4717R.C4722id.img_start);
        this.mCoverImage = (ImageView) findViewById(C4717R.C4722id.img_thumb);
        this.viewVideoLoading = findViewById(C4717R.C4722id.view_loading);
        this.playerDialogFrameLayout = (PlayerDialogFrameLayout) findViewById(C4717R.C4722id.player_dialog_container);
        this.imgStart.setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.lvideo.mvp.view.LVideoView.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                LVideoView.this.start();
            }
        });
        this.llTimeContainer = (LinearLayout) findViewById(C4717R.C4722id.ll_lv_time_container);
        if (this.mThumbImageViewLayout != null && ((i = this.mCurrentState) == -1 || i == 0 || i == 7)) {
            this.mThumbImageViewLayout.setVisibility(0);
        }
        initViewSeek();
        setProgressBarLocal();
    }

    @Override // com.shuyu.gsyvideoplayer.video.HVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    protected void resolveUIState(int i) {
        super.resolveUIState(i);
        if (i == 2) {
            GSYVideoManager.instance().playRecord().setLooper(true);
        }
    }

    public void initViewSeek() {
        this.layoutSeek = (RelativeLayout) findViewById(C4717R.C4722id.view_seek);
        this.layoutSeek.setOnTouchListener(new View.OnTouchListener() { // from class: com.seven.movie.lvideo.mvp.view.LVideoView.2
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                float f;
                Rect rect = new Rect();
                ((GSYVideoControlView) LVideoView.this).mProgressBar.getHitRect(rect);
                if (motionEvent.getY() < rect.top - 500 || motionEvent.getY() > rect.bottom + 500) {
                    return false;
                }
                float height = rect.top + (rect.height() / 2);
                float x = motionEvent.getX() - rect.left;
                if (x < 0.0f) {
                    f = 0.0f;
                } else {
                    f = x > ((float) rect.width()) ? rect.width() : x;
                }
                return ((GSYVideoControlView) LVideoView.this).mProgressBar.onTouchEvent(MotionEvent.obtain(motionEvent.getDownTime(), motionEvent.getEventTime(), motionEvent.getAction(), f, height, motionEvent.getMetaState()));
            }
        });
    }

    public void seekToBottom() {
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.layoutSeek.getLayoutParams();
        layoutParams.height = ArmsUtils.dip2px(getContext(), 30.0f);
        layoutParams.bottomMargin = ArmsUtils.dip2px(getContext(), 0.0f);
        this.layoutSeek.setPadding(0, 0, 0, ArmsUtils.dip2px(getContext(), 25.0f));
        this.layoutSeek.setLayoutParams(layoutParams);
    }

    @Override // com.shuyu.gsyvideoplayer.video.HVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, com.shuyu.gsyvideoplayer.video.base.GSYVideoView, com.shuyu.gsyvideoplayer.listener.GSYMediaPlayerListener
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

    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    protected void changeUiToNormal() {
        super.changeUiToNormal();
    }

    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    protected void changeUiToPlayingBufferingShow() {
        showLoading();
    }

    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    protected void changeUiToCompleteShow() {
        if (!this.isLoopPlay) {
            this.imgStart.setVisibility(0);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    protected void touchDoubleUp(MotionEvent motionEvent) {
        LVideoActionCallBack lVideoActionCallBack = this.videoActionCallBack;
        if (lVideoActionCallBack != null) {
            lVideoActionCallBack.touchDoubleUp(motionEvent.getX(), motionEvent.getY());
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    protected void changeUiToPauseShow() {
        this.imgStart.setVisibility(0);
    }

    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    protected void changeUiToPlayingShow() {
        this.imgStart.setVisibility(8);
        if (this.hasLoadingAnimation) {
            startPlayNowAnimation();
            hiddenLoading();
        }
        LVideoActionCallBack lVideoActionCallBack = this.videoActionCallBack;
        if (lVideoActionCallBack != null) {
            lVideoActionCallBack.onPlayNow();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    protected void changeUiToError() {
        super.changeUiToError();
        setViewShowState(this.mThumbImageViewLayout, 0);
        ToastUtils.showShort("播放失败");
        LVideoActionCallBack lVideoActionCallBack = this.videoActionCallBack;
        if (lVideoActionCallBack != null) {
            lVideoActionCallBack.onPlayError();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.HVideoPlayer, com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, com.gen.p031mh.webapp_extensions.views.player.IPlayer
    protected void onClickUiToggle() {
        super.onClickUiToggle();
        if (this.playErrorState == 403) {
            LVideoActionCallBack lVideoActionCallBack = this.videoActionCallBack;
            if (lVideoActionCallBack != null) {
                lVideoActionCallBack.onReloadAndPlay();
                return;
            }
            return;
        }
        start();
    }

    private void startPlayNowAnimation() {
        if (!this.isFirstLoop) {
            hiddenThumbImage();
        } else {
            AnimationUtil.doActionListener(this.mCoverImage, AnimatorUtils.ALPHA, 1.0f, 0.0f, 500, new Animator.AnimatorListener() { // from class: com.seven.movie.lvideo.mvp.view.LVideoView.3
                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationCancel(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationRepeat(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    LVideoView.this.mCoverImage.setAlpha(1.0f);
                    LVideoView.this.hiddenThumbImage();
                }
            });
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.HVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, com.shuyu.gsyvideoplayer.video.base.GSYVideoView, com.shuyu.gsyvideoplayer.listener.GSYMediaPlayerListener
    public void onAutoCompletion() {
        onFinish(true);
    }

    @Override // com.shuyu.gsyvideoplayer.video.HVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, com.shuyu.gsyvideoplayer.video.base.GSYVideoView, com.shuyu.gsyvideoplayer.listener.GSYMediaPlayerListener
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
            new Handler().postDelayed(new Runnable() { // from class: com.seven.movie.lvideo.mvp.view.LVideoView.4
                @Override // java.lang.Runnable
                public void run() {
                    LVideoView.this.start();
                }
            }, 0L);
            return;
        }
        LVideoActionCallBack lVideoActionCallBack = this.videoActionCallBack;
        if (lVideoActionCallBack != null) {
            lVideoActionCallBack.onCompletion(z);
        }
    }

    public void uiToPlayingShow() {
        super.changeUiToPlayingShow();
    }

    public void loadImage(String str) {
        showThumbImage();
        GlideApp.with(this.mContext).load(new HImageConfig(this.mContext).getImgUrl(str)).placeholder(C4717R.mipmap.iv_player_img_default).error(C4717R.mipmap.iv_player_img_default).fallback(C4717R.mipmap.iv_player_img_default).into((GlideRequest<Drawable>) new CustomViewTarget<ImageView, Drawable>(this.mCoverImage) { // from class: com.seven.movie.lvideo.mvp.view.LVideoView.5
            @Override // com.bumptech.glide.request.target.Target
            public void onLoadFailed(@Nullable Drawable drawable) {
            }

            @Override // com.bumptech.glide.request.target.CustomViewTarget
            protected void onResourceCleared(@Nullable Drawable drawable) {
            }

            @Override // com.bumptech.glide.request.target.Target
            public /* bridge */ /* synthetic */ void onResourceReady(@NonNull Object obj, @Nullable Transition transition) {
                onResourceReady((Drawable) obj, (Transition<? super Drawable>) transition);
            }

            public void onResourceReady(@NonNull Drawable drawable, @Nullable Transition<? super Drawable> transition) {
                Bitmap bitmap = ((BitmapDrawable) drawable).getBitmap();
                if (LVideoPlayerManager.SHOW_FULL) {
                    LVideoView.this.mCoverImage.setScaleType(bitmap.getWidth() < bitmap.getHeight() ? ImageView.ScaleType.CENTER_CROP : ImageView.ScaleType.FIT_CENTER);
                }
                LVideoView.this.mCoverImage.setImageDrawable(drawable);
            }
        });
    }

    public String getKey() {
        return this.playTypeTag + TAG + this.mPlayPosition + this.mPlayTag;
    }

    @Override // com.shuyu.gsyvideoplayer.video.HVideoPlayer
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
        EventBus.getDefault().post("", EventBusHub.PLAY_SCREEN.CLOSE_VIDEO);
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

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView
    public void setProgressAndTime(int i, int i2, int i3, int i4) {
        super.setProgressAndTime(i, i2, i3, i4);
        this.totalTime = i4;
        this.mProgressBar.setProgress(i);
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, android.widget.SeekBar.OnSeekBarChangeListener
    public void onStartTrackingTouch(SeekBar seekBar) {
        super.onStartTrackingTouch(seekBar);
        this.llTimeContainer.setVisibility(0);
        onVideoPause();
        LVideoActionCallBack lVideoActionCallBack = this.videoActionCallBack;
        if (lVideoActionCallBack != null) {
            lVideoActionCallBack.startTrackingTouch();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, android.widget.SeekBar.OnSeekBarChangeListener
    public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        super.onProgressChanged(seekBar, i, z);
        if (z) {
            this.mCurrentTimeTextView.setText(CommonUtil.stringForTime((this.totalTime * i) / 100));
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView, android.widget.SeekBar.OnSeekBarChangeListener
    public void onStopTrackingTouch(SeekBar seekBar) {
        super.onStopTrackingTouch(seekBar);
        this.llTimeContainer.setVisibility(8);
        onVideoResume(false);
        LVideoActionCallBack lVideoActionCallBack = this.videoActionCallBack;
        if (lVideoActionCallBack != null) {
            lVideoActionCallBack.stopTrackingTouch();
        }
    }

    public void setProgressBarLocal() {
        if (!LVideoManager.getInstance().isFullScreenPlay()) {
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.layoutSeek.getLayoutParams();
            layoutParams.bottomMargin = ArmsUtils.dip2px(getContext(), 50.0f);
            this.layoutSeek.setLayoutParams(layoutParams);
        }
    }

    private void showLoading() {
        if (this.hasLoadingAnimation) {
            this.viewVideoLoading.setVisibility(0);
            this.viewVideoLoading.startAnimation(AnimationUtils.loadAnimation(getContext(), C4717R.C4718anim.scale_loading));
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
            post(new Runnable() { // from class: com.seven.movie.lvideo.mvp.view.LVideoView.6
                @Override // java.lang.Runnable
                public void run() {
                    LVideoView.this.mCoverImage.setVisibility(0);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void hiddenThumbImage() {
        if (this.hasLoadingAnimation) {
            post(new Runnable() { // from class: com.seven.movie.lvideo.mvp.view.LVideoView.7
                @Override // java.lang.Runnable
                public void run() {
                    LVideoView.this.mCoverImage.setVisibility(8);
                }
            });
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.HVideoPlayer
    public void showPlayingBufferTimeout() {
        super.showPlayingBufferTimeout();
        LVideoActionCallBack lVideoActionCallBack = this.videoActionCallBack;
        if (lVideoActionCallBack != null) {
            lVideoActionCallBack.showCatonChangeLine();
        }
    }

    public void reviewReasonView(Activity activity, int i, final AuditListener auditListener) {
        hideAllWidget();
        AuditNewView auditNewView = new AuditNewView(activity, i);
        auditNewView.setRightOnClickListener(new AuditListener() { // from class: com.seven.movie.lvideo.mvp.view.LVideoView.8
            @Override // com.seven.movie.commonservice.dialog.service.AuditListener
            public void isSelectData(boolean z) {
            }

            @Override // com.seven.movie.commonservice.dialog.service.AuditListener
            public void getAuditData(@NotNull ArrayList<Integer> arrayList) {
                auditListener.getAuditData(arrayList);
            }

            @Override // com.seven.movie.commonservice.dialog.service.AuditListener
            public void dismiss() {
                LVideoView.this.playerDialogFrameLayout.dismissView();
            }
        });
        this.playerDialogFrameLayout.addContentView(auditNewView);
        this.playerDialogFrameLayout.setCanceledOnTouchOutside(true);
        this.playerDialogFrameLayout.showFull().show();
    }

    @Override // com.shuyu.gsyvideoplayer.video.HVideoPlayer, com.shuyu.gsyvideoplayer.video.base.GSYVideoView, com.shuyu.gsyvideoplayer.listener.GSYMediaPlayerListener
    public void onPlayErrorInfo(int i, String str) {
        super.onPlayErrorInfo(i, str);
    }

    public void onChangePlay() {
        int currentPositionWhenPlaying = getCurrentPositionWhenPlaying();
        onVideoReset();
        setSeekOnStart(currentPositionWhenPlaying);
        startPlayLogic();
    }

    public void setHasLoadingAnimation(boolean z) {
        this.hasLoadingAnimation = z;
    }

    public void setLoopPlay(boolean z) {
        this.isLoopPlay = z;
        GSYVideoManager.instance().playRecord().setLooper(z);
    }

    public void setVideoActionCallBack(LVideoActionCallBack lVideoActionCallBack) {
        this.videoActionCallBack = lVideoActionCallBack;
    }

    public boolean isFirstLoop() {
        return this.isFirstLoop;
    }

    public String getOriginUrl() {
        return this.mOriginUrl;
    }
}
