package com.okdl.movie.download;

import android.util.ArrayMap;
import android.util.Log;
import androidx.annotation.NonNull;
import com.common.use.util.FileUtils;
import com.common.use.util.PathUtils;
import com.common.use.util.StringUtils;
import com.liulishuo.okdownload.core.Util;
import com.okdl.movie.download.api.SDCardSpaceCheck;
import com.okdl.movie.download.api.TaskState$AddTaskState;
import com.okdl.movie.download.de.ProxyCacheStrategy;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public class M3U8ParallelDloader {
    private static final Executor PARALLEL_EXECUTOR = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 30, TimeUnit.SECONDS, new SynchronousQueue(), Util.threadFactory("M3U8ParallelDloader Parallel", false));
    private static M3U8ParallelDloader singleton;
    private List<M3U8DloaderTask> asyncM3u8Tasks;
    private String cacheRootPath;
    private ParallelQueueHelper mParallelQueueHelper;
    private SDCardSpaceCheck mSDCardSpaceCheck;
    private Map<String, List<String>> mVideoDomainMap;
    private int maxDownloadQueueCount;
    private int maxParallelRunningCount;
    private Integer minIntervalMillisCallbackProcess;
    private ProxyCacheStrategy proxyCacheStrategy;
    private String rootPath;
    private int scanLocalTaskState;
    private boolean wifiRequired;

    public static class Builder {
        private int maxDownloadQueueCount = 30;
        private int maxParallelRunningCount = 3;
        private Integer minIntervalMillisCallbackProcess = Integer.valueOf(1000);
        private String rootPath;
        private boolean wifiRequired = false;

        public int getMaxParallelRunningCount() {
            return this.maxParallelRunningCount;
        }

        public Builder setMaxParallelRunningCount(int i) {
            this.maxParallelRunningCount = i;
            return this;
        }

        public Builder setMinIntervalMillisCallbackProcess(Integer num) {
            this.minIntervalMillisCallbackProcess = num;
            return this;
        }

        public Builder setRootPath(String str) {
            this.rootPath = str;
            return this;
        }

        public Builder setMaxDownloadQueueCount(int i) {
            this.maxDownloadQueueCount = i;
            return this;
        }

        public Builder setWifiRequired(boolean z) {
            this.wifiRequired = z;
            return this;
        }

        public M3U8ParallelDloader build() {
            if (StringUtils.isEmpty(this.rootPath)) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(PathUtils.getExternalStoragePath());
                stringBuilder.append(File.separator);
                stringBuilder.append("hlw-m3u8-dloader");
                stringBuilder.append(File.separator);
                this.rootPath = stringBuilder.toString();
            }
            M3U8ParallelDloader m3U8ParallelDloader = new M3U8ParallelDloader();
            if (this.minIntervalMillisCallbackProcess != null) {
                m3U8ParallelDloader.setMinIntervalMillisCallbackProcess(Integer.valueOf(this.maxParallelRunningCount));
            }
            m3U8ParallelDloader.setRootPath(this.rootPath);
            m3U8ParallelDloader.setMaxDownloadQueueCount(this.maxDownloadQueueCount);
            m3U8ParallelDloader.setCacheRootPath(this.rootPath);
            m3U8ParallelDloader.setWifiRequired(this.wifiRequired);
            m3U8ParallelDloader.setMaxParallelRunningCount(this.maxParallelRunningCount);
            return m3U8ParallelDloader;
        }
    }

    public static M3U8ParallelDloader getSingleton() {
        return singleton;
    }

    private M3U8ParallelDloader() {
        this.maxParallelRunningCount = 3;
        this.maxDownloadQueueCount = 30;
        this.minIntervalMillisCallbackProcess = Integer.valueOf(1000);
        this.scanLocalTaskState = 0;
        this.mVideoDomainMap = new ArrayMap();
        this.asyncM3u8Tasks = new ArrayList();
        this.mParallelQueueHelper = new ParallelQueueHelper();
        this.mSDCardSpaceCheck = new SDCardSpaceCheck();
    }

    public static M3U8ParallelDloader with() {
        synchronized (M3U8ParallelDloader.class) {
            if (singleton == null) {
                singleton = new Builder().build();
            }
        }
        return singleton;
    }

    public void initParam(String str, int i, int i2) {
        this.proxyCacheStrategy = new ProxyCacheStrategy(str, i, i2);
    }

    public void initDomain(Map<String, List<String>> map) {
        if (map == null) {
            return;
        }
        if (map.size() != 0) {
            this.mVideoDomainMap.clear();
            this.mVideoDomainMap.putAll(map);
        }
    }

    public ProxyCacheStrategy getProxyCacheStrategy() {
        if (this.proxyCacheStrategy == null) {
            this.proxyCacheStrategy = new ProxyCacheStrategy("", 0, 0);
        }
        return this.proxyCacheStrategy;
    }

    public static void setSingletonInstance(@NonNull M3U8ParallelDloader m3U8ParallelDloader) {
        synchronized (M3U8ParallelDloader.class) {
            if (m3U8ParallelDloader != null) {
                if (!(singleton == null || singleton.proxyCacheStrategy == null)) {
                    m3U8ParallelDloader.proxyCacheStrategy = singleton.proxyCacheStrategy;
                }
                singleton = m3U8ParallelDloader;
            } else {
                throw new IllegalArgumentException("M3U8ParallelDloader must be null.");
            }
        }
    }

    private int runningAsyncSize() {
        int i = 0;
        if (this.asyncM3u8Tasks.size() == 0) {
            return 0;
        }
        for (M3U8DloaderTask m3U8DloaderTask : this.asyncM3u8Tasks) {
            if (m3U8DloaderTask.getmDloadTaskInfo().getDownState() == 3 || m3U8DloaderTask.getmDloadTaskInfo().getDownState() == 8) {
                i++;
            }
        }
        return i;
    }

    public synchronized void processCallWaitAndPause() {
        if (hasRunProcess()) {
            M3U8DloaderTask querySortTopWaitAndPauseTask = this.mParallelQueueHelper.querySortTopWaitAndPauseTask();
            if (querySortTopWaitAndPauseTask != null) {
                querySortTopWaitAndPauseTask.start();
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("start new task:");
                stringBuilder.append(querySortTopWaitAndPauseTask.getId());
                Log.i("HHH", stringBuilder.toString());
            }
        }
    }

    public synchronized void processCallWait() {
        if (hasRunProcess()) {
            M3U8DloaderTask querySortTopWaitTask = this.mParallelQueueHelper.querySortTopWaitTask();
            if (querySortTopWaitTask != null) {
                querySortTopWaitTask.start();
            }
        }
    }

    public synchronized void processCallAndPauseAnotherRunning(M3U8DloaderTask m3U8DloaderTask) {
        if (m3U8DloaderTask != null) {
            if (!hasRunProcess()) {
                M3U8DloaderTask querySortTopDownloadingTask = parallelQueueHelper().querySortTopDownloadingTask();
                if (querySortTopDownloadingTask != null) {
                    querySortTopDownloadingTask.pause();
                }
            }
            m3U8DloaderTask.restart();
        }
    }

    public synchronized void processCallToPlaying() {
        M3U8DloaderTask querySortTopPlaying = parallelQueueHelper().querySortTopPlaying();
        if (querySortTopPlaying != null) {
            querySortTopPlaying.changeTaskState(3);
        }
    }

    public synchronized boolean hasRunProcess() {
        if (this.asyncM3u8Tasks.isEmpty()) {
            return false;
        }
        if (runningAsyncSize() >= this.maxParallelRunningCount) {
            return false;
        }
        return true;
    }

    public List<M3U8DloaderTask> queryAllTask() {
        List<M3U8DloaderTask> arrayList = new ArrayList();
        arrayList.addAll(this.asyncM3u8Tasks);
        return arrayList;
    }

    @TaskState$AddTaskState
    public synchronized int addTask(M3U8DloaderTask m3U8DloaderTask) {
        int enqueueTask = enqueueTask(m3U8DloaderTask);
        if (enqueueTask != 1) {
            return enqueueTask;
        }
        m3U8DloaderTask.dloadTaskHelper().writeMovieInfoSDCard(m3U8DloaderTask.getmDloadTaskInfo());
        m3U8DloaderTask.loadM3U8();
        return enqueueTask;
    }

    public synchronized void addLocalTask(M3U8DloaderTask m3U8DloaderTask) {
        if (m3U8DloaderTask != null) {
            this.asyncM3u8Tasks.add(m3U8DloaderTask);
        }
    }

    @TaskState$AddTaskState
    public synchronized int enqueueTask(M3U8DloaderTask m3U8DloaderTask) {
        if (m3U8DloaderTask == null) {
            return 2;
        }
        if (this.mParallelQueueHelper.queryNotCompleteTask().size() >= this.maxDownloadQueueCount) {
            return 6;
        }
        if (m3U8DloaderTask.getmDloadTaskInfo() == null) {
            return 2;
        }
        if (m3U8DloaderTask.dloadTaskHelper() == null) {
            return 2;
        }
        if (!this.mParallelQueueHelper.checkPermission()) {
            return 3;
        }
        if (!this.mParallelQueueHelper.checkSpace()) {
            return 4;
        }
        if (this.mParallelQueueHelper.existsTask(m3U8DloaderTask)) {
            return 5;
        }
        this.asyncM3u8Tasks.add(m3U8DloaderTask);
        return 1;
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public synchronized void deleteTaskById(java.lang.String r4) {
        /*
        r3 = this;
        monitor-enter(r3);
        r0 = com.common.use.util.StringUtils.isEmpty(r4);	 Catch:{ all -> 0x002d }
        if (r0 == 0) goto L_0x0009;
    L_0x0007:
        monitor-exit(r3);
        return;
    L_0x0009:
        r0 = r3.asyncM3u8Tasks;	 Catch:{ all -> 0x002d }
        r0 = r0.iterator();	 Catch:{ all -> 0x002d }
    L_0x000f:
        r1 = r0.hasNext();	 Catch:{ all -> 0x002d }
        if (r1 == 0) goto L_0x002b;
    L_0x0015:
        r1 = r0.next();	 Catch:{ all -> 0x002d }
        r1 = (com.okdl.movie.download.M3U8DloaderTask) r1;	 Catch:{ all -> 0x002d }
        r2 = r1.getId();	 Catch:{ all -> 0x002d }
        r2 = com.common.use.util.StringUtils.equalsIgnoreCase(r2, r4);	 Catch:{ all -> 0x002d }
        if (r2 == 0) goto L_0x000f;
    L_0x0025:
        r0.remove();	 Catch:{ all -> 0x002d }
        r1.delete();	 Catch:{ all -> 0x002d }
    L_0x002b:
        monitor-exit(r3);
        return;
    L_0x002d:
        r4 = move-exception;
        monitor-exit(r3);
        goto L_0x0031;
    L_0x0030:
        throw r4;
    L_0x0031:
        goto L_0x0030;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.okdl.movie.download.M3U8ParallelDloader.deleteTaskById(java.lang.String):void");
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public synchronized void deleteTaskByIds(java.lang.String[] r4) {
        /*
        r3 = this;
        monitor-enter(r3);
        if (r4 == 0) goto L_0x0018;
    L_0x0003:
        r0 = r4.length;	 Catch:{ all -> 0x0015 }
        if (r0 != 0) goto L_0x0007;
    L_0x0006:
        goto L_0x0018;
    L_0x0007:
        r0 = r4.length;	 Catch:{ all -> 0x0015 }
        r1 = 0;
    L_0x0009:
        if (r1 >= r0) goto L_0x0013;
    L_0x000b:
        r2 = r4[r1];	 Catch:{ all -> 0x0015 }
        r3.deleteTaskById(r2);	 Catch:{ all -> 0x0015 }
        r1 = r1 + 1;
        goto L_0x0009;
    L_0x0013:
        monitor-exit(r3);
        return;
    L_0x0015:
        r4 = move-exception;
        monitor-exit(r3);
        throw r4;
    L_0x0018:
        monitor-exit(r3);
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.okdl.movie.download.M3U8ParallelDloader.deleteTaskByIds(java.lang.String[]):void");
    }

    public synchronized void deleteAllTask() {
        Iterator it = this.asyncM3u8Tasks.iterator();
        while (it.hasNext()) {
            M3U8DloaderTask m3U8DloaderTask = (M3U8DloaderTask) it.next();
            it.remove();
            m3U8DloaderTask.delete();
        }
    }

    public void notifyDloadParallelRunningCount(int i) {
        int maxParallelRunningCount = getMaxParallelRunningCount() - i;
        if (maxParallelRunningCount != 0) {
            setMaxParallelRunningCount(i);
            if (maxParallelRunningCount > 0) {
                maxParallelRunningCount = runningAsyncSize() - i;
                if (maxParallelRunningCount > 0) {
                    processMultiPause(maxParallelRunningCount);
                }
            } else {
                processMultiCalls(Math.abs(runningAsyncSize() - i));
            }
        }
    }

    private void processMultiCalls(int i) {
        for (int i2 = 0; i2 < i && hasRunProcess(); i2++) {
            processCallWaitAndPause();
        }
    }

    private void processMultiPause(int i) {
        for (int i2 = 0; i2 < i; i2++) {
            M3U8DloaderTask querySortBottomDownloadingTask = parallelQueueHelper().querySortBottomDownloadingTask();
            if (querySortBottomDownloadingTask != null) {
                querySortBottomDownloadingTask.pause();
                querySortBottomDownloadingTask.changeTaskState(2);
            }
        }
    }

    public void startSpaceCheck() {
        with().sdcardSpaceCheck().check();
    }

    public int getMaxParallelRunningCount() {
        return this.maxParallelRunningCount;
    }

    public void setMaxParallelRunningCount(int i) {
        this.maxParallelRunningCount = i;
    }

    public String getRootPath() {
        return this.rootPath;
    }

    public void setRootPath(String str) {
        this.rootPath = str;
    }

    public String getCacheRootPath() {
        return this.cacheRootPath;
    }

    public void setCacheRootPath(String str) {
        this.cacheRootPath = str;
    }

    public void setMinIntervalMillisCallbackProcess(Integer num) {
        this.minIntervalMillisCallbackProcess = num;
    }

    public Integer getMinIntervalMillisCallbackProcess() {
        return this.minIntervalMillisCallbackProcess;
    }

    public void setIntervalMillisCheckDisk(Integer num) {
        this.mSDCardSpaceCheck.setIntervalMillisCheckDisk(num);
    }

    public void checkNoMediaScan(String str) {
        FileUtils.createOrExistsFile(new File(str, ".nomedia"));
    }

    public void setAlamCheckSDCardSize(long j) {
        if (j >= 1073741824) {
            this.mSDCardSpaceCheck.setAlarmSize(j);
        }
    }

    public SDCardSpaceCheck sdcardSpaceCheck() {
        return this.mSDCardSpaceCheck;
    }

    public ParallelQueueHelper parallelQueueHelper() {
        return this.mParallelQueueHelper;
    }

    public boolean isWifiRequired() {
        return this.wifiRequired;
    }

    public void setWifiRequired(boolean z) {
        if (this.wifiRequired != z) {
            this.wifiRequired = z;
            this.mParallelQueueHelper.changeWifiRequiredState(z);
        }
    }

    public int getScanLocalTaskState() {
        return this.scanLocalTaskState;
    }

    public void setScanLocalTaskState(int i) {
        this.scanLocalTaskState = i;
    }

    public void setMaxDownloadQueueCount(int i) {
        this.maxDownloadQueueCount = i;
    }

    public Map<String, List<String>> getVideoDomainMap() {
        if (this.mVideoDomainMap == null) {
            this.mVideoDomainMap = new HashMap();
        }
        return this.mVideoDomainMap;
    }
}
