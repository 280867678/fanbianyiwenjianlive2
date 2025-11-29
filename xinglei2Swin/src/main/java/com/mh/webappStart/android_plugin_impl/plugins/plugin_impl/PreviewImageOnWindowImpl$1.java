package com.mh.webappStart.android_plugin_impl.plugins.plugin_impl;

import android.util.Pair;
import android.view.View;
import android.view.WindowManager;
import android.view.WindowManager.LayoutParams;
import com.gen.mh.webapps.listener.IWebFragmentController;
import com.mh.webappStart.android_plugin_impl.beans.PreviewImageParamsBean;
import com.mh.webappStart.view.CZImagePreviewOnWindow;

class PreviewImageOnWindowImpl$1 implements Runnable {
    final /* synthetic */ PreviewImageOnWindowImpl this$0;
    final /* synthetic */ PreviewImageParamsBean val$paramsBean;
    final /* synthetic */ IWebFragmentController val$webViewFragment;

    PreviewImageOnWindowImpl$1(PreviewImageOnWindowImpl previewImageOnWindowImpl, IWebFragmentController iWebFragmentController, PreviewImageParamsBean previewImageParamsBean) {
        this.this$0 = previewImageOnWindowImpl;
        this.val$webViewFragment = iWebFragmentController;
        this.val$paramsBean = previewImageParamsBean;
    }

    public void run() {
        Pair access$000 = PreviewImageOnWindowImpl.access$000(this.this$0, this.val$webViewFragment);
        PreviewImageOnWindowImpl.access$102(this.this$0, (WindowManager) access$000.first);
        LayoutParams layoutParams = (LayoutParams) access$000.second;
        View cZImagePreviewOnWindow = new CZImagePreviewOnWindow(this.val$webViewFragment.getContext());
        PreviewImageOnWindowImpl.access$100(this.this$0).addView(cZImagePreviewOnWindow, layoutParams);
        PreviewImageOnWindowImpl.access$100(this.this$0).updateViewLayout(cZImagePreviewOnWindow, layoutParams);
        cZImagePreviewOnWindow.init(new PreviewImageOnWindowImpl$WindowViewController(PreviewImageOnWindowImpl.access$100(this.this$0), cZImagePreviewOnWindow), this.val$webViewFragment, this.val$paramsBean);
    }
}
