package p063c.p118i.p119a.p120a.p122c2;

import com.just.agentweb.DefaultWebClient;
import com.shuyu.gsyvideoplayer.video.base.GSYVideoView;
import java.nio.ByteBuffer;
import p063c.p118i.p119a.p120a.C2521v0;
import p063c.p118i.p119a.p120a.p126g2.C1836t;
import p063c.p118i.p119a.p120a.p165p2.C2435a0;
import p063c.p118i.p119a.p120a.p165p2.C2437b0;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: c.i.a.a.c2.m */
/* loaded from: classes.dex */
public final class C1711m {

    /* renamed from: a */
    private static final int[] f7503a = {2002, GSYVideoView.CHANGE_DELAY_TIME, 1920, 1601, 1600, DefaultWebClient.DERECT_OPEN_OTHER_PAGE, IjkMediaCodecInfo.RANK_MAX, 960, 800, 800, 480, 400, 400, IjkMediaMeta.FF_PROFILE_H264_INTRA};

    /* renamed from: c.i.a.a.c2.m$b */
    /* loaded from: classes.dex */
    public static final class C1713b {

        /* renamed from: a */
        public final int f7504a;

        /* renamed from: b */
        public final int f7505b;

        /* renamed from: c */
        public final int f7506c;

        /* renamed from: d */
        public final int f7507d;

        /* renamed from: e */
        public final int f7508e;

        private C1713b(int i, int i2, int i3, int i4, int i5) {
            this.f7504a = i;
            this.f7506c = i2;
            this.f7505b = i3;
            this.f7507d = i4;
            this.f7508e = i5;
        }
    }

    /* renamed from: a */
    public static void m20094a(int i, C2437b0 c2437b0) {
        c2437b0.m17613L(7);
        byte[] m17604d = c2437b0.m17604d();
        m17604d[0] = -84;
        m17604d[1] = 64;
        m17604d[2] = -1;
        m17604d[3] = -1;
        m17604d[4] = (byte) ((i >> 16) & 255);
        m17604d[5] = (byte) ((i >> 8) & 255);
        m17604d[6] = (byte) (i & 255);
    }

    /* renamed from: b */
    public static C2521v0 m20093b(C2437b0 c2437b0, String str, String str2, C1836t c1836t) {
        c2437b0.m17608Q(1);
        return new C2521v0.C2523b().m17024S(str).m17007e0("audio/ac4").m17035H(2).m17005f0(((c2437b0.m17621D() & 32) >> 5) == 1 ? 48000 : 44100).m17031L(c1836t).m17021V(str2).m17038E();
    }

    /* renamed from: c */
    public static int m20092c(ByteBuffer byteBuffer) {
        byte[] bArr = new byte[16];
        int position = byteBuffer.position();
        byteBuffer.get(bArr);
        byteBuffer.position(position);
        return m20091d(new C2435a0(bArr)).f7508e;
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
    public static C1713b m20091d(C2435a0 c2435a0) {
        int i;
        int i2;
        int m17636h = c2435a0.m17636h(16);
        int m17636h2 = c2435a0.m17636h(16);
        if (m17636h2 == 65535) {
            m17636h2 = c2435a0.m17636h(24);
            i = 7;
        } else {
            i = 4;
        }
        int i3 = m17636h2 + i;
        if (m17636h == 44097) {
            i3 += 2;
        }
        int i4 = i3;
        int m17636h3 = c2435a0.m17636h(2);
        if (m17636h3 == 3) {
            m17636h3 += m20089f(c2435a0, 2);
        }
        int i5 = m17636h3;
        int m17636h4 = c2435a0.m17636h(10);
        if (c2435a0.m17637g() && c2435a0.m17636h(3) > 0) {
            c2435a0.m17626r(2);
        }
        int i6 = c2435a0.m17637g() ? 48000 : 44100;
        int m17636h5 = c2435a0.m17636h(4);
        if (i6 == 44100 && m17636h5 == 13) {
            i2 = f7503a[m17636h5];
        } else {
            if (i6 == 48000) {
                int[] iArr = f7503a;
                if (m17636h5 < iArr.length) {
                    int i7 = iArr[m17636h5];
                    int i8 = m17636h4 % 5;
                    if (i8 != 1) {
                        if (i8 == 2) {
                            if (m17636h5 != 8) {
                            }
                            i7++;
                            i2 = i7;
                        } else if (i8 != 3) {
                            if (i8 == 4) {
                                if (m17636h5 != 3) {
                                    if (m17636h5 != 8) {
                                    }
                                }
                                i7++;
                            }
                            i2 = i7;
                        }
                    }
                    if (m17636h5 != 3) {
                    }
                    i7++;
                    i2 = i7;
                }
            }
            i2 = 0;
        }
        return new C1713b(i5, 2, i6, i4, i2);
    }

    /* renamed from: e */
    public static int m20090e(byte[] bArr, int i) {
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
    private static int m20089f(C2435a0 c2435a0, int i) {
        int i2 = 0;
        while (true) {
            int m17636h = i2 + c2435a0.m17636h(i);
            if (!c2435a0.m17637g()) {
                return m17636h;
            }
            i2 = (m17636h + 1) << i;
        }
    }
}
