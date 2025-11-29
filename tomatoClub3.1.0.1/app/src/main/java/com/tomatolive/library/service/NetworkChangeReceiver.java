package com.tomatolive.library.service;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.tomatolive.library.utils.NetUtils;

/* loaded from: classes2.dex */
public class NetworkChangeReceiver extends BroadcastReceiver {
    private NetChangeListener a = null;
    private int b = 100;

    /* loaded from: classes2.dex */
    public interface NetChangeListener {
        void onNetChangeListener(int i);
    }

    public void a(NetChangeListener netChangeListener) {
        if (netChangeListener != null) {
            this.a = netChangeListener;
        }
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        int netWorkState;
        if (TextUtils.equals(intent.getAction(), "android.net.conn.CONNECTIVITY_CHANGE") && this.b != (netWorkState = NetUtils.getNetWorkState())) {
            this.b = netWorkState;
            NetChangeListener netChangeListener = this.a;
            if (netChangeListener != null) {
                netChangeListener.onNetChangeListener(netWorkState);
            }
        }
    }
}
