package com.seven.movie.commonservice.player;

import com.shuyu.gsyvideoplayer.GSYVideoManager;

/* loaded from: classes10.dex */
public class PlayerManager {
    private static PlayerManager instance;
    private boolean isMainLVideoPage = true;

    public static PlayerManager getInstance() {
        if (instance == null) {
            instance = new PlayerManager();
        }
        return instance;
    }

    public void onRelease() {
        GSYVideoManager.releaseAllVideos();
    }

    public void onPause() {
        GSYVideoManager.onPause();
    }

    public void onResume() {
        GSYVideoManager.onResume();
    }

    public boolean isMainLVideoPage() {
        return this.isMainLVideoPage;
    }

    public void setMainLVideoPage(int i) {
        if (i == 1) {
            this.isMainLVideoPage = true;
        } else {
            this.isMainLVideoPage = false;
        }
    }
}
