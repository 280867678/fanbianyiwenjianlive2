package com.huawei.hms.update.p350c;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import com.huawei.hms.p330h.SafeIntent;

/* renamed from: com.huawei.hms.update.c.a */
/* loaded from: classes.dex */
public class SilentInstallReceive extends BroadcastReceiver {

    /* renamed from: a */
    private Handler f16340a;

    public SilentInstallReceive(Handler handler) {
        this.f16340a = handler;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        Bundle extras;
        if (intent != null) {
            SafeIntent cVar = new SafeIntent(intent);
            String action = cVar.getAction();
            if ("com.huawei.appmarket.service.downloadservice.Receiver".equals(action)) {
                Bundle extras2 = cVar.getExtras();
                if (extras2 != null) {
                    Message message = new Message();
                    message.what = 101;
                    message.obj = extras2;
                    this.f16340a.sendMessage(message);
                }
            } else if ("com.huawei.appmarket.service.downloadservice.progress.Receiver".equals(action)) {
                Bundle extras3 = cVar.getExtras();
                if (extras3 != null) {
                    Message message2 = new Message();
                    message2.what = 102;
                    message2.obj = extras3;
                    this.f16340a.sendMessage(message2);
                }
            } else if ("com.huawei.appmarket.service.installerservice.Receiver".equals(action) && (extras = cVar.getExtras()) != null) {
                Message message3 = new Message();
                message3.what = 103;
                message3.obj = extras;
                this.f16340a.sendMessage(message3);
            }
        }
    }
}
