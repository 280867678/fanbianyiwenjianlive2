package com.xiaomi.push.service;

import com.xiaomi.push.AbstractC6491fq;
import com.xiaomi.push.AbstractC6506gc;
import com.xiaomi.push.C6469fa;
import com.xiaomi.push.service.XMPushService;

/* renamed from: com.xiaomi.push.service.br */
/* loaded from: classes2.dex */
class C6704br implements AbstractC6491fq {

    /* renamed from: a */
    final /* synthetic */ XMPushService f26010a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C6704br(XMPushService xMPushService) {
        this.f26010a = xMPushService;
    }

    @Override // com.xiaomi.push.AbstractC6491fq
    /* renamed from: a */
    public void mo556a(C6469fa faVar) {
        XMPushService xMPushService = this.f26010a;
        xMPushService.m878a(new XMPushService.C6626c(faVar));
    }

    @Override // com.xiaomi.push.AbstractC6491fq, com.xiaomi.push.AbstractC6499fy
    /* renamed from: a */
    public void mo26337a(AbstractC6506gc gcVar) {
        XMPushService xMPushService = this.f26010a;
        xMPushService.m878a(new XMPushService.C6634k(gcVar));
    }
}
