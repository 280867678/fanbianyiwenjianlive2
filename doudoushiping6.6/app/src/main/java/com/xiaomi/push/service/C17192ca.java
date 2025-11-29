package com.xiaomi.push.service;

import android.content.Context;
import com.xiaomi.p442a.p443a.p444a.AbstractC16662c;
import com.xiaomi.push.C16973fw;
import com.xiaomi.push.C17045ib;
import com.xiaomi.push.service.XMPushService;

/* renamed from: com.xiaomi.push.service.ca */
/* loaded from: classes5.dex */
final class C17192ca extends XMPushService.AbstractC17110i {

    /* renamed from: a */
    final /* synthetic */ XMPushService f54741a;

    /* renamed from: b */
    final /* synthetic */ C17045ib f54742b;

    /* renamed from: c */
    final /* synthetic */ String f54743c;

    /* renamed from: d */
    final /* synthetic */ String f54744d;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C17192ca(int i, XMPushService xMPushService, C17045ib ibVar, String str, String str2) {
        super(i);
        this.f54741a = xMPushService;
        this.f54742b = ibVar;
        this.f54743c = str;
        this.f54744d = str2;
    }

    @Override // com.xiaomi.push.service.XMPushService.AbstractC17110i
    /* renamed from: a */
    public void mo19076a() {
        try {
            C17045ib a = C17185bu.m19278a((Context) this.f54741a, this.f54742b);
            a.f54073a.m20176a("error", this.f54743c);
            a.f54073a.m20176a("reason", this.f54744d);
            C17194cc.m19256a(this.f54741a, a);
        } catch (C16973fw e) {
            AbstractC16662c.m22020a(e);
            this.f54741a.m19583a(10, e);
        }
    }

    @Override // com.xiaomi.push.service.XMPushService.AbstractC17110i
    /* renamed from: b */
    public String mo19075b() {
        return "send wrong message ack for message.";
    }
}
