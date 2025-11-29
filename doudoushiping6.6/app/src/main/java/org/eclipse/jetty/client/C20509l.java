package org.eclipse.jetty.client;

import java.io.IOException;
import org.eclipse.jetty.http.C20552k;
import org.eclipse.jetty.p561io.AbstractC20592e;

/* renamed from: org.eclipse.jetty.client.l */
/* loaded from: classes.dex */
public class C20509l extends C20503j {

    /* renamed from: e */
    private final C20504k f63154e;

    /* renamed from: f */
    private C20500h f63155f;

    /* renamed from: g */
    private String f63156g;

    /* renamed from: h */
    private int f63157h;

    /* renamed from: i */
    private boolean f63158i;

    /* renamed from: j */
    private boolean f63159j;

    /* renamed from: k */
    private boolean f63160k;

    public C20509l(C20500h hVar, C20504k kVar) {
        super(kVar.getEventListener(), true);
        this.f63155f = hVar;
        this.f63154e = kVar;
    }

    @Override // org.eclipse.jetty.client.C20503j, org.eclipse.jetty.client.AbstractC20502i
    /* renamed from: a */
    public void mo5845a(AbstractC20592e eVar, int i, AbstractC20592e eVar2) throws IOException {
        this.f63160k = (i == 301 || i == 302) && this.f63157h < this.f63155f.m5891a().m5892x();
        if (this.f63160k) {
            m5856a(false);
            m5855b(false);
        }
        super.mo5845a(eVar, i, eVar2);
    }

    @Override // org.eclipse.jetty.client.C20503j, org.eclipse.jetty.client.AbstractC20502i
    /* renamed from: a */
    public void mo5844a(AbstractC20592e eVar, AbstractC20592e eVar2) throws IOException {
        if (this.f63160k && C20552k.f63577bt.m5423d(eVar) == 45) {
            this.f63156g = eVar2.toString();
        }
        super.mo5844a(eVar, eVar2);
    }

    @Override // org.eclipse.jetty.client.C20503j, org.eclipse.jetty.client.AbstractC20502i
    /* renamed from: b */
    public void mo5843b() throws IOException {
        this.f63158i = true;
        if (m5839j()) {
            super.mo5843b();
        }
    }

    @Override // org.eclipse.jetty.client.C20503j, org.eclipse.jetty.client.AbstractC20502i
    /* renamed from: d */
    public void mo5841d() throws IOException {
        this.f63159j = true;
        if (m5839j()) {
            super.mo5841d();
        }
    }

    /* renamed from: j */
    public boolean m5839j() throws IOException {
        if (!this.f63160k || !this.f63158i || !this.f63159j) {
            return true;
        }
        String str = this.f63156g;
        if (str != null) {
            if (str.indexOf("://") > 0) {
                this.f63154e.setURL(this.f63156g);
            } else {
                this.f63154e.setRequestURI(this.f63156g);
            }
            boolean equals = "https".equals(String.valueOf(this.f63154e.getScheme()));
            C20500h a = this.f63155f.m5891a().m5942a(this.f63154e.getAddress(), equals);
            C20500h hVar = this.f63155f;
            if (hVar == a) {
                hVar.m5873b(this.f63154e);
            } else {
                AbstractC20502i iVar = this;
                while (iVar instanceof C20503j) {
                    iVar = ((C20503j) iVar).m5853g();
                }
                this.f63154e.getEventListener().mo5840f();
                this.f63154e.reset();
                this.f63154e.setEventListener(iVar);
                C20487b address = this.f63154e.getAddress();
                int b = address.m5976b();
                StringBuilder sb = new StringBuilder(64);
                sb.append(address.m5978a());
                if ((b != 80 || equals) && (b != 443 || !equals)) {
                    sb.append(':');
                    sb.append(b);
                }
                this.f63154e.setRequestHeader("Host", sb.toString());
                a.m5880a(this.f63154e);
            }
            return false;
        }
        m5854c(false);
        return true;
    }

    @Override // org.eclipse.jetty.client.C20503j, org.eclipse.jetty.client.AbstractC20502i
    /* renamed from: f */
    public void mo5840f() {
        this.f63160k = false;
        this.f63157h++;
        m5856a(true);
        m5855b(true);
        this.f63158i = false;
        this.f63159j = false;
        super.mo5840f();
    }

    @Override // org.eclipse.jetty.client.C20503j, org.eclipse.jetty.client.AbstractC20502i
    /* renamed from: a */
    public void mo5846a(Throwable th) {
        m5856a(true);
        m5855b(true);
        super.mo5846a(th);
    }

    @Override // org.eclipse.jetty.client.C20503j, org.eclipse.jetty.client.AbstractC20502i
    /* renamed from: b */
    public void mo5842b(Throwable th) {
        m5856a(true);
        m5855b(true);
        super.mo5842b(th);
    }
}
