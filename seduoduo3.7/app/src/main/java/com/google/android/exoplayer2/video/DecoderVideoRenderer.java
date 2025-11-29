package com.google.android.exoplayer2.video;

import android.os.SystemClock;
import android.view.Surface;
import androidx.annotation.CallSuper;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.BaseRenderer;
import com.google.android.exoplayer2.C2980C;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.FormatHolder;
import com.google.android.exoplayer2.decoder.Decoder;
import com.google.android.exoplayer2.decoder.DecoderCounters;
import com.google.android.exoplayer2.decoder.DecoderException;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.decoder.DecoderReuseEvaluation;
import com.google.android.exoplayer2.drm.DrmSession;
import com.google.android.exoplayer2.drm.ExoMediaCrypto;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.TimedValueQueue;
import com.google.android.exoplayer2.util.TraceUtil;
import com.google.android.exoplayer2.video.VideoRendererEventListener;

/* loaded from: classes.dex */
public abstract class DecoderVideoRenderer extends BaseRenderer {
    @Nullable

    /* renamed from: A */
    public VideoFrameMetadataListener f19603A;
    @Nullable

    /* renamed from: B */
    public DrmSession f19604B;
    @Nullable

    /* renamed from: C */
    public DrmSession f19605C;

    /* renamed from: D */
    public int f19606D;

    /* renamed from: E */
    public boolean f19607E;

    /* renamed from: F */
    public boolean f19608F;

    /* renamed from: G */
    public boolean f19609G;

    /* renamed from: H */
    public boolean f19610H;

    /* renamed from: I */
    public long f19611I;

    /* renamed from: J */
    public long f19612J;

    /* renamed from: K */
    public boolean f19613K;

    /* renamed from: L */
    public boolean f19614L;

    /* renamed from: M */
    public boolean f19615M;
    @Nullable

    /* renamed from: N */
    public VideoSize f19616N;

    /* renamed from: O */
    public long f19617O;

    /* renamed from: P */
    public int f19618P;

    /* renamed from: Q */
    public int f19619Q;

    /* renamed from: R */
    public int f19620R;

    /* renamed from: S */
    public long f19621S;

    /* renamed from: T */
    public long f19622T;

    /* renamed from: U */
    public DecoderCounters f19623U;

    /* renamed from: m */
    public final long f19624m;

    /* renamed from: n */
    public final int f19625n;

    /* renamed from: o */
    public final VideoRendererEventListener.EventDispatcher f19626o;

    /* renamed from: p */
    public final TimedValueQueue<Format> f19627p;

    /* renamed from: q */
    public final DecoderInputBuffer f19628q;

    /* renamed from: r */
    public Format f19629r;

    /* renamed from: s */
    public Format f19630s;
    @Nullable

    /* renamed from: t */
    public Decoder<VideoDecoderInputBuffer, ? extends VideoDecoderOutputBuffer, ? extends DecoderException> f19631t;

    /* renamed from: u */
    public VideoDecoderInputBuffer f19632u;

    /* renamed from: v */
    public VideoDecoderOutputBuffer f19633v;

    /* renamed from: w */
    public int f19634w;
    @Nullable

    /* renamed from: x */
    public Object f19635x;
    @Nullable

    /* renamed from: y */
    public Surface f19636y;
    @Nullable

    /* renamed from: z */
    public VideoDecoderOutputBufferRenderer f19637z;

    /* renamed from: c */
    public static boolean m25224c(long j) {
        return j < -30000;
    }

    /* renamed from: d */
    public static boolean m25222d(long j) {
        return j < -500000;
    }

    @CallSuper
    /* renamed from: A */
    public void m25251A() throws ExoPlaybackException {
        this.f19620R = 0;
        if (this.f19606D != 0) {
            m25241K();
            m25249C();
            return;
        }
        this.f19632u = null;
        VideoDecoderOutputBuffer videoDecoderOutputBuffer = this.f19633v;
        if (videoDecoderOutputBuffer != null) {
            videoDecoderOutputBuffer.mo25122h();
            this.f19633v = null;
        }
        this.f19631t.flush();
        this.f19607E = false;
    }

    /* renamed from: B */
    public final boolean m25250B() {
        return this.f19634w != -1;
    }

    /* renamed from: C */
    public final void m25249C() throws ExoPlaybackException {
        if (this.f19631t == null) {
            m25235a(this.f19605C);
            ExoMediaCrypto exoMediaCrypto = null;
            DrmSession drmSession = this.f19604B;
            if (drmSession == null || (exoMediaCrypto = drmSession.mo29460c()) != null || this.f19604B.mo29459d() != null) {
                try {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    this.f19631t = m25237a(this.f19629r, exoMediaCrypto);
                    m25239a(this.f19634w);
                    long elapsedRealtime2 = SystemClock.elapsedRealtime();
                    this.f19626o.m25081a(this.f19631t.getName(), elapsedRealtime2, elapsedRealtime2 - elapsedRealtime);
                    this.f19623U.f14839a++;
                } catch (DecoderException e) {
                    Log.m25599a("DecoderVideoRenderer", "Video codec error", e);
                    this.f19626o.m25075b(e);
                    throw m30784a(e, this.f19629r);
                } catch (OutOfMemoryError e2) {
                    throw m30784a(e2, this.f19629r);
                }
            }
        }
    }

    /* renamed from: D */
    public final void m25248D() {
        if (this.f19618P > 0) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            this.f19626o.m25090a(this.f19618P, elapsedRealtime - this.f19617O);
            this.f19618P = 0;
            this.f19617O = elapsedRealtime;
        }
    }

    /* renamed from: E */
    public final void m25247E() {
        this.f19610H = true;
        if (!this.f19608F) {
            this.f19608F = true;
            this.f19626o.m25084a(this.f19635x);
        }
    }

    /* renamed from: F */
    public final void m25246F() {
        if (this.f19608F) {
            this.f19626o.m25084a(this.f19635x);
        }
    }

    /* renamed from: G */
    public final void m25245G() {
        VideoSize videoSize = this.f19616N;
        if (videoSize != null) {
            this.f19626o.m25076b(videoSize);
        }
    }

    /* renamed from: H */
    public final void m25244H() {
        m25245G();
        m25216x();
        if (getState() == 2) {
            m25240L();
        }
    }

    /* renamed from: I */
    public final void m25243I() {
        m25215y();
        m25216x();
    }

    /* renamed from: J */
    public final void m25242J() {
        m25245G();
        m25246F();
    }

    @CallSuper
    /* renamed from: K */
    public void m25241K() {
        this.f19632u = null;
        this.f19633v = null;
        this.f19606D = 0;
        this.f19607E = false;
        this.f19620R = 0;
        Decoder<VideoDecoderInputBuffer, ? extends VideoDecoderOutputBuffer, ? extends DecoderException> decoder = this.f19631t;
        if (decoder != null) {
            this.f19623U.f14840b++;
            decoder.release();
            this.f19626o.m25082a(this.f19631t.getName());
            this.f19631t = null;
        }
        m25235a((DrmSession) null);
    }

    /* renamed from: L */
    public final void m25240L() {
        this.f19612J = this.f19624m > 0 ? SystemClock.elapsedRealtime() + this.f19624m : -9223372036854775807L;
    }

    /* renamed from: a */
    public abstract Decoder<VideoDecoderInputBuffer, ? extends VideoDecoderOutputBuffer, ? extends DecoderException> m25237a(Format format, @Nullable ExoMediaCrypto exoMediaCrypto) throws DecoderException;

    /* renamed from: a */
    public abstract void m25239a(int i);

    @Override // com.google.android.exoplayer2.Renderer
    /* renamed from: a */
    public void mo25069a(long j, long j2) throws ExoPlaybackException {
        if (!this.f19615M) {
            if (this.f19629r == null) {
                FormatHolder p = m30780p();
                this.f19628q.mo26949c();
                int a = m30785a(p, this.f19628q, 2);
                if (a == -5) {
                    m25236a(p);
                } else if (a == -4) {
                    Assertions.m25710b(this.f19628q.m29593f());
                    this.f19614L = true;
                    this.f19615M = true;
                    return;
                } else {
                    return;
                }
            }
            m25249C();
            if (this.f19631t != null) {
                try {
                    TraceUtil.m25372a("drainAndFeed");
                    while (m25227b(j, j2)) {
                    }
                    while (m25214z()) {
                    }
                    TraceUtil.m25373a();
                    this.f19623U.m29586a();
                } catch (DecoderException e) {
                    Log.m25599a("DecoderVideoRenderer", "Video codec error", e);
                    this.f19626o.m25075b(e);
                    throw m30784a(e, this.f19629r);
                }
            }
        }
    }

    /* renamed from: a */
    public void m25234a(VideoDecoderInputBuffer videoDecoderInputBuffer) {
    }

    /* renamed from: a */
    public abstract void m25231a(VideoDecoderOutputBuffer videoDecoderOutputBuffer, Surface surface) throws DecoderException;

    @Override // com.google.android.exoplayer2.Renderer
    /* renamed from: b */
    public boolean mo25064b() {
        if (this.f19629r != null && ((m30777s() || this.f19633v != null) && (this.f19608F || !m25250B()))) {
            this.f19612J = -9223372036854775807L;
            return true;
        } else if (this.f19612J == -9223372036854775807L) {
            return false;
        } else {
            if (SystemClock.elapsedRealtime() < this.f19612J) {
                return true;
            }
            this.f19612J = -9223372036854775807L;
            return false;
        }
    }

    @Override // com.google.android.exoplayer2.Renderer
    /* renamed from: c */
    public boolean mo25063c() {
        return this.f19615M;
    }

    /* renamed from: d */
    public boolean m25221d(long j, long j2) {
        return m25222d(j);
    }

    /* renamed from: e */
    public boolean m25219e(long j, long j2) {
        return m25224c(j);
    }

    @CallSuper
    /* renamed from: f */
    public void m25218f(long j) {
        this.f19620R--;
    }

    @Override // com.google.android.exoplayer2.BaseRenderer
    /* renamed from: t */
    public void mo25062t() {
        this.f19629r = null;
        m25215y();
        m25216x();
        try {
            m25226b((DrmSession) null);
            m25241K();
        } finally {
            this.f19626o.m25087a(this.f19623U);
        }
    }

    @Override // com.google.android.exoplayer2.BaseRenderer
    /* renamed from: v */
    public void mo25128v() {
        this.f19618P = 0;
        this.f19617O = SystemClock.elapsedRealtime();
        this.f19621S = SystemClock.elapsedRealtime() * 1000;
    }

    @Override // com.google.android.exoplayer2.BaseRenderer
    /* renamed from: w */
    public void mo25127w() {
        this.f19612J = -9223372036854775807L;
        m25248D();
    }

    /* renamed from: x */
    public final void m25216x() {
        this.f19608F = false;
    }

    /* renamed from: y */
    public final void m25215y() {
        this.f19616N = null;
    }

    /* renamed from: z */
    public final boolean m25214z() throws DecoderException, ExoPlaybackException {
        Decoder<VideoDecoderInputBuffer, ? extends VideoDecoderOutputBuffer, ? extends DecoderException> decoder = this.f19631t;
        if (decoder == null || this.f19606D == 2 || this.f19614L) {
            return false;
        }
        if (this.f19632u == null) {
            this.f19632u = decoder.mo26851b();
            if (this.f19632u == null) {
                return false;
            }
        }
        if (this.f19606D == 1) {
            this.f19632u.m29594e(4);
            this.f19631t.mo26852a(this.f19632u);
            this.f19632u = null;
            this.f19606D = 2;
            return false;
        }
        FormatHolder p = m30780p();
        int a = m30785a(p, this.f19632u, 0);
        if (a == -5) {
            m25236a(p);
            return true;
        } else if (a != -4) {
            if (a == -3) {
                return false;
            }
            throw new IllegalStateException();
        } else if (this.f19632u.m29593f()) {
            this.f19614L = true;
            this.f19631t.mo26852a(this.f19632u);
            this.f19632u = null;
            return false;
        } else {
            if (this.f19613K) {
                this.f19627p.m25392a(this.f19632u.f14853e, (long) this.f19629r);
                this.f19613K = false;
            }
            this.f19632u.m29581h();
            VideoDecoderInputBuffer videoDecoderInputBuffer = this.f19632u;
            videoDecoderInputBuffer.f19728i = this.f19629r;
            m25234a(videoDecoderInputBuffer);
            this.f19631t.mo26852a(this.f19632u);
            this.f19620R++;
            this.f19607E = true;
            this.f19623U.f14841c++;
            this.f19632u = null;
            return true;
        }
    }

    /* renamed from: c */
    public final boolean m25223c(long j, long j2) throws ExoPlaybackException, DecoderException {
        if (this.f19611I == -9223372036854775807L) {
            this.f19611I = j;
        }
        long j3 = this.f19633v.f14864b - j;
        if (m25250B()) {
            long j4 = this.f19633v.f14864b - this.f19622T;
            Format c = this.f19627p.m25386c(j4);
            if (c != null) {
                this.f19630s = c;
            }
            long elapsedRealtime = (SystemClock.elapsedRealtime() * 1000) - this.f19621S;
            boolean z = getState() == 2;
            if ((this.f19610H ? !this.f19608F : !(!z && !this.f19609G)) || (z && m25217f(j3, elapsedRealtime))) {
                m25232a(this.f19633v, j4, this.f19630s);
                return true;
            } else if (!z || j == this.f19611I || (m25221d(j3, j2) && m25220e(j))) {
                return false;
            } else {
                if (m25219e(j3, j2)) {
                    m25233a(this.f19633v);
                    return true;
                }
                if (j3 < 30000) {
                    m25232a(this.f19633v, j4, this.f19630s);
                    return true;
                }
                return false;
            }
        } else if (!m25224c(j3)) {
            return false;
        } else {
            m25225b(this.f19633v);
            return true;
        }
    }

    /* renamed from: e */
    public boolean m25220e(long j) throws ExoPlaybackException {
        int b = m30782b(j);
        if (b == 0) {
            return false;
        }
        this.f19623U.f14847i++;
        m25228b(this.f19620R + b);
        m25251A();
        return true;
    }

    /* renamed from: f */
    public boolean m25217f(long j, long j2) {
        return m25224c(j) && j2 > 100000;
    }

    /* renamed from: b */
    public void m25225b(VideoDecoderOutputBuffer videoDecoderOutputBuffer) {
        this.f19623U.f14844f++;
        videoDecoderOutputBuffer.mo25122h();
    }

    /* renamed from: b */
    public void m25228b(int i) {
        DecoderCounters decoderCounters = this.f19623U;
        decoderCounters.f14845g += i;
        this.f19618P += i;
        this.f19619Q += i;
        decoderCounters.f14846h = Math.max(this.f19619Q, decoderCounters.f14846h);
        int i2 = this.f19625n;
        if (i2 > 0 && this.f19618P >= i2) {
            m25248D();
        }
    }

    /* renamed from: b */
    public final void m25226b(@Nullable DrmSession drmSession) {
        p013c.p017b.p018a.p019a.p023d.DrmSession.m35969a(this.f19605C, drmSession);
        this.f19605C = drmSession;
    }

    /* renamed from: b */
    public final boolean m25227b(long j, long j2) throws ExoPlaybackException, DecoderException {
        if (this.f19633v == null) {
            this.f19633v = this.f19631t.mo26857a();
            VideoDecoderOutputBuffer videoDecoderOutputBuffer = this.f19633v;
            if (videoDecoderOutputBuffer == null) {
                return false;
            }
            DecoderCounters decoderCounters = this.f19623U;
            int i = decoderCounters.f14844f;
            int i2 = videoDecoderOutputBuffer.f14865c;
            decoderCounters.f14844f = i + i2;
            this.f19620R -= i2;
        }
        if (this.f19633v.m29593f()) {
            if (this.f19606D == 2) {
                m25241K();
                m25249C();
            } else {
                this.f19633v.mo25122h();
                this.f19633v = null;
                this.f19615M = true;
            }
            return false;
        }
        boolean c = m25223c(j, j2);
        if (c) {
            m25218f(this.f19633v.f14864b);
            this.f19633v = null;
        }
        return c;
    }

    @Override // com.google.android.exoplayer2.BaseRenderer, com.google.android.exoplayer2.PlayerMessage.Target
    /* renamed from: a */
    public void mo25070a(int i, @Nullable Object obj) throws ExoPlaybackException {
        if (i == 1) {
            m25230a(obj);
        } else if (i == 6) {
            this.f19603A = (VideoFrameMetadataListener) obj;
        } else {
            super.mo25070a(i, obj);
        }
    }

    @Override // com.google.android.exoplayer2.BaseRenderer
    /* renamed from: a */
    public void mo25159a(boolean z, boolean z2) throws ExoPlaybackException {
        this.f19623U = new DecoderCounters();
        this.f19626o.m25077b(this.f19623U);
        this.f19609G = z2;
        this.f19610H = false;
    }

    @Override // com.google.android.exoplayer2.BaseRenderer
    /* renamed from: a */
    public void mo25068a(long j, boolean z) throws ExoPlaybackException {
        this.f19614L = false;
        this.f19615M = false;
        m25216x();
        this.f19611I = -9223372036854775807L;
        this.f19619Q = 0;
        if (this.f19631t != null) {
            m25251A();
        }
        if (z) {
            m25240L();
        } else {
            this.f19612J = -9223372036854775807L;
        }
        this.f19627p.m25395a();
    }

    @Override // com.google.android.exoplayer2.BaseRenderer
    /* renamed from: a */
    public void mo25065a(Format[] formatArr, long j, long j2) throws ExoPlaybackException {
        this.f19622T = j2;
        super.mo25065a(formatArr, j, j2);
    }

    @CallSuper
    /* renamed from: a */
    public void m25236a(FormatHolder formatHolder) throws ExoPlaybackException {
        DecoderReuseEvaluation decoderReuseEvaluation;
        this.f19613K = true;
        Format format = formatHolder.f13978b;
        Assertions.m25717a(format);
        Format format2 = format;
        m25226b(formatHolder.f13977a);
        Format format3 = this.f19629r;
        this.f19629r = format2;
        Decoder<VideoDecoderInputBuffer, ? extends VideoDecoderOutputBuffer, ? extends DecoderException> decoder = this.f19631t;
        if (decoder == null) {
            m25249C();
            this.f19626o.m25088a(this.f19629r, (DecoderReuseEvaluation) null);
            return;
        }
        if (this.f19605C != this.f19604B) {
            decoderReuseEvaluation = new DecoderReuseEvaluation(decoder.getName(), format3, format2, 0, 128);
        } else {
            decoderReuseEvaluation = m25229a(decoder.getName(), format3, format2);
        }
        if (decoderReuseEvaluation.f14862d == 0) {
            if (this.f19607E) {
                this.f19606D = 1;
            } else {
                m25241K();
                m25249C();
            }
        }
        this.f19626o.m25088a(this.f19629r, decoderReuseEvaluation);
    }

    /* renamed from: a */
    public void m25233a(VideoDecoderOutputBuffer videoDecoderOutputBuffer) {
        m25228b(1);
        videoDecoderOutputBuffer.mo25122h();
    }

    /* renamed from: a */
    public void m25232a(VideoDecoderOutputBuffer videoDecoderOutputBuffer, long j, Format format) throws DecoderException {
        VideoFrameMetadataListener videoFrameMetadataListener = this.f19603A;
        if (videoFrameMetadataListener != null) {
            videoFrameMetadataListener.mo25028a(j, System.nanoTime(), format, null);
        }
        this.f19621S = C2980C.m30775a(SystemClock.elapsedRealtime() * 1000);
        int i = videoDecoderOutputBuffer.f19729d;
        boolean z = i == 1 && this.f19636y != null;
        boolean z2 = i == 0 && this.f19637z != null;
        if (z2 || z) {
            m25238a(videoDecoderOutputBuffer.f19730e, videoDecoderOutputBuffer.f19731f);
            if (z2) {
                this.f19637z.setOutputBuffer(videoDecoderOutputBuffer);
            } else {
                m25231a(videoDecoderOutputBuffer, this.f19636y);
            }
            this.f19619Q = 0;
            this.f19623U.f14843e++;
            m25247E();
            return;
        }
        m25233a(videoDecoderOutputBuffer);
    }

    /* renamed from: a */
    public final void m25230a(@Nullable Object obj) {
        if (obj instanceof Surface) {
            this.f19636y = (Surface) obj;
            this.f19637z = null;
            this.f19634w = 1;
        } else if (obj instanceof VideoDecoderOutputBufferRenderer) {
            this.f19636y = null;
            this.f19637z = (VideoDecoderOutputBufferRenderer) obj;
            this.f19634w = 0;
        } else {
            this.f19636y = null;
            this.f19637z = null;
            this.f19634w = -1;
            obj = null;
        }
        if (this.f19635x != obj) {
            this.f19635x = obj;
            if (obj != null) {
                if (this.f19631t != null) {
                    m25239a(this.f19634w);
                }
                m25244H();
                return;
            }
            m25243I();
        } else if (obj != null) {
            m25242J();
        }
    }

    /* renamed from: a */
    public DecoderReuseEvaluation m25229a(String str, Format format, Format format2) {
        return new DecoderReuseEvaluation(str, format, format2, 0, 1);
    }

    /* renamed from: a */
    public final void m25235a(@Nullable DrmSession drmSession) {
        p013c.p017b.p018a.p019a.p023d.DrmSession.m35969a(this.f19604B, drmSession);
        this.f19604B = drmSession;
    }

    /* renamed from: a */
    public final void m25238a(int i, int i2) {
        VideoSize videoSize = this.f19616N;
        if (videoSize == null || videoSize.f19765c != i || videoSize.f19766d != i2) {
            this.f19616N = new VideoSize(i, i2);
            this.f19626o.m25076b(this.f19616N);
        }
    }
}
