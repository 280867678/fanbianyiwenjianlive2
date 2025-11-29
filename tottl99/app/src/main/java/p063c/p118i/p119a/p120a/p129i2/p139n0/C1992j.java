package p063c.p118i.p119a.p120a.p129i2.p139n0;

import java.io.EOFException;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;
import p063c.p118i.p119a.p120a.C1834h1;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1899j;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1910k;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1944l;
import p063c.p118i.p119a.p120a.p129i2.AbstractC2020o;
import p063c.p118i.p119a.p120a.p129i2.AbstractC2042y;
import p063c.p118i.p119a.p120a.p129i2.C1862f;
import p063c.p118i.p119a.p120a.p129i2.C2041x;
import p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC1987i0;
import p063c.p118i.p119a.p120a.p165p2.C2417a0;
import p063c.p118i.p119a.p120a.p165p2.C2419b0;
import p063c.p118i.p119a.p120a.p165p2.C2427f;
import p485tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: c.i.a.a.i2.n0.j */
/* loaded from: classes.dex */
public final class C1992j implements AbstractC1899j {

    /* renamed from: a */
    public static final AbstractC2020o f8709a = C1971c.f8613b;

    /* renamed from: b */
    private final int f8710b;

    /* renamed from: c */
    private final C1994k f8711c;

    /* renamed from: d */
    private final C2419b0 f8712d;

    /* renamed from: e */
    private final C2419b0 f8713e;

    /* renamed from: f */
    private final C2417a0 f8714f;

    /* renamed from: g */
    private AbstractC1944l f8715g;

    /* renamed from: h */
    private long f8716h;

    /* renamed from: i */
    private long f8717i;

    /* renamed from: j */
    private int f8718j;

    /* renamed from: k */
    private boolean f8719k;

    /* renamed from: l */
    private boolean f8720l;

    /* renamed from: m */
    private boolean f8721m;

    public C1992j() {
        this(0);
    }

    public C1992j(int i) {
        this.f8710b = i;
        this.f8711c = new C1994k(true);
        this.f8712d = new C2419b0((int) IjkMediaMeta.FF_PROFILE_H264_INTRA);
        this.f8718j = -1;
        this.f8717i = -1L;
        C2419b0 c2419b0 = new C2419b0(10);
        this.f8713e = c2419b0;
        this.f8714f = new C2417a0(c2419b0.mo8870d());
    }

    /* renamed from: a */
    private void m9598a(AbstractC1910k abstractC1910k) {
        int mo8837h;
        if (this.f8719k) {
            return;
        }
        this.f8718j = -1;
        abstractC1910k.mo7650k();
        long j = 0;
        if (abstractC1910k.getPosition() == 0) {
            m9603j(abstractC1910k);
        }
        int i = 0;
        int i2 = 0;
        do {
            try {
                if (!abstractC1910k.mo7644e(this.f8713e.mo8870d(), 0, 2, true)) {
                    break;
                }
                this.f8713e.mo8865P(0);
                if (!C1994k.m9617m(this.f8713e.mo8859J())) {
                    break;
                } else if (!abstractC1910k.mo7644e(this.f8713e.mo8870d(), 0, 4, true)) {
                    break;
                } else {
                    this.f8714f.mo8845p(14);
                    mo8837h = this.f8714f.mo8837h(13);
                    if (mo8837h <= 6) {
                        this.f8719k = true;
                        throw new C1834h1("Malformed ADTS stream");
                    }
                    j += mo8837h;
                    i2++;
                    if (i2 == 1000) {
                        break;
                    }
                }
            } catch (EOFException unused) {
            }
        } while (abstractC1910k.mo7652m(mo8837h - 6, true));
        i = i2;
        abstractC1910k.mo7650k();
        if (i > 0) {
            this.f8718j = (int) (j / i);
        } else {
            this.f8718j = -1;
        }
        this.f8719k = true;
    }

    /* renamed from: d */
    private static int m9599d(int i, long j) {
        return (int) (((i * 8) * 1000000) / j);
    }

    /* renamed from: f */
    private AbstractC2042y m9600f(long j) {
        return new C1862f(j, this.f8717i, m9599d(this.f8718j, this.f8711c.mo7792k()), this.f8718j);
    }

    /* renamed from: h */
    public static /* synthetic */ AbstractC1899j[] m9601h() {
        return new AbstractC1899j[]{new C1992j()};
    }

    @RequiresNonNull({"extractorOutput"})
    /* renamed from: i */
    private void m9602i(long j, boolean z, boolean z2) {
        if (this.f8721m) {
            return;
        }
        boolean z3 = z && this.f8718j > 0;
        if (z3 && this.f8711c.mo7792k() == -9223372036854775807L && !z2) {
            return;
        }
        if (!z3 || this.f8711c.mo7792k() == -9223372036854775807L) {
            this.f8715g.mo7664i(new AbstractC2042y.C2044b(-9223372036854775807L));
        } else {
            this.f8715g.mo7664i(m9600f(j));
        }
        this.f8721m = true;
    }

    /* renamed from: j */
    private int m9603j(AbstractC1910k abstractC1910k) {
        int i = 0;
        while (true) {
            abstractC1910k.mo7653o(this.f8713e.mo8870d(), 0, 10);
            this.f8713e.mo8865P(0);
            if (this.f8713e.mo8856G() != 4801587) {
                break;
            }
            this.f8713e.mo8866Q(3);
            int mo8852C = this.f8713e.mo8852C();
            i += mo8852C + 10;
            abstractC1910k.mo7646g(mo8852C);
        }
        abstractC1910k.mo7650k();
        abstractC1910k.mo7646g(i);
        if (this.f8717i == -1) {
            this.f8717i = i;
        }
        return i;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1899j
    /* renamed from: b */
    public void mo7636b(AbstractC1944l abstractC1944l) {
        this.f8715g = abstractC1944l;
        this.f8711c.mo7781e(abstractC1944l, new AbstractC1987i0.C1991d(0, 1));
        abstractC1944l.mo7665o();
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1899j
    /* renamed from: c */
    public void mo7637c(long j, long j2) {
        this.f8720l = false;
        this.f8711c.mo7779c();
        this.f8716h = j2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0023, code lost:
        r9.mo7650k();
        r3 = r3 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x002c, code lost:
        if ((r3 - r0) < 8192) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x002e, code lost:
        return false;
     */
    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1899j
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean mo7638e(AbstractC1910k abstractC1910k) {
        int m9603j = m9603j(abstractC1910k);
        int i = m9603j;
        while (true) {
            int i2 = 0;
            int i3 = 0;
            while (true) {
                abstractC1910k.mo7653o(this.f8713e.mo8870d(), 0, 2);
                this.f8713e.mo8865P(0);
                if (!C1994k.m9617m(this.f8713e.mo8859J())) {
                    break;
                }
                i2++;
                if (i2 >= 4 && i3 > 188) {
                    return true;
                }
                abstractC1910k.mo7653o(this.f8713e.mo8870d(), 0, 4);
                this.f8714f.mo8845p(14);
                int mo8837h = this.f8714f.mo8837h(13);
                if (mo8837h <= 6) {
                    return false;
                }
                abstractC1910k.mo7646g(mo8837h - 6);
                i3 += mo8837h;
            }
            abstractC1910k.mo7646g(i);
        }
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1899j
    /* renamed from: g */
    public int mo7639g(AbstractC1910k abstractC1910k, C2041x c2041x) {
        C2427f.m11769h(this.f8715g);
        long mo7642b = abstractC1910k.mo7642b();
        boolean z = ((this.f8710b & 1) == 0 || mo7642b == -1) ? false : true;
        if (z) {
            m9598a(abstractC1910k);
        }
        int read = abstractC1910k.read(this.f8712d.mo8870d(), 0, IjkMediaMeta.FF_PROFILE_H264_INTRA);
        boolean z2 = read == -1;
        m9602i(mo7642b, z, z2);
        if (z2) {
            return -1;
        }
        this.f8712d.mo8865P(0);
        this.f8712d.mo8864O(read);
        if (!this.f8720l) {
            this.f8711c.mo7782f(this.f8716h, 4);
            this.f8720l = true;
        }
        this.f8711c.mo7778b(this.f8712d);
        return 0;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1899j
    public void release() {
    }
}
