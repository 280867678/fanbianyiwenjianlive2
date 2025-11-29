package org.eclipse.jetty.client;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.Socket;
import javax.net.SocketFactory;
import org.eclipse.jetty.client.C20496g;
import org.eclipse.jetty.p561io.AbstractC20603m;
import org.eclipse.jetty.p561io.bio.C20587a;
import org.eclipse.jetty.util.p573b.AbstractC20884a;
import org.eclipse.jetty.util.p574c.AbstractC20904e;
import org.eclipse.jetty.util.p574c.C20902d;

/* renamed from: org.eclipse.jetty.client.n */
/* loaded from: classes.dex */
class C20514n extends AbstractC20884a implements C20496g.AbstractC20498a {

    /* renamed from: a */
    private static final AbstractC20904e f63172a = C20902d.m3444a(C20514n.class);

    /* renamed from: b */
    private final C20496g f63173b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C20514n(C20496g gVar) {
        this.f63173b = gVar;
    }

    @Override // org.eclipse.jetty.client.C20496g.AbstractC20498a
    /* renamed from: a */
    public void mo5832a(final C20500h hVar) throws IOException {
        Socket N = hVar.m5872c() ? this.f63173b.m5903n().m3297N() : SocketFactory.getDefault().createSocket();
        N.setSoTimeout(0);
        N.setTcpNoDelay(true);
        N.connect((hVar.m5859o() ? hVar.m5861l() : hVar.m5878b()).m5975c(), this.f63173b.m5898r());
        final C20493d dVar = new C20493d(this.f63173b.mo5159G(), this.f63173b.mo5158H(), new C20587a(N));
        dVar.m6000a(hVar);
        hVar.m5885a(dVar);
        this.f63173b.m5935b().dispatch(new Runnable() { // from class: org.eclipse.jetty.client.n.1
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:9:0x0014 -> B:17:0x003e). Please submit an issue!!! */
            @Override // java.lang.Runnable
            public void run() {
                try {
                    try {
                        try {
                            AbstractC20603m mVar = dVar;
                            while (true) {
                                AbstractC20603m c = mVar.mo4533c();
                                if (c != mVar) {
                                    mVar = c;
                                } else {
                                    hVar.m5883a(dVar, true);
                                    return;
                                }
                            }
                        } catch (IOException e) {
                            C20514n.f63172a.mo3393c(e);
                        }
                    } catch (IOException e2) {
                        if (e2 instanceof InterruptedIOException) {
                            C20514n.f63172a.mo3390d(e2);
                        } else {
                            C20514n.f63172a.mo3393c(e2);
                            hVar.m5875b(e2);
                        }
                        hVar.m5883a(dVar, true);
                    }
                } catch (Throwable th) {
                    try {
                        hVar.m5883a(dVar, true);
                    } catch (IOException e3) {
                        C20514n.f63172a.mo3393c(e3);
                    }
                    throw th;
                }
            }
        });
    }
}
