package com.xiaomi.push.service;

import com.xiaomi.p446a.p447a.p448a.AbstractC6188c;
import com.xiaomi.push.C6497fw;
import com.xiaomi.push.C6567ib;
import com.xiaomi.push.service.XMPushService;

/* renamed from: com.xiaomi.push.service.r */
/* loaded from: classes2.dex */
final class C6739r extends XMPushService.AbstractC6632i {

    /* renamed from: a */
    final /* synthetic */ C6567ib f26082a;

    /* renamed from: a */
    final /* synthetic */ XMPushService f26083a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6739r(int i, XMPushService xMPushService, C6567ib ibVar) {
        super(i);
        this.f26083a = xMPushService;
        this.f26082a = ibVar;
    }

    @Override // com.xiaomi.push.service.XMPushService.AbstractC6632i
    /* renamed from: a */
    public String mo26389a() {
        return "send app absent message.";
    }

    @Override // com.xiaomi.push.service.XMPushService.AbstractC6632i
    /* renamed from: a  reason: collision with other method in class */
    public void mo26389a() {
        try {
            C6747y.m436a(this.f26083a, C6747y.m429a(this.f26082a.m1297b(), this.f26082a.m1310a()));
        } catch (C6497fw e) {
            AbstractC6188c.m3170a(e);
            this.f26083a.m888a(10, e);
        }
    }
}
