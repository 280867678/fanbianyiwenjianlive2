package b.b.a;

import java.io.Closeable;
import java.nio.channels.SelectionKey;
import java.nio.channels.Selector;
import java.util.Set;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public class G implements Closeable {

    /* renamed from: a  reason: collision with root package name */
    public Selector f46a;

    /* renamed from: b  reason: collision with root package name */
    public boolean f47b;
    public Semaphore c = new Semaphore(0);

    public G(Selector selector) {
        this.f46a = selector;
    }

    public Selector a() {
        return this.f46a;
    }

    public void a(long j) {
        try {
            this.c.drainPermits();
            this.f46a.select(j);
        } finally {
            this.c.release(Integer.MAX_VALUE);
        }
    }

    public Set<SelectionKey> b() {
        return this.f46a.keys();
    }

    public int c() {
        return this.f46a.selectNow();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f46a.close();
    }

    public Set<SelectionKey> d() {
        return this.f46a.selectedKeys();
    }

    public void e() {
        boolean z = !this.c.tryAcquire();
        this.f46a.wakeup();
        if (!z) {
            synchronized (this) {
                if (!this.f47b) {
                    this.f47b = true;
                    for (int i = 0; i < 100; i++) {
                        try {
                            try {
                                if (this.c.tryAcquire(10L, TimeUnit.MILLISECONDS)) {
                                    synchronized (this) {
                                        this.f47b = false;
                                    }
                                    return;
                                }
                            } catch (InterruptedException unused) {
                            }
                            this.f46a.wakeup();
                        } catch (Throwable th) {
                            synchronized (this) {
                                this.f47b = false;
                                throw th;
                            }
                        }
                    }
                    synchronized (this) {
                        this.f47b = false;
                    }
                }
            }
        }
    }

    public boolean isOpen() {
        return this.f46a.isOpen();
    }
}
