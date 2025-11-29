package org.eclipse.jetty.server.handler;

import com.tencent.bugly.BuglyStrategy;
import com.tomatolive.library.utils.ConstantUtils;
import com.xiaomi.mipush.sdk.C16737c;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.nio.channels.ClosedChannelException;
import java.nio.channels.SelectionKey;
import java.nio.channels.SocketChannel;
import java.util.Arrays;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.eclipse.jetty.http.C20553l;
import org.eclipse.jetty.http.C20554m;
import org.eclipse.jetty.p561io.AbstractC20591d;
import org.eclipse.jetty.p561io.AbstractC20592e;
import org.eclipse.jetty.p561io.AbstractC20602l;
import org.eclipse.jetty.p561io.AbstractC20603m;
import org.eclipse.jetty.p561io.AbstractC20604n;
import org.eclipse.jetty.p561io.p562a.AbstractC20563a;
import org.eclipse.jetty.p561io.p562a.AbstractC20573i;
import org.eclipse.jetty.p561io.p562a.C20566d;
import org.eclipse.jetty.p561io.p562a.C20570h;
import org.eclipse.jetty.server.AbstractC20675b;
import org.eclipse.jetty.server.AbstractC20789k;
import org.eclipse.jetty.server.C20801s;
import org.eclipse.jetty.server.C20810w;
import org.eclipse.jetty.util.C20976v;
import org.eclipse.jetty.util.HostMap;
import org.eclipse.jetty.util.p573b.AbstractC20896h;
import org.eclipse.jetty.util.p574c.AbstractC20904e;
import org.eclipse.jetty.util.p574c.C20902d;
import org.eclipse.jetty.util.p579h.AbstractC20944d;
import org.slf4j.Marker;

/* renamed from: org.eclipse.jetty.server.handler.c */
/* loaded from: classes.dex */
public class C20746c extends C20769l {

    /* renamed from: a */
    private static final AbstractC20904e f64484a = C20902d.m3444a(C20746c.class);

    /* renamed from: b */
    private final AbstractC20573i f64485b;

    /* renamed from: c */
    private volatile int f64486c;

    /* renamed from: d */
    private volatile int f64487d;

    /* renamed from: e */
    private volatile AbstractC20944d f64488e;

    /* renamed from: g */
    private volatile boolean f64489g;

    /* renamed from: h */
    private HostMap<String> f64490h;

    /* renamed from: i */
    private HostMap<String> f64491i;

    /* renamed from: a */
    protected void m4572a(HttpServletRequest httpServletRequest, ConcurrentMap<String, Object> concurrentMap) {
    }

    /* renamed from: a */
    protected boolean m4571a(HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse, String str) throws ServletException, IOException {
        return true;
    }

    public C20746c() {
        this(null);
    }

    public C20746c(String[] strArr, String[] strArr2) {
        this(null, strArr, strArr2);
    }

    public C20746c(AbstractC20789k kVar) {
        this.f64485b = new C20749b();
        this.f64486c = 5000;
        this.f64487d = BuglyStrategy.C12196a.MAX_USERDATA_VALUE_LENGTH;
        this.f64490h = new HostMap<>();
        this.f64491i = new HostMap<>();
        m4365a(kVar);
    }

    public C20746c(AbstractC20789k kVar, String[] strArr, String[] strArr2) {
        this.f64485b = new C20749b();
        this.f64486c = 5000;
        this.f64487d = BuglyStrategy.C12196a.MAX_USERDATA_VALUE_LENGTH;
        this.f64490h = new HostMap<>();
        this.f64491i = new HostMap<>();
        m4365a(kVar);
        m4563a(strArr, this.f64490h);
        m4563a(strArr2, this.f64491i);
    }

    /* renamed from: a */
    public int m4581a() {
        return this.f64486c;
    }

    /* renamed from: a */
    public void m4580a(int i) {
        this.f64486c = i;
    }

    /* renamed from: b */
    public int m4562b() {
        return this.f64487d;
    }

    /* renamed from: b */
    public void m4561b(int i) {
        this.f64487d = i;
    }

    @Override // org.eclipse.jetty.server.handler.C20769l, org.eclipse.jetty.server.handler.AbstractC20742a, org.eclipse.jetty.server.AbstractC20789k
    /* renamed from: a */
    public void mo3754a(C20810w wVar) {
        super.mo3754a(wVar);
        wVar.m4015b().m3477a(this, (Object) null, this.f64485b, "selectManager");
        if (this.f64489g) {
            wVar.m4015b().m3476a((Object) this, (Object) null, (Object) Boolean.valueOf(this.f64489g), "threadpool", true);
        } else {
            this.f64488e = wVar.m4003g();
        }
    }

    /* renamed from: c */
    public AbstractC20944d m4555c() {
        return this.f64488e;
    }

    /* renamed from: a */
    public void m4565a(AbstractC20944d dVar) {
        if (mo4259X_() != null) {
            mo4259X_().m4015b().m3476a((Object) this, (Object) (this.f64489g ? this.f64488e : null), (Object) dVar, "threadpool", true);
        }
        this.f64489g = dVar != null;
        this.f64488e = dVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.eclipse.jetty.server.handler.C20769l, org.eclipse.jetty.server.handler.AbstractC20742a, org.eclipse.jetty.util.p573b.C20886b, org.eclipse.jetty.util.p573b.AbstractC20884a
    public void doStart() throws Exception {
        super.doStart();
        if (this.f64488e == null) {
            this.f64488e = mo4259X_().m4003g();
            this.f64489g = false;
        }
        if ((this.f64488e instanceof AbstractC20896h) && !((AbstractC20896h) this.f64488e).isRunning()) {
            ((AbstractC20896h) this.f64488e).start();
        }
        this.f64485b.start();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.eclipse.jetty.server.handler.C20769l, org.eclipse.jetty.server.handler.AbstractC20742a, org.eclipse.jetty.util.p573b.C20886b, org.eclipse.jetty.util.p573b.AbstractC20884a
    public void doStop() throws Exception {
        this.f64485b.stop();
        AbstractC20944d dVar = this.f64488e;
        if (this.f64489g && this.f64488e != null && (dVar instanceof AbstractC20896h)) {
            ((AbstractC20896h) dVar).stop();
        }
        super.doStop();
    }

    @Override // org.eclipse.jetty.server.handler.C20769l, org.eclipse.jetty.server.AbstractC20789k
    /* renamed from: a */
    public void mo3899a(String str, C20801s sVar, HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse) throws ServletException, IOException {
        if (C20553l.f63646h.equalsIgnoreCase(httpServletRequest.mo3989E())) {
            f64484a.mo3394c("CONNECT request for {}", httpServletRequest.mo3982M());
            try {
                m4566a(sVar, httpServletRequest, httpServletResponse, httpServletRequest.mo3982M());
            } catch (Exception e) {
                AbstractC20904e eVar = f64484a;
                eVar.mo3414a("ConnectHandler " + sVar.m4154an() + ConstantUtils.PLACEHOLDER_STR_ONE + e, new Object[0]);
                f64484a.mo3393c(e);
            }
        } else {
            super.mo3899a(str, sVar, httpServletRequest, httpServletResponse);
        }
    }

    /* renamed from: a */
    protected void m4566a(C20801s sVar, HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse, String str) throws ServletException, IOException {
        if (m4571a(httpServletRequest, httpServletResponse, str)) {
            int i = 80;
            int indexOf = str.indexOf(58);
            int i2 = 0;
            if (indexOf > 0) {
                String substring = str.substring(0, indexOf);
                i = Integer.parseInt(str.substring(indexOf + 1));
                str = substring;
            }
            if (!m4554c(str)) {
                AbstractC20904e eVar = f64484a;
                eVar.mo3400b("ProxyHandler: Forbidden destination " + str, new Object[0]);
                httpServletResponse.mo3952d(403);
                sVar.m4139c(true);
                return;
            }
            try {
                SocketChannel b = m4559b(httpServletRequest, str, i);
                AbstractC20675b a = AbstractC20675b.m5059a();
                AbstractC20592e q = ((C20554m) a.m5048b()).m5631q();
                AbstractC20592e r = ((C20554m) a.m5048b()).m5630r();
                int o = q == null ? 0 : q.mo5441o();
                if (r != null) {
                    i2 = r.mo5441o();
                }
                int i3 = o + i2;
                C20566d dVar = null;
                if (i3 > 0) {
                    dVar = new C20566d(i3);
                    if (q != null) {
                        dVar.mo5455b(q);
                        q.mo5355g();
                    }
                    if (r != null) {
                        dVar.mo5455b(r);
                        r.mo5355g();
                    }
                }
                ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
                m4572a(httpServletRequest, concurrentHashMap);
                C20748a a2 = m4576a(concurrentHashMap, b, dVar);
                httpServletResponse.mo3952d(200);
                sVar.m4167aa().m5069A().mo5759c(true);
                httpServletResponse.mo4045c().close();
                m4570a(httpServletRequest, httpServletResponse, a2);
            } catch (SocketException e) {
                AbstractC20904e eVar2 = f64484a;
                eVar2.mo3400b("ConnectHandler: SocketException " + e.getMessage(), new Object[0]);
                httpServletResponse.mo3952d(500);
                sVar.m4139c(true);
            } catch (SocketTimeoutException e2) {
                AbstractC20904e eVar3 = f64484a;
                eVar3.mo3400b("ConnectHandler: SocketTimeoutException" + e2.getMessage(), new Object[0]);
                httpServletResponse.mo3952d(504);
                sVar.m4139c(true);
            } catch (IOException e3) {
                AbstractC20904e eVar4 = f64484a;
                eVar4.mo3400b("ConnectHandler: IOException" + e3.getMessage(), new Object[0]);
                httpServletResponse.mo3952d(500);
                sVar.m4139c(true);
            }
        }
    }

    /* renamed from: a */
    private C20748a m4576a(ConcurrentMap<String, Object> concurrentMap, SocketChannel socketChannel, AbstractC20592e eVar) {
        AbstractC20675b a = AbstractC20675b.m5059a();
        C20750c a2 = m4574a(concurrentMap, eVar);
        C20748a a3 = m4575a(concurrentMap, socketChannel, a.m5474q(), a.mo4523p());
        a3.m4550a(a2);
        a2.m4537a(a3);
        return a3;
    }

    /* renamed from: a */
    protected C20748a m4575a(ConcurrentMap<String, Object> concurrentMap, SocketChannel socketChannel, AbstractC20604n nVar, long j) {
        return new C20748a(concurrentMap, socketChannel, nVar, j);
    }

    /* renamed from: a */
    protected C20750c m4574a(ConcurrentMap<String, Object> concurrentMap, AbstractC20592e eVar) {
        return new C20750c(concurrentMap, eVar);
    }

    /* renamed from: b */
    private SocketChannel m4559b(HttpServletRequest httpServletRequest, String str, int i) throws IOException {
        SocketChannel a = m4573a(httpServletRequest, str, i);
        a.configureBlocking(false);
        return a;
    }

    /* renamed from: a */
    protected SocketChannel m4573a(HttpServletRequest httpServletRequest, String str, int i) throws IOException {
        SocketChannel open = SocketChannel.open();
        if (open != null) {
            try {
                f64484a.mo3394c("Establishing connection to {}:{}", str, Integer.valueOf(i));
                open.socket().setTcpNoDelay(true);
                open.socket().connect(new InetSocketAddress(str, i), m4581a());
                f64484a.mo3394c("Established connection to {}:{}", str, Integer.valueOf(i));
                return open;
            } catch (IOException e) {
                AbstractC20904e eVar = f64484a;
                eVar.mo3395c("Failed to establish connection to " + str + C16737c.f52579I + i, e);
                try {
                    open.close();
                } catch (IOException e2) {
                    f64484a.mo3390d(e2);
                }
                throw e;
            }
        } else {
            throw new IOException("unable to connect to " + str + C16737c.f52579I + i);
        }
    }

    /* renamed from: a */
    private void m4570a(HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse, AbstractC20603m mVar) throws IOException {
        httpServletRequest.mo4182a("org.eclipse.jetty.io.Connection", mVar);
        httpServletResponse.mo3952d(101);
        f64484a.mo3394c("Upgraded connection to {}", mVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m4577a(SocketChannel socketChannel, C20750c cVar) throws IOException {
        this.f64485b.m5561a(socketChannel, cVar);
        cVar.m4532c(this.f64486c);
    }

    /* renamed from: a */
    protected int m4569a(AbstractC20604n nVar, AbstractC20592e eVar, ConcurrentMap<String, Object> concurrentMap) throws IOException {
        return nVar.mo4648a(eVar);
    }

    /* renamed from: b */
    protected int m4558b(AbstractC20604n nVar, AbstractC20592e eVar, ConcurrentMap<String, Object> concurrentMap) throws IOException {
        if (eVar == null) {
            return 0;
        }
        int o = eVar.mo5441o();
        StringBuilder sb = f64484a.mo3403b() ? new StringBuilder() : null;
        int b = nVar.mo4953b(eVar);
        if (sb != null) {
            sb.append(b);
        }
        while (eVar.mo5441o() > 0 && !nVar.mo5390f()) {
            if (nVar.mo5382s() || nVar.mo5391b(m4562b())) {
                int b2 = nVar.mo4953b(eVar);
                if (sb != null) {
                    sb.append(Marker.ANY_NON_NULL_MARKER);
                    sb.append(b2);
                }
            } else {
                throw new IOException("Write timeout");
            }
        }
        f64484a.mo3394c("Written {}/{} bytes {}", sb, Integer.valueOf(o), nVar);
        eVar.mo5354h();
        return o;
    }

    /* renamed from: org.eclipse.jetty.server.handler.c$b */
    /* loaded from: classes.dex */
    private class C20749b extends AbstractC20573i {
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // org.eclipse.jetty.p561io.p562a.AbstractC20573i
        /* renamed from: a */
        public void mo4542a(AbstractC20602l lVar, AbstractC20603m mVar) {
        }

        @Override // org.eclipse.jetty.p561io.p562a.AbstractC20573i
        /* renamed from: b */
        protected void mo4541b(C20570h hVar) {
        }

        private C20749b() {
        }

        @Override // org.eclipse.jetty.p561io.p562a.AbstractC20573i
        /* renamed from: a */
        protected C20570h mo4545a(SocketChannel socketChannel, AbstractC20573i.C20577c cVar, SelectionKey selectionKey) throws IOException {
            C20570h hVar = new C20570h(socketChannel, cVar, selectionKey, socketChannel.socket().getSoTimeout());
            hVar.mo4228a(cVar.m5532b().mo4544a(socketChannel, hVar, selectionKey.attachment()));
            hVar.mo5393a(C20746c.this.f64487d);
            return hVar;
        }

        @Override // org.eclipse.jetty.p561io.p562a.AbstractC20573i
        /* renamed from: a */
        public AbstractC20563a mo4544a(SocketChannel socketChannel, AbstractC20591d dVar, Object obj) {
            C20750c cVar = (C20750c) obj;
            cVar.m4534b(System.currentTimeMillis());
            cVar.m4538a(dVar);
            return cVar;
        }

        @Override // org.eclipse.jetty.p561io.p562a.AbstractC20573i
        /* renamed from: a */
        protected void mo4543a(C20570h hVar) {
            ((C20750c) hVar.m5576C().attachment()).m4540a();
        }

        @Override // org.eclipse.jetty.p561io.p562a.AbstractC20573i
        /* renamed from: a */
        public boolean mo4546a(Runnable runnable) {
            return C20746c.this.f64488e.dispatch(runnable);
        }
    }

    /* renamed from: org.eclipse.jetty.server.handler.c$c */
    /* loaded from: classes.dex */
    public class C20750c implements AbstractC20563a {

        /* renamed from: b */
        private final CountDownLatch f64502b = new CountDownLatch(1);

        /* renamed from: c */
        private final AbstractC20592e f64503c = new C20566d(4096);

        /* renamed from: d */
        private final ConcurrentMap<String, Object> f64504d;

        /* renamed from: e */
        private volatile AbstractC20592e f64505e;

        /* renamed from: f */
        private volatile C20748a f64506f;

        /* renamed from: g */
        private volatile long f64507g;

        /* renamed from: h */
        private volatile AbstractC20591d f64508h;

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

        @Override // org.eclipse.jetty.p561io.AbstractC20603m
        /* renamed from: f */
        public void mo4529f() {
        }

        @Override // org.eclipse.jetty.p561io.p562a.AbstractC20563a
        /* renamed from: o */
        public void mo4524o() throws IOException {
        }

        public C20750c(ConcurrentMap<String, Object> concurrentMap, AbstractC20592e eVar) {
            this.f64504d = concurrentMap;
            this.f64505e = eVar;
        }

        public String toString() {
            return "ProxyToServer(:" + this.f64508h.mo5386o() + "<=>:" + this.f64508h.mo5383r() + ")";
        }

        @Override // org.eclipse.jetty.p561io.AbstractC20603m
        /* renamed from: c */
        public AbstractC20603m mo4533c() throws IOException {
            C20746c.f64484a.mo3394c("{}: begin reading from server", this);
            try {
                try {
                    try {
                        try {
                            m4525j();
                            while (true) {
                                int a = C20746c.this.m4569a(this.f64508h, this.f64503c, this.f64504d);
                                if (a == -1) {
                                    C20746c.f64484a.mo3394c("{}: server closed connection {}", this, this.f64508h);
                                    if (!this.f64508h.mo5390f() && this.f64508h.mo5381t()) {
                                        this.f64506f.m4547h();
                                    }
                                    m4535b();
                                } else if (a == 0) {
                                    break;
                                } else {
                                    C20746c.f64484a.mo3394c("{}: read from server {} bytes {}", this, Integer.valueOf(a), this.f64508h);
                                    C20746c.f64484a.mo3394c("{}: written to {} {} bytes", this, this.f64506f, Integer.valueOf(C20746c.this.m4558b(this.f64506f.f64496e, this.f64503c, this.f64504d)));
                                }
                            }
                            C20746c.f64484a.mo3394c("{}: end reading from server", this);
                            return this;
                        } catch (ClosedChannelException e) {
                            C20746c.f64484a.mo3393c(e);
                            throw e;
                        }
                    } catch (RuntimeException e2) {
                        AbstractC20904e eVar = C20746c.f64484a;
                        eVar.mo3415a(this + ": unexpected exception", e2);
                        m4527h();
                        throw e2;
                    }
                } catch (IOException e3) {
                    AbstractC20904e eVar2 = C20746c.f64484a;
                    eVar2.mo3415a(this + ": unexpected exception", e3);
                    m4527h();
                    throw e3;
                }
            } catch (Throwable th) {
                C20746c.f64484a.mo3394c("{}: end reading from server", this);
                throw th;
            }
        }

        /* renamed from: j */
        private void m4525j() throws IOException {
            synchronized (this) {
                if (this.f64505e != null) {
                    C20746c.f64484a.mo3394c("{}: written to server {} bytes", this, Integer.valueOf(C20746c.this.m4558b(this.f64508h, this.f64505e, this.f64504d)));
                    this.f64505e = null;
                }
            }
        }

        /* renamed from: a */
        public void m4537a(C20748a aVar) {
            this.f64506f = aVar;
        }

        @Override // org.eclipse.jetty.p561io.AbstractC20603m
        /* renamed from: p */
        public long mo4523p() {
            return this.f64507g;
        }

        /* renamed from: b */
        public void m4534b(long j) {
            this.f64507g = j;
        }

        /* renamed from: a */
        public void m4538a(AbstractC20591d dVar) {
            this.f64508h = dVar;
        }

        /* renamed from: a */
        public void m4540a() {
            this.f64502b.countDown();
        }

        /* renamed from: c */
        public void m4532c(long j) throws IOException {
            try {
                this.f64502b.await(j, TimeUnit.MILLISECONDS);
            } catch (InterruptedException e) {
                throw new IOException() { // from class: org.eclipse.jetty.server.handler.ConnectHandler$ProxyToServerConnection$1
                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        initCause(e);
                    }
                };
            }
        }

        /* renamed from: b */
        public void m4535b() throws IOException {
            this.f64506f.m4552a();
        }

        /* renamed from: g */
        public void m4528g() throws IOException {
            this.f64508h.mo4644j();
        }

        /* renamed from: h */
        public void m4527h() {
            try {
                m4535b();
            } catch (IOException e) {
                AbstractC20904e eVar = C20746c.f64484a;
                eVar.mo3395c(this + ": unexpected exception closing the client", e);
            }
            try {
                m4528g();
            } catch (IOException e2) {
                AbstractC20904e eVar2 = C20746c.f64484a;
                eVar2.mo3395c(this + ": unexpected exception closing the server", e2);
            }
        }

        /* renamed from: i */
        public void m4526i() throws IOException {
            m4525j();
            this.f64508h.mo4646c();
        }

        @Override // org.eclipse.jetty.p561io.AbstractC20603m
        /* renamed from: a */
        public void mo4539a(long j) {
            try {
                m4526i();
            } catch (Exception e) {
                C20746c.f64484a.mo3393c(e);
                m4527h();
            }
        }
    }

    /* renamed from: org.eclipse.jetty.server.handler.c$a */
    /* loaded from: classes.dex */
    public class C20748a implements AbstractC20563a {

        /* renamed from: c */
        private final ConcurrentMap<String, Object> f64494c;

        /* renamed from: d */
        private final SocketChannel f64495d;

        /* renamed from: e */
        private final AbstractC20604n f64496e;

        /* renamed from: f */
        private final long f64497f;

        /* renamed from: g */
        private volatile C20750c f64498g;

        /* renamed from: b */
        private final AbstractC20592e f64493b = new C20566d(4096);

        /* renamed from: h */
        private boolean f64499h = true;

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

        @Override // org.eclipse.jetty.p561io.AbstractC20603m
        /* renamed from: f */
        public void mo4529f() {
        }

        @Override // org.eclipse.jetty.p561io.p562a.AbstractC20563a
        /* renamed from: o */
        public void mo4524o() throws IOException {
        }

        public C20748a(ConcurrentMap<String, Object> concurrentMap, SocketChannel socketChannel, AbstractC20604n nVar, long j) {
            this.f64494c = concurrentMap;
            this.f64495d = socketChannel;
            this.f64496e = nVar;
            this.f64497f = j;
        }

        public String toString() {
            return "ClientToProxy(:" + this.f64496e.mo5386o() + "<=>:" + this.f64496e.mo5383r() + ")";
        }

        @Override // org.eclipse.jetty.p561io.AbstractC20603m
        /* renamed from: c */
        public AbstractC20603m mo4533c() throws IOException {
            C20746c.f64484a.mo3394c("{}: begin reading from client", this);
            try {
                try {
                    try {
                        try {
                            if (this.f64499h) {
                                this.f64499h = false;
                                C20746c.this.m4577a(this.f64495d, this.f64498g);
                                C20746c.f64484a.mo3394c("{}: registered channel {} with connection {}", this, this.f64495d, this.f64498g);
                            }
                            while (true) {
                                int a = C20746c.this.m4569a(this.f64496e, this.f64493b, this.f64494c);
                                if (a == -1) {
                                    C20746c.f64484a.mo3394c("{}: client closed connection {}", this, this.f64496e);
                                    if (!this.f64496e.mo5390f() && this.f64496e.mo5381t()) {
                                        this.f64498g.m4526i();
                                    }
                                    m4549b();
                                } else if (a == 0) {
                                    break;
                                } else {
                                    C20746c.f64484a.mo3394c("{}: read from client {} bytes {}", this, Integer.valueOf(a), this.f64496e);
                                    C20746c.f64484a.mo3394c("{}: written to {} {} bytes", this, this.f64498g, Integer.valueOf(C20746c.this.m4558b(this.f64498g.f64508h, this.f64493b, this.f64494c)));
                                }
                            }
                            C20746c.f64484a.mo3394c("{}: end reading from client", this);
                            return this;
                        } catch (ClosedChannelException e) {
                            C20746c.f64484a.mo3393c(e);
                            m4549b();
                            throw e;
                        }
                    } catch (RuntimeException e2) {
                        AbstractC20904e eVar = C20746c.f64484a;
                        eVar.mo3415a(this + ": unexpected exception", e2);
                        m4548g();
                        throw e2;
                    }
                } catch (IOException e3) {
                    AbstractC20904e eVar2 = C20746c.f64484a;
                    eVar2.mo3415a(this + ": unexpected exception", e3);
                    m4548g();
                    throw e3;
                }
            } catch (Throwable th) {
                C20746c.f64484a.mo3394c("{}: end reading from client", this);
                throw th;
            }
        }

        @Override // org.eclipse.jetty.p561io.AbstractC20603m
        /* renamed from: p */
        public long mo4523p() {
            return this.f64497f;
        }

        /* renamed from: a */
        public void m4550a(C20750c cVar) {
            this.f64498g = cVar;
        }

        /* renamed from: a */
        public void m4552a() throws IOException {
            this.f64496e.mo4644j();
        }

        /* renamed from: b */
        public void m4549b() throws IOException {
            this.f64498g.m4528g();
        }

        /* renamed from: g */
        public void m4548g() {
            try {
                m4552a();
            } catch (IOException e) {
                AbstractC20904e eVar = C20746c.f64484a;
                eVar.mo3395c(this + ": unexpected exception closing the client", e);
            }
            try {
                m4549b();
            } catch (IOException e2) {
                AbstractC20904e eVar2 = C20746c.f64484a;
                eVar2.mo3395c(this + ": unexpected exception closing the server", e2);
            }
        }

        /* renamed from: h */
        public void m4547h() throws IOException {
            this.f64496e.mo4646c();
        }

        @Override // org.eclipse.jetty.p561io.AbstractC20603m
        /* renamed from: a */
        public void mo4539a(long j) {
            try {
                m4547h();
            } catch (Exception e) {
                C20746c.f64484a.mo3393c(e);
                m4548g();
            }
        }
    }

    /* renamed from: a */
    public void m4579a(String str) {
        m4578a(str, this.f64490h);
    }

    /* renamed from: b */
    public void m4560b(String str) {
        m4578a(str, this.f64491i);
    }

    /* renamed from: a */
    public void m4564a(String[] strArr) {
        m4563a(strArr, this.f64490h);
    }

    /* renamed from: b */
    public void m4556b(String[] strArr) {
        m4563a(strArr, this.f64491i);
    }

    /* renamed from: a */
    protected void m4563a(String[] strArr, HostMap<String> hostMap) {
        hostMap.clear();
        if (strArr != null && strArr.length > 0) {
            for (String str : strArr) {
                m4578a(str, hostMap);
            }
        }
    }

    /* renamed from: a */
    private void m4578a(String str, HostMap<String> hostMap) {
        if (str != null && str.length() > 0) {
            String trim = str.trim();
            if (hostMap.get(trim) == null) {
                hostMap.put(trim, trim);
            }
        }
    }

    /* renamed from: c */
    public boolean m4554c(String str) {
        if (this.f64490h.size() <= 0 || this.f64490h.getLazyMatches(str) != null) {
            return this.f64491i.size() <= 0 || this.f64491i.getLazyMatches(str) == null;
        }
        return false;
    }

    @Override // org.eclipse.jetty.server.handler.AbstractC20745b, org.eclipse.jetty.util.p573b.C20886b, org.eclipse.jetty.util.p573b.AbstractC20893e
    /* renamed from: a */
    public void mo3151a(Appendable appendable, String str) throws IOException {
        mo3495a(appendable);
        if (this.f64489g) {
            m3493a(appendable, str, Arrays.asList(this.f64488e, this.f64485b), C20976v.m2934a(mo4256p()), m3489al());
        } else {
            m3493a(appendable, str, Arrays.asList(this.f64485b), C20976v.m2934a(mo4256p()), m3489al());
        }
    }
}
