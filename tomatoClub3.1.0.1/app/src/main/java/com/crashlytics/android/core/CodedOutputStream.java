package com.crashlytics.android.core;

import java.io.Flushable;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* loaded from: classes.dex */
final class CodedOutputStream implements Flushable {
    private final byte[] a;
    private final int b;
    private int c = 0;
    private final OutputStream d;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class OutOfSpaceException extends IOException {
        private static final long serialVersionUID = -6947486886997889499L;

        OutOfSpaceException() {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.");
        }
    }

    private CodedOutputStream(OutputStream outputStream, byte[] bArr) {
        this.d = outputStream;
        this.a = bArr;
        this.b = bArr.length;
    }

    public static CodedOutputStream a(OutputStream outputStream) {
        return a(outputStream, 4096);
    }

    public static int b(float f) {
        return 4;
    }

    public static int b(boolean z) {
        return 1;
    }

    public static int f(int i, int i2) {
        return m(i) + l(i2);
    }

    public static int f(long j) {
        if (((-128) & j) == 0) {
            return 1;
        }
        if (((-16384) & j) == 0) {
            return 2;
        }
        if (((-2097152) & j) == 0) {
            return 3;
        }
        if (((-268435456) & j) == 0) {
            return 4;
        }
        if (((-34359738368L) & j) == 0) {
            return 5;
        }
        if (((-4398046511104L) & j) == 0) {
            return 6;
        }
        if (((-562949953421312L) & j) == 0) {
            return 7;
        }
        if (((-72057594037927936L) & j) == 0) {
            return 8;
        }
        return (j & Long.MIN_VALUE) == 0 ? 9 : 10;
    }

    public static int i(int i) {
        return j(i);
    }

    public static int j(int i) {
        if (i >= 0) {
            return k(i);
        }
        return 10;
    }

    public static int k(int i) {
        if ((i & (-128)) == 0) {
            return 1;
        }
        if ((i & (-16384)) == 0) {
            return 2;
        }
        if (((-2097152) & i) == 0) {
            return 3;
        }
        return (i & (-268435456)) == 0 ? 4 : 5;
    }

    public static int l(int i) {
        return k(o(i));
    }

    public static int m(int i) {
        return k(w0.a(i, 0));
    }

    public static int n(int i) {
        return k(i);
    }

    public static int o(int i) {
        return (i >> 31) ^ (i << 1);
    }

    public void b(int i, int i2) throws IOException {
        c(i, 0);
        g(i2);
    }

    public void c(int i) throws IOException {
        if (i >= 0) {
            f(i);
        } else {
            d(i);
        }
    }

    public void d(int i, int i2) throws IOException {
        c(i, 0);
        h(i2);
    }

    public void e(long j) throws IOException {
        d(j);
    }

    @Override // java.io.Flushable
    public void flush() throws IOException {
        if (this.d != null) {
            e();
        }
    }

    public void g(int i) throws IOException {
        f(o(i));
    }

    public void h(int i) throws IOException {
        f(i);
    }

    public static CodedOutputStream a(OutputStream outputStream, int i) {
        return new CodedOutputStream(outputStream, new byte[i]);
    }

    public static int e(int i, int i2) {
        return m(i) + i(i2);
    }

    public static int g(int i, int i2) {
        return m(i) + n(i2);
    }

    public void f(int i) throws IOException {
        while ((i & (-128)) != 0) {
            d((i & 127) | 128);
            i >>>= 7;
        }
        d(i);
    }

    public static int c(d dVar) {
        return k(dVar.b()) + dVar.b();
    }

    private void e() throws IOException {
        OutputStream outputStream = this.d;
        if (outputStream != null) {
            outputStream.write(this.a, 0, this.c);
            this.c = 0;
            return;
        }
        throw new OutOfSpaceException();
    }

    public static int g(long j) {
        return f(j);
    }

    public void a(int i, float f) throws IOException {
        c(i, 5);
        a(f);
    }

    public void b(int i) throws IOException {
        c(i);
    }

    public void d(int i) throws IOException {
        a((byte) i);
    }

    public static int b(int i, float f) {
        return m(i) + b(f);
    }

    public void d(long j) throws IOException {
        while (((-128) & j) != 0) {
            d((((int) j) & 127) | 128);
            j >>>= 7;
        }
        d((int) j);
    }

    public static int b(int i, long j) {
        return m(i) + g(j);
    }

    public void a(int i, long j) throws IOException {
        c(i, 0);
        e(j);
    }

    public void c(int i, int i2) throws IOException {
        f(w0.a(i, i2));
    }

    public static int b(int i, boolean z) {
        return m(i) + b(z);
    }

    public static int b(int i, d dVar) {
        return m(i) + c(dVar);
    }

    public void a(int i, boolean z) throws IOException {
        c(i, 0);
        a(z);
    }

    public void e(int i) throws IOException {
        d(i & 255);
        d((i >> 8) & 255);
        d((i >> 16) & 255);
        d((i >> 24) & 255);
    }

    public void b(d dVar) throws IOException {
        a(dVar, 0, dVar.b());
    }

    public void a(int i, d dVar) throws IOException {
        c(i, 2);
        a(dVar);
    }

    public void a(int i, int i2) throws IOException {
        c(i, 0);
        b(i2);
    }

    public void a(float f) throws IOException {
        e(Float.floatToRawIntBits(f));
    }

    public void a(boolean z) throws IOException {
        d(z ? 1 : 0);
    }

    public void a(d dVar) throws IOException {
        f(dVar.b());
        b(dVar);
    }

    public void a(byte b) throws IOException {
        if (this.c == this.b) {
            e();
        }
        byte[] bArr = this.a;
        int i = this.c;
        this.c = i + 1;
        bArr[i] = b;
    }

    public void a(byte[] bArr) throws IOException {
        a(bArr, 0, bArr.length);
    }

    public void a(byte[] bArr, int i, int i2) throws IOException {
        int i3 = this.b;
        int i4 = this.c;
        if (i3 - i4 >= i2) {
            System.arraycopy(bArr, i, this.a, i4, i2);
            this.c += i2;
            return;
        }
        int i5 = i3 - i4;
        System.arraycopy(bArr, i, this.a, i4, i5);
        int i6 = i + i5;
        int i7 = i2 - i5;
        this.c = this.b;
        e();
        if (i7 <= this.b) {
            System.arraycopy(bArr, i6, this.a, 0, i7);
            this.c = i7;
            return;
        }
        this.d.write(bArr, i6, i7);
    }

    public void a(d dVar, int i, int i2) throws IOException {
        int i3 = this.b;
        int i4 = this.c;
        if (i3 - i4 >= i2) {
            dVar.a(this.a, i, i4, i2);
            this.c += i2;
            return;
        }
        int i5 = i3 - i4;
        dVar.a(this.a, i, i4, i5);
        int i6 = i + i5;
        int i7 = i2 - i5;
        this.c = this.b;
        e();
        if (i7 <= this.b) {
            dVar.a(this.a, i6, 0, i7);
            this.c = i7;
            return;
        }
        InputStream a = dVar.a();
        long j = i6;
        if (j == a.skip(j)) {
            while (i7 > 0) {
                int min = Math.min(i7, this.b);
                int read = a.read(this.a, 0, min);
                if (read == min) {
                    this.d.write(this.a, 0, read);
                    i7 -= read;
                } else {
                    throw new IllegalStateException("Read failed.");
                }
            }
            return;
        }
        throw new IllegalStateException("Skip failed.");
    }
}
