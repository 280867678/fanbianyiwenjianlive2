package com.xiaomi.push.service.receivers;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.xiaomi.p442a.p443a.p444a.AbstractC16662c;
import com.xiaomi.push.C16911dx;
import com.xiaomi.push.service.AbstractC17120aa;
import com.xiaomi.push.service.C17119a;
import com.xiaomi.push.service.XMPushService;

/* loaded from: classes5.dex */
public class PingReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        AbstractC16662c.m22015c(intent.getPackage() + " is the package name");
        if (!AbstractC17120aa.f54550o.equals(intent.getAction())) {
            AbstractC16662c.m22023a("cancel the old ping timer");
            C16911dx.m20748a();
        } else if (TextUtils.equals(context.getPackageName(), intent.getPackage())) {
            AbstractC16662c.m22015c("Ping XMChannelService on timer");
            try {
                Intent intent2 = new Intent(context, XMPushService.class);
                intent2.putExtra("time_stamp", System.currentTimeMillis());
                intent2.setAction("com.xiaomi.push.timer");
                C17119a.m19513a(context).m19512a(intent2);
            } catch (Exception e) {
                AbstractC16662c.m22020a(e);
            }
        }
    }
}
