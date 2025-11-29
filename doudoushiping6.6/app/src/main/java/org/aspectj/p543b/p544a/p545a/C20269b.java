package org.aspectj.p543b.p544a.p545a;

import java.util.ArrayList;
import java.util.Enumeration;
import java.util.Hashtable;

/* renamed from: org.aspectj.b.a.a.b */
/* loaded from: classes.dex */
public class C20269b implements AbstractC20268a {

    /* renamed from: e */
    private static final int f62569e = 20000;

    /* renamed from: f */
    private static final int f62570f = 100;

    /* renamed from: b */
    private Thread f62572b;

    /* renamed from: c */
    private C20270a f62573c;

    /* renamed from: a */
    private Hashtable f62571a = new Hashtable();

    /* renamed from: d */
    private int f62574d = 0;

    @Override // org.aspectj.p543b.p544a.p545a.AbstractC20268a
    /* renamed from: d */
    public void mo7236d() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: org.aspectj.b.a.a.b$a */
    /* loaded from: classes.dex */
    public static class C20270a {

        /* renamed from: a */
        protected int f62575a = 0;

        C20270a() {
        }
    }

    /* renamed from: e */
    private synchronized C20270a m7240e() {
        if (Thread.currentThread() != this.f62572b) {
            this.f62572b = Thread.currentThread();
            this.f62573c = (C20270a) this.f62571a.get(this.f62572b);
            if (this.f62573c == null) {
                this.f62573c = new C20270a();
                this.f62571a.put(this.f62572b, this.f62573c);
            }
            this.f62574d++;
            if (this.f62574d > Math.max(100, f62569e / Math.max(1, this.f62571a.size()))) {
                ArrayList<Thread> arrayList = new ArrayList();
                Enumeration keys = this.f62571a.keys();
                while (keys.hasMoreElements()) {
                    Thread thread = (Thread) keys.nextElement();
                    if (!thread.isAlive()) {
                        arrayList.add(thread);
                    }
                }
                for (Thread thread2 : arrayList) {
                    this.f62571a.remove(thread2);
                }
                this.f62574d = 0;
            }
        }
        return this.f62573c;
    }

    @Override // org.aspectj.p543b.p544a.p545a.AbstractC20268a
    /* renamed from: a */
    public void mo7239a() {
        m7240e().f62575a++;
    }

    @Override // org.aspectj.p543b.p544a.p545a.AbstractC20268a
    /* renamed from: b */
    public void mo7238b() {
        C20270a e = m7240e();
        e.f62575a--;
    }

    @Override // org.aspectj.p543b.p544a.p545a.AbstractC20268a
    /* renamed from: c */
    public boolean mo7237c() {
        return m7240e().f62575a != 0;
    }
}
