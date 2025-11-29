package p462d;

import com.autonavi.amap.mapcore.tools.GlMapUtil;
import com.tencent.imsdk.TIMImageElem;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import javax.annotation.Nullable;
import org.apache.mina.proxy.handlers.socks.SocksProxyConstants;

/* renamed from: d.c */
/* loaded from: classes2.dex */
public final class Buffer implements BufferedSink, BufferedSource, Cloneable {

    /* renamed from: c */
    private static final byte[] f26225c = {48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 97, 98, 99, 100, 101, 102};
    @Nullable

    /* renamed from: a */
    Segment f26226a;

    /* renamed from: b */
    long f26227b;

    @Override // p462d.BufferedSink, p462d.BufferedSource
    /* renamed from: b */
    public Buffer mo224b() {
        return this;
    }

    /* renamed from: c */
    public Buffer mo233x() {
        return this;
    }

    @Override // p462d.Sink, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // p462d.BufferedSink, p462d.Sink, java.io.Flushable
    public void flush() {
    }

    /* renamed from: a */
    public long m312a() {
        return this.f26227b;
    }

    @Override // p462d.BufferedSource
    /* renamed from: d */
    public boolean mo221d() {
        return this.f26227b == 0;
    }

    @Override // p462d.BufferedSource
    /* renamed from: a */
    public void mo230a(long j) throws EOFException {
        if (this.f26227b < j) {
            throw new EOFException();
        }
    }

    @Override // p462d.BufferedSource
    /* renamed from: b */
    public boolean mo223b(long j) {
        return this.f26227b >= j;
    }

    @Override // p462d.BufferedSource
    /* renamed from: e */
    public InputStream mo219e() {
        return new InputStream() { // from class: d.c.1
            @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
            public void close() {
            }

            @Override // java.io.InputStream
            public int read() {
                if (Buffer.this.f26227b > 0) {
                    return Buffer.this.mo217g() & SocksProxyConstants.NO_ACCEPTABLE_AUTH_METHOD;
                }
                return -1;
            }

            @Override // java.io.InputStream
            public int read(byte[] bArr, int i, int i2) {
                return Buffer.this.m303a(bArr, i, i2);
            }

            @Override // java.io.InputStream
            public int available() {
                return (int) Math.min(Buffer.this.f26227b, 2147483647L);
            }

            public String toString() {
                return Buffer.this + ".inputStream()";
            }
        };
    }

    /* renamed from: a */
    public Buffer m307a(Buffer cVar, long j, long j2) {
        if (cVar != null) {
            C6835u.m173a(this.f26227b, j, j2);
            if (j2 == 0) {
                return this;
            }
            cVar.f26227b += j2;
            Segment oVar = this.f26226a;
            while (j >= oVar.f26260c - oVar.f26259b) {
                j -= oVar.f26260c - oVar.f26259b;
                oVar = oVar.f26263f;
            }
            while (j2 > 0) {
                Segment oVar2 = new Segment(oVar);
                oVar2.f26259b = (int) (oVar2.f26259b + j);
                oVar2.f26260c = Math.min(oVar2.f26259b + ((int) j2), oVar2.f26260c);
                Segment oVar3 = cVar.f26226a;
                if (oVar3 == null) {
                    oVar2.f26264g = oVar2;
                    oVar2.f26263f = oVar2;
                    cVar.f26226a = oVar2;
                } else {
                    oVar3.f26264g.m204a(oVar2);
                }
                j2 -= oVar2.f26260c - oVar2.f26259b;
                oVar = oVar.f26263f;
                j = 0;
            }
            return this;
        }
        throw new IllegalArgumentException("out == null");
    }

    /* renamed from: f */
    public long m293f() {
        long j = this.f26227b;
        if (j == 0) {
            return 0L;
        }
        Segment oVar = this.f26226a.f26264g;
        return (oVar.f26260c >= 8192 || !oVar.f26262e) ? j : j - (oVar.f26260c - oVar.f26259b);
    }

    @Override // p462d.BufferedSource
    /* renamed from: g */
    public byte mo217g() {
        if (this.f26227b != 0) {
            Segment oVar = this.f26226a;
            int i = oVar.f26259b;
            int i2 = oVar.f26260c;
            int i3 = i + 1;
            byte b = oVar.f26258a[i];
            this.f26227b--;
            if (i3 == i2) {
                this.f26226a = oVar.m206a();
                SegmentPool.m200a(oVar);
            } else {
                oVar.f26259b = i3;
            }
            return b;
        }
        throw new IllegalStateException("size == 0");
    }

    /* renamed from: c */
    public byte m297c(long j) {
        C6835u.m173a(this.f26227b, j, 1L);
        Segment oVar = this.f26226a;
        while (true) {
            long j2 = oVar.f26260c - oVar.f26259b;
            if (j < j2) {
                return oVar.f26258a[oVar.f26259b + ((int) j)];
            }
            j -= j2;
            oVar = oVar.f26263f;
        }
    }

    @Override // p462d.BufferedSource
    /* renamed from: h */
    public short mo216h() {
        if (this.f26227b >= 2) {
            Segment oVar = this.f26226a;
            int i = oVar.f26259b;
            int i2 = oVar.f26260c;
            if (i2 - i < 2) {
                return (short) (((mo217g() & SocksProxyConstants.NO_ACCEPTABLE_AUTH_METHOD) << 8) | (mo217g() & SocksProxyConstants.NO_ACCEPTABLE_AUTH_METHOD));
            }
            byte[] bArr = oVar.f26258a;
            int i3 = i + 1;
            int i4 = i3 + 1;
            int i5 = ((bArr[i] & SocksProxyConstants.NO_ACCEPTABLE_AUTH_METHOD) << 8) | (bArr[i3] & SocksProxyConstants.NO_ACCEPTABLE_AUTH_METHOD);
            this.f26227b -= 2;
            if (i4 == i2) {
                this.f26226a = oVar.m206a();
                SegmentPool.m200a(oVar);
            } else {
                oVar.f26259b = i4;
            }
            return (short) i5;
        }
        throw new IllegalStateException("size < 2: " + this.f26227b);
    }

    @Override // p462d.BufferedSource
    /* renamed from: i */
    public int mo214i() {
        if (this.f26227b >= 4) {
            Segment oVar = this.f26226a;
            int i = oVar.f26259b;
            int i2 = oVar.f26260c;
            if (i2 - i < 4) {
                return ((mo217g() & SocksProxyConstants.NO_ACCEPTABLE_AUTH_METHOD) << 24) | ((mo217g() & SocksProxyConstants.NO_ACCEPTABLE_AUTH_METHOD) << 16) | ((mo217g() & SocksProxyConstants.NO_ACCEPTABLE_AUTH_METHOD) << 8) | (mo217g() & SocksProxyConstants.NO_ACCEPTABLE_AUTH_METHOD);
            }
            byte[] bArr = oVar.f26258a;
            int i3 = i + 1;
            int i4 = i3 + 1;
            int i5 = ((bArr[i] & SocksProxyConstants.NO_ACCEPTABLE_AUTH_METHOD) << 24) | ((bArr[i3] & SocksProxyConstants.NO_ACCEPTABLE_AUTH_METHOD) << 16);
            int i6 = i4 + 1;
            int i7 = i5 | ((bArr[i4] & SocksProxyConstants.NO_ACCEPTABLE_AUTH_METHOD) << 8);
            int i8 = i6 + 1;
            int i9 = i7 | (bArr[i6] & SocksProxyConstants.NO_ACCEPTABLE_AUTH_METHOD);
            this.f26227b -= 4;
            if (i8 == i2) {
                this.f26226a = oVar.m206a();
                SegmentPool.m200a(oVar);
            } else {
                oVar.f26259b = i8;
            }
            return i9;
        }
        throw new IllegalStateException("size < 4: " + this.f26227b);
    }

    /* renamed from: j */
    public long m288j() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        if (this.f26227b >= 8) {
            Segment oVar = this.f26226a;
            int i8 = oVar.f26259b;
            int i9 = oVar.f26260c;
            if (i9 - i8 < 8) {
                return ((mo214i() & 4294967295L) << 32) | (4294967295L & mo214i());
            }
            byte[] bArr = oVar.f26258a;
            int i10 = i8 + 1 + 1 + 1 + 1 + 1 + 1 + 1 + 1;
            long j = (bArr[i7] & 255) | ((bArr[i8] & 255) << 56) | ((bArr[i] & 255) << 48) | ((bArr[i2] & 255) << 40) | ((bArr[i3] & 255) << 32) | ((bArr[i4] & 255) << 24) | ((bArr[i5] & 255) << 16) | ((bArr[i6] & 255) << 8);
            this.f26227b -= 8;
            if (i10 == i9) {
                this.f26226a = oVar.m206a();
                SegmentPool.m200a(oVar);
            } else {
                oVar.f26259b = i10;
            }
            return j;
        }
        throw new IllegalStateException("size < 8: " + this.f26227b);
    }

    @Override // p462d.BufferedSource
    /* renamed from: k */
    public short mo212k() {
        return C6835u.m171a(mo216h());
    }

    @Override // p462d.BufferedSource
    /* renamed from: l */
    public int mo211l() {
        return C6835u.m175a(mo214i());
    }

    @Override // p462d.BufferedSource
    /* renamed from: m */
    public long mo210m() {
        return C6835u.m174a(m288j());
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00a6 A[EDGE_INSN: B:42:0x00a6->B:37:0x00a6 ?: BREAK  , SYNTHETIC] */
    @Override // p462d.BufferedSource
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public long mo209n() {
        /*
            r15 = this;
            long r0 = r15.f26227b
            r2 = 0
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 == 0) goto L_0x00ad
            r0 = 0
            r4 = r2
            r1 = 0
        L_0x000b:
            d.o r6 = r15.f26226a
            byte[] r7 = r6.f26258a
            int r8 = r6.f26259b
            int r9 = r6.f26260c
        L_0x0013:
            if (r8 >= r9) goto L_0x0092
            r10 = r7[r8]
            r11 = 48
            if (r10 < r11) goto L_0x0022
            r11 = 57
            if (r10 > r11) goto L_0x0022
            int r11 = r10 + (-48)
            goto L_0x003b
        L_0x0022:
            r11 = 97
            if (r10 < r11) goto L_0x002f
            r11 = 102(0x66, float:1.43E-43)
            if (r10 > r11) goto L_0x002f
            int r11 = r10 + (-97)
            int r11 = r11 + 10
            goto L_0x003b
        L_0x002f:
            r11 = 65
            if (r10 < r11) goto L_0x0073
            r11 = 70
            if (r10 > r11) goto L_0x0073
            int r11 = r10 + (-65)
            int r11 = r11 + 10
        L_0x003b:
            r12 = -1152921504606846976(0xf000000000000000, double:-3.105036184601418E231)
            long r12 = r12 & r4
            int r14 = (r12 > r2 ? 1 : (r12 == r2 ? 0 : -1))
            if (r14 != 0) goto L_0x004b
            r10 = 4
            long r4 = r4 << r10
            long r10 = (long) r11
            long r4 = r4 | r10
            int r8 = r8 + 1
            int r1 = r1 + 1
            goto L_0x0013
        L_0x004b:
            d.c r0 = new d.c
            r0.<init>()
            d.c r0 = r0.mo236n(r4)
            d.c r0 = r0.mo237k(r10)
            java.lang.NumberFormatException r1 = new java.lang.NumberFormatException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "Number too large: "
            r2.append(r3)
            java.lang.String r0 = r0.m282p()
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            r1.<init>(r0)
            throw r1
        L_0x0073:
            if (r1 == 0) goto L_0x0077
            r0 = 1
            goto L_0x0092
        L_0x0077:
            java.lang.NumberFormatException r0 = new java.lang.NumberFormatException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "Expected leading [0-9a-fA-F] character but was 0x"
            r1.append(r2)
            java.lang.String r2 = java.lang.Integer.toHexString(r10)
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L_0x0092:
            if (r8 != r9) goto L_0x009e
            d.o r7 = r6.m206a()
            r15.f26226a = r7
            p462d.SegmentPool.m200a(r6)
            goto L_0x00a0
        L_0x009e:
            r6.f26259b = r8
        L_0x00a0:
            if (r0 != 0) goto L_0x00a6
            d.o r6 = r15.f26226a
            if (r6 != 0) goto L_0x000b
        L_0x00a6:
            long r2 = r15.f26227b
            long r0 = (long) r1
            long r2 = r2 - r0
            r15.f26227b = r2
            return r4
        L_0x00ad:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "size == 0"
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p462d.Buffer.mo209n():long");
    }

    /* renamed from: o */
    public ByteString m283o() {
        return new ByteString(mo207s());
    }

    @Override // p462d.BufferedSource
    /* renamed from: d */
    public ByteString mo220d(long j) throws EOFException {
        return new ByteString(mo215h(j));
    }

    @Override // p462d.BufferedSource
    /* renamed from: a */
    public long mo227a(Sink rVar) throws IOException {
        long j = this.f26227b;
        if (j > 0) {
            rVar.write(this, j);
        }
        return j;
    }

    /* renamed from: p */
    public String m282p() {
        try {
            return m308a(this.f26227b, C6835u.f26273a);
        } catch (EOFException e) {
            throw new AssertionError(e);
        }
    }

    @Override // p462d.BufferedSource
    /* renamed from: e */
    public String mo218e(long j) throws EOFException {
        return m308a(j, C6835u.f26273a);
    }

    @Override // p462d.BufferedSource
    /* renamed from: a */
    public String mo226a(Charset charset) {
        try {
            return m308a(this.f26227b, charset);
        } catch (EOFException e) {
            throw new AssertionError(e);
        }
    }

    /* renamed from: a */
    public String m308a(long j, Charset charset) throws EOFException {
        C6835u.m173a(this.f26227b, 0L, j);
        if (charset == null) {
            throw new IllegalArgumentException("charset == null");
        } else if (j > 2147483647L) {
            throw new IllegalArgumentException("byteCount > Integer.MAX_VALUE: " + j);
        } else if (j == 0) {
            return "";
        } else {
            Segment oVar = this.f26226a;
            if (oVar.f26259b + j > oVar.f26260c) {
                return new String(mo215h(j), charset);
            }
            String str = new String(oVar.f26258a, oVar.f26259b, (int) j, charset);
            oVar.f26259b = (int) (oVar.f26259b + j);
            this.f26227b -= j;
            if (oVar.f26259b == oVar.f26260c) {
                this.f26226a = oVar.m206a();
                SegmentPool.m200a(oVar);
            }
            return str;
        }
    }

    @Override // p462d.BufferedSource
    /* renamed from: q */
    public String mo208q() throws EOFException {
        return m291f(Long.MAX_VALUE);
    }

    /* renamed from: f */
    public String m291f(long j) throws EOFException {
        if (j >= 0) {
            long j2 = Long.MAX_VALUE;
            if (j != Long.MAX_VALUE) {
                j2 = j + 1;
            }
            long a = m311a((byte) 10, 0L, j2);
            if (a != -1) {
                return m289g(a);
            }
            if (j2 < m312a() && m297c(j2 - 1) == 13 && m297c(j2) == 10) {
                return m289g(j2);
            }
            Buffer cVar = new Buffer();
            m307a(cVar, 0L, Math.min(32L, m312a()));
            throw new EOFException("\\n not found: limit=" + Math.min(m312a(), j) + " content=" + cVar.m283o().mo189e() + (char) 8230);
        }
        throw new IllegalArgumentException("limit < 0: " + j);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: g */
    public String m289g(long j) throws EOFException {
        if (j > 0) {
            long j2 = j - 1;
            if (m297c(j2) == 13) {
                String e = mo218e(j2);
                mo213i(2L);
                return e;
            }
        }
        String e2 = mo218e(j);
        mo213i(1L);
        return e2;
    }

    /* renamed from: r */
    public int m281r() throws EOFException {
        int i;
        int i2;
        int i3;
        if (this.f26227b != 0) {
            byte c = m297c(0L);
            if ((c & 128) == 0) {
                i3 = c & Byte.MAX_VALUE;
                i2 = 1;
                i = 0;
            } else if ((c & 224) == 192) {
                i3 = c & 31;
                i2 = 2;
                i = 128;
            } else if ((c & 240) == 224) {
                i3 = c & 15;
                i2 = 3;
                i = 2048;
            } else if ((c & 248) == 240) {
                i3 = c & 7;
                i2 = 4;
                i = 65536;
            } else {
                mo213i(1L);
                return 65533;
            }
            long j = i2;
            if (this.f26227b >= j) {
                for (int i4 = 1; i4 < i2; i4++) {
                    long j2 = i4;
                    byte c2 = m297c(j2);
                    if ((c2 & 192) == 128) {
                        i3 = (i3 << 6) | (c2 & 63);
                    } else {
                        mo213i(j2);
                        return 65533;
                    }
                }
                mo213i(j);
                if (i3 > 1114111) {
                    return 65533;
                }
                if ((i3 < 55296 || i3 > 57343) && i3 >= i) {
                    return i3;
                }
                return 65533;
            }
            throw new EOFException("size < " + i2 + ": " + this.f26227b + " (to read code point prefixed 0x" + Integer.toHexString(c) + ")");
        }
        throw new EOFException();
    }

    @Override // p462d.BufferedSource
    /* renamed from: s */
    public byte[] mo207s() {
        try {
            return mo215h(this.f26227b);
        } catch (EOFException e) {
            throw new AssertionError(e);
        }
    }

    @Override // p462d.BufferedSource
    /* renamed from: h */
    public byte[] mo215h(long j) throws EOFException {
        C6835u.m173a(this.f26227b, 0L, j);
        if (j <= 2147483647L) {
            byte[] bArr = new byte[(int) j];
            mo225a(bArr);
            return bArr;
        }
        throw new IllegalArgumentException("byteCount > Integer.MAX_VALUE: " + j);
    }

    @Override // p462d.BufferedSource
    /* renamed from: a */
    public void mo225a(byte[] bArr) throws EOFException {
        int i = 0;
        while (i < bArr.length) {
            int a = m303a(bArr, i, bArr.length - i);
            if (a != -1) {
                i += a;
            } else {
                throw new EOFException();
            }
        }
    }

    /* renamed from: a */
    public int m303a(byte[] bArr, int i, int i2) {
        C6835u.m173a(bArr.length, i, i2);
        Segment oVar = this.f26226a;
        if (oVar == null) {
            return -1;
        }
        int min = Math.min(i2, oVar.f26260c - oVar.f26259b);
        System.arraycopy(oVar.f26258a, oVar.f26259b, bArr, i, min);
        oVar.f26259b += min;
        this.f26227b -= min;
        if (oVar.f26259b == oVar.f26260c) {
            this.f26226a = oVar.m206a();
            SegmentPool.m200a(oVar);
        }
        return min;
    }

    /* renamed from: t */
    public void m280t() {
        try {
            mo213i(this.f26227b);
        } catch (EOFException e) {
            throw new AssertionError(e);
        }
    }

    @Override // p462d.BufferedSource
    /* renamed from: i */
    public void mo213i(long j) throws EOFException {
        Segment oVar;
        while (j > 0) {
            if (this.f26226a != null) {
                int min = (int) Math.min(j, oVar.f26260c - this.f26226a.f26259b);
                long j2 = min;
                this.f26227b -= j2;
                j -= j2;
                this.f26226a.f26259b += min;
                if (this.f26226a.f26259b == this.f26226a.f26260c) {
                    Segment oVar2 = this.f26226a;
                    this.f26226a = oVar2.m206a();
                    SegmentPool.m200a(oVar2);
                }
            } else {
                throw new EOFException();
            }
        }
    }

    /* renamed from: a */
    public Buffer mo244b(ByteString fVar) {
        if (fVar != null) {
            fVar.mo194a(this);
            return this;
        }
        throw new IllegalArgumentException("byteString == null");
    }

    /* renamed from: a */
    public Buffer mo243b(String str) {
        return m304a(str, 0, str.length());
    }

    /* renamed from: a */
    public Buffer m304a(String str, int i, int i2) {
        if (str == null) {
            throw new IllegalArgumentException("string == null");
        } else if (i < 0) {
            throw new IllegalArgumentException("beginIndex < 0: " + i);
        } else if (i2 < i) {
            throw new IllegalArgumentException("endIndex < beginIndex: " + i2 + " < " + i);
        } else if (i2 <= str.length()) {
            while (i < i2) {
                char charAt = str.charAt(i);
                if (charAt < 128) {
                    Segment f = m292f(1);
                    byte[] bArr = f.f26258a;
                    int i3 = f.f26260c - i;
                    int min = Math.min(i2, 8192 - i3);
                    int i4 = i + 1;
                    bArr[i + i3] = (byte) charAt;
                    while (i4 < min) {
                        char charAt2 = str.charAt(i4);
                        if (charAt2 >= 128) {
                            break;
                        }
                        i4++;
                        bArr[i4 + i3] = (byte) charAt2;
                    }
                    int i5 = (i3 + i4) - f.f26260c;
                    f.f26260c += i5;
                    this.f26227b += i5;
                    i = i4;
                } else if (charAt < 2048) {
                    mo237k((charAt >> 6) | 192);
                    mo237k((charAt & '?') | 128);
                    i++;
                } else if (charAt < 55296 || charAt > 57343) {
                    mo237k((charAt >> '\f') | 224);
                    mo237k(((charAt >> 6) & 63) | 128);
                    mo237k((charAt & '?') | 128);
                    i++;
                } else {
                    int i6 = i + 1;
                    char charAt3 = i6 < i2 ? str.charAt(i6) : (char) 0;
                    if (charAt > 56319 || charAt3 < 56320 || charAt3 > 57343) {
                        mo237k(63);
                        i = i6;
                    } else {
                        int i7 = (((charAt & 10239) << 10) | (9215 & charAt3)) + 65536;
                        mo237k((i7 >> 18) | GlMapUtil.DEVICE_DISPLAY_DPI_MEDIAN);
                        mo237k(((i7 >> 12) & 63) | 128);
                        mo237k(((i7 >> 6) & 63) | 128);
                        mo237k((i7 & 63) | 128);
                        i += 2;
                    }
                }
            }
            return this;
        } else {
            throw new IllegalArgumentException("endIndex > string.length: " + i2 + " > " + str.length());
        }
    }

    /* renamed from: a */
    public Buffer m310a(int i) {
        if (i < 128) {
            mo237k(i);
        } else if (i < 2048) {
            mo237k((i >> 6) | 192);
            mo237k((i & 63) | 128);
        } else if (i < 65536) {
            if (i < 55296 || i > 57343) {
                mo237k((i >> 12) | 224);
                mo237k(((i >> 6) & 63) | 128);
                mo237k((i & 63) | 128);
            } else {
                mo237k(63);
            }
        } else if (i <= 1114111) {
            mo237k((i >> 18) | GlMapUtil.DEVICE_DISPLAY_DPI_MEDIAN);
            mo237k(((i >> 12) & 63) | 128);
            mo237k(((i >> 6) & 63) | 128);
            mo237k((i & 63) | 128);
        } else {
            throw new IllegalArgumentException("Unexpected code point: " + Integer.toHexString(i));
        }
        return this;
    }

    /* renamed from: b */
    public Buffer mo242c(byte[] bArr) {
        if (bArr != null) {
            return mo241c(bArr, 0, bArr.length);
        }
        throw new IllegalArgumentException("source == null");
    }

    /* renamed from: b */
    public Buffer mo241c(byte[] bArr, int i, int i2) {
        if (bArr != null) {
            long j = i2;
            C6835u.m173a(bArr.length, i, j);
            int i3 = i2 + i;
            while (i < i3) {
                Segment f = m292f(1);
                int min = Math.min(i3 - i, 8192 - f.f26260c);
                System.arraycopy(bArr, i, f.f26258a, f.f26260c, min);
                i += min;
                f.f26260c += min;
            }
            this.f26227b += j;
            return this;
        }
        throw new IllegalArgumentException("source == null");
    }

    @Override // p462d.BufferedSink
    /* renamed from: a */
    public long mo246a(Source sVar) throws IOException {
        if (sVar != null) {
            long j = 0;
            while (true) {
                long a = sVar.mo184a(this, 8192L);
                if (a == -1) {
                    return j;
                }
                j += a;
            }
        } else {
            throw new IllegalArgumentException("source == null");
        }
    }

    @Override // p462d.BufferedSink
    /* renamed from: a */
    public BufferedSink mo245a(Source sVar, long j) throws IOException {
        while (j > 0) {
            long a = sVar.mo184a(this, j);
            if (a != -1) {
                j -= a;
            } else {
                throw new EOFException();
            }
        }
        return this;
    }

    /* renamed from: b */
    public Buffer mo237k(int i) {
        Segment f = m292f(1);
        byte[] bArr = f.f26258a;
        int i2 = f.f26260c;
        f.f26260c = i2 + 1;
        bArr[i2] = (byte) i;
        this.f26227b++;
        return this;
    }

    /* renamed from: c */
    public Buffer mo238j(int i) {
        Segment f = m292f(2);
        byte[] bArr = f.f26258a;
        int i2 = f.f26260c;
        int i3 = i2 + 1;
        bArr[i2] = (byte) ((i >>> 8) & TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN);
        bArr[i3] = (byte) (i & TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN);
        f.f26260c = i3 + 1;
        this.f26227b += 2;
        return this;
    }

    /* renamed from: d */
    public Buffer mo239i(int i) {
        Segment f = m292f(4);
        byte[] bArr = f.f26258a;
        int i2 = f.f26260c;
        int i3 = i2 + 1;
        bArr[i2] = (byte) ((i >>> 24) & TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN);
        int i4 = i3 + 1;
        bArr[i3] = (byte) ((i >>> 16) & TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN);
        int i5 = i4 + 1;
        bArr[i4] = (byte) ((i >>> 8) & TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN);
        bArr[i5] = (byte) (i & TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN);
        f.f26260c = i5 + 1;
        this.f26227b += 4;
        return this;
    }

    /* renamed from: e */
    public Buffer mo240h(int i) {
        return mo239i(C6835u.m175a(i));
    }

    /* renamed from: j */
    public Buffer m287j(long j) {
        Segment f = m292f(8);
        byte[] bArr = f.f26258a;
        int i = f.f26260c;
        int i2 = i + 1;
        bArr[i] = (byte) ((j >>> 56) & 255);
        int i3 = i2 + 1;
        bArr[i2] = (byte) ((j >>> 48) & 255);
        int i4 = i3 + 1;
        bArr[i3] = (byte) ((j >>> 40) & 255);
        int i5 = i4 + 1;
        bArr[i4] = (byte) ((j >>> 32) & 255);
        int i6 = i5 + 1;
        bArr[i5] = (byte) ((j >>> 24) & 255);
        int i7 = i6 + 1;
        bArr[i6] = (byte) ((j >>> 16) & 255);
        int i8 = i7 + 1;
        bArr[i7] = (byte) ((j >>> 8) & 255);
        bArr[i8] = (byte) (j & 255);
        f.f26260c = i8 + 1;
        this.f26227b += 8;
        return this;
    }

    /* renamed from: k */
    public Buffer mo234p(long j) {
        return m287j(C6835u.m174a(j));
    }

    /* renamed from: l */
    public Buffer mo235o(long j) {
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        if (i == 0) {
            return mo237k(48);
        }
        boolean z = false;
        int i2 = 1;
        if (i < 0) {
            j = -j;
            if (j < 0) {
                return mo243b("-9223372036854775808");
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
        Segment f = m292f(i2);
        byte[] bArr = f.f26258a;
        int i3 = f.f26260c + i2;
        while (j != 0) {
            i3--;
            bArr[i3] = f26225c[(int) (j % 10)];
            j /= 10;
        }
        if (z) {
            bArr[i3 - 1] = 45;
        }
        f.f26260c += i2;
        this.f26227b += i2;
        return this;
    }

    /* renamed from: m */
    public Buffer mo236n(long j) {
        if (j == 0) {
            return mo237k(48);
        }
        int numberOfTrailingZeros = (Long.numberOfTrailingZeros(Long.highestOneBit(j)) / 4) + 1;
        Segment f = m292f(numberOfTrailingZeros);
        byte[] bArr = f.f26258a;
        int i = f.f26260c;
        for (int i2 = (f.f26260c + numberOfTrailingZeros) - 1; i2 >= i; i2--) {
            bArr[i2] = f26225c[(int) (15 & j)];
            j >>>= 4;
        }
        f.f26260c += numberOfTrailingZeros;
        this.f26227b += numberOfTrailingZeros;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public Segment m292f(int i) {
        if (i < 1 || i > 8192) {
            throw new IllegalArgumentException();
        }
        Segment oVar = this.f26226a;
        if (oVar == null) {
            this.f26226a = SegmentPool.m201a();
            Segment oVar2 = this.f26226a;
            oVar2.f26264g = oVar2;
            oVar2.f26263f = oVar2;
            return oVar2;
        }
        Segment oVar3 = oVar.f26264g;
        return (oVar3.f26260c + i > 8192 || !oVar3.f26262e) ? oVar3.m204a(SegmentPool.m201a()) : oVar3;
    }

    @Override // p462d.Sink
    public void write(Buffer cVar, long j) {
        if (cVar == null) {
            throw new IllegalArgumentException("source == null");
        } else if (cVar != this) {
            C6835u.m173a(cVar.f26227b, 0L, j);
            while (j > 0) {
                if (j < cVar.f26226a.f26260c - cVar.f26226a.f26259b) {
                    Segment oVar = this.f26226a;
                    Segment oVar2 = oVar != null ? oVar.f26264g : null;
                    if (oVar2 != null && oVar2.f26262e) {
                        if ((oVar2.f26260c + j) - (oVar2.f26261d ? 0 : oVar2.f26259b) <= 8192) {
                            cVar.f26226a.m203a(oVar2, (int) j);
                            cVar.f26227b -= j;
                            this.f26227b += j;
                            return;
                        }
                    }
                    cVar.f26226a = cVar.f26226a.m205a((int) j);
                }
                Segment oVar3 = cVar.f26226a;
                long j2 = oVar3.f26260c - oVar3.f26259b;
                cVar.f26226a = oVar3.m206a();
                Segment oVar4 = this.f26226a;
                if (oVar4 == null) {
                    this.f26226a = oVar3;
                    Segment oVar5 = this.f26226a;
                    oVar5.f26264g = oVar5;
                    oVar5.f26263f = oVar5;
                } else {
                    oVar4.f26264g.m204a(oVar3).m202b();
                }
                cVar.f26227b -= j2;
                this.f26227b += j2;
                j -= j2;
            }
        } else {
            throw new IllegalArgumentException("source == this");
        }
    }

    @Override // p462d.Source
    /* renamed from: a */
    public long mo184a(Buffer cVar, long j) {
        if (cVar == null) {
            throw new IllegalArgumentException("sink == null");
        } else if (j >= 0) {
            long j2 = this.f26227b;
            if (j2 == 0) {
                return -1L;
            }
            if (j > j2) {
                j = j2;
            }
            cVar.write(this, j);
            return j;
        } else {
            throw new IllegalArgumentException("byteCount < 0: " + j);
        }
    }

    @Override // p462d.BufferedSource
    /* renamed from: a */
    public long mo232a(byte b) {
        return m311a(b, 0L, Long.MAX_VALUE);
    }

    /* renamed from: a */
    public long m311a(byte b, long j, long j2) {
        Segment oVar;
        long j3;
        long j4 = 0;
        if (j < 0 || j2 < j) {
            throw new IllegalArgumentException(String.format("size=%s fromIndex=%s toIndex=%s", Long.valueOf(this.f26227b), Long.valueOf(j), Long.valueOf(j2)));
        }
        long j5 = this.f26227b;
        if (j2 <= j5) {
            j5 = j2;
        }
        if (j == j5 || (oVar = this.f26226a) == null) {
            return -1L;
        }
        j4 = this.f26227b;
        if (j4 - j < j) {
            while (j4 > j) {
                oVar = oVar.f26264g;
                j4 -= oVar.f26260c - oVar.f26259b;
            }
            j3 = j;
        } else {
            while (true) {
                j4 = (oVar.f26260c - oVar.f26259b) + j4;
                if (j4 >= j) {
                    break;
                }
                oVar = oVar.f26263f;
            }
            j3 = j;
        }
        while (j4 < j5) {
            byte[] bArr = oVar.f26258a;
            int min = (int) Math.min(oVar.f26260c, (oVar.f26259b + j5) - j4);
            for (int i = (int) ((oVar.f26259b + j3) - j4); i < min; i++) {
                if (bArr[i] == b) {
                    return (i - oVar.f26259b) + j4;
                }
            }
            j3 = (oVar.f26260c - oVar.f26259b) + j4;
            oVar = oVar.f26263f;
            j4 = j3;
        }
        return -1L;
    }

    @Override // p462d.BufferedSource
    /* renamed from: a */
    public boolean mo229a(long j, ByteString fVar) {
        return m309a(j, fVar, 0, fVar.mo187g());
    }

    /* renamed from: a */
    public boolean m309a(long j, ByteString fVar, int i, int i2) {
        if (j < 0 || i < 0 || i2 < 0 || this.f26227b - j < i2 || fVar.mo187g() - i < i2) {
            return false;
        }
        for (int i3 = 0; i3 < i2; i3++) {
            if (m297c(i3 + j) != fVar.mo198a(i + i3)) {
                return false;
            }
        }
        return true;
    }

    @Override // p462d.Sink
    public Timeout timeout() {
        return Timeout.f26269c;
    }

    /* renamed from: u */
    public ByteString m279u() {
        return m296c("MD5");
    }

    /* renamed from: c */
    private ByteString m296c(String str) {
        try {
            MessageDigest instance = MessageDigest.getInstance(str);
            if (this.f26226a != null) {
                instance.update(this.f26226a.f26258a, this.f26226a.f26259b, this.f26226a.f26260c - this.f26226a.f26259b);
                Segment oVar = this.f26226a;
                while (true) {
                    oVar = oVar.f26263f;
                    if (oVar == this.f26226a) {
                        break;
                    }
                    instance.update(oVar.f26258a, oVar.f26259b, oVar.f26260c - oVar.f26259b);
                }
            }
            return ByteString.m272a(instance.digest());
        } catch (NoSuchAlgorithmException unused) {
            throw new AssertionError();
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Buffer)) {
            return false;
        }
        Buffer cVar = (Buffer) obj;
        long j = this.f26227b;
        if (j != cVar.f26227b) {
            return false;
        }
        long j2 = 0;
        if (j == 0) {
            return true;
        }
        Segment oVar = this.f26226a;
        Segment oVar2 = cVar.f26226a;
        int i = oVar.f26259b;
        int i2 = oVar2.f26259b;
        while (j2 < this.f26227b) {
            long min = Math.min(oVar.f26260c - i, oVar2.f26260c - i2);
            int i3 = i2;
            int i4 = i;
            for (int i5 = 0; i5 < min; i5++) {
                i4++;
                i3++;
                if (oVar.f26258a[i4] != oVar2.f26258a[i3]) {
                    return false;
                }
            }
            if (i4 == oVar.f26260c) {
                oVar = oVar.f26263f;
                i = oVar.f26259b;
            } else {
                i = i4;
            }
            if (i3 == oVar2.f26260c) {
                oVar2 = oVar2.f26263f;
                i2 = oVar2.f26259b;
            } else {
                i2 = i3;
            }
            j2 += min;
        }
        return true;
    }

    public int hashCode() {
        Segment oVar = this.f26226a;
        if (oVar == null) {
            return 0;
        }
        int i = 1;
        do {
            int i2 = oVar.f26260c;
            for (int i3 = oVar.f26259b; i3 < i2; i3++) {
                i = (i * 31) + oVar.f26258a[i3];
            }
            oVar = oVar.f26263f;
        } while (oVar != this.f26226a);
        return i;
    }

    public String toString() {
        return m277w().toString();
    }

    /* renamed from: v */
    public Buffer clone() {
        Buffer cVar = new Buffer();
        if (this.f26227b == 0) {
            return cVar;
        }
        cVar.f26226a = new Segment(this.f26226a);
        Segment oVar = cVar.f26226a;
        oVar.f26264g = oVar;
        oVar.f26263f = oVar;
        Segment oVar2 = this.f26226a;
        while (true) {
            oVar2 = oVar2.f26263f;
            if (oVar2 != this.f26226a) {
                cVar.f26226a.f26264g.m204a(new Segment(oVar2));
            } else {
                cVar.f26227b = this.f26227b;
                return cVar;
            }
        }
    }

    /* renamed from: w */
    public ByteString m277w() {
        long j = this.f26227b;
        if (j <= 2147483647L) {
            return m290g((int) j);
        }
        throw new IllegalArgumentException("size > Integer.MAX_VALUE: " + this.f26227b);
    }

    /* renamed from: g */
    public ByteString m290g(int i) {
        if (i == 0) {
            return ByteString.f26230b;
        }
        return new SegmentedByteString(this, i);
    }
}
