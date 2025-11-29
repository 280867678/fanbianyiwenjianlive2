package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.util.b60;
import com.google.android.exoplayer2.util.r50;
import java.io.EOFException;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.concurrent.TimeUnit;
import okio.Buffer;
import okio.BufferedSink;
import okio.BufferedSource;
import okio.ForwardingTimeout;
import okio.Sink;
import okio.Source;
import okio.Timeout;

/* loaded from: classes6.dex */
public final class n70 implements e70 {
    public final w50 OooO00o;
    public final w60 OooO0O0;
    public final BufferedSource OooO0OO;
    public final BufferedSink OooO0Oo;
    public r50 OooO0oO;
    public int OooO0o0 = 0;
    public long OooO0o = 262144;

    /* loaded from: classes6.dex */
    public class OooO extends OooO0O0 {
        public long OooO0oO;

        public OooO(long j) {
            super();
            this.OooO0oO = j;
            if (j == 0) {
                OooO00o();
            }
        }

        @Override // okio.Source, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (!this.OooO0o0) {
                if (this.OooO0oO != 0 && !j60.OooOOOO(this, 100, TimeUnit.MILLISECONDS)) {
                    n70.this.OooO0O0.OooOOo0();
                    OooO00o();
                }
                this.OooO0o0 = true;
            }
        }

        @Override // com.google.android.exoplayer2.util.n70.OooO0O0, okio.Source
        public long read(Buffer buffer, long j) throws IOException {
            if (j < 0) {
                throw new IllegalArgumentException("byteCount < 0: " + j);
            } else if (!this.OooO0o0) {
                long j2 = this.OooO0oO;
                if (j2 == 0) {
                    return -1L;
                }
                long read = super.read(buffer, Math.min(j2, j));
                if (read != -1) {
                    long j3 = this.OooO0oO - read;
                    this.OooO0oO = j3;
                    if (j3 == 0) {
                        OooO00o();
                    }
                    return read;
                }
                n70.this.OooO0O0.OooOOo0();
                ProtocolException protocolException = new ProtocolException("unexpected end of stream");
                OooO00o();
                throw protocolException;
            } else {
                throw new IllegalStateException("closed");
            }
        }
    }

    /* loaded from: classes6.dex */
    public abstract class OooO0O0 implements Source {
        public final ForwardingTimeout OooO0Oo;
        public boolean OooO0o0;

        public OooO0O0() {
            this.OooO0Oo = new ForwardingTimeout(n70.this.OooO0OO.timeout());
        }

        public final void OooO00o() {
            if (n70.this.OooO0o0 != 6) {
                if (n70.this.OooO0o0 == 5) {
                    n70.this.OooOOoo(this.OooO0Oo);
                    n70.this.OooO0o0 = 6;
                    return;
                }
                throw new IllegalStateException("state: " + n70.this.OooO0o0);
            }
        }

        @Override // okio.Source
        public long read(Buffer buffer, long j) throws IOException {
            try {
                return n70.this.OooO0OO.read(buffer, j);
            } catch (IOException e) {
                n70.this.OooO0O0.OooOOo0();
                OooO00o();
                throw e;
            }
        }

        @Override // okio.Source
        public Timeout timeout() {
            return this.OooO0Oo;
        }
    }

    /* loaded from: classes6.dex */
    public final class OooO0OO implements Sink {
        public final ForwardingTimeout OooO0Oo;
        public boolean OooO0o0;

        public OooO0OO() {
            this.OooO0Oo = new ForwardingTimeout(n70.this.OooO0Oo.timeout());
        }

        @Override // okio.Sink, java.io.Closeable, java.lang.AutoCloseable
        public synchronized void close() throws IOException {
            if (!this.OooO0o0) {
                this.OooO0o0 = true;
                n70.this.OooO0Oo.writeUtf8("0\r\n\r\n");
                n70.this.OooOOoo(this.OooO0Oo);
                n70.this.OooO0o0 = 3;
            }
        }

        @Override // okio.Sink, java.io.Flushable
        public synchronized void flush() throws IOException {
            if (!this.OooO0o0) {
                n70.this.OooO0Oo.flush();
            }
        }

        @Override // okio.Sink
        public Timeout timeout() {
            return this.OooO0Oo;
        }

        @Override // okio.Sink
        public void write(Buffer buffer, long j) throws IOException {
            if (this.OooO0o0) {
                throw new IllegalStateException("closed");
            } else if (j != 0) {
                n70.this.OooO0Oo.writeHexadecimalUnsignedLong(j);
                n70.this.OooO0Oo.writeUtf8("\r\n");
                n70.this.OooO0Oo.write(buffer, j);
                n70.this.OooO0Oo.writeUtf8("\r\n");
            }
        }
    }

    /* loaded from: classes6.dex */
    public class OooO0o extends OooO0O0 {
        public final s50 OooO0oO;
        public long OooO0oo = -1;
        public boolean OooO = true;

        public OooO0o(s50 s50Var) {
            super();
            this.OooO0oO = s50Var;
        }

        public final void OooO0O0() throws IOException {
            if (this.OooO0oo != -1) {
                n70.this.OooO0OO.readUtf8LineStrict();
            }
            try {
                this.OooO0oo = n70.this.OooO0OO.readHexadecimalUnsignedLong();
                String trim = n70.this.OooO0OO.readUtf8LineStrict().trim();
                if (this.OooO0oo < 0 || (!trim.isEmpty() && !trim.startsWith(";"))) {
                    throw new ProtocolException("expected chunk size and optional extensions but was \"" + this.OooO0oo + trim + "\"");
                } else if (this.OooO0oo == 0) {
                    this.OooO = false;
                    n70 n70Var = n70.this;
                    n70Var.OooO0oO = n70Var.OooOoO();
                    g70.OooO0oO(n70.this.OooO00o.OooOOO0(), this.OooO0oO, n70.this.OooO0oO);
                    OooO00o();
                }
            } catch (NumberFormatException e) {
                throw new ProtocolException(e.getMessage());
            }
        }

        @Override // okio.Source, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (!this.OooO0o0) {
                if (this.OooO && !j60.OooOOOO(this, 100, TimeUnit.MILLISECONDS)) {
                    n70.this.OooO0O0.OooOOo0();
                    OooO00o();
                }
                this.OooO0o0 = true;
            }
        }

        @Override // com.google.android.exoplayer2.util.n70.OooO0O0, okio.Source
        public long read(Buffer buffer, long j) throws IOException {
            if (j < 0) {
                throw new IllegalArgumentException("byteCount < 0: " + j);
            } else if (this.OooO0o0) {
                throw new IllegalStateException("closed");
            } else if (!this.OooO) {
                return -1L;
            } else {
                long j2 = this.OooO0oo;
                if (j2 == 0 || j2 == -1) {
                    OooO0O0();
                    if (!this.OooO) {
                        return -1L;
                    }
                }
                long read = super.read(buffer, Math.min(j, this.OooO0oo));
                if (read != -1) {
                    this.OooO0oo -= read;
                    return read;
                }
                n70.this.OooO0O0.OooOOo0();
                ProtocolException protocolException = new ProtocolException("unexpected end of stream");
                OooO00o();
                throw protocolException;
            }
        }
    }

    /* loaded from: classes6.dex */
    public final class OooOO0 implements Sink {
        public final ForwardingTimeout OooO0Oo;
        public boolean OooO0o0;

        public OooOO0() {
            this.OooO0Oo = new ForwardingTimeout(n70.this.OooO0Oo.timeout());
        }

        @Override // okio.Sink, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (!this.OooO0o0) {
                this.OooO0o0 = true;
                n70.this.OooOOoo(this.OooO0Oo);
                n70.this.OooO0o0 = 3;
            }
        }

        @Override // okio.Sink, java.io.Flushable
        public void flush() throws IOException {
            if (!this.OooO0o0) {
                n70.this.OooO0Oo.flush();
            }
        }

        @Override // okio.Sink
        public Timeout timeout() {
            return this.OooO0Oo;
        }

        @Override // okio.Sink
        public void write(Buffer buffer, long j) throws IOException {
            if (!this.OooO0o0) {
                j60.OooO0o0(buffer.size(), 0L, j);
                n70.this.OooO0Oo.write(buffer, j);
                return;
            }
            throw new IllegalStateException("closed");
        }
    }

    /* loaded from: classes6.dex */
    public class OooOO0O extends OooO0O0 {
        public boolean OooO0oO;

        public OooOO0O(n70 n70Var) {
            super();
        }

        @Override // okio.Source, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (!this.OooO0o0) {
                if (!this.OooO0oO) {
                    OooO00o();
                }
                this.OooO0o0 = true;
            }
        }

        @Override // com.google.android.exoplayer2.util.n70.OooO0O0, okio.Source
        public long read(Buffer buffer, long j) throws IOException {
            if (j < 0) {
                throw new IllegalArgumentException("byteCount < 0: " + j);
            } else if (this.OooO0o0) {
                throw new IllegalStateException("closed");
            } else if (this.OooO0oO) {
                return -1L;
            } else {
                long read = super.read(buffer, j);
                if (read != -1) {
                    return read;
                }
                this.OooO0oO = true;
                OooO00o();
                return -1L;
            }
        }
    }

    public n70(w50 w50Var, w60 w60Var, BufferedSource bufferedSource, BufferedSink bufferedSink) {
        this.OooO00o = w50Var;
        this.OooO0O0 = w60Var;
        this.OooO0OO = bufferedSource;
        this.OooO0Oo = bufferedSink;
    }

    @Override // com.google.android.exoplayer2.util.e70
    public void OooO00o() throws IOException {
        this.OooO0Oo.flush();
    }

    @Override // com.google.android.exoplayer2.util.e70
    public w60 OooO0O0() {
        return this.OooO0O0;
    }

    @Override // com.google.android.exoplayer2.util.e70
    public void OooO0OO(z50 z50Var) throws IOException {
        OooOoo0(z50Var.OooO0o0(), k70.OooO00o(z50Var, this.OooO0O0.OooOOo().OooO0O0().type()));
    }

    @Override // com.google.android.exoplayer2.util.e70
    public Source OooO0Oo(b60 b60Var) {
        if (!g70.OooO0OO(b60Var)) {
            return OooOo0O(0L);
        }
        if ("chunked".equalsIgnoreCase(b60Var.OooO0o0("Transfer-Encoding"))) {
            return OooOo0(b60Var.OooOOo().OooOO0());
        }
        long OooO0O02 = g70.OooO0O0(b60Var);
        if (OooO0O02 != -1) {
            return OooOo0O(OooO0O02);
        }
        return OooOo();
    }

    @Override // com.google.android.exoplayer2.util.e70
    public void OooO0o() throws IOException {
        this.OooO0Oo.flush();
    }

    @Override // com.google.android.exoplayer2.util.e70
    public b60.OooO00o OooO0o0(boolean z) throws IOException {
        int i = this.OooO0o0;
        if (i == 1 || i == 3) {
            try {
                m70 OooO00o2 = m70.OooO00o(OooOoO0());
                b60.OooO00o oooO00o = new b60.OooO00o();
                oooO00o.OooOOOO(OooO00o2.OooO00o);
                oooO00o.OooO0oO(OooO00o2.OooO0O0);
                oooO00o.OooOO0o(OooO00o2.OooO0OO);
                oooO00o.OooOO0(OooOoO());
                if (z && OooO00o2.OooO0O0 == 100) {
                    return null;
                }
                if (OooO00o2.OooO0O0 == 100) {
                    this.OooO0o0 = 3;
                    return oooO00o;
                }
                this.OooO0o0 = 4;
                return oooO00o;
            } catch (EOFException e) {
                w60 w60Var = this.OooO0O0;
                String OooOoo0 = w60Var != null ? w60Var.OooOOo().OooO00o().OooOO0o().OooOoo0() : "unknown";
                throw new IOException("unexpected end of stream on " + OooOoo0, e);
            }
        } else {
            throw new IllegalStateException("state: " + this.OooO0o0);
        }
    }

    @Override // com.google.android.exoplayer2.util.e70
    public long OooO0oO(b60 b60Var) {
        if (!g70.OooO0OO(b60Var)) {
            return 0L;
        }
        if ("chunked".equalsIgnoreCase(b60Var.OooO0o0("Transfer-Encoding"))) {
            return -1L;
        }
        return g70.OooO0O0(b60Var);
    }

    @Override // com.google.android.exoplayer2.util.e70
    public Sink OooO0oo(z50 z50Var, long j) throws IOException {
        if (z50Var.OooO00o() != null && z50Var.OooO00o().OooO0oO()) {
            throw new ProtocolException("Duplex connections are not supported for HTTP/1");
        } else if ("chunked".equalsIgnoreCase(z50Var.OooO0OO("Transfer-Encoding"))) {
            return OooOo00();
        } else {
            if (j != -1) {
                return OooOo0o();
            }
            throw new IllegalStateException("Cannot stream a request body without chunked encoding or a known content length!");
        }
    }

    public final void OooOOoo(ForwardingTimeout forwardingTimeout) {
        Timeout delegate = forwardingTimeout.delegate();
        forwardingTimeout.setDelegate(Timeout.NONE);
        delegate.clearDeadline();
        delegate.clearTimeout();
    }

    public final Source OooOo() {
        if (this.OooO0o0 == 4) {
            this.OooO0o0 = 5;
            this.OooO0O0.OooOOo0();
            return new OooOO0O();
        }
        throw new IllegalStateException("state: " + this.OooO0o0);
    }

    public final Source OooOo0(s50 s50Var) {
        if (this.OooO0o0 == 4) {
            this.OooO0o0 = 5;
            return new OooO0o(s50Var);
        }
        throw new IllegalStateException("state: " + this.OooO0o0);
    }

    public final Sink OooOo00() {
        if (this.OooO0o0 == 1) {
            this.OooO0o0 = 2;
            return new OooO0OO();
        }
        throw new IllegalStateException("state: " + this.OooO0o0);
    }

    public final Source OooOo0O(long j) {
        if (this.OooO0o0 == 4) {
            this.OooO0o0 = 5;
            return new OooO(j);
        }
        throw new IllegalStateException("state: " + this.OooO0o0);
    }

    public final Sink OooOo0o() {
        if (this.OooO0o0 == 1) {
            this.OooO0o0 = 2;
            return new OooOO0();
        }
        throw new IllegalStateException("state: " + this.OooO0o0);
    }

    public final r50 OooOoO() throws IOException {
        r50.OooO00o oooO00o = new r50.OooO00o();
        while (true) {
            String OooOoO0 = OooOoO0();
            if (OooOoO0.length() == 0) {
                return oooO00o.OooO0Oo();
            }
            h60.OooO00o.OooO00o(oooO00o, OooOoO0);
        }
    }

    public final String OooOoO0() throws IOException {
        String readUtf8LineStrict = this.OooO0OO.readUtf8LineStrict(this.OooO0o);
        this.OooO0o -= readUtf8LineStrict.length();
        return readUtf8LineStrict;
    }

    public void OooOoOO(b60 b60Var) throws IOException {
        long OooO0O02 = g70.OooO0O0(b60Var);
        if (OooO0O02 != -1) {
            Source OooOo0O = OooOo0O(OooO0O02);
            j60.OooOooo(OooOo0O, Integer.MAX_VALUE, TimeUnit.MILLISECONDS);
            OooOo0O.close();
        }
    }

    public void OooOoo0(r50 r50Var, String str) throws IOException {
        if (this.OooO0o0 == 0) {
            this.OooO0Oo.writeUtf8(str).writeUtf8("\r\n");
            int OooO0oo = r50Var.OooO0oo();
            for (int i = 0; i < OooO0oo; i++) {
                this.OooO0Oo.writeUtf8(r50Var.OooO0o0(i)).writeUtf8(": ").writeUtf8(r50Var.OooO(i)).writeUtf8("\r\n");
            }
            this.OooO0Oo.writeUtf8("\r\n");
            this.OooO0o0 = 1;
            return;
        }
        throw new IllegalStateException("state: " + this.OooO0o0);
    }

    @Override // com.google.android.exoplayer2.util.e70
    public void cancel() {
        w60 w60Var = this.OooO0O0;
        if (w60Var != null) {
            w60Var.OooO0Oo();
        }
    }
}
