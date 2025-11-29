package com.xiaomi.push.service;

import android.database.ContentObserver;
import android.os.Handler;
import com.xiaomi.p446a.p447a.p448a.AbstractC6188c;
import com.xiaomi.push.service.XMPushService;

/* renamed from: com.xiaomi.push.service.bz */
/* loaded from: classes2.dex */
class C6712bz extends ContentObserver {

    /* renamed from: a */
    final /* synthetic */ XMPushService f26020a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6712bz(XMPushService xMPushService, Handler handler) {
        super(handler);
        this.f26020a = xMPushService;
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z) {
        boolean g;
        super.onChange(z);
        g = this.f26020a.m833g();
        AbstractC6188c.m3173a("SuperPowerMode:" + g);
        this.f26020a.m838e();
        if (g) {
            XMPushService xMPushService = this.f26020a;
            xMPushService.m878a(new XMPushService.C6629f(24, null));
            return;
        }
        this.f26020a.m859a(true);
    }
}
