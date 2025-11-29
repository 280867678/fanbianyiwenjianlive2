package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.text.TextUtils;
import com.xiaomi.push.C17035hs;
import com.xiaomi.push.C17052ii;
import java.util.List;

/* renamed from: com.xiaomi.mipush.sdk.w */
/* loaded from: classes3.dex */
public class C16770w {

    /* renamed from: a */
    public static final String f52683a = "message_type";

    /* renamed from: b */
    public static final int f52684b = 1;

    /* renamed from: c */
    public static final int f52685c = 2;

    /* renamed from: d */
    public static final int f52686d = 3;

    /* renamed from: e */
    public static final int f52687e = 4;

    /* renamed from: f */
    public static final int f52688f = 5;

    /* renamed from: g */
    public static final String f52689g = "error_message";

    /* renamed from: h */
    public static final String f52690h = "error_type";

    /* renamed from: i */
    public static final String f52691i = "error_lack_of_permission";

    /* renamed from: j */
    public static final String f52692j = "key_message";

    /* renamed from: k */
    public static final String f52693k = "key_command";

    /* renamed from: l */
    public static final int f52694l = 1;

    /* renamed from: m */
    public static final int f52695m = 2;

    /* renamed from: n */
    private static int f52696n;

    /* renamed from: a */
    public static int m21478a(Context context) {
        if (f52696n == 0) {
            m21479a(m21472b(context) ? 1 : 2);
        }
        return f52696n;
    }

    /* renamed from: a */
    public static MiPushCommandMessage m21473a(String str, List<String> list, long j, String str2, String str3) {
        MiPushCommandMessage miPushCommandMessage = new MiPushCommandMessage();
        miPushCommandMessage.setCommand(str);
        miPushCommandMessage.setCommandArguments(list);
        miPushCommandMessage.setResultCode(j);
        miPushCommandMessage.setReason(str2);
        miPushCommandMessage.setCategory(str3);
        return miPushCommandMessage;
    }

    /* renamed from: a */
    public static MiPushMessage m21474a(C17052ii iiVar, C17035hs hsVar, boolean z) {
        MiPushMessage miPushMessage = new MiPushMessage();
        miPushMessage.setMessageId(iiVar.m19846a());
        if (!TextUtils.isEmpty(iiVar.m19836d())) {
            miPushMessage.setMessageType(1);
            miPushMessage.setAlias(iiVar.m19836d());
        } else if (!TextUtils.isEmpty(iiVar.m19838c())) {
            miPushMessage.setMessageType(2);
            miPushMessage.setTopic(iiVar.m19838c());
        } else if (!TextUtils.isEmpty(iiVar.m19832f())) {
            miPushMessage.setMessageType(3);
            miPushMessage.setUserAccount(iiVar.m19832f());
        } else {
            miPushMessage.setMessageType(0);
        }
        miPushMessage.setCategory(iiVar.m19834e());
        if (iiVar.m19847a() != null) {
            miPushMessage.setContent(iiVar.m19847a().m20206c());
        }
        if (hsVar != null) {
            if (TextUtils.isEmpty(miPushMessage.getMessageId())) {
                miPushMessage.setMessageId(hsVar.m20184a());
            }
            if (TextUtils.isEmpty(miPushMessage.getTopic())) {
                miPushMessage.setTopic(hsVar.m20172b());
            }
            miPushMessage.setDescription(hsVar.m20159d());
            miPushMessage.setTitle(hsVar.m20164c());
            miPushMessage.setNotifyType(hsVar.m20187a());
            miPushMessage.setNotifyId(hsVar.m20165c());
            miPushMessage.setPassThrough(hsVar.m20173b());
            miPushMessage.setExtra(hsVar.m20183a());
        }
        miPushMessage.setNotified(z);
        return miPushMessage;
    }

    /* renamed from: a */
    public static C17035hs m21475a(MiPushMessage miPushMessage) {
        C17035hs hsVar = new C17035hs();
        hsVar.m20177a(miPushMessage.getMessageId());
        hsVar.m20168b(miPushMessage.getTopic());
        hsVar.m20157d(miPushMessage.getDescription());
        hsVar.m20161c(miPushMessage.getTitle());
        hsVar.m20162c(miPushMessage.getNotifyId());
        hsVar.m20180a(miPushMessage.getNotifyType());
        hsVar.m20169b(miPushMessage.getPassThrough());
        hsVar.m20175a(miPushMessage.getExtra());
        return hsVar;
    }

    /* renamed from: a */
    private static void m21479a(int i) {
        f52696n = i;
    }

    /* renamed from: a */
    public static void m21476a(Context context, MiPushCommandMessage miPushCommandMessage) {
        Intent intent = new Intent("com.xiaomi.mipush.RECEIVE_MESSAGE");
        intent.setPackage(context.getPackageName());
        intent.putExtra(f52683a, 3);
        intent.putExtra(f52693k, miPushCommandMessage);
        new PushServiceReceiver().onReceive(context, intent);
    }

    /* renamed from: a */
    private static boolean m21477a(Context context, Intent intent) {
        try {
            List<ResolveInfo> queryBroadcastReceivers = context.getPackageManager().queryBroadcastReceivers(intent, 32);
            if (queryBroadcastReceivers != null) {
                if (!queryBroadcastReceivers.isEmpty()) {
                    return true;
                }
            }
            return false;
        } catch (Exception unused) {
            return true;
        }
    }

    /* renamed from: b */
    public static boolean m21472b(Context context) {
        Intent intent = new Intent("com.xiaomi.mipush.RECEIVE_MESSAGE");
        intent.setClassName(context.getPackageName(), "com.xiaomi.mipush.sdk.PushServiceReceiver");
        return m21477a(context, intent);
    }

    /* renamed from: c */
    public static void m21471c(Context context) {
        Intent intent = new Intent("com.xiaomi.mipush.RECEIVE_MESSAGE");
        intent.setPackage(context.getPackageName());
        intent.putExtra(f52683a, 4);
        new PushServiceReceiver().onReceive(context, intent);
    }
}
