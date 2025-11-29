package org.eclipse.jetty.security;

import java.security.Principal;
import javax.security.auth.Subject;
import org.eclipse.jetty.server.AbstractC20671ac;

/* renamed from: org.eclipse.jetty.security.g */
/* loaded from: classes.dex */
public class C20638g implements AbstractC20642k {
    @Override // org.eclipse.jetty.security.AbstractC20642k
    /* renamed from: a */
    public Object mo5242a(AbstractC20671ac acVar) {
        return null;
    }

    @Override // org.eclipse.jetty.security.AbstractC20642k
    /* renamed from: a */
    public Object mo5241a(AbstractC20671ac acVar, AbstractC20651q qVar) {
        return qVar;
    }

    @Override // org.eclipse.jetty.security.AbstractC20642k
    /* renamed from: a */
    public AbstractC20671ac mo5246a() {
        return null;
    }

    @Override // org.eclipse.jetty.security.AbstractC20642k
    /* renamed from: a */
    public void mo5245a(Object obj) {
    }

    @Override // org.eclipse.jetty.security.AbstractC20642k
    /* renamed from: b */
    public void mo5240b(Object obj) {
    }

    @Override // org.eclipse.jetty.security.AbstractC20642k
    /* renamed from: a */
    public AbstractC20651q mo5244a(String str) {
        return new C20650p(str);
    }

    @Override // org.eclipse.jetty.security.AbstractC20642k
    /* renamed from: a */
    public AbstractC20671ac mo5243a(Subject subject, Principal principal, String[] strArr) {
        return new C20639h(subject, principal, strArr);
    }
}
