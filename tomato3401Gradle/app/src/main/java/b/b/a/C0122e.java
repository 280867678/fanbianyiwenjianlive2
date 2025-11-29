package b.b.a;

import com.koushikdutta.async.ThreadQueue;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;

/* renamed from: b.b.a.e  reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public class C0122e {

    /* renamed from: a  reason: collision with root package name */
    public Semaphore f115a = new Semaphore(0);

    public void a() {
        ThreadQueue a2 = ThreadQueue.a(Thread.currentThread());
        C0122e eVar = a2.f578b;
        a2.f578b = this;
        Semaphore semaphore = a2.c;
        try {
            if (!this.f115a.tryAcquire()) {
                while (true) {
                    Runnable remove = a2.remove();
                    if (remove == null) {
                        semaphore.acquire(Math.max(1, semaphore.availablePermits()));
                        if (this.f115a.tryAcquire()) {
                            return;
                        }
                    } else {
                        remove.run();
                    }
                }
            }
        } finally {
            a2.f578b = eVar;
        }
    }

    public boolean a(long j, TimeUnit timeUnit) {
        long convert = TimeUnit.MILLISECONDS.convert(j, timeUnit);
        ThreadQueue a2 = ThreadQueue.a(Thread.currentThread());
        C0122e eVar = a2.f578b;
        a2.f578b = this;
        Semaphore semaphore = a2.c;
        try {
            if (this.f115a.tryAcquire()) {
                return true;
            }
            long currentTimeMillis = System.currentTimeMillis();
            while (true) {
                Runnable remove = a2.remove();
                if (remove != null) {
                    remove.run();
                } else if (!semaphore.tryAcquire(Math.max(1, semaphore.availablePermits()), convert, TimeUnit.MILLISECONDS)) {
                    return false;
                } else {
                    if (this.f115a.tryAcquire()) {
                        return true;
                    }
                    if (System.currentTimeMillis() - currentTimeMillis >= convert) {
                        return false;
                    }
                }
            }
        } finally {
            a2.f578b = eVar;
        }
    }

    public void b() {
        this.f115a.release();
        ThreadQueue.a(this);
    }
}
