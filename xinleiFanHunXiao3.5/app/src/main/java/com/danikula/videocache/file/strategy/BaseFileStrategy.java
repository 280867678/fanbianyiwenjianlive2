package com.danikula.videocache.file.strategy;

import android.text.TextUtils;
import java.io.File;
import java.util.Deque;
import timber.log.Timber;

/* loaded from: classes7.dex */
public abstract class BaseFileStrategy implements FileStrategy {
    protected VideoInfo mCurrentPlayVideo;
    protected String mUrl;
    protected VideoCacheStorage videoCacheStorage;
    protected long playCache = StorageCacheManager.MEM_UNIT_500_M;
    protected long localCache = StorageCacheManager.MEM_UNIT_500_M;
    protected long runPlayCache = this.playCache + this.localCache;

    protected abstract void initStrategy();

    public BaseFileStrategy(VideoCacheStorage videoCacheStorage, VideoInfo videoInfo) {
        this.videoCacheStorage = videoCacheStorage;
        this.mCurrentPlayVideo = videoInfo;
        initStrategy();
        runningLocalCacheSize();
        Timber.Tree tag = Timber.tag("TTT");
        tag.mo18i("playCache:" + this.playCache + " localCache:" + this.localCache + " runPlayCache:" + this.runPlayCache, new Object[0]);
    }

    protected void runningLocalCacheSize() {
        this.runPlayCache = this.playCache + this.localCache;
    }

    @Override // com.danikula.videocache.file.strategy.FileStrategy
    public void doPrepared() {
        VideoCacheStorage videoCacheStorage = this.videoCacheStorage;
        if (videoCacheStorage != null) {
            if (this.localCache == 0) {
                videoCacheStorage.deleteAllCache();
                return;
            }
            long totalCacheSize = videoCacheStorage.getTotalCacheSize() - this.localCache;
            Timber.Tree tag = Timber.tag("TTT");
            tag.mo18i("doPrepared remainCacheSize:" + totalCacheSize, new Object[0]);
            if (totalCacheSize > 0) {
                this.videoCacheStorage.deleteForSize(totalCacheSize);
            }
        }
    }

    @Override // com.danikula.videocache.file.strategy.FileStrategy
    public void runningCacheTs(String str) {
        if (this.videoCacheStorage != null && this.mCurrentPlayVideo != null && !TextUtils.isEmpty(str) && str.trim().toLowerCase().endsWith("ts")) {
            Timber.tag("TTT").mo18i("runningCacheTs", new Object[0]);
            syncAddTsData(str);
            checkCacheTs();
        }
    }

    private void syncAddTsData(String str) {
        this.videoCacheStorage.addTotalCacheSize(this.mCurrentPlayVideo.addFirst(new File(str)));
    }

    private void checkCacheTs() {
        long totalCacheSize = this.videoCacheStorage.getTotalCacheSize();
        Timber.Tree tag = Timber.tag("TTT");
        tag.mo18i("checkCacheTs remain size:" + totalCacheSize, new Object[0]);
        if (totalCacheSize > this.runPlayCache) {
            syncSubtractionTsData();
        }
    }

    private void syncSubtractionTsData() {
        Deque<VideoInfo> videoInfoDeque = this.videoCacheStorage.getVideoInfoDeque();
        if (videoInfoDeque.size() != 0) {
            VideoInfo last = videoInfoDeque.getLast();
            if (last.hasVideo()) {
                Timber.Tree tag = Timber.tag("TTT");
                tag.mo18i("play video before size:" + last.getLocalSize(), new Object[0]);
                this.videoCacheStorage.subtractionTotalCacheSize(last.removeLast());
                Timber.Tree tag2 = Timber.tag("TTT");
                tag2.mo18i("play video after size:" + last.getLocalSize() + " videoCacheStorage size:" + this.videoCacheStorage.getTotalCacheSize(), new Object[0]);
                checkCacheTs();
                return;
            }
            this.videoCacheStorage.getVideoInfoDeque().removeLast();
            FileHelper.deleteDirectory(last.getVideoCacheFile().getAbsolutePath());
            syncSubtractionTsData();
        }
    }
}
