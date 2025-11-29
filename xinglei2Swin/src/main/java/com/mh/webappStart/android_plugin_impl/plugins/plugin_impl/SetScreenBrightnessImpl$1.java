package com.mh.webappStart.android_plugin_impl.plugins.plugin_impl;

import com.gen.mh.webapps.listener.IWebFragmentController;
import com.mh.webappStart.android_plugin_impl.beans.ScreenBrightnessParamsBean;
import com.mh.webappStart.util.GlobalMagicJavaUtil;

class SetScreenBrightnessImpl$1 implements Runnable {
    final /* synthetic */ SetScreenBrightnessImpl this$0;
    final /* synthetic */ ScreenBrightnessParamsBean val$paramsBean;
    final /* synthetic */ IWebFragmentController val$webViewFragment;

    SetScreenBrightnessImpl$1(SetScreenBrightnessImpl setScreenBrightnessImpl, IWebFragmentController iWebFragmentController, ScreenBrightnessParamsBean screenBrightnessParamsBean) {
        this.this$0 = setScreenBrightnessImpl;
        this.val$webViewFragment = iWebFragmentController;
        this.val$paramsBean = screenBrightnessParamsBean;
    }

    public void run() {
        GlobalMagicJavaUtil.setWindowBrightnessForWx(this.val$webViewFragment.getActivity(), this.val$paramsBean.getValue().floatValue());
    }
}
