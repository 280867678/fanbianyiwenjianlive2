package p063c.p118i.p119a.p120a.p129i2.p139n0;

import android.util.SparseArray;
import com.arialyy.aria.core.loader.IRecordHandler;
import com.p381uc.crashsdk.export.LogType;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1899j;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1910k;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1944l;
import p063c.p118i.p119a.p120a.p129i2.AbstractC2020o;
import p063c.p118i.p119a.p120a.p129i2.AbstractC2042y;
import p063c.p118i.p119a.p120a.p129i2.C2041x;
import p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC1987i0;
import p063c.p118i.p119a.p120a.p165p2.C2417a0;
import p063c.p118i.p119a.p120a.p165p2.C2419b0;
import p063c.p118i.p119a.p120a.p165p2.C2427f;
import p063c.p118i.p119a.p120a.p165p2.C2449m0;
import p485tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: c.i.a.a.i2.n0.b0 */
/* loaded from: classes.dex */
public final class C1969b0 implements AbstractC1899j {

    /* renamed from: a */
    public static final AbstractC2020o f8593a = C1973d.f8614b;

    /* renamed from: b */
    private final C2449m0 f8594b;

    /* renamed from: c */
    private final SparseArray<C1970a> f8595c;

    /* renamed from: d */
    private final C2419b0 f8596d;

    /* renamed from: e */
    private final C1967a0 f8597e;

    /* renamed from: f */
    private boolean f8598f;

    /* renamed from: g */
    private boolean f8599g;

    /* renamed from: h */
    private boolean f8600h;

    /* renamed from: i */
    private long f8601i;

    /* renamed from: j */
    private C2017z f8602j;

    /* renamed from: k */
    private AbstractC1944l f8603k;

    /* renamed from: l */
    private boolean f8604l;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.i.a.a.i2.n0.b0$a */
    /* loaded from: classes.dex */
    public static final class C1970a {

        /* renamed from: a */
        private final AbstractC1999o f8605a;

        /* renamed from: b */
        private final C2449m0 f8606b;

        /* renamed from: c */
        private final C2417a0 f8607c = new C2417a0(new byte[64]);

        /* renamed from: d */
        private boolean f8608d;

        /* renamed from: e */
        private boolean f8609e;

        /* renamed from: f */
        private boolean f8610f;

        /* renamed from: g */
        private int f8611g;

        /* renamed from: h */
        private long f8612h;

        public C1970a(AbstractC1999o abstractC1999o, C2449m0 c2449m0) {
            this.f8605a = abstractC1999o;
            this.f8606b = c2449m0;
        }

        /* renamed from: b */
        private void m9504b() {
            this.f8607c.mo8847r(8);
            this.f8608d = this.f8607c.mo8836g();
            this.f8609e = this.f8607c.mo8836g();
            this.f8607c.mo8847r(6);
            this.f8611g = this.f8607c.mo8837h(8);
        }

        /* renamed from: c */
        private void m9505c() {
            this.f8612h = 0L;
            if (this.f8608d) {
                this.f8607c.mo8847r(4);
                this.f8607c.mo8847r(1);
                this.f8607c.mo8847r(1);
                long mo8837h = (this.f8607c.mo8837h(3) << 30) | (this.f8607c.mo8837h(15) << 15) | this.f8607c.mo8837h(15);
                this.f8607c.mo8847r(1);
                if (!this.f8610f && this.f8609e) {
                    this.f8607c.mo8847r(4);
                    this.f8607c.mo8847r(1);
                    this.f8607c.mo8847r(1);
                    this.f8607c.mo8847r(1);
                    this.f8606b.mo8956b((this.f8607c.mo8837h(3) << 30) | (this.f8607c.mo8837h(15) << 15) | this.f8607c.mo8837h(15));
                    this.f8610f = true;
                }
                this.f8612h = this.f8606b.mo8956b(mo8837h);
            }
        }

        /* renamed from: a */
        public void mo7769a(C2419b0 c2419b0) {
            c2419b0.mo8876j(this.f8607c.f10391a, 0, 3);
            this.f8607c.mo8845p(0);
            m9504b();
            c2419b0.mo8876j(this.f8607c.f10391a, 0, this.f8611g);
            this.f8607c.mo8845p(0);
            m9505c();
            this.f8605a.mo7782f(this.f8612h, 4);
            this.f8605a.mo7778b(c2419b0);
            this.f8605a.mo7780d();
        }

        /* renamed from: d */
        public void mo7770d() {
            this.f8610f = false;
            this.f8605a.mo7779c();
        }
    }

    public C1969b0() {
        this(new C2449m0(0L));
    }

    public C1969b0(C2449m0 c2449m0) {
        this.f8594b = c2449m0;
        this.f8596d = new C2419b0(4096);
        this.f8595c = new SparseArray<>();
        this.f8597e = new C1967a0();
    }

    /* renamed from: a */
    public static /* synthetic */ AbstractC1899j[] m9498a() {
        return new AbstractC1899j[]{new C1969b0()};
    }

    @RequiresNonNull({"output"})
    /* renamed from: d */
    private void m9499d(long j) {
        AbstractC1944l abstractC1944l;
        AbstractC2042y c2044b;
        if (!this.f8604l) {
            this.f8604l = true;
            if (this.f8597e.mo7765c() != -9223372036854775807L) {
                C2017z c2017z = new C2017z(this.f8597e.mo7766d(), this.f8597e.mo7765c(), j);
                this.f8602j = c2017z;
                abstractC1944l = this.f8603k;
                c2044b = c2017z.mo7607b();
            } else {
                abstractC1944l = this.f8603k;
                c2044b = new AbstractC2042y.C2044b(this.f8597e.mo7765c());
            }
            abstractC1944l.mo7664i(c2044b);
        }
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1899j
    /* renamed from: b */
    public void mo7636b(AbstractC1944l abstractC1944l) {
        this.f8603k = abstractC1944l;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1899j
    /* renamed from: c */
    public void mo7637c(long j, long j2) {
        if ((this.f8594b.mo8959e() == -9223372036854775807L) || (this.f8594b.mo8957c() != 0 && this.f8594b.mo8957c() != j2)) {
            this.f8594b.mo8960g();
            this.f8594b.mo8961h(j2);
        }
        C2017z c2017z = this.f8602j;
        if (c2017z != null) {
            c2017z.mo7613h(j2);
        }
        for (int i = 0; i < this.f8595c.size(); i++) {
            this.f8595c.valueAt(i).mo7770d();
        }
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1899j
    /* renamed from: e */
    public boolean mo7638e(AbstractC1910k abstractC1910k) {
        byte[] bArr = new byte[14];
        abstractC1910k.mo7653o(bArr, 0, 14);
        if (442 == (((bArr[0] & 255) << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8) | (bArr[3] & 255)) && (bArr[4] & 196) == 68 && (bArr[6] & 4) == 4 && (bArr[8] & 4) == 4 && (bArr[9] & 1) == 1 && (bArr[12] & 3) == 3) {
            abstractC1910k.mo7646g(bArr[13] & 7);
            abstractC1910k.mo7653o(bArr, 0, 3);
            return 1 == ((((bArr[0] & 255) << 16) | ((bArr[1] & 255) << 8)) | (bArr[2] & 255));
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x00f8  */
    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1899j
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int mo7639g(AbstractC1910k abstractC1910k, C2041x c2041x) {
        int mo8859J;
        C2427f.m11769h(this.f8603k);
        long mo7642b = abstractC1910k.mo7642b();
        int i = (mo7642b > (-1L) ? 1 : (mo7642b == (-1L) ? 0 : -1));
        if (!(i != 0) || this.f8597e.mo7767e()) {
            m9499d(mo7642b);
            C2017z c2017z = this.f8602j;
            if (c2017z != null && c2017z.mo7609d()) {
                return this.f8602j.mo7608c(abstractC1910k, c2041x);
            }
            abstractC1910k.mo7650k();
            long mo7645f = i != 0 ? mo7642b - abstractC1910k.mo7645f() : -1L;
            if ((mo7645f != -1 && mo7645f < 4) || !abstractC1910k.mo7644e(this.f8596d.mo8870d(), 0, 4, true)) {
                return -1;
            }
            this.f8596d.mo8865P(0);
            int mo8880n = this.f8596d.mo8880n();
            if (mo8880n == 441) {
                return -1;
            }
            if (mo8880n == 442) {
                abstractC1910k.mo7653o(this.f8596d.mo8870d(), 0, 10);
                this.f8596d.mo8865P(9);
                mo8859J = (this.f8596d.mo8853D() & 7) + 14;
            } else if (mo8880n != 443) {
                if (((mo8880n & (-256)) >> 8) != 1) {
                    abstractC1910k.mo7651l(1);
                    return 0;
                }
                int i2 = mo8880n & 255;
                C1970a c1970a = this.f8595c.get(i2);
                if (!this.f8598f) {
                    if (c1970a == null) {
                        AbstractC1999o abstractC1999o = null;
                        if (i2 == 189) {
                            abstractC1999o = new C1980g();
                        } else if ((i2 & 224) == 192) {
                            abstractC1999o = new C2013v();
                        } else {
                            if ((i2 & 240) == 224) {
                                abstractC1999o = new C2000p();
                                this.f8600h = true;
                                this.f8601i = abstractC1910k.getPosition();
                            }
                            if (abstractC1999o != null) {
                                abstractC1999o.mo7781e(this.f8603k, new AbstractC1987i0.C1991d(i2, LogType.UNEXP));
                                c1970a = new C1970a(abstractC1999o, this.f8594b);
                                this.f8595c.put(i2, c1970a);
                            }
                        }
                        this.f8599g = true;
                        this.f8601i = abstractC1910k.getPosition();
                        if (abstractC1999o != null) {
                        }
                    }
                    if (abstractC1910k.getPosition() > ((!this.f8599g || !this.f8600h) ? IRecordHandler.SUB_LEN : this.f8601i + IjkMediaMeta.AV_CH_TOP_FRONT_CENTER)) {
                        this.f8598f = true;
                        this.f8603k.mo7665o();
                    }
                }
                abstractC1910k.mo7653o(this.f8596d.mo8870d(), 0, 2);
                this.f8596d.mo8865P(0);
                int mo8859J2 = this.f8596d.mo8859J() + 6;
                if (c1970a == null) {
                    abstractC1910k.mo7651l(mo8859J2);
                } else {
                    this.f8596d.mo8861L(mo8859J2);
                    abstractC1910k.readFully(this.f8596d.mo8870d(), 0, mo8859J2);
                    this.f8596d.mo8865P(6);
                    c1970a.mo7769a(this.f8596d);
                    C2419b0 c2419b0 = this.f8596d;
                    c2419b0.mo8864O(c2419b0.mo8868b());
                }
                return 0;
            } else {
                abstractC1910k.mo7653o(this.f8596d.mo8870d(), 0, 2);
                this.f8596d.mo8865P(0);
                mo8859J = this.f8596d.mo8859J() + 6;
            }
            abstractC1910k.mo7651l(mo8859J);
            return 0;
        }
        return this.f8597e.mo7768g(abstractC1910k, c2041x);
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1899j
    public void release() {
    }
}
