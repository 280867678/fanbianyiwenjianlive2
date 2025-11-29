package org.eclipse.jetty.security;

import java.security.Principal;
import javax.security.auth.Subject;
import org.eclipse.jetty.server.AbstractC20671ac;

/* renamed from: org.eclipse.jetty.security.h */
/* loaded from: classes.dex */
public class C20639h implements AbstractC20671ac {

    /* renamed from: b */
    private final Subject f64091b;

    /* renamed from: c */
    private final Principal f64092c;

    /* renamed from: d */
    private final String[] f64093d;

    public C20639h(Subject subject, Principal principal, String[] strArr) {
        this.f64091b = subject;
        this.f64092c = principal;
        this.f64093d = strArr;
    }

    @Override // org.eclipse.jetty.server.AbstractC20671ac
    /* renamed from: a */
    public Subject mo5073a() {
        return this.f64091b;
    }

    @Override // org.eclipse.jetty.server.AbstractC20671ac
    /* renamed from: b */
    public Principal mo5071b() {
        return this.f64092c;
    }

    @Override // org.eclipse.jetty.server.AbstractC20671ac
    /* renamed from: a */
    public boolean mo5072a(String str, AbstractC20671ac.AbstractC20673a aVar) {
        if (!(aVar == null || aVar.mo3694c() == null)) {
            str = aVar.mo3694c().get(str);
        }
        for (String str2 : this.f64093d) {
            if (str2.equals(str)) {
                return true;
            }
        }
        return false;
    }

    public String toString() {
        return C20639h.class.getSimpleName() + "('" + this.f64092c + "')";
    }
}
