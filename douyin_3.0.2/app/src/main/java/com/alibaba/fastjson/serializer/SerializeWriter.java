package com.alibaba.fastjson.serializer;

import androidx.room.RoomDatabase;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.parser.JSONLexer;
import java.io.IOException;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.io.Writer;
import java.nio.charset.Charset;
import kotlin.text.Typography;
import kotlinx.coroutines.scheduling.C6359n;

/* renamed from: com.alibaba.fastjson.serializer.z */
/* loaded from: classes.dex */
public final class SerializeWriter extends Writer {

    /* renamed from: m */
    public static final char[] f9359m;

    /* renamed from: a */
    protected char[] f9361a;

    /* renamed from: b */
    protected int f9362b;

    /* renamed from: c */
    protected int f9363c;

    /* renamed from: d */
    protected final Writer f9364d;

    /* renamed from: n */
    private static final ThreadLocal<char[]> f9360n = new ThreadLocal<>();

    /* renamed from: e */
    static final int[] f9351e = {9, 99, RoomDatabase.MAX_BIND_PARAMETER_CNT, 9999, 99999, 999999, 9999999, 99999999, 999999999, Integer.MAX_VALUE};

    /* renamed from: f */
    static final char[] f9352f = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z'};

    /* renamed from: g */
    static final char[] f9353g = {'0', '0', '0', '0', '0', '0', '0', '0', '0', '0', '1', '1', '1', '1', '1', '1', '1', '1', '1', '1', '2', '2', '2', '2', '2', '2', '2', '2', '2', '2', '3', '3', '3', '3', '3', '3', '3', '3', '3', '3', '4', '4', '4', '4', '4', '4', '4', '4', '4', '4', '5', '5', '5', '5', '5', '5', '5', '5', '5', '5', '6', '6', '6', '6', '6', '6', '6', '6', '6', '6', '7', '7', '7', '7', '7', '7', '7', '7', '7', '7', '8', '8', '8', '8', '8', '8', '8', '8', '8', '8', '9', '9', '9', '9', '9', '9', '9', '9', '9', '9'};

    /* renamed from: h */
    static final char[] f9354h = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9'};

    /* renamed from: i */
    static final char[] f9355i = {'0', '0', '0', '1', '0', '2', '0', '3', '0', '4', '0', '5', '0', '6', '0', '7', '0', '8', '0', '9', '0', 'A', '0', 'B', '0', 'C', '0', 'D', '0', 'E', '0', 'F', '1', '0', '1', '1', '1', '2', '1', '3', '1', '4', '1', '5', '1', '6', '1', '7', '1', '8', '1', '9', '1', 'A', '1', 'B', '1', 'C', '1', 'D', '1', 'E', '1', 'F', '2', '0', '2', '1', '2', '2', '2', '3', '2', '4', '2', '5', '2', '6', '2', '7', '2', '8', '2', '9', '2', 'A', '2', 'B', '2', 'C', '2', 'D', '2', 'E', '2', 'F'};

    /* renamed from: j */
    static final byte[] f9356j = new byte[161];

    /* renamed from: k */
    static final byte[] f9357k = new byte[161];

    /* renamed from: l */
    static final char[] f9358l = new char[93];

    static {
        byte[] bArr = f9356j;
        bArr[0] = 4;
        bArr[1] = 4;
        bArr[2] = 4;
        bArr[3] = 4;
        bArr[4] = 4;
        bArr[5] = 4;
        bArr[6] = 4;
        bArr[7] = 4;
        bArr[8] = 1;
        bArr[9] = 1;
        bArr[10] = 1;
        bArr[11] = 4;
        bArr[12] = 1;
        bArr[13] = 1;
        bArr[34] = 1;
        bArr[92] = 1;
        byte[] bArr2 = f9357k;
        bArr2[0] = 4;
        bArr2[1] = 4;
        bArr2[2] = 4;
        bArr2[3] = 4;
        bArr2[4] = 4;
        bArr2[5] = 4;
        bArr2[6] = 4;
        bArr2[7] = 4;
        bArr2[8] = 1;
        bArr2[9] = 1;
        bArr2[10] = 1;
        bArr2[11] = 4;
        bArr2[12] = 1;
        bArr2[13] = 1;
        bArr2[92] = 1;
        bArr2[39] = 1;
        for (int i = 14; i <= 31; i++) {
            f9356j[i] = 4;
            f9357k[i] = 4;
        }
        for (int i2 = C6359n.f32699c; i2 < 160; i2++) {
            f9356j[i2] = 4;
            f9357k[i2] = 4;
        }
        char[] cArr = f9358l;
        cArr[0] = '0';
        cArr[1] = '1';
        cArr[2] = '2';
        cArr[3] = '3';
        cArr[4] = '4';
        cArr[5] = '5';
        cArr[6] = '6';
        cArr[7] = '7';
        cArr[8] = 'b';
        cArr[9] = 't';
        cArr[10] = 'n';
        cArr[11] = 'v';
        cArr[12] = 'f';
        cArr[13] = 'r';
        cArr[34] = Typography.quote;
        cArr[39] = '\'';
        cArr[47] = '/';
        cArr[92] = '\\';
        f9359m = new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    }

    public SerializeWriter() {
        this((Writer) null);
    }

    public SerializeWriter(Writer writer) {
        this.f9364d = writer;
        this.f9363c = JSON.DEFAULT_GENERATE_FEATURE;
        this.f9361a = f9360n.get();
        ThreadLocal<char[]> threadLocal = f9360n;
        if (threadLocal != null) {
            threadLocal.set(null);
        }
        if (this.f9361a == null) {
            this.f9361a = new char[1024];
        }
    }

    public SerializeWriter(SerializerFeature... serializerFeatureArr) {
        this(null, 0, serializerFeatureArr);
    }

    public SerializeWriter(Writer writer, int i, SerializerFeature[] serializerFeatureArr) {
        this.f9364d = writer;
        this.f9361a = f9360n.get();
        if (this.f9361a != null) {
            f9360n.set(null);
        }
        if (this.f9361a == null) {
            this.f9361a = new char[1024];
        }
        for (SerializerFeature serializerFeature : serializerFeatureArr) {
            i |= serializerFeature.mask;
        }
        this.f9363c = i;
    }

    public SerializeWriter(int i) {
        this(null, i);
    }

    public SerializeWriter(Writer writer, int i) {
        this.f9364d = writer;
        if (i > 0) {
            this.f9361a = new char[i];
            return;
        }
        throw new IllegalArgumentException("Negative initial size: " + i);
    }

    /* renamed from: a */
    public void m29325a(SerializerFeature serializerFeature, boolean z) {
        if (z) {
            this.f9363c = serializerFeature.mask | this.f9363c;
            return;
        }
        this.f9363c = (~serializerFeature.mask) & this.f9363c;
    }

    /* renamed from: a */
    public boolean m29326a(SerializerFeature serializerFeature) {
        return (serializerFeature.mask & this.f9363c) != 0;
    }

    @Override // java.io.Writer
    public void write(int i) {
        int i2 = this.f9362b + 1;
        if (i2 > this.f9361a.length) {
            if (this.f9364d == null) {
                m29329a(i2);
            } else {
                flush();
                i2 = 1;
            }
        }
        this.f9361a[this.f9362b] = (char) i;
        this.f9362b = i2;
    }

    @Override // java.io.Writer
    public void write(char[] cArr, int i, int i2) {
        int i3;
        if (i < 0 || i > cArr.length || i2 < 0 || (i3 = i + i2) > cArr.length || i3 < 0) {
            throw new IndexOutOfBoundsException();
        } else if (i2 != 0) {
            int i4 = this.f9362b + i2;
            if (i4 > this.f9361a.length) {
                if (this.f9364d == null) {
                    m29329a(i4);
                } else {
                    do {
                        char[] cArr2 = this.f9361a;
                        int length = cArr2.length;
                        int i5 = this.f9362b;
                        int i6 = length - i5;
                        System.arraycopy(cArr, i, cArr2, i5, i6);
                        this.f9362b = this.f9361a.length;
                        flush();
                        i2 -= i6;
                        i += i6;
                    } while (i2 > this.f9361a.length);
                    i4 = i2;
                }
            }
            System.arraycopy(cArr, i, this.f9361a, this.f9362b, i2);
            this.f9362b = i4;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void m29329a(int i) {
        int length = ((this.f9361a.length * 3) / 2) + 1;
        if (length >= i) {
            i = length;
        }
        char[] cArr = new char[i];
        System.arraycopy(this.f9361a, 0, cArr, 0, this.f9362b);
        this.f9361a = cArr;
    }

    @Override // java.io.Writer
    public void write(String str, int i, int i2) {
        int i3;
        int i4 = this.f9362b + i2;
        if (i4 > this.f9361a.length) {
            if (this.f9364d == null) {
                m29329a(i4);
            } else {
                while (true) {
                    char[] cArr = this.f9361a;
                    int length = cArr.length;
                    int i5 = this.f9362b;
                    int i6 = length - i5;
                    i3 = i + i6;
                    str.getChars(i, i3, cArr, i5);
                    this.f9362b = this.f9361a.length;
                    flush();
                    i2 -= i6;
                    if (i2 <= this.f9361a.length) {
                        break;
                    }
                    i = i3;
                }
                i4 = i2;
                i = i3;
            }
        }
        str.getChars(i, i2 + i, this.f9361a, this.f9362b);
        this.f9362b = i4;
    }

    /* renamed from: a */
    public void m29322a(Writer writer) throws IOException {
        if (this.f9364d == null) {
            writer.write(this.f9361a, 0, this.f9362b);
            return;
        }
        throw new UnsupportedOperationException("writer not null");
    }

    /* renamed from: a */
    public void m29324a(OutputStream outputStream, String str) throws IOException {
        m29323a(outputStream, Charset.forName(str));
    }

    /* renamed from: a */
    public void m29323a(OutputStream outputStream, Charset charset) throws IOException {
        if (this.f9364d == null) {
            outputStream.write(new String(this.f9361a, 0, this.f9362b).getBytes(charset.name()));
            return;
        }
        throw new UnsupportedOperationException("writer not null");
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

    /* renamed from: a */
    public byte[] m29319a(String str) {
        if (this.f9364d == null) {
            if (str == null) {
                str = "UTF-8";
            }
            try {
                return new String(this.f9361a, 0, this.f9362b).getBytes(str);
            } catch (UnsupportedEncodingException e) {
                throw new JSONException("toBytes error", e);
            }
        } else {
            throw new UnsupportedOperationException("writer not null");
        }
    }

    public String toString() {
        return new String(this.f9361a, 0, this.f9362b);
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.f9364d != null && this.f9362b > 0) {
            flush();
        }
        char[] cArr = this.f9361a;
        if (cArr.length <= 8192) {
            f9360n.set(cArr);
        }
        this.f9361a = null;
    }

    @Override // java.io.Writer
    public void write(String str) {
        if (str == null) {
            m29331a();
        } else {
            write(str, 0, str.length());
        }
    }

    /* renamed from: b */
    public void m29314b(int i) {
        if (i == Integer.MIN_VALUE) {
            write("-2147483648");
            return;
        }
        int i2 = 0;
        while ((i < 0 ? -i : i) > f9351e[i2]) {
            i2++;
        }
        int i3 = i2 + 1;
        if (i < 0) {
            i3++;
        }
        int i4 = this.f9362b + i3;
        if (i4 > this.f9361a.length) {
            if (this.f9364d == null) {
                m29329a(i4);
            } else {
                char[] cArr = new char[i3];
                m29327a(i, i3, cArr);
                write(cArr, 0, cArr.length);
                return;
            }
        }
        m29327a(i, i4, this.f9361a);
        this.f9362b = i4;
    }

    /* renamed from: a */
    public void m29315a(byte[] bArr) {
        int length = bArr.length;
        int i = 0;
        boolean z = (this.f9363c & SerializerFeature.UseSingleQuotes.mask) != 0;
        char c = z ? '\'' : Typography.quote;
        if (length == 0) {
            write(z ? "''" : "\"\"");
            return;
        }
        char[] cArr = JSONLexer.f9186C;
        int i2 = (length / 3) * 3;
        int i3 = length - 1;
        int i4 = this.f9362b;
        int i5 = (((i3 / 3) + 1) << 2) + i4 + 2;
        if (i5 > this.f9361a.length) {
            if (this.f9364d != null) {
                write(c);
                int i6 = 0;
                while (i6 < i2) {
                    int i7 = i6 + 1;
                    int i8 = i7 + 1;
                    int i9 = ((bArr[i6] & 255) << 16) | ((bArr[i7] & 255) << 8);
                    i6 = i8 + 1;
                    int i10 = i9 | (bArr[i8] & 255);
                    write(cArr[(i10 >>> 18) & 63]);
                    write(cArr[(i10 >>> 12) & 63]);
                    write(cArr[(i10 >>> 6) & 63]);
                    write(cArr[i10 & 63]);
                }
                int i11 = length - i2;
                if (i11 > 0) {
                    int i12 = (bArr[i2] & 255) << 10;
                    if (i11 == 2) {
                        i = (bArr[i3] & 255) << 2;
                    }
                    int i13 = i12 | i;
                    write(cArr[i13 >> 12]);
                    write(cArr[(i13 >>> 6) & 63]);
                    write(i11 == 2 ? cArr[i13 & 63] : '=');
                    write(61);
                }
                write(c);
                return;
            }
            m29329a(i5);
        }
        this.f9362b = i5;
        int i14 = i4 + 1;
        this.f9361a[i4] = c;
        int i15 = 0;
        while (i15 < i2) {
            int i16 = i15 + 1;
            int i17 = i16 + 1;
            int i18 = ((bArr[i15] & 255) << 16) | ((bArr[i16] & 255) << 8);
            i15 = i17 + 1;
            int i19 = i18 | (bArr[i17] & 255);
            char[] cArr2 = this.f9361a;
            int i20 = i14 + 1;
            cArr2[i14] = cArr[(i19 >>> 18) & 63];
            int i21 = i20 + 1;
            cArr2[i20] = cArr[(i19 >>> 12) & 63];
            int i22 = i21 + 1;
            cArr2[i21] = cArr[(i19 >>> 6) & 63];
            i14 = i22 + 1;
            cArr2[i22] = cArr[i19 & 63];
        }
        int i23 = length - i2;
        if (i23 > 0) {
            int i24 = (bArr[i2] & 255) << 10;
            if (i23 == 2) {
                i = (bArr[i3] & 255) << 2;
            }
            int i25 = i24 | i;
            char[] cArr3 = this.f9361a;
            cArr3[i5 - 5] = cArr[i25 >> 12];
            cArr3[i5 - 4] = cArr[(i25 >>> 6) & 63];
            cArr3[i5 - 3] = i23 == 2 ? cArr[i25 & 63] : '=';
            this.f9361a[i5 - 2] = '=';
        }
        this.f9361a[i5 - 1] = c;
    }

    /* renamed from: a */
    public void m29328a(long j) {
        if (j == Long.MIN_VALUE) {
            write("-9223372036854775808");
            return;
        }
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        long j2 = i < 0 ? -j : j;
        int i2 = 1;
        long j3 = 10;
        while (true) {
            if (i2 >= 19) {
                i2 = 0;
                break;
            } else if (j2 < j3) {
                break;
            } else {
                j3 *= 10;
                i2++;
            }
        }
        if (i2 == 0) {
            i2 = 19;
        }
        if (i < 0) {
            i2++;
        }
        int i3 = this.f9362b + i2;
        if (i3 > this.f9361a.length) {
            if (this.f9364d == null) {
                m29329a(i3);
            } else {
                char[] cArr = new char[i2];
                m29327a(j, i2, cArr);
                write(cArr, 0, cArr.length);
                return;
            }
        }
        m29327a(j, i3, this.f9361a);
        this.f9362b = i3;
    }

    /* renamed from: a */
    public void m29331a() {
        write("null");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void m29318a(String str, char c, boolean z) {
        boolean z2;
        if (str == null) {
            m29331a();
            if (c != 0) {
                write(c);
                return;
            }
            return;
        }
        int length = str.length();
        int i = this.f9362b + length + 2;
        if (c != 0) {
            i++;
        }
        char c2 = '/';
        if (i > this.f9361a.length) {
            if (this.f9364d != null) {
                write(34);
                for (int i2 = 0; i2 < str.length(); i2++) {
                    char charAt = str.charAt(i2);
                    byte[] bArr = f9356j;
                    if ((charAt >= bArr.length || bArr[charAt] == 0) && (charAt != '/' || (this.f9363c & SerializerFeature.WriteSlashAsSpecial.mask) == 0)) {
                        write(charAt);
                    } else {
                        write(92);
                        write(f9358l[charAt]);
                    }
                }
                write(34);
                if (c != 0) {
                    write(c);
                    return;
                }
                return;
            }
            m29329a(i);
        }
        int i3 = this.f9362b;
        int i4 = i3 + 1;
        int i5 = i4 + length;
        char[] cArr = this.f9361a;
        cArr[i3] = Typography.quote;
        str.getChars(0, length, cArr, i4);
        this.f9362b = i;
        if (z) {
            int i6 = i;
            int i7 = i4;
            int i8 = 0;
            int i9 = -1;
            char c3 = 0;
            int i10 = -1;
            while (i7 < i5) {
                char c4 = this.f9361a[i7];
                if (c4 == 8232) {
                    i8++;
                    i6 += 4;
                    if (i9 == -1) {
                        c3 = c4;
                        i9 = i7;
                        i10 = i9;
                    } else {
                        c3 = c4;
                        i10 = i7;
                    }
                } else if (c4 < ']') {
                    if (c4 == ' ') {
                        z2 = false;
                    } else {
                        if (c4 == c2) {
                            if ((SerializerFeature.WriteSlashAsSpecial.mask & this.f9363c) != 0) {
                                z2 = true;
                            }
                        }
                        z2 = (c4 <= '#' || c4 == '\\') ? c4 <= 31 || c4 == '\\' || c4 == '\"' : false;
                    }
                    if (z2) {
                        i8++;
                        byte[] bArr2 = f9356j;
                        if (c4 < bArr2.length && bArr2[c4] == 4) {
                            i6 += 4;
                        }
                        if (i9 == -1) {
                            c3 = c4;
                            i9 = i7;
                            i10 = i9;
                        } else {
                            c3 = c4;
                            i10 = i7;
                        }
                    }
                } else if (c4 >= 127 && c4 < 160) {
                    if (i9 == -1) {
                        i9 = i7;
                    }
                    i8++;
                    i6 += 4;
                    c3 = c4;
                    i10 = i7;
                }
                i7++;
                c2 = '/';
            }
            if (i8 > 0) {
                int i11 = i6 + i8;
                if (i11 > this.f9361a.length) {
                    m29329a(i11);
                }
                this.f9362b = i11;
                if (i8 == 1) {
                    if (c3 == 8232) {
                        int i12 = i10 + 1;
                        char[] cArr2 = this.f9361a;
                        System.arraycopy(cArr2, i12, cArr2, i10 + 6, (i5 - i10) - 1);
                        char[] cArr3 = this.f9361a;
                        cArr3[i10] = '\\';
                        cArr3[i12] = 'u';
                        int i13 = i12 + 1;
                        cArr3[i13] = '2';
                        int i14 = i13 + 1;
                        cArr3[i14] = '0';
                        int i15 = i14 + 1;
                        cArr3[i15] = '2';
                        cArr3[i15 + 1] = '8';
                    } else {
                        byte[] bArr3 = f9356j;
                        if (c3 >= bArr3.length || bArr3[c3] != 4) {
                            int i16 = i10 + 1;
                            char[] cArr4 = this.f9361a;
                            System.arraycopy(cArr4, i16, cArr4, i10 + 2, (i5 - i10) - 1);
                            char[] cArr5 = this.f9361a;
                            cArr5[i10] = '\\';
                            cArr5[i16] = f9358l[c3];
                        } else {
                            int i17 = i10 + 1;
                            char[] cArr6 = this.f9361a;
                            System.arraycopy(cArr6, i17, cArr6, i10 + 6, (i5 - i10) - 1);
                            char[] cArr7 = this.f9361a;
                            cArr7[i10] = '\\';
                            int i18 = i17 + 1;
                            cArr7[i17] = 'u';
                            int i19 = i18 + 1;
                            char[] cArr8 = f9359m;
                            cArr7[i18] = cArr8[(c3 >>> '\f') & 15];
                            int i20 = i19 + 1;
                            cArr7[i19] = cArr8[(c3 >>> '\b') & 15];
                            cArr7[i20] = cArr8[(c3 >>> 4) & 15];
                            cArr7[i20 + 1] = cArr8[c3 & 15];
                        }
                    }
                } else if (i8 > 1) {
                    for (int i21 = i9 - i4; i21 < str.length(); i21++) {
                        char charAt2 = str.charAt(i21);
                        byte[] bArr4 = f9356j;
                        if ((charAt2 >= bArr4.length || bArr4[charAt2] == 0) && (charAt2 != '/' || (this.f9363c & SerializerFeature.WriteSlashAsSpecial.mask) == 0)) {
                            if (charAt2 == 8232) {
                                char[] cArr9 = this.f9361a;
                                int i22 = i9 + 1;
                                cArr9[i9] = '\\';
                                int i23 = i22 + 1;
                                cArr9[i22] = 'u';
                                int i24 = i23 + 1;
                                char[] cArr10 = f9359m;
                                cArr9[i23] = cArr10[(charAt2 >>> '\f') & 15];
                                int i25 = i24 + 1;
                                cArr9[i24] = cArr10[(charAt2 >>> '\b') & 15];
                                int i26 = i25 + 1;
                                cArr9[i25] = cArr10[(charAt2 >>> 4) & 15];
                                i9 = i26 + 1;
                                cArr9[i26] = cArr10[charAt2 & 15];
                            } else {
                                i9++;
                                this.f9361a[i9] = charAt2;
                            }
                        }
                        char[] cArr11 = this.f9361a;
                        int i27 = i9 + 1;
                        cArr11[i9] = '\\';
                        if (f9356j[charAt2] == 4) {
                            int i28 = i27 + 1;
                            cArr11[i27] = 'u';
                            int i29 = i28 + 1;
                            char[] cArr12 = f9359m;
                            cArr11[i28] = cArr12[(charAt2 >>> '\f') & 15];
                            int i30 = i29 + 1;
                            cArr11[i29] = cArr12[(charAt2 >>> '\b') & 15];
                            int i31 = i30 + 1;
                            cArr11[i30] = cArr12[(charAt2 >>> 4) & 15];
                            i9 = i31 + 1;
                            cArr11[i31] = cArr12[charAt2 & 15];
                        } else {
                            i9 = i27 + 1;
                            cArr11[i27] = f9358l[charAt2];
                        }
                    }
                }
            }
        }
        if (c != 0) {
            char[] cArr13 = this.f9361a;
            int i32 = this.f9362b;
            cArr13[i32 - 2] = Typography.quote;
            cArr13[i32 - 1] = c;
            return;
        }
        this.f9361a[this.f9362b - 1] = Typography.quote;
    }

    /* renamed from: a */
    public void m29316a(boolean z) {
        write(z ? "true" : "false");
    }

    /* renamed from: b */
    public void m29313b(String str) {
        if ((this.f9363c & SerializerFeature.UseSingleQuotes.mask) != 0) {
            m29312c(str);
        } else {
            m29318a(str, (char) 0, true);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: c */
    public void m29312c(String str) {
        int i = 0;
        if (str == null) {
            int i2 = this.f9362b + 4;
            if (i2 > this.f9361a.length) {
                m29329a(i2);
            }
            "null".getChars(0, 4, this.f9361a, this.f9362b);
            this.f9362b = i2;
            return;
        }
        int length = str.length();
        int i3 = this.f9362b + length + 2;
        if (i3 > this.f9361a.length) {
            if (this.f9364d != null) {
                write(39);
                while (i < str.length()) {
                    char charAt = str.charAt(i);
                    if (charAt <= '\r' || charAt == '\\' || charAt == '\'' || (charAt == '/' && (this.f9363c & SerializerFeature.WriteSlashAsSpecial.mask) != 0)) {
                        write(92);
                        write(f9358l[charAt]);
                    } else {
                        write(charAt);
                    }
                    i++;
                }
                write(39);
                return;
            }
            m29329a(i3);
        }
        int i4 = this.f9362b;
        int i5 = i4 + 1;
        int i6 = i5 + length;
        char[] cArr = this.f9361a;
        cArr[i4] = '\'';
        str.getChars(0, length, cArr, i5);
        this.f9362b = i3;
        int i7 = -1;
        char c = 0;
        for (int i8 = i5; i8 < i6; i8++) {
            char c2 = this.f9361a[i8];
            if (c2 <= '\r' || c2 == '\\' || c2 == '\'' || (c2 == '/' && (this.f9363c & SerializerFeature.WriteSlashAsSpecial.mask) != 0)) {
                i++;
                i7 = i8;
                c = c2;
            }
        }
        int i9 = i3 + i;
        if (i9 > this.f9361a.length) {
            m29329a(i9);
        }
        this.f9362b = i9;
        if (i == 1) {
            char[] cArr2 = this.f9361a;
            int i10 = i7 + 1;
            System.arraycopy(cArr2, i10, cArr2, i7 + 2, (i6 - i7) - 1);
            char[] cArr3 = this.f9361a;
            cArr3[i7] = '\\';
            cArr3[i10] = f9358l[c];
        } else if (i > 1) {
            char[] cArr4 = this.f9361a;
            int i11 = i7 + 1;
            System.arraycopy(cArr4, i11, cArr4, i7 + 2, (i6 - i7) - 1);
            char[] cArr5 = this.f9361a;
            cArr5[i7] = '\\';
            cArr5[i11] = f9358l[c];
            int i12 = i6 + 1;
            for (int i13 = i11 - 2; i13 >= i5; i13--) {
                char c3 = this.f9361a[i13];
                if (c3 <= '\r' || c3 == '\\' || c3 == '\'' || (c3 == '/' && (this.f9363c & SerializerFeature.WriteSlashAsSpecial.mask) != 0)) {
                    char[] cArr6 = this.f9361a;
                    int i14 = i13 + 1;
                    System.arraycopy(cArr6, i14, cArr6, i13 + 2, (i12 - i13) - 1);
                    char[] cArr7 = this.f9361a;
                    cArr7[i13] = '\\';
                    cArr7[i14] = f9358l[c3];
                    i12++;
                }
            }
        }
        this.f9361a[this.f9362b - 1] = '\'';
    }

    /* renamed from: a */
    public void m29317a(String str, boolean z) {
        if ((this.f9363c & SerializerFeature.UseSingleQuotes.mask) != 0) {
            if ((this.f9363c & SerializerFeature.QuoteFieldNames.mask) != 0) {
                m29312c(str);
                write(58);
                return;
            }
            m29310e(str);
        } else if ((this.f9363c & SerializerFeature.QuoteFieldNames.mask) != 0) {
            m29318a(str, ':', z);
        } else {
            m29311d(str);
        }
    }

    /* renamed from: d */
    private void m29311d(String str) {
        int length = str.length();
        boolean z = true;
        int i = this.f9362b + length + 1;
        if (i > this.f9361a.length) {
            if (this.f9364d == null) {
                m29329a(i);
            } else if (length == 0) {
                write(34);
                write(34);
                write(58);
                return;
            } else {
                int i2 = 0;
                while (true) {
                    if (i2 >= length) {
                        z = false;
                        break;
                    }
                    char charAt = str.charAt(i2);
                    byte[] bArr = f9356j;
                    if (charAt < bArr.length && bArr[charAt] != 0) {
                        break;
                    }
                    i2++;
                }
                if (z) {
                    write(34);
                }
                for (int i3 = 0; i3 < length; i3++) {
                    char charAt2 = str.charAt(i3);
                    byte[] bArr2 = f9356j;
                    if (charAt2 >= bArr2.length || bArr2[charAt2] == 0) {
                        write(charAt2);
                    } else {
                        write(92);
                        write(f9358l[charAt2]);
                    }
                }
                if (z) {
                    write(34);
                }
                write(58);
                return;
            }
        }
        if (length == 0) {
            int i4 = this.f9362b;
            if (i4 + 3 > this.f9361a.length) {
                m29329a(i4 + 3);
            }
            char[] cArr = this.f9361a;
            int i5 = this.f9362b;
            this.f9362b = i5 + 1;
            cArr[i5] = Typography.quote;
            int i6 = this.f9362b;
            this.f9362b = i6 + 1;
            cArr[i6] = Typography.quote;
            int i7 = this.f9362b;
            this.f9362b = i7 + 1;
            cArr[i7] = ':';
            return;
        }
        int i8 = this.f9362b;
        int i9 = i8 + length;
        str.getChars(0, length, this.f9361a, i8);
        this.f9362b = i;
        int i10 = i8;
        boolean z2 = false;
        while (i10 < i9) {
            char[] cArr2 = this.f9361a;
            char c = cArr2[i10];
            byte[] bArr3 = f9356j;
            if (c < bArr3.length && bArr3[c] != 0) {
                if (!z2) {
                    i += 3;
                    if (i > cArr2.length) {
                        m29329a(i);
                    }
                    this.f9362b = i;
                    char[] cArr3 = this.f9361a;
                    int i11 = i10 + 1;
                    System.arraycopy(cArr3, i11, cArr3, i10 + 3, (i9 - i10) - 1);
                    char[] cArr4 = this.f9361a;
                    System.arraycopy(cArr4, 0, cArr4, 1, i10);
                    char[] cArr5 = this.f9361a;
                    cArr5[i8] = Typography.quote;
                    cArr5[i11] = '\\';
                    int i12 = i11 + 1;
                    cArr5[i12] = f9358l[c];
                    i9 += 2;
                    cArr5[this.f9362b - 2] = Typography.quote;
                    i10 = i12;
                    z2 = true;
                } else {
                    i++;
                    if (i > cArr2.length) {
                        m29329a(i);
                    }
                    this.f9362b = i;
                    char[] cArr6 = this.f9361a;
                    int i13 = i10 + 1;
                    System.arraycopy(cArr6, i13, cArr6, i10 + 2, i9 - i10);
                    char[] cArr7 = this.f9361a;
                    cArr7[i10] = '\\';
                    cArr7[i13] = f9358l[c];
                    i9++;
                    i10 = i13;
                }
            }
            i10++;
        }
        this.f9361a[this.f9362b - 1] = ':';
    }

    /* renamed from: e */
    private void m29310e(String str) {
        int length = str.length();
        boolean z = true;
        int i = this.f9362b + length + 1;
        if (i > this.f9361a.length) {
            if (this.f9364d == null) {
                m29329a(i);
            } else if (length == 0) {
                write(39);
                write(39);
                write(58);
                return;
            } else {
                int i2 = 0;
                while (true) {
                    if (i2 >= length) {
                        z = false;
                        break;
                    }
                    char charAt = str.charAt(i2);
                    byte[] bArr = f9357k;
                    if (charAt < bArr.length && bArr[charAt] != 0) {
                        break;
                    }
                    i2++;
                }
                if (z) {
                    write(39);
                }
                for (int i3 = 0; i3 < length; i3++) {
                    char charAt2 = str.charAt(i3);
                    byte[] bArr2 = f9357k;
                    if (charAt2 >= bArr2.length || bArr2[charAt2] == 0) {
                        write(charAt2);
                    } else {
                        write(92);
                        write(f9358l[charAt2]);
                    }
                }
                if (z) {
                    write(39);
                }
                write(58);
                return;
            }
        }
        if (length == 0) {
            int i4 = this.f9362b;
            if (i4 + 3 > this.f9361a.length) {
                m29329a(i4 + 3);
            }
            char[] cArr = this.f9361a;
            int i5 = this.f9362b;
            this.f9362b = i5 + 1;
            cArr[i5] = '\'';
            int i6 = this.f9362b;
            this.f9362b = i6 + 1;
            cArr[i6] = '\'';
            int i7 = this.f9362b;
            this.f9362b = i7 + 1;
            cArr[i7] = ':';
            return;
        }
        int i8 = this.f9362b;
        int i9 = i8 + length;
        str.getChars(0, length, this.f9361a, i8);
        this.f9362b = i;
        int i10 = i8;
        boolean z2 = false;
        while (i10 < i9) {
            char[] cArr2 = this.f9361a;
            char c = cArr2[i10];
            byte[] bArr3 = f9357k;
            if (c < bArr3.length && bArr3[c] != 0) {
                if (!z2) {
                    i += 3;
                    if (i > cArr2.length) {
                        m29329a(i);
                    }
                    this.f9362b = i;
                    char[] cArr3 = this.f9361a;
                    int i11 = i10 + 1;
                    System.arraycopy(cArr3, i11, cArr3, i10 + 3, (i9 - i10) - 1);
                    char[] cArr4 = this.f9361a;
                    System.arraycopy(cArr4, 0, cArr4, 1, i10);
                    char[] cArr5 = this.f9361a;
                    cArr5[i8] = '\'';
                    cArr5[i11] = '\\';
                    int i12 = i11 + 1;
                    cArr5[i12] = f9358l[c];
                    i9 += 2;
                    cArr5[this.f9362b - 2] = '\'';
                    i10 = i12;
                    z2 = true;
                } else {
                    i++;
                    if (i > cArr2.length) {
                        m29329a(i);
                    }
                    this.f9362b = i;
                    char[] cArr6 = this.f9361a;
                    int i13 = i10 + 1;
                    System.arraycopy(cArr6, i13, cArr6, i10 + 2, i9 - i10);
                    char[] cArr7 = this.f9361a;
                    cArr7[i10] = '\\';
                    cArr7[i13] = f9358l[c];
                    i9++;
                    i10 = i13;
                }
            }
            i10++;
        }
        this.f9361a[i - 1] = ':';
    }

    @Override // java.io.Writer, java.io.Flushable
    public void flush() {
        Writer writer = this.f9364d;
        if (writer != null) {
            try {
                writer.write(this.f9361a, 0, this.f9362b);
                this.f9364d.flush();
                this.f9362b = 0;
            } catch (IOException e) {
                throw new JSONException(e.getMessage(), e);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public static void m29327a(long j, int i, char[] cArr) {
        char c;
        if (j < 0) {
            c = '-';
            j = -j;
        } else {
            c = 0;
        }
        while (j > 2147483647L) {
            long j2 = j / 100;
            int i2 = (int) (j - (((j2 << 6) + (j2 << 5)) + (j2 << 2)));
            int i3 = i - 1;
            cArr[i3] = f9354h[i2];
            i = i3 - 1;
            cArr[i] = f9353g[i2];
            j = j2;
        }
        int i4 = (int) j;
        while (i4 >= 65536) {
            int i5 = i4 / 100;
            int i6 = i4 - (((i5 << 6) + (i5 << 5)) + (i5 << 2));
            int i7 = i - 1;
            cArr[i7] = f9354h[i6];
            i = i7 - 1;
            cArr[i] = f9353g[i6];
            i4 = i5;
        }
        while (true) {
            int i8 = (52429 * i4) >>> 19;
            i--;
            cArr[i] = f9352f[i4 - ((i8 << 3) + (i8 << 1))];
            if (i8 == 0) {
                break;
            }
            i4 = i8;
        }
        if (c != 0) {
            cArr[i - 1] = c;
        }
    }
}
