package com.google.android.exoplayer2.mediacodec;

import android.annotation.TargetApi;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.SystemClock;
import android.support.annotation.CheckResult;
import android.support.annotation.Nullable;
import com.amazonaws.services.p010s3.model.InstructionFileId;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.drm.DrmSession;
import com.google.android.exoplayer2.mediacodec.MediaCodecUtil;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import p067e.p170j.p171a.p172a.BaseRenderer;
import p067e.p170j.p171a.p172a.FormatHolder;
import p067e.p170j.p171a.p172a.p175j0.DecoderCounters;
import p067e.p170j.p171a.p172a.p175j0.DecoderInputBuffer;
import p067e.p170j.p171a.p172a.p176k0.DrmSessionManager;
import p067e.p170j.p171a.p172a.p176k0.FrameworkMediaCrypto;
import p067e.p170j.p171a.p172a.p189n0.MediaCodecInfo;
import p067e.p170j.p171a.p172a.p189n0.MediaCodecSelector;
import p067e.p170j.p171a.p172a.p219w0.Assertions;
import p067e.p170j.p171a.p172a.p219w0.C4643i0;
import p067e.p170j.p171a.p172a.p219w0.C4646o;
import p067e.p170j.p171a.p172a.p219w0.NalUnitUtil;
import p067e.p170j.p171a.p172a.p219w0.TimedValueQueue;
import p067e.p170j.p171a.p172a.p219w0.TraceUtil;

@TargetApi(16)
/* loaded from: classes.dex */
public abstract class MediaCodecRenderer extends BaseRenderer {

    /* renamed from: h0 */
    public static final byte[] f3359h0 = C4643i0.m6263a("0000016742C00BDA259000000168CE0F13200000016588840DCE7118A0002FBF1C31C3275D78");

    /* renamed from: A */
    public float f3360A;

    /* renamed from: B */
    public float f3361B;

    /* renamed from: C */
    public boolean f3362C;
    @Nullable

    /* renamed from: D */
    public ArrayDeque<MediaCodecInfo> f3363D;
    @Nullable

    /* renamed from: E */
    public DecoderInitializationException f3364E;
    @Nullable

    /* renamed from: F */
    public MediaCodecInfo f3365F;

    /* renamed from: G */
    public int f3366G;

    /* renamed from: H */
    public boolean f3367H;

    /* renamed from: I */
    public boolean f3368I;

    /* renamed from: J */
    public boolean f3369J;

    /* renamed from: K */
    public boolean f3370K;

    /* renamed from: L */
    public boolean f3371L;

    /* renamed from: M */
    public boolean f3372M;

    /* renamed from: N */
    public boolean f3373N;

    /* renamed from: O */
    public boolean f3374O;

    /* renamed from: P */
    public boolean f3375P;

    /* renamed from: Q */
    public ByteBuffer[] f3376Q;

    /* renamed from: R */
    public ByteBuffer[] f3377R;

    /* renamed from: S */
    public long f3378S;

    /* renamed from: T */
    public int f3379T;

    /* renamed from: U */
    public int f3380U;

    /* renamed from: V */
    public ByteBuffer f3381V;

    /* renamed from: W */
    public boolean f3382W;

    /* renamed from: X */
    public boolean f3383X;

    /* renamed from: Y */
    public int f3384Y;

    /* renamed from: Z */
    public int f3385Z;

    /* renamed from: a0 */
    public boolean f3386a0;

    /* renamed from: b0 */
    public boolean f3387b0;

    /* renamed from: c0 */
    public boolean f3388c0;

    /* renamed from: d0 */
    public boolean f3389d0;

    /* renamed from: e0 */
    public boolean f3390e0;

    /* renamed from: f0 */
    public boolean f3391f0;

    /* renamed from: g0 */
    public DecoderCounters f3392g0;

    /* renamed from: k */
    public final MediaCodecSelector f3393k;
    @Nullable

    /* renamed from: l */
    public final DrmSessionManager<FrameworkMediaCrypto> f3394l;

    /* renamed from: m */
    public final boolean f3395m;

    /* renamed from: n */
    public final float f3396n;

    /* renamed from: o */
    public final DecoderInputBuffer f3397o;

    /* renamed from: p */
    public final DecoderInputBuffer f3398p;

    /* renamed from: q */
    public final FormatHolder f3399q;

    /* renamed from: r */
    public final TimedValueQueue<Format> f3400r;

    /* renamed from: s */
    public final List<Long> f3401s;

    /* renamed from: t */
    public final MediaCodec.BufferInfo f3402t;

    /* renamed from: u */
    public Format f3403u;

    /* renamed from: v */
    public Format f3404v;

    /* renamed from: w */
    public Format f3405w;

    /* renamed from: x */
    public DrmSession<FrameworkMediaCrypto> f3406x;

    /* renamed from: y */
    public DrmSession<FrameworkMediaCrypto> f3407y;

    /* renamed from: z */
    public MediaCodec f3408z;

    public MediaCodecRenderer(int i, MediaCodecSelector bVar, @Nullable DrmSessionManager<FrameworkMediaCrypto> jVar, boolean z, float f) {
        super(i);
        Assertions.m6341b(C4643i0.f16423a >= 16);
        Assertions.m6345a(bVar);
        this.f3393k = bVar;
        this.f3394l = jVar;
        this.f3395m = z;
        this.f3396n = f;
        this.f3397o = new DecoderInputBuffer(0);
        this.f3398p = DecoderInputBuffer.m8505i();
        this.f3399q = new FormatHolder();
        this.f3400r = new TimedValueQueue<>();
        this.f3401s = new ArrayList();
        this.f3402t = new MediaCodec.BufferInfo();
        this.f3384Y = 0;
        this.f3385Z = 0;
        this.f3361B = -1.0f;
        this.f3360A = 1.0f;
    }

    /* renamed from: A */
    public final boolean m19176A() {
        return this.f3380U >= 0;
    }

    /* renamed from: B */
    public final void m19175B() throws ExoPlaybackException {
        Format format;
        boolean z;
        if (this.f3408z == null && (format = this.f3403u) != null) {
            this.f3406x = this.f3407y;
            String str = format.f3250h;
            MediaCrypto mediaCrypto = null;
            DrmSession<FrameworkMediaCrypto> drmSession = this.f3406x;
            boolean z2 = false;
            if (drmSession != null) {
                FrameworkMediaCrypto b = drmSession.mo8455b();
                if (b != null) {
                    mediaCrypto = b.m8444a();
                    z = b.m8443a(str);
                } else if (this.f3406x.mo8454c() != null) {
                    z = false;
                } else {
                    return;
                }
                if (m19147t()) {
                    int state = this.f3406x.getState();
                    if (state == 1) {
                        throw ExoPlaybackException.createForRenderer(this.f3406x.mo8454c(), m8810n());
                    } else if (state != 4) {
                        return;
                    }
                }
            } else {
                z = false;
            }
            try {
                if (m19165a(mediaCrypto, z)) {
                    String str2 = this.f3365F.f14808a;
                    this.f3366G = m19162a(str2);
                    this.f3367H = m19148e(str2);
                    this.f3368I = m19161a(str2, this.f3403u);
                    this.f3369J = m19150d(str2);
                    this.f3370K = m19157b(str2);
                    this.f3371L = m19153c(str2);
                    this.f3372M = m19156b(str2, this.f3403u);
                    if (m19158b(this.f3365F) || mo6016y()) {
                        z2 = true;
                    }
                    this.f3375P = z2;
                    this.f3378S = getState() == 2 ? SystemClock.elapsedRealtime() + 1000 : -9223372036854775807L;
                    m19169J();
                    m19168K();
                    this.f3391f0 = true;
                    this.f3392g0.f13658a++;
                }
            } catch (DecoderInitializationException e) {
                throw ExoPlaybackException.createForRenderer(e, m8810n());
            }
        }
    }

    /* renamed from: C */
    public final void m19174C() throws ExoPlaybackException {
        if (this.f3385Z == 2) {
            mo6065G();
            m19175B();
            return;
        }
        this.f3389d0 = true;
        mo8590H();
    }

    /* renamed from: D */
    public final void m19173D() {
        if (C4643i0.f16423a < 21) {
            this.f3377R = this.f3408z.getOutputBuffers();
        }
    }

    /* renamed from: E */
    public final void m19172E() throws ExoPlaybackException {
        MediaFormat outputFormat = this.f3408z.getOutputFormat();
        if (this.f3366G != 0 && outputFormat.getInteger("width") == 32 && outputFormat.getInteger("height") == 32) {
            this.f3374O = true;
            return;
        }
        if (this.f3372M) {
            outputFormat.setInteger("channel-count", 1);
        }
        mo6049a(this.f3408z, outputFormat);
    }

    /* renamed from: F */
    public final void m19171F() throws ExoPlaybackException {
        this.f3363D = null;
        if (this.f3386a0) {
            this.f3385Z = 1;
            return;
        }
        mo6065G();
        m19175B();
    }

    /* renamed from: G */
    public void mo6065G() {
        this.f3378S = -9223372036854775807L;
        m19169J();
        m19168K();
        this.f3390e0 = false;
        this.f3382W = false;
        this.f3401s.clear();
        m19170I();
        this.f3365F = null;
        this.f3383X = false;
        this.f3386a0 = false;
        this.f3368I = false;
        this.f3369J = false;
        this.f3366G = 0;
        this.f3367H = false;
        this.f3370K = false;
        this.f3372M = false;
        this.f3373N = false;
        this.f3374O = false;
        this.f3375P = false;
        this.f3387b0 = false;
        this.f3384Y = 0;
        this.f3385Z = 0;
        this.f3362C = false;
        MediaCodec mediaCodec = this.f3408z;
        if (mediaCodec != null) {
            this.f3392g0.f13659b++;
            try {
                mediaCodec.stop();
                try {
                    this.f3408z.release();
                    this.f3408z = null;
                    DrmSession<FrameworkMediaCrypto> drmSession = this.f3406x;
                    if (drmSession != null && this.f3407y != drmSession) {
                        try {
                            this.f3394l.mo8457a(drmSession);
                        } finally {
                        }
                    }
                } catch (Throwable th) {
                    this.f3408z = null;
                    DrmSession<FrameworkMediaCrypto> drmSession2 = this.f3406x;
                    if (!(drmSession2 == null || this.f3407y == drmSession2)) {
                        try {
                            this.f3394l.mo8457a(drmSession2);
                        } finally {
                        }
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                try {
                    this.f3408z.release();
                    this.f3408z = null;
                    DrmSession<FrameworkMediaCrypto> drmSession3 = this.f3406x;
                    if (!(drmSession3 == null || this.f3407y == drmSession3)) {
                        try {
                            this.f3394l.mo8457a(drmSession3);
                        } finally {
                        }
                    }
                    throw th2;
                } catch (Throwable th3) {
                    this.f3408z = null;
                    DrmSession<FrameworkMediaCrypto> drmSession4 = this.f3406x;
                    if (!(drmSession4 == null || this.f3407y == drmSession4)) {
                        try {
                            this.f3394l.mo8457a(drmSession4);
                        } finally {
                        }
                    }
                    throw th3;
                }
            }
        }
    }

    /* renamed from: H */
    public void mo8590H() throws ExoPlaybackException {
    }

    /* renamed from: I */
    public final void m19170I() {
        if (C4643i0.f16423a < 21) {
            this.f3376Q = null;
            this.f3377R = null;
        }
    }

    /* renamed from: J */
    public final void m19169J() {
        this.f3379T = -1;
        this.f3397o.f13668d = null;
    }

    /* renamed from: K */
    public final void m19168K() {
        this.f3380U = -1;
        this.f3381V = null;
    }

    /* renamed from: L */
    public final void m19167L() throws ExoPlaybackException {
        Format format = this.f3403u;
        if (format != null && C4643i0.f16423a >= 23) {
            float a = mo6055a(this.f3360A, format, m8809o());
            if (this.f3361B != a) {
                this.f3361B = a;
                if (this.f3408z != null && this.f3385Z == 0) {
                    if (a == -1.0f && this.f3362C) {
                        m19171F();
                    } else if (a == -1.0f) {
                    } else {
                        if (this.f3362C || a > this.f3396n) {
                            Bundle bundle = new Bundle();
                            bundle.putFloat("operating-rate", a);
                            this.f3408z.setParameters(bundle);
                            this.f3362C = true;
                        }
                    }
                }
            }
        }
    }

    /* renamed from: a */
    public abstract float mo6055a(float f, Format format, Format[] formatArr);

    /* renamed from: a */
    public abstract int mo6047a(MediaCodec mediaCodec, MediaCodecInfo aVar, Format format, Format format2);

    @Override // p067e.p170j.p171a.p172a.RendererCapabilities
    /* renamed from: a */
    public final int mo5976a(Format format) throws ExoPlaybackException {
        try {
            return mo6037a(this.f3393k, this.f3394l, format);
        } catch (MediaCodecUtil.DecoderQueryException e) {
            throw ExoPlaybackException.createForRenderer(e, m8810n());
        }
    }

    /* renamed from: a */
    public abstract int mo6037a(MediaCodecSelector bVar, DrmSessionManager<FrameworkMediaCrypto> jVar, Format format) throws MediaCodecUtil.DecoderQueryException;

    /* renamed from: a */
    public abstract void mo6049a(MediaCodec mediaCodec, MediaFormat mediaFormat) throws ExoPlaybackException;

    /* renamed from: a */
    public abstract void mo6043a(DecoderInputBuffer eVar);

    /* renamed from: a */
    public abstract void mo6041a(MediaCodecInfo aVar, MediaCodec mediaCodec, Format format, MediaCrypto mediaCrypto, float f) throws MediaCodecUtil.DecoderQueryException;

    /* renamed from: a */
    public abstract void mo6036a(String str, long j, long j2);

    /* renamed from: a */
    public abstract boolean mo6054a(long j, long j2, MediaCodec mediaCodec, ByteBuffer byteBuffer, int i, int i2, long j3, boolean z, Format format) throws ExoPlaybackException;

    /* renamed from: a */
    public boolean mo6042a(MediaCodecInfo aVar) {
        return true;
    }

    /* renamed from: b */
    public final List<MediaCodecInfo> m19155b(boolean z) throws MediaCodecUtil.DecoderQueryException {
        List<MediaCodecInfo> a = mo8580a(this.f3393k, this.f3403u, z);
        if (a.isEmpty() && z) {
            a = mo8580a(this.f3393k, this.f3403u, false);
            if (!a.isEmpty()) {
                C4646o.m6182d("MediaCodecRenderer", "Drm session requires secure decoder for " + this.f3403u.f3250h + ", but no secure decoder available. Trying to proceed with " + a + InstructionFileId.DOT);
            }
        }
        return a;
    }

    /* renamed from: c */
    public final ByteBuffer m19154c(int i) {
        if (C4643i0.f16423a >= 21) {
            return this.f3408z.getOutputBuffer(i);
        }
        return this.f3377R[i];
    }

    /* renamed from: c */
    public abstract void mo6030c(long j);

    /* renamed from: d */
    public final boolean m19151d(long j) {
        int size = this.f3401s.size();
        for (int i = 0; i < size; i++) {
            if (this.f3401s.get(i).longValue() == j) {
                this.f3401s.remove(i);
                return true;
            }
        }
        return false;
    }

    @Nullable
    /* renamed from: e */
    public final Format m19149e(long j) {
        Format c = this.f3400r.m6331c(j);
        if (c != null) {
            this.f3405w = c;
        }
        return c;
    }

    @Override // p067e.p170j.p171a.p172a.Renderer
    public boolean isReady() {
        return this.f3403u != null && !this.f3390e0 && (m8808p() || m19176A() || (this.f3378S != -9223372036854775807L && SystemClock.elapsedRealtime() < this.f3378S));
    }

    @Override // p067e.p170j.p171a.p172a.BaseRenderer, p067e.p170j.p171a.p172a.RendererCapabilities
    /* renamed from: l */
    public final int mo8812l() {
        return 8;
    }

    @Override // p067e.p170j.p171a.p172a.BaseRenderer
    /* renamed from: q */
    public void mo5973q() {
        this.f3403u = null;
        this.f3363D = null;
        try {
            mo6065G();
            try {
                if (this.f3406x != null) {
                    this.f3394l.mo8457a(this.f3406x);
                }
                try {
                    if (!(this.f3407y == null || this.f3407y == this.f3406x)) {
                        this.f3394l.mo8457a(this.f3407y);
                    }
                } finally {
                }
            } catch (Throwable th) {
                try {
                    if (!(this.f3407y == null || this.f3407y == this.f3406x)) {
                        this.f3394l.mo8457a(this.f3407y);
                    }
                    throw th;
                } finally {
                }
            }
        } catch (Throwable th2) {
            try {
                if (this.f3406x != null) {
                    this.f3394l.mo8457a(this.f3406x);
                }
                try {
                    if (!(this.f3407y == null || this.f3407y == this.f3406x)) {
                        this.f3394l.mo8457a(this.f3407y);
                    }
                    throw th2;
                } finally {
                }
            } catch (Throwable th3) {
                try {
                    if (!(this.f3407y == null || this.f3407y == this.f3406x)) {
                        this.f3394l.mo8457a(this.f3407y);
                    }
                    throw th3;
                } finally {
                }
            }
        }
    }

    @Override // p067e.p170j.p171a.p172a.BaseRenderer
    /* renamed from: r */
    public void mo6019r() {
    }

    @Override // p067e.p170j.p171a.p172a.BaseRenderer
    /* renamed from: s */
    public void mo6018s() {
    }

    /* renamed from: t */
    public final boolean m19147t() {
        return "Amazon".equals(C4643i0.f16425c) && ("AFTM".equals(C4643i0.f16426d) || "AFTB".equals(C4643i0.f16426d));
    }

    /* renamed from: u */
    public final boolean m19146u() throws ExoPlaybackException {
        int i;
        int i2;
        MediaCodec mediaCodec = this.f3408z;
        if (mediaCodec == null || this.f3385Z == 2 || this.f3388c0) {
            return false;
        }
        if (this.f3379T < 0) {
            this.f3379T = mediaCodec.dequeueInputBuffer(0L);
            int i3 = this.f3379T;
            if (i3 < 0) {
                return false;
            }
            this.f3397o.f13668d = m19160b(i3);
            this.f3397o.mo6962b();
        }
        if (this.f3385Z == 1) {
            if (!this.f3375P) {
                this.f3387b0 = true;
                this.f3408z.queueInputBuffer(this.f3379T, 0, 0, 0L, 4);
                m19169J();
            }
            this.f3385Z = 2;
            return false;
        } else if (this.f3373N) {
            this.f3373N = false;
            this.f3397o.f13668d.put(f3359h0);
            this.f3408z.queueInputBuffer(this.f3379T, 0, f3359h0.length, 0L, 0);
            m19169J();
            this.f3386a0 = true;
            return true;
        } else {
            if (this.f3390e0) {
                i2 = -4;
                i = 0;
            } else {
                if (this.f3384Y == 1) {
                    for (int i4 = 0; i4 < this.f3403u.f3252j.size(); i4++) {
                        this.f3397o.f13668d.put(this.f3403u.f3252j.get(i4));
                    }
                    this.f3384Y = 2;
                }
                i = this.f3397o.f13668d.position();
                i2 = m8822a(this.f3399q, this.f3397o, false);
            }
            if (i2 == -3) {
                return false;
            }
            if (i2 == -5) {
                if (this.f3384Y == 2) {
                    this.f3397o.mo6962b();
                    this.f3384Y = 1;
                }
                mo6032b(this.f3399q.f14817a);
                return true;
            } else if (this.f3397o.m8521d()) {
                if (this.f3384Y == 2) {
                    this.f3397o.mo6962b();
                    this.f3384Y = 1;
                }
                this.f3388c0 = true;
                if (!this.f3386a0) {
                    m19174C();
                    return false;
                }
                try {
                    if (!this.f3375P) {
                        this.f3387b0 = true;
                        this.f3408z.queueInputBuffer(this.f3379T, 0, 0, 0L, 4);
                        m19169J();
                    }
                    return false;
                } catch (MediaCodec.CryptoException e) {
                    throw ExoPlaybackException.createForRenderer(e, m8810n());
                }
            } else if (!this.f3391f0 || this.f3397o.m8519e()) {
                this.f3391f0 = false;
                boolean g = this.f3397o.m8508g();
                this.f3390e0 = m19152c(g);
                if (this.f3390e0) {
                    return false;
                }
                if (this.f3368I && !g) {
                    NalUnitUtil.m6159a(this.f3397o.f13668d);
                    if (this.f3397o.f13668d.position() == 0) {
                        return true;
                    }
                    this.f3368I = false;
                }
                try {
                    long j = this.f3397o.f13669e;
                    if (this.f3397o.m8523c()) {
                        this.f3401s.add(Long.valueOf(j));
                    }
                    if (this.f3404v != null) {
                        this.f3400r.m6336a(j, (long) this.f3404v);
                        this.f3404v = null;
                    }
                    this.f3397o.m8510f();
                    mo6043a(this.f3397o);
                    if (g) {
                        this.f3408z.queueSecureInputBuffer(this.f3379T, 0, m19164a(this.f3397o, i), j, 0);
                    } else {
                        this.f3408z.queueInputBuffer(this.f3379T, 0, this.f3397o.f13668d.limit(), j, 0);
                    }
                    m19169J();
                    this.f3386a0 = true;
                    this.f3384Y = 0;
                    this.f3392g0.f13660c++;
                    return true;
                } catch (MediaCodec.CryptoException e2) {
                    throw ExoPlaybackException.createForRenderer(e2, m8810n());
                }
            } else {
                this.f3397o.mo6962b();
                if (this.f3384Y == 2) {
                    this.f3384Y = 1;
                }
                return true;
            }
        }
    }

    /* renamed from: v */
    public void mo6017v() throws ExoPlaybackException {
        this.f3378S = -9223372036854775807L;
        m19169J();
        m19168K();
        this.f3391f0 = true;
        this.f3390e0 = false;
        this.f3382W = false;
        this.f3401s.clear();
        this.f3373N = false;
        this.f3374O = false;
        if (this.f3369J || (this.f3370K && this.f3387b0)) {
            mo6065G();
            m19175B();
        } else if (this.f3385Z != 0) {
            mo6065G();
            m19175B();
        } else {
            this.f3408z.flush();
            this.f3386a0 = false;
        }
        if (this.f3383X && this.f3403u != null) {
            this.f3384Y = 1;
        }
    }

    /* renamed from: w */
    public final MediaCodec m19145w() {
        return this.f3408z;
    }

    @Nullable
    /* renamed from: x */
    public final MediaCodecInfo m19144x() {
        return this.f3365F;
    }

    /* renamed from: y */
    public boolean mo6016y() {
        return false;
    }

    /* renamed from: z */
    public long m19143z() {
        return 0L;
    }

    /* loaded from: classes.dex */
    public static class DecoderInitializationException extends Exception {
        public static final int CUSTOM_ERROR_CODE_BASE = -50000;
        public static final int DECODER_QUERY_ERROR = -49998;
        public static final int NO_SUITABLE_DECODER_ERROR = -49999;
        public final String decoderName;
        public final String diagnosticInfo;
        @Nullable
        public final DecoderInitializationException fallbackDecoderInitializationException;
        public final String mimeType;
        public final boolean secureDecoderRequired;

        public DecoderInitializationException(Format format, Throwable th, boolean z, int i) {
            this("Decoder init failed: [" + i + "], " + format, th, format.f3250h, z, null, buildCustomDiagnosticInfo(i), null);
        }

        public static String buildCustomDiagnosticInfo(int i) {
            String str = i < 0 ? "neg_" : "";
            return "com.google.android.exoplayer.MediaCodecTrackRenderer_" + str + Math.abs(i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        @CheckResult
        public DecoderInitializationException copyWithFallbackException(DecoderInitializationException decoderInitializationException) {
            return new DecoderInitializationException(getMessage(), getCause(), this.mimeType, this.secureDecoderRequired, this.decoderName, this.diagnosticInfo, decoderInitializationException);
        }

        @TargetApi(21)
        public static String getDiagnosticInfoV21(Throwable th) {
            if (th instanceof MediaCodec.CodecException) {
                return ((MediaCodec.CodecException) th).getDiagnosticInfo();
            }
            return null;
        }

        public DecoderInitializationException(Format format, Throwable th, boolean z, String str) {
            this("Decoder init failed: " + str + ", " + format, th, format.f3250h, z, str, C4643i0.f16423a >= 21 ? getDiagnosticInfoV21(th) : null, null);
        }

        public DecoderInitializationException(String str, Throwable th, String str2, boolean z, @Nullable String str3, @Nullable String str4, @Nullable DecoderInitializationException decoderInitializationException) {
            super(str, th);
            this.mimeType = str2;
            this.secureDecoderRequired = z;
            this.decoderName = str3;
            this.diagnosticInfo = str4;
            this.fallbackDecoderInitializationException = decoderInitializationException;
        }
    }

    /* renamed from: e */
    public static boolean m19148e(String str) {
        return C4643i0.f16426d.startsWith("SM-T230") && "OMX.MARVELL.VIDEO.HW.CODA7542DECODER".equals(str);
    }

    /* renamed from: a */
    public List<MediaCodecInfo> mo8580a(MediaCodecSelector bVar, Format format, boolean z) throws MediaCodecUtil.DecoderQueryException {
        return bVar.mo7765a(format.f3250h, z);
    }

    /* renamed from: d */
    public static boolean m19150d(String str) {
        int i = C4643i0.f16423a;
        return i < 18 || (i == 18 && ("OMX.SEC.avc.dec".equals(str) || "OMX.SEC.avc.dec.secure".equals(str))) || (C4643i0.f16423a == 19 && C4643i0.f16426d.startsWith("SM-G800") && ("OMX.Exynos.avc.dec".equals(str) || "OMX.Exynos.avc.dec.secure".equals(str)));
    }

    @Override // p067e.p170j.p171a.p172a.BaseRenderer
    /* renamed from: a */
    public void mo6035a(boolean z) throws ExoPlaybackException {
        this.f3392g0 = new DecoderCounters();
    }

    /* renamed from: c */
    public final boolean m19152c(boolean z) throws ExoPlaybackException {
        if (this.f3406x == null || (!z && this.f3395m)) {
            return false;
        }
        int state = this.f3406x.getState();
        if (state != 1) {
            return state != 4;
        }
        throw ExoPlaybackException.createForRenderer(this.f3406x.mo8454c(), m8810n());
    }

    @Override // p067e.p170j.p171a.p172a.BaseRenderer
    /* renamed from: a */
    public void mo5977a(long j, boolean z) throws ExoPlaybackException {
        this.f3388c0 = false;
        this.f3389d0 = false;
        if (this.f3408z != null) {
            mo6017v();
        }
        this.f3400r.m6339a();
    }

    /* renamed from: c */
    public static boolean m19153c(String str) {
        return C4643i0.f16423a == 21 && "OMX.google.aac.decoder".equals(str);
    }

    /* renamed from: b */
    public final ByteBuffer m19160b(int i) {
        if (C4643i0.f16423a >= 21) {
            return this.f3408z.getInputBuffer(i);
        }
        return this.f3376Q[i];
    }

    @Override // p067e.p170j.p171a.p172a.BaseRenderer, p067e.p170j.p171a.p172a.Renderer
    /* renamed from: a */
    public final void mo8827a(float f) throws ExoPlaybackException {
        this.f3360A = f;
        m19167L();
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x0084, code lost:
        if (r6.f3256n == r0.f3256n) goto L_0x0086;
     */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0097  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void mo6032b(com.google.android.exoplayer2.Format r6) throws com.google.android.exoplayer2.ExoPlaybackException {
        /*
            r5 = this;
            com.google.android.exoplayer2.Format r0 = r5.f3403u
            r5.f3403u = r6
            r5.f3404v = r6
            com.google.android.exoplayer2.Format r6 = r5.f3403u
            com.google.android.exoplayer2.drm.DrmInitData r6 = r6.f3253k
            r1 = 0
            if (r0 != 0) goto L_0x000f
            r2 = r1
            goto L_0x0011
        L_0x000f:
            com.google.android.exoplayer2.drm.DrmInitData r2 = r0.f3253k
        L_0x0011:
            boolean r6 = p067e.p170j.p171a.p172a.p219w0.C4643i0.m6264a(r6, r2)
            r2 = 1
            r6 = r6 ^ r2
            if (r6 == 0) goto L_0x004f
            com.google.android.exoplayer2.Format r6 = r5.f3403u
            com.google.android.exoplayer2.drm.DrmInitData r6 = r6.f3253k
            if (r6 == 0) goto L_0x004d
            e.j.a.a.k0.j<e.j.a.a.k0.n> r6 = r5.f3394l
            if (r6 == 0) goto L_0x003d
            android.os.Looper r1 = android.os.Looper.myLooper()
            com.google.android.exoplayer2.Format r3 = r5.f3403u
            com.google.android.exoplayer2.drm.DrmInitData r3 = r3.f3253k
            com.google.android.exoplayer2.drm.DrmSession r6 = r6.mo8459a(r1, r3)
            r5.f3407y = r6
            com.google.android.exoplayer2.drm.DrmSession<e.j.a.a.k0.n> r6 = r5.f3407y
            com.google.android.exoplayer2.drm.DrmSession<e.j.a.a.k0.n> r1 = r5.f3406x
            if (r6 != r1) goto L_0x004f
            e.j.a.a.k0.j<e.j.a.a.k0.n> r1 = r5.f3394l
            r1.mo8457a(r6)
            goto L_0x004f
        L_0x003d:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "Media requires a DrmSessionManager"
            r6.<init>(r0)
            int r0 = r5.m8810n()
            com.google.android.exoplayer2.ExoPlaybackException r6 = com.google.android.exoplayer2.ExoPlaybackException.createForRenderer(r6, r0)
            throw r6
        L_0x004d:
            r5.f3407y = r1
        L_0x004f:
            com.google.android.exoplayer2.drm.DrmSession<e.j.a.a.k0.n> r6 = r5.f3407y
            com.google.android.exoplayer2.drm.DrmSession<e.j.a.a.k0.n> r1 = r5.f3406x
            r3 = 0
            if (r6 != r1) goto L_0x0090
            android.media.MediaCodec r6 = r5.f3408z
            if (r6 == 0) goto L_0x0090
            e.j.a.a.n0.a r1 = r5.f3365F
            com.google.android.exoplayer2.Format r4 = r5.f3403u
            int r6 = r5.mo6047a(r6, r1, r0, r4)
            if (r6 == 0) goto L_0x0090
            if (r6 == r2) goto L_0x0091
            r1 = 3
            if (r6 != r1) goto L_0x008a
            boolean r6 = r5.f3367H
            if (r6 != 0) goto L_0x0090
            r5.f3383X = r2
            r5.f3384Y = r2
            int r6 = r5.f3366G
            r1 = 2
            if (r6 == r1) goto L_0x0086
            if (r6 != r2) goto L_0x0087
            com.google.android.exoplayer2.Format r6 = r5.f3403u
            int r1 = r6.f3255m
            int r4 = r0.f3255m
            if (r1 != r4) goto L_0x0087
            int r6 = r6.f3256n
            int r0 = r0.f3256n
            if (r6 != r0) goto L_0x0087
        L_0x0086:
            r3 = 1
        L_0x0087:
            r5.f3373N = r3
            goto L_0x0091
        L_0x008a:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            r6.<init>()
            throw r6
        L_0x0090:
            r2 = 0
        L_0x0091:
            if (r2 != 0) goto L_0x0097
            r5.m19171F()
            goto L_0x009a
        L_0x0097:
            r5.m19167L()
        L_0x009a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.mediacodec.MediaCodecRenderer.mo6032b(com.google.android.exoplayer2.Format):void");
    }

    @Override // p067e.p170j.p171a.p172a.Renderer
    /* renamed from: a */
    public void mo5978a(long j, long j2) throws ExoPlaybackException {
        if (this.f3389d0) {
            mo8590H();
            return;
        }
        if (this.f3403u == null) {
            this.f3398p.mo6962b();
            int a = m8822a(this.f3399q, this.f3398p, true);
            if (a == -5) {
                mo6032b(this.f3399q.f14817a);
            } else if (a == -4) {
                Assertions.m6341b(this.f3398p.m8521d());
                this.f3388c0 = true;
                m19174C();
                return;
            } else {
                return;
            }
        }
        m19175B();
        if (this.f3408z != null) {
            TraceUtil.m6311a("drainAndFeed");
            do {
            } while (m19159b(j, j2));
            do {
            } while (m19146u());
            TraceUtil.m6312a();
        } else {
            this.f3392g0.f13661d += m8820b(j);
            this.f3398p.mo6962b();
            int a2 = m8822a(this.f3399q, this.f3398p, false);
            if (a2 == -5) {
                mo6032b(this.f3399q.f14817a);
            } else if (a2 == -4) {
                Assertions.m6341b(this.f3398p.m8521d());
                this.f3388c0 = true;
                m19174C();
            }
        }
        this.f3392g0.m8511a();
    }

    /* renamed from: b */
    public final boolean m19159b(long j, long j2) throws ExoPlaybackException {
        boolean z;
        int i;
        if (!m19176A()) {
            if (!this.f3371L || !this.f3387b0) {
                i = this.f3408z.dequeueOutputBuffer(this.f3402t, m19143z());
            } else {
                try {
                    i = this.f3408z.dequeueOutputBuffer(this.f3402t, m19143z());
                } catch (IllegalStateException unused) {
                    m19174C();
                    if (this.f3389d0) {
                        mo6065G();
                    }
                    return false;
                }
            }
            if (i < 0) {
                if (i == -2) {
                    m19172E();
                    return true;
                } else if (i == -3) {
                    m19173D();
                    return true;
                } else {
                    if (this.f3375P && (this.f3388c0 || this.f3385Z == 2)) {
                        m19174C();
                    }
                    return false;
                }
            } else if (this.f3374O) {
                this.f3374O = false;
                this.f3408z.releaseOutputBuffer(i, false);
                return true;
            } else {
                MediaCodec.BufferInfo bufferInfo = this.f3402t;
                if (bufferInfo.size != 0 || (bufferInfo.flags & 4) == 0) {
                    this.f3380U = i;
                    this.f3381V = m19154c(i);
                    ByteBuffer byteBuffer = this.f3381V;
                    if (byteBuffer != null) {
                        byteBuffer.position(this.f3402t.offset);
                        ByteBuffer byteBuffer2 = this.f3381V;
                        MediaCodec.BufferInfo bufferInfo2 = this.f3402t;
                        byteBuffer2.limit(bufferInfo2.offset + bufferInfo2.size);
                    }
                    this.f3382W = m19151d(this.f3402t.presentationTimeUs);
                    m19149e(this.f3402t.presentationTimeUs);
                } else {
                    m19174C();
                    return false;
                }
            }
        }
        if (!this.f3371L || !this.f3387b0) {
            MediaCodec mediaCodec = this.f3408z;
            ByteBuffer byteBuffer3 = this.f3381V;
            int i2 = this.f3380U;
            MediaCodec.BufferInfo bufferInfo3 = this.f3402t;
            z = mo6054a(j, j2, mediaCodec, byteBuffer3, i2, bufferInfo3.flags, bufferInfo3.presentationTimeUs, this.f3382W, this.f3405w);
        } else {
            try {
                z = mo6054a(j, j2, this.f3408z, this.f3381V, this.f3380U, this.f3402t.flags, this.f3402t.presentationTimeUs, this.f3382W, this.f3405w);
            } catch (IllegalStateException unused2) {
                m19174C();
                if (this.f3389d0) {
                    mo6065G();
                }
                return false;
            }
        }
        if (z) {
            mo6030c(this.f3402t.presentationTimeUs);
            boolean z2 = (this.f3402t.flags & 4) != 0;
            m19168K();
            if (!z2) {
                return true;
            }
            m19174C();
        }
        return false;
    }

    /* renamed from: a */
    public final boolean m19165a(MediaCrypto mediaCrypto, boolean z) throws DecoderInitializationException {
        if (this.f3363D == null) {
            try {
                this.f3363D = new ArrayDeque<>(m19155b(z));
                this.f3364E = null;
            } catch (MediaCodecUtil.DecoderQueryException e) {
                throw new DecoderInitializationException(this.f3403u, e, z, (int) DecoderInitializationException.DECODER_QUERY_ERROR);
            }
        }
        if (!this.f3363D.isEmpty()) {
            do {
                MediaCodecInfo peekFirst = this.f3363D.peekFirst();
                if (!mo6042a(peekFirst)) {
                    return false;
                }
                try {
                    m19163a(peekFirst, mediaCrypto);
                    return true;
                } catch (Exception e2) {
                    C4646o.m6184b("MediaCodecRenderer", "Failed to initialize decoder: " + peekFirst, e2);
                    this.f3363D.removeFirst();
                    DecoderInitializationException decoderInitializationException = new DecoderInitializationException(this.f3403u, e2, z, peekFirst.f14808a);
                    DecoderInitializationException decoderInitializationException2 = this.f3364E;
                    if (decoderInitializationException2 == null) {
                        this.f3364E = decoderInitializationException;
                    } else {
                        this.f3364E = decoderInitializationException2.copyWithFallbackException(decoderInitializationException);
                    }
                    if (this.f3363D.isEmpty()) {
                        throw this.f3364E;
                    }
                }
            } while (this.f3363D.isEmpty());
            throw this.f3364E;
        }
        throw new DecoderInitializationException(this.f3403u, (Throwable) null, z, (int) DecoderInitializationException.NO_SUITABLE_DECODER_ERROR);
    }

    /* renamed from: a */
    public final void m19163a(MediaCodecInfo aVar, MediaCrypto mediaCrypto) throws Exception {
        String str = aVar.f14808a;
        m19167L();
        boolean z = this.f3361B > this.f3396n;
        MediaCodec mediaCodec = null;
        try {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            TraceUtil.m6311a("createCodec:" + str);
            mediaCodec = MediaCodec.createByCodecName(str);
            TraceUtil.m6312a();
            TraceUtil.m6311a("configureCodec");
            mo6041a(aVar, mediaCodec, this.f3403u, mediaCrypto, z ? this.f3361B : -1.0f);
            this.f3362C = z;
            TraceUtil.m6312a();
            TraceUtil.m6311a("startCodec");
            mediaCodec.start();
            TraceUtil.m6312a();
            long elapsedRealtime2 = SystemClock.elapsedRealtime();
            m19166a(mediaCodec);
            this.f3408z = mediaCodec;
            this.f3365F = aVar;
            mo6036a(str, elapsedRealtime2, elapsedRealtime2 - elapsedRealtime);
        } catch (Exception e) {
            if (mediaCodec != null) {
                m19170I();
                mediaCodec.release();
            }
            throw e;
        }
    }

    /* renamed from: b */
    public static boolean m19158b(MediaCodecInfo aVar) {
        String str = aVar.f14808a;
        return (C4643i0.f16423a <= 17 && ("OMX.rk.video_decoder.avc".equals(str) || "OMX.allwinner.video.decoder.avc".equals(str))) || ("Amazon".equals(C4643i0.f16425c) && "AFTS".equals(C4643i0.f16426d) && aVar.f14813f);
    }

    /* renamed from: b */
    public static boolean m19157b(String str) {
        return (C4643i0.f16423a <= 23 && "OMX.google.vorbis.decoder".equals(str)) || (C4643i0.f16423a <= 19 && (("hb2000".equals(C4643i0.f16424b) || "stvm8".equals(C4643i0.f16424b)) && ("OMX.amlogic.avc.decoder.awesome".equals(str) || "OMX.amlogic.avc.decoder.awesome.secure".equals(str))));
    }

    /* renamed from: a */
    public final void m19166a(MediaCodec mediaCodec) {
        if (C4643i0.f16423a < 21) {
            this.f3376Q = mediaCodec.getInputBuffers();
            this.f3377R = mediaCodec.getOutputBuffers();
        }
    }

    @Override // p067e.p170j.p171a.p172a.Renderer
    /* renamed from: a */
    public boolean mo5979a() {
        return this.f3389d0;
    }

    /* renamed from: a */
    public static MediaCodec.CryptoInfo m19164a(DecoderInputBuffer eVar, int i) {
        MediaCodec.CryptoInfo a = eVar.f13667c.m8517a();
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
    public static boolean m19156b(String str, Format format) {
        return C4643i0.f16423a <= 18 && format.f3263u == 1 && "OMX.MTK.AUDIO.DECODER.MP3".equals(str);
    }

    /* renamed from: a */
    public final int m19162a(String str) {
        if (C4643i0.f16423a <= 25 && "OMX.Exynos.avc.dec.secure".equals(str) && (C4643i0.f16426d.startsWith("SM-T585") || C4643i0.f16426d.startsWith("SM-A510") || C4643i0.f16426d.startsWith("SM-A520") || C4643i0.f16426d.startsWith("SM-J700"))) {
            return 2;
        }
        if (C4643i0.f16423a >= 24) {
            return 0;
        }
        if ("OMX.Nvidia.h264.decode".equals(str) || "OMX.Nvidia.h264.decode.secure".equals(str)) {
            return ("flounder".equals(C4643i0.f16424b) || "flounder_lte".equals(C4643i0.f16424b) || "grouper".equals(C4643i0.f16424b) || "tilapia".equals(C4643i0.f16424b)) ? 1 : 0;
        }
        return 0;
    }

    /* renamed from: a */
    public static boolean m19161a(String str, Format format) {
        return C4643i0.f16423a < 21 && format.f3252j.isEmpty() && "OMX.MTK.VIDEO.DECODER.AVC".equals(str);
    }
}
