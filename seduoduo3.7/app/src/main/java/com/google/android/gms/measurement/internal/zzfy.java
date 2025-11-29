package com.google.android.gms.measurement.internal;

import android.os.Process;
import com.google.android.gms.common.internal.Preconditions;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Semaphore;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
public final class zzfy extends Thread {

    /* renamed from: b */
    public final BlockingQueue<zzfz<?>> f21507b;

    /* renamed from: d */
    public final /* synthetic */ zzfu f21509d;

    /* renamed from: c */
    public boolean f21508c = false;

    /* renamed from: a */
    public final Object f21506a = new Object();

    public zzfy(zzfu zzfuVar, String str, BlockingQueue<zzfz<?>> blockingQueue) {
        this.f21509d = zzfuVar;
        Preconditions.m24858a(str);
        Preconditions.m24858a(blockingQueue);
        this.f21507b = blockingQueue;
        setName(str);
    }

    /* renamed from: a */
    public final void m22416a() {
        synchronized (this.f21506a) {
            this.f21506a.notifyAll();
        }
    }

    /* renamed from: b */
    public final void m22414b() {
        Object obj;
        Semaphore semaphore;
        Object obj2;
        zzfy zzfyVar;
        zzfy zzfyVar2;
        obj = this.f21509d.f21493j;
        synchronized (obj) {
            if (!this.f21508c) {
                semaphore = this.f21509d.f21494k;
                semaphore.release();
                obj2 = this.f21509d.f21493j;
                obj2.notifyAll();
                zzfyVar = this.f21509d.f21487d;
                if (this == zzfyVar) {
                    this.f21509d.f21487d = null;
                } else {
                    zzfyVar2 = this.f21509d.f21488e;
                    if (this == zzfyVar2) {
                        this.f21509d.f21488e = null;
                    } else {
                        this.f21509d.mo22086h().m22576s().m22567a("Current scheduler thread is neither worker nor network");
                    }
                }
                this.f21508c = true;
            }
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        Object obj;
        boolean z;
        Semaphore semaphore;
        boolean z2 = false;
        while (!z2) {
            try {
                semaphore = this.f21509d.f21494k;
                semaphore.acquire();
                z2 = true;
            } catch (InterruptedException e) {
                m22415a(e);
            }
        }
        try {
            int i = Process.getThreadPriority(Process.myTid());
            while (true) {
                zzfz<?> poll = this.f21507b.poll();
                if (poll == null) {
                    synchronized (this.f21506a) {
                        if (this.f21507b.peek() == null) {
                            z = this.f21509d.f21495l;
                            if (!z) {
                                try {
                                    this.f21506a.wait(30000L);
                                } catch (InterruptedException e2) {
                                    m22415a(e2);
                                }
                            }
                        }
                    }
                    obj = this.f21509d.f21493j;
                    synchronized (obj) {
                        if (this.f21507b.peek() == null) {
                            break;
                        }
                    }
                } else {
                    if (!poll.f21511b) {
                        i = 10;
                    }
                    Process.setThreadPriority(i);
                    poll.run();
                }
            }
            if (this.f21509d.m22337l().m21929a(zzat.f21208ua)) {
                m22414b();
            }
        } finally {
            m22414b();
        }
    }

    /* renamed from: a */
    public final void m22415a(InterruptedException interruptedException) {
        this.f21509d.mo22086h().m22573v().m22566a(String.valueOf(getName()).concat(" was interrupted"), interruptedException);
    }
}
