package com.google.zxing.qrcode.p227a;

import com.tomatolive.library.utils.ConstantUtils;
import java.lang.reflect.Array;
import java.util.Arrays;

/* renamed from: com.google.zxing.qrcode.a.b */
/* loaded from: classes4.dex */
public final class C7200b {

    /* renamed from: a */
    private final byte[][] f23772a;

    /* renamed from: b */
    private final int f23773b;

    /* renamed from: c */
    private final int f23774c;

    public C7200b(int i, int i2) {
        this.f23772a = (byte[][]) Array.newInstance(byte.class, i2, i);
        this.f23773b = i;
        this.f23774c = i2;
    }

    /* renamed from: a */
    public int m46142a() {
        return this.f23774c;
    }

    /* renamed from: b */
    public int m46136b() {
        return this.f23773b;
    }

    /* renamed from: a */
    public byte m46140a(int i, int i2) {
        return this.f23772a[i2][i];
    }

    /* renamed from: c */
    public byte[][] m46135c() {
        return this.f23772a;
    }

    /* renamed from: a */
    public void m46139a(int i, int i2, byte b) {
        this.f23772a[i2][i] = b;
    }

    /* renamed from: a */
    public void m46138a(int i, int i2, int i3) {
        this.f23772a[i2][i] = (byte) i3;
    }

    /* renamed from: a */
    public void m46137a(int i, int i2, boolean z) {
        this.f23772a[i2][i] = z ? (byte) 1 : (byte) 0;
    }

    /* renamed from: a */
    public void m46141a(byte b) {
        for (byte[] bArr : this.f23772a) {
            Arrays.fill(bArr, b);
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder((this.f23773b * 2 * this.f23774c) + 2);
        for (int i = 0; i < this.f23774c; i++) {
            byte[] bArr = this.f23772a[i];
            for (int i2 = 0; i2 < this.f23773b; i2++) {
                byte b = bArr[i2];
                if (b == 0) {
                    sb.append(" 0");
                } else if (b != 1) {
                    sb.append(ConstantUtils.PLACEHOLDER_STR_TWO);
                } else {
                    sb.append(" 1");
                }
            }
            sb.append('\n');
        }
        return sb.toString();
    }
}
