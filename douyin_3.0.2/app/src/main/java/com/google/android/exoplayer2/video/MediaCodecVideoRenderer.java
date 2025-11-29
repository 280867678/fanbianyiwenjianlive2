package com.google.android.exoplayer2.video;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Point;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Handler;
import android.os.SystemClock;
import android.util.Log;
import android.view.Surface;
import androidx.annotation.CallSuper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.work.WorkRequest;
import com.google.android.exoplayer2.C2061C;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.drm.DrmSessionManager;
import com.google.android.exoplayer2.drm.FrameworkMediaCrypto;
import com.google.android.exoplayer2.mediacodec.MediaCodecInfo;
import com.google.android.exoplayer2.mediacodec.MediaCodecRenderer;
import com.google.android.exoplayer2.mediacodec.MediaCodecSelector;
import com.google.android.exoplayer2.mediacodec.MediaCodecUtil;
import com.google.android.exoplayer2.mediacodec.MediaFormatUtil;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.C2493ab;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.TraceUtil;
import com.google.android.exoplayer2.video.VideoRendererEventListener;
import com.lzy.okgo.model.Progress;
import java.nio.ByteBuffer;
import tv.danmaku.ijk.media.player.p332a.IMediaFormat;

@TargetApi(16)
/* renamed from: com.google.android.exoplayer2.video.c */
/* loaded from: classes.dex */
public class MediaCodecVideoRenderer extends MediaCodecRenderer {

    /* renamed from: A */
    private static boolean f18544A = false;

    /* renamed from: s */
    private static final String f18545s = "MediaCodecVideoRenderer";

    /* renamed from: t */
    private static final String f18546t = "crop-left";

    /* renamed from: u */
    private static final String f18547u = "crop-right";

    /* renamed from: v */
    private static final String f18548v = "crop-bottom";

    /* renamed from: w */
    private static final String f18549w = "crop-top";

    /* renamed from: x */
    private static final int[] f18550x = {1920, 1600, 1440, 1280, 960, 854, 640, 540, 480};

    /* renamed from: y */
    private static final int f18551y = 10;

    /* renamed from: z */
    private static boolean f18552z;

    /* renamed from: B */
    private final Context f18553B;

    /* renamed from: C */
    private final VideoFrameReleaseTimeHelper f18554C;

    /* renamed from: D */
    private final VideoRendererEventListener.C2511a f18555D;

    /* renamed from: E */
    private final long f18556E;

    /* renamed from: F */
    private final int f18557F;

    /* renamed from: G */
    private final boolean f18558G;

    /* renamed from: H */
    private final long[] f18559H;

    /* renamed from: I */
    private final long[] f18560I;

    /* renamed from: J */
    private C2507a f18561J;

    /* renamed from: K */
    private boolean f18562K;

    /* renamed from: L */
    private Surface f18563L;

    /* renamed from: M */
    private Surface f18564M;

    /* renamed from: N */
    private int f18565N;

    /* renamed from: O */
    private boolean f18566O;

    /* renamed from: P */
    private long f18567P;

    /* renamed from: Q */
    private long f18568Q;

    /* renamed from: R */
    private long f18569R;

    /* renamed from: S */
    private int f18570S;

    /* renamed from: T */
    private int f18571T;

    /* renamed from: U */
    private int f18572U;

    /* renamed from: V */
    private long f18573V;

    /* renamed from: W */
    private int f18574W;

    /* renamed from: X */
    private float f18575X;

    /* renamed from: Y */
    private int f18576Y;

    /* renamed from: Z */
    private int f18577Z;

    /* renamed from: aa */
    private int f18578aa;

    /* renamed from: ab */
    private float f18579ab;

    /* renamed from: ac */
    private int f18580ac;

    /* renamed from: ad */
    private int f18581ad;

    /* renamed from: ae */
    private int f18582ae;

    /* renamed from: af */
    private float f18583af;

    /* renamed from: ag */
    private boolean f18584ag;

    /* renamed from: ah */
    private int f18585ah;

    /* renamed from: ai */
    private long f18586ai;

    /* renamed from: aj */
    private long f18587aj;

    /* renamed from: ak */
    private int f18588ak;

    /* renamed from: r */
    C2508b f18589r;

    /* renamed from: d */
    private static boolean m20053d(long j) {
        return j < -30000;
    }

    /* renamed from: e */
    private static boolean m20051e(long j) {
        return j < -500000;
    }

    public MediaCodecVideoRenderer(Context context, MediaCodecSelector bVar) {
        this(context, bVar, 0L);
    }

    public MediaCodecVideoRenderer(Context context, MediaCodecSelector bVar, long j) {
        this(context, bVar, j, null, null, -1);
    }

    public MediaCodecVideoRenderer(Context context, MediaCodecSelector bVar, long j, @Nullable Handler handler, @Nullable VideoRendererEventListener fVar, int i) {
        this(context, bVar, j, null, false, handler, fVar, i);
    }

    public MediaCodecVideoRenderer(Context context, MediaCodecSelector bVar, long j, @Nullable DrmSessionManager<FrameworkMediaCrypto> dVar, boolean z, @Nullable Handler handler, @Nullable VideoRendererEventListener fVar, int i) {
        super(2, bVar, dVar, z);
        this.f18556E = j;
        this.f18557F = i;
        this.f18553B = context.getApplicationContext();
        this.f18554C = new VideoFrameReleaseTimeHelper(this.f18553B);
        this.f18555D = new VideoRendererEventListener.C2511a(handler, fVar);
        this.f18558G = m20086J();
        this.f18559H = new long[10];
        this.f18560I = new long[10];
        this.f18587aj = C2061C.f13111b;
        this.f18586ai = C2061C.f13111b;
        this.f18568Q = C2061C.f13111b;
        this.f18576Y = -1;
        this.f18577Z = -1;
        this.f18579ab = -1.0f;
        this.f18575X = -1.0f;
        this.f18565N = 1;
        m20090F();
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /* renamed from: a */
    protected int mo20069a(MediaCodecSelector bVar, DrmSessionManager<FrameworkMediaCrypto> dVar, Format format) throws MediaCodecUtil.DecoderQueryException {
        boolean z;
        String str = format.f13187h;
        int i = 0;
        if (!MimeTypes.m20246b(str)) {
            return 0;
        }
        DrmInitData drmInitData = format.f13190k;
        if (drmInitData != null) {
            z = false;
            for (int i2 = 0; i2 < drmInitData.f13735b; i2++) {
                z |= drmInitData.m23367a(i2).f13741d;
            }
        } else {
            z = false;
        }
        MediaCodecInfo a = bVar.mo22549a(str, z);
        if (a == null) {
            return (!z || bVar.mo22549a(str, false) == null) ? 1 : 2;
        }
        if (!m23763a(dVar, drmInitData)) {
            return 2;
        }
        boolean b = a.m22558b(format.f13184e);
        if (b && format.f13192m > 0 && format.f13193n > 0) {
            if (C2493ab.f18334a >= 21) {
                b = a.m22568a(format.f13192m, format.f13193n, format.f13194o);
            } else {
                b = format.f13192m * format.f13193n <= MediaCodecUtil.m22581b();
                if (!b) {
                    Log.d(f18545s, "FalseCheck [legacyFrameSize, " + format.f13192m + "x" + format.f13193n + "] [" + C2493ab.f18338e + "]");
                }
            }
        }
        int i3 = a.f15389f ? 16 : 8;
        if (a.f15390g) {
            i = 32;
        }
        return (b ? 4 : 3) | i3 | i;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.BaseRenderer
    /* renamed from: a */
    public void mo20066a(boolean z) throws ExoPlaybackException {
        super.mo20066a(z);
        this.f18585ah = m23759r().f18670b;
        this.f18584ag = this.f18585ah != 0;
        this.f18555D.m20022a(this.f15362q);
        this.f18554C.m20044a();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.BaseRenderer
    /* renamed from: a */
    public void mo20064a(Format[] formatArr, long j) throws ExoPlaybackException {
        if (this.f18587aj == C2061C.f13111b) {
            this.f18587aj = j;
        } else {
            int i = this.f18588ak;
            if (i == this.f18559H.length) {
                Log.w(f18545s, "Too many stream changes, so dropping offset: " + this.f18559H[this.f18588ak - 1]);
            } else {
                this.f18588ak = i + 1;
            }
            long[] jArr = this.f18559H;
            int i2 = this.f18588ak;
            jArr[i2 - 1] = j;
            this.f18560I[i2 - 1] = this.f18586ai;
        }
        super.mo20064a(formatArr, j);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.BaseRenderer
    /* renamed from: a */
    public void mo20084a(long j, boolean z) throws ExoPlaybackException {
        super.mo20084a(j, z);
        m20092D();
        this.f18567P = C2061C.f13111b;
        this.f18571T = 0;
        this.f18586ai = C2061C.f13111b;
        int i = this.f18588ak;
        if (i != 0) {
            this.f18587aj = this.f18559H[i - 1];
            this.f18588ak = 0;
        }
        if (z) {
            m20093C();
        } else {
            this.f18568Q = C2061C.f13111b;
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.Renderer
    /* renamed from: n */
    public boolean mo20048n() {
        Surface surface;
        if (super.mo20048n() && (this.f18566O || (((surface = this.f18564M) != null && this.f18563L == surface) || m22593x() == null || this.f18584ag))) {
            this.f18568Q = C2061C.f13111b;
            return true;
        } else if (this.f18568Q == C2061C.f13111b) {
            return false;
        } else {
            if (SystemClock.elapsedRealtime() < this.f18568Q) {
                return true;
            }
            this.f18568Q = C2061C.f13111b;
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.BaseRenderer
    /* renamed from: f_ */
    public void mo20050f_() {
        super.mo20050f_();
        this.f18570S = 0;
        this.f18569R = SystemClock.elapsedRealtime();
        this.f18573V = SystemClock.elapsedRealtime() * 1000;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.BaseRenderer
    /* renamed from: g_ */
    public void mo20049g_() {
        this.f18568Q = C2061C.f13111b;
        m20087I();
        super.mo20049g_();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.BaseRenderer
    /* renamed from: p */
    public void mo20047p() {
        this.f18576Y = -1;
        this.f18577Z = -1;
        this.f18579ab = -1.0f;
        this.f18575X = -1.0f;
        this.f18587aj = C2061C.f13111b;
        this.f18586ai = C2061C.f13111b;
        this.f18588ak = 0;
        m20090F();
        m20092D();
        this.f18554C.m20039b();
        this.f18589r = null;
        this.f18584ag = false;
        try {
            super.mo20047p();
        } finally {
            this.f15362q.m23398a();
            this.f18555D.m20019b(this.f15362q);
        }
    }

    @Override // com.google.android.exoplayer2.BaseRenderer, com.google.android.exoplayer2.PlayerMessage.AbstractC2520b
    /* renamed from: a */
    public void mo19998a(int i, Object obj) throws ExoPlaybackException {
        if (i == 1) {
            m20077a((Surface) obj);
        } else if (i == 4) {
            this.f18565N = ((Integer) obj).intValue();
            MediaCodec x = m22593x();
            if (x != null) {
                x.setVideoScalingMode(this.f18565N);
            }
        } else {
            super.mo19998a(i, obj);
        }
    }

    /* renamed from: a */
    private void m20077a(Surface surface) throws ExoPlaybackException {
        if (surface == null) {
            Surface surface2 = this.f18564M;
            if (surface2 != null) {
                surface = surface2;
            } else {
                MediaCodecInfo y = m22592y();
                if (y != null && m20058b(y)) {
                    this.f18564M = DummySurface.m20103a(this.f18553B, y.f15391h);
                    surface = this.f18564M;
                }
            }
        }
        if (this.f18563L != surface) {
            this.f18563L = surface;
            int h_ = mo22259h_();
            if (h_ == 1 || h_ == 2) {
                MediaCodec x = m22593x();
                if (C2493ab.f18334a < 23 || x == null || surface == null || this.f18562K) {
                    mo20045z();
                    m22594w();
                } else {
                    m20080a(x, surface);
                }
            }
            if (surface == null || surface == this.f18564M) {
                m20090F();
                m20092D();
                return;
            }
            m20088H();
            m20092D();
            if (h_ == 2) {
                m20093C();
            }
        } else if (surface != null && surface != this.f18564M) {
            m20088H();
            m20091E();
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /* renamed from: a */
    protected boolean mo20074a(MediaCodecInfo aVar) {
        return this.f18563L != null || m20058b(aVar);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /* renamed from: a */
    protected void mo20073a(MediaCodecInfo aVar, MediaCodec mediaCodec, Format format, MediaCrypto mediaCrypto) throws MediaCodecUtil.DecoderQueryException {
        this.f18561J = m20071a(aVar, format, m23760q());
        MediaFormat a = m20076a(format, this.f18561J, this.f18558G, this.f18585ah);
        if (this.f18563L == null) {
            Assertions.m20400b(m20058b(aVar));
            if (this.f18564M == null) {
                this.f18564M = DummySurface.m20103a(this.f18553B, aVar.f15391h);
            }
            this.f18563L = this.f18564M;
        }
        mediaCodec.configure(a, this.f18563L, mediaCrypto, 0);
        if (C2493ab.f18334a >= 23 && this.f18584ag) {
            this.f18589r = new C2508b(mediaCodec);
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /* renamed from: a */
    protected int mo20079a(MediaCodec mediaCodec, MediaCodecInfo aVar, Format format, Format format2) {
        if (!m20065a(aVar.f15389f, format, format2) || format2.f13192m > this.f18561J.f18590a || format2.f13193n > this.f18561J.f18591b || m20057b(aVar, format2) > this.f18561J.f18592c) {
            return 0;
        }
        return format.m23769b(format2) ? 1 : 3;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    @CallSuper
    /* renamed from: z */
    public void mo20045z() {
        try {
            super.mo20045z();
        } finally {
            this.f18572U = 0;
            Surface surface = this.f18564M;
            if (surface != null) {
                if (this.f18563L == surface) {
                    this.f18563L = null;
                }
                this.f18564M.release();
                this.f18564M = null;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    @CallSuper
    /* renamed from: A */
    public void mo20094A() throws ExoPlaybackException {
        super.mo20094A();
        this.f18572U = 0;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /* renamed from: a */
    protected void mo20067a(String str, long j, long j2) {
        this.f18555D.m20020a(str, j, j2);
        this.f18562K = m20068a(str);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /* renamed from: b */
    public void mo20059b(Format format) throws ExoPlaybackException {
        super.mo20059b(format);
        this.f18555D.m20023a(format);
        this.f18575X = format.f13196q;
        this.f18574W = format.f13195p;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    @CallSuper
    /* renamed from: a */
    protected void mo20075a(DecoderInputBuffer decoderInputBuffer) {
        this.f18572U++;
        this.f18586ai = Math.max(decoderInputBuffer.f13670f, this.f18586ai);
        if (C2493ab.f18334a < 23 && this.f18584ag) {
            m20046u();
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /* renamed from: a */
    protected void mo20081a(MediaCodec mediaCodec, MediaFormat mediaFormat) {
        int i;
        int i2;
        boolean z = mediaFormat.containsKey(f18547u) && mediaFormat.containsKey(f18546t) && mediaFormat.containsKey(f18548v) && mediaFormat.containsKey(f18549w);
        if (z) {
            i = (mediaFormat.getInteger(f18547u) - mediaFormat.getInteger(f18546t)) + 1;
        } else {
            i = mediaFormat.getInteger("width");
        }
        this.f18576Y = i;
        if (z) {
            i2 = (mediaFormat.getInteger(f18548v) - mediaFormat.getInteger(f18549w)) + 1;
        } else {
            i2 = mediaFormat.getInteger("height");
        }
        this.f18577Z = i2;
        this.f18579ab = this.f18575X;
        if (C2493ab.f18334a >= 21) {
            int i3 = this.f18574W;
            if (i3 == 90 || i3 == 270) {
                int i4 = this.f18576Y;
                this.f18576Y = this.f18577Z;
                this.f18577Z = i4;
                this.f18579ab = 1.0f / this.f18579ab;
            }
        } else {
            this.f18578aa = this.f18574W;
        }
        mediaCodec.setVideoScalingMode(this.f18565N);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /* renamed from: a */
    protected boolean mo20085a(long j, long j2, MediaCodec mediaCodec, ByteBuffer byteBuffer, int i, int i2, long j3, boolean z) throws ExoPlaybackException {
        if (this.f18567P == C2061C.f13111b) {
            this.f18567P = j;
        }
        long j4 = j3 - this.f18587aj;
        if (z) {
            m20083a(mediaCodec, i, j4);
            return true;
        }
        long j5 = j3 - j;
        if (this.f18563L != this.f18564M) {
            long elapsedRealtime = SystemClock.elapsedRealtime() * 1000;
            boolean z2 = mo22259h_() == 2;
            if (!this.f18566O || (z2 && m20052d(j5, elapsedRealtime - this.f18573V))) {
                if (C2493ab.f18334a >= 21) {
                    m20060b(mediaCodec, i, j4, System.nanoTime());
                    return true;
                }
                m20054c(mediaCodec, i, j4);
                return true;
            } else if (!z2 || j == this.f18567P) {
                return false;
            } else {
                long nanoTime = System.nanoTime();
                long a = this.f18554C.m20043a(j3, ((j5 - (elapsedRealtime - j2)) * 1000) + nanoTime);
                long j6 = (a - nanoTime) / 1000;
                if (m20055c(j6, j2) && m20082a(mediaCodec, i, j4, j)) {
                    return false;
                }
                if (m20062b(j6, j2)) {
                    m20061b(mediaCodec, i, j4);
                    return true;
                }
                if (C2493ab.f18334a >= 21) {
                    if (j6 < 50000) {
                        m20060b(mediaCodec, i, j4, a);
                        return true;
                    }
                } else if (j6 < 30000) {
                    if (j6 > 11000) {
                        try {
                            Thread.sleep((j6 - WorkRequest.f8541e) / 1000);
                        } catch (InterruptedException unused) {
                            Thread.currentThread().interrupt();
                            return false;
                        }
                    }
                    m20054c(mediaCodec, i, j4);
                    return true;
                }
                return false;
            }
        } else if (!m20053d(j5)) {
            return false;
        } else {
            m20083a(mediaCodec, i, j4);
            return true;
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    @CallSuper
    /* renamed from: c */
    protected void mo20056c(long j) {
        this.f18572U--;
        while (true) {
            int i = this.f18588ak;
            if (i != 0 && j >= this.f18560I[0]) {
                long[] jArr = this.f18559H;
                this.f18587aj = jArr[0];
                this.f18588ak = i - 1;
                System.arraycopy(jArr, 1, jArr, 0, this.f18588ak);
                long[] jArr2 = this.f18560I;
                System.arraycopy(jArr2, 1, jArr2, 0, this.f18588ak);
            } else {
                return;
            }
        }
    }

    /* renamed from: b */
    protected boolean m20062b(long j, long j2) {
        return m20053d(j);
    }

    /* renamed from: c */
    protected boolean m20055c(long j, long j2) {
        return m20051e(j);
    }

    /* renamed from: d */
    protected boolean m20052d(long j, long j2) {
        return m20053d(j) && j2 > 100000;
    }

    /* renamed from: a */
    protected void m20083a(MediaCodec mediaCodec, int i, long j) {
        TraceUtil.m20111a("skipVideoBuffer");
        mediaCodec.releaseOutputBuffer(i, false);
        TraceUtil.m20112a();
        this.f15362q.f13690f++;
    }

    /* renamed from: b */
    protected void m20061b(MediaCodec mediaCodec, int i, long j) {
        TraceUtil.m20111a("dropVideoBuffer");
        mediaCodec.releaseOutputBuffer(i, false);
        TraceUtil.m20112a();
        m20063b(1);
    }

    /* renamed from: a */
    protected boolean m20082a(MediaCodec mediaCodec, int i, long j, long j2) throws ExoPlaybackException {
        int b = m23761b(j2);
        if (b == 0) {
            return false;
        }
        this.f15362q.f13693i++;
        m20063b(this.f18572U + b);
        mo20094A();
        return true;
    }

    /* renamed from: b */
    protected void m20063b(int i) {
        this.f15362q.f13691g += i;
        this.f18570S += i;
        this.f18571T += i;
        this.f15362q.f13692h = Math.max(this.f18571T, this.f15362q.f13692h);
        if (this.f18570S >= this.f18557F) {
            m20087I();
        }
    }

    /* renamed from: c */
    protected void m20054c(MediaCodec mediaCodec, int i, long j) {
        m20089G();
        TraceUtil.m20111a("releaseOutputBuffer");
        mediaCodec.releaseOutputBuffer(i, true);
        TraceUtil.m20112a();
        this.f18573V = SystemClock.elapsedRealtime() * 1000;
        this.f15362q.f13689e++;
        this.f18571T = 0;
        m20046u();
    }

    @TargetApi(21)
    /* renamed from: b */
    protected void m20060b(MediaCodec mediaCodec, int i, long j, long j2) {
        m20089G();
        TraceUtil.m20111a("releaseOutputBuffer");
        mediaCodec.releaseOutputBuffer(i, j2);
        TraceUtil.m20112a();
        this.f18573V = SystemClock.elapsedRealtime() * 1000;
        this.f15362q.f13689e++;
        this.f18571T = 0;
        m20046u();
    }

    /* renamed from: b */
    private boolean m20058b(MediaCodecInfo aVar) {
        return C2493ab.f18334a >= 23 && !this.f18584ag && !m20068a(aVar.f15386c) && (!aVar.f15391h || DummySurface.m20104a(this.f18553B));
    }

    /* renamed from: C */
    private void m20093C() {
        this.f18568Q = this.f18556E > 0 ? SystemClock.elapsedRealtime() + this.f18556E : C2061C.f13111b;
    }

    /* renamed from: D */
    private void m20092D() {
        MediaCodec x;
        this.f18566O = false;
        if (C2493ab.f18334a >= 23 && this.f18584ag && (x = m22593x()) != null) {
            this.f18589r = new C2508b(x);
        }
    }

    /* renamed from: u */
    void m20046u() {
        if (!this.f18566O) {
            this.f18566O = true;
            this.f18555D.m20024a(this.f18563L);
        }
    }

    /* renamed from: E */
    private void m20091E() {
        if (this.f18566O) {
            this.f18555D.m20024a(this.f18563L);
        }
    }

    /* renamed from: F */
    private void m20090F() {
        this.f18580ac = -1;
        this.f18581ad = -1;
        this.f18583af = -1.0f;
        this.f18582ae = -1;
    }

    /* renamed from: G */
    private void m20089G() {
        if (this.f18576Y != -1 || this.f18577Z != -1) {
            if (this.f18580ac != this.f18576Y || this.f18581ad != this.f18577Z || this.f18582ae != this.f18578aa || this.f18583af != this.f18579ab) {
                this.f18555D.m20026a(this.f18576Y, this.f18577Z, this.f18578aa, this.f18579ab);
                this.f18580ac = this.f18576Y;
                this.f18581ad = this.f18577Z;
                this.f18582ae = this.f18578aa;
                this.f18583af = this.f18579ab;
            }
        }
    }

    /* renamed from: H */
    private void m20088H() {
        if (this.f18580ac != -1 || this.f18581ad != -1) {
            this.f18555D.m20026a(this.f18580ac, this.f18581ad, this.f18582ae, this.f18583af);
        }
    }

    /* renamed from: I */
    private void m20087I() {
        if (this.f18570S > 0) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            this.f18555D.m20025a(this.f18570S, elapsedRealtime - this.f18569R);
            this.f18570S = 0;
            this.f18569R = elapsedRealtime;
        }
    }

    @TargetApi(23)
    /* renamed from: a */
    private static void m20080a(MediaCodec mediaCodec, Surface surface) {
        mediaCodec.setOutputSurface(surface);
    }

    @TargetApi(21)
    /* renamed from: a */
    private static void m20078a(MediaFormat mediaFormat, int i) {
        mediaFormat.setFeatureEnabled("tunneled-playback", true);
        mediaFormat.setInteger("audio-session-id", i);
    }

    @SuppressLint({"InlinedApi"})
    /* renamed from: a */
    protected MediaFormat m20076a(Format format, C2507a aVar, boolean z, int i) {
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString(IMediaFormat.f34299a, format.f13187h);
        mediaFormat.setInteger("width", format.f13192m);
        mediaFormat.setInteger("height", format.f13193n);
        MediaFormatUtil.m22543a(mediaFormat, format.f13189j);
        MediaFormatUtil.m22547a(mediaFormat, "frame-rate", format.f13194o);
        MediaFormatUtil.m22546a(mediaFormat, "rotation-degrees", format.f13195p);
        MediaFormatUtil.m22548a(mediaFormat, format.f13199t);
        mediaFormat.setInteger("max-width", aVar.f18590a);
        mediaFormat.setInteger("max-height", aVar.f18591b);
        MediaFormatUtil.m22546a(mediaFormat, "max-input-size", aVar.f18592c);
        if (C2493ab.f18334a >= 23) {
            mediaFormat.setInteger(Progress.PRIORITY, 0);
        }
        if (z) {
            mediaFormat.setInteger("auto-frc", 0);
        }
        if (i != 0) {
            m20078a(mediaFormat, i);
        }
        return mediaFormat;
    }

    /* renamed from: a */
    protected C2507a m20071a(MediaCodecInfo aVar, Format format, Format[] formatArr) throws MediaCodecUtil.DecoderQueryException {
        int i = format.f13192m;
        int i2 = format.f13193n;
        int b = m20057b(aVar, format);
        if (formatArr.length == 1) {
            return new C2507a(i, i2, b);
        }
        int i3 = i2;
        int i4 = b;
        boolean z = false;
        int i5 = i;
        for (Format format2 : formatArr) {
            if (m20065a(aVar.f15389f, format, format2)) {
                z |= format2.f13192m == -1 || format2.f13193n == -1;
                i5 = Math.max(i5, format2.f13192m);
                i3 = Math.max(i3, format2.f13193n);
                i4 = Math.max(i4, m20057b(aVar, format2));
            }
        }
        if (z) {
            Log.w(f18545s, "Resolutions unknown. Codec max resolution: " + i5 + "x" + i3);
            Point a = m20072a(aVar, format);
            if (a != null) {
                i5 = Math.max(i5, a.x);
                i3 = Math.max(i3, a.y);
                i4 = Math.max(i4, m20070a(aVar, format.f13187h, i5, i3));
                Log.w(f18545s, "Codec max resolution adjusted to: " + i5 + "x" + i3);
            }
        }
        return new C2507a(i5, i3, i4);
    }

    /* renamed from: a */
    private static Point m20072a(MediaCodecInfo aVar, Format format) throws MediaCodecUtil.DecoderQueryException {
        int[] iArr;
        boolean z = format.f13193n > format.f13192m;
        int i = z ? format.f13193n : format.f13192m;
        int i2 = z ? format.f13192m : format.f13193n;
        float f = i2 / i;
        for (int i3 : f18550x) {
            int i4 = (int) (i3 * f);
            if (i3 <= i || i4 <= i2) {
                return null;
            }
            if (C2493ab.f18334a >= 21) {
                int i5 = z ? i4 : i3;
                if (!z) {
                    i3 = i4;
                }
                Point a = aVar.m22569a(i5, i3);
                if (aVar.m22568a(a.x, a.y, format.f13194o)) {
                    return a;
                }
            } else {
                int a2 = C2493ab.m20390a(i3, 16) * 16;
                int a3 = C2493ab.m20390a(i4, 16) * 16;
                if (a2 * a3 <= MediaCodecUtil.m22581b()) {
                    int i6 = z ? a3 : a2;
                    if (z) {
                        a3 = a2;
                    }
                    return new Point(i6, a3);
                }
            }
        }
        return null;
    }

    /* renamed from: b */
    private static int m20057b(MediaCodecInfo aVar, Format format) {
        if (format.f13188i == -1) {
            return m20070a(aVar, format.f13187h, format.f13192m, format.f13193n);
        }
        int size = format.f13189j.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += format.f13189j.get(i2).length;
        }
        return format.f13188i + i;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: a */
    private static int m20070a(MediaCodecInfo aVar, String str, int i, int i2) {
        char c;
        int i3;
        if (i == -1 || i2 == -1) {
            return -1;
        }
        int i4 = 4;
        switch (str.hashCode()) {
            case -1664118616:
                if (str.equals(MimeTypes.f18433g)) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case -1662541442:
                if (str.equals(MimeTypes.f18435i)) {
                    c = 4;
                    break;
                }
                c = 65535;
                break;
            case 1187890754:
                if (str.equals(MimeTypes.f18438l)) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case 1331836730:
                if (str.equals(MimeTypes.f18434h)) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case 1599127256:
                if (str.equals(MimeTypes.f18436j)) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            case 1599127257:
                if (str.equals(MimeTypes.f18437k)) {
                    c = 5;
                    break;
                }
                c = 65535;
                break;
            default:
                c = 65535;
                break;
        }
        switch (c) {
            case 0:
            case 1:
                i3 = i * i2;
                i4 = 2;
                break;
            case 2:
                if (!"BRAVIA 4K 2015".equals(C2493ab.f18337d) && (!"Amazon".equals(C2493ab.f18336c) || (!"KFSOWI".equals(C2493ab.f18337d) && (!"AFTS".equals(C2493ab.f18337d) || !aVar.f15391h)))) {
                    i3 = C2493ab.m20390a(i, 16) * C2493ab.m20390a(i2, 16) * 16 * 16;
                    i4 = 2;
                    break;
                } else {
                    return -1;
                }
                break;
            case 3:
                i3 = i * i2;
                i4 = 2;
                break;
            case 4:
            case 5:
                i3 = i * i2;
                break;
            default:
                return -1;
        }
        return (i3 * 3) / (i4 * 2);
    }

    /* renamed from: a */
    private static boolean m20065a(boolean z, Format format, Format format2) {
        return format.f13187h.equals(format2.f13187h) && format.f13195p == format2.f13195p && (z || (format.f13192m == format2.f13192m && format.f13193n == format2.f13193n)) && C2493ab.m20370a(format.f13199t, format2.f13199t);
    }

    /* renamed from: J */
    private static boolean m20086J() {
        return C2493ab.f18334a <= 22 && "foster".equals(C2493ab.f18335b) && "NVIDIA".equals(C2493ab.f18336c);
    }

    /* JADX WARN: Removed duplicated region for block: B:384:0x05c9  */
    /* JADX WARN: Removed duplicated region for block: B:385:0x05ca A[Catch: all -> 0x05d2, TryCatch #0 {, blocks: (B:8:0x0014, B:10:0x0018, B:11:0x0020, B:13:0x0025, B:16:0x0031, B:19:0x003d, B:22:0x0049, B:25:0x0055, B:28:0x0061, B:31:0x006d, B:34:0x0079, B:37:0x0085, B:40:0x0091, B:43:0x009d, B:46:0x00a9, B:49:0x00b5, B:52:0x00bf, B:55:0x00cb, B:58:0x00d7, B:61:0x00e3, B:64:0x00ef, B:67:0x00fb, B:70:0x0106, B:73:0x0112, B:76:0x011e, B:79:0x012a, B:82:0x0136, B:85:0x0142, B:88:0x014e, B:91:0x015a, B:94:0x0166, B:97:0x0172, B:100:0x017e, B:103:0x018a, B:106:0x0196, B:109:0x01a2, B:112:0x01ae, B:115:0x01ba, B:118:0x01c5, B:121:0x01d1, B:124:0x01dd, B:127:0x01e9, B:130:0x01f5, B:133:0x0201, B:136:0x020d, B:139:0x0219, B:142:0x0225, B:145:0x0231, B:148:0x023d, B:151:0x0249, B:154:0x0255, B:157:0x0261, B:160:0x026d, B:163:0x0278, B:166:0x0284, B:169:0x0290, B:172:0x029c, B:175:0x02a8, B:178:0x02b4, B:181:0x02c0, B:184:0x02cc, B:187:0x02d8, B:190:0x02e3, B:193:0x02ee, B:196:0x02f9, B:199:0x0305, B:202:0x0311, B:205:0x031d, B:208:0x0329, B:211:0x0335, B:214:0x0341, B:217:0x034d, B:220:0x0359, B:223:0x0365, B:226:0x0371, B:229:0x037d, B:232:0x0389, B:235:0x0395, B:238:0x03a1, B:241:0x03ad, B:244:0x03b9, B:247:0x03c5, B:250:0x03d1, B:253:0x03dd, B:256:0x03e9, B:259:0x03f5, B:262:0x0401, B:265:0x040d, B:268:0x0419, B:271:0x0425, B:274:0x0431, B:277:0x043d, B:280:0x0449, B:283:0x0454, B:286:0x0460, B:289:0x046c, B:292:0x0478, B:295:0x0484, B:298:0x048f, B:301:0x049b, B:304:0x04a7, B:307:0x04b3, B:310:0x04bf, B:313:0x04cb, B:316:0x04d7, B:319:0x04e3, B:322:0x04ef, B:325:0x04fb, B:328:0x0507, B:331:0x0513, B:334:0x051f, B:337:0x052b, B:340:0x0537, B:343:0x0542, B:346:0x054d, B:349:0x0558, B:352:0x0563, B:355:0x056e, B:358:0x0579, B:361:0x0584, B:364:0x058f, B:368:0x059b, B:370:0x059f, B:371:0x05a1, B:376:0x05b2, B:379:0x05bc, B:383:0x05c6, B:385:0x05ca, B:386:0x05cc, B:387:0x05ce), top: B:394:0x0014 }] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected boolean m20068a(java.lang.String r7) {
        /*
            Method dump skipped, instructions count: 2216
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.video.MediaCodecVideoRenderer.m20068a(java.lang.String):boolean");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* compiled from: MediaCodecVideoRenderer.java */
    /* renamed from: com.google.android.exoplayer2.video.c$a */
    /* loaded from: classes.dex */
    public static final class C2507a {

        /* renamed from: a */
        public final int f18590a;

        /* renamed from: b */
        public final int f18591b;

        /* renamed from: c */
        public final int f18592c;

        public C2507a(int i, int i2, int i3) {
            this.f18590a = i;
            this.f18591b = i2;
            this.f18592c = i3;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: MediaCodecVideoRenderer.java */
    @TargetApi(23)
    /* renamed from: com.google.android.exoplayer2.video.c$b */
    /* loaded from: classes.dex */
    public final class C2508b implements MediaCodec.OnFrameRenderedListener {
        private C2508b(MediaCodec mediaCodec) {
            mediaCodec.setOnFrameRenderedListener(this, new Handler());
        }

        @Override // android.media.MediaCodec.OnFrameRenderedListener
        public void onFrameRendered(@NonNull MediaCodec mediaCodec, long j, long j2) {
            if (this == MediaCodecVideoRenderer.this.f18589r) {
                MediaCodecVideoRenderer.this.m20046u();
            }
        }
    }
}
