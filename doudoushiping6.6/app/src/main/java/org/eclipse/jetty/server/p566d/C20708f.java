package org.eclipse.jetty.server.p566d;

import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.io.OutputStream;
import java.util.Enumeration;
import javax.servlet.http.HttpServletRequest;
import org.eclipse.jetty.util.C20950k;
import org.eclipse.jetty.util.p574c.AbstractC20904e;
import org.eclipse.jetty.util.p574c.C20902d;

/* renamed from: org.eclipse.jetty.server.d.f */
/* loaded from: classes.dex */
public class C20708f extends AbstractC20696a {

    /* renamed from: b */
    private static final AbstractC20904e f64387b = C20902d.m3444a(C20708f.class);

    /* renamed from: c */
    private final C20704e f64388c;

    /* renamed from: d */
    private transient boolean f64389d = false;

    /* renamed from: e */
    private transient boolean f64390e = false;

    /* JADX INFO: Access modifiers changed from: protected */
    public C20708f(C20704e eVar, HttpServletRequest httpServletRequest) {
        super(eVar, httpServletRequest);
        this.f64388c = eVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public C20708f(C20704e eVar, long j, long j2, String str) {
        super(eVar, j, j2, str);
        this.f64388c = eVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.eclipse.jetty.server.p566d.AbstractC20696a
    /* renamed from: k */
    public void mo4787k() {
        if (this.f64388c.f64375P != 0) {
            m4795D();
        }
        super.mo4787k();
    }

    @Override // org.eclipse.jetty.server.p566d.AbstractC20696a, javax.servlet.http.HttpSession
    /* renamed from: a */
    public void mo4790a(int i) {
        super.mo4790a(i);
        if (mo4919e() > 0 && (mo4919e() * 1000) / 10 < this.f64388c.f64373N) {
            this.f64388c.m4800e((i + 9) / 10);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.eclipse.jetty.server.p566d.AbstractC20696a
    /* renamed from: v */
    public void mo4786v() throws IllegalStateException {
        super.mo4786v();
        if (this.f64388c.f64376Q != null && mo4928b() != null) {
            new File(this.f64388c.f64376Q, mo4928b()).delete();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public synchronized void m4788b(boolean z) throws Exception {
        Exception e;
        File file;
        FileOutputStream fileOutputStream;
        if (!m4793F() && !this.f64390e) {
            if (f64387b.mo3403b()) {
                f64387b.mo3394c("Saving {} {}", super.mo4928b(), Boolean.valueOf(z));
            }
            FileOutputStream fileOutputStream2 = null;
            try {
                file = new File(this.f64388c.f64376Q, super.mo4928b());
                try {
                    if (file.exists()) {
                        file.delete();
                    }
                    file.createNewFile();
                    fileOutputStream = new FileOutputStream(file);
                } catch (Exception e2) {
                    e = e2;
                }
                try {
                    m4935B();
                    m4789a(fileOutputStream);
                    C20950k.m3091a(fileOutputStream);
                    if (z) {
                        m4934C();
                    } else {
                        m4904w();
                    }
                } catch (Exception e3) {
                    e = e3;
                    fileOutputStream2 = fileOutputStream;
                    m4791H();
                    if (fileOutputStream2 != null) {
                        C20950k.m3091a(fileOutputStream2);
                    }
                    if (file != null) {
                        file.delete();
                    }
                    throw e;
                }
            } catch (Exception e4) {
                e = e4;
                file = null;
            }
        }
    }

    /* renamed from: a */
    public synchronized void m4789a(OutputStream outputStream) throws IOException {
        DataOutputStream dataOutputStream = new DataOutputStream(outputStream);
        dataOutputStream.writeUTF(m4906r());
        dataOutputStream.writeUTF(m4907q());
        dataOutputStream.writeLong(mo4933a());
        dataOutputStream.writeLong(m4911m());
        dataOutputStream.writeInt(m4936A());
        dataOutputStream.writeInt(m4910n());
        ObjectOutputStream objectOutputStream = new ObjectOutputStream(dataOutputStream);
        Enumeration<String> g = mo4915g();
        while (g.hasMoreElements()) {
            String nextElement = g.nextElement();
            objectOutputStream.writeUTF(nextElement);
            objectOutputStream.writeObject(m4918e(nextElement));
        }
        objectOutputStream.close();
    }

    /* renamed from: D */
    public synchronized void m4795D() {
        Exception e;
        if (m4793F()) {
            mo4715b(System.currentTimeMillis());
            if (f64387b.mo3403b()) {
                AbstractC20904e eVar = f64387b;
                eVar.mo3394c("De-idling " + super.mo4928b(), new Object[0]);
            }
            FileInputStream fileInputStream = null;
            try {
                File file = new File(this.f64388c.f64376Q, super.mo4928b());
                if (!file.exists() || !file.canRead()) {
                    throw new FileNotFoundException(file.getName());
                }
                FileInputStream fileInputStream2 = new FileInputStream(file);
                try {
                    this.f64389d = false;
                    this.f64388c.m4803a(fileInputStream2, this);
                    C20950k.m3084b(fileInputStream2);
                    m4934C();
                    if (this.f64388c.f64374O == 0) {
                        file.delete();
                    }
                } catch (Exception e2) {
                    e = e2;
                    fileInputStream = fileInputStream2;
                    AbstractC20904e eVar2 = f64387b;
                    eVar2.mo3415a("Problem de-idling session " + super.mo4928b(), e);
                    if (fileInputStream != null) {
                        C20950k.m3084b(fileInputStream);
                    }
                    mo4913i();
                }
            } catch (Exception e3) {
                e = e3;
            }
        }
    }

    /* renamed from: E */
    public synchronized void m4794E() throws Exception {
        m4788b(false);
        this.f64389d = true;
    }

    /* renamed from: F */
    public synchronized boolean m4793F() {
        return this.f64389d;
    }

    /* renamed from: G */
    public synchronized boolean m4792G() {
        return this.f64390e;
    }

    /* renamed from: H */
    public synchronized void m4791H() {
        this.f64390e = true;
    }
}
