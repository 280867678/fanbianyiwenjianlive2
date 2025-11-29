package com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.ui;

import android.view.View;
import android.view.View.OnClickListener;
import androidx.appcompat.app.AlertDialog;
import com.gen.mh.webapps.Plugin.PluginCallback;
import java.util.Map;

class ShowModalImpl$2 implements OnClickListener {
    final /* synthetic */ ShowModalImpl this$0;
    final /* synthetic */ AlertDialog val$dialog;
    final /* synthetic */ Map val$map;
    final /* synthetic */ PluginCallback val$pluginCallback;

    ShowModalImpl$2(ShowModalImpl showModalImpl, AlertDialog alertDialog, Map map, PluginCallback pluginCallback) {
        this.this$0 = showModalImpl;
        this.val$dialog = alertDialog;
        this.val$map = map;
        this.val$pluginCallback = pluginCallback;
    }

    public void onClick(View view) {
        this.val$dialog.dismiss();
        this.val$map.put("confirm", Boolean.valueOf(true));
        this.this$0.responseSuccess(this.val$pluginCallback, this.val$map);
    }
}
