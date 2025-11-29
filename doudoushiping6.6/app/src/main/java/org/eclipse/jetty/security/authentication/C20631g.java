package org.eclipse.jetty.security.authentication;

import java.security.Principal;
import javax.security.auth.Subject;
import org.eclipse.jetty.security.AbstractC20642k;

/* renamed from: org.eclipse.jetty.security.authentication.g */
/* loaded from: classes.dex */
public class C20631g implements AbstractC20630f {

    /* renamed from: a */
    private final Subject f64073a;

    /* renamed from: b */
    private final String f64074b;

    /* renamed from: c */
    private Object f64075c;

    /* renamed from: d */
    private boolean f64076d;

    /* renamed from: e */
    private Principal f64077e;

    /* renamed from: f */
    private String[] f64078f = AbstractC20642k.f64104a;

    public C20631g(Subject subject, String str, Object obj) {
        this.f64073a = subject;
        this.f64074b = str;
        this.f64075c = obj;
    }

    @Override // org.eclipse.jetty.security.authentication.AbstractC20630f
    /* renamed from: a */
    public Subject mo5300a() {
        return this.f64073a;
    }

    @Override // org.eclipse.jetty.security.authentication.AbstractC20630f
    /* renamed from: b */
    public String mo5296b() {
        return this.f64074b;
    }

    @Override // org.eclipse.jetty.security.authentication.AbstractC20630f
    /* renamed from: c */
    public Object mo5295c() {
        return this.f64075c;
    }

    @Override // org.eclipse.jetty.security.authentication.AbstractC20630f
    /* renamed from: d */
    public boolean mo5294d() {
        return this.f64076d;
    }

    @Override // org.eclipse.jetty.security.authentication.AbstractC20630f
    /* renamed from: a */
    public void mo5298a(boolean z) {
        this.f64076d = z;
    }

    @Override // org.eclipse.jetty.security.authentication.AbstractC20630f
    /* renamed from: e */
    public Principal mo5293e() {
        return this.f64077e;
    }

    @Override // org.eclipse.jetty.security.authentication.AbstractC20630f
    /* renamed from: a */
    public void mo5299a(Principal principal) {
        this.f64077e = principal;
    }

    @Override // org.eclipse.jetty.security.authentication.AbstractC20630f
    /* renamed from: f */
    public String[] mo5292f() {
        return this.f64078f;
    }

    @Override // org.eclipse.jetty.security.authentication.AbstractC20630f
    /* renamed from: a */
    public void mo5297a(String[] strArr) {
        this.f64078f = strArr;
    }

    @Override // org.eclipse.jetty.security.authentication.AbstractC20630f
    /* renamed from: g */
    public void mo5291g() {
        if (this.f64075c != null) {
            this.f64075c = null;
        }
    }
}
