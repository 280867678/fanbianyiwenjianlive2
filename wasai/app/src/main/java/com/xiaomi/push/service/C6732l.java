package com.xiaomi.push.service;

import android.content.Context;
import com.xiaomi.push.C6501g;
import com.xiaomi.push.C6749t;
import com.xiaomi.push.service.C6671av;
import java.util.Locale;

/* renamed from: com.xiaomi.push.service.l */
/* loaded from: classes2.dex */
public class C6732l {

    /* renamed from: a */
    public final int f26061a;

    /* renamed from: a */
    public final String f26062a;

    /* renamed from: b */
    public final String f26063b;

    /* renamed from: c */
    public final String f26064c;

    /* renamed from: d */
    public final String f26065d;

    /* renamed from: e */
    public final String f26066e;

    /* renamed from: f */
    public final String f26067f;

    public C6732l(String str, String str2, String str3, String str4, String str5, String str6, int i) {
        this.f26062a = str;
        this.f26063b = str2;
        this.f26064c = str3;
        this.f26065d = str4;
        this.f26066e = str5;
        this.f26067f = str6;
        this.f26061a = i;
    }

    /* renamed from: a */
    public static boolean m493a() {
        try {
            return C6749t.m417a(null, "miui.os.Build").getField("IS_ALPHA_BUILD").getBoolean(null);
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: a */
    public static boolean m492a(Context context) {
        return "com.xiaomi.xmsf".equals(context.getPackageName()) && m493a();
    }

    /* renamed from: b */
    private static boolean m489b(Context context) {
        return context.getPackageName().equals("com.xiaomi.xmsf");
    }

    /* renamed from: a */
    public C6671av.C6673b m491a(XMPushService xMPushService) {
        C6671av.C6673b bVar = new C6671av.C6673b(xMPushService);
        m490a(bVar, xMPushService, xMPushService.m856b(), "c");
        return bVar;
    }

    /* renamed from: a */
    public C6671av.C6673b m490a(C6671av.C6673b bVar, Context context, C6720e eVar, String str) {
        bVar.f25898a = context.getPackageName();
        bVar.f25902b = this.f26062a;
        bVar.f25909h = this.f26064c;
        bVar.f25904c = this.f26063b;
        bVar.f25908g = "5";
        bVar.f25905d = "XMPUSH-PASS";
        bVar.f25900a = false;
        String str2 = "";
        if (m489b(context)) {
            str2 = C6501g.m1802b(context);
        }
        bVar.f25906e = String.format("%1$s:%2$s,%3$s:%4$s,%5$s:%6$s:%7$s:%8$s,%9$s:%10$s,%11$s:%12$s", "sdk_ver", 43, "cpvn", "3_8_5", "cpvc", 30805, "aapn", str2, "country_code", C6641a.m823a(context).m819b(), "region", C6641a.m823a(context).m824a());
        bVar.f25907f = String.format("%1$s:%2$s,%3$s:%4$s,%5$s:%6$s,sync:1", "appid", m489b(context) ? "1000271" : this.f26065d, "locale", Locale.getDefault().toString(), "miid", C6749t.m420a(context));
        if (m492a(context)) {
            bVar.f25907f += String.format(",%1$s:%2$s", "ab", str);
        }
        bVar.f25897a = eVar;
        return bVar;
    }
}
