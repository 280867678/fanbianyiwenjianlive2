package com.xiaomi.mipush.sdk;

import android.content.Context;
import com.xiaomi.p446a.p447a.p448a.AbstractC6188c;
import com.xiaomi.push.AbstractC6444ee;
import com.xiaomi.push.C6434dv;
import com.xiaomi.push.C6440ea;
import com.xiaomi.push.C6557hs;
import com.xiaomi.push.C6570ie;
import com.xiaomi.push.EnumC6544hf;
import com.xiaomi.push.EnumC6554hp;
import com.xiaomi.push.service.C6669at;
import java.util.HashMap;

/* renamed from: com.xiaomi.mipush.sdk.ap */
/* loaded from: classes2.dex */
public class C6234ap implements AbstractC6444ee {
    @Override // com.xiaomi.push.AbstractC6444ee
    /* renamed from: a */
    public void mo618a(Context context, HashMap<String, String> hashMap) {
        C6570ie ieVar = new C6570ie();
        ieVar.m1258b(C6440ea.m2075a(context).m2077a());
        ieVar.m1251d(C6440ea.m2075a(context).m2066b());
        ieVar.m1254c(EnumC6554hp.AwakeAppResponse.f25135a);
        ieVar.m1267a(C6669at.m663a());
        ieVar.f25408a = hashMap;
        C6222af.m3023a(context).m3010a((C6222af) ieVar, EnumC6544hf.Notification, true, (C6557hs) null, true);
        AbstractC6188c.m3173a("MoleInfo：\u3000send data in app layer");
    }

    @Override // com.xiaomi.push.AbstractC6444ee
    /* renamed from: b */
    public void mo617b(Context context, HashMap<String, String> hashMap) {
        C6280p.m2754a("category_awake_app", "wake_up_app", 1L, C6434dv.m2109a(hashMap));
        AbstractC6188c.m3173a("MoleInfo：\u3000send data in app layer");
    }

    @Override // com.xiaomi.push.AbstractC6444ee
    /* renamed from: c */
    public void mo616c(Context context, HashMap<String, String> hashMap) {
        AbstractC6188c.m3173a("MoleInfo：\u3000" + C6434dv.m2107b(hashMap));
        String str = hashMap.get("awake_info");
        if (String.valueOf(1007).equals(hashMap.get("event_type"))) {
            C6248bb.m2893a(context, str);
        }
    }
}
