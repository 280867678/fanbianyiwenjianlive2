package com.xiaomi.push.service;

import com.xiaomi.push.C16790am;
import com.xiaomi.push.service.XMPushService;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.xiaomi.push.service.be */
/* loaded from: classes5.dex */
public class C17161be extends XMPushService.AbstractC17110i {

    /* renamed from: a */
    final /* synthetic */ XMPushService f54669a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C17161be(XMPushService xMPushService, int i) {
        super(i);
        this.f54669a = xMPushService;
    }

    @Override // com.xiaomi.push.service.XMPushService.AbstractC17110i
    /* renamed from: a */
    public void mo19076a() {
        C17194cc.m19257a(this.f54669a);
        if (C16790am.m21398c(this.f54669a)) {
            this.f54669a.m19561a(true);
        }
    }

    @Override // com.xiaomi.push.service.XMPushService.AbstractC17110i
    /* renamed from: b */
    public String mo19075b() {
        return "prepare the mi push account.";
    }
}
