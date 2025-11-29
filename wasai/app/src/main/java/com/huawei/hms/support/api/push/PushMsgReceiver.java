package com.huawei.hms.support.api.push;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.huawei.hms.p312b.HwBuildEx;
import com.huawei.hms.p331i.ResourceLoaderUtil;
import com.huawei.hms.push.NotificationUtil;
import com.huawei.hms.push.SelfShow;
import com.huawei.hms.support.p344d.HMSLog;

/* loaded from: classes.dex */
public class PushMsgReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (intent != null && context != null) {
            HMSLog.m7977b("PushMsgReceiver", "push receive broadcast message, Intent:" + intent.getAction() + " pkgName:" + context.getPackageName());
            try {
                intent.getStringExtra("TestIntent");
                String action = intent.getAction();
                if (ResourceLoaderUtil.m8242a() == null) {
                    ResourceLoaderUtil.m8241a(context.getApplicationContext());
                }
                if ("com.huawei.intent.action.PUSH_DELAY_NOTIFY".equals(action) || ("com.huawei.intent.action.PUSH".equals(action) && HwBuildEx.C3230a.f15394a < 10)) {
                    m8016a(context, intent);
                    return;
                }
                HMSLog.m7977b("PushMsgReceiver", "message can't be recognised:" + intent.toUri(0));
            } catch (Exception unused) {
                HMSLog.m7975d("PushMsgReceiver", "intent has some error");
            }
        }
    }

    /* renamed from: a */
    private static void m8016a(Context context, Intent intent) {
        if (intent.hasExtra("selfshow_info")) {
            if (!NotificationUtil.m8071a(context)) {
                HMSLog.m7977b("PushMsgReceiver", context.getPackageName() + " disable display notification.");
            }
            SelfShow.m8162a(context, intent);
        }
    }
}
