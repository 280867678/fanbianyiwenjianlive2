package com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.download.thread_pool_support;

import android.util.Log;
import com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.download.DownloadTaskObserver.OnDownloadTaskChangeListener;

class DownloadTaskPool$2 implements OnDownloadTaskChangeListener {
    final /* synthetic */ DownloadTaskPool this$0;

    DownloadTaskPool$2(DownloadTaskPool downloadTaskPool) {
        this.this$0 = downloadTaskPool;
    }

    public void onDownloadTaskChanged(int i) {
        if (i < DownloadTaskPool.access$000(this.this$0)) {
            Log.e("DownloadTaskPool", "下载完毕:，尝试执行队列任务...");
            DownloadTaskPool.access$100(this.this$0).next();
        }
    }
}
