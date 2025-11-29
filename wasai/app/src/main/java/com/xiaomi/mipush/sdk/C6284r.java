package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.text.TextUtils;
import com.xiaomi.push.C6557hs;
import com.xiaomi.push.C6574ii;
import java.util.List;

/* renamed from: com.xiaomi.mipush.sdk.r */
/* loaded from: classes2.dex */
public class C6284r {

    /* renamed from: a */
    private static int f23959a;

    /* renamed from: a */
    public static int m2731a(Context context) {
        if (f23959a == 0) {
            m2732a(m2726b(context) ? 1 : 2);
        }
        return f23959a;
    }

    /* renamed from: a */
    public static C6278n m2727a(String str, List<String> list, long j, String str2, String str3) {
        C6278n nVar = new C6278n();
        nVar.m2788a(str);
        nVar.m2787a(list);
        nVar.m2789a(j);
        nVar.m2785b(str2);
        nVar.m2783c(str3);
        return nVar;
    }

    /* renamed from: a */
    public static C6279o m2728a(C6574ii iiVar, C6557hs hsVar, boolean z) {
        C6279o oVar = new C6279o();
        oVar.m2778a(iiVar.m1142a());
        if (!TextUtils.isEmpty(iiVar.m1132d())) {
            oVar.m2779a(1);
            oVar.m2769c(iiVar.m1132d());
        } else if (!TextUtils.isEmpty(iiVar.m1134c())) {
            oVar.m2779a(2);
            oVar.m2764e(iiVar.m1134c());
        } else if (!TextUtils.isEmpty(iiVar.m1128f())) {
            oVar.m2779a(3);
            oVar.m2766d(iiVar.m1128f());
        } else {
            oVar.m2779a(0);
        }
        oVar.m2758h(iiVar.m1130e());
        if (iiVar.m1143a() != null) {
            oVar.m2773b(iiVar.m1143a().m1540c());
        }
        if (hsVar != null) {
            if (TextUtils.isEmpty(oVar.m2780a())) {
                oVar.m2778a(hsVar.m1518a());
            }
            if (TextUtils.isEmpty(oVar.m2765e())) {
                oVar.m2764e(hsVar.m1506b());
            }
            oVar.m2762f(hsVar.m1493d());
            oVar.m2760g(hsVar.m1498c());
            oVar.m2774b(hsVar.m1521a());
            oVar.m2770c(hsVar.m1499c());
            oVar.m2767d(hsVar.m1507b());
            oVar.m2777a(hsVar.m1517a());
        }
        oVar.m2772b(z);
        return oVar;
    }

    /* renamed from: a */
    private static void m2732a(int i) {
        f23959a = i;
    }

    /* renamed from: a */
    public static void m2729a(Context context, C6278n nVar) {
        Intent intent = new Intent("com.xiaomi.mipush.RECEIVE_MESSAGE");
        intent.setPackage(context.getPackageName());
        intent.putExtra("message_type", 3);
        intent.putExtra("key_command", nVar);
        new PushServiceReceiver().onReceive(context, intent);
    }

    /* renamed from: a */
    private static boolean m2730a(Context context, Intent intent) {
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
    public static boolean m2726b(Context context) {
        Intent intent = new Intent("com.xiaomi.mipush.RECEIVE_MESSAGE");
        intent.setClassName(context.getPackageName(), "com.xiaomi.mipush.sdk.PushServiceReceiver");
        return m2730a(context, intent);
    }
}
