package org.eclipse.jetty.p561io.bio;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.SocketTimeoutException;
import org.eclipse.jetty.p561io.AbstractC20592e;
import org.eclipse.jetty.p561io.AbstractC20604n;

/* renamed from: org.eclipse.jetty.io.bio.b */
/* loaded from: classes.dex */
public class C20588b implements AbstractC20604n {

    /* renamed from: d */
    InputStream f63957d;

    /* renamed from: e */
    OutputStream f63958e;

    /* renamed from: f */
    int f63959f;

    /* renamed from: g */
    boolean f63960g;

    /* renamed from: h */
    boolean f63961h;

    @Override // org.eclipse.jetty.p561io.AbstractC20604n
    /* renamed from: a */
    public boolean mo5392a(long j) throws IOException {
        return true;
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20604n
    /* renamed from: b */
    public boolean mo5391b(long j) throws IOException {
        return true;
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20604n
    /* renamed from: m */
    public String mo5388m() {
        return null;
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20604n
    /* renamed from: n */
    public String mo5387n() {
        return null;
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20604n
    /* renamed from: o */
    public int mo5386o() {
        return 0;
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20604n
    /* renamed from: p */
    public String mo5385p() {
        return null;
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20604n
    /* renamed from: q */
    public String mo5384q() {
        return null;
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20604n
    /* renamed from: r */
    public int mo5383r() {
        return 0;
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20604n
    /* renamed from: s */
    public boolean mo5382s() {
        return true;
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20604n
    /* renamed from: u */
    public Object mo5380u() {
        return null;
    }

    public C20588b(InputStream inputStream, OutputStream outputStream) {
        this.f63957d = inputStream;
        this.f63958e = outputStream;
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20604n
    /* renamed from: t */
    public boolean mo5381t() {
        return this.f63957d != null;
    }

    /* renamed from: h */
    public final boolean m5480h() {
        return !mo5381t();
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20604n
    /* renamed from: c */
    public void mo4646c() throws IOException {
        OutputStream outputStream;
        this.f63961h = true;
        if (this.f63960g && (outputStream = this.f63958e) != null) {
            outputStream.close();
        }
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20604n
    /* renamed from: i */
    public boolean mo5389i() {
        return this.f63960g;
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20604n
    /* renamed from: g */
    public void mo4645g() throws IOException {
        InputStream inputStream;
        this.f63960g = true;
        if (this.f63961h && (inputStream = this.f63957d) != null) {
            inputStream.close();
        }
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20604n
    /* renamed from: f */
    public boolean mo5390f() {
        return this.f63961h;
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20604n
    /* renamed from: j */
    public void mo4644j() throws IOException {
        InputStream inputStream = this.f63957d;
        if (inputStream != null) {
            inputStream.close();
        }
        this.f63957d = null;
        OutputStream outputStream = this.f63958e;
        if (outputStream != null) {
            outputStream.close();
        }
        this.f63958e = null;
    }

    /* renamed from: e */
    protected void mo5481e() throws IOException {
        InputStream inputStream = this.f63957d;
        if (inputStream != null) {
            inputStream.close();
        }
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20604n
    /* renamed from: a */
    public int mo4648a(AbstractC20592e eVar) throws IOException {
        if (this.f63960g) {
            return -1;
        }
        if (this.f63957d == null) {
            return 0;
        }
        int x = eVar.mo5403x();
        if (x > 0) {
            try {
                int a = eVar.mo5407a(this.f63957d, x);
                if (a < 0) {
                    mo4645g();
                }
                return a;
            } catch (SocketTimeoutException unused) {
                mo5481e();
                return -1;
            }
        } else if (eVar.mo5443k()) {
            return 0;
        } else {
            throw new IOException("FULL");
        }
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20604n
    /* renamed from: b */
    public int mo4953b(AbstractC20592e eVar) throws IOException {
        if (this.f63961h) {
            return -1;
        }
        if (this.f63958e == null) {
            return 0;
        }
        int o = eVar.mo5441o();
        if (o > 0) {
            eVar.mo5406a(this.f63958e);
        }
        if (!eVar.mo5442l()) {
            eVar.mo5355g();
        }
        return o;
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20604n
    /* renamed from: a */
    public int mo4954a(AbstractC20592e eVar, AbstractC20592e eVar2, AbstractC20592e eVar3) throws IOException {
        int i;
        int o;
        int o2;
        if (eVar == null || (o2 = eVar.mo5441o()) <= 0) {
            i = 0;
        } else {
            i = mo4953b(eVar);
            if (i < o2) {
                return i;
            }
        }
        if (eVar2 != null && (o = eVar2.mo5441o()) > 0) {
            int b = mo4953b(eVar2);
            if (b < 0) {
                return i > 0 ? i : b;
            }
            i += b;
            if (b < o) {
                return i;
            }
        }
        if (eVar3 == null || eVar3.mo5441o() <= 0) {
            return i;
        }
        int b2 = mo4953b(eVar3);
        return b2 < 0 ? i > 0 ? i : b2 : i + b2;
    }

    /* renamed from: k */
    public InputStream m5479k() {
        return this.f63957d;
    }

    /* renamed from: a */
    public void m5483a(InputStream inputStream) {
        this.f63957d = inputStream;
    }

    /* renamed from: l */
    public OutputStream m5478l() {
        return this.f63958e;
    }

    /* renamed from: a */
    public void m5482a(OutputStream outputStream) {
        this.f63958e = outputStream;
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20604n
    /* renamed from: v */
    public void mo5379v() throws IOException {
        OutputStream outputStream = this.f63958e;
        if (outputStream != null) {
            outputStream.flush();
        }
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20604n
    /* renamed from: w */
    public int mo5378w() {
        return this.f63959f;
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20604n
    /* renamed from: a */
    public void mo5393a(int i) throws IOException {
        this.f63959f = i;
    }
}
