package org.eclipse.jetty.server;

import java.io.IOException;
import org.eclipse.jetty.http.AbstractC20532c;
import org.eclipse.jetty.http.AbstractC20561s;
import org.eclipse.jetty.http.HttpException;
import org.eclipse.jetty.p561io.AbstractC20603m;
import org.eclipse.jetty.p561io.AbstractC20604n;
import org.eclipse.jetty.util.p574c.AbstractC20904e;
import org.eclipse.jetty.util.p574c.C20902d;

/* renamed from: org.eclipse.jetty.server.g */
/* loaded from: classes.dex */
public class C20740g extends AbstractC20675b {

    /* renamed from: p */
    private static final AbstractC20904e f64480p = C20902d.m3444a(C20740g.class);

    public C20740g(AbstractC20741h hVar, AbstractC20604n nVar, C20810w wVar) {
        super(hVar, nVar, wVar);
    }

    public C20740g(AbstractC20741h hVar, AbstractC20604n nVar, C20810w wVar, AbstractC20561s sVar, AbstractC20532c cVar, C20801s sVar2) {
        super(hVar, nVar, wVar, sVar, cVar, sVar2);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.eclipse.jetty.server.AbstractC20675b
    /* renamed from: x */
    public void mo4637x() throws IOException {
        super.mo4637x();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v19, types: [org.eclipse.jetty.io.m] */
    /* JADX WARN: Type inference failed for: r4v37, types: [org.eclipse.jetty.io.m] */
    @Override // org.eclipse.jetty.server.AbstractC20675b, org.eclipse.jetty.p561io.AbstractC20603m
    /* renamed from: c */
    public AbstractC20603m mo4533c() throws IOException {
        AbstractC20604n nVar;
        ?? r4;
        ?? r42;
        try {
            m5051a((AbstractC20675b) this);
            C20740g gVar = this;
            while (this.f63967j.mo5381t() && gVar == this) {
                try {
                    if (!this.f64234d.mo5597h() && !this.f63967j.mo5389i()) {
                        this.f64234d.mo5594l();
                    }
                    if (this.f64238h.mo5753m() && !this.f64238h.mo5755k() && !this.f63967j.mo5390f()) {
                        this.f64238h.mo5650w();
                    }
                    this.f63967j.mo5379v();
                    if (this.f64234d.mo5597h() && this.f64238h.mo5755k()) {
                        mo4937w();
                        if (this.f64240k.mo3964T_() == 101 && (r42 = (AbstractC20603m) this.f64236f.mo3907a("org.eclipse.jetty.io.Connection")) != 0) {
                            gVar = r42;
                        }
                        if (!this.f64238h.mo5752o() && !this.f63967j.mo5390f()) {
                            f64480p.mo3414a("Safety net oshut!!! Please open a bugzilla", new Object[0]);
                            this.f63967j.mo4646c();
                        }
                    }
                } catch (HttpException e) {
                    if (f64480p.mo3403b()) {
                        AbstractC20904e eVar = f64480p;
                        eVar.mo3394c("uri=" + this.f64233c, new Object[0]);
                        AbstractC20904e eVar2 = f64480p;
                        eVar2.mo3394c("fields=" + this.f64235e, new Object[0]);
                        f64480p.mo3393c(e);
                    }
                    this.f64238h.mo5766a(e.getStatus(), e.getReason(), null, true);
                    this.f64234d.mo5593o();
                    this.f63967j.mo4646c();
                    if (this.f64234d.mo5597h() && this.f64238h.mo5755k()) {
                        mo4937w();
                        if (this.f64240k.mo3964T_() == 101 && (r4 = (AbstractC20603m) this.f64236f.mo3907a("org.eclipse.jetty.io.Connection")) != 0) {
                            gVar = r4;
                        }
                        if (!this.f64238h.mo5752o() && !this.f63967j.mo5390f()) {
                            f64480p.mo3414a("Safety net oshut!!! Please open a bugzilla", new Object[0]);
                            this.f63967j.mo4646c();
                        }
                    }
                    if (this.f63967j.mo5389i() && this.f64238h.mo5754l() && !this.f64236f.m4190X().mo4985i()) {
                        nVar = this.f63967j;
                    }
                }
                if (this.f63967j.mo5389i() && this.f64238h.mo5754l() && !this.f64236f.m4190X().mo4985i()) {
                    nVar = this.f63967j;
                    nVar.mo4644j();
                }
            }
            return gVar;
        } finally {
            m5051a((AbstractC20675b) null);
            this.f64234d.mo5592p();
            this.f64238h.mo5758e();
        }
    }
}
