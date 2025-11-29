package com.danikula.videocache.file.strategy;

public class U8gT10gStrategy extends BaseFileStrategy implements FileStrategy {
    public U8gT10gStrategy(VideoCacheStorage videoCacheStorage, VideoInfo videoInfo) {
        super(videoCacheStorage, videoInfo);
    }

    protected void initStrategy() {
        this.playCache = StorageCacheManager.MEM_UNIT_500_M;
        this.localCache = 734003200;
    }
}
