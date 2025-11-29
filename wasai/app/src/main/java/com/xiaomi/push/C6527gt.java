package com.xiaomi.push;

import com.xiaomi.push.service.XMPushService;

/* renamed from: com.xiaomi.push.gt */
/* loaded from: classes2.dex */
class C6527gt extends XMPushService.AbstractC6632i {

    /* renamed from: a */
    final /* synthetic */ C6526gs f24805a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6527gt(C6526gs gsVar, int i) {
        super(i);
        this.f24805a = gsVar;
    }

    @Override // com.xiaomi.push.service.XMPushService.AbstractC6632i
    /* renamed from: a */
    public String mo26389a() {
        return "Handling bind stats";
    }

    @Override // com.xiaomi.push.service.XMPushService.AbstractC6632i
    /* renamed from: a  reason: collision with other method in class */
    public void mo26389a() {
        this.f24805a.m1701c();
    }
}
