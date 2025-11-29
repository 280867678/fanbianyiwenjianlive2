package com.xiaomi.push.service;

import com.xiaomi.push.service.C6671av;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.xiaomi.push.service.ab */
/* loaded from: classes2.dex */
public final class C6643ab implements C6671av.C6673b.AbstractC6674a {

    /* renamed from: a */
    final /* synthetic */ XMPushService f25830a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C6643ab(XMPushService xMPushService) {
        this.f25830a = xMPushService;
    }

    @Override // com.xiaomi.push.service.C6671av.C6673b.AbstractC6674a
    /* renamed from: a */
    public void mo625a(C6671av.EnumC6677c cVar, C6671av.EnumC6677c cVar2, int i) {
        if (cVar2 == C6671av.EnumC6677c.binded) {
            C6737p.m467a(this.f25830a);
            C6737p.m465b(this.f25830a);
        } else if (cVar2 == C6671av.EnumC6677c.unbind) {
            C6737p.m469a(this.f25830a, 70000001, " the push is not connected.");
        }
    }
}
