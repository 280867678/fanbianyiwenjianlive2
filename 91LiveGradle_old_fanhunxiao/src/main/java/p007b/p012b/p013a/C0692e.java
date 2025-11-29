package p007b.p012b.p013a;

import com.koushikdutta.async.ThreadQueue;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;

/* renamed from: b.b.a.e */
public class C0692e {

    /* renamed from: a */
    public Semaphore f308a = new Semaphore(0);

    /* renamed from: a */
    public void mo11424a() {
        ThreadQueue a = ThreadQueue.m1966a(Thread.currentThread());
        C0692e eVar = a.f1571b;
        a.f1571b = this;
        Semaphore semaphore = a.f1572c;
        try {
            if (!this.f308a.tryAcquire()) {
                while (true) {
                    Runnable remove = a.remove();
                    if (remove == null) {
                        semaphore.acquire(Math.max(1, semaphore.availablePermits()));
                        if (this.f308a.tryAcquire()) {
                            a.f1571b = eVar;
                            return;
                        }
                    } else {
                        remove.run();
                    }
                }
            }
        } finally {
            a.f1571b = eVar;
        }
    }

    /* renamed from: a */
    public boolean mo11425a(long j, TimeUnit timeUnit) {
        long convert = TimeUnit.MILLISECONDS.convert(j, timeUnit);
        ThreadQueue a = ThreadQueue.m1966a(Thread.currentThread());
        C0692e eVar = a.f1571b;
        a.f1571b = this;
        Semaphore semaphore = a.f1572c;
        try {
            if (this.f308a.tryAcquire()) {
                return true;
            }
            long currentTimeMillis = System.currentTimeMillis();
            while (true) {
                Runnable remove = a.remove();
                if (remove != null) {
                    remove.run();
                } else if (!semaphore.tryAcquire(Math.max(1, semaphore.availablePermits()), convert, TimeUnit.MILLISECONDS)) {
                    a.f1571b = eVar;
                    return false;
                } else if (this.f308a.tryAcquire()) {
                    a.f1571b = eVar;
                    return true;
                } else if (System.currentTimeMillis() - currentTimeMillis >= convert) {
                    a.f1571b = eVar;
                    return false;
                }
            }
        } finally {
            a.f1571b = eVar;
        }
    }

    /* renamed from: b */
    public void mo11426b() {
        this.f308a.release();
        ThreadQueue.m1967a(this);
    }
}
