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
import okhttp3.internal.http2.a;
import okhttp3.u;
import okio.e;
import okio.w;
import okio.x;
import okio.y;

/* compiled from: Http2Stream.java */
/* loaded from: classes2.dex */
public final class g {
    static final /* synthetic */ boolean m = false;

    /* renamed from: b  reason: collision with root package name */
    long f10491b;

    /* renamed from: c  reason: collision with root package name */
    final int f10492c;

    /* renamed from: d  reason: collision with root package name */
    final e f10493d;
    private a.AbstractC0393a f;
    private boolean g;
    private final b h;
    final a i;

    /* renamed from: a  reason: collision with root package name */
    long f10490a = 0;
    private final Deque<u> e = new ArrayDeque();
    final c j = new c();
    final c k = new c();
    ErrorCode l = null;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Http2Stream.java */
    /* loaded from: classes2.dex */
    public final class b implements x {
        static final /* synthetic */ boolean u0 = false;
        private final okio.c o0 = new okio.c();
        private final okio.c p0 = new okio.c();
        private final long q0;
        boolean r0;
        boolean s0;

        b(long j) {
            this.q0 = j;
        }

        private void a(long j) {
            g.this.f10493d.m(j);
        }

        /* JADX WARN: Code restructure failed: missing block: B:40:0x00cb, code lost:
            if (r11 == (-1)) goto L_0x00d1;
         */
        /* JADX WARN: Code restructure failed: missing block: B:41:0x00cd, code lost:
            a(r11);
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
        @Override // okio.x
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public long c(okio.c r18, long r19) throws java.io.IOException {
            /*
                Method dump skipped, instructions count: 261
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.g.b.c(okio.c, long):long");
        }

        @Override // okio.x, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            long H;
            ArrayList<u> arrayList;
            a.AbstractC0393a aVar;
            synchronized (g.this) {
                this.r0 = true;
                H = this.p0.H();
                this.p0.y();
                arrayList = null;
                if (g.this.e.isEmpty() || g.this.f == null) {
                    aVar = null;
                } else {
                    arrayList = new ArrayList(g.this.e);
                    g.this.e.clear();
                    aVar = g.this.f;
                }
                g.this.notifyAll();
            }
            if (H > 0) {
                a(H);
            }
            g.this.a();
            if (aVar != null) {
                for (u uVar : arrayList) {
                    aVar.a(uVar);
                }
            }
        }

        void a(e eVar, long j) throws IOException {
            boolean z;
            boolean z2;
            boolean z3;
            while (j > 0) {
                synchronized (g.this) {
                    z = this.s0;
                    z2 = true;
                    z3 = this.p0.H() + j > this.q0;
                }
                if (z3) {
                    eVar.skip(j);
                    g.this.b(ErrorCode.FLOW_CONTROL_ERROR);
                    return;
                } else if (z) {
                    eVar.skip(j);
                    return;
                } else {
                    long c2 = eVar.c(this.o0, j);
                    if (c2 != -1) {
                        j -= c2;
                        synchronized (g.this) {
                            if (this.p0.H() != 0) {
                                z2 = false;
                            }
                            this.p0.a((x) this.o0);
                            if (z2) {
                                g.this.notifyAll();
                            }
                        }
                    } else {
                        throw new EOFException();
                    }
                }
            }
        }

        @Override // okio.x
        public y a() {
            return g.this.j;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Http2Stream.java */
    /* loaded from: classes2.dex */
    public class c extends okio.a {
        c() {
        }

        @Override // okio.a
        protected IOException b(IOException iOException) {
            SocketTimeoutException socketTimeoutException = new SocketTimeoutException("timeout");
            if (iOException != null) {
                socketTimeoutException.initCause(iOException);
            }
            return socketTimeoutException;
        }

        @Override // okio.a
        protected void i() {
            g.this.b(ErrorCode.CANCEL);
        }

        public void k() throws IOException {
            if (h()) {
                throw b((IOException) null);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public g(int i, e eVar, boolean z, boolean z2, @Nullable u uVar) {
        if (eVar != null) {
            this.f10492c = i;
            this.f10493d = eVar;
            this.f10491b = eVar.C0.c();
            this.h = new b(eVar.B0.c());
            this.i = new a();
            this.h.s0 = z2;
            this.i.q0 = z;
            if (uVar != null) {
                this.e.add(uVar);
            }
            if (h() && uVar != null) {
                throw new IllegalStateException("locally-initiated streams shouldn't have headers yet");
            } else if (!h() && uVar == null) {
                throw new IllegalStateException("remotely-initiated streams should have headers");
            }
        } else {
            throw new NullPointerException("connection == null");
        }
    }

    public e c() {
        return this.f10493d;
    }

    public synchronized ErrorCode d() {
        return this.l;
    }

    public int e() {
        return this.f10492c;
    }

    public w f() {
        synchronized (this) {
            if (!this.g && !h()) {
                throw new IllegalStateException("reply before requesting the sink");
            }
        }
        return this.i;
    }

    public x g() {
        return this.h;
    }

    public boolean h() {
        return this.f10493d.o0 == ((this.f10492c & 1) == 1);
    }

    public synchronized boolean i() {
        if (this.l != null) {
            return false;
        }
        if ((this.h.s0 || this.h.r0) && (this.i.q0 || this.i.p0)) {
            if (this.g) {
                return false;
            }
        }
        return true;
    }

    public y j() {
        return this.j;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void k() {
        boolean i;
        synchronized (this) {
            this.h.s0 = true;
            i = i();
            notifyAll();
        }
        if (!i) {
            this.f10493d.j(this.f10492c);
        }
    }

    public synchronized u l() throws IOException {
        this.j.g();
        while (this.e.isEmpty() && this.l == null) {
            m();
        }
        this.j.k();
        if (!this.e.isEmpty()) {
        } else {
            throw new StreamResetException(this.l);
        }
        return this.e.removeFirst();
    }

    void m() throws InterruptedIOException {
        try {
            wait();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            throw new InterruptedIOException();
        }
    }

    public y n() {
        return this.k;
    }

    private boolean d(ErrorCode errorCode) {
        synchronized (this) {
            if (this.l != null) {
                return false;
            }
            if (this.h.s0 && this.i.q0) {
                return false;
            }
            this.l = errorCode;
            notifyAll();
            this.f10493d.j(this.f10492c);
            return true;
        }
    }

    public void a(List<okhttp3.internal.http2.a> list, boolean z) throws IOException {
        boolean z2;
        boolean z3;
        if (list != null) {
            synchronized (this) {
                this.g = true;
                if (!z) {
                    this.i.q0 = true;
                    z2 = true;
                    z3 = true;
                } else {
                    z2 = false;
                    z3 = false;
                }
            }
            if (!z2) {
                synchronized (this.f10493d) {
                    z2 = this.f10493d.A0 == 0;
                }
            }
            this.f10493d.a(this.f10492c, z3, list);
            if (z2) {
                this.f10493d.flush();
                return;
            }
            return;
        }
        throw new NullPointerException("headers == null");
    }

    public void b(ErrorCode errorCode) {
        if (d(errorCode)) {
            this.f10493d.c(this.f10492c, errorCode);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized void c(ErrorCode errorCode) {
        if (this.l == null) {
            this.l = errorCode;
            notifyAll();
        }
    }

    void b() throws IOException {
        a aVar = this.i;
        if (aVar.p0) {
            throw new IOException("stream closed");
        } else if (!aVar.q0) {
            ErrorCode errorCode = this.l;
            if (errorCode != null) {
                throw new StreamResetException(errorCode);
            }
        } else {
            throw new IOException("stream finished");
        }
    }

    public void a(ErrorCode errorCode) throws IOException {
        if (d(errorCode)) {
            this.f10493d.b(this.f10492c, errorCode);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Http2Stream.java */
    /* loaded from: classes2.dex */
    public final class a implements w {
        private static final long s0 = 16384;
        static final /* synthetic */ boolean t0 = false;
        private final okio.c o0 = new okio.c();
        boolean p0;
        boolean q0;

        a() {
        }

        private void a(boolean z) throws IOException {
            long min;
            synchronized (g.this) {
                g.this.k.g();
                while (g.this.f10491b <= 0 && !this.q0 && !this.p0 && g.this.l == null) {
                    g.this.m();
                }
                g.this.k.k();
                g.this.b();
                min = Math.min(g.this.f10491b, this.o0.H());
                g.this.f10491b -= min;
            }
            g.this.k.g();
            try {
                g.this.f10493d.a(g.this.f10492c, z && min == this.o0.H(), this.o0, min);
            } finally {
                g.this.k.k();
            }
        }

        @Override // okio.w
        public void b(okio.c cVar, long j) throws IOException {
            this.o0.b(cVar, j);
            while (this.o0.H() >= 16384) {
                a(false);
            }
        }

        @Override // okio.w, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            synchronized (g.this) {
                if (!this.p0) {
                    if (!g.this.i.q0) {
                        if (this.o0.H() > 0) {
                            while (this.o0.H() > 0) {
                                a(true);
                            }
                        } else {
                            g gVar = g.this;
                            gVar.f10493d.a(gVar.f10492c, true, (okio.c) null, 0L);
                        }
                    }
                    synchronized (g.this) {
                        this.p0 = true;
                    }
                    g.this.f10493d.flush();
                    g.this.a();
                }
            }
        }

        @Override // okio.w, java.io.Flushable
        public void flush() throws IOException {
            synchronized (g.this) {
                g.this.b();
            }
            while (this.o0.H() > 0) {
                a(false);
                g.this.f10493d.flush();
            }
        }

        @Override // okio.w
        public y a() {
            return g.this.k;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(List<okhttp3.internal.http2.a> list) {
        boolean i;
        synchronized (this) {
            this.g = true;
            this.e.add(okhttp3.i0.c.b(list));
            i = i();
            notifyAll();
        }
        if (!i) {
            this.f10493d.j(this.f10492c);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(e eVar, int i) throws IOException {
        this.h.a(eVar, i);
    }

    public synchronized void a(a.AbstractC0393a aVar) {
        this.f = aVar;
        if (!this.e.isEmpty() && aVar != null) {
            notifyAll();
        }
    }

    void a() throws IOException {
        boolean z;
        boolean i;
        synchronized (this) {
            z = !this.h.s0 && this.h.r0 && (this.i.q0 || this.i.p0);
            i = i();
        }
        if (z) {
            a(ErrorCode.CANCEL);
        } else if (!i) {
            this.f10493d.j(this.f10492c);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(long j) {
        this.f10491b += j;
        if (j > 0) {
            notifyAll();
        }
    }
}
