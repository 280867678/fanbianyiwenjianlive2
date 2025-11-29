package com.xiaomi.push.service;

import com.xiaomi.push.service.C6671av;
import com.xiaomi.push.service.XMPushService;

/* renamed from: com.xiaomi.push.service.ay */
/* loaded from: classes2.dex */
class C6680ay extends XMPushService.AbstractC6632i {

    /* renamed from: a */
    final /* synthetic */ C6671av.C6673b.C6676c f25925a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6680ay(C6671av.C6673b.C6676c cVar, int i) {
        super(i);
        this.f25925a = cVar;
    }

    @Override // com.xiaomi.push.service.XMPushService.AbstractC6632i
    /* renamed from: a */
    public String mo26389a() {
        return "check peer job";
    }

    @Override // com.xiaomi.push.service.XMPushService.AbstractC6632i
    /* renamed from: a  reason: collision with other method in class */
    public void mo26389a() {
        if (C6671av.m655a().m644a(this.f25925a.f25917a.f25908g, this.f25925a.f25917a.f25902b).f25892a == null) {
            C6671av.C6673b.this.f25894a.m861a(this.f25925a.f25917a.f25908g, this.f25925a.f25917a.f25902b, 2, null, null);
        }
    }
}
