package com.xiaomi.push.service;

import android.content.Context;
import com.xiaomi.p442a.p443a.p444a.AbstractC16662c;
import com.xiaomi.push.C16973fw;
import com.xiaomi.push.C17045ib;
import com.xiaomi.push.service.XMPushService;

/* renamed from: com.xiaomi.push.service.by */
/* loaded from: classes5.dex */
final class C17189by extends XMPushService.AbstractC17110i {

    /* renamed from: a */
    final /* synthetic */ XMPushService f54734a;

    /* renamed from: b */
    final /* synthetic */ C17045ib f54735b;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C17189by(int i, XMPushService xMPushService, C17045ib ibVar) {
        super(i);
        this.f54734a = xMPushService;
        this.f54735b = ibVar;
    }

    @Override // com.xiaomi.push.service.XMPushService.AbstractC17110i
    /* renamed from: a */
    public void mo19076a() {
        try {
            C17045ib a = C17185bu.m19278a((Context) this.f54734a, this.f54735b);
            a.m20015a().m20176a("miui_message_unrecognized", "1");
            C17194cc.m19256a(this.f54734a, a);
        } catch (C16973fw e) {
            AbstractC16662c.m22020a(e);
            this.f54734a.m19583a(10, e);
        }
    }

    @Override // com.xiaomi.push.service.XMPushService.AbstractC17110i
    /* renamed from: b */
    public String mo19075b() {
        return "send ack message for unrecognized new miui message.";
    }
}
