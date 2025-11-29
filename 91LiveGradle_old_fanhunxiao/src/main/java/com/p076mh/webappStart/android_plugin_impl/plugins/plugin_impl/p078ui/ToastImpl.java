package com.p076mh.webappStart.android_plugin_impl.plugins.plugin_impl.p078ui;

import android.text.TextUtils;
import com.gen.p060mh.webapps.Plugin;
import com.gen.p060mh.webapps.listener.BackListener;
import com.gen.p060mh.webapps.listener.IWebFragmentController;
import com.p076mh.webappStart.android_plugin_impl.beans.ToastParamsBean;
import com.p076mh.webappStart.android_plugin_impl.plugins.plugin_impl.base.BasePairSharePluginImpl;
import com.p076mh.webappStart.android_plugin_impl.plugins.plugin_impl.view.ToastView;
import com.p076mh.webappStart.util.MainHandler;
import com.p076mh.webappStart.view.WebViewFragmentController;

/* renamed from: com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.ui.ToastImpl */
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
                /* class com.p076mh.webappStart.android_plugin_impl.plugins.plugin_impl.p078ui.ToastImpl.C23041 */

                @Override // com.gen.p060mh.webapps.listener.BackListener
                public boolean onBackPressed() {
                    if (ToastImpl.this.webViewFragmentController == null) {
                        return false;
                    }
                    ToastImpl.this.hideLoadingWork();
                    return true;
                }
            });
            MainHandler.getInstance().post(new Runnable() {
                /* class com.p076mh.webappStart.android_plugin_impl.plugins.plugin_impl.p078ui.ToastImpl.RunnableC23052 */

                public void run() {
                    ToastView toastView = new ToastView(iWebFragmentController.getContext());
                    iWebFragmentController.getContentView().addView(toastView);
                    ToastImpl.this.webViewFragmentController = new WebViewFragmentController(iWebFragmentController, toastView);
                    toastView.init(iWebFragmentController, toastParamsBean);
                }
            });
            responseSuccess(pluginCallback);
            MainHandler.getInstance().postDelayed(new Runnable() {
                /* class com.p076mh.webappStart.android_plugin_impl.plugins.plugin_impl.p078ui.ToastImpl.RunnableC23063 */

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

    @Override // com.p076mh.webappStart.android_plugin_impl.plugins.plugin_impl.base.BasePluginImpl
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
