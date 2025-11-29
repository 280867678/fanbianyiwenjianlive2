package com.google.android.exoplayer2.util;

import java.io.EOFException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;
import java.util.ArrayDeque;
import java.util.Deque;
import javax.annotation.Nullable;
import okio.AsyncTimeout;
import okio.Buffer;
import okio.BufferedSource;
import okio.Sink;
import okio.Source;
import okio.Timeout;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* loaded from: classes6.dex */
public final class w70 {
    public long OooO0O0;
    public final int OooO0OO;
    public final t70 OooO0Oo;
    public boolean OooO0o;
    public final OooO0O0 OooO0oO;
    public final OooO00o OooO0oo;
    @Nullable
    public p70 OooOO0O;
    @Nullable
    public IOException OooOO0o;
    public long OooO00o = 0;
    public final Deque<r50> OooO0o0 = new ArrayDeque();
    public final OooO0OO OooO = new OooO0OO();
    public final OooO0OO OooOO0 = new OooO0OO();

    /* loaded from: classes6.dex */
    public final class OooO00o implements Sink {
        public final Buffer OooO0Oo = new Buffer();
        public boolean OooO0o;
        public r50 OooO0o0;
        public boolean OooO0oO;

        public OooO00o() {
        }

        public final void OooO00o(boolean z) throws IOException {
            long min;
            boolean z2;
            synchronized (w70.this) {
                w70.this.OooOO0.enter();
                while (w70.this.OooO0O0 <= 0 && !this.OooO0oO && !this.OooO0o && w70.this.OooOO0O == null) {
                    w70.this.OooOOo0();
                }
                w70.this.OooOO0.OooO00o();
                w70.this.OooO0OO();
                min = Math.min(w70.this.OooO0O0, this.OooO0Oo.size());
                w70.this.OooO0O0 -= min;
            }
            w70.this.OooOO0.enter();
            if (z) {
                try {
                    if (min == this.OooO0Oo.size()) {
                        z2 = true;
                        w70.this.OooO0Oo.Oooo0(w70.this.OooO0OO, z2, this.OooO0Oo, min);
                        w70.this.OooOO0.OooO00o();
                    }
                } catch (Throwable th) {
                    w70.this.OooOO0.OooO00o();
                    throw th;
                }
            }
            z2 = false;
            w70.this.OooO0Oo.Oooo0(w70.this.OooO0OO, z2, this.OooO0Oo, min);
            w70.this.OooOO0.OooO00o();
        }

        @Override // okio.Sink, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            synchronized (w70.this) {
                if (!this.OooO0o) {
                    if (!w70.this.OooO0oo.OooO0oO) {
                        boolean z = this.OooO0Oo.size() > 0;
                        if (this.OooO0o0 != null) {
                            while (this.OooO0Oo.size() > 0) {
                                OooO00o(false);
                            }
                            w70 w70Var = w70.this;
                            w70Var.OooO0Oo.Oooo0O0(w70Var.OooO0OO, true, j60.Oooo0(this.OooO0o0));
                        } else if (z) {
                            while (this.OooO0Oo.size() > 0) {
                                OooO00o(true);
                            }
                        } else {
                            w70 w70Var2 = w70.this;
                            w70Var2.OooO0Oo.Oooo0(w70Var2.OooO0OO, true, null, 0L);
                        }
                    }
                    synchronized (w70.this) {
                        this.OooO0o = true;
                    }
                    w70.this.OooO0Oo.flush();
                    w70.this.OooO0O0();
                }
            }
        }

        @Override // okio.Sink, java.io.Flushable
        public void flush() throws IOException {
            synchronized (w70.this) {
                w70.this.OooO0OO();
            }
            while (this.OooO0Oo.size() > 0) {
                OooO00o(false);
                w70.this.OooO0Oo.flush();
            }
        }

        @Override // okio.Sink
        public Timeout timeout() {
            return w70.this.OooOO0;
        }

        @Override // okio.Sink
        public void write(Buffer buffer, long j) throws IOException {
            this.OooO0Oo.write(buffer, j);
            while (this.OooO0Oo.size() >= IjkMediaMeta.AV_CH_TOP_FRONT_RIGHT) {
                OooO00o(false);
            }
        }
    }

    /* loaded from: classes6.dex */
    public final class OooO0O0 implements Source {
        public boolean OooO;
        public final long OooO0o;
        public r50 OooO0oO;
        public boolean OooO0oo;
        public final Buffer OooO0Oo = new Buffer();
        public final Buffer OooO0o0 = new Buffer();

        public OooO0O0(long j) {
            this.OooO0o = j;
        }

        public void OooO0O0(BufferedSource bufferedSource, long j) throws IOException {
            boolean z;
            boolean z2;
            boolean z3;
            long j2;
            while (j > 0) {
                synchronized (w70.this) {
                    z = this.OooO;
                    z2 = true;
                    z3 = this.OooO0o0.size() + j > this.OooO0o;
                }
                if (z3) {
                    bufferedSource.skip(j);
                    w70.this.OooO0o(p70.FLOW_CONTROL_ERROR);
                    return;
                } else if (z) {
                    bufferedSource.skip(j);
                    return;
                } else {
                    long read = bufferedSource.read(this.OooO0Oo, j);
                    if (read != -1) {
                        j -= read;
                        synchronized (w70.this) {
                            if (this.OooO0oo) {
                                j2 = this.OooO0Oo.size();
                                this.OooO0Oo.clear();
                            } else {
                                if (this.OooO0o0.size() != 0) {
                                    z2 = false;
                                }
                                this.OooO0o0.writeAll(this.OooO0Oo);
                                if (z2) {
                                    w70.this.notifyAll();
                                }
                                j2 = 0;
                            }
                        }
                        if (j2 > 0) {
                            OooO0OO(j2);
                        }
                    } else {
                        throw new EOFException();
                    }
                }
            }
        }

        public final void OooO0OO(long j) {
            w70.this.OooO0Oo.Oooo00o(j);
        }

        @Override // okio.Source, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            long size;
            synchronized (w70.this) {
                this.OooO0oo = true;
                size = this.OooO0o0.size();
                this.OooO0o0.clear();
                w70.this.notifyAll();
            }
            if (size > 0) {
                OooO0OO(size);
            }
            w70.this.OooO0O0();
        }

        /* JADX WARN: Removed duplicated region for block: B:34:0x009f  */
        /* JADX WARN: Removed duplicated region for block: B:36:0x00a3  */
        @Override // okio.Source
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public long read(okio.Buffer r11, long r12) throws java.io.IOException {
            /*
                Method dump skipped, instructions count: 210
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.util.w70.OooO0O0.read(okio.Buffer, long):long");
        }

        @Override // okio.Source
        public Timeout timeout() {
            return w70.this.OooO;
        }
    }

    /* loaded from: classes6.dex */
    public class OooO0OO extends AsyncTimeout {
        public OooO0OO() {
        }

        public void OooO00o() throws IOException {
            if (exit()) {
                throw newTimeoutException(null);
            }
        }

        @Override // okio.AsyncTimeout
        public IOException newTimeoutException(IOException iOException) {
            SocketTimeoutException socketTimeoutException = new SocketTimeoutException("timeout");
            if (iOException != null) {
                socketTimeoutException.initCause(iOException);
            }
            return socketTimeoutException;
        }

        @Override // okio.AsyncTimeout
        public void timedOut() {
            w70.this.OooO0o(p70.CANCEL);
            w70.this.OooO0Oo.OooOooO();
        }
    }

    public w70(int i, t70 t70Var, boolean z, boolean z2, @Nullable r50 r50Var) {
        if (t70Var != null) {
            this.OooO0OO = i;
            this.OooO0Oo = t70Var;
            this.OooO0O0 = t70Var.OooOo0o.OooO0Oo();
            this.OooO0oO = new OooO0O0(t70Var.OooOo0O.OooO0Oo());
            OooO00o oooO00o = new OooO00o();
            this.OooO0oo = oooO00o;
            this.OooO0oO.OooO = z2;
            oooO00o.OooO0oO = z;
            if (r50Var != null) {
                this.OooO0o0.add(r50Var);
            }
            if (OooOO0() && r50Var != null) {
                throw new IllegalStateException("locally-initiated streams shouldn't have headers yet");
            } else if (!OooOO0() && r50Var == null) {
                throw new IllegalStateException("remotely-initiated streams should have headers");
            }
        } else {
            throw new NullPointerException("connection == null");
        }
    }

    public Source OooO() {
        return this.OooO0oO;
    }

    public void OooO00o(long j) {
        this.OooO0O0 += j;
        if (j > 0) {
            notifyAll();
        }
    }

    public void OooO0O0() throws IOException {
        boolean z;
        boolean OooOO0O;
        synchronized (this) {
            z = !this.OooO0oO.OooO && this.OooO0oO.OooO0oo && (this.OooO0oo.OooO0oO || this.OooO0oo.OooO0o);
            OooOO0O = OooOO0O();
        }
        if (z) {
            OooO0Oo(p70.CANCEL, null);
        } else if (!OooOO0O) {
            this.OooO0Oo.OooOoo(this.OooO0OO);
        }
    }

    public void OooO0OO() throws IOException {
        OooO00o oooO00o = this.OooO0oo;
        if (oooO00o.OooO0o) {
            throw new IOException("stream closed");
        } else if (oooO00o.OooO0oO) {
            throw new IOException("stream finished");
        } else if (this.OooOO0O != null) {
            IOException iOException = this.OooOO0o;
            if (iOException == null) {
                throw new b80(this.OooOO0O);
            }
        }
    }

    public void OooO0Oo(p70 p70Var, @Nullable IOException iOException) throws IOException {
        if (OooO0o0(p70Var, iOException)) {
            this.OooO0Oo.Oooo0o0(this.OooO0OO, p70Var);
        }
    }

    public void OooO0o(p70 p70Var) {
        if (OooO0o0(p70Var, null)) {
            this.OooO0Oo.Oooo0o(this.OooO0OO, p70Var);
        }
    }

    public final boolean OooO0o0(p70 p70Var, @Nullable IOException iOException) {
        synchronized (this) {
            if (this.OooOO0O != null) {
                return false;
            }
            if (this.OooO0oO.OooO && this.OooO0oo.OooO0oO) {
                return false;
            }
            this.OooOO0O = p70Var;
            this.OooOO0o = iOException;
            notifyAll();
            this.OooO0Oo.OooOoo(this.OooO0OO);
            return true;
        }
    }

    public int OooO0oO() {
        return this.OooO0OO;
    }

    public Sink OooO0oo() {
        synchronized (this) {
            if (!this.OooO0o && !OooOO0()) {
                throw new IllegalStateException("reply before requesting the sink");
            }
        }
        return this.OooO0oo;
    }

    public boolean OooOO0() {
        return this.OooO0Oo.OooO0Oo == ((this.OooO0OO & 1) == 1);
    }

    public synchronized boolean OooOO0O() {
        if (this.OooOO0O != null) {
            return false;
        }
        if ((this.OooO0oO.OooO || this.OooO0oO.OooO0oo) && (this.OooO0oo.OooO0oO || this.OooO0oo.OooO0o)) {
            if (this.OooO0o) {
                return false;
            }
        }
        return true;
    }

    public Timeout OooOO0o() {
        return this.OooO;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0018 A[Catch: all -> 0x002e, TryCatch #0 {, blocks: (B:3:0x0001, B:7:0x0009, B:8:0x000f, B:10:0x0018, B:11:0x001c, B:12:0x0023), top: B:19:0x0001 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void OooOOO(com.google.android.exoplayer2.util.r50 r3, boolean r4) {
        /*
            r2 = this;
            monitor-enter(r2)
            boolean r0 = r2.OooO0o     // Catch: java.lang.Throwable -> L2e
            r1 = 1
            if (r0 == 0) goto Lf
            if (r4 != 0) goto L9
            goto Lf
        L9:
            com.google.android.exoplayer2.util.w70$OooO0O0 r0 = r2.OooO0oO     // Catch: java.lang.Throwable -> L2e
            com.google.android.exoplayer2.util.w70.OooO0O0.OooO00o(r0, r3)     // Catch: java.lang.Throwable -> L2e
            goto L16
        Lf:
            r2.OooO0o = r1     // Catch: java.lang.Throwable -> L2e
            java.util.Deque<com.google.android.exoplayer2.util.r50> r0 = r2.OooO0o0     // Catch: java.lang.Throwable -> L2e
            r0.add(r3)     // Catch: java.lang.Throwable -> L2e
        L16:
            if (r4 == 0) goto L1c
            com.google.android.exoplayer2.util.w70$OooO0O0 r3 = r2.OooO0oO     // Catch: java.lang.Throwable -> L2e
            r3.OooO = r1     // Catch: java.lang.Throwable -> L2e
        L1c:
            boolean r3 = r2.OooOO0O()     // Catch: java.lang.Throwable -> L2e
            r2.notifyAll()     // Catch: java.lang.Throwable -> L2e
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L2e
            if (r3 != 0) goto L2d
            com.google.android.exoplayer2.util.t70 r3 = r2.OooO0Oo
            int r4 = r2.OooO0OO
            r3.OooOoo(r4)
        L2d:
            return
        L2e:
            r3 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L2e
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.util.w70.OooOOO(com.google.android.exoplayer2.util.r50, boolean):void");
    }

    public void OooOOO0(BufferedSource bufferedSource, int i) throws IOException {
        this.OooO0oO.OooO0O0(bufferedSource, i);
    }

    public synchronized void OooOOOO(p70 p70Var) {
        if (this.OooOO0O == null) {
            this.OooOO0O = p70Var;
            notifyAll();
        }
    }

    public synchronized r50 OooOOOo() throws IOException {
        this.OooO.enter();
        while (this.OooO0o0.isEmpty() && this.OooOO0O == null) {
            OooOOo0();
        }
        this.OooO.OooO00o();
        if (!this.OooO0o0.isEmpty()) {
        } else if (this.OooOO0o != null) {
            throw this.OooOO0o;
        } else {
            throw new b80(this.OooOO0O);
        }
        return this.OooO0o0.removeFirst();
    }

    public Timeout OooOOo() {
        return this.OooOO0;
    }

    public void OooOOo0() throws InterruptedIOException {
        try {
            wait();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            throw new InterruptedIOException();
        }
    }
}
