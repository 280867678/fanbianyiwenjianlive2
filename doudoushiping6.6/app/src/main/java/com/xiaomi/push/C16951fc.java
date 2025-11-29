package com.xiaomi.push;

import com.xiaomi.push.service.XMPushService;

/* renamed from: com.xiaomi.push.fc */
/* loaded from: classes5.dex */
class C16951fc extends XMPushService.AbstractC17110i {

    /* renamed from: a */
    final /* synthetic */ int f53337a;

    /* renamed from: b */
    final /* synthetic */ Exception f53338b;

    /* renamed from: c */
    final /* synthetic */ AbstractC16949fa f53339c;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C16951fc(AbstractC16949fa faVar, int i, int i2, Exception exc) {
        super(i);
        this.f53339c = faVar;
        this.f53337a = i2;
        this.f53338b = exc;
    }

    @Override // com.xiaomi.push.service.XMPushService.AbstractC17110i
    /* renamed from: a */
    public void mo19076a() {
        this.f53339c.f53329r.m19583a(this.f53337a, this.f53338b);
    }

    @Override // com.xiaomi.push.service.XMPushService.AbstractC17110i
    /* renamed from: b */
    public String mo19075b() {
        return "shutdown the connection. " + this.f53337a + ", " + this.f53338b;
    }
}
