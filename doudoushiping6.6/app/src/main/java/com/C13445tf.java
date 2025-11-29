package com;

import java.io.EOFException;
import java.io.InputStream;
import java.nio.charset.Charset;
import kotlin.text.C19749ac;

/* compiled from: ۖۢۢۖۢۢۢۖۖۖۢۢۢۢۢۢۢۢۢۢۢۖۢۖۖۖۖۢۢۖ */
/* renamed from: com.tf */
/* loaded from: classes6.dex */
public final class C13445tf implements AbstractC2609al, AbstractC7633hz, Cloneable {

    /* renamed from: c */
    public static final byte[] f47021c = {48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 97, 98, 99, 100, 101, 102};

    /* renamed from: a */
    public C7957jg f47022a;

    /* renamed from: b */
    public long f47023b;

    /* renamed from: a */
    public int m26144a(byte[] bArr, int i, int i2) {
        C8514nA.m42203a(bArr.length, i, i2);
        C7957jg jgVar = this.f47022a;
        if (jgVar == null) {
            return -1;
        }
        int min = Math.min(i2, jgVar.f26008c - jgVar.f26007b);
        System.arraycopy(jgVar.f26006a, jgVar.f26007b, bArr, i, min);
        int i3 = jgVar.f26007b + min;
        jgVar.f26007b = i3;
        this.f47023b -= min;
        if (i3 == jgVar.f26008c) {
            this.f47022a = jgVar.m43707a();
            C7721jN.m44008a(jgVar);
        }
        return min;
    }

    @Override // com.AbstractC2609al
    /* renamed from: a */
    public long mo26154a(byte b) {
        return m26153a(b, 0L, Long.MAX_VALUE);
    }

    /* renamed from: a */
    public long m26153a(byte b, long j, long j2) {
        C7957jg jgVar;
        long j3 = 0;
        if (j < 0 || j2 < j) {
            throw new IllegalArgumentException(String.format("size=%s fromIndex=%s toIndex=%s", Long.valueOf(this.f47023b), Long.valueOf(j), Long.valueOf(j2)));
        }
        long j4 = this.f47023b;
        if (j2 <= j4) {
            j4 = j2;
        }
        if (j == j4 || (jgVar = this.f47022a) == null) {
            return -1L;
        }
        long j5 = this.f47023b;
        if (j5 - j < j) {
            while (j5 > j) {
                jgVar = jgVar.f26012g;
                j5 -= jgVar.f26008c - jgVar.f26007b;
            }
        } else {
            while (true) {
                long j6 = (jgVar.f26008c - jgVar.f26007b) + j3;
                if (j6 >= j) {
                    break;
                }
                jgVar = jgVar.f26011f;
                j3 = j6;
            }
            j5 = j3;
        }
        long j7 = j;
        while (j5 < j4) {
            byte[] bArr = jgVar.f26006a;
            int min = (int) Math.min(jgVar.f26008c, (jgVar.f26007b + j4) - j5);
            for (int i = (int) ((jgVar.f26007b + j7) - j5); i < min; i++) {
                if (bArr[i] == b) {
                    return (i - jgVar.f26007b) + j5;
                }
            }
            j5 += jgVar.f26008c - jgVar.f26007b;
            jgVar = jgVar.f26011f;
            j7 = j5;
        }
        return -1L;
    }

    /* renamed from: a */
    public C7957jg m26152a(int i) {
        if (i < 1 || i > 8192) {
            throw new IllegalArgumentException();
        }
        C7957jg jgVar = this.f47022a;
        if (jgVar == null) {
            C7957jg a = C7721jN.m44009a();
            this.f47022a = a;
            a.f26012g = a;
            a.f26011f = a;
            return a;
        }
        C7957jg jgVar2 = jgVar.f26012g;
        if (jgVar2.f26008c + i <= 8192 && jgVar2.f26010e) {
            return jgVar2;
        }
        C7957jg a2 = C7721jN.m44009a();
        jgVar2.m43706a(a2);
        return a2;
    }

    @Override // com.AbstractC2609al
    /* renamed from: a */
    public C13445tf mo26155a() {
        return this;
    }

    @Override // com.AbstractC7633hz
    /* renamed from: a */
    public C13445tf mo26151a(long j) {
        if (j == 0) {
            writeByte(48);
            return this;
        }
        int numberOfTrailingZeros = (Long.numberOfTrailingZeros(Long.highestOneBit(j)) / 4) + 1;
        C7957jg a = m26152a(numberOfTrailingZeros);
        byte[] bArr = a.f26006a;
        int i = a.f26008c;
        for (int i2 = (i + numberOfTrailingZeros) - 1; i2 >= i; i2--) {
            bArr[i2] = f47021c[(int) (15 & j)];
            j >>>= 4;
        }
        a.f26008c += numberOfTrailingZeros;
        this.f47023b += numberOfTrailingZeros;
        return this;
    }

    /* renamed from: a */
    public C13445tf m26148a(C13445tf tfVar, long j, long j2) {
        if (tfVar != null) {
            C8514nA.m42203a(this.f47023b, j, j2);
            if (j2 == 0) {
                return this;
            }
            tfVar.f47023b += j2;
            C7957jg jgVar = this.f47022a;
            while (true) {
                int i = jgVar.f26008c;
                int i2 = jgVar.f26007b;
                if (j >= i - i2) {
                    j -= i - i2;
                    jgVar = jgVar.f26011f;
                }
            }
            while (j2 > 0) {
                C7957jg jgVar2 = new C7957jg(jgVar);
                int i3 = (int) (jgVar2.f26007b + j);
                jgVar2.f26007b = i3;
                jgVar2.f26008c = Math.min(i3 + ((int) j2), jgVar2.f26008c);
                C7957jg jgVar3 = tfVar.f47022a;
                if (jgVar3 == null) {
                    jgVar2.f26012g = jgVar2;
                    jgVar2.f26011f = jgVar2;
                    tfVar.f47022a = jgVar2;
                } else {
                    jgVar3.f26012g.m43706a(jgVar2);
                }
                j2 -= jgVar2.f26008c - jgVar2.f26007b;
                jgVar = jgVar.f26011f;
                j = 0;
            }
            return this;
        }
        throw new IllegalArgumentException("out == null");
    }

    @Override // com.AbstractC7633hz
    /* renamed from: a */
    public C13445tf mo26147a(String str) {
        m26146a(str, 0, str.length());
        return this;
    }

    /* renamed from: a */
    public C13445tf m26146a(String str, int i, int i2) {
        int i3;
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
                    C7957jg a = m26152a(1);
                    byte[] bArr = a.f26006a;
                    int i4 = a.f26008c - i;
                    int min = Math.min(i2, 8192 - i4);
                    int i5 = i + 1;
                    bArr[i + i4] = (byte) charAt;
                    while (i5 < min) {
                        char charAt2 = str.charAt(i5);
                        if (charAt2 >= 128) {
                            break;
                        }
                        i5++;
                        bArr[i5 + i4] = (byte) charAt2;
                    }
                    int i6 = a.f26008c;
                    int i7 = (i4 + i5) - i6;
                    a.f26008c = i6 + i7;
                    this.f47023b += i7;
                    i = i5;
                } else {
                    if (charAt < 2048) {
                        i3 = (charAt >> 6) | 192;
                    } else if (charAt < 55296 || charAt > 57343) {
                        writeByte((charAt >> '\f') | 224);
                        i3 = ((charAt >> 6) & 63) | 128;
                    } else {
                        int i8 = i + 1;
                        char charAt3 = i8 < i2 ? str.charAt(i8) : (char) 0;
                        if (charAt > 56319 || charAt3 < 56320 || charAt3 > 57343) {
                            writeByte(63);
                            i = i8;
                        } else {
                            int i9 = (((charAt & 10239) << 10) | (9215 & charAt3)) + 65536;
                            writeByte((i9 >> 18) | 240);
                            writeByte(((i9 >> 12) & 63) | 128);
                            writeByte(((i9 >> 6) & 63) | 128);
                            writeByte((i9 & 63) | 128);
                            i += 2;
                        }
                    }
                    writeByte(i3);
                    writeByte((charAt & '?') | 128);
                    i++;
                }
            }
            return this;
        } else {
            throw new IllegalArgumentException("endIndex > string.length: " + i2 + " > " + str.length());
        }
    }

    /* renamed from: a */
    public String m26150a(long j, Charset charset) {
        C8514nA.m42203a(this.f47023b, 0L, j);
        if (charset == null) {
            throw new IllegalArgumentException("charset == null");
        } else if (j > 2147483647L) {
            throw new IllegalArgumentException("byteCount > Integer.MAX_VALUE: " + j);
        } else if (j == 0) {
            return "";
        } else {
            C7957jg jgVar = this.f47022a;
            if (jgVar.f26007b + j > jgVar.f26008c) {
                return new String(mo26135d(j), charset);
            }
            String str = new String(jgVar.f26006a, jgVar.f26007b, (int) j, charset);
            int i = (int) (jgVar.f26007b + j);
            jgVar.f26007b = i;
            this.f47023b -= j;
            if (i == jgVar.f26008c) {
                this.f47022a = jgVar.m43707a();
                C7721jN.m44008a(jgVar);
            }
            return str;
        }
    }

    @Override // com.AbstractC3988ci
    /* renamed from: a */
    public void mo26149a(C13445tf tfVar, long j) {
        C7957jg jgVar;
        if (tfVar == null) {
            throw new IllegalArgumentException("source == null");
        } else if (tfVar != this) {
            C8514nA.m42203a(tfVar.f47023b, 0L, j);
            while (j > 0) {
                C7957jg jgVar2 = tfVar.f47022a;
                int i = 0;
                if (j < jgVar2.f26008c - jgVar2.f26007b) {
                    C7957jg jgVar3 = this.f47022a;
                    C7957jg jgVar4 = jgVar3 != null ? jgVar3.f26012g : null;
                    if (jgVar4 != null && jgVar4.f26010e) {
                        if ((jgVar4.f26008c + j) - (jgVar4.f26009d ? 0 : jgVar4.f26007b) <= 8192) {
                            tfVar.f47022a.m43705a(jgVar4, (int) j);
                            tfVar.f47023b -= j;
                            this.f47023b += j;
                            return;
                        }
                    }
                    C7957jg jgVar5 = tfVar.f47022a;
                    int i2 = (int) j;
                    if (jgVar5 == null) {
                        throw null;
                    } else if (i2 <= 0 || i2 > jgVar5.f26008c - jgVar5.f26007b) {
                        throw new IllegalArgumentException();
                    } else {
                        if (i2 >= 1024) {
                            jgVar = new C7957jg(jgVar5);
                        } else {
                            jgVar = C7721jN.m44009a();
                            System.arraycopy(jgVar5.f26006a, jgVar5.f26007b, jgVar.f26006a, 0, i2);
                        }
                        jgVar.f26008c = jgVar.f26007b + i2;
                        jgVar5.f26007b += i2;
                        jgVar5.f26012g.m43706a(jgVar);
                        tfVar.f47022a = jgVar;
                    }
                }
                C7957jg jgVar6 = tfVar.f47022a;
                long j2 = jgVar6.f26008c - jgVar6.f26007b;
                tfVar.f47022a = jgVar6.m43707a();
                C7957jg jgVar7 = this.f47022a;
                if (jgVar7 == null) {
                    this.f47022a = jgVar6;
                    jgVar6.f26012g = jgVar6;
                    jgVar6.f26011f = jgVar6;
                } else {
                    jgVar7.f26012g.m43706a(jgVar6);
                    C7957jg jgVar8 = jgVar6.f26012g;
                    if (jgVar8 == jgVar6) {
                        throw new IllegalStateException();
                    } else if (jgVar8.f26010e) {
                        int i3 = jgVar6.f26008c - jgVar6.f26007b;
                        int i4 = 8192 - jgVar8.f26008c;
                        if (!jgVar8.f26009d) {
                            i = jgVar8.f26007b;
                        }
                        if (i3 <= i4 + i) {
                            jgVar6.m43705a(jgVar6.f26012g, i3);
                            jgVar6.m43707a();
                            C7721jN.m44008a(jgVar6);
                        }
                    }
                }
                tfVar.f47023b -= j2;
                this.f47023b += j2;
                j -= j2;
            }
        } else {
            throw new IllegalArgumentException("source == this");
        }
    }

    /* renamed from: a */
    public void m26145a(byte[] bArr) {
        int i = 0;
        while (i < bArr.length) {
            int a = m26144a(bArr, i, bArr.length - i);
            if (a != -1) {
                i += a;
            } else {
                throw new EOFException();
            }
        }
    }

    @Override // com.AbstractC2608ak
    /* renamed from: b */
    public long mo26140b(C13445tf tfVar, long j) {
        if (tfVar == null) {
            throw new IllegalArgumentException("sink == null");
        } else if (j >= 0) {
            long j2 = this.f47023b;
            if (j2 == 0) {
                return -1L;
            }
            if (j > j2) {
                j = j2;
            }
            tfVar.mo26149a(this, j);
            return j;
        } else {
            throw new IllegalArgumentException("byteCount < 0: " + j);
        }
    }

    @Override // com.AbstractC2608ak
    /* renamed from: b */
    public C3991cl mo26143b() {
        return C3991cl.f11669d;
    }

    /* renamed from: b */
    public C13445tf m26142b(int i) {
        int i2;
        int i3;
        if (i >= 128) {
            if (i < 2048) {
                i2 = (i >> 6) | 192;
            } else {
                if (i < 65536) {
                    if (i < 55296 || i > 57343) {
                        i3 = (i >> 12) | 224;
                    } else {
                        writeByte(63);
                        return this;
                    }
                } else if (i <= 1114111) {
                    writeByte((i >> 18) | 240);
                    i3 = ((i >> 12) & 63) | 128;
                } else {
                    StringBuilder a = C7565hQ.m44562a("Unexpected code point: ");
                    a.append(Integer.toHexString(i));
                    throw new IllegalArgumentException(a.toString());
                }
                writeByte(i3);
                i2 = ((i >> 6) & 63) | 128;
            }
            writeByte(i2);
            i = (i & 63) | 128;
        }
        writeByte(i);
        return this;
    }

    /* renamed from: b */
    public C13445tf m26139b(byte[] bArr, int i, int i2) {
        if (bArr != null) {
            long j = i2;
            C8514nA.m42203a(bArr.length, i, j);
            int i3 = i2 + i;
            while (i < i3) {
                C7957jg a = m26152a(1);
                int min = Math.min(i3 - i, 8192 - a.f26008c);
                System.arraycopy(bArr, i, a.f26006a, a.f26008c, min);
                i += min;
                a.f26008c += min;
            }
            this.f47023b += j;
            return this;
        }
        throw new IllegalArgumentException("source == null");
    }

    @Override // com.AbstractC2609al
    /* renamed from: b */
    public void mo26141b(long j) {
        if (this.f47023b < j) {
            throw new EOFException();
        }
    }

    @Override // com.AbstractC2609al
    /* renamed from: c */
    public C3492bg mo26137c(long j) {
        return new C3492bg(mo26135d(j));
    }

    @Override // com.AbstractC2609al
    /* renamed from: c */
    public short mo26138c() {
        return C8514nA.m42201a(readShort());
    }

    public Object clone() {
        C13445tf tfVar = new C13445tf();
        if (this.f47023b != 0) {
            C7957jg jgVar = new C7957jg(this.f47022a);
            tfVar.f47022a = jgVar;
            jgVar.f26012g = jgVar;
            jgVar.f26011f = jgVar;
            C7957jg jgVar2 = this.f47022a;
            while (true) {
                jgVar2 = jgVar2.f26011f;
                if (jgVar2 == this.f47022a) {
                    break;
                }
                tfVar.f47022a.f26012g.m43706a(new C7957jg(jgVar2));
            }
            tfVar.f47023b = this.f47023b;
        }
        return tfVar;
    }

    @Override // com.AbstractC2608ak, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // com.AbstractC2609al
    /* renamed from: d */
    public String mo26136d() {
        long a = m26153a((byte) 10, 0L, Long.MAX_VALUE);
        if (a != -1) {
            return m26131f(a);
        }
        if (Long.MAX_VALUE < this.f47023b && m26133e(9223372036854775806L) == 13 && m26133e(Long.MAX_VALUE) == 10) {
            return m26131f(Long.MAX_VALUE);
        }
        C13445tf tfVar = new C13445tf();
        m26148a(tfVar, 0L, Math.min(32L, this.f47023b));
        StringBuilder a2 = C7565hQ.m44562a("\\n not found: limit=");
        a2.append(Math.min(this.f47023b, Long.MAX_VALUE));
        a2.append(" content=");
        a2.append(tfVar.m26126k().hex());
        a2.append(C19749ac.f60341E);
        throw new EOFException(a2.toString());
    }

    @Override // com.AbstractC2609al
    /* renamed from: d */
    public byte[] mo26135d(long j) {
        C8514nA.m42203a(this.f47023b, 0L, j);
        if (j <= 2147483647L) {
            byte[] bArr = new byte[(int) j];
            m26145a(bArr);
            return bArr;
        }
        throw new IllegalArgumentException("byteCount > Integer.MAX_VALUE: " + j);
    }

    /* renamed from: e */
    public byte m26133e(long j) {
        C8514nA.m42203a(this.f47023b, j, 1L);
        C7957jg jgVar = this.f47022a;
        while (true) {
            int i = jgVar.f26008c;
            int i2 = jgVar.f26007b;
            long j2 = i - i2;
            if (j < j2) {
                return jgVar.f26006a[i2 + ((int) j)];
            }
            j -= j2;
            jgVar = jgVar.f26011f;
        }
    }

    @Override // com.AbstractC7633hz
    /* renamed from: e */
    public AbstractC7633hz mo26134e() {
        return this;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C13445tf)) {
            return false;
        }
        C13445tf tfVar = (C13445tf) obj;
        long j = this.f47023b;
        if (j != tfVar.f47023b) {
            return false;
        }
        long j2 = 0;
        if (j == 0) {
            return true;
        }
        C7957jg jgVar = this.f47022a;
        C7957jg jgVar2 = tfVar.f47022a;
        int i = jgVar.f26007b;
        int i2 = jgVar2.f26007b;
        while (j2 < this.f47023b) {
            long min = Math.min(jgVar.f26008c - i, jgVar2.f26008c - i2);
            for (int i3 = 0; i3 < min; i3++) {
                i++;
                i2++;
                if (jgVar.f26006a[i] != jgVar2.f26006a[i2]) {
                    return false;
                }
            }
            if (i == jgVar.f26008c) {
                jgVar = jgVar.f26011f;
                i = jgVar.f26007b;
            }
            if (i2 == jgVar2.f26008c) {
                jgVar2 = jgVar2.f26011f;
                i2 = jgVar2.f26007b;
            }
            j2 += min;
        }
        return true;
    }

    @Override // com.AbstractC2609al
    /* renamed from: f */
    public int mo26132f() {
        return C8514nA.m42204a(readInt());
    }

    /* renamed from: f */
    public String m26131f(long j) {
        String a;
        long j2 = 1;
        if (j > 0) {
            long j3 = j - 1;
            if (m26133e(j3) == 13) {
                a = m26150a(j3, C8514nA.f27496a);
                j2 = 2;
                skip(j2);
                return a;
            }
        }
        a = m26150a(j, C8514nA.f27496a);
        skip(j2);
        return a;
    }

    @Override // com.AbstractC7633hz, com.AbstractC3988ci, java.io.Flushable
    public void flush() {
    }

    @Override // com.AbstractC2609al
    /* renamed from: g */
    public boolean mo26130g() {
        return this.f47023b == 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x009a A[EDGE_INSN: B:42:0x009a->B:38:0x009a ?: BREAK  , SYNTHETIC] */
    @Override // com.AbstractC2609al
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public long mo26129h() {
        /*
            r15 = this;
            long r0 = r15.f47023b
            r2 = 0
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 == 0) goto La1
            r0 = 0
            r1 = 0
            r4 = r2
        Lb:
            com.jg r6 = r15.f47022a
            byte[] r7 = r6.f26006a
            int r8 = r6.f26007b
            int r9 = r6.f26008c
        L13:
            if (r8 >= r9) goto L86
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
            if (r10 < r11) goto L6b
            r11 = 70
            if (r10 > r11) goto L6b
            int r11 = r10 + (-65)
        L37:
            int r11 = r11 + 10
        L39:
            r12 = -1152921504606846976(0xf000000000000000, double:-3.105036184601418E231)
            long r12 = r12 & r4
            int r14 = (r12 > r2 ? 1 : (r12 == r2 ? 0 : -1))
            if (r14 != 0) goto L49
            r10 = 4
            long r4 = r4 << r10
            long r10 = (long) r11
            long r4 = r4 | r10
            int r8 = r8 + 1
            int r0 = r0 + 1
            goto L13
        L49:
            com.tf r0 = new com.tf
            r0.<init>()
            r0.mo26151a(r4)
            r0.writeByte(r10)
            java.lang.NumberFormatException r1 = new java.lang.NumberFormatException
            java.lang.String r2 = "Number too large: "
            java.lang.StringBuilder r2 = com.C7565hQ.m44562a(r2)
            java.lang.String r0 = r0.m26125l()
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            r1.<init>(r0)
            throw r1
        L6b:
            if (r0 == 0) goto L6f
            r1 = 1
            goto L86
        L6f:
            java.lang.NumberFormatException r0 = new java.lang.NumberFormatException
            java.lang.String r1 = "Expected leading [0-9a-fA-F] character but was 0x"
            java.lang.StringBuilder r1 = com.C7565hQ.m44562a(r1)
            java.lang.String r2 = java.lang.Integer.toHexString(r10)
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L86:
            if (r8 != r9) goto L92
            com.jg r7 = r6.m43707a()
            r15.f47022a = r7
            com.C7721jN.m44008a(r6)
            goto L94
        L92:
            r6.f26007b = r8
        L94:
            if (r1 != 0) goto L9a
            com.jg r6 = r15.f47022a
            if (r6 != 0) goto Lb
        L9a:
            long r1 = r15.f47023b
            long r6 = (long) r0
            long r1 = r1 - r6
            r15.f47023b = r1
            return r4
        La1:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "size == 0"
            r0.<init>(r1)
            goto Laa
        La9:
            throw r0
        Laa:
            goto La9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.C13445tf.mo26129h():long");
    }

    public int hashCode() {
        C7957jg jgVar = this.f47022a;
        if (jgVar == null) {
            return 0;
        }
        int i = 1;
        do {
            int i2 = jgVar.f26008c;
            for (int i3 = jgVar.f26007b; i3 < i2; i3++) {
                i = (i * 31) + jgVar.f26006a[i3];
            }
            jgVar = jgVar.f26011f;
        } while (jgVar != this.f47022a);
        return i;
    }

    @Override // com.AbstractC2609al
    /* renamed from: i */
    public InputStream mo26128i() {
        return new C12158te(this);
    }

    /* renamed from: j */
    public void m26127j() {
        try {
            skip(this.f47023b);
        } catch (EOFException e) {
            throw new AssertionError(e);
        }
    }

    /* renamed from: k */
    public C3492bg m26126k() {
        try {
            return new C3492bg(mo26135d(this.f47023b));
        } catch (EOFException e) {
            throw new AssertionError(e);
        }
    }

    /* renamed from: l */
    public String m26125l() {
        try {
            return m26150a(this.f47023b, C8514nA.f27496a);
        } catch (EOFException e) {
            throw new AssertionError(e);
        }
    }

    @Override // com.AbstractC2609al
    public byte readByte() {
        long j = this.f47023b;
        if (j != 0) {
            C7957jg jgVar = this.f47022a;
            int i = jgVar.f26007b;
            int i2 = jgVar.f26008c;
            int i3 = i + 1;
            byte b = jgVar.f26006a[i];
            this.f47023b = j - 1;
            if (i3 == i2) {
                this.f47022a = jgVar.m43707a();
                C7721jN.m44008a(jgVar);
            } else {
                jgVar.f26007b = i3;
            }
            return b;
        }
        throw new IllegalStateException("size == 0");
    }

    @Override // com.AbstractC2609al
    public int readInt() {
        long j = this.f47023b;
        if (j >= 4) {
            C7957jg jgVar = this.f47022a;
            int i = jgVar.f26007b;
            int i2 = jgVar.f26008c;
            if (i2 - i < 4) {
                return ((readByte() & 255) << 24) | ((readByte() & 255) << 16) | ((readByte() & 255) << 8) | (readByte() & 255);
            }
            byte[] bArr = jgVar.f26006a;
            int i3 = i + 1;
            int i4 = i3 + 1;
            int i5 = ((bArr[i] & 255) << 24) | ((bArr[i3] & 255) << 16);
            int i6 = i4 + 1;
            int i7 = i5 | ((bArr[i4] & 255) << 8);
            int i8 = i6 + 1;
            int i9 = i7 | (bArr[i6] & 255);
            this.f47023b = j - 4;
            if (i8 == i2) {
                this.f47022a = jgVar.m43707a();
                C7721jN.m44008a(jgVar);
            } else {
                jgVar.f26007b = i8;
            }
            return i9;
        }
        StringBuilder a = C7565hQ.m44562a("size < 4: ");
        a.append(this.f47023b);
        throw new IllegalStateException(a.toString());
    }

    @Override // com.AbstractC2609al
    public short readShort() {
        long j = this.f47023b;
        if (j >= 2) {
            C7957jg jgVar = this.f47022a;
            int i = jgVar.f26007b;
            int i2 = jgVar.f26008c;
            if (i2 - i < 2) {
                return (short) (((readByte() & 255) << 8) | (readByte() & 255));
            }
            byte[] bArr = jgVar.f26006a;
            int i3 = i + 1;
            int i4 = i3 + 1;
            int i5 = ((bArr[i] & 255) << 8) | (bArr[i3] & 255);
            this.f47023b = j - 2;
            if (i4 == i2) {
                this.f47022a = jgVar.m43707a();
                C7721jN.m44008a(jgVar);
            } else {
                jgVar.f26007b = i4;
            }
            return (short) i5;
        }
        StringBuilder a = C7565hQ.m44562a("size < 2: ");
        a.append(this.f47023b);
        throw new IllegalStateException(a.toString());
    }

    @Override // com.AbstractC2609al
    public void skip(long j) {
        C7957jg jgVar;
        while (j > 0) {
            if (this.f47022a != null) {
                int min = (int) Math.min(j, jgVar.f26008c - jgVar.f26007b);
                long j2 = min;
                this.f47023b -= j2;
                j -= j2;
                C7957jg jgVar2 = this.f47022a;
                int i = jgVar2.f26007b + min;
                jgVar2.f26007b = i;
                if (i == jgVar2.f26008c) {
                    this.f47022a = jgVar2.m43707a();
                    C7721jN.m44008a(jgVar2);
                }
            } else {
                throw new EOFException();
            }
        }
    }

    public String toString() {
        long j = this.f47023b;
        if (j <= 2147483647L) {
            int i = (int) j;
            return (i == 0 ? C3492bg.EMPTY : new C8028ky(this, i)).toString();
        }
        StringBuilder a = C7565hQ.m44562a("size > Integer.MAX_VALUE: ");
        a.append(this.f47023b);
        throw new IllegalArgumentException(a.toString());
    }

    @Override // com.AbstractC7633hz
    public C13445tf write(byte[] bArr) {
        if (bArr != null) {
            m26139b(bArr, 0, bArr.length);
            return this;
        }
        throw new IllegalArgumentException("source == null");
    }

    @Override // com.AbstractC7633hz
    public C13445tf writeByte(int i) {
        C7957jg a = m26152a(1);
        byte[] bArr = a.f26006a;
        int i2 = a.f26008c;
        a.f26008c = i2 + 1;
        bArr[i2] = (byte) i;
        this.f47023b++;
        return this;
    }

    @Override // com.AbstractC7633hz
    public C13445tf writeInt(int i) {
        C7957jg a = m26152a(4);
        byte[] bArr = a.f26006a;
        int i2 = a.f26008c;
        int i3 = i2 + 1;
        bArr[i2] = (byte) ((i >>> 24) & 255);
        int i4 = i3 + 1;
        bArr[i3] = (byte) ((i >>> 16) & 255);
        int i5 = i4 + 1;
        bArr[i4] = (byte) ((i >>> 8) & 255);
        bArr[i5] = (byte) (i & 255);
        a.f26008c = i5 + 1;
        this.f47023b += 4;
        return this;
    }

    @Override // com.AbstractC7633hz
    public C13445tf writeShort(int i) {
        C7957jg a = m26152a(2);
        byte[] bArr = a.f26006a;
        int i2 = a.f26008c;
        int i3 = i2 + 1;
        bArr[i2] = (byte) ((i >>> 8) & 255);
        bArr[i3] = (byte) (i & 255);
        a.f26008c = i3 + 1;
        this.f47023b += 2;
        return this;
    }
}
