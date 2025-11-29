package com.gg.ssp.net.x.d.f;

import com.gg.ssp.net.x.a.b.d;
import com.gg.ssp.net.x.d.m;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.lang.reflect.Type;

/* compiled from: LocalFileRequest */
public class c extends e {
    private InputStream a;

    @Override // com.gg.ssp.net.x.d.f.e
    public String a(String str) {
        return null;
    }

    @Override // com.gg.ssp.net.x.d.f.e
    public void a_() {
    }

    @Override // com.gg.ssp.net.x.d.f.e
    public void c() {
    }

    @Override // com.gg.ssp.net.x.d.f.e
    public boolean d() {
        return true;
    }

    @Override // com.gg.ssp.net.x.d.f.e
    public Object g() {
        return null;
    }

    @Override // com.gg.ssp.net.x.d.f.e
    public void h() {
    }

    @Override // com.gg.ssp.net.x.d.f.e
    public long l() {
        return -1;
    }

    @Override // com.gg.ssp.net.x.d.f.e
    public String n() {
        return null;
    }

    public c(m mVar, Type type) {
        super(mVar, type);
    }

    @Override // com.gg.ssp.net.x.d.f.e
    public String e() {
        return this.c;
    }

    @Override // com.gg.ssp.net.x.d.f.e
    public Object f() {
        if (this.e instanceof com.gg.ssp.net.x.d.e.c) {
            return p();
        }
        return this.e.c(this);
    }

    private File p() {
        String str;
        if (this.c.startsWith("file:")) {
            str = this.c.substring(5);
        } else {
            str = this.c;
        }
        return new File(str);
    }

    @Override // com.gg.ssp.net.x.d.f.e
    public InputStream a() {
        if (this.a == null) {
            this.a = new FileInputStream(p());
        }
        return this.a;
    }

    @Override // com.gg.ssp.net.x.d.f.e, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        d.a((Closeable) this.a);
        this.a = null;
    }

    @Override // com.gg.ssp.net.x.d.f.e
    public long i() {
        return p().length();
    }

    @Override // com.gg.ssp.net.x.d.f.e
    public int j() {
        return p().exists() ? 200 : 404;
    }

    @Override // com.gg.ssp.net.x.d.f.e
    public long m() {
        return p().lastModified();
    }
}
