package com.p262mh.webappStart.android_plugin_impl.plugins.plugin_impl.download.general;

import com.gen.p172mh.webapps.Plugin;
import com.gen.p172mh.webapps.listener.IWebFragmentController;
import com.p262mh.webappStart.android_plugin_impl.beans.DownloadFileParamsBean;
import com.p262mh.webappStart.android_plugin_impl.beans.DownloadTaskParamsBean;
import com.p262mh.webappStart.android_plugin_impl.plugins.plugin_impl.download.DownloadTask;
import com.p262mh.webappStart.util.C8260l;
import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;
import java.util.Map;

@Deprecated
/* renamed from: com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.download.general.DownloadManager */
/* loaded from: classes4.dex */
public class DownloadManager {
    private static final DownloadManager ourInstance = new DownloadManager();
    private Map<String, DownloadTask> map = new HashMap();

    public static DownloadManager getInstance() {
        return ourInstance;
    }

    private DownloadManager() {
    }

    public void release() {
        this.map.clear();
    }

    public void download(DownloadFileParamsBean downloadFileParamsBean, IWebFragmentController iWebFragmentController, Plugin.AbstractC5681b bVar, Plugin.AbstractC5680a aVar) {
        DownloadTask downloadTask = new DownloadTask(downloadFileParamsBean, iWebFragmentController, bVar, aVar);
        this.map.put(downloadFileParamsBean.getDownloadID(), downloadTask);
        downloadTask.run();
    }

    public void downloadTaskControl(DownloadTaskParamsBean downloadTaskParamsBean) throws NoSuchMethodException, IllegalAccessException, InvocationTargetException {
        C8260l.m43323a(getClass(), this, downloadTaskParamsBean.getCall(), new Class[]{DownloadTaskParamsBean.class}, new Object[]{downloadTaskParamsBean});
    }

    public void abort(DownloadTaskParamsBean downloadTaskParamsBean) {
        DownloadTask downloadTask = this.map.get(downloadTaskParamsBean.getDownloadID());
        if (downloadTask != null) {
            downloadTask.abort();
        }
    }

    public void onHeadersReceived(DownloadTaskParamsBean downloadTaskParamsBean) {
        DownloadTask downloadTask = this.map.get(downloadTaskParamsBean.getDownloadID());
        if (downloadTask != null) {
            downloadTask.onHeadersReceived();
        }
    }

    public void offHeadersReceived(DownloadTaskParamsBean downloadTaskParamsBean) {
        DownloadTask downloadTask = this.map.get(downloadTaskParamsBean.getDownloadID());
        if (downloadTask != null) {
            downloadTask.offHeadersReceived();
        }
    }

    public void onProgressUpdate(DownloadTaskParamsBean downloadTaskParamsBean) {
        DownloadTask downloadTask = this.map.get(downloadTaskParamsBean.getDownloadID());
        if (downloadTask != null) {
            downloadTask.onProgressUpdate();
        }
    }

    public void offProgressUpdate(DownloadTaskParamsBean downloadTaskParamsBean) {
        DownloadTask downloadTask = this.map.get(downloadTaskParamsBean.getDownloadID());
        if (downloadTask != null) {
            downloadTask.offProgressUpdate();
        }
    }
}
