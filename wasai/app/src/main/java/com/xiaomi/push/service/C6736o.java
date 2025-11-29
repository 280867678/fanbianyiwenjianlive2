package com.xiaomi.push.service;

import android.content.Context;
import com.xiaomi.p446a.p447a.p448a.AbstractC6188c;
import com.xiaomi.push.C6497fw;
import com.xiaomi.push.service.C6671av;
import com.xiaomi.push.service.XMPushService;
import java.util.Collection;

/* renamed from: com.xiaomi.push.service.o */
/* loaded from: classes2.dex */
public class C6736o extends XMPushService.AbstractC6632i {

    /* renamed from: a */
    private XMPushService f26075a;

    /* renamed from: a */
    private String f26076a;

    /* renamed from: a */
    private byte[] f26077a;

    /* renamed from: b */
    private String f26078b;

    /* renamed from: c */
    private String f26079c;

    public C6736o(XMPushService xMPushService, String str, String str2, String str3, byte[] bArr) {
        super(9);
        this.f26075a = xMPushService;
        this.f26076a = str;
        this.f26077a = bArr;
        this.f26078b = str2;
        this.f26079c = str3;
    }

    @Override // com.xiaomi.push.service.XMPushService.AbstractC6632i
    /* renamed from: a */
    public String mo26389a() {
        return "register app";
    }

    @Override // com.xiaomi.push.service.XMPushService.AbstractC6632i
    /* renamed from: a  reason: collision with other method in class */
    public void mo26389a() {
        C6671av.C6673b bVar;
        C6732l a = C6733m.m487a((Context) this.f26075a);
        if (a == null) {
            try {
                a = C6733m.m482a(this.f26075a, this.f26076a, this.f26078b, this.f26079c);
            } catch (Exception e) {
                AbstractC6188c.m3163d("fail to register push account. " + e);
            }
        }
        if (a == null) {
            AbstractC6188c.m3163d("no account for mipush");
            C6737p.m469a(this.f26075a, 70000002, "no account.");
            return;
        }
        Collection<C6671av.C6673b> a2 = C6671av.m655a().m647a("5");
        if (a2.isEmpty()) {
            bVar = a.m491a(this.f26075a);
            C6747y.m435a(this.f26075a, bVar);
            C6671av.m655a().m649a(bVar);
        } else {
            bVar = a2.iterator().next();
        }
        if (this.f26075a.m846c()) {
            try {
                if (bVar.f25896a == C6671av.EnumC6677c.binded) {
                    C6747y.m433a(this.f26075a, this.f26076a, this.f26077a);
                } else if (bVar.f25896a == C6671av.EnumC6677c.unbind) {
                    XMPushService xMPushService = this.f26075a;
                    XMPushService xMPushService2 = this.f26075a;
                    xMPushService2.getClass();
                    xMPushService.m878a(new XMPushService.C6624a(bVar));
                }
            } catch (C6497fw e2) {
                AbstractC6188c.m3163d("meet error, disconnect connection. " + e2);
                this.f26075a.m888a(10, e2);
            }
        } else {
            this.f26075a.m859a(true);
        }
    }
}
