package org.eclipse.jetty.server.p563a;

import java.io.IOException;
import java.net.InetAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.SocketException;
import java.util.HashSet;
import java.util.Set;
import org.eclipse.jetty.http.HttpException;
import org.eclipse.jetty.p561io.AbstractC20592e;
import org.eclipse.jetty.p561io.AbstractC20602l;
import org.eclipse.jetty.p561io.AbstractC20603m;
import org.eclipse.jetty.p561io.AbstractC20604n;
import org.eclipse.jetty.p561io.EofException;
import org.eclipse.jetty.p561io.bio.C20587a;
import org.eclipse.jetty.server.AbstractC20662a;
import org.eclipse.jetty.server.AbstractC20675b;
import org.eclipse.jetty.server.C20740g;
import org.eclipse.jetty.server.C20801s;
import org.eclipse.jetty.util.p573b.C20886b;
import org.eclipse.jetty.util.p574c.AbstractC20904e;
import org.eclipse.jetty.util.p574c.C20902d;

/* renamed from: org.eclipse.jetty.server.a.a */
/* loaded from: classes.dex */
public class C20664a extends AbstractC20662a {

    /* renamed from: h */
    private static final AbstractC20904e f64200h = C20902d.m3444a(C20664a.class);

    /* renamed from: x_ */
    protected ServerSocket f64203x_;

    /* renamed from: g */
    protected volatile int f64202g = -1;

    /* renamed from: f */
    protected final Set<AbstractC20604n> f64201f = new HashSet();

    @Override // org.eclipse.jetty.server.AbstractC20741h
    /* renamed from: af */
    public Object mo4234af() {
        return this.f64203x_;
    }

    @Override // org.eclipse.jetty.server.AbstractC20741h
    /* renamed from: Z_ */
    public void mo4239Z_() throws IOException {
        ServerSocket serverSocket = this.f64203x_;
        if (serverSocket == null || serverSocket.isClosed()) {
            this.f64203x_ = mo4679a(mo4606c(), mo4604d(), m5128i());
        }
        this.f64203x_.setReuseAddress(m5148aa());
        this.f64202g = this.f64203x_.getLocalPort();
        if (this.f64202g <= 0) {
            throw new IllegalStateException("port not allocated for " + this);
        }
    }

    /* renamed from: a */
    protected ServerSocket mo4679a(String str, int i, int i2) throws IOException {
        return str == null ? new ServerSocket(i, i2) : new ServerSocket(i, i2, InetAddress.getByName(str));
    }

    @Override // org.eclipse.jetty.server.AbstractC20741h
    /* renamed from: ad */
    public void mo4236ad() throws IOException {
        ServerSocket serverSocket = this.f64203x_;
        if (serverSocket != null) {
            serverSocket.close();
        }
        this.f64203x_ = null;
        this.f64202g = -2;
    }

    @Override // org.eclipse.jetty.server.AbstractC20662a
    /* renamed from: o */
    public void mo4230o(int i) throws IOException, InterruptedException {
        Socket accept = this.f64203x_.accept();
        mo4678a(accept);
        new RunnableC20665a(accept).mo4643x();
    }

    /* renamed from: b */
    protected AbstractC20603m m5103b(AbstractC20604n nVar) {
        return new C20740g(this, nVar, mo4616a());
    }

    @Override // org.eclipse.jetty.server.AbstractC20662a, org.eclipse.jetty.server.AbstractC20741h
    /* renamed from: a */
    public void mo4612a(AbstractC20604n nVar, C20801s sVar) throws IOException {
        ((RunnableC20665a) nVar).mo5393a(mo4609ab() ? this.f64190u_ : this.f64188t_);
        super.mo4612a(nVar, sVar);
    }

    @Override // org.eclipse.jetty.server.AbstractC20741h
    /* renamed from: ae */
    public int mo4235ae() {
        return this.f64202g;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.eclipse.jetty.server.AbstractC20662a, org.eclipse.jetty.util.p573b.C20886b, org.eclipse.jetty.util.p573b.AbstractC20884a
    public void doStart() throws Exception {
        this.f64201f.clear();
        super.doStart();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.eclipse.jetty.server.AbstractC20662a, org.eclipse.jetty.util.p573b.C20886b, org.eclipse.jetty.util.p573b.AbstractC20884a
    public void doStop() throws Exception {
        super.doStop();
        HashSet<AbstractC20604n> hashSet = new HashSet();
        synchronized (this.f64201f) {
            hashSet.addAll(this.f64201f);
        }
        for (AbstractC20604n nVar : hashSet) {
            ((RunnableC20665a) nVar).mo4644j();
        }
    }

    @Override // org.eclipse.jetty.util.p573b.C20886b, org.eclipse.jetty.util.p573b.AbstractC20893e
    /* renamed from: a */
    public void mo3151a(Appendable appendable, String str) throws IOException {
        super.mo3151a(appendable, str);
        HashSet hashSet = new HashSet();
        synchronized (this.f64201f) {
            hashSet.addAll(this.f64201f);
        }
        C20886b.m3493a(appendable, str, hashSet);
    }

    /* renamed from: org.eclipse.jetty.server.a.a$a */
    /* loaded from: classes.dex */
    protected class RunnableC20665a extends C20587a implements Runnable, AbstractC20602l {

        /* renamed from: i */
        volatile AbstractC20603m f64204i;

        /* renamed from: j */
        protected final Socket f64205j;

        public RunnableC20665a(Socket socket) throws IOException {
            super(socket, C20664a.this.f64188t_);
            this.f64204i = C20664a.this.m5103b((AbstractC20604n) this);
            this.f64205j = socket;
        }

        @Override // org.eclipse.jetty.p561io.AbstractC20602l
        /* renamed from: b */
        public AbstractC20603m mo4647b() {
            return this.f64204i;
        }

        @Override // org.eclipse.jetty.p561io.AbstractC20602l
        /* renamed from: a */
        public void mo4228a(AbstractC20603m mVar) {
            if (!(this.f64204i == mVar || this.f64204i == null)) {
                C20664a.this.m5150a(this.f64204i, mVar);
            }
            this.f64204i = mVar;
        }

        /* renamed from: x */
        public void mo4643x() throws IOException {
            if (C20664a.this.am_() == null || !C20664a.this.am_().dispatch(this)) {
                C20664a.f64200h.mo3414a("dispatch failed for {}", this.f64204i);
                mo4644j();
            }
        }

        @Override // org.eclipse.jetty.p561io.bio.C20588b, org.eclipse.jetty.p561io.AbstractC20604n
        /* renamed from: a */
        public int mo4648a(AbstractC20592e eVar) throws IOException {
            int a = super.mo4648a(eVar);
            if (a < 0) {
                if (!mo5389i()) {
                    mo4645g();
                }
                if (mo5390f()) {
                    mo4644j();
                }
            }
            return a;
        }

        @Override // org.eclipse.jetty.p561io.bio.C20587a, org.eclipse.jetty.p561io.bio.C20588b, org.eclipse.jetty.p561io.AbstractC20604n
        /* renamed from: j */
        public void mo4644j() throws IOException {
            if (this.f64204i instanceof AbstractC20675b) {
                ((AbstractC20675b) this.f64204i).m5038n().m4190X().m4969y();
            }
            super.mo4644j();
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                try {
                    try {
                        try {
                            C20664a.this.m5151a(this.f64204i);
                            synchronized (C20664a.this.f64201f) {
                                C20664a.this.f64201f.add(this);
                            }
                            while (C20664a.this.isStarted() && !m5480h()) {
                                if (this.f64204i.mo4531d() && C20664a.this.mo4609ab()) {
                                    mo5393a(C20664a.this.al_());
                                }
                                this.f64204i = this.f64204i.mo4533c();
                            }
                            C20664a.this.m5144b(this.f64204i);
                            synchronized (C20664a.this.f64201f) {
                                C20664a.this.f64201f.remove(this);
                            }
                            if (!this.f64205j.isClosed()) {
                                long currentTimeMillis = System.currentTimeMillis();
                                int w = mo5378w();
                                this.f64205j.setSoTimeout(mo5378w());
                                while (this.f64205j.getInputStream().read() >= 0 && System.currentTimeMillis() - currentTimeMillis < w) {
                                }
                                if (!this.f64205j.isClosed()) {
                                    this.f64205j.close();
                                }
                            }
                        } catch (IOException e) {
                            C20664a.f64200h.mo3390d(e);
                        }
                    } catch (SocketException e2) {
                        C20664a.f64200h.mo3395c("EOF", e2);
                        try {
                            mo4644j();
                        } catch (IOException e3) {
                            C20664a.f64200h.mo3390d(e3);
                        }
                        C20664a.this.m5144b(this.f64204i);
                        synchronized (C20664a.this.f64201f) {
                            C20664a.this.f64201f.remove(this);
                            if (!this.f64205j.isClosed()) {
                                long currentTimeMillis2 = System.currentTimeMillis();
                                int w2 = mo5378w();
                                this.f64205j.setSoTimeout(mo5378w());
                                while (this.f64205j.getInputStream().read() >= 0 && System.currentTimeMillis() - currentTimeMillis2 < w2) {
                                }
                                if (!this.f64205j.isClosed()) {
                                    this.f64205j.close();
                                }
                            }
                        }
                    } catch (HttpException e4) {
                        C20664a.f64200h.mo3395c("BAD", e4);
                        try {
                            mo4644j();
                        } catch (IOException e5) {
                            C20664a.f64200h.mo3390d(e5);
                        }
                        C20664a.this.m5144b(this.f64204i);
                        synchronized (C20664a.this.f64201f) {
                            C20664a.this.f64201f.remove(this);
                            if (!this.f64205j.isClosed()) {
                                long currentTimeMillis3 = System.currentTimeMillis();
                                int w3 = mo5378w();
                                this.f64205j.setSoTimeout(mo5378w());
                                while (this.f64205j.getInputStream().read() >= 0 && System.currentTimeMillis() - currentTimeMillis3 < w3) {
                                }
                                if (!this.f64205j.isClosed()) {
                                    this.f64205j.close();
                                }
                            }
                        }
                    }
                } catch (EofException e6) {
                    C20664a.f64200h.mo3395c("EOF", e6);
                    try {
                        mo4644j();
                    } catch (IOException e7) {
                        C20664a.f64200h.mo3390d(e7);
                    }
                    C20664a.this.m5144b(this.f64204i);
                    synchronized (C20664a.this.f64201f) {
                        C20664a.this.f64201f.remove(this);
                        if (!this.f64205j.isClosed()) {
                            long currentTimeMillis4 = System.currentTimeMillis();
                            int w4 = mo5378w();
                            this.f64205j.setSoTimeout(mo5378w());
                            while (this.f64205j.getInputStream().read() >= 0 && System.currentTimeMillis() - currentTimeMillis4 < w4) {
                            }
                            if (!this.f64205j.isClosed()) {
                                this.f64205j.close();
                            }
                        }
                    }
                } catch (Exception e8) {
                    C20664a.f64200h.mo3415a("handle failed?", e8);
                    try {
                        mo4644j();
                    } catch (IOException e9) {
                        C20664a.f64200h.mo3390d(e9);
                    }
                    C20664a.this.m5144b(this.f64204i);
                    synchronized (C20664a.this.f64201f) {
                        C20664a.this.f64201f.remove(this);
                        if (!this.f64205j.isClosed()) {
                            long currentTimeMillis5 = System.currentTimeMillis();
                            int w5 = mo5378w();
                            this.f64205j.setSoTimeout(mo5378w());
                            while (this.f64205j.getInputStream().read() >= 0 && System.currentTimeMillis() - currentTimeMillis5 < w5) {
                            }
                            if (!this.f64205j.isClosed()) {
                                this.f64205j.close();
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                C20664a.this.m5144b(this.f64204i);
                synchronized (C20664a.this.f64201f) {
                    C20664a.this.f64201f.remove(this);
                    try {
                        if (!this.f64205j.isClosed()) {
                            long currentTimeMillis6 = System.currentTimeMillis();
                            int w6 = mo5378w();
                            this.f64205j.setSoTimeout(mo5378w());
                            while (this.f64205j.getInputStream().read() >= 0 && System.currentTimeMillis() - currentTimeMillis6 < w6) {
                            }
                            if (!this.f64205j.isClosed()) {
                                this.f64205j.close();
                            }
                        }
                    } catch (IOException e10) {
                        C20664a.f64200h.mo3390d(e10);
                    }
                    throw th;
                }
            }
        }
    }
}
