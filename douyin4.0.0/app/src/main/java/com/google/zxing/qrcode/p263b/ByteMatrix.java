package com.google.zxing.qrcode.p263b;

import java.lang.reflect.Array;
import java.util.Arrays;

/* renamed from: com.google.zxing.qrcode.b.b */
/* loaded from: classes2.dex */
public final class ByteMatrix {

    /* renamed from: a */
    private final byte[][] f26474a;

    /* renamed from: b */
    private final int f26475b;

    /* renamed from: c */
    private final int f26476c;

    public ByteMatrix(int i, int i2) {
        this.f26474a = (byte[][]) Array.newInstance(byte.class, i2, i);
        this.f26475b = i;
        this.f26476c = i2;
    }

    /* renamed from: a */
    public int m14986a() {
        return this.f26476c;
    }

    /* renamed from: b */
    public int m14980b() {
        return this.f26475b;
    }

    /* renamed from: a */
    public byte m14984a(int i, int i2) {
        return this.f26474a[i2][i];
    }

    /* renamed from: c */
    public byte[][] m14979c() {
        return this.f26474a;
    }

    /* renamed from: a */
    public void m14983a(int i, int i2, byte b) {
        this.f26474a[i2][i] = b;
    }

    /* renamed from: a */
    public void m14982a(int i, int i2, int i3) {
        this.f26474a[i2][i] = (byte) i3;
    }

    /* renamed from: a */
    public void m14981a(int i, int i2, boolean z) {
        this.f26474a[i2][i] = z ? (byte) 1 : (byte) 0;
    }

    /* renamed from: a */
    public void m14985a(byte b) {
        for (byte[] bArr : this.f26474a) {
            Arrays.fill(bArr, b);
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder((this.f26475b * 2 * this.f26476c) + 2);
        for (int i = 0; i < this.f26476c; i++) {
            byte[] bArr = this.f26474a[i];
            for (int i2 = 0; i2 < this.f26475b; i2++) {
                switch (bArr[i2]) {
                    case 0:
                        sb.append(" 0");
                        break;
                    case 1:
                        sb.append(" 1");
                        break;
                    default:
                        sb.append("  ");
                        break;
                }
            }
            sb.append('\n');
        }
        return sb.toString();
    }
}
