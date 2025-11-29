package com.google.p277a.p278a;

import com.tencent.qcloud.core.util.IOUtils;
import java.util.Arrays;

/* renamed from: com.google.a.a.b */
/* loaded from: classes.dex */
public final class BitMatrix implements Cloneable {

    /* renamed from: a */
    private final int f14976a;

    /* renamed from: b */
    private final int f14977b;

    /* renamed from: c */
    private final int f14978c;

    /* renamed from: d */
    private final int[] f14979d;

    public BitMatrix(int i, int i2) {
        if (i <= 0 || i2 <= 0) {
            throw new IllegalArgumentException("Both dimensions must be greater than 0");
        }
        this.f14976a = i;
        this.f14977b = i2;
        this.f14978c = (i + 31) / 32;
        this.f14979d = new int[this.f14978c * i2];
    }

    private BitMatrix(int i, int i2, int i3, int[] iArr) {
        this.f14976a = i;
        this.f14977b = i2;
        this.f14978c = i3;
        this.f14979d = iArr;
    }

    /* renamed from: a */
    public boolean m9800a(int i, int i2) {
        return ((this.f14979d[(i2 * this.f14978c) + (i / 32)] >>> (i & 31)) & 1) != 0;
    }

    /* renamed from: a */
    public void m9799a(int i, int i2, int i3, int i4) {
        if (i2 < 0 || i < 0) {
            throw new IllegalArgumentException("Left and top must be nonnegative");
        } else if (i4 <= 0 || i3 <= 0) {
            throw new IllegalArgumentException("Height and width must be at least 1");
        } else {
            int i5 = i3 + i;
            int i6 = i4 + i2;
            if (i6 > this.f14977b || i5 > this.f14976a) {
                throw new IllegalArgumentException("The region must fit inside the matrix");
            }
            while (i2 < i6) {
                int i7 = this.f14978c * i2;
                for (int i8 = i; i8 < i5; i8++) {
                    int[] iArr = this.f14979d;
                    int i9 = (i8 / 32) + i7;
                    iArr[i9] = iArr[i9] | (1 << (i8 & 31));
                }
                i2++;
            }
        }
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof BitMatrix)) {
            return false;
        }
        BitMatrix bVar = (BitMatrix) obj;
        return this.f14976a == bVar.f14976a && this.f14977b == bVar.f14977b && this.f14978c == bVar.f14978c && Arrays.equals(this.f14979d, bVar.f14979d);
    }

    public int hashCode() {
        int i = this.f14976a;
        return (((((((i * 31) + i) * 31) + this.f14977b) * 31) + this.f14978c) * 31) + Arrays.hashCode(this.f14979d);
    }

    public String toString() {
        return m9798a("X ", "  ");
    }

    /* renamed from: a */
    public String m9798a(String str, String str2) {
        return m9797a(str, str2, IOUtils.LINE_SEPARATOR_UNIX);
    }

    /* renamed from: a */
    private String m9797a(String str, String str2, String str3) {
        StringBuilder sb = new StringBuilder(this.f14977b * (this.f14976a + 1));
        for (int i = 0; i < this.f14977b; i++) {
            for (int i2 = 0; i2 < this.f14976a; i2++) {
                sb.append(m9800a(i2, i) ? str : str2);
            }
            sb.append(str3);
        }
        return sb.toString();
    }

    /* renamed from: a */
    public BitMatrix clone() {
        return new BitMatrix(this.f14976a, this.f14977b, this.f14978c, (int[]) this.f14979d.clone());
    }
}
