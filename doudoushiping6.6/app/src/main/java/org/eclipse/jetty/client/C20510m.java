package org.eclipse.jetty.client;

import java.io.IOException;
import java.net.SocketTimeoutException;
import java.nio.channels.SelectionKey;
import java.nio.channels.SocketChannel;
import java.nio.channels.UnresolvedAddressException;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import javax.net.ssl.SSLEngine;
import org.eclipse.jetty.client.C20496g;
import org.eclipse.jetty.p561io.AbstractC20591d;
import org.eclipse.jetty.p561io.AbstractC20592e;
import org.eclipse.jetty.p561io.AbstractC20602l;
import org.eclipse.jetty.p561io.AbstractC20603m;
import org.eclipse.jetty.p561io.p562a.AbstractC20563a;
import org.eclipse.jetty.p561io.p562a.AbstractC20573i;
import org.eclipse.jetty.p561io.p562a.C20570h;
import org.eclipse.jetty.p561io.p562a.C20581j;
import org.eclipse.jetty.util.p573b.AbstractC20893e;
import org.eclipse.jetty.util.p573b.C20886b;
import org.eclipse.jetty.util.p574c.AbstractC20904e;
import org.eclipse.jetty.util.p574c.C20902d;
import org.eclipse.jetty.util.p577f.C20932c;
import org.eclipse.jetty.util.p579h.C20946e;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: org.eclipse.jetty.client.m */
/* loaded from: classes.dex */
public class C20510m extends C20886b implements C20496g.AbstractC20498a, AbstractC20893e {

    /* renamed from: a */
    private static final AbstractC20904e f63161a = C20902d.m3444a(C20510m.class);

    /* renamed from: b */
    private final C20496g f63162b;

    /* renamed from: c */
    private final C20512b f63163c = new C20512b();

    /* renamed from: d */
    private final Map<SocketChannel, C20946e.C20947a> f63164d = new ConcurrentHashMap();

    /* JADX INFO: Access modifiers changed from: package-private */
    public C20510m(C20496g gVar) {
        this.f63162b = gVar;
        m3491a((Object) this.f63162b, false);
        m3491a((Object) this.f63163c, true);
    }

    @Override // org.eclipse.jetty.client.C20496g.AbstractC20498a
    /* renamed from: a */
    public void mo5832a(C20500h hVar) throws IOException {
        SocketChannel socketChannel = null;
        try {
            SocketChannel open = SocketChannel.open();
            C20487b l = hVar.m5859o() ? hVar.m5861l() : hVar.m5878b();
            open.socket().setTcpNoDelay(true);
            if (this.f63162b.m5950a()) {
                open.socket().connect(l.m5975c(), this.f63162b.m5898r());
                open.configureBlocking(false);
                this.f63163c.m5561a(open, hVar);
                return;
            }
            open.configureBlocking(false);
            open.connect(l.m5975c());
            this.f63163c.m5561a(open, hVar);
            C20511a aVar = new C20511a(open, hVar);
            this.f63162b.m5937a(aVar, this.f63162b.m5898r());
            this.f63164d.put(open, aVar);
        } catch (IOException e) {
            if (0 != 0) {
                socketChannel.close();
            }
            hVar.m5887a(e);
        } catch (UnresolvedAddressException e2) {
            if (0 != 0) {
                socketChannel.close();
            }
            hVar.m5887a(e2);
        }
    }

    /* renamed from: org.eclipse.jetty.client.m$b */
    /* loaded from: classes.dex */
    class C20512b extends AbstractC20573i {

        /* renamed from: a */
        AbstractC20904e f63168a = C20510m.f63161a;

        @Override // org.eclipse.jetty.p561io.p562a.AbstractC20573i
        /* renamed from: a */
        protected void mo4543a(C20570h hVar) {
        }

        @Override // org.eclipse.jetty.p561io.p562a.AbstractC20573i
        /* renamed from: a */
        protected void mo4542a(AbstractC20602l lVar, AbstractC20603m mVar) {
        }

        @Override // org.eclipse.jetty.p561io.p562a.AbstractC20573i
        /* renamed from: b */
        protected void mo4541b(C20570h hVar) {
        }

        C20512b() {
        }

        @Override // org.eclipse.jetty.p561io.p562a.AbstractC20573i
        /* renamed from: a */
        public boolean mo4546a(Runnable runnable) {
            return C20510m.this.f63162b.f63101c.dispatch(runnable);
        }

        @Override // org.eclipse.jetty.p561io.p562a.AbstractC20573i
        /* renamed from: a */
        public AbstractC20563a mo4544a(SocketChannel socketChannel, AbstractC20591d dVar, Object obj) {
            return new C20492c(C20510m.this.f63162b.mo5159G(), C20510m.this.f63162b.mo5158H(), dVar);
        }

        @Override // org.eclipse.jetty.p561io.p562a.AbstractC20573i
        /* renamed from: a */
        protected C20570h mo4545a(SocketChannel socketChannel, AbstractC20573i.C20577c cVar, SelectionKey selectionKey) throws IOException {
            AbstractC20591d dVar;
            C20946e.C20947a aVar = (C20946e.C20947a) C20510m.this.f63164d.remove(socketChannel);
            if (aVar != null) {
                aVar.m3115e();
            }
            if (this.f63168a.mo3403b()) {
                this.f63168a.mo3394c("Channels with connection pending: {}", Integer.valueOf(C20510m.this.f63164d.size()));
            }
            C20500h hVar = (C20500h) selectionKey.attachment();
            C20570h hVar2 = new C20570h(socketChannel, cVar, selectionKey, (int) C20510m.this.f63162b.m5901o());
            if (hVar.m5872c()) {
                this.f63168a.mo3394c("secure to {}, proxied={}", socketChannel, Boolean.valueOf(hVar.m5859o()));
                dVar = new C20513c(hVar2, m5835b(socketChannel));
            } else {
                dVar = hVar2;
            }
            AbstractC20563a a = cVar.m5532b().mo4544a(socketChannel, dVar, selectionKey.attachment());
            dVar.mo4228a(a);
            AbstractC20473a aVar2 = (AbstractC20473a) a;
            aVar2.m6000a(hVar);
            if (hVar.m5872c() && !hVar.m5859o()) {
                ((C20513c) dVar).m5834a();
            }
            hVar.m5885a(aVar2);
            return hVar2;
        }

        /* renamed from: b */
        private synchronized SSLEngine m5835b(SocketChannel socketChannel) throws IOException {
            SSLEngine sSLEngine;
            C20932c n = C20510m.this.f63162b.m5903n();
            if (socketChannel != null) {
                sSLEngine = n.m3290a(socketChannel.socket().getInetAddress().getHostAddress(), socketChannel.socket().getPort());
            } else {
                sSLEngine = n.m3296O();
            }
            sSLEngine.setUseClientMode(true);
            sSLEngine.beginHandshake();
            return sSLEngine;
        }

        @Override // org.eclipse.jetty.p561io.p562a.AbstractC20573i
        /* renamed from: a */
        protected void mo5560a(SocketChannel socketChannel, Throwable th, Object obj) {
            C20946e.C20947a aVar = (C20946e.C20947a) C20510m.this.f63164d.remove(socketChannel);
            if (aVar != null) {
                aVar.m3115e();
            }
            if (obj instanceof C20500h) {
                ((C20500h) obj).m5887a(th);
            } else {
                super.mo5560a(socketChannel, th, obj);
            }
        }
    }

    /* renamed from: org.eclipse.jetty.client.m$a */
    /* loaded from: classes.dex */
    private class C20511a extends C20946e.C20947a {

        /* renamed from: b */
        private final SocketChannel f63166b;

        /* renamed from: i */
        private final C20500h f63167i;

        public C20511a(SocketChannel socketChannel, C20500h hVar) {
            this.f63166b = socketChannel;
            this.f63167i = hVar;
        }

        @Override // org.eclipse.jetty.util.p579h.C20946e.C20947a
        /* renamed from: a */
        public void mo3124a() {
            if (this.f63166b.isConnectionPending()) {
                C20510m.f63161a.mo3394c("Channel {} timed out while connecting, closing it", this.f63166b);
                try {
                    this.f63166b.close();
                } catch (IOException e) {
                    C20510m.f63161a.mo3390d(e);
                }
                this.f63167i.m5887a(new SocketTimeoutException());
            }
        }
    }

    /* renamed from: org.eclipse.jetty.client.m$c */
    /* loaded from: classes.dex */
    public static class C20513c implements AbstractC20591d {

        /* renamed from: a */
        AbstractC20591d f63170a;

        /* renamed from: b */
        SSLEngine f63171b;

        public C20513c(AbstractC20591d dVar, SSLEngine sSLEngine) throws IOException {
            this.f63171b = sSLEngine;
            this.f63170a = dVar;
        }

        /* renamed from: a */
        public void m5834a() {
            C20492c cVar = (C20492c) this.f63170a.mo4647b();
            C20581j jVar = new C20581j(this.f63171b, this.f63170a);
            this.f63170a.mo4228a(jVar);
            this.f63170a = jVar.m5509g();
            jVar.m5509g().mo4228a(cVar);
            C20510m.f63161a.mo3394c("upgrade {} to {} for {}", this, jVar, cVar);
        }

        @Override // org.eclipse.jetty.p561io.AbstractC20602l
        /* renamed from: b */
        public AbstractC20603m mo4647b() {
            return this.f63170a.mo4647b();
        }

        @Override // org.eclipse.jetty.p561io.AbstractC20602l
        /* renamed from: a */
        public void mo4228a(AbstractC20603m mVar) {
            this.f63170a.mo4228a(mVar);
        }

        @Override // org.eclipse.jetty.p561io.AbstractC20604n
        /* renamed from: c */
        public void mo4646c() throws IOException {
            this.f63170a.mo4646c();
        }

        @Override // org.eclipse.jetty.p561io.AbstractC20591d
        /* renamed from: d */
        public void mo5469d() {
            this.f63170a.mo5468e();
        }

        @Override // org.eclipse.jetty.p561io.AbstractC20591d
        /* renamed from: e */
        public void mo5468e() {
            this.f63170a.mo5468e();
        }

        @Override // org.eclipse.jetty.p561io.AbstractC20604n
        /* renamed from: f */
        public boolean mo5390f() {
            return this.f63170a.mo5390f();
        }

        @Override // org.eclipse.jetty.p561io.AbstractC20604n
        /* renamed from: g */
        public void mo4645g() throws IOException {
            this.f63170a.mo4645g();
        }

        @Override // org.eclipse.jetty.p561io.AbstractC20591d
        /* renamed from: h */
        public void mo5467h() {
            this.f63170a.mo5467h();
        }

        @Override // org.eclipse.jetty.p561io.AbstractC20604n
        /* renamed from: i */
        public boolean mo5389i() {
            return this.f63170a.mo5389i();
        }

        @Override // org.eclipse.jetty.p561io.AbstractC20604n
        /* renamed from: j */
        public void mo4644j() throws IOException {
            this.f63170a.mo4644j();
        }

        @Override // org.eclipse.jetty.p561io.AbstractC20604n
        /* renamed from: a */
        public int mo4648a(AbstractC20592e eVar) throws IOException {
            return this.f63170a.mo4648a(eVar);
        }

        @Override // org.eclipse.jetty.p561io.AbstractC20591d
        /* renamed from: k */
        public boolean mo5466k() {
            return this.f63170a.mo5466k();
        }

        @Override // org.eclipse.jetty.p561io.AbstractC20591d
        /* renamed from: l */
        public boolean mo5465l() {
            return this.f63170a.mo5465l();
        }

        @Override // org.eclipse.jetty.p561io.AbstractC20604n
        /* renamed from: b */
        public int mo4953b(AbstractC20592e eVar) throws IOException {
            return this.f63170a.mo4953b(eVar);
        }

        @Override // org.eclipse.jetty.p561io.AbstractC20591d
        /* renamed from: a */
        public void mo5472a(C20946e.C20947a aVar, long j) {
            this.f63170a.mo5472a(aVar, j);
        }

        @Override // org.eclipse.jetty.p561io.AbstractC20591d
        /* renamed from: a */
        public void mo5473a(C20946e.C20947a aVar) {
            this.f63170a.mo5473a(aVar);
        }

        @Override // org.eclipse.jetty.p561io.AbstractC20604n
        /* renamed from: a */
        public int mo4954a(AbstractC20592e eVar, AbstractC20592e eVar2, AbstractC20592e eVar3) throws IOException {
            return this.f63170a.mo4954a(eVar, eVar2, eVar3);
        }

        @Override // org.eclipse.jetty.p561io.AbstractC20604n
        /* renamed from: m */
        public String mo5388m() {
            return this.f63170a.mo5388m();
        }

        @Override // org.eclipse.jetty.p561io.AbstractC20604n
        /* renamed from: n */
        public String mo5387n() {
            return this.f63170a.mo5387n();
        }

        @Override // org.eclipse.jetty.p561io.AbstractC20604n
        /* renamed from: o */
        public int mo5386o() {
            return this.f63170a.mo5386o();
        }

        @Override // org.eclipse.jetty.p561io.AbstractC20604n
        /* renamed from: p */
        public String mo5385p() {
            return this.f63170a.mo5385p();
        }

        @Override // org.eclipse.jetty.p561io.AbstractC20604n
        /* renamed from: q */
        public String mo5384q() {
            return this.f63170a.mo5384q();
        }

        @Override // org.eclipse.jetty.p561io.AbstractC20604n
        /* renamed from: r */
        public int mo5383r() {
            return this.f63170a.mo5383r();
        }

        @Override // org.eclipse.jetty.p561io.AbstractC20604n
        /* renamed from: s */
        public boolean mo5382s() {
            return this.f63170a.mo5382s();
        }

        @Override // org.eclipse.jetty.p561io.AbstractC20604n
        /* renamed from: a */
        public boolean mo5392a(long j) throws IOException {
            return this.f63170a.mo5392a(j);
        }

        @Override // org.eclipse.jetty.p561io.AbstractC20604n
        /* renamed from: b */
        public boolean mo5391b(long j) throws IOException {
            return this.f63170a.mo5391b(j);
        }

        @Override // org.eclipse.jetty.p561io.AbstractC20604n
        /* renamed from: t */
        public boolean mo5381t() {
            return this.f63170a.mo5381t();
        }

        @Override // org.eclipse.jetty.p561io.AbstractC20604n
        /* renamed from: u */
        public Object mo5380u() {
            return this.f63170a.mo5380u();
        }

        @Override // org.eclipse.jetty.p561io.AbstractC20604n
        /* renamed from: v */
        public void mo5379v() throws IOException {
            this.f63170a.mo5379v();
        }

        @Override // org.eclipse.jetty.p561io.AbstractC20604n
        /* renamed from: w */
        public int mo5378w() {
            return this.f63170a.mo5378w();
        }

        @Override // org.eclipse.jetty.p561io.AbstractC20604n
        /* renamed from: a */
        public void mo5393a(int i) throws IOException {
            this.f63170a.mo5393a(i);
        }

        @Override // org.eclipse.jetty.p561io.AbstractC20591d
        /* renamed from: c */
        public void mo5470c(long j) {
            this.f63170a.mo5470c(j);
        }

        @Override // org.eclipse.jetty.p561io.AbstractC20591d
        /* renamed from: a */
        public void mo5471a(boolean z) {
            this.f63170a.mo5471a(z);
        }

        @Override // org.eclipse.jetty.p561io.AbstractC20591d
        /* renamed from: x */
        public boolean mo5464x() {
            return this.f63170a.mo5464x();
        }

        public String toString() {
            return "Upgradable:" + this.f63170a.toString();
        }
    }
}
