package com.google.android.exoplayer2.audio;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import com.google.android.exoplayer2.AbstractC5943a;
import com.google.android.exoplayer2.C6300n;
import com.google.android.exoplayer2.C6849v;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.audio.AbstractC5982e;
import com.google.android.exoplayer2.audio.AudioSink;
import com.google.android.exoplayer2.drm.AbstractC6065d;
import com.google.android.exoplayer2.drm.AbstractC6067f;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.drm.DrmSession;
import com.google.android.exoplayer2.p194c.AbstractC6036g;
import com.google.android.exoplayer2.p194c.C6032d;
import com.google.android.exoplayer2.p194c.C6033e;
import com.google.android.exoplayer2.p194c.C6038h;
import com.google.android.exoplayer2.util.AbstractC6827m;
import com.google.android.exoplayer2.util.C6808a;
import com.google.android.exoplayer2.util.C6810ab;
import com.google.android.exoplayer2.util.C6812ad;
import com.google.android.exoplayer2.util.C6828n;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.audio.n */
/* loaded from: classes4.dex */
public abstract class AbstractC6002n extends AbstractC5943a implements AbstractC6827m {

    /* renamed from: n */
    private static final int f17568n = 0;

    /* renamed from: o */
    private static final int f17569o = 1;

    /* renamed from: p */
    private static final int f17570p = 2;

    /* renamed from: A */
    private AbstractC6036g<C6033e, ? extends C6038h, ? extends AudioDecoderException> f17571A;

    /* renamed from: B */
    private C6033e f17572B;

    /* renamed from: C */
    private C6038h f17573C;

    /* renamed from: D */
    private DrmSession<AbstractC6067f> f17574D;

    /* renamed from: E */
    private DrmSession<AbstractC6067f> f17575E;

    /* renamed from: F */
    private int f17576F;

    /* renamed from: G */
    private boolean f17577G;

    /* renamed from: H */
    private boolean f17578H;

    /* renamed from: I */
    private long f17579I;

    /* renamed from: J */
    private boolean f17580J;

    /* renamed from: K */
    private boolean f17581K;

    /* renamed from: L */
    private boolean f17582L;

    /* renamed from: M */
    private boolean f17583M;

    /* renamed from: N */
    private boolean f17584N;

    /* renamed from: q */
    private final AbstractC6065d<AbstractC6067f> f17585q;

    /* renamed from: r */
    private final boolean f17586r;

    /* renamed from: s */
    private final AbstractC5982e.C5983a f17587s;

    /* renamed from: t */
    private final AudioSink f17588t;

    /* renamed from: u */
    private final C6300n f17589u;

    /* renamed from: v */
    private final C6033e f17590v;

    /* renamed from: w */
    private C6032d f17591w;

    /* renamed from: x */
    private Format f17592x;

    /* renamed from: y */
    private int f17593y;

    /* renamed from: z */
    private int f17594z;

    /* renamed from: a */
    protected abstract int m50835a(AbstractC6065d<AbstractC6067f> dVar, Format format);

    /* renamed from: a */
    protected abstract AbstractC6036g<C6033e, ? extends C6038h, ? extends AudioDecoderException> m50839a(Format format, AbstractC6067f fVar) throws AudioDecoderException;

    /* renamed from: a */
    protected void m50840a(int i, long j, long j2) {
    }

    @Override // com.google.android.exoplayer2.AbstractC5943a, com.google.android.exoplayer2.AbstractC6884z
    /* renamed from: c */
    public AbstractC6827m mo47351c() {
        return this;
    }

    /* renamed from: c */
    protected void m50831c(int i) {
    }

    /* renamed from: u */
    protected void m50830u() {
    }

    public AbstractC6002n() {
        this((Handler) null, (AbstractC5982e) null, new AudioProcessor[0]);
    }

    public AbstractC6002n(Handler handler, AbstractC5982e eVar, AudioProcessor... audioProcessorArr) {
        this(handler, eVar, null, null, false, audioProcessorArr);
    }

    public AbstractC6002n(Handler handler, AbstractC5982e eVar, C5977c cVar) {
        this(handler, eVar, cVar, null, false, new AudioProcessor[0]);
    }

    public AbstractC6002n(Handler handler, AbstractC5982e eVar, C5977c cVar, AbstractC6065d<AbstractC6067f> dVar, boolean z, AudioProcessor... audioProcessorArr) {
        this(handler, eVar, dVar, z, new DefaultAudioSink(cVar, audioProcessorArr));
    }

    public AbstractC6002n(Handler handler, AbstractC5982e eVar, AbstractC6065d<AbstractC6067f> dVar, boolean z, AudioSink audioSink) {
        super(1);
        this.f17585q = dVar;
        this.f17586r = z;
        this.f17587s = new AbstractC5982e.C5983a(handler, eVar);
        this.f17588t = audioSink;
        audioSink.mo50990a(new C6004a());
        this.f17589u = new C6300n();
        this.f17590v = C6033e.m50765e();
        this.f17576F = 0;
        this.f17578H = true;
    }

    @Override // com.google.android.exoplayer2.AbstractC5951aa
    /* renamed from: a */
    public final int mo48449a(Format format) {
        int a = m50835a(this.f17585q, format);
        if (a <= 2) {
            return a;
        }
        return a | (C6812ad.f22479a >= 21 ? 32 : 0) | 8;
    }

    /* renamed from: b */
    protected final boolean m50834b(int i) {
        return this.f17588t.mo50997a(i);
    }

    @Override // com.google.android.exoplayer2.AbstractC6884z
    /* renamed from: a */
    public void mo47355a(long j, long j2) throws ExoPlaybackException {
        if (this.f17583M) {
            try {
                this.f17588t.mo50978c();
            } catch (AudioSink.WriteException e) {
                throw ExoPlaybackException.createForRenderer(e, m51109s());
            }
        } else {
            if (this.f17592x == null) {
                this.f17590v.mo48456a();
                int a = m51113a(this.f17589u, this.f17590v, true);
                if (a == -5) {
                    m50833b(this.f17589u.f19675a);
                } else if (a == -4) {
                    C6808a.m47822b(this.f17590v.m50779c());
                    this.f17582L = true;
                    m50826y();
                    return;
                } else {
                    return;
                }
            }
            m50843A();
            if (this.f17571A != null) {
                try {
                    C6810ab.m47809a("drainAndFeed");
                    while (m50828w()) {
                    }
                    while (m50827x()) {
                    }
                    C6810ab.m47810a();
                    this.f17591w.m50767a();
                } catch (AudioDecoderException | AudioSink.ConfigurationException | AudioSink.InitializationException | AudioSink.WriteException e2) {
                    throw ExoPlaybackException.createForRenderer(e2, m51109s());
                }
            }
        }
    }

    /* renamed from: v */
    protected Format m50829v() {
        return Format.m51132a((String) null, C6828n.f22594w, (String) null, -1, -1, this.f17592x.f17212u, this.f17592x.f17213v, 2, (List<byte[]>) null, (DrmInitData) null, 0, (String) null);
    }

    /* renamed from: w */
    private boolean m50828w() throws ExoPlaybackException, AudioDecoderException, AudioSink.ConfigurationException, AudioSink.InitializationException, AudioSink.WriteException {
        if (this.f17573C == null) {
            this.f17573C = this.f17571A.mo48670c();
            if (this.f17573C == null) {
                return false;
            }
            this.f17591w.f17817f += this.f17573C.f17829b;
        }
        if (this.f17573C.m50779c()) {
            if (this.f17576F == 2) {
                m50842B();
                m50843A();
                this.f17578H = true;
            } else {
                this.f17573C.mo48450e();
                this.f17573C = null;
                m50826y();
            }
            return false;
        }
        if (this.f17578H) {
            Format v = m50829v();
            this.f17588t.mo50996a(v.f17214w, v.f17212u, v.f17213v, 0, null, this.f17593y, this.f17594z);
            this.f17578H = false;
        }
        if (!this.f17588t.mo50986a(this.f17573C.f17844c, this.f17573C.f17828a)) {
            return false;
        }
        this.f17591w.f17816e++;
        this.f17573C.mo48450e();
        this.f17573C = null;
        return true;
    }

    /* renamed from: x */
    private boolean m50827x() throws AudioDecoderException, ExoPlaybackException {
        AbstractC6036g<C6033e, ? extends C6038h, ? extends AudioDecoderException> gVar = this.f17571A;
        if (gVar == null || this.f17576F == 2 || this.f17582L) {
            return false;
        }
        if (this.f17572B == null) {
            this.f17572B = gVar.mo48672b();
            if (this.f17572B == null) {
                return false;
            }
        }
        if (this.f17576F == 1) {
            this.f17572B.m50775d_(4);
            this.f17571A.m50758a((AbstractC6036g<C6033e, ? extends C6038h, ? extends AudioDecoderException>) this.f17572B);
            this.f17572B = null;
            this.f17576F = 2;
            return false;
        }
        int a = this.f17584N ? -4 : m51113a(this.f17589u, this.f17572B, false);
        if (a == -3) {
            return false;
        }
        if (a == -5) {
            m50833b(this.f17589u.f19675a);
            return true;
        } else if (this.f17572B.m50779c()) {
            this.f17582L = true;
            this.f17571A.m50758a((AbstractC6036g<C6033e, ? extends C6038h, ? extends AudioDecoderException>) this.f17572B);
            this.f17572B = null;
            return false;
        } else {
            this.f17584N = m50832b(this.f17572B.m50761g());
            if (this.f17584N) {
                return false;
            }
            this.f17572B.m50760h();
            m50836a(this.f17572B);
            this.f17571A.m50758a((AbstractC6036g<C6033e, ? extends C6038h, ? extends AudioDecoderException>) this.f17572B);
            this.f17577G = true;
            this.f17591w.f17814c++;
            this.f17572B = null;
            return true;
        }
    }

    /* renamed from: b */
    private boolean m50832b(boolean z) throws ExoPlaybackException {
        if (this.f17574D == null || (!z && this.f17586r)) {
            return false;
        }
        int e = this.f17574D.mo50675e();
        if (e != 1) {
            return e != 4;
        }
        throw ExoPlaybackException.createForRenderer(this.f17574D.mo50674f(), m51109s());
    }

    /* renamed from: y */
    private void m50826y() throws ExoPlaybackException {
        this.f17583M = true;
        try {
            this.f17588t.mo50978c();
        } catch (AudioSink.WriteException e) {
            throw ExoPlaybackException.createForRenderer(e, m51109s());
        }
    }

    /* renamed from: z */
    private void m50825z() throws ExoPlaybackException {
        this.f17584N = false;
        if (this.f17576F != 0) {
            m50842B();
            m50843A();
            return;
        }
        this.f17572B = null;
        C6038h hVar = this.f17573C;
        if (hVar != null) {
            hVar.mo48450e();
            this.f17573C = null;
        }
        this.f17571A.mo48669d();
        this.f17577G = false;
    }

    @Override // com.google.android.exoplayer2.AbstractC6884z
    /* renamed from: o */
    public boolean mo47342o() {
        return this.f17583M && this.f17588t.mo50974d();
    }

    @Override // com.google.android.exoplayer2.AbstractC6884z
    /* renamed from: n */
    public boolean mo47343n() {
        return this.f17588t.mo50970e() || (this.f17592x != null && !this.f17584N && (m51108t() || this.f17573C != null));
    }

    @Override // com.google.android.exoplayer2.util.AbstractC6827m
    /* renamed from: d */
    public long mo47543d() {
        if (mo47341u_() == 2) {
            m50841C();
        }
        return this.f17579I;
    }

    @Override // com.google.android.exoplayer2.util.AbstractC6827m
    /* renamed from: a */
    public C6849v mo47545a(C6849v vVar) {
        return this.f17588t.mo50987a(vVar);
    }

    @Override // com.google.android.exoplayer2.util.AbstractC6827m
    /* renamed from: e */
    public C6849v mo47542e() {
        return this.f17588t.mo50967f();
    }

    @Override // com.google.android.exoplayer2.AbstractC5943a
    /* renamed from: a */
    protected void mo47484a(boolean z) throws ExoPlaybackException {
        this.f17591w = new C6032d();
        this.f17587s.m50915a(this.f17591w);
        int i = m51110r().f17261b;
        if (i != 0) {
            this.f17588t.mo50977c(i);
        } else {
            this.f17588t.mo50965g();
        }
    }

    @Override // com.google.android.exoplayer2.AbstractC5943a
    /* renamed from: a */
    protected void mo47502a(long j, boolean z) throws ExoPlaybackException {
        this.f17588t.mo50963i();
        this.f17579I = j;
        this.f17580J = true;
        this.f17581K = true;
        this.f17582L = false;
        this.f17583M = false;
        if (this.f17571A != null) {
            m50825z();
        }
    }

    @Override // com.google.android.exoplayer2.AbstractC5943a
    /* renamed from: s_ */
    protected void mo47467s_() {
        this.f17588t.mo50999a();
    }

    @Override // com.google.android.exoplayer2.AbstractC5943a
    /* renamed from: t_ */
    protected void mo47466t_() {
        m50841C();
        this.f17588t.mo50964h();
    }

    @Override // com.google.android.exoplayer2.AbstractC5943a
    /* renamed from: p */
    protected void mo47468p() {
        this.f17592x = null;
        this.f17578H = true;
        this.f17584N = false;
        try {
            m50842B();
            this.f17588t.mo50962j();
            try {
                if (this.f17574D != null) {
                    this.f17585q.mo50676a(this.f17574D);
                }
                try {
                    if (!(this.f17575E == null || this.f17575E == this.f17574D)) {
                        this.f17585q.mo50676a(this.f17575E);
                    }
                } finally {
                }
            } catch (Throwable th) {
                try {
                    if (!(this.f17575E == null || this.f17575E == this.f17574D)) {
                        this.f17585q.mo50676a(this.f17575E);
                    }
                    throw th;
                } finally {
                }
            }
        } catch (Throwable th2) {
            try {
                if (this.f17574D != null) {
                    this.f17585q.mo50676a(this.f17574D);
                }
                try {
                    if (!(this.f17575E == null || this.f17575E == this.f17574D)) {
                        this.f17585q.mo50676a(this.f17575E);
                    }
                    throw th2;
                } finally {
                }
            } catch (Throwable th3) {
                try {
                    if (!(this.f17575E == null || this.f17575E == this.f17574D)) {
                        this.f17585q.mo50676a(this.f17575E);
                    }
                    throw th3;
                } finally {
                }
            }
        }
    }

    @Override // com.google.android.exoplayer2.AbstractC5943a, com.google.android.exoplayer2.C6881y.AbstractC6883b
    /* renamed from: a */
    public void mo47359a(int i, Object obj) throws ExoPlaybackException {
        if (i == 2) {
            this.f17588t.mo50998a(((Float) obj).floatValue());
        } else if (i != 3) {
            super.mo47359a(i, obj);
        } else {
            this.f17588t.mo50988a((C5974b) obj);
        }
    }

    /* renamed from: A */
    private void m50843A() throws ExoPlaybackException {
        if (this.f17571A == null) {
            this.f17574D = this.f17575E;
            AbstractC6067f fVar = null;
            DrmSession<AbstractC6067f> drmSession = this.f17574D;
            if (drmSession == null || (fVar = drmSession.mo50673g()) != null || this.f17574D.mo50674f() != null) {
                try {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    C6810ab.m47809a("createAudioDecoder");
                    this.f17571A = m50839a(this.f17592x, fVar);
                    C6810ab.m47810a();
                    long elapsedRealtime2 = SystemClock.elapsedRealtime();
                    this.f17587s.m50914a(this.f17571A.mo48638a(), elapsedRealtime2, elapsedRealtime2 - elapsedRealtime);
                    this.f17591w.f17812a++;
                } catch (AudioDecoderException e) {
                    throw ExoPlaybackException.createForRenderer(e, m51109s());
                }
            }
        }
    }

    /* renamed from: B */
    private void m50842B() {
        AbstractC6036g<C6033e, ? extends C6038h, ? extends AudioDecoderException> gVar = this.f17571A;
        if (gVar != null) {
            this.f17572B = null;
            this.f17573C = null;
            gVar.mo48668e();
            this.f17571A = null;
            this.f17591w.f17813b++;
            this.f17576F = 0;
            this.f17577G = false;
        }
    }

    /* renamed from: b */
    private void m50833b(Format format) throws ExoPlaybackException {
        Format format2 = this.f17592x;
        this.f17592x = format;
        if (!C6812ad.m47778a(this.f17592x.f17202k, format2 == null ? null : format2.f17202k)) {
            if (this.f17592x.f17202k != null) {
                AbstractC6065d<AbstractC6067f> dVar = this.f17585q;
                if (dVar != null) {
                    this.f17575E = dVar.mo50678a(Looper.myLooper(), this.f17592x.f17202k);
                    DrmSession<AbstractC6067f> drmSession = this.f17575E;
                    if (drmSession == this.f17574D) {
                        this.f17585q.mo50676a(drmSession);
                    }
                } else {
                    throw ExoPlaybackException.createForRenderer(new IllegalStateException("Media requires a DrmSessionManager"), m51109s());
                }
            } else {
                this.f17575E = null;
            }
        }
        if (this.f17577G) {
            this.f17576F = 1;
        } else {
            m50842B();
            m50843A();
            this.f17578H = true;
        }
        this.f17593y = format.f17215x;
        this.f17594z = format.f17216y;
        this.f17587s.m50917a(format);
    }

    /* renamed from: a */
    private void m50836a(C6033e eVar) {
        if (this.f17580J && !eVar.m50774x_()) {
            if (Math.abs(eVar.f17826f - this.f17579I) > 500000) {
                this.f17579I = eVar.f17826f;
            }
            this.f17580J = false;
        }
    }

    /* renamed from: C */
    private void m50841C() {
        long a = this.f17588t.mo50985a(mo47342o());
        if (a != Long.MIN_VALUE) {
            if (!this.f17581K) {
                a = Math.max(this.f17579I, a);
            }
            this.f17579I = a;
            this.f17581K = false;
        }
    }

    /* renamed from: com.google.android.exoplayer2.audio.n$a */
    /* loaded from: classes4.dex */
    private final class C6004a implements AudioSink.AbstractC5963a {
        private C6004a() {
        }

        @Override // com.google.android.exoplayer2.audio.AudioSink.AbstractC5963a
        /* renamed from: a */
        public void mo50823a(int i) {
            AbstractC6002n.this.f17587s.m50919a(i);
            AbstractC6002n.this.m50831c(i);
        }

        @Override // com.google.android.exoplayer2.audio.AudioSink.AbstractC5963a
        /* renamed from: a */
        public void mo50824a() {
            AbstractC6002n.this.m50830u();
            AbstractC6002n.this.f17581K = true;
        }

        @Override // com.google.android.exoplayer2.audio.AudioSink.AbstractC5963a
        /* renamed from: a */
        public void mo50822a(int i, long j, long j2) {
            AbstractC6002n.this.f17587s.m50918a(i, j, j2);
            AbstractC6002n.this.m50840a(i, j, j2);
        }
    }
}
