package com.shuyu.gsyvideoplayer;

import android.text.TextUtils;
import android.util.Log;
import com.shuyu.gsyvideoplayer.player.IPlayerManager;
import com.shuyu.gsyvideoplayer.player.IjkPlayerManager;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes6.dex */
public class MultiVideoManager extends GSYVideoBaseManager {
    public static String TAG = "GSYVideoManager";
    private static Map<String, MultiVideoManager> sMap = new HashMap();

    @Override // com.shuyu.gsyvideoplayer.cache.ICacheManager.ICacheAvailableListener
    public void onFileLoadWrong(int i, String str) {
    }

    public MultiVideoManager() {
        init();
    }

    @Override // com.shuyu.gsyvideoplayer.GSYVideoBaseManager
    protected IPlayerManager getPlayManager() {
        return new IjkPlayerManager();
    }

    public static void releaseAllVideos(String str) {
        if (getCustomManager(str).listener() != null) {
            getCustomManager(str).listener().onCompletion();
        }
        getCustomManager(str).releaseMediaPlayer();
    }

    public void onPause(String str) {
        if (getCustomManager(str).listener() != null) {
            getCustomManager(str).listener().onVideoPause();
        }
    }

    public void onResume(String str) {
        if (getCustomManager(str).listener() != null) {
            getCustomManager(str).listener().onVideoResume();
        }
    }

    public void onResume(String str, boolean z) {
        if (getCustomManager(str).listener() != null) {
            getCustomManager(str).listener().onVideoResume(z);
        }
    }

    public static synchronized Map<String, MultiVideoManager> instance() {
        Map<String, MultiVideoManager> map;
        synchronized (MultiVideoManager.class) {
            map = sMap;
        }
        return map;
    }

    public static synchronized MultiVideoManager getCustomManager(String str) {
        MultiVideoManager multiVideoManager;
        synchronized (MultiVideoManager.class) {
            if (!TextUtils.isEmpty(str)) {
                multiVideoManager = sMap.get(str);
                if (multiVideoManager == null) {
                    multiVideoManager = new MultiVideoManager();
                    sMap.put(str, multiVideoManager);
                }
            } else {
                throw new IllegalStateException("key not be empty");
            }
        }
        return multiVideoManager;
    }

    public static void onPauseAll() {
        if (sMap.size() > 0) {
            for (Map.Entry<String, MultiVideoManager> entry : sMap.entrySet()) {
                entry.getValue().onPause(entry.getKey());
            }
        }
    }

    public static void onResumeAll() {
        if (sMap.size() > 0) {
            for (Map.Entry<String, MultiVideoManager> entry : sMap.entrySet()) {
                entry.getValue().onResume(entry.getKey());
            }
        }
    }

    public static void onResumeAll(boolean z) {
        if (sMap.size() > 0) {
            for (Map.Entry<String, MultiVideoManager> entry : sMap.entrySet()) {
                entry.getValue().onResume(entry.getKey(), z);
            }
        }
    }

    public static void clearAllVideo() {
        if (sMap.size() > 0) {
            for (Map.Entry<String, MultiVideoManager> entry : sMap.entrySet()) {
                releaseAllVideos(entry.getKey());
            }
        }
        sMap.clear();
    }

    public static void clearAllVideoForKey(String str) {
        Log.i("HHH", "clearAllVideoForKey keyId:" + str);
        if (sMap.size() > 0) {
            Iterator<String> it2 = sMap.keySet().iterator();
            while (it2.hasNext()) {
                String next = it2.next();
                if (next.startsWith(str)) {
                    releaseAllVideos(next);
                    it2.remove();
                }
            }
        }
    }

    public static void removeManager(String str) {
        sMap.remove(str);
    }
}
