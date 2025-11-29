package p063c.p120j.p121a.p122a.p124c2;

import com.just.agentweb.WebIndicator;
import com.p385uc.crashsdk.export.LogType;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: c.j.a.a.c2.d0 */
/* loaded from: classes.dex */
public final class C1714d0 {

    /* renamed from: a */
    private static final String[] f7429a = {"audio/mpeg-L1", "audio/mpeg-L2", "audio/mpeg"};

    /* renamed from: b */
    private static final int[] f7430b = {44100, 48000, LogType.UNEXP_KNOWN_REASON};

    /* renamed from: c */
    private static final int[] f7431c = {LogType.UNEXP_KNOWN_REASON, 64000, 96000, 128000, 160000, 192000, 224000, 256000, 288000, 320000, 352000, 384000, 416000, 448000};

    /* renamed from: d */
    private static final int[] f7432d = {LogType.UNEXP_KNOWN_REASON, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 144000, 160000, 176000, 192000, 224000, 256000};

    /* renamed from: e */
    private static final int[] f7433e = {LogType.UNEXP_KNOWN_REASON, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 160000, 192000, 224000, 256000, 320000, 384000};

    /* renamed from: f */
    private static final int[] f7434f = {LogType.UNEXP_KNOWN_REASON, 40000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 160000, 192000, 224000, 256000, 320000};

    /* renamed from: g */
    private static final int[] f7435g = {WebIndicator.MAX_UNIFORM_SPEED_DURATION, 16000, 24000, LogType.UNEXP_KNOWN_REASON, 40000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 144000, 160000};

    /* renamed from: c.j.a.a.c2.d0$a */
    /* loaded from: classes.dex */
    public static final class C1715a {

        /* renamed from: a */
        public int f7436a;

        /* renamed from: b */
        public String f7437b;

        /* renamed from: c */
        public int f7438c;

        /* renamed from: d */
        public int f7439d;

        /* renamed from: e */
        public int f7440e;

        /* renamed from: f */
        public int f7441f;

        /* renamed from: g */
        public int f7442g;

        /* JADX WARN: Removed duplicated region for block: B:23:0x0052  */
        /* JADX WARN: Removed duplicated region for block: B:29:0x00a8  */
        /* JADX WARN: Removed duplicated region for block: B:33:0x0070  */
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public boolean m21165a(int i) {
            int i2;
            int i3;
            int i4;
            int i5;
            int i6;
            int i7;
            if (!C1714d0.m21167l(i) || (i2 = (i >>> 19) & 3) == 1 || (i3 = (i >>> 17) & 3) == 0 || (i4 = (i >>> 12) & 15) == 0 || i4 == 15 || (i5 = (i >>> 10) & 3) == 3) {
                return false;
            }
            this.f7436a = i2;
            this.f7437b = C1714d0.f7429a[3 - i3];
            int i8 = C1714d0.f7430b[i5];
            this.f7439d = i8;
            int i9 = 2;
            if (i2 != 2) {
                if (i2 == 0) {
                    i6 = i8 / 4;
                }
                int i10 = (i >>> 9) & 1;
                this.f7442g = C1714d0.m21168k(i2, i3);
                if (i3 != 3) {
                    int i11 = i2 == 3 ? C1714d0.f7431c[i4 - 1] : C1714d0.f7432d[i4 - 1];
                    this.f7441f = i11;
                    i7 = (((i11 * 12) / this.f7439d) + i10) * 4;
                } else {
                    int i12 = IjkMediaMeta.FF_PROFILE_H264_HIGH_444;
                    if (i2 != 3) {
                        int i13 = C1714d0.f7435g[i4 - 1];
                        this.f7441f = i13;
                        if (i3 == 1) {
                            i12 = 72;
                        }
                        this.f7438c = ((i12 * i13) / this.f7439d) + i10;
                        if (((i >> 6) & 3) == 3) {
                            i9 = 1;
                        }
                        this.f7440e = i9;
                        return true;
                    }
                    int i14 = i3 == 2 ? C1714d0.f7433e[i4 - 1] : C1714d0.f7434f[i4 - 1];
                    this.f7441f = i14;
                    i7 = ((i14 * IjkMediaMeta.FF_PROFILE_H264_HIGH_444) / this.f7439d) + i10;
                }
                this.f7438c = i7;
                if (((i >> 6) & 3) == 3) {
                }
                this.f7440e = i9;
                return true;
            }
            i6 = i8 / 2;
            this.f7439d = i6;
            int i102 = (i >>> 9) & 1;
            this.f7442g = C1714d0.m21168k(i2, i3);
            if (i3 != 3) {
            }
            this.f7438c = i7;
            if (((i >> 6) & 3) == 3) {
            }
            this.f7440e = i9;
            return true;
        }
    }

    /* renamed from: j */
    public static int m21169j(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        if (!m21167l(i) || (i2 = (i >>> 19) & 3) == 1 || (i3 = (i >>> 17) & 3) == 0 || (i4 = (i >>> 12) & 15) == 0 || i4 == 15 || (i5 = (i >>> 10) & 3) == 3) {
            return -1;
        }
        int i6 = f7430b[i5];
        if (i2 == 2) {
            i6 /= 2;
        } else if (i2 == 0) {
            i6 /= 4;
        }
        int i7 = (i >>> 9) & 1;
        if (i3 == 3) {
            return ((((i2 == 3 ? f7431c[i4 - 1] : f7432d[i4 - 1]) * 12) / i6) + i7) * 4;
        }
        int i8 = i2 == 3 ? i3 == 2 ? f7433e[i4 - 1] : f7434f[i4 - 1] : f7435g[i4 - 1];
        int i9 = IjkMediaMeta.FF_PROFILE_H264_HIGH_444;
        if (i2 == 3) {
            return ((i8 * IjkMediaMeta.FF_PROFILE_H264_HIGH_444) / i6) + i7;
        }
        if (i3 == 1) {
            i9 = 72;
        }
        return ((i9 * i8) / i6) + i7;
    }

    /* renamed from: k */
    public static int m21168k(int i, int i2) {
        if (i2 == 1) {
            return i == 3 ? 1152 : 576;
        } else if (i2 == 2) {
            return 1152;
        } else {
            if (i2 != 3) {
                throw new IllegalArgumentException();
            }
            return 384;
        }
    }

    /* renamed from: l */
    public static boolean m21167l(int i) {
        return (i & (-2097152)) == -2097152;
    }

    /* renamed from: m */
    public static int m21166m(int i) {
        int i2;
        int i3;
        if (!m21167l(i) || (i2 = (i >>> 19) & 3) == 1 || (i3 = (i >>> 17) & 3) == 0) {
            return -1;
        }
        int i4 = (i >>> 12) & 15;
        int i5 = (i >>> 10) & 3;
        if (i4 != 0 && i4 != 15 && i5 != 3) {
            return m21168k(i2, i3);
        }
        return -1;
    }
}
