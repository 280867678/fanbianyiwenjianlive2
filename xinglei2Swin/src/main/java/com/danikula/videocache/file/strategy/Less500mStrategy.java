package com.danikula.videocache.file.strategy;

public class Less500mStrategy extends BaseFileStrategy implements FileStrategy {
    public void runningCacheTs(String str) {
    }

    public Less500mStrategy(VideoCacheStorage videoCacheStorage, VideoInfo videoInfo) {
        super(videoCacheStorage, videoInfo);
    }

    protected void initStrategy() {
        this.playCache = 0;
        this.localCache = 0;
    }

    public void doPrepared() {
        this.videoCacheStorage.deleteAllCache();
    }
}
