package com.google.android.gms.gcm;

import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;

/* access modifiers changed from: package-private */
public final class zzc extends Handler {
    private /* synthetic */ GoogleCloudMessaging zzics;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    zzc(GoogleCloudMessaging googleCloudMessaging, Looper looper) {
        super(looper);
        this.zzics = googleCloudMessaging;
    }

    public final void handleMessage(Message message) {
        if (message == null || !(message.obj instanceof Intent)) {
            Log.w(GoogleCloudMessaging.INSTANCE_ID_SCOPE, "Dropping invalid message");
        }
        Intent intent = (Intent) message.obj;
        if ("com.google.android.c2dm.intent.REGISTRATION".equals(intent.getAction())) {
            this.zzics.zzicq.add(intent);
        } else if (!(this.zzics.zzf(intent))) {
            intent.setPackage(this.zzics.zzair.getPackageName());
            this.zzics.zzair.sendBroadcast(intent);
        }
    }
}
