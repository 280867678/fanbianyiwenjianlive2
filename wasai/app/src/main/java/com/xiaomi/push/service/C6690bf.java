package com.xiaomi.push.service;

import com.p416ut.device.AidConstants;
import com.xiaomi.p446a.p447a.p448a.AbstractC6188c;
import com.xiaomi.push.C6532gx;
import com.xiaomi.push.service.XMPushService;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.xiaomi.push.service.bf */
/* loaded from: classes2.dex */
public class C6690bf {

    /* renamed from: d */
    private static int f25978d = 300000;

    /* renamed from: a */
    private XMPushService f25981a;

    /* renamed from: b */
    private int f25982b = 0;

    /* renamed from: c */
    private int f25983c = 0;

    /* renamed from: a */
    private int f25979a = 500;

    /* renamed from: a */
    private long f25980a = 0;

    public C6690bf(XMPushService xMPushService) {
        this.f25981a = xMPushService;
    }

    /* renamed from: a */
    private int m601a() {
        if (this.f25982b > 8) {
            return 300000;
        }
        double random = (Math.random() * 2.0d) + 1.0d;
        int i = this.f25982b;
        if (i > 4) {
            return (int) (random * 60000.0d);
        }
        if (i > 1) {
            return (int) (random * 10000.0d);
        }
        if (this.f25980a == 0) {
            return 0;
        }
        if (System.currentTimeMillis() - this.f25980a < 310000) {
            int i2 = this.f25979a;
            int i3 = f25978d;
            if (i2 >= i3) {
                return i2;
            }
            this.f25983c++;
            if (this.f25983c >= 4) {
                return i3;
            }
            this.f25979a = (int) (i2 * 1.5d);
            return i2;
        }
        this.f25979a = AidConstants.EVENT_REQUEST_STARTED;
        this.f25983c = 0;
        return 0;
    }

    /* renamed from: a */
    public void m600a() {
        this.f25980a = System.currentTimeMillis();
        this.f25981a.m890a(1);
        this.f25982b = 0;
    }

    /* renamed from: a */
    public void m599a(boolean z) {
        if (!this.f25981a.m892a()) {
            AbstractC6188c.m3165c("should not reconnect as no client or network.");
        } else if (z) {
            if (!this.f25981a.m889a(1)) {
                this.f25982b++;
            }
            this.f25981a.m890a(1);
            XMPushService xMPushService = this.f25981a;
            xMPushService.getClass();
            xMPushService.m878a(new XMPushService.C6627d());
        } else if (!this.f25981a.m889a(1)) {
            int a = m601a();
            this.f25982b++;
            AbstractC6188c.m3173a("schedule reconnect in " + a + "ms");
            XMPushService xMPushService2 = this.f25981a;
            xMPushService2.getClass();
            xMPushService2.m877a(new XMPushService.C6627d(), (long) a);
            if (this.f25982b == 2 && C6532gx.m1688a().m1686a()) {
                C6651ag.m755b();
            }
            if (this.f25982b == 3) {
                C6651ag.m759a();
            }
        }
    }
}
