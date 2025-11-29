package com.xiaomi.push.service;

import com.xiaomi.push.service.C17145av;
import com.xiaomi.push.service.XMPushService;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.xiaomi.push.service.x */
/* loaded from: classes5.dex */
public class C17225x implements C17145av.C17147b.AbstractC17148a {

    /* renamed from: a */
    final /* synthetic */ C17145av.C17147b f54818a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C17225x(C17145av.C17147b bVar) {
        this.f54818a = bVar;
    }

    @Override // com.xiaomi.push.service.C17145av.C17147b.AbstractC17148a
    /* renamed from: a */
    public void mo19077a(C17145av.EnumC17151c cVar, C17145av.EnumC17151c cVar2, int i) {
        XMPushService.C17103b bVar;
        XMPushService.C17103b bVar2;
        if (cVar2 == C17145av.EnumC17151c.binding) {
            XMPushService xMPushService = this.f54818a.f54635t;
            bVar2 = this.f54818a.f54637v;
            xMPushService.m19572a(bVar2, 60000L);
            return;
        }
        XMPushService xMPushService2 = this.f54818a.f54635t;
        bVar = this.f54818a.f54637v;
        xMPushService2.m19554b(bVar);
    }
}
