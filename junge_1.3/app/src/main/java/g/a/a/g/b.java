package g.a.a.g;

import android.os.Handler;
import android.os.Message;
import b.b.a.a.a;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public class b implements Runnable, Handler.Callback {

    /* renamed from: b  reason: collision with root package name */
    public final BlockingQueue<a> f3490b = new LinkedBlockingQueue();

    /* renamed from: c  reason: collision with root package name */
    public volatile int f3491c = 50;

    /* renamed from: d  reason: collision with root package name */
    public volatile int f3492d = 50;

    /* renamed from: e  reason: collision with root package name */
    public int f3493e;

    static {
        Executors.newCachedThreadPool();
    }

    public final void a(a aVar) {
        System.currentTimeMillis();
        try {
            throw null;
        } catch (Throwable th) {
            aVar.f3489a = th;
            System.currentTimeMillis();
            b(aVar);
        }
    }

    public final void b(a aVar) {
        synchronized (aVar) {
            aVar.notifyAll();
        }
        synchronized (this) {
            int i = this.f3493e + 1;
            this.f3493e = i;
            if (i == 0) {
                notifyAll();
            }
        }
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        return false;
    }

    @Override // java.lang.Runnable
    public void run() {
        while (true) {
            try {
                a poll = this.f3490b.poll(1L, TimeUnit.SECONDS);
                if (poll == null) {
                    synchronized (this) {
                        poll = this.f3490b.poll();
                        if (poll == null) {
                            return;
                        }
                    }
                }
                a(poll);
            } catch (InterruptedException e2) {
                a.W(Thread.currentThread().getName() + " was interruppted", e2);
                return;
            }
        }
    }
}
