package com.google.android.exoplayer2.extractor;

import com.google.android.exoplayer2.extractor.p165b.DefaultOggSeeker;
import com.google.android.exoplayer2.extractor.p168ts.PsExtractor;
import com.google.android.exoplayer2.util.MimeTypes;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: com.google.android.exoplayer2.extractor.k */
/* loaded from: classes.dex */
public final class MpegAudioHeader {

    /* renamed from: a */
    public static final int f14086a = 4096;

    /* renamed from: i */
    private static final String[] f14087i = {MimeTypes.f18447u, MimeTypes.f18448v, MimeTypes.f18446t};

    /* renamed from: j */
    private static final int[] f14088j = {44100, 48000, 32000};

    /* renamed from: k */
    private static final int[] f14089k = {32, 64, 96, 128, 160, PsExtractor.f15100f, 224, 256, 288, 320, 352, 384, 416, 448};

    /* renamed from: l */
    private static final int[] f14090l = {32, 48, 56, 64, 80, 96, 112, 128, IjkMediaMeta.f34438aP, 160, 176, PsExtractor.f15100f, 224, 256};

    /* renamed from: m */
    private static final int[] f14091m = {32, 48, 56, 64, 80, 96, 112, 128, 160, PsExtractor.f15100f, 224, 256, 320, 384};

    /* renamed from: n */
    private static final int[] f14092n = {32, 40, 48, 56, 64, 80, 96, 112, 128, 160, PsExtractor.f15100f, 224, 256, 320};

    /* renamed from: o */
    private static final int[] f14093o = {8, 16, 24, 32, 40, 48, 56, 64, 80, 96, 112, 128, IjkMediaMeta.f34438aP, 160};

    /* renamed from: b */
    public int f14094b;

    /* renamed from: c */
    public String f14095c;

    /* renamed from: d */
    public int f14096d;

    /* renamed from: e */
    public int f14097e;

    /* renamed from: f */
    public int f14098f;

    /* renamed from: g */
    public int f14099g;

    /* renamed from: h */
    public int f14100h;

    /* renamed from: a */
    public static int m23099a(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        if ((i & (-2097152)) != -2097152 || (i2 = (i >>> 19) & 3) == 1 || (i3 = (i >>> 17) & 3) == 0 || (i4 = (i >>> 12) & 15) == 0 || i4 == 15 || (i5 = (i >>> 10) & 3) == 3) {
            return -1;
        }
        int i7 = f14088j[i5];
        if (i2 == 2) {
            i7 /= 2;
        } else if (i2 == 0) {
            i7 /= 4;
        }
        int i8 = (i >>> 9) & 1;
        if (i3 == 3) {
            return ((((i2 == 3 ? f14089k[i4 - 1] : f14090l[i4 - 1]) * 12000) / i7) + i8) * 4;
        }
        if (i2 == 3) {
            i6 = i3 == 2 ? f14091m[i4 - 1] : f14092n[i4 - 1];
        } else {
            i6 = f14093o[i4 - 1];
        }
        int i9 = 144000;
        if (i2 == 3) {
            return ((i6 * 144000) / i7) + i8;
        }
        if (i3 == 1) {
            i9 = DefaultOggSeeker.f13854a;
        }
        return ((i9 * i6) / i7) + i8;
    }

    /* renamed from: a */
    public static boolean m23098a(int i, MpegAudioHeader kVar) {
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
        int i9 = f14088j[i5];
        if (i2 == 2) {
            i6 = i9 / 2;
        } else {
            i6 = i2 == 0 ? i9 / 4 : i9;
        }
        int i10 = (i >>> 9) & 1;
        int i11 = 1152;
        if (i3 == 3) {
            i8 = i2 == 3 ? f14089k[i4 - 1] : f14090l[i4 - 1];
            i7 = (((i8 * 12000) / i6) + i10) * 4;
            i11 = 384;
        } else {
            int i12 = 144000;
            if (i2 == 3) {
                i8 = i3 == 2 ? f14091m[i4 - 1] : f14092n[i4 - 1];
                i7 = ((144000 * i8) / i6) + i10;
                i11 = 1152;
            } else {
                i8 = f14093o[i4 - 1];
                if (i3 == 1) {
                    i11 = 576;
                }
                if (i3 == 1) {
                    i12 = DefaultOggSeeker.f13854a;
                }
                i7 = ((i12 * i8) / i6) + i10;
            }
        }
        kVar.m23097a(i2, f14087i[3 - i3], i7, i6, ((i >> 6) & 3) == 3 ? 1 : 2, i8 * 1000, i11);
        return true;
    }

    /* renamed from: a */
    private void m23097a(int i, String str, int i2, int i3, int i4, int i5, int i6) {
        this.f14094b = i;
        this.f14095c = str;
        this.f14096d = i2;
        this.f14097e = i3;
        this.f14098f = i4;
        this.f14099g = i5;
        this.f14100h = i6;
    }
}
