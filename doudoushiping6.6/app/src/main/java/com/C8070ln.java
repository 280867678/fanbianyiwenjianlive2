package com;

import com.xiaomi.mipush.sdk.C16737c;
import java.io.EOFException;
import java.io.IOException;
import java.net.Proxy;
import org.eclipse.jetty.http.C20551j;
import org.eclipse.jetty.http.C20552k;

/* compiled from: ۖۖۢۖۢۖۖۢۢۖۖۖۢۖۢۢۢۖۖۢۖۢۖۖۖۖۖۢۖۖ */
/* renamed from: com.ln */
/* loaded from: classes6.dex */
public final class C8070ln implements AbstractC5197gb {

    /* renamed from: a */
    public final C4547eA f26249a;

    /* renamed from: b */
    public final C4377dQ f26250b;

    /* renamed from: c */
    public final AbstractC2609al f26251c;

    /* renamed from: d */
    public final AbstractC7633hz f26252d;

    /* renamed from: e */
    public int f26253e = 0;

    public C8070ln(C4547eA eAVar, C4377dQ dQVar, AbstractC2609al alVar, AbstractC7633hz hzVar) {
        this.f26249a = eAVar;
        this.f26250b = dQVar;
        this.f26251c = alVar;
        this.f26252d = hzVar;
    }

    /* renamed from: a */
    public AbstractC2608ak m43517a(long j) {
        if (this.f26253e == 4) {
            this.f26253e = 5;
            return new C8068ll(this, j);
        }
        StringBuilder a = C7565hQ.m44562a("state: ");
        a.append(this.f26253e);
        throw new IllegalStateException(a.toString());
    }

    @Override // com.AbstractC5197gb
    /* renamed from: a */
    public AbstractC3988ci mo33668a(C5177gH gHVar, long j) {
        if (C20551j.f63427b.equalsIgnoreCase(gHVar.f15411c.m57188a(C20552k.f63617g))) {
            if (this.f26253e == 1) {
                this.f26253e = 2;
                return new C8065li(this);
            }
            StringBuilder a = C7565hQ.m44562a("state: ");
            a.append(this.f26253e);
            throw new IllegalStateException(a.toString());
        } else if (j == -1) {
            throw new IllegalStateException("Cannot stream a request body without chunked encoding or a known content length!");
        } else if (this.f26253e == 1) {
            this.f26253e = 2;
            return new C8067lk(this, j);
        } else {
            StringBuilder a2 = C7565hQ.m44562a("state: ");
            a2.append(this.f26253e);
            throw new IllegalStateException(a2.toString());
        }
    }

    @Override // com.AbstractC5197gb
    /* renamed from: a */
    public void mo33670a() {
        this.f26252d.flush();
    }

    /* renamed from: a */
    public void m43516a(C3966cg cgVar, String str) {
        if (this.f26253e == 0) {
            this.f26252d.mo26147a(str).mo26147a("\r\n");
            int b = cgVar.m57187b();
            for (int i = 0; i < b; i++) {
                this.f26252d.mo26147a(cgVar.m57189a(i)).mo26147a(": ").mo26147a(cgVar.m57186b(i)).mo26147a("\r\n");
            }
            this.f26252d.mo26147a("\r\n");
            this.f26253e = 1;
            return;
        }
        StringBuilder a = C7565hQ.m44562a("state: ");
        a.append(this.f26253e);
        throw new IllegalStateException(a.toString());
    }

    @Override // com.AbstractC5197gb
    /* renamed from: b */
    public void mo33665b() {
        this.f26252d.flush();
    }

    /* renamed from: c */
    public C3966cg m43514c() {
        C3965cf cfVar = new C3965cf();
        while (true) {
            String d = this.f26251c.mo26136d();
            if (d.length() == 0) {
                return new C3966cg(cfVar);
            }
            if (((C4657ez) AbstractC4656ey.f13552a) != null) {
                int indexOf = d.indexOf(C16737c.f52579I, 1);
                if (indexOf != -1) {
                    cfVar.m57192a(d.substring(0, indexOf), d.substring(indexOf + 1));
                } else {
                    if (d.startsWith(C16737c.f52579I)) {
                        d = d.substring(1);
                    }
                    cfVar.f11649a.add("");
                    cfVar.f11649a.add(d.trim());
                }
            } else {
                throw null;
            }
        }
    }

    /* renamed from: a */
    public void m43515a(C4493dg dgVar) {
        C3991cl clVar = dgVar.f13127e;
        dgVar.f13127e = C3991cl.f11669d;
        clVar.mo55543a();
        clVar.mo55542b();
    }

    @Override // com.AbstractC5197gb
    /* renamed from: a */
    public AbstractC7953jc mo33667a(C7952jb jbVar) {
        AbstractC2608ak akVar;
        if (!C7609ht.m44337b(jbVar)) {
            akVar = m43517a(0L);
        } else {
            String a = jbVar.f25988f.m57188a(C20552k.f63617g);
            if (a == null) {
                a = null;
            }
            if (C20551j.f63427b.equalsIgnoreCase(a)) {
                C4490dd ddVar = jbVar.f25983a.f15409a;
                if (this.f26253e == 4) {
                    this.f26253e = 5;
                    akVar = new C8066lj(this, ddVar);
                } else {
                    StringBuilder a2 = C7565hQ.m44562a("state: ");
                    a2.append(this.f26253e);
                    throw new IllegalStateException(a2.toString());
                }
            } else {
                long a3 = C7609ht.m44341a(jbVar);
                if (a3 != -1) {
                    akVar = m43517a(a3);
                } else if (this.f26253e == 4) {
                    C4377dQ dQVar = this.f26250b;
                    if (dQVar != null) {
                        this.f26253e = 5;
                        dQVar.m55975c();
                        akVar = new C8069lm(this);
                    } else {
                        throw new IllegalStateException("streamAllocation == null");
                    }
                } else {
                    StringBuilder a4 = C7565hQ.m44562a("state: ");
                    a4.append(this.f26253e);
                    throw new IllegalStateException(a4.toString());
                }
            }
        }
        return new C7954jd(jbVar.f25988f, C5200ge.m52359a(akVar));
    }

    @Override // com.AbstractC5197gb
    /* renamed from: a */
    public C7734ja mo33666a(boolean z) {
        int i = this.f26253e;
        if (i == 1 || i == 3) {
            try {
                C8027kx a = C8027kx.m43581a(this.f26251c.mo26136d());
                C7734ja jaVar = new C7734ja();
                jaVar.f25673b = a.f26164a;
                jaVar.f25674c = a.f26165b;
                jaVar.f25675d = a.f26166c;
                jaVar.m44006a(m43514c());
                if (z && a.f26165b == 100) {
                    return null;
                }
                this.f26253e = 4;
                return jaVar;
            } catch (EOFException e) {
                StringBuilder a2 = C7565hQ.m44562a("unexpected end of stream on ");
                a2.append(this.f26250b);
                IOException iOException = new IOException(a2.toString());
                iOException.initCause(e);
                throw iOException;
            }
        } else {
            StringBuilder a3 = C7565hQ.m44562a("state: ");
            a3.append(this.f26253e);
            throw new IllegalStateException(a3.toString());
        }
    }

    @Override // com.AbstractC5197gb
    /* renamed from: a */
    public void mo33669a(C5177gH gHVar) {
        Proxy.Type type = this.f26250b.m55976b().f4540c.f26229b.type();
        StringBuilder sb = new StringBuilder();
        sb.append(gHVar.f15410b);
        sb.append(' ');
        if (!gHVar.f15409a.f13103a.equals("https") && type == Proxy.Type.HTTP) {
            sb.append(gHVar.f15409a);
        } else {
            sb.append(C11458rl.m33506a(gHVar.f15409a));
        }
        sb.append(" HTTP/1.1");
        m43516a(gHVar.f15411c, sb.toString());
    }
}
