package com.shuyu.gsyvideoplayer.video.base;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.media.AudioManager;
import android.media.AudioManager.OnAudioFocusChangeListener;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.InflateException;
import android.view.Surface;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.AttrRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.shuyu.gsyvideoplayer.GSYVideoManager;
import com.shuyu.gsyvideoplayer.R;
import com.shuyu.gsyvideoplayer.listener.GSYMediaPlayerListener;
import com.shuyu.gsyvideoplayer.listener.VideoAllCallBack;
import com.shuyu.gsyvideoplayer.render.GSYRenderView;
import com.shuyu.gsyvideoplayer.utils.CommonUtil;
import com.shuyu.gsyvideoplayer.utils.Debuger;
import com.shuyu.gsyvideoplayer.utils.NetInfoModule;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import timber.log.Timber;
import timber.log.Timber.Tree;

public abstract class GSYVideoView extends GSYTextureRenderView implements GSYMediaPlayerListener {
    public static final int CHANGE_DELAY_TIME = 2000;
    public static final int CURRENT_STATE_AUTO_COMPLETE = 6;
    public static final int CURRENT_STATE_ERROR = 7;
    public static final int CURRENT_STATE_NORMAL = 0;
    public static final int CURRENT_STATE_PAUSE = 5;
    public static final int CURRENT_STATE_PLAYING = 2;
    public static final int CURRENT_STATE_PLAYING_BUFFERING_START = 3;
    public static final int CURRENT_STATE_PREPAREING = 1;
    protected AudioManager mAudioManager;
    protected int mBackUpPlayingBufferState;
    protected int mBufferPoint;
    protected boolean mCache;
    protected File mCachePath;
    protected Context mContext;
    protected long mCurrentPosition;
    protected int mCurrentState = -1;
    protected boolean mHadPlay;
    protected boolean mHadPrepared;
    protected boolean mIfCurrentIsFullscreen;
    protected boolean mLooping;
    protected Map<String, String> mMapHeadData;
    protected boolean mNetChanged;
    protected NetInfoModule mNetInfoModule;
    protected String mNetSate;
    protected String mOriginUrl;
    protected String mOverrideExtension;
    protected boolean mPauseBeforePrepared;
    protected int mPlayPosition;
    protected String mPlayTag;
    public String mPlayerErrorInfo;
    protected boolean mReleaseWhenLossAudio;
    protected long mSaveChangeViewTIme;
    protected int mScreenHeight;
    protected int mScreenWidth;
    protected long mSeekOnStart;
    protected boolean mShowPauseCover;
    protected boolean mSoundTouch;
    protected float mSpeed;
    protected boolean mStartAfterPrepared;
    protected String mTitle;
    protected String mUrl;
    protected VideoAllCallBack mVideoAllCallBack;
    protected OnAudioFocusChangeListener onAudioFocusChangeListener;

    protected abstract boolean backFromFull(Context context);

    public abstract GSYVideoViewBridge getGSYVideoManager();

    public abstract int getLayoutId();

    protected void onGankAudio() {
    }

    protected void onLossTransientCanDuck() {
    }

    protected abstract void releaseVideos();

    protected abstract void setStateAndUi(int i);

    public abstract void startPlayLogic();

    public GSYVideoView(@NonNull Context context) {
        super(context);
        String str = "";
        this.mPlayerErrorInfo = str;
        this.mPlayPosition = -22;
        this.mBackUpPlayingBufferState = -1;
        this.mSeekOnStart = -1;
        this.mSaveChangeViewTIme = 0;
        this.mSpeed = 1.0f;
        this.mCache = false;
        this.mIfCurrentIsFullscreen = false;
        this.mLooping = false;
        this.mHadPlay = false;
        this.mNetChanged = false;
        this.mSoundTouch = false;
        this.mShowPauseCover = false;
        this.mPauseBeforePrepared = false;
        this.mStartAfterPrepared = true;
        this.mHadPrepared = false;
        this.mReleaseWhenLossAudio = true;
        this.mPlayTag = str;
        this.mNetSate = "NORMAL";
        this.mMapHeadData = new HashMap();
        this.onAudioFocusChangeListener = new GSYVideoView$1(this);
        init(context);
    }

    public GSYVideoView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        String str = "";
        this.mPlayerErrorInfo = str;
        this.mPlayPosition = -22;
        this.mBackUpPlayingBufferState = -1;
        this.mSeekOnStart = -1;
        this.mSaveChangeViewTIme = 0;
        this.mSpeed = 1.0f;
        this.mCache = false;
        this.mIfCurrentIsFullscreen = false;
        this.mLooping = false;
        this.mHadPlay = false;
        this.mNetChanged = false;
        this.mSoundTouch = false;
        this.mShowPauseCover = false;
        this.mPauseBeforePrepared = false;
        this.mStartAfterPrepared = true;
        this.mHadPrepared = false;
        this.mReleaseWhenLossAudio = true;
        this.mPlayTag = str;
        this.mNetSate = "NORMAL";
        this.mMapHeadData = new HashMap();
        this.onAudioFocusChangeListener = new GSYVideoView$1(this);
        init(context);
    }

    public GSYVideoView(@NonNull Context context, @Nullable AttributeSet attributeSet, @AttrRes int i) {
        super(context, attributeSet, i);
        i = "";
        this.mPlayerErrorInfo = i;
        this.mPlayPosition = -22;
        this.mBackUpPlayingBufferState = -1;
        this.mSeekOnStart = -1;
        this.mSaveChangeViewTIme = 0;
        this.mSpeed = 1.0f;
        this.mCache = false;
        this.mIfCurrentIsFullscreen = false;
        this.mLooping = false;
        this.mHadPlay = false;
        this.mNetChanged = false;
        this.mSoundTouch = false;
        this.mShowPauseCover = false;
        this.mPauseBeforePrepared = false;
        this.mStartAfterPrepared = true;
        this.mHadPrepared = false;
        this.mReleaseWhenLossAudio = true;
        this.mPlayTag = i;
        this.mNetSate = "NORMAL";
        this.mMapHeadData = new HashMap();
        this.onAudioFocusChangeListener = new GSYVideoView$1(this);
        init(context);
    }

    public GSYVideoView(Context context, Boolean bool) {
        super(context);
        String str = "";
        this.mPlayerErrorInfo = str;
        this.mPlayPosition = -22;
        this.mBackUpPlayingBufferState = -1;
        this.mSeekOnStart = -1;
        this.mSaveChangeViewTIme = 0;
        this.mSpeed = 1.0f;
        this.mCache = false;
        this.mIfCurrentIsFullscreen = false;
        this.mLooping = false;
        this.mHadPlay = false;
        this.mNetChanged = false;
        this.mSoundTouch = false;
        this.mShowPauseCover = false;
        this.mPauseBeforePrepared = false;
        this.mStartAfterPrepared = true;
        this.mHadPrepared = false;
        this.mReleaseWhenLossAudio = true;
        this.mPlayTag = str;
        this.mNetSate = "NORMAL";
        this.mMapHeadData = new HashMap();
        this.onAudioFocusChangeListener = new GSYVideoView$1(this);
        this.mIfCurrentIsFullscreen = bool.booleanValue();
        init(context);
    }

    protected void showPauseCover() {
        if (this.mCurrentState == 5) {
            Bitmap bitmap = this.mFullPauseBitmap;
            if (bitmap != null && !bitmap.isRecycled() && this.mShowPauseCover) {
                Surface surface = this.mSurface;
                if (surface != null && surface.isValid() && getGSYVideoManager().isSurfaceSupportLockCanvas()) {
                    try {
                        RectF rectF = new RectF(0.0f, 0.0f, (float) this.mTextureView.getWidth(), (float) this.mTextureView.getHeight());
                        Canvas lockCanvas = this.mSurface.lockCanvas(new Rect(0, 0, this.mTextureView.getWidth(), this.mTextureView.getHeight()));
                        if (lockCanvas != null) {
                            lockCanvas.drawBitmap(this.mFullPauseBitmap, null, rectF, null);
                            this.mSurface.unlockCanvasAndPost(lockCanvas);
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            }
        }
    }

    protected void releasePauseCover() {
        try {
            if (this.mCurrentState != 5 && this.mFullPauseBitmap != null && !this.mFullPauseBitmap.isRecycled() && this.mShowPauseCover) {
                this.mFullPauseBitmap.recycle();
                this.mFullPauseBitmap = null;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public int getCurrentVideoWidth() {
        return getGSYVideoManager() != null ? getGSYVideoManager().getVideoWidth() : 0;
    }

    public int getCurrentVideoHeight() {
        return getGSYVideoManager() != null ? getGSYVideoManager().getVideoHeight() : 0;
    }

    public int getVideoSarNum() {
        return getGSYVideoManager() != null ? getGSYVideoManager().getVideoSarNum() : 0;
    }

    public int getVideoSarDen() {
        return getGSYVideoManager() != null ? getGSYVideoManager().getVideoSarDen() : 0;
    }

    protected void updatePauseCover() {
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

    protected Context getActivityContext() {
        return CommonUtil.getActivityContext(getContext());
    }

    protected void init(Context context) {
        if (getActivityContext() != null) {
            this.mContext = getActivityContext();
        } else {
            this.mContext = context;
        }
        initInflate(this.mContext);
        this.mTextureViewContainer = (ViewGroup) findViewById(R.id.surface_container);
        if (isInEditMode() == null) {
            this.mScreenWidth = getContext().getResources().getDisplayMetrics().widthPixels;
            this.mScreenHeight = getContext().getResources().getDisplayMetrics().heightPixels;
            this.mAudioManager = (AudioManager) getContext().getApplicationContext().getSystemService("audio");
        }
    }

    protected void initInflate(Context context) {
        try {
            View.inflate(context, getLayoutId(), this);
        } catch (Context context2) {
            if (context2.toString().contains("GSYImageCover")) {
                Debuger.printfError("********************\n*****   注意   *************************\n*该版本需要清除布局文件中的GSYImageCover\n****  Attention  ***\n*Please remove GSYImageCover from Layout in this Version\n********************\n");
                context2.printStackTrace();
                throw new InflateException("该版本需要清除布局文件中的GSYImageCover，please remove GSYImageCover from your layout");
            }
            context2.printStackTrace();
        }
    }

    protected void startButtonLogic() {
        if (this.mVideoAllCallBack != null && this.mCurrentState == 0) {
            Debuger.printfLog("onClickStartIcon");
            this.mVideoAllCallBack.onClickStartIcon(this.mOriginUrl, new Object[]{this.mTitle, this});
        } else if (this.mVideoAllCallBack != null) {
            Debuger.printfLog("onClickStartError");
            this.mVideoAllCallBack.onClickStartError(this.mOriginUrl, new Object[]{this.mTitle, this});
        }
        prepareVideo();
    }

    protected void prepareVideo() {
        startPrepare();
    }

    protected void startPrepare() {
        if (getGSYVideoManager().listener() != null) {
            GSYVideoManager.instance().releaseMediaPlayer();
        }
        if (this.mVideoAllCallBack != null) {
            Debuger.printfLog("onStartPrepared");
            this.mVideoAllCallBack.onStartPrepared(this.mOriginUrl, new Object[]{this.mTitle, this});
        }
        getGSYVideoManager().setListener(this);
        getGSYVideoManager().setPlayTag(this.mPlayTag);
        getGSYVideoManager().setPlayPosition(this.mPlayPosition);
        this.mAudioManager.requestAudioFocus(this.onAudioFocusChangeListener, 3, 2);
        ((Activity) getActivityContext()).getWindow().addFlags(128);
        this.mBackUpPlayingBufferState = -1;
        GSYVideoViewBridge gSYVideoManager = getGSYVideoManager();
        String str = this.mUrl;
        Map map = this.mMapHeadData;
        if (map == null) {
            map = new HashMap();
        }
        gSYVideoManager.prepare(str, map, this.mLooping, this.mSpeed, this.mCache, this.mCachePath, this.mOverrideExtension);
        setStateAndUi(1);
    }

    protected void onLossAudio() {
        new Handler(Looper.getMainLooper()).post(new GSYVideoView$2(this));
    }

    protected void onLossTransientAudio() {
        try {
            onVideoPause();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public boolean setUp(String str, boolean z, String str2) {
        return setUp(str, z, null, str2);
    }

    public boolean setUp(String str, boolean z, File file, Map<String, String> map, String str2) {
        if (setUp(str, z, file, str2) == null) {
            return null;
        }
        str = this.mMapHeadData;
        if (str != null) {
            str.clear();
        } else {
            this.mMapHeadData = new HashMap();
        }
        if (map != null) {
            this.mMapHeadData.putAll(map);
        }
        return true;
    }

    public boolean setUp(String str, boolean z, File file, String str2) {
        return setUp(str, z, file, str2, true);
    }

    protected boolean setUp(String str, boolean z, File file, String str2, boolean z2) {
        this.mCache = z;
        this.mCachePath = file;
        this.mOriginUrl = str;
        if (isCurrentMediaListener() && System.currentTimeMillis() - this.mSaveChangeViewTIme < 2000) {
            return false;
        }
        this.mCurrentState = 0;
        this.mUrl = str;
        this.mTitle = str2;
        if (z2) {
            setStateAndUi(0);
        }
        return true;
    }

    public void onVideoReset() {
        setStateAndUi(0);
    }

    public void onVideoPause() {
        if (this.mCurrentState == 1) {
            this.mPauseBeforePrepared = true;
        }
        try {
            if (getGSYVideoManager() != null && getGSYVideoManager().isPlaying()) {
                setStateAndUi(5);
                this.mCurrentPosition = getGSYVideoManager().getCurrentPosition();
                if (getGSYVideoManager() != null) {
                    getGSYVideoManager().pause();
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void onVideoResume() {
        onVideoResume(true);
    }

    public void onVideoResume(boolean z) {
        this.mPauseBeforePrepared = false;
        if (this.mCurrentState == 5) {
            try {
                if (this.mCurrentPosition > 0 && getGSYVideoManager() != null) {
                    if (z) {
                        getGSYVideoManager().seekTo(this.mCurrentPosition);
                    }
                    getGSYVideoManager().start();
                    setStateAndUi(2);
                    if (!(this.mAudioManager == null || this.mReleaseWhenLossAudio)) {
                        this.mAudioManager.requestAudioFocus(this.onAudioFocusChangeListener, 3, 2);
                    }
                    this.mCurrentPosition = 0;
                }
            } catch (boolean z2) {
                z2.printStackTrace();
            }
        }
    }

    protected void netWorkErrorLogic() {
        long currentPositionWhenPlaying = (long) getCurrentPositionWhenPlaying();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("******* Net State Changed. renew player to connect *******");
        stringBuilder.append(currentPositionWhenPlaying);
        Debuger.printfError(stringBuilder.toString());
        getGSYVideoManager().releaseMediaPlayer();
        postDelayed(new GSYVideoView$3(this, currentPositionWhenPlaying), 500);
    }

    protected void deleteCacheFileWhenError() {
        clearCurrentCache();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Link Or mCache Error, Please Try Again ");
        stringBuilder.append(this.mOriginUrl);
        Debuger.printfError(stringBuilder.toString());
        if (this.mCache) {
            stringBuilder = new StringBuilder();
            stringBuilder.append("mCache Link ");
            stringBuilder.append(this.mUrl);
            Debuger.printfError(stringBuilder.toString());
        }
        this.mUrl = this.mOriginUrl;
    }

    public void onPrepared() {
        if (this.mCurrentState == 1) {
            this.mHadPrepared = true;
            if (this.mVideoAllCallBack != null && isCurrentMediaListener()) {
                Debuger.printfLog("onPrepared");
                this.mVideoAllCallBack.onPrepared(this.mOriginUrl, new Object[]{this.mTitle, this});
            }
            if (this.mStartAfterPrepared) {
                startAfterPrepared();
                return;
            }
            setStateAndUi(5);
            onVideoPause();
        }
    }

    public void onAutoCompletion() {
        setStateAndUi(6);
        this.mSaveChangeViewTIme = 0;
        this.mCurrentPosition = 0;
        if (this.mTextureViewContainer.getChildCount() > 0) {
            this.mTextureViewContainer.removeAllViews();
        }
        if (!this.mIfCurrentIsFullscreen) {
            getGSYVideoManager().setLastListener(null);
        }
        this.mAudioManager.abandonAudioFocus(this.onAudioFocusChangeListener);
        ((Activity) getActivityContext()).getWindow().clearFlags(128);
        releaseNetWorkState();
        if (this.mVideoAllCallBack != null && isCurrentMediaListener()) {
            Debuger.printfLog("onAutoComplete");
            this.mVideoAllCallBack.onAutoComplete(this.mOriginUrl, new Object[]{this.mTitle, this});
        }
    }

    public void onCompletion() {
        setStateAndUi(0);
        this.mSaveChangeViewTIme = 0;
        this.mCurrentPosition = 0;
        if (this.mTextureViewContainer.getChildCount() > 0) {
            this.mTextureViewContainer.removeAllViews();
        }
        if (!this.mIfCurrentIsFullscreen) {
            getGSYVideoManager().setListener(null);
            getGSYVideoManager().setLastListener(null);
        }
        getGSYVideoManager().setCurrentVideoHeight(0);
        getGSYVideoManager().setCurrentVideoWidth(0);
        this.mAudioManager.abandonAudioFocus(this.onAudioFocusChangeListener);
        ((Activity) getActivityContext()).getWindow().clearFlags(128);
        releaseNetWorkState();
        if (this.mVideoAllCallBack != null && isCurrentMediaListener()) {
            Debuger.printfLog("onCompletion");
            this.mVideoAllCallBack.onComplete(this.mOriginUrl, new Object[]{this.mTitle, this});
        }
    }

    public void onSeekComplete() {
        Debuger.printfLog("onSeekComplete");
    }

    public void onError(int i, int i2) {
        if (this.mNetChanged != 0) {
            this.mNetChanged = false;
            netWorkErrorLogic();
            i = this.mVideoAllCallBack;
            if (i != 0) {
                i.onPlayError(this.mOriginUrl, new Object[]{this.mTitle, this});
            }
            return;
        }
        i2 = getDuration();
        long currentPositionWhenPlaying = (long) getCurrentPositionWhenPlaying();
        if (currentPositionWhenPlaying == 0) {
            currentPositionWhenPlaying = this.mCurrentPosition;
        }
        if (i2 <= 1 || r3 <= 1 || r3 <= ((long) (i2 - 5000))) {
            if (!(i == 38 || i == -38)) {
                setStateAndUi(7);
                deleteCacheFileWhenError();
                i = this.mVideoAllCallBack;
                if (i != 0) {
                    i.onPlayError(this.mOriginUrl, new Object[]{this.mTitle, this});
                }
            }
            return;
        }
        onAutoCompletion();
    }

    public void onPlayErrorInfo(int i, String str) {
        Tree tag = Timber.tag("PPlayer");
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("onPlayErrorInfo errorCode:");
        stringBuilder.append(i);
        stringBuilder.append(" errorMsg:");
        stringBuilder.append(str);
        tag.e(stringBuilder.toString(), new Object[0]);
        this.mPlayerErrorInfo = str;
    }

    public void onInfo(int i, int i2) {
        if (i == 701) {
            i = this.mCurrentState;
            this.mBackUpPlayingBufferState = i;
            if (this.mHadPlay && i != 1 && i > 0) {
                setStateAndUi(3);
            }
        } else if (i == 702) {
            i = this.mBackUpPlayingBufferState;
            if (i != -1) {
                if (i == 3) {
                    this.mBackUpPlayingBufferState = 2;
                }
                if (this.mHadPlay != 0) {
                    i = this.mCurrentState;
                    if (i != 1 && i > 0) {
                        setStateAndUi(this.mBackUpPlayingBufferState);
                    }
                }
                this.mBackUpPlayingBufferState = -1;
            }
        } else if (i == getGSYVideoManager().getRotateInfoFlag()) {
            i = this.mTextureView;
            if (i != 0) {
                i.setRotation((float) this.mRotate);
            }
        }
    }

    public void onVideoSizeChanged() {
        int currentVideoWidth = getGSYVideoManager().getCurrentVideoWidth();
        int currentVideoHeight = getGSYVideoManager().getCurrentVideoHeight();
        if (currentVideoWidth != 0 && currentVideoHeight != 0) {
            GSYRenderView gSYRenderView = this.mTextureView;
            if (gSYRenderView != null) {
                gSYRenderView.requestLayout();
            }
        }
    }

    protected void setDisplay(Surface surface) {
        getGSYVideoManager().setDisplay(surface);
    }

    protected void releaseSurface(Surface surface) {
        getGSYVideoManager().releaseSurface(surface);
    }

    public void clearCurrentCache() {
        if (getGSYVideoManager().isCacheFile() && this.mCache) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Play Error ");
            stringBuilder.append(this.mUrl);
            Debuger.printfError(stringBuilder.toString());
            this.mUrl = this.mOriginUrl;
            getGSYVideoManager().clearCache(this.mContext, this.mCachePath, this.mOriginUrl);
        } else if (this.mUrl.contains("127.0.0.1")) {
            getGSYVideoManager().clearCache(getContext(), this.mCachePath, this.mOriginUrl);
        }
    }

    public int getCurrentPositionWhenPlaying() {
        int i = this.mCurrentState;
        int i2 = 0;
        if (i == 2 || i == 5) {
            try {
                i2 = (int) getGSYVideoManager().getCurrentPosition();
            } catch (Exception e) {
                e.printStackTrace();
                return 0;
            }
        }
        if (i2 == 0) {
            long j = this.mCurrentPosition;
            if (j > 0) {
                return (int) j;
            }
        }
        return i2;
    }

    public int getDuration() {
        try {
            return (int) getGSYVideoManager().getDuration();
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

    public void release() {
        this.mSaveChangeViewTIme = 0;
        if (isCurrentMediaListener() && System.currentTimeMillis() - this.mSaveChangeViewTIme > 2000) {
            releaseVideos();
            this.mPlayerErrorInfo = "";
        }
    }

    public void startAfterPrepared() {
        if (!this.mHadPrepared) {
            prepareVideo();
        }
        try {
            if (getGSYVideoManager() != null) {
                getGSYVideoManager().start();
            }
            setStateAndUi(2);
            if (getGSYVideoManager() != null && this.mSeekOnStart > 0) {
                getGSYVideoManager().seekTo(this.mSeekOnStart);
                this.mSeekOnStart = 0;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        addTextureView();
        createNetWorkState();
        listenerNetWorkState();
        this.mHadPlay = true;
        GSYRenderView gSYRenderView = this.mTextureView;
        if (gSYRenderView != null) {
            gSYRenderView.onResume();
        }
        if (this.mPauseBeforePrepared) {
            onVideoPause();
            this.mPauseBeforePrepared = false;
        }
    }

    protected boolean isCurrentMediaListener() {
        return getGSYVideoManager().listener() != null && getGSYVideoManager().listener() == this;
    }

    protected void createNetWorkState() {
        if (this.mNetInfoModule == null) {
            this.mNetInfoModule = new NetInfoModule(getActivityContext().getApplicationContext(), new GSYVideoView$4(this));
            this.mNetSate = this.mNetInfoModule.getCurrentConnectionType();
        }
    }

    protected void listenerNetWorkState() {
        NetInfoModule netInfoModule = this.mNetInfoModule;
        if (netInfoModule != null) {
            netInfoModule.onHostResume();
        }
    }

    protected void unListenerNetWorkState() {
        NetInfoModule netInfoModule = this.mNetInfoModule;
        if (netInfoModule != null) {
            netInfoModule.onHostPause();
        }
    }

    protected void releaseNetWorkState() {
        NetInfoModule netInfoModule = this.mNetInfoModule;
        if (netInfoModule != null) {
            netInfoModule.onHostPause();
            this.mNetInfoModule = null;
        }
    }

    public int getCurrentState() {
        return this.mCurrentState;
    }

    public boolean isInPlayingState() {
        int i = this.mCurrentState;
        return (i < 0 || i == 0 || i == 6 || i == 7) ? false : true;
    }

    public String getPlayTag() {
        return this.mPlayTag;
    }

    public void setPlayTag(String str) {
        this.mPlayTag = str;
    }

    public int getPlayPosition() {
        return this.mPlayPosition;
    }

    public void setPlayPosition(int i) {
        this.mPlayPosition = i;
    }

    public long getNetSpeed() {
        return getGSYVideoManager().getNetSpeed();
    }

    public String getNetSpeedText() {
        return CommonUtil.getTextSpeed(getNetSpeed());
    }

    public long getSeekOnStart() {
        return this.mSeekOnStart;
    }

    public void setSeekOnStart(long j) {
        this.mSeekOnStart = j;
    }

    public int getBuffterPoint() {
        return this.mBufferPoint;
    }

    public boolean isIfCurrentIsFullscreen() {
        return this.mIfCurrentIsFullscreen;
    }

    public void setIfCurrentIsFullscreen(boolean z) {
        this.mIfCurrentIsFullscreen = z;
    }

    public boolean isLooping() {
        return this.mLooping;
    }

    public void setLooping(boolean z) {
        this.mLooping = z;
    }

    public void setVideoAllCallBack(VideoAllCallBack videoAllCallBack) {
        this.mVideoAllCallBack = videoAllCallBack;
    }

    public float getSpeed() {
        return this.mSpeed;
    }

    public void setSpeed(float f) {
        setSpeed(f, false);
    }

    public void setSpeed(float f, boolean z) {
        this.mSpeed = f;
        this.mSoundTouch = z;
        if (getGSYVideoManager() != null) {
            getGSYVideoManager().setSpeed(f, z);
        }
    }

    public void setSpeedPlaying(float f, boolean z) {
        setSpeed(f, z);
        getGSYVideoManager().setSpeedPlaying(f, z);
    }

    public boolean isShowPauseCover() {
        return this.mShowPauseCover;
    }

    public void setShowPauseCover(boolean z) {
        this.mShowPauseCover = z;
    }

    public void seekTo(long j) {
        try {
            if (getGSYVideoManager() != null && j > 0) {
                getGSYVideoManager().seekTo(j);
            }
        } catch (long j2) {
            j2.printStackTrace();
        }
    }

    public boolean isStartAfterPrepared() {
        return this.mStartAfterPrepared;
    }

    public void setStartAfterPrepared(boolean z) {
        this.mStartAfterPrepared = z;
    }

    public boolean isReleaseWhenLossAudio() {
        return this.mReleaseWhenLossAudio;
    }

    public void setReleaseWhenLossAudio(boolean z) {
        this.mReleaseWhenLossAudio = z;
    }

    public Map<String, String> getMapHeadData() {
        return this.mMapHeadData;
    }

    public void setMapHeadData(Map<String, String> map) {
        if (map != null) {
            this.mMapHeadData = map;
        }
    }

    public String getOverrideExtension() {
        return this.mOverrideExtension;
    }

    public void setOverrideExtension(String str) {
        this.mOverrideExtension = str;
    }
}
