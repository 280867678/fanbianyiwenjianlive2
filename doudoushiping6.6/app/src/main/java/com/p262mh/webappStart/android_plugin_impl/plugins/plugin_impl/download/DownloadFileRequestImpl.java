package com.p262mh.webappStart.android_plugin_impl.plugins.plugin_impl.download;

import com.gen.p172mh.webapps.Plugin;
import com.gen.p172mh.webapps.listener.IWebFragmentController;
import com.gen.p172mh.webapps.utils.Logger;
import com.p262mh.webappStart.android_plugin_impl.beans.DownloadFileParamsBean;
import com.p262mh.webappStart.android_plugin_impl.plugins.plugin_impl.base.BasePluginImpl;
import com.p262mh.webappStart.android_plugin_impl.plugins.plugin_impl.download.thread_pool_support.PoolDownloadManager;

/* renamed from: com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.download.DownloadFileRequestImpl */
/* loaded from: classes4.dex */
public class DownloadFileRequestImpl extends BasePluginImpl<DownloadFileParamsBean> {
    public void action(IWebFragmentController iWebFragmentController, DownloadFileParamsBean downloadFileParamsBean, Plugin.AbstractC5681b bVar) throws Exception {
        String str = this.TAG;
        Logger.m51440i(str, "action: " + downloadFileParamsBean);
        PoolDownloadManager.getInstance().download(downloadFileParamsBean, iWebFragmentController, bVar, this.executor);
    }
}
