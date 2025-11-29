package com.seven.movie.cachemovie.cache;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Environment;
import androidx.annotation.NonNull;
import com.common.use.util.NetworkUtils;
import com.common.use.util.StringUtils;
import com.google.gson.reflect.TypeToken;
import com.okdl.movie.download.M3U8DloaderTask;
import com.okdl.movie.download.M3U8ParallelDloader;
import com.okdl.movie.download.api.M3U8DloadListener;
import com.okdl.movie.download.data.DloadTaskInfo;
import com.okdl.movie.download.log.LogDownloadUtil;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonservice.cache.bean.DownloadData;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.common.BizCallback;
import java.io.File;
import java.util.Iterator;
import org.simple.eventbus.EventBus;
import org.simple.eventbus.Subscriber;
import timber.log.Timber;

/* loaded from: classes.dex */
public class CacheMovieManager {
    public static final String CACHE_CURRENT_NUM = "cache_current_num";
    public static final int DOWNLOADING_TASK_MAX = 30;
    private static CacheMovieManager cacheMovieManager;
    private BizCallback bizCallback;
    private Context mContext;
    private String videoPath = "HLWDownload";
    private Intent fService = null;
    public boolean stopServiceLock = false;
    M3U8DloadListener m3U8DloadListener = new M3U8DloadListener() { // from class: com.seven.movie.cachemovie.cache.CacheMovieManager.1
        @Override // com.okdl.movie.download.api.M3U8DloadListener
        public /* synthetic */ void dloadFileSize(@NonNull DloadTaskInfo dloadTaskInfo, long j) {
            M3U8DloadListener.CC.$default$dloadFileSize(this, dloadTaskInfo, j);
        }

        @Override // com.okdl.movie.download.api.M3U8DloadListener
        public /* synthetic */ void progress(@NonNull DloadTaskInfo dloadTaskInfo, int i) {
            M3U8DloadListener.CC.$default$progress(this, dloadTaskInfo, i);
        }

        @Override // com.okdl.movie.download.api.M3U8DloadListener
        public /* synthetic */ void speed(@NonNull DloadTaskInfo dloadTaskInfo, String str, long j) {
            M3U8DloadListener.CC.$default$speed(this, dloadTaskInfo, str, j);
        }

        @Override // com.okdl.movie.download.api.M3U8DloadListener
        public void taskState(@NonNull DloadTaskInfo dloadTaskInfo, int i) {
            if (i == 3) {
                CacheMovieManager.this.startService();
            }
            if ((i == 7 || i == 13) && M3U8ParallelDloader.with().parallelQueueHelper().isAllFinish()) {
                CacheMovieManager.this.stopService();
            }
        }
    };

    public static CacheMovieManager getInstance() {
        if (cacheMovieManager == null) {
            cacheMovieManager = new CacheMovieManager();
            EventBus.getDefault().register(cacheMovieManager);
        }
        return cacheMovieManager;
    }

    public void init(Context context, String str) {
        this.mContext = context;
        this.videoPath = str;
    }

    public String getVideoCacheFolder() {
        return Environment.getExternalStorageDirectory().getAbsolutePath() + File.separator + this.videoPath + File.separator + "video";
    }

    public String getLVideoCacheFolder() {
        return Environment.getExternalStorageDirectory().getAbsolutePath() + File.separator + this.videoPath + File.separator + "lvideo";
    }

    public String getVideoImgFolder() {
        return Environment.getExternalStorageDirectory().getAbsolutePath() + File.separator + this.videoPath + File.separator + "img";
    }

    public String getBrandPath(String str) {
        return Environment.getExternalStorageDirectory().getAbsolutePath() + File.separator + str;
    }

    @Subscriber(tag = EventBusHub.SYS_MSG.NET_ON_DISCONNECTED)
    public void noNetWorkDis(NetworkUtils.NetworkType networkType) {
        M3U8ParallelDloader.with().parallelQueueHelper().noNetworkAllTask();
    }

    @Subscriber(tag = EventBusHub.SYS_MSG.NET_WIFI_CONNECTED)
    public void onNetWorkConWifi(NetworkUtils.NetworkType networkType) {
        M3U8ParallelDloader.with().parallelQueueHelper().pauseAllTask();
    }

    @Subscriber(tag = EventBusHub.SYS_MSG.NET_MOBILE_CONNECTED)
    public void onNetWorkConMobile(NetworkUtils.NetworkType networkType) {
        if (M3U8ParallelDloader.with().isWifiRequired()) {
            M3U8ParallelDloader.with().parallelQueueHelper().noNetworkNotWifi();
        } else {
            M3U8ParallelDloader.with().parallelQueueHelper().pauseAllTask();
        }
    }

    public void onDestroy() {
        EventBus.getDefault().unregister(cacheMovieManager);
        Intent intent = this.fService;
        if (intent != null) {
            this.mContext.stopService(intent);
            this.fService = null;
        }
    }

    public void addFServiceListener(M3U8DloaderTask m3U8DloaderTask) {
        m3U8DloaderTask.addM3U8DloadListener(this.m3U8DloadListener);
    }

    public void initAllDownTaskListener() {
        for (M3U8DloaderTask m3U8DloaderTask : M3U8ParallelDloader.with().queryAllTask()) {
            m3U8DloaderTask.addM3U8DloadListener(this.m3U8DloadListener);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startService() {
        if (this.fService == null) {
            this.fService = new Intent(this.mContext, CacheForegroundService.class);
            if (Build.VERSION.SDK_INT >= 26) {
                this.mContext.startForegroundService(this.fService);
            } else {
                this.mContext.startService(this.fService);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void stopService() {
        if (!this.stopServiceLock && this.fService != null) {
            this.stopServiceLock = true;
            new Thread() { // from class: com.seven.movie.cachemovie.cache.CacheMovieManager.2
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    try {
                        Thread.sleep(3000L);
                        if (CacheMovieManager.this.fService != null) {
                            CacheMovieManager.this.mContext.stopService(CacheMovieManager.this.fService);
                        }
                        CacheMovieManager.this.fService = null;
                        CacheMovieManager.this.stopServiceLock = false;
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                        CacheMovieManager.this.stopServiceLock = false;
                    }
                }
            }.start();
        }
    }

    public void loadFile() {
        LogDownloadUtil.enable();
        try {
            String commonCache = SessionManager.getDefault().getCommonCache(CACHE_CURRENT_NUM);
            int i = 3;
            if (StringUtils.isNotEmpty(commonCache)) {
                i = Integer.parseInt(commonCache);
            }
            M3U8ParallelDloader.Builder builder = new M3U8ParallelDloader.Builder();
            M3U8ParallelDloader.setSingletonInstance(builder.setRootPath(getVideoCacheFolder() + File.separator).setMaxDownloadQueueCount(30).setMaxParallelRunningCount(i).build());
            M3U8ParallelDloader with = M3U8ParallelDloader.with();
            with.setCacheRootPath(getLVideoCacheFolder() + File.separator);
            new Thread() { // from class: com.seven.movie.cachemovie.cache.CacheMovieManager.3
                @Override // java.lang.Thread, java.lang.Runnable
                @SuppressLint({"MissingPermission"})
                public void run() {
                    M3U8ParallelDloader.with().checkNoMediaScan(CacheMovieManager.this.getBrandPath("HLWDownload"));
                    M3U8ParallelDloader.with().checkNoMediaScan(CacheMovieManager.this.getBrandPath("MDDownload"));
                    M3U8ParallelDloader.with().checkNoMediaScan(CacheMovieManager.this.getBrandPath("YtDownload"));
                    long currentTimeMillis = System.currentTimeMillis();
                    Timber.tag("DDD").mo18i("start scan movie", new Object[0]);
                    int scanLocalMovieTask = M3U8ParallelDloader.with().parallelQueueHelper().scanLocalMovieTask(new TypeToken<DloadTaskInfo<DownloadData>>() { // from class: com.seven.movie.cachemovie.cache.CacheMovieManager.3.1
                    }.getType());
                    long currentTimeMillis2 = System.currentTimeMillis();
                    Timber.Tree tag = Timber.tag("DDD");
                    tag.mo18i("download scanStatus:" + scanLocalMovieTask + ", cast time:" + (currentTimeMillis2 - currentTimeMillis), new Object[0]);
                    if (!NetworkUtils.isConnected()) {
                        M3U8ParallelDloader.with().parallelQueueHelper().noNetworkAllTask();
                    } else if (!NetworkUtils.isWifiNet() && M3U8ParallelDloader.with().isWifiRequired()) {
                        M3U8ParallelDloader.with().parallelQueueHelper().noNetworkNotWifi();
                    }
                    Iterator<M3U8DloaderTask> it2 = M3U8ParallelDloader.with().queryAllTask().iterator();
                    while (it2.hasNext()) {
                        Timber.Tree tag2 = Timber.tag("DDD");
                        tag2.mo18i("task:" + it2.next().getmDloadTaskInfo().toString(), new Object[0]);
                    }
                    if (CacheMovieManager.this.bizCallback != null) {
                        CacheMovieManager.this.bizCallback.onSuccess();
                    }
                    if (M3U8ParallelDloader.with().queryAllTask().size() > 10) {
                        LogDownloadUtil.m1300i("There are " + M3U8ParallelDloader.with().queryAllTask().size() + " videos on the phone . \n ");
                    }
                }
            }.start();
        } catch (Exception e) {
            e.printStackTrace();
            BizCallback bizCallback = this.bizCallback;
            if (bizCallback != null) {
                bizCallback.onError();
            }
        }
    }

    public void setBizCallback(BizCallback bizCallback) {
        this.bizCallback = bizCallback;
    }
}
