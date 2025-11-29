package com.google.android.exoplayer2.e0;

import com.google.android.exoplayer2.e0.q.a;
import com.google.android.exoplayer2.extractor.ts.p;
import com.google.android.exoplayer2.util.n;
import tv.danmaku.ijk.media.player.i;

/* compiled from: MpegAudioHeader.java */
/* loaded from: classes.dex */
public final class k {
    public static final int h = 4096;
    private static final String[] i = {n.u, n.v, n.t};
    private static final int[] j = {44100, 48000, 32000};
    private static final int[] k = {32, 64, 96, 128, 160, p.u, 224, 256, 288, 320, 352, 384, 416, 448};
    private static final int[] l = {32, 48, 56, 64, 80, 96, 112, 128, i.X0, 160, 176, p.u, 224, 256};
    private static final int[] m = {32, 48, 56, 64, 80, 96, 112, 128, 160, p.u, 224, 256, 320, 384};
    private static final int[] n = {32, 40, 48, 56, 64, 80, 96, 112, 128, 160, p.u, 224, 256, 320};
    private static final int[] o = {8, 16, 24, 32, 40, 48, 56, 64, 80, 96, 112, 128, i.X0, 160};

    /* renamed from: a  reason: collision with root package name */
    public int f4636a;

    /* renamed from: b  reason: collision with root package name */
    public String f4637b;

    /* renamed from: c  reason: collision with root package name */
    public int f4638c;

    /* renamed from: d  reason: collision with root package name */
    public int f4639d;
    public int e;
    public int f;
    public int g;

    public static int a(int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        if ((i2 & (-2097152)) != -2097152 || (i3 = (i2 >>> 19) & 3) == 1 || (i4 = (i2 >>> 17) & 3) == 0 || (i5 = (i2 >>> 12) & 15) == 0 || i5 == 15 || (i6 = (i2 >>> 10) & 3) == 3) {
            return -1;
        }
        int i8 = j[i6];
        if (i3 == 2) {
            i8 /= 2;
        } else if (i3 == 0) {
            i8 /= 4;
        }
        int i9 = (i2 >>> 9) & 1;
        if (i4 == 3) {
            return ((((i3 == 3 ? k[i5 - 1] : l[i5 - 1]) * 12000) / i8) + i9) * 4;
        }
        if (i3 == 3) {
            i7 = i4 == 2 ? m[i5 - 1] : n[i5 - 1];
        } else {
            i7 = o[i5 - 1];
        }
        int i10 = 144000;
        if (i3 == 3) {
            return ((i7 * 144000) / i8) + i9;
        }
        if (i4 == 1) {
            i10 = a.p;
        }
        return ((i10 * i7) / i8) + i9;
    }

    public static boolean a(int i2, k kVar) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        if ((i2 & (-2097152)) != -2097152 || (i3 = (i2 >>> 19) & 3) == 1 || (i4 = (i2 >>> 17) & 3) == 0 || (i5 = (i2 >>> 12) & 15) == 0 || i5 == 15 || (i6 = (i2 >>> 10) & 3) == 3) {
            return false;
        }
        int i9 = j[i6];
        if (i3 == 2) {
            i9 /= 2;
        } else if (i3 == 0) {
            i9 /= 4;
        }
        int i10 = (i2 >>> 9) & 1;
        int i11 = 1152;
        if (i4 == 3) {
            i8 = i3 == 3 ? k[i5 - 1] : l[i5 - 1];
            i7 = (((i8 * 12000) / i9) + i10) * 4;
            i11 = 384;
        } else {
            int i12 = 144000;
            if (i3 == 3) {
                i8 = i4 == 2 ? m[i5 - 1] : n[i5 - 1];
                i7 = ((144000 * i8) / i9) + i10;
                i11 = 1152;
            } else {
                i8 = o[i5 - 1];
                if (i4 == 1) {
                    i11 = 576;
                }
                if (i4 == 1) {
                    i12 = a.p;
                }
                i7 = ((i12 * i8) / i9) + i10;
            }
        }
        kVar.a(i3, i[3 - i4], i7, i9, ((i2 >> 6) & 3) == 3 ? 1 : 2, i8 * 1000, i11);
        return true;
    }

    private void a(int i2, String str, int i3, int i4, int i5, int i6, int i7) {
        this.f4636a = i2;
        this.f4637b = str;
        this.f4638c = i3;
        this.f4639d = i4;
        this.e = i5;
        this.f = i6;
        this.g = i7;
    }
}
