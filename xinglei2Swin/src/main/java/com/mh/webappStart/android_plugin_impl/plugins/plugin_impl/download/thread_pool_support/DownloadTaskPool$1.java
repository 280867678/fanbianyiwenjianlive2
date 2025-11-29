package com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.download.thread_pool_support;

import com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.download.DownloadTask;
import com.mh.webappStart.util.queue.AbsQueueTaskHelper.OnTaskActivateListener;
import com.mh.webappStart.util.thread.ThreadManager;

class DownloadTaskPool$1 implements OnTaskActivateListener<DownloadTask> {
    final /* synthetic */ DownloadTaskPool this$0;

    DownloadTaskPool$1(DownloadTaskPool downloadTaskPool) {
        this.this$0 = downloadTaskPool;
    }

    public void onTaskActivate(DownloadTask downloadTask) {
        ThreadManager.getInstance().executeTaskWithoutException(downloadTask);
    }
}
