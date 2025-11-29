package org.eclipse.jetty.server.p568e;

import com.tencent.bugly.BuglyStrategy;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import javax.net.ssl.HandshakeCompletedEvent;
import javax.net.ssl.HandshakeCompletedListener;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLSocket;
import org.eclipse.jetty.p561io.AbstractC20592e;
import org.eclipse.jetty.p561io.AbstractC20603m;
import org.eclipse.jetty.p561io.AbstractC20604n;
import org.eclipse.jetty.p561io.RuntimeIOException;
import org.eclipse.jetty.p561io.bio.C20587a;
import org.eclipse.jetty.server.C20801s;
import org.eclipse.jetty.server.p563a.C20664a;
import org.eclipse.jetty.util.p574c.AbstractC20904e;
import org.eclipse.jetty.util.p574c.C20902d;
import org.eclipse.jetty.util.p577f.C20932c;

/* renamed from: org.eclipse.jetty.server.e.e */
/* loaded from: classes.dex */
public class C20724e extends C20664a implements AbstractC20722c {

    /* renamed from: h */
    private static final AbstractC20904e f64468h = C20902d.m3444a(C20724e.class);

    /* renamed from: i */
    private final C20932c f64469i;

    /* renamed from: j */
    private int f64470j;

    public C20724e() {
        this(new C20932c(C20932c.f65179d));
        m5132g(BuglyStrategy.C12196a.MAX_USERDATA_VALUE_LENGTH);
    }

    public C20724e(C20932c cVar) {
        this.f64470j = 0;
        this.f64469i = cVar;
    }

    @Override // org.eclipse.jetty.server.p568e.AbstractC20722c
    public boolean aa_() {
        return this.f64469i.m3224t();
    }

    @Override // org.eclipse.jetty.server.p568e.AbstractC20722c
    /* renamed from: d */
    public void mo4667d(boolean z) {
        this.f64469i.m3259e(z);
    }

    @Override // org.eclipse.jetty.server.p563a.C20664a, org.eclipse.jetty.server.AbstractC20662a
    /* renamed from: o */
    public void mo4230o(int i) throws IOException, InterruptedException {
        Socket accept = this.f64203x_.accept();
        mo4678a(accept);
        new C20725a(accept).mo4643x();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.eclipse.jetty.server.AbstractC20662a
    /* renamed from: a */
    public void mo4678a(Socket socket) throws IOException {
        super.mo4678a(socket);
    }

    @Override // org.eclipse.jetty.server.p563a.C20664a, org.eclipse.jetty.server.AbstractC20662a, org.eclipse.jetty.server.AbstractC20741h
    /* renamed from: a */
    public void mo4612a(AbstractC20604n nVar, C20801s sVar) throws IOException {
        super.mo4612a(nVar, sVar);
        sVar.m4098z("https");
        C20720b.m4690a(((SSLSocket) ((C20587a) nVar).mo5380u()).getSession(), nVar, sVar);
    }

    @Override // org.eclipse.jetty.server.p568e.AbstractC20722c
    @Deprecated
    /* renamed from: f */
    public String[] mo4665f() {
        return this.f64469i.m3271c();
    }

    @Override // org.eclipse.jetty.server.p568e.AbstractC20722c
    @Deprecated
    /* renamed from: h */
    public String[] mo4662h() {
        return this.f64469i.m3265d();
    }

    @Override // org.eclipse.jetty.server.p568e.AbstractC20722c
    @Deprecated
    public String ac_() {
        return this.f64469i.m3261e();
    }

    @Override // org.eclipse.jetty.server.p568e.AbstractC20722c
    @Deprecated
    /* renamed from: k */
    public String mo4658k() {
        return this.f64469i.m3250h();
    }

    @Override // org.eclipse.jetty.server.p568e.AbstractC20722c
    @Deprecated
    /* renamed from: r */
    public boolean mo4650r() {
        return this.f64469i.m3234o();
    }

    @Override // org.eclipse.jetty.server.p568e.AbstractC20722c
    @Deprecated
    public String ab_() {
        return this.f64469i.m3222v();
    }

    @Override // org.eclipse.jetty.server.p568e.AbstractC20722c
    @Deprecated
    public String ae_() {
        return this.f64469i.m3223u();
    }

    @Override // org.eclipse.jetty.server.p568e.AbstractC20722c
    @Deprecated
    public String af_() {
        return this.f64469i.m3221w();
    }

    @Override // org.eclipse.jetty.server.p568e.AbstractC20722c
    @Deprecated
    public String ag_() {
        return this.f64469i.m3220x();
    }

    @Override // org.eclipse.jetty.server.p568e.AbstractC20722c
    @Deprecated
    public String ah_() {
        return this.f64469i.m3219y();
    }

    @Override // org.eclipse.jetty.server.p568e.AbstractC20722c
    @Deprecated
    public String ai_() {
        return this.f64469i.m3242k();
    }

    @Override // org.eclipse.jetty.server.p568e.AbstractC20722c
    /* renamed from: b */
    public C20932c mo4670b() {
        return this.f64469i;
    }

    @Override // org.eclipse.jetty.server.p568e.AbstractC20722c
    @Deprecated
    public String aj_() {
        return this.f64469i.m3238m();
    }

    @Override // org.eclipse.jetty.server.p568e.AbstractC20722c
    @Deprecated
    public boolean ad_() {
        return this.f64469i.m3232p();
    }

    @Override // org.eclipse.jetty.server.AbstractC20662a, org.eclipse.jetty.server.AbstractC20741h
    /* renamed from: b */
    public boolean mo4607b(C20801s sVar) {
        int l = mo4596l();
        return l == 0 || l == sVar.mo4126k();
    }

    @Override // org.eclipse.jetty.server.AbstractC20662a, org.eclipse.jetty.server.AbstractC20741h
    /* renamed from: a */
    public boolean mo4611a(C20801s sVar) {
        int o = mo4594o();
        return o == 0 || o == sVar.mo4126k();
    }

    @Override // org.eclipse.jetty.server.p563a.C20664a, org.eclipse.jetty.server.AbstractC20741h
    /* renamed from: Z_ */
    public void mo4239Z_() throws IOException {
        this.f64469i.m3305F();
        try {
            this.f64469i.start();
            super.mo4239Z_();
        } catch (Exception e) {
            throw new RuntimeIOException(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.eclipse.jetty.server.p563a.C20664a, org.eclipse.jetty.server.AbstractC20662a, org.eclipse.jetty.util.p573b.C20886b, org.eclipse.jetty.util.p573b.AbstractC20884a
    public void doStart() throws Exception {
        this.f64469i.m3305F();
        this.f64469i.start();
        super.doStart();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.eclipse.jetty.server.p563a.C20664a, org.eclipse.jetty.server.AbstractC20662a, org.eclipse.jetty.util.p573b.C20886b, org.eclipse.jetty.util.p573b.AbstractC20884a
    public void doStop() throws Exception {
        this.f64469i.stop();
        super.doStop();
    }

    @Override // org.eclipse.jetty.server.p563a.C20664a
    /* renamed from: a */
    protected ServerSocket mo4679a(String str, int i, int i2) throws IOException {
        return this.f64469i.m3289a(str, i, i2);
    }

    @Override // org.eclipse.jetty.server.p568e.AbstractC20722c
    @Deprecated
    /* renamed from: a */
    public void mo4674a(String[] strArr) {
        this.f64469i.m3262d(strArr);
    }

    @Override // org.eclipse.jetty.server.p568e.AbstractC20722c
    @Deprecated
    /* renamed from: b */
    public void mo4669b(String[] strArr) {
        this.f64469i.m3254f(strArr);
    }

    @Override // org.eclipse.jetty.server.p568e.AbstractC20722c
    @Deprecated
    /* renamed from: g_ */
    public void mo4663g_(String str) {
        this.f64469i.m3243j(str);
    }

    @Override // org.eclipse.jetty.server.p568e.AbstractC20722c
    @Deprecated
    /* renamed from: i_ */
    public void mo4660i_(String str) {
        this.f64469i.m3291a(str);
    }

    @Override // org.eclipse.jetty.server.p568e.AbstractC20722c
    @Deprecated
    /* renamed from: j_ */
    public void mo4659j_(String str) {
        this.f64469i.m3264d(str);
    }

    @Override // org.eclipse.jetty.server.p568e.AbstractC20722c
    @Deprecated
    /* renamed from: a */
    public void mo4675a(boolean z) {
        this.f64469i.m3283a(z);
    }

    @Override // org.eclipse.jetty.server.p568e.AbstractC20722c
    @Deprecated
    /* renamed from: e_ */
    public void mo4666e_(String str) {
        this.f64469i.m3246i(str);
    }

    @Override // org.eclipse.jetty.server.p568e.AbstractC20722c
    @Deprecated
    /* renamed from: f_ */
    public void mo4664f_(String str) {
        this.f64469i.m3241k(str);
    }

    @Override // org.eclipse.jetty.server.p568e.AbstractC20722c
    @Deprecated
    /* renamed from: h_ */
    public void mo4661h_(String str) {
        this.f64469i.m3237m(str);
    }

    @Override // org.eclipse.jetty.server.p568e.AbstractC20722c
    @Deprecated
    /* renamed from: k_ */
    public void mo4657k_(String str) {
        this.f64469i.m3239l(str);
    }

    @Override // org.eclipse.jetty.server.p568e.AbstractC20722c
    @Deprecated
    /* renamed from: l_ */
    public void mo4655l_(String str) {
        this.f64469i.m3235n(str);
    }

    @Override // org.eclipse.jetty.server.p568e.AbstractC20722c
    @Deprecated
    /* renamed from: m_ */
    public void mo4653m_(String str) {
        this.f64469i.m3233o(str);
    }

    @Override // org.eclipse.jetty.server.p568e.AbstractC20722c
    @Deprecated
    /* renamed from: n_ */
    public void mo4651n_(String str) {
        this.f64469i.m3231p(str);
    }

    @Override // org.eclipse.jetty.server.p568e.AbstractC20722c
    @Deprecated
    /* renamed from: l */
    public void mo4656l(String str) {
        this.f64469i.m3256f(str);
    }

    @Override // org.eclipse.jetty.server.p568e.AbstractC20722c
    @Deprecated
    /* renamed from: m */
    public void mo4654m(String str) {
        this.f64469i.m3249h(str);
    }

    @Override // org.eclipse.jetty.server.p568e.AbstractC20722c
    @Deprecated
    /* renamed from: a */
    public void mo4677a(SSLContext sSLContext) {
        this.f64469i.m3286a(sSLContext);
    }

    @Override // org.eclipse.jetty.server.p568e.AbstractC20722c
    @Deprecated
    public SSLContext ak_() {
        return this.f64469i.m3308C();
    }

    @Override // org.eclipse.jetty.server.p568e.AbstractC20722c
    @Deprecated
    /* renamed from: b_ */
    public void mo4668b_(boolean z) {
        this.f64469i.m3274b(z);
    }

    /* renamed from: r */
    public void m4649r(int i) {
        this.f64470j = i;
    }

    /* renamed from: ah */
    public int m4673ah() {
        return this.f64470j;
    }

    /* renamed from: org.eclipse.jetty.server.e.e$a */
    /* loaded from: classes.dex */
    public class C20725a extends C20664a.RunnableC20665a {
        @Override // org.eclipse.jetty.server.p563a.C20664a.RunnableC20665a, org.eclipse.jetty.p561io.bio.C20588b, org.eclipse.jetty.p561io.AbstractC20604n
        /* renamed from: a */
        public /* bridge */ /* synthetic */ int mo4648a(AbstractC20592e eVar) throws IOException {
            return super.mo4648a(eVar);
        }

        @Override // org.eclipse.jetty.server.p563a.C20664a.RunnableC20665a, org.eclipse.jetty.p561io.AbstractC20602l
        /* renamed from: a */
        public /* bridge */ /* synthetic */ void mo4228a(AbstractC20603m mVar) {
            super.mo4228a(mVar);
        }

        @Override // org.eclipse.jetty.server.p563a.C20664a.RunnableC20665a, org.eclipse.jetty.p561io.AbstractC20602l
        /* renamed from: b */
        public /* bridge */ /* synthetic */ AbstractC20603m mo4647b() {
            return super.mo4647b();
        }

        @Override // org.eclipse.jetty.server.p563a.C20664a.RunnableC20665a, org.eclipse.jetty.p561io.bio.C20587a, org.eclipse.jetty.p561io.bio.C20588b, org.eclipse.jetty.p561io.AbstractC20604n
        /* renamed from: j */
        public /* bridge */ /* synthetic */ void mo4644j() throws IOException {
            super.mo4644j();
        }

        @Override // org.eclipse.jetty.server.p563a.C20664a.RunnableC20665a
        /* renamed from: x */
        public /* bridge */ /* synthetic */ void mo4643x() throws IOException {
            super.mo4643x();
        }

        public C20725a(Socket socket) throws IOException {
            super(socket);
        }

        @Override // org.eclipse.jetty.p561io.bio.C20587a, org.eclipse.jetty.p561io.bio.C20588b, org.eclipse.jetty.p561io.AbstractC20604n
        /* renamed from: c */
        public void mo4646c() throws IOException {
            mo4644j();
        }

        @Override // org.eclipse.jetty.p561io.bio.C20587a, org.eclipse.jetty.p561io.bio.C20588b, org.eclipse.jetty.p561io.AbstractC20604n
        /* renamed from: g */
        public void mo4645g() throws IOException {
            mo4644j();
        }

        @Override // org.eclipse.jetty.server.p563a.C20664a.RunnableC20665a, java.lang.Runnable
        public void run() {
            try {
                int ah = C20724e.this.m4673ah();
                int soTimeout = this.f64205j.getSoTimeout();
                if (ah > 0) {
                    this.f64205j.setSoTimeout(ah);
                }
                final SSLSocket sSLSocket = (SSLSocket) this.f64205j;
                sSLSocket.addHandshakeCompletedListener(new HandshakeCompletedListener() { // from class: org.eclipse.jetty.server.e.e.a.1

                    /* renamed from: a */
                    boolean f64472a = false;

                    @Override // javax.net.ssl.HandshakeCompletedListener
                    public void handshakeCompleted(HandshakeCompletedEvent handshakeCompletedEvent) {
                        if (!this.f64472a) {
                            this.f64472a = true;
                        } else if (!C20724e.this.f64469i.m3224t()) {
                            AbstractC20904e eVar = C20724e.f64468h;
                            eVar.mo3414a("SSL renegotiate denied: " + sSLSocket, new Object[0]);
                            try {
                                sSLSocket.close();
                            } catch (IOException e) {
                                C20724e.f64468h.mo3407a(e);
                            }
                        }
                    }
                });
                sSLSocket.startHandshake();
                if (ah > 0) {
                    this.f64205j.setSoTimeout(soTimeout);
                }
                super.run();
            } catch (SSLException e) {
                C20724e.f64468h.mo3393c(e);
                try {
                    mo4644j();
                } catch (IOException e2) {
                    C20724e.f64468h.mo3390d(e2);
                }
            } catch (IOException e3) {
                C20724e.f64468h.mo3393c(e3);
                try {
                    mo4644j();
                } catch (IOException e4) {
                    C20724e.f64468h.mo3390d(e4);
                }
            }
        }
    }

    @Deprecated
    /* renamed from: ai */
    public String m4672ai() {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    /* renamed from: n */
    public void m4652n(String str) {
        throw new UnsupportedOperationException();
    }
}
