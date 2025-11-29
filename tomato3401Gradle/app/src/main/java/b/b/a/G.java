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
    public Selector f58a;

    /* renamed from: b  reason: collision with root package name */
    public boolean f59b;
    public Semaphore c = new Semaphore(0);

    public G(Selector selector) {
        this.f58a = selector;
    }

    public Selector a() {
        return this.f58a;
    }

    public void a(long j) {
        try {
            this.c.drainPermits();
            this.f58a.select(j);
        } finally {
            this.c.release(Integer.MAX_VALUE);
        }
    }

    public Set<SelectionKey> b() {
        return this.f58a.keys();
    }

    public int c() {
        return this.f58a.selectNow();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f58a.close();
    }

    public Set<SelectionKey> d() {
        return this.f58a.selectedKeys();
    }

    public void e() {
        boolean z = !this.c.tryAcquire();
        this.f58a.wakeup();
        if (!z) {
            synchronized (this) {
                if (!this.f59b) {
                    this.f59b = true;
                    for (int i = 0; i < 100; i++) {
                        try {
                            try {
                                if (this.c.tryAcquire(10L, TimeUnit.MILLISECONDS)) {
                                    synchronized (this) {
                                        this.f59b = false;
                                    }
                                    return;
                                }
                            } catch (InterruptedException unused) {
                            }
                            this.f58a.wakeup();
                        } catch (Throwable th) {
                            synchronized (this) {
                                this.f59b = false;
                                throw th;
                            }
                        }
                    }
                    synchronized (this) {
                        this.f59b = false;
                    }
                }
            }
        }
    }

    public boolean isOpen() {
        return this.f58a.isOpen();
    }
}
