package com.danikula.videocache.file.strategy;

/* loaded from: classes7.dex */
public class U500mT1gStrategy extends BaseFileStrategy implements FileStrategy {
    public U500mT1gStrategy(VideoCacheStorage videoCacheStorage, VideoInfo videoInfo) {
        super(videoCacheStorage, videoInfo);
    }

    @Override // com.danikula.videocache.file.strategy.BaseFileStrategy
    protected void initStrategy() {
        this.playCache = StorageCacheManager.MEM_UNIT_100_M;
        this.localCache = 0L;
    }
}
