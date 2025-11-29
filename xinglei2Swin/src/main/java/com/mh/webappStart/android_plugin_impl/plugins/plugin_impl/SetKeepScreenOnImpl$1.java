package com.mh.webappStart.android_plugin_impl.plugins.plugin_impl;

import com.gen.mh.webapps.listener.IWebFragmentController;
import com.mh.webappStart.android_plugin_impl.beans.KeepScreenOnParamsBean;

class SetKeepScreenOnImpl$1 implements Runnable {
    final /* synthetic */ SetKeepScreenOnImpl this$0;
    final /* synthetic */ KeepScreenOnParamsBean val$paramsBean;
    final /* synthetic */ IWebFragmentController val$webViewFragment;

    SetKeepScreenOnImpl$1(SetKeepScreenOnImpl setKeepScreenOnImpl, IWebFragmentController iWebFragmentController, KeepScreenOnParamsBean keepScreenOnParamsBean) {
        this.this$0 = setKeepScreenOnImpl;
        this.val$webViewFragment = iWebFragmentController;
        this.val$paramsBean = keepScreenOnParamsBean;
    }

    public void run() {
        IWebFragmentController iWebFragmentController = this.val$webViewFragment;
        if (iWebFragmentController != null && iWebFragmentController.getActivity() != null) {
            if (this.val$webViewFragment.getActivity().getWindow() != null) {
                if (this.val$paramsBean.isKeepScreenOn()) {
                    this.val$webViewFragment.getActivity().getWindow().addFlags(128);
                } else {
                    this.val$webViewFragment.getActivity().getWindow().clearFlags(128);
                }
            }
        }
    }
}
