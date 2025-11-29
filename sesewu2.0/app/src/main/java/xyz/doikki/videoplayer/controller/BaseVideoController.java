package xyz.doikki.videoplayer.controller;

import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.widget.FrameLayout;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import tencent.p583s1.outline;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;
import xyz.doikki.videoplayer.controller.OrientationHelper;
import xyz.doikki.videoplayer.player.VideoViewManager;
import xyz.doikki.videoplayer.util.C7339L;
import xyz.doikki.videoplayer.util.CutoutUtil;
import xyz.doikki.videoplayer.util.PlayerUtils;

/* loaded from: classes.dex */
public abstract class BaseVideoController extends FrameLayout implements IVideoController, OrientationHelper.OnOrientationChangeListener {
    public Activity mActivity;
    private boolean mAdaptCutout;
    public LinkedHashMap<IControlComponent, Boolean> mControlComponents;
    public ControlWrapper mControlWrapper;
    private int mCutoutHeight;
    public int mDefaultTimeout;
    private boolean mEnableOrientation;
    public final Runnable mFadeOut;
    private Boolean mHasCutout;
    private Animation mHideAnim;
    public boolean mIsLocked;
    private boolean mIsStartProgress;
    private int mOrientation;
    public OrientationHelper mOrientationHelper;
    private Animation mShowAnim;
    public Runnable mShowProgress;
    public boolean mShowing;

    public BaseVideoController(Context context) {
        this(context, null);
    }

    private void checkCutout() {
        if (this.mAdaptCutout) {
            Activity activity = this.mActivity;
            if (activity != null && this.mHasCutout == null) {
                Boolean valueOf = Boolean.valueOf(CutoutUtil.allowDisplayToCutout(activity));
                this.mHasCutout = valueOf;
                if (valueOf.booleanValue()) {
                    this.mCutoutHeight = (int) PlayerUtils.getStatusBarHeightPortrait(this.mActivity);
                }
            }
            StringBuilder T = outline.m3646T("hasCutout: ");
            T.append(this.mHasCutout);
            T.append(" cutout height: ");
            T.append(this.mCutoutHeight);
            C7339L.m3d(T.toString());
        }
    }

    private void handleLockStateChanged(boolean z) {
        for (Map.Entry<IControlComponent, Boolean> entry : this.mControlComponents.entrySet()) {
            entry.getKey().onLockStateChanged(z);
        }
        onLockStateChanged(z);
    }

    private void handlePlayStateChanged(int i) {
        for (Map.Entry<IControlComponent, Boolean> entry : this.mControlComponents.entrySet()) {
            entry.getKey().onPlayStateChanged(i);
        }
        onPlayStateChanged(i);
    }

    private void handlePlayerStateChanged(int i) {
        for (Map.Entry<IControlComponent, Boolean> entry : this.mControlComponents.entrySet()) {
            entry.getKey().onPlayerStateChanged(i);
        }
        onPlayerStateChanged(i);
    }

    private void handleSetProgress(int i, int i2) {
        for (Map.Entry<IControlComponent, Boolean> entry : this.mControlComponents.entrySet()) {
            entry.getKey().setProgress(i, i2);
        }
        setProgress(i, i2);
    }

    private void handleVisibilityChanged(boolean z, Animation animation) {
        if (!this.mIsLocked) {
            for (Map.Entry<IControlComponent, Boolean> entry : this.mControlComponents.entrySet()) {
                entry.getKey().onVisibilityChanged(z, animation);
            }
        }
        onVisibilityChanged(z, animation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int setProgress() {
        int currentPosition = (int) this.mControlWrapper.getCurrentPosition();
        handleSetProgress((int) this.mControlWrapper.getDuration(), currentPosition);
        return currentPosition;
    }

    public void addControlComponent(IControlComponent... iControlComponentArr) {
        for (IControlComponent iControlComponent : iControlComponentArr) {
            addControlComponent(iControlComponent, false);
        }
    }

    @Override // xyz.doikki.videoplayer.controller.IVideoController
    public int getCutoutHeight() {
        return this.mCutoutHeight;
    }

    public abstract int getLayoutId();

    @Override // xyz.doikki.videoplayer.controller.IVideoController
    public boolean hasCutout() {
        Boolean bool = this.mHasCutout;
        return bool != null && bool.booleanValue();
    }

    @Override // xyz.doikki.videoplayer.controller.IVideoController
    public void hide() {
        if (this.mShowing) {
            stopFadeOut();
            handleVisibilityChanged(false, this.mHideAnim);
            this.mShowing = false;
        }
    }

    public void initView() {
        if (getLayoutId() != 0) {
            LayoutInflater.from(getContext()).inflate(getLayoutId(), (ViewGroup) this, true);
        }
        this.mOrientationHelper = new OrientationHelper(getContext().getApplicationContext());
        this.mEnableOrientation = VideoViewManager.getConfig().mEnableOrientation;
        this.mAdaptCutout = VideoViewManager.getConfig().mAdaptCutout;
        AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
        this.mShowAnim = alphaAnimation;
        alphaAnimation.setDuration(300L);
        AlphaAnimation alphaAnimation2 = new AlphaAnimation(1.0f, 0.0f);
        this.mHideAnim = alphaAnimation2;
        alphaAnimation2.setDuration(300L);
        this.mActivity = PlayerUtils.scanForActivity(getContext());
    }

    @Override // xyz.doikki.videoplayer.controller.IVideoController
    public boolean isLocked() {
        return this.mIsLocked;
    }

    @Override // xyz.doikki.videoplayer.controller.IVideoController
    public boolean isShowing() {
        return this.mShowing;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        checkCutout();
    }

    public boolean onBackPressed() {
        return false;
    }

    public void onLockStateChanged(boolean z) {
    }

    @Override // xyz.doikki.videoplayer.controller.OrientationHelper.OnOrientationChangeListener
    public void onOrientationChanged(int i) {
        Activity activity = this.mActivity;
        if (activity != null && !activity.isFinishing()) {
            int i2 = this.mOrientation;
            if (i == -1) {
                this.mOrientation = -1;
            } else if (i > 350 || i < 10) {
                if ((this.mActivity.getRequestedOrientation() != 0 || i2 != 0) && this.mOrientation != 0) {
                    this.mOrientation = 0;
                    onOrientationPortrait(this.mActivity);
                }
            } else if (i <= 80 || i >= 100) {
                if (i > 260 && i < 280) {
                    if ((this.mActivity.getRequestedOrientation() != 1 || i2 != 270) && this.mOrientation != 270) {
                        this.mOrientation = 270;
                        onOrientationLandscape(this.mActivity);
                    }
                }
            } else if ((this.mActivity.getRequestedOrientation() != 1 || i2 != 90) && this.mOrientation != 90) {
                this.mOrientation = 90;
                onOrientationReverseLandscape(this.mActivity);
            }
        }
    }

    public void onOrientationLandscape(Activity activity) {
        activity.setRequestedOrientation(0);
        if (this.mControlWrapper.isFullScreen()) {
            handlePlayerStateChanged(11);
        } else {
            this.mControlWrapper.startFullScreen();
        }
    }

    public void onOrientationPortrait(Activity activity) {
        if (!this.mIsLocked && this.mEnableOrientation) {
            activity.setRequestedOrientation(1);
            this.mControlWrapper.stopFullScreen();
        }
    }

    public void onOrientationReverseLandscape(Activity activity) {
        activity.setRequestedOrientation(8);
        if (this.mControlWrapper.isFullScreen()) {
            handlePlayerStateChanged(11);
        } else {
            this.mControlWrapper.startFullScreen();
        }
    }

    public void onPlayStateChanged(int i) {
        if (i == -1) {
            this.mShowing = false;
        } else if (i == 0) {
            this.mOrientationHelper.disable();
            this.mOrientation = 0;
            this.mIsLocked = false;
            this.mShowing = false;
            removeAllDissociateComponents();
        } else if (i == 5) {
            this.mIsLocked = false;
            this.mShowing = false;
        }
    }

    public void onPlayerStateChanged(int i) {
        switch (i) {
            case 10:
                if (this.mEnableOrientation) {
                    this.mOrientationHelper.enable();
                } else {
                    this.mOrientationHelper.disable();
                }
                if (hasCutout()) {
                    CutoutUtil.adaptCutoutAboveAndroidP(getContext(), false);
                    return;
                }
                return;
            case 11:
                this.mOrientationHelper.enable();
                if (hasCutout()) {
                    CutoutUtil.adaptCutoutAboveAndroidP(getContext(), true);
                    return;
                }
                return;
            case 12:
                this.mOrientationHelper.disable();
                return;
            default:
                return;
        }
    }

    public void onVisibilityChanged(boolean z, Animation animation) {
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        if (!this.mControlWrapper.isPlaying()) {
            return;
        }
        if (!this.mEnableOrientation && !this.mControlWrapper.isFullScreen()) {
            return;
        }
        if (z) {
            postDelayed(new Runnable() { // from class: xyz.doikki.videoplayer.controller.BaseVideoController.3
                @Override // java.lang.Runnable
                public void run() {
                    BaseVideoController.this.mOrientationHelper.enable();
                }
            }, 800L);
        } else {
            this.mOrientationHelper.disable();
        }
    }

    public void removeAllControlComponent() {
        for (Map.Entry<IControlComponent, Boolean> entry : this.mControlComponents.entrySet()) {
            removeView(entry.getKey().getView());
        }
        this.mControlComponents.clear();
    }

    public void removeAllDissociateComponents() {
        Iterator<Map.Entry<IControlComponent, Boolean>> it = this.mControlComponents.entrySet().iterator();
        while (it.hasNext()) {
            if (it.next().getValue().booleanValue()) {
                it.remove();
            }
        }
    }

    public void removeControlComponent(IControlComponent iControlComponent) {
        removeView(iControlComponent.getView());
        this.mControlComponents.remove(iControlComponent);
    }

    public void setAdaptCutout(boolean z) {
        this.mAdaptCutout = z;
    }

    public void setDismissTimeout(int i) {
        if (i > 0) {
            this.mDefaultTimeout = i;
        }
    }

    public void setEnableOrientation(boolean z) {
        this.mEnableOrientation = z;
    }

    @Override // xyz.doikki.videoplayer.controller.IVideoController
    public void setLocked(boolean z) {
        this.mIsLocked = z;
        handleLockStateChanged(z);
    }

    public void setMediaPlayer(MediaPlayerControl mediaPlayerControl) {
        this.mControlWrapper = new ControlWrapper(mediaPlayerControl, this);
        for (Map.Entry<IControlComponent, Boolean> entry : this.mControlComponents.entrySet()) {
            entry.getKey().attach(this.mControlWrapper);
        }
        this.mOrientationHelper.setOnOrientationChangeListener(this);
    }

    public void setPlayState(int i) {
        handlePlayStateChanged(i);
    }

    public void setPlayerState(int i) {
        handlePlayerStateChanged(i);
    }

    public void setProgress(int i, int i2) {
    }

    @Override // xyz.doikki.videoplayer.controller.IVideoController
    public void show() {
        if (!this.mShowing) {
            handleVisibilityChanged(true, this.mShowAnim);
            startFadeOut();
            this.mShowing = true;
        }
    }

    public boolean showNetWarning() {
        return PlayerUtils.getNetworkType(getContext()) == 4 && !VideoViewManager.instance().playOnMobileNetwork();
    }

    @Override // xyz.doikki.videoplayer.controller.IVideoController
    public void startFadeOut() {
        stopFadeOut();
        postDelayed(this.mFadeOut, this.mDefaultTimeout);
    }

    public boolean startFullScreen() {
        Activity activity = this.mActivity;
        if (activity == null || activity.isFinishing()) {
            return false;
        }
        this.mActivity.setRequestedOrientation(0);
        this.mControlWrapper.startFullScreen();
        return true;
    }

    @Override // xyz.doikki.videoplayer.controller.IVideoController
    public void startProgress() {
        if (!this.mIsStartProgress) {
            post(this.mShowProgress);
            this.mIsStartProgress = true;
        }
    }

    @Override // xyz.doikki.videoplayer.controller.IVideoController
    public void stopFadeOut() {
        removeCallbacks(this.mFadeOut);
    }

    public boolean stopFullScreen() {
        Activity activity = this.mActivity;
        if (activity == null || activity.isFinishing()) {
            return false;
        }
        this.mActivity.setRequestedOrientation(1);
        this.mControlWrapper.stopFullScreen();
        return true;
    }

    @Override // xyz.doikki.videoplayer.controller.IVideoController
    public void stopProgress() {
        if (this.mIsStartProgress) {
            removeCallbacks(this.mShowProgress);
            this.mIsStartProgress = false;
        }
    }

    public void toggleFullScreen() {
        this.mControlWrapper.toggleFullScreen(this.mActivity);
    }

    public void togglePlay() {
        this.mControlWrapper.togglePlay();
    }

    public BaseVideoController(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public BaseVideoController(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mDefaultTimeout = 4000;
        this.mControlComponents = new LinkedHashMap<>();
        this.mFadeOut = new Runnable() { // from class: xyz.doikki.videoplayer.controller.BaseVideoController.1
            @Override // java.lang.Runnable
            public void run() {
                BaseVideoController.this.hide();
            }
        };
        this.mShowProgress = new Runnable() { // from class: xyz.doikki.videoplayer.controller.BaseVideoController.2
            @Override // java.lang.Runnable
            public void run() {
                int progress = BaseVideoController.this.setProgress();
                if (BaseVideoController.this.mControlWrapper.isPlaying()) {
                    BaseVideoController baseVideoController = BaseVideoController.this;
                    baseVideoController.postDelayed(this, (1000 - (progress % IjkMediaCodecInfo.RANK_MAX)) / baseVideoController.mControlWrapper.getSpeed());
                    return;
                }
                BaseVideoController.this.mIsStartProgress = false;
            }
        };
        this.mOrientation = 0;
        initView();
    }

    public void addControlComponent(IControlComponent iControlComponent, boolean z) {
        this.mControlComponents.put(iControlComponent, Boolean.valueOf(z));
        ControlWrapper controlWrapper = this.mControlWrapper;
        if (controlWrapper != null) {
            iControlComponent.attach(controlWrapper);
        }
        View view = iControlComponent.getView();
        if (view != null && !z) {
            addView(view, 0);
        }
    }
}
