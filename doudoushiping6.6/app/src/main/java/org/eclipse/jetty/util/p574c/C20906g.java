package org.eclipse.jetty.util.p574c;

import org.slf4j.AbstractC21529c;
import org.slf4j.C21530d;
import org.slf4j.p600a.AbstractC21524a;

/* renamed from: org.eclipse.jetty.util.c.g */
/* loaded from: classes.dex */
public class C20906g extends AbstractC20899a {

    /* renamed from: a */
    private final AbstractC21529c f65101a;

    public C20906g() throws Exception {
        this("org.eclipse.jetty.util.log");
    }

    public C20906g(String str) {
        AbstractC21529c a = C21530d.m1120a(str);
        if (a instanceof AbstractC21524a) {
            this.f65101a = new C20901c((AbstractC21524a) a);
        } else {
            this.f65101a = a;
        }
    }

    @Override // org.eclipse.jetty.util.p574c.AbstractC20904e
    /* renamed from: a */
    public String mo3419a() {
        return this.f65101a.getName();
    }

    @Override // org.eclipse.jetty.util.p574c.AbstractC20904e
    /* renamed from: a */
    public void mo3414a(String str, Object... objArr) {
        this.f65101a.warn(str, objArr);
    }

    @Override // org.eclipse.jetty.util.p574c.AbstractC20904e
    /* renamed from: a */
    public void mo3407a(Throwable th) {
        mo3415a("", th);
    }

    @Override // org.eclipse.jetty.util.p574c.AbstractC20904e
    /* renamed from: a */
    public void mo3415a(String str, Throwable th) {
        this.f65101a.warn(str, th);
    }

    @Override // org.eclipse.jetty.util.p574c.AbstractC20904e
    /* renamed from: b */
    public void mo3400b(String str, Object... objArr) {
        this.f65101a.info(str, objArr);
    }

    @Override // org.eclipse.jetty.util.p574c.AbstractC20904e
    /* renamed from: b */
    public void mo3399b(Throwable th) {
        mo3401b("", th);
    }

    @Override // org.eclipse.jetty.util.p574c.AbstractC20904e
    /* renamed from: b */
    public void mo3401b(String str, Throwable th) {
        this.f65101a.info(str, th);
    }

    @Override // org.eclipse.jetty.util.p574c.AbstractC20904e
    /* renamed from: c */
    public void mo3394c(String str, Object... objArr) {
        this.f65101a.debug(str, objArr);
    }

    @Override // org.eclipse.jetty.util.p574c.AbstractC20904e
    /* renamed from: c */
    public void mo3393c(Throwable th) {
        mo3395c("", th);
    }

    @Override // org.eclipse.jetty.util.p574c.AbstractC20904e
    /* renamed from: c */
    public void mo3395c(String str, Throwable th) {
        this.f65101a.debug(str, th);
    }

    @Override // org.eclipse.jetty.util.p574c.AbstractC20904e
    /* renamed from: b */
    public boolean mo3403b() {
        return this.f65101a.isDebugEnabled();
    }

    @Override // org.eclipse.jetty.util.p574c.AbstractC20904e
    /* renamed from: a */
    public void mo3404a(boolean z) {
        mo3414a("setDebugEnabled not implemented", null, null);
    }

    @Override // org.eclipse.jetty.util.p574c.AbstractC20899a
    /* renamed from: b */
    protected AbstractC20904e mo3402b(String str) {
        return new C20906g(str);
    }

    @Override // org.eclipse.jetty.util.p574c.AbstractC20904e
    /* renamed from: d */
    public void mo3390d(Throwable th) {
        if (C20902d.m3427d()) {
            mo3415a(C20902d.f65083b, th);
        }
    }

    public String toString() {
        return this.f65101a.toString();
    }
}
