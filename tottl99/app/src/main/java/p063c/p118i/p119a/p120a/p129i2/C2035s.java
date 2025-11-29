package p063c.p118i.p119a.p120a.p129i2;

import com.just.agentweb.WebIndicator;
import com.p381uc.crashsdk.export.LogType;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p063c.p118i.p119a.p120a.C2503v0;
import p063c.p118i.p119a.p120a.p142k2.C2092a;
import p063c.p118i.p119a.p120a.p142k2.p145k.C2110a;
import p063c.p118i.p119a.p120a.p142k2.p145k.C2112b;
import p063c.p118i.p119a.p120a.p165p2.C2417a0;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;
import p063c.p118i.p119a.p120a.p165p2.C2467u;
import p485tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: c.i.a.a.i2.s */
/* loaded from: classes.dex */
public final class C2035s {

    /* renamed from: a */
    public final int f8998a;

    /* renamed from: b */
    public final int f8999b;

    /* renamed from: c */
    public final int f9000c;

    /* renamed from: d */
    public final int f9001d;

    /* renamed from: e */
    public final int f9002e;

    /* renamed from: f */
    public final int f9003f;

    /* renamed from: g */
    public final int f9004g;

    /* renamed from: h */
    public final int f9005h;

    /* renamed from: i */
    public final int f9006i;

    /* renamed from: j */
    public final long f9007j;

    /* renamed from: k */
    public final C2036a f9008k;

    /* renamed from: l */
    private final C2092a f9009l;

    /* renamed from: c.i.a.a.i2.s$a */
    /* loaded from: classes.dex */
    public static class C2036a {

        /* renamed from: a */
        public final long[] f9010a;

        /* renamed from: b */
        public final long[] f9011b;

        public C2036a(long[] jArr, long[] jArr2) {
            this.f9010a = jArr;
            this.f9011b = jArr2;
        }
    }

    private C2035s(int i, int i2, int i3, int i4, int i5, int i6, int i7, long j, C2036a c2036a, C2092a c2092a) {
        this.f8998a = i;
        this.f8999b = i2;
        this.f9000c = i3;
        this.f9001d = i4;
        this.f9002e = i5;
        this.f9003f = m9831k(i5);
        this.f9004g = i6;
        this.f9005h = i7;
        this.f9006i = m9830f(i7);
        this.f9007j = j;
        this.f9008k = c2036a;
        this.f9009l = c2092a;
    }

    public C2035s(byte[] bArr, int i) {
        C2417a0 c2417a0 = new C2417a0(bArr);
        c2417a0.mo8845p(i * 8);
        this.f8998a = c2417a0.mo8837h(16);
        this.f8999b = c2417a0.mo8837h(16);
        this.f9000c = c2417a0.mo8837h(24);
        this.f9001d = c2417a0.mo8837h(24);
        int mo8837h = c2417a0.mo8837h(20);
        this.f9002e = mo8837h;
        this.f9003f = m9831k(mo8837h);
        this.f9004g = c2417a0.mo8837h(3) + 1;
        int mo8837h2 = c2417a0.mo8837h(5) + 1;
        this.f9005h = mo8837h2;
        this.f9006i = m9830f(mo8837h2);
        this.f9007j = c2417a0.mo8839j(36);
        this.f9008k = null;
        this.f9009l = null;
    }

    /* renamed from: a */
    private static C2092a m9829a(List<String> list, List<C2110a> list2) {
        if (!list.isEmpty() || !list2.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < list.size(); i++) {
                String str = list.get(i);
                String[] m11923O0 = C2458p0.m11923O0(str, "=");
                if (m11923O0.length != 2) {
                    String valueOf = String.valueOf(str);
                    C2467u.m12054h("FlacStreamMetadata", valueOf.length() != 0 ? "Failed to parse Vorbis comment: ".concat(valueOf) : new String("Failed to parse Vorbis comment: "));
                } else {
                    arrayList.add(new C2112b(m11923O0[0], m11923O0[1]));
                }
            }
            arrayList.addAll(list2);
            if (!arrayList.isEmpty()) {
                return new C2092a(arrayList);
            }
            return null;
        }
        return null;
    }

    /* renamed from: f */
    private static int m9830f(int i) {
        if (i != 8) {
            if (i == 12) {
                return 2;
            }
            if (i == 16) {
                return 4;
            }
            if (i == 20) {
                return 5;
            }
            return i != 24 ? -1 : 6;
        }
        return 1;
    }

    /* renamed from: k */
    private static int m9831k(int i) {
        switch (i) {
            case WebIndicator.MAX_UNIFORM_SPEED_DURATION /* 8000 */:
                return 4;
            case 16000:
                return 5;
            case 22050:
                return 6;
            case 24000:
                return 7;
            case LogType.UNEXP_KNOWN_REASON /* 32000 */:
                return 8;
            case 44100:
                return 9;
            case 48000:
                return 10;
            case 88200:
                return 1;
            case 96000:
                return 11;
            case 176400:
                return 2;
            case 192000:
                return 3;
            default:
                return -1;
        }
    }

    /* renamed from: b */
    public C2035s mo7828b(List<C2110a> list) {
        return new C2035s(this.f8998a, this.f8999b, this.f9000c, this.f9001d, this.f9002e, this.f9004g, this.f9005h, this.f9007j, this.f9008k, mo7834i(m9829a(Collections.emptyList(), list)));
    }

    /* renamed from: c */
    public C2035s mo7829c(C2036a c2036a) {
        return new C2035s(this.f8998a, this.f8999b, this.f9000c, this.f9001d, this.f9002e, this.f9004g, this.f9005h, this.f9007j, c2036a, this.f9009l);
    }

    /* renamed from: d */
    public C2035s mo7830d(List<String> list) {
        return new C2035s(this.f8998a, this.f8999b, this.f9000c, this.f9001d, this.f9002e, this.f9004g, this.f9005h, this.f9007j, this.f9008k, mo7834i(m9829a(list, Collections.emptyList())));
    }

    /* renamed from: e */
    public long mo7831e() {
        long j;
        long j2;
        int i = this.f9001d;
        if (i > 0) {
            j = (i + this.f9000c) / 2;
            j2 = 1;
        } else {
            int i2 = this.f8998a;
            j = ((((i2 != this.f8999b || i2 <= 0) ? IjkMediaMeta.AV_CH_TOP_FRONT_LEFT : i2) * this.f9004g) * this.f9005h) / 8;
            j2 = 64;
        }
        return j + j2;
    }

    /* renamed from: g */
    public long mo7832g() {
        long j = this.f9007j;
        if (j == 0) {
            return -9223372036854775807L;
        }
        return (j * 1000000) / this.f9002e;
    }

    /* renamed from: h */
    public C2503v0 mo7833h(byte[] bArr, C2092a c2092a) {
        bArr[4] = Byte.MIN_VALUE;
        int i = this.f9001d;
        if (i <= 0) {
            i = -1;
        }
        return new C2503v0.C2505b().mo9076e0("audio/flac").mo9068W(i).mo9053H(this.f9004g).mo9077f0(this.f9002e).mo9065T(Collections.singletonList(bArr)).mo9069X(mo7834i(c2092a)).mo9050E();
    }

    /* renamed from: i */
    public C2092a mo7834i(C2092a c2092a) {
        C2092a c2092a2 = this.f9009l;
        return c2092a2 == null ? c2092a : c2092a2.mo7968C(c2092a);
    }

    /* renamed from: j */
    public long mo7835j(long j) {
        return C2458p0.m11980r((j * this.f9002e) / 1000000, 0L, this.f9007j - 1);
    }
}
