package org.eclipse.jetty.server.handler;

import java.io.IOException;
import org.eclipse.jetty.server.AbstractC20789k;
import org.eclipse.jetty.server.C20810w;
import org.eclipse.jetty.util.p573b.C20886b;
import org.eclipse.jetty.util.p574c.AbstractC20904e;
import org.eclipse.jetty.util.p574c.C20902d;

/* renamed from: org.eclipse.jetty.server.handler.a */
/* loaded from: classes.dex */
public abstract class AbstractC20742a extends C20886b implements AbstractC20789k {

    /* renamed from: a */
    private static final AbstractC20904e f64481a = C20902d.m3444a(AbstractC20742a.class);

    /* renamed from: b */
    private C20810w f64482b;

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.eclipse.jetty.util.p573b.C20886b, org.eclipse.jetty.util.p573b.AbstractC20884a
    public void doStart() throws Exception {
        f64481a.mo3394c("starting {}", this);
        super.doStart();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.eclipse.jetty.util.p573b.C20886b, org.eclipse.jetty.util.p573b.AbstractC20884a
    public void doStop() throws Exception {
        f64481a.mo3394c("stopping {}", this);
        super.doStop();
    }

    /* renamed from: a */
    public void mo3754a(C20810w wVar) {
        C20810w wVar2 = this.f64482b;
        if (!(wVar2 == null || wVar2 == wVar)) {
            wVar2.m4015b().m3471b(this);
        }
        this.f64482b = wVar;
        C20810w wVar3 = this.f64482b;
        if (wVar3 != null && wVar3 != wVar2) {
            wVar3.m4015b().m3478a(this);
        }
    }

    @Override // org.eclipse.jetty.server.AbstractC20789k
    /* renamed from: X_ */
    public C20810w mo4259X_() {
        return this.f64482b;
    }

    @Override // org.eclipse.jetty.util.p573b.C20886b, org.eclipse.jetty.util.p573b.AbstractC20892d, org.eclipse.jetty.server.AbstractC20789k
    /* renamed from: q */
    public void mo3455q() {
        if (isStopped()) {
            super.mo3455q();
            C20810w wVar = this.f64482b;
            if (wVar != null) {
                wVar.m4015b().m3471b(this);
                return;
            }
            return;
        }
        throw new IllegalStateException("!STOPPED");
    }

    @Override // org.eclipse.jetty.util.p573b.C20886b
    /* renamed from: a */
    public void mo3495a(Appendable appendable) throws IOException {
        appendable.append(toString()).append(" - ").append(getState()).append('\n');
    }
}
