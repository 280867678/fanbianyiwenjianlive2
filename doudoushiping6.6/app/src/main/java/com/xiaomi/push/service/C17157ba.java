package com.xiaomi.push.service;

import com.xiaomi.push.service.C17145av;
import com.xiaomi.push.service.XMPushService;

/* renamed from: com.xiaomi.push.service.ba */
/* loaded from: classes5.dex */
class C17157ba implements C17145av.AbstractC17146a {

    /* renamed from: a */
    final /* synthetic */ XMPushService f54664a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C17157ba(XMPushService xMPushService) {
        this.f54664a = xMPushService;
    }

    @Override // com.xiaomi.push.service.C17145av.AbstractC17146a
    /* renamed from: a */
    public void mo19369a() {
        this.f54664a.m19523r();
        if (C17145av.m19409a().m19399c() <= 0) {
            XMPushService xMPushService = this.f54664a;
            xMPushService.m19573a(new XMPushService.C17107f(12, null));
        }
    }
}
