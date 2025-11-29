package tencent.p558r7;

import android.os.Process;
import com.umeng.commonsdk.proguard.UMSysLocationCache;
import java.util.Objects;
import java.util.concurrent.BlockingQueue;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@20.1.2 */
/* renamed from: tencent.r7.e5 */
/* loaded from: classes.dex */
public final class C4818e5 extends Thread {

    /* renamed from: b */
    public final BlockingQueue f18809b;

    /* renamed from: d */
    public final /* synthetic */ C4830f5 f18811d;

    /* renamed from: c */
    public boolean f18810c = false;

    /* renamed from: a */
    public final Object f18808a = new Object();

    public C4818e5(C4830f5 f5Var, String str, BlockingQueue blockingQueue) {
        this.f18811d = f5Var;
        Objects.requireNonNull(blockingQueue, "null reference");
        this.f18809b = blockingQueue;
        setName(str);
    }

    /* renamed from: a */
    public final void m4272a() {
        synchronized (this.f18811d.f18836i) {
            if (!this.f18810c) {
                this.f18811d.f18837j.release();
                this.f18811d.f18836i.notifyAll();
                C4830f5 f5Var = this.f18811d;
                if (this == f5Var.f18830c) {
                    f5Var.f18830c = null;
                } else if (this == f5Var.f18831d) {
                    f5Var.f18831d = null;
                } else {
                    f5Var.f18755a.mo4174d().f19578f.m3909a("Current scheduler thread is neither worker nor network");
                }
                this.f18810c = true;
            }
        }
    }

    /* renamed from: b */
    public final void m4271b(InterruptedException interruptedException) {
        this.f18811d.f18755a.mo4174d().f19581i.m3908b(String.valueOf(getName()).concat(" was interrupted"), interruptedException);
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        boolean z = false;
        while (!z) {
            try {
                this.f18811d.f18837j.acquire();
                z = true;
            } catch (InterruptedException e) {
                m4271b(e);
            }
        }
        try {
            int i = Process.getThreadPriority(Process.myTid());
            while (true) {
                C4806d5 d5Var = (C4806d5) this.f18809b.poll();
                if (d5Var == null) {
                    synchronized (this.f18808a) {
                        if (this.f18809b.peek() == null) {
                            Objects.requireNonNull(this.f18811d);
                            try {
                                this.f18808a.wait(UMSysLocationCache.f4302d);
                            } catch (InterruptedException e2) {
                                m4271b(e2);
                            }
                        }
                    }
                    synchronized (this.f18811d.f18836i) {
                        if (this.f18809b.peek() == null) {
                            break;
                        }
                    }
                } else {
                    if (true != d5Var.f18784b) {
                        i = 10;
                    }
                    Process.setThreadPriority(i);
                    d5Var.run();
                }
            }
            if (this.f18811d.f18755a.f18955g.m4241v(null, C4924n3.f19171g0)) {
                m4272a();
            }
        } finally {
            m4272a();
        }
    }
}
