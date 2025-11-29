package com.xiaomi.push;

import android.content.Context;
import com.p416ut.device.AidConstants;
import com.xiaomi.p446a.p447a.p448a.AbstractC6188c;
import com.xiaomi.push.C6342bi;
import com.xiaomi.push.C6605jh;
import com.xiaomi.push.service.C6693bi;
import com.xiaomi.push.service.XMPushService;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.NoSuchElementException;

/* renamed from: com.xiaomi.push.gx */
/* loaded from: classes2.dex */
public class C6532gx {

    /* renamed from: a */
    private int f24820a;

    /* renamed from: a */
    private long f24821a;

    /* renamed from: a */
    private C6531gw f24823a;

    /* renamed from: a */
    private String f24824a;

    /* renamed from: a */
    private boolean f24825a = false;

    /* renamed from: a */
    private C6342bi f24822a = C6342bi.m2539a();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.xiaomi.push.gx$a */
    /* loaded from: classes2.dex */
    public static class C6533a {

        /* renamed from: a */
        static final C6532gx f24826a = new C6532gx();
    }

    /* renamed from: a */
    private C6465ex m1683a(C6342bi.C6343a aVar) {
        if (aVar.f24101a != 0) {
            C6465ex a = m1691a();
            a.m1976a(EnumC6464ew.CHANNEL_STATS_COUNTER.m1981a());
            a.m1966c(aVar.f24101a);
            a.m1965c(aVar.f24103a);
            return a;
        } else if (aVar.f24102a instanceof C6465ex) {
            return (C6465ex) aVar.f24102a;
        } else {
            return null;
        }
    }

    /* renamed from: a */
    private C6466ey m1685a(int i) {
        ArrayList arrayList = new ArrayList();
        C6466ey eyVar = new C6466ey(this.f24824a, arrayList);
        if (!C6337bg.m2560e(this.f24823a.f24812a)) {
            eyVar.m1947a(C6565i.m1334m(this.f24823a.f24812a));
        }
        C6608jj jjVar = new C6608jj(i);
        AbstractC6599jb a = new C6605jh.C6606a().mo948a(jjVar);
        try {
            eyVar.mo1014b(a);
        } catch (C6588iv unused) {
        }
        LinkedList<C6342bi.C6343a> a2 = this.f24822a.m2538a();
        while (a2.size() > 0) {
            try {
                C6465ex a3 = m1683a(a2.getLast());
                if (a3 != null) {
                    a3.mo1014b(a);
                }
                if (jjVar.m947a_() > i) {
                    break;
                }
                if (a3 != null) {
                    arrayList.add(a3);
                }
                a2.removeLast();
            } catch (C6588iv | NoSuchElementException unused2) {
            }
        }
        return eyVar;
    }

    /* renamed from: a */
    public static C6531gw m1689a() {
        C6531gw gwVar;
        synchronized (C6533a.f24826a) {
            gwVar = C6533a.f24826a.f24823a;
        }
        return gwVar;
    }

    /* renamed from: a */
    public static C6532gx m1688a() {
        return C6533a.f24826a;
    }

    /* renamed from: a */
    private void m1687a() {
        if (this.f24825a && System.currentTimeMillis() - this.f24821a > this.f24820a) {
            this.f24825a = false;
            this.f24821a = 0L;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public synchronized C6465ex m1691a() {
        C6465ex exVar;
        exVar = new C6465ex();
        exVar.m1973a(C6337bg.m2576a((Context) this.f24823a.f24812a));
        exVar.f24549a = (byte) 0;
        exVar.f24553b = 1;
        exVar.m1962d((int) (System.currentTimeMillis() / 1000));
        return exVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public synchronized C6466ey m1690a() {
        C6466ey eyVar;
        eyVar = null;
        if (m1680b()) {
            int i = 750;
            if (!C6337bg.m2560e(this.f24823a.f24812a)) {
                i = 375;
            }
            eyVar = m1685a(i);
        }
        return eyVar;
    }

    /* renamed from: a */
    public void m1684a(int i) {
        if (i > 0) {
            int i2 = i * AidConstants.EVENT_REQUEST_STARTED;
            if (i2 > 604800000) {
                i2 = 604800000;
            }
            if (this.f24820a != i2 || !this.f24825a) {
                this.f24825a = true;
                this.f24821a = System.currentTimeMillis();
                this.f24820a = i2;
                AbstractC6188c.m3165c("enable dot duration = " + i2 + " start = " + this.f24821a);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public synchronized void m1682a(C6465ex exVar) {
        this.f24822a.m2536a(exVar);
    }

    /* renamed from: a */
    public synchronized void m1681a(XMPushService xMPushService) {
        this.f24823a = new C6531gw(xMPushService);
        this.f24824a = "";
        C6693bi.m596a().m592a(new C6534gy(this));
    }

    /* renamed from: a */
    public boolean m1686a() {
        return this.f24825a;
    }

    /* renamed from: b */
    boolean m1680b() {
        m1687a();
        return this.f24825a && this.f24822a.m2540a() > 0;
    }
}
