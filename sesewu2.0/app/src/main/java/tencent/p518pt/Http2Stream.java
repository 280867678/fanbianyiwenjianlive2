package tencent.p518pt;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Objects;
import java.util.concurrent.RejectedExecutionException;
import javax.annotation.Nullable;
import tencent.p332jt.C2805v;
import tencent.p704vt.AbstractC5977y;
import tencent.p704vt.C5967c;
import tencent.p704vt.C5969f;
import tencent.p704vt.Sink;
import tencent.p704vt.Timeout;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: tencent.pt.q */
/* loaded from: classes.dex */
public final class Http2Stream {

    /* renamed from: b */
    public long f17496b;

    /* renamed from: c */
    public final int f17497c;

    /* renamed from: d */
    public final Http2Connection f17498d;

    /* renamed from: e */
    public final Deque<C2805v> f17499e;

    /* renamed from: f */
    public boolean f17500f;

    /* renamed from: g */
    public final C4417b f17501g;

    /* renamed from: h */
    public final C4416a f17502h;
    @Nullable

    /* renamed from: k */
    public ErrorCode f17505k;
    @Nullable

    /* renamed from: l */
    public IOException f17506l;

    /* renamed from: a */
    public long f17495a = 0;

    /* renamed from: i */
    public final C4418c f17503i = new C4418c();

    /* renamed from: j */
    public final C4418c f17504j = new C4418c();

    /* compiled from: Http2Stream.java */
    /* renamed from: tencent.pt.q$a */
    /* loaded from: classes.dex */
    public final class C4416a implements Sink {

        /* renamed from: a */
        public final C5969f f17507a = new C5969f();

        /* renamed from: b */
        public boolean f17508b;

        /* renamed from: c */
        public boolean f17509c;

        public C4416a() {
        }

        /* renamed from: b */
        public final void m4827b(boolean z) {
            Http2Stream qVar;
            long min;
            Http2Stream qVar2;
            boolean z2;
            synchronized (Http2Stream.this) {
                Http2Stream.this.f17504j.m2140i();
                while (true) {
                    qVar = Http2Stream.this;
                    if (qVar.f17496b > 0 || this.f17509c || this.f17508b || qVar.f17505k != null) {
                        break;
                    }
                    qVar.m4828j();
                }
                qVar.f17504j.m4825n();
                Http2Stream.this.m4836b();
                min = Math.min(Http2Stream.this.f17496b, this.f17507a.f22791b);
                qVar2 = Http2Stream.this;
                qVar2.f17496b -= min;
            }
            qVar2.f17504j.m2140i();
            if (z) {
                try {
                    if (min == this.f17507a.f22791b) {
                        z2 = true;
                        boolean z3 = z2;
                        Http2Stream qVar3 = Http2Stream.this;
                        qVar3.f17498d.m4863d0(qVar3.f17497c, z3, this.f17507a, min);
                        Http2Stream.this.f17504j.m4825n();
                    }
                } catch (Throwable th) {
                    Http2Stream.this.f17504j.m4825n();
                    throw th;
                }
            }
            z2 = false;
            boolean z32 = z2;
            Http2Stream qVar32 = Http2Stream.this;
            qVar32.f17498d.m4863d0(qVar32.f17497c, z32, this.f17507a, min);
            Http2Stream.this.f17504j.m4825n();
        }

        @Override // tencent.p704vt.Sink, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            synchronized (Http2Stream.this) {
                if (!this.f17508b) {
                    Http2Stream qVar = Http2Stream.this;
                    if (!qVar.f17502h.f17509c) {
                        if (this.f17507a.f22791b > 0) {
                            while (this.f17507a.f22791b > 0) {
                                m4827b(true);
                            }
                        } else {
                            qVar.f17498d.m4863d0(qVar.f17497c, true, null, 0L);
                        }
                    }
                    synchronized (Http2Stream.this) {
                        this.f17508b = true;
                    }
                    Http2Stream.this.f17498d.f17444v.flush();
                    Http2Stream.this.m4837a();
                }
            }
        }

        @Override // tencent.p704vt.Sink
        /* renamed from: d */
        public Timeout mo2043d() {
            return Http2Stream.this.f17504j;
        }

        @Override // tencent.p704vt.Sink, java.io.Flushable
        public void flush() {
            synchronized (Http2Stream.this) {
                Http2Stream.this.m4836b();
            }
            while (this.f17507a.f22791b > 0) {
                m4827b(false);
                Http2Stream.this.f17498d.flush();
            }
        }

        @Override // tencent.p704vt.Sink
        /* renamed from: i */
        public void mo2042i(C5969f fVar, long j) {
            this.f17507a.mo2042i(fVar, j);
            while (this.f17507a.f22791b >= IjkMediaMeta.AV_CH_TOP_FRONT_RIGHT) {
                m4827b(false);
            }
        }
    }

    /* compiled from: Http2Stream.java */
    /* renamed from: tencent.pt.q$b */
    /* loaded from: classes.dex */
    public final class C4417b implements AbstractC5977y {

        /* renamed from: a */
        public final C5969f f17510a = new C5969f();

        /* renamed from: b */
        public final C5969f f17511b = new C5969f();

        /* renamed from: c */
        public final long f17512c;

        /* renamed from: d */
        public boolean f17513d;

        /* renamed from: e */
        public boolean f17514e;

        public C4417b(long j) {
            this.f17512c = j;
        }

        /* JADX WARN: Code restructure failed: missing block: B:29:0x0077, code lost:
            r11 = -1;
         */
        /* JADX WARN: Removed duplicated region for block: B:34:0x0084  */
        /* JADX WARN: Removed duplicated region for block: B:36:0x0088  */
        @Override // tencent.p704vt.AbstractC5977y
        /* renamed from: L */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public long mo2041L(tencent.p704vt.C5969f r11, long r12) {
            /*
                r10 = this;
                r0 = 0
                int r2 = (r12 > r0 ? 1 : (r12 == r0 ? 0 : -1))
                if (r2 < 0) goto La0
            L6:
                r2 = 0
                tencent.pt.q r3 = tencent.p518pt.Http2Stream.this
                monitor-enter(r3)
                tencent.pt.q r4 = tencent.p518pt.Http2Stream.this     // Catch: java.lang.Throwable -> L9d
                tencent.pt.q$c r4 = r4.f17503i     // Catch: java.lang.Throwable -> L9d
                r4.m2140i()     // Catch: java.lang.Throwable -> L9d
                tencent.pt.q r4 = tencent.p518pt.Http2Stream.this     // Catch: java.lang.Throwable -> L94
                tencent.pt.b r5 = r4.f17505k     // Catch: java.lang.Throwable -> L94
                if (r5 == 0) goto L25
                java.io.IOException r2 = r4.f17506l     // Catch: java.lang.Throwable -> L94
                if (r2 == 0) goto L1c
                goto L25
            L1c:
                tencent.pt.v r2 = new tencent.pt.v     // Catch: java.lang.Throwable -> L94
                tencent.pt.q r4 = tencent.p518pt.Http2Stream.this     // Catch: java.lang.Throwable -> L94
                tencent.pt.b r4 = r4.f17505k     // Catch: java.lang.Throwable -> L94
                r2.<init>(r4)     // Catch: java.lang.Throwable -> L94
            L25:
                boolean r4 = r10.f17513d     // Catch: java.lang.Throwable -> L94
                if (r4 != 0) goto L8c
                tencent.vt.f r4 = r10.f17511b     // Catch: java.lang.Throwable -> L94
                long r5 = r4.f22791b     // Catch: java.lang.Throwable -> L94
                int r7 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
                r8 = -1
                if (r7 <= 0) goto L63
                long r12 = java.lang.Math.min(r12, r5)     // Catch: java.lang.Throwable -> L94
                long r11 = r4.mo2041L(r11, r12)     // Catch: java.lang.Throwable -> L94
                tencent.pt.q r13 = tencent.p518pt.Http2Stream.this     // Catch: java.lang.Throwable -> L94
                long r4 = r13.f17495a     // Catch: java.lang.Throwable -> L94
                long r4 = r4 + r11
                r13.f17495a = r4     // Catch: java.lang.Throwable -> L94
                if (r2 != 0) goto L78
                tencent.pt.f r13 = r13.f17498d     // Catch: java.lang.Throwable -> L94
                tencent.pt.u r13 = r13.f17441s     // Catch: java.lang.Throwable -> L94
                int r13 = r13.m4815a()     // Catch: java.lang.Throwable -> L94
                int r13 = r13 / 2
                long r6 = (long) r13     // Catch: java.lang.Throwable -> L94
                int r13 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
                if (r13 < 0) goto L78
                tencent.pt.q r13 = tencent.p518pt.Http2Stream.this     // Catch: java.lang.Throwable -> L94
                tencent.pt.f r4 = r13.f17498d     // Catch: java.lang.Throwable -> L94
                int r5 = r13.f17497c     // Catch: java.lang.Throwable -> L94
                long r6 = r13.f17495a     // Catch: java.lang.Throwable -> L94
                r4.m4860m0(r5, r6)     // Catch: java.lang.Throwable -> L94
                tencent.pt.q r13 = tencent.p518pt.Http2Stream.this     // Catch: java.lang.Throwable -> L94
                r13.f17495a = r0     // Catch: java.lang.Throwable -> L94
                goto L78
            L63:
                boolean r4 = r10.f17514e     // Catch: java.lang.Throwable -> L94
                if (r4 != 0) goto L77
                if (r2 != 0) goto L77
                tencent.pt.q r2 = tencent.p518pt.Http2Stream.this     // Catch: java.lang.Throwable -> L94
                r2.m4828j()     // Catch: java.lang.Throwable -> L94
                tencent.pt.q r2 = tencent.p518pt.Http2Stream.this     // Catch: java.lang.Throwable -> L9d
                tencent.pt.q$c r2 = r2.f17503i     // Catch: java.lang.Throwable -> L9d
                r2.m4825n()     // Catch: java.lang.Throwable -> L9d
                monitor-exit(r3)     // Catch: java.lang.Throwable -> L9d
                goto L6
            L77:
                r11 = r8
            L78:
                tencent.pt.q r13 = tencent.p518pt.Http2Stream.this     // Catch: java.lang.Throwable -> L9d
                tencent.pt.q$c r13 = r13.f17503i     // Catch: java.lang.Throwable -> L9d
                r13.m4825n()     // Catch: java.lang.Throwable -> L9d
                monitor-exit(r3)     // Catch: java.lang.Throwable -> L9d
                int r13 = (r11 > r8 ? 1 : (r11 == r8 ? 0 : -1))
                if (r13 == 0) goto L88
                r10.m4826b(r11)
                return r11
            L88:
                if (r2 != 0) goto L8b
                return r8
            L8b:
                throw r2
            L8c:
                java.io.IOException r11 = new java.io.IOException     // Catch: java.lang.Throwable -> L94
                java.lang.String r12 = "stream closed"
                r11.<init>(r12)     // Catch: java.lang.Throwable -> L94
                throw r11     // Catch: java.lang.Throwable -> L94
            L94:
                r11 = move-exception
                tencent.pt.q r12 = tencent.p518pt.Http2Stream.this     // Catch: java.lang.Throwable -> L9d
                tencent.pt.q$c r12 = r12.f17503i     // Catch: java.lang.Throwable -> L9d
                r12.m4825n()     // Catch: java.lang.Throwable -> L9d
                throw r11     // Catch: java.lang.Throwable -> L9d
            L9d:
                r11 = move-exception
                monitor-exit(r3)     // Catch: java.lang.Throwable -> L9d
                throw r11
            La0:
                java.lang.IllegalArgumentException r11 = new java.lang.IllegalArgumentException
                java.lang.String r0 = "byteCount < 0: "
                java.lang.String r12 = tencent.p583s1.outline.m3665A(r0, r12)
                r11.<init>(r12)
                throw r11
            */
            throw new UnsupportedOperationException("Method not decompiled: tencent.p518pt.Http2Stream.C4417b.mo2041L(tencent.vt.f, long):long");
        }

        /* renamed from: b */
        public final void m4826b(long j) {
            Http2Stream.this.f17498d.m4865a0(j);
        }

        @Override // tencent.p704vt.AbstractC5977y, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            long j;
            synchronized (Http2Stream.this) {
                this.f17513d = true;
                C5969f fVar = this.f17511b;
                j = fVar.f22791b;
                fVar.m2129b();
                Http2Stream.this.notifyAll();
            }
            if (j > 0) {
                m4826b(j);
            }
            Http2Stream.this.m4837a();
        }

        @Override // tencent.p704vt.AbstractC5977y
        /* renamed from: d */
        public Timeout mo2040d() {
            return Http2Stream.this.f17503i;
        }
    }

    /* compiled from: Http2Stream.java */
    /* renamed from: tencent.pt.q$c */
    /* loaded from: classes.dex */
    public class C4418c extends C5967c {
        public C4418c() {
        }

        @Override // tencent.p704vt.C5967c
        /* renamed from: l */
        public IOException mo2093l(IOException iOException) {
            SocketTimeoutException socketTimeoutException = new SocketTimeoutException("timeout");
            if (iOException != null) {
                socketTimeoutException.initCause(iOException);
            }
            return socketTimeoutException;
        }

        @Override // tencent.p704vt.C5967c
        /* renamed from: m */
        public void mo2092m() {
            Http2Stream.this.m4833e(ErrorCode.CANCEL);
            Http2Connection fVar = Http2Stream.this.f17498d;
            synchronized (fVar) {
                long j = fVar.f17436n;
                long j2 = fVar.f17435m;
                if (j >= j2) {
                    fVar.f17435m = j2 + 1;
                    fVar.f17438p = System.nanoTime() + 1000000000;
                    try {
                        fVar.f17430h.execute(new C4406g(fVar, "OkHttp %s ping", fVar.f17426d));
                    } catch (RejectedExecutionException unused) {
                    }
                }
            }
        }

        /* renamed from: n */
        public void m4825n() {
            if (m2138k()) {
                throw mo2093l(null);
            }
        }
    }

    public Http2Stream(int i, Http2Connection fVar, boolean z, boolean z2, @Nullable C2805v vVar) {
        ArrayDeque arrayDeque = new ArrayDeque();
        this.f17499e = arrayDeque;
        Objects.requireNonNull(fVar, "connection == null");
        this.f17497c = i;
        this.f17498d = fVar;
        this.f17496b = fVar.f17442t.m4815a();
        C4417b bVar = new C4417b(fVar.f17441s.m4815a());
        this.f17501g = bVar;
        C4416a aVar = new C4416a();
        this.f17502h = aVar;
        bVar.f17514e = z2;
        aVar.f17509c = z;
        if (vVar != null) {
            arrayDeque.add(vVar);
        }
        if (m4831g() && vVar != null) {
            throw new IllegalStateException("locally-initiated streams shouldn't have headers yet");
        } else if (!m4831g() && vVar == null) {
            throw new IllegalStateException("remotely-initiated streams should have headers");
        }
    }

    /* renamed from: a */
    public void m4837a() {
        boolean z;
        boolean h;
        synchronized (this) {
            C4417b bVar = this.f17501g;
            if (!bVar.f17514e && bVar.f17513d) {
                C4416a aVar = this.f17502h;
                if (aVar.f17509c || aVar.f17508b) {
                    z = true;
                    h = m4830h();
                }
            }
            z = false;
            h = m4830h();
        }
        if (z) {
            m4835c(ErrorCode.CANCEL, null);
        } else if (!h) {
            this.f17498d.m4867T(this.f17497c);
        }
    }

    /* renamed from: b */
    public void m4836b() {
        C4416a aVar = this.f17502h;
        if (aVar.f17508b) {
            throw new IOException("stream closed");
        } else if (aVar.f17509c) {
            throw new IOException("stream finished");
        } else if (this.f17505k != null) {
            IOException iOException = this.f17506l;
            if (iOException == null) {
                throw new StreamResetException(this.f17505k);
            }
        }
    }

    /* renamed from: c */
    public void m4835c(ErrorCode bVar, @Nullable IOException iOException) {
        if (m4834d(bVar, iOException)) {
            Http2Connection fVar = this.f17498d;
            fVar.f17444v.m4821W(this.f17497c, bVar);
        }
    }

    /* renamed from: d */
    public final boolean m4834d(ErrorCode bVar, @Nullable IOException iOException) {
        synchronized (this) {
            if (this.f17505k != null) {
                return false;
            }
            if (this.f17501g.f17514e && this.f17502h.f17509c) {
                return false;
            }
            this.f17505k = bVar;
            this.f17506l = iOException;
            notifyAll();
            this.f17498d.m4867T(this.f17497c);
            return true;
        }
    }

    /* renamed from: e */
    public void m4833e(ErrorCode bVar) {
        if (m4834d(bVar, null)) {
            this.f17498d.m4861l0(this.f17497c, bVar);
        }
    }

    /* renamed from: f */
    public Sink m4832f() {
        synchronized (this) {
            if (!this.f17500f && !m4831g()) {
                throw new IllegalStateException("reply before requesting the sink");
            }
        }
        return this.f17502h;
    }

    /* renamed from: g */
    public boolean m4831g() {
        return this.f17498d.f17423a == ((this.f17497c & 1) == 1);
    }

    /* renamed from: h */
    public synchronized boolean m4830h() {
        if (this.f17505k != null) {
            return false;
        }
        C4417b bVar = this.f17501g;
        if (bVar.f17514e || bVar.f17513d) {
            C4416a aVar = this.f17502h;
            if (aVar.f17509c || aVar.f17508b) {
                if (this.f17500f) {
                    return false;
                }
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0018 A[Catch: all -> 0x002e, TryCatch #0 {, blocks: (B:3:0x0001, B:7:0x0009, B:8:0x000f, B:10:0x0018, B:11:0x001c, B:12:0x0023), top: B:19:0x0001 }] */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m4829i(tencent.p332jt.C2805v r3, boolean r4) {
        /*
            r2 = this;
            monitor-enter(r2)
            boolean r0 = r2.f17500f     // Catch: java.lang.Throwable -> L2e
            r1 = 1
            if (r0 == 0) goto Lf
            if (r4 != 0) goto L9
            goto Lf
        L9:
            tencent.pt.q$b r3 = r2.f17501g     // Catch: java.lang.Throwable -> L2e
            java.util.Objects.requireNonNull(r3)     // Catch: java.lang.Throwable -> L2e
            goto L16
        Lf:
            r2.f17500f = r1     // Catch: java.lang.Throwable -> L2e
            java.util.Deque<tencent.jt.v> r0 = r2.f17499e     // Catch: java.lang.Throwable -> L2e
            r0.add(r3)     // Catch: java.lang.Throwable -> L2e
        L16:
            if (r4 == 0) goto L1c
            tencent.pt.q$b r3 = r2.f17501g     // Catch: java.lang.Throwable -> L2e
            r3.f17514e = r1     // Catch: java.lang.Throwable -> L2e
        L1c:
            boolean r3 = r2.m4830h()     // Catch: java.lang.Throwable -> L2e
            r2.notifyAll()     // Catch: java.lang.Throwable -> L2e
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L2e
            if (r3 != 0) goto L2d
            tencent.pt.f r3 = r2.f17498d
            int r4 = r2.f17497c
            r3.m4867T(r4)
        L2d:
            return
        L2e:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L2e
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p518pt.Http2Stream.m4829i(tencent.jt.v, boolean):void");
    }

    /* renamed from: j */
    public void m4828j() {
        try {
            wait();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            throw new InterruptedIOException();
        }
    }
}
