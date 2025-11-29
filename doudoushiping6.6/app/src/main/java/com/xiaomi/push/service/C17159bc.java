package com.xiaomi.push.service;

import android.database.ContentObserver;
import android.os.Handler;
import com.xiaomi.p442a.p443a.p444a.AbstractC16662c;
import com.xiaomi.push.service.XMPushService;

/* renamed from: com.xiaomi.push.service.bc */
/* loaded from: classes5.dex */
class C17159bc extends ContentObserver {

    /* renamed from: a */
    final /* synthetic */ XMPushService f54666a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C17159bc(XMPushService xMPushService, Handler handler) {
        super(handler);
        this.f54666a = xMPushService;
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z) {
        boolean p;
        super.onChange(z);
        p = this.f54666a.m19525p();
        AbstractC16662c.m22023a("SuperPowerMode:" + p);
        this.f54666a.m19523r();
        if (p) {
            XMPushService xMPushService = this.f54666a;
            xMPushService.m19573a(new XMPushService.C17107f(24, null));
            return;
        }
        this.f54666a.m19561a(true);
    }
}
