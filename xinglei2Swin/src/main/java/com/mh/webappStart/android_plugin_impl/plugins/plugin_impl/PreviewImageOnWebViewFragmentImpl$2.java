package com.mh.webappStart.android_plugin_impl.plugins.plugin_impl;

import android.view.View;
import com.gen.mh.webapps.listener.IWebFragmentController;
import com.mh.webappStart.android_plugin_impl.beans.PreviewImageParamsBean;
import com.mh.webappStart.view.CZImagePreviewOnWebViewFragment;

class PreviewImageOnWebViewFragmentImpl$2 implements Runnable {
    final /* synthetic */ PreviewImageOnWebViewFragmentImpl this$0;
    final /* synthetic */ PreviewImageParamsBean val$paramsBean;
    final /* synthetic */ IWebFragmentController val$webViewFragment;

    PreviewImageOnWebViewFragmentImpl$2(PreviewImageOnWebViewFragmentImpl previewImageOnWebViewFragmentImpl, IWebFragmentController iWebFragmentController, PreviewImageParamsBean previewImageParamsBean) {
        this.this$0 = previewImageOnWebViewFragmentImpl;
        this.val$webViewFragment = iWebFragmentController;
        this.val$paramsBean = previewImageParamsBean;
    }

    public void run() {
        View cZImagePreviewOnWebViewFragment = new CZImagePreviewOnWebViewFragment(this.val$webViewFragment.getContext());
        this.val$webViewFragment.getContentView().addView(cZImagePreviewOnWebViewFragment);
        PreviewImageOnWebViewFragmentImpl.access$002(this.this$0, new PreviewImageOnWebViewFragmentImpl$WebViewFragmentController(this.val$webViewFragment, cZImagePreviewOnWebViewFragment));
        cZImagePreviewOnWebViewFragment.init(PreviewImageOnWebViewFragmentImpl.access$000(this.this$0), this.val$webViewFragment, this.val$paramsBean);
    }
}
