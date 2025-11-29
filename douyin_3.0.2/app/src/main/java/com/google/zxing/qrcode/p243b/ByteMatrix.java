package com.google.zxing.qrcode.p243b;

import java.lang.reflect.Array;
import java.util.Arrays;

/* renamed from: com.google.zxing.qrcode.b.b */
/* loaded from: classes.dex */
public final class ByteMatrix {

    /* renamed from: a */
    private final byte[][] f24448a;

    /* renamed from: b */
    private final int f24449b;

    /* renamed from: c */
    private final int f24450c;

    public ByteMatrix(int i, int i2) {
        this.f24448a = (byte[][]) Array.newInstance(byte.class, i2, i);
        this.f24449b = i;
        this.f24450c = i2;
    }

    /* renamed from: a */
    public int m12401a() {
        return this.f24450c;
    }

    /* renamed from: b */
    public int m12395b() {
        return this.f24449b;
    }

    /* renamed from: a */
    public byte m12399a(int i, int i2) {
        return this.f24448a[i2][i];
    }

    /* renamed from: c */
    public byte[][] m12394c() {
        return this.f24448a;
    }

    /* renamed from: a */
    public void m12398a(int i, int i2, byte b) {
        this.f24448a[i2][i] = b;
    }

    /* renamed from: a */
    public void m12397a(int i, int i2, int i3) {
        this.f24448a[i2][i] = (byte) i3;
    }

    /* renamed from: a */
    public void m12396a(int i, int i2, boolean z) {
        this.f24448a[i2][i] = z ? (byte) 1 : (byte) 0;
    }

    /* renamed from: a */
    public void m12400a(byte b) {
        for (byte[] bArr : this.f24448a) {
            Arrays.fill(bArr, b);
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder((this.f24449b * 2 * this.f24450c) + 2);
        for (int i = 0; i < this.f24450c; i++) {
            byte[] bArr = this.f24448a[i];
            for (int i2 = 0; i2 < this.f24449b; i2++) {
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
