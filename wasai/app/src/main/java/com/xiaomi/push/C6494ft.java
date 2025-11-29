package com.xiaomi.push;

import com.xiaomi.push.service.XMPushService;

/* renamed from: com.xiaomi.push.ft */
/* loaded from: classes2.dex */
class C6494ft extends XMPushService.AbstractC6632i {

    /* renamed from: a */
    final /* synthetic */ long f24665a;

    /* renamed from: a */
    final /* synthetic */ AbstractC6493fs f24666a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6494ft(AbstractC6493fs fsVar, int i, long j) {
        super(i);
        this.f24666a = fsVar;
        this.f24665a = j;
    }

    @Override // com.xiaomi.push.service.XMPushService.AbstractC6632i
    /* renamed from: a */
    public String mo26389a() {
        return "check the ping-pong." + this.f24665a;
    }

    @Override // com.xiaomi.push.service.XMPushService.AbstractC6632i
    /* renamed from: a  reason: collision with other method in class */
    public void mo26389a() {
        Thread.yield();
        if (this.f24666a.mo1829c() && !this.f24666a.m1874a(this.f24665a)) {
            this.f24666a.f24658b.m888a(22, (Exception) null);
        }
    }
}
