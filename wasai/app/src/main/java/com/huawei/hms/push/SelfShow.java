package com.huawei.hms.push;

import android.content.Context;
import android.content.Intent;
import com.huawei.hms.support.p344d.HMSLog;

/* renamed from: com.huawei.hms.push.l */
/* loaded from: classes.dex */
public class SelfShow {
    /* renamed from: a */
    public static void m8162a(Context context, Intent intent) {
        try {
            if (context == null || intent == null) {
                HMSLog.m7979a("PushSelfShowLog", "enter SelfShowReceiver receiver, context or intent is null");
                return;
            }
            String action = intent.getAction();
            if ("com.huawei.intent.action.PUSH".equals(action) || "com.huawei.push.msg.NOTIFY_MSG".equals(action) || "com.huawei.intent.action.PUSH_DELAY_NOTIFY".equals(action)) {
                byte[] byteArrayExtra = intent.getByteArrayExtra("selfshow_info");
                byte[] byteArrayExtra2 = intent.getByteArrayExtra("selfshow_token");
                if (!(byteArrayExtra.length == 0 || byteArrayExtra2.length == 0)) {
                    String stringExtra = intent.getStringExtra("selfshow_event_id");
                    int intExtra = intent.getIntExtra("selfshow_notify_id", 0);
                    HMSLog.m7977b("PushSelfShowLog", "get notifyId:" + intExtra);
                    m8159a(context, intent, byteArrayExtra, byteArrayExtra2, stringExtra, intExtra);
                    return;
                }
                HMSLog.m7977b("PushSelfShowLog", "self show info or token is null.");
            }
        } catch (RuntimeException e) {
            HMSLog.m7978a("PushSelfShowLog", "onReceive RuntimeException.", e);
        } catch (Exception unused) {
            HMSLog.m7979a("PushSelfShowLog", "onReceive Exception.");
        }
    }

    /* renamed from: a */
    private static void m8159a(Context context, Intent intent, byte[] bArr, byte[] bArr2, String str, int i) {
        PushSelfShowMessage nVar = new PushSelfShowMessage(bArr, bArr2);
        if (!nVar.m8147b()) {
            HMSLog.m7979a("PushSelfShowLog", "parseMessage failed");
            return;
        }
        HMSLog.m7977b("PushSelfShowLog", " onReceive the msg id = " + nVar.m8151a() + ",and cmd is" + nVar.m8131j() + ",and the eventId is " + str);
        if (str == null) {
            m8161a(context, intent, nVar);
        } else {
            m8160a(context, intent, str, nVar, i);
        }
    }

    /* renamed from: a */
    private static void m8161a(Context context, Intent intent, PushSelfShowMessage nVar) {
        HMSLog.m7977b("PushSelfShowLog", "receive a selfshow message ,the type is" + nVar.m8131j());
        if (SelfShowType.m8157a(nVar.m8131j())) {
            long a = C3432t.m8080a(nVar.m8135h());
            if (a == 0) {
                new PushSelfShowThread(context, nVar).start();
                return;
            }
            HMSLog.m7979a("PushSelfShowLog", "waiting ……");
            intent.setPackage(context.getPackageName());
            C3432t.m8083a(context, intent, a);
        }
    }

    /* renamed from: a */
    private static void m8160a(Context context, Intent intent, String str, PushSelfShowMessage nVar, int i) {
        HMSLog.m7979a("PushSelfShowLog", "receive a selfshow userhandle message");
        if (!"-1".equals(str)) {
            C3432t.m8079b(context, intent);
        } else {
            C3432t.m8085a(context, i);
        }
        if ("1".equals(str)) {
            new SelfShowType(context, nVar).m8158a();
            PushAnalyticsUtils.m8167a(context, "1", String.valueOf(i), nVar);
        } else if ("2".equals(str)) {
            PushAnalyticsUtils.m8167a(context, "2", String.valueOf(i), nVar);
        } else {
            HMSLog.m7979a("PushSelfShowLog", "other event");
        }
    }
}
