package com.p168a.p169a.p171b;

/* renamed from: com.a.a.b.a */
/* loaded from: classes.dex */
public class ByteVector {

    /* renamed from: a */
    byte[] f7392a;

    /* renamed from: b */
    int f7393b;

    public ByteVector() {
        this.f7392a = new byte[64];
    }

    public ByteVector(int i) {
        this.f7392a = new byte[i];
    }

    /* renamed from: a */
    public ByteVector m17395a(int i) {
        int i2 = this.f7393b;
        int i3 = i2 + 1;
        if (i3 > this.f7392a.length) {
            m17388d(1);
        }
        this.f7392a[i2] = (byte) i;
        this.f7393b = i3;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public ByteVector m17394a(int i, int i2) {
        int i3 = this.f7393b;
        if (i3 + 2 > this.f7392a.length) {
            m17388d(2);
        }
        byte[] bArr = this.f7392a;
        int i4 = i3 + 1;
        bArr[i3] = (byte) i;
        bArr[i4] = (byte) i2;
        this.f7393b = i4 + 1;
        return this;
    }

    /* renamed from: b */
    public ByteVector m17391b(int i) {
        int i2 = this.f7393b;
        if (i2 + 2 > this.f7392a.length) {
            m17388d(2);
        }
        byte[] bArr = this.f7392a;
        int i3 = i2 + 1;
        bArr[i2] = (byte) (i >>> 8);
        bArr[i3] = (byte) i;
        this.f7393b = i3 + 1;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public ByteVector m17390b(int i, int i2) {
        int i3 = this.f7393b;
        if (i3 + 3 > this.f7392a.length) {
            m17388d(3);
        }
        byte[] bArr = this.f7392a;
        int i4 = i3 + 1;
        bArr[i3] = (byte) i;
        int i5 = i4 + 1;
        bArr[i4] = (byte) (i2 >>> 8);
        bArr[i5] = (byte) i2;
        this.f7393b = i5 + 1;
        return this;
    }

    /* renamed from: c */
    public ByteVector m17389c(int i) {
        int i2 = this.f7393b;
        if (i2 + 4 > this.f7392a.length) {
            m17388d(4);
        }
        byte[] bArr = this.f7392a;
        int i3 = i2 + 1;
        bArr[i2] = (byte) (i >>> 24);
        int i4 = i3 + 1;
        bArr[i3] = (byte) (i >>> 16);
        int i5 = i4 + 1;
        bArr[i4] = (byte) (i >>> 8);
        bArr[i5] = (byte) i;
        this.f7393b = i5 + 1;
        return this;
    }

    /* renamed from: a */
    public ByteVector m17393a(String str) {
        int length = str.length();
        int i = this.f7393b;
        if (i + 2 + length > this.f7392a.length) {
            m17388d(length + 2);
        }
        byte[] bArr = this.f7392a;
        int i2 = i + 1;
        bArr[i] = (byte) (length >>> 8);
        int i3 = i2 + 1;
        bArr[i2] = (byte) length;
        for (int i4 = 0; i4 < length; i4++) {
            char charAt = str.charAt(i4);
            if (charAt < 1 || charAt > 127) {
                throw new UnsupportedOperationException();
            }
            i3++;
            bArr[i3] = (byte) charAt;
        }
        this.f7393b = i3;
        return this;
    }

    /* renamed from: a */
    public ByteVector m17392a(byte[] bArr, int i, int i2) {
        if (this.f7393b + i2 > this.f7392a.length) {
            m17388d(i2);
        }
        if (bArr != null) {
            System.arraycopy(bArr, i, this.f7392a, this.f7393b, i2);
        }
        this.f7393b += i2;
        return this;
    }

    /* renamed from: d */
    private void m17388d(int i) {
        int length = this.f7392a.length * 2;
        int i2 = i + this.f7393b;
        if (length > i2) {
            i2 = length;
        }
        byte[] bArr = new byte[i2];
        System.arraycopy(this.f7392a, 0, bArr, 0, this.f7393b);
        this.f7392a = bArr;
    }
}
