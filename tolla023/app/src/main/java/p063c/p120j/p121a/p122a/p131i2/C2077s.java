package p063c.p120j.p121a.p122a.p131i2;

import com.just.agentweb.WebIndicator;
import com.p385uc.crashsdk.export.LogType;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p063c.p120j.p121a.p122a.C2545v0;
import p063c.p120j.p121a.p122a.p144k2.C2134a;
import p063c.p120j.p121a.p122a.p144k2.p147k.C2152a;
import p063c.p120j.p121a.p122a.p144k2.p147k.C2154b;
import p063c.p120j.p121a.p122a.p167p2.C2459a0;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;
import p063c.p120j.p121a.p122a.p167p2.C2509u;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: c.j.a.a.i2.s */
/* loaded from: classes.dex */
public final class C2077s {

    /* renamed from: a */
    public final int f9032a;

    /* renamed from: b */
    public final int f9033b;

    /* renamed from: c */
    public final int f9034c;

    /* renamed from: d */
    public final int f9035d;

    /* renamed from: e */
    public final int f9036e;

    /* renamed from: f */
    public final int f9037f;

    /* renamed from: g */
    public final int f9038g;

    /* renamed from: h */
    public final int f9039h;

    /* renamed from: i */
    public final int f9040i;

    /* renamed from: j */
    public final long f9041j;

    /* renamed from: k */
    public final C2078a f9042k;

    /* renamed from: l */
    private final C2134a f9043l;

    /* renamed from: c.j.a.a.i2.s$a */
    /* loaded from: classes.dex */
    public static class C2078a {

        /* renamed from: a */
        public final long[] f9044a;

        /* renamed from: b */
        public final long[] f9045b;

        public C2078a(long[] jArr, long[] jArr2) {
            this.f9044a = jArr;
            this.f9045b = jArr2;
        }
    }

    private C2077s(int i, int i2, int i3, int i4, int i5, int i6, int i7, long j, C2078a c2078a, C2134a c2134a) {
        this.f9032a = i;
        this.f9033b = i2;
        this.f9034c = i3;
        this.f9035d = i4;
        this.f9036e = i5;
        this.f9037f = m19907k(i5);
        this.f9038g = i6;
        this.f9039h = i7;
        this.f9040i = m19912f(i7);
        this.f9041j = j;
        this.f9042k = c2078a;
        this.f9043l = c2134a;
    }

    public C2077s(byte[] bArr, int i) {
        C2459a0 c2459a0 = new C2459a0(bArr);
        c2459a0.m18635p(i * 8);
        this.f9032a = c2459a0.m18643h(16);
        this.f9033b = c2459a0.m18643h(16);
        this.f9034c = c2459a0.m18643h(24);
        this.f9035d = c2459a0.m18643h(24);
        int m18643h = c2459a0.m18643h(20);
        this.f9036e = m18643h;
        this.f9037f = m19907k(m18643h);
        this.f9038g = c2459a0.m18643h(3) + 1;
        int m18643h2 = c2459a0.m18643h(5) + 1;
        this.f9039h = m18643h2;
        this.f9040i = m19912f(m18643h2);
        this.f9041j = c2459a0.m18641j(36);
        this.f9042k = null;
        this.f9043l = null;
    }

    /* renamed from: a */
    private static C2134a m19917a(List<String> list, List<C2152a> list2) {
        if (!list.isEmpty() || !list2.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < list.size(); i++) {
                String str = list.get(i);
                String[] m18433O0 = C2500p0.m18433O0(str, "=");
                if (m18433O0.length != 2) {
                    String valueOf = String.valueOf(str);
                    C2509u.m18303h("FlacStreamMetadata", valueOf.length() != 0 ? "Failed to parse Vorbis comment: ".concat(valueOf) : new String("Failed to parse Vorbis comment: "));
                } else {
                    arrayList.add(new C2154b(m18433O0[0], m18433O0[1]));
                }
            }
            arrayList.addAll(list2);
            if (!arrayList.isEmpty()) {
                return new C2134a(arrayList);
            }
            return null;
        }
        return null;
    }

    /* renamed from: f */
    private static int m19912f(int i) {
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
    private static int m19907k(int i) {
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
    public C2077s m19916b(List<C2152a> list) {
        return new C2077s(this.f9032a, this.f9033b, this.f9034c, this.f9035d, this.f9036e, this.f9038g, this.f9039h, this.f9041j, this.f9042k, m19909i(m19917a(Collections.emptyList(), list)));
    }

    /* renamed from: c */
    public C2077s m19915c(C2078a c2078a) {
        return new C2077s(this.f9032a, this.f9033b, this.f9034c, this.f9035d, this.f9036e, this.f9038g, this.f9039h, this.f9041j, c2078a, this.f9043l);
    }

    /* renamed from: d */
    public C2077s m19914d(List<String> list) {
        return new C2077s(this.f9032a, this.f9033b, this.f9034c, this.f9035d, this.f9036e, this.f9038g, this.f9039h, this.f9041j, this.f9042k, m19909i(m19917a(list, Collections.emptyList())));
    }

    /* renamed from: e */
    public long m19913e() {
        long j;
        long j2;
        int i = this.f9035d;
        if (i > 0) {
            j = (i + this.f9034c) / 2;
            j2 = 1;
        } else {
            int i2 = this.f9032a;
            j = ((((i2 != this.f9033b || i2 <= 0) ? IjkMediaMeta.AV_CH_TOP_FRONT_LEFT : i2) * this.f9038g) * this.f9039h) / 8;
            j2 = 64;
        }
        return j + j2;
    }

    /* renamed from: g */
    public long m19911g() {
        long j = this.f9041j;
        if (j == 0) {
            return -9223372036854775807L;
        }
        return (j * 1000000) / this.f9036e;
    }

    /* renamed from: h */
    public C2545v0 m19910h(byte[] bArr, C2134a c2134a) {
        bArr[4] = Byte.MIN_VALUE;
        int i = this.f9035d;
        if (i <= 0) {
            i = -1;
        }
        return new C2545v0.C2547b().m18014e0("audio/flac").m18027W(i).m18042H(this.f9038g).m18012f0(this.f9036e).m18030T(Collections.singletonList(bArr)).m18026X(m19909i(c2134a)).m18045E();
    }

    /* renamed from: i */
    public C2134a m19909i(C2134a c2134a) {
        C2134a c2134a2 = this.f9043l;
        return c2134a2 == null ? c2134a : c2134a2.m19647C(c2134a);
    }

    /* renamed from: j */
    public long m19908j(long j) {
        return C2500p0.m18376r((j * this.f9036e) / 1000000, 0L, this.f9041j - 1);
    }
}
