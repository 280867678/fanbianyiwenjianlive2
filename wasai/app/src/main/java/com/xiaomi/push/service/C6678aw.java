package com.xiaomi.push.service;

import cn.jiguang.internal.JConstants;
import com.xiaomi.push.service.C6671av;
import com.xiaomi.push.service.XMPushService;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.xiaomi.push.service.aw */
/* loaded from: classes2.dex */
public class C6678aw implements C6671av.C6673b.AbstractC6674a {

    /* renamed from: a */
    final /* synthetic */ C6671av.C6673b f25923a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C6678aw(C6671av.C6673b bVar) {
        this.f25923a = bVar;
    }

    @Override // com.xiaomi.push.service.C6671av.C6673b.AbstractC6674a
    /* renamed from: a */
    public void mo625a(C6671av.EnumC6677c cVar, C6671av.EnumC6677c cVar2, int i) {
        XMPushService.C6625b bVar;
        XMPushService.C6625b bVar2;
        if (cVar2 == C6671av.EnumC6677c.binding) {
            XMPushService xMPushService = this.f25923a.f25894a;
            bVar2 = this.f25923a.f25893a;
            xMPushService.m877a(bVar2, JConstants.MIN);
            return;
        }
        XMPushService xMPushService2 = this.f25923a.f25894a;
        bVar = this.f25923a.f25893a;
        xMPushService2.m851b(bVar);
    }
}
