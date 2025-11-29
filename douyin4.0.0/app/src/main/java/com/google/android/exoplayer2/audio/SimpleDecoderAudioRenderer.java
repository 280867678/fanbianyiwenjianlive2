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
import com.google.android.exoplayer2.util.C2855ab;
import com.google.android.exoplayer2.util.MediaClock;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.TraceUtil;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.audio.m */
/* loaded from: classes.dex */
public abstract class SimpleDecoderAudioRenderer extends BaseRenderer implements MediaClock {

    /* renamed from: n */
    private static final int f15585n = 0;

    /* renamed from: o */
    private static final int f15586o = 1;

    /* renamed from: p */
    private static final int f15587p = 2;

    /* renamed from: A */
    private SimpleDecoder<DecoderInputBuffer, ? extends SimpleOutputBuffer, ? extends AudioDecoderException> f15588A;

    /* renamed from: B */
    private DecoderInputBuffer f15589B;

    /* renamed from: C */
    private SimpleOutputBuffer f15590C;

    /* renamed from: D */
    private DrmSession<ExoMediaCrypto> f15591D;

    /* renamed from: E */
    private DrmSession<ExoMediaCrypto> f15592E;

    /* renamed from: F */
    private int f15593F;

    /* renamed from: G */
    private boolean f15594G;

    /* renamed from: H */
    private boolean f15595H;

    /* renamed from: I */
    private long f15596I;

    /* renamed from: J */
    private boolean f15597J;

    /* renamed from: K */
    private boolean f15598K;

    /* renamed from: L */
    private boolean f15599L;

    /* renamed from: M */
    private boolean f15600M;

    /* renamed from: N */
    private boolean f15601N;

    /* renamed from: q */
    private final DrmSessionManager<ExoMediaCrypto> f15602q;

    /* renamed from: r */
    private final boolean f15603r;

    /* renamed from: s */
    private final AudioRendererEventListener.C2456a f15604s;

    /* renamed from: t */
    private final AudioSink f15605t;

    /* renamed from: u */
    private final FormatHolder f15606u;

    /* renamed from: v */
    private final DecoderInputBuffer f15607v;

    /* renamed from: w */
    private DecoderCounters f15608w;

    /* renamed from: x */
    private Format f15609x;

    /* renamed from: y */
    private int f15610y;

    /* renamed from: z */
    private int f15611z;

    /* renamed from: a */
    protected abstract int m26054a(DrmSessionManager<ExoMediaCrypto> dVar, Format format);

    /* renamed from: a */
    protected abstract SimpleDecoder<DecoderInputBuffer, ? extends SimpleOutputBuffer, ? extends AudioDecoderException> m26058a(Format format, ExoMediaCrypto fVar) throws AudioDecoderException;

    /* renamed from: a */
    protected void m26059a(int i, long j, long j2) {
    }

    @Override // com.google.android.exoplayer2.BaseRenderer, com.google.android.exoplayer2.Renderer
    /* renamed from: c */
    public MediaClock mo24848c() {
        return this;
    }

    /* renamed from: c */
    protected void m26050c(int i) {
    }

    /* renamed from: u */
    protected void m26049u() {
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
        this.f15602q = dVar2;
        this.f15603r = z;
        this.f15604s = new AudioRendererEventListener.C2456a(handler, dVar);
        this.f15605t = audioSink;
        audioSink.mo26199a(new C2468a());
        this.f15606u = new FormatHolder();
        this.f15607v = DecoderInputBuffer.m26002e();
        this.f15593F = 0;
        this.f15595H = true;
    }

    @Override // com.google.android.exoplayer2.RendererCapabilities
    /* renamed from: a */
    public final int mo22581a(Format format) {
        int a = m26054a(this.f15602q, format);
        if (a <= 2) {
            return a;
        }
        return a | (C2855ab.f20360a >= 21 ? 32 : 0) | 8;
    }

    /* renamed from: b */
    protected final boolean m26053b(int i) {
        return this.f15605t.mo26206a(i);
    }

    @Override // com.google.android.exoplayer2.Renderer
    /* renamed from: a */
    public void mo23758a(long j, long j2) throws ExoPlaybackException {
        if (this.f15600M) {
            try {
                this.f15605t.mo26187c();
            } catch (AudioSink.WriteException e) {
                throw ExoPlaybackException.createForRenderer(e, m26343s());
            }
        } else {
            if (this.f15609x == null) {
                this.f15607v.mo23761a();
                int a = m26347a(this.f15606u, this.f15607v, true);
                if (a == -5) {
                    m26052b(this.f15606u.f17333a);
                } else if (a == -4) {
                    Assertions.m22985b(this.f15607v.m25995c());
                    this.f15599L = true;
                    m26045y();
                    return;
                } else {
                    return;
                }
            }
            m26062A();
            if (this.f15588A != null) {
                try {
                    TraceUtil.m22696a("drainAndFeed");
                    while (m26047w()) {
                    }
                    while (m26046x()) {
                    }
                    TraceUtil.m22697a();
                    this.f15608w.m25983a();
                } catch (AudioDecoderException | AudioSink.ConfigurationException | AudioSink.InitializationException | AudioSink.WriteException e2) {
                    throw ExoPlaybackException.createForRenderer(e2, m26343s());
                }
            }
        }
    }

    /* renamed from: v */
    protected Format m26048v() {
        return Format.m26367a((String) null, MimeTypes.f20475w, (String) null, -1, -1, this.f15609x.f15226u, this.f15609x.f15227v, 2, (List<byte[]>) null, (DrmInitData) null, 0, (String) null);
    }

    /* renamed from: w */
    private boolean m26047w() throws ExoPlaybackException, AudioDecoderException, AudioSink.ConfigurationException, AudioSink.InitializationException, AudioSink.WriteException {
        if (this.f15590C == null) {
            this.f15590C = (SimpleOutputBuffer) this.f15588A.mo23821c();
            if (this.f15590C == null) {
                return false;
            }
            this.f15608w.f15716f += this.f15590C.f15721b;
        }
        if (this.f15590C.m25995c()) {
            if (this.f15593F == 2) {
                m26061B();
                m26062A();
                this.f15595H = true;
            } else {
                this.f15590C.mo23759e();
                this.f15590C = null;
                m26045y();
            }
            return false;
        }
        if (this.f15595H) {
            Format v = m26048v();
            this.f15605t.mo26205a(v.f15228w, v.f15226u, v.f15227v, 0, null, this.f15610y, this.f15611z);
            this.f15595H = false;
        }
        if (!this.f15605t.mo26195a(this.f15590C.f15736c, this.f15590C.f15720a)) {
            return false;
        }
        this.f15608w.f15715e++;
        this.f15590C.mo23759e();
        this.f15590C = null;
        return true;
    }

    /* renamed from: x */
    private boolean m26046x() throws AudioDecoderException, ExoPlaybackException {
        SimpleDecoder<DecoderInputBuffer, ? extends SimpleOutputBuffer, ? extends AudioDecoderException> fVar = this.f15588A;
        if (fVar == null || this.f15593F == 2 || this.f15599L) {
            return false;
        }
        if (this.f15589B == null) {
            this.f15589B = fVar.mo23823b();
            if (this.f15589B == null) {
                return false;
            }
        }
        if (this.f15593F == 1) {
            this.f15589B.m25991d_(4);
            this.f15588A.m25980a((SimpleDecoder<DecoderInputBuffer, ? extends SimpleOutputBuffer, ? extends AudioDecoderException>) this.f15589B);
            this.f15589B = null;
            this.f15593F = 2;
            return false;
        }
        int a = this.f15601N ? -4 : m26347a(this.f15606u, this.f15589B, false);
        if (a == -3) {
            return false;
        }
        if (a == -5) {
            m26052b(this.f15606u.f17333a);
            return true;
        } else if (this.f15589B.m25995c()) {
            this.f15599L = true;
            this.f15588A.m25980a((SimpleDecoder<DecoderInputBuffer, ? extends SimpleOutputBuffer, ? extends AudioDecoderException>) this.f15589B);
            this.f15589B = null;
            return false;
        } else {
            this.f15601N = m26051b(this.f15589B.m25998g());
            if (this.f15601N) {
                return false;
            }
            this.f15589B.m25997h();
            m26055a(this.f15589B);
            this.f15588A.m25980a((SimpleDecoder<DecoderInputBuffer, ? extends SimpleOutputBuffer, ? extends AudioDecoderException>) this.f15589B);
            this.f15594G = true;
            this.f15608w.f15713c++;
            this.f15589B = null;
            return true;
        }
    }

    /* renamed from: b */
    private boolean m26051b(boolean z) throws ExoPlaybackException {
        if (this.f15591D == null || (!z && this.f15603r)) {
            return false;
        }
        int e = this.f15591D.mo25897e();
        if (e != 1) {
            return e != 4;
        }
        throw ExoPlaybackException.createForRenderer(this.f15591D.mo25896f(), m26343s());
    }

    /* renamed from: y */
    private void m26045y() throws ExoPlaybackException {
        this.f15600M = true;
        try {
            this.f15605t.mo26187c();
        } catch (AudioSink.WriteException e) {
            throw ExoPlaybackException.createForRenderer(e, m26343s());
        }
    }

    /* renamed from: z */
    private void m26044z() throws ExoPlaybackException {
        this.f15601N = false;
        if (this.f15593F != 0) {
            m26061B();
            m26062A();
            return;
        }
        this.f15589B = null;
        SimpleOutputBuffer gVar = this.f15590C;
        if (gVar != null) {
            gVar.mo23759e();
            this.f15590C = null;
        }
        this.f15588A.mo23820d();
        this.f15594G = false;
    }

    @Override // com.google.android.exoplayer2.Renderer
    /* renamed from: o */
    public boolean mo23755o() {
        return this.f15600M && this.f15605t.mo26183d();
    }

    @Override // com.google.android.exoplayer2.Renderer
    /* renamed from: n */
    public boolean mo22633n() {
        return this.f15605t.mo26179e() || (this.f15609x != null && !this.f15601N && (m26342t() || this.f15590C != null));
    }

    @Override // com.google.android.exoplayer2.util.MediaClock
    /* renamed from: d */
    public long mo22724d() {
        if (mo24845g_() == 2) {
            m26060C();
        }
        return this.f15596I;
    }

    @Override // com.google.android.exoplayer2.util.MediaClock
    /* renamed from: a */
    public PlaybackParameters mo22726a(PlaybackParameters uVar) {
        return this.f15605t.mo26196a(uVar);
    }

    @Override // com.google.android.exoplayer2.util.MediaClock
    /* renamed from: e */
    public PlaybackParameters mo22723e() {
        return this.f15605t.mo26176f();
    }

    @Override // com.google.android.exoplayer2.BaseRenderer
    /* renamed from: a */
    protected void mo22651a(boolean z) throws ExoPlaybackException {
        this.f15608w = new DecoderCounters();
        this.f15604s.m26134a(this.f15608w);
        int i = m26344r().f20696b;
        if (i != 0) {
            this.f15605t.mo26186c(i);
        } else {
            this.f15605t.mo26174g();
        }
    }

    @Override // com.google.android.exoplayer2.BaseRenderer
    /* renamed from: a */
    protected void mo22669a(long j, boolean z) throws ExoPlaybackException {
        this.f15605t.mo26172i();
        this.f15596I = j;
        this.f15597J = true;
        this.f15598K = true;
        this.f15599L = false;
        this.f15600M = false;
        if (this.f15588A != null) {
            m26044z();
        }
    }

    @Override // com.google.android.exoplayer2.BaseRenderer
    /* renamed from: e_ */
    protected void mo22635e_() {
        this.f15605t.mo26208a();
    }

    @Override // com.google.android.exoplayer2.BaseRenderer
    /* renamed from: f_ */
    protected void mo22634f_() {
        m26060C();
        this.f15605t.mo26173h();
    }

    @Override // com.google.android.exoplayer2.BaseRenderer
    /* renamed from: p */
    protected void mo22632p() {
        this.f15609x = null;
        this.f15595H = true;
        this.f15601N = false;
        try {
            m26061B();
            this.f15605t.mo26171j();
            try {
                if (this.f15591D != null) {
                    this.f15602q.mo25898a(this.f15591D);
                }
                try {
                    if (!(this.f15592E == null || this.f15592E == this.f15591D)) {
                        this.f15602q.mo25898a(this.f15592E);
                    }
                } finally {
                }
            } catch (Throwable th) {
                try {
                    if (!(this.f15592E == null || this.f15592E == this.f15591D)) {
                        this.f15602q.mo25898a(this.f15592E);
                    }
                    throw th;
                } finally {
                }
            }
        } catch (Throwable th2) {
            try {
                if (this.f15591D != null) {
                    this.f15602q.mo25898a(this.f15591D);
                }
                try {
                    if (!(this.f15592E == null || this.f15592E == this.f15591D)) {
                        this.f15602q.mo25898a(this.f15592E);
                    }
                    throw th2;
                } finally {
                }
            } catch (Throwable th3) {
                try {
                    if (!(this.f15592E == null || this.f15592E == this.f15591D)) {
                        this.f15602q.mo25898a(this.f15592E);
                    }
                    throw th3;
                } finally {
                }
            }
        }
    }

    @Override // com.google.android.exoplayer2.BaseRenderer, com.google.android.exoplayer2.PlayerMessage.AbstractC2883b
    /* renamed from: a */
    public void mo22583a(int i, Object obj) throws ExoPlaybackException {
        switch (i) {
            case 2:
                this.f15605t.mo26207a(((Float) obj).floatValue());
                return;
            case 3:
                this.f15605t.mo26197a((AudioAttributes) obj);
                return;
            default:
                super.mo22583a(i, obj);
                return;
        }
    }

    /* renamed from: A */
    private void m26062A() throws ExoPlaybackException {
        if (this.f15588A == null) {
            this.f15591D = this.f15592E;
            ExoMediaCrypto fVar = null;
            DrmSession<ExoMediaCrypto> drmSession = this.f15591D;
            if (drmSession == null || (fVar = drmSession.mo25895g()) != null || this.f15591D.mo25896f() != null) {
                try {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    TraceUtil.m22696a("createAudioDecoder");
                    this.f15588A = m26058a(this.f15609x, fVar);
                    TraceUtil.m22697a();
                    long elapsedRealtime2 = SystemClock.elapsedRealtime();
                    this.f15604s.m26133a(this.f15588A.mo23828a(), elapsedRealtime2, elapsedRealtime2 - elapsedRealtime);
                    this.f15608w.f15711a++;
                } catch (AudioDecoderException e) {
                    throw ExoPlaybackException.createForRenderer(e, m26343s());
                }
            }
        }
    }

    /* renamed from: B */
    private void m26061B() {
        SimpleDecoder<DecoderInputBuffer, ? extends SimpleOutputBuffer, ? extends AudioDecoderException> fVar = this.f15588A;
        if (fVar != null) {
            this.f15589B = null;
            this.f15590C = null;
            fVar.mo23819e();
            this.f15588A = null;
            this.f15608w.f15712b++;
            this.f15593F = 0;
            this.f15594G = false;
        }
    }

    /* renamed from: b */
    private void m26052b(Format format) throws ExoPlaybackException {
        Format format2 = this.f15609x;
        this.f15609x = format;
        if (!C2855ab.m22955a(this.f15609x.f15216k, format2 == null ? null : format2.f15216k)) {
            if (this.f15609x.f15216k != null) {
                DrmSessionManager<ExoMediaCrypto> dVar = this.f15602q;
                if (dVar != null) {
                    this.f15592E = dVar.mo25900a(Looper.myLooper(), this.f15609x.f15216k);
                    DrmSession<ExoMediaCrypto> drmSession = this.f15592E;
                    if (drmSession == this.f15591D) {
                        this.f15602q.mo25898a(drmSession);
                    }
                } else {
                    throw ExoPlaybackException.createForRenderer(new IllegalStateException("Media requires a DrmSessionManager"), m26343s());
                }
            } else {
                this.f15592E = null;
            }
        }
        if (this.f15594G) {
            this.f15593F = 1;
        } else {
            m26061B();
            m26062A();
            this.f15595H = true;
        }
        this.f15610y = format.f15229x;
        this.f15611z = format.f15230y;
        this.f15604s.m26136a(format);
    }

    /* renamed from: a */
    private void m26055a(DecoderInputBuffer decoderInputBuffer) {
        if (this.f15597J && !decoderInputBuffer.m25990j_()) {
            if (Math.abs(decoderInputBuffer.f15696f - this.f15596I) > 500000) {
                this.f15596I = decoderInputBuffer.f15696f;
            }
            this.f15597J = false;
        }
    }

    /* renamed from: C */
    private void m26060C() {
        long a = this.f15605t.mo26194a(mo23755o());
        if (a != Long.MIN_VALUE) {
            if (!this.f15598K) {
                a = Math.max(this.f15596I, a);
            }
            this.f15596I = a;
            this.f15598K = false;
        }
    }

    /* compiled from: SimpleDecoderAudioRenderer.java */
    /* renamed from: com.google.android.exoplayer2.audio.m$a */
    /* loaded from: classes.dex */
    private final class C2468a implements AudioSink.AbstractC2444a {
        private C2468a() {
        }

        @Override // com.google.android.exoplayer2.audio.AudioSink.AbstractC2444a
        /* renamed from: a */
        public void mo26042a(int i) {
            SimpleDecoderAudioRenderer.this.f15604s.m26138a(i);
            SimpleDecoderAudioRenderer.this.m26050c(i);
        }

        @Override // com.google.android.exoplayer2.audio.AudioSink.AbstractC2444a
        /* renamed from: a */
        public void mo26043a() {
            SimpleDecoderAudioRenderer.this.m26049u();
            SimpleDecoderAudioRenderer.this.f15598K = true;
        }

        @Override // com.google.android.exoplayer2.audio.AudioSink.AbstractC2444a
        /* renamed from: a */
        public void mo26041a(int i, long j, long j2) {
            SimpleDecoderAudioRenderer.this.f15604s.m26137a(i, j, j2);
            SimpleDecoderAudioRenderer.this.m26059a(i, j, j2);
        }
    }
}
