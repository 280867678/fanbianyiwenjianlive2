package p007b.p012b.p013a;

import java.io.Closeable;
import java.nio.channels.SelectionKey;
import java.nio.channels.Selector;
import java.util.Set;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;

/* renamed from: b.b.a.G */
public class C0597G implements Closeable {

    /* renamed from: a */
    public Selector f161a;

    /* renamed from: b */
    public boolean f162b;

    /* renamed from: c */
    public Semaphore f163c = new Semaphore(0);

    public C0597G(Selector selector) {
        this.f161a = selector;
    }

    /* renamed from: a */
    public Selector mo11252a() {
        return this.f161a;
    }

    /* renamed from: a */
    public void mo11253a(long j) {
        try {
            this.f163c.drainPermits();
            this.f161a.select(j);
        } finally {
            this.f163c.release(Integer.MAX_VALUE);
        }
    }

    /* renamed from: b */
    public Set<SelectionKey> mo11254b() {
        return this.f161a.keys();
    }

    /* renamed from: c */
    public int mo11255c() {
        return this.f161a.selectNow();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f161a.close();
    }

    /* renamed from: d */
    public Set<SelectionKey> mo11257d() {
        return this.f161a.selectedKeys();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x001a, code lost:
        r1 = 0;
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:26:0x0036 */
    /* renamed from: e */
    public void mo11258e() {
        boolean z = !this.f163c.tryAcquire();
        this.f161a.wakeup();
        if (!z) {
            synchronized (this) {
                if (!this.f162b) {
                    this.f162b = true;
                } else {
                    return;
                }
            }
        } else {
            return;
        }
        for (int i = 0; i < 100; i++) {
            if (this.f163c.tryAcquire(10, TimeUnit.MILLISECONDS)) {
                synchronized (this) {
                    this.f162b = false;
                }
                return;
            }
            try {
                this.f161a.wakeup();
            } catch (Throwable th) {
                synchronized (this) {
                    this.f162b = false;
                    throw th;
                }
            }
        }
        synchronized (this) {
            this.f162b = false;
        }
    }

    public boolean isOpen() {
        return this.f161a.isOpen();
    }
}
