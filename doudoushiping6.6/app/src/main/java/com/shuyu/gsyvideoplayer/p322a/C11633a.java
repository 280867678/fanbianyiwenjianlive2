package com.shuyu.gsyvideoplayer.p322a;

import android.graphics.drawable.Drawable;
import android.view.View;
import com.shuyu.gsyvideoplayer.p324c.AbstractC11647d;
import com.shuyu.gsyvideoplayer.p324c.AbstractC11650g;
import com.shuyu.gsyvideoplayer.p324c.AbstractC11651h;
import com.shuyu.gsyvideoplayer.render.p328a.C11700q;
import com.shuyu.gsyvideoplayer.render.view.GSYVideoGLView;
import com.shuyu.gsyvideoplayer.video.StandardGSYVideoPlayer;
import com.shuyu.gsyvideoplayer.video.base.GSYBaseVideoPlayer;
import java.io.File;
import java.util.Map;

/* renamed from: com.shuyu.gsyvideoplayer.a.a */
/* loaded from: classes4.dex */
public class C11633a {
    protected Drawable mBottomProgressDrawable;
    protected Drawable mBottomShowProgressDrawable;
    protected Drawable mBottomShowProgressThumbDrawable;
    protected File mCachePath;
    protected boolean mCacheWithPlay;
    protected Drawable mDialogProgressBarDrawable;
    protected AbstractC11647d mGSYVideoProgressListener;
    protected AbstractC11650g mLockClickListener;
    protected Map<String, String> mMapHeadData;
    protected boolean mNeedLockFull;
    protected boolean mSounchTouch;
    protected View mThumbImageView;
    protected boolean mThumbPlay;
    protected String mUrl;
    protected AbstractC11651h mVideoAllCallBack;
    protected Drawable mVolumeProgressDrawable;
    protected int mShrinkImageRes = -1;
    protected int mEnlargeImageRes = -1;
    protected int mPlayPosition = -22;
    protected int mDialogProgressHighLightColor = -11;
    protected int mDialogProgressNormalColor = -11;
    protected int mDismissControlTime = 2500;
    protected long mSeekOnStart = -1;
    protected float mSeekRatio = 15.0f;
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
    protected String mPlayTag = "";
    protected String mVideoTitle = null;
    protected GSYVideoGLView.AbstractC11717a mEffectFilter = new C11700q();

    public C11633a setAutoFullWithSize(boolean z) {
        this.mAutoFullWithSize = z;
        return this;
    }

    public C11633a setShowFullAnimation(boolean z) {
        this.mShowFullAnimation = z;
        return this;
    }

    public C11633a setLooping(boolean z) {
        this.mLooping = z;
        return this;
    }

    public C11633a setVideoAllCallBack(AbstractC11651h hVar) {
        this.mVideoAllCallBack = hVar;
        return this;
    }

    public C11633a setRotateViewAuto(boolean z) {
        this.mRotateViewAuto = z;
        return this;
    }

    public C11633a setLockLand(boolean z) {
        this.mLockLand = z;
        return this;
    }

    public C11633a setSpeed(float f) {
        this.mSpeed = f;
        return this;
    }

    public C11633a setSoundTouch(boolean z) {
        this.mSounchTouch = z;
        return this;
    }

    public C11633a setHideKey(boolean z) {
        this.mHideKey = z;
        return this;
    }

    public C11633a setIsTouchWiget(boolean z) {
        this.mIsTouchWiget = z;
        return this;
    }

    public C11633a setIsTouchWigetFull(boolean z) {
        this.mIsTouchWigetFull = z;
        return this;
    }

    public C11633a setNeedShowWifiTip(boolean z) {
        this.mNeedShowWifiTip = z;
        return this;
    }

    public C11633a setEnlargeImageRes(int i) {
        this.mEnlargeImageRes = i;
        return this;
    }

    public C11633a setShrinkImageRes(int i) {
        this.mShrinkImageRes = i;
        return this;
    }

    public C11633a setShowPauseCover(boolean z) {
        this.mShowPauseCover = z;
        return this;
    }

    public C11633a setSeekRatio(float f) {
        if (f < 0.0f) {
            return this;
        }
        this.mSeekRatio = f;
        return this;
    }

    public C11633a setRotateWithSystem(boolean z) {
        this.mRotateWithSystem = z;
        return this;
    }

    public C11633a setPlayTag(String str) {
        this.mPlayTag = str;
        return this;
    }

    public C11633a setPlayPosition(int i) {
        this.mPlayPosition = i;
        return this;
    }

    public C11633a setSeekOnStart(long j) {
        this.mSeekOnStart = j;
        return this;
    }

    public C11633a setUrl(String str) {
        this.mUrl = str;
        return this;
    }

    public C11633a setVideoTitle(String str) {
        this.mVideoTitle = str;
        return this;
    }

    public C11633a setVideoTitle(String str, boolean z) {
        this.mVideoTitle = str;
        return this;
    }

    public C11633a setCacheWithPlay(boolean z) {
        this.mCacheWithPlay = z;
        return this;
    }

    public C11633a setStartAfterPrepared(boolean z) {
        this.mStartAfterPrepared = z;
        return this;
    }

    public C11633a setReleaseWhenLossAudio(boolean z) {
        this.mReleaseWhenLossAudio = z;
        return this;
    }

    public C11633a setCachePath(File file) {
        this.mCachePath = file;
        return this;
    }

    public C11633a setMapHeadData(Map<String, String> map) {
        this.mMapHeadData = map;
        return this;
    }

    public C11633a setGSYVideoProgressListener(AbstractC11647d dVar) {
        this.mGSYVideoProgressListener = dVar;
        return this;
    }

    public C11633a setThumbImageView(View view) {
        this.mThumbImageView = view;
        return this;
    }

    public C11633a setBottomShowProgressBarDrawable(Drawable drawable, Drawable drawable2) {
        this.mBottomShowProgressDrawable = drawable;
        this.mBottomShowProgressThumbDrawable = drawable2;
        return this;
    }

    public C11633a setBottomProgressBarDrawable(Drawable drawable) {
        this.mBottomProgressDrawable = drawable;
        return this;
    }

    public C11633a setDialogVolumeProgressBar(Drawable drawable) {
        this.mVolumeProgressDrawable = drawable;
        return this;
    }

    public C11633a setDialogProgressBar(Drawable drawable) {
        this.mDialogProgressBarDrawable = drawable;
        return this;
    }

    public C11633a setDialogProgressColor(int i, int i2) {
        this.mDialogProgressHighLightColor = i;
        this.mDialogProgressNormalColor = i2;
        return this;
    }

    public C11633a setThumbPlay(boolean z) {
        this.mThumbPlay = z;
        return this;
    }

    public C11633a setNeedLockFull(boolean z) {
        this.mNeedLockFull = z;
        return this;
    }

    public C11633a setLockClickListener(AbstractC11650g gVar) {
        this.mLockClickListener = gVar;
        return this;
    }

    public C11633a setDismissControlTime(int i) {
        this.mDismissControlTime = i;
        return this;
    }

    public C11633a setEffectFilter(GSYVideoGLView.AbstractC11717a aVar) {
        this.mEffectFilter = aVar;
        return this;
    }

    public C11633a setSetUpLazy(boolean z) {
        this.mSetUpLazy = z;
        return this;
    }

    public C11633a setFullHideActionBar(boolean z) {
        this.mActionBar = z;
        return this;
    }

    public C11633a setFullHideStatusBar(boolean z) {
        this.mStatusBar = z;
        return this;
    }

    public void build(StandardGSYVideoPlayer standardGSYVideoPlayer) {
        int i;
        Drawable drawable;
        Drawable drawable2 = this.mBottomShowProgressDrawable;
        if (!(drawable2 == null || (drawable = this.mBottomShowProgressThumbDrawable) == null)) {
            standardGSYVideoPlayer.setBottomShowProgressBarDrawable(drawable2, drawable);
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
        AbstractC11650g gVar = this.mLockClickListener;
        if (gVar != null) {
            gSYBaseVideoPlayer.setLockClickListener(gVar);
        }
        gSYBaseVideoPlayer.setDismissControlTime(this.mDismissControlTime);
        long j = this.mSeekOnStart;
        if (j > 0) {
            gSYBaseVideoPlayer.setSeekOnStart(j);
        }
        gSYBaseVideoPlayer.setShowFullAnimation(this.mShowFullAnimation);
        gSYBaseVideoPlayer.setLooping(this.mLooping);
        AbstractC11651h hVar = this.mVideoAllCallBack;
        if (hVar != null) {
            gSYBaseVideoPlayer.setVideoAllCallBack(hVar);
        }
        AbstractC11647d dVar = this.mGSYVideoProgressListener;
        if (dVar != null) {
            gSYBaseVideoPlayer.setGSYVideoProgressListener(dVar);
        }
        gSYBaseVideoPlayer.setAutoFullWithSize(this.mAutoFullWithSize);
        gSYBaseVideoPlayer.setRotateViewAuto(this.mRotateViewAuto);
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
}
