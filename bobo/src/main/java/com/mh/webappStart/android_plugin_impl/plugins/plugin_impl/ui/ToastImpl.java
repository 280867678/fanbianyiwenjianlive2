package com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.ui;

import android.text.TextUtils;
import com.gen.mh.webapps.Plugin;
import com.gen.mh.webapps.listener.BackListener;
import com.gen.mh.webapps.listener.IWebFragmentController;
import com.mh.webappStart.android_plugin_impl.beans.ToastParamsBean;
import com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.base.BasePairSharePluginImpl;
import com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.view.ToastView;
import com.mh.webappStart.util.MainHandler;
import com.mh.webappStart.view.WebViewFragmentController;

public class ToastImpl extends BasePairSharePluginImpl {
    private WebViewFragmentController webViewFragmentController;

    public void action2(IWebFragmentController iWebFragmentController, ToastParamsBean toastParamsBean, Plugin.PluginCallback pluginCallback) {
    }

    public ToastImpl(Boolean bool) {
        super(bool.booleanValue());
    }

    public void baseAction(final IWebFragmentController iWebFragmentController, final ToastParamsBean toastParamsBean, Plugin.PluginCallback pluginCallback) {
        if (!this.isOn) {
            hideLoadingWork();
            responseSuccess(pluginCallback);
        } else if (TextUtils.isEmpty(toastParamsBean.getTitle())) {
            responseFailure(pluginCallback);
        } else {
            iWebFragmentController.addListener(new BackListener() {
                /* class com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.ui.ToastImpl.AnonymousClass1 */

                @Override // com.gen.mh.webapps.listener.BackListener
                public boolean onBackPressed() {
                    if (ToastImpl.this.webViewFragmentController == null) {
                        return false;
                    }
                    ToastImpl.this.hideLoadingWork();
                    return true;
                }
            });
            MainHandler.getInstance().post(new Runnable() {
                /* class com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.ui.ToastImpl.AnonymousClass2 */

                public void run() {
                    ToastView toastView = new ToastView(iWebFragmentController.getContext());
                    iWebFragmentController.getContentView().addView(toastView);
                    ToastImpl.this.webViewFragmentController = new WebViewFragmentController(iWebFragmentController, toastView);
                    toastView.init(iWebFragmentController, toastParamsBean);
                }
            });
            responseSuccess(pluginCallback);
            MainHandler.getInstance().postDelayed(new Runnable() {
                /* class com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.ui.ToastImpl.AnonymousClass3 */

                public void run() {
                    ToastImpl.this.hideLoadingWork();
                }
            }, (long) toastParamsBean.getDuration());
        }
    }

    public void action3(IWebFragmentController iWebFragmentController, ToastParamsBean toastParamsBean, Plugin.PluginCallback pluginCallback) {
        hideLoadingWork();
        baseAction(iWebFragmentController, toastParamsBean, pluginCallback);
    }

    @Override // com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.base.BasePluginImpl
    public void action(IWebFragmentController iWebFragmentController, Object obj, Plugin.PluginCallback pluginCallback) {
        action3(iWebFragmentController, obj == null ? null : (ToastParamsBean) obj, pluginCallback);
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
}
