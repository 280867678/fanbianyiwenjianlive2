package com.danikula.videocache.file.strategy;

/* loaded from: classes7.dex */
public class U1gT2gStrategy extends BaseFileStrategy implements FileStrategy {
    public U1gT2gStrategy(VideoCacheStorage videoCacheStorage, VideoInfo videoInfo) {
        super(videoCacheStorage, videoInfo);
    }

    @Override // com.danikula.videocache.file.strategy.BaseFileStrategy
    protected void initStrategy() {
        this.playCache = StorageCacheManager.MEM_UNIT_200_M;
        this.localCache = 0L;
    }
}
