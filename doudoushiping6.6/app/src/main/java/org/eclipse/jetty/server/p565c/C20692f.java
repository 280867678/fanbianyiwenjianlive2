package org.eclipse.jetty.server.p565c;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.nio.channels.SelectionKey;
import java.nio.channels.ServerSocketChannel;
import java.nio.channels.SocketChannel;
import org.eclipse.jetty.p561io.AbstractC20591d;
import org.eclipse.jetty.p561io.AbstractC20602l;
import org.eclipse.jetty.p561io.AbstractC20603m;
import org.eclipse.jetty.p561io.AbstractC20604n;
import org.eclipse.jetty.p561io.p562a.AbstractC20563a;
import org.eclipse.jetty.p561io.p562a.AbstractC20573i;
import org.eclipse.jetty.p561io.p562a.C20570h;
import org.eclipse.jetty.server.C20695d;
import org.eclipse.jetty.server.C20801s;
import org.eclipse.jetty.util.p579h.AbstractC20944d;

/* renamed from: org.eclipse.jetty.server.c.f */
/* loaded from: classes.dex */
public class C20692f extends AbstractC20685a {

    /* renamed from: f */
    private int f64304f;

    /* renamed from: g */
    private int f64305g;

    /* renamed from: h */
    private int f64306h = -1;

    /* renamed from: i */
    private final AbstractC20573i f64307i = new C20694a();

    /* renamed from: s_ */
    protected ServerSocketChannel f64308s_;

    public C20692f() {
        this.f64307i.m5564a(mo4602e());
        m3491a((Object) this.f64307i, true);
        m5134f(Math.max(1, (Runtime.getRuntime().availableProcessors() + 3) / 4));
    }

    @Override // org.eclipse.jetty.server.AbstractC20662a
    /* renamed from: a */
    public void mo4942a(AbstractC20944d dVar) {
        super.mo4942a(dVar);
        mo3485b(this.f64307i);
        m3491a((Object) this.f64307i, true);
    }

    @Override // org.eclipse.jetty.server.AbstractC20662a
    /* renamed from: o */
    public void mo4230o(int i) throws IOException {
        ServerSocketChannel serverSocketChannel;
        synchronized (this) {
            serverSocketChannel = this.f64308s_;
        }
        if (serverSocketChannel != null && serverSocketChannel.isOpen() && this.f64307i.isStarted()) {
            SocketChannel accept = serverSocketChannel.accept();
            accept.configureBlocking(false);
            mo4678a(accept.socket());
            this.f64307i.m5562a(accept);
        }
    }

    @Override // org.eclipse.jetty.server.AbstractC20741h
    /* renamed from: ad */
    public void mo4236ad() throws IOException {
        synchronized (this) {
            if (this.f64308s_ != null) {
                mo3485b(this.f64308s_);
                if (this.f64308s_.isOpen()) {
                    this.f64308s_.close();
                }
            }
            this.f64308s_ = null;
            this.f64306h = -2;
        }
    }

    @Override // org.eclipse.jetty.server.AbstractC20662a, org.eclipse.jetty.server.AbstractC20741h
    /* renamed from: a */
    public void mo4612a(AbstractC20604n nVar, C20801s sVar) throws IOException {
        sVar.m4185a(System.currentTimeMillis());
        nVar.mo5393a(this.f64188t_);
        super.mo4612a(nVar, sVar);
    }

    @Override // org.eclipse.jetty.server.AbstractC20662a, org.eclipse.jetty.server.AbstractC20741h
    /* renamed from: a */
    public void mo4613a(AbstractC20604n nVar) throws IOException {
        ((AbstractC20591d) nVar).mo5471a(true);
        super.mo4613a(nVar);
    }

    /* renamed from: ah */
    public AbstractC20573i m4941ah() {
        return this.f64307i;
    }

    @Override // org.eclipse.jetty.server.AbstractC20741h
    /* renamed from: af */
    public synchronized Object mo4234af() {
        return this.f64308s_;
    }

    @Override // org.eclipse.jetty.server.AbstractC20741h
    /* renamed from: ae */
    public int mo4235ae() {
        int i;
        synchronized (this) {
            i = this.f64306h;
        }
        return i;
    }

    /* renamed from: Z_ */
    public void mo4239Z_() throws IOException {
        synchronized (this) {
            if (this.f64308s_ == null) {
                this.f64308s_ = ServerSocketChannel.open();
                this.f64308s_.configureBlocking(true);
                this.f64308s_.socket().setReuseAddress(m5148aa());
                this.f64308s_.socket().bind(mo4606c() == null ? new InetSocketAddress(mo4604d()) : new InetSocketAddress(mo4606c(), mo4604d()), m5128i());
                this.f64306h = this.f64308s_.socket().getLocalPort();
                if (this.f64306h > 0) {
                    mo3492a(this.f64308s_);
                } else {
                    throw new IOException("Server channel not bound");
                }
            }
        }
    }

    @Override // org.eclipse.jetty.server.AbstractC20662a, org.eclipse.jetty.server.AbstractC20741h
    /* renamed from: b */
    public void mo4608b(int i) {
        this.f64307i.m5564a(i);
        super.mo4608b(i);
    }

    /* renamed from: ai */
    public int m4940ai() {
        return this.f64304f;
    }

    /* renamed from: r */
    public void m4938r(int i) {
        this.f64304f = i;
    }

    @Override // org.eclipse.jetty.server.AbstractC20662a
    public int al_() {
        return this.f64305g;
    }

    @Override // org.eclipse.jetty.server.AbstractC20662a
    /* renamed from: c */
    public void mo4939c(int i) {
        this.f64305g = i;
        super.mo4939c(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.eclipse.jetty.server.AbstractC20662a, org.eclipse.jetty.util.p573b.C20886b, org.eclipse.jetty.util.p573b.AbstractC20884a
    public void doStart() throws Exception {
        this.f64307i.m5565a(m5125j());
        this.f64307i.m5564a(mo4602e());
        this.f64307i.m5555b(m4940ai());
        this.f64307i.m5551c(al_());
        super.doStart();
    }

    /* renamed from: a */
    protected C20570h mo4946a(SocketChannel socketChannel, AbstractC20573i.C20577c cVar, SelectionKey selectionKey) throws IOException {
        C20570h hVar = new C20570h(socketChannel, cVar, selectionKey, this.f64188t_);
        hVar.mo4228a(cVar.m5532b().mo4544a(socketChannel, hVar, selectionKey.attachment()));
        return hVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void mo4945a(C20570h hVar) {
        m5144b(hVar.mo4647b());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public AbstractC20563a mo4685a(SocketChannel socketChannel, AbstractC20591d dVar) {
        return new C20695d(this, dVar, mo4616a());
    }

    /* renamed from: org.eclipse.jetty.server.c.f$a */
    /* loaded from: classes.dex */
    private final class C20694a extends AbstractC20573i {
        private C20694a() {
        }

        @Override // org.eclipse.jetty.p561io.p562a.AbstractC20573i
        /* renamed from: a */
        public boolean mo4546a(Runnable runnable) {
            AbstractC20944d am_ = C20692f.this.am_();
            if (am_ == null) {
                am_ = C20692f.this.mo4616a().m4003g();
            }
            return am_.dispatch(runnable);
        }

        @Override // org.eclipse.jetty.p561io.p562a.AbstractC20573i
        /* renamed from: b */
        protected void mo4541b(C20570h hVar) {
            C20692f.this.mo4945a(hVar);
        }

        @Override // org.eclipse.jetty.p561io.p562a.AbstractC20573i
        /* renamed from: a */
        protected void mo4543a(C20570h hVar) {
            C20692f.this.m5151a(hVar.mo4647b());
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // org.eclipse.jetty.p561io.p562a.AbstractC20573i
        /* renamed from: a */
        public void mo4542a(AbstractC20602l lVar, AbstractC20603m mVar) {
            C20692f.this.m5150a(mVar, lVar.mo4647b());
        }

        @Override // org.eclipse.jetty.p561io.p562a.AbstractC20573i
        /* renamed from: a */
        public AbstractC20563a mo4544a(SocketChannel socketChannel, AbstractC20591d dVar, Object obj) {
            return C20692f.this.mo4685a(socketChannel, dVar);
        }

        @Override // org.eclipse.jetty.p561io.p562a.AbstractC20573i
        /* renamed from: a */
        protected C20570h mo4545a(SocketChannel socketChannel, AbstractC20573i.C20577c cVar, SelectionKey selectionKey) throws IOException {
            return C20692f.this.mo4946a(socketChannel, cVar, selectionKey);
        }
    }
}
