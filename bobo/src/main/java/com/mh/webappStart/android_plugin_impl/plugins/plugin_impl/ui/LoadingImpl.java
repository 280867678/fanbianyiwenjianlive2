package com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.ui;

import com.gen.mh.webapps.Plugin;
import com.gen.mh.webapps.listener.BackListener;
import com.gen.mh.webapps.listener.IWebFragmentController;
import com.mh.webappStart.android_plugin_impl.beans.ShowLoadingParamsBean;
import com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.base.BasePairSharePluginImpl;
import com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.view.LoadingView;
import com.mh.webappStart.util.MainHandler;
import com.mh.webappStart.view.WebViewFragmentController;

public class LoadingImpl extends BasePairSharePluginImpl {
    private WebViewFragmentController webViewFragmentController;

    public LoadingImpl(Boolean bool) {
        super(bool.booleanValue());
    }

    public void baseAction(final IWebFragmentController iWebFragmentController, final Object obj, Plugin.PluginCallback pluginCallback) {
        if (this.isOn) {
            iWebFragmentController.addListener(new BackListener() {
                /* class com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.ui.LoadingImpl.AnonymousClass1 */

                @Override // com.gen.mh.webapps.listener.BackListener
                public boolean onBackPressed() {
                    if (LoadingImpl.this.webViewFragmentController == null) {
                        return false;
                    }
                    LoadingImpl.this.hideLoadingWork();
                    return true;
                }
            });
            MainHandler.getInstance().post(new Runnable() {
                /* class com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.ui.LoadingImpl.AnonymousClass2 */

                public void run() {
                    LoadingView loadingView = new LoadingView(iWebFragmentController.getContext());
                    iWebFragmentController.getContentView().addView(loadingView);
                    LoadingImpl.this.webViewFragmentController = new WebViewFragmentController(iWebFragmentController, loadingView);
                    loadingView.init((ShowLoadingParamsBean) obj);
                }
            });
            responseSuccess(pluginCallback);
            return;
        }
        hideLoadingWork();
        responseSuccess(pluginCallback);
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void hideLoadingWork() {
        WebViewFragmentController webViewFragmentController2 = this.webViewFragmentController;
        if (webViewFragmentController2 != null) {
            webViewFragmentController2.remove();
            this.webViewFragmentController = null;
        }
    }

    public void action3(IWebFragmentController iWebFragmentController, ShowLoadingParamsBean showLoadingParamsBean, Plugin.PluginCallback pluginCallback) {
        hideLoadingWork();
        baseAction(iWebFragmentController, showLoadingParamsBean, pluginCallback);
    }

    @Override // com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.base.BasePluginImpl
    public void action(IWebFragmentController iWebFragmentController, Object obj, Plugin.PluginCallback pluginCallback) {
        action3(iWebFragmentController, obj == null ? null : (ShowLoadingParamsBean) obj, pluginCallback);
    }
}
