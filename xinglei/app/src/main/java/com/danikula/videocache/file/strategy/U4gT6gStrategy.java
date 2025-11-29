package com.danikula.videocache.file.strategy;

/* loaded from: classes7.dex */
public class U4gT6gStrategy extends BaseFileStrategy implements FileStrategy {
    public U4gT6gStrategy(VideoCacheStorage videoCacheStorage, VideoInfo videoInfo) {
        super(videoCacheStorage, videoInfo);
    }

    @Override // com.danikula.videocache.file.strategy.BaseFileStrategy
    protected void initStrategy() {
        this.playCache = StorageCacheManager.MEM_UNIT_200_M;
        this.localCache = StorageCacheManager.MEM_UNIT_300_M;
    }
}
