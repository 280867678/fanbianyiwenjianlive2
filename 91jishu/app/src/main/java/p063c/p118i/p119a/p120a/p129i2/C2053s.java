package p063c.p118i.p119a.p120a.p129i2;

import com.just.agentweb.WebIndicator;
import com.p380uc.crashsdk.export.LogType;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p063c.p118i.p119a.p120a.C2521v0;
import p063c.p118i.p119a.p120a.p142k2.C2110a;
import p063c.p118i.p119a.p120a.p142k2.p145k.C2128a;
import p063c.p118i.p119a.p120a.p142k2.p145k.C2130b;
import p063c.p118i.p119a.p120a.p165p2.C2435a0;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;
import p063c.p118i.p119a.p120a.p165p2.C2485u;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: c.i.a.a.i2.s */
/* loaded from: classes.dex */
public final class C2053s {

    /* renamed from: a */
    public final int f9004a;

    /* renamed from: b */
    public final int f9005b;

    /* renamed from: c */
    public final int f9006c;

    /* renamed from: d */
    public final int f9007d;

    /* renamed from: e */
    public final int f9008e;

    /* renamed from: f */
    public final int f9009f;

    /* renamed from: g */
    public final int f9010g;

    /* renamed from: h */
    public final int f9011h;

    /* renamed from: i */
    public final int f9012i;

    /* renamed from: j */
    public final long f9013j;

    /* renamed from: k */
    public final C2054a f9014k;

    /* renamed from: l */
    private final C2110a f9015l;

    /* renamed from: c.i.a.a.i2.s$a */
    /* loaded from: classes.dex */
    public static class C2054a {

        /* renamed from: a */
        public final long[] f9016a;

        /* renamed from: b */
        public final long[] f9017b;

        public C2054a(long[] jArr, long[] jArr2) {
            this.f9016a = jArr;
            this.f9017b = jArr2;
        }
    }

    private C2053s(int i, int i2, int i3, int i4, int i5, int i6, int i7, long j, C2054a c2054a, C2110a c2110a) {
        this.f9004a = i;
        this.f9005b = i2;
        this.f9006c = i3;
        this.f9007d = i4;
        this.f9008e = i5;
        this.f9009f = m18900k(i5);
        this.f9010g = i6;
        this.f9011h = i7;
        this.f9012i = m18905f(i7);
        this.f9013j = j;
        this.f9014k = c2054a;
        this.f9015l = c2110a;
    }

    public C2053s(byte[] bArr, int i) {
        C2435a0 c2435a0 = new C2435a0(bArr);
        c2435a0.m17628p(i * 8);
        this.f9004a = c2435a0.m17636h(16);
        this.f9005b = c2435a0.m17636h(16);
        this.f9006c = c2435a0.m17636h(24);
        this.f9007d = c2435a0.m17636h(24);
        int m17636h = c2435a0.m17636h(20);
        this.f9008e = m17636h;
        this.f9009f = m18900k(m17636h);
        this.f9010g = c2435a0.m17636h(3) + 1;
        int m17636h2 = c2435a0.m17636h(5) + 1;
        this.f9011h = m17636h2;
        this.f9012i = m18905f(m17636h2);
        this.f9013j = c2435a0.m17634j(36);
        this.f9014k = null;
        this.f9015l = null;
    }

    /* renamed from: a */
    private static C2110a m18910a(List<String> list, List<C2128a> list2) {
        if (!list.isEmpty() || !list2.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < list.size(); i++) {
                String str = list.get(i);
                String[] m17426O0 = C2476p0.m17426O0(str, "=");
                if (m17426O0.length != 2) {
                    String valueOf = String.valueOf(str);
                    C2485u.m17296h("FlacStreamMetadata", valueOf.length() != 0 ? "Failed to parse Vorbis comment: ".concat(valueOf) : new String("Failed to parse Vorbis comment: "));
                } else {
                    arrayList.add(new C2130b(m17426O0[0], m17426O0[1]));
                }
            }
            arrayList.addAll(list2);
            if (!arrayList.isEmpty()) {
                return new C2110a(arrayList);
            }
            return null;
        }
        return null;
    }

    /* renamed from: f */
    private static int m18905f(int i) {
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
    private static int m18900k(int i) {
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
    public C2053s m18909b(List<C2128a> list) {
        return new C2053s(this.f9004a, this.f9005b, this.f9006c, this.f9007d, this.f9008e, this.f9010g, this.f9011h, this.f9013j, this.f9014k, m18902i(m18910a(Collections.emptyList(), list)));
    }

    /* renamed from: c */
    public C2053s m18908c(C2054a c2054a) {
        return new C2053s(this.f9004a, this.f9005b, this.f9006c, this.f9007d, this.f9008e, this.f9010g, this.f9011h, this.f9013j, c2054a, this.f9015l);
    }

    /* renamed from: d */
    public C2053s m18907d(List<String> list) {
        return new C2053s(this.f9004a, this.f9005b, this.f9006c, this.f9007d, this.f9008e, this.f9010g, this.f9011h, this.f9013j, this.f9014k, m18902i(m18910a(list, Collections.emptyList())));
    }

    /* renamed from: e */
    public long m18906e() {
        long j;
        long j2;
        int i = this.f9007d;
        if (i > 0) {
            j = (i + this.f9006c) / 2;
            j2 = 1;
        } else {
            int i2 = this.f9004a;
            j = ((((i2 != this.f9005b || i2 <= 0) ? IjkMediaMeta.AV_CH_TOP_FRONT_LEFT : i2) * this.f9010g) * this.f9011h) / 8;
            j2 = 64;
        }
        return j + j2;
    }

    /* renamed from: g */
    public long m18904g() {
        long j = this.f9013j;
        if (j == 0) {
            return -9223372036854775807L;
        }
        return (j * 1000000) / this.f9008e;
    }

    /* renamed from: h */
    public C2521v0 m18903h(byte[] bArr, C2110a c2110a) {
        bArr[4] = Byte.MIN_VALUE;
        int i = this.f9007d;
        if (i <= 0) {
            i = -1;
        }
        return new C2521v0.C2523b().m17007e0("audio/flac").m17020W(i).m17035H(this.f9010g).m17005f0(this.f9008e).m17023T(Collections.singletonList(bArr)).m17019X(m18902i(c2110a)).m17038E();
    }

    /* renamed from: i */
    public C2110a m18902i(C2110a c2110a) {
        C2110a c2110a2 = this.f9015l;
        return c2110a2 == null ? c2110a : c2110a2.m18640C(c2110a);
    }

    /* renamed from: j */
    public long m18901j(long j) {
        return C2476p0.m17369r((j * this.f9008e) / 1000000, 0L, this.f9013j - 1);
    }
}
