package okio;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* loaded from: classes3.dex */
public final class RealBufferedSource implements BufferedSource {

    /* renamed from: a */
    public final Buffer f42240a = new Buffer();

    /* renamed from: b */
    public final Source f42241b;

    /* renamed from: c */
    public boolean f42242c;

    public RealBufferedSource(Source source) {
        if (source != null) {
            this.f42241b = source;
            return;
        }
        throw new NullPointerException("source == null");
    }

    @Override // okio.BufferedSource
    /* renamed from: a */
    public int mo2473a(Options options) throws IOException {
        if (!this.f42242c) {
            do {
                int a = this.f42240a.m2543a(options, true);
                if (a == -1) {
                    return -1;
                }
                if (a != -2) {
                    this.f42240a.skip(options.f42218a[a].mo2435h());
                    return a;
                }
            } while (this.f42241b.mo225c(this.f42240a, 8192L) != -1);
            return -1;
        }
        throw new IllegalStateException("closed");
    }

    @Override // okio.Source
    /* renamed from: c */
    public long mo225c(Buffer buffer, long j) throws IOException {
        if (buffer == null) {
            throw new IllegalArgumentException("sink == null");
        } else if (j < 0) {
            throw new IllegalArgumentException("byteCount < 0: " + j);
        } else if (!this.f42242c) {
            Buffer buffer2 = this.f42240a;
            if (buffer2.f42175c == 0 && this.f42241b.mo225c(buffer2, 8192L) == -1) {
                return -1L;
            }
            return this.f42240a.mo225c(buffer, Math.min(j, this.f42240a.f42175c));
        } else {
            throw new IllegalStateException("closed");
        }
    }

    @Override // okio.Source, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (!this.f42242c) {
            this.f42242c = true;
            this.f42241b.close();
            this.f42240a.m2553a();
        }
    }

    @Override // okio.BufferedSource
    /* renamed from: f */
    public String mo2470f(long j) throws IOException {
        if (j >= 0) {
            long j2 = j == Long.MAX_VALUE ? Long.MAX_VALUE : j + 1;
            long a = m2476a((byte) 10, 0L, j2);
            if (a != -1) {
                return this.f42240a.m2533j(a);
            }
            if (j2 < Long.MAX_VALUE && mo2471c(j2) && this.f42240a.m2550a(j2 - 1) == 13 && mo2471c(1 + j2) && this.f42240a.m2550a(j2) == 10) {
                return this.f42240a.m2533j(j2);
            }
            Buffer buffer = new Buffer();
            Buffer buffer2 = this.f42240a;
            buffer2.m2544a(buffer, 0L, Math.min(32L, buffer2.size()));
            throw new EOFException("\\n not found: limit=" + Math.min(this.f42240a.size(), j) + " content=" + buffer.m2536e().mo2439d() + (char) 8230);
        }
        throw new IllegalArgumentException("limit < 0: " + j);
    }

    @Override // okio.BufferedSource
    /* renamed from: g */
    public byte[] mo2469g(long j) throws IOException {
        mo2468h(j);
        return this.f42240a.mo2469g(j);
    }

    @Override // okio.BufferedSource
    /* renamed from: h */
    public void mo2468h(long j) throws IOException {
        if (!mo2471c(j)) {
            throw new EOFException();
        }
    }

    @Override // okio.BufferedSource
    /* renamed from: i */
    public ByteString mo2467i(long j) throws IOException {
        mo2468h(j);
        return this.f42240a.mo2467i(j);
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return !this.f42242c;
    }

    @Override // okio.BufferedSource, okio.BufferedSink
    /* renamed from: k */
    public Buffer mo2466k() {
        return this.f42240a;
    }

    @Override // okio.Source
    /* renamed from: l */
    public Timeout mo2428l() {
        return this.f42241b.mo2428l();
    }

    @Override // okio.BufferedSource
    /* renamed from: m */
    public Buffer mo2465m() {
        return this.f42240a;
    }

    @Override // okio.BufferedSource
    /* renamed from: p */
    public String mo2464p() throws IOException {
        return mo2470f(Long.MAX_VALUE);
    }

    @Override // okio.BufferedSource
    /* renamed from: q */
    public short mo2463q() throws IOException {
        mo2468h(2L);
        return this.f42240a.mo2463q();
    }

    @Override // okio.BufferedSource
    /* renamed from: r */
    public byte[] mo2462r() throws IOException {
        this.f42240a.mo2484a(this.f42241b);
        return this.f42240a.mo2462r();
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer byteBuffer) throws IOException {
        Buffer buffer = this.f42240a;
        if (buffer.f42175c == 0 && this.f42241b.mo225c(buffer, 8192L) == -1) {
            return -1;
        }
        return this.f42240a.read(byteBuffer);
    }

    @Override // okio.BufferedSource
    public byte readByte() throws IOException {
        mo2468h(1L);
        return this.f42240a.readByte();
    }

    @Override // okio.BufferedSource
    public void readFully(byte[] bArr) throws IOException {
        try {
            mo2468h(bArr.length);
            this.f42240a.readFully(bArr);
        } catch (EOFException e) {
            int i = 0;
            while (true) {
                Buffer buffer = this.f42240a;
                long j = buffer.f42175c;
                if (j > 0) {
                    int a = buffer.m2542a(bArr, i, (int) j);
                    if (a != -1) {
                        i += a;
                    } else {
                        throw new AssertionError();
                    }
                } else {
                    throw e;
                }
            }
        }
    }

    @Override // okio.BufferedSource
    public int readInt() throws IOException {
        mo2468h(4L);
        return this.f42240a.readInt();
    }

    @Override // okio.BufferedSource
    public long readLong() throws IOException {
        mo2468h(8L);
        return this.f42240a.readLong();
    }

    @Override // okio.BufferedSource
    public short readShort() throws IOException {
        mo2468h(2L);
        return this.f42240a.readShort();
    }

    @Override // okio.BufferedSource
    /* renamed from: s */
    public boolean mo2461s() throws IOException {
        if (!this.f42242c) {
            return this.f42240a.mo2461s() && this.f42241b.mo225c(this.f42240a, 8192L) == -1;
        }
        throw new IllegalStateException("closed");
    }

    @Override // okio.BufferedSource
    public void skip(long j) throws IOException {
        if (!this.f42242c) {
            while (j > 0) {
                Buffer buffer = this.f42240a;
                if (buffer.f42175c == 0 && this.f42241b.mo225c(buffer, 8192L) == -1) {
                    throw new EOFException();
                }
                long min = Math.min(j, this.f42240a.size());
                this.f42240a.skip(min);
                j -= min;
            }
            return;
        }
        throw new IllegalStateException("closed");
    }

    @Override // okio.BufferedSource
    /* renamed from: t */
    public long mo2460t() throws IOException {
        byte a;
        mo2468h(1L);
        int i = 0;
        while (true) {
            int i2 = i + 1;
            if (!mo2471c(i2)) {
                break;
            }
            a = this.f42240a.m2550a(i);
            if ((a < 48 || a > 57) && !(i == 0 && a == 45)) {
                break;
            }
            i = i2;
        }
        if (i == 0) {
            throw new NumberFormatException(String.format("Expected leading [0-9] or '-' character but was %#x", Byte.valueOf(a)));
        }
        return this.f42240a.mo2460t();
    }

    public String toString() {
        return "buffer(" + this.f42241b + ")";
    }

    @Override // okio.BufferedSource
    /* renamed from: u */
    public int mo2459u() throws IOException {
        mo2468h(4L);
        return this.f42240a.mo2459u();
    }

    @Override // okio.BufferedSource
    /* renamed from: v */
    public String mo2458v() throws IOException {
        this.f42240a.mo2484a(this.f42241b);
        return this.f42240a.mo2458v();
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0032, code lost:
        if (r1 == 0) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0049, code lost:
        throw new java.lang.NumberFormatException(java.lang.String.format("Expected leading [0-9a-fA-F] character but was %#x", java.lang.Byte.valueOf(r3)));
     */
    @Override // okio.BufferedSource
    /* renamed from: w */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public long mo2457w() throws java.io.IOException {
        /*
            r6 = this;
            r0 = 1
            r6.mo2468h(r0)
            r0 = 0
            r1 = 0
        L7:
            int r2 = r1 + 1
            long r3 = (long) r2
            boolean r3 = r6.mo2471c(r3)
            if (r3 == 0) goto L4a
            okio.Buffer r3 = r6.f42240a
            long r4 = (long) r1
            byte r3 = r3.m2550a(r4)
            r4 = 48
            if (r3 < r4) goto L1f
            r4 = 57
            if (r3 <= r4) goto L30
        L1f:
            r4 = 97
            if (r3 < r4) goto L27
            r4 = 102(0x66, float:1.43E-43)
            if (r3 <= r4) goto L30
        L27:
            r4 = 65
            if (r3 < r4) goto L32
            r4 = 70
            if (r3 <= r4) goto L30
            goto L32
        L30:
            r1 = r2
            goto L7
        L32:
            if (r1 == 0) goto L35
            goto L4a
        L35:
            java.lang.NumberFormatException r1 = new java.lang.NumberFormatException
            r2 = 1
            java.lang.Object[] r2 = new java.lang.Object[r2]
            java.lang.Byte r3 = java.lang.Byte.valueOf(r3)
            r2[r0] = r3
            java.lang.String r0 = "Expected leading [0-9a-fA-F] character but was %#x"
            java.lang.String r0 = java.lang.String.format(r0, r2)
            r1.<init>(r0)
            throw r1
        L4a:
            okio.Buffer r0 = r6.f42240a
            long r0 = r0.mo2457w()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.RealBufferedSource.mo2457w():long");
    }

    @Override // okio.BufferedSource
    /* renamed from: x */
    public InputStream mo2456x() {
        return new InputStream() { // from class: okio.RealBufferedSource.1
            @Override // java.io.InputStream
            public int available() throws IOException {
                RealBufferedSource realBufferedSource = RealBufferedSource.this;
                if (!realBufferedSource.f42242c) {
                    return (int) Math.min(realBufferedSource.f42240a.f42175c, 2147483647L);
                }
                throw new IOException("closed");
            }

            @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
            public void close() throws IOException {
                RealBufferedSource.this.close();
            }

            @Override // java.io.InputStream
            public int read() throws IOException {
                RealBufferedSource realBufferedSource = RealBufferedSource.this;
                if (!realBufferedSource.f42242c) {
                    Buffer buffer = realBufferedSource.f42240a;
                    if (buffer.f42175c == 0 && realBufferedSource.f42241b.mo225c(buffer, 8192L) == -1) {
                        return -1;
                    }
                    return RealBufferedSource.this.f42240a.readByte() & 255;
                }
                throw new IOException("closed");
            }

            public String toString() {
                return RealBufferedSource.this + ".inputStream()";
            }

            @Override // java.io.InputStream
            public int read(byte[] bArr, int i, int i2) throws IOException {
                if (!RealBufferedSource.this.f42242c) {
                    Util.m2416a(bArr.length, i, i2);
                    RealBufferedSource realBufferedSource = RealBufferedSource.this;
                    Buffer buffer = realBufferedSource.f42240a;
                    if (buffer.f42175c == 0 && realBufferedSource.f42241b.mo225c(buffer, 8192L) == -1) {
                        return -1;
                    }
                    return RealBufferedSource.this.f42240a.m2542a(bArr, i, i2);
                }
                throw new IOException("closed");
            }
        };
    }

    @Override // okio.BufferedSource
    /* renamed from: a */
    public void mo2474a(Buffer buffer, long j) throws IOException {
        try {
            mo2468h(j);
            this.f42240a.mo2474a(buffer, j);
        } catch (EOFException e) {
            buffer.mo2484a((Source) this.f42240a);
            throw e;
        }
    }

    @Override // okio.BufferedSource
    /* renamed from: c */
    public boolean mo2471c(long j) throws IOException {
        Buffer buffer;
        if (j < 0) {
            throw new IllegalArgumentException("byteCount < 0: " + j);
        } else if (!this.f42242c) {
            do {
                buffer = this.f42240a;
                if (buffer.f42175c >= j) {
                    return true;
                }
            } while (this.f42241b.mo225c(buffer, 8192L) != -1);
            return false;
        } else {
            throw new IllegalStateException("closed");
        }
    }

    @Override // okio.BufferedSource
    /* renamed from: a */
    public long mo2472a(Sink sink) throws IOException {
        if (sink != null) {
            long j = 0;
            while (this.f42241b.mo225c(this.f42240a, 8192L) != -1) {
                long c = this.f42240a.m2540c();
                if (c > 0) {
                    j += c;
                    sink.mo2430b(this.f42240a, c);
                }
            }
            if (this.f42240a.size() <= 0) {
                return j;
            }
            long size = j + this.f42240a.size();
            Buffer buffer = this.f42240a;
            sink.mo2430b(buffer, buffer.size());
            return size;
        }
        throw new IllegalArgumentException("sink == null");
    }

    @Override // okio.BufferedSource
    /* renamed from: a */
    public String mo2475a(Charset charset) throws IOException {
        if (charset != null) {
            this.f42240a.mo2484a(this.f42241b);
            return this.f42240a.mo2475a(charset);
        }
        throw new IllegalArgumentException("charset == null");
    }

    @Override // okio.BufferedSource
    /* renamed from: a */
    public long mo2477a(byte b) throws IOException {
        return m2476a(b, 0L, Long.MAX_VALUE);
    }

    /* renamed from: a */
    public long m2476a(byte b, long j, long j2) throws IOException {
        if (this.f42242c) {
            throw new IllegalStateException("closed");
        } else if (j < 0 || j2 < j) {
            throw new IllegalArgumentException(String.format("fromIndex=%s toIndex=%s", Long.valueOf(j), Long.valueOf(j2)));
        } else {
            while (j < j2) {
                long a = this.f42240a.m2552a(b, j, j2);
                if (a == -1) {
                    Buffer buffer = this.f42240a;
                    long j3 = buffer.f42175c;
                    if (j3 >= j2 || this.f42241b.mo225c(buffer, 8192L) == -1) {
                        break;
                    }
                    j = Math.max(j, j3);
                } else {
                    return a;
                }
            }
            return -1L;
        }
    }
}
