package com.xiaomi.push.service;

import com.xiaomi.p446a.p447a.p448a.AbstractC6188c;
import com.xiaomi.push.service.C6671av;
import com.xiaomi.push.service.XMPushService;

/* renamed from: com.xiaomi.push.service.ax */
/* loaded from: classes2.dex */
class C6679ax extends XMPushService.AbstractC6632i {

    /* renamed from: a */
    final /* synthetic */ C6671av.C6673b.C6676c f25924a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6679ax(C6671av.C6673b.C6676c cVar, int i) {
        super(i);
        this.f25924a = cVar;
    }

    @Override // com.xiaomi.push.service.XMPushService.AbstractC6632i
    /* renamed from: a */
    public String mo26389a() {
        return "clear peer job";
    }

    @Override // com.xiaomi.push.service.XMPushService.AbstractC6632i
    /* renamed from: a  reason: collision with other method in class */
    public void mo26389a() {
        if (this.f25924a.f25916a == this.f25924a.f25917a.f25892a) {
            AbstractC6188c.m3168b("clean peer, chid = " + this.f25924a.f25917a.f25908g);
            this.f25924a.f25917a.f25892a = null;
        }
    }
}
