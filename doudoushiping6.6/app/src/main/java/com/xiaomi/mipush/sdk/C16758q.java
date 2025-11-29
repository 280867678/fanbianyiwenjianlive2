package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.google.android.exoplayer2.C6240h;
import com.xiaomi.mipush.sdk.C16712au;
import com.xiaomi.p442a.p443a.p444a.AbstractC16662c;
import com.xiaomi.push.C16800as;
import com.xiaomi.push.C16978g;
import com.xiaomi.push.C17000go;
import com.xiaomi.push.C17001gp;
import com.xiaomi.push.C17035hs;
import com.xiaomi.push.C17038hv;
import com.xiaomi.push.C17048ie;
import com.xiaomi.push.C17049if;
import com.xiaomi.push.C17050ig;
import com.xiaomi.push.C17055il;
import com.xiaomi.push.C17056im;
import com.xiaomi.push.C17063it;
import com.xiaomi.push.EnumC16943ev;
import com.xiaomi.push.EnumC17022hf;
import com.xiaomi.push.EnumC17032hp;
import com.xiaomi.push.EnumC17036ht;
import com.xiaomi.push.service.C17197e;
import com.xiaomi.push.service.C17223v;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;

/* renamed from: com.xiaomi.mipush.sdk.q */
/* loaded from: classes3.dex */
public class C16758q {

    /* renamed from: a */
    private static Map<String, C16712au.C16713a> f52650a = new HashMap();

    /* renamed from: b */
    private static Map<String, Long> f52651b = new HashMap();

    /* renamed from: c */
    private static C16759a f52652c;

    /* renamed from: com.xiaomi.mipush.sdk.q$a */
    /* loaded from: classes3.dex */
    public static class C16759a {
        /* renamed from: a */
        public void m21538a(String str, MiPushCommandMessage miPushCommandMessage) {
        }

        /* renamed from: b */
        public void m21537b(String str, MiPushCommandMessage miPushCommandMessage) {
        }

        /* renamed from: c */
        public void m21536c(String str, MiPushCommandMessage miPushCommandMessage) {
        }
    }

    /* renamed from: a */
    private static short m21544a(MiPushMessage miPushMessage, boolean z) {
        String str = miPushMessage.getExtra() == null ? "" : miPushMessage.getExtra().get(C16737c.f52572B);
        int i = 0;
        if (!TextUtils.isEmpty(str)) {
            i = Integer.valueOf(str).intValue();
        }
        if (!z) {
            i = (i & (-4)) + C16978g.EnumC16979a.NOT_ALLOWED.m20444a();
        }
        return (short) i;
    }

    /* renamed from: a */
    public static void m21551a(Context context, MiPushMessage miPushMessage) {
        AbstractC16744j.m21638a(context, miPushMessage);
    }

    /* renamed from: a */
    public static void m21550a(Context context, MiPushMessage miPushMessage, boolean z) {
        if (miPushMessage == null || miPushMessage.getExtra() == null) {
            AbstractC16662c.m22023a("do not ack message, message is null");
            return;
        }
        try {
            C17038hv hvVar = new C17038hv();
            hvVar.m20122b(C16712au.m21784a(context).m21774c());
            hvVar.m20126a(miPushMessage.getMessageId());
            hvVar.m20129a(Long.valueOf(miPushMessage.getExtra().get(C16737c.f52571A)).longValue());
            hvVar.m20125a(m21544a(miPushMessage, z));
            if (!TextUtils.isEmpty(miPushMessage.getTopic())) {
                hvVar.m20119c(miPushMessage.getTopic());
            }
            C16702al.m21843a(context).m21831a((C16702al) hvVar, EnumC17022hf.AckMessage, false, C16770w.m21475a(miPushMessage));
            AbstractC16662c.m22018b("MiPushClient4Hybrid ack mina message, messageId is " + miPushMessage.getMessageId());
        } catch (Throwable th) {
            try {
                AbstractC16662c.m22020a(th);
            } finally {
                miPushMessage.getExtra().remove(C16737c.f52571A);
                miPushMessage.getExtra().remove(C16737c.f52572B);
            }
        }
    }

    /* renamed from: a */
    public static void m21549a(Context context, C17050ig igVar) {
        C16712au.C16713a aVar;
        String b = igVar.m19880b();
        if (igVar.m19887a() == 0 && (aVar = f52650a.get(b)) != null) {
            aVar.m21754a(igVar.f54209e, igVar.f54210f);
            C16712au.m21784a(context).m21782a(b, aVar);
        }
        ArrayList arrayList = null;
        if (!TextUtils.isEmpty(igVar.f54209e)) {
            arrayList = new ArrayList();
            arrayList.add(igVar.f54209e);
        }
        MiPushCommandMessage a = C16770w.m21473a(EnumC16943ev.COMMAND_REGISTER.f53232a, arrayList, igVar.f54199a, igVar.f54208d, null);
        C16759a aVar2 = f52652c;
        if (aVar2 != null) {
            aVar2.m21538a(b, a);
        }
    }

    /* renamed from: a */
    public static void m21548a(Context context, C17056im imVar) {
        MiPushCommandMessage a = C16770w.m21473a(EnumC16943ev.COMMAND_UNREGISTER.f53232a, null, imVar.f54332a, imVar.f54340d, null);
        String a2 = imVar.m19770a();
        C16759a aVar = f52652c;
        if (aVar != null) {
            aVar.m21537b(a2, a);
        }
    }

    /* renamed from: a */
    public static void m21547a(Context context, String str) {
        f52651b.remove(str);
        C16712au.C16713a b = C16712au.m21784a(context).m21776b(str);
        if (b != null) {
            C17055il ilVar = new C17055il();
            ilVar.m19788a(C17223v.m19084a());
            ilVar.m19780d(str);
            ilVar.m19785b(b.f52528a);
            ilVar.m19782c(b.f52530c);
            ilVar.m19778e(b.f52529b);
            C17048ie ieVar = new C17048ie();
            ieVar.m19958c(EnumC17032hp.HybridUnregister.f53842a);
            ieVar.m19962b(C16712au.m21784a(context).m21774c());
            ieVar.m19955d(context.getPackageName());
            ieVar.m19965a(C17001gp.m20341a(ilVar));
            ieVar.m19971a(C17223v.m19084a());
            C16702al.m21843a(context).m21833a((C16702al) ieVar, EnumC17022hf.Notification, (C17035hs) null);
            C16712au.m21784a(context).m21773c(str);
        }
    }

    /* renamed from: a */
    public static void m21546a(Context context, String str, String str2, String str3) {
        if (C16712au.m21784a(context).m21772c(str2, str3, str)) {
            ArrayList arrayList = new ArrayList();
            C16712au.C16713a b = C16712au.m21784a(context).m21776b(str);
            if (b != null) {
                arrayList.add(b.f52530c);
                MiPushCommandMessage a = C16770w.m21473a(EnumC16943ev.COMMAND_REGISTER.f53232a, arrayList, 0L, null, null);
                C16759a aVar = f52652c;
                if (aVar != null) {
                    aVar.m21538a(str, a);
                }
            }
            if (m21539d(context, str)) {
                C17048ie ieVar = new C17048ie();
                ieVar.m19962b(str2);
                ieVar.m19958c(EnumC17032hp.PullOfflineMessage.f53842a);
                ieVar.m19971a(C17223v.m19084a());
                ieVar.m19967a(false);
                C16702al.m21843a(context).m21828a(ieVar, EnumC17022hf.Notification, false, true, null, false, str, str2);
                AbstractC16662c.m22018b("MiPushClient4Hybrid pull offline pass through message");
                m21540c(context, str);
                return;
            }
            return;
        }
        long currentTimeMillis = System.currentTimeMillis();
        if (Math.abs(currentTimeMillis - (f52651b.get(str) != null ? f52651b.get(str).longValue() : 0L)) < C6240h.f19327a) {
            AbstractC16662c.m22023a("MiPushClient4Hybrid  Could not send register message within 5s repeatedly.");
            return;
        }
        f52651b.put(str, Long.valueOf(currentTimeMillis));
        String a2 = C16800as.m21355a(6);
        C16712au.C16713a aVar2 = new C16712au.C16713a(context);
        aVar2.m21747c(str2, str3, a2);
        f52650a.put(str, aVar2);
        C17049if ifVar = new C17049if();
        ifVar.m19933a(C17223v.m19084a());
        ifVar.m19928b(str2);
        ifVar.m19917e(str3);
        ifVar.m19920d(str);
        ifVar.m19914f(a2);
        ifVar.m19923c(C16978g.m20456a(context, context.getPackageName()));
        ifVar.m19929b(C16978g.m20453b(context, context.getPackageName()));
        ifVar.m19908h("3_8_5");
        ifVar.m19937a(30805);
        ifVar.m19936a(EnumC17036ht.Init);
        if (!C17063it.m19699g()) {
            String g = C17000go.m20355g(context);
            if (!TextUtils.isEmpty(g)) {
                ifVar.m19905i(C16800as.m21354a(g));
            }
        }
        int a3 = C17000go.m20380a();
        if (a3 >= 0) {
            ifVar.m19924c(a3);
        }
        C17048ie ieVar2 = new C17048ie();
        ieVar2.m19958c(EnumC17032hp.HybridRegister.f53842a);
        ieVar2.m19962b(C16712au.m21784a(context).m21774c());
        ieVar2.m19955d(context.getPackageName());
        ieVar2.m19965a(C17001gp.m20341a(ifVar));
        ieVar2.m19971a(C17223v.m19084a());
        C16702al.m21843a(context).m21833a((C16702al) ieVar2, EnumC17022hf.Notification, (C17035hs) null);
    }

    /* renamed from: a */
    public static void m21545a(Context context, LinkedList<? extends Object> linkedList) {
        C17197e.m19221a(context, linkedList);
    }

    /* renamed from: a */
    public static void m21543a(C16759a aVar) {
        f52652c = aVar;
    }

    /* renamed from: b */
    public static void m21542b(Context context, MiPushMessage miPushMessage) {
        String str = miPushMessage.getExtra() != null ? miPushMessage.getExtra().get("jobkey") : null;
        if (TextUtils.isEmpty(str)) {
            str = miPushMessage.getMessageId();
        }
        C16700aj.m21861a(context, str);
    }

    /* renamed from: b */
    public static boolean m21541b(Context context, String str) {
        return C16712au.m21784a(context).m21776b(str) != null;
    }

    /* renamed from: c */
    private static void m21540c(Context context, String str) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("mipush_extra", 0);
        sharedPreferences.edit().putLong("last_pull_notification_" + str, System.currentTimeMillis()).commit();
    }

    /* renamed from: d */
    private static boolean m21539d(Context context, String str) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("mipush_extra", 0);
        StringBuilder sb = new StringBuilder();
        sb.append("last_pull_notification_");
        sb.append(str);
        return Math.abs(System.currentTimeMillis() - sharedPreferences.getLong(sb.toString(), -1L)) > C16737c.f52584N;
    }
}
