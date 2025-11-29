package com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.device.wifi;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.NetworkInfo;
import android.net.NetworkInfo.State;
import android.net.wifi.WifiManager;
import com.gen.mh.webapps.utils.Logger;
import com.mh.webappStart.android_plugin_impl.beans.WxWifiInfo;
import com.shuyu.gsyvideoplayer.model.PlayRecord;
import com.slzhibo.library.analytics.AopConstants;

class OnWifiConnectedImpl$WifiReceiver extends BroadcastReceiver {
    final /* synthetic */ OnWifiConnectedImpl this$0;

    OnWifiConnectedImpl$WifiReceiver(OnWifiConnectedImpl onWifiConnectedImpl) {
        this.this$0 = onWifiConnectedImpl;
    }

    public void onReceive(Context context, Intent intent) {
        if (intent.getAction().equals("android.net.wifi.STATE_CHANGE")) {
            NetworkInfo networkInfo = (NetworkInfo) intent.getParcelableExtra("networkInfo");
            if (networkInfo.getState().equals(State.DISCONNECTED)) {
                Logger.i(OnWifiConnectedImpl.access$000(this.this$0), "wifi断开");
            } else if (networkInfo.getState().equals(State.CONNECTED) != null) {
                intent = AopConstants.WIFI;
                context = ((WifiManager) context.getSystemService(intent)).getConnectionInfo();
                String access$100 = OnWifiConnectedImpl.access$100(this.this$0);
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("连接到网络 ");
                stringBuilder.append(context.getSSID());
                Logger.i(access$100, stringBuilder.toString());
                context = new WxWifiInfo();
                context.setSSID(context.getSSID());
                OnWifiConnectedImpl.access$200(this.this$0).clear();
                OnWifiConnectedImpl.access$200(this.this$0).put("success", Boolean.valueOf(true));
                OnWifiConnectedImpl.access$200(this.this$0).put(PlayRecord.FLOW_TAG_COMPLETE, Boolean.valueOf(true));
                OnWifiConnectedImpl.access$200(this.this$0).put(intent, context);
            }
        }
    }
}
