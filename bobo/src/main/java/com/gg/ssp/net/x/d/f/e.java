package com.gg.ssp.net.x.d.f;

import com.gg.ssp.net.x.a;
import com.gg.ssp.net.x.d.b.g;
import com.gg.ssp.net.x.d.b.i;
import com.gg.ssp.net.x.d.e.h;
import com.gg.ssp.net.x.d.l;
import com.gg.ssp.net.x.d.m;
import java.io.Closeable;
import java.io.InputStream;
import java.lang.reflect.Type;

/* compiled from: UriRequest */
public abstract class e implements Closeable {
    protected final String c;
    protected final m d;
    protected final h<?> e;
    protected l f = null;
    protected i g = null;
    protected g h = null;

    public abstract InputStream a();

    public abstract String a(String str);

    public abstract void c();

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public abstract void close();

    public abstract boolean d();

    public abstract String e();

    public abstract Object g();

    public abstract void h();

    public abstract long i();

    public abstract int j();

    public abstract long l();

    public abstract long m();

    public abstract String n();

    public e(m mVar, Type type) {
        this.d = mVar;
        this.c = a(mVar);
        this.e = com.gg.ssp.net.x.d.e.i.a(type);
        this.e.a(mVar);
    }

    /* access modifiers changed from: protected */
    public String a(m mVar) {
        return mVar.h();
    }

    public void a(l lVar) {
        this.f = lVar;
        this.e.a(lVar);
    }

    public void a(i iVar) {
        this.g = iVar;
    }

    public void a(g gVar) {
        this.h = gVar;
    }

    public m o() {
        return this.d;
    }

    public String b() {
        return this.c;
    }

    public Object f() {
        return this.e.c(this);
    }

    public void a_() {
        a.c().b(new f(this));
    }

    public String toString() {
        return b();
    }
}
