package com.xiaomi.push.service;

import com.xiaomi.push.C6337bg;
import com.xiaomi.push.service.XMPushService;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.xiaomi.push.service.ca */
/* loaded from: classes2.dex */
public class C6714ca extends XMPushService.AbstractC6632i {

    /* renamed from: a */
    final /* synthetic */ XMPushService f26023a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6714ca(XMPushService xMPushService, int i) {
        super(i);
        this.f26023a = xMPushService;
    }

    @Override // com.xiaomi.push.service.XMPushService.AbstractC6632i
    /* renamed from: a */
    public String mo26389a() {
        return "prepare the mi push account.";
    }

    @Override // com.xiaomi.push.service.XMPushService.AbstractC6632i
    /* renamed from: a  reason: collision with other method in class */
    public void mo26389a() {
        C6747y.m437a(this.f26023a);
        if (C6337bg.m2563b(this.f26023a)) {
            this.f26023a.m859a(true);
        }
    }
}
