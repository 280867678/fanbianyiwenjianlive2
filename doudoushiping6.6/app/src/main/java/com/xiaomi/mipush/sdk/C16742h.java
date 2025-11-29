package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.google.android.exoplayer2.C6240h;
import com.umeng.socialize.net.dplus.C16398a;
import com.xiaomi.p442a.p443a.p444a.AbstractC16662c;
import org.json.JSONObject;

/* renamed from: com.xiaomi.mipush.sdk.h */
/* loaded from: classes3.dex */
public class C16742h {

    /* renamed from: a */
    private static boolean f52624a;

    /* renamed from: a */
    public static synchronized void m21672a(Context context) {
        synchronized (C16742h.class) {
            context.getSharedPreferences("mipush_extra", 0).edit().putLong("last_connect_time", System.currentTimeMillis()).commit();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0026, code lost:
        r2 = r3.getString("pushMsg");
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void m21671a(android.content.Context r5, java.lang.String r6) {
        /*
            java.lang.String r0 = "pushMsg"
            boolean r1 = android.text.TextUtils.isEmpty(r6)
            java.lang.String r2 = ""
            if (r1 != 0) goto L37
            org.json.JSONArray r1 = new org.json.JSONArray     // Catch: java.lang.Exception -> L2f
            r1.<init>(r6)     // Catch: java.lang.Exception -> L2f
            int r6 = r1.length()     // Catch: java.lang.Exception -> L2f
            if (r6 <= 0) goto L37
            r6 = 0
        L16:
            int r3 = r1.length()     // Catch: java.lang.Exception -> L2f
            if (r6 >= r3) goto L37
            org.json.JSONObject r3 = r1.getJSONObject(r6)     // Catch: java.lang.Exception -> L2f
            boolean r4 = r3.has(r0)     // Catch: java.lang.Exception -> L2f
            if (r4 == 0) goto L2c
            java.lang.String r6 = r3.getString(r0)     // Catch: java.lang.Exception -> L2f
            r2 = r6
            goto L37
        L2c:
            int r6 = r6 + 1
            goto L16
        L2f:
            r6 = move-exception
            java.lang.String r6 = r6.toString()
            com.xiaomi.p442a.p443a.p444a.AbstractC16662c.m22013d(r6)
        L37:
            com.xiaomi.mipush.sdk.PushMessageReceiver r6 = com.xiaomi.mipush.sdk.C16720ba.m21709c(r5)
            if (r6 == 0) goto L51
            com.xiaomi.mipush.sdk.MiPushMessage r0 = com.xiaomi.mipush.sdk.C16720ba.m21715a(r2)
            java.util.Map r1 = r0.getExtra()
            java.lang.String r2 = "notify_effect"
            boolean r1 = r1.containsKey(r2)
            if (r1 == 0) goto L4e
            return
        L4e:
            r6.mo21882b(r5, r0)
        L51:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.mipush.sdk.C16742h.m21671a(android.content.Context, java.lang.String):void");
    }

    /* renamed from: a */
    public static void m21670a(Intent intent) {
        C16720ba.m21718a(intent);
    }

    /* renamed from: a */
    public static void m21669a(String str, int i) {
        C16720ba.m21714a(str, i);
    }

    /* renamed from: a */
    public static void m21668a(boolean z) {
        f52624a = z;
    }

    /* renamed from: a */
    public static boolean m21673a() {
        return f52624a;
    }

    /* renamed from: b */
    public static void m21666b(Context context, String str) {
        String str2 = "";
        try {
            if (!TextUtils.isEmpty(str)) {
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.has(C16398a.f51310e)) {
                    str2 = jSONObject.getString(C16398a.f51310e);
                }
            }
        } catch (Exception e) {
            AbstractC16662c.m22013d(e.toString());
        }
        PushMessageReceiver c = C16720ba.m21709c(context);
        if (c != null) {
            c.mo21885a(context, C16720ba.m21715a(str2));
        }
    }

    /* renamed from: b */
    public static synchronized boolean m21667b(Context context) {
        boolean z;
        synchronized (C16742h.class) {
            z = false;
            if (Math.abs(System.currentTimeMillis() - context.getSharedPreferences("mipush_extra", 0).getLong("last_connect_time", -1L)) > C6240h.f19327a) {
                z = true;
            }
        }
        return z;
    }

    /* renamed from: c */
    public static synchronized void m21665c(Context context) {
        synchronized (C16742h.class) {
            context.getSharedPreferences("mipush_extra", 0).edit().putLong("last_get_token_time", System.currentTimeMillis()).commit();
        }
    }

    /* renamed from: c */
    public static void m21664c(Context context, String str) {
        C16720ba.m21720a(context, EnumC16739e.ASSEMBLE_PUSH_HUAWEI, str);
    }

    /* renamed from: d */
    public static synchronized boolean m21663d(Context context) {
        boolean z;
        synchronized (C16742h.class) {
            z = false;
            if (Math.abs(System.currentTimeMillis() - context.getSharedPreferences("mipush_extra", 0).getLong("last_get_token_time", -1L)) > 172800000) {
                z = true;
            }
        }
        return z;
    }

    /* renamed from: e */
    public static boolean m21662e(Context context) {
        String a = C16720ba.m21717a(EnumC16739e.ASSEMBLE_PUSH_HUAWEI);
        if (TextUtils.isEmpty(a)) {
            return false;
        }
        String a2 = C16720ba.m21719a(context, a);
        String a3 = C16693ac.m21879a(context).m21878a(EnumC16711at.UPLOAD_HUAWEI_TOKEN);
        return !TextUtils.isEmpty(a2) && !TextUtils.isEmpty(a3) && "synced".equals(a3);
    }

    /* renamed from: f */
    public static boolean m21661f(Context context) {
        return AbstractC16744j.m21576q(context);
    }

    /* renamed from: g */
    public static void m21660g(Context context) {
        AbstractC16690a c = C16716ax.m21743a(context).m21733c(EnumC16739e.ASSEMBLE_PUSH_HUAWEI);
        if (c != null) {
            c.mo21744a();
        }
    }

    /* renamed from: h */
    public static boolean m21659h(Context context) {
        return C16720ba.m21713b(context);
    }
}
