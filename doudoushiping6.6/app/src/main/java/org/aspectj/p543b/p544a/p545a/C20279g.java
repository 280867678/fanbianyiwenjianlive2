package org.aspectj.p543b.p544a.p545a;

import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Stack;

/* renamed from: org.aspectj.b.a.a.g */
/* loaded from: classes.dex */
public class C20279g implements AbstractC20271c {

    /* renamed from: e */
    private static final int f62577e = 20000;

    /* renamed from: f */
    private static final int f62578f = 100;

    /* renamed from: b */
    private Thread f62580b;

    /* renamed from: c */
    private Stack f62581c;

    /* renamed from: a */
    private Hashtable f62579a = new Hashtable();

    /* renamed from: d */
    private int f62582d = 0;

    @Override // org.aspectj.p543b.p544a.p545a.AbstractC20271c
    /* renamed from: b */
    public void mo7231b() {
    }

    @Override // org.aspectj.p543b.p544a.p545a.AbstractC20271c
    /* renamed from: a */
    public synchronized Stack mo7232a() {
        if (Thread.currentThread() != this.f62580b) {
            this.f62580b = Thread.currentThread();
            this.f62581c = (Stack) this.f62579a.get(this.f62580b);
            if (this.f62581c == null) {
                this.f62581c = new Stack();
                this.f62579a.put(this.f62580b, this.f62581c);
            }
            this.f62582d++;
            if (this.f62582d > Math.max(100, f62577e / Math.max(1, this.f62579a.size()))) {
                Stack stack = new Stack();
                Enumeration keys = this.f62579a.keys();
                while (keys.hasMoreElements()) {
                    Thread thread = (Thread) keys.nextElement();
                    if (!thread.isAlive()) {
                        stack.push(thread);
                    }
                }
                Enumeration elements = stack.elements();
                while (elements.hasMoreElements()) {
                    this.f62579a.remove((Thread) elements.nextElement());
                }
                this.f62582d = 0;
            }
        }
        return this.f62581c;
    }
}
