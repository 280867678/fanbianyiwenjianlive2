package com.danikula.videocache.file.strategy;

public class U2gT4gStrategy extends BaseFileStrategy implements FileStrategy {
    public U2gT4gStrategy(VideoCacheStorage videoCacheStorage, VideoInfo videoInfo) {
        super(videoCacheStorage, videoInfo);
    }

    protected void initStrategy() {
        this.playCache = StorageCacheManager.MEM_UNIT_200_M;
        this.localCache = StorageCacheManager.MEM_UNIT_300_M;
    }
}
