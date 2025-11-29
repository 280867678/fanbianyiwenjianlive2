package com.shuyu.gsyvideoplayer;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.shuyu.gsyvideoplayer.listener.GSYMediaPlayerListener;
import com.shuyu.gsyvideoplayer.utils.CommonUtil;
import com.shuyu.gsyvideoplayer.video.base.GSYVideoPlayer;
import timber.log.Timber;

/* loaded from: classes6.dex */
public class GSYVideoManager extends GSYVideoBaseManager {
    public static String TAG = "GSYVideoManager";
    @SuppressLint({"StaticFieldLeak"})
    private static GSYVideoManager videoManager;
    public static final int SMALL_ID = C6069R.C6073id.small_id;
    public static final int FULLSCREEN_ID = C6069R.C6073id.full_id;

    private GSYVideoManager() {
        init();
    }

    public static synchronized GSYVideoManager instance() {
        GSYVideoManager gSYVideoManager;
        synchronized (GSYVideoManager.class) {
            if (videoManager == null) {
                videoManager = new GSYVideoManager();
            }
            gSYVideoManager = videoManager;
        }
        return gSYVideoManager;
    }

    public static synchronized GSYVideoManager tmpInstance(GSYMediaPlayerListener gSYMediaPlayerListener) {
        GSYVideoManager gSYVideoManager;
        synchronized (GSYVideoManager.class) {
            gSYVideoManager = new GSYVideoManager();
            gSYVideoManager.bufferPoint = videoManager.bufferPoint;
            gSYVideoManager.optionModelList = videoManager.optionModelList;
            gSYVideoManager.playTag = videoManager.playTag;
            gSYVideoManager.currentVideoWidth = videoManager.currentVideoWidth;
            gSYVideoManager.currentVideoHeight = videoManager.currentVideoHeight;
            gSYVideoManager.context = videoManager.context;
            gSYVideoManager.lastState = videoManager.lastState;
            gSYVideoManager.playPosition = videoManager.playPosition;
            gSYVideoManager.timeOut = videoManager.timeOut;
            gSYVideoManager.needMute = videoManager.needMute;
            gSYVideoManager.needTimeOutOther = videoManager.needTimeOutOther;
            gSYVideoManager.setListener(gSYMediaPlayerListener);
        }
        return gSYVideoManager;
    }

    public static synchronized void changeManager(GSYVideoManager gSYVideoManager) {
        synchronized (GSYVideoManager.class) {
            videoManager = gSYVideoManager;
        }
    }

    public static boolean backFromWindowFull(Context context) {
        if (((ViewGroup) CommonUtil.scanForActivity(context).findViewById(16908290)).findViewById(FULLSCREEN_ID) == null) {
            return false;
        }
        CommonUtil.hideNavKey(context);
        if (instance().lastListener() == null) {
            return true;
        }
        instance().lastListener().onBackFullscreen();
        return true;
    }

    public static void releaseAllVideos() {
        if (instance().listener() != null) {
            instance().listener().onCompletion();
        }
        instance().releaseMediaPlayer();
    }

    public static void onPause() {
        if (instance().listener() != null) {
            instance().listener().onVideoPause();
        }
    }

    public static void onResume() {
        if (instance().listener() != null) {
            instance().listener().onVideoResume();
        }
    }

    public static void onResume(boolean z) {
        if (instance().listener() != null) {
            instance().listener().onVideoResume(z);
        }
    }

    public static boolean isFullState(Activity activity) {
        View findViewById = ((ViewGroup) CommonUtil.scanForActivity(activity).findViewById(16908290)).findViewById(FULLSCREEN_ID);
        return (findViewById != null ? (GSYVideoPlayer) findViewById : null) != null;
    }

    @Override // com.shuyu.gsyvideoplayer.cache.ICacheManager.ICacheAvailableListener
    public void onFileLoadWrong(int i, String str) {
        this.playerErrorInfo = "n:" + i;
        Timber.Tree tag = Timber.tag("BBB");
        tag.mo18i("onFileLoadWrong:" + i + ",errorMsg:" + str, new Object[0]);
        if (instance().listener() != null) {
            instance().listener().onPlayErrorInfo(i, str);
        }
    }
}
