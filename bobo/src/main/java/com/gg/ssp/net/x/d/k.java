package com.gg.ssp.net.x.d;

import com.gg.ssp.net.x.c.d;
import com.gg.ssp.net.x.d.b.f;
import java.io.File;

/* compiled from: HttpTask */
final class k {
    Object a;
    Throwable b;
    final /* synthetic */ h c;

    /* synthetic */ k(h hVar, i iVar) {
        this(hVar);
    }

    private k(h hVar) {
        this.c = hVar;
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(6:11|12|94|91|6|7) */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x002e, code lost:
        r0 = true;
     */
    /* JADX WARNING: Missing exception handler attribute for start block: B:6:0x0010 */
    /* JADX WARNING: Removed duplicated region for block: B:6:0x0010 A[LOOP:0: B:6:0x0010->B:91:0x0010, LOOP_START, SYNTHETIC] */
    public void a() {
        d dVar;
        int a2;
        f C;
        boolean z = false;
        try {
            if (File.class == this.c.d) {
                synchronized (h.o) {
                    while (h.o.get() >= 10 && !this.c.isCancelled()) {
                        h.o.wait(10);
                    }
                }
                h.o.incrementAndGet();
            }
            if (z || this.c.isCancelled()) {
                StringBuilder sb = new StringBuilder();
                sb.append("cancelled before request");
                sb.append(z ? "(interrupted)" : "");
                throw new com.gg.ssp.net.x.a.d(sb.toString());
            }
            try {
                this.c.c.a(this.c.m);
                this.a = this.c.c.f();
            } catch (Throwable th) {
                this.b = th;
            }
            if (this.b != null) {
                throw this.b;
            } else if (File.class == this.c.d) {
                synchronized (h.o) {
                    h.o.decrementAndGet();
                    h.o.notifyAll();
                }
                return;
            } else {
                return;
            }
        } catch (Throwable unused) {
            this.b = th;
        }
        if (File.class == this.c.d) {
            synchronized (h.o) {
                h.o.decrementAndGet();
                h.o.notifyAll();
            }
        }
    }
}
