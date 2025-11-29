package com.mh.webappStart.android_plugin_impl.plugins.plugin_impl;

import com.gen.mh.webapp_extensions.rxpermission.RxPermissions;
import com.gen.mh.webapps.Plugin.PluginCallback;
import com.gen.mh.webapps.listener.IWebFragmentController;
import com.mh.webappStart.android_plugin_impl.beans.ScanCodeParamsBean;
import com.yanzhenjie.permission.Permission;

class ScanCodeImpl$1 implements Runnable {
    final /* synthetic */ ScanCodeImpl this$0;
    final /* synthetic */ ScanCodeParamsBean val$paramsBean;
    final /* synthetic */ PluginCallback val$pluginCallback;
    final /* synthetic */ IWebFragmentController val$webViewFragment;

    ScanCodeImpl$1(ScanCodeImpl scanCodeImpl, IWebFragmentController iWebFragmentController, ScanCodeParamsBean scanCodeParamsBean, PluginCallback pluginCallback) {
        this.this$0 = scanCodeImpl;
        this.val$webViewFragment = iWebFragmentController;
        this.val$paramsBean = scanCodeParamsBean;
        this.val$pluginCallback = pluginCallback;
    }

    public void run() {
        new RxPermissions(this.val$webViewFragment.getActivity()).request(new String[]{Permission.CAMERA}).subscribe(new ScanCodeImpl$1$1(this));
    }
}
