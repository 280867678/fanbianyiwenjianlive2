package com.gg.ssp.net.a;

import com.gg.ssp.net.x.a.b.f;
import com.gg.ssp.net.x.a.c;
import com.gg.ssp.net.x.a.d;
import com.gg.ssp.net.x.a.e;
import com.gg.ssp.net.x.a.g;
import java.io.File;
import java.lang.ref.WeakReference;

/* compiled from: DownloadCallback */
public class b implements c, e<File>, g<File> {
    private c a;
    private WeakReference<g> b;
    private d c;
    private boolean d = false;
    private c e;

    public b(g gVar) {
        a(gVar);
    }

    public boolean a(g gVar) {
        if (gVar == null) {
            return false;
        }
        synchronized (b.class) {
            if (this.a != null && e()) {
                return false;
            }
            this.a = gVar.c();
            this.b = new WeakReference<>(gVar);
            return true;
        }
    }

    public void a(d dVar) {
        this.c = dVar;
    }

    public void a(c cVar) {
        this.e = cVar;
    }

    private g d() {
        g gVar;
        WeakReference<g> weakReference = this.b;
        if (!(weakReference == null || (gVar = weakReference.get()) == null)) {
            c c2 = gVar.c();
            c cVar = this.a;
            if (cVar == null || !cVar.equals(c2)) {
                return null;
            }
            return gVar;
        }
        return null;
    }

    @Override // com.gg.ssp.net.x.a.g
    public void a() {
        try {
            this.a.a(e.WAITING);
            this.c.a(this.a);
        } catch (com.gg.ssp.net.x.c.b e2) {
            f.b(e2.getMessage(), e2);
        }
        g d2 = d();
        if (d2 != null) {
            d2.a();
        }
    }

    @Override // com.gg.ssp.net.x.a.g
    public void b() {
        try {
            this.a.a(e.STARTED);
            this.c.a(this.a);
        } catch (com.gg.ssp.net.x.c.b e2) {
            f.b(e2.getMessage(), e2);
        }
        g d2 = d();
        if (d2 != null) {
            d2.b();
        }
    }

    @Override // com.gg.ssp.net.x.a.g
    public void a(long j, long j2, boolean z) {
        if (z) {
            try {
                this.a.a(e.STARTED);
                if (j > 0) {
                    this.a.a(j);
                    this.a.a((int) ((100 * j2) / j));
                }
                this.c.a(this.a);
            } catch (com.gg.ssp.net.x.c.b e2) {
                f.b(e2.getMessage(), e2);
            }
            g d2 = d();
            if (d2 != null) {
                d2.a(j, j2);
            }
        }
    }

    public void a(File file) {
        synchronized (b.class) {
            try {
                this.a.a(e.FINISHED);
                this.c.a(this.a);
            } catch (com.gg.ssp.net.x.c.b e2) {
                f.b(e2.getMessage(), e2);
            }
            g d2 = d();
            if (d2 != null) {
                d2.a(file);
            }
        }
    }

    @Override // com.gg.ssp.net.x.a.e
    public void a(Throwable th) {
        synchronized (b.class) {
            try {
                this.a.a(e.ERROR);
                this.c.a(this.a);
            } catch (com.gg.ssp.net.x.c.b e2) {
                f.b(e2.getMessage(), e2);
            }
            g d2 = d();
            if (d2 != null) {
                d2.a(th);
            }
        }
    }

    @Override // com.gg.ssp.net.x.a.e
    public void a(d dVar) {
        synchronized (b.class) {
            try {
                this.a.a(e.STOPPED);
                this.c.a(this.a);
            } catch (com.gg.ssp.net.x.c.b e2) {
                f.b(e2.getMessage(), e2);
            }
            g d2 = d();
            if (d2 != null) {
                d2.a(dVar);
            }
        }
    }

    @Override // com.gg.ssp.net.x.a.e
    public void c() {
        this.d = false;
    }

    private boolean e() {
        return isCancelled() || this.a.a().a() > e.STARTED.a();
    }

    @Override // com.gg.ssp.net.x.a.c
    public void cancel() {
        this.d = true;
        c cVar = this.e;
        if (cVar != null) {
            cVar.cancel();
        }
    }

    @Override // com.gg.ssp.net.x.a.c
    public boolean isCancelled() {
        return this.d;
    }
}
