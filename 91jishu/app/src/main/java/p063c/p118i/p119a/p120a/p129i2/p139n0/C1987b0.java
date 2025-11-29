package p063c.p118i.p119a.p120a.p129i2.p139n0;

import android.util.SparseArray;
import com.arialyy.aria.core.loader.IRecordHandler;
import com.p380uc.crashsdk.export.LogType;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1917j;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1928k;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1962l;
import p063c.p118i.p119a.p120a.p129i2.AbstractC2038o;
import p063c.p118i.p119a.p120a.p129i2.AbstractC2060y;
import p063c.p118i.p119a.p120a.p129i2.C2059x;
import p063c.p118i.p119a.p120a.p129i2.p139n0.AbstractC2005i0;
import p063c.p118i.p119a.p120a.p165p2.C2435a0;
import p063c.p118i.p119a.p120a.p165p2.C2437b0;
import p063c.p118i.p119a.p120a.p165p2.C2445f;
import p063c.p118i.p119a.p120a.p165p2.C2467m0;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: c.i.a.a.i2.n0.b0 */
/* loaded from: classes.dex */
public final class C1987b0 implements AbstractC1917j {

    /* renamed from: a */
    public static final AbstractC2038o f8599a = C1991d.f8620b;

    /* renamed from: b */
    private final C2467m0 f8600b;

    /* renamed from: c */
    private final SparseArray<C1988a> f8601c;

    /* renamed from: d */
    private final C2437b0 f8602d;

    /* renamed from: e */
    private final C1985a0 f8603e;

    /* renamed from: f */
    private boolean f8604f;

    /* renamed from: g */
    private boolean f8605g;

    /* renamed from: h */
    private boolean f8606h;

    /* renamed from: i */
    private long f8607i;

    /* renamed from: j */
    private C2035z f8608j;

    /* renamed from: k */
    private AbstractC1962l f8609k;

    /* renamed from: l */
    private boolean f8610l;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.i.a.a.i2.n0.b0$a */
    /* loaded from: classes.dex */
    public static final class C1988a {

        /* renamed from: a */
        private final AbstractC2017o f8611a;

        /* renamed from: b */
        private final C2467m0 f8612b;

        /* renamed from: c */
        private final C2435a0 f8613c = new C2435a0(new byte[64]);

        /* renamed from: d */
        private boolean f8614d;

        /* renamed from: e */
        private boolean f8615e;

        /* renamed from: f */
        private boolean f8616f;

        /* renamed from: g */
        private int f8617g;

        /* renamed from: h */
        private long f8618h;

        public C1988a(AbstractC2017o abstractC2017o, C2467m0 c2467m0) {
            this.f8611a = abstractC2017o;
            this.f8612b = c2467m0;
        }

        /* renamed from: b */
        private void m19118b() {
            this.f8613c.m17626r(8);
            this.f8614d = this.f8613c.m17637g();
            this.f8615e = this.f8613c.m17637g();
            this.f8613c.m17626r(6);
            this.f8617g = this.f8613c.m17636h(8);
        }

        /* renamed from: c */
        private void m19117c() {
            this.f8618h = 0L;
            if (this.f8614d) {
                this.f8613c.m17626r(4);
                this.f8613c.m17626r(1);
                this.f8613c.m17626r(1);
                long m17636h = (this.f8613c.m17636h(3) << 30) | (this.f8613c.m17636h(15) << 15) | this.f8613c.m17636h(15);
                this.f8613c.m17626r(1);
                if (!this.f8616f && this.f8615e) {
                    this.f8613c.m17626r(4);
                    this.f8613c.m17626r(1);
                    this.f8613c.m17626r(1);
                    this.f8613c.m17626r(1);
                    this.f8612b.m17487b((this.f8613c.m17636h(3) << 30) | (this.f8613c.m17636h(15) << 15) | this.f8613c.m17636h(15));
                    this.f8616f = true;
                }
                this.f8618h = this.f8612b.m17487b(m17636h);
            }
        }

        /* renamed from: a */
        public void m19119a(C2437b0 c2437b0) {
            c2437b0.m17598j(this.f8613c.f10397a, 0, 3);
            this.f8613c.m17628p(0);
            m19118b();
            c2437b0.m17598j(this.f8613c.f10397a, 0, this.f8617g);
            this.f8613c.m17628p(0);
            m19117c();
            this.f8611a.mo18973f(this.f8618h, 4);
            this.f8611a.mo18977b(c2437b0);
            this.f8611a.mo18975d();
        }

        /* renamed from: d */
        public void m19116d() {
            this.f8616f = false;
            this.f8611a.mo18976c();
        }
    }

    public C1987b0() {
        this(new C2467m0(0L));
    }

    public C1987b0(C2467m0 c2467m0) {
        this.f8600b = c2467m0;
        this.f8602d = new C2437b0(4096);
        this.f8601c = new SparseArray<>();
        this.f8603e = new C1985a0();
    }

    /* renamed from: a */
    public static /* synthetic */ AbstractC1917j[] m19121a() {
        return new AbstractC1917j[]{new C1987b0()};
    }

    @RequiresNonNull({"output"})
    /* renamed from: d */
    private void m19120d(long j) {
        AbstractC1962l abstractC1962l;
        AbstractC2060y c2062b;
        if (!this.f8610l) {
            this.f8610l = true;
            if (this.f8603e.m19132c() != -9223372036854775807L) {
                C2035z c2035z = new C2035z(this.f8603e.m19131d(), this.f8603e.m19132c(), j);
                this.f8608j = c2035z;
                abstractC1962l = this.f8609k;
                c2062b = c2035z.m19582b();
            } else {
                abstractC1962l = this.f8609k;
                c2062b = new AbstractC2060y.C2062b(this.f8603e.m19132c());
            }
            abstractC1962l.mo11902i(c2062b);
        }
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1917j
    /* renamed from: b */
    public void mo11861b(AbstractC1962l abstractC1962l) {
        this.f8609k = abstractC1962l;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1917j
    /* renamed from: c */
    public void mo11860c(long j, long j2) {
        if ((this.f8600b.m17484e() == -9223372036854775807L) || (this.f8600b.m17486c() != 0 && this.f8600b.m17486c() != j2)) {
            this.f8600b.m17482g();
            this.f8600b.m17481h(j2);
        }
        C2035z c2035z = this.f8608j;
        if (c2035z != null) {
            c2035z.m19576h(j2);
        }
        for (int i = 0; i < this.f8601c.size(); i++) {
            this.f8601c.valueAt(i).m19116d();
        }
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1917j
    /* renamed from: e */
    public boolean mo11858e(AbstractC1928k abstractC1928k) {
        byte[] bArr = new byte[14];
        abstractC1928k.mo18889o(bArr, 0, 14);
        if (442 == (((bArr[0] & 255) << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8) | (bArr[3] & 255)) && (bArr[4] & 196) == 68 && (bArr[6] & 4) == 4 && (bArr[8] & 4) == 4 && (bArr[9] & 1) == 1 && (bArr[12] & 3) == 3) {
            abstractC1928k.mo18895g(bArr[13] & 7);
            abstractC1928k.mo18889o(bArr, 0, 3);
            return 1 == ((((bArr[0] & 255) << 16) | ((bArr[1] & 255) << 8)) | (bArr[2] & 255));
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x00f8  */
    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1917j
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int mo11857g(AbstractC1928k abstractC1928k, C2059x c2059x) {
        int m17615J;
        C2445f.m17557h(this.f8609k);
        long mo18899b = abstractC1928k.mo18899b();
        int i = (mo18899b > (-1L) ? 1 : (mo18899b == (-1L) ? 0 : -1));
        if (!(i != 0) || this.f8603e.m19130e()) {
            m19120d(mo18899b);
            C2035z c2035z = this.f8608j;
            if (c2035z != null && c2035z.m19580d()) {
                return this.f8608j.m19581c(abstractC1928k, c2059x);
            }
            abstractC1928k.mo18892k();
            long mo18896f = i != 0 ? mo18899b - abstractC1928k.mo18896f() : -1L;
            if ((mo18896f != -1 && mo18896f < 4) || !abstractC1928k.mo18897e(this.f8602d.m17604d(), 0, 4, true)) {
                return -1;
            }
            this.f8602d.m17609P(0);
            int m17594n = this.f8602d.m17594n();
            if (m17594n == 441) {
                return -1;
            }
            if (m17594n == 442) {
                abstractC1928k.mo18889o(this.f8602d.m17604d(), 0, 10);
                this.f8602d.m17609P(9);
                m17615J = (this.f8602d.m17621D() & 7) + 14;
            } else if (m17594n != 443) {
                if (((m17594n & (-256)) >> 8) != 1) {
                    abstractC1928k.mo18891l(1);
                    return 0;
                }
                int i2 = m17594n & 255;
                C1988a c1988a = this.f8601c.get(i2);
                if (!this.f8604f) {
                    if (c1988a == null) {
                        AbstractC2017o abstractC2017o = null;
                        if (i2 == 189) {
                            abstractC2017o = new C1998g();
                        } else if ((i2 & 224) == 192) {
                            abstractC2017o = new C2031v();
                        } else {
                            if ((i2 & 240) == 224) {
                                abstractC2017o = new C2018p();
                                this.f8606h = true;
                                this.f8607i = abstractC1928k.getPosition();
                            }
                            if (abstractC2017o != null) {
                                abstractC2017o.mo18974e(this.f8609k, new AbstractC2005i0.C2009d(i2, LogType.UNEXP));
                                c1988a = new C1988a(abstractC2017o, this.f8600b);
                                this.f8601c.put(i2, c1988a);
                            }
                        }
                        this.f8605g = true;
                        this.f8607i = abstractC1928k.getPosition();
                        if (abstractC2017o != null) {
                        }
                    }
                    if (abstractC1928k.getPosition() > ((!this.f8605g || !this.f8606h) ? IRecordHandler.SUB_LEN : this.f8607i + IjkMediaMeta.AV_CH_TOP_FRONT_CENTER)) {
                        this.f8604f = true;
                        this.f8609k.mo11894o();
                    }
                }
                abstractC1928k.mo18889o(this.f8602d.m17604d(), 0, 2);
                this.f8602d.m17609P(0);
                int m17615J2 = this.f8602d.m17615J() + 6;
                if (c1988a == null) {
                    abstractC1928k.mo18891l(m17615J2);
                } else {
                    this.f8602d.m17613L(m17615J2);
                    abstractC1928k.readFully(this.f8602d.m17604d(), 0, m17615J2);
                    this.f8602d.m17609P(6);
                    c1988a.m19119a(this.f8602d);
                    C2437b0 c2437b0 = this.f8602d;
                    c2437b0.m17610O(c2437b0.m17606b());
                }
                return 0;
            } else {
                abstractC1928k.mo18889o(this.f8602d.m17604d(), 0, 2);
                this.f8602d.m17609P(0);
                m17615J = this.f8602d.m17615J() + 6;
            }
            abstractC1928k.mo18891l(m17615J);
            return 0;
        }
        return this.f8603e.m19128g(abstractC1928k, c2059x);
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1917j
    public void release() {
    }
}
