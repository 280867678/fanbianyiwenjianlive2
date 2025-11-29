package com.xiaomi.push.service;

import android.database.ContentObserver;
import android.os.Handler;
import com.xiaomi.p442a.p443a.p444a.AbstractC16662c;
import com.xiaomi.push.service.XMPushService;

/* renamed from: com.xiaomi.push.service.bb */
/* loaded from: classes5.dex */
class C17158bb extends ContentObserver {

    /* renamed from: a */
    final /* synthetic */ XMPushService f54665a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C17158bb(XMPushService xMPushService, Handler handler) {
        super(handler);
        this.f54665a = xMPushService;
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z) {
        boolean o;
        super.onChange(z);
        o = this.f54665a.m19526o();
        AbstractC16662c.m22023a("ExtremePowerMode:" + o);
        if (o) {
            XMPushService xMPushService = this.f54665a;
            xMPushService.m19573a(new XMPushService.C17107f(23, null));
            return;
        }
        this.f54665a.m19561a(true);
    }
}
