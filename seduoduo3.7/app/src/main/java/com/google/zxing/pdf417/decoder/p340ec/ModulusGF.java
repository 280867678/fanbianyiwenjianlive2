package com.google.zxing.pdf417.decoder.p340ec;

/* renamed from: com.google.zxing.pdf417.decoder.ec.ModulusGF */
/* loaded from: classes2.dex */
public final class ModulusGF {

    /* renamed from: a */
    public static final ModulusGF f28418a = new ModulusGF(929, 3);

    /* renamed from: b */
    public final int[] f28419b;

    /* renamed from: c */
    public final int[] f28420c;

    /* renamed from: d */
    public final ModulusPoly f28421d;

    /* renamed from: e */
    public final ModulusPoly f28422e;

    /* renamed from: f */
    public final int f28423f;

    public ModulusGF(int i, int i2) {
        this.f28423f = i;
        this.f28419b = new int[i];
        this.f28420c = new int[i];
        int i3 = 1;
        for (int i4 = 0; i4 < i; i4++) {
            this.f28419b[i4] = i3;
            i3 = (i3 * i2) % i;
        }
        for (int i5 = 0; i5 < i - 1; i5++) {
            this.f28420c[this.f28419b[i5]] = i5;
        }
        this.f28421d = new ModulusPoly(this, new int[]{0});
        this.f28422e = new ModulusPoly(this, new int[]{1});
    }
}
