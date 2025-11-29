package com.p076mh.webappStart.android_plugin_impl.plugins.plugin_impl.download;

import java.util.ArrayList;
import java.util.List;

/* renamed from: com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.download.DownloadTaskObserver */
public class DownloadTaskObserver {
    private static final DownloadTaskObserver ourInstance = new DownloadTaskObserver();
    private List<DownloadTask> curRunningTaskList = new ArrayList();
    private OnDownloadTaskChangeListener onDownloadTaskChangeListener;

    /* renamed from: com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.download.DownloadTaskObserver$OnDownloadTaskChangeListener */
    public interface OnDownloadTaskChangeListener {
        void onDownloadTaskChanged(int i);
    }

    public static DownloadTaskObserver getInstance() {
        return ourInstance;
    }

    private DownloadTaskObserver() {
    }

    public void joinTask(DownloadTask downloadTask) {
        this.curRunningTaskList.add(downloadTask);
    }

    public void removeTask(DownloadTask downloadTask) {
        this.curRunningTaskList.remove(downloadTask);
        OnDownloadTaskChangeListener onDownloadTaskChangeListener2 = this.onDownloadTaskChangeListener;
        if (onDownloadTaskChangeListener2 != null) {
            onDownloadTaskChangeListener2.onDownloadTaskChanged(this.curRunningTaskList.size());
        }
    }

    public DownloadTask findSameUrlTask(String str) {
        for (DownloadTask downloadTask : this.curRunningTaskList) {
            if (downloadTask.getDownloadFileParamsBean().getUrl().equals(str)) {
                return downloadTask;
            }
        }
        return null;
    }

    public void setOnDownloadTaskChangeListener(OnDownloadTaskChangeListener onDownloadTaskChangeListener2) {
        this.onDownloadTaskChangeListener = onDownloadTaskChangeListener2;
    }

    public int getRunningTaskSize() {
        return this.curRunningTaskList.size();
    }
}
