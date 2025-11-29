package com.xiaomi.push;

import android.text.TextUtils;
import com.xiaomi.p442a.p443a.p444a.AbstractC16662c;
import com.xiaomi.push.C16876da;
import com.xiaomi.push.service.C17145av;
import java.util.HashMap;

/* renamed from: com.xiaomi.push.eb */
/* loaded from: classes5.dex */
class C16917eb {
    /* renamed from: a */
    public static void m20732a(C17145av.C17147b bVar, String str, AbstractC16936ep epVar) {
        String str2;
        C16876da.C16879c cVar = new C16876da.C16879c();
        if (!TextUtils.isEmpty(bVar.f54618c)) {
            cVar.m20997a(bVar.f54618c);
        }
        if (!TextUtils.isEmpty(bVar.f54621f)) {
            cVar.m20991d(bVar.f54621f);
        }
        if (!TextUtils.isEmpty(bVar.f54622g)) {
            cVar.m20989e(bVar.f54622g);
        }
        cVar.m20995b(bVar.f54620e ? "1" : "0");
        if (!TextUtils.isEmpty(bVar.f54619d)) {
            cVar.m20993c(bVar.f54619d);
        } else {
            cVar.m20993c("XIAOMI-SASL");
        }
        C16920ee eeVar = new C16920ee();
        eeVar.m20715c(bVar.f54617b);
        eeVar.m20726a(Integer.parseInt(bVar.f54623h));
        eeVar.m20718b(bVar.f54616a);
        eeVar.m20722a("BIND", (String) null);
        eeVar.m20723a(eeVar.m20709h());
        AbstractC16662c.m22023a("[Slim]: bind id=" + eeVar.m20709h());
        HashMap hashMap = new HashMap();
        hashMap.put("challenge", str);
        hashMap.put("token", bVar.f54618c);
        hashMap.put("chid", bVar.f54623h);
        hashMap.put("from", bVar.f54617b);
        hashMap.put("id", eeVar.m20709h());
        hashMap.put("to", "xiaomi.com");
        if (bVar.f54620e) {
            hashMap.put("kick", "1");
        } else {
            hashMap.put("kick", "0");
        }
        if (!TextUtils.isEmpty(bVar.f54621f)) {
            hashMap.put("client_attrs", bVar.f54621f);
        } else {
            hashMap.put("client_attrs", "");
        }
        if (!TextUtils.isEmpty(bVar.f54622g)) {
            hashMap.put("cloud_attrs", bVar.f54622g);
        } else {
            hashMap.put("cloud_attrs", "");
        }
        if (bVar.f54619d.equals("XIAOMI-PASS") || bVar.f54619d.equals("XMPUSH-PASS")) {
            str2 = C16798aq.m21359a(bVar.f54619d, null, hashMap, bVar.f54624i);
        } else {
            bVar.f54619d.equals("XIAOMI-SASL");
            str2 = null;
        }
        cVar.m20987f(str2);
        eeVar.m20720a(cVar.m20841z(), (String) null);
        epVar.mo20658b(eeVar);
    }

    /* renamed from: a */
    public static void m20731a(String str, String str2, AbstractC16936ep epVar) {
        C16920ee eeVar = new C16920ee();
        eeVar.m20715c(str2);
        eeVar.m20726a(Integer.parseInt(str));
        eeVar.m20722a("UBND", (String) null);
        epVar.mo20658b(eeVar);
    }
}
