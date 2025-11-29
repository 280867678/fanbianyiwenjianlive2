package com.okdl.movie.download;

import android.util.ArrayMap;
import android.util.Log;
import androidx.annotation.NonNull;
import com.common.use.util.FileUtils;
import com.common.use.util.PathUtils;
import com.common.use.util.StringUtils;
import com.liulishuo.okdownload.core.Util;
import com.okdl.movie.download.api.SDCardSpaceCheck;
import com.okdl.movie.download.api.TaskState;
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

/* loaded from: classes7.dex */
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

    public static M3U8ParallelDloader getSingleton() {
        return singleton;
    }

    private M3U8ParallelDloader() {
        this.maxParallelRunningCount = 3;
        this.maxDownloadQueueCount = 30;
        this.minIntervalMillisCallbackProcess = 1000;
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
        if (map != null && map.size() != 0) {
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
            try {
                if (m3U8ParallelDloader != null) {
                    if (!(singleton == null || singleton.proxyCacheStrategy == null)) {
                        m3U8ParallelDloader.proxyCacheStrategy = singleton.proxyCacheStrategy;
                    }
                    singleton = m3U8ParallelDloader;
                } else {
                    throw new IllegalArgumentException("M3U8ParallelDloader must be null.");
                }
            } catch (Throwable th) {
                throw th;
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
                Log.i("HHH", "start new task:" + querySortTopWaitAndPauseTask.getId());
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
        M3U8DloaderTask querySortTopDownloadingTask;
        if (m3U8DloaderTask != null) {
            if (!hasRunProcess() && (querySortTopDownloadingTask = parallelQueueHelper().querySortTopDownloadingTask()) != null) {
                querySortTopDownloadingTask.pause();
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
        return runningAsyncSize() < this.maxParallelRunningCount;
    }

    public List<M3U8DloaderTask> queryAllTask() {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.asyncM3u8Tasks);
        return arrayList;
    }

    @TaskState.AddTaskState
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

    @TaskState.AddTaskState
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

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0025, code lost:
        r0.remove();
        r1.delete();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized void deleteTaskById(java.lang.String r4) {
        /*
            r3 = this;
            monitor-enter(r3)
            boolean r0 = com.common.use.util.StringUtils.isEmpty(r4)     // Catch: all -> 0x002d
            if (r0 == 0) goto L_0x0009
            monitor-exit(r3)
            return
        L_0x0009:
            java.util.List<com.okdl.movie.download.M3U8DloaderTask> r0 = r3.asyncM3u8Tasks     // Catch: all -> 0x002d
            java.util.Iterator r0 = r0.iterator()     // Catch: all -> 0x002d
        L_0x000f:
            boolean r1 = r0.hasNext()     // Catch: all -> 0x002d
            if (r1 == 0) goto L_0x002b
            java.lang.Object r1 = r0.next()     // Catch: all -> 0x002d
            com.okdl.movie.download.M3U8DloaderTask r1 = (com.okdl.movie.download.M3U8DloaderTask) r1     // Catch: all -> 0x002d
            java.lang.String r2 = r1.getId()     // Catch: all -> 0x002d
            boolean r2 = com.common.use.util.StringUtils.equalsIgnoreCase(r2, r4)     // Catch: all -> 0x002d
            if (r2 == 0) goto L_0x000f
            r0.remove()     // Catch: all -> 0x002d
            r1.delete()     // Catch: all -> 0x002d
        L_0x002b:
            monitor-exit(r3)
            return
        L_0x002d:
            r4 = move-exception
            monitor-exit(r3)
            goto L_0x0031
        L_0x0030:
            throw r4
        L_0x0031:
            goto L_0x0030
        */
        throw new UnsupportedOperationException("Method not decompiled: com.okdl.movie.download.M3U8ParallelDloader.deleteTaskById(java.lang.String):void");
    }

    public synchronized void deleteTaskByIds(String[] strArr) {
        if (strArr != null) {
            if (strArr.length != 0) {
                for (String str : strArr) {
                    deleteTaskById(str);
                }
            }
        }
    }

    public synchronized void deleteAllTask() {
        Iterator<M3U8DloaderTask> it2 = this.asyncM3u8Tasks.iterator();
        while (it2.hasNext()) {
            it2.remove();
            it2.next().delete();
        }
    }

    public void notifyDloadParallelRunningCount(int i) {
        int maxParallelRunningCount = getMaxParallelRunningCount() - i;
        if (maxParallelRunningCount != 0) {
            setMaxParallelRunningCount(i);
            if (maxParallelRunningCount > 0) {
                int runningAsyncSize = runningAsyncSize() - i;
                if (runningAsyncSize > 0) {
                    processMultiPause(runningAsyncSize);
                    return;
                }
                return;
            }
            processMultiCalls(Math.abs(runningAsyncSize() - i));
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

    /* loaded from: classes7.dex */
    public static class Builder {
        private String rootPath;
        private int maxParallelRunningCount = 3;
        private int maxDownloadQueueCount = 30;
        private boolean wifiRequired = false;
        private Integer minIntervalMillisCallbackProcess = 1000;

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
                this.rootPath = PathUtils.getExternalStoragePath() + File.separator + "hlw-m3u8-dloader" + File.separator;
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
}
