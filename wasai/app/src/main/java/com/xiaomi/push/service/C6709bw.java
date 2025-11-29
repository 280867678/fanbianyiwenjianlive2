package com.xiaomi.push.service;

import com.xiaomi.p446a.p447a.p448a.AbstractC6188c;
import com.xiaomi.push.AbstractC6490fp;
import com.xiaomi.push.C6422du;
import com.xiaomi.push.C6487fm;
import java.util.Map;

/* renamed from: com.xiaomi.push.service.bw */
/* loaded from: classes2.dex */
class C6709bw extends C6487fm {

    /* renamed from: a */
    final /* synthetic */ XMPushService f26017a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6709bw(XMPushService xMPushService, Map map, int i, String str, AbstractC6490fp fpVar) {
        super(map, i, str, fpVar);
        this.f26017a = xMPushService;
    }

    @Override // com.xiaomi.push.C6487fm
    /* renamed from: a */
    public byte[] mo554a() {
        try {
            C6422du.C6424b bVar = new C6422du.C6424b();
            bVar.m2203a(C6693bi.m596a().m598a());
            return bVar.mo26326a();
        } catch (Exception e) {
            AbstractC6188c.m3173a("getOBBString err: " + e.toString());
            return null;
        }
    }
}
