package com.google.firebase.crashlytics.internal.proto;

import java.io.Flushable;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* loaded from: classes2.dex */
public final class CodedOutputStream implements Flushable {

    /* renamed from: a */
    public final byte[] f27337a;

    /* renamed from: b */
    public final int f27338b;

    /* renamed from: c */
    public int f27339c = 0;

    /* renamed from: d */
    public final OutputStream f27340d;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static class OutOfSpaceException extends IOException {
        public OutOfSpaceException() {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.");
        }
    }

    public CodedOutputStream(OutputStream outputStream, byte[] bArr) {
        this.f27340d = outputStream;
        this.f27337a = bArr;
        this.f27338b = bArr.length;
    }

    /* renamed from: a */
    public static int m15812a(float f) {
        return 4;
    }

    /* renamed from: a */
    public static int m15805a(long j) {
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

    /* renamed from: a */
    public static int m15800a(boolean z) {
        return 1;
    }

    /* renamed from: a */
    public static CodedOutputStream m15802a(OutputStream outputStream) {
        return m15801a(outputStream, 4096);
    }

    /* renamed from: c */
    public static int m15787c(int i, int i2) {
        return m15780f(i) + m15777g(i2);
    }

    /* renamed from: d */
    public static int m15784d(int i) {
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

    /* renamed from: h */
    public static int m15775h(int i) {
        return (i >> 31) ^ (i << 1);
    }

    /* renamed from: b */
    public void m15796b(int i, float f) throws IOException {
        m15779f(i, 5);
        m15797b(f);
    }

    /* renamed from: d */
    public void m15783d(int i, int i2) throws IOException {
        m15779f(i, 0);
        m15774i(i2);
    }

    /* renamed from: e */
    public void m15781e(int i, int i2) throws IOException {
        m15779f(i, 0);
        m15769n(i2);
    }

    /* renamed from: f */
    public void m15778f(long j) throws IOException {
        m15786c(j);
    }

    @Override // java.io.Flushable
    public void flush() throws IOException {
        if (this.f27340d != null) {
            m15814a();
        }
    }

    /* renamed from: g */
    public void m15776g(int i, int i2) throws IOException {
        m15779f(i, 0);
        m15768o(i2);
    }

    /* renamed from: i */
    public void m15774i(int i) throws IOException {
        m15773j(i);
    }

    /* renamed from: j */
    public void m15773j(int i) throws IOException {
        if (i >= 0) {
            m15770m(i);
        } else {
            m15786c(i);
        }
    }

    /* renamed from: k */
    public void m15772k(int i) throws IOException {
        m15813a((byte) i);
    }

    /* renamed from: l */
    public void m15771l(int i) throws IOException {
        m15772k(i & 255);
        m15772k((i >> 8) & 255);
        m15772k((i >> 16) & 255);
        m15772k((i >> 24) & 255);
    }

    /* renamed from: m */
    public void m15770m(int i) throws IOException {
        while ((i & (-128)) != 0) {
            m15772k((i & 127) | 128);
            i >>>= 7;
        }
        m15772k(i);
    }

    /* renamed from: n */
    public void m15769n(int i) throws IOException {
        m15770m(m15775h(i));
    }

    /* renamed from: o */
    public void m15768o(int i) throws IOException {
        m15770m(i);
    }

    /* renamed from: a */
    public static CodedOutputStream m15801a(OutputStream outputStream, int i) {
        return new CodedOutputStream(outputStream, new byte[i]);
    }

    /* renamed from: c */
    public static int m15788c(int i) {
        if (i >= 0) {
            return m15784d(i);
        }
        return 10;
    }

    /* renamed from: f */
    public void m15779f(int i, int i2) throws IOException {
        m15770m(WireFormat.m15737a(i, i2));
    }

    /* renamed from: a */
    public static int m15810a(int i, float f) {
        return m15780f(i) + m15812a(f);
    }

    /* renamed from: e */
    public static int m15782e(int i) {
        return m15784d(m15775h(i));
    }

    /* renamed from: f */
    public static int m15780f(int i) {
        return m15784d(WireFormat.m15737a(i, 0));
    }

    /* renamed from: g */
    public static int m15777g(int i) {
        return m15784d(i);
    }

    /* renamed from: b */
    public void m15794b(int i, long j) throws IOException {
        m15779f(i, 0);
        m15778f(j);
    }

    /* renamed from: c */
    public void m15785c(ByteString byteString) throws IOException {
        m15803a(byteString, 0, byteString.m15816b());
    }

    /* renamed from: a */
    public static int m15808a(int i, long j) {
        return m15780f(i) + m15791b(j);
    }

    /* renamed from: c */
    public void m15786c(long j) throws IOException {
        while (((-128) & j) != 0) {
            m15772k((((int) j) & 127) | 128);
            j >>>= 7;
        }
        m15772k((int) j);
    }

    /* renamed from: a */
    public static int m15806a(int i, boolean z) {
        return m15780f(i) + m15800a(z);
    }

    /* renamed from: b */
    public void m15792b(int i, boolean z) throws IOException {
        m15779f(i, 0);
        m15789b(z);
    }

    /* renamed from: a */
    public static int m15807a(int i, ByteString byteString) {
        return m15780f(i) + m15804a(byteString);
    }

    /* renamed from: a */
    public static int m15809a(int i, int i2) {
        return m15780f(i) + m15811a(i2);
    }

    /* renamed from: b */
    public void m15793b(int i, ByteString byteString) throws IOException {
        m15779f(i, 2);
        m15790b(byteString);
    }

    /* renamed from: a */
    public static int m15804a(ByteString byteString) {
        return m15784d(byteString.m15816b()) + byteString.m15816b();
    }

    /* renamed from: a */
    public static int m15811a(int i) {
        return m15788c(i);
    }

    /* renamed from: b */
    public void m15797b(float f) throws IOException {
        m15771l(Float.floatToRawIntBits(f));
    }

    /* renamed from: a */
    public final void m15814a() throws IOException {
        OutputStream outputStream = this.f27340d;
        if (outputStream != null) {
            outputStream.write(this.f27337a, 0, this.f27339c);
            this.f27339c = 0;
            return;
        }
        throw new OutOfSpaceException();
    }

    /* renamed from: b */
    public void m15789b(boolean z) throws IOException {
        m15772k(z ? 1 : 0);
    }

    /* renamed from: b */
    public void m15790b(ByteString byteString) throws IOException {
        m15770m(byteString.m15816b());
        m15785c(byteString);
    }

    /* renamed from: b */
    public static int m15795b(int i, int i2) {
        return m15780f(i) + m15782e(i2);
    }

    /* renamed from: b */
    public static int m15791b(long j) {
        return m15805a(j);
    }

    /* renamed from: a */
    public void m15813a(byte b) throws IOException {
        if (this.f27339c == this.f27338b) {
            m15814a();
        }
        byte[] bArr = this.f27337a;
        int i = this.f27339c;
        this.f27339c = i + 1;
        bArr[i] = b;
    }

    /* renamed from: a */
    public void m15799a(byte[] bArr) throws IOException {
        m15798a(bArr, 0, bArr.length);
    }

    /* renamed from: a */
    public void m15798a(byte[] bArr, int i, int i2) throws IOException {
        int i3 = this.f27338b;
        int i4 = this.f27339c;
        if (i3 - i4 >= i2) {
            System.arraycopy(bArr, i, this.f27337a, i4, i2);
            this.f27339c += i2;
            return;
        }
        int i5 = i3 - i4;
        System.arraycopy(bArr, i, this.f27337a, i4, i5);
        int i6 = i + i5;
        int i7 = i2 - i5;
        this.f27339c = this.f27338b;
        m15814a();
        if (i7 <= this.f27338b) {
            System.arraycopy(bArr, i6, this.f27337a, 0, i7);
            this.f27339c = i7;
            return;
        }
        this.f27340d.write(bArr, i6, i7);
    }

    /* renamed from: a */
    public void m15803a(ByteString byteString, int i, int i2) throws IOException {
        int i3 = this.f27338b;
        int i4 = this.f27339c;
        if (i3 - i4 >= i2) {
            byteString.m15817a(this.f27337a, i, i4, i2);
            this.f27339c += i2;
            return;
        }
        int i5 = i3 - i4;
        byteString.m15817a(this.f27337a, i, i4, i5);
        int i6 = i + i5;
        int i7 = i2 - i5;
        this.f27339c = this.f27338b;
        m15814a();
        if (i7 <= this.f27338b) {
            byteString.m15817a(this.f27337a, i6, 0, i7);
            this.f27339c = i7;
            return;
        }
        InputStream a = byteString.m15821a();
        long j = i6;
        if (j == a.skip(j)) {
            while (i7 > 0) {
                int min = Math.min(i7, this.f27338b);
                int read = a.read(this.f27337a, 0, min);
                if (read == min) {
                    this.f27340d.write(this.f27337a, 0, read);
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
