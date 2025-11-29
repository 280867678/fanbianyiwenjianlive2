package p063c.p118i.p119a.p120a.p122c2;

import com.just.agentweb.DefaultWebClient;
import com.shuyu.gsyvideoplayer.video.base.GSYVideoView;
import java.nio.ByteBuffer;
import p063c.p118i.p119a.p120a.C2503v0;
import p063c.p118i.p119a.p120a.p126g2.C1818t;
import p063c.p118i.p119a.p120a.p165p2.C2417a0;
import p063c.p118i.p119a.p120a.p165p2.C2419b0;
import p485tv.danmaku.ijk.media.player.IjkMediaCodecInfo;
import p485tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: c.i.a.a.c2.m */
/* loaded from: classes.dex */
public final class C1693m {

    /* renamed from: a */
    private static final int[] f7497a = {2002, GSYVideoView.CHANGE_DELAY_TIME, 1920, 1601, 1600, DefaultWebClient.DERECT_OPEN_OTHER_PAGE, IjkMediaCodecInfo.RANK_MAX, 960, 800, 800, 480, 400, 400, IjkMediaMeta.FF_PROFILE_H264_INTRA};

    /* renamed from: c.i.a.a.c2.m$b */
    /* loaded from: classes.dex */
    public static final class C1695b {

        /* renamed from: a */
        public final int f7498a;

        /* renamed from: b */
        public final int f7499b;

        /* renamed from: c */
        public final int f7500c;

        /* renamed from: d */
        public final int f7501d;

        /* renamed from: e */
        public final int f7502e;

        private C1695b(int i, int i2, int i3, int i4, int i5) {
            this.f7498a = i;
            this.f7500c = i2;
            this.f7499b = i3;
            this.f7501d = i4;
            this.f7502e = i5;
        }
    }

    /* renamed from: a */
    public static void m8140a(int i, C2419b0 c2419b0) {
        c2419b0.mo8861L(7);
        byte[] mo8870d = c2419b0.mo8870d();
        mo8870d[0] = -84;
        mo8870d[1] = 64;
        mo8870d[2] = -1;
        mo8870d[3] = -1;
        mo8870d[4] = (byte) ((i >> 16) & 255);
        mo8870d[5] = (byte) ((i >> 8) & 255);
        mo8870d[6] = (byte) (i & 255);
    }

    /* renamed from: b */
    public static C2503v0 m8141b(C2419b0 c2419b0, String str, String str2, C1818t c1818t) {
        c2419b0.mo8866Q(1);
        return new C2503v0.C2505b().mo9064S(str).mo9076e0("audio/ac4").mo9053H(2).mo9077f0(((c2419b0.mo8853D() & 32) >> 5) == 1 ? 48000 : 44100).mo9057L(c1818t).mo9067V(str2).mo9050E();
    }

    /* renamed from: c */
    public static int m8142c(ByteBuffer byteBuffer) {
        byte[] bArr = new byte[16];
        int position = byteBuffer.position();
        byteBuffer.get(bArr);
        byteBuffer.position(position);
        return m8143d(new C2417a0(bArr)).f7502e;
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
    public static C1695b m8143d(C2417a0 c2417a0) {
        int i;
        int i2;
        int mo8837h = c2417a0.mo8837h(16);
        int mo8837h2 = c2417a0.mo8837h(16);
        if (mo8837h2 == 65535) {
            mo8837h2 = c2417a0.mo8837h(24);
            i = 7;
        } else {
            i = 4;
        }
        int i3 = mo8837h2 + i;
        if (mo8837h == 44097) {
            i3 += 2;
        }
        int i4 = i3;
        int mo8837h3 = c2417a0.mo8837h(2);
        if (mo8837h3 == 3) {
            mo8837h3 += m8145f(c2417a0, 2);
        }
        int i5 = mo8837h3;
        int mo8837h4 = c2417a0.mo8837h(10);
        if (c2417a0.mo8836g() && c2417a0.mo8837h(3) > 0) {
            c2417a0.mo8847r(2);
        }
        int i6 = c2417a0.mo8836g() ? 48000 : 44100;
        int mo8837h5 = c2417a0.mo8837h(4);
        if (i6 == 44100 && mo8837h5 == 13) {
            i2 = f7497a[mo8837h5];
        } else {
            if (i6 == 48000) {
                int[] iArr = f7497a;
                if (mo8837h5 < iArr.length) {
                    int i7 = iArr[mo8837h5];
                    int i8 = mo8837h4 % 5;
                    if (i8 != 1) {
                        if (i8 == 2) {
                            if (mo8837h5 != 8) {
                            }
                            i7++;
                            i2 = i7;
                        } else if (i8 != 3) {
                            if (i8 == 4) {
                                if (mo8837h5 != 3) {
                                    if (mo8837h5 != 8) {
                                    }
                                }
                                i7++;
                            }
                            i2 = i7;
                        }
                    }
                    if (mo8837h5 != 3) {
                    }
                    i7++;
                    i2 = i7;
                }
            }
            i2 = 0;
        }
        return new C1695b(i5, 2, i6, i4, i2);
    }

    /* renamed from: e */
    public static int m8144e(byte[] bArr, int i) {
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
    private static int m8145f(C2417a0 c2417a0, int i) {
        int i2 = 0;
        while (true) {
            int mo8837h = i2 + c2417a0.mo8837h(i);
            if (!c2417a0.mo8836g()) {
                return mo8837h;
            }
            i2 = (mo8837h + 1) << i;
        }
    }
}
