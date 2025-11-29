package com.xiaomi.push.service;

import android.content.Context;
import com.xiaomi.p442a.p443a.p444a.AbstractC16662c;
import com.xiaomi.push.AbstractC16897dk;
import com.xiaomi.push.C16888db;
import com.xiaomi.push.C16894dh;
import com.xiaomi.push.C16998gm;
import com.xiaomi.push.C17001gp;
import com.xiaomi.push.C17048ie;
import com.xiaomi.push.EnumC17022hf;
import com.xiaomi.push.EnumC17032hp;
import java.util.HashMap;

/* renamed from: com.xiaomi.push.service.ad */
/* loaded from: classes5.dex */
public class C17125ad implements AbstractC16897dk {
    @Override // com.xiaomi.push.AbstractC16897dk
    /* renamed from: a */
    public void mo19472a(Context context, HashMap<String, String> hashMap) {
        C17048ie ieVar = new C17048ie();
        ieVar.m19962b(C16894dh.m20838a(context).m20830b());
        ieVar.m19955d(C16894dh.m20838a(context).m20827c());
        ieVar.m19958c(EnumC17032hp.AwakeAppResponse.f53842a);
        ieVar.m19971a(C17223v.m19084a());
        ieVar.f54108a = hashMap;
        byte[] a = C17001gp.m20341a(C17194cc.m19248a(ieVar.m19960c(), ieVar.m19964b(), ieVar, EnumC17022hf.Notification));
        if (context instanceof XMPushService) {
            AbstractC16662c.m22023a("MoleInfo : send data directly in pushLayer " + ieVar.m19978a());
            ((XMPushService) context).m19562a(context.getPackageName(), a, true);
            return;
        }
        AbstractC16662c.m22023a("MoleInfo : context is not correct in pushLayer " + ieVar.m19978a());
    }

    @Override // com.xiaomi.push.AbstractC16897dk
    /* renamed from: b */
    public void mo19471b(Context context, HashMap<String, String> hashMap) {
        C16998gm a = C16998gm.m20386a(context);
        if (a != null) {
            a.m20383a("category_awake_app", "wake_up_app", 1L, C16888db.m20870a(hashMap));
        }
    }

    @Override // com.xiaomi.push.AbstractC16897dk
    /* renamed from: c */
    public void mo19470c(Context context, HashMap<String, String> hashMap) {
        AbstractC16662c.m22023a("MoleInfo：\u3000" + C16888db.m20868b(hashMap));
    }
}
