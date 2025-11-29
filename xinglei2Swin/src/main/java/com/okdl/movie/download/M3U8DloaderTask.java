package com.okdl.movie.download;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import com.common.use.util.ArrayUtils;
import com.common.use.util.StringUtils;
import com.liulishuo.okdownload.DownloadContext;
import com.liulishuo.okdownload.DownloadContext.QueueSet;
import com.liulishuo.okdownload.DownloadTask;
import com.liulishuo.okdownload.DownloadTask$Builder;
import com.liulishuo.okdownload.SpeedCalculator;
import com.liulishuo.okdownload.core.Util;
import com.okdl.movie.download.api.IDynamicDomain;
import com.okdl.movie.download.api.M3U8DloadListener;
import com.okdl.movie.download.api.TaskState$TaskDloadState;
import com.okdl.movie.download.data.DloadTaskHelper;
import com.okdl.movie.download.data.DloadTaskInfo;
import com.okdl.movie.download.data.MovieDloadInfo;
import com.okdl.movie.download.data.MovieInfo;
import com.okdl.movie.download.data.TsInfo;
import com.okdl.movie.download.dlistener.M3U8DLoader;
import com.okdl.movie.download.dlistener.M3U8FileListener;
import com.okdl.movie.download.dlistener.MovieDLoaderListener;
import com.okdl.movie.download.dlistener.TSFileListener;
import com.okdl.movie.download.domain.ProxyDomain;
import com.okdl.movie.download.domain.UrlParse;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class M3U8DloaderTask<E extends MovieInfo> {
    public static final int RETRY_TIMES_COUNT = 2;
    private DloadTaskHelper dloadTaskHelper;
    private com.liulishuo.okdownload.DownloadContext.Builder downloadBuilder;
    private DownloadContext downloadContext;
    private M3U8DLoader eM3U8DLoader;
    private ProxyDomain eM3U8FileProxyDomain;
    private MovieDLoaderListener eMovieDLoaderListener;
    private String id;
    private M3U8DloadListener m3U8DloadListener;
    private List<M3U8DloadListener> m3u8DloadListeners;
    private DownloadTask m3u8DownloadTask;
    private DloadTaskInfo<E> mDloadTaskInfo;
    public int retryTimes;
    private SpeedCalculator speedCalculator;
    private Handler uiHandler;

    public static class Builder<E extends MovieInfo> {
        private M3U8DloadListener m3U8DloadListener;
        private DloadTaskInfo<E> mDloadTaskInfo;
        private E movieInfo;
        private String movieUrl;
        private String originUrl;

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

        public Builder setOriginUrl(String str) {
            this.originUrl = str;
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

        public M3U8DloaderTask builder() {
            M3U8DloaderTask m3U8DloaderTask;
            DloadTaskInfo dloadTaskInfo = this.mDloadTaskInfo;
            if (dloadTaskInfo != null) {
                m3U8DloaderTask = new M3U8DloaderTask(dloadTaskInfo);
            } else {
                m3U8DloaderTask = new M3U8DloaderTask(this.movieUrl);
            }
            if (this.mDloadTaskInfo == null && this.movieInfo != null) {
                m3U8DloaderTask.mDloadTaskInfo.getMovieDloadInfo().setMovieInfo(this.movieInfo);
            }
            if (StringUtils.isNotEmpty(this.originUrl)) {
                m3U8DloaderTask.mDloadTaskInfo.setOriginUrl(this.originUrl);
            }
            M3U8DloadListener m3U8DloadListener = this.m3U8DloadListener;
            if (m3U8DloadListener != null) {
                m3U8DloaderTask.setM3U8DloadListener(m3U8DloadListener);
            }
            return m3U8DloaderTask;
        }
    }

    private M3U8DloaderTask(@NonNull String str) {
        this.retryTimes = 0;
        this.speedCalculator = new SpeedCalculator();
        this.dloadTaskHelper = new DloadTaskHelper();
        this.mDloadTaskInfo = new DloadTaskInfo(str);
        this.dloadTaskHelper.createDloadTaskInfo(this.mDloadTaskInfo);
        init();
    }

    private M3U8DloaderTask(@NonNull DloadTaskInfo<E> dloadTaskInfo) {
        this.retryTimes = 0;
        this.mDloadTaskInfo = dloadTaskInfo;
        this.speedCalculator = new SpeedCalculator();
        this.dloadTaskHelper = new DloadTaskHelper();
        init();
    }

    private void init() {
        Util.enableConsoleLog();
        this.uiHandler = new Handler(Looper.getMainLooper());
        this.id = this.mDloadTaskInfo.getId();
        this.eM3U8FileProxyDomain = new ProxyDomain(this.mDloadTaskInfo.getMovieUrl());
        this.m3u8DloadListeners = new ArrayList();
        this.eM3U8DLoader = new M3U8DLoader(this.m3U8DloadListener, this.m3u8DloadListeners);
        createM3U8DloadTask();
    }

    public void loadM3U8() {
        changeTaskState(1);
        if (this.dloadTaskHelper.checkM3U8Exits(this.mDloadTaskInfo)) {
            parseM3U8ToTsTask();
        } else {
            new Thread() {
                public void run() {
                    super.run();
                    M3U8DloaderTask.this.m3u8DownloadTask.execute(new M3U8FileListener(M3U8DloaderTask.this));
                }
            }.start();
        }
    }

    public synchronized void parseM3U8ToTsTask() {
        this.dloadTaskHelper.attachTsInfos(this.mDloadTaskInfo, this.dloadTaskHelper.getM3U8Path(this.mDloadTaskInfo));
        if (this.mDloadTaskInfo.getMovieDloadInfo().getTotalTsCount() == 0) {
            changeTaskState(6);
            return;
        }
        addTsTask();
        changeTaskState(2);
        this.mDloadTaskInfo.setCreateTaskTime(Long.valueOf(System.currentTimeMillis()));
        M3U8ParallelDloader.with().processCallWait();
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

    public void restart(IDynamicDomain iDynamicDomain) {
        if (iDynamicDomain == null) {
            restart();
            return;
        }
        String originUrl = this.mDloadTaskInfo.getOriginUrl();
        if (StringUtils.isEmpty(originUrl)) {
            restart();
            return;
        }
        if (!originUrl.startsWith("http")) {
            if (!originUrl.startsWith("HTTP")) {
                iDynamicDomain = iDynamicDomain.convertUrl(originUrl);
                if (StringUtils.isEmpty(iDynamicDomain)) {
                    restart();
                    return;
                }
                this.dloadTaskHelper.changeMovieHost(this.mDloadTaskInfo, iDynamicDomain);
                createM3U8DloadTask();
                reset(iDynamicDomain);
                if (this.mDloadTaskInfo.getDownState() == 4) {
                    startAndPauseAnother();
                } else {
                    restart();
                }
                return;
            }
        }
        restart();
    }

    public void pause() {
        if (this.mDloadTaskInfo.getDownState() == 3 || this.mDloadTaskInfo.getDownState() == 2 || this.mDloadTaskInfo.getDownState() == 0) {
            changeTaskState(4);
            DownloadContext downloadContext = this.downloadContext;
            if (downloadContext != null) {
                downloadContext.stop();
            }
        }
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

    public void startAndPauseAnother() {
        if (this.mDloadTaskInfo.getDownState() != 4) {
            return;
        }
        if (M3U8ParallelDloader.with().hasRunProcess()) {
            M3U8ParallelDloader.with().processCallAndPauseAnotherRunning(this);
            return;
        }
        pause();
        changeTaskState(2);
        this.mDloadTaskInfo.setCreateTaskTime(Long.valueOf(System.currentTimeMillis()));
    }

    public void delete() {
        pause();
        this.dloadTaskHelper.deleteLocalMovie(this.mDloadTaskInfo.getMoviePath());
        changeTaskState(13);
        M3U8ParallelDloader.with().processCallWait();
    }

    private void createM3U8DloadTask() {
        this.m3u8DownloadTask = createTask(M3U8ParallelDloader.getSingleton().getProxyCacheStrategy().getVideoUrl(this.mDloadTaskInfo.getMovieUrl()), this.mDloadTaskInfo.getMovieDloadInfo().getM3u8Name(), new File(this.mDloadTaskInfo.getMoviePath()));
    }

    private DownloadTask createTask(String str, String str2, File file) {
        return new DownloadTask$Builder(str, file).setFilename(str2).setSyncBufferIntervalMillis(M3U8ParallelDloader.with().getMinIntervalMillisCallbackProcess().intValue()).setConnectionCount(1).setWifiRequired(M3U8ParallelDloader.with().isWifiRequired()).setPriority(100).setAutoCallbackToUIThread(null).setPassIfAlreadyCompleted(true).build();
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
        throw new UnsupportedOperationException("Method not decompiled: com.okdl.movie.download.M3U8DloaderTask.setWifiRequired(boolean):void");
    }

    private void createQueueTask() {
        this.downloadBuilder = new QueueSet().setSyncBufferIntervalMillis(M3U8ParallelDloader.with().getMinIntervalMillisCallbackProcess().intValue()).setParentPathFile(new File(this.mDloadTaskInfo.getMoviePath())).setAutoCallbackToUIThread(Boolean.valueOf(false)).setWifiRequired(Boolean.valueOf(M3U8ParallelDloader.with().isWifiRequired())).commit();
    }

    public void startQueueTask() {
        if (this.downloadBuilder == null) {
            restart();
            return;
        }
        this.eMovieDLoaderListener = new MovieDLoaderListener(this, this.dloadTaskHelper);
        this.downloadContext = this.downloadBuilder.setListener(this.eMovieDLoaderListener).build();
        this.downloadContext.setMathDomain(fetchUseDomain());
        this.downloadContext.start(new TSFileListener(this, this.eM3U8DLoader, this.speedCalculator), true);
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
                if (M3U8DloaderTask.this.eM3U8DLoader != null) {
                    M3U8DloaderTask.this.eM3U8DLoader.taskState(M3U8DloaderTask.this.mDloadTaskInfo, i);
                }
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
        this.eM3U8DLoader.setM3U8DloadListener(m3U8DloadListener);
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
            this.eM3U8DLoader.setM3U8DloadListener(null);
            this.m3u8DloadListeners.remove(m3U8DloadListener);
        }
    }

    public int checkLocalTask() {
        int checkLocalTask = M3U8ParallelDloader.getSingleton().parallelQueueHelper().checkLocalTask(this);
        if (this.mDloadTaskInfo.getDownState() != 7) {
            this.dloadTaskHelper.writeMovieInfoSDCard(this.mDloadTaskInfo);
        }
        return checkLocalTask;
    }

    public List<String> fetchUseDomain() {
        List<String> arrayList = new ArrayList();
        String movieUrl = this.mDloadTaskInfo.getMovieUrl();
        Map videoDomainMap = M3U8ParallelDloader.with().getVideoDomainMap();
        CharSequence urlParamForKey = UrlParse.urlParamForKey(movieUrl, "type");
        if (TextUtils.isEmpty(urlParamForKey)) {
            return arrayList;
        }
        List list = (List) videoDomainMap.get(urlParamForKey);
        if (list != null) {
            if (list.size() != 0) {
                arrayList.addAll(list);
            }
        }
        return arrayList;
    }

    public boolean changeM3U8Domain() {
        Object fetchSourceUrl = this.eM3U8FileProxyDomain.fetchSourceUrl(this.mDloadTaskInfo.getMovieUrl());
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("change m3u8 domain, video url:");
        stringBuilder.append(fetchSourceUrl);
        Log.i("DDDD", stringBuilder.toString());
        if (StringUtils.isEmpty(fetchSourceUrl)) {
            this.eM3U8FileProxyDomain.init();
            return false;
        }
        this.dloadTaskHelper.changeMovieHost(this.mDloadTaskInfo, fetchSourceUrl);
        createM3U8DloadTask();
        loadM3U8();
        return true;
    }

    public void reset() {
        this.retryTimes = 0;
        ProxyDomain proxyDomain = this.eM3U8FileProxyDomain;
        if (proxyDomain != null) {
            proxyDomain.init();
        }
    }

    public void reset(String str) {
        this.retryTimes = 0;
        ProxyDomain proxyDomain = this.eM3U8FileProxyDomain;
        if (proxyDomain != null) {
            proxyDomain.init(str);
        }
    }

    public static Builder toBuilder(@NonNull String str) {
        return new Builder(str);
    }

    public static Builder toBuilder(@NonNull DloadTaskInfo dloadTaskInfo) {
        return new Builder(dloadTaskInfo);
    }
}
