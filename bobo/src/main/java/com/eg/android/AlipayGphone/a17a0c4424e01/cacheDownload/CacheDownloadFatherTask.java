package com.eg.android.AlipayGphone.a17a0c4424e01.cacheDownload;

import android.util.Log;
import com.liulishuo.okdownload.DownloadTask;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class CacheDownloadFatherTask implements CacheDownloadSimpleListener {
    private static String downingFileExtName = ".download";
    private static String tag = "CacheDownloadFatherTask";
    private File cacheChildrenFile;
    private String cacheChildrenPath;
    private List<CacheDownloadChildTask> childrenTasks = new ArrayList(100);
    private CacheDownloadChildTask currentChildTask;
    private DownloadTask downloadTask;
    private double downloadedBytes;
    private int downloadedCount = 0;
    private boolean error;
    private boolean finished;
    private String id;
    private CacheDownloadListener listener;
    private int retryCount = 3;
    private Map<String, CacheDownloadFatherTask> runningTaskMap;
    private double totalBytes;
    private int totalCount = 0;

    public CacheDownloadFatherTask(String str, double d, int i, String str2, int i2, List<CacheDownloadChildTask> list, Map<String, CacheDownloadFatherTask> map) {
        this.id = str;
        this.totalBytes = d;
        this.downloadedCount = i;
        this.cacheChildrenPath = str2;
        this.retryCount = i2;
        this.childrenTasks = list;
        this.cacheChildrenFile = new File(str2);
        this.totalCount = list.size();
        this.downloadedBytes = calcSize();
    }

    private double calcSize() {
        File[] listFiles = this.cacheChildrenFile.listFiles();
        Log.d(tag, "下载文件总数：" + listFiles.length);
        double d = 0.0d;
        for (File file : listFiles) {
            double length = (double) file.length();
            Double.isNaN(length);
            d += length;
        }
        Log.d(tag, "下载完成" + ((d / 1024.0d) / 1024.0d) + "m");
        return d;
    }

    public synchronized void execute() {
        CacheDownloadChildTask next = next();
        Log.d(tag, "准备下载");
        if (next != null) {
            this.currentChildTask = next;
            this.listener = new CacheDownloadListener(this.retryCount, next, this);
            startDownloadTask();
        } else {
            success();
        }
    }

    private void startDownloadTask() {
        if (!this.error) {
            Log.d(tag, this.currentChildTask.getUri());
            Log.d(tag, this.currentChildTask.getSaveName());
            DownloadTask.Builder builder = new DownloadTask.Builder(this.currentChildTask.getUri(), this.cacheChildrenFile);
            this.downloadTask = builder.setFilename(this.currentChildTask.getSaveName() + downingFileExtName).setMinIntervalMillisCallbackProcess(30).setPassIfAlreadyCompleted(false).build();
            this.downloadTask.enqueue(this.listener);
        }
    }

    private void success() {
        this.finished = true;
        removeTask();
    }

    private void failure() {
        Log.d(tag, "下载失败");
        this.error = true;
        removeTask();
    }

    private void removeTask() {
        Map<String, CacheDownloadFatherTask> map = this.runningTaskMap;
        if (map != null) {
            map.remove(this.id);
        }
    }

    public synchronized void stop() {
        if (this.downloadTask != null) {
            this.downloadTask.cancel();
        }
    }

    private CacheDownloadChildTask next() {
        for (CacheDownloadChildTask cacheDownloadChildTask : this.childrenTasks) {
            if (!cacheDownloadChildTask.isExecuted()) {
                return cacheDownloadChildTask;
            }
        }
        return null;
    }

    @Override // com.eg.android.AlipayGphone.a17a0c4424e01.cacheDownload.CacheDownloadSimpleListener
    public synchronized void onChildTaskSuccess() {
        String str = this.cacheChildrenPath + "/" + this.currentChildTask.getSaveName();
        new File(str + downingFileExtName).renameTo(new File(str));
        this.currentChildTask.setFinished(true);
        this.currentChildTask.setExecuted(true);
        this.downloadedCount = this.downloadedCount + 1;
        calcSize();
        execute();
    }

    @Override // com.eg.android.AlipayGphone.a17a0c4424e01.cacheDownload.CacheDownloadSimpleListener
    public synchronized void onEveryTimeFailure(int i) {
        startDownloadTask();
    }

    @Override // com.eg.android.AlipayGphone.a17a0c4424e01.cacheDownload.CacheDownloadSimpleListener
    public synchronized void onChildTaskFailure() {
        this.currentChildTask.setFinished(false);
        this.currentChildTask.setExecuted(true);
        calcSize();
        failure();
    }
}
