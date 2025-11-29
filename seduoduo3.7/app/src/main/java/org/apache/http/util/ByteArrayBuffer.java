package org.apache.http.util;

import java.io.Serializable;

/* loaded from: classes3.dex */
public final class ByteArrayBuffer implements Serializable {

    /* renamed from: a */
    public byte[] f44216a;

    /* renamed from: b */
    public int f44217b;

    public ByteArrayBuffer(int i) {
        Args.m478a(i, "Buffer capacity");
        this.f44216a = new byte[i];
    }

    /* renamed from: a */
    public void m463a(byte[] bArr, int i, int i2) {
        int i3;
        if (bArr != null) {
            if (i < 0 || i > bArr.length || i2 < 0 || (i3 = i + i2) < 0 || i3 > bArr.length) {
                throw new IndexOutOfBoundsException("off: " + i + " len: " + i2 + " b.length: " + bArr.length);
            } else if (i2 != 0) {
                int i4 = this.f44217b + i2;
                if (i4 > this.f44216a.length) {
                    m458c(i4);
                }
                System.arraycopy(bArr, i, this.f44216a, this.f44217b, i2);
                this.f44217b = i4;
            }
        }
    }

    /* renamed from: b */
    public int m460b(int i) {
        return this.f44216a[i];
    }

    /* renamed from: c */
    public final void m458c(int i) {
        byte[] bArr = new byte[Math.max(this.f44216a.length << 1, i)];
        System.arraycopy(this.f44216a, 0, bArr, 0, this.f44217b);
        this.f44216a = bArr;
    }

    /* renamed from: d */
    public void m457d() {
        this.f44217b = 0;
    }

    /* renamed from: e */
    public boolean m456e() {
        return this.f44217b == 0;
    }

    /* renamed from: f */
    public boolean m455f() {
        return this.f44217b == this.f44216a.length;
    }

    /* renamed from: g */
    public byte[] m454g() {
        int i = this.f44217b;
        byte[] bArr = new byte[i];
        if (i > 0) {
            System.arraycopy(this.f44216a, 0, bArr, 0, i);
        }
        return bArr;
    }

    public int length() {
        return this.f44217b;
    }

    /* renamed from: b */
    public byte[] m461b() {
        return this.f44216a;
    }

    /* renamed from: c */
    public int m459c() {
        return this.f44216a.length;
    }

    /* renamed from: a */
    public void m465a(int i) {
        int i2 = this.f44217b + 1;
        if (i2 > this.f44216a.length) {
            m458c(i2);
        }
        this.f44216a[this.f44217b] = (byte) i;
        this.f44217b = i2;
    }

    /* renamed from: a */
    public void m462a(char[] cArr, int i, int i2) {
        int i3;
        if (cArr != null) {
            if (i < 0 || i > cArr.length || i2 < 0 || (i3 = i + i2) < 0 || i3 > cArr.length) {
                throw new IndexOutOfBoundsException("off: " + i + " len: " + i2 + " b.length: " + cArr.length);
            } else if (i2 != 0) {
                int i4 = this.f44217b;
                int i5 = i2 + i4;
                if (i5 > this.f44216a.length) {
                    m458c(i5);
                }
                while (i4 < i5) {
                    if ((cArr[i] < ' ' || cArr[i] > '~') && (cArr[i] < 160 || cArr[i] > 255)) {
                        this.f44216a[i4] = 63;
                    } else {
                        this.f44216a[i4] = (byte) cArr[i];
                    }
                    i++;
                    i4++;
                }
                this.f44217b = i5;
            }
        }
    }

    /* renamed from: a */
    public void m464a(CharArrayBuffer charArrayBuffer, int i, int i2) {
        if (charArrayBuffer != null) {
            m462a(charArrayBuffer.m445b(), i, i2);
        }
    }
}
