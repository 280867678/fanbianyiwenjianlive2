package com.google.zxing.common;

import java.util.Arrays;

/* loaded from: classes2.dex */
public final class BitMatrix implements Cloneable {

    /* renamed from: a */
    public final int f28171a;

    /* renamed from: b */
    public final int f28172b;

    /* renamed from: c */
    public final int f28173c;

    /* renamed from: d */
    public final int[] f28174d;

    public BitMatrix(int i, int i2) {
        if (i < 1 || i2 < 1) {
            throw new IllegalArgumentException("Both dimensions must be greater than 0");
        }
        this.f28171a = i;
        this.f28172b = i2;
        this.f28173c = (i + 31) / 32;
        this.f28174d = new int[this.f28173c * i2];
    }

    /* renamed from: a */
    public boolean m15127a(int i, int i2) {
        return ((this.f28174d[(i2 * this.f28173c) + (i / 32)] >>> (i & 31)) & 1) != 0;
    }

    /* renamed from: b */
    public void m15124b(int i, int i2) {
        int i3 = (i2 * this.f28173c) + (i / 32);
        int[] iArr = this.f28174d;
        iArr[i3] = (1 << (i & 31)) | iArr[i3];
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof BitMatrix)) {
            return false;
        }
        BitMatrix bitMatrix = (BitMatrix) obj;
        return this.f28171a == bitMatrix.f28171a && this.f28172b == bitMatrix.f28172b && this.f28173c == bitMatrix.f28173c && Arrays.equals(this.f28174d, bitMatrix.f28174d);
    }

    public int hashCode() {
        int i = this.f28171a;
        return (((((((i * 31) + i) * 31) + this.f28172b) * 31) + this.f28173c) * 31) + Arrays.hashCode(this.f28174d);
    }

    public String toString() {
        return m15126a("X ", "  ");
    }

    public BitMatrix clone() {
        return new BitMatrix(this.f28171a, this.f28172b, this.f28173c, (int[]) this.f28174d.clone());
    }

    /* renamed from: a */
    public String m15126a(String str, String str2) {
        return m15125a(str, str2, "\n");
    }

    @Deprecated
    /* renamed from: a */
    public String m15125a(String str, String str2, String str3) {
        StringBuilder sb = new StringBuilder(this.f28172b * (this.f28171a + 1));
        for (int i = 0; i < this.f28172b; i++) {
            for (int i2 = 0; i2 < this.f28171a; i2++) {
                sb.append(m15127a(i2, i) ? str : str2);
            }
            sb.append(str3);
        }
        return sb.toString();
    }

    public BitMatrix(int i, int i2, int i3, int[] iArr) {
        this.f28171a = i;
        this.f28172b = i2;
        this.f28173c = i3;
        this.f28174d = iArr;
    }
}
