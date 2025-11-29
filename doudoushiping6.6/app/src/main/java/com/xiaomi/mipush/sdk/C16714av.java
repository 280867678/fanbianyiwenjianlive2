package com.xiaomi.mipush.sdk;

import android.content.Context;
import com.xiaomi.p442a.p443a.p444a.AbstractC16662c;
import com.xiaomi.push.AbstractC16897dk;
import com.xiaomi.push.C16888db;
import com.xiaomi.push.C16894dh;
import com.xiaomi.push.C17035hs;
import com.xiaomi.push.C17048ie;
import com.xiaomi.push.EnumC17022hf;
import com.xiaomi.push.EnumC17032hp;
import com.xiaomi.push.service.C17223v;
import java.util.HashMap;

/* renamed from: com.xiaomi.mipush.sdk.av */
/* loaded from: classes3.dex */
public class C16714av implements AbstractC16897dk {
    @Override // com.xiaomi.push.AbstractC16897dk
    /* renamed from: a */
    public void mo19472a(Context context, HashMap<String, String> hashMap) {
        C17048ie ieVar = new C17048ie();
        ieVar.m19962b(C16894dh.m20838a(context).m20830b());
        ieVar.m19955d(C16894dh.m20838a(context).m20827c());
        ieVar.m19958c(EnumC17032hp.AwakeAppResponse.f53842a);
        ieVar.m19971a(C17223v.m19084a());
        ieVar.f54108a = hashMap;
        C16702al.m21843a(context).m21830a((C16702al) ieVar, EnumC17022hf.Notification, true, (C17035hs) null, true);
        AbstractC16662c.m22023a("MoleInfo：\u3000send data in app layer");
    }

    @Override // com.xiaomi.push.AbstractC16897dk
    /* renamed from: b */
    public void mo19471b(Context context, HashMap<String, String> hashMap) {
        C16761s.m21531a("category_awake_app", "wake_up_app", 1L, C16888db.m20870a(hashMap));
        AbstractC16662c.m22023a("MoleInfo：\u3000send data in app layer");
    }

    @Override // com.xiaomi.push.AbstractC16897dk
    /* renamed from: c */
    public void mo19470c(Context context, HashMap<String, String> hashMap) {
        AbstractC16662c.m22023a("MoleInfo：\u3000" + C16888db.m20868b(hashMap));
        String str = hashMap.get("awake_info");
        if (String.valueOf(1007).equals(hashMap.get("event_type"))) {
            C16727bg.m21691a(context, str);
        }
    }
}
