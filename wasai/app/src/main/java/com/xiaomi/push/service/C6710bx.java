package com.xiaomi.push.service;

import com.xiaomi.push.service.C6671av;
import com.xiaomi.push.service.XMPushService;

/* renamed from: com.xiaomi.push.service.bx */
/* loaded from: classes2.dex */
class C6710bx implements C6671av.AbstractC6672a {

    /* renamed from: a */
    final /* synthetic */ XMPushService f26018a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C6710bx(XMPushService xMPushService) {
        this.f26018a = xMPushService;
    }

    @Override // com.xiaomi.push.service.C6671av.AbstractC6672a
    /* renamed from: a */
    public void mo553a() {
        this.f26018a.m838e();
        if (C6671av.m655a().m656a() <= 0) {
            XMPushService xMPushService = this.f26018a;
            xMPushService.m878a(new XMPushService.C6629f(12, null));
        }
    }
}
