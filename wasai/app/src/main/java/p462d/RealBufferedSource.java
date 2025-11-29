package p462d;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import org.apache.mina.proxy.handlers.socks.SocksProxyConstants;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: d.n */
/* loaded from: classes2.dex */
public final class RealBufferedSource implements BufferedSource {

    /* renamed from: a */
    public final Buffer f26254a = new Buffer();

    /* renamed from: b */
    public final Source f26255b;

    /* renamed from: c */
    boolean f26256c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RealBufferedSource(Source sVar) {
        if (sVar != null) {
            this.f26255b = sVar;
            return;
        }
        throw new NullPointerException("source == null");
    }

    @Override // p462d.BufferedSource
    /* renamed from: b */
    public Buffer mo224b() {
        return this.f26254a;
    }

    @Override // p462d.Source
    /* renamed from: a */
    public long mo184a(Buffer cVar, long j) throws IOException {
        if (cVar == null) {
            throw new IllegalArgumentException("sink == null");
        } else if (j < 0) {
            throw new IllegalArgumentException("byteCount < 0: " + j);
        } else if (this.f26256c) {
            throw new IllegalStateException("closed");
        } else if (this.f26254a.f26227b == 0 && this.f26255b.mo184a(this.f26254a, 8192L) == -1) {
            return -1L;
        } else {
            return this.f26254a.mo184a(cVar, Math.min(j, this.f26254a.f26227b));
        }
    }

    @Override // p462d.BufferedSource
    /* renamed from: d */
    public boolean mo221d() throws IOException {
        if (!this.f26256c) {
            return this.f26254a.mo221d() && this.f26255b.mo184a(this.f26254a, 8192L) == -1;
        }
        throw new IllegalStateException("closed");
    }

    @Override // p462d.BufferedSource
    /* renamed from: a */
    public void mo230a(long j) throws IOException {
        if (!mo223b(j)) {
            throw new EOFException();
        }
    }

    @Override // p462d.BufferedSource
    /* renamed from: b */
    public boolean mo223b(long j) throws IOException {
        if (j < 0) {
            throw new IllegalArgumentException("byteCount < 0: " + j);
        } else if (!this.f26256c) {
            while (this.f26254a.f26227b < j) {
                if (this.f26255b.mo184a(this.f26254a, 8192L) == -1) {
                    return false;
                }
            }
            return true;
        } else {
            throw new IllegalStateException("closed");
        }
    }

    @Override // p462d.BufferedSource
    /* renamed from: g */
    public byte mo217g() throws IOException {
        mo230a(1L);
        return this.f26254a.mo217g();
    }

    @Override // p462d.BufferedSource
    /* renamed from: d */
    public ByteString mo220d(long j) throws IOException {
        mo230a(j);
        return this.f26254a.mo220d(j);
    }

    @Override // p462d.BufferedSource
    /* renamed from: s */
    public byte[] mo207s() throws IOException {
        this.f26254a.mo246a(this.f26255b);
        return this.f26254a.mo207s();
    }

    @Override // p462d.BufferedSource
    /* renamed from: h */
    public byte[] mo215h(long j) throws IOException {
        mo230a(j);
        return this.f26254a.mo215h(j);
    }

    @Override // p462d.BufferedSource
    /* renamed from: a */
    public void mo225a(byte[] bArr) throws IOException {
        try {
            mo230a(bArr.length);
            this.f26254a.mo225a(bArr);
        } catch (EOFException e) {
            int i = 0;
            while (this.f26254a.f26227b > 0) {
                Buffer cVar = this.f26254a;
                int a = cVar.m303a(bArr, i, (int) cVar.f26227b);
                if (a != -1) {
                    i += a;
                } else {
                    throw new AssertionError();
                }
            }
            throw e;
        }
    }

    @Override // p462d.BufferedSource
    /* renamed from: a */
    public long mo227a(Sink rVar) throws IOException {
        if (rVar != null) {
            long j = 0;
            while (this.f26255b.mo184a(this.f26254a, 8192L) != -1) {
                long f = this.f26254a.m293f();
                if (f > 0) {
                    j += f;
                    rVar.write(this.f26254a, f);
                }
            }
            if (this.f26254a.m312a() <= 0) {
                return j;
            }
            long a = j + this.f26254a.m312a();
            Buffer cVar = this.f26254a;
            rVar.write(cVar, cVar.m312a());
            return a;
        }
        throw new IllegalArgumentException("sink == null");
    }

    @Override // p462d.BufferedSource
    /* renamed from: e */
    public String mo218e(long j) throws IOException {
        mo230a(j);
        return this.f26254a.mo218e(j);
    }

    @Override // p462d.BufferedSource
    /* renamed from: a */
    public String mo226a(Charset charset) throws IOException {
        if (charset != null) {
            this.f26254a.mo246a(this.f26255b);
            return this.f26254a.mo226a(charset);
        }
        throw new IllegalArgumentException("charset == null");
    }

    @Override // p462d.BufferedSource
    /* renamed from: q */
    public String mo208q() throws IOException {
        return m222c(Long.MAX_VALUE);
    }

    /* renamed from: c */
    public String m222c(long j) throws IOException {
        if (j >= 0) {
            long j2 = j == Long.MAX_VALUE ? Long.MAX_VALUE : j + 1;
            long a = m231a((byte) 10, 0L, j2);
            if (a != -1) {
                return this.f26254a.m289g(a);
            }
            if (j2 < Long.MAX_VALUE && mo223b(j2) && this.f26254a.m297c(j2 - 1) == 13 && mo223b(1 + j2) && this.f26254a.m297c(j2) == 10) {
                return this.f26254a.m289g(j2);
            }
            Buffer cVar = new Buffer();
            Buffer cVar2 = this.f26254a;
            cVar2.m307a(cVar, 0L, Math.min(32L, cVar2.m312a()));
            throw new EOFException("\\n not found: limit=" + Math.min(this.f26254a.m312a(), j) + " content=" + cVar.m283o().mo189e() + (char) 8230);
        }
        throw new IllegalArgumentException("limit < 0: " + j);
    }

    @Override // p462d.BufferedSource
    /* renamed from: h */
    public short mo216h() throws IOException {
        mo230a(2L);
        return this.f26254a.mo216h();
    }

    @Override // p462d.BufferedSource
    /* renamed from: k */
    public short mo212k() throws IOException {
        mo230a(2L);
        return this.f26254a.mo212k();
    }

    @Override // p462d.BufferedSource
    /* renamed from: i */
    public int mo214i() throws IOException {
        mo230a(4L);
        return this.f26254a.mo214i();
    }

    @Override // p462d.BufferedSource
    /* renamed from: l */
    public int mo211l() throws IOException {
        mo230a(4L);
        return this.f26254a.mo211l();
    }

    @Override // p462d.BufferedSource
    /* renamed from: m */
    public long mo210m() throws IOException {
        mo230a(8L);
        return this.f26254a.mo210m();
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0032, code lost:
        if (r1 == 0) goto L_0x0035;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0049, code lost:
        throw new java.lang.NumberFormatException(java.lang.String.format("Expected leading [0-9a-fA-F] character but was %#x", java.lang.Byte.valueOf(r3)));
     */
    @Override // p462d.BufferedSource
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public long mo209n() throws java.io.IOException {
        /*
            r6 = this;
            r0 = 1
            r6.mo230a(r0)
            r0 = 0
            r1 = 0
        L_0x0007:
            int r2 = r1 + 1
            long r3 = (long) r2
            boolean r3 = r6.mo223b(r3)
            if (r3 == 0) goto L_0x004a
            d.c r3 = r6.f26254a
            long r4 = (long) r1
            byte r3 = r3.m297c(r4)
            r4 = 48
            if (r3 < r4) goto L_0x001f
            r4 = 57
            if (r3 <= r4) goto L_0x0030
        L_0x001f:
            r4 = 97
            if (r3 < r4) goto L_0x0027
            r4 = 102(0x66, float:1.43E-43)
            if (r3 <= r4) goto L_0x0030
        L_0x0027:
            r4 = 65
            if (r3 < r4) goto L_0x0032
            r4 = 70
            if (r3 <= r4) goto L_0x0030
            goto L_0x0032
        L_0x0030:
            r1 = r2
            goto L_0x0007
        L_0x0032:
            if (r1 == 0) goto L_0x0035
            goto L_0x004a
        L_0x0035:
            java.lang.NumberFormatException r1 = new java.lang.NumberFormatException
            r2 = 1
            java.lang.Object[] r2 = new java.lang.Object[r2]
            java.lang.Byte r3 = java.lang.Byte.valueOf(r3)
            r2[r0] = r3
            java.lang.String r0 = "Expected leading [0-9a-fA-F] character but was %#x"
            java.lang.String r0 = java.lang.String.format(r0, r2)
            r1.<init>(r0)
            throw r1
        L_0x004a:
            d.c r0 = r6.f26254a
            long r0 = r0.mo209n()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p462d.RealBufferedSource.mo209n():long");
    }

    @Override // p462d.BufferedSource
    /* renamed from: i */
    public void mo213i(long j) throws IOException {
        if (!this.f26256c) {
            while (j > 0) {
                if (this.f26254a.f26227b == 0 && this.f26255b.mo184a(this.f26254a, 8192L) == -1) {
                    throw new EOFException();
                }
                long min = Math.min(j, this.f26254a.m312a());
                this.f26254a.mo213i(min);
                j -= min;
            }
            return;
        }
        throw new IllegalStateException("closed");
    }

    @Override // p462d.BufferedSource
    /* renamed from: a */
    public long mo232a(byte b) throws IOException {
        return m231a(b, 0L, Long.MAX_VALUE);
    }

    /* renamed from: a */
    public long m231a(byte b, long j, long j2) throws IOException {
        if (this.f26256c) {
            throw new IllegalStateException("closed");
        } else if (j < 0 || j2 < j) {
            throw new IllegalArgumentException(String.format("fromIndex=%s toIndex=%s", Long.valueOf(j), Long.valueOf(j2)));
        } else {
            while (j < j2) {
                long a = this.f26254a.m311a(b, j, j2);
                if (a != -1) {
                    return a;
                }
                long j3 = this.f26254a.f26227b;
                if (j3 >= j2 || this.f26255b.mo184a(this.f26254a, 8192L) == -1) {
                    return -1L;
                }
                j = Math.max(j, j3);
            }
            return -1L;
        }
    }

    @Override // p462d.BufferedSource
    /* renamed from: a */
    public boolean mo229a(long j, ByteString fVar) throws IOException {
        return m228a(j, fVar, 0, fVar.mo187g());
    }

    /* renamed from: a */
    public boolean m228a(long j, ByteString fVar, int i, int i2) throws IOException {
        if (this.f26256c) {
            throw new IllegalStateException("closed");
        } else if (j < 0 || i < 0 || i2 < 0 || fVar.mo187g() - i < i2) {
            return false;
        } else {
            for (int i3 = 0; i3 < i2; i3++) {
                long j2 = i3 + j;
                if (!(mo223b(1 + j2) && this.f26254a.m297c(j2) == fVar.mo198a(i + i3))) {
                    return false;
                }
            }
            return true;
        }
    }

    @Override // p462d.BufferedSource
    /* renamed from: e */
    public InputStream mo219e() {
        return new InputStream() { // from class: d.n.1
            @Override // java.io.InputStream
            public int read() throws IOException {
                if (RealBufferedSource.this.f26256c) {
                    throw new IOException("closed");
                } else if (RealBufferedSource.this.f26254a.f26227b == 0 && RealBufferedSource.this.f26255b.mo184a(RealBufferedSource.this.f26254a, 8192L) == -1) {
                    return -1;
                } else {
                    return RealBufferedSource.this.f26254a.mo217g() & SocksProxyConstants.NO_ACCEPTABLE_AUTH_METHOD;
                }
            }

            @Override // java.io.InputStream
            public int read(byte[] bArr, int i, int i2) throws IOException {
                if (!RealBufferedSource.this.f26256c) {
                    C6835u.m173a(bArr.length, i, i2);
                    if (RealBufferedSource.this.f26254a.f26227b == 0 && RealBufferedSource.this.f26255b.mo184a(RealBufferedSource.this.f26254a, 8192L) == -1) {
                        return -1;
                    }
                    return RealBufferedSource.this.f26254a.m303a(bArr, i, i2);
                }
                throw new IOException("closed");
            }

            @Override // java.io.InputStream
            public int available() throws IOException {
                if (!RealBufferedSource.this.f26256c) {
                    return (int) Math.min(RealBufferedSource.this.f26254a.f26227b, 2147483647L);
                }
                throw new IOException("closed");
            }

            @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
            public void close() throws IOException {
                RealBufferedSource.this.close();
            }

            public String toString() {
                return RealBufferedSource.this + ".inputStream()";
            }
        };
    }

    @Override // p462d.Source, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (!this.f26256c) {
            this.f26256c = true;
            this.f26255b.close();
            this.f26254a.m280t();
        }
    }

    @Override // p462d.Source
    public Timeout timeout() {
        return this.f26255b.timeout();
    }

    public String toString() {
        return "buffer(" + this.f26255b + ")";
    }
}
