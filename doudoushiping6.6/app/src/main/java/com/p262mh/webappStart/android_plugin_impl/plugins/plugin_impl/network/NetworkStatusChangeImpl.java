package com.p262mh.webappStart.android_plugin_impl.plugins.plugin_impl.network;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.util.Log;
import com.gen.p172mh.webapp_extensions.WebApplication;
import com.gen.p172mh.webapps.Plugin;
import com.gen.p172mh.webapps.listener.IWebFragmentController;
import com.p262mh.webappStart.android_plugin_impl.callback.JsCallBackKeys;
import com.p262mh.webappStart.android_plugin_impl.plugins.plugin_impl.base.BasePairSharePluginImpl;
import com.p262mh.webappStart.util.C8255j;
import com.p262mh.webappStart.util.bean.NetworkType;
import com.sensorsdata.analytics.android.sdk.AopConstants;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.network.NetworkStatusChangeImpl */
/* loaded from: classes4.dex */
public class NetworkStatusChangeImpl extends BasePairSharePluginImpl {
    private final Map map = new HashMap();
    private NetStateChangeReceiver netStateChangeReceiver;

    public NetworkStatusChangeImpl(Boolean bool) {
        super(bool.booleanValue());
        String str = this.TAG;
        Log.e(str, "NetworkStatusChangeImpl: isOn = " + bool);
    }

    private void onNetworkStatusChange() {
        this.netStateChangeReceiver = new NetStateChangeReceiver(this.executor);
        WebApplication.getInstance().getApplication().registerReceiver(this.netStateChangeReceiver, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
    }

    private void offNetworkStatusChange() {
        if (this.netStateChangeReceiver != null) {
            WebApplication.getInstance().getApplication().unregisterReceiver(this.netStateChangeReceiver);
            this.netStateChangeReceiver = null;
            Log.e(this.TAG, "offNetworkStatusChange: 取消广播成功");
        }
    }

    @Override // com.p262mh.webappStart.android_plugin_impl.plugins.plugin_impl.base.BasePluginImpl
    public void action(IWebFragmentController iWebFragmentController, Object obj, Plugin.AbstractC5681b bVar) {
        if (this.isOn) {
            onNetworkStatusChange();
        } else {
            offNetworkStatusChange();
        }
        responseSuccess(bVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.network.NetworkStatusChangeImpl$NetStateChangeReceiver */
    /* loaded from: classes4.dex */
    public class NetStateChangeReceiver extends BroadcastReceiver {
        private Plugin.AbstractC5680a eventSender;
        private NetworkType preNetworkType = null;

        public NetStateChangeReceiver(Plugin.AbstractC5680a aVar) {
            this.eventSender = aVar;
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            Log.e(NetworkStatusChangeImpl.this.TAG, "NetStateChangeReceiver onReceive: ");
            NetworkType a = C8255j.m43331a();
            if (this.preNetworkType != a) {
                this.preNetworkType = a;
                NetworkStatusChangeImpl.this.map.clear();
                String str = NetworkStatusChangeImpl.this.TAG;
                Log.e(str, "currentNetworkType: " + a);
                NetworkStatusChangeImpl.this.map.put("isConnected", Boolean.valueOf(a != NetworkType.NETWORK_NO));
                NetworkStatusChangeImpl.this.map.put(AopConstants.NETWORK_TYPE, a.toString());
                this.eventSender.executeEvent(JsCallBackKeys.ON_NETWORK_STATUS_CHANGE, NetworkStatusChangeImpl.this.map, null);
                Log.e(NetworkStatusChangeImpl.this.TAG, "eventSender success ");
            }
        }
    }
}
