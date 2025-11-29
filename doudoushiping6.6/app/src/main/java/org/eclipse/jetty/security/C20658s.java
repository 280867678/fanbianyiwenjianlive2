package org.eclipse.jetty.security;

import java.util.Properties;
import javax.security.auth.Subject;
import org.eclipse.jetty.server.AbstractC20671ac;
import org.eclipse.jetty.util.p573b.AbstractC20884a;
import org.eclipse.jetty.util.p574c.AbstractC20904e;
import org.eclipse.jetty.util.p574c.C20902d;
import org.eclipse.jetty.util.p576e.AbstractC20925e;
import org.eclipse.jetty.util.security.C20968a;
import org.ietf.jgss.GSSContext;
import org.ietf.jgss.GSSException;
import org.ietf.jgss.GSSManager;
import org.ietf.jgss.Oid;

/* renamed from: org.eclipse.jetty.security.s */
/* loaded from: classes.dex */
public class C20658s extends AbstractC20884a implements AbstractC20644m {

    /* renamed from: c */
    private static final AbstractC20904e f64153c = C20902d.m3444a(C20658s.class);

    /* renamed from: a */
    protected AbstractC20642k f64154a;

    /* renamed from: b */
    protected String f64155b;

    /* renamed from: d */
    private String f64156d;

    /* renamed from: e */
    private String f64157e;

    @Override // org.eclipse.jetty.security.AbstractC20644m
    /* renamed from: a */
    public boolean mo5172a(AbstractC20671ac acVar) {
        return false;
    }

    @Override // org.eclipse.jetty.security.AbstractC20644m
    /* renamed from: b */
    public void mo5170b(AbstractC20671ac acVar) {
    }

    public C20658s() {
    }

    public C20658s(String str) {
        m5175a(str);
    }

    public C20658s(String str, String str2) {
        m5175a(str);
        m5171b(str2);
    }

    @Override // org.eclipse.jetty.security.AbstractC20644m
    /* renamed from: e */
    public String mo5169e() {
        return this.f64155b;
    }

    /* renamed from: a */
    public void m5175a(String str) {
        if (!isRunning()) {
            this.f64155b = str;
            return;
        }
        throw new IllegalStateException("Running");
    }

    /* renamed from: a */
    public String m5176a() {
        return this.f64156d;
    }

    /* renamed from: b */
    public void m5171b(String str) {
        if (!isRunning()) {
            this.f64156d = str;
            return;
        }
        throw new IllegalStateException("Running");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.eclipse.jetty.util.p573b.AbstractC20884a
    public void doStart() throws Exception {
        Properties properties = new Properties();
        properties.load(AbstractC20925e.m3345c(this.f64156d).mo3322f());
        this.f64157e = properties.getProperty("targetName");
        f64153c.mo3394c("Target Name {}", this.f64157e);
        super.doStart();
    }

    @Override // org.eclipse.jetty.security.AbstractC20644m
    /* renamed from: a */
    public AbstractC20671ac mo5174a(String str, Object obj) {
        byte[] b = C20968a.m3366b((String) obj);
        GSSManager gSSManager = GSSManager.getInstance();
        try {
            GSSContext createContext = gSSManager.createContext(gSSManager.createCredential(gSSManager.createName(this.f64157e, (Oid) null), Integer.MAX_VALUE, new Oid("1.3.6.1.5.5.2"), 2));
            if (createContext == null) {
                f64153c.mo3394c("SpnegoUserRealm: failed to establish GSSContext", new Object[0]);
            } else {
                while (!createContext.isEstablished()) {
                    b = createContext.acceptSecContext(b, 0, b.length);
                }
                if (createContext.isEstablished()) {
                    String gSSName = createContext.getSrcName().toString();
                    String substring = gSSName.substring(gSSName.indexOf(64) + 1);
                    f64153c.mo3394c("SpnegoUserRealm: established a security context", new Object[0]);
                    AbstractC20904e eVar = f64153c;
                    eVar.mo3394c("Client Principal is: " + createContext.getSrcName(), new Object[0]);
                    AbstractC20904e eVar2 = f64153c;
                    eVar2.mo3394c("Server Principal is: " + createContext.getTargName(), new Object[0]);
                    AbstractC20904e eVar3 = f64153c;
                    eVar3.mo3394c("Client Default Role: " + substring, new Object[0]);
                    C20660u uVar = new C20660u(gSSName, b);
                    Subject subject = new Subject();
                    subject.getPrincipals().add(uVar);
                    return this.f64154a.mo5243a(subject, uVar, new String[]{substring});
                }
            }
        } catch (GSSException e) {
            f64153c.mo3407a(e);
        }
        return null;
    }

    @Override // org.eclipse.jetty.security.AbstractC20644m
    /* renamed from: f */
    public AbstractC20642k mo5168f() {
        return this.f64154a;
    }

    @Override // org.eclipse.jetty.security.AbstractC20644m
    /* renamed from: a */
    public void mo5173a(AbstractC20642k kVar) {
        this.f64154a = kVar;
    }
}
