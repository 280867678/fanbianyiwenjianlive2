package org.eclipse.jetty.server.p565c;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.nio.channels.ByteChannel;
import java.nio.channels.ServerSocketChannel;
import java.nio.channels.SocketChannel;
import java.util.Set;
import org.eclipse.jetty.http.HttpException;
import org.eclipse.jetty.p561io.AbstractC20592e;
import org.eclipse.jetty.p561io.AbstractC20602l;
import org.eclipse.jetty.p561io.AbstractC20603m;
import org.eclipse.jetty.p561io.AbstractC20604n;
import org.eclipse.jetty.p561io.EofException;
import org.eclipse.jetty.p561io.p562a.C20564b;
import org.eclipse.jetty.server.C20740g;
import org.eclipse.jetty.server.C20801s;
import org.eclipse.jetty.util.C20948i;
import org.eclipse.jetty.util.p574c.AbstractC20904e;
import org.eclipse.jetty.util.p574c.C20902d;

/* renamed from: org.eclipse.jetty.server.c.b */
/* loaded from: classes.dex */
public class C20686b extends AbstractC20685a {

    /* renamed from: e */
    private static final AbstractC20904e f64294e = C20902d.m3444a(C20686b.class);

    /* renamed from: f */
    private transient ServerSocketChannel f64295f;

    /* renamed from: g */
    private final Set<RunnableC20688a> f64296g = new C20948i();

    @Override // org.eclipse.jetty.server.AbstractC20741h
    /* renamed from: af */
    public Object mo4234af() {
        return this.f64295f;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.eclipse.jetty.server.AbstractC20662a, org.eclipse.jetty.util.p573b.C20886b, org.eclipse.jetty.util.p573b.AbstractC20884a
    public void doStart() throws Exception {
        super.doStart();
        am_().dispatch(new Runnable() { // from class: org.eclipse.jetty.server.c.b.1
            @Override // java.lang.Runnable
            public void run() {
                while (C20686b.this.isRunning()) {
                    try {
                        Thread.sleep(400L);
                        long currentTimeMillis = System.currentTimeMillis();
                        for (RunnableC20688a aVar : C20686b.this.f64296g) {
                            aVar.m4952c(currentTimeMillis);
                        }
                    } catch (InterruptedException e) {
                        C20686b.f64294e.mo3390d(e);
                    } catch (Exception e2) {
                        C20686b.f64294e.mo3407a(e2);
                    }
                }
            }
        });
    }

    @Override // org.eclipse.jetty.server.AbstractC20741h
    /* renamed from: Z_ */
    public void mo4239Z_() throws IOException {
        this.f64295f = ServerSocketChannel.open();
        this.f64295f.configureBlocking(true);
        this.f64295f.socket().bind(mo4606c() == null ? new InetSocketAddress(mo4604d()) : new InetSocketAddress(mo4606c(), mo4604d()), m5128i());
    }

    @Override // org.eclipse.jetty.server.AbstractC20741h
    /* renamed from: ad */
    public void mo4236ad() throws IOException {
        ServerSocketChannel serverSocketChannel = this.f64295f;
        if (serverSocketChannel != null) {
            serverSocketChannel.close();
        }
        this.f64295f = null;
    }

    @Override // org.eclipse.jetty.server.AbstractC20662a
    /* renamed from: o */
    public void mo4230o(int i) throws IOException, InterruptedException {
        SocketChannel accept = this.f64295f.accept();
        accept.configureBlocking(true);
        mo4678a(accept.socket());
        new RunnableC20688a(accept).m4950e();
    }

    @Override // org.eclipse.jetty.server.AbstractC20662a, org.eclipse.jetty.server.AbstractC20741h
    /* renamed from: a */
    public void mo4612a(AbstractC20604n nVar, C20801s sVar) throws IOException {
        super.mo4612a(nVar, sVar);
        nVar.mo5393a(this.f64188t_);
        mo4678a(((SocketChannel) nVar.mo5380u()).socket());
    }

    @Override // org.eclipse.jetty.server.AbstractC20741h
    /* renamed from: ae */
    public int mo4235ae() {
        ServerSocketChannel serverSocketChannel = this.f64295f;
        if (serverSocketChannel == null || !serverSocketChannel.isOpen()) {
            return -1;
        }
        return this.f64295f.socket().getLocalPort();
    }

    /* renamed from: org.eclipse.jetty.server.c.b$a */
    /* loaded from: classes.dex */
    private class RunnableC20688a extends C20564b implements Runnable, AbstractC20602l {

        /* renamed from: h */
        private AbstractC20603m f64299h;

        /* renamed from: i */
        private int f64300i;

        /* renamed from: j */
        private volatile long f64301j;

        RunnableC20688a(ByteChannel byteChannel) throws IOException {
            super(byteChannel, C20686b.this.f64188t_);
            this.f64299h = new C20740g(C20686b.this, this, C20686b.this.mo4616a());
        }

        @Override // org.eclipse.jetty.p561io.AbstractC20602l
        /* renamed from: b */
        public AbstractC20603m mo4647b() {
            return this.f64299h;
        }

        @Override // org.eclipse.jetty.p561io.AbstractC20602l
        /* renamed from: a */
        public void mo4228a(AbstractC20603m mVar) {
            this.f64299h = mVar;
        }

        /* renamed from: c */
        public void m4952c(long j) {
            if (this.f64301j != 0 && this.f64300i > 0 && j > this.f64301j + this.f64300i) {
                m4951d();
            }
        }

        /* renamed from: d */
        protected void m4951d() {
            try {
                super.mo4644j();
            } catch (IOException e) {
                C20686b.f64294e.mo3390d(e);
            }
        }

        /* renamed from: e */
        void m4950e() throws IOException {
            if (!C20686b.this.am_().dispatch(this)) {
                C20686b.f64294e.mo3414a("dispatch failed for  {}", this.f64299h);
                super.mo4644j();
            }
        }

        @Override // org.eclipse.jetty.p561io.p562a.C20564b, org.eclipse.jetty.p561io.AbstractC20604n
        /* renamed from: a */
        public int mo4648a(AbstractC20592e eVar) throws IOException {
            this.f64301j = System.currentTimeMillis();
            return super.mo4648a(eVar);
        }

        @Override // org.eclipse.jetty.p561io.p562a.C20564b, org.eclipse.jetty.p561io.AbstractC20604n
        /* renamed from: b */
        public int mo4953b(AbstractC20592e eVar) throws IOException {
            this.f64301j = System.currentTimeMillis();
            return super.mo4953b(eVar);
        }

        @Override // org.eclipse.jetty.p561io.p562a.C20564b, org.eclipse.jetty.p561io.AbstractC20604n
        /* renamed from: a */
        public int mo4954a(AbstractC20592e eVar, AbstractC20592e eVar2, AbstractC20592e eVar3) throws IOException {
            this.f64301j = System.currentTimeMillis();
            return super.mo4954a(eVar, eVar2, eVar3);
        }

        @Override // java.lang.Runnable
        public void run() {
            int al_;
            try {
                try {
                    try {
                        this.f64300i = mo5378w();
                        C20686b.this.m5151a(this.f64299h);
                        C20686b.this.f64296g.add(this);
                        while (mo5381t()) {
                            this.f64301j = System.currentTimeMillis();
                            if (this.f64299h.mo4531d()) {
                                if (C20686b.this.mo4616a().m4003g().isLowOnThreads() && (al_ = C20686b.this.al_()) >= 0 && this.f64300i != al_) {
                                    this.f64300i = al_;
                                }
                            } else if (this.f64300i != mo5378w()) {
                                this.f64300i = mo5378w();
                            }
                            this.f64299h = this.f64299h.mo4533c();
                        }
                        C20686b.this.m5144b(this.f64299h);
                        C20686b.this.f64296g.remove(this);
                        if (!this.f63845c.isClosed()) {
                            long currentTimeMillis = System.currentTimeMillis();
                            int w = mo5378w();
                            this.f63845c.setSoTimeout(mo5378w());
                            while (this.f63845c.getInputStream().read() >= 0 && System.currentTimeMillis() - currentTimeMillis < w) {
                            }
                            if (!this.f63845c.isClosed()) {
                                this.f63845c.close();
                            }
                        }
                    } catch (IOException e) {
                        C20686b.f64294e.mo3390d(e);
                    }
                } catch (HttpException e2) {
                    C20686b.f64294e.mo3395c("BAD", e2);
                    try {
                        super.mo4644j();
                    } catch (IOException e3) {
                        C20686b.f64294e.mo3390d(e3);
                    }
                    C20686b.this.m5144b(this.f64299h);
                    C20686b.this.f64296g.remove(this);
                    if (!this.f63845c.isClosed()) {
                        long currentTimeMillis2 = System.currentTimeMillis();
                        int w2 = mo5378w();
                        this.f63845c.setSoTimeout(mo5378w());
                        while (this.f63845c.getInputStream().read() >= 0 && System.currentTimeMillis() - currentTimeMillis2 < w2) {
                        }
                        if (!this.f63845c.isClosed()) {
                            this.f63845c.close();
                        }
                    }
                } catch (EofException e4) {
                    C20686b.f64294e.mo3395c("EOF", e4);
                    try {
                        mo4644j();
                    } catch (IOException e5) {
                        C20686b.f64294e.mo3390d(e5);
                    }
                    C20686b.this.m5144b(this.f64299h);
                    C20686b.this.f64296g.remove(this);
                    if (!this.f63845c.isClosed()) {
                        long currentTimeMillis3 = System.currentTimeMillis();
                        int w3 = mo5378w();
                        this.f63845c.setSoTimeout(mo5378w());
                        while (this.f63845c.getInputStream().read() >= 0 && System.currentTimeMillis() - currentTimeMillis3 < w3) {
                        }
                        if (!this.f63845c.isClosed()) {
                            this.f63845c.close();
                        }
                    }
                } catch (Throwable th) {
                    C20686b.f64294e.mo3415a("handle failed", th);
                    try {
                        super.mo4644j();
                    } catch (IOException e6) {
                        C20686b.f64294e.mo3390d(e6);
                    }
                    C20686b.this.m5144b(this.f64299h);
                    C20686b.this.f64296g.remove(this);
                    if (!this.f63845c.isClosed()) {
                        long currentTimeMillis4 = System.currentTimeMillis();
                        int w4 = mo5378w();
                        this.f63845c.setSoTimeout(mo5378w());
                        while (this.f63845c.getInputStream().read() >= 0 && System.currentTimeMillis() - currentTimeMillis4 < w4) {
                        }
                        if (!this.f63845c.isClosed()) {
                            this.f63845c.close();
                        }
                    }
                }
            } catch (Throwable th2) {
                C20686b.this.m5144b(this.f64299h);
                C20686b.this.f64296g.remove(this);
                try {
                    if (!this.f63845c.isClosed()) {
                        long currentTimeMillis5 = System.currentTimeMillis();
                        int w5 = mo5378w();
                        this.f63845c.setSoTimeout(mo5378w());
                        while (this.f63845c.getInputStream().read() >= 0 && System.currentTimeMillis() - currentTimeMillis5 < w5) {
                        }
                        if (!this.f63845c.isClosed()) {
                            this.f63845c.close();
                        }
                    }
                } catch (IOException e7) {
                    C20686b.f64294e.mo3390d(e7);
                }
                throw th2;
            }
        }

        public String toString() {
            return String.format("BCEP@%x{l(%s)<->r(%s),open=%b,ishut=%b,oshut=%b}-{%s}", Integer.valueOf(hashCode()), this.f63845c.getRemoteSocketAddress(), this.f63845c.getLocalSocketAddress(), Boolean.valueOf(mo5381t()), Boolean.valueOf(mo5389i()), Boolean.valueOf(mo5390f()), this.f64299h);
        }
    }
}
