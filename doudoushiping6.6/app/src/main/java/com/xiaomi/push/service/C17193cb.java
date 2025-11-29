package com.xiaomi.push.service;

import com.xiaomi.p442a.p443a.p444a.AbstractC16662c;
import com.xiaomi.push.C16973fw;
import com.xiaomi.push.C17039hw;
import com.xiaomi.push.C17045ib;
import com.xiaomi.push.C17048ie;
import com.xiaomi.push.EnumC17022hf;
import com.xiaomi.push.EnumC17032hp;
import com.xiaomi.push.service.XMPushService;

/* renamed from: com.xiaomi.push.service.cb */
/* loaded from: classes5.dex */
final class C17193cb extends XMPushService.AbstractC17110i {

    /* renamed from: a */
    final /* synthetic */ C17048ie f54745a;

    /* renamed from: b */
    final /* synthetic */ C17045ib f54746b;

    /* renamed from: c */
    final /* synthetic */ XMPushService f54747c;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C17193cb(int i, C17048ie ieVar, C17045ib ibVar, XMPushService xMPushService) {
        super(i);
        this.f54745a = ieVar;
        this.f54746b = ibVar;
        this.f54747c = xMPushService;
    }

    @Override // com.xiaomi.push.service.XMPushService.AbstractC17110i
    /* renamed from: a */
    public void mo19076a() {
        try {
            C17039hw hwVar = new C17039hw();
            hwVar.m20083c(EnumC17032hp.CancelPushMessageACK.f53842a);
            hwVar.m20089a(this.f54745a.m19978a());
            hwVar.m20092a(this.f54745a.m19979a());
            hwVar.m20085b(this.f54745a.m19964b());
            hwVar.m20079e(this.f54745a.m19960c());
            hwVar.m20093a(0L);
            hwVar.m20081d("success clear push message.");
            C17194cc.m19256a(this.f54747c, C17194cc.m19246b(this.f54746b.m20001b(), this.f54746b.m20014a(), hwVar, EnumC17022hf.Notification));
        } catch (C16973fw e) {
            AbstractC16662c.m22013d("clear push message. " + e);
            this.f54747c.m19583a(10, e);
        }
    }

    @Override // com.xiaomi.push.service.XMPushService.AbstractC17110i
    /* renamed from: b */
    public String mo19075b() {
        return "send ack message for clear push message.";
    }
}
