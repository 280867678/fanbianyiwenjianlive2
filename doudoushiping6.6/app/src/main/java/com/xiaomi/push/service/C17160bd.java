package com.xiaomi.push.service;

import com.xiaomi.p442a.p443a.p444a.AbstractC16662c;
import com.xiaomi.push.C16920ee;
import com.xiaomi.push.C16973fw;
import com.xiaomi.push.service.XMPushService;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.xiaomi.push.service.bd */
/* loaded from: classes5.dex */
public class C17160bd extends XMPushService.AbstractC17110i {

    /* renamed from: a */
    private XMPushService f54667a;

    /* renamed from: b */
    private C16920ee[] f54668b;

    public C17160bd(XMPushService xMPushService, C16920ee[] eeVarArr) {
        super(4);
        this.f54667a = null;
        this.f54667a = xMPushService;
        this.f54668b = eeVarArr;
    }

    @Override // com.xiaomi.push.service.XMPushService.AbstractC17110i
    /* renamed from: a */
    public void mo19076a() {
        try {
            if (this.f54668b != null) {
                this.f54667a.m19559a(this.f54668b);
            }
        } catch (C16973fw e) {
            AbstractC16662c.m22020a(e);
            this.f54667a.m19583a(10, e);
        }
    }

    @Override // com.xiaomi.push.service.XMPushService.AbstractC17110i
    /* renamed from: b */
    public String mo19075b() {
        return "batch send message.";
    }
}
