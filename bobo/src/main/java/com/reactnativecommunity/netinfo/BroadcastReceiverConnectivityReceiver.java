package com.reactnativecommunity.netinfo;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.slzhibo.library.analytics.AopConstants;

public class BroadcastReceiverConnectivityReceiver extends ConnectivityReceiver {
    private final ConnectivityBroadcastReceiver mConnectivityBroadcastReceiver = new ConnectivityBroadcastReceiver();

    @Override // com.reactnativecommunity.netinfo.ConnectivityReceiver
    public /* bridge */ /* synthetic */ ConnectivityManager getConnectivityManager() {
        return super.getConnectivityManager();
    }

    @Override // com.reactnativecommunity.netinfo.ConnectivityReceiver
    public /* bridge */ /* synthetic */ void getCurrentState(Promise promise) {
        super.getCurrentState(promise);
    }

    @Override // com.reactnativecommunity.netinfo.ConnectivityReceiver
    public /* bridge */ /* synthetic */ ReactApplicationContext getReactContext() {
        return super.getReactContext();
    }

    @Override // com.reactnativecommunity.netinfo.ConnectivityReceiver
    public /* bridge */ /* synthetic */ void setNoNetworkPermission() {
        super.setNoNetworkPermission();
    }

    public BroadcastReceiverConnectivityReceiver(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    @Override // com.reactnativecommunity.netinfo.ConnectivityReceiver
    public void register() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        getReactContext().registerReceiver(this.mConnectivityBroadcastReceiver, intentFilter);
        this.mConnectivityBroadcastReceiver.setRegistered(true);
        updateAndSendConnectionType();
    }

    @Override // com.reactnativecommunity.netinfo.ConnectivityReceiver
    public void unregister() {
        if (this.mConnectivityBroadcastReceiver.isRegistered()) {
            getReactContext().unregisterReceiver(this.mConnectivityBroadcastReceiver);
            this.mConnectivityBroadcastReceiver.setRegistered(false);
        }
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    @SuppressLint({"MissingPermission"})
    private void updateAndSendConnectionType() {
        String str;
        String str2 = null;
        try {
            NetworkInfo activeNetworkInfo = getConnectivityManager().getActiveNetworkInfo();
            if (activeNetworkInfo != null) {
                if (activeNetworkInfo.isConnected()) {
                    int type = activeNetworkInfo.getType();
                    if (type != 0) {
                        if (type == 1) {
                            str = AopConstants.WIFI;
                        } else if (type != 4) {
                            str = type != 9 ? type != 17 ? type != 6 ? type != 7 ? "other" : "bluetooth" : "wimax" : "vpn" : "ethernet";
                        }
                        updateConnectivity(str, str2);
                    }
                    str2 = getEffectiveConnectionType(activeNetworkInfo);
                    str = "cellular";
                    updateConnectivity(str, str2);
                }
            }
            str = "none";
        } catch (SecurityException unused) {
            setNoNetworkPermission();
            str = "unknown";
        }
        updateConnectivity(str, str2);
    }

    private class ConnectivityBroadcastReceiver extends BroadcastReceiver {
        private boolean isRegistered;

        private ConnectivityBroadcastReceiver() {
            this.isRegistered = false;
        }

        public void setRegistered(boolean z) {
            this.isRegistered = z;
        }

        public boolean isRegistered() {
            return this.isRegistered;
        }

        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            if (action != null && action.equals("android.net.conn.CONNECTIVITY_CHANGE")) {
                BroadcastReceiverConnectivityReceiver.this.updateAndSendConnectionType();
            }
        }
    }
}
