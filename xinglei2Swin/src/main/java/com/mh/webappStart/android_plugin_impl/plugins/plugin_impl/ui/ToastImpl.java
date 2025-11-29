package com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.ui;

import android.text.TextUtils;
import com.gen.mh.webapps.Plugin.PluginCallback;
import com.gen.mh.webapps.listener.BackListener;
import com.gen.mh.webapps.listener.IWebFragmentController;
import com.mh.webappStart.android_plugin_impl.beans.ToastParamsBean;
import com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.base.BasePairSharePluginImpl;
import com.mh.webappStart.util.MainHandler;
import com.mh.webappStart.view.WebViewFragmentController;

public class ToastImpl extends BasePairSharePluginImpl {
    private WebViewFragmentController webViewFragmentController;

    public void action2(IWebFragmentController iWebFragmentController, ToastParamsBean toastParamsBean, PluginCallback pluginCallback) {
    }

    public ToastImpl(Boolean bool) {
        super(bool.booleanValue());
    }

    public void baseAction(IWebFragmentController iWebFragmentController, ToastParamsBean toastParamsBean, PluginCallback pluginCallback) {
        if (!this.isOn) {
            hideLoadingWork();
            responseSuccess(pluginCallback);
        } else if (TextUtils.isEmpty(toastParamsBean.getTitle())) {
            responseFailure(pluginCallback);
        } else {
            iWebFragmentController.addListener(new BackListener() {
                public boolean onBackPressed() {
                    if (ToastImpl.this.webViewFragmentController == null) {
                        return false;
                    }
                    ToastImpl.this.hideLoadingWork();
                    return true;
                }
            });
            MainHandler.getInstance().post(new ToastImpl$2(this, iWebFragmentController, toastParamsBean));
            responseSuccess(pluginCallback);
            MainHandler.getInstance().postDelayed(new ToastImpl$3(this), (long) toastParamsBean.getDuration());
        }
    }

    public void action3(IWebFragmentController iWebFragmentController, ToastParamsBean toastParamsBean, PluginCallback pluginCallback) {
        hideLoadingWork();
        baseAction(iWebFragmentController, toastParamsBean, pluginCallback);
    }

    public void action(IWebFragmentController iWebFragmentController, Object obj, PluginCallback pluginCallback) {
        action3(iWebFragmentController, obj == null ? null : (ToastParamsBean) obj, pluginCallback);
    }

    private void hideLoadingWork() {
        WebViewFragmentController webViewFragmentController = this.webViewFragmentController;
        if (webViewFragmentController != null) {
            webViewFragmentController.remove();
            this.webViewFragmentController = null;
        }
    }
}
