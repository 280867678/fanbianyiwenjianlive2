package okhttp3.internal.http2;

import java.io.EOFException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;
import javax.annotation.Nullable;
import okhttp3.C6512u;
import okhttp3.internal.C6448c;
import okhttp3.internal.http2.Header;
import okio.AbstractC6539x;
import okio.AsyncTimeout;
import okio.BufferedSource;
import okio.C6525c;
import okio.C6540y;
import okio.Sink;

/* renamed from: okhttp3.internal.http2.g */
/* loaded from: classes2.dex */
public final class Http2Stream {

    /* renamed from: i */
    static final /* synthetic */ boolean f33571i = !Http2Stream.class.desiredAssertionStatus();

    /* renamed from: b */
    long f33573b;

    /* renamed from: c */
    final int f33574c;

    /* renamed from: d */
    final Http2Connection f33575d;

    /* renamed from: e */
    final C6489a f33576e;

    /* renamed from: k */
    private Header.AbstractC6469a f33581k;

    /* renamed from: l */
    private boolean f33582l;

    /* renamed from: m */
    private final C6490b f33583m;

    /* renamed from: a */
    long f33572a = 0;

    /* renamed from: j */
    private final Deque<C6512u> f33580j = new ArrayDeque();

    /* renamed from: f */
    final C6491c f33577f = new C6491c();

    /* renamed from: g */
    final C6491c f33578g = new C6491c();

    /* renamed from: h */
    ErrorCode f33579h = null;

    /* JADX INFO: Access modifiers changed from: package-private */
    public Http2Stream(int i, Http2Connection eVar, boolean z, boolean z2, @Nullable C6512u uVar) {
        if (eVar != null) {
            this.f33574c = i;
            this.f33575d = eVar;
            this.f33573b = eVar.f33510m.m1241d();
            this.f33583m = new C6490b(eVar.f33509l.m1241d());
            this.f33576e = new C6489a();
            this.f33583m.f33592b = z2;
            this.f33576e.f33587b = z;
            if (uVar != null) {
                this.f33580j.add(uVar);
            }
            if (m1297c() && uVar != null) {
                throw new IllegalStateException("locally-initiated streams shouldn't have headers yet");
            } else if (!m1297c() && uVar == null) {
                throw new IllegalStateException("remotely-initiated streams should have headers");
            }
        } else {
            throw new NullPointerException("connection == null");
        }
    }

    /* renamed from: a */
    public int m1308a() {
        return this.f33574c;
    }

    /* renamed from: b */
    public synchronized boolean m1300b() {
        if (this.f33579h != null) {
            return false;
        }
        if ((this.f33583m.f33592b || this.f33583m.f33591a) && (this.f33576e.f33587b || this.f33576e.f33586a)) {
            if (this.f33582l) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: c */
    public boolean m1297c() {
        return this.f33575d.f33499b == ((this.f33574c & 1) == 1);
    }

    /* renamed from: d */
    public Http2Connection m1295d() {
        return this.f33575d;
    }

    /* renamed from: e */
    public synchronized C6512u m1293e() throws IOException {
        this.f33577f.m815c();
        while (this.f33580j.isEmpty() && this.f33579h == null) {
            m1284n();
        }
        this.f33577f.m1280b();
        if (!this.f33580j.isEmpty()) {
        } else {
            throw new StreamResetException(this.f33579h);
        }
        return this.f33580j.removeFirst();
    }

    /* renamed from: f */
    public synchronized ErrorCode m1292f() {
        return this.f33579h;
    }

    /* renamed from: a */
    public void m1305a(List<Header> list, boolean z) throws IOException {
        boolean z2;
        boolean z3;
        if (!f33571i && Thread.holdsLock(this)) {
            throw new AssertionError();
        } else if (list != null) {
            synchronized (this) {
                this.f33582l = true;
                if (!z) {
                    this.f33576e.f33587b = true;
                    z2 = true;
                    z3 = true;
                } else {
                    z2 = false;
                    z3 = false;
                }
            }
            if (!z2) {
                synchronized (this.f33575d) {
                    z2 = this.f33575d.f33508k == 0;
                }
            }
            this.f33575d.m1373a(this.f33574c, z3, list);
            if (z2) {
                this.f33575d.m1350f();
            }
        } else {
            throw new NullPointerException("headers == null");
        }
    }

    /* renamed from: g */
    public C6540y m1291g() {
        return this.f33577f;
    }

    /* renamed from: h */
    public C6540y m1290h() {
        return this.f33578g;
    }

    /* renamed from: i */
    public AbstractC6539x m1289i() {
        return this.f33583m;
    }

    /* renamed from: j */
    public Sink m1288j() {
        synchronized (this) {
            if (!this.f33582l && !m1297c()) {
                throw new IllegalStateException("reply before requesting the sink");
            }
        }
        return this.f33576e;
    }

    /* renamed from: a */
    public void m1304a(ErrorCode errorCode) throws IOException {
        if (m1294d(errorCode)) {
            this.f33575d.m1358b(this.f33574c, errorCode);
        }
    }

    /* renamed from: b */
    public void m1299b(ErrorCode errorCode) {
        if (m1294d(errorCode)) {
            this.f33575d.m1375a(this.f33574c, errorCode);
        }
    }

    /* renamed from: d */
    private boolean m1294d(ErrorCode errorCode) {
        if (f33571i || !Thread.holdsLock(this)) {
            synchronized (this) {
                if (this.f33579h != null) {
                    return false;
                }
                if (this.f33583m.f33592b && this.f33576e.f33587b) {
                    return false;
                }
                this.f33579h = errorCode;
                notifyAll();
                this.f33575d.m1360b(this.f33574c);
                return true;
            }
        }
        throw new AssertionError();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m1306a(List<Header> list) {
        boolean b;
        if (f33571i || !Thread.holdsLock(this)) {
            synchronized (this) {
                this.f33582l = true;
                this.f33580j.add(C6448c.m1613b(list));
                b = m1300b();
                notifyAll();
            }
            if (!b) {
                this.f33575d.m1360b(this.f33574c);
                return;
            }
            return;
        }
        throw new AssertionError();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m1301a(BufferedSource eVar, int i) throws IOException {
        if (f33571i || !Thread.holdsLock(this)) {
            this.f33583m.m1281a(eVar, i);
            return;
        }
        throw new AssertionError();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k */
    public void m1287k() {
        boolean b;
        if (f33571i || !Thread.holdsLock(this)) {
            synchronized (this) {
                this.f33583m.f33592b = true;
                b = m1300b();
                notifyAll();
            }
            if (!b) {
                this.f33575d.m1360b(this.f33574c);
                return;
            }
            return;
        }
        throw new AssertionError();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public synchronized void m1296c(ErrorCode errorCode) {
        if (this.f33579h == null) {
            this.f33579h = errorCode;
            notifyAll();
        }
    }

    /* renamed from: a */
    public synchronized void m1303a(Header.AbstractC6469a aVar) {
        this.f33581k = aVar;
        if (!this.f33580j.isEmpty() && aVar != null) {
            notifyAll();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Http2Stream.java */
    /* renamed from: okhttp3.internal.http2.g$b */
    /* loaded from: classes2.dex */
    public final class C6490b implements AbstractC6539x {

        /* renamed from: c */
        static final /* synthetic */ boolean f33590c = !Http2Stream.class.desiredAssertionStatus();

        /* renamed from: a */
        boolean f33591a;

        /* renamed from: b */
        boolean f33592b;

        /* renamed from: e */
        private final C6525c f33594e = new C6525c();

        /* renamed from: f */
        private final C6525c f33595f = new C6525c();

        /* renamed from: g */
        private final long f33596g;

        C6490b(long j) {
            this.f33596g = j;
        }

        /* JADX WARN: Code restructure failed: missing block: B:40:0x00cb, code lost:
            if (r11 == (-1)) goto L_0x00d1;
         */
        /* JADX WARN: Code restructure failed: missing block: B:41:0x00cd, code lost:
            m1282a(r11);
         */
        /* JADX WARN: Code restructure failed: missing block: B:42:0x00d0, code lost:
            return r11;
         */
        /* JADX WARN: Code restructure failed: missing block: B:43:0x00d1, code lost:
            if (r0 != null) goto L_0x00d4;
         */
        /* JADX WARN: Code restructure failed: missing block: B:44:0x00d3, code lost:
            return -1;
         */
        /* JADX WARN: Code restructure failed: missing block: B:46:0x00d9, code lost:
            throw new okhttp3.internal.http2.StreamResetException(r0);
         */
        /* JADX WARN: Code restructure failed: missing block: B:48:0x00e1, code lost:
            throw new java.io.IOException("stream closed");
         */
        @Override // okio.AbstractC6539x
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public long mo613a(okio.C6525c r18, long r19) throws java.io.IOException {
            /*
                Method dump skipped, instructions count: 261
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.Http2Stream.C6490b.mo613a(okio.c, long):long");
        }

        /* renamed from: a */
        private void m1282a(long j) {
            if (f33590c || !Thread.holdsLock(Http2Stream.this)) {
                Http2Stream.this.f33575d.m1371a(j);
                return;
            }
            throw new AssertionError();
        }

        /* renamed from: a */
        void m1281a(BufferedSource eVar, long j) throws IOException {
            boolean z;
            boolean z2;
            boolean z3;
            if (f33590c || !Thread.holdsLock(Http2Stream.this)) {
                while (j > 0) {
                    synchronized (Http2Stream.this) {
                        z = this.f33592b;
                        z2 = true;
                        z3 = this.f33595f.m777b() + j > this.f33596g;
                    }
                    if (z3) {
                        eVar.mo645i(j);
                        Http2Stream.this.m1299b(ErrorCode.FLOW_CONTROL_ERROR);
                        return;
                    } else if (z) {
                        eVar.mo645i(j);
                        return;
                    } else {
                        long a = eVar.mo613a(this.f33594e, j);
                        if (a != -1) {
                            j -= a;
                            synchronized (Http2Stream.this) {
                                if (this.f33595f.m777b() != 0) {
                                    z2 = false;
                                }
                                this.f33595f.mo692a((AbstractC6539x) this.f33594e);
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

        @Override // okio.AbstractC6539x
        /* renamed from: a */
        public C6540y mo614a() {
            return Http2Stream.this.f33577f;
        }

        @Override // okio.AbstractC6539x, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            long b;
            ArrayList<C6512u> arrayList;
            Header.AbstractC6469a aVar;
            synchronized (Http2Stream.this) {
                this.f33591a = true;
                b = this.f33595f.m777b();
                this.f33595f.m753y();
                arrayList = null;
                if (Http2Stream.this.f33580j.isEmpty() || Http2Stream.this.f33581k == null) {
                    aVar = null;
                } else {
                    arrayList = new ArrayList(Http2Stream.this.f33580j);
                    Http2Stream.this.f33580j.clear();
                    aVar = Http2Stream.this.f33581k;
                }
                Http2Stream.this.notifyAll();
            }
            if (b > 0) {
                m1282a(b);
            }
            Http2Stream.this.m1286l();
            if (aVar != null) {
                for (C6512u uVar : arrayList) {
                    aVar.m1423a(uVar);
                }
            }
        }
    }

    /* renamed from: l */
    void m1286l() throws IOException {
        boolean z;
        boolean b;
        if (f33571i || !Thread.holdsLock(this)) {
            synchronized (this) {
                z = !this.f33583m.f33592b && this.f33583m.f33591a && (this.f33576e.f33587b || this.f33576e.f33586a);
                b = m1300b();
            }
            if (z) {
                m1304a(ErrorCode.CANCEL);
            } else if (!b) {
                this.f33575d.m1360b(this.f33574c);
            }
        } else {
            throw new AssertionError();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Http2Stream.java */
    /* renamed from: okhttp3.internal.http2.g$a */
    /* loaded from: classes2.dex */
    public final class C6489a implements Sink {

        /* renamed from: c */
        static final /* synthetic */ boolean f33584c = !Http2Stream.class.desiredAssertionStatus();

        /* renamed from: e */
        private static final long f33585e = 16384;

        /* renamed from: a */
        boolean f33586a;

        /* renamed from: b */
        boolean f33587b;

        /* renamed from: f */
        private final C6525c f33589f = new C6525c();

        C6489a() {
        }

        @Override // okio.Sink
        /* renamed from: a_ */
        public void mo615a_(C6525c cVar, long j) throws IOException {
            if (f33584c || !Thread.holdsLock(Http2Stream.this)) {
                this.f33589f.mo615a_(cVar, j);
                while (this.f33589f.m777b() >= 16384) {
                    m1283a(false);
                }
                return;
            }
            throw new AssertionError();
        }

        /* renamed from: a */
        private void m1283a(boolean z) throws IOException {
            long min;
            synchronized (Http2Stream.this) {
                Http2Stream.this.f33578g.m815c();
                while (Http2Stream.this.f33573b <= 0 && !this.f33587b && !this.f33586a && Http2Stream.this.f33579h == null) {
                    Http2Stream.this.m1284n();
                }
                Http2Stream.this.f33578g.m1280b();
                Http2Stream.this.m1285m();
                min = Math.min(Http2Stream.this.f33573b, this.f33589f.m777b());
                Http2Stream.this.f33573b -= min;
            }
            Http2Stream.this.f33578g.m815c();
            try {
                Http2Stream.this.f33575d.m1372a(Http2Stream.this.f33574c, z && min == this.f33589f.m777b(), this.f33589f, min);
            } finally {
                Http2Stream.this.f33578g.m1280b();
            }
        }

        @Override // okio.Sink, java.io.Flushable
        public void flush() throws IOException {
            if (f33584c || !Thread.holdsLock(Http2Stream.this)) {
                synchronized (Http2Stream.this) {
                    Http2Stream.this.m1285m();
                }
                while (this.f33589f.m777b() > 0) {
                    m1283a(false);
                    Http2Stream.this.f33575d.m1350f();
                }
                return;
            }
            throw new AssertionError();
        }

        @Override // okio.Sink
        /* renamed from: a */
        public C6540y mo616a() {
            return Http2Stream.this.f33578g;
        }

        @Override // okio.Sink, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (f33584c || !Thread.holdsLock(Http2Stream.this)) {
                synchronized (Http2Stream.this) {
                    if (!this.f33586a) {
                        if (!Http2Stream.this.f33576e.f33587b) {
                            if (this.f33589f.m777b() > 0) {
                                while (this.f33589f.m777b() > 0) {
                                    m1283a(true);
                                }
                            } else {
                                Http2Stream.this.f33575d.m1372a(Http2Stream.this.f33574c, true, (C6525c) null, 0L);
                            }
                        }
                        synchronized (Http2Stream.this) {
                            this.f33586a = true;
                        }
                        Http2Stream.this.f33575d.m1350f();
                        Http2Stream.this.m1286l();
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
    public void m1307a(long j) {
        this.f33573b += j;
        if (j > 0) {
            notifyAll();
        }
    }

    /* renamed from: m */
    void m1285m() throws IOException {
        if (this.f33576e.f33586a) {
            throw new IOException("stream closed");
        } else if (!this.f33576e.f33587b) {
            ErrorCode errorCode = this.f33579h;
            if (errorCode != null) {
                throw new StreamResetException(errorCode);
            }
        } else {
            throw new IOException("stream finished");
        }
    }

    /* renamed from: n */
    void m1284n() throws InterruptedIOException {
        try {
            wait();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            throw new InterruptedIOException();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Http2Stream.java */
    /* renamed from: okhttp3.internal.http2.g$c */
    /* loaded from: classes2.dex */
    public class C6491c extends AsyncTimeout {
        C6491c() {
        }

        @Override // okio.AsyncTimeout
        /* renamed from: a */
        protected void mo701a() {
            Http2Stream.this.m1299b(ErrorCode.CANCEL);
        }

        @Override // okio.AsyncTimeout
        /* renamed from: a */
        protected IOException mo700a(IOException iOException) {
            SocketTimeoutException socketTimeoutException = new SocketTimeoutException("timeout");
            if (iOException != null) {
                socketTimeoutException.initCause(iOException);
            }
            return socketTimeoutException;
        }

        /* renamed from: b */
        public void m1280b() throws IOException {
            if (as_()) {
                throw mo700a((IOException) null);
            }
        }
    }
}
