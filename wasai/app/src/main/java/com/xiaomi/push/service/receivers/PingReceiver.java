package com.xiaomi.push.service.receivers;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.xiaomi.p446a.p447a.p448a.AbstractC6188c;
import com.xiaomi.push.C6458er;
import com.xiaomi.push.service.AbstractC6681az;
import com.xiaomi.push.service.ServiceClient;
import com.xiaomi.push.service.XMPushService;

/* loaded from: classes2.dex */
public class PingReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        AbstractC6188c.m3165c(intent.getPackage() + " is the package name");
        if (!AbstractC6681az.f25951o.equals(intent.getAction())) {
            AbstractC6188c.m3173a("cancel the old ping timer");
            C6458er.m1993a();
        } else if (TextUtils.equals(context.getPackageName(), intent.getPackage())) {
            AbstractC6188c.m3165c("Ping XMChannelService on timer");
            try {
                Intent intent2 = new Intent(context, XMPushService.class);
                intent2.putExtra("time_stamp", System.currentTimeMillis());
                intent2.setAction("com.xiaomi.push.timer");
                ServiceClient.getInstance(context).startServiceSafely(intent2);
            } catch (Exception e) {
                AbstractC6188c.m3170a(e);
            }
        }
    }
}
