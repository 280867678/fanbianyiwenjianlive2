package org.eclipse.jetty.http.p559a;

import com.alipay.sdk.p084f.AbstractC2772e;
import com.alipay.sdk.util.C2794j;
import com.amazonaws.mobileconnectors.p091s3.transferutility.TransferTable;
import java.io.IOException;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.UnsupportedEncodingException;
import java.util.Set;
import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpServletResponseWrapper;
import org.eclipse.jetty.util.C20975u;

/* renamed from: org.eclipse.jetty.http.a.b */
/* loaded from: classes.dex */
public abstract class AbstractC20529b extends HttpServletResponseWrapper {

    /* renamed from: P */
    public static final int f63323P = 8192;

    /* renamed from: Q */
    public static final int f63324Q = 256;

    /* renamed from: R */
    protected HttpServletRequest f63325R;

    /* renamed from: S */
    private Set<String> f63326S;

    /* renamed from: V */
    private PrintWriter f63329V;

    /* renamed from: W */
    private AbstractC20528a f63330W;

    /* renamed from: X */
    private String f63331X;

    /* renamed from: Z */
    private boolean f63333Z;

    /* renamed from: T */
    private int f63327T = 8192;

    /* renamed from: U */
    private int f63328U = 256;

    /* renamed from: Y */
    private long f63332Y = -1;

    /* renamed from: a */
    protected abstract AbstractC20528a mo4374a(HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse) throws IOException;

    public AbstractC20529b(HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse) {
        super(httpServletResponse);
        this.f63325R = httpServletRequest;
    }

    /* renamed from: m */
    public long m5776m() {
        return this.f63332Y;
    }

    @Override // javax.servlet.ServletResponseWrapper, javax.servlet.ServletResponse
    /* renamed from: e */
    public int mo4043e() {
        return this.f63327T;
    }

    /* renamed from: n */
    public int m5775n() {
        return this.f63328U;
    }

    /* renamed from: o */
    public String m5774o() {
        return this.f63331X;
    }

    /* renamed from: p */
    public HttpServletRequest m5773p() {
        return this.f63325R;
    }

    /* renamed from: a */
    public void m5778a(Set<String> set) {
        this.f63326S = set;
    }

    @Override // javax.servlet.ServletResponseWrapper, javax.servlet.ServletResponse
    /* renamed from: b */
    public void mo4047b(int i) {
        this.f63327T = i;
        AbstractC20528a aVar = this.f63330W;
        if (aVar != null) {
            aVar.m5786c(i);
        }
    }

    /* renamed from: e */
    public void m5777e(int i) {
        this.f63328U = i;
    }

    @Override // javax.servlet.ServletResponseWrapper, javax.servlet.ServletResponse
    /* renamed from: b */
    public void mo4046b(String str) {
        int indexOf;
        super.mo4046b(str);
        if (!this.f63333Z) {
            if (str != null && (indexOf = str.indexOf(C2794j.f5764b)) > 0) {
                str = str.substring(0, indexOf);
            }
            AbstractC20528a aVar = this.f63330W;
            if (aVar == null || aVar.m5781f() == null) {
                if (this.f63326S != null || str == null || !str.contains("gzip")) {
                    Set<String> set = this.f63326S;
                    if (set == null) {
                        return;
                    }
                    if (str != null && set.contains(C20975u.m2973a(str))) {
                        return;
                    }
                }
                m5772q();
            }
        }
    }

    @Override // javax.servlet.http.HttpServletResponseWrapper, javax.servlet.http.HttpServletResponse
    /* renamed from: b */
    public void mo3958b(int i, String str) {
        super.mo3958b(i, str);
        if (i < 200 || i == 204 || i == 205 || i >= 300) {
            m5772q();
        }
    }

    @Override // javax.servlet.http.HttpServletResponseWrapper, javax.servlet.http.HttpServletResponse
    /* renamed from: d */
    public void mo3952d(int i) {
        super.mo3952d(i);
        if (i < 200 || i == 204 || i == 205 || i >= 300) {
            m5772q();
        }
    }

    @Override // javax.servlet.ServletResponseWrapper, javax.servlet.ServletResponse
    /* renamed from: a */
    public void mo4055a(int i) {
        if (this.f63333Z) {
            super.mo4055a(i);
        } else {
            m5779a(i);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void m5779a(long j) {
        this.f63332Y = j;
        AbstractC20528a aVar = this.f63330W;
        if (aVar != null) {
            aVar.m5787c();
        } else if (this.f63333Z && this.f63332Y >= 0) {
            HttpServletResponse httpServletResponse = (HttpServletResponse) m14950k();
            long j2 = this.f63332Y;
            if (j2 < 2147483647L) {
                httpServletResponse.mo4055a((int) j2);
            } else {
                httpServletResponse.mo3960a("Content-Length", Long.toString(j2));
            }
        }
    }

    @Override // javax.servlet.http.HttpServletResponseWrapper, javax.servlet.http.HttpServletResponse
    /* renamed from: b */
    public void mo3955b(String str, String str2) {
        if ("content-length".equalsIgnoreCase(str)) {
            this.f63332Y = Long.parseLong(str2);
            AbstractC20528a aVar = this.f63330W;
            if (aVar != null) {
                aVar.m5787c();
            }
        } else if (AbstractC2772e.f5647d.equalsIgnoreCase(str)) {
            mo4046b(str2);
        } else if ("content-encoding".equalsIgnoreCase(str)) {
            super.mo3955b(str, str2);
            if (!mo4040h()) {
                m5772q();
            }
        } else if (TransferTable.f7672p.equalsIgnoreCase(str)) {
            this.f63331X = str2;
        } else {
            super.mo3955b(str, str2);
        }
    }

    @Override // javax.servlet.ServletResponseWrapper, javax.servlet.ServletResponse
    /* renamed from: f */
    public void mo4042f() throws IOException {
        PrintWriter printWriter = this.f63329V;
        if (printWriter != null) {
            printWriter.flush();
        }
        AbstractC20528a aVar = this.f63330W;
        if (aVar != null) {
            aVar.flush();
        } else {
            m14950k().mo4042f();
        }
    }

    @Override // javax.servlet.ServletResponseWrapper, javax.servlet.ServletResponse
    /* renamed from: i */
    public void mo4039i() {
        super.mo4039i();
        AbstractC20528a aVar = this.f63330W;
        if (aVar != null) {
            aVar.m5789b();
        }
        this.f63329V = null;
        this.f63330W = null;
        this.f63333Z = false;
        this.f63332Y = -1L;
    }

    @Override // javax.servlet.ServletResponseWrapper, javax.servlet.ServletResponse
    /* renamed from: g */
    public void mo4041g() {
        super.mo4041g();
        AbstractC20528a aVar = this.f63330W;
        if (aVar != null) {
            aVar.m5789b();
        }
        this.f63329V = null;
        this.f63330W = null;
    }

    @Override // javax.servlet.http.HttpServletResponseWrapper, javax.servlet.http.HttpServletResponse
    /* renamed from: a */
    public void mo3963a(int i, String str) throws IOException {
        mo4041g();
        super.mo3963a(i, str);
    }

    @Override // javax.servlet.http.HttpServletResponseWrapper, javax.servlet.http.HttpServletResponse
    /* renamed from: c */
    public void mo3954c(int i) throws IOException {
        mo4041g();
        super.mo3954c(i);
    }

    @Override // javax.servlet.http.HttpServletResponseWrapper, javax.servlet.http.HttpServletResponse
    /* renamed from: h */
    public void mo3947h(String str) throws IOException {
        mo4041g();
        super.mo3947h(str);
    }

    /* renamed from: q */
    public void m5772q() {
        if (!this.f63333Z) {
            m5770s();
        }
        this.f63333Z = true;
        AbstractC20528a aVar = this.f63330W;
        if (aVar != null) {
            try {
                aVar.m5785c(false);
            } catch (IOException e) {
                throw new IllegalStateException(e);
            }
        }
    }

    /* renamed from: r */
    public void m5771r() throws IOException {
        if (this.f63329V != null && !this.f63330W.m5780g()) {
            this.f63329V.flush();
        }
        AbstractC20528a aVar = this.f63330W;
        if (aVar != null) {
            aVar.m5784d();
        } else {
            m5770s();
        }
    }

    /* renamed from: s */
    private void m5770s() {
        if (!mo4040h()) {
            long j = this.f63332Y;
            if (j >= 0) {
                if (j < 2147483647L) {
                    super.mo4055a((int) j);
                } else {
                    super.mo3960a("Content-Length", Long.toString(j));
                }
            }
            String str = this.f63331X;
            if (str != null) {
                super.mo3960a("ETag", str);
            }
        }
    }

    @Override // javax.servlet.http.HttpServletResponseWrapper, javax.servlet.http.HttpServletResponse
    /* renamed from: a */
    public void mo3960a(String str, String str2) {
        if (this.f63333Z) {
            super.mo3960a(str, str2);
        } else if ("content-length".equalsIgnoreCase(str)) {
            m5779a(Long.parseLong(str2));
        } else if (AbstractC2772e.f5647d.equalsIgnoreCase(str)) {
            mo4046b(str2);
        } else if ("content-encoding".equalsIgnoreCase(str)) {
            super.mo3960a(str, str2);
            if (!mo4040h()) {
                m5772q();
            }
        } else if (TransferTable.f7672p.equalsIgnoreCase(str)) {
            this.f63331X = str2;
        } else {
            super.mo3960a(str, str2);
        }
    }

    @Override // javax.servlet.http.HttpServletResponseWrapper, javax.servlet.http.HttpServletResponse
    /* renamed from: c */
    public boolean mo3953c(String str) {
        if (this.f63333Z || !TransferTable.f7672p.equalsIgnoreCase(str) || this.f63331X == null) {
            return super.mo3953c(str);
        }
        return true;
    }

    @Override // javax.servlet.ServletResponseWrapper, javax.servlet.ServletResponse
    /* renamed from: c */
    public ServletOutputStream mo4045c() throws IOException {
        if (this.f63330W == null) {
            if (m14950k().mo4040h() || this.f63333Z) {
                return m14950k().mo4045c();
            }
            this.f63330W = mo4374a(this.f63325R, (HttpServletResponse) m14950k());
        } else if (this.f63329V != null) {
            throw new IllegalStateException("getWriter() called");
        }
        return this.f63330W;
    }

    @Override // javax.servlet.ServletResponseWrapper, javax.servlet.ServletResponse
    /* renamed from: d */
    public PrintWriter mo4044d() throws IOException {
        if (this.f63329V == null) {
            if (this.f63330W != null) {
                throw new IllegalStateException("getOutputStream() called");
            } else if (m14950k().mo4040h() || this.f63333Z) {
                return m14950k().mo4044d();
            } else {
                this.f63330W = mo4374a(this.f63325R, (HttpServletResponse) m14950k());
                this.f63329V = mo4375a(this.f63330W, mo4056a());
            }
        }
        return this.f63329V;
    }

    @Override // javax.servlet.http.HttpServletResponseWrapper, javax.servlet.http.HttpServletResponse
    /* renamed from: a */
    public void mo3962a(String str, int i) {
        if ("content-length".equalsIgnoreCase(str)) {
            this.f63332Y = i;
            AbstractC20528a aVar = this.f63330W;
            if (aVar != null) {
                aVar.m5787c();
                return;
            }
            return;
        }
        super.mo3962a(str, i);
    }

    /* renamed from: a */
    protected PrintWriter mo4375a(OutputStream outputStream, String str) throws UnsupportedEncodingException {
        return str == null ? new PrintWriter(outputStream) : new PrintWriter(new OutputStreamWriter(outputStream, str));
    }
}
