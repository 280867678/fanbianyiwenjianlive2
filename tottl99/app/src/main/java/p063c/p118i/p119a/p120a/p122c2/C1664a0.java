package p063c.p118i.p119a.p120a.p122c2;

import com.just.agentweb.WebIndicator;
import com.p381uc.crashsdk.export.LogType;
import java.nio.ByteBuffer;
import java.util.Arrays;
import p063c.p118i.p119a.p120a.C2503v0;
import p063c.p118i.p119a.p120a.p126g2.C1818t;
import p063c.p118i.p119a.p120a.p165p2.C2417a0;
import p485tv.danmaku.ijk.media.player.IjkMediaCodecInfo;
import p485tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: c.i.a.a.c2.a0 */
/* loaded from: classes.dex */
public final class C1664a0 {

    /* renamed from: a */
    private static final int[] f7371a = {1, 2, 2, 2, 2, 3, 3, 4, 4, 5, 6, 6, 6, 7, 8, 8};

    /* renamed from: b */
    private static final int[] f7372b = {-1, WebIndicator.MAX_UNIFORM_SPEED_DURATION, 16000, LogType.UNEXP_KNOWN_REASON, -1, -1, 11025, 22050, 44100, -1, -1, 12000, 24000, 48000, -1, -1};

    /* renamed from: c */
    private static final int[] f7373c = {64, 112, 128, 192, 224, LogType.UNEXP, 384, 448, IjkMediaMeta.FF_PROFILE_H264_CONSTRAINED, 640, LogType.UNEXP_OTHER, 896, 1024, 1152, LogType.UNEXP_ANR, 1536, 1920, IjkMediaMeta.FF_PROFILE_H264_INTRA, LogType.UNEXP_LOW_MEMORY, 2560, 2688, 2816, 2823, 2944, 3072, 3840, 4096, 6144, 7680};

    /* JADX WARN: Removed duplicated region for block: B:10:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:13:? A[RETURN, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int m7992a(byte[] bArr) {
        int i;
        byte b;
        int i2;
        int i3;
        byte b2;
        boolean z = false;
        byte b3 = bArr[0];
        if (b3 != -2) {
            if (b3 == -1) {
                i3 = ((bArr[7] & 3) << 12) | ((bArr[6] & 255) << 4);
                b2 = bArr[9];
            } else if (b3 != 31) {
                i = ((bArr[5] & 3) << 12) | ((bArr[6] & 255) << 4);
                b = bArr[7];
            } else {
                i3 = ((bArr[6] & 3) << 12) | ((bArr[7] & 255) << 4);
                b2 = bArr[8];
            }
            i2 = (((b2 & 60) >> 2) | i3) + 1;
            z = true;
            return !z ? (i2 * 16) / 14 : i2;
        }
        i = ((bArr[4] & 3) << 12) | ((bArr[7] & 255) << 4);
        b = bArr[6];
        i2 = (((b & 240) >> 4) | i) + 1;
        if (!z) {
        }
    }

    /* renamed from: b */
    private static C2417a0 m7993b(byte[] bArr) {
        if (bArr[0] == Byte.MAX_VALUE) {
            return new C2417a0(bArr);
        }
        byte[] copyOf = Arrays.copyOf(bArr, bArr.length);
        if (m7994c(copyOf)) {
            for (int i = 0; i < copyOf.length - 1; i += 2) {
                byte b = copyOf[i];
                int i2 = i + 1;
                copyOf[i] = copyOf[i2];
                copyOf[i2] = b;
            }
        }
        C2417a0 c2417a0 = new C2417a0(copyOf);
        if (copyOf[0] == 31) {
            C2417a0 c2417a02 = new C2417a0(copyOf);
            while (c2417a02.mo8831b() >= 16) {
                c2417a02.mo8847r(2);
                c2417a0.mo8835f(c2417a02.mo8837h(14), 14);
            }
        }
        c2417a0.mo8843n(copyOf);
        return c2417a0;
    }

    /* renamed from: c */
    private static boolean m7994c(byte[] bArr) {
        return bArr[0] == -2 || bArr[0] == -1;
    }

    /* renamed from: d */
    public static boolean m7995d(int i) {
        return i == 2147385345 || i == -25230976 || i == 536864768 || i == -14745368;
    }

    /* renamed from: e */
    public static int m7996e(ByteBuffer byteBuffer) {
        int i;
        int i2;
        int i3;
        int i4;
        int position = byteBuffer.position();
        byte b = byteBuffer.get(position);
        if (b != -2) {
            if (b == -1) {
                i = (byteBuffer.get(position + 4) & 7) << 4;
                i4 = position + 7;
            } else if (b != 31) {
                i = (byteBuffer.get(position + 4) & 1) << 6;
                i2 = position + 5;
            } else {
                i = (byteBuffer.get(position + 5) & 7) << 4;
                i4 = position + 6;
            }
            i3 = byteBuffer.get(i4) & 60;
            return (((i3 >> 2) | i) + 1) * 32;
        }
        i = (byteBuffer.get(position + 5) & 1) << 6;
        i2 = position + 4;
        i3 = byteBuffer.get(i2) & 252;
        return (((i3 >> 2) | i) + 1) * 32;
    }

    /* renamed from: f */
    public static int m7997f(byte[] bArr) {
        int i;
        byte b;
        int i2;
        byte b2;
        byte b3 = bArr[0];
        if (b3 != -2) {
            if (b3 == -1) {
                i = (bArr[4] & 7) << 4;
                b2 = bArr[7];
            } else if (b3 != 31) {
                i = (bArr[4] & 1) << 6;
                b = bArr[5];
            } else {
                i = (bArr[5] & 7) << 4;
                b2 = bArr[6];
            }
            i2 = b2 & 60;
            return (((i2 >> 2) | i) + 1) * 32;
        }
        i = (bArr[5] & 1) << 6;
        b = bArr[4];
        i2 = b & 252;
        return (((i2 >> 2) | i) + 1) * 32;
    }

    /* renamed from: g */
    public static C2503v0 m7998g(byte[] bArr, String str, String str2, C1818t c1818t) {
        C2417a0 m7993b = m7993b(bArr);
        m7993b.mo8847r(60);
        int i = f7371a[m7993b.mo8837h(6)];
        int i2 = f7372b[m7993b.mo8837h(4)];
        int mo8837h = m7993b.mo8837h(5);
        int[] iArr = f7373c;
        int i3 = mo8837h >= iArr.length ? -1 : (iArr[mo8837h] * IjkMediaCodecInfo.RANK_MAX) / 2;
        m7993b.mo8847r(10);
        return new C2503v0.C2505b().mo9064S(str).mo9076e0("audio/vnd.dts").mo9052G(i3).mo9053H(i + (m7993b.mo8837h(2) > 0 ? 1 : 0)).mo9077f0(i2).mo9057L(c1818t).mo9067V(str2).mo9050E();
    }
}
