package org.apache.http.util;

import java.io.Serializable;
import java.nio.CharBuffer;
import org.apache.http.protocol.HTTP;

/* loaded from: classes3.dex */
public final class CharArrayBuffer implements CharSequence, Serializable {

    /* renamed from: a */
    public char[] f44218a;

    /* renamed from: b */
    public int f44219b;

    public CharArrayBuffer(int i) {
        Args.m478a(i, "Buffer capacity");
        this.f44218a = new char[i];
    }

    /* renamed from: a */
    public void m446a(char[] cArr, int i, int i2) {
        int i3;
        if (cArr != null) {
            if (i < 0 || i > cArr.length || i2 < 0 || (i3 = i + i2) < 0 || i3 > cArr.length) {
                throw new IndexOutOfBoundsException("off: " + i + " len: " + i2 + " b.length: " + cArr.length);
            } else if (i2 != 0) {
                int i4 = this.f44219b + i2;
                if (i4 > this.f44218a.length) {
                    m444b(i4);
                }
                System.arraycopy(cArr, i, this.f44218a, this.f44219b, i2);
                this.f44219b = i4;
            }
        }
    }

    public void append(char c) {
        int i = this.f44219b + 1;
        if (i > this.f44218a.length) {
            m444b(i);
        }
        this.f44218a[this.f44219b] = c;
        this.f44219b = i;
    }

    /* renamed from: b */
    public final void m444b(int i) {
        char[] cArr = new char[Math.max(this.f44218a.length << 1, i)];
        System.arraycopy(this.f44218a, 0, cArr, 0, this.f44219b);
        this.f44218a = cArr;
    }

    /* renamed from: c */
    public boolean m442c() {
        return this.f44219b == 0;
    }

    @Override // java.lang.CharSequence
    public char charAt(int i) {
        return this.f44218a[i];
    }

    public void clear() {
        this.f44219b = 0;
    }

    @Override // java.lang.CharSequence
    public int length() {
        return this.f44219b;
    }

    @Override // java.lang.CharSequence
    public CharSequence subSequence(int i, int i2) {
        if (i < 0) {
            throw new IndexOutOfBoundsException("Negative beginIndex: " + i);
        } else if (i2 > this.f44219b) {
            throw new IndexOutOfBoundsException("endIndex: " + i2 + " > length: " + this.f44219b);
        } else if (i <= i2) {
            return CharBuffer.wrap(this.f44218a, i, i2);
        } else {
            throw new IndexOutOfBoundsException("beginIndex: " + i + " > endIndex: " + i2);
        }
    }

    @Override // java.lang.CharSequence
    public String toString() {
        return new String(this.f44218a, 0, this.f44219b);
    }

    /* renamed from: c */
    public int m441c(int i) {
        return m451a(i, 0, this.f44219b);
    }

    /* renamed from: b */
    public char[] m445b() {
        return this.f44218a;
    }

    /* renamed from: b */
    public String m443b(int i, int i2) {
        if (i < 0) {
            throw new IndexOutOfBoundsException("Negative beginIndex: " + i);
        } else if (i2 > this.f44219b) {
            throw new IndexOutOfBoundsException("endIndex: " + i2 + " > length: " + this.f44219b);
        } else if (i <= i2) {
            while (i < i2 && HTTP.m523a(this.f44218a[i])) {
                i++;
            }
            while (i2 > i && HTTP.m523a(this.f44218a[i2 - 1])) {
                i2--;
            }
            return new String(this.f44218a, i, i2 - i);
        } else {
            throw new IndexOutOfBoundsException("beginIndex: " + i + " > endIndex: " + i2);
        }
    }

    /* renamed from: a */
    public void m450a(String str) {
        if (str == null) {
            str = "null";
        }
        int length = str.length();
        int i = this.f44219b + length;
        if (i > this.f44218a.length) {
            m444b(i);
        }
        str.getChars(0, length, this.f44218a, this.f44219b);
        this.f44219b = i;
    }

    /* renamed from: a */
    public void m448a(CharArrayBuffer charArrayBuffer, int i, int i2) {
        if (charArrayBuffer != null) {
            m446a(charArrayBuffer.f44218a, i, i2);
        }
    }

    /* renamed from: a */
    public void m447a(byte[] bArr, int i, int i2) {
        int i3;
        if (bArr != null) {
            if (i < 0 || i > bArr.length || i2 < 0 || (i3 = i + i2) < 0 || i3 > bArr.length) {
                throw new IndexOutOfBoundsException("off: " + i + " len: " + i2 + " b.length: " + bArr.length);
            } else if (i2 != 0) {
                int i4 = this.f44219b;
                int i5 = i2 + i4;
                if (i5 > this.f44218a.length) {
                    m444b(i5);
                }
                while (i4 < i5) {
                    this.f44218a[i4] = (char) (bArr[i] & 255);
                    i++;
                    i4++;
                }
                this.f44219b = i5;
            }
        }
    }

    /* renamed from: a */
    public void m449a(ByteArrayBuffer byteArrayBuffer, int i, int i2) {
        if (byteArrayBuffer != null) {
            m447a(byteArrayBuffer.m461b(), i, i2);
        }
    }

    /* renamed from: a */
    public void m453a(int i) {
        if (i > 0) {
            int length = this.f44218a.length;
            int i2 = this.f44219b;
            if (i > length - i2) {
                m444b(i2 + i);
            }
        }
    }

    /* renamed from: a */
    public int m451a(int i, int i2, int i3) {
        if (i2 < 0) {
            i2 = 0;
        }
        int i4 = this.f44219b;
        if (i3 > i4) {
            i3 = i4;
        }
        if (i2 > i3) {
            return -1;
        }
        while (i2 < i3) {
            if (this.f44218a[i2] == i) {
                return i2;
            }
            i2++;
        }
        return -1;
    }

    /* renamed from: a */
    public String m452a(int i, int i2) {
        if (i < 0) {
            throw new IndexOutOfBoundsException("Negative beginIndex: " + i);
        } else if (i2 > this.f44219b) {
            throw new IndexOutOfBoundsException("endIndex: " + i2 + " > length: " + this.f44219b);
        } else if (i <= i2) {
            return new String(this.f44218a, i, i2 - i);
        } else {
            throw new IndexOutOfBoundsException("beginIndex: " + i + " > endIndex: " + i2);
        }
    }
}
