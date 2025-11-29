package com.xiaomi.push;

import com.xiaomi.push.service.XMPushService;

/* renamed from: com.xiaomi.push.fb */
/* loaded from: classes5.dex */
class C16950fb extends XMPushService.AbstractC17110i {

    /* renamed from: a */
    final /* synthetic */ long f53335a;

    /* renamed from: b */
    final /* synthetic */ AbstractC16949fa f53336b;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C16950fb(AbstractC16949fa faVar, int i, long j) {
        super(i);
        this.f53336b = faVar;
        this.f53335a = j;
    }

    @Override // com.xiaomi.push.service.XMPushService.AbstractC17110i
    /* renamed from: a */
    public void mo19076a() {
        Thread.yield();
        if (this.f53336b.m20649k() && !this.f53336b.m20667a(this.f53335a)) {
            this.f53336b.f53329r.m19583a(22, (Exception) null);
        }
    }

    @Override // com.xiaomi.push.service.XMPushService.AbstractC17110i
    /* renamed from: b */
    public String mo19075b() {
        return "check the ping-pong." + this.f53335a;
    }
}
