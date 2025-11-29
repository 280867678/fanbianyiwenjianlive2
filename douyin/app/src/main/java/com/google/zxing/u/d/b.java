package com.google.zxing.u.d;

import java.lang.reflect.Array;
import java.util.Arrays;

/* compiled from: ByteMatrix.java */
/* loaded from: classes2.dex */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    private final byte[][] f7721a;

    /* renamed from: b  reason: collision with root package name */
    private final int f7722b;

    /* renamed from: c  reason: collision with root package name */
    private final int f7723c;

    public b(int i, int i2) {
        this.f7721a = (byte[][]) Array.newInstance(byte.class, i2, i);
        this.f7722b = i;
        this.f7723c = i2;
    }

    public byte a(int i, int i2) {
        return this.f7721a[i2][i];
    }

    public int b() {
        return this.f7723c;
    }

    public int c() {
        return this.f7722b;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder((this.f7722b * 2 * this.f7723c) + 2);
        for (int i = 0; i < this.f7723c; i++) {
            byte[] bArr = this.f7721a[i];
            for (int i2 = 0; i2 < this.f7722b; i2++) {
                byte b2 = bArr[i2];
                if (b2 == 0) {
                    sb.append(" 0");
                } else if (b2 != 1) {
                    sb.append("  ");
                } else {
                    sb.append(" 1");
                }
            }
            sb.append('\n');
        }
        return sb.toString();
    }

    public byte[][] a() {
        return this.f7721a;
    }

    public void a(int i, int i2, byte b2) {
        this.f7721a[i2][i] = b2;
    }

    public void a(int i, int i2, int i3) {
        this.f7721a[i2][i] = (byte) i3;
    }

    public void a(int i, int i2, boolean z) {
        this.f7721a[i2][i] = z ? (byte) 1 : (byte) 0;
    }

    public void a(byte b2) {
        for (byte[] bArr : this.f7721a) {
            Arrays.fill(bArr, b2);
        }
    }
}
