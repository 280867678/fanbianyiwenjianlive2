package com.xiaomi.push.service;

import com.xiaomi.push.service.C17145av;
import com.xiaomi.push.service.XMPushService;

/* renamed from: com.xiaomi.push.service.z */
/* loaded from: classes5.dex */
class C17227z extends XMPushService.AbstractC17110i {

    /* renamed from: a */
    final /* synthetic */ C17145av.C17147b.C17150c f54820a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C17227z(C17145av.C17147b.C17150c cVar, int i) {
        super(i);
        this.f54820a = cVar;
    }

    @Override // com.xiaomi.push.service.XMPushService.AbstractC17110i
    /* renamed from: a */
    public void mo19076a() {
        if (C17145av.m19409a().m19400b(this.f54820a.f54643a.f54623h, this.f54820a.f54643a.f54617b).f54630o == null) {
            C17145av.C17147b.this.f54635t.m19563a(this.f54820a.f54643a.f54623h, this.f54820a.f54643a.f54617b, 2, null, null);
        }
    }

    @Override // com.xiaomi.push.service.XMPushService.AbstractC17110i
    /* renamed from: b */
    public String mo19075b() {
        return "check peer job";
    }
}
