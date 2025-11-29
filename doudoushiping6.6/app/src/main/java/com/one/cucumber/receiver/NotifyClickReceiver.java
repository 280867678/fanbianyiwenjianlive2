package com.one.cucumber.receiver;

import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.amazonaws.mobileconnectors.p091s3.transferutility.TransferService;
import com.one.cucumber.utils.C10680c;

/* loaded from: classes4.dex */
public class NotifyClickReceiver extends BroadcastReceiver {

    /* renamed from: a */
    public static final String f30773a = "key_channel_id";

    /* renamed from: b */
    public static final String f30774b = "key_apk_path";

    /* renamed from: a */
    public static PendingIntent m40630a(Context context, int i, String str) {
        Intent intent = new Intent(context, NotifyClickReceiver.class);
        intent.putExtra(f30773a, i);
        intent.putExtra(f30774b, str);
        return PendingIntent.getBroadcast(context, 0, intent, 134217728);
    }

    /* renamed from: a */
    public static PendingIntent m40631a(Context context, int i) {
        Intent intent = new Intent(context, NotifyClickReceiver.class);
        intent.putExtra(f30773a, i);
        return PendingIntent.getBroadcast(context, 0, intent, 134217728);
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        NotificationManager notificationManager = (NotificationManager) context.getSystemService(TransferService.f7606c);
        int intExtra = intent.getIntExtra(f30773a, -1);
        if (intExtra == 303) {
            notificationManager.cancel(intExtra);
            return;
        }
        String stringExtra = intent.getStringExtra(f30774b);
        notificationManager.cancel(intExtra);
        C10680c.m36304c(stringExtra);
    }
}
