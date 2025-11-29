package com.gg.ssp.video.a;

import com.gg.ssp.video.a.a.b;
import java.net.Socket;
import java.util.concurrent.atomic.AtomicInteger;

/* access modifiers changed from: package-private */
/* compiled from: HttpProxyCacheServerClients */
public final class k {
    private final AtomicInteger a = new AtomicInteger(0);
    private final String b;
    private volatile e c;
    private l d;
    private final c e;
    private boolean f = false;
    private b g;
    private String h = null;

    public k(String str, c cVar) {
        this.b = (String) s.a(str);
        this.e = (c) s.a(cVar);
        if (this.d == null) {
            this.d = new l(str);
        }
    }

    public void a(d dVar, Socket socket) {
        try {
            b();
            this.a.incrementAndGet();
            this.c.a(dVar, socket);
        } catch (Exception e2) {
            e2.printStackTrace();
            if (e2 instanceof w) {
                this.d.a(e2);
            }
        } catch (Throwable th) {
            c();
            throw th;
        }
        c();
    }

    private synchronized void b() {
        if (this.c == null) {
            if (this.h == null) {
                this.c = d();
            } else {
                a(this.h);
            }
        }
        if (this.f) {
            this.c.a();
        }
    }

    private synchronized void c() {
        if (this.a.decrementAndGet() <= 0) {
            this.c.b();
            this.c = null;
        }
    }

    public void a(b bVar) {
        l lVar = this.d;
        if (lVar != null) {
            lVar.a(bVar);
        }
    }

    public void b(b bVar) {
        l lVar = this.d;
        if (lVar != null) {
            lVar.b(bVar);
        }
    }

    public void a() {
        l lVar = this.d;
        if (lVar != null) {
            lVar.a();
        }
        if (this.c != null) {
            this.c.a((b) null);
            this.c.b();
            this.c = null;
        }
        this.a.set(0);
        b bVar = this.g;
        if (bVar != null && this.f && this.h == null) {
            bVar.a.delete();
        }
    }

    private void a(String str) {
        m mVar = new m(this.b, this.e.d);
        this.g = new b(str);
        e eVar = new e(mVar, this.g);
        eVar.a(this.d);
        this.c = eVar;
    }

    private e d() {
        m mVar = new m(this.b, this.e.d);
        this.g = new b(this.e.a(this.b), this.e.c);
        e eVar = new e(mVar, this.g);
        eVar.a(this.d);
        return eVar;
    }
}
