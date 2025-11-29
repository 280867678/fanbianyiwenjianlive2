package com.shuyu.gsyvideoplayer.p361k;

import android.graphics.drawable.Drawable;
import android.view.View;
import com.shuyu.gsyvideoplayer.p363m.AbstractC6581c;
import com.shuyu.gsyvideoplayer.p363m.AbstractC6583e;
import com.shuyu.gsyvideoplayer.p363m.AbstractC6586h;
import com.shuyu.gsyvideoplayer.p363m.AbstractC6587i;
import com.shuyu.gsyvideoplayer.p366p.p367b.C6598a;
import com.shuyu.gsyvideoplayer.render.view.GSYVideoGLView;
import com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer;
import com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer;
import java.io.File;
import java.util.Map;

/* renamed from: com.shuyu.gsyvideoplayer.k.a */
/* loaded from: classes.dex */
public class C6573a {
    protected Drawable mBottomProgressDrawable;
    protected Drawable mBottomShowProgressDrawable;

    /* renamed from: mBottomShowProgressThumbDrawable */
    protected Drawable f26042x358eca52;
    protected File mCachePath;
    protected boolean mCacheWithPlay;
    protected Drawable mDialogProgressBarDrawable;
    protected AbstractC6581c mGSYStateUiListener;
    protected AbstractC6583e mGSYVideoProgressListener;
    protected AbstractC6586h mLockClickListener;
    protected Map<String, String> mMapHeadData;
    protected boolean mNeedLockFull;
    protected String mOverrideExtension;
    protected boolean mSounchTouch;
    protected View mThumbImageView;
    protected boolean mThumbPlay;
    protected String mUrl;
    protected AbstractC6587i mVideoAllCallBack;
    protected Drawable mVolumeProgressDrawable;
    protected int mShrinkImageRes = -1;
    protected int mEnlargeImageRes = -1;
    protected int mPlayPosition = -22;
    protected int mDialogProgressHighLightColor = -11;
    protected int mDialogProgressNormalColor = -11;
    protected int mDismissControlTime = 2500;
    protected long mSeekOnStart = -1;
    protected float mSeekRatio = 1.0f;
    protected float mSpeed = 1.0f;
    protected boolean mHideKey = true;
    protected boolean mShowFullAnimation = true;
    protected boolean mAutoFullWithSize = false;
    protected boolean mNeedShowWifiTip = true;
    protected boolean mRotateViewAuto = true;
    protected boolean mLockLand = false;
    protected boolean mLooping = false;
    protected boolean mIsTouchWiget = true;
    protected boolean mIsTouchWigetFull = true;
    protected boolean mShowPauseCover = true;
    protected boolean mRotateWithSystem = true;
    protected boolean mSetUpLazy = false;
    protected boolean mStartAfterPrepared = true;
    protected boolean mReleaseWhenLossAudio = true;
    protected boolean mActionBar = false;
    protected boolean mStatusBar = false;

    /* renamed from: isShowDragProgressTextOnSeekBar */
    protected boolean f26041x802b4167 = false;
    protected String mPlayTag = "";
    protected String mVideoTitle = null;
    private boolean mIsOnlyRotateLand = false;
    protected GSYVideoGLView.AbstractC6607c mEffectFilter = new C6598a();

    public void build(StandardGSYVideoPlayer standardGSYVideoPlayer) {
        int i;
        Drawable drawable;
        Drawable drawable2 = this.mBottomShowProgressDrawable;
        if (drawable2 != null && (drawable = this.f26042x358eca52) != null) {
            standardGSYVideoPlayer.m5016x2008c33a(drawable2, drawable);
        }
        Drawable drawable3 = this.mBottomProgressDrawable;
        if (drawable3 != null) {
            standardGSYVideoPlayer.setBottomProgressBarDrawable(drawable3);
        }
        Drawable drawable4 = this.mVolumeProgressDrawable;
        if (drawable4 != null) {
            standardGSYVideoPlayer.setDialogVolumeProgressBar(drawable4);
        }
        Drawable drawable5 = this.mDialogProgressBarDrawable;
        if (drawable5 != null) {
            standardGSYVideoPlayer.setDialogProgressBar(drawable5);
        }
        int i2 = this.mDialogProgressHighLightColor;
        if (i2 > 0 && (i = this.mDialogProgressNormalColor) > 0) {
            standardGSYVideoPlayer.setDialogProgressColor(i2, i);
        }
        build((GSYBaseVideoPlayer) standardGSYVideoPlayer);
    }

    public void build(GSYBaseVideoPlayer gSYBaseVideoPlayer) {
        gSYBaseVideoPlayer.setPlayTag(this.mPlayTag);
        gSYBaseVideoPlayer.setPlayPosition(this.mPlayPosition);
        gSYBaseVideoPlayer.setThumbPlay(this.mThumbPlay);
        View view = this.mThumbImageView;
        if (view != null) {
            gSYBaseVideoPlayer.setThumbImageView(view);
        }
        gSYBaseVideoPlayer.setNeedLockFull(this.mNeedLockFull);
        AbstractC6586h abstractC6586h = this.mLockClickListener;
        if (abstractC6586h != null) {
            gSYBaseVideoPlayer.setLockClickListener(abstractC6586h);
        }
        gSYBaseVideoPlayer.setDismissControlTime(this.mDismissControlTime);
        long j = this.mSeekOnStart;
        if (j > 0) {
            gSYBaseVideoPlayer.setSeekOnStart(j);
        }
        gSYBaseVideoPlayer.setShowFullAnimation(this.mShowFullAnimation);
        gSYBaseVideoPlayer.setLooping(this.mLooping);
        AbstractC6587i abstractC6587i = this.mVideoAllCallBack;
        if (abstractC6587i != null) {
            gSYBaseVideoPlayer.setVideoAllCallBack(abstractC6587i);
        }
        AbstractC6583e abstractC6583e = this.mGSYVideoProgressListener;
        if (abstractC6583e != null) {
            gSYBaseVideoPlayer.setGSYVideoProgressListener(abstractC6583e);
        }
        AbstractC6581c abstractC6581c = this.mGSYStateUiListener;
        if (abstractC6581c != null) {
            gSYBaseVideoPlayer.setGSYStateUiListener(abstractC6581c);
        }
        gSYBaseVideoPlayer.setOverrideExtension(this.mOverrideExtension);
        gSYBaseVideoPlayer.setAutoFullWithSize(this.mAutoFullWithSize);
        gSYBaseVideoPlayer.setRotateViewAuto(this.mRotateViewAuto);
        gSYBaseVideoPlayer.setOnlyRotateLand(this.mIsOnlyRotateLand);
        gSYBaseVideoPlayer.setLockLand(this.mLockLand);
        gSYBaseVideoPlayer.setSpeed(this.mSpeed, this.mSounchTouch);
        gSYBaseVideoPlayer.setHideKey(this.mHideKey);
        gSYBaseVideoPlayer.setIsTouchWiget(this.mIsTouchWiget);
        gSYBaseVideoPlayer.setIsTouchWigetFull(this.mIsTouchWigetFull);
        gSYBaseVideoPlayer.setNeedShowWifiTip(this.mNeedShowWifiTip);
        gSYBaseVideoPlayer.setEffectFilter(this.mEffectFilter);
        gSYBaseVideoPlayer.setStartAfterPrepared(this.mStartAfterPrepared);
        gSYBaseVideoPlayer.setReleaseWhenLossAudio(this.mReleaseWhenLossAudio);
        gSYBaseVideoPlayer.setFullHideActionBar(this.mActionBar);
        gSYBaseVideoPlayer.m5011x5ae17d2f(this.f26041x802b4167);
        gSYBaseVideoPlayer.setFullHideStatusBar(this.mStatusBar);
        int i = this.mEnlargeImageRes;
        if (i > 0) {
            gSYBaseVideoPlayer.setEnlargeImageRes(i);
        }
        int i2 = this.mShrinkImageRes;
        if (i2 > 0) {
            gSYBaseVideoPlayer.setShrinkImageRes(i2);
        }
        gSYBaseVideoPlayer.setShowPauseCover(this.mShowPauseCover);
        gSYBaseVideoPlayer.setSeekRatio(this.mSeekRatio);
        gSYBaseVideoPlayer.setRotateWithSystem(this.mRotateWithSystem);
        if (this.mSetUpLazy) {
            gSYBaseVideoPlayer.setUpLazy(this.mUrl, this.mCacheWithPlay, this.mCachePath, this.mMapHeadData, this.mVideoTitle);
        } else {
            gSYBaseVideoPlayer.setUp(this.mUrl, this.mCacheWithPlay, this.mCachePath, this.mMapHeadData, this.mVideoTitle);
        }
    }

    public C6573a setAutoFullWithSize(boolean z) {
        this.mAutoFullWithSize = z;
        return this;
    }

    public C6573a setBottomProgressBarDrawable(Drawable drawable) {
        this.mBottomProgressDrawable = drawable;
        return this;
    }

    /* renamed from: setBottomShowProgressBarDrawable */
    public C6573a m5141x2008c33a(Drawable drawable, Drawable drawable2) {
        this.mBottomShowProgressDrawable = drawable;
        this.f26042x358eca52 = drawable2;
        return this;
    }

    public C6573a setCachePath(File file) {
        this.mCachePath = file;
        return this;
    }

    public C6573a setCacheWithPlay(boolean z) {
        this.mCacheWithPlay = z;
        return this;
    }

    public C6573a setDialogProgressBar(Drawable drawable) {
        this.mDialogProgressBarDrawable = drawable;
        return this;
    }

    public C6573a setDialogProgressColor(int i, int i2) {
        this.mDialogProgressHighLightColor = i;
        this.mDialogProgressNormalColor = i2;
        return this;
    }

    public C6573a setDialogVolumeProgressBar(Drawable drawable) {
        this.mVolumeProgressDrawable = drawable;
        return this;
    }

    public C6573a setDismissControlTime(int i) {
        this.mDismissControlTime = i;
        return this;
    }

    public C6573a setEffectFilter(GSYVideoGLView.AbstractC6607c abstractC6607c) {
        this.mEffectFilter = abstractC6607c;
        return this;
    }

    public C6573a setEnlargeImageRes(int i) {
        this.mEnlargeImageRes = i;
        return this;
    }

    public C6573a setFullHideActionBar(boolean z) {
        this.mActionBar = z;
        return this;
    }

    public C6573a setFullHideStatusBar(boolean z) {
        this.mStatusBar = z;
        return this;
    }

    public C6573a setGSYStateUiListener(AbstractC6581c abstractC6581c) {
        this.mGSYStateUiListener = abstractC6581c;
        return this;
    }

    public C6573a setGSYVideoProgressListener(AbstractC6583e abstractC6583e) {
        this.mGSYVideoProgressListener = abstractC6583e;
        return this;
    }

    public C6573a setHideKey(boolean z) {
        this.mHideKey = z;
        return this;
    }

    public C6573a setIsTouchWiget(boolean z) {
        this.mIsTouchWiget = z;
        return this;
    }

    public C6573a setIsTouchWigetFull(boolean z) {
        this.mIsTouchWigetFull = z;
        return this;
    }

    public C6573a setLockClickListener(AbstractC6586h abstractC6586h) {
        this.mLockClickListener = abstractC6586h;
        return this;
    }

    public C6573a setLockLand(boolean z) {
        this.mLockLand = z;
        return this;
    }

    public C6573a setLooping(boolean z) {
        this.mLooping = z;
        return this;
    }

    public C6573a setMapHeadData(Map<String, String> map) {
        this.mMapHeadData = map;
        return this;
    }

    public C6573a setNeedLockFull(boolean z) {
        this.mNeedLockFull = z;
        return this;
    }

    public C6573a setNeedShowWifiTip(boolean z) {
        this.mNeedShowWifiTip = z;
        return this;
    }

    public C6573a setOnlyRotateLand(boolean z) {
        this.mIsOnlyRotateLand = z;
        return this;
    }

    public C6573a setOverrideExtension(String str) {
        this.mOverrideExtension = str;
        return this;
    }

    public C6573a setPlayPosition(int i) {
        this.mPlayPosition = i;
        return this;
    }

    public C6573a setPlayTag(String str) {
        this.mPlayTag = str;
        return this;
    }

    public C6573a setReleaseWhenLossAudio(boolean z) {
        this.mReleaseWhenLossAudio = z;
        return this;
    }

    public C6573a setRotateViewAuto(boolean z) {
        this.mRotateViewAuto = z;
        return this;
    }

    public C6573a setRotateWithSystem(boolean z) {
        this.mRotateWithSystem = z;
        return this;
    }

    public C6573a setSeekOnStart(long j) {
        this.mSeekOnStart = j;
        return this;
    }

    public C6573a setSeekRatio(float f) {
        if (f < 0.0f) {
            return this;
        }
        this.mSeekRatio = f;
        return this;
    }

    @Deprecated
    public C6573a setSetUpLazy(boolean z) {
        this.mSetUpLazy = z;
        return this;
    }

    /* renamed from: setShowDragProgressTextOnSeekBar */
    public C6573a m5140x5ae17d2f(boolean z) {
        this.f26041x802b4167 = z;
        return this;
    }

    public C6573a setShowFullAnimation(boolean z) {
        this.mShowFullAnimation = z;
        return this;
    }

    public C6573a setShowPauseCover(boolean z) {
        this.mShowPauseCover = z;
        return this;
    }

    public C6573a setShrinkImageRes(int i) {
        this.mShrinkImageRes = i;
        return this;
    }

    public C6573a setSoundTouch(boolean z) {
        this.mSounchTouch = z;
        return this;
    }

    public C6573a setSpeed(float f) {
        this.mSpeed = f;
        return this;
    }

    public C6573a setStartAfterPrepared(boolean z) {
        this.mStartAfterPrepared = z;
        return this;
    }

    public C6573a setThumbImageView(View view) {
        this.mThumbImageView = view;
        return this;
    }

    public C6573a setThumbPlay(boolean z) {
        this.mThumbPlay = z;
        return this;
    }

    public C6573a setUrl(String str) {
        this.mUrl = str;
        return this;
    }

    public C6573a setVideoAllCallBack(AbstractC6587i abstractC6587i) {
        this.mVideoAllCallBack = abstractC6587i;
        return this;
    }

    public C6573a setVideoTitle(String str) {
        this.mVideoTitle = str;
        return this;
    }
}
