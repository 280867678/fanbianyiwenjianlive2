package com.danikula.videocache.file.strategy;

public class U6gT8gStrategy extends BaseFileStrategy implements FileStrategy {
    public U6gT8gStrategy(VideoCacheStorage videoCacheStorage, VideoInfo videoInfo) {
        super(videoCacheStorage, videoInfo);
    }

    protected void initStrategy() {
        this.playCache = StorageCacheManager.MEM_UNIT_500_M;
        this.localCache = StorageCacheManager.MEM_UNIT_500_M;
    }
}
