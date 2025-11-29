package com.google.android.exoplayer2.extractor;

import com.google.android.exoplayer2.extractor.p200d.C6115a;
import com.google.android.exoplayer2.util.C6828n;
import com.tencent.ugc.TXRecordCommon;

/* renamed from: com.google.android.exoplayer2.extractor.k */
/* loaded from: classes4.dex */
public final class C6197k {

    /* renamed from: a */
    public static final int f18949a = 4096;

    /* renamed from: i */
    private static final String[] f18950i = {C6828n.f22592u, C6828n.f22593v, "audio/mpeg"};

    /* renamed from: j */
    private static final int[] f18951j = {TXRecordCommon.AUDIO_SAMPLERATE_44100, TXRecordCommon.AUDIO_SAMPLERATE_48000, TXRecordCommon.AUDIO_SAMPLERATE_32000};

    /* renamed from: k */
    private static final int[] f18952k = {32, 64, 96, 128, 160, 192, 224, 256, 288, 320, 352, 384, 416, 448};

    /* renamed from: l */
    private static final int[] f18953l = {32, 48, 56, 64, 80, 96, 112, 128, 144, 160, 176, 192, 224, 256};

    /* renamed from: m */
    private static final int[] f18954m = {32, 48, 56, 64, 80, 96, 112, 128, 160, 192, 224, 256, 320, 384};

    /* renamed from: n */
    private static final int[] f18955n = {32, 40, 48, 56, 64, 80, 96, 112, 128, 160, 192, 224, 256, 320};

    /* renamed from: o */
    private static final int[] f18956o = {8, 16, 24, 32, 40, 48, 56, 64, 80, 96, 112, 128, 144, 160};

    /* renamed from: b */
    public int f18957b;

    /* renamed from: c */
    public String f18958c;

    /* renamed from: d */
    public int f18959d;

    /* renamed from: e */
    public int f18960e;

    /* renamed from: f */
    public int f18961f;

    /* renamed from: g */
    public int f18962g;

    /* renamed from: h */
    public int f18963h;

    /* renamed from: a */
    public static int m50286a(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        if ((i & (-2097152)) != -2097152 || (i2 = (i >>> 19) & 3) == 1 || (i3 = (i >>> 17) & 3) == 0 || (i4 = (i >>> 12) & 15) == 0 || i4 == 15 || (i5 = (i >>> 10) & 3) == 3) {
            return -1;
        }
        int i7 = f18951j[i5];
        if (i2 == 2) {
            i7 /= 2;
        } else if (i2 == 0) {
            i7 /= 4;
        }
        int i8 = (i >>> 9) & 1;
        if (i3 == 3) {
            return ((((i2 == 3 ? f18952k[i4 - 1] : f18953l[i4 - 1]) * 12000) / i7) + i8) * 4;
        }
        if (i2 == 3) {
            i6 = i3 == 2 ? f18954m[i4 - 1] : f18955n[i4 - 1];
        } else {
            i6 = f18956o[i4 - 1];
        }
        int i9 = 144000;
        if (i2 == 3) {
            return ((i6 * 144000) / i7) + i8;
        }
        if (i3 == 1) {
            i9 = C6115a.f18326a;
        }
        return ((i9 * i6) / i7) + i8;
    }

    /* renamed from: a */
    public static boolean m50285a(int i, C6197k kVar) {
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
        int i9 = f18951j[i5];
        if (i2 == 2) {
            i9 /= 2;
        } else if (i2 == 0) {
            i9 /= 4;
        }
        int i10 = i9;
        int i11 = (i >>> 9) & 1;
        int i12 = 1152;
        if (i3 == 3) {
            i8 = i2 == 3 ? f18952k[i4 - 1] : f18953l[i4 - 1];
            i7 = (((i8 * 12000) / i10) + i11) * 4;
            i6 = 384;
        } else {
            int i13 = 144000;
            if (i2 == 3) {
                i8 = i3 == 2 ? f18954m[i4 - 1] : f18955n[i4 - 1];
                i7 = ((144000 * i8) / i10) + i11;
                i6 = 1152;
            } else {
                i8 = f18956o[i4 - 1];
                if (i3 == 1) {
                    i12 = 576;
                }
                if (i3 == 1) {
                    i13 = C6115a.f18326a;
                }
                i7 = ((i13 * i8) / i10) + i11;
                i6 = i12;
            }
        }
        kVar.m50284a(i2, f18950i[3 - i3], i7, i10, ((i >> 6) & 3) == 3 ? 1 : 2, i8 * 1000, i6);
        return true;
    }

    /* renamed from: a */
    private void m50284a(int i, String str, int i2, int i3, int i4, int i5, int i6) {
        this.f18957b = i;
        this.f18958c = str;
        this.f18959d = i2;
        this.f18960e = i3;
        this.f18961f = i4;
        this.f18962g = i5;
        this.f18963h = i6;
    }
}
