package com.xiaomi.mipush.sdk;

import android.app.Activity;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.xiaomi.p442a.p443a.p444a.AbstractC16662c;
import com.xiaomi.push.AbstractC17060iq;
import com.xiaomi.push.C16894dh;
import com.xiaomi.push.C17001gp;
import com.xiaomi.push.C17048ie;
import com.xiaomi.push.C17063it;
import com.xiaomi.push.C17088m;
import com.xiaomi.push.EnumC16918ec;
import com.xiaomi.push.EnumC17027hk;
import com.xiaomi.push.EnumC17032hp;
import com.xiaomi.push.service.C17219s;
import com.xiaomi.push.service.C17223v;
import java.util.HashMap;
import p477jc.materialsearchview.MaterialSearchView;

/* renamed from: com.xiaomi.mipush.sdk.bg */
/* loaded from: classes3.dex */
public class C16727bg {
    /* renamed from: a */
    public static void m21694a(Context context, Intent intent, Uri uri) {
        C16894dh a;
        EnumC16918ec ecVar;
        if (context != null) {
            C16702al.m21843a(context).m21846a();
            if (C16894dh.m20838a(context.getApplicationContext()).m20840a() == null) {
                C16894dh.m20838a(context.getApplicationContext()).m20831a(C16712au.m21784a(context.getApplicationContext()).m21774c(), context.getPackageName(), C17219s.m19098a(context.getApplicationContext()).m19101a(EnumC17027hk.AwakeInfoUploadWaySwitch.m20262a(), 0), new C16714av());
                C17219s.m19098a(context).m19096a(new C16729bi(102, "awake online config", context));
            }
            if ((context instanceof Activity) && intent != null) {
                a = C16894dh.m20838a(context.getApplicationContext());
                ecVar = EnumC16918ec.ACTIVITY;
            } else if (!(context instanceof Service) || intent == null) {
                if (uri != null && !TextUtils.isEmpty(uri.toString())) {
                    C16894dh.m20838a(context.getApplicationContext()).m20834a(EnumC16918ec.PROVIDER, context, (Intent) null, uri.toString());
                    return;
                }
                return;
            } else if ("com.xiaomi.mipush.sdk.WAKEUP".equals(intent.getAction())) {
                a = C16894dh.m20838a(context.getApplicationContext());
                ecVar = EnumC16918ec.SERVICE_COMPONENT;
            } else {
                a = C16894dh.m20838a(context.getApplicationContext());
                ecVar = EnumC16918ec.SERVICE_ACTION;
            }
            a.m20834a(ecVar, context, intent, (String) null);
        }
    }

    /* renamed from: a */
    private static void m21693a(Context context, C17048ie ieVar) {
        boolean a = C17219s.m19098a(context).m19099a(EnumC17027hk.AwakeAppPingSwitch.m20262a(), false);
        int a2 = C17219s.m19098a(context).m19101a(EnumC17027hk.AwakeAppPingFrequency.m20262a(), 0);
        if (a2 >= 0 && a2 < 30) {
            AbstractC16662c.m22015c("aw_ping: frquency need > 30s.");
            a2 = 30;
        }
        if (a2 < 0) {
            a = false;
        }
        if (!C17063it.m19711a()) {
            m21692a(context, ieVar, a, a2);
        } else if (a) {
            C17088m.m19613a(context.getApplicationContext()).m19611a((C17088m.AbstractRunnableC17089a) new C16728bh(ieVar, context), a2);
        }
    }

    /* renamed from: a */
    public static final <T extends AbstractC17060iq<T, ?>> void m21692a(Context context, T t, boolean z, int i) {
        byte[] a = C17001gp.m20341a(t);
        if (a == null) {
            AbstractC16662c.m22023a("send message fail, because msgBytes is null.");
            return;
        }
        Intent intent = new Intent();
        intent.setAction("action_help_ping");
        intent.putExtra("extra_help_ping_switch", z);
        intent.putExtra("extra_help_ping_frequency", i);
        intent.putExtra("mipush_payload", a);
        intent.putExtra("com.xiaomi.mipush.MESSAGE_CACHE", true);
        C16702al.m21843a(context).m21842a(intent);
    }

    /* renamed from: a */
    public static void m21691a(Context context, String str) {
        AbstractC16662c.m22023a("aw_ping : send aw_ping cmd and content to push service from 3rd app");
        HashMap hashMap = new HashMap();
        hashMap.put("awake_info", str);
        hashMap.put("event_type", String.valueOf((int) MaterialSearchView.REQUEST_VOICE));
        hashMap.put("description", "ping message");
        C17048ie ieVar = new C17048ie();
        ieVar.m19962b(C16712au.m21784a(context).m21774c());
        ieVar.m19955d(context.getPackageName());
        ieVar.m19958c(EnumC17032hp.AwakeAppResponse.f53842a);
        ieVar.m19971a(C17223v.m19084a());
        ieVar.f54108a = hashMap;
        m21693a(context, ieVar);
    }

    /* renamed from: a */
    public static void m21690a(Context context, String str, int i, String str2) {
        C17048ie ieVar = new C17048ie();
        ieVar.m19962b(str);
        ieVar.m19968a(new HashMap());
        ieVar.m19977a().put("extra_aw_app_online_cmd", String.valueOf(i));
        ieVar.m19977a().put("extra_help_aw_info", str2);
        ieVar.m19971a(C17223v.m19084a());
        byte[] a = C17001gp.m20341a(ieVar);
        if (a == null) {
            AbstractC16662c.m22023a("send message fail, because msgBytes is null.");
            return;
        }
        Intent intent = new Intent();
        intent.setAction("action_aw_app_logic");
        intent.putExtra("mipush_payload", a);
        C16702al.m21843a(context).m21842a(intent);
    }
}
