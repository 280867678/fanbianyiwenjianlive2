package p054c.p055a.p060e;

import com.pili.pldroid.player.AVOptions;
import java.io.EOFException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;
import java.util.ArrayList;
import java.util.List;
import p462d.AsyncTimeout;
import p462d.Buffer;
import p462d.BufferedSource;
import p462d.Sink;
import p462d.Source;
import p462d.Timeout;

/* renamed from: c.a.e.i */
/* loaded from: classes.dex */
public final class Http2Stream {

    /* renamed from: i */
    static final /* synthetic */ boolean f4711i = !Http2Stream.class.desiredAssertionStatus();

    /* renamed from: b */
    long f4713b;

    /* renamed from: c */
    final int f4714c;

    /* renamed from: d */
    final Http2Connection f4715d;

    /* renamed from: e */
    final C0861a f4716e;

    /* renamed from: j */
    private final List<Header> f4720j;

    /* renamed from: k */
    private List<Header> f4721k;

    /* renamed from: l */
    private boolean f4722l;

    /* renamed from: m */
    private final C0862b f4723m;

    /* renamed from: a */
    long f4712a = 0;

    /* renamed from: f */
    final C0863c f4717f = new C0863c();

    /* renamed from: g */
    final C0863c f4718g = new C0863c();

    /* renamed from: h */
    ErrorCode f4719h = null;

    /* JADX INFO: Access modifiers changed from: package-private */
    public Http2Stream(int i, Http2Connection gVar, boolean z, boolean z2, List<Header> list) {
        if (gVar == null) {
            throw new NullPointerException("connection == null");
        } else if (list != null) {
            this.f4714c = i;
            this.f4715d = gVar;
            this.f4713b = gVar.f4650m.m21253d();
            this.f4723m = new C0862b(gVar.f4649l.m21253d());
            this.f4716e = new C0861a();
            this.f4723m.f4731b = z2;
            this.f4716e.f4726b = z;
            this.f4720j = list;
        } else {
            throw new NullPointerException("requestHeaders == null");
        }
    }

    /* renamed from: a */
    public int m21315a() {
        return this.f4714c;
    }

    /* renamed from: b */
    public synchronized boolean m21310b() {
        if (this.f4719h != null) {
            return false;
        }
        if ((this.f4723m.f4731b || this.f4723m.f4730a) && (this.f4716e.f4726b || this.f4716e.f4725a)) {
            if (this.f4722l) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: c */
    public boolean m21308c() {
        return this.f4715d.f4639b == ((this.f4714c & 1) == 1);
    }

    /* renamed from: d */
    public synchronized List<Header> m21306d() throws IOException {
        List<Header> list;
        if (m21308c()) {
            this.f4717f.m317c();
            while (this.f4721k == null && this.f4719h == null) {
                m21297l();
            }
            this.f4717f.m21292b();
            list = this.f4721k;
            if (list != null) {
                this.f4721k = null;
            } else {
                throw new StreamResetException(this.f4719h);
            }
        } else {
            throw new IllegalStateException("servers cannot read response headers");
        }
        return list;
    }

    /* renamed from: e */
    public Timeout m21304e() {
        return this.f4717f;
    }

    /* renamed from: f */
    public Timeout m21303f() {
        return this.f4718g;
    }

    /* renamed from: g */
    public Source m21302g() {
        return this.f4723m;
    }

    /* renamed from: h */
    public Sink m21301h() {
        synchronized (this) {
            if (!this.f4722l && !m21308c()) {
                throw new IllegalStateException("reply before requesting the sink");
            }
        }
        return this.f4716e;
    }

    /* renamed from: a */
    public void m21313a(ErrorCode bVar) throws IOException {
        if (m21305d(bVar)) {
            this.f4715d.m21355b(this.f4714c, bVar);
        }
    }

    /* renamed from: b */
    public void m21309b(ErrorCode bVar) {
        if (m21305d(bVar)) {
            this.f4715d.m21368a(this.f4714c, bVar);
        }
    }

    /* renamed from: d */
    private boolean m21305d(ErrorCode bVar) {
        if (f4711i || !Thread.holdsLock(this)) {
            synchronized (this) {
                if (this.f4719h != null) {
                    return false;
                }
                if (this.f4723m.f4731b && this.f4716e.f4726b) {
                    return false;
                }
                this.f4719h = bVar;
                notifyAll();
                this.f4715d.m21356b(this.f4714c);
                return true;
            }
        }
        throw new AssertionError();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m21311a(List<Header> list) {
        boolean z;
        if (f4711i || !Thread.holdsLock(this)) {
            synchronized (this) {
                z = true;
                this.f4722l = true;
                if (this.f4721k == null) {
                    this.f4721k = list;
                    z = m21310b();
                    notifyAll();
                } else {
                    ArrayList arrayList = new ArrayList();
                    arrayList.addAll(this.f4721k);
                    arrayList.add(null);
                    arrayList.addAll(list);
                    this.f4721k = arrayList;
                }
            }
            if (!z) {
                this.f4715d.m21356b(this.f4714c);
                return;
            }
            return;
        }
        throw new AssertionError();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m21312a(BufferedSource eVar, int i) throws IOException {
        if (f4711i || !Thread.holdsLock(this)) {
            this.f4723m.m21294a(eVar, i);
            return;
        }
        throw new AssertionError();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: i */
    public void m21300i() {
        boolean b;
        if (f4711i || !Thread.holdsLock(this)) {
            synchronized (this) {
                this.f4723m.f4731b = true;
                b = m21310b();
                notifyAll();
            }
            if (!b) {
                this.f4715d.m21356b(this.f4714c);
                return;
            }
            return;
        }
        throw new AssertionError();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public synchronized void m21307c(ErrorCode bVar) {
        if (this.f4719h == null) {
            this.f4719h = bVar;
            notifyAll();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Http2Stream.java */
    /* renamed from: c.a.e.i$b */
    /* loaded from: classes.dex */
    public final class C0862b implements Source {

        /* renamed from: c */
        static final /* synthetic */ boolean f4729c = !Http2Stream.class.desiredAssertionStatus();

        /* renamed from: a */
        boolean f4730a;

        /* renamed from: b */
        boolean f4731b;

        /* renamed from: e */
        private final Buffer f4733e = new Buffer();

        /* renamed from: f */
        private final Buffer f4734f = new Buffer();

        /* renamed from: g */
        private final long f4735g;

        C0862b(long j) {
            this.f4735g = j;
        }

        @Override // p462d.Source
        /* renamed from: a */
        public long mo184a(Buffer cVar, long j) throws IOException {
            if (j >= 0) {
                synchronized (Http2Stream.this) {
                    m21295a();
                    m21293b();
                    if (this.f4734f.m312a() == 0) {
                        return -1L;
                    }
                    long a = this.f4734f.mo184a(cVar, Math.min(j, this.f4734f.m312a()));
                    Http2Stream.this.f4712a += a;
                    if (Http2Stream.this.f4712a >= Http2Stream.this.f4715d.f4649l.m21253d() / 2) {
                        Http2Stream.this.f4715d.m21369a(Http2Stream.this.f4714c, Http2Stream.this.f4712a);
                        Http2Stream.this.f4712a = 0L;
                    }
                    synchronized (Http2Stream.this.f4715d) {
                        Http2Stream.this.f4715d.f4647j += a;
                        if (Http2Stream.this.f4715d.f4647j >= Http2Stream.this.f4715d.f4649l.m21253d() / 2) {
                            Http2Stream.this.f4715d.m21369a(0, Http2Stream.this.f4715d.f4647j);
                            Http2Stream.this.f4715d.f4647j = 0L;
                        }
                    }
                    return a;
                }
            }
            throw new IllegalArgumentException("byteCount < 0: " + j);
        }

        /* renamed from: a */
        private void m21295a() throws IOException {
            Http2Stream.this.f4717f.m317c();
            while (this.f4734f.m312a() == 0 && !this.f4731b && !this.f4730a && Http2Stream.this.f4719h == null) {
                try {
                    Http2Stream.this.m21297l();
                } finally {
                    Http2Stream.this.f4717f.m21292b();
                }
            }
        }

        /* renamed from: a */
        void m21294a(BufferedSource eVar, long j) throws IOException {
            boolean z;
            boolean z2;
            boolean z3;
            if (f4729c || !Thread.holdsLock(Http2Stream.this)) {
                while (j > 0) {
                    synchronized (Http2Stream.this) {
                        z = this.f4731b;
                        z2 = true;
                        z3 = this.f4734f.m312a() + j > this.f4735g;
                    }
                    if (z3) {
                        eVar.mo213i(j);
                        Http2Stream.this.m21309b(ErrorCode.FLOW_CONTROL_ERROR);
                        return;
                    } else if (z) {
                        eVar.mo213i(j);
                        return;
                    } else {
                        long a = eVar.mo184a(this.f4733e, j);
                        if (a != -1) {
                            j -= a;
                            synchronized (Http2Stream.this) {
                                if (this.f4734f.m312a() != 0) {
                                    z2 = false;
                                }
                                this.f4734f.mo246a((Source) this.f4733e);
                                if (z2) {
                                    Http2Stream.this.notifyAll();
                                }
                            }
                        } else {
                            throw new EOFException();
                        }
                    }
                }
                return;
            }
            throw new AssertionError();
        }

        @Override // p462d.Source
        public Timeout timeout() {
            return Http2Stream.this.f4717f;
        }

        @Override // p462d.Source, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            synchronized (Http2Stream.this) {
                this.f4730a = true;
                this.f4734f.m280t();
                Http2Stream.this.notifyAll();
            }
            Http2Stream.this.m21299j();
        }

        /* renamed from: b */
        private void m21293b() throws IOException {
            if (this.f4730a) {
                throw new IOException("stream closed");
            } else if (Http2Stream.this.f4719h != null) {
                throw new StreamResetException(Http2Stream.this.f4719h);
            }
        }
    }

    /* renamed from: j */
    void m21299j() throws IOException {
        boolean z;
        boolean b;
        if (f4711i || !Thread.holdsLock(this)) {
            synchronized (this) {
                z = !this.f4723m.f4731b && this.f4723m.f4730a && (this.f4716e.f4726b || this.f4716e.f4725a);
                b = m21310b();
            }
            if (z) {
                m21313a(ErrorCode.CANCEL);
            } else if (!b) {
                this.f4715d.m21356b(this.f4714c);
            }
        } else {
            throw new AssertionError();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Http2Stream.java */
    /* renamed from: c.a.e.i$a */
    /* loaded from: classes.dex */
    public final class C0861a implements Sink {

        /* renamed from: c */
        static final /* synthetic */ boolean f4724c = !Http2Stream.class.desiredAssertionStatus();

        /* renamed from: a */
        boolean f4725a;

        /* renamed from: b */
        boolean f4726b;

        /* renamed from: e */
        private final Buffer f4728e = new Buffer();

        C0861a() {
        }

        @Override // p462d.Sink
        public void write(Buffer cVar, long j) throws IOException {
            if (f4724c || !Thread.holdsLock(Http2Stream.this)) {
                this.f4728e.write(cVar, j);
                while (this.f4728e.m312a() >= 16384) {
                    m21296a(false);
                }
                return;
            }
            throw new AssertionError();
        }

        /* renamed from: a */
        private void m21296a(boolean z) throws IOException {
            long min;
            synchronized (Http2Stream.this) {
                Http2Stream.this.f4718g.m317c();
                while (Http2Stream.this.f4713b <= 0 && !this.f4726b && !this.f4725a && Http2Stream.this.f4719h == null) {
                    Http2Stream.this.m21297l();
                }
                Http2Stream.this.f4718g.m21292b();
                Http2Stream.this.m21298k();
                min = Math.min(Http2Stream.this.f4713b, this.f4728e.m312a());
                Http2Stream.this.f4713b -= min;
            }
            Http2Stream.this.f4718g.m317c();
            try {
                Http2Stream.this.f4715d.m21364a(Http2Stream.this.f4714c, z && min == this.f4728e.m312a(), this.f4728e, min);
            } finally {
                Http2Stream.this.f4718g.m21292b();
            }
        }

        @Override // p462d.Sink, java.io.Flushable
        public void flush() throws IOException {
            if (f4724c || !Thread.holdsLock(Http2Stream.this)) {
                synchronized (Http2Stream.this) {
                    Http2Stream.this.m21298k();
                }
                while (this.f4728e.m312a() > 0) {
                    m21296a(false);
                    Http2Stream.this.f4715d.m21357b();
                }
                return;
            }
            throw new AssertionError();
        }

        @Override // p462d.Sink
        public Timeout timeout() {
            return Http2Stream.this.f4718g;
        }

        @Override // p462d.Sink, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (f4724c || !Thread.holdsLock(Http2Stream.this)) {
                synchronized (Http2Stream.this) {
                    if (!this.f4725a) {
                        if (!Http2Stream.this.f4716e.f4726b) {
                            if (this.f4728e.m312a() > 0) {
                                while (this.f4728e.m312a() > 0) {
                                    m21296a(true);
                                }
                            } else {
                                Http2Stream.this.f4715d.m21364a(Http2Stream.this.f4714c, true, (Buffer) null, 0L);
                            }
                        }
                        synchronized (Http2Stream.this) {
                            this.f4725a = true;
                        }
                        Http2Stream.this.f4715d.m21357b();
                        Http2Stream.this.m21299j();
                        return;
                    }
                    return;
                }
            }
            throw new AssertionError();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m21314a(long j) {
        this.f4713b += j;
        if (j > 0) {
            notifyAll();
        }
    }

    /* renamed from: k */
    void m21298k() throws IOException {
        if (this.f4716e.f4725a) {
            throw new IOException("stream closed");
        } else if (!this.f4716e.f4726b) {
            ErrorCode bVar = this.f4719h;
            if (bVar != null) {
                throw new StreamResetException(bVar);
            }
        } else {
            throw new IOException("stream finished");
        }
    }

    /* renamed from: l */
    void m21297l() throws InterruptedIOException {
        try {
            wait();
        } catch (InterruptedException unused) {
            throw new InterruptedIOException();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Http2Stream.java */
    /* renamed from: c.a.e.i$c */
    /* loaded from: classes.dex */
    public class C0863c extends AsyncTimeout {
        C0863c() {
        }

        @Override // p462d.AsyncTimeout
        /* renamed from: a */
        protected void mo248a() {
            Http2Stream.this.m21309b(ErrorCode.CANCEL);
        }

        @Override // p462d.AsyncTimeout
        /* renamed from: a */
        protected IOException mo247a(IOException iOException) {
            SocketTimeoutException socketTimeoutException = new SocketTimeoutException(AVOptions.KEY_PREPARE_TIMEOUT);
            if (iOException != null) {
                socketTimeoutException.initCause(iOException);
            }
            return socketTimeoutException;
        }

        /* renamed from: b */
        public void m21292b() throws IOException {
            if (m315r_()) {
                throw mo247a((IOException) null);
            }
        }
    }
}
