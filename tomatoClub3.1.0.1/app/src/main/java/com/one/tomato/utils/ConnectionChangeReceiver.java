package com.one.tomato.utils;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.one.tomato.entity.event.NetWorkEvent;

/* loaded from: classes2.dex */
public class ConnectionChangeReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        NetWorkEvent netWorkEvent = new NetWorkEvent();
        if (s.b()) {
            netWorkEvent.isNetCollected = true;
        } else {
            netWorkEvent.isNetCollected = false;
        }
        ki.a().a(netWorkEvent);
    }
}
