package okio;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import javax.annotation.Nullable;
import kotlin.text.C19749ac;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: okio.s */
/* loaded from: classes3.dex */
public final class C20199s implements AbstractC20178e {

    /* renamed from: a */
    public final C20173c f62456a = new C20173c();

    /* renamed from: b */
    public final AbstractC20204w f62457b;

    /* renamed from: c */
    boolean f62458c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C20199s(AbstractC20204w wVar) {
        if (wVar != null) {
            this.f62457b = wVar;
            return;
        }
        throw new NullPointerException("source == null");
    }

    @Override // okio.AbstractC20178e
    /* renamed from: b */
    public C20173c mo7351b() {
        return this.f62456a;
    }

    @Override // okio.AbstractC20204w
    /* renamed from: b */
    public long mo345b(C20173c cVar, long j) throws IOException {
        if (cVar == null) {
            throw new IllegalArgumentException("sink == null");
        } else if (j < 0) {
            throw new IllegalArgumentException("byteCount < 0: " + j);
        } else if (this.f62458c) {
            throw new IllegalStateException("closed");
        } else if (this.f62456a.f62393c == 0 && this.f62457b.mo345b(this.f62456a, 8192L) == -1) {
            return -1L;
        } else {
            return this.f62456a.mo345b(cVar, Math.min(j, this.f62456a.f62393c));
        }
    }

    @Override // okio.AbstractC20178e
    /* renamed from: f */
    public boolean mo7343f() throws IOException {
        if (!this.f62458c) {
            return this.f62456a.mo7343f() && this.f62457b.mo345b(this.f62456a, 8192L) == -1;
        }
        throw new IllegalStateException("closed");
    }

    @Override // okio.AbstractC20178e
    /* renamed from: a */
    public void mo7362a(long j) throws IOException {
        if (!mo7350b(j)) {
            throw new EOFException();
        }
    }

    @Override // okio.AbstractC20178e
    /* renamed from: b */
    public boolean mo7350b(long j) throws IOException {
        if (j < 0) {
            throw new IllegalArgumentException("byteCount < 0: " + j);
        } else if (!this.f62458c) {
            while (this.f62456a.f62393c < j) {
                if (this.f62457b.mo345b(this.f62456a, 8192L) == -1) {
                    return false;
                }
            }
            return true;
        } else {
            throw new IllegalStateException("closed");
        }
    }

    @Override // okio.AbstractC20178e
    /* renamed from: i */
    public byte mo7339i() throws IOException {
        mo7362a(1L);
        return this.f62456a.mo7339i();
    }

    @Override // okio.AbstractC20178e
    /* renamed from: r */
    public ByteString mo7329r() throws IOException {
        this.f62456a.mo7386a(this.f62457b);
        return this.f62456a.mo7329r();
    }

    @Override // okio.AbstractC20178e
    /* renamed from: d */
    public ByteString mo7345d(long j) throws IOException {
        mo7362a(j);
        return this.f62456a.mo7345d(j);
    }

    @Override // okio.AbstractC20178e
    /* renamed from: a */
    public int mo7355a(C20193p pVar) throws IOException {
        if (!this.f62458c) {
            do {
                int a = this.f62456a.m7472a(pVar, true);
                if (a == -1) {
                    return -1;
                }
                if (a != -2) {
                    this.f62456a.mo7338i(pVar.f62440a[a].size());
                    return a;
                }
            } while (this.f62457b.mo345b(this.f62456a, 8192L) != -1);
            return -1;
        }
        throw new IllegalStateException("closed");
    }

    @Override // okio.AbstractC20178e
    /* renamed from: w */
    public byte[] mo7324w() throws IOException {
        this.f62456a.mo7386a(this.f62457b);
        return this.f62456a.mo7324w();
    }

    @Override // okio.AbstractC20178e
    /* renamed from: h */
    public byte[] mo7340h(long j) throws IOException {
        mo7362a(j);
        return this.f62456a.mo7340h(j);
    }

    @Override // okio.AbstractC20178e
    /* renamed from: a */
    public int mo7353a(byte[] bArr) throws IOException {
        return mo7352a(bArr, 0, bArr.length);
    }

    @Override // okio.AbstractC20178e
    /* renamed from: b */
    public void mo7347b(byte[] bArr) throws IOException {
        try {
            mo7362a(bArr.length);
            this.f62456a.mo7347b(bArr);
        } catch (EOFException e) {
            int i = 0;
            while (this.f62456a.f62393c > 0) {
                C20173c cVar = this.f62456a;
                int a = cVar.mo7352a(bArr, i, (int) cVar.f62393c);
                if (a != -1) {
                    i += a;
                } else {
                    throw new AssertionError();
                }
            }
            throw e;
        }
    }

    @Override // okio.AbstractC20178e
    /* renamed from: a */
    public int mo7352a(byte[] bArr, int i, int i2) throws IOException {
        long j = i2;
        C20208z.m7300a(bArr.length, i, j);
        if (this.f62456a.f62393c == 0 && this.f62457b.mo345b(this.f62456a, 8192L) == -1) {
            return -1;
        }
        return this.f62456a.mo7352a(bArr, i, (int) Math.min(j, this.f62456a.f62393c));
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer byteBuffer) throws IOException {
        if (this.f62456a.f62393c == 0 && this.f62457b.mo345b(this.f62456a, 8192L) == -1) {
            return -1;
        }
        return this.f62456a.read(byteBuffer);
    }

    @Override // okio.AbstractC20178e
    /* renamed from: a */
    public void mo7356a(C20173c cVar, long j) throws IOException {
        try {
            mo7362a(j);
            this.f62456a.mo7356a(cVar, j);
        } catch (EOFException e) {
            cVar.mo7386a((AbstractC20204w) this.f62456a);
            throw e;
        }
    }

    @Override // okio.AbstractC20178e
    /* renamed from: a */
    public long mo7354a(AbstractC20203v vVar) throws IOException {
        if (vVar != null) {
            long j = 0;
            while (this.f62457b.mo345b(this.f62456a, 8192L) != -1) {
                long h = this.f62456a.m7453h();
                if (h > 0) {
                    j += h;
                    vVar.write(this.f62456a, h);
                }
            }
            if (this.f62456a.m7488a() <= 0) {
                return j;
            }
            long a = j + this.f62456a.m7488a();
            C20173c cVar = this.f62456a;
            vVar.write(cVar, cVar.m7488a());
            return a;
        }
        throw new IllegalArgumentException("sink == null");
    }

    @Override // okio.AbstractC20178e
    /* renamed from: s */
    public String mo7328s() throws IOException {
        this.f62456a.mo7386a(this.f62457b);
        return this.f62456a.mo7328s();
    }

    @Override // okio.AbstractC20178e
    /* renamed from: e */
    public String mo7344e(long j) throws IOException {
        mo7362a(j);
        return this.f62456a.mo7344e(j);
    }

    @Override // okio.AbstractC20178e
    /* renamed from: a */
    public String mo7358a(Charset charset) throws IOException {
        if (charset != null) {
            this.f62456a.mo7386a(this.f62457b);
            return this.f62456a.mo7358a(charset);
        }
        throw new IllegalArgumentException("charset == null");
    }

    @Override // okio.AbstractC20178e
    /* renamed from: a */
    public String mo7361a(long j, Charset charset) throws IOException {
        mo7362a(j);
        if (charset != null) {
            return this.f62456a.mo7361a(j, charset);
        }
        throw new IllegalArgumentException("charset == null");
    }

    @Override // okio.AbstractC20178e
    @Nullable
    /* renamed from: t */
    public String mo7327t() throws IOException {
        long a = mo7365a((byte) 10);
        if (a != -1) {
            return this.f62456a.m7454g(a);
        }
        if (this.f62456a.f62393c != 0) {
            return mo7344e(this.f62456a.f62393c);
        }
        return null;
    }

    @Override // okio.AbstractC20178e
    /* renamed from: u */
    public String mo7326u() throws IOException {
        return mo7342f(Long.MAX_VALUE);
    }

    @Override // okio.AbstractC20178e
    /* renamed from: f */
    public String mo7342f(long j) throws IOException {
        if (j >= 0) {
            long j2 = j == Long.MAX_VALUE ? Long.MAX_VALUE : j + 1;
            long a = mo7363a((byte) 10, 0L, j2);
            if (a != -1) {
                return this.f62456a.m7454g(a);
            }
            if (j2 < Long.MAX_VALUE && mo7350b(j2) && this.f62456a.m7465c(j2 - 1) == 13 && mo7350b(1 + j2) && this.f62456a.m7465c(j2) == 10) {
                return this.f62456a.m7454g(j2);
            }
            C20173c cVar = new C20173c();
            C20173c cVar2 = this.f62456a;
            cVar2.m7473a(cVar, 0L, Math.min(32L, cVar2.m7488a()));
            throw new EOFException("\\n not found: limit=" + Math.min(this.f62456a.m7488a(), j) + " content=" + cVar.mo7329r().hex() + C19749ac.f60341E);
        }
        throw new IllegalArgumentException("limit < 0: " + j);
    }

    @Override // okio.AbstractC20178e
    /* renamed from: v */
    public int mo7325v() throws IOException {
        mo7362a(1L);
        byte c = this.f62456a.m7465c(0L);
        if ((c & 224) == 192) {
            mo7362a(2L);
        } else if ((c & 240) == 224) {
            mo7362a(3L);
        } else if ((c & 248) == 240) {
            mo7362a(4L);
        }
        return this.f62456a.mo7325v();
    }

    @Override // okio.AbstractC20178e
    /* renamed from: j */
    public short mo7337j() throws IOException {
        mo7362a(2L);
        return this.f62456a.mo7337j();
    }

    @Override // okio.AbstractC20178e
    /* renamed from: m */
    public short mo7334m() throws IOException {
        mo7362a(2L);
        return this.f62456a.mo7334m();
    }

    @Override // okio.AbstractC20178e
    /* renamed from: k */
    public int mo7336k() throws IOException {
        mo7362a(4L);
        return this.f62456a.mo7336k();
    }

    @Override // okio.AbstractC20178e
    /* renamed from: n */
    public int mo7333n() throws IOException {
        mo7362a(4L);
        return this.f62456a.mo7333n();
    }

    @Override // okio.AbstractC20178e
    /* renamed from: l */
    public long mo7335l() throws IOException {
        mo7362a(8L);
        return this.f62456a.mo7335l();
    }

    @Override // okio.AbstractC20178e
    /* renamed from: o */
    public long mo7332o() throws IOException {
        mo7362a(8L);
        return this.f62456a.mo7332o();
    }

    @Override // okio.AbstractC20178e
    /* renamed from: p */
    public long mo7331p() throws IOException {
        byte c;
        mo7362a(1L);
        int i = 0;
        while (true) {
            int i2 = i + 1;
            if (!mo7350b(i2)) {
                break;
            }
            c = this.f62456a.m7465c(i);
            if ((c < 48 || c > 57) && !(i == 0 && c == 45)) {
                break;
            }
            i = i2;
        }
        if (i == 0) {
            throw new NumberFormatException(String.format("Expected leading [0-9] or '-' character but was %#x", Byte.valueOf(c)));
        }
        return this.f62456a.mo7331p();
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0032, code lost:
        if (r1 == 0) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0049, code lost:
        throw new java.lang.NumberFormatException(java.lang.String.format("Expected leading [0-9a-fA-F] character but was %#x", java.lang.Byte.valueOf(r3)));
     */
    @Override // okio.AbstractC20178e
    /* renamed from: q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public long mo7330q() throws java.io.IOException {
        /*
            r6 = this;
            r0 = 1
            r6.mo7362a(r0)
            r0 = 0
            r1 = 0
        L7:
            int r2 = r1 + 1
            long r3 = (long) r2
            boolean r3 = r6.mo7350b(r3)
            if (r3 == 0) goto L4a
            okio.c r3 = r6.f62456a
            long r4 = (long) r1
            byte r3 = r3.m7465c(r4)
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
            okio.c r0 = r6.f62456a
            long r0 = r0.mo7330q()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.C20199s.mo7330q():long");
    }

    @Override // okio.AbstractC20178e
    /* renamed from: i */
    public void mo7338i(long j) throws IOException {
        if (!this.f62458c) {
            while (j > 0) {
                if (this.f62456a.f62393c == 0 && this.f62457b.mo345b(this.f62456a, 8192L) == -1) {
                    throw new EOFException();
                }
                long min = Math.min(j, this.f62456a.m7488a());
                this.f62456a.mo7338i(min);
                j -= min;
            }
            return;
        }
        throw new IllegalStateException("closed");
    }

    @Override // okio.AbstractC20178e
    /* renamed from: a */
    public long mo7365a(byte b) throws IOException {
        return mo7363a(b, 0L, Long.MAX_VALUE);
    }

    @Override // okio.AbstractC20178e
    /* renamed from: a */
    public long mo7364a(byte b, long j) throws IOException {
        return mo7363a(b, j, Long.MAX_VALUE);
    }

    @Override // okio.AbstractC20178e
    /* renamed from: a */
    public long mo7363a(byte b, long j, long j2) throws IOException {
        if (this.f62458c) {
            throw new IllegalStateException("closed");
        } else if (j < 0 || j2 < j) {
            throw new IllegalArgumentException(String.format("fromIndex=%s toIndex=%s", Long.valueOf(j), Long.valueOf(j2)));
        } else {
            while (j < j2) {
                long a = this.f62456a.mo7363a(b, j, j2);
                if (a == -1) {
                    long j3 = this.f62456a.f62393c;
                    if (j3 >= j2 || this.f62457b.mo345b(this.f62456a, 8192L) == -1) {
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

    @Override // okio.AbstractC20178e
    /* renamed from: b */
    public long mo7349b(ByteString byteString) throws IOException {
        return mo7357a(byteString, 0L);
    }

    @Override // okio.AbstractC20178e
    /* renamed from: a */
    public long mo7357a(ByteString byteString, long j) throws IOException {
        if (!this.f62458c) {
            while (true) {
                long a = this.f62456a.mo7357a(byteString, j);
                if (a != -1) {
                    return a;
                }
                long j2 = this.f62456a.f62393c;
                if (this.f62457b.mo345b(this.f62456a, 8192L) == -1) {
                    return -1L;
                }
                j = Math.max(j, (j2 - byteString.size()) + 1);
            }
        } else {
            throw new IllegalStateException("closed");
        }
    }

    @Override // okio.AbstractC20178e
    /* renamed from: c */
    public long mo7346c(ByteString byteString) throws IOException {
        return mo7348b(byteString, 0L);
    }

    @Override // okio.AbstractC20178e
    /* renamed from: b */
    public long mo7348b(ByteString byteString, long j) throws IOException {
        if (!this.f62458c) {
            while (true) {
                long b = this.f62456a.mo7348b(byteString, j);
                if (b != -1) {
                    return b;
                }
                long j2 = this.f62456a.f62393c;
                if (this.f62457b.mo345b(this.f62456a, 8192L) == -1) {
                    return -1L;
                }
                j = Math.max(j, j2);
            }
        } else {
            throw new IllegalStateException("closed");
        }
    }

    @Override // okio.AbstractC20178e
    /* renamed from: a */
    public boolean mo7360a(long j, ByteString byteString) throws IOException {
        return mo7359a(j, byteString, 0, byteString.size());
    }

    @Override // okio.AbstractC20178e
    /* renamed from: a */
    public boolean mo7359a(long j, ByteString byteString, int i, int i2) throws IOException {
        if (this.f62458c) {
            throw new IllegalStateException("closed");
        } else if (j < 0 || i < 0 || i2 < 0 || byteString.size() - i < i2) {
            return false;
        } else {
            for (int i3 = 0; i3 < i2; i3++) {
                long j2 = i3 + j;
                if (!(mo7350b(1 + j2) && this.f62456a.m7465c(j2) == byteString.getByte(i + i3))) {
                    return false;
                }
            }
            return true;
        }
    }

    @Override // okio.AbstractC20178e
    /* renamed from: g */
    public InputStream mo7341g() {
        return new InputStream() { // from class: okio.s.1
            @Override // java.io.InputStream
            public int read() throws IOException {
                if (C20199s.this.f62458c) {
                    throw new IOException("closed");
                } else if (C20199s.this.f62456a.f62393c == 0 && C20199s.this.f62457b.mo345b(C20199s.this.f62456a, 8192L) == -1) {
                    return -1;
                } else {
                    return C20199s.this.f62456a.mo7339i() & 255;
                }
            }

            @Override // java.io.InputStream
            public int read(byte[] bArr, int i, int i2) throws IOException {
                if (!C20199s.this.f62458c) {
                    C20208z.m7300a(bArr.length, i, i2);
                    if (C20199s.this.f62456a.f62393c == 0 && C20199s.this.f62457b.mo345b(C20199s.this.f62456a, 8192L) == -1) {
                        return -1;
                    }
                    return C20199s.this.f62456a.mo7352a(bArr, i, i2);
                }
                throw new IOException("closed");
            }

            @Override // java.io.InputStream
            public int available() throws IOException {
                if (!C20199s.this.f62458c) {
                    return (int) Math.min(C20199s.this.f62456a.f62393c, 2147483647L);
                }
                throw new IOException("closed");
            }

            @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
            public void close() throws IOException {
                C20199s.this.close();
            }

            public String toString() {
                return C20199s.this + ".inputStream()";
            }
        };
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return !this.f62458c;
    }

    @Override // java.nio.channels.Channel, java.io.Closeable, java.lang.AutoCloseable, okio.AbstractC20204w
    public void close() throws IOException {
        if (!this.f62458c) {
            this.f62458c = true;
            this.f62457b.close();
            this.f62456a.m7447x();
        }
    }

    @Override // okio.AbstractC20204w
    public C20205x timeout() {
        return this.f62457b.timeout();
    }

    public String toString() {
        return "buffer(" + this.f62457b + ")";
    }
}
