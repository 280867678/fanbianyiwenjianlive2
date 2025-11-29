package com.xiaomi.push.service;

import com.xiaomi.push.service.XMPushService;

/* renamed from: com.xiaomi.push.service.aw */
/* loaded from: classes5.dex */
class C17152aw extends XMPushService.AbstractC17110i {

    /* renamed from: a */
    final /* synthetic */ XMPushService f54650a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C17152aw(XMPushService xMPushService, int i) {
        super(i);
        this.f54650a = xMPushService;
    }

    @Override // com.xiaomi.push.service.XMPushService.AbstractC17110i
    /* renamed from: a */
    public void mo19076a() {
        if (this.f54650a.f54479l != null) {
            this.f54650a.f54479l.mo20578b(15, (Exception) null);
            this.f54650a.f54479l = null;
        }
    }

    @Override // com.xiaomi.push.service.XMPushService.AbstractC17110i
    /* renamed from: b */
    public String mo19075b() {
        return "disconnect for service destroy.";
    }
}
