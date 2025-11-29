package com.danikula.videocache.file.strategy;

/* loaded from: classes7.dex */
public class U6gT8gStrategy extends BaseFileStrategy implements FileStrategy {
    public U6gT8gStrategy(VideoCacheStorage videoCacheStorage, VideoInfo videoInfo) {
        super(videoCacheStorage, videoInfo);
    }

    @Override // com.danikula.videocache.file.strategy.BaseFileStrategy
    protected void initStrategy() {
        this.playCache = StorageCacheManager.MEM_UNIT_500_M;
        this.localCache = StorageCacheManager.MEM_UNIT_500_M;
    }
}
