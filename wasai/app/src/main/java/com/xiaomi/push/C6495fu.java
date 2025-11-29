package com.xiaomi.push;

import com.xiaomi.push.service.XMPushService;

/* renamed from: com.xiaomi.push.fu */
/* loaded from: classes2.dex */
class C6495fu extends XMPushService.AbstractC6632i {

    /* renamed from: a */
    final /* synthetic */ AbstractC6493fs f24667a;

    /* renamed from: a */
    final /* synthetic */ Exception f24668a;

    /* renamed from: b */
    final /* synthetic */ int f24669b;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6495fu(AbstractC6493fs fsVar, int i, int i2, Exception exc) {
        super(i);
        this.f24667a = fsVar;
        this.f24669b = i2;
        this.f24668a = exc;
    }

    @Override // com.xiaomi.push.service.XMPushService.AbstractC6632i
    /* renamed from: a */
    public String mo26389a() {
        return "shutdown the connection. " + this.f24669b + ", " + this.f24668a;
    }

    @Override // com.xiaomi.push.service.XMPushService.AbstractC6632i
    /* renamed from: a  reason: collision with other method in class */
    public void mo26389a() {
        this.f24667a.f24658b.m888a(this.f24669b, this.f24668a);
    }
}
