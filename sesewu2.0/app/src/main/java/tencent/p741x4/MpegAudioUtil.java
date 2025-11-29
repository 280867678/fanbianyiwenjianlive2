package tencent.p741x4;

import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: tencent.x4.d0 */
/* loaded from: classes.dex */
public final class MpegAudioUtil {

    /* renamed from: a */
    public static final String[] f24930a = {"audio/mpeg-L1", "audio/mpeg-L2", "audio/mpeg"};

    /* renamed from: b */
    public static final int[] f24931b = {44100, 48000, 32000};

    /* renamed from: c */
    public static final int[] f24932c = {32000, 64000, 96000, 128000, 160000, 192000, 224000, 256000, 288000, 320000, 352000, 384000, 416000, 448000};

    /* renamed from: d */
    public static final int[] f24933d = {32000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 144000, 160000, 176000, 192000, 224000, 256000};

    /* renamed from: e */
    public static final int[] f24934e = {32000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 160000, 192000, 224000, 256000, 320000, 384000};

    /* renamed from: f */
    public static final int[] f24935f = {32000, 40000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 160000, 192000, 224000, 256000, 320000};

    /* renamed from: g */
    public static final int[] f24936g = {8000, 16000, 24000, 32000, 40000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 144000, 160000};

    /* compiled from: MpegAudioUtil.java */
    /* renamed from: tencent.x4.d0$a */
    /* loaded from: classes.dex */
    public static final class C6689a {

        /* renamed from: a */
        public int f24937a;

        /* renamed from: b */
        public String f24938b;

        /* renamed from: c */
        public int f24939c;

        /* renamed from: d */
        public int f24940d;

        /* renamed from: e */
        public int f24941e;

        /* renamed from: f */
        public int f24942f;

        /* renamed from: g */
        public int f24943g;

        /* renamed from: a */
        public boolean m1448a(int i) {
            int i2;
            int i3;
            int i4;
            int i5;
            if (!MpegAudioUtil.m1450c(i) || (i2 = (i >>> 19) & 3) == 1 || (i3 = (i >>> 17) & 3) == 0 || (i4 = (i >>> 12) & 15) == 0 || i4 == 15 || (i5 = (i >>> 10) & 3) == 3) {
                return false;
            }
            this.f24937a = i2;
            this.f24938b = MpegAudioUtil.f24930a[3 - i3];
            int i6 = MpegAudioUtil.f24931b[i5];
            this.f24940d = i6;
            int i7 = 2;
            if (i2 == 2) {
                this.f24940d = i6 / 2;
            } else if (i2 == 0) {
                this.f24940d = i6 / 4;
            }
            int i8 = (i >>> 9) & 1;
            this.f24943g = MpegAudioUtil.m1451b(i2, i3);
            if (i3 == 3) {
                int i9 = i2 == 3 ? MpegAudioUtil.f24932c[i4 - 1] : MpegAudioUtil.f24933d[i4 - 1];
                this.f24942f = i9;
                this.f24939c = (((i9 * 12) / this.f24940d) + i8) * 4;
            } else {
                int i10 = IjkMediaMeta.FF_PROFILE_H264_HIGH_444;
                if (i2 == 3) {
                    int i11 = i3 == 2 ? MpegAudioUtil.f24934e[i4 - 1] : MpegAudioUtil.f24935f[i4 - 1];
                    this.f24942f = i11;
                    this.f24939c = ((i11 * IjkMediaMeta.FF_PROFILE_H264_HIGH_444) / this.f24940d) + i8;
                } else {
                    int i12 = MpegAudioUtil.f24936g[i4 - 1];
                    this.f24942f = i12;
                    if (i3 == 1) {
                        i10 = 72;
                    }
                    this.f24939c = ((i10 * i12) / this.f24940d) + i8;
                }
            }
            if (((i >> 6) & 3) == 3) {
                i7 = 1;
            }
            this.f24941e = i7;
            return true;
        }
    }

    /* renamed from: a */
    public static int m1452a(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        if (!m1450c(i) || (i2 = (i >>> 19) & 3) == 1 || (i3 = (i >>> 17) & 3) == 0 || (i4 = (i >>> 12) & 15) == 0 || i4 == 15 || (i5 = (i >>> 10) & 3) == 3) {
            return -1;
        }
        int i7 = f24931b[i5];
        if (i2 == 2) {
            i7 /= 2;
        } else if (i2 == 0) {
            i7 /= 4;
        }
        int i8 = (i >>> 9) & 1;
        if (i3 == 3) {
            return ((((i2 == 3 ? f24932c[i4 - 1] : f24933d[i4 - 1]) * 12) / i7) + i8) * 4;
        }
        if (i2 == 3) {
            i6 = i3 == 2 ? f24934e[i4 - 1] : f24935f[i4 - 1];
        } else {
            i6 = f24936g[i4 - 1];
        }
        int i9 = IjkMediaMeta.FF_PROFILE_H264_HIGH_444;
        if (i2 == 3) {
            return ((i6 * IjkMediaMeta.FF_PROFILE_H264_HIGH_444) / i7) + i8;
        }
        if (i3 == 1) {
            i9 = 72;
        }
        return ((i9 * i6) / i7) + i8;
    }

    /* renamed from: b */
    public static int m1451b(int i, int i2) {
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

    /* renamed from: c */
    public static boolean m1450c(int i) {
        return (i & (-2097152)) == -2097152;
    }

    /* renamed from: d */
    public static int m1449d(int i) {
        int i2;
        int i3;
        if (!m1450c(i) || (i2 = (i >>> 19) & 3) == 1 || (i3 = (i >>> 17) & 3) == 0) {
            return -1;
        }
        int i4 = (i >>> 12) & 15;
        int i5 = (i >>> 10) & 3;
        if (i4 == 0 || i4 == 15 || i5 == 3) {
            return -1;
        }
        return m1451b(i2, i3);
    }
}
