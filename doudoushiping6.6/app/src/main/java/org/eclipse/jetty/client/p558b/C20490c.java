package org.eclipse.jetty.client.p558b;

import java.io.IOException;
import org.eclipse.jetty.client.C20500h;
import org.eclipse.jetty.client.C20503j;
import org.eclipse.jetty.client.C20504k;
import org.eclipse.jetty.client.p557a.C20485h;
import org.eclipse.jetty.p561io.AbstractC20592e;
import org.eclipse.jetty.util.C20977w;
import org.eclipse.jetty.util.p574c.AbstractC20904e;
import org.eclipse.jetty.util.p574c.C20902d;

/* renamed from: org.eclipse.jetty.client.b.c */
/* loaded from: classes.dex */
public class C20490c extends C20503j {

    /* renamed from: e */
    private static final AbstractC20904e f63081e = C20902d.m3444a(C20490c.class);

    /* renamed from: f */
    private C20500h f63082f;

    /* renamed from: g */
    private C20504k f63083g;

    /* renamed from: h */
    private boolean f63084h;

    /* renamed from: i */
    private boolean f63085i;

    /* renamed from: j */
    private boolean f63086j;

    /* renamed from: k */
    private boolean f63087k;

    public C20490c(C20500h hVar, C20504k kVar) {
        super(kVar.getEventListener(), true);
        this.f63082f = hVar;
        this.f63083g = kVar;
        if ("PUT".equalsIgnoreCase(this.f63083g.getMethod())) {
            this.f63086j = true;
        }
    }

    @Override // org.eclipse.jetty.client.C20503j, org.eclipse.jetty.client.AbstractC20502i
    /* renamed from: a */
    public void mo5845a(AbstractC20592e eVar, int i, AbstractC20592e eVar2) throws IOException {
        if (!this.f63086j) {
            this.f63087k = false;
            super.mo5845a(eVar, i, eVar2);
            return;
        }
        if (f63081e.mo3403b()) {
            AbstractC20904e eVar3 = f63081e;
            eVar3.mo3394c("WebdavListener:Response Status: " + i, new Object[0]);
        }
        if (i != 403 && i != 409) {
            this.f63087k = false;
            m5855b(true);
            m5856a(true);
        } else if (this.f63086j) {
            if (f63081e.mo3403b()) {
                f63081e.mo3394c("WebdavListener:Response Status: dav enabled, taking a stab at resolving put issue", new Object[0]);
            }
            m5855b(false);
            this.f63087k = true;
        } else {
            if (f63081e.mo3403b()) {
                f63081e.mo3394c("WebdavListener:Response Status: Webdav Disabled", new Object[0]);
            }
            m5855b(true);
            m5856a(true);
            this.f63087k = false;
        }
        super.mo5845a(eVar, i, eVar2);
    }

    @Override // org.eclipse.jetty.client.C20503j, org.eclipse.jetty.client.AbstractC20502i
    /* renamed from: d */
    public void mo5841d() throws IOException {
        this.f63085i = true;
        if (!this.f63087k) {
            super.mo5841d();
        } else if (!this.f63084h || !this.f63085i) {
            if (f63081e.mo3403b()) {
                f63081e.mo3394c("WebdavListener:Not ready, calling super", new Object[0]);
            }
            super.mo5841d();
        } else {
            try {
                if (m5970j()) {
                    m5856a(true);
                    m5855b(true);
                    this.f63084h = false;
                    this.f63085i = false;
                    this.f63082f.m5873b(this.f63083g);
                } else {
                    m5854c(false);
                    m5856a(true);
                    m5855b(true);
                    super.mo5841d();
                }
            } catch (IOException unused) {
                f63081e.mo3394c("WebdavListener:Complete:IOException: might not be dealing with dav server, delegate", new Object[0]);
                super.mo5841d();
            }
        }
    }

    @Override // org.eclipse.jetty.client.C20503j, org.eclipse.jetty.client.AbstractC20502i
    /* renamed from: b */
    public void mo5843b() throws IOException {
        this.f63084h = true;
        if (!this.f63087k) {
            super.mo5843b();
        } else if (!this.f63084h || !this.f63085i) {
            if (f63081e.mo3403b()) {
                f63081e.mo3394c("WebdavListener:Not ready, calling super", new Object[0]);
            }
            super.mo5843b();
        } else {
            try {
                if (m5970j()) {
                    m5856a(true);
                    m5855b(true);
                    this.f63084h = false;
                    this.f63085i = false;
                    this.f63082f.m5873b(this.f63083g);
                } else {
                    m5856a(true);
                    m5855b(true);
                    super.mo5843b();
                }
            } catch (IOException unused) {
                f63081e.mo3394c("WebdavListener:Complete:IOException: might not be dealing with dav server, delegate", new Object[0]);
                super.mo5843b();
            }
        }
    }

    /* renamed from: j */
    private boolean m5970j() throws IOException {
        int i;
        String uri = this.f63083g.getURI();
        String[] split = this.f63083g.getURI().split("/");
        int length = split.length;
        String c = C20977w.m2923c(uri);
        boolean z = false;
        int i2 = 0;
        while (c != null && !m5972a(c)) {
            i2++;
            c = C20977w.m2923c(c);
        }
        if (m5969k()) {
            while (true) {
                z = true;
                if (i2 <= 0) {
                    break;
                }
                StringBuilder sb = new StringBuilder();
                sb.append(c);
                sb.append("/");
                sb.append(split[(length - i2) - 1]);
                m5971b(sb.toString());
                c = c + "/" + split[i];
                i2--;
            }
        }
        return z;
    }

    /* renamed from: a */
    private boolean m5972a(String str) throws IOException {
        if (str == null) {
            System.out.println("have failed miserably");
            return false;
        }
        C20489b bVar = new C20489b();
        bVar.setAddress(this.f63083g.getAddress());
        bVar.setMethod("GET");
        bVar.setScheme(this.f63083g.getScheme());
        bVar.setEventListener(new C20485h(this.f63082f, bVar));
        bVar.setConfigureListeners(false);
        bVar.setRequestURI(str);
        this.f63082f.m5880a(bVar);
        try {
            bVar.waitForDone();
            return bVar.m5973a();
        } catch (InterruptedException e) {
            f63081e.mo3390d(e);
            return false;
        }
    }

    /* renamed from: b */
    private boolean m5971b(String str) throws IOException {
        C20488a aVar = new C20488a();
        aVar.setAddress(this.f63083g.getAddress());
        aVar.setMethod("MKCOL " + str + " HTTP/1.1");
        aVar.setScheme(this.f63083g.getScheme());
        aVar.setEventListener(new C20485h(this.f63082f, aVar));
        aVar.setConfigureListeners(false);
        aVar.setRequestURI(str);
        this.f63082f.m5880a(aVar);
        try {
            aVar.waitForDone();
            return aVar.m5974a();
        } catch (InterruptedException e) {
            f63081e.mo3390d(e);
            return false;
        }
    }

    /* renamed from: k */
    private boolean m5969k() throws IOException {
        C20491d dVar = new C20491d();
        dVar.setAddress(this.f63083g.getAddress());
        dVar.setMethod("OPTIONS");
        dVar.setScheme(this.f63083g.getScheme());
        dVar.setEventListener(new C20485h(this.f63082f, dVar));
        dVar.setConfigureListeners(false);
        dVar.setRequestURI(this.f63083g.getURI());
        this.f63082f.m5880a(dVar);
        try {
            dVar.m5968a();
            return dVar.m5967b();
        } catch (InterruptedException e) {
            f63081e.mo3390d(e);
            return false;
        }
    }
}
