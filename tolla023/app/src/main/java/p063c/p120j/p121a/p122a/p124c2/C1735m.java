package p063c.p120j.p121a.p122a.p124c2;

import com.just.agentweb.DefaultWebClient;
import com.shuyu.gsyvideoplayer.video.base.GSYVideoView;
import java.nio.ByteBuffer;
import p063c.p120j.p121a.p122a.C2545v0;
import p063c.p120j.p121a.p122a.p128g2.C1860t;
import p063c.p120j.p121a.p122a.p167p2.C2459a0;
import p063c.p120j.p121a.p122a.p167p2.C2461b0;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: c.j.a.a.c2.m */
/* loaded from: classes.dex */
public final class C1735m {

    /* renamed from: a */
    private static final int[] f7531a = {2002, GSYVideoView.CHANGE_DELAY_TIME, 1920, 1601, 1600, DefaultWebClient.DERECT_OPEN_OTHER_PAGE, IjkMediaCodecInfo.RANK_MAX, 960, 800, 800, 480, 400, 400, IjkMediaMeta.FF_PROFILE_H264_INTRA};

    /* renamed from: c.j.a.a.c2.m$b */
    /* loaded from: classes.dex */
    public static final class C1737b {

        /* renamed from: a */
        public final int f7532a;

        /* renamed from: b */
        public final int f7533b;

        /* renamed from: c */
        public final int f7534c;

        /* renamed from: d */
        public final int f7535d;

        /* renamed from: e */
        public final int f7536e;

        private C1737b(int i, int i2, int i3, int i4, int i5) {
            this.f7532a = i;
            this.f7534c = i2;
            this.f7533b = i3;
            this.f7535d = i4;
            this.f7536e = i5;
        }
    }

    /* renamed from: a */
    public static void m21101a(int i, C2461b0 c2461b0) {
        c2461b0.m18620L(7);
        byte[] m18611d = c2461b0.m18611d();
        m18611d[0] = -84;
        m18611d[1] = 64;
        m18611d[2] = -1;
        m18611d[3] = -1;
        m18611d[4] = (byte) ((i >> 16) & 255);
        m18611d[5] = (byte) ((i >> 8) & 255);
        m18611d[6] = (byte) (i & 255);
    }

    /* renamed from: b */
    public static C2545v0 m21100b(C2461b0 c2461b0, String str, String str2, C1860t c1860t) {
        c2461b0.m18615Q(1);
        return new C2545v0.C2547b().m18031S(str).m18014e0("audio/ac4").m18042H(2).m18012f0(((c2461b0.m18628D() & 32) >> 5) == 1 ? 48000 : 44100).m18038L(c1860t).m18028V(str2).m18045E();
    }

    /* renamed from: c */
    public static int m21099c(ByteBuffer byteBuffer) {
        byte[] bArr = new byte[16];
        int position = byteBuffer.position();
        byteBuffer.get(bArr);
        byteBuffer.position(position);
        return m21098d(new C2459a0(bArr)).f7536e;
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x0086, code lost:
        if (r10 != 11) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x008b, code lost:
        if (r10 != 11) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0090, code lost:
        if (r10 != 8) goto L39;
     */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C1737b m21098d(C2459a0 c2459a0) {
        int i;
        int i2;
        int m18643h = c2459a0.m18643h(16);
        int m18643h2 = c2459a0.m18643h(16);
        if (m18643h2 == 65535) {
            m18643h2 = c2459a0.m18643h(24);
            i = 7;
        } else {
            i = 4;
        }
        int i3 = m18643h2 + i;
        if (m18643h == 44097) {
            i3 += 2;
        }
        int i4 = i3;
        int m18643h3 = c2459a0.m18643h(2);
        if (m18643h3 == 3) {
            m18643h3 += m21096f(c2459a0, 2);
        }
        int i5 = m18643h3;
        int m18643h4 = c2459a0.m18643h(10);
        if (c2459a0.m18644g() && c2459a0.m18643h(3) > 0) {
            c2459a0.m18633r(2);
        }
        int i6 = c2459a0.m18644g() ? 48000 : 44100;
        int m18643h5 = c2459a0.m18643h(4);
        if (i6 == 44100 && m18643h5 == 13) {
            i2 = f7531a[m18643h5];
        } else {
            if (i6 == 48000) {
                int[] iArr = f7531a;
                if (m18643h5 < iArr.length) {
                    int i7 = iArr[m18643h5];
                    int i8 = m18643h4 % 5;
                    if (i8 != 1) {
                        if (i8 == 2) {
                            if (m18643h5 != 8) {
                            }
                            i7++;
                            i2 = i7;
                        } else if (i8 != 3) {
                            if (i8 == 4) {
                                if (m18643h5 != 3) {
                                    if (m18643h5 != 8) {
                                    }
                                }
                                i7++;
                            }
                            i2 = i7;
                        }
                    }
                    if (m18643h5 != 3) {
                    }
                    i7++;
                    i2 = i7;
                }
            }
            i2 = 0;
        }
        return new C1737b(i5, 2, i6, i4, i2);
    }

    /* renamed from: e */
    public static int m21097e(byte[] bArr, int i) {
        int i2 = 7;
        if (bArr.length < 7) {
            return -1;
        }
        int i3 = ((bArr[2] & 255) << 8) | (bArr[3] & 255);
        if (i3 == 65535) {
            i3 = ((bArr[4] & 255) << 16) | ((bArr[5] & 255) << 8) | (bArr[6] & 255);
        } else {
            i2 = 4;
        }
        if (i == 44097) {
            i2 += 2;
        }
        return i3 + i2;
    }

    /* renamed from: f */
    private static int m21096f(C2459a0 c2459a0, int i) {
        int i2 = 0;
        while (true) {
            int m18643h = i2 + c2459a0.m18643h(i);
            if (!c2459a0.m18644g()) {
                return m18643h;
            }
            i2 = (m18643h + 1) << i;
        }
    }
}
