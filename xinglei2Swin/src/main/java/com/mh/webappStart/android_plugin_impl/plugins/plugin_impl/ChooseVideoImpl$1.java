package com.mh.webappStart.android_plugin_impl.plugins.plugin_impl;

import android.content.DialogInterface;
import android.content.DialogInterface.OnClickListener;
import com.gen.mh.webapps.Plugin.PluginCallback;
import com.gen.mh.webapps.listener.IWebFragmentController;
import com.mh.webappStart.android_plugin_impl.beans.ChooseVideoParamsBean;

class ChooseVideoImpl$1 implements OnClickListener {
    final /* synthetic */ ChooseVideoImpl this$0;
    final /* synthetic */ ChooseVideoParamsBean val$chooseVideoParamsBean;
    final /* synthetic */ PluginCallback val$pluginCallback;
    final /* synthetic */ IWebFragmentController val$webViewFragment;

    ChooseVideoImpl$1(ChooseVideoImpl chooseVideoImpl, IWebFragmentController iWebFragmentController, ChooseVideoParamsBean chooseVideoParamsBean, PluginCallback pluginCallback) {
        this.this$0 = chooseVideoImpl;
        this.val$webViewFragment = iWebFragmentController;
        this.val$chooseVideoParamsBean = chooseVideoParamsBean;
        this.val$pluginCallback = pluginCallback;
    }

    public void onClick(DialogInterface dialogInterface, int i) {
        if (i == 0) {
            ChooseVideoImpl.access$000(this.this$0, this.val$webViewFragment, this.val$chooseVideoParamsBean, this.val$pluginCallback);
        } else {
            ChooseVideoImpl.access$100(this.this$0, this.val$webViewFragment, this.val$chooseVideoParamsBean, this.val$pluginCallback);
        }
    }
}
