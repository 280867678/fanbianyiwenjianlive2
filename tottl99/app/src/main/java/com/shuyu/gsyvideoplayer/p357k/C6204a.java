package com.shuyu.gsyvideoplayer.p357k;

import android.graphics.drawable.Drawable;
import android.view.View;
import com.shuyu.gsyvideoplayer.p359m.AbstractC6212c;
import com.shuyu.gsyvideoplayer.p359m.AbstractC6214e;
import com.shuyu.gsyvideoplayer.p359m.AbstractC6217h;
import com.shuyu.gsyvideoplayer.p359m.AbstractC6218i;
import com.shuyu.gsyvideoplayer.p362p.p363b.C6229a;
import com.shuyu.gsyvideoplayer.render.view.GSYVideoGLView;
import com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer;
import com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer;
import java.io.File;
import java.util.Map;

/* renamed from: com.shuyu.gsyvideoplayer.k.a */
/* loaded from: classes.dex */
public class C6204a {
    protected Drawable mBottomProgressDrawable;
    protected Drawable mBottomShowProgressDrawable;

    /* renamed from: mBottomShowProgressThumbDrawable */
    protected Drawable f30273x358eca52;
    protected File mCachePath;
    protected boolean mCacheWithPlay;
    protected Drawable mDialogProgressBarDrawable;
    protected AbstractC6212c mGSYStateUiListener;
    protected AbstractC6214e mGSYVideoProgressListener;
    protected AbstractC6217h mLockClickListener;
    protected Map<String, String> mMapHeadData;
    protected boolean mNeedLockFull;
    protected String mOverrideExtension;
    protected boolean mSounchTouch;
    protected View mThumbImageView;
    protected boolean mThumbPlay;
    protected String mUrl;
    protected AbstractC6218i mVideoAllCallBack;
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
    protected boolean f30272x802b4167 = false;
    protected String mPlayTag = "";
    protected String mVideoTitle = null;
    private boolean mIsOnlyRotateLand = false;
    protected GSYVideoGLView.AbstractC6238c mEffectFilter = new C6229a();

    public void build(StandardGSYVideoPlayer standardGSYVideoPlayer) {
        int i;
        Drawable drawable;
        Drawable drawable2 = this.mBottomShowProgressDrawable;
        if (drawable2 != null && (drawable = this.f30273x358eca52) != null) {
            standardGSYVideoPlayer.m32913x2008c33a(drawable2, drawable);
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
        AbstractC6217h abstractC6217h = this.mLockClickListener;
        if (abstractC6217h != null) {
            gSYBaseVideoPlayer.setLockClickListener(abstractC6217h);
        }
        gSYBaseVideoPlayer.setDismissControlTime(this.mDismissControlTime);
        long j = this.mSeekOnStart;
        if (j > 0) {
            gSYBaseVideoPlayer.setSeekOnStart(j);
        }
        gSYBaseVideoPlayer.setShowFullAnimation(this.mShowFullAnimation);
        gSYBaseVideoPlayer.setLooping(this.mLooping);
        AbstractC6218i abstractC6218i = this.mVideoAllCallBack;
        if (abstractC6218i != null) {
            gSYBaseVideoPlayer.setVideoAllCallBack(abstractC6218i);
        }
        AbstractC6214e abstractC6214e = this.mGSYVideoProgressListener;
        if (abstractC6214e != null) {
            gSYBaseVideoPlayer.setGSYVideoProgressListener(abstractC6214e);
        }
        AbstractC6212c abstractC6212c = this.mGSYStateUiListener;
        if (abstractC6212c != null) {
            gSYBaseVideoPlayer.setGSYStateUiListener(abstractC6212c);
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
        gSYBaseVideoPlayer.m32908x5ae17d2f(this.f30272x802b4167);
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

    public C6204a setAutoFullWithSize(boolean z) {
        this.mAutoFullWithSize = z;
        return this;
    }

    public C6204a setBottomProgressBarDrawable(Drawable drawable) {
        this.mBottomProgressDrawable = drawable;
        return this;
    }

    /* renamed from: setBottomShowProgressBarDrawable */
    public C6204a m32922x2008c33a(Drawable drawable, Drawable drawable2) {
        this.mBottomShowProgressDrawable = drawable;
        this.f30273x358eca52 = drawable2;
        return this;
    }

    public C6204a setCachePath(File file) {
        this.mCachePath = file;
        return this;
    }

    public C6204a setCacheWithPlay(boolean z) {
        this.mCacheWithPlay = z;
        return this;
    }

    public C6204a setDialogProgressBar(Drawable drawable) {
        this.mDialogProgressBarDrawable = drawable;
        return this;
    }

    public C6204a setDialogProgressColor(int i, int i2) {
        this.mDialogProgressHighLightColor = i;
        this.mDialogProgressNormalColor = i2;
        return this;
    }

    public C6204a setDialogVolumeProgressBar(Drawable drawable) {
        this.mVolumeProgressDrawable = drawable;
        return this;
    }

    public C6204a setDismissControlTime(int i) {
        this.mDismissControlTime = i;
        return this;
    }

    public C6204a setEffectFilter(GSYVideoGLView.AbstractC6238c abstractC6238c) {
        this.mEffectFilter = abstractC6238c;
        return this;
    }

    public C6204a setEnlargeImageRes(int i) {
        this.mEnlargeImageRes = i;
        return this;
    }

    public C6204a setFullHideActionBar(boolean z) {
        this.mActionBar = z;
        return this;
    }

    public C6204a setFullHideStatusBar(boolean z) {
        this.mStatusBar = z;
        return this;
    }

    public C6204a setGSYStateUiListener(AbstractC6212c abstractC6212c) {
        this.mGSYStateUiListener = abstractC6212c;
        return this;
    }

    public C6204a setGSYVideoProgressListener(AbstractC6214e abstractC6214e) {
        this.mGSYVideoProgressListener = abstractC6214e;
        return this;
    }

    public C6204a setHideKey(boolean z) {
        this.mHideKey = z;
        return this;
    }

    public C6204a setIsTouchWiget(boolean z) {
        this.mIsTouchWiget = z;
        return this;
    }

    public C6204a setIsTouchWigetFull(boolean z) {
        this.mIsTouchWigetFull = z;
        return this;
    }

    public C6204a setLockClickListener(AbstractC6217h abstractC6217h) {
        this.mLockClickListener = abstractC6217h;
        return this;
    }

    public C6204a setLockLand(boolean z) {
        this.mLockLand = z;
        return this;
    }

    public C6204a setLooping(boolean z) {
        this.mLooping = z;
        return this;
    }

    public C6204a setMapHeadData(Map<String, String> map) {
        this.mMapHeadData = map;
        return this;
    }

    public C6204a setNeedLockFull(boolean z) {
        this.mNeedLockFull = z;
        return this;
    }

    public C6204a setNeedShowWifiTip(boolean z) {
        this.mNeedShowWifiTip = z;
        return this;
    }

    public C6204a setOnlyRotateLand(boolean z) {
        this.mIsOnlyRotateLand = z;
        return this;
    }

    public C6204a setOverrideExtension(String str) {
        this.mOverrideExtension = str;
        return this;
    }

    public C6204a setPlayPosition(int i) {
        this.mPlayPosition = i;
        return this;
    }

    public C6204a setPlayTag(String str) {
        this.mPlayTag = str;
        return this;
    }

    public C6204a setReleaseWhenLossAudio(boolean z) {
        this.mReleaseWhenLossAudio = z;
        return this;
    }

    public C6204a setRotateViewAuto(boolean z) {
        this.mRotateViewAuto = z;
        return this;
    }

    public C6204a setRotateWithSystem(boolean z) {
        this.mRotateWithSystem = z;
        return this;
    }

    public C6204a setSeekOnStart(long j) {
        this.mSeekOnStart = j;
        return this;
    }

    public C6204a setSeekRatio(float f) {
        if (f < 0.0f) {
            return this;
        }
        this.mSeekRatio = f;
        return this;
    }

    @Deprecated
    public C6204a setSetUpLazy(boolean z) {
        this.mSetUpLazy = z;
        return this;
    }

    /* renamed from: setShowDragProgressTextOnSeekBar */
    public C6204a m32921x5ae17d2f(boolean z) {
        this.f30272x802b4167 = z;
        return this;
    }

    public C6204a setShowFullAnimation(boolean z) {
        this.mShowFullAnimation = z;
        return this;
    }

    public C6204a setShowPauseCover(boolean z) {
        this.mShowPauseCover = z;
        return this;
    }

    public C6204a setShrinkImageRes(int i) {
        this.mShrinkImageRes = i;
        return this;
    }

    public C6204a setSoundTouch(boolean z) {
        this.mSounchTouch = z;
        return this;
    }

    public C6204a setSpeed(float f) {
        this.mSpeed = f;
        return this;
    }

    public C6204a setStartAfterPrepared(boolean z) {
        this.mStartAfterPrepared = z;
        return this;
    }

    public C6204a setThumbImageView(View view) {
        this.mThumbImageView = view;
        return this;
    }

    public C6204a setThumbPlay(boolean z) {
        this.mThumbPlay = z;
        return this;
    }

    public C6204a setUrl(String str) {
        this.mUrl = str;
        return this;
    }

    public C6204a setVideoAllCallBack(AbstractC6218i abstractC6218i) {
        this.mVideoAllCallBack = abstractC6218i;
        return this;
    }

    public C6204a setVideoTitle(String str) {
        this.mVideoTitle = str;
        return this;
    }
}
