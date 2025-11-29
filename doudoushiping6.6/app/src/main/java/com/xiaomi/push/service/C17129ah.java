package com.xiaomi.push.service;

import com.alipay.p066b.p067a.p068a.p074e.p075a.C2708a;
import com.xiaomi.p442a.p443a.p444a.AbstractC16662c;
import com.xiaomi.push.C16988gf;
import com.xiaomi.push.service.XMPushService;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.xiaomi.push.service.ah */
/* loaded from: classes5.dex */
public class C17129ah {

    /* renamed from: f */
    private static int f54577f = 300000;

    /* renamed from: a */
    private XMPushService f54578a;

    /* renamed from: d */
    private int f54581d = 0;

    /* renamed from: e */
    private int f54582e = 0;

    /* renamed from: b */
    private int f54579b = 500;

    /* renamed from: c */
    private long f54580c = 0;

    public C17129ah(XMPushService xMPushService) {
        this.f54578a = xMPushService;
    }

    /* renamed from: b */
    private int m19453b() {
        if (this.f54581d > 8) {
            return C2708a.f5299a;
        }
        double random = (Math.random() * 2.0d) + 1.0d;
        int i = this.f54581d;
        if (i > 4) {
            return (int) (random * 60000.0d);
        }
        if (i > 1) {
            return (int) (random * 10000.0d);
        }
        if (this.f54580c == 0) {
            return 0;
        }
        if (System.currentTimeMillis() - this.f54580c < 310000) {
            int i2 = this.f54579b;
            int i3 = f54577f;
            if (i2 >= i3) {
                return i2;
            }
            this.f54582e++;
            if (this.f54582e >= 4) {
                return i3;
            }
            double d = i2;
            Double.isNaN(d);
            this.f54579b = (int) (d * 1.5d);
            return i2;
        }
        this.f54579b = 1000;
        this.f54582e = 0;
        return 0;
    }

    /* renamed from: a */
    public void m19455a() {
        this.f54580c = System.currentTimeMillis();
        this.f54578a.m19584a(1);
        this.f54581d = 0;
    }

    /* renamed from: a */
    public void m19454a(boolean z) {
        if (!this.f54578a.m19558b()) {
            AbstractC16662c.m22015c("should not reconnect as no client or network.");
        } else if (z) {
            if (!this.f54578a.m19557b(1)) {
                this.f54581d++;
            }
            this.f54578a.m19584a(1);
            XMPushService xMPushService = this.f54578a;
            xMPushService.getClass();
            xMPushService.m19573a(new XMPushService.C17105d());
        } else if (!this.f54578a.m19557b(1)) {
            int b = m19453b();
            this.f54581d++;
            AbstractC16662c.m22023a("schedule reconnect in " + b + "ms");
            XMPushService xMPushService2 = this.f54578a;
            xMPushService2.getClass();
            xMPushService2.m19572a(new XMPushService.C17105d(), (long) b);
            if (this.f54581d == 2 && C16988gf.m20428a().m20421c()) {
                C17204i.m19182b();
            }
            if (this.f54581d == 3) {
                C17204i.m19185a();
            }
        }
    }
}
