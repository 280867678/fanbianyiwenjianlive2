package com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.download;

import com.gen.mh.webapps.Plugin.PluginCallback;
import com.gen.mh.webapps.listener.IWebFragmentController;
import com.gen.mh.webapps.utils.Logger;
import com.mh.webappStart.android_plugin_impl.beans.DownloadFileParamsBean;
import com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.base.BasePluginImpl;
import com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.download.thread_pool_support.PoolDownloadManager;

public class DownloadFileRequestImpl extends BasePluginImpl<DownloadFileParamsBean> {
    public void action(IWebFragmentController iWebFragmentController, DownloadFileParamsBean downloadFileParamsBean, PluginCallback pluginCallback) throws Exception {
        String str = this.TAG;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("action: ");
        stringBuilder.append(downloadFileParamsBean);
        Logger.i(str, stringBuilder.toString());
        PoolDownloadManager.getInstance().download(downloadFileParamsBean, iWebFragmentController, pluginCallback, this.executor);
    }
}
