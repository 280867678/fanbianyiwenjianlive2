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
import com.google.android.exoplayer2.C2423C;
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
import com.google.android.exoplayer2.util.C2855ab;
import com.google.android.exoplayer2.util.NalUnitUtil;
import com.google.android.exoplayer2.util.TraceUtil;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

@TargetApi(16)
/* loaded from: classes.dex */
public abstract class MediaCodecRenderer extends BaseRenderer {

    /* renamed from: A */
    private static final int f17334A = 1;

    /* renamed from: B */
    private static final int f17335B = 2;

    /* renamed from: C */
    private static final byte[] f17336C = C2855ab.m22905i("0000016742C00BDA259000000168CE0F13200000016588840DCE7118A0002FBF1C31C3275D78");

    /* renamed from: D */
    private static final int f17337D = 32;

    /* renamed from: n */
    protected static final int f17338n = 0;

    /* renamed from: o */
    protected static final int f17339o = 1;

    /* renamed from: p */
    protected static final int f17340p = 3;

    /* renamed from: r */
    private static final String f17341r = "MediaCodecRenderer";

    /* renamed from: s */
    private static final long f17342s = 1000;

    /* renamed from: t */
    private static final int f17343t = 0;

    /* renamed from: u */
    private static final int f17344u = 1;

    /* renamed from: v */
    private static final int f17345v = 2;

    /* renamed from: w */
    private static final int f17346w = 0;

    /* renamed from: x */
    private static final int f17347x = 1;

    /* renamed from: y */
    private static final int f17348y = 2;

    /* renamed from: z */
    private static final int f17349z = 0;

    /* renamed from: E */
    private final MediaCodecSelector f17350E;
    @Nullable

    /* renamed from: F */
    private final DrmSessionManager<FrameworkMediaCrypto> f17351F;

    /* renamed from: G */
    private final boolean f17352G;

    /* renamed from: H */
    private final DecoderInputBuffer f17353H;

    /* renamed from: I */
    private final DecoderInputBuffer f17354I;

    /* renamed from: J */
    private final FormatHolder f17355J;

    /* renamed from: K */
    private final List<Long> f17356K;

    /* renamed from: L */
    private final MediaCodec.BufferInfo f17357L;

    /* renamed from: M */
    private Format f17358M;

    /* renamed from: N */
    private DrmSession<FrameworkMediaCrypto> f17359N;

    /* renamed from: O */
    private DrmSession<FrameworkMediaCrypto> f17360O;

    /* renamed from: P */
    private MediaCodec f17361P;

    /* renamed from: Q */
    private MediaCodecInfo f17362Q;

    /* renamed from: R */
    private int f17363R;

    /* renamed from: S */
    private boolean f17364S;

    /* renamed from: T */
    private boolean f17365T;

    /* renamed from: U */
    private boolean f17366U;

    /* renamed from: V */
    private boolean f17367V;

    /* renamed from: W */
    private boolean f17368W;

    /* renamed from: X */
    private boolean f17369X;

    /* renamed from: Y */
    private boolean f17370Y;

    /* renamed from: Z */
    private boolean f17371Z;

    /* renamed from: aa */
    private ByteBuffer[] f17372aa;

    /* renamed from: ab */
    private ByteBuffer[] f17373ab;

    /* renamed from: ac */
    private long f17374ac;

    /* renamed from: ad */
    private int f17375ad;

    /* renamed from: ae */
    private int f17376ae;

    /* renamed from: af */
    private ByteBuffer f17377af;

    /* renamed from: ag */
    private boolean f17378ag;

    /* renamed from: ah */
    private boolean f17379ah;

    /* renamed from: ai */
    private int f17380ai;

    /* renamed from: aj */
    private int f17381aj;

    /* renamed from: ak */
    private boolean f17382ak;

    /* renamed from: al */
    private boolean f17383al;

    /* renamed from: am */
    private boolean f17384am;

    /* renamed from: an */
    private boolean f17385an;

    /* renamed from: ao */
    private boolean f17386ao;

    /* renamed from: ap */
    private boolean f17387ap;

    /* renamed from: q */
    protected DecoderCounters f17388q;

    /* renamed from: B */
    protected long m25206B() {
        return 0L;
    }

    /* renamed from: a */
    protected int mo22664a(MediaCodec mediaCodec, MediaCodecInfo aVar, Format format, Format format2) {
        return 0;
    }

    /* renamed from: a */
    protected abstract int mo22654a(MediaCodecSelector bVar, DrmSessionManager<FrameworkMediaCrypto> dVar, Format format) throws MediaCodecUtil.DecoderQueryException;

    /* renamed from: a */
    protected void mo22666a(MediaCodec mediaCodec, MediaFormat mediaFormat) throws ExoPlaybackException {
    }

    /* renamed from: a */
    protected void mo22660a(DecoderInputBuffer decoderInputBuffer) {
    }

    /* renamed from: a */
    protected abstract void mo22658a(MediaCodecInfo aVar, MediaCodec mediaCodec, Format format, MediaCrypto mediaCrypto) throws MediaCodecUtil.DecoderQueryException;

    /* renamed from: a */
    protected void mo22652a(String str, long j, long j2) {
    }

    /* renamed from: a */
    protected abstract boolean mo22670a(long j, long j2, MediaCodec mediaCodec, ByteBuffer byteBuffer, int i, int i2, long j3, boolean z) throws ExoPlaybackException;

    /* renamed from: a */
    protected boolean mo22659a(MediaCodecInfo aVar) {
        return true;
    }

    /* renamed from: c */
    protected void mo22641c(long j) {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.BaseRenderer
    /* renamed from: e_ */
    public void mo22635e_() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.BaseRenderer
    /* renamed from: f_ */
    public void mo22634f_() {
    }

    @Override // com.google.android.exoplayer2.BaseRenderer, com.google.android.exoplayer2.RendererCapabilities
    /* renamed from: m */
    public final int mo22580m() {
        return 8;
    }

    /* renamed from: v */
    protected void mo25180v() throws ExoPlaybackException {
    }

    /* loaded from: classes.dex */
    public static class DecoderInitializationException extends Exception {

        /* renamed from: a */
        private static final int f17389a = -50000;

        /* renamed from: b */
        private static final int f17390b = -49999;

        /* renamed from: c */
        private static final int f17391c = -49998;
        public final String decoderName;
        public final String diagnosticInfo;
        public final String mimeType;
        public final boolean secureDecoderRequired;

        public DecoderInitializationException(Format format, Throwable th, boolean z, int i) {
            super("Decoder init failed: [" + i + "], " + format, th);
            this.mimeType = format.f15213h;
            this.secureDecoderRequired = z;
            this.decoderName = null;
            this.diagnosticInfo = m25176a(i);
        }

        public DecoderInitializationException(Format format, Throwable th, boolean z, String str) {
            super("Decoder init failed: " + str + ", " + format, th);
            this.mimeType = format.f15213h;
            this.secureDecoderRequired = z;
            this.decoderName = str;
            this.diagnosticInfo = C2855ab.f20360a >= 21 ? m25175a(th) : null;
        }

        @TargetApi(21)
        /* renamed from: a */
        private static String m25175a(Throwable th) {
            if (th instanceof MediaCodec.CodecException) {
                return ((MediaCodec.CodecException) th).getDiagnosticInfo();
            }
            return null;
        }

        /* renamed from: a */
        private static String m25176a(int i) {
            String str = i < 0 ? "neg_" : "";
            return "com.google.android.exoplayer.MediaCodecTrackRenderer_" + str + Math.abs(i);
        }
    }

    public MediaCodecRenderer(int i, MediaCodecSelector bVar, @Nullable DrmSessionManager<FrameworkMediaCrypto> dVar, boolean z) {
        super(i);
        Assertions.m22985b(C2855ab.f20360a >= 16);
        this.f17350E = (MediaCodecSelector) Assertions.m22991a(bVar);
        this.f17351F = dVar;
        this.f17352G = z;
        this.f17353H = new DecoderInputBuffer(0);
        this.f17354I = DecoderInputBuffer.m26002e();
        this.f17355J = new FormatHolder();
        this.f17356K = new ArrayList();
        this.f17357L = new MediaCodec.BufferInfo();
        this.f17380ai = 0;
        this.f17381aj = 0;
    }

    @Override // com.google.android.exoplayer2.RendererCapabilities
    /* renamed from: a */
    public final int mo22581a(Format format) throws ExoPlaybackException {
        try {
            return mo22654a(this.f17350E, this.f17351F, format);
        } catch (MediaCodecUtil.DecoderQueryException e) {
            throw ExoPlaybackException.createForRenderer(e, m26343s());
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public MediaCodecInfo mo25194a(MediaCodecSelector bVar, Format format, boolean z) throws MediaCodecUtil.DecoderQueryException {
        return bVar.mo25134a(format.f15213h, z);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: w */
    public final void m25179w() throws ExoPlaybackException {
        Format format;
        MediaCrypto mediaCrypto;
        boolean z;
        if (this.f17361P == null && (format = this.f17358M) != null) {
            this.f17359N = this.f17360O;
            String str = format.f15213h;
            DrmSession<FrameworkMediaCrypto> drmSession = this.f17359N;
            if (drmSession != null) {
                FrameworkMediaCrypto g = drmSession.mo25895g();
                if (g != null) {
                    mediaCrypto = g.m25884a();
                    z = g.mo25883a(str);
                } else if (this.f17359N.mo25896f() != null) {
                    mediaCrypto = null;
                    z = false;
                } else {
                    return;
                }
                if (m25197K()) {
                    int e = this.f17359N.mo25897e();
                    if (e == 1) {
                        throw ExoPlaybackException.createForRenderer(this.f17359N.mo25896f(), m26343s());
                    } else if (e != 4) {
                        return;
                    }
                }
            } else {
                mediaCrypto = null;
                z = false;
            }
            if (this.f17362Q == null) {
                try {
                    this.f17362Q = mo25194a(this.f17350E, this.f17358M, z);
                    if (this.f17362Q == null && z) {
                        this.f17362Q = mo25194a(this.f17350E, this.f17358M, false);
                        if (this.f17362Q != null) {
                            Log.w(f17341r, "Drm session requires secure decoder for " + str + ", but no secure decoder available. Trying to proceed with " + this.f17362Q.f17412c + ".");
                        }
                    }
                } catch (MediaCodecUtil.DecoderQueryException e2) {
                    m25195a(new DecoderInitializationException(this.f17358M, e2, z, -49998));
                }
                if (this.f17362Q == null) {
                    m25195a(new DecoderInitializationException(this.f17358M, (Throwable) null, z, -49999));
                }
            }
            if (mo22659a(this.f17362Q)) {
                String str2 = this.f17362Q.f17412c;
                this.f17363R = m25188b(str2);
                this.f17364S = m25192a(str2, this.f17358M);
                this.f17365T = m25193a(str2);
                this.f17366U = m25189b(this.f17362Q);
                this.f17367V = m25184c(str2);
                this.f17368W = m25182d(str2);
                this.f17369X = m25187b(str2, this.f17358M);
                try {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    TraceUtil.m22696a("createCodec:" + str2);
                    this.f17361P = MediaCodec.createByCodecName(str2);
                    TraceUtil.m22697a();
                    TraceUtil.m22696a("configureCodec");
                    mo22658a(this.f17362Q, this.f17361P, this.f17358M, mediaCrypto);
                    TraceUtil.m22697a();
                    TraceUtil.m22696a("startCodec");
                    this.f17361P.start();
                    TraceUtil.m22697a();
                    long elapsedRealtime2 = SystemClock.elapsedRealtime();
                    mo22652a(str2, elapsedRealtime2, elapsedRealtime2 - elapsedRealtime);
                    m25205C();
                } catch (Exception e3) {
                    m25195a(new DecoderInitializationException(this.f17358M, e3, z, str2));
                }
                this.f17374ac = mo24845g_() == 2 ? SystemClock.elapsedRealtime() + 1000 : C2423C.f15137b;
                m25202F();
                m25201G();
                this.f17387ap = true;
                this.f17388q.f15711a++;
            }
        }
    }

    /* renamed from: a */
    private void m25195a(DecoderInitializationException decoderInitializationException) throws ExoPlaybackException {
        throw ExoPlaybackException.createForRenderer(decoderInitializationException, m26343s());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: x */
    public final MediaCodec m25178x() {
        return this.f17361P;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: y */
    public final MediaCodecInfo m25177y() {
        return this.f17362Q;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.BaseRenderer
    /* renamed from: a */
    public void mo22651a(boolean z) throws ExoPlaybackException {
        this.f17388q = new DecoderCounters();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.BaseRenderer
    /* renamed from: a */
    public void mo22669a(long j, boolean z) throws ExoPlaybackException {
        this.f17384am = false;
        this.f17385an = false;
        if (this.f17361P != null) {
            mo22679A();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.BaseRenderer
    /* renamed from: p */
    public void mo22632p() {
        this.f17358M = null;
        try {
            mo22630z();
            try {
                if (this.f17359N != null) {
                    this.f17351F.mo25898a(this.f17359N);
                }
                try {
                    if (!(this.f17360O == null || this.f17360O == this.f17359N)) {
                        this.f17351F.mo25898a(this.f17360O);
                    }
                } finally {
                }
            } catch (Throwable th) {
                try {
                    if (!(this.f17360O == null || this.f17360O == this.f17359N)) {
                        this.f17351F.mo25898a(this.f17360O);
                    }
                    throw th;
                } finally {
                }
            }
        } catch (Throwable th2) {
            try {
                if (this.f17359N != null) {
                    this.f17351F.mo25898a(this.f17359N);
                }
                try {
                    if (!(this.f17360O == null || this.f17360O == this.f17359N)) {
                        this.f17351F.mo25898a(this.f17360O);
                    }
                    throw th2;
                } finally {
                }
            } catch (Throwable th3) {
                try {
                    if (!(this.f17360O == null || this.f17360O == this.f17359N)) {
                        this.f17351F.mo25898a(this.f17360O);
                    }
                    throw th3;
                } finally {
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: z */
    public void mo22630z() {
        this.f17374ac = C2423C.f15137b;
        m25202F();
        m25201G();
        this.f17386ao = false;
        this.f17378ag = false;
        this.f17356K.clear();
        m25204D();
        this.f17362Q = null;
        this.f17379ah = false;
        this.f17382ak = false;
        this.f17364S = false;
        this.f17365T = false;
        this.f17363R = 0;
        this.f17366U = false;
        this.f17367V = false;
        this.f17369X = false;
        this.f17370Y = false;
        this.f17371Z = false;
        this.f17383al = false;
        this.f17380ai = 0;
        this.f17381aj = 0;
        if (this.f17361P != null) {
            this.f17388q.f15712b++;
            try {
                this.f17361P.stop();
                try {
                    this.f17361P.release();
                    this.f17361P = null;
                    DrmSession<FrameworkMediaCrypto> drmSession = this.f17359N;
                    if (drmSession != null && this.f17360O != drmSession) {
                        try {
                            this.f17351F.mo25898a(drmSession);
                        } finally {
                        }
                    }
                } catch (Throwable th) {
                    this.f17361P = null;
                    DrmSession<FrameworkMediaCrypto> drmSession2 = this.f17359N;
                    if (!(drmSession2 == null || this.f17360O == drmSession2)) {
                        try {
                            this.f17351F.mo25898a(drmSession2);
                        } finally {
                        }
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                try {
                    this.f17361P.release();
                    this.f17361P = null;
                    DrmSession<FrameworkMediaCrypto> drmSession3 = this.f17359N;
                    if (!(drmSession3 == null || this.f17360O == drmSession3)) {
                        try {
                            this.f17351F.mo25898a(drmSession3);
                        } finally {
                        }
                    }
                    throw th2;
                } catch (Throwable th3) {
                    this.f17361P = null;
                    DrmSession<FrameworkMediaCrypto> drmSession4 = this.f17359N;
                    if (!(drmSession4 == null || this.f17360O == drmSession4)) {
                        try {
                            this.f17351F.mo25898a(drmSession4);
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
    public void mo23758a(long j, long j2) throws ExoPlaybackException {
        if (this.f17385an) {
            mo25180v();
            return;
        }
        if (this.f17358M == null) {
            this.f17354I.mo23761a();
            int a = m26347a(this.f17355J, this.f17354I, true);
            if (a == -5) {
                mo22644b(this.f17355J.f17333a);
            } else if (a == -4) {
                Assertions.m22985b(this.f17354I.m25995c());
                this.f17384am = true;
                m25198J();
                return;
            } else {
                return;
            }
        }
        m25179w();
        if (this.f17361P != null) {
            TraceUtil.m22696a("drainAndFeed");
            do {
            } while (m25190b(j, j2));
            do {
            } while (m25181u());
            TraceUtil.m22697a();
        } else {
            this.f17388q.f15714d += m26346b(j);
            this.f17354I.mo23761a();
            int a2 = m26347a(this.f17355J, this.f17354I, false);
            if (a2 == -5) {
                mo22644b(this.f17355J.f17333a);
            } else if (a2 == -4) {
                Assertions.m22985b(this.f17354I.m25995c());
                this.f17384am = true;
                m25198J();
            }
        }
        this.f17388q.m25983a();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: A */
    public void mo22679A() throws ExoPlaybackException {
        this.f17374ac = C2423C.f15137b;
        m25202F();
        m25201G();
        this.f17387ap = true;
        this.f17386ao = false;
        this.f17378ag = false;
        this.f17356K.clear();
        this.f17370Y = false;
        this.f17371Z = false;
        if (this.f17365T || (this.f17367V && this.f17383al)) {
            mo22630z();
            m25179w();
        } else if (this.f17381aj != 0) {
            mo22630z();
            m25179w();
        } else {
            this.f17361P.flush();
            this.f17382ak = false;
        }
        if (this.f17379ah && this.f17358M != null) {
            this.f17380ai = 1;
        }
    }

    /* renamed from: u */
    private boolean m25181u() throws ExoPlaybackException {
        int i;
        int i2;
        MediaCodec mediaCodec = this.f17361P;
        if (mediaCodec == null || this.f17381aj == 2 || this.f17384am) {
            return false;
        }
        if (this.f17375ad < 0) {
            this.f17375ad = mediaCodec.dequeueInputBuffer(0L);
            int i3 = this.f17375ad;
            if (i3 < 0) {
                return false;
            }
            this.f17353H.f15695e = m25191b(i3);
            this.f17353H.mo23761a();
        }
        if (this.f17381aj == 1) {
            if (!this.f17366U) {
                this.f17383al = true;
                this.f17361P.queueInputBuffer(this.f17375ad, 0, 0, 0L, 4);
                m25202F();
            }
            this.f17381aj = 2;
            return false;
        } else if (this.f17370Y) {
            this.f17370Y = false;
            this.f17353H.f15695e.put(f17336C);
            this.f17361P.queueInputBuffer(this.f17375ad, 0, f17336C.length, 0L, 0);
            m25202F();
            this.f17382ak = true;
            return true;
        } else {
            if (this.f17386ao) {
                i2 = -4;
                i = 0;
            } else {
                if (this.f17380ai == 1) {
                    for (int i4 = 0; i4 < this.f17358M.f15215j.size(); i4++) {
                        this.f17353H.f15695e.put(this.f17358M.f15215j.get(i4));
                    }
                    this.f17380ai = 2;
                }
                i = this.f17353H.f15695e.position();
                i2 = m26347a(this.f17355J, this.f17353H, false);
            }
            if (i2 == -3) {
                return false;
            }
            if (i2 == -5) {
                if (this.f17380ai == 2) {
                    this.f17353H.mo23761a();
                    this.f17380ai = 1;
                }
                mo22644b(this.f17355J.f17333a);
                return true;
            } else if (this.f17353H.m25995c()) {
                if (this.f17380ai == 2) {
                    this.f17353H.mo23761a();
                    this.f17380ai = 1;
                }
                this.f17384am = true;
                if (!this.f17382ak) {
                    m25198J();
                    return false;
                }
                try {
                    if (!this.f17366U) {
                        this.f17383al = true;
                        this.f17361P.queueInputBuffer(this.f17375ad, 0, 0, 0L, 4);
                        m25202F();
                    }
                    return false;
                } catch (MediaCodec.CryptoException e) {
                    throw ExoPlaybackException.createForRenderer(e, m26343s());
                }
            } else if (!this.f17387ap || this.f17353H.m25993d()) {
                this.f17387ap = false;
                boolean g = this.f17353H.m25998g();
                this.f17386ao = m25186b(g);
                if (this.f17386ao) {
                    return false;
                }
                if (this.f17364S && !g) {
                    NalUnitUtil.m22817a(this.f17353H.f15695e);
                    if (this.f17353H.f15695e.position() == 0) {
                        return true;
                    }
                    this.f17364S = false;
                }
                try {
                    long j = this.f17353H.f15696f;
                    if (this.f17353H.m25990j_()) {
                        this.f17356K.add(Long.valueOf(j));
                    }
                    this.f17353H.m25997h();
                    mo22660a(this.f17353H);
                    if (g) {
                        this.f17361P.queueSecureInputBuffer(this.f17375ad, 0, m25196a(this.f17353H, i), j, 0);
                    } else {
                        this.f17361P.queueInputBuffer(this.f17375ad, 0, this.f17353H.f15695e.limit(), j, 0);
                    }
                    m25202F();
                    this.f17382ak = true;
                    this.f17380ai = 0;
                    this.f17388q.f15713c++;
                    return true;
                } catch (MediaCodec.CryptoException e2) {
                    throw ExoPlaybackException.createForRenderer(e2, m26343s());
                }
            } else {
                this.f17353H.mo23761a();
                if (this.f17380ai == 2) {
                    this.f17380ai = 1;
                }
                return true;
            }
        }
    }

    /* renamed from: C */
    private void m25205C() {
        if (C2855ab.f20360a < 21) {
            this.f17372aa = this.f17361P.getInputBuffers();
            this.f17373ab = this.f17361P.getOutputBuffers();
        }
    }

    /* renamed from: D */
    private void m25204D() {
        if (C2855ab.f20360a < 21) {
            this.f17372aa = null;
            this.f17373ab = null;
        }
    }

    /* renamed from: b */
    private ByteBuffer m25191b(int i) {
        if (C2855ab.f20360a >= 21) {
            return this.f17361P.getInputBuffer(i);
        }
        return this.f17372aa[i];
    }

    /* renamed from: c */
    private ByteBuffer m25185c(int i) {
        if (C2855ab.f20360a >= 21) {
            return this.f17361P.getOutputBuffer(i);
        }
        return this.f17373ab[i];
    }

    /* renamed from: E */
    private boolean m25203E() {
        return this.f17376ae >= 0;
    }

    /* renamed from: F */
    private void m25202F() {
        this.f17375ad = -1;
        this.f17353H.f15695e = null;
    }

    /* renamed from: G */
    private void m25201G() {
        this.f17376ae = -1;
        this.f17377af = null;
    }

    /* renamed from: a */
    private static MediaCodec.CryptoInfo m25196a(DecoderInputBuffer decoderInputBuffer, int i) {
        MediaCodec.CryptoInfo a = decoderInputBuffer.f15694d.m25989a();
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
    private boolean m25186b(boolean z) throws ExoPlaybackException {
        if (this.f17359N == null || (!z && this.f17352G)) {
            return false;
        }
        int e = this.f17359N.mo25897e();
        if (e != 1) {
            return e != 4;
        }
        throw ExoPlaybackException.createForRenderer(this.f17359N.mo25896f(), m26343s());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public void mo22644b(Format format) throws ExoPlaybackException {
        MediaCodec mediaCodec;
        Format format2 = this.f17358M;
        this.f17358M = format;
        if (!C2855ab.m22955a(this.f17358M.f15216k, format2 == null ? null : format2.f15216k)) {
            if (this.f17358M.f15216k != null) {
                DrmSessionManager<FrameworkMediaCrypto> dVar = this.f17351F;
                if (dVar != null) {
                    this.f17360O = dVar.mo25900a(Looper.myLooper(), this.f17358M.f15216k);
                    DrmSession<FrameworkMediaCrypto> drmSession = this.f17360O;
                    if (drmSession == this.f17359N) {
                        this.f17351F.mo25898a(drmSession);
                    }
                } else {
                    throw ExoPlaybackException.createForRenderer(new IllegalStateException("Media requires a DrmSessionManager"), m26343s());
                }
            } else {
                this.f17360O = null;
            }
        }
        boolean z = false;
        if (this.f17360O == this.f17359N && (mediaCodec = this.f17361P) != null) {
            int a = mo22664a(mediaCodec, this.f17362Q, format2, this.f17358M);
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
                this.f17379ah = true;
                this.f17380ai = 1;
                int i = this.f17363R;
                if (i == 2 || (i == 1 && this.f17358M.f15218m == format2.f15218m && this.f17358M.f15219n == format2.f15219n)) {
                    z = true;
                }
                this.f17370Y = z;
                z = true;
            }
        }
        if (z) {
            return;
        }
        if (this.f17382ak) {
            this.f17381aj = 1;
            return;
        }
        mo22630z();
        m25179w();
    }

    @Override // com.google.android.exoplayer2.Renderer
    /* renamed from: o */
    public boolean mo23755o() {
        return this.f17385an;
    }

    @Override // com.google.android.exoplayer2.Renderer
    /* renamed from: n */
    public boolean mo22633n() {
        return this.f17358M != null && !this.f17386ao && (m26342t() || m25203E() || (this.f17374ac != C2423C.f15137b && SystemClock.elapsedRealtime() < this.f17374ac));
    }

    /* renamed from: b */
    private boolean m25190b(long j, long j2) throws ExoPlaybackException {
        boolean z;
        int i;
        if (!m25203E()) {
            if (!this.f17368W || !this.f17383al) {
                i = this.f17361P.dequeueOutputBuffer(this.f17357L, m25206B());
            } else {
                try {
                    i = this.f17361P.dequeueOutputBuffer(this.f17357L, m25206B());
                } catch (IllegalStateException unused) {
                    m25198J();
                    if (this.f17385an) {
                        mo22630z();
                    }
                    return false;
                }
            }
            if (i >= 0) {
                if (this.f17371Z) {
                    this.f17371Z = false;
                    this.f17361P.releaseOutputBuffer(i, false);
                    return true;
                } else if (this.f17357L.size != 0 || (this.f17357L.flags & 4) == 0) {
                    this.f17376ae = i;
                    this.f17377af = m25185c(i);
                    ByteBuffer byteBuffer = this.f17377af;
                    if (byteBuffer != null) {
                        byteBuffer.position(this.f17357L.offset);
                        this.f17377af.limit(this.f17357L.offset + this.f17357L.size);
                    }
                    this.f17378ag = m25183d(this.f17357L.presentationTimeUs);
                } else {
                    m25198J();
                    return false;
                }
            } else if (i == -2) {
                m25200H();
                return true;
            } else if (i == -3) {
                m25199I();
                return true;
            } else {
                if (this.f17366U && (this.f17384am || this.f17381aj == 2)) {
                    m25198J();
                }
                return false;
            }
        }
        if (!this.f17368W || !this.f17383al) {
            z = mo22670a(j, j2, this.f17361P, this.f17377af, this.f17376ae, this.f17357L.flags, this.f17357L.presentationTimeUs, this.f17378ag);
        } else {
            try {
                z = mo22670a(j, j2, this.f17361P, this.f17377af, this.f17376ae, this.f17357L.flags, this.f17357L.presentationTimeUs, this.f17378ag);
            } catch (IllegalStateException unused2) {
                m25198J();
                if (this.f17385an) {
                    mo22630z();
                }
                return false;
            }
        }
        if (z) {
            mo22641c(this.f17357L.presentationTimeUs);
            boolean z2 = (this.f17357L.flags & 4) != 0;
            m25201G();
            if (!z2) {
                return true;
            }
            m25198J();
        }
        return false;
    }

    /* renamed from: H */
    private void m25200H() throws ExoPlaybackException {
        MediaFormat outputFormat = this.f17361P.getOutputFormat();
        if (this.f17363R != 0 && outputFormat.getInteger("width") == 32 && outputFormat.getInteger("height") == 32) {
            this.f17371Z = true;
            return;
        }
        if (this.f17369X) {
            outputFormat.setInteger("channel-count", 1);
        }
        mo22666a(this.f17361P, outputFormat);
    }

    /* renamed from: I */
    private void m25199I() {
        if (C2855ab.f20360a < 21) {
            this.f17373ab = this.f17361P.getOutputBuffers();
        }
    }

    /* renamed from: J */
    private void m25198J() throws ExoPlaybackException {
        if (this.f17381aj == 2) {
            mo22630z();
            m25179w();
            return;
        }
        this.f17385an = true;
        mo25180v();
    }

    /* renamed from: d */
    private boolean m25183d(long j) {
        int size = this.f17356K.size();
        for (int i = 0; i < size; i++) {
            if (this.f17356K.get(i).longValue() == j) {
                this.f17356K.remove(i);
                return true;
            }
        }
        return false;
    }

    /* renamed from: K */
    private boolean m25197K() {
        return "Amazon".equals(C2855ab.f20362c) && ("AFTM".equals(C2855ab.f20363d) || "AFTB".equals(C2855ab.f20363d));
    }

    /* renamed from: a */
    private static boolean m25193a(String str) {
        return C2855ab.f20360a < 18 || (C2855ab.f20360a == 18 && ("OMX.SEC.avc.dec".equals(str) || "OMX.SEC.avc.dec.secure".equals(str))) || (C2855ab.f20360a == 19 && C2855ab.f20363d.startsWith("SM-G800") && ("OMX.Exynos.avc.dec".equals(str) || "OMX.Exynos.avc.dec.secure".equals(str)));
    }

    /* renamed from: b */
    private int m25188b(String str) {
        if (C2855ab.f20360a <= 25 && "OMX.Exynos.avc.dec.secure".equals(str) && (C2855ab.f20363d.startsWith("SM-T585") || C2855ab.f20363d.startsWith("SM-A510") || C2855ab.f20363d.startsWith("SM-A520") || C2855ab.f20363d.startsWith("SM-J700"))) {
            return 2;
        }
        if (C2855ab.f20360a >= 24) {
            return 0;
        }
        if ("OMX.Nvidia.h264.decode".equals(str) || "OMX.Nvidia.h264.decode.secure".equals(str)) {
            return ("flounder".equals(C2855ab.f20361b) || "flounder_lte".equals(C2855ab.f20361b) || "grouper".equals(C2855ab.f20361b) || "tilapia".equals(C2855ab.f20361b)) ? 1 : 0;
        }
        return 0;
    }

    /* renamed from: a */
    private static boolean m25192a(String str, Format format) {
        return C2855ab.f20360a < 21 && format.f15215j.isEmpty() && "OMX.MTK.VIDEO.DECODER.AVC".equals(str);
    }

    /* renamed from: b */
    private static boolean m25189b(MediaCodecInfo aVar) {
        String str = aVar.f17412c;
        return (C2855ab.f20360a <= 17 && ("OMX.rk.video_decoder.avc".equals(str) || "OMX.allwinner.video.decoder.avc".equals(str))) || ("Amazon".equals(C2855ab.f20362c) && "AFTS".equals(C2855ab.f20363d) && aVar.f17417h);
    }

    /* renamed from: c */
    private static boolean m25184c(String str) {
        return (C2855ab.f20360a <= 23 && "OMX.google.vorbis.decoder".equals(str)) || (C2855ab.f20360a <= 19 && "hb2000".equals(C2855ab.f20361b) && ("OMX.amlogic.avc.decoder.awesome".equals(str) || "OMX.amlogic.avc.decoder.awesome.secure".equals(str)));
    }

    /* renamed from: d */
    private static boolean m25182d(String str) {
        return C2855ab.f20360a == 21 && "OMX.google.aac.decoder".equals(str);
    }

    /* renamed from: b */
    private static boolean m25187b(String str, Format format) {
        return C2855ab.f20360a <= 18 && format.f15226u == 1 && "OMX.MTK.AUDIO.DECODER.MP3".equals(str);
    }
}
