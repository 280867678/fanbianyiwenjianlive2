package tencent.p704vt;

import androidx.recyclerview.widget.RecyclerView;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.Objects;
import tencent.p583s1.outline;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: tencent.vt.t */
/* loaded from: classes.dex */
public final class RealBufferedSource implements BufferedSource {

    /* renamed from: a */
    public final C5969f f22820a = new C5969f();

    /* renamed from: b */
    public final AbstractC5977y f22821b;

    /* renamed from: c */
    public boolean f22822c;

    public RealBufferedSource(AbstractC5977y yVar) {
        Objects.requireNonNull(yVar, "source == null");
        this.f22821b = yVar;
    }

    @Override // tencent.p704vt.BufferedSource
    /* renamed from: A */
    public boolean mo2084A() {
        if (!this.f22822c) {
            return this.f22820a.mo2084A() && this.f22821b.mo2041L(this.f22820a, IjkMediaMeta.AV_CH_TOP_FRONT_CENTER) == -1;
        }
        throw new IllegalStateException("closed");
    }

    @Override // tencent.p704vt.BufferedSource
    /* renamed from: B */
    public byte[] mo2083B(long j) {
        if (mo2074f(j)) {
            return this.f22820a.mo2083B(j);
        }
        throw new EOFException();
    }

    @Override // tencent.p704vt.BufferedSource
    /* renamed from: H */
    public short mo2082H() {
        mo2078Z(2L);
        return this.f22820a.mo2082H();
    }

    @Override // tencent.p704vt.BufferedSource
    /* renamed from: J */
    public long mo2081J() {
        byte k0;
        mo2078Z(1L);
        int i = 0;
        while (true) {
            int i2 = i + 1;
            if (!mo2074f(i2)) {
                break;
            }
            k0 = this.f22820a.m2128k0(i);
            if ((k0 < 48 || k0 > 57) && !(i == 0 && k0 == 45)) {
                break;
            }
            i = i2;
        }
        if (i == 0) {
            throw new NumberFormatException(String.format("Expected leading [0-9] or '-' character but was %#x", Byte.valueOf(k0)));
        }
        return this.f22820a.mo2081J();
    }

    @Override // tencent.p704vt.AbstractC5977y
    /* renamed from: L */
    public long mo2041L(C5969f fVar, long j) {
        if (fVar == null) {
            throw new IllegalArgumentException("sink == null");
        } else if (j < 0) {
            throw new IllegalArgumentException(outline.m3665A("byteCount < 0: ", j));
        } else if (!this.f22822c) {
            C5969f fVar2 = this.f22820a;
            if (fVar2.f22791b == 0 && this.f22821b.mo2041L(fVar2, IjkMediaMeta.AV_CH_TOP_FRONT_CENTER) == -1) {
                return -1L;
            }
            return this.f22820a.mo2041L(fVar, Math.min(j, this.f22820a.f22791b));
        } else {
            throw new IllegalStateException("closed");
        }
    }

    @Override // tencent.p704vt.BufferedSource
    /* renamed from: N */
    public String mo2080N(long j) {
        if (j >= 0) {
            long j2 = j == RecyclerView.FOREVER_NS ? Long.MAX_VALUE : j + 1;
            long b = m2076b((byte) 10, 0L, j2);
            if (b != -1) {
                return this.f22820a.m2118s0(b);
            }
            if (j2 < RecyclerView.FOREVER_NS && mo2074f(j2) && this.f22820a.m2128k0(j2 - 1) == 13 && mo2074f(1 + j2) && this.f22820a.m2128k0(j2) == 10) {
                return this.f22820a.m2118s0(j2);
            }
            C5969f fVar = new C5969f();
            C5969f fVar2 = this.f22820a;
            fVar2.m2130Q(fVar, 0L, Math.min(32L, fVar2.f22791b));
            StringBuilder T = outline.m3646T("\\n not found: limit=");
            T.append(Math.min(this.f22820a.f22791b, j));
            T.append(" content=");
            T.append(fVar.m2125n0().mo2054k());
            T.append((char) 8230);
            throw new EOFException(T.toString());
        }
        throw new IllegalArgumentException(outline.m3665A("limit < 0: ", j));
    }

    @Override // tencent.p704vt.BufferedSource
    /* renamed from: P */
    public long mo2079P(Sink xVar) {
        long j = 0;
        while (this.f22821b.mo2041L(this.f22820a, IjkMediaMeta.AV_CH_TOP_FRONT_CENTER) != -1) {
            long s = this.f22820a.m2119s();
            if (s > 0) {
                j += s;
                ((C5969f) xVar).mo2042i(this.f22820a, s);
            }
        }
        C5969f fVar = this.f22820a;
        long j2 = fVar.f22791b;
        if (j2 <= 0) {
            return j;
        }
        long j3 = j + j2;
        ((C5969f) xVar).mo2042i(fVar, j2);
        return j3;
    }

    @Override // tencent.p704vt.BufferedSource
    /* renamed from: Z */
    public void mo2078Z(long j) {
        if (!mo2074f(j)) {
            throw new EOFException();
        }
    }

    @Override // tencent.p704vt.BufferedSource
    /* renamed from: a */
    public void mo2077a(long j) {
        if (!this.f22822c) {
            while (j > 0) {
                C5969f fVar = this.f22820a;
                if (fVar.f22791b == 0 && this.f22821b.mo2041L(fVar, IjkMediaMeta.AV_CH_TOP_FRONT_CENTER) == -1) {
                    throw new EOFException();
                }
                long min = Math.min(j, this.f22820a.f22791b);
                this.f22820a.mo2077a(min);
                j -= min;
            }
            return;
        }
        throw new IllegalStateException("closed");
    }

    /* renamed from: b */
    public long m2076b(byte b, long j, long j2) {
        if (this.f22822c) {
            throw new IllegalStateException("closed");
        } else if (j < 0 || j2 < j) {
            throw new IllegalArgumentException(String.format("fromIndex=%s toIndex=%s", Long.valueOf(j), Long.valueOf(j2)));
        } else {
            while (j < j2) {
                long l0 = this.f22820a.m2127l0(b, j, j2);
                if (l0 == -1) {
                    C5969f fVar = this.f22820a;
                    long j3 = fVar.f22791b;
                    if (j3 >= j2 || this.f22821b.mo2041L(fVar, IjkMediaMeta.AV_CH_TOP_FRONT_CENTER) == -1) {
                        break;
                    }
                    j = Math.max(j, j3);
                } else {
                    return l0;
                }
            }
            return -1L;
        }
    }

    @Override // tencent.p704vt.BufferedSource, tencent.p704vt.BufferedSink
    /* renamed from: c */
    public C5969f mo2075c() {
        return this.f22820a;
    }

    @Override // tencent.p704vt.AbstractC5977y, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (!this.f22822c) {
            this.f22822c = true;
            this.f22821b.close();
            this.f22820a.m2129b();
        }
    }

    @Override // tencent.p704vt.AbstractC5977y
    /* renamed from: d */
    public Timeout mo2040d() {
        return this.f22821b.mo2040d();
    }

    @Override // tencent.p704vt.BufferedSource
    /* renamed from: f */
    public boolean mo2074f(long j) {
        C5969f fVar;
        if (j < 0) {
            throw new IllegalArgumentException(outline.m3665A("byteCount < 0: ", j));
        } else if (!this.f22822c) {
            do {
                fVar = this.f22820a;
                if (fVar.f22791b >= j) {
                    return true;
                }
            } while (this.f22821b.mo2041L(fVar, IjkMediaMeta.AV_CH_TOP_FRONT_CENTER) != -1);
            return false;
        } else {
            throw new IllegalStateException("closed");
        }
    }

    @Override // tencent.p704vt.BufferedSource
    /* renamed from: f0 */
    public long mo2073f0(byte b) {
        return m2076b(b, 0L, RecyclerView.FOREVER_NS);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0032, code lost:
        if (r1 == 0) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0049, code lost:
        throw new java.lang.NumberFormatException(java.lang.String.format("Expected leading [0-9a-fA-F] character but was %#x", java.lang.Byte.valueOf(r3)));
     */
    @Override // tencent.p704vt.BufferedSource
    /* renamed from: g0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public long mo2072g0() {
        /*
            r6 = this;
            r0 = 1
            r6.mo2078Z(r0)
            r0 = 0
            r1 = r0
        L7:
            int r2 = r1 + 1
            long r3 = (long) r2
            boolean r3 = r6.mo2074f(r3)
            if (r3 == 0) goto L4a
            tencent.vt.f r3 = r6.f22820a
            long r4 = (long) r1
            byte r3 = r3.m2128k0(r4)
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
            tencent.vt.f r0 = r6.f22820a
            long r0 = r0.mo2072g0()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p704vt.RealBufferedSource.mo2072g0():long");
    }

    @Override // tencent.p704vt.BufferedSource
    /* renamed from: h0 */
    public String mo2071h0(Charset charset) {
        if (charset != null) {
            this.f22820a.mo2086k(this.f22821b);
            return this.f22820a.mo2071h0(charset);
        }
        throw new IllegalArgumentException("charset == null");
    }

    @Override // tencent.p704vt.BufferedSource
    /* renamed from: i0 */
    public InputStream mo2070i0() {
        return new C5976a();
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return !this.f22822c;
    }

    @Override // tencent.p704vt.BufferedSource
    /* renamed from: j0 */
    public int mo2069j0(C5975r rVar) {
        if (!this.f22822c) {
            do {
                int t0 = this.f22820a.m2117t0(rVar, true);
                if (t0 == -1) {
                    return -1;
                }
                if (t0 != -2) {
                    this.f22820a.mo2077a(rVar.f22815a[t0].mo2051o());
                    return t0;
                }
            } while (this.f22821b.mo2041L(this.f22820a, IjkMediaMeta.AV_CH_TOP_FRONT_CENTER) != -1);
            return -1;
        }
        throw new IllegalStateException("closed");
    }

    @Override // tencent.p704vt.BufferedSource
    /* renamed from: m */
    public ByteString mo2068m(long j) {
        if (mo2074f(j)) {
            return this.f22820a.mo2068m(j);
        }
        throw new EOFException();
    }

    /* renamed from: q */
    public void m2067q(byte[] bArr) {
        try {
            mo2078Z(bArr.length);
            this.f22820a.m2124o0(bArr);
        } catch (EOFException e) {
            int i = 0;
            while (true) {
                C5969f fVar = this.f22820a;
                long j = fVar.f22791b;
                if (j > 0) {
                    int m0 = fVar.m2126m0(bArr, i, (int) j);
                    if (m0 != -1) {
                        i += m0;
                    } else {
                        throw new AssertionError();
                    }
                } else {
                    throw e;
                }
            }
        }
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer byteBuffer) {
        C5969f fVar = this.f22820a;
        if (fVar.f22791b == 0 && this.f22821b.mo2041L(fVar, IjkMediaMeta.AV_CH_TOP_FRONT_CENTER) == -1) {
            return -1;
        }
        return this.f22820a.read(byteBuffer);
    }

    @Override // tencent.p704vt.BufferedSource
    public byte readByte() {
        mo2078Z(1L);
        return this.f22820a.readByte();
    }

    @Override // tencent.p704vt.BufferedSource
    public int readInt() {
        mo2078Z(4L);
        return this.f22820a.readInt();
    }

    @Override // tencent.p704vt.BufferedSource
    public short readShort() {
        mo2078Z(2L);
        return this.f22820a.readShort();
    }

    public String toString() {
        StringBuilder T = outline.m3646T("buffer(");
        T.append(this.f22821b);
        T.append(")");
        return T.toString();
    }

    @Override // tencent.p704vt.BufferedSource
    /* renamed from: u */
    public String mo2066u() {
        return mo2080N(RecyclerView.FOREVER_NS);
    }

    @Override // tencent.p704vt.BufferedSource
    /* renamed from: w */
    public byte[] mo2065w() {
        this.f22820a.mo2086k(this.f22821b);
        return this.f22820a.mo2065w();
    }

    @Override // tencent.p704vt.BufferedSource
    /* renamed from: x */
    public int mo2064x() {
        mo2078Z(4L);
        return this.f22820a.mo2064x();
    }

    @Override // tencent.p704vt.BufferedSource
    /* renamed from: z */
    public C5969f mo2063z() {
        return this.f22820a;
    }

    /* compiled from: RealBufferedSource.java */
    /* renamed from: tencent.vt.t$a */
    /* loaded from: classes.dex */
    public class C5976a extends InputStream {
        public C5976a() {
        }

        @Override // java.io.InputStream
        public int available() {
            RealBufferedSource tVar = RealBufferedSource.this;
            if (!tVar.f22822c) {
                return (int) Math.min(tVar.f22820a.f22791b, 2147483647L);
            }
            throw new IOException("closed");
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            RealBufferedSource.this.close();
        }

        @Override // java.io.InputStream
        public int read() {
            RealBufferedSource tVar = RealBufferedSource.this;
            if (!tVar.f22822c) {
                C5969f fVar = tVar.f22820a;
                if (fVar.f22791b == 0 && tVar.f22821b.mo2041L(fVar, IjkMediaMeta.AV_CH_TOP_FRONT_CENTER) == -1) {
                    return -1;
                }
                return RealBufferedSource.this.f22820a.readByte() & 255;
            }
            throw new IOException("closed");
        }

        public String toString() {
            return RealBufferedSource.this + ".inputStream()";
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i, int i2) {
            if (!RealBufferedSource.this.f22822c) {
                C5965a0.m2142b(bArr.length, i, i2);
                RealBufferedSource tVar = RealBufferedSource.this;
                C5969f fVar = tVar.f22820a;
                if (fVar.f22791b == 0 && tVar.f22821b.mo2041L(fVar, IjkMediaMeta.AV_CH_TOP_FRONT_CENTER) == -1) {
                    return -1;
                }
                return RealBufferedSource.this.f22820a.m2126m0(bArr, i, i2);
            }
            throw new IOException("closed");
        }
    }
}
