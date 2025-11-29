package com.danikula.videocache.file.strategy;

/* loaded from: classes7.dex */
public class Less500mStrategy extends BaseFileStrategy implements FileStrategy {
    @Override // com.danikula.videocache.file.strategy.BaseFileStrategy, com.danikula.videocache.file.strategy.FileStrategy
    public void runningCacheTs(String str) {
    }

    public Less500mStrategy(VideoCacheStorage videoCacheStorage, VideoInfo videoInfo) {
        super(videoCacheStorage, videoInfo);
    }

    @Override // com.danikula.videocache.file.strategy.BaseFileStrategy
    protected void initStrategy() {
        this.playCache = 0L;
        this.localCache = 0L;
    }

    @Override // com.danikula.videocache.file.strategy.BaseFileStrategy, com.danikula.videocache.file.strategy.FileStrategy
    public void doPrepared() {
        this.videoCacheStorage.deleteAllCache();
    }
}
