package com.xiaomi.push;

import com.xiaomi.push.service.C17145av;
import com.xiaomi.push.service.XMPushService;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.xiaomi.push.fz */
/* loaded from: classes5.dex */
public class C16977fz implements C17145av.C17147b.AbstractC17148a {

    /* renamed from: a */
    private XMPushService f53445a;

    /* renamed from: b */
    private C17145av.C17147b f53446b;

    /* renamed from: c */
    private AbstractC16936ep f53447c;

    /* renamed from: e */
    private int f53449e;

    /* renamed from: f */
    private boolean f53450f = false;

    /* renamed from: d */
    private C17145av.EnumC17151c f53448d = C17145av.EnumC17151c.binding;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C16977fz(XMPushService xMPushService, C17145av.C17147b bVar) {
        this.f53445a = xMPushService;
        this.f53446b = bVar;
    }

    /* renamed from: b */
    private void m20461b() {
        this.f53446b.m19381b(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:34:? A[RETURN, SYNTHETIC] */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m20460c() {
        /*
            r4 = this;
            r4.m20461b()
            boolean r0 = r4.f53450f
            if (r0 != 0) goto L8
            return
        L8:
            int r0 = r4.f53449e
            r1 = 11
            if (r0 != r1) goto Lf
            return
        Lf:
            com.xiaomi.push.gf r0 = com.xiaomi.push.C16988gf.m20428a()
            com.xiaomi.push.ex r0 = r0.m20418f()
            int[] r1 = com.xiaomi.push.C16981gb.f53457a
            com.xiaomi.push.service.av$c r2 = r4.f53448d
            int r2 = r2.ordinal()
            r1 = r1[r2]
            r2 = 1
            if (r1 == r2) goto L34
            r3 = 2
            if (r1 == r3) goto L5f
            r3 = 3
            if (r1 == r3) goto L2b
            goto L5f
        L2b:
            com.xiaomi.push.ew r1 = com.xiaomi.push.EnumC16944ew.BIND_SUCCESS
        L2d:
            int r1 = r1.m20630a()
            r0.f53304a = r1
            goto L5f
        L34:
            int r1 = r4.f53449e
            r3 = 17
            if (r1 != r3) goto L3d
            com.xiaomi.push.ew r1 = com.xiaomi.push.EnumC16944ew.BIND_TCP_READ_TIMEOUT
            goto L2d
        L3d:
            r3 = 21
            if (r1 != r3) goto L44
            com.xiaomi.push.ew r1 = com.xiaomi.push.EnumC16944ew.BIND_TIMEOUT
            goto L2d
        L44:
            com.xiaomi.push.gd r1 = com.xiaomi.push.C16988gf.m20423b()     // Catch: java.lang.NullPointerException -> L5e
            java.lang.Exception r1 = r1.m20438a()     // Catch: java.lang.NullPointerException -> L5e
            com.xiaomi.push.gc$a r1 = com.xiaomi.push.C16982gc.m20441c(r1)     // Catch: java.lang.NullPointerException -> L5e
            com.xiaomi.push.ew r3 = r1.f53458a     // Catch: java.lang.NullPointerException -> L5e
            int r3 = r3.m20630a()     // Catch: java.lang.NullPointerException -> L5e
            r0.f53304a = r3     // Catch: java.lang.NullPointerException -> L5e
            java.lang.String r1 = r1.f53459b     // Catch: java.lang.NullPointerException -> L5e
            r0.m20614c(r1)     // Catch: java.lang.NullPointerException -> L5e
            goto L5f
        L5e:
            r0 = 0
        L5f:
            if (r0 == 0) goto L86
            com.xiaomi.push.ep r1 = r4.f53447c
            java.lang.String r1 = r1.mo20573e()
            r0.m20618b(r1)
            com.xiaomi.push.service.av$b r1 = r4.f53446b
            java.lang.String r1 = r1.f54617b
            r0.m20610d(r1)
            r0.f53307b = r2
            com.xiaomi.push.service.av$b r1 = r4.f53446b     // Catch: java.lang.NumberFormatException -> L7f
            java.lang.String r1 = r1.f54623h     // Catch: java.lang.NumberFormatException -> L7f
            int r1 = java.lang.Integer.parseInt(r1)     // Catch: java.lang.NumberFormatException -> L7f
            byte r1 = (byte) r1     // Catch: java.lang.NumberFormatException -> L7f
            r0.m20626a(r1)     // Catch: java.lang.NumberFormatException -> L7f
        L7f:
            com.xiaomi.push.gf r1 = com.xiaomi.push.C16988gf.m20428a()
            r1.m20425a(r0)
        L86:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.push.C16977fz.m20460c():void");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m20463a() {
        this.f53446b.m19389a(this);
        this.f53447c = this.f53445a.m19536h();
    }

    @Override // com.xiaomi.push.service.C17145av.C17147b.AbstractC17148a
    /* renamed from: a */
    public void mo19077a(C17145av.EnumC17151c cVar, C17145av.EnumC17151c cVar2, int i) {
        if (!this.f53450f && cVar == C17145av.EnumC17151c.binding) {
            this.f53448d = cVar2;
            this.f53449e = i;
            this.f53450f = true;
        }
        this.f53445a.m19573a(new C16980ga(this, 4));
    }
}
