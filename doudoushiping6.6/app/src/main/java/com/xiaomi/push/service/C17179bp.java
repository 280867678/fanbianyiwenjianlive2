package com.xiaomi.push.service;

import android.content.Context;
import com.google.android.exoplayer2.text.p214f.C6639b;
import com.one.cucumber.constants.C8899c;
import com.xiaomi.mipush.sdk.C16737c;
import com.xiaomi.push.C16978g;
import com.xiaomi.push.C17076je;
import com.xiaomi.push.service.C17145av;
import java.util.Locale;

/* renamed from: com.xiaomi.push.service.bp */
/* loaded from: classes5.dex */
public class C17179bp {

    /* renamed from: a */
    public final String f54707a;

    /* renamed from: b */
    public final String f54708b;

    /* renamed from: c */
    public final String f54709c;

    /* renamed from: d */
    public final String f54710d;

    /* renamed from: e */
    public final String f54711e;

    /* renamed from: f */
    public final String f54712f;

    /* renamed from: g */
    public final int f54713g;

    public C17179bp(String str, String str2, String str3, String str4, String str5, String str6, int i) {
        this.f54707a = str;
        this.f54708b = str2;
        this.f54709c = str3;
        this.f54710d = str4;
        this.f54711e = str5;
        this.f54712f = str6;
        this.f54713g = i;
    }

    /* renamed from: a */
    public static boolean m19309a() {
        try {
            return C17076je.m19647a(null, "miui.os.Build").getField("IS_ALPHA_BUILD").getBoolean(null);
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: a */
    public static boolean m19308a(Context context) {
        return "com.xiaomi.xmsf".equals(context.getPackageName()) && m19309a();
    }

    /* renamed from: b */
    private static boolean m19305b(Context context) {
        return context.getPackageName().equals("com.xiaomi.xmsf");
    }

    /* renamed from: a */
    public C17145av.C17147b m19307a(XMPushService xMPushService) {
        C17145av.C17147b bVar = new C17145av.C17147b(xMPushService);
        m19306a(bVar, xMPushService, xMPushService.m19542e(), C8899c.C8901b.f28958c);
        return bVar;
    }

    /* renamed from: a */
    public C17145av.C17147b m19306a(C17145av.C17147b bVar, Context context, C17167bi biVar, String str) {
        bVar.f54616a = context.getPackageName();
        bVar.f54617b = this.f54707a;
        bVar.f54624i = this.f54709c;
        bVar.f54618c = this.f54708b;
        bVar.f54623h = "5";
        bVar.f54619d = "XMPUSH-PASS";
        bVar.f54620e = false;
        bVar.f54621f = String.format("%1$s:%2$s,%3$s:%4$s,%5$s:%6$s:%7$s:%8$s,%9$s:%10$s,%11$s:%12$s", "sdk_ver", 43, "cpvn", "3_8_5", "cpvc", 30805, "aapn", m19305b(context) ? C16978g.m20454b(context) : "", "country_code", C17156b.m19375a(context).m19371b(), C6639b.f21515k, C17156b.m19375a(context).m19376a());
        bVar.f54622g = String.format("%1$s:%2$s,%3$s:%4$s,%5$s:%6$s,sync:1", "appid", m19305b(context) ? "1000271" : this.f54710d, "locale", Locale.getDefault().toString(), C16737c.f52599o, C17076je.m19643c(context));
        if (m19308a(context)) {
            bVar.f54622g += String.format(",%1$s:%2$s", "ab", str);
        }
        bVar.f54626k = biVar;
        return bVar;
    }
}
