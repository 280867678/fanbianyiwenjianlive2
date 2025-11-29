package com.fasterxml.jackson.core.p168io;

import com.fasterxml.jackson.core.p163b.AbstractC4772a;
import com.xiaomi.mipush.sdk.C16737c;
import java.io.CharConversionException;
import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;

/* renamed from: com.fasterxml.jackson.core.io.i */
/* loaded from: classes4.dex */
public class C4822i extends Reader {

    /* renamed from: a */
    protected static final int f14409a = 1114111;

    /* renamed from: b */
    protected static final char f14410b = 0;

    /* renamed from: c */
    protected final C4816c f14411c;

    /* renamed from: d */
    protected InputStream f14412d;

    /* renamed from: e */
    protected byte[] f14413e;

    /* renamed from: f */
    protected int f14414f;

    /* renamed from: g */
    protected int f14415g;

    /* renamed from: h */
    protected final boolean f14416h;

    /* renamed from: i */
    protected char f14417i = 0;

    /* renamed from: j */
    protected int f14418j;

    /* renamed from: k */
    protected int f14419k;

    /* renamed from: l */
    protected final boolean f14420l;

    /* renamed from: m */
    protected char[] f14421m;

    public C4822i(C4816c cVar, InputStream inputStream, byte[] bArr, int i, int i2, boolean z) {
        boolean z2 = false;
        this.f14411c = cVar;
        this.f14412d = inputStream;
        this.f14413e = bArr;
        this.f14414f = i;
        this.f14415g = i2;
        this.f14416h = z;
        this.f14420l = inputStream != null ? true : z2;
    }

    @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        InputStream inputStream = this.f14412d;
        if (inputStream != null) {
            this.f14412d = null;
            m54045a();
            inputStream.close();
        }
    }

    @Override // java.io.Reader
    public int read() throws IOException {
        if (this.f14421m == null) {
            this.f14421m = new char[1];
        }
        if (read(this.f14421m, 0, 1) < 1) {
            return -1;
        }
        return this.f14421m[0];
    }

    @Override // java.io.Reader
    public int read(char[] cArr, int i, int i2) throws IOException {
        int i3;
        int i4;
        int i5;
        int i6;
        if (this.f14413e == null) {
            return -1;
        }
        if (i2 < 1) {
            return i2;
        }
        if (i < 0 || i + i2 > cArr.length) {
            m54041a(cArr, i, i2);
        }
        int i7 = i2 + i;
        char c = this.f14417i;
        if (c != 0) {
            i3 = i + 1;
            cArr[i] = c;
            this.f14417i = (char) 0;
        } else {
            int i8 = this.f14415g - this.f14414f;
            if (i8 < 4 && !m54044a(i8)) {
                if (i8 == 0) {
                    return -1;
                }
                m54043a(this.f14415g - this.f14414f, 4);
            }
            i3 = i;
        }
        int i9 = this.f14415g - 4;
        while (true) {
            if (i3 >= i7) {
                i4 = i3;
                break;
            }
            int i10 = this.f14414f;
            if (this.f14416h) {
                byte[] bArr = this.f14413e;
                i6 = (bArr[i10] << 8) | (bArr[i10 + 1] & 255);
                i5 = (bArr[i10 + 3] & 255) | ((bArr[i10 + 2] & 255) << 8);
            } else {
                byte[] bArr2 = this.f14413e;
                i5 = (bArr2[i10] & 255) | ((bArr2[i10 + 1] & 255) << 8);
                i6 = (bArr2[i10 + 3] << 8) | (bArr2[i10 + 2] & 255);
            }
            this.f14414f += 4;
            if (i6 != 0) {
                int i11 = i6 & 65535;
                int i12 = ((i11 - 1) << 16) | i5;
                if (i11 > 16) {
                    m54042a(i12, i3 - i, String.format(" (above 0x%08x)", Integer.valueOf((int) f14409a)));
                }
                i4 = i3 + 1;
                cArr[i3] = (char) ((i12 >> 10) + AbstractC4772a.f13941b);
                i5 = (i12 & 1023) | AbstractC4772a.f13943d;
                if (i4 >= i7) {
                    this.f14417i = (char) i12;
                    break;
                }
                i3 = i4;
            }
            i4 = i3 + 1;
            cArr[i3] = (char) i5;
            if (this.f14414f > i9) {
                break;
            }
            i3 = i4;
        }
        int i13 = i4 - i;
        this.f14418j += i13;
        return i13;
    }

    /* renamed from: a */
    private void m54043a(int i, int i2) throws IOException {
        int i3 = this.f14418j;
        throw new CharConversionException("Unexpected EOF in the middle of a 4-byte UTF-32 char: got " + i + ", needed " + i2 + ", at char #" + i3 + ", byte #" + (this.f14419k + i) + ")");
    }

    /* renamed from: a */
    private void m54042a(int i, int i2, String str) throws IOException {
        StringBuilder sb = new StringBuilder();
        sb.append("Invalid UTF-32 character 0x");
        sb.append(Integer.toHexString(i));
        sb.append(str);
        sb.append(" at char #");
        sb.append(this.f14418j + i2);
        sb.append(", byte #");
        sb.append((this.f14419k + this.f14414f) - 1);
        sb.append(")");
        throw new CharConversionException(sb.toString());
    }

    /* renamed from: a */
    private boolean m54044a(int i) throws IOException {
        int i2;
        this.f14419k += this.f14415g - i;
        if (i > 0) {
            int i3 = this.f14414f;
            if (i3 > 0) {
                byte[] bArr = this.f14413e;
                System.arraycopy(bArr, i3, bArr, 0, i);
                this.f14414f = 0;
            }
            this.f14415g = i;
        } else {
            this.f14414f = 0;
            InputStream inputStream = this.f14412d;
            int read = inputStream == null ? -1 : inputStream.read(this.f14413e);
            if (read < 1) {
                this.f14415g = 0;
                if (read < 0) {
                    if (this.f14420l) {
                        m54045a();
                    }
                    return false;
                }
                m54040b();
            }
            this.f14415g = read;
        }
        while (true) {
            int i4 = this.f14415g;
            if (i4 >= 4) {
                return true;
            }
            InputStream inputStream2 = this.f14412d;
            if (inputStream2 == null) {
                i2 = -1;
            } else {
                byte[] bArr2 = this.f14413e;
                i2 = inputStream2.read(bArr2, i4, bArr2.length - i4);
            }
            if (i2 < 1) {
                if (i2 < 0) {
                    if (this.f14420l) {
                        m54045a();
                    }
                    m54043a(this.f14415g, 4);
                }
                m54040b();
            }
            this.f14415g += i2;
        }
    }

    /* renamed from: a */
    private void m54045a() {
        byte[] bArr = this.f14413e;
        if (bArr != null) {
            this.f14413e = null;
            this.f14411c.m54115a(bArr);
        }
    }

    /* renamed from: a */
    private void m54041a(char[] cArr, int i, int i2) throws IOException {
        throw new ArrayIndexOutOfBoundsException("read(buf," + i + C16737c.f52602r + i2 + "), cbuf[" + cArr.length + "]");
    }

    /* renamed from: b */
    private void m54040b() throws IOException {
        throw new IOException("Strange I/O stream, returned 0 bytes on read");
    }
}
