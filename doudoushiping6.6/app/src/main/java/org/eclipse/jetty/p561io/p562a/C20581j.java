package org.eclipse.jetty.p561io.p562a;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.net.ssl.SSLEngine;
import javax.net.ssl.SSLEngineResult;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLSession;
import org.eclipse.jetty.p561io.AbstractC20590c;
import org.eclipse.jetty.p561io.AbstractC20591d;
import org.eclipse.jetty.p561io.AbstractC20592e;
import org.eclipse.jetty.p561io.AbstractC20603m;
import org.eclipse.jetty.p561io.AbstractC20604n;
import org.eclipse.jetty.util.p574c.AbstractC20904e;
import org.eclipse.jetty.util.p574c.C20902d;
import org.eclipse.jetty.util.p579h.C20946e;

/* renamed from: org.eclipse.jetty.io.a.j */
/* loaded from: classes.dex */
public class C20581j extends AbstractC20590c implements AbstractC20563a {

    /* renamed from: b */
    private static final AbstractC20567e f63923b = new C20566d(0);

    /* renamed from: c */
    private static final ThreadLocal<C20583a> f63924c = new ThreadLocal<>();

    /* renamed from: a */
    private final AbstractC20904e f63925a;

    /* renamed from: d */
    private final SSLEngine f63926d;

    /* renamed from: e */
    private final SSLSession f63927e;

    /* renamed from: f */
    private AbstractC20563a f63928f;

    /* renamed from: g */
    private final C20584b f63929g;

    /* renamed from: h */
    private int f63930h;

    /* renamed from: i */
    private C20583a f63931i;

    /* renamed from: k */
    private AbstractC20567e f63932k;

    /* renamed from: l */
    private AbstractC20567e f63933l;

    /* renamed from: m */
    private AbstractC20567e f63934m;

    /* renamed from: n */
    private AbstractC20591d f63935n;

    /* renamed from: o */
    private boolean f63936o;

    /* renamed from: p */
    private boolean f63937p;

    /* renamed from: q */
    private boolean f63938q;

    /* renamed from: r */
    private boolean f63939r;

    /* renamed from: s */
    private final AtomicBoolean f63940s;

    @Override // org.eclipse.jetty.p561io.AbstractC20603m
    /* renamed from: d */
    public boolean mo4531d() {
        return false;
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20603m
    /* renamed from: e */
    public boolean mo4530e() {
        return false;
    }

    @Override // org.eclipse.jetty.p561io.p562a.AbstractC20563a
    /* renamed from: o */
    public void mo4524o() throws IOException {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: org.eclipse.jetty.io.a.j$a */
    /* loaded from: classes.dex */
    public static class C20583a {

        /* renamed from: a */
        final AbstractC20567e f63943a;

        /* renamed from: b */
        final AbstractC20567e f63944b;

        /* renamed from: c */
        final AbstractC20567e f63945c;

        C20583a(int i, int i2) {
            this.f63943a = new C20566d(i);
            this.f63944b = new C20566d(i);
            this.f63945c = new C20566d(i2);
        }
    }

    public C20581j(SSLEngine sSLEngine, AbstractC20604n nVar) {
        this(sSLEngine, nVar, System.currentTimeMillis());
    }

    public C20581j(SSLEngine sSLEngine, AbstractC20604n nVar, long j) {
        super(nVar, j);
        this.f63925a = C20902d.m3423e("org.eclipse.jetty.io.nio.ssl");
        this.f63936o = true;
        this.f63940s = new AtomicBoolean();
        this.f63926d = sSLEngine;
        this.f63927e = this.f63926d.getSession();
        this.f63935n = (AbstractC20591d) nVar;
        this.f63929g = m5525a();
    }

    /* renamed from: a */
    protected C20584b m5525a() {
        return new C20584b();
    }

    /* renamed from: b */
    public boolean m5517b() {
        return this.f63936o;
    }

    /* renamed from: a */
    public void m5518a(boolean z) {
        this.f63936o = z;
    }

    /* renamed from: h */
    private void m5507h() {
        synchronized (this) {
            int i = this.f63930h;
            this.f63930h = i + 1;
            if (i == 0 && this.f63931i == null) {
                this.f63931i = f63924c.get();
                if (this.f63931i == null) {
                    this.f63931i = new C20583a(this.f63927e.getPacketBufferSize() * 2, this.f63927e.getApplicationBufferSize() * 2);
                }
                this.f63932k = this.f63931i.f63943a;
                this.f63934m = this.f63931i.f63944b;
                this.f63933l = this.f63931i.f63945c;
                f63924c.set(null);
            }
        }
    }

    /* renamed from: i */
    private void m5505i() {
        synchronized (this) {
            int i = this.f63930h - 1;
            this.f63930h = i;
            if (i == 0 && this.f63931i != null && this.f63932k.mo5441o() == 0 && this.f63934m.mo5441o() == 0 && this.f63933l.mo5441o() == 0) {
                this.f63932k = null;
                this.f63934m = null;
                this.f63933l = null;
                f63924c.set(this.f63931i);
                this.f63931i = null;
            }
        }
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20603m
    /* renamed from: c */
    public AbstractC20603m mo4533c() throws IOException {
        try {
            m5507h();
            boolean z = true;
            while (z) {
                z = this.f63926d.getHandshakeStatus() != SSLEngineResult.HandshakeStatus.NOT_HANDSHAKING ? m5519a((AbstractC20592e) null, (AbstractC20592e) null) : false;
                AbstractC20563a aVar = (AbstractC20563a) this.f63928f.mo4533c();
                if (!(aVar == this.f63928f || aVar == null)) {
                    this.f63928f = aVar;
                    z = true;
                }
                this.f63925a.mo3394c("{} handle {} progress={}", this.f63927e, this, Boolean.valueOf(z));
            }
            return this;
        } finally {
            m5505i();
            if (!this.f63938q && this.f63929g.mo5389i() && this.f63929g.mo5381t()) {
                this.f63938q = true;
                try {
                    this.f63928f.mo4524o();
                } catch (Throwable th) {
                    this.f63925a.mo3415a("onInputShutdown failed", th);
                    try {
                        this.f63929g.mo4644j();
                    } catch (IOException e) {
                        this.f63925a.mo3390d(e);
                    }
                }
            }
        }
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20603m
    /* renamed from: f */
    public void mo4529f() {
        AbstractC20603m b = this.f63929g.mo4647b();
        if (b != null && b != this) {
            b.mo4529f();
        }
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20590c, org.eclipse.jetty.p561io.AbstractC20603m
    /* renamed from: a */
    public void mo4539a(long j) {
        try {
            this.f63925a.mo3394c("onIdleExpired {}ms on {}", Long.valueOf(j), this);
            if (this.f63967j.mo5390f()) {
                this.f63929g.mo4644j();
            } else {
                this.f63929g.mo4646c();
            }
        } catch (IOException e) {
            this.f63925a.mo3407a(e);
            super.mo4539a(j);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x012a, code lost:
        if (m5520a(r2) != false) goto L75;
     */
    /* JADX WARN: Removed duplicated region for block: B:149:0x01a2 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x008e A[Catch: IOException -> 0x01a8, all -> 0x01b5, TRY_LEAVE, TryCatch #0 {IOException -> 0x01a8, blocks: (B:41:0x0086, B:43:0x008e), top: B:142:0x0086 }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00e8  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized boolean m5519a(org.eclipse.jetty.p561io.AbstractC20592e r17, org.eclipse.jetty.p561io.AbstractC20592e r18) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 557
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.eclipse.jetty.p561io.p562a.C20581j.m5519a(org.eclipse.jetty.io.e, org.eclipse.jetty.io.e):boolean");
    }

    /* renamed from: j */
    private void m5503j() {
        try {
            this.f63926d.closeInbound();
        } catch (SSLException e) {
            this.f63925a.mo3393c(e);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* renamed from: a */
    private synchronized boolean m5520a(AbstractC20592e eVar) throws IOException {
        boolean z;
        SSLEngineResult wrap;
        ByteBuffer c = m5513c(eVar);
        synchronized (c) {
            this.f63934m.mo5354h();
            ByteBuffer D = this.f63934m.mo5584D();
            synchronized (D) {
                z = 0;
                try {
                    try {
                        c.position(eVar.mo5444j());
                        c.limit(eVar.mo5437s());
                        D.position(this.f63934m.mo5437s());
                        D.limit(D.capacity());
                        wrap = this.f63926d.wrap(c, D);
                        if (this.f63925a.mo3403b()) {
                            this.f63925a.mo3394c("{} wrap {} {} consumed={} produced={}", this.f63927e, wrap.getStatus(), wrap.getHandshakeStatus(), Integer.valueOf(wrap.bytesConsumed()), Integer.valueOf(wrap.bytesProduced()));
                        }
                        eVar.mo5446g(wrap.bytesConsumed());
                        this.f63934m.mo5447f(this.f63934m.mo5437s() + wrap.bytesProduced());
                    } catch (SSLException e) {
                        this.f63925a.mo3395c(String.valueOf(this.f63967j), e);
                        this.f63967j.mo4644j();
                        throw e;
                    }
                } finally {
                    D.position(0);
                    D.limit(D.capacity());
                    c.position(0);
                    c.limit(c.capacity());
                }
            }
        }
        int i = C205821.f63942b[wrap.getStatus().ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        this.f63925a.mo3394c("wrap CLOSE {} {}", this, wrap);
                        if (wrap.getHandshakeStatus() == SSLEngineResult.HandshakeStatus.FINISHED) {
                            this.f63967j.mo4644j();
                        }
                    } else {
                        this.f63925a.mo3394c("{} wrap default {}", this.f63927e, wrap);
                        throw new IOException(wrap.toString());
                    }
                } else if (wrap.getHandshakeStatus() == SSLEngineResult.HandshakeStatus.FINISHED) {
                    this.f63937p = true;
                }
            }
            if (wrap.bytesConsumed() > 0 || wrap.bytesProduced() > 0) {
                z = 1;
            }
        } else {
            throw new IllegalStateException();
        }
        return z;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: org.eclipse.jetty.io.a.j$1 */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C205821 {

        /* renamed from: a */
        static final /* synthetic */ int[] f63941a;

        /* renamed from: b */
        static final /* synthetic */ int[] f63942b = new int[SSLEngineResult.Status.values().length];

        static {
            try {
                f63942b[SSLEngineResult.Status.BUFFER_UNDERFLOW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f63942b[SSLEngineResult.Status.BUFFER_OVERFLOW.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f63942b[SSLEngineResult.Status.OK.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f63942b[SSLEngineResult.Status.CLOSED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f63941a = new int[SSLEngineResult.HandshakeStatus.values().length];
            try {
                f63941a[SSLEngineResult.HandshakeStatus.FINISHED.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f63941a[SSLEngineResult.HandshakeStatus.NOT_HANDSHAKING.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f63941a[SSLEngineResult.HandshakeStatus.NEED_TASK.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f63941a[SSLEngineResult.HandshakeStatus.NEED_WRAP.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f63941a[SSLEngineResult.HandshakeStatus.NEED_UNWRAP.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    /* renamed from: b */
    private synchronized boolean m5515b(AbstractC20592e eVar) throws IOException {
        SSLEngineResult unwrap;
        boolean z = false;
        if (!this.f63932k.mo5443k()) {
            return false;
        }
        ByteBuffer c = m5513c(eVar);
        synchronized (c) {
            ByteBuffer D = this.f63932k.mo5584D();
            synchronized (D) {
                try {
                    c.position(eVar.mo5437s());
                    c.limit(eVar.mo5364B());
                    D.position(this.f63932k.mo5444j());
                    D.limit(this.f63932k.mo5437s());
                    unwrap = this.f63926d.unwrap(D, c);
                    if (this.f63925a.mo3403b()) {
                        this.f63925a.mo3394c("{} unwrap {} {} consumed={} produced={}", this.f63927e, unwrap.getStatus(), unwrap.getHandshakeStatus(), Integer.valueOf(unwrap.bytesConsumed()), Integer.valueOf(unwrap.bytesProduced()));
                    }
                    this.f63932k.mo5446g(unwrap.bytesConsumed());
                    this.f63932k.mo5354h();
                    eVar.mo5447f(eVar.mo5437s() + unwrap.bytesProduced());
                    D.position(0);
                    D.limit(D.capacity());
                    c.position(0);
                    c.limit(c.capacity());
                } catch (SSLException e) {
                    this.f63925a.mo3395c(String.valueOf(this.f63967j), e);
                    this.f63967j.mo4644j();
                    throw e;
                }
            }
        }
        int i = C205821.f63942b[unwrap.getStatus().ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        this.f63925a.mo3394c("unwrap CLOSE {} {}", this, unwrap);
                        if (unwrap.getHandshakeStatus() == SSLEngineResult.HandshakeStatus.FINISHED) {
                            this.f63967j.mo4644j();
                        }
                    } else {
                        this.f63925a.mo3394c("{} wrap default {}", this.f63927e, unwrap);
                        throw new IOException(unwrap.toString());
                    }
                } else if (unwrap.getHandshakeStatus() == SSLEngineResult.HandshakeStatus.FINISHED) {
                    this.f63937p = true;
                }
            } else if (this.f63925a.mo3403b()) {
                this.f63925a.mo3394c("{} unwrap {} {}->{}", this.f63927e, unwrap.getStatus(), this.f63932k.mo5433y(), eVar.mo5433y());
            }
        } else if (this.f63967j.mo5389i()) {
            this.f63932k.mo5355g();
        }
        if (unwrap.bytesConsumed() > 0 || unwrap.bytesProduced() > 0) {
            z = true;
        }
        return z;
    }

    /* renamed from: c */
    private ByteBuffer m5513c(AbstractC20592e eVar) {
        if (eVar.mo5356f() instanceof AbstractC20567e) {
            return ((AbstractC20567e) eVar.mo5356f()).mo5584D();
        }
        return ByteBuffer.wrap(eVar.mo5365A());
    }

    /* renamed from: g */
    public AbstractC20591d m5509g() {
        return this.f63929g;
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20590c
    public String toString() {
        return String.format("%s %s", super.toString(), this.f63929g);
    }

    /* renamed from: org.eclipse.jetty.io.a.j$b */
    /* loaded from: classes.dex */
    public class C20584b implements AbstractC20591d {
        @Override // org.eclipse.jetty.p561io.AbstractC20604n
        /* renamed from: s */
        public boolean mo5382s() {
            return false;
        }

        public C20584b() {
        }

        /* renamed from: a */
        public SSLEngine m5494a() {
            return C20581j.this.f63926d;
        }

        /* renamed from: y */
        public AbstractC20591d m5493y() {
            return C20581j.this.f63935n;
        }

        @Override // org.eclipse.jetty.p561io.AbstractC20604n
        /* renamed from: c */
        public void mo4646c() throws IOException {
            synchronized (C20581j.this) {
                C20581j.this.f63925a.mo3394c("{} ssl endp.oshut {}", C20581j.this.f63927e, this);
                C20581j.this.f63926d.closeOutbound();
                C20581j.this.f63939r = true;
            }
            mo5379v();
        }

        @Override // org.eclipse.jetty.p561io.AbstractC20604n
        /* renamed from: f */
        public boolean mo5390f() {
            boolean z;
            synchronized (C20581j.this) {
                if (!C20581j.this.f63939r && mo5381t() && !C20581j.this.f63926d.isOutboundDone()) {
                    z = false;
                }
                z = true;
            }
            return z;
        }

        @Override // org.eclipse.jetty.p561io.AbstractC20604n
        /* renamed from: g */
        public void mo4645g() throws IOException {
            C20581j.this.f63925a.mo3394c("{} ssl endp.ishut!", C20581j.this.f63927e);
        }

        @Override // org.eclipse.jetty.p561io.AbstractC20604n
        /* renamed from: i */
        public boolean mo5389i() {
            boolean z;
            synchronized (C20581j.this) {
                z = C20581j.this.f63967j.mo5389i() && (C20581j.this.f63933l == null || !C20581j.this.f63933l.mo5443k()) && (C20581j.this.f63932k == null || !C20581j.this.f63932k.mo5443k());
            }
            return z;
        }

        @Override // org.eclipse.jetty.p561io.AbstractC20604n
        /* renamed from: j */
        public void mo4644j() throws IOException {
            C20581j.this.f63925a.mo3394c("{} ssl endp.close", C20581j.this.f63927e);
            C20581j.this.f63967j.mo4644j();
        }

        @Override // org.eclipse.jetty.p561io.AbstractC20604n
        /* renamed from: a */
        public int mo4648a(AbstractC20592e eVar) throws IOException {
            int o = eVar.mo5441o();
            C20581j.this.m5519a(eVar, (AbstractC20592e) null);
            int o2 = eVar.mo5441o() - o;
            if (o2 != 0 || !mo5389i()) {
                return o2;
            }
            return -1;
        }

        @Override // org.eclipse.jetty.p561io.AbstractC20604n
        /* renamed from: b */
        public int mo4953b(AbstractC20592e eVar) throws IOException {
            int o = eVar.mo5441o();
            C20581j.this.m5519a((AbstractC20592e) null, eVar);
            return o - eVar.mo5441o();
        }

        @Override // org.eclipse.jetty.p561io.AbstractC20604n
        /* renamed from: a */
        public int mo4954a(AbstractC20592e eVar, AbstractC20592e eVar2, AbstractC20592e eVar3) throws IOException {
            if (eVar != null && eVar.mo5443k()) {
                return mo4953b(eVar);
            }
            if (eVar2 != null && eVar2.mo5443k()) {
                return mo4953b(eVar2);
            }
            if (eVar3 == null || !eVar3.mo5443k()) {
                return 0;
            }
            return mo4953b(eVar3);
        }

        @Override // org.eclipse.jetty.p561io.AbstractC20604n
        /* renamed from: a */
        public boolean mo5392a(long j) throws IOException {
            long currentTimeMillis = System.currentTimeMillis();
            long j2 = j > 0 ? j + currentTimeMillis : Long.MAX_VALUE;
            while (currentTimeMillis < j2 && !C20581j.this.m5519a((AbstractC20592e) null, (AbstractC20592e) null)) {
                C20581j.this.f63967j.mo5392a(j2 - currentTimeMillis);
                currentTimeMillis = System.currentTimeMillis();
            }
            return currentTimeMillis < j2;
        }

        @Override // org.eclipse.jetty.p561io.AbstractC20604n
        /* renamed from: b */
        public boolean mo5391b(long j) throws IOException {
            return C20581j.this.f63967j.mo5391b(j);
        }

        @Override // org.eclipse.jetty.p561io.AbstractC20604n
        /* renamed from: t */
        public boolean mo5381t() {
            return C20581j.this.f63967j.mo5381t();
        }

        @Override // org.eclipse.jetty.p561io.AbstractC20604n
        /* renamed from: u */
        public Object mo5380u() {
            return C20581j.this.f63967j;
        }

        @Override // org.eclipse.jetty.p561io.AbstractC20604n
        /* renamed from: v */
        public void mo5379v() throws IOException {
            C20581j.this.m5519a((AbstractC20592e) null, (AbstractC20592e) null);
        }

        @Override // org.eclipse.jetty.p561io.AbstractC20591d
        /* renamed from: d */
        public void mo5469d() {
            C20581j.this.f63935n.mo5469d();
        }

        @Override // org.eclipse.jetty.p561io.AbstractC20591d
        /* renamed from: e */
        public void mo5468e() {
            C20581j.this.f63935n.mo5468e();
        }

        @Override // org.eclipse.jetty.p561io.AbstractC20591d
        /* renamed from: h */
        public void mo5467h() {
            C20581j.this.f63935n.mo5467h();
        }

        @Override // org.eclipse.jetty.p561io.AbstractC20591d
        /* renamed from: c */
        public void mo5470c(long j) {
            C20581j.this.f63935n.mo5470c(j);
        }

        @Override // org.eclipse.jetty.p561io.AbstractC20591d
        /* renamed from: a */
        public void mo5471a(boolean z) {
            C20581j.this.f63935n.mo5471a(z);
        }

        @Override // org.eclipse.jetty.p561io.AbstractC20591d
        /* renamed from: x */
        public boolean mo5464x() {
            return C20581j.this.f63935n.mo5464x();
        }

        @Override // org.eclipse.jetty.p561io.AbstractC20591d
        /* renamed from: a */
        public void mo5472a(C20946e.C20947a aVar, long j) {
            C20581j.this.f63935n.mo5472a(aVar, j);
        }

        @Override // org.eclipse.jetty.p561io.AbstractC20591d
        /* renamed from: a */
        public void mo5473a(C20946e.C20947a aVar) {
            C20581j.this.f63935n.mo5473a(aVar);
        }

        @Override // org.eclipse.jetty.p561io.AbstractC20591d
        /* renamed from: k */
        public boolean mo5466k() {
            return C20581j.this.f63935n.mo5466k();
        }

        @Override // org.eclipse.jetty.p561io.AbstractC20591d
        /* renamed from: l */
        public boolean mo5465l() {
            return C20581j.this.f63940s.getAndSet(false);
        }

        @Override // org.eclipse.jetty.p561io.AbstractC20604n
        /* renamed from: m */
        public String mo5388m() {
            return C20581j.this.f63935n.mo5388m();
        }

        @Override // org.eclipse.jetty.p561io.AbstractC20604n
        /* renamed from: n */
        public String mo5387n() {
            return C20581j.this.f63935n.mo5387n();
        }

        @Override // org.eclipse.jetty.p561io.AbstractC20604n
        /* renamed from: o */
        public int mo5386o() {
            return C20581j.this.f63935n.mo5386o();
        }

        @Override // org.eclipse.jetty.p561io.AbstractC20604n
        /* renamed from: p */
        public String mo5385p() {
            return C20581j.this.f63935n.mo5385p();
        }

        @Override // org.eclipse.jetty.p561io.AbstractC20604n
        /* renamed from: q */
        public String mo5384q() {
            return C20581j.this.f63935n.mo5384q();
        }

        @Override // org.eclipse.jetty.p561io.AbstractC20604n
        /* renamed from: r */
        public int mo5383r() {
            return C20581j.this.f63935n.mo5383r();
        }

        @Override // org.eclipse.jetty.p561io.AbstractC20604n
        /* renamed from: w */
        public int mo5378w() {
            return C20581j.this.f63935n.mo5378w();
        }

        @Override // org.eclipse.jetty.p561io.AbstractC20604n
        /* renamed from: a */
        public void mo5393a(int i) throws IOException {
            C20581j.this.f63935n.mo5393a(i);
        }

        @Override // org.eclipse.jetty.p561io.AbstractC20602l
        /* renamed from: b */
        public AbstractC20603m mo4647b() {
            return C20581j.this.f63928f;
        }

        @Override // org.eclipse.jetty.p561io.AbstractC20602l
        /* renamed from: a */
        public void mo4228a(AbstractC20603m mVar) {
            C20581j.this.f63928f = (AbstractC20563a) mVar;
        }

        public String toString() {
            AbstractC20567e eVar = C20581j.this.f63932k;
            AbstractC20567e eVar2 = C20581j.this.f63934m;
            AbstractC20567e eVar3 = C20581j.this.f63933l;
            int i = -1;
            int o = eVar == null ? -1 : eVar.mo5441o();
            int o2 = eVar2 == null ? -1 : eVar2.mo5441o();
            if (eVar3 != null) {
                i = eVar3.mo5441o();
            }
            return String.format("SSL %s i/o/u=%d/%d/%d ishut=%b oshut=%b {%s}", C20581j.this.f63926d.getHandshakeStatus(), Integer.valueOf(o), Integer.valueOf(o2), Integer.valueOf(i), Boolean.valueOf(C20581j.this.f63938q), Boolean.valueOf(C20581j.this.f63939r), C20581j.this.f63928f);
        }
    }
}
