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
import p063c.p118i.p119a.p120a.AbstractC2479q1;
import p063c.p118i.p119a.p120a.C2048j1;
import p063c.p118i.p119a.p120a.C2484r1;
import p063c.p118i.p119a.p120a.C2503v0;
import p063c.p118i.p119a.p120a.C2508w0;
import p063c.p118i.p119a.p120a.p122c2.AbstractC1705s;
import p063c.p118i.p119a.p120a.p122c2.AbstractC1707t;
import p063c.p118i.p119a.p120a.p124e2.C1748f;
import p063c.p118i.p119a.p120a.p124e2.C1750g;
import p063c.p118i.p119a.p120a.p141j2.AbstractC2069q;
import p063c.p118i.p119a.p120a.p141j2.AbstractC2074t;
import p063c.p118i.p119a.p120a.p141j2.AbstractC2076u;
import p063c.p118i.p119a.p120a.p141j2.C2073s;
import p063c.p118i.p119a.p120a.p141j2.C2077v;
import p063c.p118i.p119a.p120a.p141j2.C2085w;
import p063c.p118i.p119a.p120a.p165p2.AbstractC2469w;
import p063c.p118i.p119a.p120a.p165p2.C2427f;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;
import p063c.p118i.p119a.p120a.p165p2.C2470x;
import p485tv.danmaku.ijk.media.player.misc.IMediaFormat;

/* renamed from: c.i.a.a.c2.c0 */
/* loaded from: classes.dex */
public class C1668c0 extends AbstractC2074t implements AbstractC2469w {

    /* renamed from: K0 */
    private final Context f7379K0;

    /* renamed from: L0 */
    private final AbstractC1705s.C1706a f7380L0;

    /* renamed from: M0 */
    private final AbstractC1707t f7381M0;

    /* renamed from: N0 */
    private int f7382N0;

    /* renamed from: O0 */
    private boolean f7383O0;

    /* renamed from: P0 */
    private C2503v0 f7384P0;

    /* renamed from: Q0 */
    private long f7385Q0;

    /* renamed from: R0 */
    private boolean f7386R0;

    /* renamed from: S0 */
    private boolean f7387S0;

    /* renamed from: T0 */
    private boolean f7388T0;

    /* renamed from: U0 */
    private boolean f7389U0;

    /* renamed from: V0 */
    private AbstractC2479q1.AbstractC2480a f7390V0;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.i.a.a.c2.c0$b */
    /* loaded from: classes.dex */
    public final class C1670b implements AbstractC1707t.AbstractC1710c {
        private C1670b() {
            C1668c0.this = r1;
        }

        @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1707t.AbstractC1710c
        /* renamed from: a */
        public void mo7187a(long j) {
            C1668c0.this.f7380L0.mo7254y(j);
        }

        @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1707t.AbstractC1710c
        /* renamed from: b */
        public void mo7188b(int i, long j, long j2) {
            C1668c0.this.f7380L0.mo7238A(i, j, j2);
        }

        @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1707t.AbstractC1710c
        /* renamed from: c */
        public void mo7189c(long j) {
            if (C1668c0.this.f7390V0 != null) {
                C1668c0.this.f7390V0.mo8997b(j);
            }
        }

        @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1707t.AbstractC1710c
        /* renamed from: d */
        public void mo7190d() {
            C1668c0.this.mo7185t1();
        }

        @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1707t.AbstractC1710c
        /* renamed from: e */
        public void mo7191e() {
            if (C1668c0.this.f7390V0 != null) {
                C1668c0.this.f7390V0.mo8996a();
            }
        }

        @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1707t.AbstractC1710c
        public void onAudioSinkError(Exception exc) {
            C1668c0.this.f7380L0.mo7239a(exc);
        }

        @Override // p063c.p118i.p119a.p120a.p122c2.AbstractC1707t.AbstractC1710c
        public void onSkipSilenceEnabledChanged(boolean z) {
            C1668c0.this.f7380L0.mo7255z(z);
        }
    }

    public C1668c0(Context context, AbstractC2069q.AbstractC2070a abstractC2070a, AbstractC2076u abstractC2076u, boolean z, Handler handler, AbstractC1705s abstractC1705s, AbstractC1707t abstractC1707t) {
        super(1, abstractC2070a, abstractC2076u, z, 44100.0f);
        this.f7379K0 = context.getApplicationContext();
        this.f7381M0 = abstractC1707t;
        this.f7380L0 = new AbstractC1705s.C1706a(handler, abstractC1705s);
        abstractC1707t.mo7272p(new C1670b());
    }

    public C1668c0(Context context, AbstractC2076u abstractC2076u, boolean z, Handler handler, AbstractC1705s abstractC1705s, AbstractC1707t abstractC1707t) {
        this(context, AbstractC2069q.AbstractC2070a.f9093a, abstractC2076u, z, handler, abstractC1705s, abstractC1707t);
    }

    /* renamed from: o1 */
    private static boolean m8004o1(String str) {
        if (C2458p0.f10466a < 24 && "OMX.SEC.aac.dec".equals(str) && "samsung".equals(C2458p0.f10468c)) {
            String str2 = C2458p0.f10467b;
            if (str2.startsWith("zeroflte") || str2.startsWith("herolte") || str2.startsWith("heroqlte")) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: p1 */
    private static boolean m8005p1() {
        if (C2458p0.f10466a == 23) {
            String str = C2458p0.f10469d;
            if ("ZTE B2017G".equals(str) || "AXON 7 mini".equals(str)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: q1 */
    private int m8006q1(C2073s c2073s, C2503v0 c2503v0) {
        int i;
        if (!"OMX.google.raw.decoder".equals(c2073s.f9096a) || (i = C2458p0.f10466a) >= 24 || (i == 23 && C2458p0.m11983s0(this.f7379K0))) {
            return c2503v0.f10663m;
        }
        return -1;
    }

    /* renamed from: u1 */
    private void m8007u1() {
        long mo7264h = this.f7381M0.mo7264h(mo7172b());
        if (mo7264h != Long.MIN_VALUE) {
            if (!this.f7387S0) {
                mo7264h = Math.max(this.f7385Q0, mo7264h);
            }
            this.f7385Q0 = mo7264h;
            this.f7387S0 = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p063c.p118i.p119a.p120a.p141j2.AbstractC2074t, p063c.p118i.p119a.p120a.AbstractC1833h0
    /* renamed from: D */
    public void mo7156D() {
        this.f7388T0 = true;
        try {
            this.f7381M0.flush();
            try {
                super.mo7156D();
            } finally {
            }
        } catch (Throwable th) {
            try {
                super.mo7156D();
                throw th;
            } finally {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p063c.p118i.p119a.p120a.p141j2.AbstractC2074t, p063c.p118i.p119a.p120a.AbstractC1833h0
    /* renamed from: E */
    public void mo7157E(boolean z, boolean z2) {
        super.mo7157E(z, z2);
        this.f7380L0.mo7243e(this.f9119G0);
        if (mo7586y().f10640b) {
            this.f7381M0.mo7269m();
        } else {
            this.f7381M0.mo7265i();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p063c.p118i.p119a.p120a.p141j2.AbstractC2074t, p063c.p118i.p119a.p120a.AbstractC1833h0
    /* renamed from: F */
    public void mo7158F(long j, boolean z) {
        super.mo7158F(j, z);
        if (this.f7389U0) {
            this.f7381M0.mo7277s();
        } else {
            this.f7381M0.flush();
        }
        this.f7385Q0 = j;
        this.f7386R0 = true;
        this.f7387S0 = true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p063c.p118i.p119a.p120a.p141j2.AbstractC2074t, p063c.p118i.p119a.p120a.AbstractC1833h0
    /* renamed from: G */
    public void mo7159G() {
        try {
            super.mo7159G();
        } finally {
            if (this.f7388T0) {
                this.f7388T0 = false;
                this.f7381M0.reset();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p063c.p118i.p119a.p120a.p141j2.AbstractC2074t, p063c.p118i.p119a.p120a.AbstractC1833h0
    /* renamed from: H */
    public void mo7160H() {
        super.mo7160H();
        this.f7381M0.mo7270n();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p063c.p118i.p119a.p120a.p141j2.AbstractC2074t, p063c.p118i.p119a.p120a.AbstractC1833h0
    /* renamed from: I */
    public void mo7161I() {
        m8007u1();
        this.f7381M0.pause();
        super.mo7161I();
    }

    @Override // p063c.p118i.p119a.p120a.p141j2.AbstractC2074t
    /* renamed from: I0 */
    protected void mo7162I0(String str, long j, long j2) {
        this.f7380L0.mo7240b(str, j, j2);
    }

    @Override // p063c.p118i.p119a.p120a.p141j2.AbstractC2074t
    /* renamed from: J0 */
    protected void mo7163J0(String str) {
        this.f7380L0.mo7241c(str);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p063c.p118i.p119a.p120a.p141j2.AbstractC2074t
    /* renamed from: K0 */
    public C1750g mo7164K0(C2508w0 c2508w0) {
        C1750g mo7164K0 = super.mo7164K0(c2508w0);
        this.f7380L0.mo7244f(c2508w0.f10716b, mo7164K0);
        return mo7164K0;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0091 A[LOOP:0: B:24:0x008d->B:26:0x0091, LOOP_END] */
    @Override // p063c.p118i.p119a.p120a.p141j2.AbstractC2074t
    /* renamed from: L0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected void mo7165L0(C2503v0 c2503v0, MediaFormat mediaFormat) {
        int i;
        int i2;
        int i3;
        C2503v0 c2503v02 = this.f7384P0;
        int[] iArr = null;
        if (c2503v02 != null) {
            c2503v0 = c2503v02;
        } else if (mo7948o0() != null) {
            if (!"audio/raw".equals(c2503v0.f10662l)) {
                if (C2458p0.f10466a >= 24 && mediaFormat.containsKey("pcm-encoding")) {
                    i = mediaFormat.getInteger("pcm-encoding");
                } else if (mediaFormat.containsKey("v-bits-per-sample")) {
                    i = C2458p0.m11942Y(mediaFormat.getInteger("v-bits-per-sample"));
                } else if (!"audio/raw".equals(c2503v0.f10662l)) {
                    i = 2;
                }
                C2503v0 mo9050E = new C2503v0.C2505b().mo9076e0("audio/raw").mo9070Y(i).mo9058M(c2503v0.f10646B).mo9059N(c2503v0.f10647C).mo9053H(mediaFormat.getInteger("channel-count")).mo9077f0(mediaFormat.getInteger("sample-rate")).mo9050E();
                if (this.f7383O0 && mo9050E.f10675y == 6 && (i2 = c2503v0.f10675y) < 6) {
                    iArr = new int[i2];
                    for (i3 = 0; i3 < c2503v0.f10675y; i3++) {
                        iArr[i3] = i3;
                    }
                }
                c2503v0 = mo9050E;
            }
            i = c2503v0.f10645A;
            C2503v0 mo9050E2 = new C2503v0.C2505b().mo9076e0("audio/raw").mo9070Y(i).mo9058M(c2503v0.f10646B).mo9059N(c2503v0.f10647C).mo9053H(mediaFormat.getInteger("channel-count")).mo9077f0(mediaFormat.getInteger("sample-rate")).mo9050E();
            if (this.f7383O0) {
                iArr = new int[i2];
                while (i3 < c2503v0.f10675y) {
                }
            }
            c2503v0 = mo9050E2;
        }
        try {
            this.f7381M0.mo7275r(c2503v0, 0, iArr);
        } catch (AbstractC1707t.C1708a e) {
            throw mo7584w(e, e.f7525a);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p063c.p118i.p119a.p120a.p141j2.AbstractC2074t
    /* renamed from: N0 */
    public void mo7166N0() {
        super.mo7166N0();
        this.f7381M0.mo7267k();
    }

    @Override // p063c.p118i.p119a.p120a.p141j2.AbstractC2074t
    /* renamed from: O */
    protected C1750g mo7167O(C2073s c2073s, C2503v0 c2503v0, C2503v0 c2503v02) {
        C1750g mo7920e = c2073s.mo7920e(c2503v0, c2503v02);
        int i = mo7920e.f7735e;
        if (m8006q1(c2073s, c2503v02) > this.f7382N0) {
            i |= 64;
        }
        int i2 = i;
        return new C1750g(c2073s.f9096a, c2503v0, c2503v02, i2 != 0 ? 0 : mo7920e.f7734d, i2);
    }

    @Override // p063c.p118i.p119a.p120a.p141j2.AbstractC2074t
    /* renamed from: O0 */
    protected void mo7168O0(C1748f c1748f) {
        if (!this.f7386R0 || c1748f.mo7381j()) {
            return;
        }
        if (Math.abs(c1748f.f7725e - this.f7385Q0) > 500000) {
            this.f7385Q0 = c1748f.f7725e;
        }
        this.f7386R0 = false;
    }

    @Override // p063c.p118i.p119a.p120a.p141j2.AbstractC2074t
    /* renamed from: Q0 */
    protected boolean mo7169Q0(long j, long j2, AbstractC2069q abstractC2069q, ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, C2503v0 c2503v0) {
        C2427f.m11766e(byteBuffer);
        if (this.f7384P0 != null && (i2 & 2) != 0) {
            ((AbstractC2069q) C2427f.m11766e(abstractC2069q)).mo7879i(i, false);
            return true;
        } else if (z) {
            if (abstractC2069q != null) {
                abstractC2069q.mo7879i(i, false);
            }
            this.f9119G0.f7716f += i3;
            this.f7381M0.mo7267k();
            return true;
        } else {
            try {
                if (!this.f7381M0.mo7271o(byteBuffer, j3, i3)) {
                    return false;
                }
                if (abstractC2069q != null) {
                    abstractC2069q.mo7879i(i, false);
                }
                this.f9119G0.f7715e += i3;
                return true;
            } catch (AbstractC1707t.C1709b e) {
                throw mo7585x(e, e.f7528c, e.f7527b);
            } catch (AbstractC1707t.C1711d e2) {
                throw mo7585x(e2, c2503v0, e2.f7530b);
            }
        }
    }

    @Override // p063c.p118i.p119a.p120a.p141j2.AbstractC2074t
    /* renamed from: V0 */
    protected void mo7170V0() {
        try {
            this.f7381M0.mo7260e();
        } catch (AbstractC1707t.C1711d e) {
            throw mo7585x(e, e.f7531c, e.f7530b);
        }
    }

    @Override // p063c.p118i.p119a.p120a.p141j2.AbstractC2074t
    /* renamed from: Y */
    protected void mo7171Y(C2073s c2073s, AbstractC2069q abstractC2069q, C2503v0 c2503v0, MediaCrypto mediaCrypto, float f) {
        this.f7382N0 = mo7182r1(c2073s, c2503v0, mo7560B());
        this.f7383O0 = m8004o1(c2073s.f9096a);
        boolean z = false;
        abstractC2069q.mo7870a(mo7183s1(c2503v0, c2073s.f9098c, this.f7382N0, f), null, mediaCrypto, 0);
        if ("audio/raw".equals(c2073s.f9097b) && !"audio/raw".equals(c2503v0.f10662l)) {
            z = true;
        }
        if (!z) {
            c2503v0 = null;
        }
        this.f7384P0 = c2503v0;
    }

    @Override // p063c.p118i.p119a.p120a.p141j2.AbstractC2074t, p063c.p118i.p119a.p120a.AbstractC2479q1
    /* renamed from: b */
    public boolean mo7172b() {
        return super.mo7172b() && this.f7381M0.mo7257b();
    }

    @Override // p063c.p118i.p119a.p120a.p165p2.AbstractC2469w
    /* renamed from: c */
    public C2048j1 mo7173c() {
        return this.f7381M0.mo7258c();
    }

    @Override // p063c.p118i.p119a.p120a.p165p2.AbstractC2469w
    /* renamed from: d */
    public void mo7174d(C2048j1 c2048j1) {
        this.f7381M0.mo7259d(c2048j1);
    }

    @Override // p063c.p118i.p119a.p120a.p141j2.AbstractC2074t
    /* renamed from: g1 */
    protected boolean mo7175g1(C2503v0 c2503v0) {
        return this.f7381M0.mo7256a(c2503v0);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2479q1, p063c.p118i.p119a.p120a.AbstractC2495s1
    public String getName() {
        return "MediaCodecAudioRenderer";
    }

    @Override // p063c.p118i.p119a.p120a.p141j2.AbstractC2074t
    /* renamed from: h1 */
    protected int mo7177h1(AbstractC2076u abstractC2076u, C2503v0 c2503v0) {
        if (!C2470x.m12078p(c2503v0.f10662l)) {
            return C2484r1.m12204a(0);
        }
        int i = C2458p0.f10466a >= 21 ? 32 : 0;
        boolean z = c2503v0.f10649G != null;
        boolean m10035i1 = AbstractC2074t.m10035i1(c2503v0);
        int i2 = 8;
        int i3 = 4;
        if (m10035i1 && this.f7381M0.mo7256a(c2503v0) && (!z || C2077v.m10127q() != null)) {
            return C2484r1.m12205b(4, 8, i);
        }
        if ((!"audio/raw".equals(c2503v0.f10662l) || this.f7381M0.mo7256a(c2503v0)) && this.f7381M0.mo7256a(C2458p0.m11944Z(2, c2503v0.f10675y, c2503v0.f10676z))) {
            List<C2073s> mo7184t0 = mo7184t0(abstractC2076u, c2503v0, false);
            if (mo7184t0.isEmpty()) {
                return C2484r1.m12204a(1);
            }
            if (!m10035i1) {
                return C2484r1.m12204a(2);
            }
            C2073s c2073s = mo7184t0.get(0);
            boolean mo7925m = c2073s.mo7925m(c2503v0);
            if (mo7925m && c2073s.mo7927o(c2503v0)) {
                i2 = 16;
            }
            if (!mo7925m) {
                i3 = 3;
            }
            return C2484r1.m12205b(i3, i2, i);
        }
        return C2484r1.m12204a(1);
    }

    @Override // p063c.p118i.p119a.p120a.p141j2.AbstractC2074t, p063c.p118i.p119a.p120a.AbstractC2479q1
    public boolean isReady() {
        return this.f7381M0.mo7261f() || super.isReady();
    }

    @Override // p063c.p118i.p119a.p120a.p165p2.AbstractC2469w
    /* renamed from: j */
    public long mo7179j() {
        if (getState() == 2) {
            m8007u1();
        }
        return this.f7385Q0;
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC1833h0, p063c.p118i.p119a.p120a.C2291n1.AbstractC2293b
    /* renamed from: p */
    public void mo7180p(int i, Object obj) {
        if (i == 2) {
            this.f7381M0.mo7268l(((Float) obj).floatValue());
        } else if (i == 3) {
            this.f7381M0.mo7266j((C1696n) obj);
        } else if (i == 5) {
            this.f7381M0.mo7279u((C1716w) obj);
        } else {
            switch (i) {
                case 101:
                    this.f7381M0.mo7278t(((Boolean) obj).booleanValue());
                    return;
                case 102:
                    this.f7381M0.mo7263g(((Integer) obj).intValue());
                    return;
                case 103:
                    this.f7390V0 = (AbstractC2479q1.AbstractC2480a) obj;
                    return;
                default:
                    super.mo7180p(i, obj);
                    return;
            }
        }
    }

    @Override // p063c.p118i.p119a.p120a.p141j2.AbstractC2074t
    /* renamed from: r0 */
    protected float mo7181r0(float f, C2503v0 c2503v0, C2503v0[] c2503v0Arr) {
        int i = -1;
        for (C2503v0 c2503v02 : c2503v0Arr) {
            int i2 = c2503v02.f10676z;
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
    protected int mo7182r1(C2073s c2073s, C2503v0 c2503v0, C2503v0[] c2503v0Arr) {
        int m8006q1 = m8006q1(c2073s, c2503v0);
        if (c2503v0Arr.length == 1) {
            return m8006q1;
        }
        for (C2503v0 c2503v02 : c2503v0Arr) {
            if (c2073s.mo7920e(c2503v0, c2503v02).f7734d != 0) {
                m8006q1 = Math.max(m8006q1, m8006q1(c2073s, c2503v02));
            }
        }
        return m8006q1;
    }

    @SuppressLint({"InlinedApi"})
    /* renamed from: s1 */
    protected MediaFormat mo7183s1(C2503v0 c2503v0, String str, int i, float f) {
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString(IMediaFormat.KEY_MIME, str);
        mediaFormat.setInteger("channel-count", c2503v0.f10675y);
        mediaFormat.setInteger("sample-rate", c2503v0.f10676z);
        C2085w.m10158e(mediaFormat, c2503v0.f10664n);
        C2085w.m10157d(mediaFormat, "max-input-size", i);
        int i2 = C2458p0.f10466a;
        if (i2 >= 23) {
            mediaFormat.setInteger("priority", 0);
            if (f != -1.0f && !m8005p1()) {
                mediaFormat.setFloat("operating-rate", f);
            }
        }
        if (i2 <= 28 && "audio/ac4".equals(c2503v0.f10662l)) {
            mediaFormat.setInteger("ac4-is-sync", 1);
        }
        if (i2 >= 24 && this.f7381M0.mo7274q(C2458p0.m11944Z(4, c2503v0.f10675y, c2503v0.f10676z)) == 2) {
            mediaFormat.setInteger("pcm-encoding", 4);
        }
        return mediaFormat;
    }

    @Override // p063c.p118i.p119a.p120a.p141j2.AbstractC2074t
    /* renamed from: t0 */
    protected List<C2073s> mo7184t0(AbstractC2076u abstractC2076u, C2503v0 c2503v0, boolean z) {
        C2073s m10127q;
        String str = c2503v0.f10662l;
        if (str == null) {
            return Collections.emptyList();
        }
        if (this.f7381M0.mo7256a(c2503v0) && (m10127q = C2077v.m10127q()) != null) {
            return Collections.singletonList(m10127q);
        }
        List<C2073s> m10126p = C2077v.m10126p(abstractC2076u.mo7869a(str, z, false), c2503v0);
        if ("audio/eac3-joc".equals(str)) {
            ArrayList arrayList = new ArrayList(m10126p);
            arrayList.addAll(abstractC2076u.mo7869a("audio/eac3", z, false));
            m10126p = arrayList;
        }
        return Collections.unmodifiableList(m10126p);
    }

    /* renamed from: t1 */
    protected void mo7185t1() {
        this.f7387S0 = true;
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC1833h0, p063c.p118i.p119a.p120a.AbstractC2479q1
    /* renamed from: v */
    public AbstractC2469w mo7186v() {
        return this;
    }
}
