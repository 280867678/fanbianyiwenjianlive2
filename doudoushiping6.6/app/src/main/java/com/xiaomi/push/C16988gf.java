package com.xiaomi.push;

import com.xiaomi.p442a.p443a.p444a.AbstractC16662c;
import com.xiaomi.push.C16795ao;
import com.xiaomi.push.C17079jh;
import com.xiaomi.push.service.C17132ak;
import com.xiaomi.push.service.XMPushService;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.NoSuchElementException;

/* renamed from: com.xiaomi.push.gf */
/* loaded from: classes5.dex */
public class C16988gf {

    /* renamed from: a */
    private String f53490a;

    /* renamed from: c */
    private int f53492c;

    /* renamed from: d */
    private long f53493d;

    /* renamed from: e */
    private C16984gd f53494e;

    /* renamed from: b */
    private boolean f53491b = false;

    /* renamed from: f */
    private C16795ao f53495f = C16795ao.m21373a();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.xiaomi.push.gf$a */
    /* loaded from: classes5.dex */
    public static class C16989a {

        /* renamed from: a */
        static final C16988gf f53496a = new C16988gf();
    }

    /* renamed from: a */
    private C16945ex m20426a(C16795ao.C16796a aVar) {
        if (aVar.f52762a != 0) {
            C16945ex f = m20418f();
            f.m20625a(EnumC16944ew.CHANNEL_STATS_COUNTER.m20630a());
            f.m20615c(aVar.f52762a);
            f.m20614c(aVar.f52763b);
            return f;
        } else if (aVar.f52764c instanceof C16945ex) {
            return (C16945ex) aVar.f52764c;
        } else {
            return null;
        }
    }

    /* renamed from: a */
    public static C16988gf m20428a() {
        return C16989a.f53496a;
    }

    /* renamed from: b */
    private C16946ey m20422b(int i) {
        ArrayList arrayList = new ArrayList();
        C16946ey eyVar = new C16946ey(this.f53490a, arrayList);
        if (!C16790am.m21395f(this.f53494e.f53460a)) {
            eyVar.m20596a(C17000go.m20349m(this.f53494e.f53460a));
        }
        C17021he heVar = new C17021he(i);
        AbstractC17015gz a = new C17079jh.C17080a().mo19629a(heVar);
        try {
            eyVar.mo19719b(a);
        } catch (C17065iv unused) {
        }
        LinkedList<C16795ao.C16796a> c = this.f53495f.m21370c();
        while (c.size() > 0) {
            try {
                C16945ex a2 = m20426a(c.getLast());
                if (a2 != null) {
                    a2.mo19719b(a);
                }
                if (heVar.m20310G_() > i) {
                    break;
                }
                if (a2 != null) {
                    arrayList.add(a2);
                }
                c.removeLast();
            } catch (C17065iv | NoSuchElementException unused2) {
            }
        }
        return eyVar;
    }

    /* renamed from: b */
    public static C16984gd m20423b() {
        C16984gd gdVar;
        synchronized (C16989a.f53496a) {
            gdVar = C16989a.f53496a.f53494e;
        }
        return gdVar;
    }

    /* renamed from: g */
    private void m20417g() {
        if (this.f53491b && System.currentTimeMillis() - this.f53493d > this.f53492c) {
            this.f53491b = false;
            this.f53493d = 0L;
        }
    }

    /* renamed from: a */
    public void m20427a(int i) {
        if (i > 0) {
            int i2 = i * 1000;
            if (i2 > 604800000) {
                i2 = 604800000;
            }
            if (this.f53492c != i2 || !this.f53491b) {
                this.f53491b = true;
                this.f53493d = System.currentTimeMillis();
                this.f53492c = i2;
                AbstractC16662c.m22015c("enable dot duration = " + i2 + " start = " + this.f53493d);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public synchronized void m20425a(C16945ex exVar) {
        this.f53495f.m21372a(exVar);
    }

    /* renamed from: a */
    public synchronized void m20424a(XMPushService xMPushService) {
        this.f53494e = new C16984gd(xMPushService);
        this.f53490a = "";
        C17132ak.m19452a().m19450a(new C16990gg(this));
    }

    /* renamed from: c */
    public boolean m20421c() {
        return this.f53491b;
    }

    /* renamed from: d */
    boolean m20420d() {
        m20417g();
        return this.f53491b && this.f53495f.m21371b() > 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public synchronized C16946ey m20419e() {
        C16946ey eyVar;
        eyVar = null;
        if (m20420d()) {
            int i = 750;
            if (!C16790am.m21395f(this.f53494e.f53460a)) {
                i = 375;
            }
            eyVar = m20422b(i);
        }
        return eyVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public synchronized C16945ex m20418f() {
        C16945ex exVar;
        exVar = new C16945ex();
        exVar.m20622a(C16790am.m21389l(this.f53494e.f53460a));
        exVar.f53303a = (byte) 0;
        exVar.f53307b = 1;
        exVar.m20611d((int) (System.currentTimeMillis() / 1000));
        return exVar;
    }
}
