package com.kwai.filedownloader.services;

import com.kwai.filedownloader.d.b;
import com.kwai.filedownloader.e.c;
import com.kwai.filedownloader.kwai.c;

/* loaded from: classes6.dex */
public final class c {

    /* renamed from: a */
    private final a f3951a;

    /* loaded from: classes6.dex */
    public static class a {

        /* renamed from: a */
        c.AbstractC0332c f3952a;

        /* renamed from: b */
        Integer f3953b;
        c.e c;
        c.b d;
        c.a e;
        c.d f;

        public final a a(int i) {
            this.f3953b = Integer.MAX_VALUE;
            return this;
        }

        public final a a(c.b bVar) {
            this.d = bVar;
            return this;
        }

        public final String toString() {
            return com.kwai.filedownloader.e.f.a("component: database[%s], maxNetworkCount[%s], outputStream[%s], connection[%s], connectionCountAdapter[%s]", this.f3952a, this.f3953b, this.c, this.d, this.e);
        }
    }

    public c() {
        this.f3951a = null;
    }

    public c(a aVar) {
        this.f3951a = aVar;
    }

    private static c.d g() {
        return new b();
    }

    private static int h() {
        return com.kwai.filedownloader.e.e.a().e;
    }

    private static com.kwai.filedownloader.a.a i() {
        return new com.kwai.filedownloader.a.c();
    }

    private static c.e j() {
        return new b.a();
    }

    private static c.b k() {
        return new c.b();
    }

    private static c.a l() {
        return new com.kwai.filedownloader.kwai.a();
    }

    public final int a() {
        Integer num;
        a aVar = this.f3951a;
        if (aVar != null && (num = aVar.f3953b) != null) {
            if (com.kwai.filedownloader.e.d.f3885a) {
                com.kwai.filedownloader.e.d.c(this, "initial FileDownloader manager with the customize maxNetworkThreadCount: %d", num);
            }
            return com.kwai.filedownloader.e.e.a(num.intValue());
        }
        return h();
    }

    public final com.kwai.filedownloader.a.a b() {
        a aVar = this.f3951a;
        if (aVar == null || aVar.f3952a == null) {
            return i();
        }
        com.kwai.filedownloader.a.a a2 = this.f3951a.f3952a.a();
        if (a2 == null) {
            return i();
        }
        if (com.kwai.filedownloader.e.d.f3885a) {
            com.kwai.filedownloader.e.d.c(this, "initial FileDownloader manager with the customize database: %s", a2);
        }
        return a2;
    }

    public final c.e c() {
        c.e eVar;
        a aVar = this.f3951a;
        if (aVar != null && (eVar = aVar.c) != null) {
            if (com.kwai.filedownloader.e.d.f3885a) {
                com.kwai.filedownloader.e.d.c(this, "initial FileDownloader manager with the customize output stream: %s", eVar);
            }
            return eVar;
        }
        return j();
    }

    public final c.b d() {
        c.b bVar;
        a aVar = this.f3951a;
        if (aVar != null && (bVar = aVar.d) != null) {
            if (com.kwai.filedownloader.e.d.f3885a) {
                com.kwai.filedownloader.e.d.c(this, "initial FileDownloader manager with the customize connection creator: %s", bVar);
            }
            return bVar;
        }
        return k();
    }

    public final c.a e() {
        c.a aVar;
        a aVar2 = this.f3951a;
        if (aVar2 != null && (aVar = aVar2.e) != null) {
            if (com.kwai.filedownloader.e.d.f3885a) {
                com.kwai.filedownloader.e.d.c(this, "initial FileDownloader manager with the customize connection count adapter: %s", aVar);
            }
            return aVar;
        }
        return l();
    }

    public final c.d f() {
        c.d dVar;
        a aVar = this.f3951a;
        if (aVar != null && (dVar = aVar.f) != null) {
            if (com.kwai.filedownloader.e.d.f3885a) {
                com.kwai.filedownloader.e.d.c(this, "initial FileDownloader manager with the customize id generator: %s", dVar);
            }
            return dVar;
        }
        return g();
    }
}
