package p063c.p120j.p121a.p122a.p124c2;

import android.annotation.SuppressLint;
import android.content.Context;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Handler;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p063c.p120j.p121a.p122a.AbstractC2521q1;
import p063c.p120j.p121a.p122a.C2090j1;
import p063c.p120j.p121a.p122a.C2526r1;
import p063c.p120j.p121a.p122a.C2545v0;
import p063c.p120j.p121a.p122a.C2550w0;
import p063c.p120j.p121a.p122a.p124c2.AbstractC1747s;
import p063c.p120j.p121a.p122a.p124c2.AbstractC1749t;
import p063c.p120j.p121a.p122a.p126e2.C1790f;
import p063c.p120j.p121a.p122a.p126e2.C1792g;
import p063c.p120j.p121a.p122a.p143j2.AbstractC2111q;
import p063c.p120j.p121a.p122a.p143j2.AbstractC2116t;
import p063c.p120j.p121a.p122a.p143j2.AbstractC2118u;
import p063c.p120j.p121a.p122a.p143j2.C2115s;
import p063c.p120j.p121a.p122a.p143j2.C2119v;
import p063c.p120j.p121a.p122a.p143j2.C2127w;
import p063c.p120j.p121a.p122a.p167p2.AbstractC2511w;
import p063c.p120j.p121a.p122a.p167p2.C2469f;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;
import p063c.p120j.p121a.p122a.p167p2.C2512x;
import tv.danmaku.ijk.media.player.misc.IMediaFormat;

/* renamed from: c.j.a.a.c2.c0 */
/* loaded from: classes.dex */
public class C1710c0 extends AbstractC2116t implements AbstractC2511w {

    /* renamed from: K0 */
    private final Context f7413K0;

    /* renamed from: L0 */
    private final AbstractC1747s.C1748a f7414L0;

    /* renamed from: M0 */
    private final AbstractC1749t f7415M0;

    /* renamed from: N0 */
    private int f7416N0;

    /* renamed from: O0 */
    private boolean f7417O0;

    /* renamed from: P0 */
    private C2545v0 f7418P0;

    /* renamed from: Q0 */
    private long f7419Q0;

    /* renamed from: R0 */
    private boolean f7420R0;

    /* renamed from: S0 */
    private boolean f7421S0;

    /* renamed from: T0 */
    private boolean f7422T0;

    /* renamed from: U0 */
    private boolean f7423U0;

    /* renamed from: V0 */
    private AbstractC2521q1.AbstractC2522a f7424V0;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.j.a.a.c2.c0$b */
    /* loaded from: classes.dex */
    public final class C1712b implements AbstractC1749t.AbstractC1752c {
        private C1712b() {
            C1710c0.this = r1;
        }

        @Override // p063c.p120j.p121a.p122a.p124c2.AbstractC1749t.AbstractC1752c
        /* renamed from: a */
        public void mo21053a(long j) {
            C1710c0.this.f7414L0.m21055y(j);
        }

        @Override // p063c.p120j.p121a.p122a.p124c2.AbstractC1749t.AbstractC1752c
        /* renamed from: b */
        public void mo21052b(int i, long j, long j2) {
            C1710c0.this.f7414L0.m21080A(i, j, j2);
        }

        @Override // p063c.p120j.p121a.p122a.p124c2.AbstractC1749t.AbstractC1752c
        /* renamed from: c */
        public void mo21051c(long j) {
            if (C1710c0.this.f7424V0 != null) {
                C1710c0.this.f7424V0.mo18075b(j);
            }
        }

        @Override // p063c.p120j.p121a.p122a.p124c2.AbstractC1749t.AbstractC1752c
        /* renamed from: d */
        public void mo21050d() {
            C1710c0.this.m21180t1();
        }

        @Override // p063c.p120j.p121a.p122a.p124c2.AbstractC1749t.AbstractC1752c
        /* renamed from: e */
        public void mo21049e() {
            if (C1710c0.this.f7424V0 != null) {
                C1710c0.this.f7424V0.mo18076a();
            }
        }

        @Override // p063c.p120j.p121a.p122a.p124c2.AbstractC1749t.AbstractC1752c
        public void onAudioSinkError(Exception exc) {
            C1710c0.this.f7414L0.m21079a(exc);
        }

        @Override // p063c.p120j.p121a.p122a.p124c2.AbstractC1749t.AbstractC1752c
        public void onSkipSilenceEnabledChanged(boolean z) {
            C1710c0.this.f7414L0.m21054z(z);
        }
    }

    public C1710c0(Context context, AbstractC2111q.AbstractC2112a abstractC2112a, AbstractC2118u abstractC2118u, boolean z, Handler handler, AbstractC1747s abstractC1747s, AbstractC1749t abstractC1749t) {
        super(1, abstractC2112a, abstractC2118u, z, 44100.0f);
        this.f7413K0 = context.getApplicationContext();
        this.f7415M0 = abstractC1749t;
        this.f7414L0 = new AbstractC1747s.C1748a(handler, abstractC1747s);
        abstractC1749t.mo20946p(new C1712b());
    }

    public C1710c0(Context context, AbstractC2118u abstractC2118u, boolean z, Handler handler, AbstractC1747s abstractC1747s, AbstractC1749t abstractC1749t) {
        this(context, AbstractC2111q.AbstractC2112a.f9127a, abstractC2118u, z, handler, abstractC1747s, abstractC1749t);
    }

    /* renamed from: o1 */
    private static boolean m21185o1(String str) {
        if (C2500p0.f10500a < 24 && "OMX.SEC.aac.dec".equals(str) && "samsung".equals(C2500p0.f10502c)) {
            String str2 = C2500p0.f10501b;
            if (str2.startsWith("zeroflte") || str2.startsWith("herolte") || str2.startsWith("heroqlte")) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: p1 */
    private static boolean m21184p1() {
        if (C2500p0.f10500a == 23) {
            String str = C2500p0.f10503d;
            if ("ZTE B2017G".equals(str) || "AXON 7 mini".equals(str)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: q1 */
    private int m21183q1(C2115s c2115s, C2545v0 c2545v0) {
        int i;
        if (!"OMX.google.raw.decoder".equals(c2115s.f9130a) || (i = C2500p0.f10500a) >= 24 || (i == 23 && C2500p0.m18373s0(this.f7413K0))) {
            return c2545v0.f10697m;
        }
        return -1;
    }

    /* renamed from: u1 */
    private void m21179u1() {
        long mo20962h = this.f7415M0.mo20962h(mo11848b());
        if (mo20962h != Long.MIN_VALUE) {
            if (!this.f7421S0) {
                mo20962h = Math.max(this.f7419Q0, mo20962h);
            }
            this.f7419Q0 = mo20962h;
            this.f7421S0 = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p063c.p120j.p121a.p122a.p143j2.AbstractC2116t, p063c.p120j.p121a.p122a.AbstractC1875h0
    /* renamed from: D */
    public void mo11799D() {
        this.f7422T0 = true;
        try {
            this.f7415M0.flush();
            try {
                super.mo11799D();
            } finally {
            }
        } catch (Throwable th) {
            try {
                super.mo11799D();
                throw th;
            } finally {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p063c.p120j.p121a.p122a.p143j2.AbstractC2116t, p063c.p120j.p121a.p122a.AbstractC1875h0
    /* renamed from: E */
    public void mo11797E(boolean z, boolean z2) {
        super.mo11797E(z, z2);
        this.f7414L0.m21075e(this.f9153G0);
        if (m20611y().f10674b) {
            this.f7415M0.mo20952m();
        } else {
            this.f7415M0.mo20960i();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p063c.p120j.p121a.p122a.p143j2.AbstractC2116t, p063c.p120j.p121a.p122a.AbstractC1875h0
    /* renamed from: F */
    public void mo11795F(long j, boolean z) {
        super.mo11795F(j, z);
        if (this.f7423U0) {
            this.f7415M0.mo20940s();
        } else {
            this.f7415M0.flush();
        }
        this.f7419Q0 = j;
        this.f7420R0 = true;
        this.f7421S0 = true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p063c.p120j.p121a.p122a.p143j2.AbstractC2116t, p063c.p120j.p121a.p122a.AbstractC1875h0
    /* renamed from: G */
    public void mo11793G() {
        try {
            super.mo11793G();
        } finally {
            if (this.f7422T0) {
                this.f7422T0 = false;
                this.f7415M0.reset();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p063c.p120j.p121a.p122a.p143j2.AbstractC2116t, p063c.p120j.p121a.p122a.AbstractC1875h0
    /* renamed from: H */
    public void mo11791H() {
        super.mo11791H();
        this.f7415M0.mo20950n();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p063c.p120j.p121a.p122a.p143j2.AbstractC2116t, p063c.p120j.p121a.p122a.AbstractC1875h0
    /* renamed from: I */
    public void mo11789I() {
        m21179u1();
        this.f7415M0.pause();
        super.mo11789I();
    }

    @Override // p063c.p120j.p121a.p122a.p143j2.AbstractC2116t
    /* renamed from: I0 */
    protected void mo11788I0(String str, long j, long j2) {
        this.f7414L0.m21078b(str, j, j2);
    }

    @Override // p063c.p120j.p121a.p122a.p143j2.AbstractC2116t
    /* renamed from: J0 */
    protected void mo11786J0(String str) {
        this.f7414L0.m21077c(str);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p063c.p120j.p121a.p122a.p143j2.AbstractC2116t
    /* renamed from: K0 */
    public C1792g mo11784K0(C2550w0 c2550w0) {
        C1792g mo11784K0 = super.mo11784K0(c2550w0);
        this.f7414L0.m21074f(c2550w0.f10750b, mo11784K0);
        return mo11784K0;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0091 A[LOOP:0: B:24:0x008d->B:26:0x0091, LOOP_END] */
    @Override // p063c.p120j.p121a.p122a.p143j2.AbstractC2116t
    /* renamed from: L0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected void mo11782L0(C2545v0 c2545v0, MediaFormat mediaFormat) {
        int i;
        int i2;
        int i3;
        C2545v0 c2545v02 = this.f7418P0;
        int[] iArr = null;
        if (c2545v02 != null) {
            c2545v0 = c2545v02;
        } else if (m19746o0() != null) {
            if (!"audio/raw".equals(c2545v0.f10696l)) {
                if (C2500p0.f10500a >= 24 && mediaFormat.containsKey("pcm-encoding")) {
                    i = mediaFormat.getInteger("pcm-encoding");
                } else if (mediaFormat.containsKey("v-bits-per-sample")) {
                    i = C2500p0.m18414Y(mediaFormat.getInteger("v-bits-per-sample"));
                } else if (!"audio/raw".equals(c2545v0.f10696l)) {
                    i = 2;
                }
                C2545v0 m18045E = new C2545v0.C2547b().m18014e0("audio/raw").m18025Y(i).m18037M(c2545v0.f10680B).m18036N(c2545v0.f10681C).m18042H(mediaFormat.getInteger("channel-count")).m18012f0(mediaFormat.getInteger("sample-rate")).m18045E();
                if (this.f7417O0 && m18045E.f10709y == 6 && (i2 = c2545v0.f10709y) < 6) {
                    iArr = new int[i2];
                    for (i3 = 0; i3 < c2545v0.f10709y; i3++) {
                        iArr[i3] = i3;
                    }
                }
                c2545v0 = m18045E;
            }
            i = c2545v0.f10679A;
            C2545v0 m18045E2 = new C2545v0.C2547b().m18014e0("audio/raw").m18025Y(i).m18037M(c2545v0.f10680B).m18036N(c2545v0.f10681C).m18042H(mediaFormat.getInteger("channel-count")).m18012f0(mediaFormat.getInteger("sample-rate")).m18045E();
            if (this.f7417O0) {
                iArr = new int[i2];
                while (i3 < c2545v0.f10709y) {
                }
            }
            c2545v0 = m18045E2;
        }
        try {
            this.f7415M0.mo20942r(c2545v0, 0, iArr);
        } catch (AbstractC1749t.C1750a e) {
            throw m20613w(e, e.f7559a);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p063c.p120j.p121a.p122a.p143j2.AbstractC2116t
    /* renamed from: N0 */
    public void mo11778N0() {
        super.mo11778N0();
        this.f7415M0.mo20956k();
    }

    @Override // p063c.p120j.p121a.p122a.p143j2.AbstractC2116t
    /* renamed from: O */
    protected C1792g mo11776O(C2115s c2115s, C2545v0 c2545v0, C2545v0 c2545v02) {
        C1792g m19820e = c2115s.m19820e(c2545v0, c2545v02);
        int i = m19820e.f7769e;
        if (m21183q1(c2115s, c2545v02) > this.f7416N0) {
            i |= 64;
        }
        int i2 = i;
        return new C1792g(c2115s.f9130a, c2545v0, c2545v02, i2 != 0 ? 0 : m19820e.f7768d, i2);
    }

    @Override // p063c.p120j.p121a.p122a.p143j2.AbstractC2116t
    /* renamed from: O0 */
    protected void mo11775O0(C1790f c1790f) {
        if (!this.f7420R0 || c1790f.m20851j()) {
            return;
        }
        if (Math.abs(c1790f.f7759e - this.f7419Q0) > 500000) {
            this.f7419Q0 = c1790f.f7759e;
        }
        this.f7420R0 = false;
    }

    @Override // p063c.p120j.p121a.p122a.p143j2.AbstractC2116t
    /* renamed from: Q0 */
    protected boolean mo11772Q0(long j, long j2, AbstractC2111q abstractC2111q, ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, C2545v0 c2545v0) {
        C2469f.m18567e(byteBuffer);
        if (this.f7418P0 != null && (i2 & 2) != 0) {
            ((AbstractC2111q) C2469f.m18567e(abstractC2111q)).mo19674i(i, false);
            return true;
        } else if (z) {
            if (abstractC2111q != null) {
                abstractC2111q.mo19674i(i, false);
            }
            this.f9153G0.f7750f += i3;
            this.f7415M0.mo20956k();
            return true;
        } else {
            try {
                if (!this.f7415M0.mo20948o(byteBuffer, j3, i3)) {
                    return false;
                }
                if (abstractC2111q != null) {
                    abstractC2111q.mo19674i(i, false);
                }
                this.f9153G0.f7749e += i3;
                return true;
            } catch (AbstractC1749t.C1751b e) {
                throw m20612x(e, e.f7562c, e.f7561b);
            } catch (AbstractC1749t.C1753d e2) {
                throw m20612x(e2, c2545v0, e2.f7564b);
            }
        }
    }

    @Override // p063c.p120j.p121a.p122a.p143j2.AbstractC2116t
    /* renamed from: V0 */
    protected void mo19776V0() {
        try {
            this.f7415M0.mo20968e();
        } catch (AbstractC1749t.C1753d e) {
            throw m20612x(e, e.f7565c, e.f7564b);
        }
    }

    @Override // p063c.p120j.p121a.p122a.p143j2.AbstractC2116t
    /* renamed from: Y */
    protected void mo11762Y(C2115s c2115s, AbstractC2111q abstractC2111q, C2545v0 c2545v0, MediaCrypto mediaCrypto, float f) {
        this.f7416N0 = m21182r1(c2115s, c2545v0, m20617B());
        this.f7417O0 = m21185o1(c2115s.f9130a);
        boolean z = false;
        abstractC2111q.mo19682a(m21181s1(c2545v0, c2115s.f9132c, this.f7416N0, f), null, mediaCrypto, 0);
        if ("audio/raw".equals(c2115s.f9131b) && !"audio/raw".equals(c2545v0.f10696l)) {
            z = true;
        }
        if (!z) {
            c2545v0 = null;
        }
        this.f7418P0 = c2545v0;
    }

    @Override // p063c.p120j.p121a.p122a.p143j2.AbstractC2116t, p063c.p120j.p121a.p122a.AbstractC2521q1
    /* renamed from: b */
    public boolean mo11848b() {
        return super.mo11848b() && this.f7415M0.mo20974b();
    }

    @Override // p063c.p120j.p121a.p122a.p167p2.AbstractC2511w
    /* renamed from: c */
    public C2090j1 mo18297c() {
        return this.f7415M0.mo20972c();
    }

    @Override // p063c.p120j.p121a.p122a.p167p2.AbstractC2511w
    /* renamed from: d */
    public void mo18296d(C2090j1 c2090j1) {
        this.f7415M0.mo20970d(c2090j1);
    }

    @Override // p063c.p120j.p121a.p122a.p143j2.AbstractC2116t
    /* renamed from: g1 */
    protected boolean mo19758g1(C2545v0 c2545v0) {
        return this.f7415M0.mo20976a(c2545v0);
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2521q1, p063c.p120j.p121a.p122a.AbstractC2537s1
    public String getName() {
        return "MediaCodecAudioRenderer";
    }

    @Override // p063c.p120j.p121a.p122a.p143j2.AbstractC2116t
    /* renamed from: h1 */
    protected int mo11757h1(AbstractC2118u abstractC2118u, C2545v0 c2545v0) {
        if (!C2512x.m18279p(c2545v0.f10696l)) {
            return C2526r1.m18195a(0);
        }
        int i = C2500p0.f10500a >= 21 ? 32 : 0;
        boolean z = c2545v0.f10683G != null;
        boolean m19755i1 = AbstractC2116t.m19755i1(c2545v0);
        int i2 = 8;
        int i3 = 4;
        if (m19755i1 && this.f7415M0.mo20976a(c2545v0) && (!z || C2119v.m19704q() != null)) {
            return C2526r1.m18194b(4, 8, i);
        }
        if ((!"audio/raw".equals(c2545v0.f10696l) || this.f7415M0.mo20976a(c2545v0)) && this.f7415M0.mo20976a(C2500p0.m18412Z(2, c2545v0.f10709y, c2545v0.f10710z))) {
            List<C2115s> mo11745t0 = mo11745t0(abstractC2118u, c2545v0, false);
            if (mo11745t0.isEmpty()) {
                return C2526r1.m18195a(1);
            }
            if (!m19755i1) {
                return C2526r1.m18195a(2);
            }
            C2115s c2115s = mo11745t0.get(0);
            boolean m19812m = c2115s.m19812m(c2545v0);
            if (m19812m && c2115s.m19810o(c2545v0)) {
                i2 = 16;
            }
            if (!m19812m) {
                i3 = 3;
            }
            return C2526r1.m18194b(i3, i2, i);
        }
        return C2526r1.m18195a(1);
    }

    @Override // p063c.p120j.p121a.p122a.p143j2.AbstractC2116t, p063c.p120j.p121a.p122a.AbstractC2521q1
    public boolean isReady() {
        return this.f7415M0.mo20966f() || super.isReady();
    }

    @Override // p063c.p120j.p121a.p122a.p167p2.AbstractC2511w
    /* renamed from: j */
    public long mo18295j() {
        if (getState() == 2) {
            m21179u1();
        }
        return this.f7419Q0;
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC1875h0, p063c.p120j.p121a.p122a.C2333n1.AbstractC2335b
    /* renamed from: p */
    public void mo11752p(int i, Object obj) {
        if (i == 2) {
            this.f7415M0.mo20954l(((Float) obj).floatValue());
        } else if (i == 3) {
            this.f7415M0.mo20958j((C1738n) obj);
        } else if (i == 5) {
            this.f7415M0.mo20938u((C1758w) obj);
        } else {
            switch (i) {
                case 101:
                    this.f7415M0.mo20939t(((Boolean) obj).booleanValue());
                    return;
                case 102:
                    this.f7415M0.mo20964g(((Integer) obj).intValue());
                    return;
                case 103:
                    this.f7424V0 = (AbstractC2521q1.AbstractC2522a) obj;
                    return;
                default:
                    super.mo11752p(i, obj);
                    return;
            }
        }
    }

    @Override // p063c.p120j.p121a.p122a.p143j2.AbstractC2116t
    /* renamed from: r0 */
    protected float mo11748r0(float f, C2545v0 c2545v0, C2545v0[] c2545v0Arr) {
        int i = -1;
        for (C2545v0 c2545v02 : c2545v0Arr) {
            int i2 = c2545v02.f10710z;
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
    protected int m21182r1(C2115s c2115s, C2545v0 c2545v0, C2545v0[] c2545v0Arr) {
        int m21183q1 = m21183q1(c2115s, c2545v0);
        if (c2545v0Arr.length == 1) {
            return m21183q1;
        }
        for (C2545v0 c2545v02 : c2545v0Arr) {
            if (c2115s.m19820e(c2545v0, c2545v02).f7768d != 0) {
                m21183q1 = Math.max(m21183q1, m21183q1(c2115s, c2545v02));
            }
        }
        return m21183q1;
    }

    @SuppressLint({"InlinedApi"})
    /* renamed from: s1 */
    protected MediaFormat m21181s1(C2545v0 c2545v0, String str, int i, float f) {
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString(IMediaFormat.KEY_MIME, str);
        mediaFormat.setInteger("channel-count", c2545v0.f10709y);
        mediaFormat.setInteger("sample-rate", c2545v0.f10710z);
        C2127w.m19683e(mediaFormat, c2545v0.f10698n);
        C2127w.m19684d(mediaFormat, "max-input-size", i);
        int i2 = C2500p0.f10500a;
        if (i2 >= 23) {
            mediaFormat.setInteger("priority", 0);
            if (f != -1.0f && !m21184p1()) {
                mediaFormat.setFloat("operating-rate", f);
            }
        }
        if (i2 <= 28 && "audio/ac4".equals(c2545v0.f10696l)) {
            mediaFormat.setInteger("ac4-is-sync", 1);
        }
        if (i2 >= 24 && this.f7415M0.mo20944q(C2500p0.m18412Z(4, c2545v0.f10709y, c2545v0.f10710z)) == 2) {
            mediaFormat.setInteger("pcm-encoding", 4);
        }
        return mediaFormat;
    }

    @Override // p063c.p120j.p121a.p122a.p143j2.AbstractC2116t
    /* renamed from: t0 */
    protected List<C2115s> mo11745t0(AbstractC2118u abstractC2118u, C2545v0 c2545v0, boolean z) {
        C2115s m19704q;
        String str = c2545v0.f10696l;
        if (str == null) {
            return Collections.emptyList();
        }
        if (this.f7415M0.mo20976a(c2545v0) && (m19704q = C2119v.m19704q()) != null) {
            return Collections.singletonList(m19704q);
        }
        List<C2115s> m19705p = C2119v.m19705p(abstractC2118u.mo19734a(str, z, false), c2545v0);
        if ("audio/eac3-joc".equals(str)) {
            ArrayList arrayList = new ArrayList(m19705p);
            arrayList.addAll(abstractC2118u.mo19734a("audio/eac3", z, false));
            m19705p = arrayList;
        }
        return Collections.unmodifiableList(m19705p);
    }

    /* renamed from: t1 */
    protected void m21180t1() {
        this.f7421S0 = true;
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC1875h0, p063c.p120j.p121a.p122a.AbstractC2521q1
    /* renamed from: v */
    public AbstractC2511w mo18246v() {
        return this;
    }
}
