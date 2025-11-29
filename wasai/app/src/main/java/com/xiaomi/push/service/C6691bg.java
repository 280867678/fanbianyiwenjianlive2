package com.xiaomi.push.service;

import com.xiaomi.p446a.p447a.p448a.AbstractC6188c;
import com.xiaomi.push.C6469fa;
import com.xiaomi.push.C6497fw;
import com.xiaomi.push.service.XMPushService;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.xiaomi.push.service.bg */
/* loaded from: classes2.dex */
public class C6691bg extends XMPushService.AbstractC6632i {

    /* renamed from: a */
    private C6469fa f25984a;

    /* renamed from: a */
    private XMPushService f25985a;

    public C6691bg(XMPushService xMPushService, C6469fa faVar) {
        super(4);
        this.f25985a = null;
        this.f25985a = xMPushService;
        this.f25984a = faVar;
    }

    @Override // com.xiaomi.push.service.XMPushService.AbstractC6632i
    /* renamed from: a */
    public String mo26389a() {
        return "send a message.";
    }

    @Override // com.xiaomi.push.service.XMPushService.AbstractC6632i
    /* renamed from: a  reason: collision with other method in class */
    public void mo26389a() {
        try {
            if (this.f25984a != null) {
                this.f25985a.m883a(this.f25984a);
            }
        } catch (C6497fw e) {
            AbstractC6188c.m3170a(e);
            this.f25985a.m888a(10, e);
        }
    }
}
