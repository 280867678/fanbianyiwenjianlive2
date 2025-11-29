package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.util.b60;
import java.io.IOException;
import java.net.ProtocolException;
import javax.annotation.Nullable;
import okio.Buffer;
import okio.ForwardingSink;
import okio.ForwardingSource;
import okio.Okio;
import okio.Sink;
import okio.Source;

/* loaded from: classes5.dex */
public final class u60 {
    public final b70 OooO00o;
    public final c50 OooO0O0;
    public final o50 OooO0OO;
    public final v60 OooO0Oo;
    public boolean OooO0o;
    public final e70 OooO0o0;

    /* loaded from: classes5.dex */
    public final class OooO00o extends ForwardingSink {
        public boolean OooO0Oo;
        public long OooO0o;
        public long OooO0o0;
        public boolean OooO0oO;

        public OooO00o(Sink sink, long j) {
            super(sink);
            this.OooO0o0 = j;
        }

        @Nullable
        public final IOException OooO00o(@Nullable IOException iOException) {
            if (this.OooO0Oo) {
                return iOException;
            }
            this.OooO0Oo = true;
            return u60.this.OooO00o(this.OooO0o, false, true, iOException);
        }

        @Override // okio.ForwardingSink, okio.Sink, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (!this.OooO0oO) {
                this.OooO0oO = true;
                long j = this.OooO0o0;
                if (j == -1 || this.OooO0o == j) {
                    try {
                        super.close();
                        OooO00o(null);
                    } catch (IOException e) {
                        throw OooO00o(e);
                    }
                } else {
                    throw new ProtocolException("unexpected end of stream");
                }
            }
        }

        @Override // okio.ForwardingSink, okio.Sink, java.io.Flushable
        public void flush() throws IOException {
            try {
                super.flush();
            } catch (IOException e) {
                throw OooO00o(e);
            }
        }

        @Override // okio.ForwardingSink, okio.Sink
        public void write(Buffer buffer, long j) throws IOException {
            if (!this.OooO0oO) {
                long j2 = this.OooO0o0;
                if (j2 == -1 || this.OooO0o + j <= j2) {
                    try {
                        super.write(buffer, j);
                        this.OooO0o += j;
                    } catch (IOException e) {
                        throw OooO00o(e);
                    }
                } else {
                    throw new ProtocolException("expected " + this.OooO0o0 + " bytes but received " + (this.OooO0o + j));
                }
            } else {
                throw new IllegalStateException("closed");
            }
        }
    }

    /* loaded from: classes5.dex */
    public final class OooO0O0 extends ForwardingSource {
        public final long OooO0Oo;
        public boolean OooO0o;
        public long OooO0o0;
        public boolean OooO0oO;

        public OooO0O0(Source source, long j) {
            super(source);
            this.OooO0Oo = j;
            if (j == 0) {
                OooO00o(null);
            }
        }

        @Nullable
        public IOException OooO00o(@Nullable IOException iOException) {
            if (this.OooO0o) {
                return iOException;
            }
            this.OooO0o = true;
            return u60.this.OooO00o(this.OooO0o0, true, false, iOException);
        }

        @Override // okio.ForwardingSource, okio.Source, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (!this.OooO0oO) {
                this.OooO0oO = true;
                try {
                    super.close();
                    OooO00o(null);
                } catch (IOException e) {
                    throw OooO00o(e);
                }
            }
        }

        @Override // okio.ForwardingSource, okio.Source
        public long read(Buffer buffer, long j) throws IOException {
            if (!this.OooO0oO) {
                try {
                    long read = delegate().read(buffer, j);
                    if (read == -1) {
                        OooO00o(null);
                        return -1L;
                    }
                    long j2 = this.OooO0o0 + read;
                    if (this.OooO0Oo != -1 && j2 > this.OooO0Oo) {
                        throw new ProtocolException("expected " + this.OooO0Oo + " bytes but received " + j2);
                    }
                    this.OooO0o0 = j2;
                    if (j2 == this.OooO0Oo) {
                        OooO00o(null);
                    }
                    return read;
                } catch (IOException e) {
                    throw OooO00o(e);
                }
            } else {
                throw new IllegalStateException("closed");
            }
        }
    }

    public u60(b70 b70Var, c50 c50Var, o50 o50Var, v60 v60Var, e70 e70Var) {
        this.OooO00o = b70Var;
        this.OooO0O0 = c50Var;
        this.OooO0OO = o50Var;
        this.OooO0Oo = v60Var;
        this.OooO0o0 = e70Var;
    }

    public void OooO() {
        this.OooO0o0.OooO0O0().OooOOo0();
    }

    @Nullable
    public IOException OooO00o(long j, boolean z, boolean z2, @Nullable IOException iOException) {
        if (iOException != null) {
            OooOOOO(iOException);
        }
        if (z2) {
            if (iOException != null) {
                this.OooO0OO.OooOOOO(this.OooO0O0, iOException);
            } else {
                this.OooO0OO.OooOOO0(this.OooO0O0, j);
            }
        }
        if (z) {
            if (iOException != null) {
                this.OooO0OO.OooOo00(this.OooO0O0, iOException);
            } else {
                this.OooO0OO.OooOOo(this.OooO0O0, j);
            }
        }
        return this.OooO00o.OooO0oO(this, z2, z, iOException);
    }

    public void OooO0O0() {
        this.OooO0o0.cancel();
    }

    public w60 OooO0OO() {
        return this.OooO0o0.OooO0O0();
    }

    public Sink OooO0Oo(z50 z50Var, boolean z) throws IOException {
        this.OooO0o = z;
        long OooO00o2 = z50Var.OooO00o().OooO00o();
        this.OooO0OO.OooOOO(this.OooO0O0);
        return new OooO00o(this.OooO0o0.OooO0oo(z50Var, OooO00o2), OooO00o2);
    }

    public void OooO0o() throws IOException {
        try {
            this.OooO0o0.OooO00o();
        } catch (IOException e) {
            this.OooO0OO.OooOOOO(this.OooO0O0, e);
            OooOOOO(e);
            throw e;
        }
    }

    public void OooO0o0() {
        this.OooO0o0.cancel();
        this.OooO00o.OooO0oO(this, true, true, null);
    }

    public void OooO0oO() throws IOException {
        try {
            this.OooO0o0.OooO0o();
        } catch (IOException e) {
            this.OooO0OO.OooOOOO(this.OooO0O0, e);
            OooOOOO(e);
            throw e;
        }
    }

    public boolean OooO0oo() {
        return this.OooO0o;
    }

    public void OooOO0() {
        this.OooO00o.OooO0oO(this, true, false, null);
    }

    public c60 OooOO0O(b60 b60Var) throws IOException {
        try {
            this.OooO0OO.OooOOoo(this.OooO0O0);
            String OooO0o0 = b60Var.OooO0o0("Content-Type");
            long OooO0oO = this.OooO0o0.OooO0oO(b60Var);
            return new j70(OooO0o0, OooO0oO, Okio.buffer(new OooO0O0(this.OooO0o0.OooO0Oo(b60Var), OooO0oO)));
        } catch (IOException e) {
            this.OooO0OO.OooOo00(this.OooO0O0, e);
            OooOOOO(e);
            throw e;
        }
    }

    @Nullable
    public b60.OooO00o OooOO0o(boolean z) throws IOException {
        try {
            b60.OooO00o OooO0o0 = this.OooO0o0.OooO0o0(z);
            if (OooO0o0 != null) {
                h60.OooO00o.OooO0oO(OooO0o0, this);
            }
            return OooO0o0;
        } catch (IOException e) {
            this.OooO0OO.OooOo00(this.OooO0O0, e);
            OooOOOO(e);
            throw e;
        }
    }

    public void OooOOO() {
        this.OooO0OO.OooOo0O(this.OooO0O0);
    }

    public void OooOOO0(b60 b60Var) {
        this.OooO0OO.OooOo0(this.OooO0O0, b60Var);
    }

    public void OooOOOO(IOException iOException) {
        this.OooO0Oo.OooO0oo();
        this.OooO0o0.OooO0O0().OooOo0o(iOException);
    }

    public void OooOOOo(z50 z50Var) throws IOException {
        try {
            this.OooO0OO.OooOOo0(this.OooO0O0);
            this.OooO0o0.OooO0OO(z50Var);
            this.OooO0OO.OooOOOo(this.OooO0O0, z50Var);
        } catch (IOException e) {
            this.OooO0OO.OooOOOO(this.OooO0O0, e);
            OooOOOO(e);
            throw e;
        }
    }
}
