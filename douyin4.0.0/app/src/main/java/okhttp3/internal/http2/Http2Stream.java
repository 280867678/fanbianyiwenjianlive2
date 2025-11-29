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
import okhttp3.C7580u;
import okhttp3.internal.C7516c;
import okhttp3.internal.http2.Header;
import okio.AbstractC7607x;
import okio.AsyncTimeout;
import okio.BufferedSource;
import okio.C7593c;
import okio.C7608y;
import okio.Sink;

/* renamed from: okhttp3.internal.http2.g */
/* loaded from: classes2.dex */
public final class Http2Stream {

    /* renamed from: i */
    static final /* synthetic */ boolean f37089i = !Http2Stream.class.desiredAssertionStatus();

    /* renamed from: b */
    long f37091b;

    /* renamed from: c */
    final int f37092c;

    /* renamed from: d */
    final Http2Connection f37093d;

    /* renamed from: e */
    final C7557a f37094e;

    /* renamed from: k */
    private Header.AbstractC7537a f37099k;

    /* renamed from: l */
    private boolean f37100l;

    /* renamed from: m */
    private final C7558b f37101m;

    /* renamed from: a */
    long f37090a = 0;

    /* renamed from: j */
    private final Deque<C7580u> f37098j = new ArrayDeque();

    /* renamed from: f */
    final C7559c f37095f = new C7559c();

    /* renamed from: g */
    final C7559c f37096g = new C7559c();

    /* renamed from: h */
    ErrorCode f37097h = null;

    /* JADX INFO: Access modifiers changed from: package-private */
    public Http2Stream(int i, Http2Connection eVar, boolean z, boolean z2, @Nullable C7580u uVar) {
        if (eVar != null) {
            this.f37092c = i;
            this.f37093d = eVar;
            this.f37091b = eVar.f37028m.m1241d();
            this.f37101m = new C7558b(eVar.f37027l.m1241d());
            this.f37094e = new C7557a();
            this.f37101m.f37110b = z2;
            this.f37094e.f37105b = z;
            if (uVar != null) {
                this.f37098j.add(uVar);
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
        return this.f37092c;
    }

    /* renamed from: b */
    public synchronized boolean m1300b() {
        if (this.f37097h != null) {
            return false;
        }
        if ((this.f37101m.f37110b || this.f37101m.f37109a) && (this.f37094e.f37105b || this.f37094e.f37104a)) {
            if (this.f37100l) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: c */
    public boolean m1297c() {
        return this.f37093d.f37017b == ((this.f37092c & 1) == 1);
    }

    /* renamed from: d */
    public Http2Connection m1295d() {
        return this.f37093d;
    }

    /* renamed from: e */
    public synchronized C7580u m1293e() throws IOException {
        this.f37095f.m815c();
        while (this.f37098j.isEmpty() && this.f37097h == null) {
            m1284n();
        }
        this.f37095f.m1280b();
        if (!this.f37098j.isEmpty()) {
        } else {
            throw new StreamResetException(this.f37097h);
        }
        return this.f37098j.removeFirst();
    }

    /* renamed from: f */
    public synchronized ErrorCode m1292f() {
        return this.f37097h;
    }

    /* renamed from: a */
    public void m1305a(List<Header> list, boolean z) throws IOException {
        boolean z2;
        boolean z3;
        if (!f37089i && Thread.holdsLock(this)) {
            throw new AssertionError();
        } else if (list != null) {
            synchronized (this) {
                this.f37100l = true;
                if (!z) {
                    this.f37094e.f37105b = true;
                    z2 = true;
                    z3 = true;
                } else {
                    z2 = false;
                    z3 = false;
                }
            }
            if (!z2) {
                synchronized (this.f37093d) {
                    z2 = this.f37093d.f37026k == 0;
                }
            }
            this.f37093d.m1373a(this.f37092c, z3, list);
            if (z2) {
                this.f37093d.m1350f();
            }
        } else {
            throw new NullPointerException("headers == null");
        }
    }

    /* renamed from: g */
    public C7608y m1291g() {
        return this.f37095f;
    }

    /* renamed from: h */
    public C7608y m1290h() {
        return this.f37096g;
    }

    /* renamed from: i */
    public AbstractC7607x m1289i() {
        return this.f37101m;
    }

    /* renamed from: j */
    public Sink m1288j() {
        synchronized (this) {
            if (!this.f37100l && !m1297c()) {
                throw new IllegalStateException("reply before requesting the sink");
            }
        }
        return this.f37094e;
    }

    /* renamed from: a */
    public void m1304a(ErrorCode errorCode) throws IOException {
        if (m1294d(errorCode)) {
            this.f37093d.m1358b(this.f37092c, errorCode);
        }
    }

    /* renamed from: b */
    public void m1299b(ErrorCode errorCode) {
        if (m1294d(errorCode)) {
            this.f37093d.m1375a(this.f37092c, errorCode);
        }
    }

    /* renamed from: d */
    private boolean m1294d(ErrorCode errorCode) {
        if (f37089i || !Thread.holdsLock(this)) {
            synchronized (this) {
                if (this.f37097h != null) {
                    return false;
                }
                if (this.f37101m.f37110b && this.f37094e.f37105b) {
                    return false;
                }
                this.f37097h = errorCode;
                notifyAll();
                this.f37093d.m1360b(this.f37092c);
                return true;
            }
        }
        throw new AssertionError();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m1306a(List<Header> list) {
        boolean b;
        if (f37089i || !Thread.holdsLock(this)) {
            synchronized (this) {
                this.f37100l = true;
                this.f37098j.add(C7516c.m1613b(list));
                b = m1300b();
                notifyAll();
            }
            if (!b) {
                this.f37093d.m1360b(this.f37092c);
                return;
            }
            return;
        }
        throw new AssertionError();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m1301a(BufferedSource eVar, int i) throws IOException {
        if (f37089i || !Thread.holdsLock(this)) {
            this.f37101m.m1281a(eVar, i);
            return;
        }
        throw new AssertionError();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k */
    public void m1287k() {
        boolean b;
        if (f37089i || !Thread.holdsLock(this)) {
            synchronized (this) {
                this.f37101m.f37110b = true;
                b = m1300b();
                notifyAll();
            }
            if (!b) {
                this.f37093d.m1360b(this.f37092c);
                return;
            }
            return;
        }
        throw new AssertionError();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public synchronized void m1296c(ErrorCode errorCode) {
        if (this.f37097h == null) {
            this.f37097h = errorCode;
            notifyAll();
        }
    }

    /* renamed from: a */
    public synchronized void m1303a(Header.AbstractC7537a aVar) {
        this.f37099k = aVar;
        if (!this.f37098j.isEmpty() && aVar != null) {
            notifyAll();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Http2Stream.java */
    /* renamed from: okhttp3.internal.http2.g$b */
    /* loaded from: classes2.dex */
    public final class C7558b implements AbstractC7607x {

        /* renamed from: c */
        static final /* synthetic */ boolean f37108c = !Http2Stream.class.desiredAssertionStatus();

        /* renamed from: a */
        boolean f37109a;

        /* renamed from: b */
        boolean f37110b;

        /* renamed from: e */
        private final C7593c f37112e = new C7593c();

        /* renamed from: f */
        private final C7593c f37113f = new C7593c();

        /* renamed from: g */
        private final long f37114g;

        C7558b(long j) {
            this.f37114g = j;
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
        @Override // okio.AbstractC7607x
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public long mo613a(okio.C7593c r18, long r19) throws java.io.IOException {
            /*
                Method dump skipped, instructions count: 261
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.Http2Stream.C7558b.mo613a(okio.c, long):long");
        }

        /* renamed from: a */
        private void m1282a(long j) {
            if (f37108c || !Thread.holdsLock(Http2Stream.this)) {
                Http2Stream.this.f37093d.m1371a(j);
                return;
            }
            throw new AssertionError();
        }

        /* renamed from: a */
        void m1281a(BufferedSource eVar, long j) throws IOException {
            boolean z;
            boolean z2;
            boolean z3;
            if (f37108c || !Thread.holdsLock(Http2Stream.this)) {
                while (j > 0) {
                    synchronized (Http2Stream.this) {
                        z = this.f37110b;
                        z2 = true;
                        z3 = this.f37113f.m777b() + j > this.f37114g;
                    }
                    if (z3) {
                        eVar.mo645i(j);
                        Http2Stream.this.m1299b(ErrorCode.FLOW_CONTROL_ERROR);
                        return;
                    } else if (z) {
                        eVar.mo645i(j);
                        return;
                    } else {
                        long a = eVar.mo613a(this.f37112e, j);
                        if (a != -1) {
                            j -= a;
                            synchronized (Http2Stream.this) {
                                if (this.f37113f.m777b() != 0) {
                                    z2 = false;
                                }
                                this.f37113f.mo692a((AbstractC7607x) this.f37112e);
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

        @Override // okio.AbstractC7607x
        /* renamed from: a */
        public C7608y mo614a() {
            return Http2Stream.this.f37095f;
        }

        @Override // okio.AbstractC7607x, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            long b;
            ArrayList<C7580u> arrayList;
            Header.AbstractC7537a aVar;
            synchronized (Http2Stream.this) {
                this.f37109a = true;
                b = this.f37113f.m777b();
                this.f37113f.m753y();
                arrayList = null;
                if (Http2Stream.this.f37098j.isEmpty() || Http2Stream.this.f37099k == null) {
                    aVar = null;
                } else {
                    arrayList = new ArrayList(Http2Stream.this.f37098j);
                    Http2Stream.this.f37098j.clear();
                    aVar = Http2Stream.this.f37099k;
                }
                Http2Stream.this.notifyAll();
            }
            if (b > 0) {
                m1282a(b);
            }
            Http2Stream.this.m1286l();
            if (aVar != null) {
                for (C7580u uVar : arrayList) {
                    aVar.m1423a(uVar);
                }
            }
        }
    }

    /* renamed from: l */
    void m1286l() throws IOException {
        boolean z;
        boolean b;
        if (f37089i || !Thread.holdsLock(this)) {
            synchronized (this) {
                z = !this.f37101m.f37110b && this.f37101m.f37109a && (this.f37094e.f37105b || this.f37094e.f37104a);
                b = m1300b();
            }
            if (z) {
                m1304a(ErrorCode.CANCEL);
            } else if (!b) {
                this.f37093d.m1360b(this.f37092c);
            }
        } else {
            throw new AssertionError();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Http2Stream.java */
    /* renamed from: okhttp3.internal.http2.g$a */
    /* loaded from: classes2.dex */
    public final class C7557a implements Sink {

        /* renamed from: c */
        static final /* synthetic */ boolean f37102c = !Http2Stream.class.desiredAssertionStatus();

        /* renamed from: e */
        private static final long f37103e = 16384;

        /* renamed from: a */
        boolean f37104a;

        /* renamed from: b */
        boolean f37105b;

        /* renamed from: f */
        private final C7593c f37107f = new C7593c();

        C7557a() {
        }

        @Override // okio.Sink
        /* renamed from: a_ */
        public void mo615a_(C7593c cVar, long j) throws IOException {
            if (f37102c || !Thread.holdsLock(Http2Stream.this)) {
                this.f37107f.mo615a_(cVar, j);
                while (this.f37107f.m777b() >= 16384) {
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
                Http2Stream.this.f37096g.m815c();
                while (Http2Stream.this.f37091b <= 0 && !this.f37105b && !this.f37104a && Http2Stream.this.f37097h == null) {
                    Http2Stream.this.m1284n();
                }
                Http2Stream.this.f37096g.m1280b();
                Http2Stream.this.m1285m();
                min = Math.min(Http2Stream.this.f37091b, this.f37107f.m777b());
                Http2Stream.this.f37091b -= min;
            }
            Http2Stream.this.f37096g.m815c();
            try {
                Http2Stream.this.f37093d.m1372a(Http2Stream.this.f37092c, z && min == this.f37107f.m777b(), this.f37107f, min);
            } finally {
                Http2Stream.this.f37096g.m1280b();
            }
        }

        @Override // okio.Sink, java.io.Flushable
        public void flush() throws IOException {
            if (f37102c || !Thread.holdsLock(Http2Stream.this)) {
                synchronized (Http2Stream.this) {
                    Http2Stream.this.m1285m();
                }
                while (this.f37107f.m777b() > 0) {
                    m1283a(false);
                    Http2Stream.this.f37093d.m1350f();
                }
                return;
            }
            throw new AssertionError();
        }

        @Override // okio.Sink
        /* renamed from: a */
        public C7608y mo616a() {
            return Http2Stream.this.f37096g;
        }

        @Override // okio.Sink, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (f37102c || !Thread.holdsLock(Http2Stream.this)) {
                synchronized (Http2Stream.this) {
                    if (!this.f37104a) {
                        if (!Http2Stream.this.f37094e.f37105b) {
                            if (this.f37107f.m777b() > 0) {
                                while (this.f37107f.m777b() > 0) {
                                    m1283a(true);
                                }
                            } else {
                                Http2Stream.this.f37093d.m1372a(Http2Stream.this.f37092c, true, (C7593c) null, 0L);
                            }
                        }
                        synchronized (Http2Stream.this) {
                            this.f37104a = true;
                        }
                        Http2Stream.this.f37093d.m1350f();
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
        this.f37091b += j;
        if (j > 0) {
            notifyAll();
        }
    }

    /* renamed from: m */
    void m1285m() throws IOException {
        if (this.f37094e.f37104a) {
            throw new IOException("stream closed");
        } else if (!this.f37094e.f37105b) {
            ErrorCode errorCode = this.f37097h;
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
    public class C7559c extends AsyncTimeout {
        C7559c() {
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
            if (au_()) {
                throw mo700a((IOException) null);
            }
        }
    }
}
