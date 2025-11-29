package com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.download;

import com.gen.mh.webapps.Plugin.PluginCallback;
import com.gen.mh.webapps.listener.IWebFragmentController;
import com.mh.webappStart.android_plugin_impl.beans.DownloadTaskParamsBean;
import com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.base.BasePluginImpl;
import com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.download.thread_pool_support.PoolDownloadManager;

public class DownloadTaskActionImpl extends BasePluginImpl<DownloadTaskParamsBean> {
    public void action(IWebFragmentController iWebFragmentController, DownloadTaskParamsBean downloadTaskParamsBean, PluginCallback pluginCallback) {
        try {
            PoolDownloadManager.getInstance().downloadTaskControl(downloadTaskParamsBean);
            responseSuccess(pluginCallback);
        } catch (IWebFragmentController iWebFragmentController2) {
            iWebFragmentController2.printStackTrace();
        } catch (IWebFragmentController iWebFragmentController22) {
            iWebFragmentController22.printStackTrace();
        } catch (IWebFragmentController iWebFragmentController222) {
            iWebFragmentController222.printStackTrace();
        }
    }
}
