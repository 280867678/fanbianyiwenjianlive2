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
                    C3986e.m17513d().mo14214a(stringExtra);
                } else {
                    C4022u.m17689r().mo14376z(action, " error url empty");
                }
            } catch (Throwable th) {
                if (!C4022u.m17689r().mo14374x()) {
                    return;
                }
                th.printStackTrace();
            }
        }
    }
}
