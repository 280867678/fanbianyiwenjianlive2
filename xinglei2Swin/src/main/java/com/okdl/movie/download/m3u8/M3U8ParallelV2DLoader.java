package com.okdl.movie.download.m3u8;

import android.util.Log;
import androidx.annotation.NonNull;
import com.liulishuo.okdownload.core.Util;
import com.okdl.movie.download.api.ParallelQueueDLoadTaskCtl;
import com.okdl.movie.download.api.SDCardSpaceCheck;
import com.okdl.movie.download.api.TaskState$AddTaskState;
import com.okdl.movie.download.de.ProxyCacheStrategy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public class M3U8ParallelV2DLoader implements ParallelQueueDLoadTaskCtl {
    private static final Executor PARALLEL_EXECUTOR = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 30, TimeUnit.SECONDS, new SynchronousQueue(), Util.threadFactory("M3U8ParallelDloader Parallel", false));
    private static M3U8ParallelV2DLoader singleton;
    private List<M3U8DLoaderV2Task> asyncM3u8Tasks;
    private String cacheRootPath;
    private ParallelQueueV2Helper mParallelQueueHelper;
    private SDCardSpaceCheck mSDCardSpaceCheck;
    private int maxDownloadQueueCount;
    private int maxParallelRunningCount;
    private Integer minIntervalMillisCallbackProcess;
    private ProxyCacheStrategy proxyCacheStrategy;
    private String rootPath;
    private int scanLocalTaskState;
    private boolean wifiRequired;

    public void deleteAndProcessCalls(String str) {
    }

    public void pauseAndProcessCalls(String str) {
    }

    public void startAndPauseAnother(String str) {
    }

    public static M3U8ParallelV2DLoader getSingleton() {
        return singleton;
    }

    private M3U8ParallelV2DLoader() {
        this.maxParallelRunningCount = 3;
        this.maxDownloadQueueCount = 30;
        this.minIntervalMillisCallbackProcess = Integer.valueOf(1000);
        this.scanLocalTaskState = 0;
        this.asyncM3u8Tasks = new ArrayList();
        this.mParallelQueueHelper = new ParallelQueueV2Helper();
        this.mSDCardSpaceCheck = new SDCardSpaceCheck();
    }

    public static M3U8ParallelV2DLoader with() {
        synchronized (M3U8ParallelV2DLoader.class) {
            if (singleton == null) {
                singleton = new M3U8ParallelV2DLoader$Builder().build();
            }
        }
        return singleton;
    }

    public void initParam(String str, int i, int i2) {
        this.proxyCacheStrategy = new ProxyCacheStrategy(str, i, i2);
    }

    public ProxyCacheStrategy getProxyCacheStrategy() {
        if (this.proxyCacheStrategy == null) {
            this.proxyCacheStrategy = new ProxyCacheStrategy("", 0, 0);
        }
        return this.proxyCacheStrategy;
    }

    public static void setSingletonInstance(@NonNull M3U8ParallelV2DLoader m3U8ParallelV2DLoader) {
        synchronized (M3U8ParallelV2DLoader.class) {
            if (singleton == null) {
                singleton = m3U8ParallelV2DLoader;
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
        for (M3U8DLoaderV2Task m3U8DLoaderV2Task : this.asyncM3u8Tasks) {
            if (m3U8DLoaderV2Task.getmDloadTaskInfo().getDownState() == 3 || m3U8DLoaderV2Task.getmDloadTaskInfo().getDownState() == 8) {
                i++;
            }
        }
        return i;
    }

    public synchronized void processCallWaitAndPause() {
        if (hasRunProcess()) {
            M3U8DLoaderV2Task querySortTopWaitAndPauseTask = this.mParallelQueueHelper.querySortTopWaitAndPauseTask();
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
            M3U8DLoaderV2Task querySortTopWaitTask = this.mParallelQueueHelper.querySortTopWaitTask();
            if (querySortTopWaitTask != null) {
                querySortTopWaitTask.start();
            }
        }
    }

    public synchronized void processCallAndPauseAnotherRunning(M3U8DLoaderV2Task m3U8DLoaderV2Task) {
        if (m3U8DLoaderV2Task != null) {
            if (!hasRunProcess()) {
                M3U8DLoaderV2Task querySortTopDownloadingTask = parallelQueueHelper().querySortTopDownloadingTask();
                if (querySortTopDownloadingTask != null) {
                    querySortTopDownloadingTask.pause();
                }
            }
            m3U8DLoaderV2Task.restart();
        }
    }

    public synchronized void processCallToPlaying() {
        M3U8DLoaderV2Task querySortTopPlaying = parallelQueueHelper().querySortTopPlaying();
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

    public List<M3U8DLoaderV2Task> queryAllTask() {
        List<M3U8DLoaderV2Task> arrayList = new ArrayList();
        arrayList.addAll(this.asyncM3u8Tasks);
        return arrayList;
    }

    @TaskState$AddTaskState
    public synchronized int addTask(M3U8DLoaderV2Task m3U8DLoaderV2Task) {
        int enqueueTask = enqueueTask(m3U8DLoaderV2Task);
        if (enqueueTask != 1) {
            return enqueueTask;
        }
        m3U8DLoaderV2Task.dloadTaskHelper().writeMovieInfoSDCard(m3U8DLoaderV2Task.getmDloadTaskInfo());
        m3U8DLoaderV2Task.loadM3U8();
        return enqueueTask;
    }

    public synchronized void addLocalTask(M3U8DLoaderV2Task m3U8DLoaderV2Task) {
        if (m3U8DLoaderV2Task != null) {
            this.asyncM3u8Tasks.add(m3U8DLoaderV2Task);
        }
    }

    @TaskState$AddTaskState
    public synchronized int enqueueTask(M3U8DLoaderV2Task m3U8DLoaderV2Task) {
        if (m3U8DLoaderV2Task == null) {
            return 2;
        }
        if (this.mParallelQueueHelper.queryNotCompleteTask().size() >= this.maxDownloadQueueCount) {
            return 6;
        }
        if (m3U8DLoaderV2Task.getmDloadTaskInfo() == null) {
            return 2;
        }
        if (m3U8DLoaderV2Task.dloadTaskHelper() == null) {
            return 2;
        }
        if (!this.mParallelQueueHelper.checkPermission()) {
            return 3;
        }
        if (!this.mParallelQueueHelper.checkSpace()) {
            return 4;
        }
        if (this.mParallelQueueHelper.existsTask(m3U8DLoaderV2Task)) {
            return 5;
        }
        this.asyncM3u8Tasks.add(m3U8DLoaderV2Task);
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
        r1 = (com.okdl.movie.download.m3u8.M3U8DLoaderV2Task) r1;	 Catch:{ all -> 0x002d }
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
        throw new UnsupportedOperationException("Method not decompiled: com.okdl.movie.download.m3u8.M3U8ParallelV2DLoader.deleteTaskById(java.lang.String):void");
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
        throw new UnsupportedOperationException("Method not decompiled: com.okdl.movie.download.m3u8.M3U8ParallelV2DLoader.deleteTaskByIds(java.lang.String[]):void");
    }

    public synchronized void deleteAllTask() {
        Iterator it = this.asyncM3u8Tasks.iterator();
        while (it.hasNext()) {
            M3U8DLoaderV2Task m3U8DLoaderV2Task = (M3U8DLoaderV2Task) it.next();
            it.remove();
            m3U8DLoaderV2Task.delete();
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
            M3U8DLoaderV2Task querySortBottomDownloadingTask = parallelQueueHelper().querySortBottomDownloadingTask();
            if (querySortBottomDownloadingTask != null) {
                querySortBottomDownloadingTask.pause();
                querySortBottomDownloadingTask.changeTaskState(2);
            }
        }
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

    public void setAlamCheckSDCardSize(long j) {
        if (j >= 1073741824) {
            this.mSDCardSpaceCheck.setAlarmSize(j);
        }
    }

    public SDCardSpaceCheck sdcardSpaceCheck() {
        return this.mSDCardSpaceCheck;
    }

    public ParallelQueueV2Helper parallelQueueHelper() {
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
}
