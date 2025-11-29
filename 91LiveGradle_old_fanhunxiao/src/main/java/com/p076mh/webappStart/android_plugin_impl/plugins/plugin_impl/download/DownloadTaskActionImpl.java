package com.p076mh.webappStart.android_plugin_impl.plugins.plugin_impl.download;

import com.gen.p060mh.webapps.Plugin;
import com.gen.p060mh.webapps.listener.IWebFragmentController;
import com.p076mh.webappStart.android_plugin_impl.beans.DownloadTaskParamsBean;
import com.p076mh.webappStart.android_plugin_impl.plugins.plugin_impl.base.BasePluginImpl;
import com.p076mh.webappStart.android_plugin_impl.plugins.plugin_impl.download.thread_pool_support.PoolDownloadManager;
import java.lang.reflect.InvocationTargetException;

/* renamed from: com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.download.DownloadTaskActionImpl */
public class DownloadTaskActionImpl extends BasePluginImpl<DownloadTaskParamsBean> {
    public void action(IWebFragmentController iWebFragmentController, DownloadTaskParamsBean downloadTaskParamsBean, Plugin.PluginCallback pluginCallback) {
        try {
            PoolDownloadManager.getInstance().downloadTaskControl(downloadTaskParamsBean);
            responseSuccess(pluginCallback);
        } catch (NoSuchMethodException e) {
            e.printStackTrace();
        } catch (IllegalAccessException e2) {
            e2.printStackTrace();
        } catch (InvocationTargetException e3) {
            e3.printStackTrace();
        }
    }
}
