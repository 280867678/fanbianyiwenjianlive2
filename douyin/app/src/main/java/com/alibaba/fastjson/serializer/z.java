package com.alibaba.fastjson.serializer;

import androidx.room.RoomDatabase;
import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.a;
import com.alibaba.fastjson.parser.d;
import java.io.IOException;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.io.Writer;
import java.nio.charset.Charset;
import kotlin.text.Typography;
import kotlinx.coroutines.scheduling.m;

/* compiled from: SerializeWriter.java */
/* loaded from: classes.dex */
public final class z extends Writer {
    public static final char[] B0;
    protected char[] o0;
    protected int p0;
    protected int q0;
    protected final Writer r0;
    private static final ThreadLocal<char[]> s0 = new ThreadLocal<>();
    static final int[] t0 = {9, 99, RoomDatabase.MAX_BIND_PARAMETER_CNT, 9999, 99999, 999999, 9999999, 99999999, 999999999, Integer.MAX_VALUE};
    static final char[] u0 = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z'};
    static final char[] v0 = {'0', '0', '0', '0', '0', '0', '0', '0', '0', '0', '1', '1', '1', '1', '1', '1', '1', '1', '1', '1', '2', '2', '2', '2', '2', '2', '2', '2', '2', '2', '3', '3', '3', '3', '3', '3', '3', '3', '3', '3', '4', '4', '4', '4', '4', '4', '4', '4', '4', '4', '5', '5', '5', '5', '5', '5', '5', '5', '5', '5', '6', '6', '6', '6', '6', '6', '6', '6', '6', '6', '7', '7', '7', '7', '7', '7', '7', '7', '7', '7', '8', '8', '8', '8', '8', '8', '8', '8', '8', '8', '9', '9', '9', '9', '9', '9', '9', '9', '9', '9'};
    static final char[] w0 = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9'};
    static final char[] x0 = {'0', '0', '0', '1', '0', '2', '0', '3', '0', '4', '0', '5', '0', '6', '0', '7', '0', '8', '0', '9', '0', 'A', '0', 'B', '0', 'C', '0', 'D', '0', 'E', '0', 'F', '1', '0', '1', '1', '1', '2', '1', '3', '1', '4', '1', '5', '1', '6', '1', '7', '1', '8', '1', '9', '1', 'A', '1', 'B', '1', 'C', '1', 'D', '1', 'E', '1', 'F', '2', '0', '2', '1', '2', '2', '2', '3', '2', '4', '2', '5', '2', '6', '2', '7', '2', '8', '2', '9', '2', 'A', '2', 'B', '2', 'C', '2', 'D', '2', 'E', '2', 'F'};
    static final byte[] y0 = new byte[161];
    static final byte[] z0 = new byte[161];
    static final char[] A0 = new char[93];

    static {
        byte[] bArr = y0;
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
        byte[] bArr2 = z0;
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
            y0[i] = 4;
            z0[i] = 4;
        }
        for (int i2 = m.f10251c; i2 < 160; i2++) {
            y0[i2] = 4;
            z0[i2] = 4;
        }
        char[] cArr = A0;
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
        B0 = new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    }

    public z() {
        this((Writer) null);
    }

    private void i(String str) {
        int length = str.length();
        boolean z = true;
        int i = this.p0 + length + 1;
        if (i > this.o0.length) {
            if (this.r0 == null) {
                h(i);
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
                    byte[] bArr = z0;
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
                    byte[] bArr2 = z0;
                    if (charAt2 >= bArr2.length || bArr2[charAt2] == 0) {
                        write(charAt2);
                    } else {
                        write(92);
                        write(A0[charAt2]);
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
            int i4 = this.p0;
            if (i4 + 3 > this.o0.length) {
                h(i4 + 3);
            }
            char[] cArr = this.o0;
            int i5 = this.p0;
            this.p0 = i5 + 1;
            cArr[i5] = '\'';
            int i6 = this.p0;
            this.p0 = i6 + 1;
            cArr[i6] = '\'';
            int i7 = this.p0;
            this.p0 = i7 + 1;
            cArr[i7] = ':';
            return;
        }
        int i8 = this.p0;
        int i9 = i8 + length;
        str.getChars(0, length, this.o0, i8);
        this.p0 = i;
        int i10 = i8;
        boolean z2 = false;
        while (i10 < i9) {
            char[] cArr2 = this.o0;
            char c2 = cArr2[i10];
            byte[] bArr3 = z0;
            if (c2 < bArr3.length && bArr3[c2] != 0) {
                if (!z2) {
                    i += 3;
                    if (i > cArr2.length) {
                        h(i);
                    }
                    this.p0 = i;
                    char[] cArr3 = this.o0;
                    int i11 = i10 + 1;
                    System.arraycopy(cArr3, i11, cArr3, i10 + 3, (i9 - i10) - 1);
                    char[] cArr4 = this.o0;
                    System.arraycopy(cArr4, 0, cArr4, 1, i10);
                    char[] cArr5 = this.o0;
                    cArr5[i8] = '\'';
                    cArr5[i11] = '\\';
                    int i12 = i11 + 1;
                    cArr5[i12] = A0[c2];
                    i9 += 2;
                    cArr5[this.p0 - 2] = '\'';
                    i10 = i12;
                    z2 = true;
                } else {
                    i++;
                    if (i > cArr2.length) {
                        h(i);
                    }
                    this.p0 = i;
                    char[] cArr6 = this.o0;
                    int i13 = i10 + 1;
                    System.arraycopy(cArr6, i13, cArr6, i10 + 2, i9 - i10);
                    char[] cArr7 = this.o0;
                    cArr7[i10] = '\\';
                    cArr7[i13] = A0[c2];
                    i9++;
                    i10 = i13;
                }
            }
            i10++;
        }
        this.o0[i - 1] = ':';
    }

    public void Q() {
        write("null");
    }

    public void a(SerializerFeature serializerFeature, boolean z) {
        if (z) {
            this.q0 = serializerFeature.mask | this.q0;
            return;
        }
        this.q0 = (~serializerFeature.mask) & this.q0;
    }

    public void c(boolean z) {
        write(z ? "true" : "false");
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.r0 != null && this.p0 > 0) {
            flush();
        }
        char[] cArr = this.o0;
        if (cArr.length <= 8192) {
            s0.set(cArr);
        }
        this.o0 = null;
    }

    public byte[] e(String str) {
        if (this.r0 == null) {
            if (str == null) {
                str = "UTF-8";
            }
            try {
                return new String(this.o0, 0, this.p0).getBytes(str);
            } catch (UnsupportedEncodingException e) {
                throw new JSONException("toBytes error", e);
            }
        } else {
            throw new UnsupportedOperationException("writer not null");
        }
    }

    public void f(String str) {
        if ((this.q0 & SerializerFeature.UseSingleQuotes.mask) != 0) {
            g(str);
        } else {
            a(str, (char) 0, true);
        }
    }

    @Override // java.io.Writer, java.io.Flushable
    public void flush() {
        Writer writer = this.r0;
        if (writer != null) {
            try {
                writer.write(this.o0, 0, this.p0);
                this.r0.flush();
                this.p0 = 0;
            } catch (IOException e) {
                throw new JSONException(e.getMessage(), e);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void g(String str) {
        int i = 0;
        if (str == null) {
            int i2 = this.p0 + 4;
            if (i2 > this.o0.length) {
                h(i2);
            }
            "null".getChars(0, 4, this.o0, this.p0);
            this.p0 = i2;
            return;
        }
        int length = str.length();
        int i3 = this.p0 + length + 2;
        if (i3 > this.o0.length) {
            if (this.r0 != null) {
                write(39);
                while (i < str.length()) {
                    char charAt = str.charAt(i);
                    if (charAt <= '\r' || charAt == '\\' || charAt == '\'' || (charAt == '/' && (this.q0 & SerializerFeature.WriteSlashAsSpecial.mask) != 0)) {
                        write(92);
                        write(A0[charAt]);
                    } else {
                        write(charAt);
                    }
                    i++;
                }
                write(39);
                return;
            }
            h(i3);
        }
        int i4 = this.p0;
        int i5 = i4 + 1;
        int i6 = i5 + length;
        char[] cArr = this.o0;
        cArr[i4] = '\'';
        str.getChars(0, length, cArr, i5);
        this.p0 = i3;
        int i7 = -1;
        char c2 = 0;
        for (int i8 = i5; i8 < i6; i8++) {
            char c3 = this.o0[i8];
            if (c3 <= '\r' || c3 == '\\' || c3 == '\'' || (c3 == '/' && (this.q0 & SerializerFeature.WriteSlashAsSpecial.mask) != 0)) {
                i++;
                i7 = i8;
                c2 = c3;
            }
        }
        int i9 = i3 + i;
        if (i9 > this.o0.length) {
            h(i9);
        }
        this.p0 = i9;
        if (i == 1) {
            char[] cArr2 = this.o0;
            int i10 = i7 + 1;
            System.arraycopy(cArr2, i10, cArr2, i7 + 2, (i6 - i7) - 1);
            char[] cArr3 = this.o0;
            cArr3[i7] = '\\';
            cArr3[i10] = A0[c2];
        } else if (i > 1) {
            char[] cArr4 = this.o0;
            int i11 = i7 + 1;
            System.arraycopy(cArr4, i11, cArr4, i7 + 2, (i6 - i7) - 1);
            char[] cArr5 = this.o0;
            cArr5[i7] = '\\';
            cArr5[i11] = A0[c2];
            int i12 = i6 + 1;
            for (int i13 = i11 - 2; i13 >= i5; i13--) {
                char c4 = this.o0[i13];
                if (c4 <= '\r' || c4 == '\\' || c4 == '\'' || (c4 == '/' && (this.q0 & SerializerFeature.WriteSlashAsSpecial.mask) != 0)) {
                    char[] cArr6 = this.o0;
                    int i14 = i13 + 1;
                    System.arraycopy(cArr6, i14, cArr6, i13 + 2, (i12 - i13) - 1);
                    char[] cArr7 = this.o0;
                    cArr7[i13] = '\\';
                    cArr7[i14] = A0[c4];
                    i12++;
                }
            }
        }
        this.o0[this.p0 - 1] = '\'';
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void h(int i) {
        int length = ((this.o0.length * 3) / 2) + 1;
        if (length >= i) {
            i = length;
        }
        char[] cArr = new char[i];
        System.arraycopy(this.o0, 0, cArr, 0, this.p0);
        this.o0 = cArr;
    }

    public String toString() {
        return new String(this.o0, 0, this.p0);
    }

    @Override // java.io.Writer
    public void write(int i) {
        int i2 = this.p0 + 1;
        if (i2 > this.o0.length) {
            if (this.r0 == null) {
                h(i2);
            } else {
                flush();
                i2 = 1;
            }
        }
        this.o0[this.p0] = (char) i;
        this.p0 = i2;
    }

    public void writeInt(int i) {
        if (i == Integer.MIN_VALUE) {
            write("-2147483648");
            return;
        }
        int i2 = 0;
        while ((i < 0 ? -i : i) > t0[i2]) {
            i2++;
        }
        int i3 = i2 + 1;
        if (i < 0) {
            i3++;
        }
        int i4 = this.p0 + i3;
        if (i4 > this.o0.length) {
            if (this.r0 == null) {
                h(i4);
            } else {
                char[] cArr = new char[i3];
                a(i, i3, cArr);
                write(cArr, 0, cArr.length);
                return;
            }
        }
        a(i, i4, this.o0);
        this.p0 = i4;
    }

    public void writeLong(long j) {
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
        int i3 = this.p0 + i2;
        if (i3 > this.o0.length) {
            if (this.r0 == null) {
                h(i3);
            } else {
                char[] cArr = new char[i2];
                a(j, i2, cArr);
                write(cArr, 0, cArr.length);
                return;
            }
        }
        a(j, i3, this.o0);
        this.p0 = i3;
    }

    public z(Writer writer) {
        this.r0 = writer;
        this.q0 = a.DEFAULT_GENERATE_FEATURE;
        this.o0 = s0.get();
        ThreadLocal<char[]> threadLocal = s0;
        if (threadLocal != null) {
            threadLocal.set(null);
        }
        if (this.o0 == null) {
            this.o0 = new char[1024];
        }
    }

    public boolean a(SerializerFeature serializerFeature) {
        return (serializerFeature.mask & this.q0) != 0;
    }

    public void a(Writer writer) throws IOException {
        if (this.r0 == null) {
            writer.write(this.o0, 0, this.p0);
            return;
        }
        throw new UnsupportedOperationException("writer not null");
    }

    private void h(String str) {
        int length = str.length();
        boolean z = true;
        int i = this.p0 + length + 1;
        if (i > this.o0.length) {
            if (this.r0 == null) {
                h(i);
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
                    byte[] bArr = y0;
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
                    byte[] bArr2 = y0;
                    if (charAt2 >= bArr2.length || bArr2[charAt2] == 0) {
                        write(charAt2);
                    } else {
                        write(92);
                        write(A0[charAt2]);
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
            int i4 = this.p0;
            if (i4 + 3 > this.o0.length) {
                h(i4 + 3);
            }
            char[] cArr = this.o0;
            int i5 = this.p0;
            this.p0 = i5 + 1;
            cArr[i5] = Typography.quote;
            int i6 = this.p0;
            this.p0 = i6 + 1;
            cArr[i6] = Typography.quote;
            int i7 = this.p0;
            this.p0 = i7 + 1;
            cArr[i7] = ':';
            return;
        }
        int i8 = this.p0;
        int i9 = i8 + length;
        str.getChars(0, length, this.o0, i8);
        this.p0 = i;
        int i10 = i8;
        boolean z2 = false;
        while (i10 < i9) {
            char[] cArr2 = this.o0;
            char c2 = cArr2[i10];
            byte[] bArr3 = y0;
            if (c2 < bArr3.length && bArr3[c2] != 0) {
                if (!z2) {
                    i += 3;
                    if (i > cArr2.length) {
                        h(i);
                    }
                    this.p0 = i;
                    char[] cArr3 = this.o0;
                    int i11 = i10 + 1;
                    System.arraycopy(cArr3, i11, cArr3, i10 + 3, (i9 - i10) - 1);
                    char[] cArr4 = this.o0;
                    System.arraycopy(cArr4, 0, cArr4, 1, i10);
                    char[] cArr5 = this.o0;
                    cArr5[i8] = Typography.quote;
                    cArr5[i11] = '\\';
                    int i12 = i11 + 1;
                    cArr5[i12] = A0[c2];
                    i9 += 2;
                    cArr5[this.p0 - 2] = Typography.quote;
                    i10 = i12;
                    z2 = true;
                } else {
                    i++;
                    if (i > cArr2.length) {
                        h(i);
                    }
                    this.p0 = i;
                    char[] cArr6 = this.o0;
                    int i13 = i10 + 1;
                    System.arraycopy(cArr6, i13, cArr6, i10 + 2, i9 - i10);
                    char[] cArr7 = this.o0;
                    cArr7[i10] = '\\';
                    cArr7[i13] = A0[c2];
                    i9++;
                    i10 = i13;
                }
            }
            i10++;
        }
        this.o0[this.p0 - 1] = ':';
    }

    public void a(OutputStream outputStream, String str) throws IOException {
        a(outputStream, Charset.forName(str));
    }

    @Override // java.io.Writer, java.lang.Appendable
    public z append(CharSequence charSequence) {
        String charSequence2 = charSequence == null ? "null" : charSequence.toString();
        write(charSequence2, 0, charSequence2.length());
        return this;
    }

    public void a(OutputStream outputStream, Charset charset) throws IOException {
        if (this.r0 == null) {
            outputStream.write(new String(this.o0, 0, this.p0).getBytes(charset.name()));
            return;
        }
        throw new UnsupportedOperationException("writer not null");
    }

    @Override // java.io.Writer
    public void write(char[] cArr, int i, int i2) {
        int i3;
        if (i < 0 || i > cArr.length || i2 < 0 || (i3 = i + i2) > cArr.length || i3 < 0) {
            throw new IndexOutOfBoundsException();
        } else if (i2 != 0) {
            int i4 = this.p0 + i2;
            if (i4 > this.o0.length) {
                if (this.r0 == null) {
                    h(i4);
                } else {
                    do {
                        char[] cArr2 = this.o0;
                        int length = cArr2.length;
                        int i5 = this.p0;
                        int i6 = length - i5;
                        System.arraycopy(cArr, i, cArr2, i5, i6);
                        this.p0 = this.o0.length;
                        flush();
                        i2 -= i6;
                        i += i6;
                    } while (i2 > this.o0.length);
                    i4 = i2;
                }
            }
            System.arraycopy(cArr, i, this.o0, this.p0, i2);
            this.p0 = i4;
        }
    }

    @Override // java.io.Writer, java.lang.Appendable
    public z append(CharSequence charSequence, int i, int i2) {
        if (charSequence == null) {
            charSequence = "null";
        }
        String charSequence2 = charSequence.subSequence(i, i2).toString();
        write(charSequence2, 0, charSequence2.length());
        return this;
    }

    public z(SerializerFeature... serializerFeatureArr) {
        this(null, 0, serializerFeatureArr);
    }

    public z(Writer writer, int i, SerializerFeature[] serializerFeatureArr) {
        this.r0 = writer;
        this.o0 = s0.get();
        if (this.o0 != null) {
            s0.set(null);
        }
        if (this.o0 == null) {
            this.o0 = new char[1024];
        }
        for (SerializerFeature serializerFeature : serializerFeatureArr) {
            i |= serializerFeature.mask;
        }
        this.q0 = i;
    }

    @Override // java.io.Writer, java.lang.Appendable
    public z append(char c2) {
        write(c2);
        return this;
    }

    public void a(byte[] bArr) {
        int length = bArr.length;
        int i = 0;
        boolean z = (this.q0 & SerializerFeature.UseSingleQuotes.mask) != 0;
        char c2 = z ? '\'' : Typography.quote;
        if (length == 0) {
            write(z ? "''" : "\"\"");
            return;
        }
        char[] cArr = d.E;
        int i2 = (length / 3) * 3;
        int i3 = length - 1;
        int i4 = this.p0;
        int i5 = (((i3 / 3) + 1) << 2) + i4 + 2;
        if (i5 > this.o0.length) {
            if (this.r0 != null) {
                write(c2);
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
                write(c2);
                return;
            }
            h(i5);
        }
        this.p0 = i5;
        int i14 = i4 + 1;
        this.o0[i4] = c2;
        int i15 = 0;
        while (i15 < i2) {
            int i16 = i15 + 1;
            int i17 = i16 + 1;
            int i18 = ((bArr[i15] & 255) << 16) | ((bArr[i16] & 255) << 8);
            i15 = i17 + 1;
            int i19 = i18 | (bArr[i17] & 255);
            char[] cArr2 = this.o0;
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
            char[] cArr3 = this.o0;
            cArr3[i5 - 5] = cArr[i25 >> 12];
            cArr3[i5 - 4] = cArr[(i25 >>> 6) & 63];
            cArr3[i5 - 3] = i23 == 2 ? cArr[i25 & 63] : '=';
            this.o0[i5 - 2] = '=';
        }
        this.o0[i5 - 1] = c2;
    }

    public z(int i) {
        this(null, i);
    }

    @Override // java.io.Writer
    public void write(String str, int i, int i2) {
        int i3;
        int i4 = this.p0 + i2;
        if (i4 > this.o0.length) {
            if (this.r0 == null) {
                h(i4);
            } else {
                while (true) {
                    char[] cArr = this.o0;
                    int length = cArr.length;
                    int i5 = this.p0;
                    int i6 = length - i5;
                    i3 = i + i6;
                    str.getChars(i, i3, cArr, i5);
                    this.p0 = this.o0.length;
                    flush();
                    i2 -= i6;
                    if (i2 <= this.o0.length) {
                        break;
                    }
                    i = i3;
                }
                i4 = i2;
                i = i3;
            }
        }
        str.getChars(i, i2 + i, this.o0, this.p0);
        this.p0 = i4;
    }

    public z(Writer writer, int i) {
        this.r0 = writer;
        if (i > 0) {
            this.o0 = new char[i];
            return;
        }
        throw new IllegalArgumentException("Negative initial size: " + i);
    }

    @Override // java.io.Writer
    public void write(String str) {
        if (str == null) {
            Q();
        } else {
            write(str, 0, str.length());
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0093, code lost:
        if (r14 == (-1)) goto L_0x0095;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0095, code lost:
        r15 = r3;
        r14 = r4;
        r16 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00c1, code lost:
        if ((com.alibaba.fastjson.serializer.SerializerFeature.WriteSlashAsSpecial.mask & r17.q0) != 0) goto L_0x00c3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00c9, code lost:
        if (r3 != '\\') goto L_0x00b6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x00d2, code lost:
        if (r3 != '\"') goto L_0x00b6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x00e5, code lost:
        if (r14 == (-1)) goto L_0x0095;
     */
    /* JADX WARN: Removed duplicated region for block: B:124:0x00e8 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00d7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(java.lang.String r18, char r19, boolean r20) {
        /*
            Method dump skipped, instructions count: 589
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson.serializer.z.a(java.lang.String, char, boolean):void");
    }

    public void a(String str, boolean z) {
        int i = this.q0;
        if ((SerializerFeature.UseSingleQuotes.mask & i) != 0) {
            if ((SerializerFeature.QuoteFieldNames.mask & i) != 0) {
                g(str);
                write(58);
                return;
            }
            i(str);
        } else if ((i & SerializerFeature.QuoteFieldNames.mask) != 0) {
            a(str, ':', z);
        } else {
            h(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static void a(long j, int i, char[] cArr) {
        char c2;
        if (j < 0) {
            c2 = '-';
            j = -j;
        } else {
            c2 = 0;
        }
        while (j > 2147483647L) {
            long j2 = j / 100;
            int i2 = (int) (j - (((j2 << 6) + (j2 << 5)) + (j2 << 2)));
            int i3 = i - 1;
            cArr[i3] = w0[i2];
            i = i3 - 1;
            cArr[i] = v0[i2];
            j = j2;
        }
        int i4 = (int) j;
        while (i4 >= 65536) {
            int i5 = i4 / 100;
            int i6 = i4 - (((i5 << 6) + (i5 << 5)) + (i5 << 2));
            int i7 = i - 1;
            cArr[i7] = w0[i6];
            i = i7 - 1;
            cArr[i] = v0[i6];
            i4 = i5;
        }
        while (true) {
            int i8 = (52429 * i4) >>> 19;
            i--;
            cArr[i] = u0[i4 - ((i8 << 3) + (i8 << 1))];
            if (i8 == 0) {
                break;
            }
            i4 = i8;
        }
        if (c2 != 0) {
            cArr[i - 1] = c2;
        }
    }
}
