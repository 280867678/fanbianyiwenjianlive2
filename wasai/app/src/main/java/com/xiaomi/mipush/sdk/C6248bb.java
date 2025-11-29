package com.xiaomi.mipush.sdk;

import android.app.Activity;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.tencent.open.SocialConstants;
import com.xiaomi.p446a.p447a.p448a.AbstractC6188c;
import com.xiaomi.push.AbstractC6582iq;
import com.xiaomi.push.C6302ai;
import com.xiaomi.push.C6440ea;
import com.xiaomi.push.C6570ie;
import com.xiaomi.push.C6581ip;
import com.xiaomi.push.C6613l;
import com.xiaomi.push.EnumC6442ec;
import com.xiaomi.push.EnumC6549hk;
import com.xiaomi.push.EnumC6554hp;
import com.xiaomi.push.service.C6665aq;
import com.xiaomi.push.service.C6669at;
import java.util.HashMap;

/* renamed from: com.xiaomi.mipush.sdk.bb */
/* loaded from: classes2.dex */
public class C6248bb {
    /* renamed from: a */
    public static void m2896a(Context context, Intent intent, Uri uri) {
        C6440ea a;
        EnumC6442ec ecVar;
        if (context != null) {
            C6222af.m3023a(context).m3026a();
            if (C6440ea.m2075a(context.getApplicationContext()).m2078a() == null) {
                C6440ea.m2075a(context.getApplicationContext()).m2067a(C6232ao.m2965a(context.getApplicationContext()).m2956c(), context.getPackageName(), C6665aq.m676a(context.getApplicationContext()).m679a(EnumC6549hk.AwakeInfoUploadWaySwitch.m1596a(), 0), new C6234ap());
                C6665aq.m676a(context).m674a(new C6250bd(102, "awake online config", context));
            }
            if ((context instanceof Activity) && intent != null) {
                a = C6440ea.m2075a(context.getApplicationContext());
                ecVar = EnumC6442ec.ACTIVITY;
            } else if (!(context instanceof Service) || intent == null) {
                if (uri != null && !TextUtils.isEmpty(uri.toString())) {
                    C6440ea.m2075a(context.getApplicationContext()).m2071a(EnumC6442ec.PROVIDER, context, (Intent) null, uri.toString());
                    return;
                }
                return;
            } else if ("com.xiaomi.mipush.sdk.WAKEUP".equals(intent.getAction())) {
                a = C6440ea.m2075a(context.getApplicationContext());
                ecVar = EnumC6442ec.SERVICE_COMPONENT;
            } else {
                a = C6440ea.m2075a(context.getApplicationContext());
                ecVar = EnumC6442ec.SERVICE_ACTION;
            }
            a.m2071a(ecVar, context, intent, (String) null);
        }
    }

    /* renamed from: a */
    private static void m2895a(Context context, C6570ie ieVar) {
        boolean a = C6665aq.m676a(context).m677a(EnumC6549hk.AwakeAppPingSwitch.m1596a(), false);
        int a2 = C6665aq.m676a(context).m679a(EnumC6549hk.AwakeAppPingFrequency.m1596a(), 0);
        if (a2 >= 0 && a2 < 30) {
            AbstractC6188c.m3165c("aw_ping: frquency need > 30s.");
            a2 = 30;
        }
        if (a2 < 0) {
            a = false;
        }
        if (!C6613l.m935a()) {
            m2894a(context, ieVar, a, a2);
        } else if (a) {
            C6302ai.m2687a(context.getApplicationContext()).m2684a((C6302ai.AbstractRunnableC6303a) new C6249bc(ieVar, context), a2);
        }
    }

    /* renamed from: a */
    public static final <T extends AbstractC6582iq<T, ?>> void m2894a(Context context, T t, boolean z, int i) {
        byte[] a = C6581ip.m1017a(t);
        if (a == null) {
            AbstractC6188c.m3173a("send message fail, because msgBytes is null.");
            return;
        }
        Intent intent = new Intent();
        intent.setAction("action_help_ping");
        intent.putExtra("extra_help_ping_switch", z);
        intent.putExtra("extra_help_ping_frequency", i);
        intent.putExtra("mipush_payload", a);
        intent.putExtra("com.xiaomi.mipush.MESSAGE_CACHE", true);
        C6222af.m3023a(context).m3022a(intent);
    }

    /* renamed from: a */
    public static void m2893a(Context context, String str) {
        AbstractC6188c.m3173a("aw_ping : send aw_ping cmd and content to push service from 3rd app");
        HashMap hashMap = new HashMap();
        hashMap.put("awake_info", str);
        hashMap.put("event_type", String.valueOf(9999));
        hashMap.put(SocialConstants.PARAM_COMMENT, "ping message");
        C6570ie ieVar = new C6570ie();
        ieVar.m1258b(C6232ao.m2965a(context).m2956c());
        ieVar.m1251d(context.getPackageName());
        ieVar.m1254c(EnumC6554hp.AwakeAppResponse.f25135a);
        ieVar.m1267a(C6669at.m663a());
        ieVar.f25408a = hashMap;
        m2895a(context, ieVar);
    }

    /* renamed from: a */
    public static void m2892a(Context context, String str, int i, String str2) {
        C6570ie ieVar = new C6570ie();
        ieVar.m1258b(str);
        ieVar.m1264a(new HashMap());
        ieVar.m1273a().put("extra_aw_app_online_cmd", String.valueOf(i));
        ieVar.m1273a().put("extra_help_aw_info", str2);
        ieVar.m1267a(C6669at.m663a());
        byte[] a = C6581ip.m1017a(ieVar);
        if (a == null) {
            AbstractC6188c.m3173a("send message fail, because msgBytes is null.");
            return;
        }
        Intent intent = new Intent();
        intent.setAction("action_aw_app_logic");
        intent.putExtra("mipush_payload", a);
        C6222af.m3023a(context).m3022a(intent);
    }
}
