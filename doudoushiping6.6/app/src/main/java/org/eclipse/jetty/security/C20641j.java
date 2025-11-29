package org.eclipse.jetty.security;

import java.io.IOException;
import org.eclipse.jetty.security.C20645n;
import org.eclipse.jetty.server.AbstractC20671ac;
import org.eclipse.jetty.util.Scanner;
import org.eclipse.jetty.util.p574c.AbstractC20904e;
import org.eclipse.jetty.util.p574c.C20902d;
import org.eclipse.jetty.util.p576e.AbstractC20925e;
import org.eclipse.jetty.util.security.Credential;

/* renamed from: org.eclipse.jetty.security.j */
/* loaded from: classes.dex */
public class C20641j extends MappedLoginService implements C20645n.AbstractC20648a {

    /* renamed from: d */
    private static final AbstractC20904e f64098d = C20902d.m3444a(C20641j.class);

    /* renamed from: e */
    private C20645n f64099e;

    /* renamed from: f */
    private String f64100f;

    /* renamed from: g */
    private AbstractC20925e f64101g;

    /* renamed from: h */
    private Scanner f64102h;

    /* renamed from: i */
    private int f64103i = 0;

    @Override // org.eclipse.jetty.security.MappedLoginService
    /* renamed from: c */
    protected AbstractC20671ac mo5235c(String str) {
        return null;
    }

    @Override // org.eclipse.jetty.security.MappedLoginService
    /* renamed from: d */
    public void mo5234d() throws IOException {
    }

    public C20641j() {
    }

    public C20641j(String str) {
        m5347e(str);
    }

    public C20641j(String str, String str2) {
        m5347e(str);
        m5248b(str2);
    }

    /* renamed from: a */
    public String m5252a() {
        return this.f64100f;
    }

    /* renamed from: a */
    public void m5250a(String str) {
        this.f64100f = str;
    }

    /* renamed from: b */
    public AbstractC20925e m5249b() {
        return this.f64101g;
    }

    /* renamed from: b */
    public void m5248b(String str) {
        this.f64100f = str;
    }

    /* renamed from: a */
    public void m5251a(int i) {
        this.f64103i = i;
    }

    /* renamed from: c */
    public int m5247c() {
        return this.f64103i;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.eclipse.jetty.security.MappedLoginService, org.eclipse.jetty.util.p573b.AbstractC20884a
    public void doStart() throws Exception {
        super.doStart();
        if (this.f64099e == null) {
            if (f64098d.mo3403b()) {
                AbstractC20904e eVar = f64098d;
                eVar.mo3394c("doStart: Starting new PropertyUserStore. PropertiesFile: " + this.f64100f + " refreshInterval: " + this.f64103i, new Object[0]);
            }
            this.f64099e = new C20645n();
            this.f64099e.m5232a(this.f64103i);
            this.f64099e.m5231a(this.f64100f);
            this.f64099e.m5229a(this);
            this.f64099e.start();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.eclipse.jetty.security.MappedLoginService, org.eclipse.jetty.util.p573b.AbstractC20884a
    public void doStop() throws Exception {
        super.doStop();
        Scanner scanner = this.f64102h;
        if (scanner != null) {
            scanner.stop();
        }
        this.f64102h = null;
    }

    @Override // org.eclipse.jetty.security.C20645n.AbstractC20648a
    /* renamed from: a */
    public void mo5221a(String str, Credential credential, String[] strArr) {
        if (f64098d.mo3403b()) {
            AbstractC20904e eVar = f64098d;
            eVar.mo3394c("update: " + str + " Roles: " + strArr.length, new Object[0]);
        }
        m5348b(str, credential, strArr);
    }

    @Override // org.eclipse.jetty.security.C20645n.AbstractC20648a
    /* renamed from: d */
    public void mo5220d(String str) {
        if (f64098d.mo3403b()) {
            AbstractC20904e eVar = f64098d;
            eVar.mo3394c("remove: " + str, new Object[0]);
        }
        m5346f(str);
    }
}
