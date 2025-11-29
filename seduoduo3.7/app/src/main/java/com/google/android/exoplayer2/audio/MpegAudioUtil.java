package com.google.android.exoplayer2.audio;

import androidx.annotation.Nullable;

/* loaded from: classes.dex */
public final class MpegAudioUtil {

    /* renamed from: a */
    public static final String[] f14745a = {"audio/mpeg-L1", "audio/mpeg-L2", "audio/mpeg"};

    /* renamed from: b */
    public static final int[] f14746b = {44100, 48000, 32000};

    /* renamed from: c */
    public static final int[] f14747c = {32000, 64000, 96000, 128000, 160000, 192000, 224000, 256000, 288000, 320000, 352000, 384000, 416000, 448000};

    /* renamed from: d */
    public static final int[] f14748d = {32000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 144000, 160000, 176000, 192000, 224000, 256000};

    /* renamed from: e */
    public static final int[] f14749e = {32000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 160000, 192000, 224000, 256000, 320000, 384000};

    /* renamed from: f */
    public static final int[] f14750f = {32000, 40000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 160000, 192000, 224000, 256000, 320000};

    /* renamed from: g */
    public static final int[] f14751g = {8000, 16000, 24000, 32000, 40000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 144000, 160000};

    /* loaded from: classes.dex */
    public static final class Header {

        /* renamed from: a */
        public int f14752a;
        @Nullable

        /* renamed from: b */
        public String f14753b;

        /* renamed from: c */
        public int f14754c;

        /* renamed from: d */
        public int f14755d;

        /* renamed from: e */
        public int f14756e;

        /* renamed from: f */
        public int f14757f;

        /* renamed from: g */
        public int f14758g;

        /* renamed from: a */
        public boolean m29669a(int i) {
            int i2;
            int i3;
            int i4;
            int i5;
            if (!MpegAudioUtil.m29675c(i) || (i2 = (i >>> 19) & 3) == 1 || (i3 = (i >>> 17) & 3) == 0 || (i4 = (i >>> 12) & 15) == 0 || i4 == 15 || (i5 = (i >>> 10) & 3) == 3) {
                return false;
            }
            this.f14752a = i2;
            this.f14753b = MpegAudioUtil.f14745a[3 - i3];
            this.f14755d = MpegAudioUtil.f14746b[i5];
            int i6 = 2;
            if (i2 == 2) {
                this.f14755d /= 2;
            } else if (i2 == 0) {
                this.f14755d /= 4;
            }
            int i7 = (i >>> 9) & 1;
            this.f14758g = MpegAudioUtil.m29677b(i2, i3);
            if (i3 == 3) {
                this.f14757f = i2 == 3 ? MpegAudioUtil.f14747c[i4 - 1] : MpegAudioUtil.f14748d[i4 - 1];
                this.f14754c = (((this.f14757f * 12) / this.f14755d) + i7) * 4;
            } else {
                int i8 = 144;
                if (i2 == 3) {
                    this.f14757f = i3 == 2 ? MpegAudioUtil.f14749e[i4 - 1] : MpegAudioUtil.f14750f[i4 - 1];
                    this.f14754c = ((this.f14757f * 144) / this.f14755d) + i7;
                } else {
                    this.f14757f = MpegAudioUtil.f14751g[i4 - 1];
                    if (i3 == 1) {
                        i8 = 72;
                    }
                    this.f14754c = ((i8 * this.f14757f) / this.f14755d) + i7;
                }
            }
            if (((i >> 6) & 3) == 3) {
                i6 = 1;
            }
            this.f14756e = i6;
            return true;
        }
    }

    /* renamed from: c */
    public static boolean m29675c(int i) {
        return (i & (-2097152)) == -2097152;
    }

    /* renamed from: b */
    public static int m29678b(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        if (!m29675c(i) || (i2 = (i >>> 19) & 3) == 1 || (i3 = (i >>> 17) & 3) == 0 || (i4 = (i >>> 12) & 15) == 0 || i4 == 15 || (i5 = (i >>> 10) & 3) == 3) {
            return -1;
        }
        int i7 = f14746b[i5];
        if (i2 == 2) {
            i7 /= 2;
        } else if (i2 == 0) {
            i7 /= 4;
        }
        int i8 = (i >>> 9) & 1;
        if (i3 == 3) {
            return ((((i2 == 3 ? f14747c[i4 - 1] : f14748d[i4 - 1]) * 12) / i7) + i8) * 4;
        }
        if (i2 == 3) {
            i6 = i3 == 2 ? f14749e[i4 - 1] : f14750f[i4 - 1];
        } else {
            i6 = f14751g[i4 - 1];
        }
        int i9 = 144;
        if (i2 == 3) {
            return ((i6 * 144) / i7) + i8;
        }
        if (i3 == 1) {
            i9 = 72;
        }
        return ((i9 * i6) / i7) + i8;
    }

    /* renamed from: d */
    public static int m29673d(int i) {
        int i2;
        int i3;
        if (!m29675c(i) || (i2 = (i >>> 19) & 3) == 1 || (i3 = (i >>> 17) & 3) == 0) {
            return -1;
        }
        int i4 = (i >>> 12) & 15;
        int i5 = (i >>> 10) & 3;
        if (i4 == 0 || i4 == 15 || i5 == 3) {
            return -1;
        }
        return m29677b(i2, i3);
    }

    /* renamed from: b */
    public static int m29677b(int i, int i2) {
        if (i2 == 1) {
            return i == 3 ? 1152 : 576;
        }
        if (i2 == 2) {
            return 1152;
        }
        if (i2 == 3) {
            return 384;
        }
        throw new IllegalArgumentException();
    }
}
