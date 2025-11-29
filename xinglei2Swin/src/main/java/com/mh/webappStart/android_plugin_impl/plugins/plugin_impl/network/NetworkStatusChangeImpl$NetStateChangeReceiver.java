package com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.network;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.gen.mh.webapps.Plugin.Executor;
import com.gen.mh.webapps.utils.Logger;
import com.mh.webappStart.android_plugin_impl.callback.JsCallBackKeys;
import com.mh.webappStart.util.NetWorkUtil;
import com.mh.webappStart.util.bean.NetworkType;
import com.slzhibo.library.analytics.AopConstants;

class NetworkStatusChangeImpl$NetStateChangeReceiver extends BroadcastReceiver {
    private Executor eventSender;
    private NetworkType preNetworkType = null;
    final /* synthetic */ NetworkStatusChangeImpl this$0;

    public NetworkStatusChangeImpl$NetStateChangeReceiver(NetworkStatusChangeImpl networkStatusChangeImpl, Executor executor) {
        this.this$0 = networkStatusChangeImpl;
        this.eventSender = executor;
    }

    public void onReceive(Context context, Intent intent) {
        Logger.i(NetworkStatusChangeImpl.access$000(this.this$0), "NetStateChangeReceiver onReceive: ");
        NetworkType currentNetworkType = NetWorkUtil.getCurrentNetworkType();
        if (this.preNetworkType != currentNetworkType) {
            this.preNetworkType = currentNetworkType;
            NetworkStatusChangeImpl.access$100(this.this$0).clear();
            intent = NetworkStatusChangeImpl.access$200(this.this$0);
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("currentNetworkType: ");
            stringBuilder.append(currentNetworkType);
            Logger.i(intent, stringBuilder.toString());
            NetworkStatusChangeImpl.access$100(this.this$0).put("isConnected", Boolean.valueOf(currentNetworkType != NetworkType.NETWORK_NO));
            NetworkStatusChangeImpl.access$100(this.this$0).put(AopConstants.NETWORK_TYPE, currentNetworkType.toString());
            this.eventSender.executeEvent(JsCallBackKeys.ON_NETWORK_STATUS_CHANGE, NetworkStatusChangeImpl.access$100(this.this$0), null);
            Logger.i(NetworkStatusChangeImpl.access$300(this.this$0), "eventSender success ");
        }
    }
}
