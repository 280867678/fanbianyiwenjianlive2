package com.google.android.gms.measurement.internal;

import android.os.Process;
import com.google.android.gms.common.internal.C3156aa;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Semaphore;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.fc */
/* loaded from: classes.dex */
public final class C3986fc extends Thread {

    /* renamed from: a */
    private final Object f22971a = new Object();

    /* renamed from: b */
    private final BlockingQueue<C3982ez<?>> f22972b;

    /* renamed from: c */
    private final /* synthetic */ C3981ey f22973c;

    public C3986fc(C3981ey eyVar, String str, BlockingQueue<C3982ez<?>> blockingQueue) {
        this.f22973c = eyVar;
        C3156aa.m21635a(str);
        C3156aa.m21635a(blockingQueue);
        this.f22972b = blockingQueue;
        setName(str);
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        Object obj;
        Semaphore semaphore;
        Object obj2;
        C3986fc fcVar;
        C3986fc fcVar2;
        Object obj3;
        Object obj4;
        Semaphore semaphore2;
        Object obj5;
        C3986fc fcVar3;
        C3986fc fcVar4;
        boolean z;
        Semaphore semaphore3;
        boolean z2 = false;
        while (!z2) {
            try {
                semaphore3 = this.f22973c.f22930h;
                semaphore3.acquire();
                z2 = true;
            } catch (InterruptedException e) {
                m18891a(e);
            }
        }
        try {
            int i = Process.getThreadPriority(Process.myTid());
            while (true) {
                C3982ez<?> poll = this.f22972b.poll();
                if (poll == null) {
                    synchronized (this.f22971a) {
                        if (this.f22972b.peek() == null) {
                            z = this.f22973c.f22931i;
                            if (!z) {
                                try {
                                    this.f22971a.wait(30000L);
                                } catch (InterruptedException e2) {
                                    m18891a(e2);
                                }
                            }
                        }
                    }
                    obj3 = this.f22973c.f22929g;
                    synchronized (obj3) {
                        if (this.f22972b.peek() == null) {
                            break;
                        }
                    }
                } else {
                    if (!poll.f22932a) {
                        i = 10;
                    }
                    Process.setThreadPriority(i);
                    poll.run();
                }
            }
            obj4 = this.f22973c.f22929g;
            synchronized (obj4) {
                semaphore2 = this.f22973c.f22930h;
                semaphore2.release();
                obj5 = this.f22973c.f22929g;
                obj5.notifyAll();
                fcVar3 = this.f22973c.f22923a;
                if (this == fcVar3) {
                    this.f22973c.f22923a = null;
                } else {
                    fcVar4 = this.f22973c.f22924b;
                    if (this == fcVar4) {
                        this.f22973c.f22924b = null;
                    } else {
                        this.f22973c.mo18276C_().m19035I_().m19014a("Current scheduler thread is neither worker nor network");
                    }
                }
            }
        } catch (Throwable th) {
            obj = this.f22973c.f22929g;
            synchronized (obj) {
                semaphore = this.f22973c.f22930h;
                semaphore.release();
                obj2 = this.f22973c.f22929g;
                obj2.notifyAll();
                fcVar = this.f22973c.f22923a;
                if (this != fcVar) {
                    fcVar2 = this.f22973c.f22924b;
                    if (this == fcVar2) {
                        this.f22973c.f22924b = null;
                    } else {
                        this.f22973c.mo18276C_().m19035I_().m19014a("Current scheduler thread is neither worker nor network");
                    }
                } else {
                    this.f22973c.f22923a = null;
                }
                throw th;
            }
        }
    }

    /* renamed from: a */
    public final void m18892a() {
        synchronized (this.f22971a) {
            this.f22971a.notifyAll();
        }
    }

    /* renamed from: a */
    private final void m18891a(InterruptedException interruptedException) {
        this.f22973c.mo18276C_().m19021e().m19013a(String.valueOf(getName()).concat(" was interrupted"), interruptedException);
    }
}
