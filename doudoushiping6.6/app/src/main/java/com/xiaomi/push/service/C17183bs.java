package com.xiaomi.push.service;

import com.xiaomi.mipush.sdk.C16738d;
import com.xiaomi.p442a.p443a.p444a.AbstractC16662c;
import com.xiaomi.push.C16973fw;
import com.xiaomi.push.service.C17145av;
import com.xiaomi.push.service.XMPushService;
import java.util.Collection;

/* renamed from: com.xiaomi.push.service.bs */
/* loaded from: classes5.dex */
public class C17183bs extends XMPushService.AbstractC17110i {

    /* renamed from: a */
    private XMPushService f54721a;

    /* renamed from: b */
    private byte[] f54722b;

    /* renamed from: c */
    private String f54723c;

    /* renamed from: d */
    private String f54724d;

    /* renamed from: e */
    private String f54725e;

    public C17183bs(XMPushService xMPushService, String str, String str2, String str3, byte[] bArr) {
        super(9);
        this.f54721a = xMPushService;
        this.f54723c = str;
        this.f54722b = bArr;
        this.f54724d = str2;
        this.f54725e = str3;
    }

    @Override // com.xiaomi.push.service.XMPushService.AbstractC17110i
    /* renamed from: a */
    public void mo19076a() {
        C17145av.C17147b bVar;
        C17179bp a = C17180bq.m19303a(this.f54721a);
        if (a == null) {
            try {
                a = C17180bq.m19301a(this.f54721a, this.f54723c, this.f54724d, this.f54725e);
            } catch (Exception e) {
                AbstractC16662c.m22013d("fail to register push account. " + e);
            }
        }
        if (a == null) {
            AbstractC16662c.m22013d("no account for mipush");
            C17184bt.m19285a(this.f54721a, C16738d.f52614d, "no account.");
            return;
        }
        Collection<C17145av.C17147b> c = C17145av.m19409a().m19398c("5");
        if (c.isEmpty()) {
            bVar = a.m19307a(this.f54721a);
            C17194cc.m19255a(this.f54721a, bVar);
            C17145av.m19409a().m19405a(bVar);
        } else {
            bVar = c.iterator().next();
        }
        if (this.f54721a.m19540f()) {
            try {
                if (bVar.f54628m == C17145av.EnumC17151c.binded) {
                    C17194cc.m19253a(this.f54721a, this.f54723c, this.f54722b);
                } else if (bVar.f54628m == C17145av.EnumC17151c.unbind) {
                    XMPushService xMPushService = this.f54721a;
                    XMPushService xMPushService2 = this.f54721a;
                    xMPushService2.getClass();
                    xMPushService.m19573a(new XMPushService.C17102a(bVar));
                }
            } catch (C16973fw e2) {
                AbstractC16662c.m22013d("meet error, disconnect connection. " + e2);
                this.f54721a.m19583a(10, e2);
            }
        } else {
            this.f54721a.m19561a(true);
        }
    }

    @Override // com.xiaomi.push.service.XMPushService.AbstractC17110i
    /* renamed from: b */
    public String mo19075b() {
        return "register app";
    }
}
