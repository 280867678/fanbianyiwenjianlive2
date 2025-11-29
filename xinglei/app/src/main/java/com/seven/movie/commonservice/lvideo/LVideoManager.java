package com.seven.movie.commonservice.lvideo;

/* loaded from: classes10.dex */
public class LVideoManager {
    private static LVideoManager instance;
    private boolean isFullScreenPlay;

    public static LVideoManager getInstance() {
        if (instance == null) {
            instance = new LVideoManager();
        }
        return instance;
    }

    public static void setInstance(LVideoManager lVideoManager) {
        instance = lVideoManager;
    }

    public boolean isFullScreenPlay() {
        return this.isFullScreenPlay;
    }

    public void setFullScreenPlay(boolean z) {
        this.isFullScreenPlay = z;
    }
}
