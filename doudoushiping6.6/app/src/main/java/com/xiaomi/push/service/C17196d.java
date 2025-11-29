package com.xiaomi.push.service;

import com.xiaomi.mipush.sdk.C16738d;
import com.xiaomi.push.service.C17145av;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.xiaomi.push.service.d */
/* loaded from: classes5.dex */
public final class C17196d implements C17145av.C17147b.AbstractC17148a {

    /* renamed from: a */
    final /* synthetic */ XMPushService f54750a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C17196d(XMPushService xMPushService) {
        this.f54750a = xMPushService;
    }

    @Override // com.xiaomi.push.service.C17145av.C17147b.AbstractC17148a
    /* renamed from: a */
    public void mo19077a(C17145av.EnumC17151c cVar, C17145av.EnumC17151c cVar2, int i) {
        if (cVar2 == C17145av.EnumC17151c.binded) {
            C17184bt.m19283a(this.f54750a);
            C17184bt.m19281b(this.f54750a);
        } else if (cVar2 == C17145av.EnumC17151c.unbind) {
            C17184bt.m19285a(this.f54750a, C16738d.f52612b, " the push is not connected.");
        }
    }
}
