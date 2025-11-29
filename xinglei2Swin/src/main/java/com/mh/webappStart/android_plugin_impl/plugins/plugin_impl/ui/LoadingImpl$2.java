package com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.ui;

import android.view.View;
import com.gen.mh.webapps.listener.IWebFragmentController;
import com.mh.webappStart.android_plugin_impl.beans.ShowLoadingParamsBean;
import com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.view.LoadingView;
import com.mh.webappStart.view.WebViewFragmentController;

class LoadingImpl$2 implements Runnable {
    final /* synthetic */ LoadingImpl this$0;
    final /* synthetic */ Object val$paramsBean;
    final /* synthetic */ IWebFragmentController val$webViewFragment;

    LoadingImpl$2(LoadingImpl loadingImpl, IWebFragmentController iWebFragmentController, Object obj) {
        this.this$0 = loadingImpl;
        this.val$webViewFragment = iWebFragmentController;
        this.val$paramsBean = obj;
    }

    public void run() {
        View loadingView = new LoadingView(this.val$webViewFragment.getContext());
        this.val$webViewFragment.getContentView().addView(loadingView);
        LoadingImpl.access$002(this.this$0, new WebViewFragmentController(this.val$webViewFragment, loadingView));
        loadingView.init((ShowLoadingParamsBean) this.val$paramsBean);
    }
}
