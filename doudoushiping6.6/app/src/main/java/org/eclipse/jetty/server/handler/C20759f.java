package org.eclipse.jetty.server.handler;

import java.io.OutputStream;
import java.io.PrintStream;
import java.util.Locale;
import org.eclipse.jetty.util.C20949j;
import org.eclipse.jetty.util.C20972t;

/* renamed from: org.eclipse.jetty.server.handler.f */
/* loaded from: classes.dex */
public class C20759f extends C20769l {

    /* renamed from: a */
    private C20949j f64557a = new C20949j("HH:mm:ss", Locale.US);

    /* renamed from: b */
    private OutputStream f64558b;

    /* renamed from: c */
    private PrintStream f64559c;

    /* JADX WARN: Removed duplicated region for block: B:87:0x0236  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x026a  */
    @Override // org.eclipse.jetty.server.handler.C20769l, org.eclipse.jetty.server.AbstractC20789k
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void mo3899a(java.lang.String r22, org.eclipse.jetty.server.C20801s r23, javax.servlet.http.HttpServletRequest r24, javax.servlet.http.HttpServletResponse r25) throws java.io.IOException, javax.servlet.ServletException {
        /*
            Method dump skipped, instructions count: 719
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.eclipse.jetty.server.handler.C20759f.mo3899a(java.lang.String, org.eclipse.jetty.server.s, javax.servlet.http.HttpServletRequest, javax.servlet.http.HttpServletResponse):void");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.eclipse.jetty.server.handler.C20769l, org.eclipse.jetty.server.handler.AbstractC20742a, org.eclipse.jetty.util.p573b.C20886b, org.eclipse.jetty.util.p573b.AbstractC20884a
    public void doStart() throws Exception {
        if (this.f64558b == null) {
            this.f64558b = new C20972t("./logs/yyyy_mm_dd.debug.log", true);
        }
        this.f64559c = new PrintStream(this.f64558b);
        super.doStart();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.eclipse.jetty.server.handler.C20769l, org.eclipse.jetty.server.handler.AbstractC20742a, org.eclipse.jetty.util.p573b.C20886b, org.eclipse.jetty.util.p573b.AbstractC20884a
    public void doStop() throws Exception {
        super.doStop();
        this.f64559c.close();
    }

    /* renamed from: a */
    public OutputStream m4409a() {
        return this.f64558b;
    }

    /* renamed from: a */
    public void m4408a(OutputStream outputStream) {
        this.f64558b = outputStream;
    }
}
