package com.xiaomi.push.service;

import android.content.Context;
import com.xiaomi.p446a.p447a.p448a.AbstractC6188c;
import com.xiaomi.push.AbstractC6444ee;
import com.xiaomi.push.C6434dv;
import com.xiaomi.push.C6440ea;
import com.xiaomi.push.C6542hd;
import com.xiaomi.push.C6570ie;
import com.xiaomi.push.C6581ip;
import com.xiaomi.push.EnumC6544hf;
import com.xiaomi.push.EnumC6554hp;
import java.util.HashMap;

/* renamed from: com.xiaomi.push.service.bb */
/* loaded from: classes2.dex */
public class C6686bb implements AbstractC6444ee {
    @Override // com.xiaomi.push.AbstractC6444ee
    /* renamed from: a */
    public void mo618a(Context context, HashMap<String, String> hashMap) {
        C6570ie ieVar = new C6570ie();
        ieVar.m1258b(C6440ea.m2075a(context).m2077a());
        ieVar.m1251d(C6440ea.m2075a(context).m2066b());
        ieVar.m1254c(EnumC6554hp.AwakeAppResponse.f25135a);
        ieVar.m1267a(C6669at.m663a());
        ieVar.f25408a = hashMap;
        byte[] a = C6581ip.m1017a(C6747y.m428a(ieVar.m1256c(), ieVar.m1260b(), ieVar, EnumC6544hf.Notification));
        if (context instanceof XMPushService) {
            AbstractC6188c.m3173a("MoleInfo : send data directly in pushLayer " + ieVar.m1274a());
            ((XMPushService) context).m860a(context.getPackageName(), a, true);
            return;
        }
        AbstractC6188c.m3173a("MoleInfo : context is not correct in pushLayer " + ieVar.m1274a());
    }

    @Override // com.xiaomi.push.AbstractC6444ee
    /* renamed from: b */
    public void mo617b(Context context, HashMap<String, String> hashMap) {
        C6542hd a = C6542hd.m1648a(context);
        if (a != null) {
            a.m1645a("category_awake_app", "wake_up_app", 1L, C6434dv.m2109a(hashMap));
        }
    }

    @Override // com.xiaomi.push.AbstractC6444ee
    /* renamed from: c */
    public void mo616c(Context context, HashMap<String, String> hashMap) {
        AbstractC6188c.m3173a("MoleInfo：\u3000" + C6434dv.m2107b(hashMap));
    }
}
