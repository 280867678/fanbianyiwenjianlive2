package org.eclipse.jetty.server.p568e;

import com.tencent.bugly.BuglyStrategy;
import java.io.IOException;
import java.nio.channels.SocketChannel;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLEngine;
import javax.net.ssl.SSLSession;
import org.eclipse.jetty.p561io.AbstractC20591d;
import org.eclipse.jetty.p561io.AbstractC20604n;
import org.eclipse.jetty.p561io.Buffers;
import org.eclipse.jetty.p561io.C20598i;
import org.eclipse.jetty.p561io.RuntimeIOException;
import org.eclipse.jetty.p561io.p562a.AbstractC20563a;
import org.eclipse.jetty.p561io.p562a.C20581j;
import org.eclipse.jetty.server.C20801s;
import org.eclipse.jetty.server.p565c.C20692f;
import org.eclipse.jetty.util.p577f.C20932c;

/* renamed from: org.eclipse.jetty.server.e.d */
/* loaded from: classes.dex */
public class C20723d extends C20692f implements AbstractC20722c {

    /* renamed from: f */
    private final C20932c f64466f;

    /* renamed from: g */
    private Buffers f64467g;

    public C20723d() {
        this(new C20932c(C20932c.f65179d));
        m5132g(BuglyStrategy.C12196a.MAX_USERDATA_VALUE_LENGTH);
    }

    public C20723d(C20932c cVar) {
        this.f64466f = cVar;
        mo3492a(this.f64466f);
        m4963e(false);
        m5132g(BuglyStrategy.C12196a.MAX_USERDATA_VALUE_LENGTH);
    }

    @Override // org.eclipse.jetty.server.p565c.C20692f, org.eclipse.jetty.server.AbstractC20662a, org.eclipse.jetty.server.AbstractC20741h
    /* renamed from: a */
    public void mo4612a(AbstractC20604n nVar, C20801s sVar) throws IOException {
        sVar.m4098z("https");
        super.mo4612a(nVar, sVar);
        C20720b.m4690a(((C20581j.C20584b) nVar).m5494a().getSession(), nVar, sVar);
    }

    @Override // org.eclipse.jetty.server.p568e.AbstractC20722c
    @Deprecated
    public boolean aa_() {
        return this.f64466f.m3224t();
    }

    @Override // org.eclipse.jetty.server.p568e.AbstractC20722c
    @Deprecated
    /* renamed from: d */
    public void mo4667d(boolean z) {
        this.f64466f.m3259e(z);
    }

    @Override // org.eclipse.jetty.server.p568e.AbstractC20722c
    @Deprecated
    /* renamed from: f */
    public String[] mo4665f() {
        return this.f64466f.m3271c();
    }

    @Override // org.eclipse.jetty.server.p568e.AbstractC20722c
    @Deprecated
    /* renamed from: a */
    public void mo4674a(String[] strArr) {
        this.f64466f.m3262d(strArr);
    }

    @Override // org.eclipse.jetty.server.p568e.AbstractC20722c
    @Deprecated
    /* renamed from: h */
    public String[] mo4662h() {
        return this.f64466f.m3265d();
    }

    @Override // org.eclipse.jetty.server.p568e.AbstractC20722c
    @Deprecated
    /* renamed from: b */
    public void mo4669b(String[] strArr) {
        this.f64466f.m3254f(strArr);
    }

    @Override // org.eclipse.jetty.server.p568e.AbstractC20722c
    @Deprecated
    /* renamed from: e_ */
    public void mo4666e_(String str) {
        this.f64466f.m3246i(str);
    }

    @Override // org.eclipse.jetty.server.p568e.AbstractC20722c
    @Deprecated
    /* renamed from: f_ */
    public void mo4664f_(String str) {
        this.f64466f.m3241k(str);
    }

    @Override // org.eclipse.jetty.server.p568e.AbstractC20722c
    @Deprecated
    /* renamed from: g_ */
    public void mo4663g_(String str) {
        this.f64466f.m3243j(str);
    }

    @Deprecated
    /* renamed from: aj */
    public String m4683aj() {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    /* renamed from: n */
    public void m4680n(String str) {
        throw new UnsupportedOperationException();
    }

    @Override // org.eclipse.jetty.server.p568e.AbstractC20722c
    @Deprecated
    public String ab_() {
        return this.f64466f.m3222v();
    }

    @Override // org.eclipse.jetty.server.p568e.AbstractC20722c
    @Deprecated
    /* renamed from: h_ */
    public void mo4661h_(String str) {
        this.f64466f.m3237m(str);
    }

    @Override // org.eclipse.jetty.server.p568e.AbstractC20722c
    @Deprecated
    /* renamed from: i_ */
    public void mo4660i_(String str) {
        this.f64466f.m3291a(str);
    }

    @Override // org.eclipse.jetty.server.p568e.AbstractC20722c
    @Deprecated
    public String ac_() {
        return this.f64466f.m3261e();
    }

    @Override // org.eclipse.jetty.server.p568e.AbstractC20722c
    @Deprecated
    /* renamed from: k */
    public String mo4658k() {
        return this.f64466f.m3250h();
    }

    @Override // org.eclipse.jetty.server.p568e.AbstractC20722c
    @Deprecated
    /* renamed from: r */
    public boolean mo4650r() {
        return this.f64466f.m3234o();
    }

    @Override // org.eclipse.jetty.server.p568e.AbstractC20722c
    @Deprecated
    public boolean ad_() {
        return this.f64466f.m3232p();
    }

    @Override // org.eclipse.jetty.server.p568e.AbstractC20722c
    @Deprecated
    /* renamed from: a */
    public void mo4675a(boolean z) {
        this.f64466f.m3283a(z);
    }

    @Override // org.eclipse.jetty.server.p568e.AbstractC20722c
    @Deprecated
    /* renamed from: b_ */
    public void mo4668b_(boolean z) {
        this.f64466f.m3274b(z);
    }

    @Override // org.eclipse.jetty.server.p568e.AbstractC20722c
    @Deprecated
    /* renamed from: j_ */
    public void mo4659j_(String str) {
        this.f64466f.m3264d(str);
    }

    @Override // org.eclipse.jetty.server.p568e.AbstractC20722c
    @Deprecated
    public String ae_() {
        return this.f64466f.m3223u();
    }

    @Override // org.eclipse.jetty.server.p568e.AbstractC20722c
    @Deprecated
    public String af_() {
        return this.f64466f.m3221w();
    }

    @Override // org.eclipse.jetty.server.p568e.AbstractC20722c
    @Deprecated
    public String ag_() {
        return this.f64466f.m3220x();
    }

    @Override // org.eclipse.jetty.server.p568e.AbstractC20722c
    @Deprecated
    public String ah_() {
        return this.f64466f.m3219y();
    }

    @Override // org.eclipse.jetty.server.p568e.AbstractC20722c
    @Deprecated
    public String ai_() {
        return this.f64466f.m3242k();
    }

    @Override // org.eclipse.jetty.server.p568e.AbstractC20722c
    @Deprecated
    public String aj_() {
        return this.f64466f.m3238m();
    }

    @Override // org.eclipse.jetty.server.p568e.AbstractC20722c
    @Deprecated
    /* renamed from: k_ */
    public void mo4657k_(String str) {
        this.f64466f.m3239l(str);
    }

    @Override // org.eclipse.jetty.server.p568e.AbstractC20722c
    @Deprecated
    /* renamed from: l_ */
    public void mo4655l_(String str) {
        this.f64466f.m3235n(str);
    }

    @Override // org.eclipse.jetty.server.p568e.AbstractC20722c
    @Deprecated
    /* renamed from: m_ */
    public void mo4653m_(String str) {
        this.f64466f.m3233o(str);
    }

    @Override // org.eclipse.jetty.server.p568e.AbstractC20722c
    @Deprecated
    /* renamed from: n_ */
    public void mo4651n_(String str) {
        this.f64466f.m3231p(str);
    }

    @Override // org.eclipse.jetty.server.p568e.AbstractC20722c
    @Deprecated
    /* renamed from: l */
    public void mo4656l(String str) {
        this.f64466f.m3256f(str);
    }

    @Override // org.eclipse.jetty.server.p568e.AbstractC20722c
    @Deprecated
    /* renamed from: m */
    public void mo4654m(String str) {
        this.f64466f.m3249h(str);
    }

    @Override // org.eclipse.jetty.server.p568e.AbstractC20722c
    @Deprecated
    /* renamed from: a */
    public void mo4677a(SSLContext sSLContext) {
        this.f64466f.m3286a(sSLContext);
    }

    @Override // org.eclipse.jetty.server.p568e.AbstractC20722c
    @Deprecated
    public SSLContext ak_() {
        return this.f64466f.m3308C();
    }

    @Override // org.eclipse.jetty.server.p568e.AbstractC20722c
    /* renamed from: b */
    public C20932c mo4670b() {
        return this.f64466f;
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

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.eclipse.jetty.server.p565c.C20692f
    /* renamed from: a */
    public AbstractC20563a mo4685a(SocketChannel socketChannel, AbstractC20591d dVar) {
        try {
            C20581j a = m4684a(dVar, m4686a(socketChannel));
            a.m5509g().mo4228a(m4681b(socketChannel, a.m5509g()));
            a.m5518a(this.f64466f.m3224t());
            return a;
        } catch (IOException e) {
            throw new RuntimeIOException(e);
        }
    }

    /* renamed from: b */
    protected AbstractC20563a m4681b(SocketChannel socketChannel, AbstractC20591d dVar) {
        return super.mo4685a(socketChannel, dVar);
    }

    /* renamed from: a */
    protected C20581j m4684a(AbstractC20591d dVar, SSLEngine sSLEngine) {
        return new C20581j(sSLEngine, dVar);
    }

    /* renamed from: a */
    protected SSLEngine m4686a(SocketChannel socketChannel) throws IOException {
        SSLEngine sSLEngine;
        if (socketChannel != null) {
            sSLEngine = this.f64466f.m3290a(socketChannel.socket().getInetAddress().getHostAddress(), socketChannel.socket().getPort());
        } else {
            sSLEngine = this.f64466f.m3296O();
        }
        sSLEngine.setUseClientMode(false);
        return sSLEngine;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.eclipse.jetty.server.p565c.C20692f, org.eclipse.jetty.server.AbstractC20662a, org.eclipse.jetty.util.p573b.C20886b, org.eclipse.jetty.util.p573b.AbstractC20884a
    public void doStart() throws Exception {
        this.f64466f.m3305F();
        this.f64466f.start();
        SSLEngine O = this.f64466f.m3296O();
        O.setUseClientMode(false);
        SSLSession session = O.getSession();
        this.f64467g = C20598i.m5408a(mo4949ag() ? Buffers.Type.DIRECT : Buffers.Type.INDIRECT, session.getApplicationBufferSize(), mo4949ag() ? Buffers.Type.DIRECT : Buffers.Type.INDIRECT, session.getApplicationBufferSize(), mo4949ag() ? Buffers.Type.DIRECT : Buffers.Type.INDIRECT, mo5157I());
        if (mo5108z() < session.getApplicationBufferSize()) {
            mo5127i(session.getApplicationBufferSize());
        }
        if (mo5109y() < session.getApplicationBufferSize()) {
            mo5130h(session.getApplicationBufferSize());
        }
        super.doStart();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.eclipse.jetty.server.AbstractC20662a, org.eclipse.jetty.util.p573b.C20886b, org.eclipse.jetty.util.p573b.AbstractC20884a
    public void doStop() throws Exception {
        this.f64467g = null;
        super.doStop();
    }

    /* renamed from: ak */
    public Buffers m4682ak() {
        return this.f64467g;
    }
}
