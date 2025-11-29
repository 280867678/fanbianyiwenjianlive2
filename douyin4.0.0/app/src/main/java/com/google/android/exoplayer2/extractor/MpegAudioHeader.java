package com.google.android.exoplayer2.extractor;

import com.google.android.exoplayer2.extractor.p185b.DefaultOggSeeker;
import com.google.android.exoplayer2.extractor.p188ts.PsExtractor;
import com.google.android.exoplayer2.util.MimeTypes;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: com.google.android.exoplayer2.extractor.k */
/* loaded from: classes.dex */
public final class MpegAudioHeader {

    /* renamed from: a */
    public static final int f16112a = 4096;

    /* renamed from: i */
    private static final String[] f16113i = {MimeTypes.f20473u, MimeTypes.f20474v, MimeTypes.f20472t};

    /* renamed from: j */
    private static final int[] f16114j = {44100, 48000, 32000};

    /* renamed from: k */
    private static final int[] f16115k = {32, 64, 96, 128, 160, PsExtractor.f17126f, 224, 256, 288, 320, 352, 384, 416, 448};

    /* renamed from: l */
    private static final int[] f16116l = {32, 48, 56, 64, 80, 96, 112, 128, IjkMediaMeta.f37956aP, 160, 176, PsExtractor.f17126f, 224, 256};

    /* renamed from: m */
    private static final int[] f16117m = {32, 48, 56, 64, 80, 96, 112, 128, 160, PsExtractor.f17126f, 224, 256, 320, 384};

    /* renamed from: n */
    private static final int[] f16118n = {32, 40, 48, 56, 64, 80, 96, 112, 128, 160, PsExtractor.f17126f, 224, 256, 320};

    /* renamed from: o */
    private static final int[] f16119o = {8, 16, 24, 32, 40, 48, 56, 64, 80, 96, 112, 128, IjkMediaMeta.f37956aP, 160};

    /* renamed from: b */
    public int f16120b;

    /* renamed from: c */
    public String f16121c;

    /* renamed from: d */
    public int f16122d;

    /* renamed from: e */
    public int f16123e;

    /* renamed from: f */
    public int f16124f;

    /* renamed from: g */
    public int f16125g;

    /* renamed from: h */
    public int f16126h;

    /* renamed from: a */
    public static int m25684a(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        if ((i & (-2097152)) != -2097152 || (i2 = (i >>> 19) & 3) == 1 || (i3 = (i >>> 17) & 3) == 0 || (i4 = (i >>> 12) & 15) == 0 || i4 == 15 || (i5 = (i >>> 10) & 3) == 3) {
            return -1;
        }
        int i7 = f16114j[i5];
        if (i2 == 2) {
            i7 /= 2;
        } else if (i2 == 0) {
            i7 /= 4;
        }
        int i8 = (i >>> 9) & 1;
        if (i3 == 3) {
            return ((((i2 == 3 ? f16115k[i4 - 1] : f16116l[i4 - 1]) * 12000) / i7) + i8) * 4;
        }
        if (i2 == 3) {
            i6 = i3 == 2 ? f16117m[i4 - 1] : f16118n[i4 - 1];
        } else {
            i6 = f16119o[i4 - 1];
        }
        int i9 = 144000;
        if (i2 == 3) {
            return ((i6 * 144000) / i7) + i8;
        }
        if (i3 == 1) {
            i9 = DefaultOggSeeker.f15880a;
        }
        return ((i9 * i6) / i7) + i8;
    }

    /* renamed from: a */
    public static boolean m25683a(int i, MpegAudioHeader kVar) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        if ((i & (-2097152)) != -2097152 || (i2 = (i >>> 19) & 3) == 1 || (i3 = (i >>> 17) & 3) == 0 || (i4 = (i >>> 12) & 15) == 0 || i4 == 15 || (i5 = (i >>> 10) & 3) == 3) {
            return false;
        }
        int i9 = f16114j[i5];
        if (i2 == 2) {
            i6 = i9 / 2;
        } else {
            i6 = i2 == 0 ? i9 / 4 : i9;
        }
        int i10 = (i >>> 9) & 1;
        int i11 = 1152;
        if (i3 == 3) {
            i8 = i2 == 3 ? f16115k[i4 - 1] : f16116l[i4 - 1];
            i7 = (((i8 * 12000) / i6) + i10) * 4;
            i11 = 384;
        } else {
            int i12 = 144000;
            if (i2 == 3) {
                i8 = i3 == 2 ? f16117m[i4 - 1] : f16118n[i4 - 1];
                i7 = ((144000 * i8) / i6) + i10;
                i11 = 1152;
            } else {
                i8 = f16119o[i4 - 1];
                if (i3 == 1) {
                    i11 = 576;
                }
                if (i3 == 1) {
                    i12 = DefaultOggSeeker.f15880a;
                }
                i7 = ((i12 * i8) / i6) + i10;
            }
        }
        kVar.m25682a(i2, f16113i[3 - i3], i7, i6, ((i >> 6) & 3) == 3 ? 1 : 2, i8 * 1000, i11);
        return true;
    }

    /* renamed from: a */
    private void m25682a(int i, String str, int i2, int i3, int i4, int i5, int i6) {
        this.f16120b = i;
        this.f16121c = str;
        this.f16122d = i2;
        this.f16123e = i3;
        this.f16124f = i4;
        this.f16125g = i5;
        this.f16126h = i6;
    }
}
