package com.google.android.exoplayer2.audio;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import com.google.android.exoplayer2.BaseRenderer;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.FormatHolder;
import com.google.android.exoplayer2.PlaybackParameters;
import com.google.android.exoplayer2.audio.AudioRendererEventListener;
import com.google.android.exoplayer2.audio.AudioSink;
import com.google.android.exoplayer2.decoder.DecoderCounters;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.decoder.SimpleDecoder;
import com.google.android.exoplayer2.decoder.SimpleOutputBuffer;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.drm.DrmSession;
import com.google.android.exoplayer2.drm.DrmSessionManager;
import com.google.android.exoplayer2.drm.ExoMediaCrypto;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.C2493ab;
import com.google.android.exoplayer2.util.MediaClock;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.TraceUtil;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.audio.m */
/* loaded from: classes.dex */
public abstract class SimpleDecoderAudioRenderer extends BaseRenderer implements MediaClock {

    /* renamed from: n */
    private static final int f13559n = 0;

    /* renamed from: o */
    private static final int f13560o = 1;

    /* renamed from: p */
    private static final int f13561p = 2;

    /* renamed from: A */
    private SimpleDecoder<DecoderInputBuffer, ? extends SimpleOutputBuffer, ? extends AudioDecoderException> f13562A;

    /* renamed from: B */
    private DecoderInputBuffer f13563B;

    /* renamed from: C */
    private SimpleOutputBuffer f13564C;

    /* renamed from: D */
    private DrmSession<ExoMediaCrypto> f13565D;

    /* renamed from: E */
    private DrmSession<ExoMediaCrypto> f13566E;

    /* renamed from: F */
    private int f13567F;

    /* renamed from: G */
    private boolean f13568G;

    /* renamed from: H */
    private boolean f13569H;

    /* renamed from: I */
    private long f13570I;

    /* renamed from: J */
    private boolean f13571J;

    /* renamed from: K */
    private boolean f13572K;

    /* renamed from: L */
    private boolean f13573L;

    /* renamed from: M */
    private boolean f13574M;

    /* renamed from: N */
    private boolean f13575N;

    /* renamed from: q */
    private final DrmSessionManager<ExoMediaCrypto> f13576q;

    /* renamed from: r */
    private final boolean f13577r;

    /* renamed from: s */
    private final AudioRendererEventListener.C2094a f13578s;

    /* renamed from: t */
    private final AudioSink f13579t;

    /* renamed from: u */
    private final FormatHolder f13580u;

    /* renamed from: v */
    private final DecoderInputBuffer f13581v;

    /* renamed from: w */
    private DecoderCounters f13582w;

    /* renamed from: x */
    private Format f13583x;

    /* renamed from: y */
    private int f13584y;

    /* renamed from: z */
    private int f13585z;

    /* renamed from: a */
    protected abstract int m23469a(DrmSessionManager<ExoMediaCrypto> dVar, Format format);

    /* renamed from: a */
    protected abstract SimpleDecoder<DecoderInputBuffer, ? extends SimpleOutputBuffer, ? extends AudioDecoderException> m23473a(Format format, ExoMediaCrypto fVar) throws AudioDecoderException;

    /* renamed from: a */
    protected void m23474a(int i, long j, long j2) {
    }

    @Override // com.google.android.exoplayer2.BaseRenderer, com.google.android.exoplayer2.Renderer
    /* renamed from: c */
    public MediaClock mo22263c() {
        return this;
    }

    /* renamed from: c */
    protected void m23465c(int i) {
    }

    /* renamed from: u */
    protected void m23464u() {
    }

    public SimpleDecoderAudioRenderer() {
        this((Handler) null, (AudioRendererEventListener) null, new AudioProcessor[0]);
    }

    public SimpleDecoderAudioRenderer(Handler handler, AudioRendererEventListener dVar, AudioProcessor... audioProcessorArr) {
        this(handler, dVar, null, null, false, audioProcessorArr);
    }

    public SimpleDecoderAudioRenderer(Handler handler, AudioRendererEventListener dVar, AudioCapabilities bVar) {
        this(handler, dVar, bVar, null, false, new AudioProcessor[0]);
    }

    public SimpleDecoderAudioRenderer(Handler handler, AudioRendererEventListener dVar, AudioCapabilities bVar, DrmSessionManager<ExoMediaCrypto> dVar2, boolean z, AudioProcessor... audioProcessorArr) {
        this(handler, dVar, dVar2, z, new DefaultAudioSink(bVar, audioProcessorArr));
    }

    public SimpleDecoderAudioRenderer(Handler handler, AudioRendererEventListener dVar, DrmSessionManager<ExoMediaCrypto> dVar2, boolean z, AudioSink audioSink) {
        super(1);
        this.f13576q = dVar2;
        this.f13577r = z;
        this.f13578s = new AudioRendererEventListener.C2094a(handler, dVar);
        this.f13579t = audioSink;
        audioSink.mo23614a(new C2106a());
        this.f13580u = new FormatHolder();
        this.f13581v = DecoderInputBuffer.m23417e();
        this.f13567F = 0;
        this.f13569H = true;
    }

    @Override // com.google.android.exoplayer2.RendererCapabilities
    /* renamed from: a */
    public final int mo19996a(Format format) {
        int a = m23469a(this.f13576q, format);
        if (a <= 2) {
            return a;
        }
        return a | (C2493ab.f18334a >= 21 ? 32 : 0) | 8;
    }

    /* renamed from: b */
    protected final boolean m23468b(int i) {
        return this.f13579t.mo23621a(i);
    }

    @Override // com.google.android.exoplayer2.Renderer
    /* renamed from: a */
    public void mo21173a(long j, long j2) throws ExoPlaybackException {
        if (this.f13574M) {
            try {
                this.f13579t.mo23602c();
            } catch (AudioSink.WriteException e) {
                throw ExoPlaybackException.createForRenderer(e, m23758s());
            }
        } else {
            if (this.f13583x == null) {
                this.f13581v.mo21176a();
                int a = m23762a(this.f13580u, this.f13581v, true);
                if (a == -5) {
                    m23467b(this.f13580u.f15307a);
                } else if (a == -4) {
                    Assertions.m20400b(this.f13581v.m23409c());
                    this.f13573L = true;
                    m23460y();
                    return;
                } else {
                    return;
                }
            }
            m23477A();
            if (this.f13562A != null) {
                try {
                    TraceUtil.m20111a("drainAndFeed");
                    while (m23462w()) {
                    }
                    while (m23461x()) {
                    }
                    TraceUtil.m20112a();
                    this.f13582w.m23398a();
                } catch (AudioDecoderException | AudioSink.ConfigurationException | AudioSink.InitializationException | AudioSink.WriteException e2) {
                    throw ExoPlaybackException.createForRenderer(e2, m23758s());
                }
            }
        }
    }

    /* renamed from: v */
    protected Format m23463v() {
        return Format.m23782a((String) null, MimeTypes.f18449w, (String) null, -1, -1, this.f13583x.f13200u, this.f13583x.f13201v, 2, (List<byte[]>) null, (DrmInitData) null, 0, (String) null);
    }

    /* renamed from: w */
    private boolean m23462w() throws ExoPlaybackException, AudioDecoderException, AudioSink.ConfigurationException, AudioSink.InitializationException, AudioSink.WriteException {
        if (this.f13564C == null) {
            this.f13564C = (SimpleOutputBuffer) this.f13562A.mo21236c();
            if (this.f13564C == null) {
                return false;
            }
            this.f13582w.f13690f += this.f13564C.f13695b;
        }
        if (this.f13564C.m23409c()) {
            if (this.f13567F == 2) {
                m23476B();
                m23477A();
                this.f13569H = true;
            } else {
                this.f13564C.mo21174e();
                this.f13564C = null;
                m23460y();
            }
            return false;
        }
        if (this.f13569H) {
            Format v = m23463v();
            this.f13579t.mo23620a(v.f13202w, v.f13200u, v.f13201v, 0, null, this.f13584y, this.f13585z);
            this.f13569H = false;
        }
        if (!this.f13579t.mo23610a(this.f13564C.f13710c, this.f13564C.f13694a)) {
            return false;
        }
        this.f13582w.f13689e++;
        this.f13564C.mo21174e();
        this.f13564C = null;
        return true;
    }

    /* renamed from: x */
    private boolean m23461x() throws AudioDecoderException, ExoPlaybackException {
        SimpleDecoder<DecoderInputBuffer, ? extends SimpleOutputBuffer, ? extends AudioDecoderException> fVar = this.f13562A;
        if (fVar == null || this.f13567F == 2 || this.f13573L) {
            return false;
        }
        if (this.f13563B == null) {
            this.f13563B = fVar.mo21238b();
            if (this.f13563B == null) {
                return false;
            }
        }
        if (this.f13567F == 1) {
            this.f13563B.m23410b_(4);
            this.f13562A.m23395a((SimpleDecoder<DecoderInputBuffer, ? extends SimpleOutputBuffer, ? extends AudioDecoderException>) this.f13563B);
            this.f13563B = null;
            this.f13567F = 2;
            return false;
        }
        int a = this.f13575N ? -4 : m23762a(this.f13580u, this.f13563B, false);
        if (a == -3) {
            return false;
        }
        if (a == -5) {
            m23467b(this.f13580u.f15307a);
            return true;
        } else if (this.f13563B.m23409c()) {
            this.f13573L = true;
            this.f13562A.m23395a((SimpleDecoder<DecoderInputBuffer, ? extends SimpleOutputBuffer, ? extends AudioDecoderException>) this.f13563B);
            this.f13563B = null;
            return false;
        } else {
            this.f13575N = m23466b(this.f13563B.m23413g());
            if (this.f13575N) {
                return false;
            }
            this.f13563B.m23412h();
            m23470a(this.f13563B);
            this.f13562A.m23395a((SimpleDecoder<DecoderInputBuffer, ? extends SimpleOutputBuffer, ? extends AudioDecoderException>) this.f13563B);
            this.f13568G = true;
            this.f13582w.f13687c++;
            this.f13563B = null;
            return true;
        }
    }

    /* renamed from: b */
    private boolean m23466b(boolean z) throws ExoPlaybackException {
        if (this.f13565D == null || (!z && this.f13577r)) {
            return false;
        }
        int e = this.f13565D.mo23312e();
        if (e != 1) {
            return e != 4;
        }
        throw ExoPlaybackException.createForRenderer(this.f13565D.mo23311f(), m23758s());
    }

    /* renamed from: y */
    private void m23460y() throws ExoPlaybackException {
        this.f13574M = true;
        try {
            this.f13579t.mo23602c();
        } catch (AudioSink.WriteException e) {
            throw ExoPlaybackException.createForRenderer(e, m23758s());
        }
    }

    /* renamed from: z */
    private void m23459z() throws ExoPlaybackException {
        this.f13575N = false;
        if (this.f13567F != 0) {
            m23476B();
            m23477A();
            return;
        }
        this.f13563B = null;
        SimpleOutputBuffer gVar = this.f13564C;
        if (gVar != null) {
            gVar.mo21174e();
            this.f13564C = null;
        }
        this.f13562A.mo21235d();
        this.f13568G = false;
    }

    @Override // com.google.android.exoplayer2.Renderer
    /* renamed from: o */
    public boolean mo21170o() {
        return this.f13574M && this.f13579t.mo23598d();
    }

    @Override // com.google.android.exoplayer2.Renderer
    /* renamed from: n */
    public boolean mo20048n() {
        return this.f13579t.mo23594e() || (this.f13583x != null && !this.f13575N && (m23757t() || this.f13564C != null));
    }

    @Override // com.google.android.exoplayer2.util.MediaClock
    /* renamed from: d */
    public long mo20139d() {
        if (mo22259h_() == 2) {
            m23475C();
        }
        return this.f13570I;
    }

    @Override // com.google.android.exoplayer2.util.MediaClock
    /* renamed from: a */
    public PlaybackParameters mo20141a(PlaybackParameters uVar) {
        return this.f13579t.mo23611a(uVar);
    }

    @Override // com.google.android.exoplayer2.util.MediaClock
    /* renamed from: e */
    public PlaybackParameters mo20138e() {
        return this.f13579t.mo23591f();
    }

    @Override // com.google.android.exoplayer2.BaseRenderer
    /* renamed from: a */
    protected void mo20066a(boolean z) throws ExoPlaybackException {
        this.f13582w = new DecoderCounters();
        this.f13578s.m23549a(this.f13582w);
        int i = m23759r().f18670b;
        if (i != 0) {
            this.f13579t.mo23601c(i);
        } else {
            this.f13579t.mo23589g();
        }
    }

    @Override // com.google.android.exoplayer2.BaseRenderer
    /* renamed from: a */
    protected void mo20084a(long j, boolean z) throws ExoPlaybackException {
        this.f13579t.mo23587i();
        this.f13570I = j;
        this.f13571J = true;
        this.f13572K = true;
        this.f13573L = false;
        this.f13574M = false;
        if (this.f13562A != null) {
            m23459z();
        }
    }

    @Override // com.google.android.exoplayer2.BaseRenderer
    /* renamed from: f_ */
    protected void mo20050f_() {
        this.f13579t.mo23623a();
    }

    @Override // com.google.android.exoplayer2.BaseRenderer
    /* renamed from: g_ */
    protected void mo20049g_() {
        m23475C();
        this.f13579t.mo23588h();
    }

    @Override // com.google.android.exoplayer2.BaseRenderer
    /* renamed from: p */
    protected void mo20047p() {
        this.f13583x = null;
        this.f13569H = true;
        this.f13575N = false;
        try {
            m23476B();
            this.f13579t.mo23586j();
            try {
                if (this.f13565D != null) {
                    this.f13576q.mo23313a(this.f13565D);
                }
                try {
                    if (!(this.f13566E == null || this.f13566E == this.f13565D)) {
                        this.f13576q.mo23313a(this.f13566E);
                    }
                } finally {
                }
            } catch (Throwable th) {
                try {
                    if (!(this.f13566E == null || this.f13566E == this.f13565D)) {
                        this.f13576q.mo23313a(this.f13566E);
                    }
                    throw th;
                } finally {
                }
            }
        } catch (Throwable th2) {
            try {
                if (this.f13565D != null) {
                    this.f13576q.mo23313a(this.f13565D);
                }
                try {
                    if (!(this.f13566E == null || this.f13566E == this.f13565D)) {
                        this.f13576q.mo23313a(this.f13566E);
                    }
                    throw th2;
                } finally {
                }
            } catch (Throwable th3) {
                try {
                    if (!(this.f13566E == null || this.f13566E == this.f13565D)) {
                        this.f13576q.mo23313a(this.f13566E);
                    }
                    throw th3;
                } finally {
                }
            }
        }
    }

    @Override // com.google.android.exoplayer2.BaseRenderer, com.google.android.exoplayer2.PlayerMessage.AbstractC2520b
    /* renamed from: a */
    public void mo19998a(int i, Object obj) throws ExoPlaybackException {
        switch (i) {
            case 2:
                this.f13579t.mo23622a(((Float) obj).floatValue());
                return;
            case 3:
                this.f13579t.mo23612a((AudioAttributes) obj);
                return;
            default:
                super.mo19998a(i, obj);
                return;
        }
    }

    /* renamed from: A */
    private void m23477A() throws ExoPlaybackException {
        if (this.f13562A == null) {
            this.f13565D = this.f13566E;
            ExoMediaCrypto fVar = null;
            DrmSession<ExoMediaCrypto> drmSession = this.f13565D;
            if (drmSession == null || (fVar = drmSession.mo23310g()) != null || this.f13565D.mo23311f() != null) {
                try {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    TraceUtil.m20111a("createAudioDecoder");
                    this.f13562A = m23473a(this.f13583x, fVar);
                    TraceUtil.m20112a();
                    long elapsedRealtime2 = SystemClock.elapsedRealtime();
                    this.f13578s.m23548a(this.f13562A.mo21243a(), elapsedRealtime2, elapsedRealtime2 - elapsedRealtime);
                    this.f13582w.f13685a++;
                } catch (AudioDecoderException e) {
                    throw ExoPlaybackException.createForRenderer(e, m23758s());
                }
            }
        }
    }

    /* renamed from: B */
    private void m23476B() {
        SimpleDecoder<DecoderInputBuffer, ? extends SimpleOutputBuffer, ? extends AudioDecoderException> fVar = this.f13562A;
        if (fVar != null) {
            this.f13563B = null;
            this.f13564C = null;
            fVar.mo21234e();
            this.f13562A = null;
            this.f13582w.f13686b++;
            this.f13567F = 0;
            this.f13568G = false;
        }
    }

    /* renamed from: b */
    private void m23467b(Format format) throws ExoPlaybackException {
        Format format2 = this.f13583x;
        this.f13583x = format;
        if (!C2493ab.m20370a(this.f13583x.f13190k, format2 == null ? null : format2.f13190k)) {
            if (this.f13583x.f13190k != null) {
                DrmSessionManager<ExoMediaCrypto> dVar = this.f13576q;
                if (dVar != null) {
                    this.f13566E = dVar.mo23315a(Looper.myLooper(), this.f13583x.f13190k);
                    DrmSession<ExoMediaCrypto> drmSession = this.f13566E;
                    if (drmSession == this.f13565D) {
                        this.f13576q.mo23313a(drmSession);
                    }
                } else {
                    throw ExoPlaybackException.createForRenderer(new IllegalStateException("Media requires a DrmSessionManager"), m23758s());
                }
            } else {
                this.f13566E = null;
            }
        }
        if (this.f13568G) {
            this.f13567F = 1;
        } else {
            m23476B();
            m23477A();
            this.f13569H = true;
        }
        this.f13584y = format.f13203x;
        this.f13585z = format.f13204y;
        this.f13578s.m23551a(format);
    }

    /* renamed from: a */
    private void m23470a(DecoderInputBuffer decoderInputBuffer) {
        if (this.f13571J && !decoderInputBuffer.m23405k_()) {
            if (Math.abs(decoderInputBuffer.f13670f - this.f13570I) > 500000) {
                this.f13570I = decoderInputBuffer.f13670f;
            }
            this.f13571J = false;
        }
    }

    /* renamed from: C */
    private void m23475C() {
        long a = this.f13579t.mo23609a(mo21170o());
        if (a != Long.MIN_VALUE) {
            if (!this.f13572K) {
                a = Math.max(this.f13570I, a);
            }
            this.f13570I = a;
            this.f13572K = false;
        }
    }

    /* compiled from: SimpleDecoderAudioRenderer.java */
    /* renamed from: com.google.android.exoplayer2.audio.m$a */
    /* loaded from: classes.dex */
    private final class C2106a implements AudioSink.AbstractC2082a {
        private C2106a() {
        }

        @Override // com.google.android.exoplayer2.audio.AudioSink.AbstractC2082a
        /* renamed from: a */
        public void mo23457a(int i) {
            SimpleDecoderAudioRenderer.this.f13578s.m23553a(i);
            SimpleDecoderAudioRenderer.this.m23465c(i);
        }

        @Override // com.google.android.exoplayer2.audio.AudioSink.AbstractC2082a
        /* renamed from: a */
        public void mo23458a() {
            SimpleDecoderAudioRenderer.this.m23464u();
            SimpleDecoderAudioRenderer.this.f13572K = true;
        }

        @Override // com.google.android.exoplayer2.audio.AudioSink.AbstractC2082a
        /* renamed from: a */
        public void mo23456a(int i, long j, long j2) {
            SimpleDecoderAudioRenderer.this.f13578s.m23552a(i, j, j2);
            SimpleDecoderAudioRenderer.this.m23474a(i, j, j2);
        }
    }
}
