package com.xiaomi.push.service;

import android.content.Context;
import com.xiaomi.p446a.p447a.p448a.AbstractC6188c;
import com.xiaomi.push.C6497fw;
import com.xiaomi.push.C6567ib;
import com.xiaomi.push.service.XMPushService;

/* renamed from: com.xiaomi.push.service.s */
/* loaded from: classes2.dex */
final class C6741s extends XMPushService.AbstractC6632i {

    /* renamed from: a */
    final /* synthetic */ C6567ib f26093a;

    /* renamed from: a */
    final /* synthetic */ XMPushService f26094a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6741s(int i, XMPushService xMPushService, C6567ib ibVar) {
        super(i);
        this.f26094a = xMPushService;
        this.f26093a = ibVar;
    }

    @Override // com.xiaomi.push.service.XMPushService.AbstractC6632i
    /* renamed from: a */
    public String mo26389a() {
        return "send ack message for message.";
    }

    @Override // com.xiaomi.push.service.XMPushService.AbstractC6632i
    /* renamed from: a  reason: collision with other method in class */
    public void mo26389a() {
        try {
            C6747y.m436a(this.f26094a, C6738q.m462a((Context) this.f26094a, this.f26093a));
        } catch (C6497fw e) {
            AbstractC6188c.m3170a(e);
            this.f26094a.m888a(10, e);
        }
    }
}
