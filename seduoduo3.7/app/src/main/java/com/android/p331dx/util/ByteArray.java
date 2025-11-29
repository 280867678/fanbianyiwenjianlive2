package com.android.p331dx.util;

import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;

/* renamed from: com.android.dx.util.ByteArray */
/* loaded from: classes.dex */
public final class ByteArray {

    /* renamed from: a */
    public final byte[] f11113a;

    /* renamed from: b */
    public final int f11114b;

    /* renamed from: c */
    public final int f11115c;

    /* renamed from: com.android.dx.util.ByteArray$GetCursor */
    /* loaded from: classes.dex */
    public interface GetCursor {
    }

    /* renamed from: com.android.dx.util.ByteArray$MyDataInputStream */
    /* loaded from: classes.dex */
    public static class MyDataInputStream extends DataInputStream {

        /* renamed from: a */
        public final MyInputStream f11116a;

        public MyDataInputStream(MyInputStream myInputStream) {
            super(myInputStream);
            this.f11116a = myInputStream;
        }
    }

    public ByteArray(byte[] bArr, int i, int i2) {
        if (bArr == null) {
            throw new NullPointerException("bytes == null");
        } else if (i < 0) {
            throw new IllegalArgumentException("start < 0");
        } else if (i2 < i) {
            throw new IllegalArgumentException("end < start");
        } else if (i2 <= bArr.length) {
            this.f11113a = bArr;
            this.f11114b = i;
            this.f11115c = i2 - i;
        } else {
            throw new IllegalArgumentException("end > bytes.length");
        }
    }

    /* renamed from: d */
    public long m33348d(int i) {
        m33359a(i, i + 8);
        int b = (m33354b(i) << 24) | (m33345g(i + 1) << 16) | (m33345g(i + 2) << 8) | m33345g(i + 3);
        return ((m33345g(i + 7) | (m33354b(i + 4) << 24) | (m33345g(i + 5) << 16) | (m33345g(i + 6) << 8)) & 4294967295L) | (b << 32);
    }

    /* renamed from: e */
    public int m33347e(int i) {
        m33359a(i, i + 2);
        return m33345g(i + 1) | (m33354b(i) << 8);
    }

    /* renamed from: f */
    public int m33346f(int i) {
        m33359a(i, i + 1);
        return m33345g(i);
    }

    /* renamed from: g */
    public final int m33345g(int i) {
        return this.f11113a[this.f11114b + i] & 255;
    }

    /* renamed from: h */
    public int m33344h(int i) {
        m33359a(i, i + 2);
        return m33345g(i + 1) | (m33345g(i) << 8);
    }

    /* renamed from: i */
    public int m33343i(int i) {
        return this.f11114b + i;
    }

    /* renamed from: b */
    public ByteArray m33353b(int i, int i2) {
        m33359a(i, i2);
        return new ByteArray(Arrays.copyOfRange(this.f11113a, i, i2));
    }

    /* renamed from: c */
    public int m33351c() {
        return this.f11115c;
    }

    /* renamed from: com.android.dx.util.ByteArray$MyInputStream */
    /* loaded from: classes.dex */
    public class MyInputStream extends InputStream {

        /* renamed from: a */
        public int f11117a = 0;

        /* renamed from: b */
        public int f11118b = 0;

        public MyInputStream() {
        }

        @Override // java.io.InputStream
        public int available() {
            return ByteArray.this.f11115c - this.f11117a;
        }

        @Override // java.io.InputStream
        public void mark(int i) {
            this.f11118b = this.f11117a;
        }

        @Override // java.io.InputStream
        public boolean markSupported() {
            return true;
        }

        @Override // java.io.InputStream
        public int read() throws IOException {
            if (this.f11117a >= ByteArray.this.f11115c) {
                return -1;
            }
            int g = ByteArray.this.m33345g(this.f11117a);
            this.f11117a++;
            return g;
        }

        @Override // java.io.InputStream
        public void reset() {
            this.f11117a = this.f11118b;
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i, int i2) {
            if (i + i2 > bArr.length) {
                i2 = bArr.length - i;
            }
            int i3 = ByteArray.this.f11115c - this.f11117a;
            if (i2 > i3) {
                i2 = i3;
            }
            System.arraycopy(ByteArray.this.f11113a, this.f11117a + ByteArray.this.f11114b, bArr, i, i2);
            this.f11117a += i2;
            return i2;
        }
    }

    /* renamed from: a */
    public int m33360a(int i) {
        m33359a(i, i + 1);
        return m33354b(i);
    }

    /* renamed from: c */
    public int m33350c(int i) {
        m33359a(i, i + 4);
        return m33345g(i + 3) | (m33354b(i) << 24) | (m33345g(i + 1) << 16) | (m33345g(i + 2) << 8);
    }

    /* renamed from: a */
    public void m33356a(byte[] bArr, int i) {
        int length = bArr.length - i;
        int i2 = this.f11115c;
        if (length >= i2) {
            System.arraycopy(this.f11113a, this.f11114b, bArr, i, i2);
            return;
        }
        throw new IndexOutOfBoundsException("(out.length - offset) < size()");
    }

    /* renamed from: b */
    public final int m33354b(int i) {
        return this.f11113a[this.f11114b + i];
    }

    /* renamed from: b */
    public MyInputStream m33355b() {
        return new MyInputStream();
    }

    /* renamed from: a */
    public final void m33359a(int i, int i2) {
        if (i < 0 || i2 < i || i2 > this.f11115c) {
            throw new IllegalArgumentException("bad range: " + i + ".." + i2 + "; actual size " + this.f11115c);
        }
    }

    public ByteArray(byte[] bArr) {
        this(bArr, 0, bArr.length);
    }

    /* renamed from: a */
    public MyDataInputStream m33361a() {
        return new MyDataInputStream(m33355b());
    }
}
