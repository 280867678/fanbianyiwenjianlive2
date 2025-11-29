package com.seven.movie.cachemovie.cache;

import android.annotation.SuppressLint;
import com.common.use.util.NetworkUtils;
import com.okdl.movie.download.M3U8DloaderTask;
import com.okdl.movie.download.M3U8ParallelDloader;
import com.okdl.movie.download.log.LogDownloadUtil;
import timber.log.Timber;
import timber.log.Timber.Tree;

class CacheMovieManager$3 extends Thread {
    final /* synthetic */ CacheMovieManager this$0;

    CacheMovieManager$3(CacheMovieManager cacheMovieManager) {
        this.this$0 = cacheMovieManager;
    }

    @SuppressLint({"MissingPermission"})
    public void run() {
        M3U8ParallelDloader.with().checkNoMediaScan(this.this$0.getBrandPath("HLWDownload"));
        M3U8ParallelDloader.with().checkNoMediaScan(this.this$0.getBrandPath("MDDownload"));
        M3U8ParallelDloader.with().checkNoMediaScan(this.this$0.getBrandPath("YtDownload"));
        long currentTimeMillis = System.currentTimeMillis();
        String str = "DDD";
        Timber.tag(str).i("start scan movie", new Object[0]);
        int scanLocalMovieTask = M3U8ParallelDloader.with().parallelQueueHelper().scanLocalMovieTask(new CacheMovieManager$3$1(this).getType());
        long currentTimeMillis2 = System.currentTimeMillis();
        Tree tag = Timber.tag(str);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("download scanStatus:");
        stringBuilder.append(scanLocalMovieTask);
        stringBuilder.append(", cast time:");
        stringBuilder.append(currentTimeMillis2 - currentTimeMillis);
        tag.i(stringBuilder.toString(), new Object[0]);
        if (!NetworkUtils.isConnected()) {
            M3U8ParallelDloader.with().parallelQueueHelper().noNetworkAllTask();
        } else if (!NetworkUtils.isWifiNet() && M3U8ParallelDloader.with().isWifiRequired()) {
            M3U8ParallelDloader.with().parallelQueueHelper().noNetworkNotWifi();
        }
        for (M3U8DloaderTask m3U8DloaderTask : M3U8ParallelDloader.with().queryAllTask()) {
            Tree tag2 = Timber.tag(str);
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("task:");
            stringBuilder2.append(m3U8DloaderTask.getmDloadTaskInfo().toString());
            tag2.i(stringBuilder2.toString(), new Object[0]);
        }
        if (CacheMovieManager.access$400(this.this$0) != null) {
            CacheMovieManager.access$400(this.this$0).onSuccess();
        }
        if (M3U8ParallelDloader.with().queryAllTask().size() > 10) {
            StringBuilder stringBuilder3 = new StringBuilder();
            stringBuilder3.append("There are ");
            stringBuilder3.append(M3U8ParallelDloader.with().queryAllTask().size());
            stringBuilder3.append(" videos on the phone . \n ");
            LogDownloadUtil.i(stringBuilder3.toString());
        }
    }
}
