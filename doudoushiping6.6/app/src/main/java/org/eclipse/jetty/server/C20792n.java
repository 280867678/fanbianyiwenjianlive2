package org.eclipse.jetty.server;

import java.io.IOException;
import java.io.Writer;
import javax.servlet.ServletOutputStream;
import org.eclipse.jetty.http.AbstractC20527a;
import org.eclipse.jetty.p561io.AbstractC20592e;
import org.eclipse.jetty.p561io.C20599j;
import org.eclipse.jetty.p561io.EofException;
import org.eclipse.jetty.util.C20937h;

/* renamed from: org.eclipse.jetty.server.n */
/* loaded from: classes.dex */
public class C20792n extends ServletOutputStream {

    /* renamed from: a */
    private boolean f64667a;

    /* renamed from: b */
    protected final AbstractC20675b f64668b;

    /* renamed from: c */
    protected final AbstractC20527a f64669c;

    /* renamed from: d */
    String f64670d;

    /* renamed from: e */
    Writer f64671e;

    /* renamed from: f */
    char[] f64672f;

    /* renamed from: g */
    C20937h f64673g;

    /* renamed from: h */
    private C20599j f64674h;

    public C20792n(AbstractC20675b bVar) {
        this.f64668b = bVar;
        this.f64669c = (AbstractC20527a) bVar.m5069A();
    }

    /* renamed from: b */
    public int m4253b() {
        return this.f64668b.m5063G();
    }

    /* renamed from: c */
    public boolean m4252c() {
        return this.f64669c.mo5749x() > 0;
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f64667a = true;
    }

    /* renamed from: d */
    public boolean m4251d() {
        return this.f64667a;
    }

    /* renamed from: e */
    public void m4250e() {
        this.f64667a = false;
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() throws IOException {
        this.f64669c.m5801b(m4253b());
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) throws IOException {
        m4254a(new C20599j(bArr, i, i2));
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) throws IOException {
        m4254a(new C20599j(bArr));
    }

    @Override // java.io.OutputStream
    public void write(int i) throws IOException {
        C20599j jVar = this.f64674h;
        if (jVar == null) {
            this.f64674h = new C20599j(1);
        } else {
            jVar.mo5355g();
        }
        this.f64674h.mo5462a((byte) i);
        m4254a(this.f64674h);
    }

    /* renamed from: a */
    private void m4254a(AbstractC20592e eVar) throws IOException {
        if (this.f64667a) {
            throw new IOException("Closed");
        } else if (this.f64669c.m5800c()) {
            while (this.f64669c.mo5652s()) {
                this.f64669c.m5799c(m4253b());
                if (this.f64667a) {
                    throw new IOException("Closed");
                } else if (!this.f64669c.m5800c()) {
                    throw new EofException();
                }
            }
            this.f64669c.mo5659a(eVar, false);
            if (this.f64669c.mo5750u()) {
                flush();
                close();
            } else if (this.f64669c.mo5652s()) {
                this.f64668b.m5049a(false);
            }
            while (eVar.mo5441o() > 0 && this.f64669c.m5800c()) {
                this.f64669c.m5799c(m4253b());
            }
        } else {
            throw new EofException();
        }
    }

    @Override // javax.servlet.ServletOutputStream
    /* renamed from: a */
    public void mo4027a(String str) throws IOException {
        write(str.getBytes());
    }
}
