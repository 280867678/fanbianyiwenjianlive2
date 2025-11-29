package com.google.android.gms.measurement.internal;

import android.os.Process;
import com.google.android.gms.common.internal.a0;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Semaphore;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* loaded from: classes.dex */
public final class c5 extends Thread {
    private final Object o0 = new Object();
    private final BlockingQueue<z4<?>> p0;
    private final /* synthetic */ y4 q0;

    public c5(y4 y4Var, String str, BlockingQueue<z4<?>> blockingQueue) {
        this.q0 = y4Var;
        a0.a(str);
        a0.a(blockingQueue);
        this.p0 = blockingQueue;
        setName(str);
    }

    public final void a() {
        synchronized (this.o0) {
            this.o0.notifyAll();
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        Object obj;
        Semaphore semaphore;
        Object obj2;
        c5 c5Var;
        c5 c5Var2;
        Object obj3;
        Object obj4;
        Semaphore semaphore2;
        Object obj5;
        c5 c5Var3;
        c5 c5Var4;
        boolean z;
        Semaphore semaphore3;
        boolean z2 = false;
        while (!z2) {
            try {
                semaphore3 = this.q0.j;
                semaphore3.acquire();
                z2 = true;
            } catch (InterruptedException e) {
                a(e);
            }
        }
        try {
            int i = Process.getThreadPriority(Process.myTid());
            while (true) {
                z4<?> poll = this.p0.poll();
                if (poll == null) {
                    synchronized (this.o0) {
                        if (this.p0.peek() == null) {
                            z = this.q0.k;
                            if (!z) {
                                try {
                                    this.o0.wait(30000L);
                                } catch (InterruptedException e2) {
                                    a(e2);
                                }
                            }
                        }
                    }
                    obj3 = this.q0.i;
                    synchronized (obj3) {
                        if (this.p0.peek() == null) {
                            break;
                        }
                    }
                } else {
                    if (!poll.p0) {
                        i = 10;
                    }
                    Process.setThreadPriority(i);
                    poll.run();
                }
            }
            obj4 = this.q0.i;
            synchronized (obj4) {
                semaphore2 = this.q0.j;
                semaphore2.release();
                obj5 = this.q0.i;
                obj5.notifyAll();
                c5Var3 = this.q0.f6682c;
                if (this == c5Var3) {
                    this.q0.f6682c = null;
                } else {
                    c5Var4 = this.q0.f6683d;
                    if (this == c5Var4) {
                        this.q0.f6683d = null;
                    } else {
                        this.q0.b().u().a("Current scheduler thread is neither worker nor network");
                    }
                }
            }
        } catch (Throwable th) {
            obj = this.q0.i;
            synchronized (obj) {
                semaphore = this.q0.j;
                semaphore.release();
                obj2 = this.q0.i;
                obj2.notifyAll();
                c5Var = this.q0.f6682c;
                if (this != c5Var) {
                    c5Var2 = this.q0.f6683d;
                    if (this == c5Var2) {
                        this.q0.f6683d = null;
                    } else {
                        this.q0.b().u().a("Current scheduler thread is neither worker nor network");
                    }
                } else {
                    this.q0.f6682c = null;
                }
                throw th;
            }
        }
    }

    private final void a(InterruptedException interruptedException) {
        this.q0.b().x().a(String.valueOf(getName()).concat(" was interrupted"), interruptedException);
    }
}
