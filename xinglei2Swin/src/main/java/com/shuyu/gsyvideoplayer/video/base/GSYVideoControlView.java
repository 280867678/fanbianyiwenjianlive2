package com.shuyu.gsyvideoplayer.video.base;

import android.app.Activity;
import android.content.Context;
import android.media.AudioManager;
import android.os.Handler;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.View.OnClickListener;
import android.view.View.OnLongClickListener;
import android.view.View.OnTouchListener;
import android.view.ViewGroup;
import android.view.ViewGroup.LayoutParams;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.SeekBar.OnSeekBarChangeListener;
import android.widget.TextView;
import androidx.annotation.AttrRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.facebook.common.util.UriUtil;
import com.shuyu.gsyvideoplayer.R;
import com.shuyu.gsyvideoplayer.listener.GSYVideoProgressListener;
import com.shuyu.gsyvideoplayer.listener.LockClickListener;
import com.shuyu.gsyvideoplayer.utils.CommonUtil;
import com.shuyu.gsyvideoplayer.utils.Debuger;
import java.io.File;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;

public abstract class GSYVideoControlView extends GSYVideoView implements OnClickListener, OnTouchListener, OnSeekBarChangeListener {
    protected GestureDetector gestureDetector = new GestureDetector(getContext().getApplicationContext(), new GSYVideoControlView$2(this));
    private boolean isLongClick = true;
    protected ImageView mBackButton;
    protected ViewGroup mBottomContainer;
    protected boolean mBrightness = false;
    protected float mBrightnessData = -1.0f;
    protected boolean mChangePosition = false;
    protected boolean mChangeVolume = false;
    protected long mClickTouchTime = 0;
    protected TextView mCurrentTimeTextView;
    protected int mDismissControlTime = 1000;
    protected Timer mDismissControlViewTimer;
    protected GSYVideoControlView$DismissControlViewTimerTask mDismissControlViewTimerTask;
    protected int mDownPosition;
    protected float mDownX;
    protected float mDownY;
    protected int mEnlargeImageRes = -1;
    protected boolean mFirstTouch = false;
    protected ImageView mFullscreenButton;
    protected GSYVideoProgressListener mGSYVideoProgressListener;
    protected int mGestureDownVolume;
    protected boolean mHadSeekTouch = false;
    protected boolean mHideKey = true;
    protected boolean mIsTouchWiget = true;
    protected boolean mIsTouchWigetFull = true;
    protected View mLoadingProgressBar;
    protected LockClickListener mLockClickListener;
    protected boolean mLockCurScreen;
    protected ImageView mLockScreen;
    protected boolean mLongClick = false;
    private Handler mLongClickHandler;
    protected int mLongClickTime = 500;
    protected float mMoveY;
    protected boolean mNeedLockFull;
    protected boolean mNeedShowWifiTip = true;
    protected SeekBar mProgressBar;
    protected GSYVideoControlView$ProgressTimerTask mProgressTimerTask;
    protected int mSeekEndOffset;
    protected float mSeekMaxTime = null;
    protected float mSeekRatio = 1.0f;
    protected int mSeekTimePosition;
    protected boolean mSetUpLazy = false;
    protected boolean mShowVKey = false;
    protected int mShrinkImageRes = -1;
    protected View mStartButton;
    protected int mThreshold = 80;
    protected View mThumbImageView;
    protected RelativeLayout mThumbImageViewLayout;
    protected boolean mThumbPlay;
    protected TextView mTitleTextView;
    protected ViewGroup mTopContainer;
    protected TextView mTotalTimeTextView;
    protected boolean mTouchingProgressBar = false;
    protected Timer updateProcessTimer;

    protected abstract void changeUiToCompleteShow();

    protected abstract void changeUiToError();

    protected abstract void changeUiToNormal();

    protected abstract void changeUiToPauseShow();

    protected abstract void changeUiToPlayingBufferingShow();

    protected abstract void changeUiToPlayingShow();

    protected abstract void changeUiToPreparingShow();

    protected abstract void dismissBrightnessDialog();

    protected abstract void dismissLongTouchDialog();

    protected abstract void dismissProgressDialog();

    protected abstract void dismissVolumeDialog();

    protected abstract void hideAllWidget();

    protected abstract void onClickUiToggle();

    public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
    }

    protected abstract void showBrightnessDialog(float f);

    protected abstract void showLongTouchDialog();

    protected abstract void showProgressDialog(float f, String str, int i, String str2, int i2);

    protected abstract void showVolumeDialog(float f, int i);

    protected abstract void showWifiDialog();

    public GSYVideoControlView(@NonNull Context context) {
        super(context);
    }

    public GSYVideoControlView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public GSYVideoControlView(@NonNull Context context, @Nullable AttributeSet attributeSet, @AttrRes int i) {
        super(context, attributeSet, i);
    }

    public GSYVideoControlView(Context context, Boolean bool) {
        super(context, bool);
    }

    protected void init(Context context) {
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
        this.mThumbImageViewLayout = (RelativeLayout) findViewById(R.id.thumb);
        this.mLockScreen = (ImageView) findViewById(R.id.lock_screen);
        this.mLoadingProgressBar = findViewById(R.id.loading);
        this.mLongClickHandler = new Handler();
        if (isInEditMode() == null) {
            context = this.mStartButton;
            if (context != null) {
                context.setOnClickListener(this);
            }
            context = this.mFullscreenButton;
            if (context != null) {
                context.setOnClickListener(this);
                this.mFullscreenButton.setOnTouchListener(this);
            }
            context = this.mProgressBar;
            if (context != null) {
                context.setOnSeekBarChangeListener(this);
            }
            context = this.mBottomContainer;
            if (context != null) {
                context.setOnClickListener(this);
            }
            context = this.mTextureViewContainer;
            if (context != null) {
                context.setOnClickListener(this);
                this.mTextureViewContainer.setOnTouchListener(this);
            }
            context = this.mProgressBar;
            if (context != null) {
                context.setOnTouchListener(this);
            }
            context = this.mThumbImageViewLayout;
            if (context != null) {
                context.setVisibility(8);
                this.mThumbImageViewLayout.setOnClickListener(this);
            }
            if (this.mThumbImageView != null && this.mIfCurrentIsFullscreen == null) {
                context = this.mThumbImageViewLayout;
                if (context != null) {
                    context.removeAllViews();
                    resolveThumbImage(this.mThumbImageView);
                }
            }
            context = this.mBackButton;
            if (context != null) {
                context.setOnClickListener(this);
            }
            context = this.mLockScreen;
            if (context != null) {
                context.setVisibility(8);
                this.mLockScreen.setOnClickListener(new GSYVideoControlView$1(this));
            }
            this.mSeekEndOffset = CommonUtil.dip2px(getContext(), 35.0f);
        }
    }

    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(hashCode());
        stringBuilder.append("------------------------------ dismiss onDetachedFromWindow");
        Debuger.printfLog(stringBuilder.toString());
        cancelProgressTimer();
        cancelDismissControlViewTimer();
    }

    public void onAutoCompletion() {
        super.onAutoCompletion();
        dismissLongTouchDialog();
        if (this.mLockCurScreen) {
            lockTouchLogic();
            this.mLockScreen.setVisibility(8);
        }
    }

    public void onCompletion() {
        super.onCompletion();
        dismissLongTouchDialog();
    }

    public void onError(int i, int i2) {
        super.onError(i, i2);
        if (this.mLockCurScreen != 0) {
            lockTouchLogic();
            this.mLockScreen.setVisibility(8);
        }
    }

    protected void setStateAndUi(int i) {
        this.mCurrentState = i;
        if ((i == 0 && isCurrentMediaListener()) || i == 6 || i == 7) {
            this.mHadPrepared = false;
        }
        int i2 = this.mCurrentState;
        StringBuilder stringBuilder;
        if (i2 == 0) {
            if (isCurrentMediaListener()) {
                stringBuilder = new StringBuilder();
                stringBuilder.append(hashCode());
                stringBuilder.append("------------------------------ dismiss CURRENT_STATE_NORMAL");
                Debuger.printfLog(stringBuilder.toString());
                cancelProgressTimer();
                getGSYVideoManager().releaseMediaPlayer();
                releasePauseCover();
                this.mBufferPoint = 0;
                this.mSaveChangeViewTIme = 0;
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
                stringBuilder = new StringBuilder();
                stringBuilder.append(hashCode());
                stringBuilder.append("------------------------------ CURRENT_STATE_PAUSE");
                Debuger.printfLog(stringBuilder.toString());
                startProgressTimer();
            } else if (i2 == 6) {
                stringBuilder = new StringBuilder();
                stringBuilder.append(hashCode());
                stringBuilder.append("------------------------------ dismiss CURRENT_STATE_AUTO_COMPLETE");
                Debuger.printfLog(stringBuilder.toString());
                cancelProgressTimer();
                SeekBar seekBar = this.mProgressBar;
                if (seekBar != null) {
                    seekBar.setProgress(100);
                }
                TextView textView = this.mCurrentTimeTextView;
                if (textView != null) {
                    TextView textView2 = this.mTotalTimeTextView;
                    if (textView2 != null) {
                        textView.setText(textView2.getText());
                    }
                }
            } else if (i2 == 7) {
                if (isCurrentMediaListener()) {
                    getGSYVideoManager().releaseMediaPlayer();
                }
            }
        } else if (isCurrentMediaListener()) {
            stringBuilder = new StringBuilder();
            stringBuilder.append(hashCode());
            stringBuilder.append("------------------------------ CURRENT_STATE_PLAYING");
            Debuger.printfLog(stringBuilder.toString());
            startProgressTimer();
        }
        resolveUIState(i);
    }

    protected void setSmallVideoTextureView(OnTouchListener onTouchListener) {
        super.setSmallVideoTextureView(onTouchListener);
        RelativeLayout relativeLayout = this.mThumbImageViewLayout;
        if (relativeLayout != null) {
            relativeLayout.setOnTouchListener(onTouchListener);
        }
    }

    public void onClick(View view) {
        view = view.getId();
        if (this.mHideKey && this.mIfCurrentIsFullscreen) {
            CommonUtil.hideNavKey(this.mContext);
        }
        if (view == R.id.start) {
            clickStartIcon();
        } else if (view == R.id.surface_container && this.mCurrentState == 7) {
            if (this.mVideoAllCallBack != null) {
                Debuger.printfLog("onClickStartError");
                this.mVideoAllCallBack.onClickStartError(this.mOriginUrl, new Object[]{this.mTitle, this});
            }
            prepareVideo();
        } else if (view == R.id.thumb) {
            if (this.mThumbPlay != null) {
                if (TextUtils.isEmpty(this.mUrl) != null) {
                    view = new StringBuilder();
                    view.append("********");
                    view.append(getResources().getString(R.string.no_url));
                    Debuger.printfError(view.toString());
                    return;
                }
                view = this.mCurrentState;
                if (view == null) {
                    if (isShowNetConfirm() != null) {
                        showWifiDialog();
                        return;
                    }
                    startPlayLogic();
                } else if (view == 6) {
                    onClickUiToggle();
                }
            }
        } else if (view == R.id.surface_container) {
            if (!(this.mVideoAllCallBack == null || isCurrentMediaListener() == null)) {
                if (this.mIfCurrentIsFullscreen != null) {
                    Debuger.printfLog("onClickBlankFullscreen");
                    this.mVideoAllCallBack.onClickBlankFullscreen(this.mOriginUrl, new Object[]{this.mTitle, this});
                } else {
                    Debuger.printfLog("onClickBlank");
                    this.mVideoAllCallBack.onClickBlank(this.mOriginUrl, new Object[]{this.mTitle, this});
                }
            }
            startDismissControlViewTimer();
        }
    }

    public boolean onTouch(View view, MotionEvent motionEvent) {
        view = view.getId();
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        if (view == R.id.fullscreen) {
            return false;
        }
        if (view == R.id.surface_container) {
            view = motionEvent.getAction();
            if (view == null) {
                touchSurfaceDown(x, y);
            } else if (view == 1) {
                startDismissControlViewTimer();
                touchSurfaceUp();
                view = new StringBuilder();
                view.append(hashCode());
                view.append("------------------------------ surface_container ACTION_UP");
                Debuger.printfLog(view.toString());
                startProgressTimer();
                if (!(this.mHideKey == null || this.mShowVKey == null)) {
                    return true;
                }
            } else if (view == 2) {
                x -= this.mDownX;
                view = y - this.mDownY;
                float abs = Math.abs(x);
                float abs2 = Math.abs(view);
                if (!(((!this.mIfCurrentIsFullscreen || !this.mIsTouchWigetFull) && (!this.mIsTouchWiget || this.mIfCurrentIsFullscreen)) || this.mChangePosition || this.mChangeVolume || this.mBrightness)) {
                    touchSurfaceMoveFullLogic(abs, abs2);
                }
                touchSurfaceMove(x, view, y);
            }
            this.gestureDetector.onTouchEvent(motionEvent);
        } else if (view == R.id.progress) {
            view = motionEvent.getAction();
            if (view == null) {
                cancelDismissControlViewTimer();
            } else if (view == 1) {
                startDismissControlViewTimer();
                view = new StringBuilder();
                view.append(hashCode());
                view.append("------------------------------ progress ACTION_UP");
                Debuger.printfLog(view.toString());
                startProgressTimer();
                for (view = getParent(); view != null; view = view.getParent()) {
                    view.requestDisallowInterceptTouchEvent(false);
                }
                this.mBrightnessData = -1.0f;
            } else if (view != 2) {
            }
            cancelProgressTimer();
            for (view = getParent(); view != null; view = view.getParent()) {
                view.requestDisallowInterceptTouchEvent(true);
            }
        }
        if (this.mLongClick != null) {
            return true;
        }
        return false;
    }

    public boolean setUp(String str, boolean z, String str2) {
        return setUp(str, z, null, str2);
    }

    public boolean setUp(String str, boolean z, File file, String str2) {
        if (super.setUp(str, z, file, str2) == null) {
            return null;
        }
        if (str2 != null) {
            str = this.mTitleTextView;
            if (str != null) {
                str.setText(str2);
            }
        }
        if (this.mIfCurrentIsFullscreen != null) {
            str = this.mFullscreenButton;
            if (str != null) {
                str.setImageResource(getShrinkImageRes());
            }
        } else {
            str = this.mFullscreenButton;
            if (str != null) {
                str.setImageResource(getEnlargeImageRes());
            }
        }
        return true;
    }

    public void onStartTrackingTouch(SeekBar seekBar) {
        this.mHadSeekTouch = true;
    }

    public void onStopTrackingTouch(SeekBar seekBar) {
        if (this.mVideoAllCallBack != null && isCurrentMediaListener()) {
            if (isIfCurrentIsFullscreen()) {
                Debuger.printfLog("onClickSeekbarFullscreen");
                this.mVideoAllCallBack.onClickSeekbarFullscreen(this.mOriginUrl, new Object[]{this.mTitle, this});
            } else {
                Debuger.printfLog("onClickSeekbar");
                this.mVideoAllCallBack.onClickSeekbar(this.mOriginUrl, new Object[]{this.mTitle, this});
            }
        }
        if (getGSYVideoManager() != null && this.mHadPlay) {
            try {
                seekBar = (seekBar.getProgress() * getDuration()) / 100;
                if (seekBar == null) {
                    prepareVideo();
                    this.mHadSeekTouch = false;
                    return;
                } else if (seekBar >= getDuration()) {
                    this.mCurrentState = 6;
                    onAutoCompletion();
                    this.mHadSeekTouch = false;
                    return;
                } else {
                    getGSYVideoManager().seekTo((long) seekBar);
                }
            } catch (SeekBar seekBar2) {
                Debuger.printfWarning(seekBar2.toString());
            }
        }
        this.mHadSeekTouch = false;
    }

    public void onPrepared() {
        super.onPrepared();
        if (this.mCurrentState == 1) {
            startProgressTimer();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(hashCode());
            stringBuilder.append("------------------------------ surface_container onPrepared");
            Debuger.printfLog(stringBuilder.toString());
        }
    }

    public void onBufferingUpdate(int i) {
        post(new GSYVideoControlView$3(this, i));
    }

    protected void prepareVideo() {
        if (this.mSetUpLazy) {
            super.setUp(this.mOriginUrl, this.mCache, this.mCachePath, this.mMapHeadData, this.mTitle);
        }
        super.prepareVideo();
    }

    private void startLongClickHandler() {
        cancelLongClickHandler();
        if (this.isLongClick && this.mCurrentState == 2 && !this.mLongClick) {
            long currentTimeMillis = ((long) this.mLongClickTime) - (System.currentTimeMillis() - this.mClickTouchTime);
            if (currentTimeMillis <= 0) {
                this.mLongClick = true;
                onTouchLongClick();
                return;
            }
            Handler handler = this.mLongClickHandler;
            if (handler != null) {
                handler.postDelayed(new GSYVideoControlView$4(this), currentTimeMillis);
            }
        }
    }

    private void cancelLongClickHandler() {
        Handler handler = this.mLongClickHandler;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
    }

    protected void touchSurfaceDown(float f, float f2) {
        this.mTouchingProgressBar = true;
        this.mDownX = f;
        this.mDownY = f2;
        this.mMoveY = 0.0f;
        this.mChangeVolume = false;
        this.mChangePosition = false;
        this.mLongClick = false;
        this.mShowVKey = false;
        this.mBrightness = false;
        this.mFirstTouch = true;
        this.mClickTouchTime = 0.0f;
    }

    protected void touchSurfaceMove(float f, float f2, float f3) {
        int max = CommonUtil.getCurrentScreenLand((Activity) getActivityContext()) ? Math.max(this.mScreenHeight, this.mScreenWidth) : Math.min(this.mScreenHeight, this.mScreenWidth);
        int min = CommonUtil.getCurrentScreenLand((Activity) getActivityContext()) ? Math.min(this.mScreenHeight, this.mScreenWidth) : Math.max(this.mScreenHeight, this.mScreenWidth);
        boolean z = this.mChangePosition;
        if (z) {
            int duration = getDuration();
            f2 = (int) this.mSeekMaxTime;
            if (f2 == null || f2 > duration) {
                f2 = duration;
            }
            this.mSeekTimePosition = (int) (((float) this.mDownPosition) + ((((((float) (f > 0.0f ? -this.mThreshold : this.mThreshold)) + f) * ((float) f2)) / ((float) max)) / this.mSeekRatio));
            if (this.mSeekTimePosition > duration) {
                this.mSeekTimePosition = duration;
            }
            if (this.mSeekTimePosition < null) {
                this.mSeekTimePosition = 0;
            }
            showProgressDialog(f, CommonUtil.stringForTime(this.mSeekTimePosition), this.mSeekTimePosition, CommonUtil.stringForTime(duration), duration);
        } else if (this.mChangeVolume != null) {
            f = -f2;
            f2 = this.mAudioManager.getStreamMaxVolume(3);
            float f4 = (float) min;
            this.mAudioManager.setStreamVolume(3, this.mGestureDownVolume + ((int) (((((float) f2) * f) * 3.0f) / f4)), 0);
            showVolumeDialog(-f, (int) (((float) ((this.mGestureDownVolume * 100) / f2)) + (((3.0f * f) * 100.0f) / f4)));
        } else if (!z && this.mBrightness != null && Math.abs(f2) > ((float) this.mThreshold)) {
            onBrightnessSlide((-f2) / ((float) min));
            this.mDownY = f3;
        }
    }

    protected void touchSurfaceMoveFullLogic(float f, float f2) {
        int max = CommonUtil.getCurrentScreenLand((Activity) getActivityContext()) ? Math.max(this.mScreenHeight, this.mScreenWidth) : Math.min(this.mScreenHeight, this.mScreenWidth);
        if (this.mClickTouchTime == 0) {
            this.mClickTouchTime = System.currentTimeMillis();
        }
        if (!this.mLongClick) {
            int i = this.mThreshold;
            if (f <= ((float) i)) {
                if (f2 <= ((float) i)) {
                    startLongClickHandler();
                }
            }
            cancelProgressTimer();
            if (f >= ((float) this.mThreshold)) {
                f = CommonUtil.getScreenWidth(getContext());
                f2 = this.mDownX;
                max = this.mSeekEndOffset;
                if (f2 - ((float) max) <= 0.0f || f2 + ((float) max) >= ((float) f)) {
                    this.mShowVKey = true;
                } else {
                    this.mChangePosition = true;
                    this.mDownPosition = getCurrentPositionWhenPlaying();
                }
            } else {
                f = Math.abs(((float) CommonUtil.getScreenHeight(getContext())) - this.mDownY) > ((float) this.mSeekEndOffset) ? Float.MIN_VALUE : 0.0f;
                if (this.mFirstTouch != null) {
                    f2 = (this.mDownX >= ((float) max) * 0.5f || f == null) ? 0.0f : Float.MIN_VALUE;
                    this.mBrightness = f2;
                    this.mFirstTouch = false;
                }
                if (this.mBrightness == null) {
                    this.mChangeVolume = f;
                    this.mGestureDownVolume = this.mAudioManager.getStreamVolume(3);
                }
                this.mShowVKey = f ^ Float.MIN_VALUE;
            }
        }
    }

    public void setOnLongClickListener(OnLongClickListener onLongClickListener) {
        super.setOnLongClickListener(onLongClickListener);
    }

    protected void touchSurfaceUp() {
        this.mTouchingProgressBar = false;
        dismissProgressDialog();
        dismissVolumeDialog();
        dismissBrightnessDialog();
        dismissLongTouchDialog();
        cancelLongClickHandler();
        if (this.mChangePosition && getGSYVideoManager() != null) {
            int i = this.mCurrentState;
            if (i == 2 || i == 5) {
                try {
                    getGSYVideoManager().seekTo((long) this.mSeekTimePosition);
                } catch (Exception e) {
                    e.printStackTrace();
                }
                i = getDuration();
                int i2 = this.mSeekTimePosition * 100;
                if (i == 0) {
                    i = 1;
                }
                i2 /= i;
                SeekBar seekBar = this.mProgressBar;
                if (seekBar != null) {
                    seekBar.setProgress(i2);
                }
                if (this.mVideoAllCallBack != null && isCurrentMediaListener()) {
                    Debuger.printfLog("onTouchScreenSeekPosition");
                    this.mVideoAllCallBack.onTouchScreenSeekPosition(this.mOriginUrl, new Object[]{this.mTitle, this});
                }
                this.mChangePosition = false;
            }
        }
        if (this.mBrightness) {
            if (this.mVideoAllCallBack != null && isCurrentMediaListener()) {
                Debuger.printfLog("onTouchScreenSeekLight");
                this.mVideoAllCallBack.onTouchScreenSeekLight(this.mOriginUrl, new Object[]{this.mTitle, this});
            }
        } else if (this.mChangeVolume && this.mVideoAllCallBack != null && isCurrentMediaListener()) {
            Debuger.printfLog("onTouchScreenSeekVolume");
            this.mVideoAllCallBack.onTouchScreenSeekVolume(this.mOriginUrl, new Object[]{this.mTitle, this});
        }
        this.mChangePosition = false;
    }

    protected void touchDoubleUp() {
        if (this.mHadPlay) {
            clickStartIcon();
        }
    }

    protected void touchDoubleUp(MotionEvent motionEvent) {
        touchDoubleUp();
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

    protected void clickStartIcon() {
        if (TextUtils.isEmpty(this.mUrl)) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("********");
            stringBuilder.append(getResources().getString(R.string.no_url));
            Debuger.printfError(stringBuilder.toString());
            return;
        }
        int i = this.mCurrentState;
        if (i != 0) {
            if (i != 7) {
                if (i == 2) {
                    try {
                        onVideoPause();
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    setStateAndUi(5);
                    if (this.mVideoAllCallBack != null && isCurrentMediaListener()) {
                        if (this.mIfCurrentIsFullscreen) {
                            Debuger.printfLog("onClickStopFullscreen");
                            this.mVideoAllCallBack.onClickStopFullscreen(this.mOriginUrl, new Object[]{this.mTitle, this});
                        } else {
                            Debuger.printfLog("onClickStop");
                            this.mVideoAllCallBack.onClickStop(this.mOriginUrl, new Object[]{this.mTitle, this});
                        }
                    }
                } else if (i == 5) {
                    if (this.mVideoAllCallBack != null && isCurrentMediaListener()) {
                        if (this.mIfCurrentIsFullscreen) {
                            Debuger.printfLog("onClickResumeFullscreen");
                            this.mVideoAllCallBack.onClickResumeFullscreen(this.mOriginUrl, new Object[]{this.mTitle, this});
                        } else {
                            Debuger.printfLog("onClickResume");
                            this.mVideoAllCallBack.onClickResume(this.mOriginUrl, new Object[]{this.mTitle, this});
                        }
                    }
                    if (!(this.mHadPlay || this.mStartAfterPrepared)) {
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
        }
        if (isShowNetConfirm()) {
            showWifiDialog();
        } else {
            startButtonLogic();
        }
    }

    protected void lockTouchLogic() {
        if (this.mLockCurScreen) {
            this.mLockScreen.setImageResource(R.drawable.unlock);
            this.mLockCurScreen = false;
            return;
        }
        this.mLockScreen.setImageResource(R.drawable.lock);
        this.mLockCurScreen = true;
        hideAllWidget();
    }

    protected void startProgressTimer() {
        cancelProgressTimer();
        this.updateProcessTimer = new Timer();
        this.mProgressTimerTask = new GSYVideoControlView$ProgressTimerTask(this, null);
        this.updateProcessTimer.schedule(this.mProgressTimerTask, 0, 300);
    }

    protected void cancelProgressTimer() {
        Timer timer = this.updateProcessTimer;
        if (timer != null) {
            timer.cancel();
            this.updateProcessTimer = null;
        }
        TimerTask timerTask = this.mProgressTimerTask;
        if (timerTask != null) {
            timerTask.cancel();
            this.mProgressTimerTask = null;
        }
    }

    protected void setTextAndProgress(int i) {
        int currentPositionWhenPlaying = getCurrentPositionWhenPlaying();
        int duration = getDuration();
        int i2 = (currentPositionWhenPlaying * 100) / (duration == 0 ? 1 : duration);
        this.mCurrentPosition = (long) currentPositionWhenPlaying;
        setProgressAndTime(i2, i, currentPositionWhenPlaying, duration);
    }

    protected void setProgressAndTime(int i, int i2, int i3, int i4) {
        GSYVideoProgressListener gSYVideoProgressListener = this.mGSYVideoProgressListener;
        if (gSYVideoProgressListener != null && this.mCurrentState == 2) {
            gSYVideoProgressListener.onProgress(i, i2, i3, i4);
        }
        SeekBar seekBar = this.mProgressBar;
        if (!(seekBar == null || this.mTotalTimeTextView == null)) {
            if (this.mCurrentTimeTextView != null) {
                if (!this.mHadSeekTouch) {
                    if (!this.mTouchingProgressBar && i3 > 0) {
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
                }
            }
        }
    }

    protected void setSecondaryProgress(int i) {
        if (this.mProgressBar != null && i != 0 && !getGSYVideoManager().isCacheFile()) {
            this.mProgressBar.setSecondaryProgress(i);
        }
    }

    protected void resetProgressAndTime() {
        SeekBar seekBar = this.mProgressBar;
        if (seekBar != null && this.mTotalTimeTextView != null) {
            if (this.mCurrentTimeTextView != null) {
                seekBar.setProgress(0);
                this.mProgressBar.setSecondaryProgress(0);
                this.mCurrentTimeTextView.setText(CommonUtil.stringForTime(0));
                this.mTotalTimeTextView.setText(CommonUtil.stringForTime(0));
            }
        }
    }

    protected void loopSetProgressAndTime() {
        SeekBar seekBar = this.mProgressBar;
        if (seekBar != null && this.mTotalTimeTextView != null) {
            if (this.mCurrentTimeTextView != null) {
                seekBar.setProgress(0);
                this.mProgressBar.setSecondaryProgress(0);
                this.mCurrentTimeTextView.setText(CommonUtil.stringForTime(0));
            }
        }
    }

    protected void startDismissControlViewTimer() {
        cancelDismissControlViewTimer();
        this.mDismissControlViewTimer = new Timer();
        this.mDismissControlViewTimerTask = new GSYVideoControlView$DismissControlViewTimerTask(this, null);
        this.mDismissControlViewTimer.schedule(this.mDismissControlViewTimerTask, (long) this.mDismissControlTime);
    }

    protected void cancelDismissControlViewTimer() {
        Timer timer = this.mDismissControlViewTimer;
        if (timer != null) {
            timer.cancel();
            this.mDismissControlViewTimer = null;
        }
        TimerTask timerTask = this.mDismissControlViewTimerTask;
        if (timerTask != null) {
            timerTask.cancel();
            this.mDismissControlViewTimerTask = null;
        }
    }

    protected void resolveThumbImage(View view) {
        RelativeLayout relativeLayout = this.mThumbImageViewLayout;
        if (relativeLayout != null) {
            relativeLayout.removeAllViews();
            this.mThumbImageViewLayout.addView(view);
            LayoutParams layoutParams = view.getLayoutParams();
            layoutParams.height = -1;
            layoutParams.width = -1;
            view.setLayoutParams(layoutParams);
        }
    }

    protected void setViewShowState(View view, int i) {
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
        f = attributes.screenBrightness;
        if (f > 1.0f) {
            attributes.screenBrightness = 1.0f;
        } else if (f < 0.01f) {
            attributes.screenBrightness = 0.01f;
        }
        showBrightnessDialog(attributes.screenBrightness);
        ((Activity) this.mContext).getWindow().setAttributes(attributes);
    }

    protected void onTouchLongClick() {
        showLongTouchDialog();
    }

    protected boolean isShowNetConfirm() {
        return (this.mOriginUrl.startsWith("file") || this.mOriginUrl.startsWith(UriUtil.QUALIFIED_RESOURCE_SCHEME) || CommonUtil.isWifiConnected(getContext()) || !this.mNeedShowWifiTip || getGSYVideoManager().cachePreview(this.mContext.getApplicationContext(), this.mCachePath, this.mOriginUrl)) ? false : true;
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

    public View getStartButton() {
        return this.mStartButton;
    }

    public ImageView getFullscreenButton() {
        return this.mFullscreenButton;
    }

    public ImageView getBackButton() {
        return this.mBackButton;
    }

    public int getEnlargeImageRes() {
        int i = this.mEnlargeImageRes;
        return i == -1 ? R.drawable.video_enlarge : i;
    }

    public void setEnlargeImageRes(int i) {
        this.mEnlargeImageRes = i;
    }

    public int getShrinkImageRes() {
        int i = this.mShrinkImageRes;
        return i == -1 ? R.drawable.video_shrink : i;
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

    public void setSeekMaxTime(float f) {
        if (f >= 0.0f) {
            this.mSeekMaxTime = f;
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

    public void setLockClickListener(LockClickListener lockClickListener) {
        this.mLockClickListener = lockClickListener;
    }

    public void setDismissControlTime(int i) {
        this.mDismissControlTime = i;
    }

    public int getDismissControlTime() {
        return this.mDismissControlTime;
    }

    public void setGSYVideoProgressListener(GSYVideoProgressListener gSYVideoProgressListener) {
        this.mGSYVideoProgressListener = gSYVideoProgressListener;
    }

    public void disableLongClick() {
        this.isLongClick = false;
    }

    public void enableLongClick() {
        this.isLongClick = true;
    }
}
