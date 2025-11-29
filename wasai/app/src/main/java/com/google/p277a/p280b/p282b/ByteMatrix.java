package com.google.p277a.p280b.p282b;

import java.lang.reflect.Array;

/* renamed from: com.google.a.b.b.b */
/* loaded from: classes.dex */
public final class ByteMatrix {

    /* renamed from: a */
    private final byte[][] f15056a;

    /* renamed from: b */
    private final int f15057b;

    /* renamed from: c */
    private final int f15058c;

    public ByteMatrix(int i, int i2) {
        this.f15056a = (byte[][]) Array.newInstance(byte.class, i2, i);
        this.f15057b = i;
        this.f15058c = i2;
    }

    /* renamed from: a */
    public int m9775a() {
        return this.f15058c;
    }

    /* renamed from: b */
    public int m9770b() {
        return this.f15057b;
    }

    /* renamed from: a */
    public byte m9773a(int i, int i2) {
        return this.f15056a[i2][i];
    }

    /* renamed from: c */
    public byte[][] m9769c() {
        return this.f15056a;
    }

    /* renamed from: a */
    public void m9772a(int i, int i2, int i3) {
        this.f15056a[i2][i] = (byte) i3;
    }

    /* renamed from: a */
    public void m9771a(int i, int i2, boolean z) {
        this.f15056a[i2][i] = z ? (byte) 1 : (byte) 0;
    }

    /* renamed from: a */
    public void m9774a(byte b) {
        for (int i = 0; i < this.f15058c; i++) {
            for (int i2 = 0; i2 < this.f15057b; i2++) {
                this.f15056a[i][i2] = b;
            }
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder((this.f15057b * 2 * this.f15058c) + 2);
        for (int i = 0; i < this.f15058c; i++) {
            for (int i2 = 0; i2 < this.f15057b; i2++) {
                switch (this.f15056a[i][i2]) {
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
