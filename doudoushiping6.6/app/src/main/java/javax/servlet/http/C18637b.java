package javax.servlet.http;

import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.UnsupportedEncodingException;
import java.util.ResourceBundle;
import javax.servlet.ServletOutputStream;

/* renamed from: javax.servlet.http.b */
/* loaded from: classes.dex */
class C18637b extends HttpServletResponseWrapper {

    /* renamed from: P */
    private static final ResourceBundle f59406P = ResourceBundle.getBundle("javax.servlet.http.LocalStrings");

    /* renamed from: Q */
    private C18636a f59407Q = new C18636a();

    /* renamed from: R */
    private PrintWriter f59408R;

    /* renamed from: S */
    private boolean f59409S;

    /* renamed from: T */
    private boolean f59410T;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C18637b(HttpServletResponse httpServletResponse) {
        super(httpServletResponse);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: m */
    public void m14896m() {
        if (!this.f59409S) {
            PrintWriter printWriter = this.f59408R;
            if (printWriter != null) {
                printWriter.flush();
            }
            mo4055a(this.f59407Q.m14897b());
        }
    }

    @Override // javax.servlet.ServletResponseWrapper, javax.servlet.ServletResponse
    /* renamed from: a */
    public void mo4055a(int i) {
        super.mo4055a(i);
        this.f59409S = true;
    }

    @Override // javax.servlet.ServletResponseWrapper, javax.servlet.ServletResponse
    /* renamed from: c */
    public ServletOutputStream mo4045c() throws IOException {
        if (this.f59408R == null) {
            this.f59410T = true;
            return this.f59407Q;
        }
        throw new IllegalStateException(f59406P.getString("err.ise.getOutputStream"));
    }

    @Override // javax.servlet.ServletResponseWrapper, javax.servlet.ServletResponse
    /* renamed from: d */
    public PrintWriter mo4044d() throws UnsupportedEncodingException {
        if (!this.f59410T) {
            if (this.f59408R == null) {
                this.f59408R = new PrintWriter(new OutputStreamWriter(this.f59407Q, mo4056a()));
            }
            return this.f59408R;
        }
        throw new IllegalStateException(f59406P.getString("err.ise.getWriter"));
    }
}
