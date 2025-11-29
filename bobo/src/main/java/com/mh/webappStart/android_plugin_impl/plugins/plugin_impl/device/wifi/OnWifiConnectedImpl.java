package com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.device.wifi;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.NetworkInfo;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import com.gen.mh.webapps.Plugin;
import com.gen.mh.webapps.listener.IWebFragmentController;
import com.gen.mh.webapps.utils.Logger;
import com.mh.webappStart.android_plugin_impl.beans.WxWifiInfo;
import com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.WxAPIConfig;
import com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.base.BasePluginImpl;
import com.slzhibo.library.analytics.AopConstants;
import java.util.HashMap;
import java.util.Map;

public class OnWifiConnectedImpl extends BasePluginImpl<String> {
    private final Map map = new HashMap();

    public void action(IWebFragmentController iWebFragmentController, String str, Plugin.PluginCallback pluginCallback) throws Exception {
        WxAPIConfig.WiFi.isOnWifiConnectedCalled = true;
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.net.wifi.STATE_CHANGE");
        intentFilter.addAction("android.net.wifi.WIFI_STATE_CHANGED");
        intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        iWebFragmentController.getContext().registerReceiver(new WifiReceiver(), intentFilter);
        responseSuccess(pluginCallback);
    }

    /* access modifiers changed from: package-private */
    public class WifiReceiver extends BroadcastReceiver {
        WifiReceiver() {
        }

        public void onReceive(Context context, Intent intent) {
            if (intent.getAction().equals("android.net.wifi.STATE_CHANGE")) {
                NetworkInfo networkInfo = (NetworkInfo) intent.getParcelableExtra("networkInfo");
                if (networkInfo.getState().equals(NetworkInfo.State.DISCONNECTED)) {
                    Logger.i(OnWifiConnectedImpl.this.TAG, "wifi断开");
                } else if (networkInfo.getState().equals(NetworkInfo.State.CONNECTED)) {
                    WifiInfo connectionInfo = ((WifiManager) context.getSystemService(AopConstants.WIFI)).getConnectionInfo();
                    String str = OnWifiConnectedImpl.this.TAG;
                    Logger.i(str, "连接到网络 " + connectionInfo.getSSID());
                    WxWifiInfo wxWifiInfo = new WxWifiInfo();
                    wxWifiInfo.setSSID(wxWifiInfo.getSSID());
                    OnWifiConnectedImpl.this.map.clear();
                    OnWifiConnectedImpl.this.map.put("success", true);
                    OnWifiConnectedImpl.this.map.put("complete", true);
                    OnWifiConnectedImpl.this.map.put(AopConstants.WIFI, wxWifiInfo);
                }
            }
        }
    }
}
