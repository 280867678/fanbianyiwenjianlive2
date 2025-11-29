package com.danikula.videocache.file.strategy;

public class More10gStrategy extends BaseFileStrategy implements FileStrategy {
    public More10gStrategy(VideoCacheStorage videoCacheStorage, VideoInfo videoInfo) {
        super(videoCacheStorage, videoInfo);
    }

    protected void initStrategy() {
        this.playCache = StorageCacheManager.MEM_UNIT_500_M;
        this.localCache = 1073741824;
    }
}
