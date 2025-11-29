package com.google.android.exoplayer2.mediacodec;

import android.annotation.TargetApi;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Log;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.BaseRenderer;
import com.google.android.exoplayer2.C2061C;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.FormatHolder;
import com.google.android.exoplayer2.decoder.DecoderCounters;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.drm.DrmSession;
import com.google.android.exoplayer2.drm.DrmSessionManager;
import com.google.android.exoplayer2.drm.FrameworkMediaCrypto;
import com.google.android.exoplayer2.mediacodec.MediaCodecUtil;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.C2493ab;
import com.google.android.exoplayer2.util.NalUnitUtil;
import com.google.android.exoplayer2.util.TraceUtil;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

@TargetApi(16)
/* loaded from: classes.dex */
public abstract class MediaCodecRenderer extends BaseRenderer {

    /* renamed from: A */
    private static final int f15308A = 1;

    /* renamed from: B */
    private static final int f15309B = 2;

    /* renamed from: C */
    private static final byte[] f15310C = C2493ab.m20320i("0000016742C00BDA259000000168CE0F13200000016588840DCE7118A0002FBF1C31C3275D78");

    /* renamed from: D */
    private static final int f15311D = 32;

    /* renamed from: n */
    protected static final int f15312n = 0;

    /* renamed from: o */
    protected static final int f15313o = 1;

    /* renamed from: p */
    protected static final int f15314p = 3;

    /* renamed from: r */
    private static final String f15315r = "MediaCodecRenderer";

    /* renamed from: s */
    private static final long f15316s = 1000;

    /* renamed from: t */
    private static final int f15317t = 0;

    /* renamed from: u */
    private static final int f15318u = 1;

    /* renamed from: v */
    private static final int f15319v = 2;

    /* renamed from: w */
    private static final int f15320w = 0;

    /* renamed from: x */
    private static final int f15321x = 1;

    /* renamed from: y */
    private static final int f15322y = 2;

    /* renamed from: z */
    private static final int f15323z = 0;

    /* renamed from: E */
    private final MediaCodecSelector f15324E;
    @Nullable

    /* renamed from: F */
    private final DrmSessionManager<FrameworkMediaCrypto> f15325F;

    /* renamed from: G */
    private final boolean f15326G;

    /* renamed from: H */
    private final DecoderInputBuffer f15327H;

    /* renamed from: I */
    private final DecoderInputBuffer f15328I;

    /* renamed from: J */
    private final FormatHolder f15329J;

    /* renamed from: K */
    private final List<Long> f15330K;

    /* renamed from: L */
    private final MediaCodec.BufferInfo f15331L;

    /* renamed from: M */
    private Format f15332M;

    /* renamed from: N */
    private DrmSession<FrameworkMediaCrypto> f15333N;

    /* renamed from: O */
    private DrmSession<FrameworkMediaCrypto> f15334O;

    /* renamed from: P */
    private MediaCodec f15335P;

    /* renamed from: Q */
    private MediaCodecInfo f15336Q;

    /* renamed from: R */
    private int f15337R;

    /* renamed from: S */
    private boolean f15338S;

    /* renamed from: T */
    private boolean f15339T;

    /* renamed from: U */
    private boolean f15340U;

    /* renamed from: V */
    private boolean f15341V;

    /* renamed from: W */
    private boolean f15342W;

    /* renamed from: X */
    private boolean f15343X;

    /* renamed from: Y */
    private boolean f15344Y;

    /* renamed from: Z */
    private boolean f15345Z;

    /* renamed from: aa */
    private ByteBuffer[] f15346aa;

    /* renamed from: ab */
    private ByteBuffer[] f15347ab;

    /* renamed from: ac */
    private long f15348ac;

    /* renamed from: ad */
    private int f15349ad;

    /* renamed from: ae */
    private int f15350ae;

    /* renamed from: af */
    private ByteBuffer f15351af;

    /* renamed from: ag */
    private boolean f15352ag;

    /* renamed from: ah */
    private boolean f15353ah;

    /* renamed from: ai */
    private int f15354ai;

    /* renamed from: aj */
    private int f15355aj;

    /* renamed from: ak */
    private boolean f15356ak;

    /* renamed from: al */
    private boolean f15357al;

    /* renamed from: am */
    private boolean f15358am;

    /* renamed from: an */
    private boolean f15359an;

    /* renamed from: ao */
    private boolean f15360ao;

    /* renamed from: ap */
    private boolean f15361ap;

    /* renamed from: q */
    protected DecoderCounters f15362q;

    /* renamed from: B */
    protected long m22621B() {
        return 0L;
    }

    /* renamed from: a */
    protected int mo20079a(MediaCodec mediaCodec, MediaCodecInfo aVar, Format format, Format format2) {
        return 0;
    }

    /* renamed from: a */
    protected abstract int mo20069a(MediaCodecSelector bVar, DrmSessionManager<FrameworkMediaCrypto> dVar, Format format) throws MediaCodecUtil.DecoderQueryException;

    /* renamed from: a */
    protected void mo20081a(MediaCodec mediaCodec, MediaFormat mediaFormat) throws ExoPlaybackException {
    }

    /* renamed from: a */
    protected void mo20075a(DecoderInputBuffer decoderInputBuffer) {
    }

    /* renamed from: a */
    protected abstract void mo20073a(MediaCodecInfo aVar, MediaCodec mediaCodec, Format format, MediaCrypto mediaCrypto) throws MediaCodecUtil.DecoderQueryException;

    /* renamed from: a */
    protected void mo20067a(String str, long j, long j2) {
    }

    /* renamed from: a */
    protected abstract boolean mo20085a(long j, long j2, MediaCodec mediaCodec, ByteBuffer byteBuffer, int i, int i2, long j3, boolean z) throws ExoPlaybackException;

    /* renamed from: a */
    protected boolean mo20074a(MediaCodecInfo aVar) {
        return true;
    }

    /* renamed from: c */
    protected void mo20056c(long j) {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.BaseRenderer
    /* renamed from: f_ */
    public void mo20050f_() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.BaseRenderer
    /* renamed from: g_ */
    public void mo20049g_() {
    }

    @Override // com.google.android.exoplayer2.BaseRenderer, com.google.android.exoplayer2.RendererCapabilities
    /* renamed from: m */
    public final int mo19995m() {
        return 8;
    }

    /* renamed from: v */
    protected void mo22595v() throws ExoPlaybackException {
    }

    /* loaded from: classes.dex */
    public static class DecoderInitializationException extends Exception {

        /* renamed from: a */
        private static final int f15363a = -50000;

        /* renamed from: b */
        private static final int f15364b = -49999;

        /* renamed from: c */
        private static final int f15365c = -49998;
        public final String decoderName;
        public final String diagnosticInfo;
        public final String mimeType;
        public final boolean secureDecoderRequired;

        public DecoderInitializationException(Format format, Throwable th, boolean z, int i) {
            super("Decoder init failed: [" + i + "], " + format, th);
            this.mimeType = format.f13187h;
            this.secureDecoderRequired = z;
            this.decoderName = null;
            this.diagnosticInfo = m22591a(i);
        }

        public DecoderInitializationException(Format format, Throwable th, boolean z, String str) {
            super("Decoder init failed: " + str + ", " + format, th);
            this.mimeType = format.f13187h;
            this.secureDecoderRequired = z;
            this.decoderName = str;
            this.diagnosticInfo = C2493ab.f18334a >= 21 ? m22590a(th) : null;
        }

        @TargetApi(21)
        /* renamed from: a */
        private static String m22590a(Throwable th) {
            if (th instanceof MediaCodec.CodecException) {
                return ((MediaCodec.CodecException) th).getDiagnosticInfo();
            }
            return null;
        }

        /* renamed from: a */
        private static String m22591a(int i) {
            String str = i < 0 ? "neg_" : "";
            return "com.google.android.exoplayer.MediaCodecTrackRenderer_" + str + Math.abs(i);
        }
    }

    public MediaCodecRenderer(int i, MediaCodecSelector bVar, @Nullable DrmSessionManager<FrameworkMediaCrypto> dVar, boolean z) {
        super(i);
        Assertions.m20400b(C2493ab.f18334a >= 16);
        this.f15324E = (MediaCodecSelector) Assertions.m20406a(bVar);
        this.f15325F = dVar;
        this.f15326G = z;
        this.f15327H = new DecoderInputBuffer(0);
        this.f15328I = DecoderInputBuffer.m23417e();
        this.f15329J = new FormatHolder();
        this.f15330K = new ArrayList();
        this.f15331L = new MediaCodec.BufferInfo();
        this.f15354ai = 0;
        this.f15355aj = 0;
    }

    @Override // com.google.android.exoplayer2.RendererCapabilities
    /* renamed from: a */
    public final int mo19996a(Format format) throws ExoPlaybackException {
        try {
            return mo20069a(this.f15324E, this.f15325F, format);
        } catch (MediaCodecUtil.DecoderQueryException e) {
            throw ExoPlaybackException.createForRenderer(e, m23758s());
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public MediaCodecInfo mo22609a(MediaCodecSelector bVar, Format format, boolean z) throws MediaCodecUtil.DecoderQueryException {
        return bVar.mo22549a(format.f13187h, z);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: w */
    public final void m22594w() throws ExoPlaybackException {
        Format format;
        MediaCrypto mediaCrypto;
        boolean z;
        if (this.f15335P == null && (format = this.f15332M) != null) {
            this.f15333N = this.f15334O;
            String str = format.f13187h;
            DrmSession<FrameworkMediaCrypto> drmSession = this.f15333N;
            if (drmSession != null) {
                FrameworkMediaCrypto g = drmSession.mo23310g();
                if (g != null) {
                    mediaCrypto = g.m23299a();
                    z = g.mo23298a(str);
                } else if (this.f15333N.mo23311f() != null) {
                    mediaCrypto = null;
                    z = false;
                } else {
                    return;
                }
                if (m22612K()) {
                    int e = this.f15333N.mo23312e();
                    if (e == 1) {
                        throw ExoPlaybackException.createForRenderer(this.f15333N.mo23311f(), m23758s());
                    } else if (e != 4) {
                        return;
                    }
                }
            } else {
                mediaCrypto = null;
                z = false;
            }
            if (this.f15336Q == null) {
                try {
                    this.f15336Q = mo22609a(this.f15324E, this.f15332M, z);
                    if (this.f15336Q == null && z) {
                        this.f15336Q = mo22609a(this.f15324E, this.f15332M, false);
                        if (this.f15336Q != null) {
                            Log.w(f15315r, "Drm session requires secure decoder for " + str + ", but no secure decoder available. Trying to proceed with " + this.f15336Q.f15386c + ".");
                        }
                    }
                } catch (MediaCodecUtil.DecoderQueryException e2) {
                    m22610a(new DecoderInitializationException(this.f15332M, e2, z, -49998));
                }
                if (this.f15336Q == null) {
                    m22610a(new DecoderInitializationException(this.f15332M, (Throwable) null, z, -49999));
                }
            }
            if (mo20074a(this.f15336Q)) {
                String str2 = this.f15336Q.f15386c;
                this.f15337R = m22603b(str2);
                this.f15338S = m22607a(str2, this.f15332M);
                this.f15339T = m22608a(str2);
                this.f15340U = m22604b(this.f15336Q);
                this.f15341V = m22599c(str2);
                this.f15342W = m22597d(str2);
                this.f15343X = m22602b(str2, this.f15332M);
                try {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    TraceUtil.m20111a("createCodec:" + str2);
                    this.f15335P = MediaCodec.createByCodecName(str2);
                    TraceUtil.m20112a();
                    TraceUtil.m20111a("configureCodec");
                    mo20073a(this.f15336Q, this.f15335P, this.f15332M, mediaCrypto);
                    TraceUtil.m20112a();
                    TraceUtil.m20111a("startCodec");
                    this.f15335P.start();
                    TraceUtil.m20112a();
                    long elapsedRealtime2 = SystemClock.elapsedRealtime();
                    mo20067a(str2, elapsedRealtime2, elapsedRealtime2 - elapsedRealtime);
                    m22620C();
                } catch (Exception e3) {
                    m22610a(new DecoderInitializationException(this.f15332M, e3, z, str2));
                }
                this.f15348ac = mo22259h_() == 2 ? SystemClock.elapsedRealtime() + 1000 : C2061C.f13111b;
                m22617F();
                m22616G();
                this.f15361ap = true;
                this.f15362q.f13685a++;
            }
        }
    }

    /* renamed from: a */
    private void m22610a(DecoderInitializationException decoderInitializationException) throws ExoPlaybackException {
        throw ExoPlaybackException.createForRenderer(decoderInitializationException, m23758s());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: x */
    public final MediaCodec m22593x() {
        return this.f15335P;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: y */
    public final MediaCodecInfo m22592y() {
        return this.f15336Q;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.BaseRenderer
    /* renamed from: a */
    public void mo20066a(boolean z) throws ExoPlaybackException {
        this.f15362q = new DecoderCounters();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.BaseRenderer
    /* renamed from: a */
    public void mo20084a(long j, boolean z) throws ExoPlaybackException {
        this.f15358am = false;
        this.f15359an = false;
        if (this.f15335P != null) {
            mo20094A();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.BaseRenderer
    /* renamed from: p */
    public void mo20047p() {
        this.f15332M = null;
        try {
            mo20045z();
            try {
                if (this.f15333N != null) {
                    this.f15325F.mo23313a(this.f15333N);
                }
                try {
                    if (!(this.f15334O == null || this.f15334O == this.f15333N)) {
                        this.f15325F.mo23313a(this.f15334O);
                    }
                } finally {
                }
            } catch (Throwable th) {
                try {
                    if (!(this.f15334O == null || this.f15334O == this.f15333N)) {
                        this.f15325F.mo23313a(this.f15334O);
                    }
                    throw th;
                } finally {
                }
            }
        } catch (Throwable th2) {
            try {
                if (this.f15333N != null) {
                    this.f15325F.mo23313a(this.f15333N);
                }
                try {
                    if (!(this.f15334O == null || this.f15334O == this.f15333N)) {
                        this.f15325F.mo23313a(this.f15334O);
                    }
                    throw th2;
                } finally {
                }
            } catch (Throwable th3) {
                try {
                    if (!(this.f15334O == null || this.f15334O == this.f15333N)) {
                        this.f15325F.mo23313a(this.f15334O);
                    }
                    throw th3;
                } finally {
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: z */
    public void mo20045z() {
        this.f15348ac = C2061C.f13111b;
        m22617F();
        m22616G();
        this.f15360ao = false;
        this.f15352ag = false;
        this.f15330K.clear();
        m22619D();
        this.f15336Q = null;
        this.f15353ah = false;
        this.f15356ak = false;
        this.f15338S = false;
        this.f15339T = false;
        this.f15337R = 0;
        this.f15340U = false;
        this.f15341V = false;
        this.f15343X = false;
        this.f15344Y = false;
        this.f15345Z = false;
        this.f15357al = false;
        this.f15354ai = 0;
        this.f15355aj = 0;
        if (this.f15335P != null) {
            this.f15362q.f13686b++;
            try {
                this.f15335P.stop();
                try {
                    this.f15335P.release();
                    this.f15335P = null;
                    DrmSession<FrameworkMediaCrypto> drmSession = this.f15333N;
                    if (drmSession != null && this.f15334O != drmSession) {
                        try {
                            this.f15325F.mo23313a(drmSession);
                        } finally {
                        }
                    }
                } catch (Throwable th) {
                    this.f15335P = null;
                    DrmSession<FrameworkMediaCrypto> drmSession2 = this.f15333N;
                    if (!(drmSession2 == null || this.f15334O == drmSession2)) {
                        try {
                            this.f15325F.mo23313a(drmSession2);
                        } finally {
                        }
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                try {
                    this.f15335P.release();
                    this.f15335P = null;
                    DrmSession<FrameworkMediaCrypto> drmSession3 = this.f15333N;
                    if (!(drmSession3 == null || this.f15334O == drmSession3)) {
                        try {
                            this.f15325F.mo23313a(drmSession3);
                        } finally {
                        }
                    }
                    throw th2;
                } catch (Throwable th3) {
                    this.f15335P = null;
                    DrmSession<FrameworkMediaCrypto> drmSession4 = this.f15333N;
                    if (!(drmSession4 == null || this.f15334O == drmSession4)) {
                        try {
                            this.f15325F.mo23313a(drmSession4);
                        } finally {
                        }
                    }
                    throw th3;
                }
            }
        }
    }

    @Override // com.google.android.exoplayer2.Renderer
    /* renamed from: a */
    public void mo21173a(long j, long j2) throws ExoPlaybackException {
        if (this.f15359an) {
            mo22595v();
            return;
        }
        if (this.f15332M == null) {
            this.f15328I.mo21176a();
            int a = m23762a(this.f15329J, this.f15328I, true);
            if (a == -5) {
                mo20059b(this.f15329J.f15307a);
            } else if (a == -4) {
                Assertions.m20400b(this.f15328I.m23409c());
                this.f15358am = true;
                m22613J();
                return;
            } else {
                return;
            }
        }
        m22594w();
        if (this.f15335P != null) {
            TraceUtil.m20111a("drainAndFeed");
            do {
            } while (m22605b(j, j2));
            do {
            } while (m22596u());
            TraceUtil.m20112a();
        } else {
            this.f15362q.f13688d += m23761b(j);
            this.f15328I.mo21176a();
            int a2 = m23762a(this.f15329J, this.f15328I, false);
            if (a2 == -5) {
                mo20059b(this.f15329J.f15307a);
            } else if (a2 == -4) {
                Assertions.m20400b(this.f15328I.m23409c());
                this.f15358am = true;
                m22613J();
            }
        }
        this.f15362q.m23398a();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: A */
    public void mo20094A() throws ExoPlaybackException {
        this.f15348ac = C2061C.f13111b;
        m22617F();
        m22616G();
        this.f15361ap = true;
        this.f15360ao = false;
        this.f15352ag = false;
        this.f15330K.clear();
        this.f15344Y = false;
        this.f15345Z = false;
        if (this.f15339T || (this.f15341V && this.f15357al)) {
            mo20045z();
            m22594w();
        } else if (this.f15355aj != 0) {
            mo20045z();
            m22594w();
        } else {
            this.f15335P.flush();
            this.f15356ak = false;
        }
        if (this.f15353ah && this.f15332M != null) {
            this.f15354ai = 1;
        }
    }

    /* renamed from: u */
    private boolean m22596u() throws ExoPlaybackException {
        int i;
        int i2;
        MediaCodec mediaCodec = this.f15335P;
        if (mediaCodec == null || this.f15355aj == 2 || this.f15358am) {
            return false;
        }
        if (this.f15349ad < 0) {
            this.f15349ad = mediaCodec.dequeueInputBuffer(0L);
            int i3 = this.f15349ad;
            if (i3 < 0) {
                return false;
            }
            this.f15327H.f13669e = m22606b(i3);
            this.f15327H.mo21176a();
        }
        if (this.f15355aj == 1) {
            if (!this.f15340U) {
                this.f15357al = true;
                this.f15335P.queueInputBuffer(this.f15349ad, 0, 0, 0L, 4);
                m22617F();
            }
            this.f15355aj = 2;
            return false;
        } else if (this.f15344Y) {
            this.f15344Y = false;
            this.f15327H.f13669e.put(f15310C);
            this.f15335P.queueInputBuffer(this.f15349ad, 0, f15310C.length, 0L, 0);
            m22617F();
            this.f15356ak = true;
            return true;
        } else {
            if (this.f15360ao) {
                i2 = -4;
                i = 0;
            } else {
                if (this.f15354ai == 1) {
                    for (int i4 = 0; i4 < this.f15332M.f13189j.size(); i4++) {
                        this.f15327H.f13669e.put(this.f15332M.f13189j.get(i4));
                    }
                    this.f15354ai = 2;
                }
                i = this.f15327H.f13669e.position();
                i2 = m23762a(this.f15329J, this.f15327H, false);
            }
            if (i2 == -3) {
                return false;
            }
            if (i2 == -5) {
                if (this.f15354ai == 2) {
                    this.f15327H.mo21176a();
                    this.f15354ai = 1;
                }
                mo20059b(this.f15329J.f15307a);
                return true;
            } else if (this.f15327H.m23409c()) {
                if (this.f15354ai == 2) {
                    this.f15327H.mo21176a();
                    this.f15354ai = 1;
                }
                this.f15358am = true;
                if (!this.f15356ak) {
                    m22613J();
                    return false;
                }
                try {
                    if (!this.f15340U) {
                        this.f15357al = true;
                        this.f15335P.queueInputBuffer(this.f15349ad, 0, 0, 0L, 4);
                        m22617F();
                    }
                    return false;
                } catch (MediaCodec.CryptoException e) {
                    throw ExoPlaybackException.createForRenderer(e, m23758s());
                }
            } else if (!this.f15361ap || this.f15327H.m23407d()) {
                this.f15361ap = false;
                boolean g = this.f15327H.m23413g();
                this.f15360ao = m22601b(g);
                if (this.f15360ao) {
                    return false;
                }
                if (this.f15338S && !g) {
                    NalUnitUtil.m20232a(this.f15327H.f13669e);
                    if (this.f15327H.f13669e.position() == 0) {
                        return true;
                    }
                    this.f15338S = false;
                }
                try {
                    long j = this.f15327H.f13670f;
                    if (this.f15327H.m23405k_()) {
                        this.f15330K.add(Long.valueOf(j));
                    }
                    this.f15327H.m23412h();
                    mo20075a(this.f15327H);
                    if (g) {
                        this.f15335P.queueSecureInputBuffer(this.f15349ad, 0, m22611a(this.f15327H, i), j, 0);
                    } else {
                        this.f15335P.queueInputBuffer(this.f15349ad, 0, this.f15327H.f13669e.limit(), j, 0);
                    }
                    m22617F();
                    this.f15356ak = true;
                    this.f15354ai = 0;
                    this.f15362q.f13687c++;
                    return true;
                } catch (MediaCodec.CryptoException e2) {
                    throw ExoPlaybackException.createForRenderer(e2, m23758s());
                }
            } else {
                this.f15327H.mo21176a();
                if (this.f15354ai == 2) {
                    this.f15354ai = 1;
                }
                return true;
            }
        }
    }

    /* renamed from: C */
    private void m22620C() {
        if (C2493ab.f18334a < 21) {
            this.f15346aa = this.f15335P.getInputBuffers();
            this.f15347ab = this.f15335P.getOutputBuffers();
        }
    }

    /* renamed from: D */
    private void m22619D() {
        if (C2493ab.f18334a < 21) {
            this.f15346aa = null;
            this.f15347ab = null;
        }
    }

    /* renamed from: b */
    private ByteBuffer m22606b(int i) {
        if (C2493ab.f18334a >= 21) {
            return this.f15335P.getInputBuffer(i);
        }
        return this.f15346aa[i];
    }

    /* renamed from: c */
    private ByteBuffer m22600c(int i) {
        if (C2493ab.f18334a >= 21) {
            return this.f15335P.getOutputBuffer(i);
        }
        return this.f15347ab[i];
    }

    /* renamed from: E */
    private boolean m22618E() {
        return this.f15350ae >= 0;
    }

    /* renamed from: F */
    private void m22617F() {
        this.f15349ad = -1;
        this.f15327H.f13669e = null;
    }

    /* renamed from: G */
    private void m22616G() {
        this.f15350ae = -1;
        this.f15351af = null;
    }

    /* renamed from: a */
    private static MediaCodec.CryptoInfo m22611a(DecoderInputBuffer decoderInputBuffer, int i) {
        MediaCodec.CryptoInfo a = decoderInputBuffer.f13668d.m23404a();
        if (i == 0) {
            return a;
        }
        if (a.numBytesOfClearData == null) {
            a.numBytesOfClearData = new int[1];
        }
        int[] iArr = a.numBytesOfClearData;
        iArr[0] = iArr[0] + i;
        return a;
    }

    /* renamed from: b */
    private boolean m22601b(boolean z) throws ExoPlaybackException {
        if (this.f15333N == null || (!z && this.f15326G)) {
            return false;
        }
        int e = this.f15333N.mo23312e();
        if (e != 1) {
            return e != 4;
        }
        throw ExoPlaybackException.createForRenderer(this.f15333N.mo23311f(), m23758s());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public void mo20059b(Format format) throws ExoPlaybackException {
        MediaCodec mediaCodec;
        Format format2 = this.f15332M;
        this.f15332M = format;
        if (!C2493ab.m20370a(this.f15332M.f13190k, format2 == null ? null : format2.f13190k)) {
            if (this.f15332M.f13190k != null) {
                DrmSessionManager<FrameworkMediaCrypto> dVar = this.f15325F;
                if (dVar != null) {
                    this.f15334O = dVar.mo23315a(Looper.myLooper(), this.f15332M.f13190k);
                    DrmSession<FrameworkMediaCrypto> drmSession = this.f15334O;
                    if (drmSession == this.f15333N) {
                        this.f15325F.mo23313a(drmSession);
                    }
                } else {
                    throw ExoPlaybackException.createForRenderer(new IllegalStateException("Media requires a DrmSessionManager"), m23758s());
                }
            } else {
                this.f15334O = null;
            }
        }
        boolean z = false;
        if (this.f15334O == this.f15333N && (mediaCodec = this.f15335P) != null) {
            int a = mo20079a(mediaCodec, this.f15336Q, format2, this.f15332M);
            if (a != 3) {
                switch (a) {
                    case 0:
                        break;
                    default:
                        throw new IllegalStateException();
                    case 1:
                        z = true;
                        break;
                }
            } else {
                this.f15353ah = true;
                this.f15354ai = 1;
                int i = this.f15337R;
                if (i == 2 || (i == 1 && this.f15332M.f13192m == format2.f13192m && this.f15332M.f13193n == format2.f13193n)) {
                    z = true;
                }
                this.f15344Y = z;
                z = true;
            }
        }
        if (z) {
            return;
        }
        if (this.f15356ak) {
            this.f15355aj = 1;
            return;
        }
        mo20045z();
        m22594w();
    }

    @Override // com.google.android.exoplayer2.Renderer
    /* renamed from: o */
    public boolean mo21170o() {
        return this.f15359an;
    }

    @Override // com.google.android.exoplayer2.Renderer
    /* renamed from: n */
    public boolean mo20048n() {
        return this.f15332M != null && !this.f15360ao && (m23757t() || m22618E() || (this.f15348ac != C2061C.f13111b && SystemClock.elapsedRealtime() < this.f15348ac));
    }

    /* renamed from: b */
    private boolean m22605b(long j, long j2) throws ExoPlaybackException {
        boolean z;
        int i;
        if (!m22618E()) {
            if (!this.f15342W || !this.f15357al) {
                i = this.f15335P.dequeueOutputBuffer(this.f15331L, m22621B());
            } else {
                try {
                    i = this.f15335P.dequeueOutputBuffer(this.f15331L, m22621B());
                } catch (IllegalStateException unused) {
                    m22613J();
                    if (this.f15359an) {
                        mo20045z();
                    }
                    return false;
                }
            }
            if (i >= 0) {
                if (this.f15345Z) {
                    this.f15345Z = false;
                    this.f15335P.releaseOutputBuffer(i, false);
                    return true;
                } else if (this.f15331L.size != 0 || (this.f15331L.flags & 4) == 0) {
                    this.f15350ae = i;
                    this.f15351af = m22600c(i);
                    ByteBuffer byteBuffer = this.f15351af;
                    if (byteBuffer != null) {
                        byteBuffer.position(this.f15331L.offset);
                        this.f15351af.limit(this.f15331L.offset + this.f15331L.size);
                    }
                    this.f15352ag = m22598d(this.f15331L.presentationTimeUs);
                } else {
                    m22613J();
                    return false;
                }
            } else if (i == -2) {
                m22615H();
                return true;
            } else if (i == -3) {
                m22614I();
                return true;
            } else {
                if (this.f15340U && (this.f15358am || this.f15355aj == 2)) {
                    m22613J();
                }
                return false;
            }
        }
        if (!this.f15342W || !this.f15357al) {
            z = mo20085a(j, j2, this.f15335P, this.f15351af, this.f15350ae, this.f15331L.flags, this.f15331L.presentationTimeUs, this.f15352ag);
        } else {
            try {
                z = mo20085a(j, j2, this.f15335P, this.f15351af, this.f15350ae, this.f15331L.flags, this.f15331L.presentationTimeUs, this.f15352ag);
            } catch (IllegalStateException unused2) {
                m22613J();
                if (this.f15359an) {
                    mo20045z();
                }
                return false;
            }
        }
        if (z) {
            mo20056c(this.f15331L.presentationTimeUs);
            boolean z2 = (this.f15331L.flags & 4) != 0;
            m22616G();
            if (!z2) {
                return true;
            }
            m22613J();
        }
        return false;
    }

    /* renamed from: H */
    private void m22615H() throws ExoPlaybackException {
        MediaFormat outputFormat = this.f15335P.getOutputFormat();
        if (this.f15337R != 0 && outputFormat.getInteger("width") == 32 && outputFormat.getInteger("height") == 32) {
            this.f15345Z = true;
            return;
        }
        if (this.f15343X) {
            outputFormat.setInteger("channel-count", 1);
        }
        mo20081a(this.f15335P, outputFormat);
    }

    /* renamed from: I */
    private void m22614I() {
        if (C2493ab.f18334a < 21) {
            this.f15347ab = this.f15335P.getOutputBuffers();
        }
    }

    /* renamed from: J */
    private void m22613J() throws ExoPlaybackException {
        if (this.f15355aj == 2) {
            mo20045z();
            m22594w();
            return;
        }
        this.f15359an = true;
        mo22595v();
    }

    /* renamed from: d */
    private boolean m22598d(long j) {
        int size = this.f15330K.size();
        for (int i = 0; i < size; i++) {
            if (this.f15330K.get(i).longValue() == j) {
                this.f15330K.remove(i);
                return true;
            }
        }
        return false;
    }

    /* renamed from: K */
    private boolean m22612K() {
        return "Amazon".equals(C2493ab.f18336c) && ("AFTM".equals(C2493ab.f18337d) || "AFTB".equals(C2493ab.f18337d));
    }

    /* renamed from: a */
    private static boolean m22608a(String str) {
        return C2493ab.f18334a < 18 || (C2493ab.f18334a == 18 && ("OMX.SEC.avc.dec".equals(str) || "OMX.SEC.avc.dec.secure".equals(str))) || (C2493ab.f18334a == 19 && C2493ab.f18337d.startsWith("SM-G800") && ("OMX.Exynos.avc.dec".equals(str) || "OMX.Exynos.avc.dec.secure".equals(str)));
    }

    /* renamed from: b */
    private int m22603b(String str) {
        if (C2493ab.f18334a <= 25 && "OMX.Exynos.avc.dec.secure".equals(str) && (C2493ab.f18337d.startsWith("SM-T585") || C2493ab.f18337d.startsWith("SM-A510") || C2493ab.f18337d.startsWith("SM-A520") || C2493ab.f18337d.startsWith("SM-J700"))) {
            return 2;
        }
        if (C2493ab.f18334a >= 24) {
            return 0;
        }
        if ("OMX.Nvidia.h264.decode".equals(str) || "OMX.Nvidia.h264.decode.secure".equals(str)) {
            return ("flounder".equals(C2493ab.f18335b) || "flounder_lte".equals(C2493ab.f18335b) || "grouper".equals(C2493ab.f18335b) || "tilapia".equals(C2493ab.f18335b)) ? 1 : 0;
        }
        return 0;
    }

    /* renamed from: a */
    private static boolean m22607a(String str, Format format) {
        return C2493ab.f18334a < 21 && format.f13189j.isEmpty() && "OMX.MTK.VIDEO.DECODER.AVC".equals(str);
    }

    /* renamed from: b */
    private static boolean m22604b(MediaCodecInfo aVar) {
        String str = aVar.f15386c;
        return (C2493ab.f18334a <= 17 && ("OMX.rk.video_decoder.avc".equals(str) || "OMX.allwinner.video.decoder.avc".equals(str))) || ("Amazon".equals(C2493ab.f18336c) && "AFTS".equals(C2493ab.f18337d) && aVar.f15391h);
    }

    /* renamed from: c */
    private static boolean m22599c(String str) {
        return (C2493ab.f18334a <= 23 && "OMX.google.vorbis.decoder".equals(str)) || (C2493ab.f18334a <= 19 && "hb2000".equals(C2493ab.f18335b) && ("OMX.amlogic.avc.decoder.awesome".equals(str) || "OMX.amlogic.avc.decoder.awesome.secure".equals(str)));
    }

    /* renamed from: d */
    private static boolean m22597d(String str) {
        return C2493ab.f18334a == 21 && "OMX.google.aac.decoder".equals(str);
    }

    /* renamed from: b */
    private static boolean m22602b(String str, Format format) {
        return C2493ab.f18334a <= 18 && format.f13200u == 1 && "OMX.MTK.AUDIO.DECODER.MP3".equals(str);
    }
}
