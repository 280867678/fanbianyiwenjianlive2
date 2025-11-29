package com.mh.webappStart.android_plugin_impl.plugins.plugin_impl;

import android.view.View;
import com.gen.mh.webapps.listener.IWebFragmentController;

public class PreviewImageOnWebViewFragmentImpl$WebViewFragmentController {
    private View view;
    private IWebFragmentController webViewFragment;

    public PreviewImageOnWebViewFragmentImpl$WebViewFragmentController(IWebFragmentController iWebFragmentController, View view) {
        this.webViewFragment = iWebFragmentController;
        this.view = view;
    }

    public void remove() {
        this.webViewFragment.getContentView().removeView(this.view);
    }
}
