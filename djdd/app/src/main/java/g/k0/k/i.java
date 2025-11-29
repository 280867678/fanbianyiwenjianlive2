package g.k0.k;

import g.k0.k.c;
import g.u;
import h.e;
import h.x;
import h.y;
import h.z;
import java.io.EOFException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;
import javax.annotation.Nullable;

/* compiled from: Http2Stream.java */
/* loaded from: classes.dex */
public final class i {
    static final /* synthetic */ boolean m = false;

    /* renamed from: b  reason: collision with root package name */
    long f12187b;

    /* renamed from: c  reason: collision with root package name */
    final int f12188c;

    /* renamed from: d  reason: collision with root package name */
    final g f12189d;

    /* renamed from: f  reason: collision with root package name */
    private c.a f12191f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f12192g;

    /* renamed from: h  reason: collision with root package name */
    private final b f12193h;

    /* renamed from: i  reason: collision with root package name */
    final a f12194i;

    /* renamed from: a  reason: collision with root package name */
    long f12186a = 0;

    /* renamed from: e  reason: collision with root package name */
    private final Deque<u> f12190e = new ArrayDeque();

    /* renamed from: j  reason: collision with root package name */
    final c f12195j = new c();

    /* renamed from: k  reason: collision with root package name */
    final c f12196k = new c();
    g.k0.k.b l = null;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Http2Stream.java */
    /* loaded from: classes.dex */
    public final class a implements x {

        /* renamed from: e  reason: collision with root package name */
        private static final long f12197e = 16384;

        /* renamed from: f  reason: collision with root package name */
        static final /* synthetic */ boolean f12198f = false;

        /* renamed from: a  reason: collision with root package name */
        private final h.c f12199a = new h.c();

        /* renamed from: b  reason: collision with root package name */
        boolean f12200b;

        /* renamed from: c  reason: collision with root package name */
        boolean f12201c;

        a() {
        }

        private void a(boolean z) throws IOException {
            long min;
            synchronized (i.this) {
                i.this.f12196k.g();
                while (i.this.f12187b <= 0 && !this.f12201c && !this.f12200b && i.this.l == null) {
                    i.this.m();
                }
                i.this.f12196k.k();
                i.this.b();
                min = Math.min(i.this.f12187b, this.f12199a.A());
                i.this.f12187b -= min;
            }
            i.this.f12196k.g();
            try {
                i.this.f12189d.a(i.this.f12188c, z && min == this.f12199a.A(), this.f12199a, min);
            } finally {
                i.this.f12196k.k();
            }
        }

        @Override // h.x
        public z U() {
            return i.this.f12196k;
        }

        @Override // h.x
        public void b(h.c cVar, long j2) throws IOException {
            this.f12199a.b(cVar, j2);
            while (this.f12199a.A() >= f12197e) {
                a(false);
            }
        }

        @Override // h.x, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            synchronized (i.this) {
                if (!this.f12200b) {
                    if (!i.this.f12194i.f12201c) {
                        if (this.f12199a.A() > 0) {
                            while (this.f12199a.A() > 0) {
                                a(true);
                            }
                        } else {
                            i iVar = i.this;
                            iVar.f12189d.a(iVar.f12188c, true, (h.c) null, 0L);
                        }
                    }
                    synchronized (i.this) {
                        this.f12200b = true;
                    }
                    i.this.f12189d.flush();
                    i.this.a();
                }
            }
        }

        @Override // h.x, java.io.Flushable
        public void flush() throws IOException {
            synchronized (i.this) {
                i.this.b();
            }
            while (this.f12199a.A() > 0) {
                a(false);
                i.this.f12189d.flush();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Http2Stream.java */
    /* loaded from: classes.dex */
    public final class b implements y {

        /* renamed from: g  reason: collision with root package name */
        static final /* synthetic */ boolean f12203g = false;

        /* renamed from: a  reason: collision with root package name */
        private final h.c f12204a = new h.c();

        /* renamed from: b  reason: collision with root package name */
        private final h.c f12205b = new h.c();

        /* renamed from: c  reason: collision with root package name */
        private final long f12206c;

        /* renamed from: d  reason: collision with root package name */
        boolean f12207d;

        /* renamed from: e  reason: collision with root package name */
        boolean f12208e;

        b(long j2) {
            this.f12206c = j2;
        }

        private void a(long j2) {
            i.this.f12189d.j(j2);
        }

        @Override // h.y
        public z U() {
            return i.this.f12195j;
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
            throw new g.k0.k.n(r0);
         */
        /* JADX WARN: Code restructure failed: missing block: B:48:0x00e1, code lost:
            throw new java.io.IOException("stream closed");
         */
        @Override // h.y
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public long c(h.c r18, long r19) throws java.io.IOException {
            /*
                Method dump skipped, instructions count: 263
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: g.k0.k.i.b.c(h.c, long):long");
        }

        @Override // h.y, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            long A;
            ArrayList<u> arrayList;
            c.a aVar;
            synchronized (i.this) {
                this.f12207d = true;
                A = this.f12205b.A();
                this.f12205b.r();
                arrayList = null;
                if (i.this.f12190e.isEmpty() || i.this.f12191f == null) {
                    aVar = null;
                } else {
                    arrayList = new ArrayList(i.this.f12190e);
                    i.this.f12190e.clear();
                    aVar = i.this.f12191f;
                }
                i.this.notifyAll();
            }
            if (A > 0) {
                a(A);
            }
            i.this.a();
            if (aVar != null) {
                for (u uVar : arrayList) {
                    aVar.a(uVar);
                }
            }
        }

        void a(e eVar, long j2) throws IOException {
            boolean z;
            boolean z2;
            boolean z3;
            long j3;
            while (j2 > 0) {
                synchronized (i.this) {
                    z = this.f12208e;
                    z2 = true;
                    z3 = this.f12205b.A() + j2 > this.f12206c;
                }
                if (z3) {
                    eVar.skip(j2);
                    i.this.b(g.k0.k.b.FLOW_CONTROL_ERROR);
                    return;
                } else if (z) {
                    eVar.skip(j2);
                    return;
                } else {
                    long c2 = eVar.c(this.f12204a, j2);
                    if (c2 != -1) {
                        j2 -= c2;
                        synchronized (i.this) {
                            if (this.f12207d) {
                                j3 = this.f12204a.A();
                                this.f12204a.r();
                            } else {
                                if (this.f12205b.A() != 0) {
                                    z2 = false;
                                }
                                this.f12205b.a((y) this.f12204a);
                                if (z2) {
                                    i.this.notifyAll();
                                }
                                j3 = 0;
                            }
                        }
                        if (j3 > 0) {
                            a(j3);
                        }
                    } else {
                        throw new EOFException();
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Http2Stream.java */
    /* loaded from: classes.dex */
    public class c extends h.a {
        c() {
        }

        @Override // h.a
        protected IOException b(IOException iOException) {
            SocketTimeoutException socketTimeoutException = new SocketTimeoutException("timeout");
            if (iOException != null) {
                socketTimeoutException.initCause(iOException);
            }
            return socketTimeoutException;
        }

        @Override // h.a
        protected void i() {
            i.this.b(g.k0.k.b.CANCEL);
        }

        public void k() throws IOException {
            if (h()) {
                throw b((IOException) null);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public i(int i2, g gVar, boolean z, boolean z2, @Nullable u uVar) {
        if (gVar != null) {
            this.f12188c = i2;
            this.f12189d = gVar;
            this.f12187b = gVar.o.c();
            this.f12193h = new b(gVar.n.c());
            this.f12194i = new a();
            this.f12193h.f12208e = z2;
            this.f12194i.f12201c = z;
            if (uVar != null) {
                this.f12190e.add(uVar);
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

    public g c() {
        return this.f12189d;
    }

    public synchronized g.k0.k.b d() {
        return this.l;
    }

    public int e() {
        return this.f12188c;
    }

    public x f() {
        synchronized (this) {
            if (!this.f12192g && !h()) {
                throw new IllegalStateException("reply before requesting the sink");
            }
        }
        return this.f12194i;
    }

    public y g() {
        return this.f12193h;
    }

    public boolean h() {
        return this.f12189d.f12123a == ((this.f12188c & 1) == 1);
    }

    public synchronized boolean i() {
        if (this.l != null) {
            return false;
        }
        if ((this.f12193h.f12208e || this.f12193h.f12207d) && (this.f12194i.f12201c || this.f12194i.f12200b)) {
            if (this.f12192g) {
                return false;
            }
        }
        return true;
    }

    public z j() {
        return this.f12195j;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void k() {
        boolean i2;
        synchronized (this) {
            this.f12193h.f12208e = true;
            i2 = i();
            notifyAll();
        }
        if (!i2) {
            this.f12189d.f(this.f12188c);
        }
    }

    public synchronized u l() throws IOException {
        this.f12195j.g();
        while (this.f12190e.isEmpty() && this.l == null) {
            m();
        }
        this.f12195j.k();
        if (!this.f12190e.isEmpty()) {
        } else {
            throw new n(this.l);
        }
        return this.f12190e.removeFirst();
    }

    void m() throws InterruptedIOException {
        try {
            wait();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            throw new InterruptedIOException();
        }
    }

    public z n() {
        return this.f12196k;
    }

    private boolean d(g.k0.k.b bVar) {
        synchronized (this) {
            if (this.l != null) {
                return false;
            }
            if (this.f12193h.f12208e && this.f12194i.f12201c) {
                return false;
            }
            this.l = bVar;
            notifyAll();
            this.f12189d.f(this.f12188c);
            return true;
        }
    }

    public void a(List<g.k0.k.c> list, boolean z) throws IOException {
        boolean z2;
        boolean z3;
        if (list != null) {
            synchronized (this) {
                this.f12192g = true;
                if (!z) {
                    this.f12194i.f12201c = true;
                    z2 = true;
                    z3 = true;
                } else {
                    z2 = false;
                    z3 = false;
                }
            }
            if (!z2) {
                synchronized (this.f12189d) {
                    z2 = this.f12189d.m == 0;
                }
            }
            this.f12189d.a(this.f12188c, z3, list);
            if (z2) {
                this.f12189d.flush();
                return;
            }
            return;
        }
        throw new NullPointerException("headers == null");
    }

    public void b(g.k0.k.b bVar) {
        if (d(bVar)) {
            this.f12189d.c(this.f12188c, bVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized void c(g.k0.k.b bVar) {
        if (this.l == null) {
            this.l = bVar;
            notifyAll();
        }
    }

    void b() throws IOException {
        a aVar = this.f12194i;
        if (aVar.f12200b) {
            throw new IOException("stream closed");
        } else if (!aVar.f12201c) {
            g.k0.k.b bVar = this.l;
            if (bVar != null) {
                throw new n(bVar);
            }
        } else {
            throw new IOException("stream finished");
        }
    }

    public void a(g.k0.k.b bVar) throws IOException {
        if (d(bVar)) {
            this.f12189d.b(this.f12188c, bVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(List<g.k0.k.c> list) {
        boolean i2;
        synchronized (this) {
            this.f12192g = true;
            this.f12190e.add(g.k0.c.b(list));
            i2 = i();
            notifyAll();
        }
        if (!i2) {
            this.f12189d.f(this.f12188c);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(e eVar, int i2) throws IOException {
        this.f12193h.a(eVar, i2);
    }

    public synchronized void a(c.a aVar) {
        this.f12191f = aVar;
        if (!this.f12190e.isEmpty() && aVar != null) {
            notifyAll();
        }
    }

    void a() throws IOException {
        boolean z;
        boolean i2;
        synchronized (this) {
            z = !this.f12193h.f12208e && this.f12193h.f12207d && (this.f12194i.f12201c || this.f12194i.f12200b);
            i2 = i();
        }
        if (z) {
            a(g.k0.k.b.CANCEL);
        } else if (!i2) {
            this.f12189d.f(this.f12188c);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(long j2) {
        this.f12187b += j2;
        if (j2 > 0) {
            notifyAll();
        }
    }
}
