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
                    C4080e.m13808d().m13811a(stringExtra);
                } else {
                    C4116u.m13618r().m13610z(action, " error url empty");
                }
            } catch (Throwable th) {
                if (!C4116u.m13618r().m13612x()) {
                    return;
                }
                th.printStackTrace();
            }
        }
    }
}
