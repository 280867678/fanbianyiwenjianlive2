package com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.ui;

import android.view.View;
import com.gen.mh.webapps.listener.IWebFragmentController;
import com.mh.webappStart.android_plugin_impl.beans.ToastParamsBean;
import com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.view.ToastView;
import com.mh.webappStart.view.WebViewFragmentController;

class ToastImpl$2 implements Runnable {
    final /* synthetic */ ToastImpl this$0;
    final /* synthetic */ ToastParamsBean val$toastParamsBean;
    final /* synthetic */ IWebFragmentController val$webViewFragment;

    ToastImpl$2(ToastImpl toastImpl, IWebFragmentController iWebFragmentController, ToastParamsBean toastParamsBean) {
        this.this$0 = toastImpl;
        this.val$webViewFragment = iWebFragmentController;
        this.val$toastParamsBean = toastParamsBean;
    }

    public void run() {
        View toastView = new ToastView(this.val$webViewFragment.getContext());
        this.val$webViewFragment.getContentView().addView(toastView);
        ToastImpl.access$002(this.this$0, new WebViewFragmentController(this.val$webViewFragment, toastView));
        toastView.init(this.val$webViewFragment, this.val$toastParamsBean);
    }
}
