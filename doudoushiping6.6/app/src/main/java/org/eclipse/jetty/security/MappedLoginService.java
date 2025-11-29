package org.eclipse.jetty.security;

import java.io.IOException;
import java.io.Serializable;
import java.security.Principal;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import javax.security.auth.Subject;
import org.eclipse.jetty.server.AbstractC20671ac;
import org.eclipse.jetty.util.p573b.AbstractC20884a;
import org.eclipse.jetty.util.p574c.AbstractC20904e;
import org.eclipse.jetty.util.p574c.C20902d;
import org.eclipse.jetty.util.security.Credential;

/* loaded from: classes.dex */
public abstract class MappedLoginService extends AbstractC20884a implements AbstractC20644m {

    /* renamed from: d */
    private static final AbstractC20904e f64021d = C20902d.m3444a(MappedLoginService.class);

    /* renamed from: b */
    protected String f64023b;

    /* renamed from: a */
    protected AbstractC20642k f64022a = new C20638g();

    /* renamed from: c */
    protected final ConcurrentMap<String, AbstractC20671ac> f64024c = new ConcurrentHashMap();

    /* loaded from: classes.dex */
    public static class Anonymous implements Serializable, UserPrincipal {
        private static final long serialVersionUID = 1097640442553284845L;

        @Override // org.eclipse.jetty.security.MappedLoginService.UserPrincipal
        public boolean authenticate(Object obj) {
            return false;
        }

        @Override // java.security.Principal
        public String getName() {
            return "Anonymous";
        }

        @Override // org.eclipse.jetty.security.MappedLoginService.UserPrincipal
        public boolean isAuthenticated() {
            return false;
        }
    }

    /* loaded from: classes.dex */
    public interface UserPrincipal extends Serializable, Principal {
        boolean authenticate(Object obj);

        boolean isAuthenticated();
    }

    /* renamed from: c */
    protected abstract AbstractC20671ac mo5235c(String str);

    /* renamed from: d */
    protected abstract void mo5234d() throws IOException;

    @Override // org.eclipse.jetty.security.AbstractC20644m
    /* renamed from: e */
    public String mo5169e() {
        return this.f64023b;
    }

    @Override // org.eclipse.jetty.security.AbstractC20644m
    /* renamed from: f */
    public AbstractC20642k mo5168f() {
        return this.f64022a;
    }

    /* renamed from: g */
    public ConcurrentMap<String, AbstractC20671ac> m5345g() {
        return this.f64024c;
    }

    @Override // org.eclipse.jetty.security.AbstractC20644m
    /* renamed from: a */
    public void mo5173a(AbstractC20642k kVar) {
        if (!isRunning()) {
            this.f64022a = kVar;
            return;
        }
        throw new IllegalStateException("Running");
    }

    /* renamed from: e */
    public void m5347e(String str) {
        if (!isRunning()) {
            this.f64023b = str;
            return;
        }
        throw new IllegalStateException("Running");
    }

    /* renamed from: a */
    public void m5350a(Map<String, AbstractC20671ac> map) {
        if (!isRunning()) {
            this.f64024c.clear();
            this.f64024c.putAll(map);
            return;
        }
        throw new IllegalStateException("Running");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.eclipse.jetty.util.p573b.AbstractC20884a
    public void doStart() throws Exception {
        mo5234d();
        super.doStart();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.eclipse.jetty.util.p573b.AbstractC20884a
    public void doStop() throws Exception {
        super.doStop();
    }

    @Override // org.eclipse.jetty.security.AbstractC20644m
    /* renamed from: b */
    public void mo5170b(AbstractC20671ac acVar) {
        f64021d.mo3394c("logout {}", acVar);
    }

    public String toString() {
        return getClass().getSimpleName() + "[" + this.f64023b + "]";
    }

    /* renamed from: b */
    protected synchronized AbstractC20671ac m5349b(String str, Object obj) {
        AbstractC20671ac acVar;
        if (obj instanceof AbstractC20671ac) {
            acVar = (AbstractC20671ac) obj;
        } else {
            Credential credential = obj instanceof Credential ? (Credential) obj : Credential.getCredential(obj.toString());
            KnownUser knownUser = new KnownUser(str, credential);
            Subject subject = new Subject();
            subject.getPrincipals().add(knownUser);
            subject.getPrivateCredentials().add(credential);
            subject.setReadOnly();
            acVar = this.f64022a.mo5243a(subject, knownUser, AbstractC20642k.f64104a);
        }
        this.f64024c.put(str, acVar);
        return acVar;
    }

    /* renamed from: b */
    public synchronized AbstractC20671ac m5348b(String str, Credential credential, String[] strArr) {
        AbstractC20671ac a;
        KnownUser knownUser = new KnownUser(str, credential);
        Subject subject = new Subject();
        subject.getPrincipals().add(knownUser);
        subject.getPrivateCredentials().add(credential);
        if (strArr != null) {
            for (String str2 : strArr) {
                subject.getPrincipals().add(new RolePrincipal(str2));
            }
        }
        subject.setReadOnly();
        a = this.f64022a.mo5243a(subject, knownUser, strArr);
        this.f64024c.put(str, a);
        return a;
    }

    /* renamed from: f */
    public void m5346f(String str) {
        this.f64024c.remove(str);
    }

    @Override // org.eclipse.jetty.security.AbstractC20644m
    /* renamed from: a */
    public AbstractC20671ac mo5174a(String str, Object obj) {
        AbstractC20671ac acVar = this.f64024c.get(str);
        if (acVar == null) {
            acVar = mo5235c(str);
        }
        if (acVar == null || !((UserPrincipal) acVar.mo5071b()).authenticate(obj)) {
            return null;
        }
        return acVar;
    }

    @Override // org.eclipse.jetty.security.AbstractC20644m
    /* renamed from: a */
    public boolean mo5172a(AbstractC20671ac acVar) {
        return this.f64024c.containsKey(acVar.mo5071b().getName()) || mo5235c(acVar.mo5071b().getName()) != null;
    }

    /* loaded from: classes.dex */
    public static class RolePrincipal implements Serializable, Principal {
        private static final long serialVersionUID = 2998397924051854402L;
        private final String _roleName;

        public RolePrincipal(String str) {
            this._roleName = str;
        }

        @Override // java.security.Principal
        public String getName() {
            return this._roleName;
        }
    }

    /* loaded from: classes.dex */
    public static class KnownUser implements Serializable, UserPrincipal {
        private static final long serialVersionUID = -6226920753748399662L;
        private final Credential _credential;
        private final String _name;

        @Override // org.eclipse.jetty.security.MappedLoginService.UserPrincipal
        public boolean isAuthenticated() {
            return true;
        }

        public KnownUser(String str, Credential credential) {
            this._name = str;
            this._credential = credential;
        }

        @Override // org.eclipse.jetty.security.MappedLoginService.UserPrincipal
        public boolean authenticate(Object obj) {
            Credential credential = this._credential;
            return credential != null && credential.check(obj);
        }

        @Override // java.security.Principal
        public String getName() {
            return this._name;
        }

        @Override // java.security.Principal
        public String toString() {
            return this._name;
        }
    }
}
