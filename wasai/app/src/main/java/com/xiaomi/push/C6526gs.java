package com.xiaomi.push;

import com.xiaomi.push.C6529gv;
import com.xiaomi.push.service.C6671av;
import com.xiaomi.push.service.XMPushService;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.xiaomi.push.gs */
/* loaded from: classes2.dex */
public class C6526gs implements C6671av.C6673b.AbstractC6674a {

    /* renamed from: a */
    private int f24799a;

    /* renamed from: a */
    private AbstractC6485fl f24800a;

    /* renamed from: a */
    private XMPushService f24801a;

    /* renamed from: a */
    private C6671av.C6673b f24802a;

    /* renamed from: a */
    private boolean f24804a = false;

    /* renamed from: a */
    private C6671av.EnumC6677c f24803a = C6671av.EnumC6677c.binding;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C6526gs(XMPushService xMPushService, C6671av.C6673b bVar) {
        this.f24801a = xMPushService;
        this.f24802a = bVar;
    }

    /* renamed from: b */
    private void m1702b() {
        this.f24802a.m627b(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m1701c() {
        EnumC6464ew ewVar;
        m1702b();
        if (this.f24804a && this.f24799a != 11) {
            C6465ex a = C6532gx.m1688a().m1691a();
            switch (C6528gu.f24806a[this.f24803a.ordinal()]) {
                case 1:
                    int i = this.f24799a;
                    if (i != 17) {
                        if (i != 21) {
                            try {
                                C6529gv.C6530a c = C6529gv.m1697c(C6532gx.m1689a().m1695a());
                                a.f24550a = c.f24807a.m1981a();
                                a.m1965c(c.f24808a);
                                break;
                            } catch (NullPointerException unused) {
                                a = null;
                                break;
                            }
                        } else {
                            ewVar = EnumC6464ew.BIND_TIMEOUT;
                        }
                    } else {
                        ewVar = EnumC6464ew.BIND_TCP_READ_TIMEOUT;
                    }
                    a.f24550a = ewVar.m1981a();
                    break;
                case 3:
                    ewVar = EnumC6464ew.BIND_SUCCESS;
                    a.f24550a = ewVar.m1981a();
                    break;
            }
            if (a != null) {
                a.m1969b(this.f24800a.m1880a());
                a.m1961d(this.f24802a.f25902b);
                a.f24553b = 1;
                try {
                    a.m1977a((byte) Integer.parseInt(this.f24802a.f25908g));
                } catch (NumberFormatException unused2) {
                }
                C6532gx.m1688a().m1682a(a);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m1704a() {
        this.f24802a.m635a(this);
        this.f24800a = this.f24801a.m896a();
    }

    @Override // com.xiaomi.push.service.C6671av.C6673b.AbstractC6674a
    /* renamed from: a */
    public void mo625a(C6671av.EnumC6677c cVar, C6671av.EnumC6677c cVar2, int i) {
        if (!this.f24804a && cVar == C6671av.EnumC6677c.binding) {
            this.f24803a = cVar2;
            this.f24799a = i;
            this.f24804a = true;
        }
        this.f24801a.m878a(new C6527gt(this, 4));
    }
}
