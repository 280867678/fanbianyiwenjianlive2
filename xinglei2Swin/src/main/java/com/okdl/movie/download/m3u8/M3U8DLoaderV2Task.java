package com.okdl.movie.download.m3u8;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import com.common.use.util.ArrayUtils;
import com.common.use.util.StringUtils;
import com.liulishuo.okdownload.DownloadContext;
import com.liulishuo.okdownload.DownloadContext.QueueSet;
import com.liulishuo.okdownload.DownloadTask;
import com.liulishuo.okdownload.DownloadTask$Builder;
import com.liulishuo.okdownload.SpeedCalculator;
import com.liulishuo.okdownload.core.Util;
import com.okdl.movie.download.M3U8ParallelDloader;
import com.okdl.movie.download.api.M3U8DloadListener;
import com.okdl.movie.download.api.TaskState$TaskDloadState;
import com.okdl.movie.download.data.DloadTaskHelper;
import com.okdl.movie.download.data.DloadTaskInfo;
import com.okdl.movie.download.data.MovieDloadInfo;
import com.okdl.movie.download.data.MovieInfo;
import com.okdl.movie.download.data.TsInfo;
import com.okdl.movie.download.m3u8.listener.M3U8DLoadListener;
import com.okdl.movie.download.m3u8.listener.M3U8FileV2Listener;
import com.okdl.movie.download.m3u8.listener.MovieDLoaderV2Listener;
import com.okdl.movie.download.m3u8.listener.TSFileV2Listener;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class M3U8DLoaderV2Task<E extends MovieInfo> {
    private M3U8DLoadListener dLoadListener;
    private DloadTaskHelper dloadTaskHelper;
    private com.liulishuo.okdownload.DownloadContext.Builder downloadBuilder;
    private DownloadContext downloadContext;
    private String id;
    private M3U8DloadListener m3U8DloadListener;
    private List<M3U8DloadListener> m3u8DloadListeners;
    private DownloadTask m3u8DownloadTask;
    private DloadTaskInfo<E> mDloadTaskInfo;
    private SpeedCalculator speedCalculator;
    private Handler uiHandler;

    public static class Builder<E extends MovieInfo> {
        private M3U8DloadListener m3U8DloadListener;
        private DloadTaskInfo<E> mDloadTaskInfo;
        private E movieInfo;
        private String movieUrl;

        public Builder(DloadTaskInfo<E> dloadTaskInfo) {
            this.mDloadTaskInfo = dloadTaskInfo;
        }

        public Builder(String str) {
            this.movieUrl = str;
        }

        public Builder setMovieUrl(String str) {
            this.movieUrl = str;
            return this;
        }

        public Builder setMovieInfo(E e) {
            this.movieInfo = e;
            return this;
        }

        public Builder setmDloadTaskInfo(DloadTaskInfo<E> dloadTaskInfo) {
            this.mDloadTaskInfo = dloadTaskInfo;
            return this;
        }

        public Builder setM3U8DloadListener(M3U8DloadListener m3U8DloadListener) {
            this.m3U8DloadListener = m3U8DloadListener;
            return this;
        }

        public M3U8DLoaderV2Task builder() {
            M3U8DLoaderV2Task m3U8DLoaderV2Task;
            DloadTaskInfo dloadTaskInfo = this.mDloadTaskInfo;
            if (dloadTaskInfo != null) {
                m3U8DLoaderV2Task = new M3U8DLoaderV2Task(dloadTaskInfo);
            } else {
                m3U8DLoaderV2Task = new M3U8DLoaderV2Task(this.movieUrl);
            }
            if (this.mDloadTaskInfo == null && this.movieInfo != null) {
                m3U8DLoaderV2Task.mDloadTaskInfo.getMovieDloadInfo().setMovieInfo(this.movieInfo);
            }
            M3U8DloadListener m3U8DloadListener = this.m3U8DloadListener;
            if (m3U8DloadListener != null) {
                m3U8DLoaderV2Task.setM3U8DloadListener(m3U8DloadListener);
            }
            return m3U8DLoaderV2Task;
        }
    }

    private M3U8DLoaderV2Task(@NonNull String str) {
        this.speedCalculator = new SpeedCalculator();
        this.dloadTaskHelper = new DloadTaskHelper();
        this.mDloadTaskInfo = new DloadTaskInfo(str);
        this.dloadTaskHelper.createDloadTaskInfo(this.mDloadTaskInfo);
        init();
    }

    private M3U8DLoaderV2Task(@NonNull DloadTaskInfo<E> dloadTaskInfo) {
        this.mDloadTaskInfo = dloadTaskInfo;
        this.speedCalculator = new SpeedCalculator();
        this.dloadTaskHelper = new DloadTaskHelper();
        init();
    }

    private void init() {
        Util.enableConsoleLog();
        this.uiHandler = new Handler(Looper.getMainLooper());
        this.id = this.mDloadTaskInfo.getId();
        this.m3u8DloadListeners = new ArrayList();
        this.dLoadListener = new M3U8DLoadListener(this.m3U8DloadListener, this.m3u8DloadListeners);
        createM3U8DloadTask();
    }

    public void loadM3U8() {
        changeTaskState(1);
        if (this.dloadTaskHelper.checkM3U8Exits(this.mDloadTaskInfo)) {
            parseM3U8ToTsTask();
        } else {
            this.m3u8DownloadTask.enqueue(new M3U8FileV2Listener(this));
        }
    }

    public synchronized void parseM3U8ToTsTask() {
        this.dloadTaskHelper.attachTsInfos(this.mDloadTaskInfo, this.dloadTaskHelper.getM3U8Path(this.mDloadTaskInfo));
        addTsTask();
        changeTaskState(2);
        this.mDloadTaskInfo.setCreateTaskTime(Long.valueOf(System.currentTimeMillis()));
    }

    public synchronized void start() {
        if (this.mDloadTaskInfo.getDownState() != 3 && (this.mDloadTaskInfo.getDownState() == 2 || this.mDloadTaskInfo.getDownState() == 8 || this.mDloadTaskInfo.getDownState() == 4)) {
            changeTaskState(3);
            startQueueTask();
        }
    }

    public void restart() {
        pause();
        loadM3U8();
    }

    public void pause() {
        if (this.mDloadTaskInfo.getDownState() == 3 || this.mDloadTaskInfo.getDownState() == 2 || this.mDloadTaskInfo.getDownState() == 0) {
            DownloadContext downloadContext = this.downloadContext;
            if (downloadContext != null) {
                downloadContext.stop();
            }
        }
        changeTaskState(4);
    }

    public void noNetwork() {
        DownloadContext downloadContext = this.downloadContext;
        if (downloadContext != null) {
            downloadContext.stop();
        }
        changeTaskState(10);
    }

    public void noWifi() {
        DownloadContext downloadContext = this.downloadContext;
        if (downloadContext != null) {
            downloadContext.stop();
        }
        changeTaskState(14);
    }

    public void playing() {
        changeTaskState(8);
    }

    public void pauseAndProcessCalls() {
        if (this.mDloadTaskInfo.getDownState() == 3 || this.mDloadTaskInfo.getDownState() == 2) {
            this.mDloadTaskInfo.setDownState(0);
            pause();
        }
    }

    public void delete() {
        pause();
        this.dloadTaskHelper.deleteLocalMovie(this.mDloadTaskInfo.getMoviePath());
        changeTaskState(13);
    }

    private void createM3U8DloadTask() {
        this.m3u8DownloadTask = createTask(M3U8ParallelDloader.getSingleton().getProxyCacheStrategy().getVideoUrl(this.mDloadTaskInfo.getMovieUrl()), this.mDloadTaskInfo.getMovieDloadInfo().getM3u8Name(), new File(this.mDloadTaskInfo.getMoviePath()));
    }

    private DownloadTask createTask(String str, String str2, File file) {
        return new DownloadTask$Builder(str, file).setFilename(str2).setSyncBufferIntervalMillis(M3U8ParallelDloader.with().getMinIntervalMillisCallbackProcess().intValue()).setConnectionCount(1).setWifiRequired(M3U8ParallelDloader.with().isWifiRequired()).setPriority(100).setPassIfAlreadyCompleted(true).build();
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public synchronized void setWifiRequired(boolean r5) {
        /*
        r4 = this;
        monitor-enter(r4);
        r0 = r4.m3u8DownloadTask;	 Catch:{ all -> 0x0044 }
        if (r0 != 0) goto L_0x0007;
    L_0x0005:
        monitor-exit(r4);
        return;
    L_0x0007:
        r0 = r4.m3u8DownloadTask;	 Catch:{ all -> 0x0044 }
        r0.setWifiRequired(r5);	 Catch:{ all -> 0x0044 }
        r0 = r4.m3u8DownloadTask;	 Catch:{ all -> 0x0044 }
        r0 = r0.isWifiRequired();	 Catch:{ all -> 0x0044 }
        if (r0 != 0) goto L_0x0022;
    L_0x0014:
        r0 = r4.mDloadTaskInfo;	 Catch:{ all -> 0x0044 }
        r0 = r0.getDownState();	 Catch:{ all -> 0x0044 }
        r1 = 14;
        if (r0 != r1) goto L_0x0022;
    L_0x001e:
        r0 = 4;
        r4.changeTaskState(r0);	 Catch:{ all -> 0x0044 }
    L_0x0022:
        r0 = r4.downloadContext;	 Catch:{ all -> 0x0044 }
        if (r0 != 0) goto L_0x0028;
    L_0x0026:
        monitor-exit(r4);
        return;
    L_0x0028:
        r0 = r4.downloadContext;	 Catch:{ all -> 0x0044 }
        r0 = r0.getTasks();	 Catch:{ all -> 0x0044 }
        if (r0 == 0) goto L_0x0042;
    L_0x0030:
        r1 = r0.length;	 Catch:{ all -> 0x0044 }
        if (r1 != 0) goto L_0x0034;
    L_0x0033:
        goto L_0x0042;
    L_0x0034:
        r1 = r0.length;	 Catch:{ all -> 0x0044 }
        r2 = 0;
    L_0x0036:
        if (r2 >= r1) goto L_0x0040;
    L_0x0038:
        r3 = r0[r2];	 Catch:{ all -> 0x0044 }
        r3.setWifiRequired(r5);	 Catch:{ all -> 0x0044 }
        r2 = r2 + 1;
        goto L_0x0036;
    L_0x0040:
        monitor-exit(r4);
        return;
    L_0x0042:
        monitor-exit(r4);
        return;
    L_0x0044:
        r5 = move-exception;
        monitor-exit(r4);
        goto L_0x0048;
    L_0x0047:
        throw r5;
    L_0x0048:
        goto L_0x0047;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.okdl.movie.download.m3u8.M3U8DLoaderV2Task.setWifiRequired(boolean):void");
    }

    private void createQueueTask() {
        this.downloadBuilder = new QueueSet().setSyncBufferIntervalMillis(M3U8ParallelDloader.with().getMinIntervalMillisCallbackProcess().intValue()).setParentPathFile(new File(this.mDloadTaskInfo.getMoviePath())).setWifiRequired(Boolean.valueOf(M3U8ParallelDloader.with().isWifiRequired())).commit();
    }

    private void startQueueTask() {
        com.liulishuo.okdownload.DownloadContext.Builder builder = this.downloadBuilder;
        if (builder == null) {
            restart();
            return;
        }
        this.downloadContext = builder.setListener(new MovieDLoaderV2Listener(this.mDloadTaskInfo)).build();
        this.downloadContext.start(new TSFileV2Listener(), true);
    }

    public void addTsTask() {
        createQueueTask();
        MovieDloadInfo movieDloadInfo = this.mDloadTaskInfo.getMovieDloadInfo();
        if (movieDloadInfo != null) {
            List<TsInfo> tsInfos = movieDloadInfo.getTsInfos();
            if (!ArrayUtils.isEmpty(tsInfos)) {
                String baseUrl = movieDloadInfo.getBaseUrl();
                if (!StringUtils.isEmpty(baseUrl)) {
                    String aesKey = movieDloadInfo.getAesKey();
                    if (StringUtils.isNotEmpty(aesKey)) {
                        this.downloadBuilder.bind(this.dloadTaskHelper.resultPath(baseUrl, aesKey), this.dloadTaskHelper.localTsName(aesKey));
                    }
                    for (TsInfo tsInfo : tsInfos) {
                        if (tsInfo != null) {
                            String resultPath = this.dloadTaskHelper.resultPath(baseUrl, tsInfo.getTsName());
                            String localTsName = this.dloadTaskHelper.localTsName(tsInfo.getTsName());
                            this.downloadBuilder.bind(M3U8ParallelDloader.getSingleton().getProxyCacheStrategy().getVideoUrl(resultPath), localTsName);
                        }
                    }
                }
            }
        }
    }

    public synchronized void changeTaskState(@TaskState$TaskDloadState final int i) {
        this.mDloadTaskInfo.setDownState(i);
        this.uiHandler.post(new Runnable() {
            public void run() {
                M3U8DLoaderV2Task.this.dLoadListener.taskState(M3U8DLoaderV2Task.this.mDloadTaskInfo, i);
            }
        });
    }

    public DloadTaskInfo getmDloadTaskInfo() {
        return this.mDloadTaskInfo;
    }

    public void setmDloadTaskInfo(DloadTaskInfo<E> dloadTaskInfo) {
        this.mDloadTaskInfo = dloadTaskInfo;
    }

    public String getId() {
        return this.id;
    }

    public DloadTaskHelper dloadTaskHelper() {
        return this.dloadTaskHelper;
    }

    public void setM3U8DloadListener(M3U8DloadListener m3U8DloadListener) {
        this.m3U8DloadListener = m3U8DloadListener;
    }

    public M3U8DloadListener getM3U8DloadListener() {
        return this.m3U8DloadListener;
    }

    public void addM3U8DloadListener(M3U8DloadListener m3U8DloadListener) {
        if (m3U8DloadListener != null) {
            this.m3u8DloadListeners.add(m3U8DloadListener);
        }
    }

    public void removeM3U8DloadListener(M3U8DloadListener m3U8DloadListener) {
        if (m3U8DloadListener != null && this.m3u8DloadListeners.size() != 0 && this.m3u8DloadListeners.contains(m3U8DloadListener)) {
            this.m3u8DloadListeners.remove(m3U8DloadListener);
        }
    }

    public static Builder toBuilder(@NonNull String str) {
        return new Builder(str);
    }

    public static Builder toBuilder(@NonNull DloadTaskInfo dloadTaskInfo) {
        return new Builder(dloadTaskInfo);
    }
}
