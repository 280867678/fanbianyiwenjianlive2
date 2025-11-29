package com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.ui;

import com.gen.mh.webapps.Plugin.PluginCallback;
import com.gen.mh.webapps.listener.BackListener;
import com.gen.mh.webapps.listener.IWebFragmentController;
import com.mh.webappStart.android_plugin_impl.beans.ShowLoadingParamsBean;
import com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.base.BasePairSharePluginImpl;
import com.mh.webappStart.util.MainHandler;
import com.mh.webappStart.view.WebViewFragmentController;

public class LoadingImpl extends BasePairSharePluginImpl {
    private WebViewFragmentController webViewFragmentController;

    public LoadingImpl(Boolean bool) {
        super(bool.booleanValue());
    }

    public void baseAction(IWebFragmentController iWebFragmentController, Object obj, PluginCallback pluginCallback) {
        if (this.isOn) {
            iWebFragmentController.addListener(new BackListener() {
                public boolean onBackPressed() {
                    if (LoadingImpl.this.webViewFragmentController == null) {
                        return false;
                    }
                    LoadingImpl.this.hideLoadingWork();
                    return true;
                }
            });
            MainHandler.getInstance().post(new LoadingImpl$2(this, iWebFragmentController, obj));
            responseSuccess(pluginCallback);
            return;
        }
        hideLoadingWork();
        responseSuccess(pluginCallback);
    }

    private void hideLoadingWork() {
        WebViewFragmentController webViewFragmentController = this.webViewFragmentController;
        if (webViewFragmentController != null) {
            webViewFragmentController.remove();
            this.webViewFragmentController = null;
        }
    }

    public void action3(IWebFragmentController iWebFragmentController, ShowLoadingParamsBean showLoadingParamsBean, PluginCallback pluginCallback) {
        hideLoadingWork();
        baseAction(iWebFragmentController, showLoadingParamsBean, pluginCallback);
    }

    public void action(IWebFragmentController iWebFragmentController, Object obj, PluginCallback pluginCallback) {
        action3(iWebFragmentController, obj == null ? null : (ShowLoadingParamsBean) obj, pluginCallback);
    }
}
