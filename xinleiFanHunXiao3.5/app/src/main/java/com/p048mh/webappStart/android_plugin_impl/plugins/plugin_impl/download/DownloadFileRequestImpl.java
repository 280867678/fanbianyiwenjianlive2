package com.p048mh.webappStart.android_plugin_impl.plugins.plugin_impl.download;

import com.gen.p031mh.webapps.Plugin;
import com.gen.p031mh.webapps.listener.IWebFragmentController;
import com.gen.p031mh.webapps.utils.Logger;
import com.p048mh.webappStart.android_plugin_impl.beans.DownloadFileParamsBean;
import com.p048mh.webappStart.android_plugin_impl.plugins.plugin_impl.base.BasePluginImpl;
import com.p048mh.webappStart.android_plugin_impl.plugins.plugin_impl.download.thread_pool_support.PoolDownloadManager;

/* renamed from: com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.download.DownloadFileRequestImpl */
/* loaded from: classes8.dex */
public class DownloadFileRequestImpl extends BasePluginImpl<DownloadFileParamsBean> {
    public void action(IWebFragmentController iWebFragmentController, DownloadFileParamsBean downloadFileParamsBean, Plugin.PluginCallback pluginCallback) throws Exception {
        String str = this.TAG;
        Logger.m1533i(str, "action: " + downloadFileParamsBean);
        PoolDownloadManager.getInstance().download(downloadFileParamsBean, iWebFragmentController, pluginCallback, this.executor);
    }
}
