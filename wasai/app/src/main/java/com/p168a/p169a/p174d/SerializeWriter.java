package com.p168a.p169a.p174d;

import com.p168a.p169a.JSON;
import com.p168a.p169a.JSONException;
import com.p168a.p169a.p177f.IOUtils;
import com.tencent.bugly.BUGLY;
import java.io.IOException;
import java.io.Writer;
import java.nio.charset.Charset;
import org.apache.mina.proxy.handlers.socks.SocksProxyConstants;

/* renamed from: com.a.a.d.ba */
/* loaded from: classes.dex */
public final class SerializeWriter extends Writer {

    /* renamed from: a */
    protected char[] f7691a;

    /* renamed from: b */
    protected int f7692b;

    /* renamed from: c */
    protected int f7693c;

    /* renamed from: d */
    protected boolean f7694d;

    /* renamed from: e */
    protected boolean f7695e;

    /* renamed from: f */
    protected boolean f7696f;

    /* renamed from: g */
    protected boolean f7697g;

    /* renamed from: h */
    protected boolean f7698h;

    /* renamed from: i */
    protected boolean f7699i;

    /* renamed from: j */
    protected boolean f7700j;

    /* renamed from: k */
    protected boolean f7701k;

    /* renamed from: l */
    protected boolean f7702l;

    /* renamed from: m */
    protected boolean f7703m;

    /* renamed from: n */
    protected char f7704n;

    /* renamed from: o */
    protected int f7705o;

    /* renamed from: t */
    private final Writer f7706t;

    /* renamed from: q */
    private static final Charset f7688q = Charset.forName("UTF-8");

    /* renamed from: r */
    private static final ThreadLocal<char[]> f7689r = new ThreadLocal<>();

    /* renamed from: s */
    private static final ThreadLocal<byte[]> f7690s = new ThreadLocal<>();

    /* renamed from: p */
    static final int f7687p = (((((((((SerializerFeature.UseSingleQuotes.f7740E | 0) | SerializerFeature.BrowserSecure.f7740E) | SerializerFeature.BrowserCompatible.f7740E) | SerializerFeature.PrettyFormat.f7740E) | SerializerFeature.WriteEnumUsingToString.f7740E) | SerializerFeature.WriteNonStringValueAsString.f7740E) | SerializerFeature.WriteSlashAsSpecial.f7740E) | SerializerFeature.IgnoreErrorGetter.f7740E) | SerializerFeature.WriteClassName.f7740E) | SerializerFeature.NotWriteDefaultValue.f7740E;

    public SerializeWriter() {
        this(null);
    }

    public SerializeWriter(Writer writer) {
        this(writer, JSON.f7386g, SerializerFeature.f7711F);
    }

    public SerializeWriter(Writer writer, int i, SerializerFeature... bbVarArr) {
        this.f7705o = -1;
        this.f7706t = writer;
        this.f7691a = f7689r.get();
        if (this.f7691a != null) {
            f7689r.set(null);
        } else {
            this.f7691a = new char[2048];
        }
        for (SerializerFeature bbVar : bbVarArr) {
            i |= bbVar.m16998a();
        }
        this.f7693c = i;
        m17029a();
    }

    /* renamed from: a */
    public void m17016a(SerializerFeature bbVar, boolean z) {
        if (z) {
            this.f7693c |= bbVar.m16998a();
            if (bbVar == SerializerFeature.WriteEnumUsingToString) {
                this.f7693c &= ~SerializerFeature.WriteEnumUsingName.m16998a();
            } else if (bbVar == SerializerFeature.WriteEnumUsingName) {
                this.f7693c &= ~SerializerFeature.WriteEnumUsingToString.m16998a();
            }
        } else {
            this.f7693c = (~bbVar.m16998a()) & this.f7693c;
        }
        m17029a();
    }

    /* renamed from: a */
    protected void m17029a() {
        boolean z = true;
        this.f7695e = (this.f7693c & SerializerFeature.QuoteFieldNames.f7740E) != 0;
        this.f7694d = (this.f7693c & SerializerFeature.UseSingleQuotes.f7740E) != 0;
        this.f7696f = (this.f7693c & SerializerFeature.SortField.f7740E) != 0;
        this.f7697g = (this.f7693c & SerializerFeature.DisableCircularReferenceDetect.f7740E) != 0;
        this.f7698h = (this.f7693c & SerializerFeature.BeanToArray.f7740E) != 0;
        this.f7699i = (this.f7693c & SerializerFeature.WriteNonStringValueAsString.f7740E) != 0;
        this.f7700j = (this.f7693c & SerializerFeature.NotWriteDefaultValue.f7740E) != 0;
        this.f7701k = (this.f7693c & SerializerFeature.WriteEnumUsingName.f7740E) != 0;
        this.f7702l = (this.f7693c & SerializerFeature.WriteEnumUsingToString.f7740E) != 0;
        if (!this.f7695e || (this.f7693c & f7687p) != 0 || (!this.f7698h && !this.f7701k)) {
            z = false;
        }
        this.f7703m = z;
        this.f7704n = this.f7694d ? '\'' : '\"';
    }

    /* renamed from: a */
    public boolean m17017a(SerializerFeature bbVar) {
        return (bbVar.f7740E & this.f7693c) != 0;
    }

    /* renamed from: a */
    public boolean m17020a(int i) {
        return (i & this.f7693c) != 0;
    }

    @Override // java.io.Writer
    public void write(int i) {
        int i2 = this.f7692b + 1;
        if (i2 > this.f7691a.length) {
            if (this.f7706t == null) {
                m17005b(i2);
            } else {
                flush();
                i2 = 1;
            }
        }
        this.f7691a[this.f7692b] = (char) i;
        this.f7692b = i2;
    }

    @Override // java.io.Writer
    public void write(char[] cArr, int i, int i2) {
        int i3;
        if (i < 0 || i > cArr.length || i2 < 0 || (i3 = i + i2) > cArr.length || i3 < 0) {
            throw new IndexOutOfBoundsException();
        } else if (i2 != 0) {
            int i4 = this.f7692b + i2;
            if (i4 > this.f7691a.length) {
                if (this.f7706t == null) {
                    m17005b(i4);
                } else {
                    do {
                        char[] cArr2 = this.f7691a;
                        int length = cArr2.length;
                        int i5 = this.f7692b;
                        int i6 = length - i5;
                        System.arraycopy(cArr, i, cArr2, i5, i6);
                        this.f7692b = this.f7691a.length;
                        flush();
                        i2 -= i6;
                        i += i6;
                    } while (i2 > this.f7691a.length);
                    i4 = i2;
                }
            }
            System.arraycopy(cArr, i, this.f7691a, this.f7692b, i2);
            this.f7692b = i4;
        }
    }

    /* renamed from: b */
    public void m17005b(int i) {
        int i2 = this.f7705o;
        if (i2 == -1 || i < i2) {
            int length = ((this.f7691a.length * 3) / 2) + 1;
            if (length >= i) {
                i = length;
            }
            char[] cArr = new char[i];
            System.arraycopy(this.f7691a, 0, cArr, 0, this.f7692b);
            this.f7691a = cArr;
            return;
        }
        throw new JSONException("serialize exceeded MAX_OUTPUT_LENGTH=" + this.f7705o + ", minimumCapacity=" + i);
    }

    /* renamed from: a */
    public SerializeWriter append(CharSequence charSequence) {
        String charSequence2 = charSequence == null ? "null" : charSequence.toString();
        write(charSequence2, 0, charSequence2.length());
        return this;
    }

    /* renamed from: a */
    public SerializeWriter append(CharSequence charSequence, int i, int i2) {
        if (charSequence == null) {
            charSequence = "null";
        }
        String charSequence2 = charSequence.subSequence(i, i2).toString();
        write(charSequence2, 0, charSequence2.length());
        return this;
    }

    /* renamed from: a */
    public SerializeWriter append(char c) {
        write(c);
        return this;
    }

    @Override // java.io.Writer
    public void write(String str, int i, int i2) {
        int i3;
        int i4 = this.f7692b + i2;
        if (i4 > this.f7691a.length) {
            if (this.f7706t == null) {
                m17005b(i4);
            } else {
                while (true) {
                    char[] cArr = this.f7691a;
                    int length = cArr.length;
                    int i5 = this.f7692b;
                    int i6 = length - i5;
                    i3 = i + i6;
                    str.getChars(i, i3, cArr, i5);
                    this.f7692b = this.f7691a.length;
                    flush();
                    i2 -= i6;
                    if (i2 <= this.f7691a.length) {
                        break;
                    }
                    i = i3;
                }
                i4 = i2;
                i = i3;
            }
        }
        str.getChars(i, i2 + i, this.f7691a, this.f7692b);
        this.f7692b = i4;
    }

    public String toString() {
        return new String(this.f7691a, 0, this.f7692b);
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.f7706t != null && this.f7692b > 0) {
            flush();
        }
        char[] cArr = this.f7691a;
        if (cArr.length <= 65536) {
            f7689r.set(cArr);
        }
        this.f7691a = null;
    }

    @Override // java.io.Writer
    public void write(String str) {
        if (str == null) {
            m17007b();
        } else {
            write(str, 0, str.length());
        }
    }

    /* renamed from: c */
    public void m17001c(int i) {
        if (i == Integer.MIN_VALUE) {
            write("-2147483648");
            return;
        }
        int a = i < 0 ? IOUtils.m16932a(-i) + 1 : IOUtils.m16932a(i);
        int i2 = this.f7692b + a;
        if (i2 > this.f7691a.length) {
            if (this.f7706t == null) {
                m17005b(i2);
            } else {
                char[] cArr = new char[a];
                IOUtils.m16931a(i, a, cArr);
                write(cArr, 0, cArr.length);
                return;
            }
        }
        IOUtils.m16931a(i, i2, this.f7691a);
        this.f7692b = i2;
    }

    /* renamed from: a */
    public void m17008a(byte[] bArr) {
        if (m17020a(SerializerFeature.WriteClassName.f7740E)) {
            m17002b(bArr);
            return;
        }
        int length = bArr.length;
        char c = this.f7694d ? '\'' : '\"';
        if (length == 0) {
            write(this.f7694d ? "''" : "\"\"");
            return;
        }
        char[] cArr = IOUtils.f7833p;
        int i = (length / 3) * 3;
        int i2 = length - 1;
        int i3 = this.f7692b;
        int i4 = (((i2 / 3) + 1) << 2) + i3 + 2;
        int i5 = 0;
        if (i4 > this.f7691a.length) {
            if (this.f7706t != null) {
                write(c);
                int i6 = 0;
                while (i6 < i) {
                    int i7 = i6 + 1;
                    int i8 = i7 + 1;
                    int i9 = ((bArr[i6] & SocksProxyConstants.NO_ACCEPTABLE_AUTH_METHOD) << 16) | ((bArr[i7] & SocksProxyConstants.NO_ACCEPTABLE_AUTH_METHOD) << 8);
                    i6 = i8 + 1;
                    int i10 = i9 | (bArr[i8] & SocksProxyConstants.NO_ACCEPTABLE_AUTH_METHOD);
                    write(cArr[(i10 >>> 18) & 63]);
                    write(cArr[(i10 >>> 12) & 63]);
                    write(cArr[(i10 >>> 6) & 63]);
                    write(cArr[i10 & 63]);
                }
                int i11 = length - i;
                if (i11 > 0) {
                    int i12 = (bArr[i] & SocksProxyConstants.NO_ACCEPTABLE_AUTH_METHOD) << 10;
                    if (i11 == 2) {
                        i5 = (bArr[i2] & SocksProxyConstants.NO_ACCEPTABLE_AUTH_METHOD) << 2;
                    }
                    int i13 = i12 | i5;
                    write(cArr[i13 >> 12]);
                    write(cArr[(i13 >>> 6) & 63]);
                    write(i11 == 2 ? cArr[i13 & 63] : '=');
                    write(61);
                }
                write(c);
                return;
            }
            m17005b(i4);
        }
        this.f7692b = i4;
        int i14 = i3 + 1;
        this.f7691a[i3] = c;
        int i15 = 0;
        while (i15 < i) {
            int i16 = i15 + 1;
            int i17 = i16 + 1;
            int i18 = ((bArr[i15] & SocksProxyConstants.NO_ACCEPTABLE_AUTH_METHOD) << 16) | ((bArr[i16] & SocksProxyConstants.NO_ACCEPTABLE_AUTH_METHOD) << 8);
            i15 = i17 + 1;
            int i19 = i18 | (bArr[i17] & SocksProxyConstants.NO_ACCEPTABLE_AUTH_METHOD);
            char[] cArr2 = this.f7691a;
            int i20 = i14 + 1;
            cArr2[i14] = cArr[(i19 >>> 18) & 63];
            int i21 = i20 + 1;
            cArr2[i20] = cArr[(i19 >>> 12) & 63];
            int i22 = i21 + 1;
            cArr2[i21] = cArr[(i19 >>> 6) & 63];
            i14 = i22 + 1;
            cArr2[i22] = cArr[i19 & 63];
        }
        int i23 = length - i;
        if (i23 > 0) {
            int i24 = (bArr[i] & SocksProxyConstants.NO_ACCEPTABLE_AUTH_METHOD) << 10;
            if (i23 == 2) {
                i5 = (bArr[i2] & SocksProxyConstants.NO_ACCEPTABLE_AUTH_METHOD) << 2;
            }
            int i25 = i24 | i5;
            char[] cArr3 = this.f7691a;
            cArr3[i4 - 5] = cArr[i25 >> 12];
            cArr3[i4 - 4] = cArr[(i25 >>> 6) & 63];
            cArr3[i4 - 3] = i23 == 2 ? cArr[i25 & 63] : '=';
            this.f7691a[i4 - 2] = '=';
        }
        this.f7691a[i4 - 1] = c;
    }

    /* renamed from: b */
    public void m17002b(byte[] bArr) {
        int i = 2;
        int length = this.f7692b + (bArr.length * 2) + 3;
        int i2 = 0;
        if (length > this.f7691a.length) {
            if (this.f7706t != null) {
                char[] cArr = new char[bArr.length + 3];
                cArr[0] = 'x';
                cArr[1] = '\'';
                while (i2 < bArr.length) {
                    int i3 = bArr[i2] & SocksProxyConstants.NO_ACCEPTABLE_AUTH_METHOD;
                    int i4 = i3 >> 4;
                    int i5 = i3 & 15;
                    int i6 = i + 1;
                    cArr[i] = (char) (i4 + (i4 < 10 ? 48 : 55));
                    i = i6 + 1;
                    cArr[i6] = (char) (i5 + (i5 < 10 ? 48 : 55));
                    i2++;
                }
                cArr[i] = '\'';
                try {
                    this.f7706t.write(cArr);
                    return;
                } catch (IOException e) {
                    throw new JSONException("writeBytes error.", e);
                }
            } else {
                m17005b(length);
            }
        }
        char[] cArr2 = this.f7691a;
        int i7 = this.f7692b;
        this.f7692b = i7 + 1;
        cArr2[i7] = 'x';
        int i8 = this.f7692b;
        this.f7692b = i8 + 1;
        cArr2[i8] = '\'';
        while (i2 < bArr.length) {
            int i9 = bArr[i2] & SocksProxyConstants.NO_ACCEPTABLE_AUTH_METHOD;
            int i10 = i9 >> 4;
            int i11 = i9 & 15;
            char[] cArr3 = this.f7691a;
            int i12 = this.f7692b;
            this.f7692b = i12 + 1;
            cArr3[i12] = (char) (i10 + (i10 < 10 ? 48 : 55));
            char[] cArr4 = this.f7691a;
            int i13 = this.f7692b;
            this.f7692b = i13 + 1;
            cArr4[i13] = (char) (i11 + (i11 < 10 ? 48 : 55));
            i2++;
        }
        char[] cArr5 = this.f7691a;
        int i14 = this.f7692b;
        this.f7692b = i14 + 1;
        cArr5[i14] = '\'';
    }

    /* renamed from: a */
    public void m17021a(float f, boolean z) {
        if (Float.isNaN(f) || Float.isInfinite(f)) {
            m17007b();
            return;
        }
        String f2 = Float.toString(f);
        if (m17017a(SerializerFeature.WriteNullNumberAsZero) && f2.endsWith(".0")) {
            f2 = f2.substring(0, f2.length() - 2);
        }
        write(f2);
        if (z && m17017a(SerializerFeature.WriteClassName)) {
            write(70);
        }
    }

    /* renamed from: a */
    public void m17022a(double d, boolean z) {
        if (Double.isNaN(d) || Double.isInfinite(d)) {
            m17007b();
            return;
        }
        String d2 = Double.toString(d);
        if (m17017a(SerializerFeature.WriteNullNumberAsZero) && d2.endsWith(".0")) {
            d2 = d2.substring(0, d2.length() - 2);
        }
        write(d2);
        if (z && m17017a(SerializerFeature.WriteClassName)) {
            write(68);
        }
    }

    /* renamed from: a */
    public void m17013a(Enum<?> r3) {
        if (r3 == null) {
            m17007b();
            return;
        }
        String str = null;
        if (this.f7701k && !this.f7702l) {
            str = r3.name();
        } else if (this.f7702l) {
            str = r3.toString();
        }
        if (str != null) {
            int i = m17017a(SerializerFeature.UseSingleQuotes) ? 39 : 34;
            write(i);
            write(str);
            write(i);
            return;
        }
        m17001c(r3.ordinal());
    }

    /* renamed from: a */
    public void m17018a(long j) {
        boolean z = m17017a(SerializerFeature.BrowserCompatible) && !m17017a(SerializerFeature.WriteClassName) && (j > 9007199254740991L || j < -9007199254740991L);
        if (j != Long.MIN_VALUE) {
            int a = j < 0 ? IOUtils.m16930a(-j) + 1 : IOUtils.m16930a(j);
            int i = this.f7692b + a;
            if (z) {
                i += 2;
            }
            if (i > this.f7691a.length) {
                if (this.f7706t == null) {
                    m17005b(i);
                } else {
                    char[] cArr = new char[a];
                    IOUtils.m16929a(j, a, cArr);
                    if (z) {
                        write(34);
                        write(cArr, 0, cArr.length);
                        write(34);
                        return;
                    }
                    write(cArr, 0, cArr.length);
                    return;
                }
            }
            if (z) {
                char[] cArr2 = this.f7691a;
                cArr2[this.f7692b] = '\"';
                int i2 = i - 1;
                IOUtils.m16929a(j, i2, cArr2);
                this.f7691a[i2] = '\"';
            } else {
                IOUtils.m16929a(j, i, this.f7691a);
            }
            this.f7692b = i;
        } else if (z) {
            write("\"-9223372036854775808\"");
        } else {
            write("-9223372036854775808");
        }
    }

    /* renamed from: b */
    public void m17007b() {
        write("null");
    }

    /* renamed from: b */
    public void m17004b(SerializerFeature bbVar) {
        m17019a(0, bbVar.f7740E);
    }

    /* renamed from: a */
    public void m17019a(int i, int i2) {
        if ((i & i2) == 0 && (this.f7693c & i2) == 0) {
            m17007b();
        } else if (i2 == SerializerFeature.WriteNullListAsEmpty.f7740E) {
            write("[]");
        } else if (i2 == SerializerFeature.WriteNullStringAsEmpty.f7740E) {
            m17012a("");
        } else if (i2 == SerializerFeature.WriteNullBooleanAsFalse.f7740E) {
            write(BUGLY.SDK_IS_DEV);
        } else if (i2 == SerializerFeature.WriteNullNumberAsZero.f7740E) {
            write(48);
        } else {
            m17007b();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:250:0x050b  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x0547  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m17011a(java.lang.String r19, char r20) {
        /*
            Method dump skipped, instructions count: 1476
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p168a.p169a.p174d.SerializeWriter.m17011a(java.lang.String, char):void");
    }

    /* renamed from: a */
    public void m17009a(boolean z) {
        if (z) {
            write("true");
        } else {
            write(BUGLY.SDK_IS_DEV);
        }
    }

    /* renamed from: a */
    public void m17025a(char c, String str, int i) {
        if (i == Integer.MIN_VALUE || !this.f7695e) {
            write(c);
            m17000c(str);
            m17001c(i);
            return;
        }
        int a = i < 0 ? IOUtils.m16932a(-i) + 1 : IOUtils.m16932a(i);
        int length = str.length();
        int i2 = this.f7692b + length + 4 + a;
        if (i2 > this.f7691a.length) {
            if (this.f7706t != null) {
                write(c);
                m17000c(str);
                m17001c(i);
                return;
            }
            m17005b(i2);
        }
        int i3 = this.f7692b;
        this.f7692b = i2;
        char[] cArr = this.f7691a;
        cArr[i3] = c;
        int i4 = i3 + length + 1;
        cArr[i3 + 1] = this.f7704n;
        str.getChars(0, length, cArr, i3 + 2);
        char[] cArr2 = this.f7691a;
        cArr2[i4 + 1] = this.f7704n;
        cArr2[i4 + 2] = ':';
        IOUtils.m16931a(i, this.f7692b, cArr2);
    }

    /* renamed from: a */
    public void m17024a(char c, String str, long j) {
        if (j == Long.MIN_VALUE || !this.f7695e) {
            write(c);
            m17000c(str);
            m17018a(j);
            return;
        }
        int a = j < 0 ? IOUtils.m16930a(-j) + 1 : IOUtils.m16930a(j);
        int length = str.length();
        int i = this.f7692b + length + 4 + a;
        if (i > this.f7691a.length) {
            if (this.f7706t != null) {
                write(c);
                m17000c(str);
                m17018a(j);
                return;
            }
            m17005b(i);
        }
        int i2 = this.f7692b;
        this.f7692b = i;
        char[] cArr = this.f7691a;
        cArr[i2] = c;
        int i3 = i2 + length + 1;
        cArr[i2 + 1] = this.f7704n;
        str.getChars(0, length, cArr, i2 + 2);
        char[] cArr2 = this.f7691a;
        cArr2[i3 + 1] = this.f7704n;
        cArr2[i3 + 2] = ':';
        IOUtils.m16929a(j, this.f7692b, cArr2);
    }

    /* renamed from: a */
    public void m17026a(char c, String str, double d) {
        write(c);
        m17000c(str);
        m17022a(d, false);
    }

    /* renamed from: a */
    public void m17023a(char c, String str, String str2) {
        if (!this.f7695e) {
            write(c);
            m17000c(str);
            if (str2 == null) {
                m17007b();
            } else {
                m17012a(str2);
            }
        } else if (this.f7694d) {
            write(c);
            m17000c(str);
            if (str2 == null) {
                m17007b();
            } else {
                m17012a(str2);
            }
        } else if (m17017a(SerializerFeature.BrowserSecure)) {
            write(c);
            m17011a(str, ':');
            m17011a(str2, (char) 0);
        } else if (m17017a(SerializerFeature.BrowserCompatible)) {
            write(c);
            m17011a(str, ':');
            m17011a(str2, (char) 0);
        } else {
            m17006b(c, str, str2);
        }
    }

    /* renamed from: b */
    public void m17006b(char c, String str, String str2) {
        int i;
        int i2;
        int length = str.length();
        int i3 = this.f7692b;
        if (str2 == null) {
            i2 = i3 + length + 8;
            i = 4;
        } else {
            i = str2.length();
            i2 = i3 + length + i + 6;
        }
        int i4 = 0;
        if (i2 > this.f7691a.length) {
            if (this.f7706t != null) {
                write(c);
                m17011a(str, ':');
                m17011a(str2, (char) 0);
                return;
            }
            m17005b(i2);
        }
        char[] cArr = this.f7691a;
        int i5 = this.f7692b;
        cArr[i5] = c;
        int i6 = i5 + 2;
        int i7 = i6 + length;
        cArr[i5 + 1] = '\"';
        str.getChars(0, length, cArr, i6);
        this.f7692b = i2;
        char[] cArr2 = this.f7691a;
        cArr2[i7] = '\"';
        int i8 = i7 + 1;
        int i9 = i8 + 1;
        cArr2[i8] = ':';
        if (str2 == null) {
            int i10 = i9 + 1;
            cArr2[i9] = 'n';
            int i11 = i10 + 1;
            cArr2[i10] = 'u';
            cArr2[i11] = 'l';
            cArr2[i11 + 1] = 'l';
            return;
        }
        int i12 = i9 + 1;
        cArr2[i9] = '\"';
        int i13 = i12 + i;
        str2.getChars(0, i, cArr2, i12);
        int i14 = i2;
        char c2 = 0;
        int i15 = -1;
        int i16 = -1;
        for (int i17 = i12; i17 < i13; i17++) {
            char c3 = this.f7691a[i17];
            if (c3 >= ']') {
                if (c3 >= 127 && (c3 == 8232 || c3 == 8233 || c3 < 160)) {
                    if (i15 == -1) {
                        i15 = i17;
                    }
                    i4++;
                    i14 += 4;
                    i16 = i17;
                    c2 = c3;
                }
            } else if (m17027a(c3, this.f7693c)) {
                i4++;
                if (c3 < IOUtils.f7823f.length && IOUtils.f7823f[c3] == 4) {
                    i14 += 4;
                }
                if (i15 == -1) {
                    i15 = i17;
                    i16 = i15;
                    c2 = c3;
                } else {
                    i16 = i17;
                    c2 = c3;
                }
            }
        }
        if (i4 > 0) {
            int i18 = i14 + i4;
            if (i18 > this.f7691a.length) {
                m17005b(i18);
            }
            this.f7692b = i18;
            if (i4 == 1) {
                if (c2 == 8232) {
                    int i19 = i16 + 1;
                    char[] cArr3 = this.f7691a;
                    System.arraycopy(cArr3, i19, cArr3, i16 + 6, (i13 - i16) - 1);
                    char[] cArr4 = this.f7691a;
                    cArr4[i16] = com.tencent.qcloud.core.util.IOUtils.DIR_SEPARATOR_WINDOWS;
                    cArr4[i19] = 'u';
                    int i20 = i19 + 1;
                    cArr4[i20] = '2';
                    int i21 = i20 + 1;
                    cArr4[i21] = '0';
                    int i22 = i21 + 1;
                    cArr4[i22] = '2';
                    cArr4[i22 + 1] = '8';
                } else if (c2 == 8233) {
                    int i23 = i16 + 1;
                    char[] cArr5 = this.f7691a;
                    System.arraycopy(cArr5, i23, cArr5, i16 + 6, (i13 - i16) - 1);
                    char[] cArr6 = this.f7691a;
                    cArr6[i16] = com.tencent.qcloud.core.util.IOUtils.DIR_SEPARATOR_WINDOWS;
                    cArr6[i23] = 'u';
                    int i24 = i23 + 1;
                    cArr6[i24] = '2';
                    int i25 = i24 + 1;
                    cArr6[i25] = '0';
                    int i26 = i25 + 1;
                    cArr6[i26] = '2';
                    cArr6[i26 + 1] = '9';
                } else if (c2 >= IOUtils.f7823f.length || IOUtils.f7823f[c2] != 4) {
                    int i27 = i16 + 1;
                    char[] cArr7 = this.f7691a;
                    System.arraycopy(cArr7, i27, cArr7, i16 + 2, (i13 - i16) - 1);
                    char[] cArr8 = this.f7691a;
                    cArr8[i16] = com.tencent.qcloud.core.util.IOUtils.DIR_SEPARATOR_WINDOWS;
                    cArr8[i27] = IOUtils.f7827j[c2];
                } else {
                    int i28 = i16 + 1;
                    char[] cArr9 = this.f7691a;
                    System.arraycopy(cArr9, i28, cArr9, i16 + 6, (i13 - i16) - 1);
                    char[] cArr10 = this.f7691a;
                    cArr10[i16] = com.tencent.qcloud.core.util.IOUtils.DIR_SEPARATOR_WINDOWS;
                    int i29 = i28 + 1;
                    cArr10[i28] = 'u';
                    int i30 = i29 + 1;
                    cArr10[i29] = IOUtils.f7820c[(c2 >>> '\f') & 15];
                    int i31 = i30 + 1;
                    this.f7691a[i30] = IOUtils.f7820c[(c2 >>> '\b') & 15];
                    this.f7691a[i31] = IOUtils.f7820c[(c2 >>> 4) & 15];
                    this.f7691a[i31 + 1] = IOUtils.f7820c[c2 & 15];
                }
            } else if (i4 > 1) {
                for (int i32 = i15 - i12; i32 < str2.length(); i32++) {
                    char charAt = str2.charAt(i32);
                    if ((charAt < IOUtils.f7823f.length && IOUtils.f7823f[charAt] != 0) || (charAt == '/' && m17017a(SerializerFeature.WriteSlashAsSpecial))) {
                        int i33 = i15 + 1;
                        this.f7691a[i15] = com.tencent.qcloud.core.util.IOUtils.DIR_SEPARATOR_WINDOWS;
                        if (IOUtils.f7823f[charAt] == 4) {
                            char[] cArr11 = this.f7691a;
                            int i34 = i33 + 1;
                            cArr11[i33] = 'u';
                            int i35 = i34 + 1;
                            cArr11[i34] = IOUtils.f7820c[(charAt >>> '\f') & 15];
                            int i36 = i35 + 1;
                            this.f7691a[i35] = IOUtils.f7820c[(charAt >>> '\b') & 15];
                            int i37 = i36 + 1;
                            this.f7691a[i36] = IOUtils.f7820c[(charAt >>> 4) & 15];
                            i15 = i37 + 1;
                            this.f7691a[i37] = IOUtils.f7820c[charAt & 15];
                        } else {
                            i15 = i33 + 1;
                            this.f7691a[i33] = IOUtils.f7827j[charAt];
                        }
                    } else if (charAt == 8232 || charAt == 8233) {
                        char[] cArr12 = this.f7691a;
                        int i38 = i15 + 1;
                        cArr12[i15] = com.tencent.qcloud.core.util.IOUtils.DIR_SEPARATOR_WINDOWS;
                        int i39 = i38 + 1;
                        cArr12[i38] = 'u';
                        int i40 = i39 + 1;
                        cArr12[i39] = IOUtils.f7820c[(charAt >>> '\f') & 15];
                        int i41 = i40 + 1;
                        this.f7691a[i40] = IOUtils.f7820c[(charAt >>> '\b') & 15];
                        int i42 = i41 + 1;
                        this.f7691a[i41] = IOUtils.f7820c[(charAt >>> 4) & 15];
                        i15 = i42 + 1;
                        this.f7691a[i42] = IOUtils.f7820c[charAt & 15];
                    } else {
                        i15++;
                        this.f7691a[i15] = charAt;
                    }
                }
            }
        }
        this.f7691a[this.f7692b - 1] = '\"';
    }

    /* renamed from: a */
    static boolean m17027a(char c, int i) {
        if (c == ' ') {
            return false;
        }
        if (c == '/') {
            return (SerializerFeature.WriteSlashAsSpecial.f7740E & i) != 0;
        }
        if (c <= '#' || c == '\\') {
            return c <= 31 || c == '\\' || c == '\"';
        }
        return false;
    }

    /* renamed from: a */
    public void m17012a(String str) {
        if (this.f7694d) {
            m17003b(str);
        } else {
            m17011a(str, (char) 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public void m17003b(String str) {
        int i = 0;
        if (str == null) {
            int i2 = this.f7692b + 4;
            if (i2 > this.f7691a.length) {
                m17005b(i2);
            }
            "null".getChars(0, 4, this.f7691a, this.f7692b);
            this.f7692b = i2;
            return;
        }
        int length = str.length();
        int i3 = this.f7692b + length + 2;
        if (i3 > this.f7691a.length) {
            if (this.f7706t != null) {
                write(39);
                while (i < str.length()) {
                    char charAt = str.charAt(i);
                    if (charAt <= '\r' || charAt == '\\' || charAt == '\'' || (charAt == '/' && m17017a(SerializerFeature.WriteSlashAsSpecial))) {
                        write(92);
                        write(IOUtils.f7827j[charAt]);
                    } else {
                        write(charAt);
                    }
                    i++;
                }
                write(39);
                return;
            }
            m17005b(i3);
        }
        int i4 = this.f7692b;
        int i5 = i4 + 1;
        int i6 = i5 + length;
        char[] cArr = this.f7691a;
        cArr[i4] = '\'';
        str.getChars(0, length, cArr, i5);
        this.f7692b = i3;
        int i7 = -1;
        char c = 0;
        for (int i8 = i5; i8 < i6; i8++) {
            char c2 = this.f7691a[i8];
            if (c2 <= '\r' || c2 == '\\' || c2 == '\'' || (c2 == '/' && m17017a(SerializerFeature.WriteSlashAsSpecial))) {
                i++;
                i7 = i8;
                c = c2;
            }
        }
        int i9 = i3 + i;
        if (i9 > this.f7691a.length) {
            m17005b(i9);
        }
        this.f7692b = i9;
        if (i == 1) {
            char[] cArr2 = this.f7691a;
            int i10 = i7 + 1;
            System.arraycopy(cArr2, i10, cArr2, i7 + 2, (i6 - i7) - 1);
            char[] cArr3 = this.f7691a;
            cArr3[i7] = com.tencent.qcloud.core.util.IOUtils.DIR_SEPARATOR_WINDOWS;
            cArr3[i10] = IOUtils.f7827j[c];
        } else if (i > 1) {
            char[] cArr4 = this.f7691a;
            int i11 = i7 + 1;
            System.arraycopy(cArr4, i11, cArr4, i7 + 2, (i6 - i7) - 1);
            char[] cArr5 = this.f7691a;
            cArr5[i7] = com.tencent.qcloud.core.util.IOUtils.DIR_SEPARATOR_WINDOWS;
            cArr5[i11] = IOUtils.f7827j[c];
            int i12 = i6 + 1;
            for (int i13 = i11 - 2; i13 >= i5; i13--) {
                char c3 = this.f7691a[i13];
                if (c3 <= '\r' || c3 == '\\' || c3 == '\'' || (c3 == '/' && m17017a(SerializerFeature.WriteSlashAsSpecial))) {
                    char[] cArr6 = this.f7691a;
                    int i14 = i13 + 1;
                    System.arraycopy(cArr6, i14, cArr6, i13 + 2, (i12 - i13) - 1);
                    char[] cArr7 = this.f7691a;
                    cArr7[i13] = com.tencent.qcloud.core.util.IOUtils.DIR_SEPARATOR_WINDOWS;
                    cArr7[i14] = IOUtils.f7827j[c3];
                    i12++;
                }
            }
        }
        this.f7691a[this.f7692b - 1] = '\'';
    }

    /* renamed from: c */
    public void m17000c(String str) {
        m17010a(str, false);
    }

    /* renamed from: a */
    public void m17010a(String str, boolean z) {
        if (str == null) {
            write("null:");
        } else if (this.f7694d) {
            if (this.f7695e) {
                m17003b(str);
                write(58);
                return;
            }
            m16999d(str);
        } else if (this.f7695e) {
            m17011a(str, ':');
        } else {
            boolean z2 = str.length() == 0;
            int i = 0;
            while (true) {
                if (i >= str.length()) {
                    break;
                } else if (m17027a(str.charAt(i), 0)) {
                    z2 = true;
                    break;
                } else {
                    i++;
                }
            }
            if (z2) {
                m17011a(str, ':');
                return;
            }
            write(str);
            write(58);
        }
    }

    /* renamed from: d */
    private void m16999d(String str) {
        int i;
        byte[] bArr = IOUtils.f7824g;
        int length = str.length();
        boolean z = true;
        int i2 = this.f7692b + length + 1;
        int i3 = 0;
        if (i2 > this.f7691a.length) {
            if (this.f7706t == null) {
                m17005b(i2);
            } else if (length == 0) {
                write(39);
                write(39);
                write(58);
                return;
            } else {
                int i4 = 0;
                while (true) {
                    if (i4 < length) {
                        char charAt = str.charAt(i4);
                        if (charAt < bArr.length && bArr[charAt] != 0) {
                            break;
                        }
                        i4++;
                    } else {
                        z = false;
                        break;
                    }
                }
                if (z) {
                    write(39);
                }
                while (i3 < length) {
                    char charAt2 = str.charAt(i3);
                    if (charAt2 >= bArr.length || bArr[charAt2] == 0) {
                        write(charAt2);
                    } else {
                        write(92);
                        write(IOUtils.f7827j[charAt2]);
                    }
                    i3++;
                }
                if (z) {
                    write(39);
                }
                write(58);
                return;
            }
        }
        if (length == 0) {
            int i5 = this.f7692b;
            if (i5 + 3 > this.f7691a.length) {
                m17005b(i5 + 3);
            }
            char[] cArr = this.f7691a;
            int i6 = this.f7692b;
            this.f7692b = i6 + 1;
            cArr[i6] = '\'';
            int i7 = this.f7692b;
            this.f7692b = i7 + 1;
            cArr[i7] = '\'';
            int i8 = this.f7692b;
            this.f7692b = i8 + 1;
            cArr[i8] = ':';
            return;
        }
        int i9 = this.f7692b;
        int i10 = i9 + length;
        str.getChars(0, length, this.f7691a, i9);
        this.f7692b = i2;
        int i11 = i9;
        boolean z2 = false;
        while (i11 < i10) {
            char[] cArr2 = this.f7691a;
            char c = cArr2[i11];
            if (c >= bArr.length || bArr[c] == 0) {
                i = i11;
            } else if (!z2) {
                i2 += 3;
                if (i2 > cArr2.length) {
                    m17005b(i2);
                }
                this.f7692b = i2;
                char[] cArr3 = this.f7691a;
                int i12 = i11 + 1;
                System.arraycopy(cArr3, i12, cArr3, i11 + 3, (i10 - i11) - 1);
                char[] cArr4 = this.f7691a;
                System.arraycopy(cArr4, i3, cArr4, 1, i11);
                char[] cArr5 = this.f7691a;
                cArr5[i9] = '\'';
                cArr5[i12] = com.tencent.qcloud.core.util.IOUtils.DIR_SEPARATOR_WINDOWS;
                int i13 = i12 + 1;
                cArr5[i13] = IOUtils.f7827j[c];
                i10 += 2;
                this.f7691a[this.f7692b - 2] = '\'';
                i = i13;
                z2 = true;
            } else {
                i2++;
                if (i2 > cArr2.length) {
                    m17005b(i2);
                }
                this.f7692b = i2;
                char[] cArr6 = this.f7691a;
                i = i11 + 1;
                System.arraycopy(cArr6, i, cArr6, i11 + 2, i10 - i11);
                char[] cArr7 = this.f7691a;
                cArr7[i11] = com.tencent.qcloud.core.util.IOUtils.DIR_SEPARATOR_WINDOWS;
                cArr7[i] = IOUtils.f7827j[c];
                i10++;
            }
            i11 = i + 1;
            i3 = 0;
        }
        this.f7691a[i2 - 1] = ':';
    }

    @Override // java.io.Writer, java.io.Flushable
    public void flush() {
        Writer writer = this.f7706t;
        if (writer != null) {
            try {
                writer.write(this.f7691a, 0, this.f7692b);
                this.f7706t.flush();
                this.f7692b = 0;
            } catch (IOException e) {
                throw new JSONException(e.getMessage(), e);
            }
        }
    }
}
