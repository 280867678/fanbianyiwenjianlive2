package com.download.library;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;

/* loaded from: classes.dex */
public class NotificationCancelReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        String action = intent.getAction();
        if (action.equals("com.download.cancelled")) {
            try {
                String stringExtra = intent.getStringExtra("TAG");
                if (!TextUtils.isEmpty(stringExtra)) {
                    C4007e.m12897d().m12900a(stringExtra);
                } else {
                    C4043u.m12707r().m12699z(action, " error url empty");
                }
            } catch (Throwable th) {
                if (!C4043u.m12707r().m12701x()) {
                    return;
                }
                th.printStackTrace();
            }
        }
    }
}
