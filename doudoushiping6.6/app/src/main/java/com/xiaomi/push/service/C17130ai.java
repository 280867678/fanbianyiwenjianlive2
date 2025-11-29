package com.xiaomi.push.service;

import com.xiaomi.p442a.p443a.p444a.AbstractC16662c;
import com.xiaomi.push.C16920ee;
import com.xiaomi.push.C16973fw;
import com.xiaomi.push.service.XMPushService;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.xiaomi.push.service.ai */
/* loaded from: classes5.dex */
public class C17130ai extends XMPushService.AbstractC17110i {

    /* renamed from: a */
    private XMPushService f54583a;

    /* renamed from: b */
    private C16920ee f54584b;

    public C17130ai(XMPushService xMPushService, C16920ee eeVar) {
        super(4);
        this.f54583a = null;
        this.f54583a = xMPushService;
        this.f54584b = eeVar;
    }

    @Override // com.xiaomi.push.service.XMPushService.AbstractC17110i
    /* renamed from: a */
    public void mo19076a() {
        try {
            if (this.f54584b != null) {
                this.f54583a.m19578a(this.f54584b);
            }
        } catch (C16973fw e) {
            AbstractC16662c.m22020a(e);
            this.f54583a.m19583a(10, e);
        }
    }

    @Override // com.xiaomi.push.service.XMPushService.AbstractC17110i
    /* renamed from: b */
    public String mo19075b() {
        return "send a message.";
    }
}
