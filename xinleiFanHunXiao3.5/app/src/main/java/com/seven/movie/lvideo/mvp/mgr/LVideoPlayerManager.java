package com.seven.movie.lvideo.mvp.mgr;

import android.content.Context;
import com.seven.movie.commonservice.content.bean.LVideoAddr;
import com.seven.movie.commonservice.svideo.bean.ShortAuthorRep;
import com.seven.movie.lvideo.mvp.view.LVideoView;
import java.util.HashMap;
import timber.log.Timber;

/* loaded from: classes14.dex */
public class LVideoPlayerManager {
    public static boolean SHOW_FULL = true;
    private static LVideoPlayerManager instance;
    private LVideoView mLVideoView;
    private HashMap<Integer, LVideoAddr> mVideoAddrMap = new HashMap<>();
    private HashMap<Integer, ShortAuthorRep> mShortAuthorMap = new HashMap<>();

    public static LVideoPlayerManager getInstance() {
        if (instance == null) {
            instance = new LVideoPlayerManager();
        }
        return instance;
    }

    public LVideoView createLVideoView(Context context) {
        if (this.mLVideoView != null) {
            onRelease();
        }
        this.mLVideoView = new LVideoView(context);
        this.mLVideoView.setHasLoadingAnimation(false);
        return this.mLVideoView;
    }

    public void attLVideoView(LVideoView lVideoView) {
        if (lVideoView != null) {
            this.mLVideoView = lVideoView;
        }
    }

    public boolean hasPlayerCreate() {
        return this.mLVideoView == null;
    }

    public void onPause() {
        Timber.tag("LLL").mo18i("LVideoPlayerManager onPause", new Object[0]);
        LVideoView lVideoView = this.mLVideoView;
        if (lVideoView != null && lVideoView.getCurrentState() != 6) {
            this.mLVideoView.onVideoPause();
        }
    }

    public void onResume() {
        Timber.tag("LLL").mo18i("LVideoPlayerManager onResume", new Object[0]);
        LVideoView lVideoView = this.mLVideoView;
        if (lVideoView != null) {
            lVideoView.onVideoResume(false);
        }
    }

    public void onRelease() {
        Timber.tag("LLL").mo18i("LVideoPlayerManager onRelease", new Object[0]);
        LVideoView lVideoView = this.mLVideoView;
        if (lVideoView != null) {
            lVideoView.setLoopPlay(false);
            this.mLVideoView.onVideoReset();
            this.mLVideoView.release();
            this.mLVideoView = null;
        }
    }

    public void putVideoAdr(Integer num, LVideoAddr lVideoAddr) {
        if (num.intValue() >= 0 && lVideoAddr != null) {
            this.mVideoAddrMap.put(num, lVideoAddr);
        }
    }

    public boolean hasVideoAdr(Integer num) {
        if (num.intValue() < 0) {
            return false;
        }
        return this.mVideoAddrMap.containsKey(num);
    }

    public LVideoAddr getVideoAdr(Integer num) {
        if (num.intValue() >= 0 && hasVideoAdr(num)) {
            return this.mVideoAddrMap.get(num);
        }
        return null;
    }

    public void setIsLike(int i, int i2) {
        LVideoAddr videoAdr = getVideoAdr(Integer.valueOf(i));
        if (videoAdr != null) {
            videoAdr.setIsLike(i2);
        }
    }

    public void setLikeCount(int i, int i2) {
        LVideoAddr videoAdr = getVideoAdr(Integer.valueOf(i));
        if (videoAdr != null) {
            videoAdr.setLikeCount(i2);
        }
    }

    public void setCommentCount(int i, int i2) {
        LVideoAddr videoAdr = getVideoAdr(Integer.valueOf(i));
        if (videoAdr != null) {
            videoAdr.setCommentCount(i2);
        }
    }

    public void putShortAuthor(ShortAuthorRep shortAuthorRep) {
        if (shortAuthorRep != null) {
            this.mShortAuthorMap.put(Integer.valueOf(shortAuthorRep.getUpUid()), shortAuthorRep);
        }
    }

    public ShortAuthorRep getShortAuthor(int i) {
        if (this.mShortAuthorMap.containsKey(Integer.valueOf(i))) {
            return this.mShortAuthorMap.get(Integer.valueOf(i));
        }
        return null;
    }

    public void clearVideoAdr() {
        this.mVideoAddrMap.clear();
        this.mShortAuthorMap.clear();
        onRelease();
    }
}
