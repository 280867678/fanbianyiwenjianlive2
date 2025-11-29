package cn.jpush.android.service;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import cn.jiguang.api.JCoreManager;
import cn.jiguang.internal.JConstants;
import cn.jiguang.p096bb.C1032f;
import cn.jiguang.p097bc.C1037c;
import cn.jiguang.p103bi.C1098a;

/* loaded from: classes.dex */
public class AlarmReceiver extends BroadcastReceiver {
    private static final String TAG = "AlarmReceiver";

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        C1037c.m20344c(TAG, "onReceive");
        if (C1032f.m20366a()) {
            C1037c.m20342d(TAG, "sdk is banned, not handle hb receiver task");
        } else if (!JConstants.isCallInit.get()) {
            C1037c.m20342d(TAG, "please call init");
        } else {
            C1098a.m19995b(context);
            JCoreManager.onEvent(context, JConstants.SDK_TYPE, 10, "a2", null, new Object[0]);
        }
    }
}
