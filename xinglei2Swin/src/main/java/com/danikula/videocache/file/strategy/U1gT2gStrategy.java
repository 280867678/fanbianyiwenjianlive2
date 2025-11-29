package com.danikula.videocache.file.strategy;

public class U1gT2gStrategy extends BaseFileStrategy implements FileStrategy {
    public U1gT2gStrategy(VideoCacheStorage videoCacheStorage, VideoInfo videoInfo) {
        super(videoCacheStorage, videoInfo);
    }

    protected void initStrategy() {
        this.playCache = StorageCacheManager.MEM_UNIT_200_M;
        this.localCache = 0;
    }
}
