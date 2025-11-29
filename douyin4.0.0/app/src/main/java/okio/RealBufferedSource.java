package okio;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import javax.annotation.Nullable;
import kotlin.text.Typography;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: okio.s */
/* loaded from: classes2.dex */
public final class RealBufferedSource implements BufferedSource {

    /* renamed from: a */
    public final C7593c f37507a = new C7593c();

    /* renamed from: b */
    public final AbstractC7607x f37508b;

    /* renamed from: c */
    boolean f37509c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RealBufferedSource(AbstractC7607x xVar) {
        if (xVar != null) {
            this.f37508b = xVar;
            return;
        }
        throw new NullPointerException("source == null");
    }

    @Override // okio.BufferedSource
    /* renamed from: c */
    public C7593c mo653c() {
        return this.f37507a;
    }

    @Override // okio.AbstractC7607x
    /* renamed from: a */
    public long mo613a(C7593c cVar, long j) throws IOException {
        if (cVar == null) {
            throw new IllegalArgumentException("sink == null");
        } else if (j < 0) {
            throw new IllegalArgumentException("byteCount < 0: " + j);
        } else if (this.f37509c) {
            throw new IllegalStateException("closed");
        } else if (this.f37507a.f37443c == 0 && this.f37508b.mo613a(this.f37507a, 8192L) == -1) {
            return -1L;
        } else {
            return this.f37507a.mo613a(cVar, Math.min(j, this.f37507a.f37443c));
        }
    }

    @Override // okio.BufferedSource
    /* renamed from: g */
    public boolean mo648g() throws IOException {
        if (!this.f37509c) {
            return this.f37507a.mo648g() && this.f37508b.mo613a(this.f37507a, 8192L) == -1;
        }
        throw new IllegalStateException("closed");
    }

    @Override // okio.BufferedSource
    /* renamed from: a */
    public void mo668a(long j) throws IOException {
        if (!mo658b(j)) {
            throw new EOFException();
        }
    }

    @Override // okio.BufferedSource
    /* renamed from: b */
    public boolean mo658b(long j) throws IOException {
        if (j < 0) {
            throw new IllegalArgumentException("byteCount < 0: " + j);
        } else if (!this.f37509c) {
            while (this.f37507a.f37443c < j) {
                if (this.f37508b.mo613a(this.f37507a, 8192L) == -1) {
                    return false;
                }
            }
            return true;
        } else {
            throw new IllegalStateException("closed");
        }
    }

    @Override // okio.BufferedSource
    /* renamed from: j */
    public byte mo644j() throws IOException {
        mo668a(1L);
        return this.f37507a.mo644j();
    }

    @Override // okio.BufferedSource
    /* renamed from: s */
    public ByteString mo635s() throws IOException {
        this.f37507a.mo692a(this.f37508b);
        return this.f37507a.mo635s();
    }

    @Override // okio.BufferedSource
    /* renamed from: d */
    public ByteString mo651d(long j) throws IOException {
        mo668a(j);
        return this.f37507a.mo651d(j);
    }

    @Override // okio.BufferedSource
    /* renamed from: a */
    public int mo662a(C7601p pVar) throws IOException {
        if (!this.f37509c) {
            do {
                int a = this.f37507a.m779a(pVar, true);
                if (a == -1) {
                    return -1;
                }
                if (a != -2) {
                    this.f37507a.mo645i(pVar.f37491a[a].size());
                    return a;
                }
            } while (this.f37508b.mo613a(this.f37507a, 8192L) != -1);
            return -1;
        }
        throw new IllegalStateException("closed");
    }

    @Override // okio.BufferedSource
    /* renamed from: x */
    public byte[] mo630x() throws IOException {
        this.f37507a.mo692a(this.f37508b);
        return this.f37507a.mo630x();
    }

    @Override // okio.BufferedSource
    /* renamed from: h */
    public byte[] mo646h(long j) throws IOException {
        mo668a(j);
        return this.f37507a.mo646h(j);
    }

    @Override // okio.BufferedSource
    /* renamed from: a */
    public int mo660a(byte[] bArr) throws IOException {
        return mo659a(bArr, 0, bArr.length);
    }

    @Override // okio.BufferedSource
    /* renamed from: b */
    public void mo654b(byte[] bArr) throws IOException {
        try {
            mo668a(bArr.length);
            this.f37507a.mo654b(bArr);
        } catch (EOFException e) {
            int i = 0;
            while (this.f37507a.f37443c > 0) {
                C7593c cVar = this.f37507a;
                int a = cVar.mo659a(bArr, i, (int) cVar.f37443c);
                if (a != -1) {
                    i += a;
                } else {
                    throw new AssertionError();
                }
            }
            throw e;
        }
    }

    @Override // okio.BufferedSource
    /* renamed from: a */
    public int mo659a(byte[] bArr, int i, int i2) throws IOException {
        long j = i2;
        C7591aa.m811a(bArr.length, i, j);
        if (this.f37507a.f37443c == 0 && this.f37508b.mo613a(this.f37507a, 8192L) == -1) {
            return -1;
        }
        return this.f37507a.mo659a(bArr, i, (int) Math.min(j, this.f37507a.f37443c));
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer byteBuffer) throws IOException {
        if (this.f37507a.f37443c == 0 && this.f37508b.mo613a(this.f37507a, 8192L) == -1) {
            return -1;
        }
        return this.f37507a.read(byteBuffer);
    }

    @Override // okio.BufferedSource
    /* renamed from: b */
    public void mo655b(C7593c cVar, long j) throws IOException {
        try {
            mo668a(j);
            this.f37507a.mo655b(cVar, j);
        } catch (EOFException e) {
            cVar.mo692a((AbstractC7607x) this.f37507a);
            throw e;
        }
    }

    @Override // okio.BufferedSource
    /* renamed from: a */
    public long mo661a(Sink wVar) throws IOException {
        if (wVar != null) {
            long j = 0;
            while (this.f37508b.mo613a(this.f37507a, 8192L) != -1) {
                long i = this.f37507a.m758i();
                if (i > 0) {
                    j += i;
                    wVar.mo615a_(this.f37507a, i);
                }
            }
            if (this.f37507a.m777b() <= 0) {
                return j;
            }
            long b = j + this.f37507a.m777b();
            C7593c cVar = this.f37507a;
            wVar.mo615a_(cVar, cVar.m777b());
            return b;
        }
        throw new IllegalArgumentException("sink == null");
    }

    @Override // okio.BufferedSource
    /* renamed from: t */
    public String mo634t() throws IOException {
        this.f37507a.mo692a(this.f37508b);
        return this.f37507a.mo634t();
    }

    @Override // okio.BufferedSource
    /* renamed from: e */
    public String mo650e(long j) throws IOException {
        mo668a(j);
        return this.f37507a.mo650e(j);
    }

    @Override // okio.BufferedSource
    /* renamed from: a */
    public String mo664a(Charset charset) throws IOException {
        if (charset != null) {
            this.f37507a.mo692a(this.f37508b);
            return this.f37507a.mo664a(charset);
        }
        throw new IllegalArgumentException("charset == null");
    }

    @Override // okio.BufferedSource
    /* renamed from: a */
    public String mo667a(long j, Charset charset) throws IOException {
        mo668a(j);
        if (charset != null) {
            return this.f37507a.mo667a(j, charset);
        }
        throw new IllegalArgumentException("charset == null");
    }

    @Override // okio.BufferedSource
    @Nullable
    /* renamed from: u */
    public String mo633u() throws IOException {
        long a = mo671a((byte) 10);
        if (a != -1) {
            return this.f37507a.m760g(a);
        }
        if (this.f37507a.f37443c != 0) {
            return mo650e(this.f37507a.f37443c);
        }
        return null;
    }

    @Override // okio.BufferedSource
    /* renamed from: v */
    public String mo632v() throws IOException {
        return mo649f(Long.MAX_VALUE);
    }

    @Override // okio.BufferedSource
    /* renamed from: f */
    public String mo649f(long j) throws IOException {
        if (j >= 0) {
            long j2 = j == Long.MAX_VALUE ? Long.MAX_VALUE : j + 1;
            long a = mo669a((byte) 10, 0L, j2);
            if (a != -1) {
                return this.f37507a.m760g(a);
            }
            if (j2 < Long.MAX_VALUE && mo658b(j2) && this.f37507a.m771c(j2 - 1) == 13 && mo658b(1 + j2) && this.f37507a.m771c(j2) == 10) {
                return this.f37507a.m760g(j2);
            }
            C7593c cVar = new C7593c();
            C7593c cVar2 = this.f37507a;
            cVar2.m780a(cVar, 0L, Math.min(32L, cVar2.m777b()));
            throw new EOFException("\\n not found: limit=" + Math.min(this.f37507a.m777b(), j) + " content=" + cVar.mo635s().hex() + Typography.ellipsis);
        }
        throw new IllegalArgumentException("limit < 0: " + j);
    }

    @Override // okio.BufferedSource
    /* renamed from: w */
    public int mo631w() throws IOException {
        mo668a(1L);
        byte c = this.f37507a.m771c(0L);
        if ((c & 224) == 192) {
            mo668a(2L);
        } else if ((c & 240) == 224) {
            mo668a(3L);
        } else if ((c & 248) == 240) {
            mo668a(4L);
        }
        return this.f37507a.mo631w();
    }

    @Override // okio.BufferedSource
    /* renamed from: k */
    public short mo643k() throws IOException {
        mo668a(2L);
        return this.f37507a.mo643k();
    }

    @Override // okio.BufferedSource
    /* renamed from: n */
    public short mo640n() throws IOException {
        mo668a(2L);
        return this.f37507a.mo640n();
    }

    @Override // okio.BufferedSource
    /* renamed from: l */
    public int mo642l() throws IOException {
        mo668a(4L);
        return this.f37507a.mo642l();
    }

    @Override // okio.BufferedSource
    /* renamed from: o */
    public int mo639o() throws IOException {
        mo668a(4L);
        return this.f37507a.mo639o();
    }

    @Override // okio.BufferedSource
    /* renamed from: m */
    public long mo641m() throws IOException {
        mo668a(8L);
        return this.f37507a.mo641m();
    }

    @Override // okio.BufferedSource
    /* renamed from: p */
    public long mo638p() throws IOException {
        mo668a(8L);
        return this.f37507a.mo638p();
    }

    @Override // okio.BufferedSource
    /* renamed from: q */
    public long mo637q() throws IOException {
        byte c;
        mo668a(1L);
        int i = 0;
        while (true) {
            int i2 = i + 1;
            if (!mo658b(i2)) {
                break;
            }
            c = this.f37507a.m771c(i);
            if ((c < 48 || c > 57) && !(i == 0 && c == 45)) {
                break;
            }
            i = i2;
        }
        if (i == 0) {
            throw new NumberFormatException(String.format("Expected leading [0-9] or '-' character but was %#x", Byte.valueOf(c)));
        }
        return this.f37507a.mo637q();
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0032, code lost:
        if (r1 == 0) goto L_0x0035;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0049, code lost:
        throw new java.lang.NumberFormatException(java.lang.String.format("Expected leading [0-9a-fA-F] character but was %#x", java.lang.Byte.valueOf(r3)));
     */
    @Override // okio.BufferedSource
    /* renamed from: r */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public long mo636r() throws java.io.IOException {
        /*
            r6 = this;
            r0 = 1
            r6.mo668a(r0)
            r0 = 0
            r1 = 0
        L_0x0007:
            int r2 = r1 + 1
            long r3 = (long) r2
            boolean r3 = r6.mo658b(r3)
            if (r3 == 0) goto L_0x004a
            okio.c r3 = r6.f37507a
            long r4 = (long) r1
            byte r3 = r3.m771c(r4)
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
            okio.c r0 = r6.f37507a
            long r0 = r0.mo636r()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.RealBufferedSource.mo636r():long");
    }

    @Override // okio.BufferedSource
    /* renamed from: i */
    public void mo645i(long j) throws IOException {
        if (!this.f37509c) {
            while (j > 0) {
                if (this.f37507a.f37443c == 0 && this.f37508b.mo613a(this.f37507a, 8192L) == -1) {
                    throw new EOFException();
                }
                long min = Math.min(j, this.f37507a.m777b());
                this.f37507a.mo645i(min);
                j -= min;
            }
            return;
        }
        throw new IllegalStateException("closed");
    }

    @Override // okio.BufferedSource
    /* renamed from: a */
    public long mo671a(byte b) throws IOException {
        return mo669a(b, 0L, Long.MAX_VALUE);
    }

    @Override // okio.BufferedSource
    /* renamed from: a */
    public long mo670a(byte b, long j) throws IOException {
        return mo669a(b, j, Long.MAX_VALUE);
    }

    @Override // okio.BufferedSource
    /* renamed from: a */
    public long mo669a(byte b, long j, long j2) throws IOException {
        if (this.f37509c) {
            throw new IllegalStateException("closed");
        } else if (j < 0 || j2 < j) {
            throw new IllegalArgumentException(String.format("fromIndex=%s toIndex=%s", Long.valueOf(j), Long.valueOf(j2)));
        } else {
            while (j < j2) {
                long a = this.f37507a.mo669a(b, j, j2);
                if (a != -1) {
                    return a;
                }
                long j3 = this.f37507a.f37443c;
                if (j3 >= j2 || this.f37508b.mo613a(this.f37507a, 8192L) == -1) {
                    return -1L;
                }
                j = Math.max(j, j3);
            }
            return -1L;
        }
    }

    @Override // okio.BufferedSource
    /* renamed from: b */
    public long mo657b(ByteString byteString) throws IOException {
        return mo663a(byteString, 0L);
    }

    @Override // okio.BufferedSource
    /* renamed from: a */
    public long mo663a(ByteString byteString, long j) throws IOException {
        if (!this.f37509c) {
            while (true) {
                long a = this.f37507a.mo663a(byteString, j);
                if (a != -1) {
                    return a;
                }
                long j2 = this.f37507a.f37443c;
                if (this.f37508b.mo613a(this.f37507a, 8192L) == -1) {
                    return -1L;
                }
                j = Math.max(j, (j2 - byteString.size()) + 1);
            }
        } else {
            throw new IllegalStateException("closed");
        }
    }

    @Override // okio.BufferedSource
    /* renamed from: c */
    public long mo652c(ByteString byteString) throws IOException {
        return mo656b(byteString, 0L);
    }

    @Override // okio.BufferedSource
    /* renamed from: b */
    public long mo656b(ByteString byteString, long j) throws IOException {
        if (!this.f37509c) {
            while (true) {
                long b = this.f37507a.mo656b(byteString, j);
                if (b != -1) {
                    return b;
                }
                long j2 = this.f37507a.f37443c;
                if (this.f37508b.mo613a(this.f37507a, 8192L) == -1) {
                    return -1L;
                }
                j = Math.max(j, j2);
            }
        } else {
            throw new IllegalStateException("closed");
        }
    }

    @Override // okio.BufferedSource
    /* renamed from: a */
    public boolean mo666a(long j, ByteString byteString) throws IOException {
        return mo665a(j, byteString, 0, byteString.size());
    }

    @Override // okio.BufferedSource
    /* renamed from: a */
    public boolean mo665a(long j, ByteString byteString, int i, int i2) throws IOException {
        if (this.f37509c) {
            throw new IllegalStateException("closed");
        } else if (j < 0 || i < 0 || i2 < 0 || byteString.size() - i < i2) {
            return false;
        } else {
            for (int i3 = 0; i3 < i2; i3++) {
                long j2 = i3 + j;
                if (!(mo658b(1 + j2) && this.f37507a.m771c(j2) == byteString.getByte(i + i3))) {
                    return false;
                }
            }
            return true;
        }
    }

    @Override // okio.BufferedSource
    /* renamed from: h */
    public InputStream mo647h() {
        return new InputStream() { // from class: okio.s.1
            @Override // java.io.InputStream
            public int read() throws IOException {
                if (RealBufferedSource.this.f37509c) {
                    throw new IOException("closed");
                } else if (RealBufferedSource.this.f37507a.f37443c == 0 && RealBufferedSource.this.f37508b.mo613a(RealBufferedSource.this.f37507a, 8192L) == -1) {
                    return -1;
                } else {
                    return RealBufferedSource.this.f37507a.mo644j() & 255;
                }
            }

            @Override // java.io.InputStream
            public int read(byte[] bArr, int i, int i2) throws IOException {
                if (!RealBufferedSource.this.f37509c) {
                    C7591aa.m811a(bArr.length, i, i2);
                    if (RealBufferedSource.this.f37507a.f37443c == 0 && RealBufferedSource.this.f37508b.mo613a(RealBufferedSource.this.f37507a, 8192L) == -1) {
                        return -1;
                    }
                    return RealBufferedSource.this.f37507a.mo659a(bArr, i, i2);
                }
                throw new IOException("closed");
            }

            @Override // java.io.InputStream
            public int available() throws IOException {
                if (!RealBufferedSource.this.f37509c) {
                    return (int) Math.min(RealBufferedSource.this.f37507a.f37443c, 2147483647L);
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

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return !this.f37509c;
    }

    @Override // java.nio.channels.Channel, java.io.Closeable, java.lang.AutoCloseable, okio.AbstractC7607x
    public void close() throws IOException {
        if (!this.f37509c) {
            this.f37509c = true;
            this.f37508b.close();
            this.f37507a.m753y();
        }
    }

    @Override // okio.AbstractC7607x
    /* renamed from: a */
    public C7608y mo614a() {
        return this.f37508b.mo614a();
    }

    public String toString() {
        return "buffer(" + this.f37508b + ")";
    }
}
