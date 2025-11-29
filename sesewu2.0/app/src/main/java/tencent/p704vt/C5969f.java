package tencent.p704vt;

import androidx.recyclerview.widget.RecyclerView;
import com.shuyu.gsyvideoplayer.utils.NeuQuant;
import com.umeng.commonsdk.proguard.TType;
import java.io.EOFException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;
import java.util.Objects;
import javax.annotation.Nullable;
import tencent.p583s1.outline;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* compiled from: Buffer.java */
/* renamed from: tencent.vt.f */
/* loaded from: classes.dex */
public final class C5969f implements BufferedSource, BufferedSink, Cloneable, ByteChannel {

    /* renamed from: c */
    public static final byte[] f22789c = {48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 97, 98, 99, 100, 101, 102};
    @Nullable

    /* renamed from: a */
    public Segment f22790a;

    /* renamed from: b */
    public long f22791b;

    /* compiled from: Buffer.java */
    /* renamed from: tencent.vt.f$a */
    /* loaded from: classes.dex */
    public class C5970a extends InputStream {
        public C5970a() {
        }

        @Override // java.io.InputStream
        public int available() {
            return (int) Math.min(C5969f.this.f22791b, 2147483647L);
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // java.io.InputStream
        public int read() {
            C5969f fVar = C5969f.this;
            if (fVar.f22791b > 0) {
                return fVar.readByte() & 255;
            }
            return -1;
        }

        public String toString() {
            return C5969f.this + ".inputStream()";
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i, int i2) {
            return C5969f.this.m2126m0(bArr, i, i2);
        }
    }

    @Override // tencent.p704vt.BufferedSource
    /* renamed from: A */
    public boolean mo2084A() {
        return this.f22791b == 0;
    }

    /* renamed from: A0 */
    public C5969f mo2085l(long j) {
        if (j == 0) {
            m2112y0(48);
            return this;
        }
        int numberOfTrailingZeros = (Long.numberOfTrailingZeros(Long.highestOneBit(j)) / 4) + 1;
        Segment u0 = m2116u0(numberOfTrailingZeros);
        byte[] bArr = u0.f22823a;
        int i = u0.f22825c;
        for (int i2 = (i + numberOfTrailingZeros) - 1; i2 >= i; i2--) {
            bArr[i2] = f22789c[(int) (15 & j)];
            j >>>= 4;
        }
        u0.f22825c += numberOfTrailingZeros;
        this.f22791b += numberOfTrailingZeros;
        return this;
    }

    @Override // tencent.p704vt.BufferedSource
    /* renamed from: B */
    public byte[] mo2083B(long j) {
        C5965a0.m2142b(this.f22791b, 0L, j);
        if (j <= 2147483647L) {
            byte[] bArr = new byte[(int) j];
            m2124o0(bArr);
            return bArr;
        }
        throw new IllegalArgumentException(outline.m3665A("byteCount > Integer.MAX_VALUE: ", j));
    }

    /* renamed from: B0 */
    public C5969f m2136B0(int i) {
        Segment u0 = m2116u0(4);
        byte[] bArr = u0.f22823a;
        int i2 = u0.f22825c;
        int i3 = i2 + 1;
        bArr[i2] = (byte) ((i >>> 24) & NeuQuant.maxnetpos);
        int i4 = i3 + 1;
        bArr[i3] = (byte) ((i >>> 16) & NeuQuant.maxnetpos);
        int i5 = i4 + 1;
        bArr[i4] = (byte) ((i >>> 8) & NeuQuant.maxnetpos);
        bArr[i5] = (byte) (i & NeuQuant.maxnetpos);
        u0.f22825c = i5 + 1;
        this.f22791b += 4;
        return this;
    }

    /* renamed from: C0 */
    public C5969f m2135C0(int i) {
        Segment u0 = m2116u0(2);
        byte[] bArr = u0.f22823a;
        int i2 = u0.f22825c;
        int i3 = i2 + 1;
        bArr[i2] = (byte) ((i >>> 8) & NeuQuant.maxnetpos);
        bArr[i3] = (byte) (i & NeuQuant.maxnetpos);
        u0.f22825c = i3 + 1;
        this.f22791b += 2;
        return this;
    }

    /* renamed from: D0 */
    public C5969f m2134D0(String str, int i, int i2, Charset charset) {
        if (i < 0) {
            throw new IllegalAccessError(outline.m3595w("beginIndex < 0: ", i));
        } else if (i2 < i) {
            throw new IllegalArgumentException(outline.m3590z("endIndex < beginIndex: ", i2, " < ", i));
        } else if (i2 > str.length()) {
            StringBuilder U = outline.m3645U("endIndex > string.length: ", i2, " > ");
            U.append(str.length());
            throw new IllegalArgumentException(U.toString());
        } else if (charset == null) {
            throw new IllegalArgumentException("charset == null");
        } else if (charset.equals(C5965a0.f22780a)) {
            m2132F0(str, i, i2);
            return this;
        } else {
            byte[] bytes = str.substring(i, i2).getBytes(charset);
            m2113x0(bytes, 0, bytes.length);
            return this;
        }
    }

    /* renamed from: E0 */
    public C5969f m2133E0(String str) {
        m2132F0(str, 0, str.length());
        return this;
    }

    /* renamed from: F0 */
    public C5969f m2132F0(String str, int i, int i2) {
        char charAt;
        if (i < 0) {
            throw new IllegalArgumentException(outline.m3595w("beginIndex < 0: ", i));
        } else if (i2 < i) {
            throw new IllegalArgumentException(outline.m3590z("endIndex < beginIndex: ", i2, " < ", i));
        } else if (i2 <= str.length()) {
            while (i < i2) {
                char charAt2 = str.charAt(i);
                if (charAt2 < 128) {
                    Segment u0 = m2116u0(1);
                    byte[] bArr = u0.f22823a;
                    int i3 = u0.f22825c - i;
                    int min = Math.min(i2, 8192 - i3);
                    int i4 = i + 1;
                    bArr[i + i3] = (byte) charAt2;
                    while (true) {
                        i = i4;
                        if (i >= min || (charAt = str.charAt(i)) >= 128) {
                            break;
                        }
                        i4 = i + 1;
                        bArr[i + i3] = (byte) charAt;
                    }
                    int i5 = u0.f22825c;
                    int i6 = (i3 + i) - i5;
                    u0.f22825c = i5 + i6;
                    this.f22791b += i6;
                } else {
                    if (charAt2 < 2048) {
                        m2112y0((charAt2 >> 6) | 192);
                        m2112y0((charAt2 & '?') | RecyclerView.AbstractC0155d0.FLAG_IGNORE);
                    } else if (charAt2 < 55296 || charAt2 > 57343) {
                        m2112y0((charAt2 >> '\f') | 224);
                        m2112y0(((charAt2 >> 6) & 63) | RecyclerView.AbstractC0155d0.FLAG_IGNORE);
                        m2112y0((charAt2 & '?') | RecyclerView.AbstractC0155d0.FLAG_IGNORE);
                    } else {
                        int i7 = i + 1;
                        char charAt3 = i7 < i2 ? str.charAt(i7) : (char) 0;
                        if (charAt2 > 56319 || charAt3 < 56320 || charAt3 > 57343) {
                            m2112y0(63);
                            i = i7;
                        } else {
                            int i8 = (((charAt2 & 10239) << 10) | (9215 & charAt3)) + 65536;
                            m2112y0((i8 >> 18) | 240);
                            m2112y0(((i8 >> 12) & 63) | RecyclerView.AbstractC0155d0.FLAG_IGNORE);
                            m2112y0(((i8 >> 6) & 63) | RecyclerView.AbstractC0155d0.FLAG_IGNORE);
                            m2112y0((i8 & 63) | RecyclerView.AbstractC0155d0.FLAG_IGNORE);
                            i += 2;
                        }
                    }
                    i++;
                }
            }
            return this;
        } else {
            StringBuilder U = outline.m3645U("endIndex > string.length: ", i2, " > ");
            U.append(str.length());
            throw new IllegalArgumentException(U.toString());
        }
    }

    @Override // tencent.p704vt.BufferedSink
    /* renamed from: G */
    public /* bridge */ /* synthetic */ BufferedSink mo2090G(ByteString iVar) {
        m2115v0(iVar);
        return this;
    }

    /* renamed from: G0 */
    public C5969f m2131G0(int i) {
        if (i < 128) {
            m2112y0(i);
        } else if (i < 2048) {
            m2112y0((i >> 6) | 192);
            m2112y0((i & 63) | RecyclerView.AbstractC0155d0.FLAG_IGNORE);
        } else if (i < 65536) {
            if (i < 55296 || i > 57343) {
                m2112y0((i >> 12) | 224);
                m2112y0(((i >> 6) & 63) | RecyclerView.AbstractC0155d0.FLAG_IGNORE);
                m2112y0((i & 63) | RecyclerView.AbstractC0155d0.FLAG_IGNORE);
            } else {
                m2112y0(63);
            }
        } else if (i <= 1114111) {
            m2112y0((i >> 18) | 240);
            m2112y0(((i >> 12) & 63) | RecyclerView.AbstractC0155d0.FLAG_IGNORE);
            m2112y0(((i >> 6) & 63) | RecyclerView.AbstractC0155d0.FLAG_IGNORE);
            m2112y0((i & 63) | RecyclerView.AbstractC0155d0.FLAG_IGNORE);
        } else {
            StringBuilder T = outline.m3646T("Unexpected code point: ");
            T.append(Integer.toHexString(i));
            throw new IllegalArgumentException(T.toString());
        }
        return this;
    }

    @Override // tencent.p704vt.BufferedSource
    /* renamed from: H */
    public short mo2082H() {
        short readShort = readShort();
        Charset charset = C5965a0.f22780a;
        int i = readShort & 65535;
        return (short) (((i & NeuQuant.maxnetpos) << 8) | ((65280 & i) >>> 8));
    }

    @Override // tencent.p704vt.BufferedSink
    /* renamed from: I */
    public BufferedSink mo2089I() {
        return this;
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x003a, code lost:
        r0 = new tencent.p704vt.C5969f().m2111z0(r2);
        r0.m2112y0(r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0046, code lost:
        if (r7 != false) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0048, code lost:
        r0.readByte();
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x004b, code lost:
        r2 = tencent.p583s1.outline.m3646T("Number too large: ");
        r2.append(r0.m2121q0());
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0061, code lost:
        throw new java.lang.NumberFormatException(r2.toString());
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00ae, code lost:
        r15.f22791b -= r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00b4, code lost:
        if (r7 == false) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00b8, code lost:
        return -r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:?, code lost:
        return r2;
     */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x009e  */
    @Override // tencent.p704vt.BufferedSource
    /* renamed from: J */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public long mo2081J() {
        /*
            r15 = this;
            long r0 = r15.f22791b
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto Lb9
            r0 = -922337203685477580(0xf333333333333334, double:-8.390303882365713E246)
            r4 = -7
            r6 = 0
            r7 = r6
            r8 = r7
        L12:
            tencent.vt.u r9 = r15.f22790a
            byte[] r10 = r9.f22823a
            int r11 = r9.f22824b
            int r12 = r9.f22825c
        L1a:
            if (r11 >= r12) goto L92
            r13 = r10[r11]
            r14 = 48
            if (r13 < r14) goto L62
            r14 = 57
            if (r13 > r14) goto L62
            int r14 = 48 - r13
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 < 0) goto L3a
            if (r0 != 0) goto L34
            long r0 = (long) r14
            int r0 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r0 >= 0) goto L34
            goto L3a
        L34:
            r0 = 10
            long r2 = r2 * r0
            long r0 = (long) r14
            long r2 = r2 + r0
            goto L6c
        L3a:
            tencent.vt.f r0 = new tencent.vt.f
            r0.<init>()
            tencent.vt.f r0 = r0.mo2087c0(r2)
            r0.m2112y0(r13)
            if (r7 != 0) goto L4b
            r0.readByte()
        L4b:
            java.lang.NumberFormatException r1 = new java.lang.NumberFormatException
            java.lang.String r2 = "Number too large: "
            java.lang.StringBuilder r2 = tencent.p583s1.outline.m3646T(r2)
            java.lang.String r0 = r0.m2121q0()
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            r1.<init>(r0)
            throw r1
        L62:
            r0 = 45
            if (r13 != r0) goto L76
            if (r6 != 0) goto L76
            r0 = 1
            long r4 = r4 - r0
            r7 = 1
        L6c:
            int r11 = r11 + 1
            int r6 = r6 + 1
            r0 = -922337203685477580(0xf333333333333334, double:-8.390303882365713E246)
            goto L1a
        L76:
            if (r6 == 0) goto L7b
            r0 = 1
            r8 = r0
            goto L92
        L7b:
            java.lang.NumberFormatException r0 = new java.lang.NumberFormatException
            java.lang.String r1 = "Expected leading [0-9] or '-' character but was 0x"
            java.lang.StringBuilder r1 = tencent.p583s1.outline.m3646T(r1)
            java.lang.String r2 = java.lang.Integer.toHexString(r13)
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L92:
            if (r11 != r12) goto L9e
            tencent.vt.u r0 = r9.m2062a()
            r15.f22790a = r0
            tencent.p704vt.SegmentPool.m2058a(r9)
            goto La0
        L9e:
            r9.f22824b = r11
        La0:
            if (r8 != 0) goto Lae
            tencent.vt.u r0 = r15.f22790a
            if (r0 != 0) goto La7
            goto Lae
        La7:
            r0 = -922337203685477580(0xf333333333333334, double:-8.390303882365713E246)
            goto L12
        Lae:
            long r0 = r15.f22791b
            long r4 = (long) r6
            long r0 = r0 - r4
            r15.f22791b = r0
            if (r7 == 0) goto Lb7
            goto Lb8
        Lb7:
            long r2 = -r2
        Lb8:
            return r2
        Lb9:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "size == 0"
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p704vt.C5969f.mo2081J():long");
    }

    @Override // tencent.p704vt.AbstractC5977y
    /* renamed from: L */
    public long mo2041L(C5969f fVar, long j) {
        if (fVar == null) {
            throw new IllegalArgumentException("sink == null");
        } else if (j >= 0) {
            long j2 = this.f22791b;
            if (j2 == 0) {
                return -1L;
            }
            if (j > j2) {
                j = j2;
            }
            fVar.mo2042i(this, j);
            return j;
        } else {
            throw new IllegalArgumentException(outline.m3665A("byteCount < 0: ", j));
        }
    }

    @Override // tencent.p704vt.BufferedSource
    /* renamed from: N */
    public String mo2080N(long j) {
        if (j >= 0) {
            long j2 = RecyclerView.FOREVER_NS;
            if (j != RecyclerView.FOREVER_NS) {
                j2 = j + 1;
            }
            long l0 = m2127l0((byte) 10, 0L, j2);
            if (l0 != -1) {
                return m2118s0(l0);
            }
            if (j2 < this.f22791b && m2128k0(j2 - 1) == 13 && m2128k0(j2) == 10) {
                return m2118s0(j2);
            }
            C5969f fVar = new C5969f();
            m2130Q(fVar, 0L, Math.min(32L, this.f22791b));
            StringBuilder T = outline.m3646T("\\n not found: limit=");
            T.append(Math.min(this.f22791b, j));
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
        long j = this.f22791b;
        if (j > 0) {
            ((C5969f) xVar).mo2042i(this, j);
        }
        return j;
    }

    /* renamed from: Q */
    public final C5969f m2130Q(C5969f fVar, long j, long j2) {
        if (fVar != null) {
            C5965a0.m2142b(this.f22791b, j, j2);
            if (j2 == 0) {
                return this;
            }
            fVar.f22791b += j2;
            Segment uVar = this.f22790a;
            while (true) {
                int i = uVar.f22825c;
                int i2 = uVar.f22824b;
                if (j >= i - i2) {
                    j -= i - i2;
                    uVar = uVar.f22828f;
                }
            }
            while (j2 > 0) {
                Segment c = uVar.m2060c();
                int i3 = (int) (c.f22824b + j);
                c.f22824b = i3;
                c.f22825c = Math.min(i3 + ((int) j2), c.f22825c);
                Segment uVar2 = fVar.f22790a;
                if (uVar2 == null) {
                    c.f22829g = c;
                    c.f22828f = c;
                    fVar.f22790a = c;
                } else {
                    uVar2.f22829g.m2061b(c);
                }
                j2 -= c.f22825c - c.f22824b;
                uVar = uVar.f22828f;
                j = 0;
            }
            return this;
        }
        throw new IllegalArgumentException("out == null");
    }

    @Override // tencent.p704vt.BufferedSource
    /* renamed from: Z */
    public void mo2078Z(long j) {
        if (this.f22791b < j) {
            throw new EOFException();
        }
    }

    @Override // tencent.p704vt.BufferedSource
    /* renamed from: a */
    public void mo2077a(long j) {
        Segment uVar;
        while (j > 0) {
            if (this.f22790a != null) {
                int min = (int) Math.min(j, uVar.f22825c - uVar.f22824b);
                long j2 = min;
                this.f22791b -= j2;
                j -= j2;
                Segment uVar2 = this.f22790a;
                int i = uVar2.f22824b + min;
                uVar2.f22824b = i;
                if (i == uVar2.f22825c) {
                    this.f22790a = uVar2.m2062a();
                    SegmentPool.m2058a(uVar2);
                }
            } else {
                throw new EOFException();
            }
        }
    }

    /* renamed from: b */
    public final void m2129b() {
        try {
            mo2077a(this.f22791b);
        } catch (EOFException e) {
            throw new AssertionError(e);
        }
    }

    @Override // tencent.p704vt.BufferedSink
    /* renamed from: b0 */
    public /* bridge */ /* synthetic */ BufferedSink mo2088b0(String str) {
        m2133E0(str);
        return this;
    }

    @Override // tencent.p704vt.BufferedSource, tencent.p704vt.BufferedSink
    /* renamed from: c */
    public C5969f mo2075c() {
        return this;
    }

    @Override // tencent.p704vt.AbstractC5977y, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // tencent.p704vt.AbstractC5977y
    /* renamed from: d */
    public Timeout mo2040d() {
        return Timeout.f22834d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5969f)) {
            return false;
        }
        C5969f fVar = (C5969f) obj;
        long j = this.f22791b;
        if (j != fVar.f22791b) {
            return false;
        }
        long j2 = 0;
        if (j == 0) {
            return true;
        }
        Segment uVar = this.f22790a;
        Segment uVar2 = fVar.f22790a;
        int i = uVar.f22824b;
        int i2 = uVar2.f22824b;
        while (j2 < this.f22791b) {
            long min = Math.min(uVar.f22825c - i, uVar2.f22825c - i2);
            for (int i3 = 0; i3 < min; i3++) {
                i++;
                i2++;
                if (uVar.f22823a[i] != uVar2.f22823a[i2]) {
                    return false;
                }
            }
            if (i == uVar.f22825c) {
                uVar = uVar.f22828f;
                i = uVar.f22824b;
            }
            if (i2 == uVar2.f22825c) {
                uVar2 = uVar2.f22828f;
                i2 = uVar2.f22824b;
            }
            j2 += min;
        }
        return true;
    }

    @Override // tencent.p704vt.BufferedSource
    /* renamed from: f */
    public boolean mo2074f(long j) {
        return this.f22791b >= j;
    }

    @Override // tencent.p704vt.BufferedSource
    /* renamed from: f0 */
    public long mo2073f0(byte b) {
        return m2127l0(b, 0L, RecyclerView.FOREVER_NS);
    }

    @Override // tencent.p704vt.BufferedSink, tencent.p704vt.Sink, java.io.Flushable
    public void flush() {
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x009b A[EDGE_INSN: B:42:0x009b->B:38:0x009b ?: BREAK  , SYNTHETIC] */
    @Override // tencent.p704vt.BufferedSource
    /* renamed from: g0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public long mo2072g0() {
        /*
            r14 = this;
            long r0 = r14.f22791b
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto La2
            r0 = 0
            r1 = r0
            r4 = r2
        Lb:
            tencent.vt.u r6 = r14.f22790a
            byte[] r7 = r6.f22823a
            int r8 = r6.f22824b
            int r9 = r6.f22825c
        L13:
            if (r8 >= r9) goto L87
            r10 = r7[r8]
            r11 = 48
            if (r10 < r11) goto L22
            r11 = 57
            if (r10 > r11) goto L22
            int r11 = r10 + (-48)
            goto L39
        L22:
            r11 = 97
            if (r10 < r11) goto L2d
            r11 = 102(0x66, float:1.43E-43)
            if (r10 > r11) goto L2d
            int r11 = r10 + (-97)
            goto L37
        L2d:
            r11 = 65
            if (r10 < r11) goto L6c
            r11 = 70
            if (r10 > r11) goto L6c
            int r11 = r10 + (-65)
        L37:
            int r11 = r11 + 10
        L39:
            r12 = -1152921504606846976(0xf000000000000000, double:-3.105036184601418E231)
            long r12 = r12 & r4
            int r12 = (r12 > r2 ? 1 : (r12 == r2 ? 0 : -1))
            if (r12 != 0) goto L49
            r10 = 4
            long r4 = r4 << r10
            long r10 = (long) r11
            long r4 = r4 | r10
            int r8 = r8 + 1
            int r0 = r0 + 1
            goto L13
        L49:
            tencent.vt.f r0 = new tencent.vt.f
            r0.<init>()
            tencent.vt.f r0 = r0.mo2085l(r4)
            r0.m2112y0(r10)
            java.lang.NumberFormatException r1 = new java.lang.NumberFormatException
            java.lang.String r2 = "Number too large: "
            java.lang.StringBuilder r2 = tencent.p583s1.outline.m3646T(r2)
            java.lang.String r0 = r0.m2121q0()
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            r1.<init>(r0)
            throw r1
        L6c:
            if (r0 == 0) goto L70
            r1 = 1
            goto L87
        L70:
            java.lang.NumberFormatException r0 = new java.lang.NumberFormatException
            java.lang.String r1 = "Expected leading [0-9a-fA-F] character but was 0x"
            java.lang.StringBuilder r1 = tencent.p583s1.outline.m3646T(r1)
            java.lang.String r2 = java.lang.Integer.toHexString(r10)
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L87:
            if (r8 != r9) goto L93
            tencent.vt.u r7 = r6.m2062a()
            r14.f22790a = r7
            tencent.p704vt.SegmentPool.m2058a(r6)
            goto L95
        L93:
            r6.f22824b = r8
        L95:
            if (r1 != 0) goto L9b
            tencent.vt.u r6 = r14.f22790a
            if (r6 != 0) goto Lb
        L9b:
            long r1 = r14.f22791b
            long r6 = (long) r0
            long r1 = r1 - r6
            r14.f22791b = r1
            return r4
        La2:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "size == 0"
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p704vt.C5969f.mo2072g0():long");
    }

    @Override // tencent.p704vt.BufferedSource
    /* renamed from: h0 */
    public String mo2071h0(Charset charset) {
        try {
            return m2123p0(this.f22791b, charset);
        } catch (EOFException e) {
            throw new AssertionError(e);
        }
    }

    public int hashCode() {
        Segment uVar = this.f22790a;
        if (uVar == null) {
            return 0;
        }
        int i = 1;
        do {
            int i2 = uVar.f22825c;
            for (int i3 = uVar.f22824b; i3 < i2; i3++) {
                i = (i * 31) + uVar.f22823a[i3];
            }
            uVar = uVar.f22828f;
        } while (uVar != this.f22790a);
        return i;
    }

    @Override // tencent.p704vt.Sink
    /* renamed from: i */
    public void mo2042i(C5969f fVar, long j) {
        Segment uVar;
        if (fVar == null) {
            throw new IllegalArgumentException("source == null");
        } else if (fVar != this) {
            C5965a0.m2142b(fVar.f22791b, 0L, j);
            while (j > 0) {
                Segment uVar2 = fVar.f22790a;
                int i = 0;
                if (j < uVar2.f22825c - uVar2.f22824b) {
                    Segment uVar3 = this.f22790a;
                    Segment uVar4 = uVar3 != null ? uVar3.f22829g : null;
                    if (uVar4 != null && uVar4.f22827e) {
                        if ((uVar4.f22825c + j) - (uVar4.f22826d ? 0 : uVar4.f22824b) <= IjkMediaMeta.AV_CH_TOP_FRONT_CENTER) {
                            uVar2.m2059d(uVar4, (int) j);
                            fVar.f22791b -= j;
                            this.f22791b += j;
                            return;
                        }
                    }
                    int i2 = (int) j;
                    Objects.requireNonNull(uVar2);
                    if (i2 <= 0 || i2 > uVar2.f22825c - uVar2.f22824b) {
                        throw new IllegalArgumentException();
                    }
                    if (i2 >= 1024) {
                        uVar = uVar2.m2060c();
                    } else {
                        uVar = SegmentPool.m2057b();
                        System.arraycopy(uVar2.f22823a, uVar2.f22824b, uVar.f22823a, 0, i2);
                    }
                    uVar.f22825c = uVar.f22824b + i2;
                    uVar2.f22824b += i2;
                    uVar2.f22829g.m2061b(uVar);
                    fVar.f22790a = uVar;
                }
                Segment uVar5 = fVar.f22790a;
                long j2 = uVar5.f22825c - uVar5.f22824b;
                fVar.f22790a = uVar5.m2062a();
                Segment uVar6 = this.f22790a;
                if (uVar6 == null) {
                    this.f22790a = uVar5;
                    uVar5.f22829g = uVar5;
                    uVar5.f22828f = uVar5;
                } else {
                    uVar6.f22829g.m2061b(uVar5);
                    Segment uVar7 = uVar5.f22829g;
                    if (uVar7 == uVar5) {
                        throw new IllegalStateException();
                    } else if (uVar7.f22827e) {
                        int i3 = uVar5.f22825c - uVar5.f22824b;
                        int i4 = 8192 - uVar7.f22825c;
                        if (!uVar7.f22826d) {
                            i = uVar7.f22824b;
                        }
                        if (i3 <= i4 + i) {
                            uVar5.m2059d(uVar7, i3);
                            uVar5.m2062a();
                            SegmentPool.m2058a(uVar5);
                        }
                    }
                }
                fVar.f22791b -= j2;
                this.f22791b += j2;
                j -= j2;
            }
        } else {
            throw new IllegalArgumentException("source == this");
        }
    }

    @Override // tencent.p704vt.BufferedSource
    /* renamed from: i0 */
    public InputStream mo2070i0() {
        return new C5970a();
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return true;
    }

    @Override // tencent.p704vt.BufferedSource
    /* renamed from: j0 */
    public int mo2069j0(C5975r rVar) {
        int t0 = m2117t0(rVar, false);
        if (t0 == -1) {
            return -1;
        }
        try {
            mo2077a(rVar.f22815a[t0].mo2051o());
            return t0;
        } catch (EOFException unused) {
            throw new AssertionError();
        }
    }

    @Override // tencent.p704vt.BufferedSink
    /* renamed from: k */
    public long mo2086k(AbstractC5977y yVar) {
        if (yVar != null) {
            long j = 0;
            while (true) {
                long L = yVar.mo2041L(this, IjkMediaMeta.AV_CH_TOP_FRONT_CENTER);
                if (L == -1) {
                    return j;
                }
                j += L;
            }
        } else {
            throw new IllegalArgumentException("source == null");
        }
    }

    /* renamed from: k0 */
    public final byte m2128k0(long j) {
        int i;
        C5965a0.m2142b(this.f22791b, j, 1L);
        long j2 = this.f22791b;
        if (j2 - j > j) {
            Segment uVar = this.f22790a;
            while (true) {
                int i2 = uVar.f22825c;
                int i3 = uVar.f22824b;
                long j3 = i2 - i3;
                if (j < j3) {
                    return uVar.f22823a[i3 + ((int) j)];
                }
                j -= j3;
                uVar = uVar.f22828f;
            }
        } else {
            long j4 = j - j2;
            Segment uVar2 = this.f22790a;
            do {
                uVar2 = uVar2.f22829g;
                int i4 = uVar2.f22825c;
                i = uVar2.f22824b;
                j4 += i4 - i;
            } while (j4 < 0);
            return uVar2.f22823a[i + ((int) j4)];
        }
    }

    /* renamed from: l0 */
    public long m2127l0(byte b, long j, long j2) {
        Segment uVar;
        long j3 = 0;
        if (j < 0 || j2 < j) {
            throw new IllegalArgumentException(String.format("size=%s fromIndex=%s toIndex=%s", Long.valueOf(this.f22791b), Long.valueOf(j), Long.valueOf(j2)));
        }
        long j4 = this.f22791b;
        long j5 = j2 > j4 ? j4 : j2;
        if (j == j5 || (uVar = this.f22790a) == null) {
            return -1L;
        }
        if (j4 - j < j) {
            while (j4 > j) {
                uVar = uVar.f22829g;
                j4 -= uVar.f22825c - uVar.f22824b;
            }
        } else {
            while (true) {
                long j6 = (uVar.f22825c - uVar.f22824b) + j3;
                if (j6 >= j) {
                    break;
                }
                uVar = uVar.f22828f;
                j3 = j6;
            }
            j4 = j3;
        }
        long j7 = j;
        while (j4 < j5) {
            byte[] bArr = uVar.f22823a;
            int min = (int) Math.min(uVar.f22825c, (uVar.f22824b + j5) - j4);
            for (int i = (int) ((uVar.f22824b + j7) - j4); i < min; i++) {
                if (bArr[i] == b) {
                    return (i - uVar.f22824b) + j4;
                }
            }
            j4 += uVar.f22825c - uVar.f22824b;
            uVar = uVar.f22828f;
            j7 = j4;
        }
        return -1L;
    }

    @Override // tencent.p704vt.BufferedSource
    /* renamed from: m */
    public ByteString mo2068m(long j) {
        return new ByteString(mo2083B(j));
    }

    /* renamed from: m0 */
    public int m2126m0(byte[] bArr, int i, int i2) {
        C5965a0.m2142b(bArr.length, i, i2);
        Segment uVar = this.f22790a;
        if (uVar == null) {
            return -1;
        }
        int min = Math.min(i2, uVar.f22825c - uVar.f22824b);
        System.arraycopy(uVar.f22823a, uVar.f22824b, bArr, i, min);
        int i3 = uVar.f22824b + min;
        uVar.f22824b = i3;
        this.f22791b -= min;
        if (i3 == uVar.f22825c) {
            this.f22790a = uVar.m2062a();
            SegmentPool.m2058a(uVar);
        }
        return min;
    }

    /* renamed from: n0 */
    public ByteString m2125n0() {
        return new ByteString(mo2065w());
    }

    /* renamed from: o0 */
    public void m2124o0(byte[] bArr) {
        int i = 0;
        while (i < bArr.length) {
            int m0 = m2126m0(bArr, i, bArr.length - i);
            if (m0 != -1) {
                i += m0;
            } else {
                throw new EOFException();
            }
        }
    }

    /* renamed from: p0 */
    public String m2123p0(long j, Charset charset) {
        C5965a0.m2142b(this.f22791b, 0L, j);
        if (charset == null) {
            throw new IllegalArgumentException("charset == null");
        } else if (j > 2147483647L) {
            throw new IllegalArgumentException(outline.m3665A("byteCount > Integer.MAX_VALUE: ", j));
        } else if (j == 0) {
            return "";
        } else {
            Segment uVar = this.f22790a;
            if (uVar.f22824b + j > uVar.f22825c) {
                return new String(mo2083B(j), charset);
            }
            String str = new String(uVar.f22823a, uVar.f22824b, (int) j, charset);
            int i = (int) (uVar.f22824b + j);
            uVar.f22824b = i;
            this.f22791b -= j;
            if (i == uVar.f22825c) {
                this.f22790a = uVar.m2062a();
                SegmentPool.m2058a(uVar);
            }
            return str;
        }
    }

    /* renamed from: q */
    public C5969f clone() {
        C5969f fVar = new C5969f();
        if (this.f22791b == 0) {
            return fVar;
        }
        Segment c = this.f22790a.m2060c();
        fVar.f22790a = c;
        c.f22829g = c;
        c.f22828f = c;
        Segment uVar = this.f22790a;
        while (true) {
            uVar = uVar.f22828f;
            if (uVar != this.f22790a) {
                fVar.f22790a.f22829g.m2061b(uVar.m2060c());
            } else {
                fVar.f22791b = this.f22791b;
                return fVar;
            }
        }
    }

    /* renamed from: q0 */
    public String m2121q0() {
        try {
            return m2123p0(this.f22791b, C5965a0.f22780a);
        } catch (EOFException e) {
            throw new AssertionError(e);
        }
    }

    /* renamed from: r0 */
    public int m2120r0() {
        int i;
        int i2;
        int i3;
        if (this.f22791b != 0) {
            byte k0 = m2128k0(0L);
            if ((k0 & 128) == 0) {
                i3 = k0 & Byte.MAX_VALUE;
                i = 0;
                i2 = 1;
            } else if ((k0 & 224) == 192) {
                i3 = k0 & 31;
                i2 = 2;
                i = 128;
            } else if ((k0 & 240) == 224) {
                i3 = k0 & TType.f4285m;
                i2 = 3;
                i = 2048;
            } else if ((k0 & 248) == 240) {
                i3 = k0 & 7;
                i2 = 4;
                i = 65536;
            } else {
                mo2077a(1L);
                return 65533;
            }
            long j = i2;
            if (this.f22791b >= j) {
                for (int i4 = 1; i4 < i2; i4++) {
                    long j2 = i4;
                    byte k02 = m2128k0(j2);
                    if ((k02 & 192) == 128) {
                        i3 = (i3 << 6) | (k02 & 63);
                    } else {
                        mo2077a(j2);
                        return 65533;
                    }
                }
                mo2077a(j);
                if (i3 > 1114111) {
                    return 65533;
                }
                if ((i3 < 55296 || i3 > 57343) && i3 >= i) {
                    return i3;
                }
                return 65533;
            }
            StringBuilder U = outline.m3645U("size < ", i2, ": ");
            U.append(this.f22791b);
            U.append(" (to read code point prefixed 0x");
            U.append(Integer.toHexString(k0));
            U.append(")");
            throw new EOFException(U.toString());
        }
        throw new EOFException();
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer byteBuffer) {
        Segment uVar = this.f22790a;
        if (uVar == null) {
            return -1;
        }
        int min = Math.min(byteBuffer.remaining(), uVar.f22825c - uVar.f22824b);
        byteBuffer.put(uVar.f22823a, uVar.f22824b, min);
        int i = uVar.f22824b + min;
        uVar.f22824b = i;
        this.f22791b -= min;
        if (i == uVar.f22825c) {
            this.f22790a = uVar.m2062a();
            SegmentPool.m2058a(uVar);
        }
        return min;
    }

    @Override // tencent.p704vt.BufferedSource
    public byte readByte() {
        long j = this.f22791b;
        if (j != 0) {
            Segment uVar = this.f22790a;
            int i = uVar.f22824b;
            int i2 = uVar.f22825c;
            int i3 = i + 1;
            byte b = uVar.f22823a[i];
            this.f22791b = j - 1;
            if (i3 == i2) {
                this.f22790a = uVar.m2062a();
                SegmentPool.m2058a(uVar);
            } else {
                uVar.f22824b = i3;
            }
            return b;
        }
        throw new IllegalStateException("size == 0");
    }

    @Override // tencent.p704vt.BufferedSource
    public int readInt() {
        long j = this.f22791b;
        if (j >= 4) {
            Segment uVar = this.f22790a;
            int i = uVar.f22824b;
            int i2 = uVar.f22825c;
            if (i2 - i < 4) {
                return ((readByte() & 255) << 24) | ((readByte() & 255) << 16) | ((readByte() & 255) << 8) | (readByte() & 255);
            }
            byte[] bArr = uVar.f22823a;
            int i3 = i + 1;
            int i4 = i3 + 1;
            int i5 = ((bArr[i] & 255) << 24) | ((bArr[i3] & 255) << 16);
            int i6 = i4 + 1;
            int i7 = i5 | ((bArr[i4] & 255) << 8);
            int i8 = i6 + 1;
            int i9 = i7 | (bArr[i6] & 255);
            this.f22791b = j - 4;
            if (i8 == i2) {
                this.f22790a = uVar.m2062a();
                SegmentPool.m2058a(uVar);
            } else {
                uVar.f22824b = i8;
            }
            return i9;
        }
        StringBuilder T = outline.m3646T("size < 4: ");
        T.append(this.f22791b);
        throw new IllegalStateException(T.toString());
    }

    @Override // tencent.p704vt.BufferedSource
    public short readShort() {
        long j = this.f22791b;
        if (j >= 2) {
            Segment uVar = this.f22790a;
            int i = uVar.f22824b;
            int i2 = uVar.f22825c;
            if (i2 - i < 2) {
                return (short) (((readByte() & 255) << 8) | (readByte() & 255));
            }
            byte[] bArr = uVar.f22823a;
            int i3 = i + 1;
            int i4 = i3 + 1;
            int i5 = ((bArr[i] & 255) << 8) | (bArr[i3] & 255);
            this.f22791b = j - 2;
            if (i4 == i2) {
                this.f22790a = uVar.m2062a();
                SegmentPool.m2058a(uVar);
            } else {
                uVar.f22824b = i4;
            }
            return (short) i5;
        }
        StringBuilder T = outline.m3646T("size < 2: ");
        T.append(this.f22791b);
        throw new IllegalStateException(T.toString());
    }

    /* renamed from: s */
    public final long m2119s() {
        long j = this.f22791b;
        if (j == 0) {
            return 0L;
        }
        Segment uVar = this.f22790a.f22829g;
        int i = uVar.f22825c;
        return (i >= 8192 || !uVar.f22827e) ? j : j - (i - uVar.f22824b);
    }

    /* renamed from: s0 */
    public String m2118s0(long j) {
        if (j > 0) {
            long j2 = j - 1;
            if (m2128k0(j2) == 13) {
                String p0 = m2123p0(j2, C5965a0.f22780a);
                mo2077a(2L);
                return p0;
            }
        }
        String p02 = m2123p0(j, C5965a0.f22780a);
        mo2077a(1L);
        return p02;
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0055, code lost:
        if (r19 == false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0057, code lost:
        return r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0058, code lost:
        return r11;
     */
    /* renamed from: t0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int m2117t0(tencent.p704vt.C5975r r18, boolean r19) {
        /*
            Method dump skipped, instructions count: 161
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p704vt.C5969f.m2117t0(tencent.vt.r, boolean):int");
    }

    public String toString() {
        ByteString iVar;
        long j = this.f22791b;
        if (j <= 2147483647L) {
            int i = (int) j;
            if (i == 0) {
                iVar = ByteString.f22793d;
            } else {
                iVar = new SegmentedByteString(this, i);
            }
            return iVar.toString();
        }
        StringBuilder T = outline.m3646T("size > Integer.MAX_VALUE: ");
        T.append(this.f22791b);
        throw new IllegalArgumentException(T.toString());
    }

    @Override // tencent.p704vt.BufferedSource
    /* renamed from: u */
    public String mo2066u() {
        return mo2080N(RecyclerView.FOREVER_NS);
    }

    /* renamed from: u0 */
    public Segment m2116u0(int i) {
        if (i < 1 || i > 8192) {
            throw new IllegalArgumentException();
        }
        Segment uVar = this.f22790a;
        if (uVar == null) {
            Segment b = SegmentPool.m2057b();
            this.f22790a = b;
            b.f22829g = b;
            b.f22828f = b;
            return b;
        }
        Segment uVar2 = uVar.f22829g;
        if (uVar2.f22825c + i <= 8192 && uVar2.f22827e) {
            return uVar2;
        }
        Segment b2 = SegmentPool.m2057b();
        uVar2.m2061b(b2);
        return b2;
    }

    /* renamed from: v0 */
    public C5969f m2115v0(ByteString iVar) {
        if (iVar != null) {
            iVar.mo2046t(this);
            return this;
        }
        throw new IllegalArgumentException("byteString == null");
    }

    @Override // tencent.p704vt.BufferedSource
    /* renamed from: w */
    public byte[] mo2065w() {
        try {
            return mo2083B(this.f22791b);
        } catch (EOFException e) {
            throw new AssertionError(e);
        }
    }

    /* renamed from: w0 */
    public C5969f m2114w0(byte[] bArr) {
        if (bArr != null) {
            m2113x0(bArr, 0, bArr.length);
            return this;
        }
        throw new IllegalArgumentException("source == null");
    }

    @Override // tencent.p704vt.BufferedSink
    public /* bridge */ /* synthetic */ BufferedSink write(byte[] bArr) {
        m2114w0(bArr);
        return this;
    }

    @Override // tencent.p704vt.BufferedSink
    public /* bridge */ /* synthetic */ BufferedSink writeByte(int i) {
        m2112y0(i);
        return this;
    }

    @Override // tencent.p704vt.BufferedSink
    public /* bridge */ /* synthetic */ BufferedSink writeInt(int i) {
        m2136B0(i);
        return this;
    }

    @Override // tencent.p704vt.BufferedSink
    public /* bridge */ /* synthetic */ BufferedSink writeShort(int i) {
        m2135C0(i);
        return this;
    }

    @Override // tencent.p704vt.BufferedSource
    /* renamed from: x */
    public int mo2064x() {
        int readInt = readInt();
        Charset charset = C5965a0.f22780a;
        return ((readInt & NeuQuant.maxnetpos) << 24) | (((-16777216) & readInt) >>> 24) | ((16711680 & readInt) >>> 8) | ((65280 & readInt) << 8);
    }

    /* renamed from: x0 */
    public C5969f m2113x0(byte[] bArr, int i, int i2) {
        if (bArr != null) {
            long j = i2;
            C5965a0.m2142b(bArr.length, i, j);
            int i3 = i2 + i;
            while (i < i3) {
                Segment u0 = m2116u0(1);
                int min = Math.min(i3 - i, 8192 - u0.f22825c);
                System.arraycopy(bArr, i, u0.f22823a, u0.f22825c, min);
                i += min;
                u0.f22825c += min;
            }
            this.f22791b += j;
            return this;
        }
        throw new IllegalArgumentException("source == null");
    }

    /* renamed from: y0 */
    public C5969f m2112y0(int i) {
        Segment u0 = m2116u0(1);
        byte[] bArr = u0.f22823a;
        int i2 = u0.f22825c;
        u0.f22825c = i2 + 1;
        bArr[i2] = (byte) i;
        this.f22791b++;
        return this;
    }

    @Override // tencent.p704vt.BufferedSource
    /* renamed from: z */
    public C5969f mo2063z() {
        return this;
    }

    /* renamed from: z0 */
    public C5969f mo2087c0(long j) {
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i == 0) {
            m2112y0(48);
            return this;
        }
        boolean z = false;
        int i2 = 1;
        if (i < 0) {
            j = -j;
            if (j < 0) {
                m2133E0("-9223372036854775808");
                return this;
            }
            z = true;
        }
        if (j >= 100000000) {
            i2 = j < 1000000000000L ? j < 10000000000L ? j < 1000000000 ? 9 : 10 : j < 100000000000L ? 11 : 12 : j < 1000000000000000L ? j < 10000000000000L ? 13 : j < 100000000000000L ? 14 : 15 : j < 100000000000000000L ? j < 10000000000000000L ? 16 : 17 : j < 1000000000000000000L ? 18 : 19;
        } else if (j >= 10000) {
            i2 = j < 1000000 ? j < 100000 ? 5 : 6 : j < 10000000 ? 7 : 8;
        } else if (j >= 100) {
            i2 = j < 1000 ? 3 : 4;
        } else if (j >= 10) {
            i2 = 2;
        }
        if (z) {
            i2++;
        }
        Segment u0 = m2116u0(i2);
        byte[] bArr = u0.f22823a;
        int i3 = u0.f22825c + i2;
        while (j != 0) {
            i3--;
            bArr[i3] = f22789c[(int) (j % 10)];
            j /= 10;
        }
        if (z) {
            bArr[i3 - 1] = 45;
        }
        u0.f22825c += i2;
        this.f22791b += i2;
        return this;
    }

    @Override // tencent.p704vt.BufferedSink
    public /* bridge */ /* synthetic */ BufferedSink write(byte[] bArr, int i, int i2) {
        m2113x0(bArr, i, i2);
        return this;
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(ByteBuffer byteBuffer) {
        if (byteBuffer != null) {
            int remaining = byteBuffer.remaining();
            int i = remaining;
            while (i > 0) {
                Segment u0 = m2116u0(1);
                int min = Math.min(i, 8192 - u0.f22825c);
                byteBuffer.get(u0.f22823a, u0.f22825c, min);
                i -= min;
                u0.f22825c += min;
            }
            this.f22791b += remaining;
            return remaining;
        }
        throw new IllegalArgumentException("source == null");
    }
}
