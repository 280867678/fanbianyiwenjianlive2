package com.xiaomi.push.service;

import com.xiaomi.p442a.p443a.p444a.AbstractC16662c;
import com.xiaomi.push.service.C17145av;
import com.xiaomi.push.service.XMPushService;

/* renamed from: com.xiaomi.push.service.y */
/* loaded from: classes5.dex */
class C17226y extends XMPushService.AbstractC17110i {

    /* renamed from: a */
    final /* synthetic */ C17145av.C17147b.C17150c f54819a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C17226y(C17145av.C17147b.C17150c cVar, int i) {
        super(i);
        this.f54819a = cVar;
    }

    @Override // com.xiaomi.push.service.XMPushService.AbstractC17110i
    /* renamed from: a */
    public void mo19076a() {
        if (this.f54819a.f54644b == this.f54819a.f54643a.f54630o) {
            AbstractC16662c.m22018b("clean peer, chid = " + this.f54819a.f54643a.f54623h);
            this.f54819a.f54643a.f54630o = null;
        }
    }

    @Override // com.xiaomi.push.service.XMPushService.AbstractC17110i
    /* renamed from: b */
    public String mo19075b() {
        return "clear peer job";
    }
}
