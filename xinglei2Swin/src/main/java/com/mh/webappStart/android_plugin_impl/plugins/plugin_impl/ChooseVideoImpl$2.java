package com.mh.webappStart.android_plugin_impl.plugins.plugin_impl;

import com.gen.mh.webapp_extensions.rxpermission.RxPermissions;
import com.gen.mh.webapps.Plugin.PluginCallback;
import com.gen.mh.webapps.listener.IWebFragmentController;
import com.mh.webappStart.android_plugin_impl.beans.ChooseVideoParamsBean;
import com.yanzhenjie.permission.Permission;

class ChooseVideoImpl$2 implements Runnable {
    final /* synthetic */ ChooseVideoImpl this$0;
    final /* synthetic */ ChooseVideoParamsBean val$chooseVideoParamsBean;
    final /* synthetic */ PluginCallback val$pluginCallback;
    final /* synthetic */ IWebFragmentController val$webViewFragment;

    ChooseVideoImpl$2(ChooseVideoImpl chooseVideoImpl, IWebFragmentController iWebFragmentController, ChooseVideoParamsBean chooseVideoParamsBean, PluginCallback pluginCallback) {
        this.this$0 = chooseVideoImpl;
        this.val$webViewFragment = iWebFragmentController;
        this.val$chooseVideoParamsBean = chooseVideoParamsBean;
        this.val$pluginCallback = pluginCallback;
    }

    public void run() {
        new RxPermissions(this.val$webViewFragment.getActivity()).request(new String[]{Permission.CAMERA}).subscribe(new ChooseVideoImpl$2$1(this));
    }
}
