package org.eclipse.jetty.http.p559a;

import java.io.IOException;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.UnsupportedEncodingException;
import java.util.zip.DeflaterOutputStream;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import kotlin.text.C19749ac;
import org.eclipse.jetty.http.C20552k;
import org.eclipse.jetty.util.C20937h;

/* renamed from: org.eclipse.jetty.http.a.a */
/* loaded from: classes.dex */
public abstract class AbstractC20528a extends ServletOutputStream {

    /* renamed from: a */
    protected final String f63314a;

    /* renamed from: b */
    protected final AbstractC20529b f63315b;

    /* renamed from: c */
    protected final HttpServletResponse f63316c;

    /* renamed from: d */
    protected OutputStream f63317d;

    /* renamed from: e */
    protected C20937h f63318e;

    /* renamed from: f */
    protected DeflaterOutputStream f63319f;

    /* renamed from: g */
    protected boolean f63320g;

    /* renamed from: h */
    protected boolean f63321h;

    /* renamed from: i */
    private final String f63322i;

    /* renamed from: h */
    protected abstract DeflaterOutputStream mo4373h() throws IOException;

    public AbstractC20528a(String str, HttpServletRequest httpServletRequest, AbstractC20529b bVar, String str2) throws IOException {
        this.f63322i = str;
        this.f63315b = bVar;
        this.f63316c = (HttpServletResponse) bVar.m14950k();
        this.f63314a = str2;
        if (this.f63315b.m5775n() == 0) {
            m5782e();
        }
    }

    /* renamed from: b */
    public void m5789b() {
        if (this.f63316c.mo4040h() || this.f63319f != null) {
            throw new IllegalStateException("Committed");
        }
        this.f63320g = false;
        this.f63317d = null;
        this.f63318e = null;
        this.f63321h = false;
    }

    /* renamed from: c */
    public void m5786c(int i) {
        C20937h hVar = this.f63318e;
        if (hVar != null && hVar.m3187a().length < i) {
            C20937h hVar2 = new C20937h(i);
            hVar2.write(this.f63318e.m3187a(), 0, this.f63318e.size());
            this.f63318e = hVar2;
        }
    }

    /* renamed from: c */
    public void m5787c() {
        if (this.f63321h) {
            long m = this.f63315b.m5776m();
            if (m < 0) {
                return;
            }
            if (m < 2147483647L) {
                this.f63316c.mo4055a((int) m);
            } else {
                this.f63316c.mo3960a("Content-Length", Long.toString(m));
            }
        }
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() throws IOException {
        if (this.f63317d == null || this.f63318e != null) {
            long m = this.f63315b.m5776m();
            if (m <= 0 || m >= this.f63315b.m5775n()) {
                m5782e();
            } else {
                m5785c(false);
            }
        }
        this.f63317d.flush();
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (!this.f63320g) {
            if (this.f63315b.m5773p().mo3907a(RequestDispatcher.f59331f) != null) {
                flush();
                return;
            }
            if (this.f63318e != null) {
                long m = this.f63315b.m5776m();
                if (m < 0) {
                    m = this.f63318e.m3185b();
                    this.f63315b.m5779a(m);
                }
                if (m < this.f63315b.m5775n()) {
                    m5785c(false);
                } else {
                    m5782e();
                }
            } else if (this.f63317d == null) {
                m5785c(false);
            }
            DeflaterOutputStream deflaterOutputStream = this.f63319f;
            if (deflaterOutputStream != null) {
                deflaterOutputStream.close();
            } else {
                this.f63317d.close();
            }
            this.f63320g = true;
        }
    }

    /* renamed from: d */
    public void m5784d() throws IOException {
        if (!this.f63320g) {
            if (this.f63317d == null || this.f63318e != null) {
                long m = this.f63315b.m5776m();
                if (m < 0 || m >= this.f63315b.m5775n()) {
                    m5782e();
                } else {
                    m5785c(false);
                }
            }
            DeflaterOutputStream deflaterOutputStream = this.f63319f;
            if (deflaterOutputStream != null && !this.f63320g) {
                this.f63320g = true;
                deflaterOutputStream.close();
            }
        }
    }

    @Override // java.io.OutputStream
    public void write(int i) throws IOException {
        m5783d(1);
        this.f63317d.write(i);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) throws IOException {
        m5783d(bArr.length);
        this.f63317d.write(bArr);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) throws IOException {
        m5783d(i2);
        this.f63317d.write(bArr, i, i2);
    }

    /* renamed from: e */
    public void m5782e() throws IOException {
        if (this.f63319f != null) {
            return;
        }
        if (!this.f63316c.mo4040h()) {
            String str = this.f63322i;
            if (str != null) {
                m5788b("Content-Encoding", str);
                if (this.f63316c.mo3953c("Content-Encoding")) {
                    m5790a(C20552k.f63508ad, this.f63314a);
                    DeflaterOutputStream h = mo4373h();
                    this.f63319f = h;
                    this.f63317d = h;
                    OutputStream outputStream = this.f63317d;
                    if (outputStream != null) {
                        C20937h hVar = this.f63318e;
                        if (hVar != null) {
                            outputStream.write(hVar.m3187a(), 0, this.f63318e.m3185b());
                            this.f63318e = null;
                        }
                        String o = this.f63315b.m5774o();
                        if (o != null) {
                            m5788b("ETag", o.substring(0, o.length() - 1) + '-' + this.f63322i + C19749ac.f60351a);
                            return;
                        }
                        return;
                    }
                }
            }
            m5785c(true);
            return;
        }
        throw new IllegalStateException();
    }

    /* renamed from: c */
    public void m5785c(boolean z) throws IOException {
        if (this.f63319f != null) {
            throw new IllegalStateException("Compressed output stream is already assigned.");
        } else if (this.f63317d == null || this.f63318e != null) {
            if (z) {
                m5790a(C20552k.f63508ad, this.f63314a);
            }
            if (this.f63315b.m5774o() != null) {
                m5788b("ETag", this.f63315b.m5774o());
            }
            this.f63321h = true;
            this.f63317d = this.f63316c.mo4045c();
            m5787c();
            C20937h hVar = this.f63318e;
            if (hVar != null) {
                this.f63317d.write(hVar.m3187a(), 0, this.f63318e.m3185b());
            }
            this.f63318e = null;
        }
    }

    /* renamed from: d */
    private void m5783d(int i) throws IOException {
        if (this.f63320g) {
            throw new IOException("CLOSED");
        } else if (this.f63317d != null) {
            C20937h hVar = this.f63318e;
            if (hVar != null && i >= hVar.m3187a().length - this.f63318e.m3185b()) {
                long m = this.f63315b.m5776m();
                if (m < 0 || m >= this.f63315b.m5775n()) {
                    m5782e();
                } else {
                    m5785c(false);
                }
            }
        } else if (i > this.f63315b.mo4043e()) {
            long m2 = this.f63315b.m5776m();
            if (m2 < 0 || m2 >= this.f63315b.m5775n()) {
                m5782e();
            } else {
                m5785c(false);
            }
        } else {
            C20937h hVar2 = new C20937h(this.f63315b.mo4043e());
            this.f63318e = hVar2;
            this.f63317d = hVar2;
        }
    }

    /* renamed from: f */
    public OutputStream m5781f() {
        return this.f63317d;
    }

    /* renamed from: g */
    public boolean m5780g() {
        return this.f63320g;
    }

    /* renamed from: a */
    protected PrintWriter m5791a(OutputStream outputStream, String str) throws UnsupportedEncodingException {
        return str == null ? new PrintWriter(outputStream) : new PrintWriter(new OutputStreamWriter(outputStream, str));
    }

    /* renamed from: a */
    protected void m5790a(String str, String str2) {
        this.f63316c.mo3955b(str, str2);
    }

    /* renamed from: b */
    protected void m5788b(String str, String str2) {
        this.f63316c.mo3960a(str, str2);
    }
}
