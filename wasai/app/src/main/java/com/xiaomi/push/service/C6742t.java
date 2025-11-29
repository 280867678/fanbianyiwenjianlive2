package com.xiaomi.push.service;

import android.content.Context;
import com.xiaomi.p446a.p447a.p448a.AbstractC6188c;
import com.xiaomi.push.C6497fw;
import com.xiaomi.push.C6567ib;
import com.xiaomi.push.service.XMPushService;

/* renamed from: com.xiaomi.push.service.t */
/* loaded from: classes2.dex */
final class C6742t extends XMPushService.AbstractC6632i {

    /* renamed from: a */
    final /* synthetic */ C6567ib f26095a;

    /* renamed from: a */
    final /* synthetic */ XMPushService f26096a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6742t(int i, XMPushService xMPushService, C6567ib ibVar) {
        super(i);
        this.f26096a = xMPushService;
        this.f26095a = ibVar;
    }

    @Override // com.xiaomi.push.service.XMPushService.AbstractC6632i
    /* renamed from: a */
    public String mo26389a() {
        return "send ack message for obsleted message.";
    }

    @Override // com.xiaomi.push.service.XMPushService.AbstractC6632i
    /* renamed from: a  reason: collision with other method in class */
    public void mo26389a() {
        try {
            C6567ib a = C6738q.m462a((Context) this.f26096a, this.f26095a);
            a.m1311a().m1510a("message_obsleted", "1");
            C6747y.m436a(this.f26096a, a);
        } catch (C6497fw e) {
            AbstractC6188c.m3170a(e);
            this.f26096a.m888a(10, e);
        }
    }
}
