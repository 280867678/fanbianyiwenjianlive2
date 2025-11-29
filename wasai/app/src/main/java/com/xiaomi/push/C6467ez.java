package com.xiaomi.push;

import android.text.TextUtils;
import cn.jpush.android.api.JThirdPlatFormInterface;
import com.tencent.qcloud.tim.uikit.utils.TUIKitConstants;
import com.xiaomi.p446a.p447a.p448a.AbstractC6188c;
import com.xiaomi.push.C6422du;
import com.xiaomi.push.service.C6671av;
import java.util.HashMap;

/* renamed from: com.xiaomi.push.ez */
/* loaded from: classes2.dex */
class C6467ez {
    /* renamed from: a */
    public static void m1944a(C6671av.C6673b bVar, String str, AbstractC6485fl flVar) {
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        C6422du.C6425c cVar = new C6422du.C6425c();
        if (!TextUtils.isEmpty(bVar.f25904c)) {
            cVar.m2192a(bVar.f25904c);
        }
        if (!TextUtils.isEmpty(bVar.f25906e)) {
            cVar.m2185d(bVar.f25906e);
        }
        if (!TextUtils.isEmpty(bVar.f25907f)) {
            cVar.m2182e(bVar.f25907f);
        }
        cVar.m2191b(bVar.f25900a ? "1" : "0");
        cVar.m2188c(!TextUtils.isEmpty(bVar.f25905d) ? bVar.f25905d : "XIAOMI-SASL");
        C6469fa faVar = new C6469fa();
        faVar.m1921c(bVar.f25902b);
        faVar.m1934a(Integer.parseInt(bVar.f25908g));
        faVar.m1923b(bVar.f25898a);
        faVar.m1929a("BIND", (String) null);
        faVar.m1931a(faVar.m1919e());
        AbstractC6188c.m3173a("[Slim]: bind id=" + faVar.m1919e());
        HashMap hashMap = new HashMap();
        hashMap.put("challenge", str);
        hashMap.put(JThirdPlatFormInterface.KEY_TOKEN, bVar.f25904c);
        hashMap.put("chid", bVar.f25908g);
        hashMap.put(TUIKitConstants.ProfileType.FROM, bVar.f25902b);
        hashMap.put("id", faVar.m1919e());
        hashMap.put("to", "xiaomi.com");
        if (bVar.f25900a) {
            str2 = "kick";
            str3 = "1";
        } else {
            str2 = "kick";
            str3 = "0";
        }
        hashMap.put(str2, str3);
        if (!TextUtils.isEmpty(bVar.f25906e)) {
            str4 = "client_attrs";
            str5 = bVar.f25906e;
        } else {
            str4 = "client_attrs";
            str5 = "";
        }
        hashMap.put(str4, str5);
        if (!TextUtils.isEmpty(bVar.f25907f)) {
            str6 = "cloud_attrs";
            str7 = bVar.f25907f;
        } else {
            str6 = "cloud_attrs";
            str7 = "";
        }
        hashMap.put(str6, str7);
        if (bVar.f25905d.equals("XIAOMI-PASS") || bVar.f25905d.equals("XMPUSH-PASS")) {
            str8 = C6345bk.m2526a(bVar.f25905d, null, hashMap, bVar.f25909h);
        } else {
            bVar.f25905d.equals("XIAOMI-SASL");
            str8 = null;
        }
        cVar.m2179f(str8);
        faVar.m1926a(cVar.mo26326a(), (String) null);
        flVar.mo1864b(faVar);
    }

    /* renamed from: a */
    public static void m1943a(String str, String str2, AbstractC6485fl flVar) {
        C6469fa faVar = new C6469fa();
        faVar.m1921c(str2);
        faVar.m1934a(Integer.parseInt(str));
        faVar.m1929a("UBND", (String) null);
        flVar.mo1864b(faVar);
    }
}
