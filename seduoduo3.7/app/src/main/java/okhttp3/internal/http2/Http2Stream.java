package okhttp3.internal.http2;

import java.io.EOFException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;
import java.util.ArrayDeque;
import java.util.Deque;
import okhttp3.Headers;
import okhttp3.internal.Util;
import okio.AsyncTimeout;
import okio.Buffer;
import okio.BufferedSource;
import okio.Sink;
import okio.Source;
import okio.Timeout;

/* loaded from: classes3.dex */
public final class Http2Stream {

    /* renamed from: b */
    public long f42025b;

    /* renamed from: c */
    public final int f42026c;

    /* renamed from: d */
    public final Http2Connection f42027d;

    /* renamed from: f */
    public boolean f42029f;

    /* renamed from: g */
    public final FramingSource f42030g;

    /* renamed from: h */
    public final FramingSink f42031h;

    /* renamed from: k */
    public ErrorCode f42034k;

    /* renamed from: l */
    public IOException f42035l;

    /* renamed from: a */
    public long f42024a = 0;

    /* renamed from: e */
    public final Deque<Headers> f42028e = new ArrayDeque();

    /* renamed from: i */
    public final StreamTimeout f42032i = new StreamTimeout();

    /* renamed from: j */
    public final StreamTimeout f42033j = new StreamTimeout();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes3.dex */
    public final class FramingSink implements Sink {

        /* renamed from: a */
        public final Buffer f42036a = new Buffer();

        /* renamed from: b */
        public Headers f42037b;

        /* renamed from: c */
        public boolean f42038c;

        /* renamed from: d */
        public boolean f42039d;

        public FramingSink() {
        }

        /* renamed from: a */
        public final void m2694a(boolean z) throws IOException {
            long min;
            boolean z2;
            synchronized (Http2Stream.this) {
                Http2Stream.this.f42033j.m2558h();
                while (Http2Stream.this.f42025b <= 0 && !this.f42039d && !this.f42038c && Http2Stream.this.f42034k == null) {
                    Http2Stream.this.m2696j();
                }
                Http2Stream.this.f42033j.m2690k();
                Http2Stream.this.m2706b();
                min = Math.min(Http2Stream.this.f42025b, this.f42036a.size());
                Http2Stream.this.f42025b -= min;
            }
            Http2Stream.this.f42033j.m2558h();
            if (z) {
                try {
                    if (min == this.f42036a.size()) {
                        z2 = true;
                        Http2Stream.this.f42027d.m2785a(Http2Stream.this.f42026c, z2, this.f42036a, min);
                        Http2Stream.this.f42033j.m2690k();
                    }
                } catch (Throwable th) {
                    Http2Stream.this.f42033j.m2690k();
                    throw th;
                }
            }
            z2 = false;
            Http2Stream.this.f42027d.m2785a(Http2Stream.this.f42026c, z2, this.f42036a, min);
            Http2Stream.this.f42033j.m2690k();
        }

        @Override // okio.Sink
        /* renamed from: b */
        public void mo2430b(Buffer buffer, long j) throws IOException {
            this.f42036a.mo2430b(buffer, j);
            while (this.f42036a.size() >= 16384) {
                m2694a(false);
            }
        }

        @Override // okio.Sink, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            synchronized (Http2Stream.this) {
                if (!this.f42038c) {
                    if (!Http2Stream.this.f42031h.f42039d) {
                        boolean z = this.f42036a.size() > 0;
                        if (this.f42037b != null) {
                            while (this.f42036a.size() > 0) {
                                m2694a(false);
                            }
                            Http2Stream http2Stream = Http2Stream.this;
                            http2Stream.f42027d.m2786a(http2Stream.f42026c, true, Util.m3053a(this.f42037b));
                        } else if (z) {
                            while (this.f42036a.size() > 0) {
                                m2694a(true);
                            }
                        } else {
                            Http2Stream http2Stream2 = Http2Stream.this;
                            http2Stream2.f42027d.m2785a(http2Stream2.f42026c, true, (Buffer) null, 0L);
                        }
                    }
                    synchronized (Http2Stream.this) {
                        this.f42038c = true;
                    }
                    Http2Stream.this.f42027d.flush();
                    Http2Stream.this.m2712a();
                }
            }
        }

        @Override // okio.Sink, java.io.Flushable
        public void flush() throws IOException {
            synchronized (Http2Stream.this) {
                Http2Stream.this.m2706b();
            }
            while (this.f42036a.size() > 0) {
                m2694a(false);
                Http2Stream.this.f42027d.flush();
            }
        }

        @Override // okio.Sink
        /* renamed from: l */
        public Timeout mo2429l() {
            return Http2Stream.this.f42033j;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes3.dex */
    public final class FramingSource implements Source {

        /* renamed from: a */
        public final Buffer f42040a = new Buffer();

        /* renamed from: b */
        public final Buffer f42041b = new Buffer();

        /* renamed from: c */
        public final long f42042c;

        /* renamed from: d */
        public Headers f42043d;

        /* renamed from: e */
        public boolean f42044e;

        /* renamed from: f */
        public boolean f42045f;

        public FramingSource(long j) {
            this.f42042c = j;
        }

        /* JADX WARN: Removed duplicated region for block: B:34:0x009f  */
        /* JADX WARN: Removed duplicated region for block: B:36:0x00a3  */
        @Override // okio.Source
        /* renamed from: c */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public long mo225c(okio.Buffer r11, long r12) throws java.io.IOException {
            /*
                Method dump skipped, instructions count: 210
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.Http2Stream.FramingSource.mo225c(okio.Buffer, long):long");
        }

        @Override // okio.Source, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            long size;
            synchronized (Http2Stream.this) {
                this.f42044e = true;
                size = this.f42041b.size();
                this.f42041b.m2553a();
                Http2Stream.this.notifyAll();
            }
            if (size > 0) {
                m2693a(size);
            }
            Http2Stream.this.m2712a();
        }

        @Override // okio.Source
        /* renamed from: l */
        public Timeout mo2428l() {
            return Http2Stream.this.f42032i;
        }

        /* renamed from: a */
        public final void m2693a(long j) {
            Http2Stream.this.f42027d.m2769b(j);
        }

        /* renamed from: a */
        public void m2691a(BufferedSource bufferedSource, long j) throws IOException {
            boolean z;
            boolean z2;
            boolean z3;
            long j2;
            while (j > 0) {
                synchronized (Http2Stream.this) {
                    z = this.f42045f;
                    z2 = true;
                    z3 = this.f42041b.size() + j > this.f42042c;
                }
                if (z3) {
                    bufferedSource.skip(j);
                    Http2Stream.this.m2709a(ErrorCode.FLOW_CONTROL_ERROR);
                    return;
                } else if (z) {
                    bufferedSource.skip(j);
                    return;
                } else {
                    long c = bufferedSource.mo225c(this.f42040a, j);
                    if (c != -1) {
                        j -= c;
                        synchronized (Http2Stream.this) {
                            if (this.f42044e) {
                                j2 = this.f42040a.size();
                                this.f42040a.m2553a();
                            } else {
                                if (this.f42041b.size() != 0) {
                                    z2 = false;
                                }
                                this.f42041b.mo2484a((Source) this.f42040a);
                                if (z2) {
                                    Http2Stream.this.notifyAll();
                                }
                                j2 = 0;
                            }
                        }
                        if (j2 > 0) {
                            m2693a(j2);
                        }
                    } else {
                        throw new EOFException();
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes3.dex */
    public class StreamTimeout extends AsyncTimeout {
        public StreamTimeout() {
        }

        @Override // okio.AsyncTimeout
        /* renamed from: b */
        public IOException mo2493b(IOException iOException) {
            SocketTimeoutException socketTimeoutException = new SocketTimeoutException("timeout");
            if (iOException != null) {
                socketTimeoutException.initCause(iOException);
            }
            return socketTimeoutException;
        }

        @Override // okio.AsyncTimeout
        /* renamed from: j */
        public void mo2492j() {
            Http2Stream.this.m2709a(ErrorCode.CANCEL);
            Http2Stream.this.f42027d.m2767c();
        }

        /* renamed from: k */
        public void m2690k() throws IOException {
            if (m2557i()) {
                throw mo2493b((IOException) null);
            }
        }
    }

    public Http2Stream(int i, Http2Connection http2Connection, boolean z, boolean z2, Headers headers) {
        if (http2Connection != null) {
            this.f42026c = i;
            this.f42027d = http2Connection;
            this.f42025b = http2Connection.f41969v.m2658c();
            this.f42030g = new FramingSource(http2Connection.f41968u.m2658c());
            this.f42031h = new FramingSink();
            this.f42030g.f42045f = z2;
            this.f42031h.f42039d = z;
            if (headers != null) {
                this.f42028e.add(headers);
            }
            if (m2700f() && headers != null) {
                throw new IllegalStateException("locally-initiated streams shouldn't have headers yet");
            } else if (!m2700f() && headers == null) {
                throw new IllegalStateException("remotely-initiated streams should have headers");
            }
        } else {
            throw new NullPointerException("connection == null");
        }
    }

    /* renamed from: a */
    public void m2708a(ErrorCode errorCode, IOException iOException) throws IOException {
        if (m2704b(errorCode, iOException)) {
            this.f42027d.m2770b(this.f42026c, errorCode);
        }
    }

    /* renamed from: b */
    public final boolean m2704b(ErrorCode errorCode, IOException iOException) {
        synchronized (this) {
            if (this.f42034k != null) {
                return false;
            }
            if (this.f42030g.f42045f && this.f42031h.f42039d) {
                return false;
            }
            this.f42034k = errorCode;
            this.f42035l = iOException;
            notifyAll();
            this.f42027d.m2760f(this.f42026c);
            return true;
        }
    }

    /* renamed from: c */
    public int m2703c() {
        return this.f42026c;
    }

    /* renamed from: d */
    public Sink m2702d() {
        synchronized (this) {
            if (!this.f42029f && !m2700f()) {
                throw new IllegalStateException("reply before requesting the sink");
            }
        }
        return this.f42031h;
    }

    /* renamed from: e */
    public Source m2701e() {
        return this.f42030g;
    }

    /* renamed from: f */
    public boolean m2700f() {
        return this.f42027d.f41949b == ((this.f42026c & 1) == 1);
    }

    /* renamed from: g */
    public synchronized boolean m2699g() {
        if (this.f42034k != null) {
            return false;
        }
        if ((this.f42030g.f42045f || this.f42030g.f42044e) && (this.f42031h.f42039d || this.f42031h.f42038c)) {
            if (this.f42029f) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: h */
    public Timeout m2698h() {
        return this.f42032i;
    }

    /* renamed from: i */
    public synchronized Headers m2697i() throws IOException {
        this.f42032i.m2558h();
        while (this.f42028e.isEmpty() && this.f42034k == null) {
            m2696j();
        }
        this.f42032i.m2690k();
        if (!this.f42028e.isEmpty()) {
        } else if (this.f42035l != null) {
            throw this.f42035l;
        } else {
            throw new StreamResetException(this.f42034k);
        }
        return this.f42028e.removeFirst();
    }

    /* renamed from: j */
    public void m2696j() throws InterruptedIOException {
        try {
            wait();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            throw new InterruptedIOException();
        }
    }

    /* renamed from: k */
    public Timeout m2695k() {
        return this.f42033j;
    }

    /* renamed from: a */
    public void m2709a(ErrorCode errorCode) {
        if (m2704b(errorCode, null)) {
            this.f42027d.m2766c(this.f42026c, errorCode);
        }
    }

    /* renamed from: a */
    public void m2707a(BufferedSource bufferedSource, int i) throws IOException {
        this.f42030g.m2691a(bufferedSource, i);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0018 A[Catch: all -> 0x002e, TryCatch #0 {, blocks: (B:3:0x0001, B:7:0x0009, B:8:0x000f, B:10:0x0018, B:11:0x001c, B:12:0x0023), top: B:19:0x0001 }] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m2710a(okhttp3.Headers r3, boolean r4) {
        /*
            r2 = this;
            monitor-enter(r2)
            boolean r0 = r2.f42029f     // Catch: java.lang.Throwable -> L2e
            r1 = 1
            if (r0 == 0) goto Lf
            if (r4 != 0) goto L9
            goto Lf
        L9:
            okhttp3.internal.http2.Http2Stream$FramingSource r0 = r2.f42030g     // Catch: java.lang.Throwable -> L2e
            okhttp3.internal.http2.Http2Stream.FramingSource.m2692a(r0, r3)     // Catch: java.lang.Throwable -> L2e
            goto L16
        Lf:
            r2.f42029f = r1     // Catch: java.lang.Throwable -> L2e
            java.util.Deque<okhttp3.Headers> r0 = r2.f42028e     // Catch: java.lang.Throwable -> L2e
            r0.add(r3)     // Catch: java.lang.Throwable -> L2e
        L16:
            if (r4 == 0) goto L1c
            okhttp3.internal.http2.Http2Stream$FramingSource r3 = r2.f42030g     // Catch: java.lang.Throwable -> L2e
            r3.f42045f = r1     // Catch: java.lang.Throwable -> L2e
        L1c:
            boolean r3 = r2.m2699g()     // Catch: java.lang.Throwable -> L2e
            r2.notifyAll()     // Catch: java.lang.Throwable -> L2e
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L2e
            if (r3 != 0) goto L2d
            okhttp3.internal.http2.Http2Connection r3 = r2.f42027d
            int r4 = r2.f42026c
            r3.m2760f(r4)
        L2d:
            return
        L2e:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L2e
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http2.Http2Stream.m2710a(okhttp3.Headers, boolean):void");
    }

    /* renamed from: b */
    public synchronized void m2705b(ErrorCode errorCode) {
        if (this.f42034k == null) {
            this.f42034k = errorCode;
            notifyAll();
        }
    }

    /* renamed from: b */
    public void m2706b() throws IOException {
        FramingSink framingSink = this.f42031h;
        if (framingSink.f42038c) {
            throw new IOException("stream closed");
        } else if (!framingSink.f42039d) {
            ErrorCode errorCode = this.f42034k;
            if (errorCode != null) {
                IOException iOException = this.f42035l;
                if (iOException == null) {
                    throw new StreamResetException(errorCode);
                }
            }
        } else {
            throw new IOException("stream finished");
        }
    }

    /* renamed from: a */
    public void m2712a() throws IOException {
        boolean z;
        boolean g;
        synchronized (this) {
            z = !this.f42030g.f42045f && this.f42030g.f42044e && (this.f42031h.f42039d || this.f42031h.f42038c);
            g = m2699g();
        }
        if (z) {
            m2708a(ErrorCode.CANCEL, (IOException) null);
        } else if (!g) {
            this.f42027d.m2760f(this.f42026c);
        }
    }

    /* renamed from: a */
    public void m2711a(long j) {
        this.f42025b += j;
        if (j > 0) {
            notifyAll();
        }
    }
}
