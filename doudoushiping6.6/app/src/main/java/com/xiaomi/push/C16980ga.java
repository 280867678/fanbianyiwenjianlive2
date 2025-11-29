package com.xiaomi.push;

import com.xiaomi.push.service.XMPushService;

/* renamed from: com.xiaomi.push.ga */
/* loaded from: classes5.dex */
class C16980ga extends XMPushService.AbstractC17110i {

    /* renamed from: a */
    final /* synthetic */ C16977fz f53456a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C16980ga(C16977fz fzVar, int i) {
        super(i);
        this.f53456a = fzVar;
    }

    @Override // com.xiaomi.push.service.XMPushService.AbstractC17110i
    /* renamed from: a */
    public void mo19076a() {
        this.f53456a.m20460c();
    }

    @Override // com.xiaomi.push.service.XMPushService.AbstractC17110i
    /* renamed from: b */
    public String mo19075b() {
        return "Handling bind stats";
    }
}
