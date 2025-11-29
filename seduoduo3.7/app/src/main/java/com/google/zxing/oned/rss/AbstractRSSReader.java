package com.google.zxing.oned.rss;

import com.google.zxing.oned.OneDReader;

/* loaded from: classes2.dex */
public abstract class AbstractRSSReader extends OneDReader {

    /* renamed from: a */
    public final int[] f28350a = new int[4];

    /* renamed from: b */
    public final int[] f28351b = new int[8];

    /* renamed from: c */
    public final float[] f28352c = new float[4];

    /* renamed from: d */
    public final float[] f28353d = new float[4];

    /* renamed from: e */
    public final int[] f28354e;

    /* renamed from: f */
    public final int[] f28355f;

    public AbstractRSSReader() {
        int[] iArr = this.f28351b;
        this.f28354e = new int[iArr.length / 2];
        this.f28355f = new int[iArr.length / 2];
    }
}
