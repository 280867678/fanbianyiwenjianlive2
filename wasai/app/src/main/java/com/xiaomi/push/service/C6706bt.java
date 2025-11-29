package com.xiaomi.push.service;

import com.xiaomi.push.service.XMPushService;

/* renamed from: com.xiaomi.push.service.bt */
/* loaded from: classes2.dex */
class C6706bt extends XMPushService.AbstractC6632i {

    /* renamed from: a */
    final /* synthetic */ XMPushService f26014a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6706bt(XMPushService xMPushService, int i) {
        super(i);
        this.f26014a = xMPushService;
    }

    @Override // com.xiaomi.push.service.XMPushService.AbstractC6632i
    /* renamed from: a */
    public String mo26389a() {
        return "disconnect for service destroy.";
    }

    @Override // com.xiaomi.push.service.XMPushService.AbstractC6632i
    /* renamed from: a  reason: collision with other method in class */
    public void mo26389a() {
        if (this.f26014a.f25776a != null) {
            this.f26014a.f25776a.mo1831b(15, (Exception) null);
            this.f26014a.f25776a = null;
        }
    }
}
