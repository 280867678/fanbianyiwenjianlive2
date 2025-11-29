package com.shuyu.gsyvideoplayer.video.base;

import android.app.Activity;
import android.content.Context;
import android.media.AudioManager;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import com.qq.ssw.v2.nidongde.videoplay.VideoDetailsActivityV2;
import com.qq.ssw6.R;
import com.shuyu.gsyvideoplayer.utils.CommonUtil;
import com.shuyu.gsyvideoplayer.utils.Debuger;
import java.io.File;
import java.util.Map;
import java.util.Objects;
import tencent.p127dc.C1542m0;
import tencent.p461o3.AbstractApplicationC3661k;
import tencent.p583s1.outline;
import tencent.p604sm.C5353k;
import tencent.p682v7.AnimatorSetCompat;
import tencent.p762xp.AccountRepo;
import tencent.p763xq.GSYSampleCallBack;
import tencent.p763xq.GSYStateUiListener;
import tencent.p763xq.GSYVideoProgressListener;
import tencent.p763xq.LockClickListener;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* loaded from: classes.dex */
public abstract class GSYVideoControlView extends GSYVideoView implements View.OnClickListener, View.OnTouchListener, SeekBar.OnSeekBarChangeListener {
    public ImageView mBackButton;
    public ViewGroup mBottomContainer;
    public ProgressBar mBottomProgressBar;
    public TextView mCurrentTimeTextView;
    public int mDownPosition;
    public float mDownX;
    public float mDownY;
    public ImageView mFullscreenButton;
    public GSYVideoProgressListener mGSYVideoProgressListener;
    public int mGestureDownVolume;
    public GSYStateUiListener mGsyStateUiListener;
    public View mLoadingProgressBar;
    public LockClickListener mLockClickListener;
    public boolean mLockCurScreen;
    public ImageView mLockScreen;
    public float mMoveY;
    public boolean mNeedLockFull;
    public SeekBar mProgressBar;
    public int mSeekEndOffset;
    public int mSeekTimePosition;
    public View mStartButton;
    public View mThumbImageView;
    public RelativeLayout mThumbImageViewLayout;
    public boolean mThumbPlay;
    public TextView mTitleTextView;
    public ViewGroup mTopContainer;
    public TextView mTotalTimeTextView;
    public int mThreshold = 80;
    public int mShrinkImageRes = -1;
    public int mEnlargeImageRes = -1;
    public int mDismissControlTime = 2500;
    public float mBrightnessData = -1.0f;
    public float mSeekRatio = 1.0f;
    public boolean mTouchingProgressBar = false;
    public boolean mChangeVolume = false;
    public boolean mChangePosition = false;
    public boolean mShowVKey = false;
    public boolean mBrightness = false;
    public boolean mFirstTouch = false;
    public boolean mHideKey = true;
    public boolean mNeedShowWifiTip = true;
    public boolean mIsTouchWiget = true;
    public boolean mIsTouchWigetFull = true;
    public boolean mSetUpLazy = false;
    public boolean mHadSeekTouch = false;
    public boolean mPostProgress = false;
    public boolean mPostDismiss = false;
    public boolean isShowDragProgressTextOnSeekBar = false;
    public GestureDetector gestureDetector = new GestureDetector(getContext().getApplicationContext(), new GestureDetector.SimpleOnGestureListener() { // from class: com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView.2
        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(MotionEvent motionEvent) {
            GSYVideoControlView.this.touchDoubleUp(motionEvent);
            return super.onDoubleTap(motionEvent);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public void onLongPress(MotionEvent motionEvent) {
            super.onLongPress(motionEvent);
            GSYVideoControlView.this.touchLongPress(motionEvent);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
            GSYVideoControlView gSYVideoControlView = GSYVideoControlView.this;
            if (!gSYVideoControlView.mChangePosition && !gSYVideoControlView.mChangeVolume && !gSYVideoControlView.mBrightness) {
                gSYVideoControlView.onClickUiToggle(motionEvent);
            }
            return super.onSingleTapConfirmed(motionEvent);
        }
    });
    public Runnable progressTask = new Runnable() { // from class: com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView.4
        @Override // java.lang.Runnable
        public void run() {
            GSYVideoControlView gSYVideoControlView = GSYVideoControlView.this;
            int i = gSYVideoControlView.mCurrentState;
            if (i == 2 || i == 5) {
                gSYVideoControlView.setTextAndProgress(0);
            }
            GSYVideoControlView gSYVideoControlView2 = GSYVideoControlView.this;
            if (gSYVideoControlView2.mPostProgress) {
                gSYVideoControlView2.postDelayed(this, 1000L);
            }
        }
    };
    public Runnable dismissControlTask = new Runnable() { // from class: com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView.5
        @Override // java.lang.Runnable
        public void run() {
            GSYVideoControlView gSYVideoControlView = GSYVideoControlView.this;
            int i = gSYVideoControlView.mCurrentState;
            if (i != 0 && i != 7 && i != 6) {
                if (gSYVideoControlView.getActivityContext() != null) {
                    GSYVideoControlView.this.hideAllWidget();
                    GSYVideoControlView gSYVideoControlView2 = GSYVideoControlView.this;
                    gSYVideoControlView2.setViewShowState(gSYVideoControlView2.mLockScreen, 8);
                    GSYVideoControlView gSYVideoControlView3 = GSYVideoControlView.this;
                    if (gSYVideoControlView3.mHideKey && gSYVideoControlView3.mIfCurrentIsFullscreen && gSYVideoControlView3.mShowVKey) {
                        CommonUtil.hideNavKey(gSYVideoControlView3.mContext);
                    }
                }
                GSYVideoControlView gSYVideoControlView4 = GSYVideoControlView.this;
                if (gSYVideoControlView4.mPostDismiss) {
                    gSYVideoControlView4.postDelayed(this, gSYVideoControlView4.mDismissControlTime);
                }
            }
        }
    };

    public GSYVideoControlView(Context context) {
        super(context);
    }

    public void cancelDismissControlViewTimer() {
        this.mPostDismiss = false;
        removeCallbacks(this.dismissControlTask);
    }

    public void cancelProgressTimer() {
        this.mPostProgress = false;
        removeCallbacks(this.progressTask);
    }

    public abstract void changeUiToCompleteShow();

    public abstract void changeUiToError();

    public abstract void changeUiToNormal();

    public abstract void changeUiToPauseShow();

    public abstract void changeUiToPlayingBufferingShow();

    public abstract void changeUiToPlayingShow();

    public abstract void changeUiToPreparingShow();

    public void clearThumbImageView() {
        RelativeLayout relativeLayout = this.mThumbImageViewLayout;
        if (relativeLayout != null) {
            relativeLayout.removeAllViews();
        }
    }

    public void clickStartIcon() {
        if (TextUtils.isEmpty(this.mUrl)) {
            StringBuilder T = outline.m3646T("********");
            T.append(getResources().getString(R.string.no_url));
            Debuger.printfError(T.toString());
            return;
        }
        int i = this.mCurrentState;
        if (i == 0 || i == 7) {
            if (isShowNetConfirm()) {
                showWifiDialog();
            } else {
                startButtonLogic();
            }
        } else if (i == 2) {
            try {
                onVideoPause();
            } catch (Exception e) {
                e.printStackTrace();
            }
            setStateAndUi(5);
            if (this.mVideoAllCallBack != null && isCurrentMediaListener()) {
                if (this.mIfCurrentIsFullscreen) {
                    Debuger.printfLog("onClickStopFullscreen");
                    Objects.requireNonNull((GSYSampleCallBack) this.mVideoAllCallBack);
                    return;
                }
                Debuger.printfLog("onClickStop");
                Objects.requireNonNull((GSYSampleCallBack) this.mVideoAllCallBack);
            }
        } else if (i == 5) {
            if (this.mVideoAllCallBack != null && isCurrentMediaListener()) {
                if (this.mIfCurrentIsFullscreen) {
                    Debuger.printfLog("onClickResumeFullscreen");
                    Objects.requireNonNull((GSYSampleCallBack) this.mVideoAllCallBack);
                } else {
                    Debuger.printfLog("onClickResume");
                    Objects.requireNonNull((GSYSampleCallBack) this.mVideoAllCallBack);
                }
            }
            if (!this.mHadPlay && !this.mStartAfterPrepared) {
                startAfterPrepared();
            }
            try {
                getGSYVideoManager().start();
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            setStateAndUi(2);
        } else if (i == 6) {
            startButtonLogic();
        }
    }

    public abstract void dismissBrightnessDialog();

    public abstract void dismissProgressDialog();

    public abstract void dismissVolumeDialog();

    public ImageView getBackButton() {
        return this.mBackButton;
    }

    public int getDismissControlTime() {
        return this.mDismissControlTime;
    }

    public int getEnlargeImageRes() {
        int i = this.mEnlargeImageRes;
        return i == -1 ? R.drawable.video_enlarge : i;
    }

    public ImageView getFullscreenButton() {
        return this.mFullscreenButton;
    }

    public GSYStateUiListener getGSYStateUiListener() {
        return this.mGsyStateUiListener;
    }

    public float getSeekRatio() {
        return this.mSeekRatio;
    }

    public int getShrinkImageRes() {
        int i = this.mShrinkImageRes;
        return i == -1 ? R.drawable.video_shrink : i;
    }

    public View getStartButton() {
        return this.mStartButton;
    }

    public View getThumbImageView() {
        return this.mThumbImageView;
    }

    public RelativeLayout getThumbImageViewLayout() {
        return this.mThumbImageViewLayout;
    }

    public TextView getTitleTextView() {
        return this.mTitleTextView;
    }

    public abstract void hideAllWidget();

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    public void init(Context context) {
        RelativeLayout relativeLayout;
        super.init(context);
        this.mStartButton = findViewById(R.id.start);
        this.mTitleTextView = (TextView) findViewById(R.id.title);
        this.mBackButton = (ImageView) findViewById(R.id.back);
        this.mFullscreenButton = (ImageView) findViewById(R.id.fullscreen);
        this.mProgressBar = (SeekBar) findViewById(R.id.progress);
        this.mCurrentTimeTextView = (TextView) findViewById(R.id.current);
        this.mTotalTimeTextView = (TextView) findViewById(R.id.total);
        this.mBottomContainer = (ViewGroup) findViewById(R.id.layout_bottom);
        this.mTopContainer = (ViewGroup) findViewById(R.id.layout_top);
        this.mBottomProgressBar = (ProgressBar) findViewById(R.id.bottom_progressbar);
        this.mThumbImageViewLayout = (RelativeLayout) findViewById(R.id.thumb);
        this.mLockScreen = (ImageView) findViewById(R.id.lock_screen);
        this.mLoadingProgressBar = findViewById(R.id.loading);
        if (!isInEditMode()) {
            View view = this.mStartButton;
            if (view != null) {
                view.setOnClickListener(this);
            }
            ImageView imageView = this.mFullscreenButton;
            if (imageView != null) {
                imageView.setOnClickListener(this);
                this.mFullscreenButton.setOnTouchListener(this);
            }
            SeekBar seekBar = this.mProgressBar;
            if (seekBar != null) {
                seekBar.setOnSeekBarChangeListener(this);
            }
            ViewGroup viewGroup = this.mBottomContainer;
            if (viewGroup != null) {
                viewGroup.setOnClickListener(this);
            }
            ViewGroup viewGroup2 = this.mTextureViewContainer;
            if (viewGroup2 != null) {
                viewGroup2.setOnClickListener(this);
                this.mTextureViewContainer.setOnTouchListener(this);
            }
            SeekBar seekBar2 = this.mProgressBar;
            if (seekBar2 != null) {
                seekBar2.setOnTouchListener(this);
            }
            RelativeLayout relativeLayout2 = this.mThumbImageViewLayout;
            if (relativeLayout2 != null) {
                relativeLayout2.setVisibility(8);
                this.mThumbImageViewLayout.setOnClickListener(this);
            }
            if (!(this.mThumbImageView == null || this.mIfCurrentIsFullscreen || (relativeLayout = this.mThumbImageViewLayout) == null)) {
                relativeLayout.removeAllViews();
                resolveThumbImage(this.mThumbImageView);
            }
            ImageView imageView2 = this.mBackButton;
            if (imageView2 != null) {
                imageView2.setOnClickListener(this);
            }
            ImageView imageView3 = this.mLockScreen;
            if (imageView3 != null) {
                imageView3.setVisibility(8);
                this.mLockScreen.setOnClickListener(new View.OnClickListener() { // from class: com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView.1
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view2) {
                        GSYVideoControlView gSYVideoControlView = GSYVideoControlView.this;
                        int i = gSYVideoControlView.mCurrentState;
                        if (i != 6 && i != 7) {
                            gSYVideoControlView.lockTouchLogic();
                            GSYVideoControlView gSYVideoControlView2 = GSYVideoControlView.this;
                            LockClickListener hVar = gSYVideoControlView2.mLockClickListener;
                            if (hVar != null) {
                                hVar.m1189a(view2, gSYVideoControlView2.mLockCurScreen);
                            }
                        }
                    }
                });
            }
            if (getActivityContext() != null) {
                this.mSeekEndOffset = CommonUtil.dip2px(getActivityContext(), 50.0f);
            }
        }
    }

    public void initUIState() {
        setStateAndUi(0);
    }

    public boolean isHideKey() {
        return this.mHideKey;
    }

    public boolean isNeedLockFull() {
        return this.mNeedLockFull;
    }

    public boolean isNeedShowWifiTip() {
        return this.mNeedShowWifiTip;
    }

    public boolean isShowDragProgressTextOnSeekBar() {
        return this.isShowDragProgressTextOnSeekBar;
    }

    public boolean isShowNetConfirm() {
        return !this.mOriginUrl.startsWith("file") && !this.mOriginUrl.startsWith("android.resource") && !CommonUtil.isWifiConnected(getContext()) && this.mNeedShowWifiTip && !getGSYVideoManager().cachePreview(this.mContext.getApplicationContext(), this.mCachePath, this.mOriginUrl);
    }

    public boolean isTouchWiget() {
        return this.mIsTouchWiget;
    }

    public boolean isTouchWigetFull() {
        return this.mIsTouchWigetFull;
    }

    public void lockTouchLogic() {
        if (this.mLockCurScreen) {
            this.mLockScreen.setImageResource(R.drawable.unlock);
            this.mLockCurScreen = false;
            return;
        }
        this.mLockScreen.setImageResource(R.drawable.lock);
        this.mLockCurScreen = true;
        hideAllWidget();
    }

    public void loopSetProgressAndTime() {
        SeekBar seekBar = this.mProgressBar;
        if (seekBar != null && this.mTotalTimeTextView != null && this.mCurrentTimeTextView != null) {
            seekBar.setProgress(0);
            this.mProgressBar.setSecondaryProgress(0);
            this.mCurrentTimeTextView.setText(CommonUtil.stringForTime(0));
            ProgressBar progressBar = this.mBottomProgressBar;
            if (progressBar != null) {
                progressBar.setProgress(0);
            }
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoView, tencent.p763xq.GSYMediaPlayerListener
    public void onAutoCompletion() {
        super.onAutoCompletion();
        if (this.mLockCurScreen) {
            lockTouchLogic();
            this.mLockScreen.setVisibility(8);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoView, tencent.p763xq.GSYMediaPlayerListener
    public abstract /* synthetic */ void onBackFullscreen();

    public void onBrightnessSlide(float f) {
        float f2 = ((Activity) this.mContext).getWindow().getAttributes().screenBrightness;
        this.mBrightnessData = f2;
        if (f2 <= 0.0f) {
            this.mBrightnessData = 0.5f;
        } else if (f2 < 0.01f) {
            this.mBrightnessData = 0.01f;
        }
        WindowManager.LayoutParams attributes = ((Activity) this.mContext).getWindow().getAttributes();
        float f3 = this.mBrightnessData + f;
        attributes.screenBrightness = f3;
        if (f3 > 1.0f) {
            attributes.screenBrightness = 1.0f;
        } else if (f3 < 0.01f) {
            attributes.screenBrightness = 0.01f;
        }
        showBrightnessDialog(attributes.screenBrightness);
        ((Activity) this.mContext).getWindow().setAttributes(attributes);
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoView, tencent.p763xq.GSYMediaPlayerListener
    public void onBufferingUpdate(final int i) {
        post(new Runnable() { // from class: com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView.3
            @Override // java.lang.Runnable
            public void run() {
                GSYVideoControlView gSYVideoControlView = GSYVideoControlView.this;
                int i2 = gSYVideoControlView.mCurrentState;
                if (i2 != 0 && i2 != 1) {
                    int i3 = i;
                    if (i3 != 0) {
                        gSYVideoControlView.setTextAndProgress(i3);
                        GSYVideoControlView.this.mBufferPoint = i;
                        StringBuilder T = outline.m3646T("Net speed: ");
                        T.append(GSYVideoControlView.this.getNetSpeedText());
                        T.append(" percent ");
                        T.append(i);
                        Debuger.printfLog(T.toString());
                    }
                    GSYVideoControlView gSYVideoControlView2 = GSYVideoControlView.this;
                    SeekBar seekBar = gSYVideoControlView2.mProgressBar;
                    if (seekBar != null && gSYVideoControlView2.mLooping && gSYVideoControlView2.mHadPlay && i == 0 && seekBar.getProgress() >= GSYVideoControlView.this.mProgressBar.getMax() - 1) {
                        GSYVideoControlView.this.loopSetProgressAndTime();
                    }
                }
            }
        });
    }

    public void onClick(View view) {
        int id = view.getId();
        if (this.mHideKey && this.mIfCurrentIsFullscreen) {
            CommonUtil.hideNavKey(this.mContext);
        }
        if (id == R.id.start) {
            clickStartIcon();
        } else if (id == R.id.surface_container && this.mCurrentState == 7) {
            if (this.mVideoAllCallBack != null) {
                Debuger.printfLog("onClickStartError");
                Objects.requireNonNull((GSYSampleCallBack) this.mVideoAllCallBack);
            }
            prepareVideo();
        } else if (id == R.id.thumb) {
            if (this.mThumbPlay) {
                if (TextUtils.isEmpty(this.mUrl)) {
                    StringBuilder T = outline.m3646T("********");
                    T.append(getResources().getString(R.string.no_url));
                    Debuger.printfError(T.toString());
                    return;
                }
                int i = this.mCurrentState;
                if (i == 0) {
                    if (isShowNetConfirm()) {
                        showWifiDialog();
                    } else {
                        startPlayLogic();
                    }
                } else if (i == 6) {
                    onClickUiToggle(null);
                }
            }
        } else if (id == R.id.surface_container) {
            if (this.mVideoAllCallBack != null && isCurrentMediaListener()) {
                if (this.mIfCurrentIsFullscreen) {
                    Debuger.printfLog("onClickBlankFullscreen");
                    Objects.requireNonNull((GSYSampleCallBack) this.mVideoAllCallBack);
                } else {
                    Debuger.printfLog("onClickBlank");
                    Objects.requireNonNull((GSYSampleCallBack) this.mVideoAllCallBack);
                }
            }
            startDismissControlViewTimer();
        }
    }

    public abstract void onClickUiToggle(MotionEvent motionEvent);

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Debuger.printfLog(hashCode() + "------------------------------ dismiss onDetachedFromWindow");
        cancelProgressTimer();
        cancelDismissControlViewTimer();
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoView, tencent.p763xq.GSYMediaPlayerListener
    public void onError(int i, int i2) {
        super.onError(i, i2);
        if (this.mLockCurScreen) {
            lockTouchLogic();
            this.mLockScreen.setVisibility(8);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoView, tencent.p763xq.GSYMediaPlayerListener
    public void onPrepared() {
        setTextAndProgress(0, true);
        super.onPrepared();
        if (this.mCurrentState == 1) {
            startProgressTimer();
            Debuger.printfLog(hashCode() + "------------------------------ surface_container onPrepared");
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        showDragProgressTextOnSeekBar(z, i);
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStartTrackingTouch(SeekBar seekBar) {
        this.mHadSeekTouch = true;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStopTrackingTouch(SeekBar seekBar) {
        if (this.mVideoAllCallBack != null && isCurrentMediaListener()) {
            if (isIfCurrentIsFullscreen()) {
                Debuger.printfLog("onClickSeekbarFullscreen");
                Objects.requireNonNull((GSYSampleCallBack) this.mVideoAllCallBack);
            } else {
                Debuger.printfLog("onClickSeekbar");
                Objects.requireNonNull((GSYSampleCallBack) this.mVideoAllCallBack);
            }
        }
        if (getGSYVideoManager() != null && this.mHadPlay) {
            try {
                getGSYVideoManager().seekTo((seekBar.getProgress() * getDuration()) / 100);
            } catch (Exception e) {
                Debuger.printfWarning(e.toString());
            }
        }
        this.mHadSeekTouch = false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:46:0x00a8, code lost:
        if (r8 != 2) goto L55;
     */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouch(android.view.View r8, android.view.MotionEvent r9) {
        /*
            r7 = this;
            int r8 = r8.getId()
            float r0 = r9.getX()
            float r1 = r9.getY()
            boolean r2 = r7.mIfCurrentIsFullscreen
            r3 = 1
            if (r2 == 0) goto L20
            boolean r2 = r7.mLockCurScreen
            if (r2 == 0) goto L20
            boolean r2 = r7.mNeedLockFull
            if (r2 == 0) goto L20
            r7.onClickUiToggle(r9)
            r7.startDismissControlViewTimer()
            return r3
        L20:
            r2 = 2131362154(0x7f0a016a, float:1.834408E38)
            r4 = 0
            if (r8 != r2) goto L27
            return r4
        L27:
            r2 = 2131362564(0x7f0a0304, float:1.8344912E38)
            r5 = 2
            if (r8 != r2) goto L9b
            int r8 = r9.getAction()
            if (r8 == 0) goto L92
            if (r8 == r3) goto L68
            if (r8 == r5) goto L38
            goto L95
        L38:
            float r8 = r7.mDownX
            float r0 = r0 - r8
            float r8 = r7.mDownY
            float r8 = r1 - r8
            float r2 = java.lang.Math.abs(r0)
            float r3 = java.lang.Math.abs(r8)
            boolean r5 = r7.mIfCurrentIsFullscreen
            if (r5 == 0) goto L4f
            boolean r6 = r7.mIsTouchWigetFull
            if (r6 != 0) goto L55
        L4f:
            boolean r6 = r7.mIsTouchWiget
            if (r6 == 0) goto L64
            if (r5 != 0) goto L64
        L55:
            boolean r5 = r7.mChangePosition
            if (r5 != 0) goto L64
            boolean r5 = r7.mChangeVolume
            if (r5 != 0) goto L64
            boolean r5 = r7.mBrightness
            if (r5 != 0) goto L64
            r7.touchSurfaceMoveFullLogic(r2, r3)
        L64:
            r7.touchSurfaceMove(r0, r8, r1)
            goto L95
        L68:
            r7.startDismissControlViewTimer()
            r7.touchSurfaceUp()
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            int r0 = r7.hashCode()
            r8.append(r0)
            java.lang.String r0 = "------------------------------ surface_container ACTION_UP"
            r8.append(r0)
            java.lang.String r8 = r8.toString()
            com.shuyu.gsyvideoplayer.utils.Debuger.printfLog(r8)
            r7.startProgressTimer()
            boolean r8 = r7.mHideKey
            if (r8 == 0) goto L95
            boolean r8 = r7.mShowVKey
            if (r8 == 0) goto L95
            return r3
        L92:
            r7.touchSurfaceDown(r0, r1)
        L95:
            android.view.GestureDetector r8 = r7.gestureDetector
            r8.onTouchEvent(r9)
            goto Lf0
        L9b:
            r0 = 2131362414(0x7f0a026e, float:1.8344608E38)
            if (r8 != r0) goto Lf0
            int r8 = r9.getAction()
            if (r8 == 0) goto Ldc
            if (r8 == r3) goto Lab
            if (r8 == r5) goto Ldf
            goto Lf0
        Lab:
            r7.startDismissControlViewTimer()
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            int r9 = r7.hashCode()
            r8.append(r9)
            java.lang.String r9 = "------------------------------ progress ACTION_UP"
            r8.append(r9)
            java.lang.String r8 = r8.toString()
            com.shuyu.gsyvideoplayer.utils.Debuger.printfLog(r8)
            r7.startProgressTimer()
            android.view.ViewParent r8 = r7.getParent()
        Lcd:
            if (r8 == 0) goto Ld7
            r8.requestDisallowInterceptTouchEvent(r4)
            android.view.ViewParent r8 = r8.getParent()
            goto Lcd
        Ld7:
            r8 = -1082130432(0xffffffffbf800000, float:-1.0)
            r7.mBrightnessData = r8
            goto Lf0
        Ldc:
            r7.cancelDismissControlViewTimer()
        Ldf:
            r7.cancelProgressTimer()
            android.view.ViewParent r8 = r7.getParent()
        Le6:
            if (r8 == 0) goto Lf0
            r8.requestDisallowInterceptTouchEvent(r3)
            android.view.ViewParent r8 = r8.getParent()
            goto Le6
        Lf0:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView.onTouch(android.view.View, android.view.MotionEvent):boolean");
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    public void prepareVideo() {
        if (this.mSetUpLazy) {
            super.setUp(this.mOriginUrl, this.mCache, this.mCachePath, this.mMapHeadData, this.mTitle);
        }
        super.prepareVideo();
    }

    public void resetProgressAndTime() {
        SeekBar seekBar = this.mProgressBar;
        if (seekBar != null && this.mTotalTimeTextView != null && this.mCurrentTimeTextView != null) {
            seekBar.setProgress(0);
            this.mProgressBar.setSecondaryProgress(0);
            this.mCurrentTimeTextView.setText(CommonUtil.stringForTime(0));
            this.mTotalTimeTextView.setText(CommonUtil.stringForTime(0));
            ProgressBar progressBar = this.mBottomProgressBar;
            if (progressBar != null) {
                progressBar.setProgress(0);
                this.mBottomProgressBar.setSecondaryProgress(0);
            }
        }
    }

    public void resolveThumbImage(View view) {
        RelativeLayout relativeLayout = this.mThumbImageViewLayout;
        if (relativeLayout != null) {
            relativeLayout.removeAllViews();
            this.mThumbImageViewLayout.addView(view);
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            layoutParams.height = -1;
            layoutParams.width = -1;
            view.setLayoutParams(layoutParams);
        }
    }

    public void resolveUIState(int i) {
        if (i == 0) {
            changeUiToNormal();
            cancelDismissControlViewTimer();
        } else if (i == 1) {
            changeUiToPreparingShow();
            startDismissControlViewTimer();
        } else if (i == 2) {
            changeUiToPlayingShow();
            startDismissControlViewTimer();
        } else if (i == 3) {
            changeUiToPlayingBufferingShow();
        } else if (i == 5) {
            changeUiToPauseShow();
            cancelDismissControlViewTimer();
        } else if (i == 6) {
            changeUiToCompleteShow();
            cancelDismissControlViewTimer();
        } else if (i == 7) {
            changeUiToError();
        }
    }

    public void setDismissControlTime(int i) {
        this.mDismissControlTime = i;
    }

    public void setEnlargeImageRes(int i) {
        this.mEnlargeImageRes = i;
    }

    public void setGSYStateUiListener(GSYStateUiListener cVar) {
        this.mGsyStateUiListener = cVar;
    }

    public void setGSYVideoProgressListener(GSYVideoProgressListener eVar) {
        this.mGSYVideoProgressListener = eVar;
    }

    public void setHideKey(boolean z) {
        this.mHideKey = z;
    }

    public void setIsTouchWiget(boolean z) {
        this.mIsTouchWiget = z;
    }

    public void setIsTouchWigetFull(boolean z) {
        this.mIsTouchWigetFull = z;
    }

    public void setLockClickListener(LockClickListener hVar) {
        this.mLockClickListener = hVar;
    }

    public void setNeedLockFull(boolean z) {
        this.mNeedLockFull = z;
    }

    public void setNeedShowWifiTip(boolean z) {
        this.mNeedShowWifiTip = z;
    }

    public void setProgressAndTime(int i, int i2, int i3, int i4, boolean z) {
        GSYVideoProgressListener eVar = this.mGSYVideoProgressListener;
        if (eVar != null && this.mCurrentState == 2) {
            C5353k kVar = (C5353k) eVar;
            VideoDetailsActivityV2 videoDetailsActivityV2 = kVar.this$0;
            int i5 = VideoDetailsActivityV2.f2985Y;
            Objects.requireNonNull(videoDetailsActivityV2);
            if (!AccountRepo.m1210d().m1205i()) {
                Objects.requireNonNull(kVar.this$0);
                if (i3 > (C1542m0.f7650a + 0) * IjkMediaCodecInfo.RANK_MAX) {
                    kVar.this$0.f3001p.getCurrentPlayer().onVideoPause();
                    VideoDetailsActivityV2 videoDetailsActivityV22 = kVar.this$0;
                    String str = AbstractApplicationC3661k.f15443b[4];
                    Objects.requireNonNull(videoDetailsActivityV22);
                    AnimatorSetCompat.m2317s0(str);
                    kVar.this$0.f3006u.setVisibility(0);
                }
            }
        }
        SeekBar seekBar = this.mProgressBar;
        if (seekBar != null && this.mTotalTimeTextView != null && this.mCurrentTimeTextView != null && !this.mHadSeekTouch) {
            if (!this.mTouchingProgressBar && (i != 0 || z)) {
                seekBar.setProgress(i);
            }
            if (getGSYVideoManager().getBufferedPercentage() > 0) {
                i2 = getGSYVideoManager().getBufferedPercentage();
            }
            if (i2 > 94) {
                i2 = 100;
            }
            setSecondaryProgress(i2);
            this.mTotalTimeTextView.setText(CommonUtil.stringForTime(i4));
            if (i3 > 0) {
                this.mCurrentTimeTextView.setText(CommonUtil.stringForTime(i3));
            }
            ProgressBar progressBar = this.mBottomProgressBar;
            if (progressBar != null) {
                if (i != 0 || z) {
                    progressBar.setProgress(i);
                }
                setSecondaryProgress(i2);
            }
        }
    }

    public void setSecondaryProgress(int i) {
        if (!(this.mProgressBar == null || i == 0 || getGSYVideoManager().isCacheFile())) {
            this.mProgressBar.setSecondaryProgress(i);
        }
        if (this.mBottomProgressBar != null && i != 0 && !getGSYVideoManager().isCacheFile()) {
            this.mBottomProgressBar.setSecondaryProgress(i);
        }
    }

    public void setSeekRatio(float f) {
        if (f >= 0.0f) {
            this.mSeekRatio = f;
        }
    }

    public void setShowDragProgressTextOnSeekBar(boolean z) {
        this.isShowDragProgressTextOnSeekBar = z;
    }

    public void setShrinkImageRes(int i) {
        this.mShrinkImageRes = i;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYTextureRenderView
    public void setSmallVideoTextureView(View.OnTouchListener onTouchListener) {
        super.setSmallVideoTextureView(onTouchListener);
        RelativeLayout relativeLayout = this.mThumbImageViewLayout;
        if (relativeLayout != null) {
            relativeLayout.setOnTouchListener(onTouchListener);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    public void setStateAndUi(int i) {
        TextView textView;
        this.mCurrentState = i;
        if ((i == 0 && isCurrentMediaListener()) || i == 6 || i == 7) {
            this.mHadPrepared = false;
        }
        int i2 = this.mCurrentState;
        if (i2 == 0) {
            if (isCurrentMediaListener()) {
                Debuger.printfLog(hashCode() + "------------------------------ dismiss CURRENT_STATE_NORMAL");
                cancelProgressTimer();
                getGSYVideoManager().releaseMediaPlayer();
                releasePauseCover();
                this.mBufferPoint = 0;
                this.mSaveChangeViewTIme = 0L;
                AudioManager audioManager = this.mAudioManager;
                if (audioManager != null) {
                    audioManager.abandonAudioFocus(this.onAudioFocusChangeListener);
                }
            }
            releaseNetWorkState();
        } else if (i2 == 1) {
            resetProgressAndTime();
        } else if (i2 != 2) {
            if (i2 == 5) {
                Debuger.printfLog(hashCode() + "------------------------------ CURRENT_STATE_PAUSE");
                startProgressTimer();
            } else if (i2 == 6) {
                Debuger.printfLog(hashCode() + "------------------------------ dismiss CURRENT_STATE_AUTO_COMPLETE");
                cancelProgressTimer();
                SeekBar seekBar = this.mProgressBar;
                if (seekBar != null) {
                    seekBar.setProgress(100);
                }
                TextView textView2 = this.mCurrentTimeTextView;
                if (!(textView2 == null || (textView = this.mTotalTimeTextView) == null)) {
                    textView2.setText(textView.getText());
                }
                ProgressBar progressBar = this.mBottomProgressBar;
                if (progressBar != null) {
                    progressBar.setProgress(100);
                }
            } else if (i2 == 7 && isCurrentMediaListener()) {
                getGSYVideoManager().releaseMediaPlayer();
            }
        } else if (isCurrentMediaListener()) {
            Debuger.printfLog(hashCode() + "------------------------------ CURRENT_STATE_PLAYING");
            startProgressTimer();
        }
        resolveUIState(i);
        GSYStateUiListener cVar = this.mGsyStateUiListener;
        if (cVar != null) {
            cVar.m1191a(i);
        }
    }

    public void setTextAndProgress(int i) {
        setTextAndProgress(i, false);
    }

    public void setThumbImageView(View view) {
        if (this.mThumbImageViewLayout != null) {
            this.mThumbImageView = view;
            resolveThumbImage(view);
        }
    }

    public void setThumbPlay(boolean z) {
        this.mThumbPlay = z;
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    public boolean setUp(String str, boolean z, String str2) {
        return setUp(str, z, null, str2);
    }

    public boolean setUpLazy(String str, boolean z, File file, Map<String, String> map, String str2) {
        this.mOriginUrl = str;
        this.mCache = z;
        this.mCachePath = file;
        this.mSetUpLazy = true;
        this.mTitle = str2;
        this.mMapHeadData = map;
        if (isCurrentMediaListener() && System.currentTimeMillis() - this.mSaveChangeViewTIme < 2000) {
            return false;
        }
        this.mUrl = "waiting";
        this.mCurrentState = 0;
        return true;
    }

    public void setViewShowState(View view, int i) {
        if (view != null) {
            view.setVisibility(i);
        }
    }

    public abstract void showBrightnessDialog(float f);

    public void showDragProgressTextOnSeekBar(boolean z, int i) {
        if (z && this.isShowDragProgressTextOnSeekBar) {
            int duration = getDuration();
            TextView textView = this.mCurrentTimeTextView;
            if (textView != null) {
                textView.setText(CommonUtil.stringForTime((i * duration) / 100));
            }
        }
    }

    public abstract void showProgressDialog(float f, String str, int i, String str2, int i2);

    public abstract void showVolumeDialog(float f, int i);

    public abstract void showWifiDialog();

    public void startDismissControlViewTimer() {
        cancelDismissControlViewTimer();
        this.mPostDismiss = true;
        postDelayed(this.dismissControlTask, this.mDismissControlTime);
    }

    public void startProgressTimer() {
        cancelProgressTimer();
        this.mPostProgress = true;
        postDelayed(this.progressTask, 300L);
    }

    public void touchDoubleUp(MotionEvent motionEvent) {
        if (this.mHadPlay) {
            clickStartIcon();
        }
    }

    public void touchLongPress(MotionEvent motionEvent) {
    }

    public void touchSurfaceDown(float f, float f2) {
        this.mTouchingProgressBar = true;
        this.mDownX = f;
        this.mDownY = f2;
        this.mMoveY = 0.0f;
        this.mChangeVolume = false;
        this.mChangePosition = false;
        this.mShowVKey = false;
        this.mBrightness = false;
        this.mFirstTouch = true;
    }

    public void touchSurfaceMove(float f, float f2, float f3) {
        int i;
        int i2;
        int streamMaxVolume;
        if (getActivityContext() != null) {
            i2 = CommonUtil.getCurrentScreenLand((Activity) getActivityContext()) ? this.mScreenHeight : this.mScreenWidth;
            i = CommonUtil.getCurrentScreenLand((Activity) getActivityContext()) ? this.mScreenWidth : this.mScreenHeight;
        } else {
            i2 = 0;
            i = 0;
        }
        if (this.mChangePosition) {
            int duration = getDuration();
            int i3 = (int) ((((duration * f) / i2) / this.mSeekRatio) + this.mDownPosition);
            this.mSeekTimePosition = i3;
            if (i3 > duration) {
                this.mSeekTimePosition = duration;
            }
            showProgressDialog(f, CommonUtil.stringForTime(this.mSeekTimePosition), this.mSeekTimePosition, CommonUtil.stringForTime(duration), duration);
        } else if (this.mChangeVolume) {
            float f4 = -f2;
            float f5 = i;
            this.mAudioManager.setStreamVolume(3, this.mGestureDownVolume + ((int) (((this.mAudioManager.getStreamMaxVolume(3) * f4) * 3.0f) / f5)), 0);
            showVolumeDialog(-f4, (int) ((((3.0f * f4) * 100.0f) / f5) + ((this.mGestureDownVolume * 100) / streamMaxVolume)));
        } else if (this.mBrightness && Math.abs(f2) > this.mThreshold) {
            onBrightnessSlide((-f2) / i);
            this.mDownY = f3;
        }
    }

    public void touchSurfaceMoveFullLogic(float f, float f2) {
        int i;
        if (getActivityContext() != null) {
            i = CommonUtil.getCurrentScreenLand((Activity) getActivityContext()) ? this.mScreenHeight : this.mScreenWidth;
        } else {
            i = 0;
        }
        int i2 = this.mThreshold;
        if (f > i2 || f2 > i2) {
            cancelProgressTimer();
            if (f < this.mThreshold) {
                boolean z = Math.abs(((float) CommonUtil.getScreenHeight(getContext())) - this.mDownY) > ((float) this.mSeekEndOffset);
                if (this.mFirstTouch) {
                    this.mBrightness = this.mDownX < ((float) i) * 0.5f && z;
                    this.mFirstTouch = false;
                }
                if (!this.mBrightness) {
                    this.mChangeVolume = z;
                    this.mGestureDownVolume = this.mAudioManager.getStreamVolume(3);
                }
                this.mShowVKey = !z;
            } else if (Math.abs(CommonUtil.getScreenWidth(getContext()) - this.mDownX) > this.mSeekEndOffset) {
                this.mChangePosition = true;
                this.mDownPosition = getCurrentPositionWhenPlaying();
            } else {
                this.mShowVKey = true;
            }
        }
    }

    public void touchSurfaceUp() {
        int i;
        int i2 = 1;
        if (this.mChangePosition) {
            int duration = getDuration();
            int i3 = this.mSeekTimePosition * 100;
            if (duration == 0) {
                duration = 1;
            }
            int i4 = i3 / duration;
            ProgressBar progressBar = this.mBottomProgressBar;
            if (progressBar != null) {
                progressBar.setProgress(i4);
            }
        }
        this.mTouchingProgressBar = false;
        dismissProgressDialog();
        dismissVolumeDialog();
        dismissBrightnessDialog();
        if (this.mChangePosition && getGSYVideoManager() != null && ((i = this.mCurrentState) == 2 || i == 5)) {
            try {
                getGSYVideoManager().seekTo(this.mSeekTimePosition);
            } catch (Exception e) {
                e.printStackTrace();
            }
            int duration2 = getDuration();
            int i5 = this.mSeekTimePosition * 100;
            if (duration2 != 0) {
                i2 = duration2;
            }
            int i6 = i5 / i2;
            SeekBar seekBar = this.mProgressBar;
            if (seekBar != null) {
                seekBar.setProgress(i6);
            }
            if (this.mVideoAllCallBack != null && isCurrentMediaListener()) {
                Debuger.printfLog("onTouchScreenSeekPosition");
                Objects.requireNonNull((GSYSampleCallBack) this.mVideoAllCallBack);
            }
        } else if (this.mBrightness) {
            if (this.mVideoAllCallBack != null && isCurrentMediaListener()) {
                Debuger.printfLog("onTouchScreenSeekLight");
                Objects.requireNonNull((GSYSampleCallBack) this.mVideoAllCallBack);
            }
        } else if (this.mChangeVolume && this.mVideoAllCallBack != null && isCurrentMediaListener()) {
            Debuger.printfLog("onTouchScreenSeekVolume");
            Objects.requireNonNull((GSYSampleCallBack) this.mVideoAllCallBack);
        }
    }

    public void setTextAndProgress(int i, boolean z) {
        int currentPositionWhenPlaying = getCurrentPositionWhenPlaying();
        int duration = getDuration();
        setProgressAndTime((currentPositionWhenPlaying * 100) / (duration == 0 ? 1 : duration), i, currentPositionWhenPlaying, duration, z);
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    public boolean setUp(String str, boolean z, File file, String str2) {
        TextView textView;
        if (!super.setUp(str, z, file, str2)) {
            return false;
        }
        if (!(str2 == null || (textView = this.mTitleTextView) == null)) {
            textView.setText(str2);
        }
        if (this.mIfCurrentIsFullscreen) {
            ImageView imageView = this.mFullscreenButton;
            if (imageView == null) {
                return true;
            }
            imageView.setImageResource(getShrinkImageRes());
            return true;
        }
        ImageView imageView2 = this.mFullscreenButton;
        if (imageView2 == null) {
            return true;
        }
        imageView2.setImageResource(getEnlargeImageRes());
        return true;
    }

    public GSYVideoControlView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public GSYVideoControlView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    public GSYVideoControlView(Context context, Boolean bool) {
        super(context, bool);
    }
}
