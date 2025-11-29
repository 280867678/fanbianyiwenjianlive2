package org.apache.http.impl.conn.tsccm;

import java.util.Date;
import java.util.concurrent.locks.Condition;
import org.apache.http.util.Args;

@Deprecated
/* loaded from: classes3.dex */
public class WaitingThread {

    /* renamed from: a */
    public final Condition f43812a;

    /* renamed from: b */
    public final RouteSpecificPool f43813b;

    /* renamed from: c */
    public Thread f43814c;

    /* renamed from: d */
    public boolean f43815d;

    public WaitingThread(Condition condition, RouteSpecificPool routeSpecificPool) {
        Args.m475a(condition, "Condition");
        this.f43812a = condition;
        this.f43813b = routeSpecificPool;
    }

    /* renamed from: a */
    public boolean m904a(Date date) throws InterruptedException {
        boolean z;
        if (this.f43814c != null) {
            throw new IllegalStateException("A thread is already waiting on this object.\ncaller: " + Thread.currentThread() + "\nwaiter: " + this.f43814c);
        } else if (!this.f43815d) {
            this.f43814c = Thread.currentThread();
            try {
                if (date != null) {
                    z = this.f43812a.awaitUntil(date);
                } else {
                    this.f43812a.await();
                    z = true;
                }
                if (!this.f43815d) {
                    return z;
                }
                throw new InterruptedException("Operation interrupted");
            } finally {
                this.f43814c = null;
            }
        } else {
            throw new InterruptedException("Operation interrupted");
        }
    }

    /* renamed from: b */
    public void m903b() {
        if (this.f43814c != null) {
            this.f43812a.signalAll();
            return;
        }
        throw new IllegalStateException("Nobody waiting on this object.");
    }

    /* renamed from: a */
    public void m905a() {
        this.f43815d = true;
        this.f43812a.signalAll();
    }
}
