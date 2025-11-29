package d.c.b.a.b;

import a.b.a.g0;
import android.os.SystemClock;
import d.c.b.a.e.c;
import d.c.b.a.e.p;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* compiled from: RequestFuture.java */
/* loaded from: classes.dex */
public class i<T> implements p.a<T>, Future<p<T>> {

    /* renamed from: a  reason: collision with root package name */
    private c<?> f7357a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f7358b = false;

    /* renamed from: c  reason: collision with root package name */
    private p<T> f7359c;

    private i() {
    }

    public static <E> i<E> a() {
        return new i<>();
    }

    /* renamed from: b */
    public p<T> get() throws InterruptedException {
        try {
            return a((Long) null);
        } catch (TimeoutException e2) {
            throw new AssertionError(e2);
        }
    }

    @Override // java.util.concurrent.Future
    public synchronized boolean cancel(boolean z) {
        if (this.f7357a == null) {
            return false;
        }
        if (isDone()) {
            return false;
        }
        this.f7357a.cancel();
        return true;
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        c<?> cVar = this.f7357a;
        if (cVar == null) {
            return false;
        }
        return cVar.isCanceled();
    }

    @Override // java.util.concurrent.Future
    public synchronized boolean isDone() {
        boolean z;
        if (!this.f7358b) {
            if (!isCancelled()) {
                z = false;
            }
        }
        z = true;
        return z;
    }

    /* renamed from: a */
    public p<T> get(long j2, @g0 TimeUnit timeUnit) throws InterruptedException, TimeoutException {
        return a(Long.valueOf(TimeUnit.MILLISECONDS.convert(j2, timeUnit)));
    }

    private synchronized p<T> a(Long l) throws InterruptedException, TimeoutException {
        if (this.f7358b) {
            return this.f7359c;
        }
        if (l == null) {
            while (!isDone()) {
                wait(0L);
            }
        } else if (l.longValue() > 0) {
            long uptimeMillis = SystemClock.uptimeMillis();
            long longValue = l.longValue() + uptimeMillis;
            while (!isDone() && uptimeMillis < longValue) {
                wait(longValue - uptimeMillis);
                uptimeMillis = SystemClock.uptimeMillis();
            }
        }
        if (this.f7358b) {
            return this.f7359c;
        }
        throw new TimeoutException();
    }

    @Override // d.c.b.a.e.p.a
    public synchronized void b(p<T> pVar) {
        this.f7358b = true;
        this.f7359c = pVar;
        notifyAll();
    }

    @Override // d.c.b.a.e.p.a
    public synchronized void a(p<T> pVar) {
        this.f7358b = true;
        this.f7359c = pVar;
        notifyAll();
    }
}
