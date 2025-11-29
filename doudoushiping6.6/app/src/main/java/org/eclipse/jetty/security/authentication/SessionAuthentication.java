package org.eclipse.jetty.security.authentication;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import javax.servlet.http.HttpSession;
import javax.servlet.http.HttpSessionActivationListener;
import javax.servlet.http.HttpSessionBindingEvent;
import javax.servlet.http.HttpSessionBindingListener;
import javax.servlet.http.HttpSessionEvent;
import org.eclipse.jetty.security.AbstractC20644m;
import org.eclipse.jetty.security.AbstractC20652r;
import org.eclipse.jetty.server.AbstractC20671ac;
import org.eclipse.jetty.server.AbstractC20727f;
import org.eclipse.jetty.server.p566d.AbstractC20699c;
import org.eclipse.jetty.util.p574c.AbstractC20904e;
import org.eclipse.jetty.util.p574c.C20902d;

/* loaded from: classes.dex */
public class SessionAuthentication implements Serializable, HttpSessionActivationListener, HttpSessionBindingListener, AbstractC20727f.AbstractC20738f {
    public static final String __J_AUTHENTICATED = "org.eclipse.jetty.security.UserIdentity";

    /* renamed from: a */
    private static final AbstractC20904e f64036a = C20902d.m3444a(SessionAuthentication.class);
    private static final long serialVersionUID = -4643200685888258706L;
    private final Object _credentials;
    private final String _method;
    private final String _name;

    /* renamed from: b */
    private transient AbstractC20671ac f64037b;

    /* renamed from: h */
    private transient HttpSession f64038h;

    @Override // javax.servlet.http.HttpSessionActivationListener
    public void sessionWillPassivate(HttpSessionEvent httpSessionEvent) {
    }

    public SessionAuthentication(String str, AbstractC20671ac acVar, Object obj) {
        this._method = str;
        this.f64037b = acVar;
        this._name = this.f64037b.mo5071b().getName();
        this._credentials = obj;
    }

    @Override // org.eclipse.jetty.server.AbstractC20727f.AbstractC20738f
    public String getAuthMethod() {
        return this._method;
    }

    @Override // org.eclipse.jetty.server.AbstractC20727f.AbstractC20738f
    public AbstractC20671ac getUserIdentity() {
        return this.f64037b;
    }

    @Override // org.eclipse.jetty.server.AbstractC20727f.AbstractC20738f
    public boolean isUserInRole(AbstractC20671ac.AbstractC20673a aVar, String str) {
        return this.f64037b.mo5072a(str, aVar);
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        objectInputStream.defaultReadObject();
        AbstractC20652r o = AbstractC20652r.m5180o();
        if (o != null) {
            AbstractC20644m d = o.mo5189d();
            if (d != null) {
                this.f64037b = d.mo5174a(this._name, this._credentials);
                f64036a.mo3394c("Deserialized and relogged in {}", this);
                return;
            }
            throw new IllegalStateException("!LoginService");
        }
        throw new IllegalStateException("!SecurityHandler");
    }

    @Override // org.eclipse.jetty.server.AbstractC20727f.AbstractC20738f
    public void logout() {
        HttpSession httpSession = this.f64038h;
        if (!(httpSession == null || httpSession.mo4931a(__J_AUTHENTICATED) == null)) {
            this.f64038h.mo4712c(__J_AUTHENTICATED);
        }
        m5336a();
    }

    /* renamed from: a */
    private void m5336a() {
        AbstractC20652r o = AbstractC20652r.m5180o();
        if (o != null) {
            o.m5198a((AbstractC20727f.AbstractC20738f) this);
        }
        HttpSession httpSession = this.f64038h;
        if (httpSession != null) {
            httpSession.mo4712c(AbstractC20699c.f64338l);
        }
    }

    public String toString() {
        return "Session" + super.toString();
    }

    @Override // javax.servlet.http.HttpSessionActivationListener
    public void sessionDidActivate(HttpSessionEvent httpSessionEvent) {
        if (this.f64038h == null) {
            this.f64038h = httpSessionEvent.getSession();
        }
    }

    @Override // javax.servlet.http.HttpSessionBindingListener
    public void valueBound(HttpSessionBindingEvent httpSessionBindingEvent) {
        if (this.f64038h == null) {
            this.f64038h = httpSessionBindingEvent.getSession();
        }
    }

    @Override // javax.servlet.http.HttpSessionBindingListener
    public void valueUnbound(HttpSessionBindingEvent httpSessionBindingEvent) {
        m5336a();
    }
}
