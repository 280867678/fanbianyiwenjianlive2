package com.xiaomi.push.service;

import com.xiaomi.p446a.p447a.p448a.AbstractC6188c;
import com.xiaomi.push.C6469fa;
import com.xiaomi.push.C6497fw;
import com.xiaomi.push.service.XMPushService;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.xiaomi.push.service.c */
/* loaded from: classes2.dex */
public class C6713c extends XMPushService.AbstractC6632i {

    /* renamed from: a */
    private XMPushService f26021a;

    /* renamed from: a */
    private C6469fa[] f26022a;

    public C6713c(XMPushService xMPushService, C6469fa[] faVarArr) {
        super(4);
        this.f26021a = null;
        this.f26021a = xMPushService;
        this.f26022a = faVarArr;
    }

    @Override // com.xiaomi.push.service.XMPushService.AbstractC6632i
    /* renamed from: a */
    public String mo26389a() {
        return "batch send message.";
    }

    @Override // com.xiaomi.push.service.XMPushService.AbstractC6632i
    /* renamed from: a  reason: collision with other method in class */
    public void mo26389a() {
        try {
            if (this.f26022a != null) {
                this.f26021a.m857a(this.f26022a);
            }
        } catch (C6497fw e) {
            AbstractC6188c.m3170a(e);
            this.f26021a.m888a(10, e);
        }
    }
}
