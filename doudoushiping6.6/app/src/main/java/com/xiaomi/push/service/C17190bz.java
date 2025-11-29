package com.xiaomi.push.service;

import android.content.Context;
import com.xiaomi.p442a.p443a.p444a.AbstractC16662c;
import com.xiaomi.push.C16973fw;
import com.xiaomi.push.C17045ib;
import com.xiaomi.push.service.XMPushService;

/* renamed from: com.xiaomi.push.service.bz */
/* loaded from: classes5.dex */
final class C17190bz extends XMPushService.AbstractC17110i {

    /* renamed from: a */
    final /* synthetic */ XMPushService f54736a;

    /* renamed from: b */
    final /* synthetic */ C17045ib f54737b;

    /* renamed from: c */
    final /* synthetic */ String f54738c;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C17190bz(int i, XMPushService xMPushService, C17045ib ibVar, String str) {
        super(i);
        this.f54736a = xMPushService;
        this.f54737b = ibVar;
        this.f54738c = str;
    }

    @Override // com.xiaomi.push.service.XMPushService.AbstractC17110i
    /* renamed from: a */
    public void mo19076a() {
        try {
            C17045ib a = C17185bu.m19278a((Context) this.f54736a, this.f54737b);
            a.m20015a().m20176a("absent_target_package", this.f54738c);
            C17194cc.m19256a(this.f54736a, a);
        } catch (C16973fw e) {
            AbstractC16662c.m22020a(e);
            this.f54736a.m19583a(10, e);
        }
    }

    @Override // com.xiaomi.push.service.XMPushService.AbstractC17110i
    /* renamed from: b */
    public String mo19075b() {
        return "send app absent ack message for message.";
    }
}
