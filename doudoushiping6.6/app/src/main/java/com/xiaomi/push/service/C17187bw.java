package com.xiaomi.push.service;

import android.content.Context;
import com.xiaomi.p442a.p443a.p444a.AbstractC16662c;
import com.xiaomi.push.C16973fw;
import com.xiaomi.push.C17045ib;
import com.xiaomi.push.service.XMPushService;

/* renamed from: com.xiaomi.push.service.bw */
/* loaded from: classes5.dex */
final class C17187bw extends XMPushService.AbstractC17110i {

    /* renamed from: a */
    final /* synthetic */ XMPushService f54730a;

    /* renamed from: b */
    final /* synthetic */ C17045ib f54731b;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C17187bw(int i, XMPushService xMPushService, C17045ib ibVar) {
        super(i);
        this.f54730a = xMPushService;
        this.f54731b = ibVar;
    }

    @Override // com.xiaomi.push.service.XMPushService.AbstractC17110i
    /* renamed from: a */
    public void mo19076a() {
        try {
            C17194cc.m19256a(this.f54730a, C17185bu.m19278a((Context) this.f54730a, this.f54731b));
        } catch (C16973fw e) {
            AbstractC16662c.m22020a(e);
            this.f54730a.m19583a(10, e);
        }
    }

    @Override // com.xiaomi.push.service.XMPushService.AbstractC17110i
    /* renamed from: b */
    public String mo19075b() {
        return "send ack message for message.";
    }
}
