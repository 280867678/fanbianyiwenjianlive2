package d.l.c;

import com.xiaomi.push.service.XMPushService;
import com.xiaomi.push.service.m;

/* loaded from: classes.dex */
class a6 implements m.b.a {

    /* renamed from: a  reason: collision with root package name */
    private XMPushService f10050a;

    /* renamed from: b  reason: collision with root package name */
    private m.b f10051b;

    /* renamed from: c  reason: collision with root package name */
    private s4 f10052c;

    /* renamed from: e  reason: collision with root package name */
    private int f10054e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f10055f = false;

    /* renamed from: d  reason: collision with root package name */
    private m.c f10053d = m.c.b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public a6(XMPushService xMPushService, m.b bVar) {
        this.f10050a = xMPushService;
        this.f10051b = bVar;
    }

    private void b() {
        this.f10051b.b(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:34:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void c() {
        /*
            r4 = this;
            r4.b()
            boolean r0 = r4.f10055f
            if (r0 != 0) goto L_0x0008
            return
        L_0x0008:
            int r0 = r4.f10054e
            r1 = 11
            if (r0 != r1) goto L_0x000f
            return
        L_0x000f:
            d.l.c.f6 r0 = d.l.c.f6.m5691a()
            d.l.c.i4 r0 = r0.m5693a()
            int[] r1 = d.l.c.c6.f10125a
            com.xiaomi.push.service.m$c r2 = r4.f10053d
            int r2 = r2.ordinal()
            r1 = r1[r2]
            r2 = 1
            if (r1 == r2) goto L_0x0034
            r3 = 2
            if (r1 == r3) goto L_0x005f
            r3 = 3
            if (r1 == r3) goto L_0x002b
            goto L_0x005f
        L_0x002b:
            d.l.c.h4 r1 = d.l.c.h4.BIND_SUCCESS
        L_0x002d:
            int r1 = r1.a()
            r0.f10344b = r1
            goto L_0x005f
        L_0x0034:
            int r1 = r4.f10054e
            r3 = 17
            if (r1 != r3) goto L_0x003d
            d.l.c.h4 r1 = d.l.c.h4.BIND_TCP_READ_TIMEOUT
            goto L_0x002d
        L_0x003d:
            r3 = 21
            if (r1 != r3) goto L_0x0044
            d.l.c.h4 r1 = d.l.c.h4.BIND_TIMEOUT
            goto L_0x002d
        L_0x0044:
            d.l.c.e6 r1 = d.l.c.f6.a()     // Catch: NullPointerException -> 0x005e
            java.lang.Exception r1 = r1.a()     // Catch: NullPointerException -> 0x005e
            d.l.c.d6$a r1 = d.l.c.d6.c(r1)     // Catch: NullPointerException -> 0x005e
            d.l.c.h4 r3 = r1.f10149a     // Catch: NullPointerException -> 0x005e
            int r3 = r3.a()     // Catch: NullPointerException -> 0x005e
            r0.f10344b = r3     // Catch: NullPointerException -> 0x005e
            java.lang.String r1 = r1.f10150b     // Catch: NullPointerException -> 0x005e
            r0.c(r1)     // Catch: NullPointerException -> 0x005e
            goto L_0x005f
        L_0x005e:
            r0 = 0
        L_0x005f:
            if (r0 == 0) goto L_0x0086
            d.l.c.s4 r1 = r4.f10052c
            java.lang.String r1 = r1.m5898a()
            r0.b(r1)
            com.xiaomi.push.service.m$b r1 = r4.f10051b
            java.lang.String r1 = r1.b
            r0.d(r1)
            r0.f10345c = r2
            com.xiaomi.push.service.m$b r1 = r4.f10051b     // Catch: NumberFormatException -> 0x007f
            java.lang.String r1 = r1.h     // Catch: NumberFormatException -> 0x007f
            int r1 = java.lang.Integer.parseInt(r1)     // Catch: NumberFormatException -> 0x007f
            byte r1 = (byte) r1     // Catch: NumberFormatException -> 0x007f
            r0.a(r1)     // Catch: NumberFormatException -> 0x007f
        L_0x007f:
            d.l.c.f6 r1 = d.l.c.f6.m5691a()
            r1.a(r0)
        L_0x0086:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: d.l.c.a6.c():void");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a() {
        this.f10051b.a(this);
        this.f10052c = this.f10050a.a();
    }

    public void a(m.c cVar, m.c cVar2, int i2) {
        if (!this.f10055f && cVar == m.c.b) {
            this.f10053d = cVar2;
            this.f10054e = i2;
            this.f10055f = true;
        }
        this.f10050a.a(new b6(this, 4));
    }
}
