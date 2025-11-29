package com.seven.movie.cachemovie.cache;

import android.content.Context;
import android.content.Intent;
import android.os.Build.VERSION;
import android.os.Environment;
import com.common.use.util.NetworkUtils.NetworkType;
import com.common.use.util.StringUtils;
import com.okdl.movie.download.M3U8DloaderTask;
import com.okdl.movie.download.M3U8ParallelDloader;
import com.okdl.movie.download.M3U8ParallelDloader.Builder;
import com.okdl.movie.download.api.M3U8DloadListener;
import com.okdl.movie.download.log.LogDownloadUtil;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.common.BizCallback;
import java.io.File;
import org.simple.eventbus.EventBus;
import org.simple.eventbus.Subscriber;

public class CacheMovieManager {
    public static final String CACHE_CURRENT_NUM = "cache_current_num";
    public static final int DOWNLOADING_TASK_MAX = 30;
    private static CacheMovieManager cacheMovieManager;
    private BizCallback bizCallback;
    private Intent fService = null;
    M3U8DloadListener m3U8DloadListener = new CacheMovieManager$1(this);
    private Context mContext;
    public boolean stopServiceLock = false;
    private String videoPath = "HLWDownload";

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
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(Environment.getExternalStorageDirectory().getAbsolutePath());
        stringBuilder.append(File.separator);
        stringBuilder.append(this.videoPath);
        stringBuilder.append(File.separator);
        stringBuilder.append("video");
        return stringBuilder.toString();
    }

    public String getLVideoCacheFolder() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(Environment.getExternalStorageDirectory().getAbsolutePath());
        stringBuilder.append(File.separator);
        stringBuilder.append(this.videoPath);
        stringBuilder.append(File.separator);
        stringBuilder.append("lvideo");
        return stringBuilder.toString();
    }

    public String getVideoImgFolder() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(Environment.getExternalStorageDirectory().getAbsolutePath());
        stringBuilder.append(File.separator);
        stringBuilder.append(this.videoPath);
        stringBuilder.append(File.separator);
        stringBuilder.append("img");
        return stringBuilder.toString();
    }

    public String getBrandPath(String str) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(Environment.getExternalStorageDirectory().getAbsolutePath());
        stringBuilder.append(File.separator);
        stringBuilder.append(str);
        return stringBuilder.toString();
    }

    @Subscriber(tag = "net_on_disconnected")
    public void noNetWorkDis(NetworkType networkType) {
        M3U8ParallelDloader.with().parallelQueueHelper().noNetworkAllTask();
    }

    @Subscriber(tag = "net_wifi_connected")
    public void onNetWorkConWifi(NetworkType networkType) {
        M3U8ParallelDloader.with().parallelQueueHelper().pauseAllTask();
    }

    @Subscriber(tag = "net_mobile_connected")
    public void onNetWorkConMobile(NetworkType networkType) {
        if (M3U8ParallelDloader.with().isWifiRequired() != null) {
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
        for (M3U8DloaderTask addM3U8DloadListener : M3U8ParallelDloader.with().queryAllTask()) {
            addM3U8DloadListener.addM3U8DloadListener(this.m3U8DloadListener);
        }
    }

    private void startService() {
        if (this.fService == null) {
            this.fService = new Intent(this.mContext, CacheForegroundService.class);
            if (VERSION.SDK_INT >= 26) {
                this.mContext.startForegroundService(this.fService);
            } else {
                this.mContext.startService(this.fService);
            }
        }
    }

    private void stopService() {
        if (!this.stopServiceLock) {
            if (this.fService != null) {
                this.stopServiceLock = true;
                new CacheMovieManager$2(this).start();
            }
        }
    }

    public void loadFile() {
        LogDownloadUtil.enable();
        try {
            Object commonCache = SessionManager.getDefault().getCommonCache(CACHE_CURRENT_NUM);
            int i = 3;
            if (StringUtils.isNotEmpty(commonCache)) {
                i = Integer.parseInt(commonCache);
            }
            Builder builder = new Builder();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(getVideoCacheFolder());
            stringBuilder.append(File.separator);
            M3U8ParallelDloader.setSingletonInstance(builder.setRootPath(stringBuilder.toString()).setMaxDownloadQueueCount(30).setMaxParallelRunningCount(i).build());
            M3U8ParallelDloader with = M3U8ParallelDloader.with();
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append(getLVideoCacheFolder());
            stringBuilder2.append(File.separator);
            with.setCacheRootPath(stringBuilder2.toString());
            new CacheMovieManager$3(this).start();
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
