package com.xiaomi.push.service;

import android.database.ContentObserver;
import android.os.Handler;
import com.xiaomi.p446a.p447a.p448a.AbstractC6188c;
import com.xiaomi.push.service.XMPushService;

/* renamed from: com.xiaomi.push.service.by */
/* loaded from: classes2.dex */
class C6711by extends ContentObserver {

    /* renamed from: a */
    final /* synthetic */ XMPushService f26019a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6711by(XMPushService xMPushService, Handler handler) {
        super(handler);
        this.f26019a = xMPushService;
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z) {
        boolean f;
        super.onChange(z);
        f = this.f26019a.m835f();
        AbstractC6188c.m3173a("ExtremePowerMode:" + f);
        if (f) {
            XMPushService xMPushService = this.f26019a;
            xMPushService.m878a(new XMPushService.C6629f(23, null));
            return;
        }
        this.f26019a.m859a(true);
    }
}
