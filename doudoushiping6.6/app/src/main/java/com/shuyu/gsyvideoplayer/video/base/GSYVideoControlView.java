package com.shuyu.gsyvideoplayer.video.base;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.AnimationDrawable;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.support.annotation.AbstractC0232f;
import android.support.p019v4.view.animation.LinearOutSlowInInterpolator;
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
import com.google.android.exoplayer2.C6240h;
import com.google.android.exoplayer2.trackselection.C6676a;
import com.shuyu.gsyvideoplayer.C11627R;
import com.shuyu.gsyvideoplayer.p324c.AbstractC11647d;
import com.shuyu.gsyvideoplayer.p324c.AbstractC11650g;
import com.shuyu.gsyvideoplayer.utils.CommonUtil;
import com.shuyu.gsyvideoplayer.utils.Debuger;
import com.shuyu.gsyvideoplayer.video.WaveView;
import io.reactivex.AbstractC18590z;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.disposables.C17788a;
import io.reactivex.observers.AbstractC18552d;
import io.reactivex.p464a.p466b.C17730a;
import io.reactivex.p471f.C17800b;
import java.io.File;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.TimeUnit;

/* loaded from: classes5.dex */
public abstract class GSYVideoControlView extends GSYVideoView implements View.OnClickListener, View.OnTouchListener, SeekBar.OnSeekBarChangeListener {
    private int currentLeftClickTime;
    private int currentRightClickTime;
    private long doubleClickSkipTime;
    ImageView img_skip_left;
    ImageView img_skip_right;
    private long lastTime;
    protected ImageView mBackButton;
    protected ViewGroup mBottomContainer;
    protected ProgressBar mBottomProgressBar;
    protected TextView mCurrentTimeTextView;
    protected Timer mDismissControlViewTimer;
    protected DismissControlViewTimerTask mDismissControlViewTimerTask;
    protected int mDownPosition;
    protected float mDownX;
    protected float mDownY;
    protected ImageView mFullscreenButton;
    protected AbstractC11647d mGSYVideoProgressListener;
    protected int mGestureDownVolume;
    private C17788a mLeftCompositeDisposable;
    protected View mLoadingProgressBar;
    protected AbstractC11650g mLockClickListener;
    protected boolean mLockCurScreen;
    protected ImageView mLockScreen;
    protected float mMoveY;
    protected boolean mNeedLockFull;
    protected TextView mNormalCurrentTimeTextView;
    protected SeekBar mProgressBar;
    protected ProgressTimerTask mProgressTimerTask;
    private C17788a mRightCompositeDisposable;
    protected int mSeekEndOffset;
    protected int mSeekTimePosition;
    protected View mStartButton;
    protected View mThumbImageView;
    protected RelativeLayout mThumbImageViewLayout;
    protected boolean mThumbPlay;
    protected TextView mTitleTextView;
    protected ViewGroup mTopContainer;
    protected TextView mTotalTimeTextView;
    protected ImageView mWartMark;
    private RelativeLayout rl_skip_left_bg;
    private RelativeLayout rl_skip_right_bg;
    AnimationDrawable skip_left_animationDrawable;
    AnimationDrawable skip_right_animationDrawable;
    RelativeLayout surface_container;
    TextView tv_left_skip;
    TextView tv_right_skip;
    protected Timer updateProcessTimer;
    public WaveView wave_left;
    public WaveView wave_right;
    protected int mThreshold = 80;
    protected int mShrinkImageRes = -1;
    protected int mEnlargeImageRes = -1;
    protected int mDismissControlTime = 2500;
    protected float mBrightnessData = -1.0f;
    protected float mSeekRatio = 1.0f;
    protected boolean mTouchingProgressBar = false;
    protected boolean mChangeVolume = false;
    protected boolean mChangePosition = false;
    protected boolean mShowVKey = false;
    protected boolean mBrightness = false;
    protected boolean mFirstTouch = false;
    protected boolean mHideKey = true;
    protected boolean mNeedShowWifiTip = true;
    protected boolean mIsTouchWiget = true;
    protected boolean mIsTouchWigetFull = true;
    protected boolean mSetUpLazy = false;
    private final int skipPreTime = 15000;
    private final int skipNextTime = 5000;
    private final int skipTime = 10000;
    private int RightTime = 10;
    private int LeftTime = 10;
    private int stopTime = 2;
    private int totalClickTime = 2;
    protected GestureDetector gestureDetector = new GestureDetector(getContext().getApplicationContext(), new GestureDetector.SimpleOnGestureListener() { // from class: com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView.4
        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(MotionEvent motionEvent) {
            GSYVideoControlView.this.touchDoubleUp();
            int screenWidth = CommonUtil.getScreenWidth(GSYVideoControlView.this.getContext());
            Math.abs(screenWidth - GSYVideoControlView.this.mDownX);
            int i = screenWidth / 2;
            if (GSYVideoControlView.this.mDownX <= i - 100) {
                GSYVideoControlView.this.startSeekPreAnim();
            } else if (GSYVideoControlView.this.mDownX >= i + 100) {
                GSYVideoControlView.this.startSeekNextAnim();
            }
            return super.onDoubleTap(motionEvent);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
            if (!GSYVideoControlView.this.mChangePosition && !GSYVideoControlView.this.mChangeVolume && !GSYVideoControlView.this.mBrightness) {
                GSYVideoControlView.this.onClickUiToggle();
            }
            return super.onSingleTapConfirmed(motionEvent);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public void onShowPress(MotionEvent motionEvent) {
            super.onShowPress(motionEvent);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onSingleTapUp(MotionEvent motionEvent) {
            return super.onSingleTapUp(motionEvent);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onDown(MotionEvent motionEvent) {
            return super.onDown(motionEvent);
        }
    });

    protected abstract void changeUiToCompleteShow();

    protected abstract void changeUiToError();

    protected abstract void changeUiToNormal();

    protected abstract void changeUiToPauseShow();

    protected abstract void changeUiToPlayingBufferingShow();

    protected abstract void changeUiToPlayingShow();

    protected abstract void changeUiToPreparingShow();

    protected abstract void dismissBrightnessDialog();

    protected abstract void dismissProgressDialog();

    protected abstract void dismissVolumeDialog();

    /* JADX INFO: Access modifiers changed from: protected */
    public abstract void hideAllWidget();

    /* JADX INFO: Access modifiers changed from: protected */
    public abstract void onClickUiToggle();

    public void onStartTrackingTouch(SeekBar seekBar) {
    }

    protected abstract void showBrightnessDialog(float f);

    protected abstract void showProgressDialog(float f, String str, int i, String str2, int i2);

    protected abstract void showVolumeDialog(float f, int i);

    protected abstract void showWifiDialog();

    public void touchDoubleUp() {
    }

    public GSYVideoControlView(@AbstractC0208af Context context) {
        super(context);
    }

    public GSYVideoControlView(@AbstractC0208af Context context, @AbstractC0209ag AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public GSYVideoControlView(@AbstractC0208af Context context, @AbstractC0209ag AttributeSet attributeSet, @AbstractC0232f int i) {
        super(context, attributeSet, i);
    }

    public GSYVideoControlView(Context context, Boolean bool) {
        super(context, bool);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    @SuppressLint({"ClickableViewAccessibility"})
    public void init(Context context) {
        RelativeLayout relativeLayout;
        super.init(context);
        this.rl_skip_left_bg = (RelativeLayout) findViewById(C11627R.C11630id.rl_skip_left_bg);
        this.rl_skip_right_bg = (RelativeLayout) findViewById(C11627R.C11630id.rl_skip_right_bg);
        this.img_skip_left = (ImageView) findViewById(C11627R.C11630id.img_skip_left);
        this.img_skip_right = (ImageView) findViewById(C11627R.C11630id.img_skip_right);
        this.tv_left_skip = (TextView) findViewById(C11627R.C11630id.tv_left_skip);
        this.tv_right_skip = (TextView) findViewById(C11627R.C11630id.tv_right_skip);
        this.surface_container = (RelativeLayout) findViewById(C11627R.C11630id.surface_container);
        this.wave_left = (WaveView) findViewById(C11627R.C11630id.wave_left);
        this.wave_right = (WaveView) findViewById(C11627R.C11630id.wave_right);
        this.skip_right_animationDrawable = (AnimationDrawable) this.img_skip_right.getDrawable();
        this.skip_left_animationDrawable = (AnimationDrawable) this.img_skip_left.getDrawable();
        this.wave_left.setDuration(3000L);
        this.wave_left.setInitialRadius(600.0f);
        this.wave_left.setStyle(Paint.Style.FILL);
        this.wave_left.setColor(getResources().getColor(C11627R.color.click_skip_bg));
        this.wave_left.setInterpolator(new LinearOutSlowInInterpolator());
        this.wave_right.setDuration(3000L);
        this.wave_right.setInitialRadius(600.0f);
        this.wave_right.setStyle(Paint.Style.FILL);
        this.wave_right.setColor(getResources().getColor(C11627R.color.click_skip_bg));
        this.wave_right.setInterpolator(new LinearOutSlowInInterpolator());
        this.mWartMark = (ImageView) findViewById(C11627R.C11630id.video_water_mark);
        this.mStartButton = findViewById(C11627R.C11630id.start);
        this.mTitleTextView = (TextView) findViewById(C11627R.C11630id.title);
        this.mBackButton = (ImageView) findViewById(C11627R.C11630id.back);
        this.mFullscreenButton = (ImageView) findViewById(C11627R.C11630id.fullscreen);
        this.mProgressBar = (SeekBar) findViewById(C11627R.C11630id.progress);
        this.mNormalCurrentTimeTextView = (TextView) findViewById(C11627R.C11630id.tv_normal_current);
        this.mCurrentTimeTextView = (TextView) findViewById(C11627R.C11630id.current);
        this.mTotalTimeTextView = (TextView) findViewById(C11627R.C11630id.total);
        this.mBottomContainer = (ViewGroup) findViewById(C11627R.C11630id.layout_bottom);
        this.mTopContainer = (ViewGroup) findViewById(C11627R.C11630id.layout_top);
        this.mBottomProgressBar = (ProgressBar) findViewById(C11627R.C11630id.bottom_progressbar);
        this.mThumbImageViewLayout = (RelativeLayout) findViewById(C11627R.C11630id.thumb);
        this.mLockScreen = (ImageView) findViewById(C11627R.C11630id.lock_screen);
        this.mLoadingProgressBar = findViewById(C11627R.C11630id.loading);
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
            if (this.mTextureViewContainer != null) {
                this.mTextureViewContainer.setOnClickListener(this);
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
                        if (GSYVideoControlView.this.mCurrentState != 6 && GSYVideoControlView.this.mCurrentState != 7) {
                            GSYVideoControlView.this.lockTouchLogic();
                            if (GSYVideoControlView.this.mLockClickListener != null) {
                                GSYVideoControlView.this.mLockClickListener.mo33103a(view2, GSYVideoControlView.this.mLockCurScreen);
                            }
                        }
                    }
                });
            }
            this.mSeekEndOffset = CommonUtil.dip2px(getActivityContext(), 50.0f);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        cancelProgressTimer();
        cancelDismissControlViewTimer();
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoView, com.shuyu.gsyvideoplayer.p324c.AbstractC11644a
    public void onAutoCompletion() {
        super.onAutoCompletion();
        if (this.mLockCurScreen) {
            lockTouchLogic();
            this.mLockScreen.setVisibility(8);
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoView, com.shuyu.gsyvideoplayer.p324c.AbstractC11644a
    public void onError(int i, int i2) {
        super.onError(i, i2);
        if (this.mLockCurScreen) {
            lockTouchLogic();
            this.mLockScreen.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    public void setStateAndUi(int i) {
        TextView textView;
        TextView textView2;
        this.mCurrentState = i;
        if ((i == 0 && isCurrentMediaListener()) || i == 6 || i == 7) {
            this.mHadPrepared = false;
        }
        int i2 = this.mCurrentState;
        if (i2 == 0) {
            if (isCurrentMediaListener()) {
                cancelProgressTimer();
                getGSYVideoManager().releaseMediaPlayer();
                releasePauseCover();
                this.mBufferPoint = 0;
                this.mSaveChangeViewTIme = 0L;
            }
            if (this.mAudioManager != null) {
                this.mAudioManager.abandonAudioFocus(this.onAudioFocusChangeListener);
            }
            releaseNetWorkState();
        } else if (i2 == 1) {
            resetProgressAndTime();
        } else if (i2 == 2) {
            startProgressTimer();
        } else if (i2 == 5) {
            startProgressTimer();
        } else if (i2 == 6) {
            cancelProgressTimer();
            SeekBar seekBar = this.mProgressBar;
            if (seekBar != null) {
                seekBar.setProgress(100);
            }
            TextView textView3 = this.mCurrentTimeTextView;
            if (!(textView3 == null || (textView2 = this.mTotalTimeTextView) == null)) {
                textView3.setText(textView2.getText());
            }
            if (!(this.mCurrentTimeTextView == null || this.mTotalTimeTextView == null || (textView = this.mNormalCurrentTimeTextView) == null)) {
                textView.setText(((Object) this.mTotalTimeTextView.getText()) + "/" + ((Object) this.mTotalTimeTextView.getText()));
            }
            ProgressBar progressBar = this.mBottomProgressBar;
            if (progressBar != null) {
                progressBar.setProgress(100);
            }
        } else if (i2 == 7 && isCurrentMediaListener()) {
            getGSYVideoManager().releaseMediaPlayer();
        }
        resolveUIState(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.base.GSYTextureRenderView
    public void setSmallVideoTextureView(View.OnTouchListener onTouchListener) {
        super.setSmallVideoTextureView(onTouchListener);
        this.mThumbImageViewLayout.setOnTouchListener(onTouchListener);
    }

    public void onClick(View view) {
        int id = view.getId();
        if (this.mHideKey && this.mIfCurrentIsFullscreen) {
            CommonUtil.hideNavKey(this.mContext);
        }
        if (id == C11627R.C11630id.start) {
            clickStartIcon();
        } else if (id == C11627R.C11630id.surface_container && this.mCurrentState == 7) {
            if (this.mVideoAllCallBack != null) {
                Debuger.printfLog("onClickStartError");
                this.mVideoAllCallBack.mo33099f(this.mOriginUrl, this.mTitle, this);
            }
            prepareVideo();
        } else if (id == C11627R.C11630id.thumb) {
            if (this.mThumbPlay) {
                if (TextUtils.isEmpty(this.mUrl)) {
                    Debuger.printfError("********" + getResources().getString(C11627R.string.no_url));
                } else if (this.mCurrentState == 0) {
                    startPlayLogic();
                } else if (this.mCurrentState == 6) {
                    onClickUiToggle();
                }
            }
        } else if (id == C11627R.C11630id.surface_container) {
            if (this.mVideoAllCallBack != null && isCurrentMediaListener()) {
                if (this.mIfCurrentIsFullscreen) {
                    Debuger.printfLog("onClickBlankFullscreen");
                    this.mVideoAllCallBack.mo33081x(this.mOriginUrl, this.mTitle, this);
                } else {
                    Debuger.printfLog("onClickBlank");
                    this.mVideoAllCallBack.mo33082w(this.mOriginUrl, this.mTitle, this);
                }
            }
            startDismissControlViewTimer();
        }
    }

    public void onclickSurface() {
        if (this.mVideoAllCallBack != null && isCurrentMediaListener()) {
            if (this.mIfCurrentIsFullscreen) {
                Debuger.printfLog("onClickBlankFullscreen");
                this.mVideoAllCallBack.mo33081x(this.mOriginUrl, this.mTitle, this);
            } else {
                Debuger.printfLog("onClickBlank");
                this.mVideoAllCallBack.mo33082w(this.mOriginUrl, this.mTitle, this);
            }
        }
        startDismissControlViewTimer();
    }

    private void startSkipLeftLoopRequest() {
        if (this.mLeftCompositeDisposable == null) {
            this.mLeftCompositeDisposable = new C17788a();
        }
        if (this.LeftTime == 20) {
            this.mLeftCompositeDisposable.m17132a();
            this.mLeftCompositeDisposable.mo16997a((AbstractC17789b) AbstractC18590z.m15486a(0L, 500L, TimeUnit.MILLISECONDS).m15250c(C17800b.m17020b()).m15425a(C17730a.m17310a()).m15176f((AbstractC18590z<Long>) new AbstractC18552d<Object>() { // from class: com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView.2
                @Override // io.reactivex.AbstractC17742ag
                public void onComplete() {
                }

                @Override // io.reactivex.AbstractC17742ag
                public void onError(Throwable th) {
                }

                @Override // io.reactivex.AbstractC17742ag
                public void onNext(Object obj) {
                    if (GSYVideoControlView.this.currentLeftClickTime > 0) {
                        GSYVideoControlView gSYVideoControlView = GSYVideoControlView.this;
                        gSYVideoControlView.currentLeftClickTime--;
                    }
                    if (GSYVideoControlView.this.currentLeftClickTime <= 0 && GSYVideoControlView.this.img_skip_left.getVisibility() == 0) {
                        if (GSYVideoControlView.this.wave_left != null) {
                            GSYVideoControlView.this.wave_left.stopImmediately();
                        }
                        GSYVideoControlView.this.skip_left_animationDrawable.stop();
                        GSYVideoControlView.this.tv_left_skip.setVisibility(8);
                        GSYVideoControlView.this.rl_skip_left_bg.setVisibility(4);
                        GSYVideoControlView.this.LeftTime = 10;
                        GSYVideoControlView.this.currentLeftClickTime = 0;
                        GSYVideoControlView.this.img_skip_left.setVisibility(8);
                    }
                }
            }));
        }
    }

    private void startSkipRightLoopRequest() {
        if (this.mRightCompositeDisposable == null) {
            this.mRightCompositeDisposable = new C17788a();
        }
        if (this.RightTime == 20) {
            this.mRightCompositeDisposable.m17132a();
            this.mRightCompositeDisposable.mo16997a((AbstractC17789b) AbstractC18590z.m15486a(0L, 500L, TimeUnit.MILLISECONDS).m15250c(C17800b.m17020b()).m15425a(C17730a.m17310a()).m15176f((AbstractC18590z<Long>) new AbstractC18552d<Object>() { // from class: com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView.3
                @Override // io.reactivex.AbstractC17742ag
                public void onComplete() {
                }

                @Override // io.reactivex.AbstractC17742ag
                public void onError(Throwable th) {
                }

                @Override // io.reactivex.AbstractC17742ag
                public void onNext(Object obj) {
                    if (GSYVideoControlView.this.currentRightClickTime > 0) {
                        GSYVideoControlView gSYVideoControlView = GSYVideoControlView.this;
                        gSYVideoControlView.currentRightClickTime--;
                    }
                    if (GSYVideoControlView.this.currentRightClickTime <= 0 && GSYVideoControlView.this.img_skip_right.getVisibility() == 0) {
                        if (GSYVideoControlView.this.wave_right != null) {
                            GSYVideoControlView.this.wave_right.stopImmediately();
                        }
                        GSYVideoControlView.this.skip_right_animationDrawable.stop();
                        GSYVideoControlView.this.tv_right_skip.setVisibility(8);
                        GSYVideoControlView.this.rl_skip_right_bg.setVisibility(4);
                        GSYVideoControlView.this.RightTime = 10;
                        GSYVideoControlView.this.currentRightClickTime = 0;
                        GSYVideoControlView.this.img_skip_right.setVisibility(8);
                    }
                }
            }));
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void startSeekPreAnim() {
        long currentPosition = getGSYVideoManager().getCurrentPosition();
        if (currentPosition - 10000 > 0) {
            getGSYVideoManager().seekTo(currentPosition - 15000);
        } else {
            getGSYVideoManager().seekTo(0L);
            this.RightTime = 10;
            this.LeftTime = 10;
            this.currentLeftClickTime = 0;
        }
        this.wave_left.start();
        this.tv_left_skip.setVisibility(0);
        this.tv_left_skip.setText(this.LeftTime + "秒");
        this.img_skip_left.setVisibility(0);
        this.rl_skip_left_bg.setVisibility(0);
        this.currentLeftClickTime = this.currentLeftClickTime + 2;
        this.LeftTime += 10;
        if (this.LeftTime > 10) {
            this.currentLeftClickTime = 2;
        }
        if (this.LeftTime == 20) {
            this.skip_left_animationDrawable.selectDrawable(0);
            this.skip_left_animationDrawable.setOneShot(false);
            this.skip_left_animationDrawable.start();
        }
        this.lastTime = System.currentTimeMillis();
        startSkipLeftLoopRequest();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void startSeekNextAnim() {
        long currentPosition = getGSYVideoManager().getCurrentPosition();
        long duration = getGSYVideoManager().getDuration();
        if (10000 + currentPosition < duration) {
            getGSYVideoManager().seekTo(currentPosition + C6240h.f19327a);
        } else {
            getGSYVideoManager().seekTo(duration);
        }
        this.img_skip_right.setVisibility(0);
        this.wave_right.start();
        this.tv_right_skip.setVisibility(0);
        this.rl_skip_right_bg.setVisibility(0);
        this.tv_right_skip.setText(this.RightTime + "秒");
        if (System.currentTimeMillis() - this.lastTime < 500) {
            this.lastTime = System.currentTimeMillis();
        }
        this.currentRightClickTime += 2;
        this.RightTime += 10;
        if (this.RightTime > 10) {
            this.currentRightClickTime = 2;
        }
        if (this.RightTime == 20) {
            this.skip_right_animationDrawable.selectDrawable(0);
            this.skip_right_animationDrawable.setOneShot(false);
            this.skip_right_animationDrawable.start();
        }
        this.lastTime = System.currentTimeMillis();
        startSkipRightLoopRequest();
    }

    /* JADX WARN: Code restructure failed: missing block: B:47:0x009b, code lost:
        if (r7 != 2) goto L56;
     */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouch(android.view.View r7, android.view.MotionEvent r8) {
        /*
            r6 = this;
            int r7 = r7.getId()
            float r0 = r8.getX()
            float r1 = r8.getY()
            boolean r2 = r6.mIfCurrentIsFullscreen
            r3 = 1
            if (r2 == 0) goto L20
            boolean r2 = r6.mLockCurScreen
            if (r2 == 0) goto L20
            boolean r2 = r6.mNeedLockFull
            if (r2 == 0) goto L20
            r6.onClickUiToggle()
            r6.startDismissControlViewTimer()
            return r3
        L20:
            int r2 = com.shuyu.gsyvideoplayer.C11627R.C11630id.fullscreen
            r4 = 0
            if (r7 != r2) goto L26
            return r4
        L26:
            int r2 = com.shuyu.gsyvideoplayer.C11627R.C11630id.surface_container
            r5 = 2
            if (r7 != r2) goto L8f
            int r7 = r8.getAction()
            java.lang.String r2 = "ZZZ@@@"
            if (r7 == 0) goto L81
            if (r7 == r3) goto L6f
            if (r7 == r5) goto L38
            goto L89
        L38:
            java.lang.String r7 = "666rd_ACTION_MOVE"
            com.danikula.videocache.p154f.C4446a.m55753d(r2, r7)
            float r7 = r6.mDownX
            float r0 = r0 - r7
            float r7 = r6.mDownY
            float r7 = r1 - r7
            float r2 = java.lang.Math.abs(r0)
            float r3 = java.lang.Math.abs(r7)
            boolean r5 = r6.mIfCurrentIsFullscreen
            if (r5 == 0) goto L54
            boolean r5 = r6.mIsTouchWigetFull
            if (r5 != 0) goto L5c
        L54:
            boolean r5 = r6.mIsTouchWiget
            if (r5 == 0) goto L6b
            boolean r5 = r6.mIfCurrentIsFullscreen
            if (r5 != 0) goto L6b
        L5c:
            boolean r5 = r6.mChangePosition
            if (r5 != 0) goto L6b
            boolean r5 = r6.mChangeVolume
            if (r5 != 0) goto L6b
            boolean r5 = r6.mBrightness
            if (r5 != 0) goto L6b
            r6.touchSurfaceMoveFullLogic(r2, r3)
        L6b:
            r6.touchSurfaceMove(r0, r7, r1)
            goto L89
        L6f:
            r6.startDismissControlViewTimer()
            r6.touchSurfaceUp()
            r6.startProgressTimer()
            boolean r7 = r6.mHideKey
            if (r7 == 0) goto L89
            boolean r7 = r6.mShowVKey
            if (r7 == 0) goto L89
            return r3
        L81:
            java.lang.String r7 = "666rd_ACTION_DOWN"
            com.danikula.videocache.p154f.C4446a.m55753d(r2, r7)
            r6.touchSurfaceDown(r0, r1)
        L89:
            android.view.GestureDetector r7 = r6.gestureDetector
            r7.onTouchEvent(r8)
            goto Lcb
        L8f:
            int r0 = com.shuyu.gsyvideoplayer.C11627R.C11630id.progress
            if (r7 != r0) goto Lcb
            int r7 = r8.getAction()
            if (r7 == 0) goto Lb7
            if (r7 == r3) goto L9e
            if (r7 == r5) goto Lba
            goto Lcb
        L9e:
            r6.startDismissControlViewTimer()
            r6.startProgressTimer()
            android.view.ViewParent r7 = r6.getParent()
        La8:
            if (r7 == 0) goto Lb2
            r7.requestDisallowInterceptTouchEvent(r4)
            android.view.ViewParent r7 = r7.getParent()
            goto La8
        Lb2:
            r7 = -1082130432(0xffffffffbf800000, float:-1.0)
            r6.mBrightnessData = r7
            goto Lcb
        Lb7:
            r6.cancelDismissControlViewTimer()
        Lba:
            r6.cancelProgressTimer()
            android.view.ViewParent r7 = r6.getParent()
        Lc1:
            if (r7 == 0) goto Lcb
            r7.requestDisallowInterceptTouchEvent(r3)
            android.view.ViewParent r7 = r7.getParent()
            goto Lc1
        Lcb:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView.onTouch(android.view.View, android.view.MotionEvent):boolean");
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoView, com.gen.p172mh.webapp_extensions.views.player.AbstractC5615b
    public boolean setUp(String str, boolean z, String str2) {
        return setUp(str, z, null, str2);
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

    public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        if (z) {
            this.mTouchingProgressBar = true;
        }
    }

    public void onStopTrackingTouch(SeekBar seekBar) {
        this.mTouchingProgressBar = false;
        if (this.mVideoAllCallBack != null && isCurrentMediaListener()) {
            if (isIfCurrentIsFullscreen()) {
                Debuger.printfLog("onClickSeekbarFullscreen");
                this.mVideoAllCallBack.mo33093l(this.mOriginUrl, this.mTitle, this);
            } else {
                Debuger.printfLog("onClickSeekbar");
                this.mVideoAllCallBack.mo33094k(this.mOriginUrl, this.mTitle, this);
            }
        }
        if (getGSYVideoManager() != null && this.mHadPlay) {
            try {
                getGSYVideoManager().seekTo((seekBar.getProgress() * getDuration()) / 100);
            } catch (Exception e) {
                Debuger.printfWarning(e.toString());
            }
        }
    }

    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoView, com.shuyu.gsyvideoplayer.p324c.AbstractC11644a
    public void onPrepared() {
        super.onPrepared();
        if (this.mCurrentState == 1) {
            startProgressTimer();
        }
    }

    @Override // com.shuyu.gsyvideoplayer.p324c.AbstractC11644a
    public void onBufferingUpdate(int i) {
        if (this.mCurrentState != 0 && this.mCurrentState != 1) {
            if (i != 0) {
                setTextAndProgress(i);
                this.mBufferPoint = i;
                Debuger.printfLog("Net speed: " + getNetSpeedText() + " percent " + i);
            }
            if (this.mProgressBar != null && this.mLooping && this.mHadPlay && i == 0 && this.mProgressBar.getProgress() >= this.mProgressBar.getMax() - 1) {
                loopSetProgressAndTime();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.shuyu.gsyvideoplayer.video.base.GSYVideoView
    public void prepareVideo() {
        if (this.mSetUpLazy) {
            super.setUp(this.mOriginUrl, this.mCache, this.mCachePath, this.mMapHeadData, this.mTitle);
        }
        super.prepareVideo();
    }

    protected void touchSurfaceDown(float f, float f2) {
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

    /* JADX INFO: Access modifiers changed from: protected */
    public void touchSurfaceMove(float f, float f2, float f3) {
        int streamMaxVolume;
        int i = CommonUtil.getCurrentScreenLand((Activity) getActivityContext()) ? this.mScreenHeight : this.mScreenWidth;
        int i2 = CommonUtil.getCurrentScreenLand((Activity) getActivityContext()) ? this.mScreenWidth : this.mScreenHeight;
        boolean z = this.mChangePosition;
        if (z) {
            int duration = getDuration();
            this.mSeekTimePosition = (int) (this.mDownPosition + (((duration * f) / i) / this.mSeekRatio));
            if (this.mSeekTimePosition > duration) {
                this.mSeekTimePosition = duration;
            }
            showProgressDialog(f, CommonUtil.stringForTime(this.mSeekTimePosition), this.mSeekTimePosition, CommonUtil.stringForTime(duration), duration);
        } else if (this.mChangeVolume) {
            float f4 = -f2;
            float f5 = i2;
            this.mAudioManager.setStreamVolume(3, this.mGestureDownVolume + ((int) (((this.mAudioManager.getStreamMaxVolume(3) * f4) * 3.0f) / f5)), 0);
            showVolumeDialog(-f4, (int) (((this.mGestureDownVolume * 100) / streamMaxVolume) + (((3.0f * f4) * 100.0f) / f5)));
        } else if (!z && this.mBrightness && Math.abs(f2) > this.mThreshold) {
            onBrightnessSlide((-f2) / i2);
            this.mDownY = f3;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void touchSurfaceMoveFullLogic(float f, float f2) {
        int i = CommonUtil.getCurrentScreenLand((Activity) getActivityContext()) ? this.mScreenHeight : this.mScreenWidth;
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

    /* JADX INFO: Access modifiers changed from: protected */
    public void touchSurfaceUp() {
        if (this.mChangePosition) {
            int duration = getDuration();
            int i = this.mSeekTimePosition * 100;
            if (duration == 0) {
                duration = 1;
            }
            int i2 = i / duration;
            ProgressBar progressBar = this.mBottomProgressBar;
            if (progressBar != null) {
                progressBar.setProgress(i2);
            }
        }
        this.mTouchingProgressBar = false;
        dismissProgressDialog();
        dismissVolumeDialog();
        dismissBrightnessDialog();
        if (this.mChangePosition && getGSYVideoManager() != null && (this.mCurrentState == 2 || this.mCurrentState == 5)) {
            try {
                getGSYVideoManager().seekTo(this.mSeekTimePosition);
            } catch (Exception e) {
                e.printStackTrace();
            }
            if (this.mVideoAllCallBack != null && isCurrentMediaListener()) {
                Debuger.printfLog("onTouchScreenSeekPosition");
                this.mVideoAllCallBack.mo33086s(this.mOriginUrl, this.mTitle, this);
            }
        } else if (this.mBrightness) {
            if (this.mVideoAllCallBack != null && isCurrentMediaListener()) {
                Debuger.printfLog("onTouchScreenSeekLight");
                this.mVideoAllCallBack.mo33085t(this.mOriginUrl, this.mTitle, this);
            }
        } else if (this.mChangeVolume && this.mVideoAllCallBack != null && isCurrentMediaListener()) {
            Debuger.printfLog("onTouchScreenSeekVolume");
            this.mVideoAllCallBack.mo33087r(this.mOriginUrl, this.mTitle, this);
        }
    }

    protected void resolveUIState(int i) {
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

    /* JADX INFO: Access modifiers changed from: protected */
    public void clickStartIcon() {
        if (TextUtils.isEmpty(this.mUrl)) {
            Debuger.printfError("********" + getResources().getString(C11627R.string.no_url));
        } else if (this.mCurrentState == 0 || this.mCurrentState == 7) {
            startButtonLogic();
        } else if (this.mCurrentState == 2) {
            try {
                onVideoPause();
            } catch (Exception e) {
                e.printStackTrace();
            }
            setStateAndUi(5);
            if (this.mVideoAllCallBack != null && isCurrentMediaListener()) {
                if (this.mIfCurrentIsFullscreen) {
                    Debuger.printfLog("onClickStopFullscreen");
                    this.mVideoAllCallBack.mo33097h(this.mOriginUrl, this.mTitle, this);
                    return;
                }
                Debuger.printfLog("onClickStop");
                this.mVideoAllCallBack.mo33098g(this.mOriginUrl, this.mTitle, this);
            }
        } else if (this.mCurrentState == 5) {
            if (this.mVideoAllCallBack != null && isCurrentMediaListener()) {
                if (this.mIfCurrentIsFullscreen) {
                    Debuger.printfLog("onClickResumeFullscreen");
                    this.mVideoAllCallBack.mo33095j(this.mOriginUrl, this.mTitle, this);
                } else {
                    Debuger.printfLog("onClickResume");
                    this.mVideoAllCallBack.mo33096i(this.mOriginUrl, this.mTitle, this);
                }
            }
            try {
                getGSYVideoManager().start();
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            setStateAndUi(2);
        } else if (this.mCurrentState == 6) {
            startButtonLogic();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void lockTouchLogic() {
        if (this.mLockCurScreen) {
            this.mLockScreen.setImageResource(C11627R.C11629drawable.video_unlock_screen_icon);
            this.mLockCurScreen = false;
            return;
        }
        this.mLockScreen.setImageResource(C11627R.C11629drawable.video_lock_screen_icon);
        this.mLockCurScreen = true;
        hideAllWidget();
    }

    protected void startProgressTimer() {
        cancelProgressTimer();
        this.updateProcessTimer = new Timer();
        this.mProgressTimerTask = new ProgressTimerTask();
        this.updateProcessTimer.schedule(this.mProgressTimerTask, 0L, 300L);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void cancelProgressTimer() {
        Timer timer = this.updateProcessTimer;
        if (timer != null) {
            timer.cancel();
            this.updateProcessTimer = null;
        }
        ProgressTimerTask progressTimerTask = this.mProgressTimerTask;
        if (progressTimerTask != null) {
            progressTimerTask.cancel();
            this.mProgressTimerTask = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void setTextAndProgress(int i) {
        int currentPositionWhenPlaying = getCurrentPositionWhenPlaying();
        int duration = getDuration();
        setProgressAndTime((currentPositionWhenPlaying * 100) / (duration == 0 ? 1 : duration), i, currentPositionWhenPlaying, duration);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void setProgressAndTime(int i, int i2, int i3, int i4) {
        if (this.mGSYVideoProgressListener != null && this.mCurrentState == 2) {
            this.mGSYVideoProgressListener.mo33104a(i, i2, i3, i4);
        }
        SeekBar seekBar = this.mProgressBar;
        if (seekBar != null && this.mTotalTimeTextView != null && this.mCurrentTimeTextView != null) {
            if (!this.mTouchingProgressBar && i != 0) {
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
                TextView textView = this.mNormalCurrentTimeTextView;
                textView.setText(CommonUtil.stringForTime(i3) + "/" + CommonUtil.stringForTime(i4));
            }
            ProgressBar progressBar = this.mBottomProgressBar;
            if (progressBar != null) {
                if (i != 0) {
                    progressBar.setProgress(i);
                }
                setSecondaryProgress(i2);
            }
        }
    }

    protected void setSecondaryProgress(int i) {
        if (!(this.mProgressBar == null || i == 0 || getGSYVideoManager().isCacheFile())) {
            this.mProgressBar.setSecondaryProgress(i);
        }
        if (this.mBottomProgressBar != null && i != 0 && !getGSYVideoManager().isCacheFile()) {
            this.mBottomProgressBar.setSecondaryProgress(i);
        }
    }

    protected void resetProgressAndTime() {
        SeekBar seekBar = this.mProgressBar;
        if (seekBar != null && this.mTotalTimeTextView != null && this.mCurrentTimeTextView != null) {
            seekBar.setProgress(0);
            this.mProgressBar.setSecondaryProgress(0);
            this.mCurrentTimeTextView.setText(CommonUtil.stringForTime(0));
            this.mTotalTimeTextView.setText(CommonUtil.stringForTime(0));
            this.mNormalCurrentTimeTextView.setText("00:00/00:00");
            ProgressBar progressBar = this.mBottomProgressBar;
            if (progressBar != null) {
                progressBar.setProgress(0);
                this.mBottomProgressBar.setSecondaryProgress(0);
            }
        }
    }

    protected void loopSetProgressAndTime() {
        SeekBar seekBar = this.mProgressBar;
        if (seekBar != null && this.mTotalTimeTextView != null && this.mCurrentTimeTextView != null && this.mNormalCurrentTimeTextView != null) {
            seekBar.setProgress(0);
            this.mProgressBar.setSecondaryProgress(0);
            this.mCurrentTimeTextView.setText(CommonUtil.stringForTime(0));
            TextView textView = this.mNormalCurrentTimeTextView;
            textView.setText(CommonUtil.stringForTime(0) + "/" + this.mTotalTimeTextView.getText().toString());
            ProgressBar progressBar = this.mBottomProgressBar;
            if (progressBar != null) {
                progressBar.setProgress(0);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void startDismissControlViewTimer() {
        cancelDismissControlViewTimer();
        this.mDismissControlViewTimer = new Timer();
        this.mDismissControlViewTimerTask = new DismissControlViewTimerTask();
        this.mDismissControlViewTimer.schedule(this.mDismissControlViewTimerTask, this.mDismissControlTime);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void cancelDismissControlViewTimer() {
        Timer timer = this.mDismissControlViewTimer;
        if (timer != null) {
            timer.cancel();
            this.mDismissControlViewTimer = null;
        }
        DismissControlViewTimerTask dismissControlViewTimerTask = this.mDismissControlViewTimerTask;
        if (dismissControlViewTimerTask != null) {
            dismissControlViewTimerTask.cancel();
            this.mDismissControlViewTimerTask = null;
        }
    }

    protected void resolveThumbImage(View view) {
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

    /* JADX INFO: Access modifiers changed from: protected */
    public void setViewShowState(View view, int i) {
        if (view != null) {
            view.setVisibility(i);
        }
    }

    protected void onBrightnessSlide(float f) {
        this.mBrightnessData = ((Activity) this.mContext).getWindow().getAttributes().screenBrightness;
        float f2 = this.mBrightnessData;
        if (f2 <= 0.0f) {
            this.mBrightnessData = 0.5f;
        } else if (f2 < 0.01f) {
            this.mBrightnessData = 0.01f;
        }
        WindowManager.LayoutParams attributes = ((Activity) this.mContext).getWindow().getAttributes();
        attributes.screenBrightness = this.mBrightnessData + f;
        if (attributes.screenBrightness > 1.0f) {
            attributes.screenBrightness = 1.0f;
        } else if (attributes.screenBrightness < 0.01f) {
            attributes.screenBrightness = 0.01f;
        }
        showBrightnessDialog(attributes.screenBrightness);
        ((Activity) this.mContext).getWindow().setAttributes(attributes);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void setScreenBrightness(float f) {
        WindowManager.LayoutParams attributes = ((Activity) this.mContext).getWindow().getAttributes();
        attributes.screenBrightness = f;
        if (attributes.screenBrightness > 1.0f) {
            attributes.screenBrightness = 1.0f;
        } else if (attributes.screenBrightness < 0.01f) {
            attributes.screenBrightness = 0.01f;
        }
        ((Activity) this.mContext).getWindow().setAttributes(attributes);
    }

    public float getScreenBrightness() {
        float f = ((Activity) this.mContext).getWindow().getAttributes().screenBrightness;
        if (f > 1.0f) {
            return 1.0f;
        }
        if (f < 0.01f) {
            return 0.01f;
        }
        return f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes5.dex */
    public class ProgressTimerTask extends TimerTask {
        private ProgressTimerTask() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            if (GSYVideoControlView.this.mCurrentState == 2 || GSYVideoControlView.this.mCurrentState == 5) {
                GSYVideoControlView.this.post(new Runnable() { // from class: com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView.ProgressTimerTask.1
                    @Override // java.lang.Runnable
                    public void run() {
                        GSYVideoControlView.this.setTextAndProgress(0);
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes5.dex */
    public class DismissControlViewTimerTask extends TimerTask {
        private DismissControlViewTimerTask() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            if (GSYVideoControlView.this.mCurrentState != 0 && GSYVideoControlView.this.mCurrentState != 7 && GSYVideoControlView.this.mCurrentState != 6 && GSYVideoControlView.this.getActivityContext() != null) {
                ((Activity) GSYVideoControlView.this.getActivityContext()).runOnUiThread(new Runnable() { // from class: com.shuyu.gsyvideoplayer.video.base.GSYVideoControlView.DismissControlViewTimerTask.1
                    @Override // java.lang.Runnable
                    public void run() {
                        GSYVideoControlView.this.hideAllWidget();
                        GSYVideoControlView.this.setViewShowState(GSYVideoControlView.this.mLockScreen, 8);
                        if (GSYVideoControlView.this.mHideKey && GSYVideoControlView.this.mIfCurrentIsFullscreen && GSYVideoControlView.this.mShowVKey) {
                            CommonUtil.hideNavKey(GSYVideoControlView.this.mContext);
                        }
                    }
                });
            }
        }
    }

    public boolean setUpLazy(String str, boolean z, File file, Map<String, String> map, String str2) {
        this.mOriginUrl = str;
        this.mCache = z;
        this.mCachePath = file;
        this.mSetUpLazy = true;
        this.mTitle = str2;
        this.mMapHeadData = map;
        if (isCurrentMediaListener() && System.currentTimeMillis() - this.mSaveChangeViewTIme < C6676a.f21793f) {
            return false;
        }
        this.mUrl = "waiting";
        this.mCurrentState = 0;
        return true;
    }

    public void initUIState() {
        setStateAndUi(0);
    }

    public RelativeLayout getThumbImageViewLayout() {
        return this.mThumbImageViewLayout;
    }

    public void setThumbImageView(View view) {
        if (this.mThumbImageViewLayout != null) {
            this.mThumbImageView = view;
            resolveThumbImage(view);
        }
    }

    public void clearThumbImageView() {
        RelativeLayout relativeLayout = this.mThumbImageViewLayout;
        if (relativeLayout != null) {
            relativeLayout.removeAllViews();
        }
    }

    public View getThumbImageView() {
        return this.mThumbImageView;
    }

    public TextView getTitleTextView() {
        return this.mTitleTextView;
    }

    public ImageView getWaterMark() {
        return this.mWartMark;
    }

    public View getStartButton() {
        return this.mStartButton;
    }

    public ImageView getFullscreenButton() {
        return this.mFullscreenButton;
    }

    public ImageView getBackButton() {
        return this.mBackButton;
    }

    public ViewGroup getTopContainer() {
        return this.mTopContainer;
    }

    public int getEnlargeImageRes() {
        int i = this.mEnlargeImageRes;
        return i == -1 ? C11627R.C11629drawable.video_half_screen_icon : i;
    }

    public void setEnlargeImageRes(int i) {
        this.mEnlargeImageRes = i;
    }

    public int getShrinkImageRes() {
        int i = this.mShrinkImageRes;
        return i == -1 ? C11627R.C11629drawable.video_full_screen_icon : i;
    }

    public void setShrinkImageRes(int i) {
        this.mShrinkImageRes = i;
    }

    public void setIsTouchWigetFull(boolean z) {
        this.mIsTouchWigetFull = z;
    }

    public void setThumbPlay(boolean z) {
        this.mThumbPlay = z;
    }

    public boolean isHideKey() {
        return this.mHideKey;
    }

    public void setHideKey(boolean z) {
        this.mHideKey = z;
    }

    public boolean isNeedShowWifiTip() {
        return this.mNeedShowWifiTip;
    }

    public boolean isTouchWiget() {
        return this.mIsTouchWiget;
    }

    public void setIsTouchWiget(boolean z) {
        this.mIsTouchWiget = z;
    }

    public boolean isTouchWigetFull() {
        return this.mIsTouchWigetFull;
    }

    public void setNeedShowWifiTip(boolean z) {
        this.mNeedShowWifiTip = z;
    }

    public void setSeekRatio(float f) {
        if (f >= 0.0f) {
            this.mSeekRatio = f;
        }
    }

    public float getSeekRatio() {
        return this.mSeekRatio;
    }

    public boolean isNeedLockFull() {
        return this.mNeedLockFull;
    }

    public void setNeedLockFull(boolean z) {
        this.mNeedLockFull = z;
    }

    public void setLockClickListener(AbstractC11650g gVar) {
        this.mLockClickListener = gVar;
    }

    public void setDismissControlTime(int i) {
        this.mDismissControlTime = i;
    }

    public int getDismissControlTime() {
        return this.mDismissControlTime;
    }

    public void setGSYVideoProgressListener(AbstractC11647d dVar) {
        this.mGSYVideoProgressListener = dVar;
    }

    public void setResetCurrentTime() {
        SeekBar seekBar = this.mProgressBar;
        if (seekBar != null && this.mTotalTimeTextView != null && this.mCurrentTimeTextView != null) {
            seekBar.setProgress(0);
            this.mProgressBar.setSecondaryProgress(0);
            this.mCurrentTimeTextView.setText(CommonUtil.stringForTime(0));
            TextView textView = this.mNormalCurrentTimeTextView;
            textView.setText(CommonUtil.stringForTime(0) + "/" + ((Object) this.mTotalTimeTextView.getText()));
            ProgressBar progressBar = this.mBottomProgressBar;
            if (progressBar != null) {
                progressBar.setProgress(0);
            }
        }
    }

    public SeekBar getCurrentProgressBar() {
        return this.mProgressBar;
    }

    public TextView getCurrentTextView() {
        return this.mCurrentTimeTextView;
    }

    public TextView getTotalTextView() {
        return this.mTotalTimeTextView;
    }

    public void AdPlayer() {
        if (TextUtils.isEmpty(this.mUrl)) {
            Debuger.printfError("********" + getResources().getString(C11627R.string.no_url));
        } else if (this.mCurrentState == 0 || this.mCurrentState == 7) {
            startButtonLogic();
        } else if (this.mCurrentState == 2) {
            try {
                onVideoPause();
            } catch (Exception e) {
                e.printStackTrace();
            }
            setStateAndUi(5);
            if (this.mVideoAllCallBack != null && isCurrentMediaListener()) {
                if (this.mIfCurrentIsFullscreen) {
                    Debuger.printfLog("onClickStopFullscreen");
                    this.mVideoAllCallBack.mo33097h(this.mOriginUrl, this.mTitle, this);
                    return;
                }
                Debuger.printfLog("onClickStop");
                this.mVideoAllCallBack.mo33098g(this.mOriginUrl, this.mTitle, this);
            }
        } else if (this.mCurrentState == 5) {
            if (this.mVideoAllCallBack != null && isCurrentMediaListener()) {
                if (this.mIfCurrentIsFullscreen) {
                    Debuger.printfLog("onClickResumeFullscreen");
                    this.mVideoAllCallBack.mo33095j(this.mOriginUrl, this.mTitle, this);
                } else {
                    Debuger.printfLog("onClickResume");
                    this.mVideoAllCallBack.mo33096i(this.mOriginUrl, this.mTitle, this);
                }
            }
            try {
                addTextureView();
                getGSYVideoManager().start();
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            setStateAndUi(2);
        } else if (this.mCurrentState == 6) {
            startButtonLogic();
        }
    }
}
