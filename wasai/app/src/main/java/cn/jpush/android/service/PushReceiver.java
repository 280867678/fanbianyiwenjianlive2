package cn.jpush.android.service;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import cn.jiguang.api.JCoreManager;
import cn.jiguang.internal.JConstants;
import cn.jiguang.p096bb.C1032f;
import cn.jiguang.p097bc.C1037c;

/* loaded from: classes.dex */
public class PushReceiver extends BroadcastReceiver {
    private static final String TAG = "PushReceiver";

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        try {
            if (C1032f.m20366a()) {
                C1037c.m20342d(TAG, "sdk is banned, not handle push_receiver task");
                return;
            }
            C1037c.m20344c(TAG, "onReceive:" + intent.getAction());
            if (!JConstants.isCallInit.get()) {
                C1037c.m20342d(TAG, "please call init");
                return;
            }
            JCoreManager.onEvent(context.getApplicationContext(), intent.getStringExtra("sdktype"), 31, null, null, intent);
        } catch (Throwable unused) {
        }
    }
}
