package com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.download.thread_pool_support;

import android.util.Log;
import com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.download.DownloadTask;
import com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.download.DownloadTaskObserver;
import com.mh.webappStart.util.thread.ThreadManager;

public class DownloadTaskPool {
    private static final String TAG = "DownloadTaskPool";
    private int coreTaskSize;
    private final DownloadTaskQueueTaskHelper downloadTaskQueueTaskHelper;
    private int maximumTaskSize;

    public DownloadTaskPool() {
        this.coreTaskSize = 10;
        this.maximumTaskSize = 20;
        this.downloadTaskQueueTaskHelper = new DownloadTaskQueueTaskHelper();
        this.downloadTaskQueueTaskHelper.init();
        this.downloadTaskQueueTaskHelper.setOnTaskActivateListener(new DownloadTaskPool$1(this));
        DownloadTaskObserver.getInstance().setOnDownloadTaskChangeListener(new DownloadTaskPool$2(this));
    }

    public DownloadTaskPool(int i, int i2) {
        this();
        this.coreTaskSize = i;
        this.maximumTaskSize = i2;
    }

    public void execute(DownloadTask downloadTask) throws Exception {
        int runningTaskSize = DownloadTaskObserver.getInstance().getRunningTaskSize();
        int i = this.coreTaskSize;
        if (runningTaskSize < i) {
            ThreadManager.getInstance().executeTask(downloadTask);
            return;
        }
        i += this.downloadTaskQueueTaskHelper.getQueueSize();
        runningTaskSize = this.maximumTaskSize;
        String str = TAG;
        if (i < runningTaskSize) {
            Log.e(str, "超过核心线程数，加入缓冲队列，等待执行...");
            this.downloadTaskQueueTaskHelper.join(downloadTask);
            return;
        }
        downloadTask = "下载任务已经达到最大上限";
        Log.e(str, downloadTask);
        throw new Exception(downloadTask);
    }
}
