package com.google.android.gms.measurement.internal;

import android.os.Process;
import com.google.android.gms.common.internal.C2793aa;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Semaphore;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.fc */
/* loaded from: classes.dex */
public final class C3623fc extends Thread {

    /* renamed from: a */
    private final Object f20945a = new Object();

    /* renamed from: b */
    private final BlockingQueue<C3619ez<?>> f20946b;

    /* renamed from: c */
    private final /* synthetic */ C3618ey f20947c;

    public C3623fc(C3618ey eyVar, String str, BlockingQueue<C3619ez<?>> blockingQueue) {
        this.f20947c = eyVar;
        C2793aa.m19050a(str);
        C2793aa.m19050a(blockingQueue);
        this.f20946b = blockingQueue;
        setName(str);
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        Object obj;
        Semaphore semaphore;
        Object obj2;
        C3623fc fcVar;
        C3623fc fcVar2;
        Object obj3;
        Object obj4;
        Semaphore semaphore2;
        Object obj5;
        C3623fc fcVar3;
        C3623fc fcVar4;
        boolean z;
        Semaphore semaphore3;
        boolean z2 = false;
        while (!z2) {
            try {
                semaphore3 = this.f20947c.f20904h;
                semaphore3.acquire();
                z2 = true;
            } catch (InterruptedException e) {
                m16306a(e);
            }
        }
        try {
            int i = Process.getThreadPriority(Process.myTid());
            while (true) {
                C3619ez<?> poll = this.f20946b.poll();
                if (poll == null) {
                    synchronized (this.f20945a) {
                        if (this.f20946b.peek() == null) {
                            z = this.f20947c.f20905i;
                            if (!z) {
                                try {
                                    this.f20945a.wait(30000L);
                                } catch (InterruptedException e2) {
                                    m16306a(e2);
                                }
                            }
                        }
                    }
                    obj3 = this.f20947c.f20903g;
                    synchronized (obj3) {
                        if (this.f20946b.peek() == null) {
                            break;
                        }
                    }
                } else {
                    if (!poll.f20906a) {
                        i = 10;
                    }
                    Process.setThreadPriority(i);
                    poll.run();
                }
            }
            obj4 = this.f20947c.f20903g;
            synchronized (obj4) {
                semaphore2 = this.f20947c.f20904h;
                semaphore2.release();
                obj5 = this.f20947c.f20903g;
                obj5.notifyAll();
                fcVar3 = this.f20947c.f20897a;
                if (this == fcVar3) {
                    this.f20947c.f20897a = null;
                } else {
                    fcVar4 = this.f20947c.f20898b;
                    if (this == fcVar4) {
                        this.f20947c.f20898b = null;
                    } else {
                        this.f20947c.mo15690D_().m16450J_().m16429a("Current scheduler thread is neither worker nor network");
                    }
                }
            }
        } catch (Throwable th) {
            obj = this.f20947c.f20903g;
            synchronized (obj) {
                semaphore = this.f20947c.f20904h;
                semaphore.release();
                obj2 = this.f20947c.f20903g;
                obj2.notifyAll();
                fcVar = this.f20947c.f20897a;
                if (this != fcVar) {
                    fcVar2 = this.f20947c.f20898b;
                    if (this == fcVar2) {
                        this.f20947c.f20898b = null;
                    } else {
                        this.f20947c.mo15690D_().m16450J_().m16429a("Current scheduler thread is neither worker nor network");
                    }
                } else {
                    this.f20947c.f20897a = null;
                }
                throw th;
            }
        }
    }

    /* renamed from: a */
    public final void m16307a() {
        synchronized (this.f20945a) {
            this.f20945a.notifyAll();
        }
    }

    /* renamed from: a */
    private final void m16306a(InterruptedException interruptedException) {
        this.f20947c.mo15690D_().m16436e().m16428a(String.valueOf(getName()).concat(" was interrupted"), interruptedException);
    }
}
