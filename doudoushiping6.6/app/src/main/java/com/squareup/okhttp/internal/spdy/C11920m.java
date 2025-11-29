package com.squareup.okhttp.internal.spdy;

import com.squareup.okhttp.Protocol;
import com.squareup.okhttp.internal.AbstractRunnableC11885f;
import com.squareup.okhttp.internal.C11892i;
import com.squareup.okhttp.internal.spdy.AbstractC11894a;
import java.io.Closeable;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import okio.AbstractC20178e;
import okio.ByteString;
import okio.C20173c;
import okio.C20188o;

/* renamed from: com.squareup.okhttp.internal.spdy.m */
/* loaded from: classes5.dex */
public final class C11920m implements Closeable {

    /* renamed from: l */
    static final /* synthetic */ boolean f40537l = !C11920m.class.desiredAssertionStatus();

    /* renamed from: m */
    private static final ExecutorService f40538m = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60, TimeUnit.SECONDS, new SynchronousQueue(), C11892i.m32360a("OkHttp SpdyConnection", true));

    /* renamed from: y */
    private static final int f40539y = 16777216;

    /* renamed from: A */
    private final Set<Integer> f40540A;

    /* renamed from: a */
    final Protocol f40541a;

    /* renamed from: b */
    final boolean f40542b;

    /* renamed from: c */
    long f40543c;

    /* renamed from: d */
    long f40544d;

    /* renamed from: e */
    final C11916k f40545e;

    /* renamed from: f */
    final C11916k f40546f;

    /* renamed from: g */
    final AbstractC11937o f40547g;

    /* renamed from: h */
    final Socket f40548h;

    /* renamed from: i */
    final AbstractC11896b f40549i;

    /* renamed from: j */
    final long f40550j;

    /* renamed from: k */
    final C11929b f40551k;

    /* renamed from: n */
    private final AbstractC11908g f40552n;

    /* renamed from: o */
    private final Map<Integer, C11932n> f40553o;

    /* renamed from: p */
    private final String f40554p;

    /* renamed from: q */
    private int f40555q;

    /* renamed from: r */
    private int f40556r;

    /* renamed from: s */
    private boolean f40557s;

    /* renamed from: t */
    private long f40558t;

    /* renamed from: u */
    private final ExecutorService f40559u;

    /* renamed from: v */
    private Map<Integer, C11913i> f40560v;

    /* renamed from: w */
    private final AbstractC11914j f40561w;

    /* renamed from: x */
    private int f40562x;

    /* renamed from: z */
    private boolean f40563z;

    private C11920m(C11928a aVar) throws IOException {
        this.f40553o = new HashMap();
        this.f40558t = System.nanoTime();
        this.f40543c = 0L;
        this.f40545e = new C11916k();
        this.f40546f = new C11916k();
        this.f40563z = false;
        this.f40540A = new LinkedHashSet();
        this.f40541a = aVar.f40593d;
        this.f40561w = aVar.f40594e;
        this.f40542b = aVar.f40595f;
        this.f40552n = aVar.f40592c;
        int i = 2;
        this.f40556r = aVar.f40595f ? 1 : 2;
        if (aVar.f40595f && this.f40541a == Protocol.HTTP_2) {
            this.f40556r += 2;
        }
        this.f40562x = aVar.f40595f ? 1 : i;
        if (aVar.f40595f) {
            this.f40545e.m32265a(7, 0, 16777216);
        }
        this.f40554p = aVar.f40590a;
        if (this.f40541a == Protocol.HTTP_2) {
            this.f40547g = new C11901e();
            this.f40559u = new ThreadPoolExecutor(0, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), C11892i.m32360a(String.format("OkHttp %s Push Observer", this.f40554p), true));
        } else if (this.f40541a == Protocol.SPDY_3) {
            this.f40547g = new C11917l();
            this.f40559u = null;
        } else {
            throw new AssertionError(this.f40541a);
        }
        this.f40544d = this.f40546f.m32250j(65536);
        this.f40548h = aVar.f40591b;
        this.f40549i = this.f40547g.mo32103a(C20188o.m7402a(C20188o.m7404a(aVar.f40591b)), this.f40542b);
        this.f40550j = this.f40547g.mo32101b();
        this.f40551k = new C11929b();
        new Thread(this.f40551k).start();
    }

    /* renamed from: a */
    public Protocol m32219a() {
        return this.f40541a;
    }

    /* renamed from: b */
    public synchronized int m32194b() {
        return this.f40553o.size();
    }

    /* renamed from: a */
    synchronized C11932n m32218a(int i) {
        return this.f40553o.get(Integer.valueOf(i));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public synchronized C11932n m32193b(int i) {
        C11932n remove;
        remove = this.f40553o.remove(Integer.valueOf(i));
        if (remove != null && this.f40553o.isEmpty()) {
            m32196a(true);
        }
        return remove;
    }

    /* renamed from: a */
    private synchronized void m32196a(boolean z) {
        long nanoTime;
        if (z) {
            try {
                nanoTime = System.nanoTime();
            } catch (Throwable th) {
                throw th;
            }
        } else {
            nanoTime = Long.MAX_VALUE;
        }
        this.f40558t = nanoTime;
    }

    /* renamed from: c */
    public synchronized boolean m32185c() {
        return this.f40558t != Long.MAX_VALUE;
    }

    /* renamed from: d */
    public synchronized long m32180d() {
        return this.f40558t;
    }

    /* renamed from: a */
    public C11932n m32214a(int i, List<C11897c> list, boolean z) throws IOException {
        if (this.f40542b) {
            throw new IllegalStateException("Client cannot push requests.");
        } else if (this.f40541a == Protocol.HTTP_2) {
            return m32213a(i, list, z, false);
        } else {
            throw new IllegalStateException("protocol != HTTP_2");
        }
    }

    /* renamed from: a */
    public C11932n m32197a(List<C11897c> list, boolean z, boolean z2) throws IOException {
        return m32213a(0, list, z, z2);
    }

    /* renamed from: a */
    private C11932n m32213a(int i, List<C11897c> list, boolean z, boolean z2) throws IOException {
        int i2;
        C11932n nVar;
        boolean z3 = !z;
        boolean z4 = !z2;
        synchronized (this.f40549i) {
            synchronized (this) {
                if (!this.f40557s) {
                    i2 = this.f40556r;
                    this.f40556r += 2;
                    nVar = new C11932n(i2, this, z3, z4, list);
                    if (nVar.m32138b()) {
                        this.f40553o.put(Integer.valueOf(i2), nVar);
                        m32196a(false);
                    }
                } else {
                    throw new IOException("shutdown");
                }
            }
            if (i == 0) {
                this.f40549i.mo32222a(z3, z4, i2, i, list);
            } else if (!this.f40542b) {
                this.f40549i.mo32234a(i, i2, list);
            } else {
                throw new IllegalArgumentException("client streams shouldn't have associated stream IDs");
            }
        }
        if (!z) {
            this.f40549i.mo32220c();
        }
        return nVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m32211a(int i, boolean z, List<C11897c> list) throws IOException {
        this.f40549i.mo32225a(z, i, list);
    }

    /* renamed from: a */
    public void m32210a(int i, boolean z, C20173c cVar, long j) throws IOException {
        int min;
        long j2;
        if (j == 0) {
            this.f40549i.mo32223a(z, i, cVar, 0);
            return;
        }
        while (j > 0) {
            synchronized (this) {
                while (this.f40544d <= 0) {
                    try {
                        wait();
                    } catch (InterruptedException unused) {
                        throw new InterruptedIOException();
                    }
                }
                min = (int) Math.min(Math.min(j, this.f40544d), this.f40550j);
                j2 = min;
                this.f40544d -= j2;
            }
            j -= j2;
            this.f40549i.mo32223a(z && j == 0, i, cVar, min);
        }
    }

    /* renamed from: a */
    void m32209a(long j) {
        this.f40544d += j;
        if (j > 0) {
            notifyAll();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m32216a(final int i, final ErrorCode errorCode) {
        f40538m.submit(new AbstractRunnableC11885f("OkHttp %s stream %d", new Object[]{this.f40554p, Integer.valueOf(i)}) { // from class: com.squareup.okhttp.internal.spdy.m.1
            @Override // com.squareup.okhttp.internal.AbstractRunnableC11885f
            /* renamed from: e */
            public void mo32146e() {
                try {
                    C11920m.this.m32192b(i, errorCode);
                } catch (IOException unused) {
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m32192b(int i, ErrorCode errorCode) throws IOException {
        this.f40549i.mo32231a(i, errorCode);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m32217a(final int i, final long j) {
        f40538m.submit(new AbstractRunnableC11885f("OkHttp Window Update %s stream %d", new Object[]{this.f40554p, Integer.valueOf(i)}) { // from class: com.squareup.okhttp.internal.spdy.m.2
            @Override // com.squareup.okhttp.internal.AbstractRunnableC11885f
            /* renamed from: e */
            public void mo32146e() {
                try {
                    C11920m.this.f40549i.mo32232a(i, j);
                } catch (IOException unused) {
                }
            }
        });
    }

    /* renamed from: e */
    public C11913i m32177e() throws IOException {
        int i;
        C11913i iVar = new C11913i();
        synchronized (this) {
            if (!this.f40557s) {
                i = this.f40562x;
                this.f40562x += 2;
                if (this.f40560v == null) {
                    this.f40560v = new HashMap();
                }
                this.f40560v.put(Integer.valueOf(i), iVar);
            } else {
                throw new IOException("shutdown");
            }
        }
        m32186b(false, i, 1330343787, iVar);
        return iVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m32195a(final boolean z, final int i, final int i2, final C11913i iVar) {
        f40538m.submit(new AbstractRunnableC11885f("OkHttp %s ping %08x%08x", new Object[]{this.f40554p, Integer.valueOf(i), Integer.valueOf(i2)}) { // from class: com.squareup.okhttp.internal.spdy.m.3
            @Override // com.squareup.okhttp.internal.AbstractRunnableC11885f
            /* renamed from: e */
            public void mo32146e() {
                try {
                    C11920m.this.m32186b(z, i, i2, iVar);
                } catch (IOException unused) {
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m32186b(boolean z, int i, int i2, C11913i iVar) throws IOException {
        synchronized (this.f40549i) {
            if (iVar != null) {
                iVar.m32276a();
            }
            this.f40549i.mo32226a(z, i, i2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public synchronized C11913i m32184c(int i) {
        return this.f40560v != null ? this.f40560v.remove(Integer.valueOf(i)) : null;
    }

    /* renamed from: f */
    public void m32175f() throws IOException {
        this.f40549i.mo32220c();
    }

    /* renamed from: a */
    public void m32208a(ErrorCode errorCode) throws IOException {
        synchronized (this.f40549i) {
            synchronized (this) {
                if (!this.f40557s) {
                    this.f40557s = true;
                    this.f40549i.mo32230a(this.f40555q, errorCode, C11892i.f40399a);
                }
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        m32207a(ErrorCode.NO_ERROR, ErrorCode.CANCEL);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m32207a(ErrorCode errorCode, ErrorCode errorCode2) throws IOException {
        IOException e;
        int i;
        C11932n[] nVarArr;
        if (f40537l || !Thread.holdsLock(this)) {
            C11913i[] iVarArr = null;
            try {
                m32208a(errorCode);
                e = null;
            } catch (IOException e2) {
                e = e2;
            }
            synchronized (this) {
                if (!this.f40553o.isEmpty()) {
                    nVarArr = (C11932n[]) this.f40553o.values().toArray(new C11932n[this.f40553o.size()]);
                    this.f40553o.clear();
                    m32196a(false);
                } else {
                    nVarArr = null;
                }
                if (this.f40560v != null) {
                    iVarArr = (C11913i[]) this.f40560v.values().toArray(new C11913i[this.f40560v.size()]);
                    this.f40560v = null;
                }
            }
            if (nVarArr != null) {
                IOException e3 = e;
                for (C11932n nVar : nVarArr) {
                    try {
                        nVar.m32143a(errorCode2);
                    } catch (IOException e4) {
                        e3 = e4;
                        if (e3 != null) {
                        }
                    }
                }
                e = e3;
            }
            if (iVarArr != null) {
                for (C11913i iVar : iVarArr) {
                    iVar.m32273c();
                }
            }
            try {
                this.f40549i.close();
            } catch (IOException e5) {
                e = e5;
                if (e == null) {
                }
            }
            try {
                this.f40548h.close();
            } catch (IOException e6) {
                e = e6;
            }
            if (e != null) {
                throw e;
            }
            return;
        }
        throw new AssertionError();
    }

    /* renamed from: g */
    public void m32173g() throws IOException {
        this.f40549i.mo32235a();
        this.f40549i.mo32228a(this.f40545e);
        int j = this.f40545e.m32250j(65536);
        if (j != 65536) {
            this.f40549i.mo32232a(0, j - 65536);
        }
    }

    /* renamed from: com.squareup.okhttp.internal.spdy.m$a */
    /* loaded from: classes5.dex */
    public static class C11928a {

        /* renamed from: a */
        private String f40590a;

        /* renamed from: b */
        private Socket f40591b;

        /* renamed from: c */
        private AbstractC11908g f40592c;

        /* renamed from: d */
        private Protocol f40593d;

        /* renamed from: e */
        private AbstractC11914j f40594e;

        /* renamed from: f */
        private boolean f40595f;

        public C11928a(boolean z, Socket socket) throws IOException {
            this(((InetSocketAddress) socket.getRemoteSocketAddress()).getHostName(), z, socket);
        }

        public C11928a(String str, boolean z, Socket socket) throws IOException {
            this.f40592c = AbstractC11908g.f40484a;
            this.f40593d = Protocol.SPDY_3;
            this.f40594e = AbstractC11914j.f40493a;
            this.f40590a = str;
            this.f40595f = z;
            this.f40591b = socket;
        }

        /* renamed from: a */
        public C11928a m32166a(AbstractC11908g gVar) {
            this.f40592c = gVar;
            return this;
        }

        /* renamed from: a */
        public C11928a m32167a(Protocol protocol) {
            this.f40593d = protocol;
            return this;
        }

        /* renamed from: a */
        public C11928a m32165a(AbstractC11914j jVar) {
            this.f40594e = jVar;
            return this;
        }

        /* renamed from: a */
        public C11920m m32168a() throws IOException {
            return new C11920m(this);
        }
    }

    /* renamed from: com.squareup.okhttp.internal.spdy.m$b */
    /* loaded from: classes5.dex */
    class C11929b extends AbstractRunnableC11885f implements AbstractC11894a.AbstractC11895a {

        /* renamed from: a */
        AbstractC11894a f40596a;

        @Override // com.squareup.okhttp.internal.spdy.AbstractC11894a.AbstractC11895a
        /* renamed from: a */
        public void mo32158a() {
        }

        @Override // com.squareup.okhttp.internal.spdy.AbstractC11894a.AbstractC11895a
        /* renamed from: a */
        public void mo32157a(int i, int i2, int i3, boolean z) {
        }

        @Override // com.squareup.okhttp.internal.spdy.AbstractC11894a.AbstractC11895a
        /* renamed from: a */
        public void mo32152a(int i, String str, ByteString byteString, String str2, int i2, long j) {
        }

        private C11929b() {
            super("OkHttp %s", C11920m.this.f40554p);
        }

        @Override // com.squareup.okhttp.internal.AbstractRunnableC11885f
        /* renamed from: e */
        protected void mo32146e() {
            C11920m mVar;
            ErrorCode errorCode;
            ErrorCode errorCode2;
            ErrorCode errorCode3 = ErrorCode.INTERNAL_ERROR;
            ErrorCode errorCode4 = ErrorCode.INTERNAL_ERROR;
            try {
                try {
                    try {
                        this.f40596a = C11920m.this.f40547g.mo32102a(C20188o.m7401a(C20188o.m7399b(C11920m.this.f40548h)), C11920m.this.f40542b);
                        if (!C11920m.this.f40542b) {
                            this.f40596a.mo32246a();
                        }
                        while (this.f40596a.mo32245a(this)) {
                        }
                        errorCode2 = ErrorCode.NO_ERROR;
                        errorCode = ErrorCode.CANCEL;
                        mVar = C11920m.this;
                    } catch (IOException unused) {
                    }
                } catch (IOException unused2) {
                    errorCode2 = ErrorCode.PROTOCOL_ERROR;
                    errorCode = ErrorCode.PROTOCOL_ERROR;
                    mVar = C11920m.this;
                }
                mVar.m32207a(errorCode2, errorCode);
                C11892i.m32366a(this.f40596a);
            } catch (Throwable th) {
                try {
                    C11920m.this.m32207a(errorCode3, errorCode4);
                } catch (IOException unused3) {
                }
                C11892i.m32366a(this.f40596a);
                throw th;
            }
        }

        @Override // com.squareup.okhttp.internal.spdy.AbstractC11894a.AbstractC11895a
        /* renamed from: a */
        public void mo32150a(boolean z, int i, AbstractC20178e eVar, int i2) throws IOException {
            if (C11920m.this.m32179d(i)) {
                C11920m.this.m32212a(i, eVar, i2, z);
                return;
            }
            C11932n a = C11920m.this.m32218a(i);
            if (a == null) {
                C11920m.this.m32216a(i, ErrorCode.INVALID_STREAM);
                eVar.mo7338i(i2);
                return;
            }
            a.m32139a(eVar, i2);
            if (z) {
                a.m32118l();
            }
        }

        @Override // com.squareup.okhttp.internal.spdy.AbstractC11894a.AbstractC11895a
        /* renamed from: a */
        public void mo32148a(boolean z, boolean z2, int i, int i2, List<C11897c> list, HeadersMode headersMode) {
            if (C11920m.this.m32179d(i)) {
                C11920m.this.m32191b(i, list, z2);
                return;
            }
            synchronized (C11920m.this) {
                if (!C11920m.this.f40557s) {
                    C11932n a = C11920m.this.m32218a(i);
                    if (a == null) {
                        if (headersMode.failIfStreamAbsent()) {
                            C11920m.this.m32216a(i, ErrorCode.INVALID_STREAM);
                        } else if (i > C11920m.this.f40555q) {
                            if (i % 2 != C11920m.this.f40556r % 2) {
                                final C11932n nVar = new C11932n(i, C11920m.this, z, z2, list);
                                C11920m.this.f40555q = i;
                                C11920m.this.f40553o.put(Integer.valueOf(i), nVar);
                                C11920m.f40538m.submit(new AbstractRunnableC11885f("OkHttp %s stream %d", new Object[]{C11920m.this.f40554p, Integer.valueOf(i)}) { // from class: com.squareup.okhttp.internal.spdy.m.b.1
                                    @Override // com.squareup.okhttp.internal.AbstractRunnableC11885f
                                    /* renamed from: e */
                                    public void mo32146e() {
                                        try {
                                            C11920m.this.f40552n.mo32283a(nVar);
                                        } catch (IOException e) {
                                            throw new RuntimeException(e);
                                        }
                                    }
                                });
                            }
                        }
                    } else if (headersMode.failIfStreamPresent()) {
                        a.m32137b(ErrorCode.PROTOCOL_ERROR);
                        C11920m.this.m32193b(i);
                    } else {
                        a.m32141a(list, headersMode);
                        if (z2) {
                            a.m32118l();
                        }
                    }
                }
            }
        }

        @Override // com.squareup.okhttp.internal.spdy.AbstractC11894a.AbstractC11895a
        /* renamed from: a */
        public void mo32154a(int i, ErrorCode errorCode) {
            if (C11920m.this.m32179d(i)) {
                C11920m.this.m32183c(i, errorCode);
                return;
            }
            C11932n b = C11920m.this.m32193b(i);
            if (b != null) {
                b.m32134c(errorCode);
            }
        }

        @Override // com.squareup.okhttp.internal.spdy.AbstractC11894a.AbstractC11895a
        /* renamed from: a */
        public void mo32149a(boolean z, C11916k kVar) {
            C11932n[] nVarArr;
            long j;
            synchronized (C11920m.this) {
                int j2 = C11920m.this.f40546f.m32250j(65536);
                if (z) {
                    C11920m.this.f40546f.m32267a();
                }
                C11920m.this.f40546f.m32264a(kVar);
                if (C11920m.this.m32219a() == Protocol.HTTP_2) {
                    m32147b();
                }
                int j3 = C11920m.this.f40546f.m32250j(65536);
                nVarArr = null;
                if (j3 == -1 || j3 == j2) {
                    j = 0;
                } else {
                    j = j3 - j2;
                    if (!C11920m.this.f40563z) {
                        C11920m.this.m32209a(j);
                        C11920m.this.f40563z = true;
                    }
                    if (!C11920m.this.f40553o.isEmpty()) {
                        nVarArr = (C11932n[]) C11920m.this.f40553o.values().toArray(new C11932n[C11920m.this.f40553o.size()]);
                    }
                }
            }
            if (!(nVarArr == null || j == 0)) {
                for (C11932n nVar : C11920m.this.f40553o.values()) {
                    synchronized (nVar) {
                        nVar.m32144a(j);
                    }
                }
            }
        }

        /* renamed from: b */
        private void m32147b() {
            C11920m.f40538m.submit(new AbstractRunnableC11885f("OkHttp %s ACK Settings", C11920m.this.f40554p) { // from class: com.squareup.okhttp.internal.spdy.m.b.2
                @Override // com.squareup.okhttp.internal.AbstractRunnableC11885f
                /* renamed from: e */
                public void mo32146e() {
                    try {
                        C11920m.this.f40549i.mo32221b();
                    } catch (IOException unused) {
                    }
                }
            });
        }

        @Override // com.squareup.okhttp.internal.spdy.AbstractC11894a.AbstractC11895a
        /* renamed from: a */
        public void mo32151a(boolean z, int i, int i2) {
            if (z) {
                C11913i c = C11920m.this.m32184c(i);
                if (c != null) {
                    c.m32274b();
                    return;
                }
                return;
            }
            C11920m.this.m32195a(true, i, i2, (C11913i) null);
        }

        @Override // com.squareup.okhttp.internal.spdy.AbstractC11894a.AbstractC11895a
        /* renamed from: a */
        public void mo32153a(int i, ErrorCode errorCode, ByteString byteString) {
            byteString.size();
            synchronized (C11920m.this) {
                C11920m.this.f40557s = true;
                Iterator it2 = C11920m.this.f40553o.entrySet().iterator();
                while (it2.hasNext()) {
                    Map.Entry entry = (Map.Entry) it2.next();
                    if (((Integer) entry.getKey()).intValue() > i && ((C11932n) entry.getValue()).m32135c()) {
                        ((C11932n) entry.getValue()).m32134c(ErrorCode.REFUSED_STREAM);
                        it2.remove();
                    }
                }
            }
        }

        @Override // com.squareup.okhttp.internal.spdy.AbstractC11894a.AbstractC11895a
        /* renamed from: a */
        public void mo32155a(int i, long j) {
            if (i == 0) {
                synchronized (C11920m.this) {
                    C11920m.this.f40544d += j;
                    C11920m.this.notifyAll();
                }
                return;
            }
            C11932n a = C11920m.this.m32218a(i);
            if (a != null) {
                synchronized (a) {
                    a.m32144a(j);
                }
            }
        }

        @Override // com.squareup.okhttp.internal.spdy.AbstractC11894a.AbstractC11895a
        /* renamed from: a */
        public void mo32156a(int i, int i2, List<C11897c> list) {
            C11920m.this.m32215a(i2, list);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public boolean m32179d(int i) {
        return this.f40541a == Protocol.HTTP_2 && i != 0 && (i & 1) == 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m32215a(final int i, final List<C11897c> list) {
        synchronized (this) {
            if (this.f40540A.contains(Integer.valueOf(i))) {
                m32216a(i, ErrorCode.PROTOCOL_ERROR);
                return;
            }
            this.f40540A.add(Integer.valueOf(i));
            this.f40559u.submit(new AbstractRunnableC11885f("OkHttp %s Push Request[%s]", new Object[]{this.f40554p, Integer.valueOf(i)}) { // from class: com.squareup.okhttp.internal.spdy.m.4
                @Override // com.squareup.okhttp.internal.AbstractRunnableC11885f
                /* renamed from: e */
                public void mo32146e() {
                    if (C11920m.this.f40561w.mo32270a(i, list)) {
                        try {
                            C11920m.this.f40549i.mo32231a(i, ErrorCode.CANCEL);
                            synchronized (C11920m.this) {
                                C11920m.this.f40540A.remove(Integer.valueOf(i));
                            }
                        } catch (IOException unused) {
                        }
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m32191b(final int i, final List<C11897c> list, final boolean z) {
        this.f40559u.submit(new AbstractRunnableC11885f("OkHttp %s Push Headers[%s]", new Object[]{this.f40554p, Integer.valueOf(i)}) { // from class: com.squareup.okhttp.internal.spdy.m.5
            @Override // com.squareup.okhttp.internal.AbstractRunnableC11885f
            /* renamed from: e */
            public void mo32146e() {
                boolean a = C11920m.this.f40561w.mo32269a(i, list, z);
                if (a) {
                    try {
                        C11920m.this.f40549i.mo32231a(i, ErrorCode.CANCEL);
                    } catch (IOException unused) {
                        return;
                    }
                }
                if (a || z) {
                    synchronized (C11920m.this) {
                        C11920m.this.f40540A.remove(Integer.valueOf(i));
                    }
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m32212a(final int i, AbstractC20178e eVar, final int i2, final boolean z) throws IOException {
        final C20173c cVar = new C20173c();
        long j = i2;
        eVar.mo7362a(j);
        eVar.mo345b(cVar, j);
        if (cVar.m7488a() == j) {
            this.f40559u.submit(new AbstractRunnableC11885f("OkHttp %s Push Data[%s]", new Object[]{this.f40554p, Integer.valueOf(i)}) { // from class: com.squareup.okhttp.internal.spdy.m.6
                @Override // com.squareup.okhttp.internal.AbstractRunnableC11885f
                /* renamed from: e */
                public void mo32146e() {
                    try {
                        boolean a = C11920m.this.f40561w.mo32268a(i, cVar, i2, z);
                        if (a) {
                            C11920m.this.f40549i.mo32231a(i, ErrorCode.CANCEL);
                        }
                        if (a || z) {
                            synchronized (C11920m.this) {
                                C11920m.this.f40540A.remove(Integer.valueOf(i));
                            }
                        }
                    } catch (IOException unused) {
                    }
                }
            });
            return;
        }
        throw new IOException(cVar.m7488a() + " != " + i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m32183c(final int i, final ErrorCode errorCode) {
        this.f40559u.submit(new AbstractRunnableC11885f("OkHttp %s Push Reset[%s]", new Object[]{this.f40554p, Integer.valueOf(i)}) { // from class: com.squareup.okhttp.internal.spdy.m.7
            @Override // com.squareup.okhttp.internal.AbstractRunnableC11885f
            /* renamed from: e */
            public void mo32146e() {
                C11920m.this.f40561w.mo32271a(i, errorCode);
                synchronized (C11920m.this) {
                    C11920m.this.f40540A.remove(Integer.valueOf(i));
                }
            }
        });
    }
}
