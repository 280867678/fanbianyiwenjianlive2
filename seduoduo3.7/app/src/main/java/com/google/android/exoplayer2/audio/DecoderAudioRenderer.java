package com.google.android.exoplayer2.audio;

import android.os.Handler;
import android.os.SystemClock;
import androidx.annotation.CallSuper;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.BaseRenderer;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.FormatHolder;
import com.google.android.exoplayer2.PlaybackParameters;
import com.google.android.exoplayer2.audio.AudioRendererEventListener;
import com.google.android.exoplayer2.audio.AudioSink;
import com.google.android.exoplayer2.decoder.Decoder;
import com.google.android.exoplayer2.decoder.DecoderCounters;
import com.google.android.exoplayer2.decoder.DecoderException;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.decoder.DecoderReuseEvaluation;
import com.google.android.exoplayer2.decoder.SimpleOutputBuffer;
import com.google.android.exoplayer2.drm.DrmSession;
import com.google.android.exoplayer2.drm.ExoMediaCrypto;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.MediaClock;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.TraceUtil;
import com.google.android.exoplayer2.util.Util;
import p013c.p017b.p018a.p019a.RendererCapabilities;

/* loaded from: classes.dex */
public abstract class DecoderAudioRenderer<T extends Decoder<DecoderInputBuffer, ? extends SimpleOutputBuffer, ? extends DecoderException>> extends BaseRenderer implements MediaClock {

    /* renamed from: A */
    public boolean f14632A;

    /* renamed from: B */
    public boolean f14633B;

    /* renamed from: C */
    public long f14634C;

    /* renamed from: D */
    public boolean f14635D;

    /* renamed from: E */
    public boolean f14636E;

    /* renamed from: F */
    public boolean f14637F;

    /* renamed from: G */
    public boolean f14638G;

    /* renamed from: m */
    public final AudioRendererEventListener.EventDispatcher f14639m;

    /* renamed from: n */
    public final AudioSink f14640n;

    /* renamed from: o */
    public final DecoderInputBuffer f14641o;

    /* renamed from: p */
    public DecoderCounters f14642p;

    /* renamed from: q */
    public Format f14643q;

    /* renamed from: r */
    public int f14644r;

    /* renamed from: s */
    public int f14645s;

    /* renamed from: t */
    public boolean f14646t;
    @Nullable

    /* renamed from: u */
    public T f14647u;
    @Nullable

    /* renamed from: v */
    public DecoderInputBuffer f14648v;
    @Nullable

    /* renamed from: w */
    public SimpleOutputBuffer f14649w;
    @Nullable

    /* renamed from: x */
    public DrmSession f14650x;
    @Nullable

    /* renamed from: y */
    public DrmSession f14651y;

    /* renamed from: z */
    public int f14652z;

    /* loaded from: classes.dex */
    private final class AudioSinkListener implements AudioSink.Listener {
        public AudioSinkListener() {
        }

        @Override // com.google.android.exoplayer2.audio.AudioSink.Listener
        /* renamed from: a */
        public void mo29688a() {
            DecoderAudioRenderer.this.m29819B();
        }

        @Override // com.google.android.exoplayer2.audio.AudioSink.Listener
        /* renamed from: b */
        public /* synthetic */ void mo29684b() {
            p013c.p017b.p018a.p019a.p021b.AudioSink.m35971a(this);
        }

        @Override // com.google.android.exoplayer2.audio.AudioSink.Listener
        /* renamed from: b */
        public /* synthetic */ void mo29683b(long j) {
            p013c.p017b.p018a.p019a.p021b.AudioSink.m35970a(this, j);
        }

        @Override // com.google.android.exoplayer2.audio.AudioSink.Listener
        public void onSkipSilenceEnabledChanged(boolean z) {
            DecoderAudioRenderer.this.f14639m.m29861b(z);
        }

        @Override // com.google.android.exoplayer2.audio.AudioSink.Listener
        /* renamed from: a */
        public void mo29686a(long j) {
            DecoderAudioRenderer.this.f14639m.m29867b(j);
        }

        @Override // com.google.android.exoplayer2.audio.AudioSink.Listener
        /* renamed from: a */
        public void mo29687a(int i, long j, long j2) {
            DecoderAudioRenderer.this.f14639m.m29868b(i, j, j2);
        }

        @Override // com.google.android.exoplayer2.audio.AudioSink.Listener
        /* renamed from: a */
        public void mo29685a(Exception exc) {
            Log.m25599a("DecoderAudioRenderer", "Audio sink error", exc);
            DecoderAudioRenderer.this.f14639m.m29864b(exc);
        }
    }

    public DecoderAudioRenderer() {
        this((Handler) null, (AudioRendererEventListener) null, new AudioProcessor[0]);
    }

    /* renamed from: A */
    public final void m29820A() throws ExoPlaybackException {
        if (this.f14647u == null) {
            m29810a(this.f14651y);
            ExoMediaCrypto exoMediaCrypto = null;
            DrmSession drmSession = this.f14650x;
            if (drmSession == null || (exoMediaCrypto = drmSession.mo29460c()) != null || this.f14650x.mo29459d() != null) {
                try {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    TraceUtil.m25372a("createAudioDecoder");
                    this.f14647u = m29815a(this.f14643q, exoMediaCrypto);
                    TraceUtil.m25373a();
                    long elapsedRealtime2 = SystemClock.elapsedRealtime();
                    this.f14639m.m29870a(this.f14647u.getName(), elapsedRealtime2, elapsedRealtime2 - elapsedRealtime);
                    this.f14642p.f14839a++;
                } catch (DecoderException e) {
                    Log.m25599a("DecoderAudioRenderer", "Audio codec error", e);
                    this.f14639m.m29872a(e);
                    throw m30784a(e, this.f14643q);
                } catch (OutOfMemoryError e2) {
                    throw m30784a(e2, this.f14643q);
                }
            }
        }
    }

    @CallSuper
    /* renamed from: B */
    public void m29819B() {
        this.f14636E = true;
    }

    /* renamed from: C */
    public final void m29818C() throws AudioSink.WriteException {
        this.f14638G = true;
        this.f14640n.mo29700f();
    }

    /* renamed from: D */
    public final void m29817D() {
        this.f14648v = null;
        this.f14649w = null;
        this.f14652z = 0;
        this.f14632A = false;
        T t = this.f14647u;
        if (t != null) {
            this.f14642p.f14840b++;
            t.release();
            this.f14639m.m29871a(this.f14647u.getName());
            this.f14647u = null;
        }
        m29810a((DrmSession) null);
    }

    /* renamed from: E */
    public final void m29816E() {
        long a = this.f14640n.mo29707a(mo25063c());
        if (a != Long.MIN_VALUE) {
            if (!this.f14636E) {
                a = Math.max(this.f14634C, a);
            }
            this.f14634C = a;
            this.f14636E = false;
        }
    }

    /* renamed from: a */
    public abstract Format m29812a(T t);

    /* renamed from: a */
    public abstract T m29815a(Format format, @Nullable ExoMediaCrypto exoMediaCrypto) throws DecoderException;

    /* renamed from: b */
    public abstract int m29808b(Format format);

    @Override // com.google.android.exoplayer2.Renderer
    /* renamed from: b */
    public boolean mo25064b() {
        return this.f14640n.mo29706b() || (this.f14643q != null && (m30777s() || this.f14649w != null));
    }

    @Override // com.google.android.exoplayer2.Renderer
    /* renamed from: c */
    public boolean mo25063c() {
        return this.f14638G && this.f14640n.mo29703c();
    }

    @Override // com.google.android.exoplayer2.util.MediaClock
    /* renamed from: k */
    public long mo25419k() {
        if (getState() == 2) {
            m29816E();
        }
        return this.f14634C;
    }

    @Override // com.google.android.exoplayer2.BaseRenderer, com.google.android.exoplayer2.Renderer
    @Nullable
    /* renamed from: m */
    public MediaClock mo26427m() {
        return this;
    }

    @Override // com.google.android.exoplayer2.BaseRenderer
    /* renamed from: t */
    public void mo25062t() {
        this.f14643q = null;
        this.f14633B = true;
        try {
            m29807b((DrmSession) null);
            m29817D();
            this.f14640n.reset();
        } finally {
            this.f14639m.m29873a(this.f14642p);
        }
    }

    @Override // com.google.android.exoplayer2.BaseRenderer
    /* renamed from: v */
    public void mo25128v() {
        this.f14640n.play();
    }

    @Override // com.google.android.exoplayer2.BaseRenderer
    /* renamed from: w */
    public void mo25127w() {
        m29816E();
        this.f14640n.pause();
    }

    /* renamed from: x */
    public final boolean m29806x() throws ExoPlaybackException, DecoderException, AudioSink.ConfigurationException, AudioSink.InitializationException, AudioSink.WriteException {
        if (this.f14649w == null) {
            this.f14649w = (SimpleOutputBuffer) this.f14647u.mo26857a();
            SimpleOutputBuffer simpleOutputBuffer = this.f14649w;
            if (simpleOutputBuffer == null) {
                return false;
            }
            int i = simpleOutputBuffer.f14865c;
            if (i > 0) {
                this.f14642p.f14844f += i;
                this.f14640n.mo29699g();
            }
        }
        if (this.f14649w.m29593f()) {
            if (this.f14652z == 2) {
                m29817D();
                m29820A();
                this.f14633B = true;
            } else {
                this.f14649w.mo25122h();
                this.f14649w = null;
                try {
                    m29818C();
                } catch (AudioSink.WriteException e) {
                    throw m30783a(e, e.f14577c, e.f14576b);
                }
            }
            return false;
        }
        if (this.f14633B) {
            this.f14640n.mo29713a(m29812a((DecoderAudioRenderer<T>) this.f14647u).m30541a().m30512d(this.f14644r).m30509e(this.f14645s).m30531a(), 0, (int[]) null);
            this.f14633B = false;
        }
        AudioSink audioSink = this.f14640n;
        SimpleOutputBuffer simpleOutputBuffer2 = this.f14649w;
        if (!audioSink.mo29708a(simpleOutputBuffer2.f14880e, simpleOutputBuffer2.f14864b, 1)) {
            return false;
        }
        this.f14642p.f14843e++;
        this.f14649w.mo25122h();
        this.f14649w = null;
        return true;
    }

    /* renamed from: y */
    public final boolean m29805y() throws DecoderException, ExoPlaybackException {
        T t = this.f14647u;
        if (t == null || this.f14652z == 2 || this.f14637F) {
            return false;
        }
        if (this.f14648v == null) {
            this.f14648v = (DecoderInputBuffer) t.mo26851b();
            if (this.f14648v == null) {
                return false;
            }
        }
        if (this.f14652z == 1) {
            this.f14648v.m29594e(4);
            this.f14647u.mo26852a(this.f14648v);
            this.f14648v = null;
            this.f14652z = 2;
            return false;
        }
        FormatHolder p = m30780p();
        int a = m30785a(p, this.f14648v, 0);
        if (a == -5) {
            m29814a(p);
            return true;
        } else if (a != -4) {
            if (a == -3) {
                return false;
            }
            throw new IllegalStateException();
        } else if (this.f14648v.m29593f()) {
            this.f14637F = true;
            this.f14647u.mo26852a(this.f14648v);
            this.f14648v = null;
            return false;
        } else {
            this.f14648v.m29581h();
            m29811a(this.f14648v);
            this.f14647u.mo26852a(this.f14648v);
            this.f14632A = true;
            this.f14642p.f14841c++;
            this.f14648v = null;
            return true;
        }
    }

    /* renamed from: z */
    public final void m29804z() throws ExoPlaybackException {
        if (this.f14652z != 0) {
            m29817D();
            m29820A();
            return;
        }
        this.f14648v = null;
        SimpleOutputBuffer simpleOutputBuffer = this.f14649w;
        if (simpleOutputBuffer != null) {
            simpleOutputBuffer.mo25122h();
            this.f14649w = null;
        }
        this.f14647u.flush();
        this.f14632A = false;
    }

    public DecoderAudioRenderer(@Nullable Handler handler, @Nullable AudioRendererEventListener audioRendererEventListener, AudioProcessor... audioProcessorArr) {
        this(handler, audioRendererEventListener, null, audioProcessorArr);
    }

    @Override // com.google.android.exoplayer2.RendererCapabilities
    /* renamed from: a */
    public final int mo25067a(Format format) {
        int i = 0;
        if (!MimeTypes.m25567k(format.f13932l)) {
            return RendererCapabilities.m36055a(0);
        }
        int b = m29808b(format);
        if (b <= 2) {
            return RendererCapabilities.m36055a(b);
        }
        if (Util.f19577a >= 21) {
            i = 32;
        }
        return RendererCapabilities.m36054a(b, 8, i);
    }

    public DecoderAudioRenderer(@Nullable Handler handler, @Nullable AudioRendererEventListener audioRendererEventListener, @Nullable AudioCapabilities audioCapabilities, AudioProcessor... audioProcessorArr) {
        this(handler, audioRendererEventListener, new DefaultAudioSink(audioCapabilities, audioProcessorArr));
    }

    /* renamed from: b */
    public final void m29807b(@Nullable DrmSession drmSession) {
        p013c.p017b.p018a.p019a.p023d.DrmSession.m35969a(this.f14651y, drmSession);
        this.f14651y = drmSession;
    }

    public DecoderAudioRenderer(@Nullable Handler handler, @Nullable AudioRendererEventListener audioRendererEventListener, AudioSink audioSink) {
        super(1);
        this.f14639m = new AudioRendererEventListener.EventDispatcher(handler, audioRendererEventListener);
        this.f14640n = audioSink;
        audioSink.mo29710a(new AudioSinkListener());
        this.f14641o = DecoderInputBuffer.m29578j();
        this.f14652z = 0;
        this.f14633B = true;
    }

    @Override // com.google.android.exoplayer2.Renderer
    /* renamed from: a */
    public void mo25069a(long j, long j2) throws ExoPlaybackException {
        if (this.f14638G) {
            try {
                this.f14640n.mo29700f();
            } catch (AudioSink.WriteException e) {
                throw m30783a(e, e.f14577c, e.f14576b);
            }
        } else {
            if (this.f14643q == null) {
                FormatHolder p = m30780p();
                this.f14641o.mo26949c();
                int a = m30785a(p, this.f14641o, 2);
                if (a == -5) {
                    m29814a(p);
                } else if (a == -4) {
                    Assertions.m25710b(this.f14641o.m29593f());
                    this.f14637F = true;
                    try {
                        m29818C();
                        return;
                    } catch (AudioSink.WriteException e2) {
                        throw m30784a(e2, (Format) null);
                    }
                } else {
                    return;
                }
            }
            m29820A();
            if (this.f14647u != null) {
                try {
                    TraceUtil.m25372a("drainAndFeed");
                    while (m29806x()) {
                    }
                    while (m29805y()) {
                    }
                    TraceUtil.m25373a();
                    this.f14642p.m29586a();
                } catch (AudioSink.ConfigurationException e3) {
                    throw m30784a(e3, e3.f14569a);
                } catch (AudioSink.InitializationException e4) {
                    throw m30783a(e4, e4.f14572c, e4.f14571b);
                } catch (AudioSink.WriteException e5) {
                    throw m30783a(e5, e5.f14577c, e5.f14576b);
                } catch (DecoderException e6) {
                    Log.m25599a("DecoderAudioRenderer", "Audio codec error", e6);
                    this.f14639m.m29872a(e6);
                    throw m30784a(e6, this.f14643q);
                }
            }
        }
    }

    /* renamed from: a */
    public DecoderReuseEvaluation m29809a(String str, Format format, Format format2) {
        return new DecoderReuseEvaluation(str, format, format2, 0, 1);
    }

    @Override // com.google.android.exoplayer2.util.MediaClock
    /* renamed from: a */
    public void mo25422a(PlaybackParameters playbackParameters) {
        this.f14640n.mo29712a(playbackParameters);
    }

    @Override // com.google.android.exoplayer2.util.MediaClock
    /* renamed from: a */
    public PlaybackParameters mo25424a() {
        return this.f14640n.mo29717a();
    }

    @Override // com.google.android.exoplayer2.BaseRenderer
    /* renamed from: a */
    public void mo25159a(boolean z, boolean z2) throws ExoPlaybackException {
        this.f14642p = new DecoderCounters();
        this.f14639m.m29865b(this.f14642p);
        if (m30781o().f14230b) {
            this.f14640n.mo29698h();
        } else {
            this.f14640n.mo29702d();
        }
    }

    @Override // com.google.android.exoplayer2.BaseRenderer
    /* renamed from: a */
    public void mo25068a(long j, boolean z) throws ExoPlaybackException {
        if (this.f14646t) {
            this.f14640n.mo29701e();
        } else {
            this.f14640n.flush();
        }
        this.f14634C = j;
        this.f14635D = true;
        this.f14636E = true;
        this.f14637F = false;
        this.f14638G = false;
        if (this.f14647u != null) {
            m29804z();
        }
    }

    @Override // com.google.android.exoplayer2.BaseRenderer, com.google.android.exoplayer2.PlayerMessage.Target
    /* renamed from: a */
    public void mo25070a(int i, @Nullable Object obj) throws ExoPlaybackException {
        if (i == 2) {
            this.f14640n.mo29716a(((Float) obj).floatValue());
        } else if (i == 3) {
            this.f14640n.mo29711a((AudioAttributes) obj);
        } else if (i == 5) {
            this.f14640n.mo29709a((AuxEffectInfo) obj);
        } else if (i == 101) {
            this.f14640n.mo29704b(((Boolean) obj).booleanValue());
        } else if (i != 102) {
            super.mo25070a(i, obj);
        } else {
            this.f14640n.mo29715a(((Integer) obj).intValue());
        }
    }

    /* renamed from: a */
    public final void m29810a(@Nullable DrmSession drmSession) {
        p013c.p017b.p018a.p019a.p023d.DrmSession.m35969a(this.f14650x, drmSession);
        this.f14650x = drmSession;
    }

    /* renamed from: a */
    public final void m29814a(FormatHolder formatHolder) throws ExoPlaybackException {
        DecoderReuseEvaluation decoderReuseEvaluation;
        Format format = formatHolder.f13978b;
        Assertions.m25717a(format);
        Format format2 = format;
        m29807b(formatHolder.f13977a);
        Format format3 = this.f14643q;
        this.f14643q = format2;
        this.f14644r = format2.f13916B;
        this.f14645s = format2.f13917C;
        T t = this.f14647u;
        if (t == null) {
            m29820A();
            this.f14639m.m29874a(this.f14643q, null);
            return;
        }
        if (this.f14651y != this.f14650x) {
            decoderReuseEvaluation = new DecoderReuseEvaluation(t.getName(), format3, format2, 0, 128);
        } else {
            decoderReuseEvaluation = m29809a(t.getName(), format3, format2);
        }
        if (decoderReuseEvaluation.f14862d == 0) {
            if (this.f14632A) {
                this.f14652z = 1;
            } else {
                m29817D();
                m29820A();
                this.f14633B = true;
            }
        }
        this.f14639m.m29874a(this.f14643q, decoderReuseEvaluation);
    }

    /* renamed from: a */
    public void m29811a(DecoderInputBuffer decoderInputBuffer) {
        if (this.f14635D && !decoderInputBuffer.m29595e()) {
            if (Math.abs(decoderInputBuffer.f14853e - this.f14634C) > 500000) {
                this.f14634C = decoderInputBuffer.f14853e;
            }
            this.f14635D = false;
        }
    }
}
