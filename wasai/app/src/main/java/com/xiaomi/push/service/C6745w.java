package com.xiaomi.push.service;

import android.content.Context;
import com.xiaomi.p446a.p447a.p448a.AbstractC6188c;
import com.xiaomi.push.C6497fw;
import com.xiaomi.push.C6567ib;
import com.xiaomi.push.service.XMPushService;

/* renamed from: com.xiaomi.push.service.w */
/* loaded from: classes2.dex */
final class C6745w extends XMPushService.AbstractC6632i {

    /* renamed from: a */
    final /* synthetic */ C6567ib f26102a;

    /* renamed from: a */
    final /* synthetic */ XMPushService f26103a;

    /* renamed from: a */
    final /* synthetic */ String f26104a;

    /* renamed from: b */
    final /* synthetic */ String f26105b;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6745w(int i, XMPushService xMPushService, C6567ib ibVar, String str, String str2) {
        super(i);
        this.f26103a = xMPushService;
        this.f26102a = ibVar;
        this.f26104a = str;
        this.f26105b = str2;
    }

    @Override // com.xiaomi.push.service.XMPushService.AbstractC6632i
    /* renamed from: a */
    public String mo26389a() {
        return "send wrong message ack for message.";
    }

    @Override // com.xiaomi.push.service.XMPushService.AbstractC6632i
    /* renamed from: a  reason: collision with other method in class */
    public void mo26389a() {
        try {
            C6567ib a = C6738q.m462a((Context) this.f26103a, this.f26102a);
            a.f25373a.m1510a("error", this.f26104a);
            a.f25373a.m1510a("reason", this.f26105b);
            C6747y.m436a(this.f26103a, a);
        } catch (C6497fw e) {
            AbstractC6188c.m3170a(e);
            this.f26103a.m888a(10, e);
        }
    }
}
