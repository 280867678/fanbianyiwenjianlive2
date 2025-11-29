package org.eclipse.jetty.security;

import java.security.Principal;
import java.util.List;
import javax.security.auth.Subject;
import org.eclipse.jetty.server.AbstractC20671ac;

/* renamed from: org.eclipse.jetty.security.t */
/* loaded from: classes.dex */
public class C20659t implements AbstractC20671ac {

    /* renamed from: b */
    private Subject f64158b;

    /* renamed from: c */
    private Principal f64159c;

    /* renamed from: d */
    private List<String> f64160d;

    public C20659t(Subject subject, Principal principal, List<String> list) {
        this.f64158b = subject;
        this.f64159c = principal;
        this.f64160d = list;
    }

    @Override // org.eclipse.jetty.server.AbstractC20671ac
    /* renamed from: a */
    public Subject mo5073a() {
        return this.f64158b;
    }

    @Override // org.eclipse.jetty.server.AbstractC20671ac
    /* renamed from: b */
    public Principal mo5071b() {
        return this.f64159c;
    }

    @Override // org.eclipse.jetty.server.AbstractC20671ac
    /* renamed from: a */
    public boolean mo5072a(String str, AbstractC20671ac.AbstractC20673a aVar) {
        return this.f64160d.contains(str);
    }
}
