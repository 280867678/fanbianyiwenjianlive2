package com.xiaomi.push.service;

import com.xiaomi.push.AbstractC16942eu;
import com.xiaomi.push.AbstractC16959fj;
import com.xiaomi.push.C16920ee;
import com.xiaomi.push.service.XMPushService;

/* renamed from: com.xiaomi.push.service.at */
/* loaded from: classes5.dex */
class C17143at implements AbstractC16942eu {

    /* renamed from: a */
    final /* synthetic */ XMPushService f54609a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C17143at(XMPushService xMPushService) {
        this.f54609a = xMPushService;
    }

    @Override // com.xiaomi.push.AbstractC16942eu
    /* renamed from: a */
    public void mo19411a(C16920ee eeVar) {
        XMPushService xMPushService = this.f54609a;
        xMPushService.m19573a(new XMPushService.C17104c(eeVar));
    }

    @Override // com.xiaomi.push.AbstractC16942eu
    /* renamed from: b */
    public void mo19410b(AbstractC16959fj fjVar) {
        XMPushService xMPushService = this.f54609a;
        xMPushService.m19573a(new XMPushService.C17112k(fjVar));
    }
}
