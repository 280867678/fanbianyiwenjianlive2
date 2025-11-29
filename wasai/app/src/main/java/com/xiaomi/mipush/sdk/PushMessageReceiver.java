package com.xiaomi.mipush.sdk;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.tencent.imsdk.BaseConstants;
import com.xiaomi.mipush.sdk.MessageHandleService;
import com.xiaomi.p446a.p447a.p448a.AbstractC6188c;
import com.xiaomi.push.C6452el;

/* loaded from: classes2.dex */
public abstract class PushMessageReceiver extends BroadcastReceiver {
    public void onCommandResult(Context context, C6278n nVar) {
    }

    public void onNotificationMessageArrived(Context context, C6279o oVar) {
    }

    public void onNotificationMessageClicked(Context context, C6279o oVar) {
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        MessageHandleService.m3072a(context.getApplicationContext(), new MessageHandleService.C6214a(intent, this));
        try {
            int intExtra = intent.getIntExtra("eventMessageType", -1);
            if (intExtra == 2000) {
                C6452el.m2038a(context.getApplicationContext()).m2035a(context.getPackageName(), intent, 2003, (String) null);
            } else if (intExtra == 6000) {
                C6452el.m2038a(context.getApplicationContext()).m2035a(context.getPackageName(), intent, BaseConstants.ERR_LOADMSG_FAILED, (String) null);
            }
        } catch (Exception e) {
            AbstractC6188c.m3170a(e);
        }
    }

    @Deprecated
    public void onReceiveMessage(Context context, C6279o oVar) {
    }

    public void onReceivePassThroughMessage(Context context, C6279o oVar) {
    }

    public void onReceiveRegisterResult(Context context, C6278n nVar) {
    }

    public void onRequirePermissions(Context context, String[] strArr) {
    }
}
