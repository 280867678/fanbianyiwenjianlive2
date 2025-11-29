package p063c.p118i.p119a.p120a.p122c2;

import android.annotation.SuppressLint;
import android.content.Context;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Handler;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p063c.p118i.p119a.p120a.AbstractC2497q1;
import p063c.p118i.p119a.p120a.C2066j1;
import p063c.p118i.p119a.p120a.C2502r1;
import p063c.p118i.p119a.p120a.C2521v0;
import p063c.p118i.p119a.p120a.C2526w0;
import p063c.p118i.p119a.p120a.p122c2.AbstractC1723s;
import p063c.p118i.p119a.p120a.p122c2.AbstractC1725t;
import p063c.p118i.p119a.p120a.p124e2.C1766f;
import p063c.p118i.p119a.p120a.p124e2.C1768g;
import p063c.p118i.p119a.p120a.p141j2.AbstractC2087q;
import p063c.p118i.p119a.p120a.p141j2.AbstractC2092t;
import p063c.p118i.p119a.p120a.p141j2.AbstractC2094u;
import p063c.p118i.p119a.p120a.p141j2.C2091s;
import p063c.p118i.p119a.p120a.p141j2.C2095v;
import p063c.p118i.p119a.p120a.p141j2.C2103w;
import p063c.p118i.p119a.p120a.p165p2.AbstractC2487w;
import p063c.p118i.p119a.p120a.p165p2.C2445f;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;
import p063c.p118i.p119a.p120a.p165p2.C2488x;
import tv.danmaku.ijk.media.player.misc.IMediaFormat;

/* renamed from: c.i.a.a.c2.c0 */
/* loaded from: classes.dex */
public class C1686c0 extends AbstractC2092t implements AbstractC2487w {

    /* renamed from: K0 */
    private final Context f7385K0;

    /* renamed from: L0 */
    private final AbstractC1723s.C1724a f7386L0;

    /* renamed from: M0 */
    private final AbstractC1725t f7387M0;

    /* renamed from: N0 */
    private int f7388N0;

    /* renamed from: O0 */
    private boolean f7389O0;

    /* renamed from: P0 */
    private C2521v0 f7390P0;

    /* renamed from: Q0 */
    private long f7391Q0;

    /* renamed from: R0 */
    private boolean f7392R0;

    /* renamed from: S0 */
    private boolean f7393S0;

    /* renamed from: T0 */
    private boolean f7394T0;

    /* renamed from: U0 */
    private boolean f7395U0;

    /* renamed from: V0 */
    private AbstractC2497q1.AbstractC2498a f7396V0;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.i.a.a.c2.c0$b */
    /* loaded from: classes.dex */
    public final class C1688b implements AbstractC1725t.AbstractC1728c {
        private C1688b() {
            C1686c0.this = r1;
        }

        @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1725t.AbstractC1728c
        /* renamed from: a */
        public void mo20046a(long j) {
            C1686c0.this.f7386L0.m20048y(j);
        }

        @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1725t.AbstractC1728c
        /* renamed from: b */
        public void mo20045b(int i, long j, long j2) {
            C1686c0.this.f7386L0.m20073A(i, j, j2);
        }

        @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1725t.AbstractC1728c
        /* renamed from: c */
        public void mo20044c(long j) {
            if (C1686c0.this.f7396V0 != null) {
                C1686c0.this.f7396V0.mo17068b(j);
            }
        }

        @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1725t.AbstractC1728c
        /* renamed from: d */
        public void mo20043d() {
            C1686c0.this.m20173t1();
        }

        @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1725t.AbstractC1728c
        /* renamed from: e */
        public void mo20042e() {
            if (C1686c0.this.f7396V0 != null) {
                C1686c0.this.f7396V0.mo17069a();
            }
        }

        @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1725t.AbstractC1728c
        public void onAudioSinkError(Exception exc) {
            C1686c0.this.f7386L0.m20072a(exc);
        }

        @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1725t.AbstractC1728c
        public void onSkipSilenceEnabledChanged(boolean z) {
            C1686c0.this.f7386L0.m20047z(z);
        }
    }

    public C1686c0(Context context, AbstractC2087q.AbstractC2088a abstractC2088a, AbstractC2094u abstractC2094u, boolean z, Handler handler, AbstractC1723s abstractC1723s, AbstractC1725t abstractC1725t) {
        super(1, abstractC2088a, abstractC2094u, z, 44100.0f);
        this.f7385K0 = context.getApplicationContext();
        this.f7387M0 = abstractC1725t;
        this.f7386L0 = new AbstractC1723s.C1724a(handler, abstractC1723s);
        abstractC1725t.mo19939p(new C1688b());
    }

    public C1686c0(Context context, AbstractC2094u abstractC2094u, boolean z, Handler handler, AbstractC1723s abstractC1723s, AbstractC1725t abstractC1725t) {
        this(context, AbstractC2087q.AbstractC2088a.f9099a, abstractC2094u, z, handler, abstractC1723s, abstractC1725t);
    }

    /* renamed from: o1 */
    private static boolean m20178o1(String str) {
        if (C2476p0.f10472a < 24 && "OMX.SEC.aac.dec".equals(str) && "samsung".equals(C2476p0.f10474c)) {
            String str2 = C2476p0.f10473b;
            if (str2.startsWith("zeroflte") || str2.startsWith("herolte") || str2.startsWith("heroqlte")) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: p1 */
    private static boolean m20177p1() {
        if (C2476p0.f10472a == 23) {
            String str = C2476p0.f10475d;
            if ("ZTE B2017G".equals(str) || "AXON 7 mini".equals(str)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: q1 */
    private int m20176q1(C2091s c2091s, C2521v0 c2521v0) {
        int i;
        if (!"OMX.google.raw.decoder".equals(c2091s.f9102a) || (i = C2476p0.f10472a) >= 24 || (i == 23 && C2476p0.m17366s0(this.f7385K0))) {
            return c2521v0.f10669m;
        }
        return -1;
    }

    /* renamed from: u1 */
    private void m20172u1() {
        long mo19955h = this.f7387M0.mo19955h(mo10938b());
        if (mo19955h != Long.MIN_VALUE) {
            if (!this.f7393S0) {
                mo19955h = Math.max(this.f7391Q0, mo19955h);
            }
            this.f7391Q0 = mo19955h;
            this.f7393S0 = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p063c.p118i.p119a.p120a.p141j2.AbstractC2092t, p063c.p118i.p119a.p120a.AbstractC1851h0
    /* renamed from: D */
    public void mo10889D() {
        this.f7394T0 = true;
        try {
            this.f7387M0.flush();
            try {
                super.mo10889D();
            } finally {
            }
        } catch (Throwable th) {
            try {
                super.mo10889D();
                throw th;
            } finally {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p063c.p118i.p119a.p120a.p141j2.AbstractC2092t, p063c.p118i.p119a.p120a.AbstractC1851h0
    /* renamed from: E */
    public void mo10887E(boolean z, boolean z2) {
        super.mo10887E(z, z2);
        this.f7386L0.m20068e(this.f9125G0);
        if (m19604y().f10646b) {
            this.f7387M0.mo19945m();
        } else {
            this.f7387M0.mo19953i();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p063c.p118i.p119a.p120a.p141j2.AbstractC2092t, p063c.p118i.p119a.p120a.AbstractC1851h0
    /* renamed from: F */
    public void mo10885F(long j, boolean z) {
        super.mo10885F(j, z);
        if (this.f7395U0) {
            this.f7387M0.mo19933s();
        } else {
            this.f7387M0.flush();
        }
        this.f7391Q0 = j;
        this.f7392R0 = true;
        this.f7393S0 = true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p063c.p118i.p119a.p120a.p141j2.AbstractC2092t, p063c.p118i.p119a.p120a.AbstractC1851h0
    /* renamed from: G */
    public void mo10883G() {
        try {
            super.mo10883G();
        } finally {
            if (this.f7394T0) {
                this.f7394T0 = false;
                this.f7387M0.reset();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p063c.p118i.p119a.p120a.p141j2.AbstractC2092t, p063c.p118i.p119a.p120a.AbstractC1851h0
    /* renamed from: H */
    public void mo10881H() {
        super.mo10881H();
        this.f7387M0.mo19943n();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p063c.p118i.p119a.p120a.p141j2.AbstractC2092t, p063c.p118i.p119a.p120a.AbstractC1851h0
    /* renamed from: I */
    public void mo10879I() {
        m20172u1();
        this.f7387M0.pause();
        super.mo10879I();
    }

    @Override // p063c.p118i.p119a.p120a.p141j2.AbstractC2092t
    /* renamed from: I0 */
    protected void mo10878I0(String str, long j, long j2) {
        this.f7386L0.m20071b(str, j, j2);
    }

    @Override // p063c.p118i.p119a.p120a.p141j2.AbstractC2092t
    /* renamed from: J0 */
    protected void mo10876J0(String str) {
        this.f7386L0.m20070c(str);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p063c.p118i.p119a.p120a.p141j2.AbstractC2092t
    /* renamed from: K0 */
    public C1768g mo10874K0(C2526w0 c2526w0) {
        C1768g mo10874K0 = super.mo10874K0(c2526w0);
        this.f7386L0.m20067f(c2526w0.f10722b, mo10874K0);
        return mo10874K0;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0091 A[LOOP:0: B:24:0x008d->B:26:0x0091, LOOP_END] */
    @Override // p063c.p118i.p119a.p120a.p141j2.AbstractC2092t
    /* renamed from: L0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected void mo10872L0(C2521v0 c2521v0, MediaFormat mediaFormat) {
        int i;
        int i2;
        int i3;
        C2521v0 c2521v02 = this.f7390P0;
        int[] iArr = null;
        if (c2521v02 != null) {
            c2521v0 = c2521v02;
        } else if (m18739o0() != null) {
            if (!"audio/raw".equals(c2521v0.f10668l)) {
                if (C2476p0.f10472a >= 24 && mediaFormat.containsKey("pcm-encoding")) {
                    i = mediaFormat.getInteger("pcm-encoding");
                } else if (mediaFormat.containsKey("v-bits-per-sample")) {
                    i = C2476p0.m17407Y(mediaFormat.getInteger("v-bits-per-sample"));
                } else if (!"audio/raw".equals(c2521v0.f10668l)) {
                    i = 2;
                }
                C2521v0 m17038E = new C2521v0.C2523b().m17007e0("audio/raw").m17018Y(i).m17030M(c2521v0.f10652B).m17029N(c2521v0.f10653C).m17035H(mediaFormat.getInteger("channel-count")).m17005f0(mediaFormat.getInteger("sample-rate")).m17038E();
                if (this.f7389O0 && m17038E.f10681y == 6 && (i2 = c2521v0.f10681y) < 6) {
                    iArr = new int[i2];
                    for (i3 = 0; i3 < c2521v0.f10681y; i3++) {
                        iArr[i3] = i3;
                    }
                }
                c2521v0 = m17038E;
            }
            i = c2521v0.f10651A;
            C2521v0 m17038E2 = new C2521v0.C2523b().m17007e0("audio/raw").m17018Y(i).m17030M(c2521v0.f10652B).m17029N(c2521v0.f10653C).m17035H(mediaFormat.getInteger("channel-count")).m17005f0(mediaFormat.getInteger("sample-rate")).m17038E();
            if (this.f7389O0) {
                iArr = new int[i2];
                while (i3 < c2521v0.f10681y) {
                }
            }
            c2521v0 = m17038E2;
        }
        try {
            this.f7387M0.mo19935r(c2521v0, 0, iArr);
        } catch (AbstractC1725t.C1726a e) {
            throw m19606w(e, e.f7531a);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p063c.p118i.p119a.p120a.p141j2.AbstractC2092t
    /* renamed from: N0 */
    public void mo10868N0() {
        super.mo10868N0();
        this.f7387M0.mo19949k();
    }

    @Override // p063c.p118i.p119a.p120a.p141j2.AbstractC2092t
    /* renamed from: O */
    protected C1768g mo10866O(C2091s c2091s, C2521v0 c2521v0, C2521v0 c2521v02) {
        C1768g m18813e = c2091s.m18813e(c2521v0, c2521v02);
        int i = m18813e.f7741e;
        if (m20176q1(c2091s, c2521v02) > this.f7388N0) {
            i |= 64;
        }
        int i2 = i;
        return new C1768g(c2091s.f9102a, c2521v0, c2521v02, i2 != 0 ? 0 : m18813e.f7740d, i2);
    }

    @Override // p063c.p118i.p119a.p120a.p141j2.AbstractC2092t
    /* renamed from: O0 */
    protected void mo10865O0(C1766f c1766f) {
        if (!this.f7392R0 || c1766f.m19844j()) {
            return;
        }
        if (Math.abs(c1766f.f7731e - this.f7391Q0) > 500000) {
            this.f7391Q0 = c1766f.f7731e;
        }
        this.f7392R0 = false;
    }

    @Override // p063c.p118i.p119a.p120a.p141j2.AbstractC2092t
    /* renamed from: Q0 */
    protected boolean mo10862Q0(long j, long j2, AbstractC2087q abstractC2087q, ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, C2521v0 c2521v0) {
        C2445f.m17560e(byteBuffer);
        if (this.f7390P0 != null && (i2 & 2) != 0) {
            ((AbstractC2087q) C2445f.m17560e(abstractC2087q)).mo18667i(i, false);
            return true;
        } else if (z) {
            if (abstractC2087q != null) {
                abstractC2087q.mo18667i(i, false);
            }
            this.f9125G0.f7722f += i3;
            this.f7387M0.mo19949k();
            return true;
        } else {
            try {
                if (!this.f7387M0.mo19941o(byteBuffer, j3, i3)) {
                    return false;
                }
                if (abstractC2087q != null) {
                    abstractC2087q.mo18667i(i, false);
                }
                this.f9125G0.f7721e += i3;
                return true;
            } catch (AbstractC1725t.C1727b e) {
                throw m19605x(e, e.f7534c, e.f7533b);
            } catch (AbstractC1725t.C1729d e2) {
                throw m19605x(e2, c2521v0, e2.f7536b);
            }
        }
    }

    @Override // p063c.p118i.p119a.p120a.p141j2.AbstractC2092t
    /* renamed from: V0 */
    protected void mo18769V0() {
        try {
            this.f7387M0.mo19961e();
        } catch (AbstractC1725t.C1729d e) {
            throw m19605x(e, e.f7537c, e.f7536b);
        }
    }

    @Override // p063c.p118i.p119a.p120a.p141j2.AbstractC2092t
    /* renamed from: Y */
    protected void mo10852Y(C2091s c2091s, AbstractC2087q abstractC2087q, C2521v0 c2521v0, MediaCrypto mediaCrypto, float f) {
        this.f7388N0 = m20175r1(c2091s, c2521v0, m19610B());
        this.f7389O0 = m20178o1(c2091s.f9102a);
        boolean z = false;
        abstractC2087q.mo18675a(m20174s1(c2521v0, c2091s.f9104c, this.f7388N0, f), null, mediaCrypto, 0);
        if ("audio/raw".equals(c2091s.f9103b) && !"audio/raw".equals(c2521v0.f10668l)) {
            z = true;
        }
        if (!z) {
            c2521v0 = null;
        }
        this.f7390P0 = c2521v0;
    }

    @Override // p063c.p118i.p119a.p120a.p141j2.AbstractC2092t, p063c.p118i.p119a.p120a.AbstractC2497q1
    /* renamed from: b */
    public boolean mo10938b() {
        return super.mo10938b() && this.f7387M0.mo19967b();
    }

    @Override // p063c.p118i.p119a.p120a.p165p2.AbstractC2487w
    /* renamed from: c */
    public C2066j1 mo17290c() {
        return this.f7387M0.mo19965c();
    }

    @Override // p063c.p118i.p119a.p120a.p165p2.AbstractC2487w
    /* renamed from: d */
    public void mo17289d(C2066j1 c2066j1) {
        this.f7387M0.mo19963d(c2066j1);
    }

    @Override // p063c.p118i.p119a.p120a.p141j2.AbstractC2092t
    /* renamed from: g1 */
    protected boolean mo18751g1(C2521v0 c2521v0) {
        return this.f7387M0.mo19969a(c2521v0);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2497q1, p063c.p118i.p119a.p120a.AbstractC2513s1
    public String getName() {
        return "MediaCodecAudioRenderer";
    }

    @Override // p063c.p118i.p119a.p120a.p141j2.AbstractC2092t
    /* renamed from: h1 */
    protected int mo10847h1(AbstractC2094u abstractC2094u, C2521v0 c2521v0) {
        if (!C2488x.m17272p(c2521v0.f10668l)) {
            return C2502r1.m17188a(0);
        }
        int i = C2476p0.f10472a >= 21 ? 32 : 0;
        boolean z = c2521v0.f10655G != null;
        boolean m18748i1 = AbstractC2092t.m18748i1(c2521v0);
        int i2 = 8;
        int i3 = 4;
        if (m18748i1 && this.f7387M0.mo19969a(c2521v0) && (!z || C2095v.m18697q() != null)) {
            return C2502r1.m17187b(4, 8, i);
        }
        if ((!"audio/raw".equals(c2521v0.f10668l) || this.f7387M0.mo19969a(c2521v0)) && this.f7387M0.mo19969a(C2476p0.m17405Z(2, c2521v0.f10681y, c2521v0.f10682z))) {
            List<C2091s> mo10835t0 = mo10835t0(abstractC2094u, c2521v0, false);
            if (mo10835t0.isEmpty()) {
                return C2502r1.m17188a(1);
            }
            if (!m18748i1) {
                return C2502r1.m17188a(2);
            }
            C2091s c2091s = mo10835t0.get(0);
            boolean m18805m = c2091s.m18805m(c2521v0);
            if (m18805m && c2091s.m18803o(c2521v0)) {
                i2 = 16;
            }
            if (!m18805m) {
                i3 = 3;
            }
            return C2502r1.m17187b(i3, i2, i);
        }
        return C2502r1.m17188a(1);
    }

    @Override // p063c.p118i.p119a.p120a.p141j2.AbstractC2092t, p063c.p118i.p119a.p120a.AbstractC2497q1
    public boolean isReady() {
        return this.f7387M0.mo19959f() || super.isReady();
    }

    @Override // p063c.p118i.p119a.p120a.p165p2.AbstractC2487w
    /* renamed from: j */
    public long mo17288j() {
        if (getState() == 2) {
            m20172u1();
        }
        return this.f7391Q0;
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC1851h0, p063c.p118i.p119a.p120a.C2309n1.AbstractC2311b
    /* renamed from: p */
    public void mo10842p(int i, Object obj) {
        if (i == 2) {
            this.f7387M0.mo19947l(((Float) obj).floatValue());
        } else if (i == 3) {
            this.f7387M0.mo19951j((C1714n) obj);
        } else if (i == 5) {
            this.f7387M0.mo19931u((C1734w) obj);
        } else {
            switch (i) {
                case 101:
                    this.f7387M0.mo19932t(((Boolean) obj).booleanValue());
                    return;
                case 102:
                    this.f7387M0.mo19957g(((Integer) obj).intValue());
                    return;
                case 103:
                    this.f7396V0 = (AbstractC2497q1.AbstractC2498a) obj;
                    return;
                default:
                    super.mo10842p(i, obj);
                    return;
            }
        }
    }

    @Override // p063c.p118i.p119a.p120a.p141j2.AbstractC2092t
    /* renamed from: r0 */
    protected float mo10838r0(float f, C2521v0 c2521v0, C2521v0[] c2521v0Arr) {
        int i = -1;
        for (C2521v0 c2521v02 : c2521v0Arr) {
            int i2 = c2521v02.f10682z;
            if (i2 != -1) {
                i = Math.max(i, i2);
            }
        }
        if (i == -1) {
            return -1.0f;
        }
        return f * i;
    }

    /* renamed from: r1 */
    protected int m20175r1(C2091s c2091s, C2521v0 c2521v0, C2521v0[] c2521v0Arr) {
        int m20176q1 = m20176q1(c2091s, c2521v0);
        if (c2521v0Arr.length == 1) {
            return m20176q1;
        }
        for (C2521v0 c2521v02 : c2521v0Arr) {
            if (c2091s.m18813e(c2521v0, c2521v02).f7740d != 0) {
                m20176q1 = Math.max(m20176q1, m20176q1(c2091s, c2521v02));
            }
        }
        return m20176q1;
    }

    @SuppressLint({"InlinedApi"})
    /* renamed from: s1 */
    protected MediaFormat m20174s1(C2521v0 c2521v0, String str, int i, float f) {
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString(IMediaFormat.KEY_MIME, str);
        mediaFormat.setInteger("channel-count", c2521v0.f10681y);
        mediaFormat.setInteger("sample-rate", c2521v0.f10682z);
        C2103w.m18676e(mediaFormat, c2521v0.f10670n);
        C2103w.m18677d(mediaFormat, "max-input-size", i);
        int i2 = C2476p0.f10472a;
        if (i2 >= 23) {
            mediaFormat.setInteger("priority", 0);
            if (f != -1.0f && !m20177p1()) {
                mediaFormat.setFloat("operating-rate", f);
            }
        }
        if (i2 <= 28 && "audio/ac4".equals(c2521v0.f10668l)) {
            mediaFormat.setInteger("ac4-is-sync", 1);
        }
        if (i2 >= 24 && this.f7387M0.mo19937q(C2476p0.m17405Z(4, c2521v0.f10681y, c2521v0.f10682z)) == 2) {
            mediaFormat.setInteger("pcm-encoding", 4);
        }
        return mediaFormat;
    }

    @Override // p063c.p118i.p119a.p120a.p141j2.AbstractC2092t
    /* renamed from: t0 */
    protected List<C2091s> mo10835t0(AbstractC2094u abstractC2094u, C2521v0 c2521v0, boolean z) {
        C2091s m18697q;
        String str = c2521v0.f10668l;
        if (str == null) {
            return Collections.emptyList();
        }
        if (this.f7387M0.mo19969a(c2521v0) && (m18697q = C2095v.m18697q()) != null) {
            return Collections.singletonList(m18697q);
        }
        List<C2091s> m18698p = C2095v.m18698p(abstractC2094u.mo18727a(str, z, false), c2521v0);
        if ("audio/eac3-joc".equals(str)) {
            ArrayList arrayList = new ArrayList(m18698p);
            arrayList.addAll(abstractC2094u.mo18727a("audio/eac3", z, false));
            m18698p = arrayList;
        }
        return Collections.unmodifiableList(m18698p);
    }

    /* renamed from: t1 */
    protected void m20173t1() {
        this.f7393S0 = true;
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC1851h0, p063c.p118i.p119a.p120a.AbstractC2497q1
    /* renamed from: v */
    public AbstractC2487w mo17239v() {
        return this;
    }
}
