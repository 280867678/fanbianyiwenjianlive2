package com.google.zxing.qrcode.encoder;

import java.lang.reflect.Array;

/* loaded from: classes2.dex */
public final class ByteMatrix {

    /* renamed from: a */
    public final byte[][] f28494a;

    /* renamed from: b */
    public final int f28495b;

    /* renamed from: c */
    public final int f28496c;

    public ByteMatrix(int i, int i2) {
        this.f28494a = (byte[][]) Array.newInstance(byte.class, i2, i);
        this.f28495b = i;
        this.f28496c = i2;
    }

    /* renamed from: a */
    public byte m15048a(int i, int i2) {
        return this.f28494a[i2][i];
    }

    /* renamed from: b */
    public int m15044b() {
        return this.f28496c;
    }

    /* renamed from: c */
    public int m15043c() {
        return this.f28495b;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder((this.f28495b * 2 * this.f28496c) + 2);
        for (int i = 0; i < this.f28496c; i++) {
            for (int i2 = 0; i2 < this.f28495b; i2++) {
                byte b = this.f28494a[i][i2];
                if (b == 0) {
                    sb.append(" 0");
                } else if (b != 1) {
                    sb.append("  ");
                } else {
                    sb.append(" 1");
                }
            }
            sb.append('\n');
        }
        return sb.toString();
    }

    /* renamed from: a */
    public byte[][] m15050a() {
        return this.f28494a;
    }

    /* renamed from: a */
    public void m15047a(int i, int i2, byte b) {
        this.f28494a[i2][i] = b;
    }

    /* renamed from: a */
    public void m15046a(int i, int i2, int i3) {
        this.f28494a[i2][i] = (byte) i3;
    }

    /* renamed from: a */
    public void m15045a(int i, int i2, boolean z) {
        this.f28494a[i2][i] = z ? (byte) 1 : (byte) 0;
    }

    /* renamed from: a */
    public void m15049a(byte b) {
        for (int i = 0; i < this.f28496c; i++) {
            for (int i2 = 0; i2 < this.f28495b; i2++) {
                this.f28494a[i][i2] = b;
            }
        }
    }
}
