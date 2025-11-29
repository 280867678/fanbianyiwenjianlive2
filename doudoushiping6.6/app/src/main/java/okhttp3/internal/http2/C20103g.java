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
import okhttp3.C20154u;
import okhttp3.internal.C20026c;
import okhttp3.internal.http2.C20077a;
import okio.AbstractC20178e;
import okio.AbstractC20203v;
import okio.AbstractC20204w;
import okio.C20167a;
import okio.C20173c;
import okio.C20205x;

/* renamed from: okhttp3.internal.http2.g */
/* loaded from: classes3.dex */
public final class C20103g {

    /* renamed from: i */
    static final /* synthetic */ boolean f62025i = !C20103g.class.desiredAssertionStatus();

    /* renamed from: b */
    long f62027b;

    /* renamed from: c */
    final int f62028c;

    /* renamed from: d */
    final C20085e f62029d;

    /* renamed from: e */
    final C20104a f62030e;

    /* renamed from: k */
    private C20077a.AbstractC20078a f62035k;

    /* renamed from: l */
    private boolean f62036l;

    /* renamed from: m */
    private final C20105b f62037m;

    /* renamed from: a */
    long f62026a = 0;

    /* renamed from: j */
    private final Deque<C20154u> f62034j = new ArrayDeque();

    /* renamed from: f */
    final C20106c f62031f = new C20106c();

    /* renamed from: g */
    final C20106c f62032g = new C20106c();

    /* renamed from: h */
    ErrorCode f62033h = null;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C20103g(int i, C20085e eVar, boolean z, boolean z2, @Nullable C20154u uVar) {
        if (eVar != null) {
            this.f62028c = i;
            this.f62029d = eVar;
            this.f62027b = eVar.f61964m.m7948d();
            this.f62037m = new C20105b(eVar.f61963l.m7948d());
            this.f62030e = new C20104a();
            this.f62037m.f62046b = z2;
            this.f62030e.f62041b = z;
            if (uVar != null) {
                this.f62034j.add(uVar);
            }
            if (m8004c() && uVar != null) {
                throw new IllegalStateException("locally-initiated streams shouldn't have headers yet");
            } else if (!m8004c() && uVar == null) {
                throw new IllegalStateException("remotely-initiated streams should have headers");
            }
        } else {
            throw new NullPointerException("connection == null");
        }
    }

    /* renamed from: a */
    public int m8015a() {
        return this.f62028c;
    }

    /* renamed from: b */
    public synchronized boolean m8007b() {
        if (this.f62033h != null) {
            return false;
        }
        if ((this.f62037m.f62046b || this.f62037m.f62045a) && (this.f62030e.f62041b || this.f62030e.f62040a)) {
            if (this.f62036l) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: c */
    public boolean m8004c() {
        return this.f62029d.f61953b == ((this.f62028c & 1) == 1);
    }

    /* renamed from: d */
    public C20085e m8002d() {
        return this.f62029d;
    }

    /* renamed from: e */
    public synchronized C20154u m8000e() throws IOException {
        this.f62031f.m7501c();
        while (this.f62034j.isEmpty() && this.f62033h == null) {
            m7991n();
        }
        this.f62031f.m7987b();
        if (!this.f62034j.isEmpty()) {
        } else {
            throw new StreamResetException(this.f62033h);
        }
        return this.f62034j.removeFirst();
    }

    /* renamed from: f */
    public synchronized ErrorCode m7999f() {
        return this.f62033h;
    }

    /* renamed from: a */
    public void m8012a(List<C20077a> list, boolean z) throws IOException {
        boolean z2;
        boolean z3;
        if (!f62025i && Thread.holdsLock(this)) {
            throw new AssertionError();
        } else if (list != null) {
            synchronized (this) {
                this.f62036l = true;
                if (!z) {
                    this.f62030e.f62041b = true;
                    z2 = true;
                    z3 = true;
                } else {
                    z2 = false;
                    z3 = false;
                }
            }
            if (!z2) {
                synchronized (this.f62029d) {
                    z2 = this.f62029d.f61962k == 0;
                }
            }
            this.f62029d.m8080a(this.f62028c, z3, list);
            if (z2) {
                this.f62029d.m8057f();
            }
        } else {
            throw new NullPointerException("headers == null");
        }
    }

    /* renamed from: g */
    public C20205x m7998g() {
        return this.f62031f;
    }

    /* renamed from: h */
    public C20205x m7997h() {
        return this.f62032g;
    }

    /* renamed from: i */
    public AbstractC20204w m7996i() {
        return this.f62037m;
    }

    /* renamed from: j */
    public AbstractC20203v m7995j() {
        synchronized (this) {
            if (!this.f62036l && !m8004c()) {
                throw new IllegalStateException("reply before requesting the sink");
            }
        }
        return this.f62030e;
    }

    /* renamed from: a */
    public void m8011a(ErrorCode errorCode) throws IOException {
        if (m8001d(errorCode)) {
            this.f62029d.m8065b(this.f62028c, errorCode);
        }
    }

    /* renamed from: b */
    public void m8006b(ErrorCode errorCode) {
        if (m8001d(errorCode)) {
            this.f62029d.m8082a(this.f62028c, errorCode);
        }
    }

    /* renamed from: d */
    private boolean m8001d(ErrorCode errorCode) {
        if (f62025i || !Thread.holdsLock(this)) {
            synchronized (this) {
                if (this.f62033h != null) {
                    return false;
                }
                if (this.f62037m.f62046b && this.f62030e.f62041b) {
                    return false;
                }
                this.f62033h = errorCode;
                notifyAll();
                this.f62029d.m8067b(this.f62028c);
                return true;
            }
        }
        throw new AssertionError();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m8013a(List<C20077a> list) {
        boolean b;
        if (f62025i || !Thread.holdsLock(this)) {
            synchronized (this) {
                this.f62036l = true;
                this.f62034j.add(C20026c.m8308b(list));
                b = m8007b();
                notifyAll();
            }
            if (!b) {
                this.f62029d.m8067b(this.f62028c);
                return;
            }
            return;
        }
        throw new AssertionError();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m8008a(AbstractC20178e eVar, int i) throws IOException {
        if (f62025i || !Thread.holdsLock(this)) {
            this.f62037m.m7988a(eVar, i);
            return;
        }
        throw new AssertionError();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k */
    public void m7994k() {
        boolean b;
        if (f62025i || !Thread.holdsLock(this)) {
            synchronized (this) {
                this.f62037m.f62046b = true;
                b = m8007b();
                notifyAll();
            }
            if (!b) {
                this.f62029d.m8067b(this.f62028c);
                return;
            }
            return;
        }
        throw new AssertionError();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public synchronized void m8003c(ErrorCode errorCode) {
        if (this.f62033h == null) {
            this.f62033h = errorCode;
            notifyAll();
        }
    }

    /* renamed from: a */
    public synchronized void m8010a(C20077a.AbstractC20078a aVar) {
        this.f62035k = aVar;
        if (!this.f62034j.isEmpty() && aVar != null) {
            notifyAll();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: okhttp3.internal.http2.g$b */
    /* loaded from: classes.dex */
    public final class C20105b implements AbstractC20204w {

        /* renamed from: c */
        static final /* synthetic */ boolean f62044c = !C20103g.class.desiredAssertionStatus();

        /* renamed from: a */
        boolean f62045a;

        /* renamed from: b */
        boolean f62046b;

        /* renamed from: e */
        private final C20173c f62048e = new C20173c();

        /* renamed from: f */
        private final C20173c f62049f = new C20173c();

        /* renamed from: g */
        private final long f62050g;

        C20105b(long j) {
            this.f62050g = j;
        }

        /* JADX WARN: Code restructure failed: missing block: B:40:0x00cb, code lost:
            if (r11 == (-1)) goto L43;
         */
        /* JADX WARN: Code restructure failed: missing block: B:41:0x00cd, code lost:
            m7989a(r11);
         */
        /* JADX WARN: Code restructure failed: missing block: B:42:0x00d0, code lost:
            return r11;
         */
        /* JADX WARN: Code restructure failed: missing block: B:43:0x00d1, code lost:
            if (r0 != null) goto L45;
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
        @Override // okio.AbstractC20204w
        /* renamed from: b */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public long mo345b(okio.C20173c r18, long r19) throws java.io.IOException {
            /*
                Method dump skipped, instructions count: 263
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.C20103g.C20105b.mo345b(okio.c, long):long");
        }

        /* renamed from: a */
        private void m7989a(long j) {
            if (f62044c || !Thread.holdsLock(C20103g.this)) {
                C20103g.this.f62029d.m8078a(j);
                return;
            }
            throw new AssertionError();
        }

        /* renamed from: a */
        void m7988a(AbstractC20178e eVar, long j) throws IOException {
            boolean z;
            boolean z2;
            boolean z3;
            if (f62044c || !Thread.holdsLock(C20103g.this)) {
                while (j > 0) {
                    synchronized (C20103g.this) {
                        z = this.f62046b;
                        z2 = true;
                        z3 = this.f62049f.m7488a() + j > this.f62050g;
                    }
                    if (z3) {
                        eVar.mo7338i(j);
                        C20103g.this.m8006b(ErrorCode.FLOW_CONTROL_ERROR);
                        return;
                    } else if (z) {
                        eVar.mo7338i(j);
                        return;
                    } else {
                        long b = eVar.mo345b(this.f62048e, j);
                        if (b != -1) {
                            j -= b;
                            synchronized (C20103g.this) {
                                if (this.f62049f.m7488a() != 0) {
                                    z2 = false;
                                }
                                this.f62049f.mo7386a((AbstractC20204w) this.f62048e);
                                if (z2) {
                                    C20103g.this.notifyAll();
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

        @Override // okio.AbstractC20204w
        public C20205x timeout() {
            return C20103g.this.f62031f;
        }

        @Override // okio.AbstractC20204w, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            long a;
            ArrayList<C20154u> arrayList;
            C20077a.AbstractC20078a aVar;
            synchronized (C20103g.this) {
                this.f62045a = true;
                a = this.f62049f.m7488a();
                this.f62049f.m7447x();
                arrayList = null;
                if (C20103g.this.f62034j.isEmpty() || C20103g.this.f62035k == null) {
                    aVar = null;
                } else {
                    arrayList = new ArrayList(C20103g.this.f62034j);
                    C20103g.this.f62034j.clear();
                    aVar = C20103g.this.f62035k;
                }
                C20103g.this.notifyAll();
            }
            if (a > 0) {
                m7989a(a);
            }
            C20103g.this.m7993l();
            if (aVar != null) {
                for (C20154u uVar : arrayList) {
                    aVar.m8130a(uVar);
                }
            }
        }
    }

    /* renamed from: l */
    void m7993l() throws IOException {
        boolean z;
        boolean b;
        if (f62025i || !Thread.holdsLock(this)) {
            synchronized (this) {
                z = !this.f62037m.f62046b && this.f62037m.f62045a && (this.f62030e.f62041b || this.f62030e.f62040a);
                b = m8007b();
            }
            if (z) {
                m8011a(ErrorCode.CANCEL);
            } else if (!b) {
                this.f62029d.m8067b(this.f62028c);
            }
        } else {
            throw new AssertionError();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: okhttp3.internal.http2.g$a */
    /* loaded from: classes.dex */
    public final class C20104a implements AbstractC20203v {

        /* renamed from: c */
        static final /* synthetic */ boolean f62038c = !C20103g.class.desiredAssertionStatus();

        /* renamed from: e */
        private static final long f62039e = 16384;

        /* renamed from: a */
        boolean f62040a;

        /* renamed from: b */
        boolean f62041b;

        /* renamed from: f */
        private final C20173c f62043f = new C20173c();

        C20104a() {
        }

        @Override // okio.AbstractC20203v
        public void write(C20173c cVar, long j) throws IOException {
            if (f62038c || !Thread.holdsLock(C20103g.this)) {
                this.f62043f.write(cVar, j);
                while (this.f62043f.m7488a() >= 16384) {
                    m7990a(false);
                }
                return;
            }
            throw new AssertionError();
        }

        /* renamed from: a */
        private void m7990a(boolean z) throws IOException {
            long min;
            synchronized (C20103g.this) {
                C20103g.this.f62032g.m7501c();
                while (C20103g.this.f62027b <= 0 && !this.f62041b && !this.f62040a && C20103g.this.f62033h == null) {
                    C20103g.this.m7991n();
                }
                C20103g.this.f62032g.m7987b();
                C20103g.this.m7992m();
                min = Math.min(C20103g.this.f62027b, this.f62043f.m7488a());
                C20103g.this.f62027b -= min;
            }
            C20103g.this.f62032g.m7501c();
            try {
                C20103g.this.f62029d.m8079a(C20103g.this.f62028c, z && min == this.f62043f.m7488a(), this.f62043f, min);
            } finally {
                C20103g.this.f62032g.m7987b();
            }
        }

        @Override // okio.AbstractC20203v, java.io.Flushable
        public void flush() throws IOException {
            if (f62038c || !Thread.holdsLock(C20103g.this)) {
                synchronized (C20103g.this) {
                    C20103g.this.m7992m();
                }
                while (this.f62043f.m7488a() > 0) {
                    m7990a(false);
                    C20103g.this.f62029d.m8057f();
                }
                return;
            }
            throw new AssertionError();
        }

        @Override // okio.AbstractC20203v
        public C20205x timeout() {
            return C20103g.this.f62032g;
        }

        @Override // okio.AbstractC20203v, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (f62038c || !Thread.holdsLock(C20103g.this)) {
                synchronized (C20103g.this) {
                    if (!this.f62040a) {
                        if (!C20103g.this.f62030e.f62041b) {
                            if (this.f62043f.m7488a() > 0) {
                                while (this.f62043f.m7488a() > 0) {
                                    m7990a(true);
                                }
                            } else {
                                C20103g.this.f62029d.m8079a(C20103g.this.f62028c, true, (C20173c) null, 0L);
                            }
                        }
                        synchronized (C20103g.this) {
                            this.f62040a = true;
                        }
                        C20103g.this.f62029d.m8057f();
                        C20103g.this.m7993l();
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
    public void m8014a(long j) {
        this.f62027b += j;
        if (j > 0) {
            notifyAll();
        }
    }

    /* renamed from: m */
    void m7992m() throws IOException {
        if (this.f62030e.f62040a) {
            throw new IOException("stream closed");
        } else if (!this.f62030e.f62041b) {
            ErrorCode errorCode = this.f62033h;
            if (errorCode != null) {
                throw new StreamResetException(errorCode);
            }
        } else {
            throw new IOException("stream finished");
        }
    }

    /* renamed from: n */
    void m7991n() throws InterruptedIOException {
        try {
            wait();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            throw new InterruptedIOException();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: okhttp3.internal.http2.g$c */
    /* loaded from: classes.dex */
    public class C20106c extends C20167a {
        C20106c() {
        }

        @Override // okio.C20167a
        /* renamed from: a */
        protected void mo7395a() {
            C20103g.this.m8006b(ErrorCode.CANCEL);
        }

        @Override // okio.C20167a
        /* renamed from: a */
        protected IOException mo7394a(IOException iOException) {
            SocketTimeoutException socketTimeoutException = new SocketTimeoutException("timeout");
            if (iOException != null) {
                socketTimeoutException.initCause(iOException);
            }
            return socketTimeoutException;
        }

        /* renamed from: b */
        public void m7987b() throws IOException {
            if (m7509C_()) {
                throw mo7394a((IOException) null);
            }
        }
    }
}
