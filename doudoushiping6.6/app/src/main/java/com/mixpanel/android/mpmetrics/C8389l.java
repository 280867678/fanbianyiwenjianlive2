package com.mixpanel.android.mpmetrics;

import android.app.Notification;
import android.app.NotificationManager;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.amazonaws.mobileconnectors.p091s3.transferutility.TransferService;
import com.amazonaws.services.p092s3.internal.Constants;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.iid.FirebaseInstanceId;
import com.google.firebase.iid.InstanceIdResult;
import com.google.firebase.messaging.FirebaseMessagingService;
import com.google.firebase.messaging.RemoteMessage;
import com.mixpanel.android.mpmetrics.C8369j;
import com.mixpanel.android.util.C8435f;

/* renamed from: com.mixpanel.android.mpmetrics.l */
/* loaded from: classes3.dex */
public class C8389l extends FirebaseMessagingService {

    /* renamed from: a */
    protected static final int f27094a = 1;

    /* renamed from: b */
    private static final String f27095b = "MixpanelAPI.MixpanelFCMMessagingService";

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m42606a() {
        FirebaseInstanceId.getInstance().getInstanceId().addOnCompleteListener(new OnCompleteListener<InstanceIdResult>() { // from class: com.mixpanel.android.mpmetrics.l.1
            /* renamed from: a */
            public void m42598a(Task<InstanceIdResult> task) {
                if (task.isSuccessful()) {
                    C8389l.m42599b(((InstanceIdResult) task.getResult()).getToken());
                }
            }
        });
    }

    /* renamed from: a */
    public void m42602a(RemoteMessage remoteMessage) {
        C8389l.super.onMessageReceived(remoteMessage);
        C8435f.m42391b(f27095b, "MP FCM on new message received");
        m42605a(getApplicationContext(), remoteMessage.toIntent());
    }

    /* renamed from: a */
    public void m42601a(String str) {
        C8389l.super.onNewToken(str);
        C8435f.m42391b(f27095b, "MP FCM on new push token: " + str);
        m42599b(str);
    }

    /* renamed from: a */
    protected void m42605a(Context context, Intent intent) {
        m42600b(context, intent);
    }

    /* renamed from: b */
    public static void m42599b(final String str) {
        C8369j.m42744a(new C8369j.AbstractC8378c() { // from class: com.mixpanel.android.mpmetrics.l.2
            @Override // com.mixpanel.android.mpmetrics.C8369j.AbstractC8378c
            /* renamed from: a */
            public void mo42597a(C8369j jVar) {
                jVar.m42687g().mo42629c(str);
            }
        });
    }

    /* renamed from: b */
    public static void m42600b(Context context, Intent intent) {
        m42604a(context, intent, new C8392m(context.getApplicationContext()));
    }

    /* renamed from: a */
    public static void m42604a(Context context, Intent intent, C8392m mVar) {
        Notification a = mVar.m42593a(intent);
        MixpanelNotificationData u = mVar.m42559u();
        String g = u == null ? Constants.f8361n : u.m42971g();
        C8435f.m42391b(f27095b, "MP FCM notification received: " + g);
        if (a != null) {
            if (!mVar.m42561s()) {
                C8435f.m42385e(f27095b, "MP FCM notification has error");
            }
            NotificationManager notificationManager = (NotificationManager) context.getSystemService(TransferService.f7606c);
            if (u.m42960m() != null) {
                notificationManager.notify(u.m42960m(), 1, a);
            } else {
                notificationManager.notify(mVar.m42563q(), a);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void m42603a(Bundle bundle, NotificationManager notificationManager) {
        int i = bundle.getInt("mp_notification_id");
        String string = bundle.getString("mp_tag");
        if (string != null) {
            notificationManager.cancel(string, 1);
        } else {
            notificationManager.cancel(i);
        }
    }
}
