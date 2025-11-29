package com.xiaomi.push.service;

import android.content.Context;
import com.xiaomi.p446a.p447a.p448a.AbstractC6188c;
import com.xiaomi.push.C6497fw;
import com.xiaomi.push.C6567ib;
import com.xiaomi.push.service.XMPushService;

/* renamed from: com.xiaomi.push.service.v */
/* loaded from: classes2.dex */
final class C6744v extends XMPushService.AbstractC6632i {

    /* renamed from: a */
    final /* synthetic */ C6567ib f26099a;

    /* renamed from: a */
    final /* synthetic */ XMPushService f26100a;

    /* renamed from: a */
    final /* synthetic */ String f26101a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6744v(int i, XMPushService xMPushService, C6567ib ibVar, String str) {
        super(i);
        this.f26100a = xMPushService;
        this.f26099a = ibVar;
        this.f26101a = str;
    }

    @Override // com.xiaomi.push.service.XMPushService.AbstractC6632i
    /* renamed from: a */
    public String mo26389a() {
        return "send app absent ack message for message.";
    }

    @Override // com.xiaomi.push.service.XMPushService.AbstractC6632i
    /* renamed from: a  reason: collision with other method in class */
    public void mo26389a() {
        try {
            C6567ib a = C6738q.m462a((Context) this.f26100a, this.f26099a);
            a.m1311a().m1510a("absent_target_package", this.f26101a);
            C6747y.m436a(this.f26100a, a);
        } catch (C6497fw e) {
            AbstractC6188c.m3170a(e);
            this.f26100a.m888a(10, e);
        }
    }
}
