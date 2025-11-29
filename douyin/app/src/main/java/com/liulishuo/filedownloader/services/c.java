package com.liulishuo.filedownloader.services;

import com.liulishuo.filedownloader.h0.c;
import com.liulishuo.filedownloader.m0.b;
import com.liulishuo.filedownloader.n0.d;
import com.liulishuo.filedownloader.n0.e;
import com.liulishuo.filedownloader.n0.f;
import com.liulishuo.filedownloader.n0.h;
import com.liulishuo.filedownloader.services.i;

/* compiled from: DownloadMgrInitialParams.java */
/* loaded from: classes2.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    private final a f7993a;

    /* compiled from: DownloadMgrInitialParams.java */
    /* loaded from: classes2.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        d.c f7994a;

        /* renamed from: b  reason: collision with root package name */
        Integer f7995b;

        /* renamed from: c  reason: collision with root package name */
        d.e f7996c;

        /* renamed from: d  reason: collision with root package name */
        d.b f7997d;
        d.a e;
        d.AbstractC0269d f;
        i g;

        public a a(d.AbstractC0269d dVar) {
            this.f = dVar;
            return this;
        }

        public void a() {
        }

        public String toString() {
            return h.a("component: database[%s], maxNetworkCount[%s], outputStream[%s], connection[%s], connectionCountAdapter[%s]", this.f7994a, this.f7995b, this.f7996c, this.f7997d, this.e);
        }

        public a a(d.a aVar) {
            this.e = aVar;
            return this;
        }

        public a a(d.c cVar) {
            this.f7994a = cVar;
            return this;
        }

        public a a(int i) {
            if (i > 0) {
                this.f7995b = Integer.valueOf(i);
            }
            return this;
        }

        public a a(d.e eVar) {
            this.f7996c = eVar;
            d.e eVar2 = this.f7996c;
            if (eVar2 == null || eVar2.a() || f.a().f) {
                return this;
            }
            throw new IllegalArgumentException("Since the provided FileDownloadOutputStream does not support the seek function, if FileDownloader pre-allocates file size at the beginning of the download, it will can not be resumed from the breakpoint. If you need to ensure that the resumption is available, please add and set the value of 'file.non-pre-allocation' field to 'true' in the 'filedownloader.properties' file which is in your application assets folder manually for resolving this problem.");
        }

        public a a(d.b bVar) {
            this.f7997d = bVar;
            return this;
        }

        public a a(i iVar) {
            this.g = iVar;
            return this;
        }
    }

    public c() {
        this.f7993a = null;
    }

    private d.a h() {
        return new com.liulishuo.filedownloader.h0.a();
    }

    private d.b i() {
        return new c.b();
    }

    private com.liulishuo.filedownloader.i0.a j() {
        return new com.liulishuo.filedownloader.i0.c();
    }

    private i k() {
        return new i.b().a(true).a();
    }

    private d.AbstractC0269d l() {
        return new b();
    }

    private d.e m() {
        return new b.a();
    }

    private int n() {
        return f.a().e;
    }

    public d.a a() {
        a aVar = this.f7993a;
        if (aVar == null) {
            return h();
        }
        d.a aVar2 = aVar.e;
        if (aVar2 == null) {
            return h();
        }
        if (e.f7971a) {
            e.a(this, "initial FileDownloader manager with the customize connection count adapter: %s", aVar2);
        }
        return aVar2;
    }

    public d.b b() {
        a aVar = this.f7993a;
        if (aVar == null) {
            return i();
        }
        d.b bVar = aVar.f7997d;
        if (bVar == null) {
            return i();
        }
        if (e.f7971a) {
            e.a(this, "initial FileDownloader manager with the customize connection creator: %s", bVar);
        }
        return bVar;
    }

    public com.liulishuo.filedownloader.i0.a c() {
        d.c cVar;
        a aVar = this.f7993a;
        if (aVar == null || (cVar = aVar.f7994a) == null) {
            return j();
        }
        com.liulishuo.filedownloader.i0.a a2 = cVar.a();
        if (a2 == null) {
            return j();
        }
        if (e.f7971a) {
            e.a(this, "initial FileDownloader manager with the customize database: %s", a2);
        }
        return a2;
    }

    public i d() {
        a aVar = this.f7993a;
        if (aVar == null) {
            return k();
        }
        i iVar = aVar.g;
        if (iVar == null) {
            return k();
        }
        if (e.f7971a) {
            e.a(this, "initial FileDownloader manager with the customize foreground service config: %s", iVar);
        }
        return iVar;
    }

    public d.AbstractC0269d e() {
        a aVar = this.f7993a;
        if (aVar == null) {
            return l();
        }
        d.AbstractC0269d dVar = aVar.f;
        if (dVar == null) {
            return l();
        }
        if (e.f7971a) {
            e.a(this, "initial FileDownloader manager with the customize id generator: %s", dVar);
        }
        return dVar;
    }

    public d.e f() {
        a aVar = this.f7993a;
        if (aVar == null) {
            return m();
        }
        d.e eVar = aVar.f7996c;
        if (eVar == null) {
            return m();
        }
        if (e.f7971a) {
            e.a(this, "initial FileDownloader manager with the customize output stream: %s", eVar);
        }
        return eVar;
    }

    public int g() {
        a aVar = this.f7993a;
        if (aVar == null) {
            return n();
        }
        Integer num = aVar.f7995b;
        if (num == null) {
            return n();
        }
        if (e.f7971a) {
            e.a(this, "initial FileDownloader manager with the customize maxNetworkThreadCount: %d", num);
        }
        return f.a(num.intValue());
    }

    public c(a aVar) {
        this.f7993a = aVar;
    }
}
