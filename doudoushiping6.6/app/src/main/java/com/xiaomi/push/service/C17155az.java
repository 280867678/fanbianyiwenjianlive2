package com.xiaomi.push.service;

import com.xiaomi.p442a.p443a.p444a.AbstractC16662c;
import com.xiaomi.push.AbstractC16941et;
import com.xiaomi.push.C16876da;
import com.xiaomi.push.C16938eq;
import java.util.Map;

/* renamed from: com.xiaomi.push.service.az */
/* loaded from: classes5.dex */
class C17155az extends C16938eq {

    /* renamed from: d */
    final /* synthetic */ XMPushService f54653d;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C17155az(XMPushService xMPushService, Map map, int i, String str, AbstractC16941et etVar) {
        super(map, i, str, etVar);
        this.f54653d = xMPushService;
    }

    @Override // com.xiaomi.push.C16938eq
    /* renamed from: c */
    public byte[] mo19377c() {
        try {
            C16876da.C16878b bVar = new C16876da.C16878b();
            bVar.m21012a(C17132ak.m19452a().m19444c());
            return bVar.m20841z();
        } catch (Exception e) {
            AbstractC16662c.m22023a("getOBBString err: " + e.toString());
            return null;
        }
    }
}
