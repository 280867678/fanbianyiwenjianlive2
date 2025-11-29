package com.tomatolive.library.service;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.tomatolive.library.utils.NetUtils;

/* loaded from: classes5.dex */
public class NetworkChangeReceiver extends BroadcastReceiver {

    /* renamed from: a */
    private NetChangeListener f49003a = null;

    /* renamed from: b */
    private int f49004b = 100;

    /* loaded from: classes3.dex */
    public interface NetChangeListener {
        void onNetChangeListener(int i);
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        int netWorkState;
        if (TextUtils.equals(intent.getAction(), "android.net.conn.CONNECTIVITY_CHANGE") && this.f49004b != (netWorkState = NetUtils.getNetWorkState())) {
            this.f49004b = netWorkState;
            NetChangeListener netChangeListener = this.f49003a;
            if (netChangeListener != null) {
                netChangeListener.onNetChangeListener(netWorkState);
            }
        }
    }

    /* renamed from: a */
    public void m25261a(NetChangeListener netChangeListener) {
        if (netChangeListener != null) {
            this.f49003a = netChangeListener;
        }
    }
}
