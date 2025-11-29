package com.google.android.exoplayer2.audio;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.audio.AudioSink;
import com.google.android.exoplayer2.audio.d;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.decoder.d;
import com.google.android.exoplayer2.decoder.f;
import com.google.android.exoplayer2.decoder.g;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.drm.DrmSession;
import com.google.android.exoplayer2.l;
import com.google.android.exoplayer2.s;
import com.google.android.exoplayer2.util.b0;
import com.google.android.exoplayer2.util.n;
import com.google.android.exoplayer2.util.z;
import java.util.List;

/* compiled from: SimpleDecoderAudioRenderer.java */
/* loaded from: classes.dex */
public abstract class m extends com.google.android.exoplayer2.a implements com.google.android.exoplayer2.util.m {
    private static final int V0 = 0;
    private static final int W0 = 1;
    private static final int X0 = 2;
    private final AudioSink A0;
    private final l B0;
    private final DecoderInputBuffer C0;
    private d D0;
    private Format E0;
    private int F0;
    private int G0;
    private f<DecoderInputBuffer, ? extends g, ? extends AudioDecoderException> H0;
    private DecoderInputBuffer I0;
    private g J0;
    private DrmSession<com.google.android.exoplayer2.drm.f> K0;
    private DrmSession<com.google.android.exoplayer2.drm.f> L0;
    private int M0;
    private boolean N0;
    private boolean O0;
    private long P0;
    private boolean Q0;
    private boolean R0;
    private boolean S0;
    private boolean T0;
    private boolean U0;
    private final com.google.android.exoplayer2.drm.d<com.google.android.exoplayer2.drm.f> x0;
    private final boolean y0;
    private final d.a z0;

    public m() {
        this((Handler) null, (d) null, new AudioProcessor[0]);
    }

    private void A() throws ExoPlaybackException {
        this.T0 = true;
        try {
            this.A0.d();
        } catch (AudioSink.WriteException e) {
            throw ExoPlaybackException.createForRenderer(e, o());
        }
    }

    private void B() {
        f<DecoderInputBuffer, ? extends g, ? extends AudioDecoderException> fVar = this.H0;
        if (fVar != null) {
            this.I0 = null;
            this.J0 = null;
            fVar.release();
            this.H0 = null;
            this.D0.f4562b++;
            this.M0 = 0;
            this.N0 = false;
        }
    }

    private void C() {
        long a2 = this.A0.a(b());
        if (a2 != Long.MIN_VALUE) {
            if (!this.R0) {
                a2 = Math.max(this.P0, a2);
            }
            this.P0 = a2;
            this.R0 = false;
        }
    }

    private boolean b(boolean z) throws ExoPlaybackException {
        if (this.K0 == null || (!z && this.y0)) {
            return false;
        }
        int state = this.K0.getState();
        if (state != 1) {
            return state != 4;
        }
        throw ExoPlaybackException.createForRenderer(this.K0.d(), o());
    }

    private boolean w() throws ExoPlaybackException, AudioDecoderException, AudioSink.ConfigurationException, AudioSink.InitializationException, AudioSink.WriteException {
        if (this.J0 == null) {
            this.J0 = (g) this.H0.a();
            g gVar = this.J0;
            if (gVar == null) {
                return false;
            }
            this.D0.f += gVar.q0;
        }
        if (this.J0.g()) {
            if (this.M0 == 2) {
                B();
                z();
                this.O0 = true;
            } else {
                this.J0.i();
                this.J0 = null;
                A();
            }
            return false;
        }
        if (this.O0) {
            Format u = u();
            this.A0.a(u.I0, u.G0, u.H0, 0, null, this.F0, this.G0);
            this.O0 = false;
        }
        AudioSink audioSink = this.A0;
        g gVar2 = this.J0;
        if (!audioSink.a(gVar2.s0, gVar2.p0)) {
            return false;
        }
        this.D0.e++;
        this.J0.i();
        this.J0 = null;
        return true;
    }

    private boolean x() throws AudioDecoderException, ExoPlaybackException {
        f<DecoderInputBuffer, ? extends g, ? extends AudioDecoderException> fVar = this.H0;
        if (fVar == null || this.M0 == 2 || this.S0) {
            return false;
        }
        if (this.I0 == null) {
            this.I0 = fVar.b();
            if (this.I0 == null) {
                return false;
            }
        }
        if (this.M0 == 1) {
            this.I0.e(4);
            this.H0.a((f<DecoderInputBuffer, ? extends g, ? extends AudioDecoderException>) this.I0);
            this.I0 = null;
            this.M0 = 2;
            return false;
        }
        int a2 = this.U0 ? -4 : a(this.B0, this.I0, false);
        if (a2 == -3) {
            return false;
        }
        if (a2 == -5) {
            b(this.B0.f4947a);
            return true;
        } else if (this.I0.g()) {
            this.S0 = true;
            this.H0.a((f<DecoderInputBuffer, ? extends g, ? extends AudioDecoderException>) this.I0);
            this.I0 = null;
            return false;
        } else {
            this.U0 = b(this.I0.j());
            if (this.U0) {
                return false;
            }
            this.I0.i();
            a(this.I0);
            this.H0.a((f<DecoderInputBuffer, ? extends g, ? extends AudioDecoderException>) this.I0);
            this.N0 = true;
            this.D0.f4563c++;
            this.I0 = null;
            return true;
        }
    }

    private void y() throws ExoPlaybackException {
        this.U0 = false;
        if (this.M0 != 0) {
            B();
            z();
            return;
        }
        this.I0 = null;
        g gVar = this.J0;
        if (gVar != null) {
            gVar.i();
            this.J0 = null;
        }
        this.H0.flush();
        this.N0 = false;
    }

    private void z() throws ExoPlaybackException {
        if (this.H0 == null) {
            this.K0 = this.L0;
            com.google.android.exoplayer2.drm.f fVar = null;
            DrmSession<com.google.android.exoplayer2.drm.f> drmSession = this.K0;
            if (drmSession == null || (fVar = drmSession.b()) != null || this.K0.d() != null) {
                try {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    z.a("createAudioDecoder");
                    this.H0 = a(this.E0, fVar);
                    z.a();
                    long elapsedRealtime2 = SystemClock.elapsedRealtime();
                    this.z0.a(this.H0.getName(), elapsedRealtime2, elapsedRealtime2 - elapsedRealtime);
                    this.D0.f4561a++;
                } catch (AudioDecoderException e) {
                    throw ExoPlaybackException.createForRenderer(e, o());
                }
            }
        }
    }

    protected abstract int a(com.google.android.exoplayer2.drm.d<com.google.android.exoplayer2.drm.f> dVar, Format format);

    protected abstract f<DecoderInputBuffer, ? extends g, ? extends AudioDecoderException> a(Format format, com.google.android.exoplayer2.drm.f fVar) throws AudioDecoderException;

    protected void a(int i, long j, long j2) {
    }

    protected void b(int i) {
    }

    protected final boolean c(int i) {
        return this.A0.c(i);
    }

    @Override // com.google.android.exoplayer2.Renderer
    public boolean isReady() {
        return this.A0.e() || (this.E0 != null && !this.U0 && (q() || this.J0 != null));
    }

    @Override // com.google.android.exoplayer2.a, com.google.android.exoplayer2.Renderer
    public com.google.android.exoplayer2.util.m l() {
        return this;
    }

    @Override // com.google.android.exoplayer2.a
    protected void r() {
        this.E0 = null;
        this.O0 = true;
        this.U0 = false;
        try {
            B();
            this.A0.release();
            try {
                if (this.K0 != null) {
                    this.x0.a(this.K0);
                }
                try {
                    if (!(this.L0 == null || this.L0 == this.K0)) {
                        this.x0.a(this.L0);
                    }
                } finally {
                }
            } catch (Throwable th) {
                try {
                    if (!(this.L0 == null || this.L0 == this.K0)) {
                        this.x0.a(this.L0);
                    }
                    throw th;
                } finally {
                }
            }
        } catch (Throwable th2) {
            try {
                if (this.K0 != null) {
                    this.x0.a(this.K0);
                }
                try {
                    if (!(this.L0 == null || this.L0 == this.K0)) {
                        this.x0.a(this.L0);
                    }
                    throw th2;
                } finally {
                }
            } catch (Throwable th3) {
                try {
                    if (!(this.L0 == null || this.L0 == this.K0)) {
                        this.x0.a(this.L0);
                    }
                    throw th3;
                } finally {
                }
            }
        }
    }

    @Override // com.google.android.exoplayer2.a
    protected void s() {
        this.A0.play();
    }

    @Override // com.google.android.exoplayer2.a
    protected void t() {
        C();
        this.A0.pause();
    }

    protected Format u() {
        Format format = this.E0;
        return Format.a((String) null, n.w, (String) null, -1, -1, format.G0, format.H0, 2, (List<byte[]>) null, (DrmInitData) null, 0, (String) null);
    }

    protected void v() {
    }

    /* compiled from: SimpleDecoderAudioRenderer.java */
    /* loaded from: classes.dex */
    private final class b implements AudioSink.a {
        private b() {
        }

        @Override // com.google.android.exoplayer2.audio.AudioSink.a
        public void a(int i) {
            m.this.z0.a(i);
            m.this.b(i);
        }

        @Override // com.google.android.exoplayer2.audio.AudioSink.a
        public void a() {
            m.this.v();
            m.this.R0 = true;
        }

        @Override // com.google.android.exoplayer2.audio.AudioSink.a
        public void a(int i, long j, long j2) {
            m.this.z0.a(i, j, j2);
            m.this.a(i, j, j2);
        }
    }

    public m(Handler handler, d dVar, AudioProcessor... audioProcessorArr) {
        this(handler, dVar, null, null, false, audioProcessorArr);
    }

    @Override // com.google.android.exoplayer2.util.m
    public s c() {
        return this.A0.c();
    }

    public m(Handler handler, d dVar, com.google.android.exoplayer2.audio.b bVar) {
        this(handler, dVar, bVar, null, false, new AudioProcessor[0]);
    }

    @Override // com.google.android.exoplayer2.v
    public final int a(Format format) {
        int a2 = a(this.x0, format);
        if (a2 <= 2) {
            return a2;
        }
        return a2 | (b0.f5637a >= 21 ? 32 : 0) | 8;
    }

    public m(Handler handler, d dVar, com.google.android.exoplayer2.audio.b bVar, com.google.android.exoplayer2.drm.d<com.google.android.exoplayer2.drm.f> dVar2, boolean z, AudioProcessor... audioProcessorArr) {
        this(handler, dVar, dVar2, z, new DefaultAudioSink(bVar, audioProcessorArr));
    }

    @Override // com.google.android.exoplayer2.Renderer
    public boolean b() {
        return this.T0 && this.A0.b();
    }

    public m(Handler handler, d dVar, com.google.android.exoplayer2.drm.d<com.google.android.exoplayer2.drm.f> dVar2, boolean z, AudioSink audioSink) {
        super(1);
        this.x0 = dVar2;
        this.y0 = z;
        this.z0 = new d.a(handler, dVar);
        this.A0 = audioSink;
        audioSink.a(new b());
        this.B0 = new l();
        this.C0 = DecoderInputBuffer.l();
        this.M0 = 0;
        this.O0 = true;
    }

    private void b(Format format) throws ExoPlaybackException {
        Format format2 = this.E0;
        this.E0 = format;
        if (!b0.a(this.E0.w0, format2 == null ? null : format2.w0)) {
            if (this.E0.w0 != null) {
                com.google.android.exoplayer2.drm.d<com.google.android.exoplayer2.drm.f> dVar = this.x0;
                if (dVar != null) {
                    this.L0 = dVar.a(Looper.myLooper(), this.E0.w0);
                    DrmSession<com.google.android.exoplayer2.drm.f> drmSession = this.L0;
                    if (drmSession == this.K0) {
                        this.x0.a(drmSession);
                    }
                } else {
                    throw ExoPlaybackException.createForRenderer(new IllegalStateException("Media requires a DrmSessionManager"), o());
                }
            } else {
                this.L0 = null;
            }
        }
        if (this.N0) {
            this.M0 = 1;
        } else {
            B();
            z();
            this.O0 = true;
        }
        this.F0 = format.J0;
        this.G0 = format.K0;
        this.z0.a(format);
    }

    @Override // com.google.android.exoplayer2.Renderer
    public void a(long j, long j2) throws ExoPlaybackException {
        if (this.T0) {
            try {
                this.A0.d();
            } catch (AudioSink.WriteException e) {
                throw ExoPlaybackException.createForRenderer(e, o());
            }
        } else {
            if (this.E0 == null) {
                this.C0.b();
                int a2 = a(this.B0, this.C0, true);
                if (a2 == -5) {
                    b(this.B0.f4947a);
                } else if (a2 == -4) {
                    com.google.android.exoplayer2.util.a.b(this.C0.g());
                    this.S0 = true;
                    A();
                    return;
                } else {
                    return;
                }
            }
            z();
            if (this.H0 != null) {
                try {
                    z.a("drainAndFeed");
                    while (w()) {
                    }
                    while (x()) {
                    }
                    z.a();
                    this.D0.a();
                } catch (AudioDecoderException | AudioSink.ConfigurationException | AudioSink.InitializationException | AudioSink.WriteException e2) {
                    throw ExoPlaybackException.createForRenderer(e2, o());
                }
            }
        }
    }

    @Override // com.google.android.exoplayer2.util.m
    public long a() {
        if (getState() == 2) {
            C();
        }
        return this.P0;
    }

    @Override // com.google.android.exoplayer2.util.m
    public s a(s sVar) {
        return this.A0.a(sVar);
    }

    @Override // com.google.android.exoplayer2.a
    protected void a(boolean z) throws ExoPlaybackException {
        this.D0 = new com.google.android.exoplayer2.decoder.d();
        this.z0.b(this.D0);
        int i = n().f5721a;
        if (i != 0) {
            this.A0.b(i);
        } else {
            this.A0.f();
        }
    }

    @Override // com.google.android.exoplayer2.a
    protected void a(long j, boolean z) throws ExoPlaybackException {
        this.A0.a();
        this.P0 = j;
        this.Q0 = true;
        this.R0 = true;
        this.S0 = false;
        this.T0 = false;
        if (this.H0 != null) {
            y();
        }
    }

    @Override // com.google.android.exoplayer2.a, com.google.android.exoplayer2.u.b
    public void a(int i, Object obj) throws ExoPlaybackException {
        if (i == 2) {
            this.A0.a(((Float) obj).floatValue());
        } else if (i != 3) {
            super.a(i, obj);
        } else {
            this.A0.a((com.google.android.exoplayer2.audio.a) obj);
        }
    }

    private void a(DecoderInputBuffer decoderInputBuffer) {
        if (this.Q0 && !decoderInputBuffer.f()) {
            if (Math.abs(decoderInputBuffer.r0 - this.P0) > 500000) {
                this.P0 = decoderInputBuffer.r0;
            }
            this.Q0 = false;
        }
    }
}
