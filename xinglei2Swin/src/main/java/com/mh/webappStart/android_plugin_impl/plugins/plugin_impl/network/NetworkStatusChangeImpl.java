package com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.network;

import android.content.IntentFilter;
import com.gen.mh.webapp_extensions.WebApplication;
import com.gen.mh.webapps.Plugin.PluginCallback;
import com.gen.mh.webapps.listener.IWebFragmentController;
import com.gen.mh.webapps.utils.Logger;
import com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.base.BasePairSharePluginImpl;
import java.util.HashMap;
import java.util.Map;

public class NetworkStatusChangeImpl extends BasePairSharePluginImpl {
    private final Map map = new HashMap();
    private NetworkStatusChangeImpl$NetStateChangeReceiver netStateChangeReceiver;

    public NetworkStatusChangeImpl(Boolean bool) {
        super(bool.booleanValue());
        String str = this.TAG;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("NetworkStatusChangeImpl: isOn = ");
        stringBuilder.append(bool);
        Logger.i(str, stringBuilder.toString());
    }

    private void onNetworkStatusChange() {
        this.netStateChangeReceiver = new NetworkStatusChangeImpl$NetStateChangeReceiver(this, this.executor);
        WebApplication.getInstance().getApplication().registerReceiver(this.netStateChangeReceiver, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
    }

    private void offNetworkStatusChange() {
        if (this.netStateChangeReceiver != null) {
            WebApplication.getInstance().getApplication().unregisterReceiver(this.netStateChangeReceiver);
            this.netStateChangeReceiver = null;
            Logger.i(this.TAG, "offNetworkStatusChange: 取消广播成功");
        }
    }

    public void action(IWebFragmentController iWebFragmentController, Object obj, PluginCallback pluginCallback) {
        if (this.isOn != null) {
            onNetworkStatusChange();
        } else {
            offNetworkStatusChange();
        }
        responseSuccess(pluginCallback);
    }
}
