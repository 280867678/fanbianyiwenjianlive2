package org.eclipse.jetty.security;

import java.util.Set;
import javax.servlet.ServletContext;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import org.eclipse.jetty.server.AbstractC20727f;
import org.eclipse.jetty.server.C20810w;

/* renamed from: org.eclipse.jetty.security.a */
/* loaded from: classes.dex */
public interface AbstractC20616a {

    /* renamed from: org.eclipse.jetty.security.a$a */
    /* loaded from: classes.dex */
    public interface AbstractC20617a {
        /* renamed from: a */
        String mo5207a();

        /* renamed from: b */
        String mo5195b();

        /* renamed from: c */
        Set<String> mo5192c();

        /* renamed from: d */
        AbstractC20644m mo5189d();

        /* renamed from: d_ */
        String mo5188d_(String str);

        /* renamed from: e */
        AbstractC20642k mo5187e();

        /* renamed from: f */
        boolean mo5186f();
    }

    /* renamed from: org.eclipse.jetty.security.a$b */
    /* loaded from: classes.dex */
    public interface AbstractC20618b {
        /* renamed from: a */
        AbstractC20616a mo5256a(C20810w wVar, ServletContext servletContext, AbstractC20617a aVar, AbstractC20642k kVar, AbstractC20644m mVar);
    }

    /* renamed from: a */
    String mo5290a();

    /* renamed from: a */
    AbstractC20727f mo5289a(ServletRequest servletRequest, ServletResponse servletResponse, boolean z) throws ServerAuthException;

    /* renamed from: a */
    void mo5302a(AbstractC20617a aVar);

    /* renamed from: a */
    boolean mo5288a(ServletRequest servletRequest, ServletResponse servletResponse, boolean z, AbstractC20727f.AbstractC20738f fVar) throws ServerAuthException;
}
