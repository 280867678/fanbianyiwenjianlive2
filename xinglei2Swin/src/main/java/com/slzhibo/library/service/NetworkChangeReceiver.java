package com.slzhibo.library.service;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.slzhibo.library.utils.NetUtils;

public class NetworkChangeReceiver extends BroadcastReceiver {
    private NetworkChangeReceiver$NetChangeListener listener = null;
    private int tempState = 100;

    public void onReceive(Context context, Intent intent) {
        if (TextUtils.equals(intent.getAction(), "android.net.conn.CONNECTIVITY_CHANGE") != null) {
            Intent netWorkState = NetUtils.getNetWorkState();
            if (this.tempState != netWorkState) {
                this.tempState = netWorkState;
                intent = this.listener;
                if (intent != null) {
                    intent.onNetChangeListener(netWorkState);
                }
            }
        }
    }

    public void setOnNetChangeListener(NetworkChangeReceiver$NetChangeListener networkChangeReceiver$NetChangeListener) {
        if (networkChangeReceiver$NetChangeListener != null) {
            this.listener = networkChangeReceiver$NetChangeListener;
        }
    }
}
