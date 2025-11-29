package org.eclipse.jetty.security;

import javax.servlet.ServletContext;
import org.eclipse.jetty.security.AbstractC20616a;
import org.eclipse.jetty.security.authentication.C20620a;
import org.eclipse.jetty.security.authentication.C20621b;
import org.eclipse.jetty.security.authentication.C20625d;
import org.eclipse.jetty.security.authentication.C20632h;
import org.eclipse.jetty.security.authentication.DigestAuthenticator;
import org.eclipse.jetty.server.C20810w;
import org.eclipse.jetty.util.security.Constraint;

/* renamed from: org.eclipse.jetty.security.f */
/* loaded from: classes.dex */
public class C20637f implements AbstractC20616a.AbstractC20618b {

    /* renamed from: a */
    AbstractC20644m f64090a;

    @Override // org.eclipse.jetty.security.AbstractC20616a.AbstractC20618b
    /* renamed from: a */
    public AbstractC20616a mo5256a(C20810w wVar, ServletContext servletContext, AbstractC20616a.AbstractC20617a aVar, AbstractC20642k kVar, AbstractC20644m mVar) {
        AbstractC20616a aVar2;
        String a = aVar.mo5207a();
        if (a == null || "BASIC".equalsIgnoreCase(a)) {
            aVar2 = new C20620a();
        } else if ("DIGEST".equalsIgnoreCase(a)) {
            aVar2 = new DigestAuthenticator();
        } else if ("FORM".equalsIgnoreCase(a)) {
            aVar2 = new C20625d();
        } else if (Constraint.__SPNEGO_AUTH.equalsIgnoreCase(a)) {
            aVar2 = new C20632h();
        } else {
            aVar2 = Constraint.__NEGOTIATE_AUTH.equalsIgnoreCase(a) ? new C20632h(Constraint.__NEGOTIATE_AUTH) : null;
        }
        return ("CLIENT_CERT".equalsIgnoreCase(a) || Constraint.__CERT_AUTH2.equalsIgnoreCase(a)) ? new C20621b() : aVar2;
    }

    /* renamed from: a */
    public AbstractC20644m m5258a() {
        return this.f64090a;
    }

    /* renamed from: a */
    public void m5257a(AbstractC20644m mVar) {
        this.f64090a = mVar;
    }
}
