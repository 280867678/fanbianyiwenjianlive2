package com.shuyu.gsyvideoplayer.video.base;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.transition.TransitionManager;
import android.util.AttributeSet;
import android.view.View;
import android.view.View.OnClickListener;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.FrameLayout.LayoutParams;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.TextView;
import com.shuyu.gsyvideoplayer.R;
import com.shuyu.gsyvideoplayer.utils.CommonUtil;
import com.shuyu.gsyvideoplayer.utils.Debuger;
import com.shuyu.gsyvideoplayer.utils.OrientationUtils;
import com.shuyu.gsyvideoplayer.view.SmallVideoTouch;

public abstract class GSYBaseVideoPlayer extends GSYVideoControlView {
    protected boolean mActionBar = false;
    protected boolean mAutoFullWithSize = false;
    protected OnClickListener mBackFromFullScreenListener;
    protected Runnable mCheckoutTask = new GSYBaseVideoPlayer$5(this);
    protected boolean mFullAnimEnd = true;
    protected int[] mListItemRect;
    protected int[] mListItemSize;
    protected boolean mLockLand = false;
    protected OrientationUtils mOrientationUtils;
    protected boolean mRotateViewAuto = true;
    protected boolean mRotateWithSystem = true;
    protected boolean mShowFullAnimation = true;
    protected View mSmallClose;
    protected boolean mStatusBar = false;
    protected int mSystemUiVisibility;

    protected abstract int getFullId();

    protected abstract int getSmallId();

    public GSYBaseVideoPlayer(Context context, Boolean bool) {
        super(context, bool);
    }

    public GSYBaseVideoPlayer(Context context) {
        super(context);
    }

    public GSYBaseVideoPlayer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public GSYBaseVideoPlayer(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    protected void init(Context context) {
        super.init(context);
        this.mSmallClose = findViewById(R.id.small_close);
    }

    public void onBackFullscreen() {
        clearFullscreenLayout();
    }

    protected void setSmallVideoTextureView() {
        SeekBar seekBar = this.mProgressBar;
        if (seekBar != null) {
            seekBar.setOnTouchListener(null);
            this.mProgressBar.setVisibility(4);
        }
        ImageView imageView = this.mFullscreenButton;
        if (imageView != null) {
            imageView.setOnTouchListener(null);
            this.mFullscreenButton.setVisibility(4);
        }
        TextView textView = this.mCurrentTimeTextView;
        if (textView != null) {
            textView.setVisibility(4);
        }
        ViewGroup viewGroup = this.mTextureViewContainer;
        if (viewGroup != null) {
            viewGroup.setOnClickListener(null);
        }
        View view = this.mSmallClose;
        if (view != null) {
            view.setVisibility(0);
            this.mSmallClose.setOnClickListener(new GSYBaseVideoPlayer$1(this));
        }
    }

    protected void lockTouchLogic() {
        super.lockTouchLogic();
        OrientationUtils orientationUtils;
        if (this.mLockCurScreen) {
            orientationUtils = this.mOrientationUtils;
            if (orientationUtils != null) {
                orientationUtils.setEnable(false);
                return;
            }
            return;
        }
        orientationUtils = this.mOrientationUtils;
        if (orientationUtils != null) {
            orientationUtils.setEnable(isRotateViewAuto());
        }
    }

    public void onPrepared() {
        super.onPrepared();
        checkAutoFullSizeWhenFull();
    }

    public void onInfo(int i, int i2) {
        super.onInfo(i, i2);
        if (i == getGSYVideoManager().getRotateInfoFlag()) {
            checkAutoFullSizeWhenFull();
        }
    }

    private ViewGroup getViewGroup() {
        return (ViewGroup) CommonUtil.scanForActivity(getContext()).findViewById(16908290);
    }

    private void removeVideo(ViewGroup viewGroup, int i) {
        i = viewGroup.findViewById(i);
        if (i != 0 && i.getParent() != null) {
            viewGroup.removeView((ViewGroup) i.getParent());
        }
    }

    private void saveLocationStatus(Context context, boolean z, boolean z2) {
        getLocationOnScreen(this.mListItemRect);
        int statusBarHeight = CommonUtil.getStatusBarHeight(context);
        context = CommonUtil.getActionBarHeight((Activity) context);
        if (z) {
            z = this.mListItemRect;
            z[1] = z[1] - statusBarHeight;
        }
        if (z2) {
            z = this.mListItemRect;
            z[1] = z[1] - context;
        }
        this.mListItemSize[false] = getWidth();
        this.mListItemSize[1] = getHeight();
    }

    protected void cloneParams(GSYBaseVideoPlayer gSYBaseVideoPlayer, GSYBaseVideoPlayer gSYBaseVideoPlayer2) {
        gSYBaseVideoPlayer2.mHadPlay = gSYBaseVideoPlayer.mHadPlay;
        gSYBaseVideoPlayer2.mPlayTag = gSYBaseVideoPlayer.mPlayTag;
        gSYBaseVideoPlayer2.mPlayPosition = gSYBaseVideoPlayer.mPlayPosition;
        gSYBaseVideoPlayer2.mEffectFilter = gSYBaseVideoPlayer.mEffectFilter;
        gSYBaseVideoPlayer2.mFullPauseBitmap = gSYBaseVideoPlayer.mFullPauseBitmap;
        gSYBaseVideoPlayer2.mNeedShowWifiTip = gSYBaseVideoPlayer.mNeedShowWifiTip;
        gSYBaseVideoPlayer2.mShrinkImageRes = gSYBaseVideoPlayer.mShrinkImageRes;
        gSYBaseVideoPlayer2.mEnlargeImageRes = gSYBaseVideoPlayer.mEnlargeImageRes;
        gSYBaseVideoPlayer2.mRotate = gSYBaseVideoPlayer.mRotate;
        gSYBaseVideoPlayer2.mShowPauseCover = gSYBaseVideoPlayer.mShowPauseCover;
        gSYBaseVideoPlayer2.mDismissControlTime = gSYBaseVideoPlayer.mDismissControlTime;
        gSYBaseVideoPlayer2.mSeekRatio = gSYBaseVideoPlayer.mSeekRatio;
        gSYBaseVideoPlayer2.mSeekMaxTime = gSYBaseVideoPlayer.mSeekMaxTime;
        gSYBaseVideoPlayer2.mNetChanged = gSYBaseVideoPlayer.mNetChanged;
        gSYBaseVideoPlayer2.mNetSate = gSYBaseVideoPlayer.mNetSate;
        gSYBaseVideoPlayer2.mRotateWithSystem = gSYBaseVideoPlayer.mRotateWithSystem;
        gSYBaseVideoPlayer2.mBackUpPlayingBufferState = gSYBaseVideoPlayer.mBackUpPlayingBufferState;
        gSYBaseVideoPlayer2.mRenderer = gSYBaseVideoPlayer.mRenderer;
        gSYBaseVideoPlayer2.mMode = gSYBaseVideoPlayer.mMode;
        gSYBaseVideoPlayer2.mBackFromFullScreenListener = gSYBaseVideoPlayer.mBackFromFullScreenListener;
        gSYBaseVideoPlayer2.mGSYVideoProgressListener = gSYBaseVideoPlayer.mGSYVideoProgressListener;
        gSYBaseVideoPlayer2.mHadPrepared = gSYBaseVideoPlayer.mHadPrepared;
        gSYBaseVideoPlayer2.mStartAfterPrepared = gSYBaseVideoPlayer.mStartAfterPrepared;
        gSYBaseVideoPlayer2.mPauseBeforePrepared = gSYBaseVideoPlayer.mPauseBeforePrepared;
        gSYBaseVideoPlayer2.mReleaseWhenLossAudio = gSYBaseVideoPlayer.mReleaseWhenLossAudio;
        gSYBaseVideoPlayer2.mVideoAllCallBack = gSYBaseVideoPlayer.mVideoAllCallBack;
        gSYBaseVideoPlayer2.mActionBar = gSYBaseVideoPlayer.mActionBar;
        gSYBaseVideoPlayer2.mStatusBar = gSYBaseVideoPlayer.mStatusBar;
        gSYBaseVideoPlayer2.mAutoFullWithSize = gSYBaseVideoPlayer.mAutoFullWithSize;
        if (gSYBaseVideoPlayer.mSetUpLazy) {
            gSYBaseVideoPlayer2.setUpLazy(gSYBaseVideoPlayer.mOriginUrl, gSYBaseVideoPlayer.mCache, gSYBaseVideoPlayer.mCachePath, gSYBaseVideoPlayer.mMapHeadData, gSYBaseVideoPlayer.mTitle);
            gSYBaseVideoPlayer2.mUrl = gSYBaseVideoPlayer.mUrl;
        } else {
            gSYBaseVideoPlayer2.setUp(gSYBaseVideoPlayer.mOriginUrl, gSYBaseVideoPlayer.mCache, gSYBaseVideoPlayer.mCachePath, gSYBaseVideoPlayer.mMapHeadData, gSYBaseVideoPlayer.mTitle);
        }
        gSYBaseVideoPlayer2.setLooping(gSYBaseVideoPlayer.isLooping());
        gSYBaseVideoPlayer2.setIsTouchWigetFull(gSYBaseVideoPlayer.mIsTouchWigetFull);
        gSYBaseVideoPlayer2.setSpeed(gSYBaseVideoPlayer.getSpeed(), gSYBaseVideoPlayer.mSoundTouch);
        gSYBaseVideoPlayer2.setStateAndUi(gSYBaseVideoPlayer.mCurrentState);
    }

    private void pauseFullCoverLogic() {
        if (this.mCurrentState == 5 && this.mTextureView != null) {
            Bitmap bitmap = this.mFullPauseBitmap;
            if ((bitmap == null || bitmap.isRecycled()) && this.mShowPauseCover) {
                try {
                    initCover();
                } catch (Exception e) {
                    e.printStackTrace();
                    this.mFullPauseBitmap = null;
                }
            }
        }
    }

    private void pauseFullBackCoverLogic(GSYBaseVideoPlayer gSYBaseVideoPlayer) {
        if (gSYBaseVideoPlayer.mCurrentState == 5 && gSYBaseVideoPlayer.mTextureView != null && this.mShowPauseCover) {
            Bitmap bitmap = gSYBaseVideoPlayer.mFullPauseBitmap;
            if (bitmap != null && !bitmap.isRecycled() && this.mShowPauseCover) {
                this.mFullPauseBitmap = gSYBaseVideoPlayer.mFullPauseBitmap;
            } else if (this.mShowPauseCover != null) {
                try {
                    initCover();
                } catch (GSYBaseVideoPlayer gSYBaseVideoPlayer2) {
                    gSYBaseVideoPlayer2.printStackTrace();
                    this.mFullPauseBitmap = null;
                }
            }
        }
    }

    protected void resolveFullVideoShow(Context context, GSYBaseVideoPlayer gSYBaseVideoPlayer, FrameLayout frameLayout) {
        LayoutParams layoutParams = (LayoutParams) gSYBaseVideoPlayer.getLayoutParams();
        layoutParams.setMargins(0, 0, 0, 0);
        layoutParams.height = -1;
        layoutParams.width = -1;
        layoutParams.gravity = 17;
        gSYBaseVideoPlayer.setLayoutParams(layoutParams);
        gSYBaseVideoPlayer.setIfCurrentIsFullscreen(true);
        this.mOrientationUtils = new OrientationUtils((Activity) context, gSYBaseVideoPlayer);
        this.mOrientationUtils.setEnable(isRotateViewAuto());
        this.mOrientationUtils.setRotateWithSystem(this.mRotateWithSystem);
        gSYBaseVideoPlayer.mOrientationUtils = this.mOrientationUtils;
        boolean isVerticalFullByVideoSize = isVerticalFullByVideoSize();
        boolean isLockLandByAutoFullSize = isLockLandByAutoFullSize();
        if (isShowFullAnimation() != null) {
            postDelayed(new GSYBaseVideoPlayer$2(this, isVerticalFullByVideoSize, isLockLandByAutoFullSize, gSYBaseVideoPlayer, frameLayout), 300);
        } else {
            if (!isVerticalFullByVideoSize && isLockLandByAutoFullSize) {
                context = this.mOrientationUtils;
                if (context != null) {
                    context.resolveByClick();
                }
            }
            gSYBaseVideoPlayer.setVisibility(0);
            frameLayout.setVisibility(0);
        }
        if (this.mVideoAllCallBack != null) {
            Debuger.printfError("onEnterFullscreen");
            this.mVideoAllCallBack.onEnterFullscreen(this.mOriginUrl, new Object[]{this.mTitle, gSYBaseVideoPlayer});
        }
        this.mIfCurrentIsFullscreen = true;
        checkoutState();
    }

    protected void resolveNormalVideoShow(View view, ViewGroup viewGroup, GSYVideoPlayer gSYVideoPlayer) {
        if (!(view == null || view.getParent() == null)) {
            viewGroup.removeView((ViewGroup) view.getParent());
        }
        this.mCurrentState = getGSYVideoManager().getLastState();
        if (gSYVideoPlayer != null) {
            cloneParams(gSYVideoPlayer, this);
        }
        getGSYVideoManager().setListener(getGSYVideoManager().lastListener());
        getGSYVideoManager().setLastListener(null);
        setStateAndUi(this.mCurrentState);
        addTextureView();
        this.mSaveChangeViewTIme = System.currentTimeMillis();
        if (this.mVideoAllCallBack != null) {
            Debuger.printfError("onQuitFullscreen");
            this.mVideoAllCallBack.onQuitFullscreen(this.mOriginUrl, new Object[]{this.mTitle, this});
        }
        this.mIfCurrentIsFullscreen = false;
        if (this.mHideKey != null) {
            CommonUtil.showNavKey(this.mContext, this.mSystemUiVisibility);
        }
        CommonUtil.showSupportActionBar(this.mContext, this.mActionBar, this.mStatusBar);
        if (getFullscreenButton() != null) {
            getFullscreenButton().setImageResource(getEnlargeImageRes());
        }
    }

    protected void clearFullscreenLayout() {
        if (this.mFullAnimEnd) {
            int backToProtVideo;
            this.mIfCurrentIsFullscreen = false;
            OrientationUtils orientationUtils = this.mOrientationUtils;
            if (orientationUtils != null) {
                backToProtVideo = orientationUtils.backToProtVideo();
                this.mOrientationUtils.setEnable(false);
                OrientationUtils orientationUtils2 = this.mOrientationUtils;
                if (orientationUtils2 != null) {
                    orientationUtils2.releaseListener();
                    this.mOrientationUtils = null;
                }
            } else {
                backToProtVideo = 0;
            }
            if (!this.mShowFullAnimation) {
                backToProtVideo = 0;
            }
            View findViewById = getViewGroup().findViewById(getFullId());
            if (findViewById != null) {
                ((GSYVideoPlayer) findViewById).mIfCurrentIsFullscreen = false;
            }
            postDelayed(new GSYBaseVideoPlayer$3(this), (long) backToProtVideo);
        }
    }

    protected void backToNormal() {
        ViewGroup viewGroup = getViewGroup();
        View findViewById = viewGroup.findViewById(getFullId());
        if (findViewById != null) {
            GSYVideoPlayer gSYVideoPlayer = (GSYVideoPlayer) findViewById;
            pauseFullBackCoverLogic(gSYVideoPlayer);
            if (this.mShowFullAnimation) {
                TransitionManager.beginDelayedTransition(viewGroup);
                LayoutParams layoutParams = (LayoutParams) gSYVideoPlayer.getLayoutParams();
                int[] iArr = this.mListItemRect;
                layoutParams.setMargins(iArr[0], iArr[1], 0, 0);
                iArr = this.mListItemSize;
                layoutParams.width = iArr[0];
                layoutParams.height = iArr[1];
                layoutParams.gravity = 0;
                gSYVideoPlayer.setLayoutParams(layoutParams);
                postDelayed(new GSYBaseVideoPlayer$4(this, findViewById, viewGroup, gSYVideoPlayer), 400);
                return;
            }
            resolveNormalVideoShow(findViewById, viewGroup, gSYVideoPlayer);
            return;
        }
        resolveNormalVideoShow(null, viewGroup, null);
    }

    protected void checkoutState() {
        removeCallbacks(this.mCheckoutTask);
        postDelayed(this.mCheckoutTask, 500);
    }

    protected boolean isVerticalVideo() {
        int currentVideoHeight = getCurrentVideoHeight();
        int currentVideoWidth = getCurrentVideoWidth();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("GSYVideoBase isVerticalVideo  videoHeight ");
        stringBuilder.append(currentVideoHeight);
        stringBuilder.append(" videoWidth ");
        stringBuilder.append(currentVideoWidth);
        Debuger.printfLog(stringBuilder.toString());
        stringBuilder = new StringBuilder();
        stringBuilder.append("GSYVideoBase isVerticalVideo  mRotate ");
        stringBuilder.append(this.mRotate);
        Debuger.printfLog(stringBuilder.toString());
        if (currentVideoHeight <= 0 || currentVideoWidth <= 0) {
            return false;
        }
        int i = this.mRotate;
        if (i != 90) {
            if (i != 270) {
                if (currentVideoHeight <= currentVideoWidth) {
                    return false;
                }
                return true;
            }
        }
        if (currentVideoWidth > currentVideoHeight) {
            return true;
        }
        return false;
    }

    protected boolean isLockLandByAutoFullSize() {
        return isAutoFullWithSize() ? true : this.mLockLand;
    }

    protected void checkAutoFullSizeWhenFull() {
        if (this.mIfCurrentIsFullscreen) {
            boolean isVerticalFullByVideoSize = isVerticalFullByVideoSize();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("GSYVideoBase onPrepared isVerticalFullByVideoSize ");
            stringBuilder.append(isVerticalFullByVideoSize);
            Debuger.printfLog(stringBuilder.toString());
            if (isVerticalFullByVideoSize) {
                OrientationUtils orientationUtils = this.mOrientationUtils;
                if (orientationUtils != null) {
                    orientationUtils.backToProtVideo();
                }
            }
        }
    }

    public boolean isVerticalFullByVideoSize() {
        return isVerticalVideo() && isAutoFullWithSize();
    }

    public void onConfigurationChanged(Activity activity, Configuration configuration, OrientationUtils orientationUtils) {
        onConfigurationChanged(activity, configuration, orientationUtils, true, true);
    }

    public void onConfigurationChanged(Activity activity, Configuration configuration, OrientationUtils orientationUtils, boolean z, boolean z2) {
        super.onConfigurationChanged(configuration);
        if (configuration.orientation != 2) {
            if (isIfCurrentIsFullscreen() != null && isVerticalFullByVideoSize() == null) {
                backFromFull(activity);
            }
            if (orientationUtils != null) {
                orientationUtils.setEnable(true);
            }
        } else if (isIfCurrentIsFullscreen() == null) {
            startWindowFullscreen(activity, z, z2);
        }
    }

    public com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer startWindowFullscreen(android.content.Context r9, boolean r10, boolean r11) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r8 = this;
        r0 = r9;
        r0 = (android.app.Activity) r0;
        r0 = r0.getWindow();
        r0 = r0.getDecorView();
        r0 = r0.getSystemUiVisibility();
        r8.mSystemUiVisibility = r0;
        com.shuyu.gsyvideoplayer.utils.CommonUtil.hideSupportActionBar(r9, r10, r11);
        r0 = r8.mHideKey;
        if (r0 == 0) goto L_0x001b;
    L_0x0018:
        com.shuyu.gsyvideoplayer.utils.CommonUtil.hideNavKey(r9);
    L_0x001b:
        r8.mActionBar = r10;
        r8.mStatusBar = r11;
        r0 = 2;
        r1 = new int[r0];
        r8.mListItemRect = r1;
        r1 = new int[r0];
        r8.mListItemSize = r1;
        r4 = r8.getViewGroup();
        r1 = r8.getFullId();
        r8.removeVideo(r4, r1);
        r8.pauseFullCoverLogic();
        r1 = r8.mTextureViewContainer;
        r1 = r1.getChildCount();
        if (r1 <= 0) goto L_0x0043;
    L_0x003e:
        r1 = r8.mTextureViewContainer;
        r1.removeAllViews();
    L_0x0043:
        r8.saveLocationStatus(r9, r11, r10);
        r8.cancelProgressTimer();
        r10 = 1;
        r11 = 0;
        r1 = r8.getClass();	 Catch:{ Exception -> 0x005e }
        r2 = new java.lang.Class[r0];	 Catch:{ Exception -> 0x005e }
        r3 = android.content.Context.class;	 Catch:{ Exception -> 0x005e }
        r2[r11] = r3;	 Catch:{ Exception -> 0x005e }
        r3 = java.lang.Boolean.class;	 Catch:{ Exception -> 0x005e }
        r2[r10] = r3;	 Catch:{ Exception -> 0x005e }
        r1.getConstructor(r2);	 Catch:{ Exception -> 0x005e }
        r1 = 1;
        goto L_0x005f;
    L_0x005e:
        r1 = 0;
    L_0x005f:
        if (r1 != 0) goto L_0x007e;
    L_0x0061:
        r0 = r8.getClass();	 Catch:{ Exception -> 0x0164 }
        r1 = new java.lang.Class[r10];	 Catch:{ Exception -> 0x0164 }
        r2 = android.content.Context.class;	 Catch:{ Exception -> 0x0164 }
        r1[r11] = r2;	 Catch:{ Exception -> 0x0164 }
        r0 = r0.getConstructor(r1);	 Catch:{ Exception -> 0x0164 }
        r1 = new java.lang.Object[r10];	 Catch:{ Exception -> 0x0164 }
        r2 = r8.getActivityContext();	 Catch:{ Exception -> 0x0164 }
        r1[r11] = r2;	 Catch:{ Exception -> 0x0164 }
        r0 = r0.newInstance(r1);	 Catch:{ Exception -> 0x0164 }
        r0 = (com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer) r0;	 Catch:{ Exception -> 0x0164 }
        goto L_0x00a4;	 Catch:{ Exception -> 0x0164 }
    L_0x007e:
        r1 = r8.getClass();	 Catch:{ Exception -> 0x0164 }
        r2 = new java.lang.Class[r0];	 Catch:{ Exception -> 0x0164 }
        r3 = android.content.Context.class;	 Catch:{ Exception -> 0x0164 }
        r2[r11] = r3;	 Catch:{ Exception -> 0x0164 }
        r3 = java.lang.Boolean.class;	 Catch:{ Exception -> 0x0164 }
        r2[r10] = r3;	 Catch:{ Exception -> 0x0164 }
        r1 = r1.getConstructor(r2);	 Catch:{ Exception -> 0x0164 }
        r0 = new java.lang.Object[r0];	 Catch:{ Exception -> 0x0164 }
        r2 = r8.getActivityContext();	 Catch:{ Exception -> 0x0164 }
        r0[r11] = r2;	 Catch:{ Exception -> 0x0164 }
        r2 = java.lang.Boolean.valueOf(r10);	 Catch:{ Exception -> 0x0164 }
        r0[r10] = r2;	 Catch:{ Exception -> 0x0164 }
        r0 = r1.newInstance(r0);	 Catch:{ Exception -> 0x0164 }
        r0 = (com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer) r0;	 Catch:{ Exception -> 0x0164 }
    L_0x00a4:
        r1 = r8.getFullId();	 Catch:{ Exception -> 0x0164 }
        r0.setId(r1);	 Catch:{ Exception -> 0x0164 }
        r0.setIfCurrentIsFullscreen(r10);	 Catch:{ Exception -> 0x0164 }
        r1 = r8.mVideoAllCallBack;	 Catch:{ Exception -> 0x0164 }
        r0.setVideoAllCallBack(r1);	 Catch:{ Exception -> 0x0164 }
        r8.cloneParams(r8, r0);	 Catch:{ Exception -> 0x0164 }
        r1 = r0.getFullscreenButton();	 Catch:{ Exception -> 0x0164 }
        if (r1 == 0) goto L_0x00d3;	 Catch:{ Exception -> 0x0164 }
    L_0x00bc:
        r1 = r0.getFullscreenButton();	 Catch:{ Exception -> 0x0164 }
        r2 = r8.getShrinkImageRes();	 Catch:{ Exception -> 0x0164 }
        r1.setImageResource(r2);	 Catch:{ Exception -> 0x0164 }
        r1 = r0.getFullscreenButton();	 Catch:{ Exception -> 0x0164 }
        r2 = new com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer$6;	 Catch:{ Exception -> 0x0164 }
        r2.<init>(r8);	 Catch:{ Exception -> 0x0164 }
        r1.setOnClickListener(r2);	 Catch:{ Exception -> 0x0164 }
    L_0x00d3:
        r1 = r0.getBackButton();	 Catch:{ Exception -> 0x0164 }
        if (r1 == 0) goto L_0x00ec;	 Catch:{ Exception -> 0x0164 }
    L_0x00d9:
        r1 = r0.getBackButton();	 Catch:{ Exception -> 0x0164 }
        r1.setVisibility(r11);	 Catch:{ Exception -> 0x0164 }
        r1 = r0.getBackButton();	 Catch:{ Exception -> 0x0164 }
        r2 = new com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer$7;	 Catch:{ Exception -> 0x0164 }
        r2.<init>(r8);	 Catch:{ Exception -> 0x0164 }
        r1.setOnClickListener(r2);	 Catch:{ Exception -> 0x0164 }
    L_0x00ec:
        r1 = new android.widget.FrameLayout$LayoutParams;	 Catch:{ Exception -> 0x0164 }
        r2 = -1;	 Catch:{ Exception -> 0x0164 }
        r1.<init>(r2, r2);	 Catch:{ Exception -> 0x0164 }
        r7 = new android.widget.FrameLayout;	 Catch:{ Exception -> 0x0164 }
        r7.<init>(r9);	 Catch:{ Exception -> 0x0164 }
        r2 = -16777216; // 0xffffffffff000000 float:-1.7014118E38 double:NaN;	 Catch:{ Exception -> 0x0164 }
        r7.setBackgroundColor(r2);	 Catch:{ Exception -> 0x0164 }
        r2 = r8.mShowFullAnimation;	 Catch:{ Exception -> 0x0164 }
        if (r2 == 0) goto L_0x012f;	 Catch:{ Exception -> 0x0164 }
    L_0x0100:
        r8.mFullAnimEnd = r11;	 Catch:{ Exception -> 0x0164 }
        r2 = new android.widget.FrameLayout$LayoutParams;	 Catch:{ Exception -> 0x0164 }
        r3 = r8.getWidth();	 Catch:{ Exception -> 0x0164 }
        r5 = r8.getHeight();	 Catch:{ Exception -> 0x0164 }
        r2.<init>(r3, r5);	 Catch:{ Exception -> 0x0164 }
        r3 = r8.mListItemRect;	 Catch:{ Exception -> 0x0164 }
        r3 = r3[r11];	 Catch:{ Exception -> 0x0164 }
        r5 = r8.mListItemRect;	 Catch:{ Exception -> 0x0164 }
        r10 = r5[r10];	 Catch:{ Exception -> 0x0164 }
        r2.setMargins(r3, r10, r11, r11);	 Catch:{ Exception -> 0x0164 }
        r7.addView(r0, r2);	 Catch:{ Exception -> 0x0164 }
        r4.addView(r7, r1);	 Catch:{ Exception -> 0x0164 }
        r10 = new com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer$8;	 Catch:{ Exception -> 0x0164 }
        r2 = r10;	 Catch:{ Exception -> 0x0164 }
        r3 = r8;	 Catch:{ Exception -> 0x0164 }
        r5 = r9;	 Catch:{ Exception -> 0x0164 }
        r6 = r0;	 Catch:{ Exception -> 0x0164 }
        r2.<init>(r3, r4, r5, r6, r7);	 Catch:{ Exception -> 0x0164 }
        r1 = 300; // 0x12c float:4.2E-43 double:1.48E-321;	 Catch:{ Exception -> 0x0164 }
        r8.postDelayed(r10, r1);	 Catch:{ Exception -> 0x0164 }
        goto L_0x014c;	 Catch:{ Exception -> 0x0164 }
    L_0x012f:
        r10 = new android.widget.FrameLayout$LayoutParams;	 Catch:{ Exception -> 0x0164 }
        r11 = r8.getWidth();	 Catch:{ Exception -> 0x0164 }
        r2 = r8.getHeight();	 Catch:{ Exception -> 0x0164 }
        r10.<init>(r11, r2);	 Catch:{ Exception -> 0x0164 }
        r7.addView(r0, r10);	 Catch:{ Exception -> 0x0164 }
        r4.addView(r7, r1);	 Catch:{ Exception -> 0x0164 }
        r10 = 4;	 Catch:{ Exception -> 0x0164 }
        r0.setVisibility(r10);	 Catch:{ Exception -> 0x0164 }
        r7.setVisibility(r10);	 Catch:{ Exception -> 0x0164 }
        r8.resolveFullVideoShow(r9, r0, r7);	 Catch:{ Exception -> 0x0164 }
    L_0x014c:
        r0.addTextureView();	 Catch:{ Exception -> 0x0164 }
        r0.startProgressTimer();	 Catch:{ Exception -> 0x0164 }
        r9 = r8.getGSYVideoManager();	 Catch:{ Exception -> 0x0164 }
        r9.setLastListener(r8);	 Catch:{ Exception -> 0x0164 }
        r9 = r8.getGSYVideoManager();	 Catch:{ Exception -> 0x0164 }
        r9.setListener(r0);	 Catch:{ Exception -> 0x0164 }
        r8.checkoutState();	 Catch:{ Exception -> 0x0164 }
        return r0;
    L_0x0164:
        r9 = move-exception;
        r9.printStackTrace();
        r9 = 0;
        return r9;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer.startWindowFullscreen(android.content.Context, boolean, boolean):com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer");
    }

    public GSYBaseVideoPlayer showSmallVideo(Point point, boolean z, boolean z2) {
        ViewGroup viewGroup = getViewGroup();
        removeVideo(viewGroup, getSmallId());
        if (this.mTextureViewContainer.getChildCount() > 0) {
            this.mTextureViewContainer.removeAllViews();
        }
        try {
            GSYBaseVideoPlayer gSYBaseVideoPlayer = (GSYBaseVideoPlayer) getClass().getConstructor(new Class[]{Context.class}).newInstance(new Object[]{getActivityContext()});
            gSYBaseVideoPlayer.setId(getSmallId());
            ViewGroup.LayoutParams layoutParams = new LayoutParams(-1, -1);
            View frameLayout = new FrameLayout(this.mContext);
            ViewGroup.LayoutParams layoutParams2 = new LayoutParams(point.x, point.y);
            int screenWidth = CommonUtil.getScreenWidth(this.mContext) - point.x;
            int screenHeight = CommonUtil.getScreenHeight(this.mContext) - point.y;
            if (z) {
                screenHeight -= CommonUtil.getActionBarHeight((Activity) this.mContext);
            }
            if (z2) {
                screenHeight -= CommonUtil.getStatusBarHeight(this.mContext);
            }
            layoutParams2.setMargins(screenWidth, screenHeight, 0, 0);
            frameLayout.addView(gSYBaseVideoPlayer, layoutParams2);
            viewGroup.addView(frameLayout, layoutParams);
            cloneParams(this, gSYBaseVideoPlayer);
            gSYBaseVideoPlayer.setIsTouchWiget(false);
            gSYBaseVideoPlayer.addTextureView();
            gSYBaseVideoPlayer.onClickUiToggle();
            gSYBaseVideoPlayer.setVideoAllCallBack(this.mVideoAllCallBack);
            gSYBaseVideoPlayer.setSmallVideoTextureView(new SmallVideoTouch(gSYBaseVideoPlayer, screenWidth, screenHeight));
            getGSYVideoManager().setLastListener(this);
            getGSYVideoManager().setListener(gSYBaseVideoPlayer);
            if (this.mVideoAllCallBack != null) {
                Debuger.printfError("onEnterSmallWidget");
                this.mVideoAllCallBack.onEnterSmallWidget(this.mOriginUrl, new Object[]{this.mTitle, gSYBaseVideoPlayer});
            }
            return gSYBaseVideoPlayer;
        } catch (Point point2) {
            point2.printStackTrace();
            return null;
        }
    }

    public void hideSmallVideo() {
        ViewGroup viewGroup = getViewGroup();
        GSYVideoPlayer gSYVideoPlayer = (GSYVideoPlayer) viewGroup.findViewById(getSmallId());
        removeVideo(viewGroup, getSmallId());
        this.mCurrentState = getGSYVideoManager().getLastState();
        if (gSYVideoPlayer != null) {
            cloneParams(gSYVideoPlayer, this);
        }
        getGSYVideoManager().setListener(getGSYVideoManager().lastListener());
        getGSYVideoManager().setLastListener(null);
        setStateAndUi(this.mCurrentState);
        addTextureView();
        this.mSaveChangeViewTIme = System.currentTimeMillis();
        if (this.mVideoAllCallBack != null) {
            Debuger.printfLog("onQuitSmallWidget");
            this.mVideoAllCallBack.onQuitSmallWidget(this.mOriginUrl, new Object[]{this.mTitle, this});
        }
    }

    public boolean isShowFullAnimation() {
        return this.mShowFullAnimation;
    }

    public void setShowFullAnimation(boolean z) {
        this.mShowFullAnimation = z;
    }

    public boolean isRotateViewAuto() {
        if (this.mAutoFullWithSize) {
            return false;
        }
        return this.mRotateViewAuto;
    }

    public void setRotateViewAuto(boolean z) {
        this.mRotateViewAuto = z;
        OrientationUtils orientationUtils = this.mOrientationUtils;
        if (orientationUtils != null) {
            orientationUtils.setEnable(z);
        }
    }

    public boolean isLockLand() {
        return this.mLockLand;
    }

    public void setLockLand(boolean z) {
        this.mLockLand = z;
    }

    public boolean isRotateWithSystem() {
        return this.mRotateWithSystem;
    }

    public void setRotateWithSystem(boolean z) {
        this.mRotateWithSystem = z;
    }

    public GSYVideoPlayer getFullWindowPlayer() {
        View findViewById = ((ViewGroup) CommonUtil.scanForActivity(getContext()).findViewById(16908290)).findViewById(getFullId());
        return findViewById != null ? (GSYVideoPlayer) findViewById : null;
    }

    public GSYVideoPlayer getSmallWindowPlayer() {
        View findViewById = ((ViewGroup) CommonUtil.scanForActivity(getContext()).findViewById(16908290)).findViewById(getSmallId());
        return findViewById != null ? (GSYVideoPlayer) findViewById : null;
    }

    public GSYBaseVideoPlayer getCurrentPlayer() {
        if (getFullWindowPlayer() != null) {
            return getFullWindowPlayer();
        }
        return getSmallWindowPlayer() != null ? getSmallWindowPlayer() : this;
    }

    public void setBackFromFullScreenListener(OnClickListener onClickListener) {
        this.mBackFromFullScreenListener = onClickListener;
    }

    public void setFullHideActionBar(boolean z) {
        this.mActionBar = z;
    }

    public void setFullHideStatusBar(boolean z) {
        this.mStatusBar = z;
    }

    public boolean isFullHideActionBar() {
        return this.mActionBar;
    }

    public boolean isFullHideStatusBar() {
        return this.mStatusBar;
    }

    public int getSaveBeforeFullSystemUiVisibility() {
        return this.mSystemUiVisibility;
    }

    public void setSaveBeforeFullSystemUiVisibility(int i) {
        this.mSystemUiVisibility = i;
    }

    public boolean isAutoFullWithSize() {
        return this.mAutoFullWithSize;
    }

    public void setAutoFullWithSize(boolean z) {
        this.mAutoFullWithSize = z;
    }
}
