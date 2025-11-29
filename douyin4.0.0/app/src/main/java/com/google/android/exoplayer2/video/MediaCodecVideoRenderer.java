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
import com.google.android.exoplayer2.C2423C;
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
import com.google.android.exoplayer2.util.C2855ab;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.TraceUtil;
import com.google.android.exoplayer2.video.VideoRendererEventListener;
import com.lzy.okgo.model.Progress;
import java.nio.ByteBuffer;
import tv.danmaku.ijk.media.player.p359a.IMediaFormat;

@TargetApi(16)
/* renamed from: com.google.android.exoplayer2.video.c */
/* loaded from: classes.dex */
public class MediaCodecVideoRenderer extends MediaCodecRenderer {

    /* renamed from: A */
    private static boolean f20570A = false;

    /* renamed from: s */
    private static final String f20571s = "MediaCodecVideoRenderer";

    /* renamed from: t */
    private static final String f20572t = "crop-left";

    /* renamed from: u */
    private static final String f20573u = "crop-right";

    /* renamed from: v */
    private static final String f20574v = "crop-bottom";

    /* renamed from: w */
    private static final String f20575w = "crop-top";

    /* renamed from: x */
    private static final int[] f20576x = {1920, 1600, 1440, 1280, 960, 854, 640, 540, 480};

    /* renamed from: y */
    private static final int f20577y = 10;

    /* renamed from: z */
    private static boolean f20578z;

    /* renamed from: B */
    private final Context f20579B;

    /* renamed from: C */
    private final VideoFrameReleaseTimeHelper f20580C;

    /* renamed from: D */
    private final VideoRendererEventListener.C2874a f20581D;

    /* renamed from: E */
    private final long f20582E;

    /* renamed from: F */
    private final int f20583F;

    /* renamed from: G */
    private final boolean f20584G;

    /* renamed from: H */
    private final long[] f20585H;

    /* renamed from: I */
    private final long[] f20586I;

    /* renamed from: J */
    private C2870a f20587J;

    /* renamed from: K */
    private boolean f20588K;

    /* renamed from: L */
    private Surface f20589L;

    /* renamed from: M */
    private Surface f20590M;

    /* renamed from: N */
    private int f20591N;

    /* renamed from: O */
    private boolean f20592O;

    /* renamed from: P */
    private long f20593P;

    /* renamed from: Q */
    private long f20594Q;

    /* renamed from: R */
    private long f20595R;

    /* renamed from: S */
    private int f20596S;

    /* renamed from: T */
    private int f20597T;

    /* renamed from: U */
    private int f20598U;

    /* renamed from: V */
    private long f20599V;

    /* renamed from: W */
    private int f20600W;

    /* renamed from: X */
    private float f20601X;

    /* renamed from: Y */
    private int f20602Y;

    /* renamed from: Z */
    private int f20603Z;

    /* renamed from: aa */
    private int f20604aa;

    /* renamed from: ab */
    private float f20605ab;

    /* renamed from: ac */
    private int f20606ac;

    /* renamed from: ad */
    private int f20607ad;

    /* renamed from: ae */
    private int f20608ae;

    /* renamed from: af */
    private float f20609af;

    /* renamed from: ag */
    private boolean f20610ag;

    /* renamed from: ah */
    private int f20611ah;

    /* renamed from: ai */
    private long f20612ai;

    /* renamed from: aj */
    private long f20613aj;

    /* renamed from: ak */
    private int f20614ak;

    /* renamed from: r */
    C2871b f20615r;

    /* renamed from: d */
    private static boolean m22638d(long j) {
        return j < -30000;
    }

    /* renamed from: e */
    private static boolean m22636e(long j) {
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
        this.f20582E = j;
        this.f20583F = i;
        this.f20579B = context.getApplicationContext();
        this.f20580C = new VideoFrameReleaseTimeHelper(this.f20579B);
        this.f20581D = new VideoRendererEventListener.C2874a(handler, fVar);
        this.f20584G = m22671J();
        this.f20585H = new long[10];
        this.f20586I = new long[10];
        this.f20613aj = C2423C.f15137b;
        this.f20612ai = C2423C.f15137b;
        this.f20594Q = C2423C.f15137b;
        this.f20602Y = -1;
        this.f20603Z = -1;
        this.f20605ab = -1.0f;
        this.f20601X = -1.0f;
        this.f20591N = 1;
        m22675F();
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /* renamed from: a */
    protected int mo22654a(MediaCodecSelector bVar, DrmSessionManager<FrameworkMediaCrypto> dVar, Format format) throws MediaCodecUtil.DecoderQueryException {
        boolean z;
        String str = format.f15213h;
        int i = 0;
        if (!MimeTypes.m22831b(str)) {
            return 0;
        }
        DrmInitData drmInitData = format.f15216k;
        if (drmInitData != null) {
            z = false;
            for (int i2 = 0; i2 < drmInitData.f15761b; i2++) {
                z |= drmInitData.m25952a(i2).f15767d;
            }
        } else {
            z = false;
        }
        MediaCodecInfo a = bVar.mo25134a(str, z);
        if (a == null) {
            return (!z || bVar.mo25134a(str, false) == null) ? 1 : 2;
        }
        if (!m26348a(dVar, drmInitData)) {
            return 2;
        }
        boolean b = a.m25143b(format.f15210e);
        if (b && format.f15218m > 0 && format.f15219n > 0) {
            if (C2855ab.f20360a >= 21) {
                b = a.m25153a(format.f15218m, format.f15219n, format.f15220o);
            } else {
                b = format.f15218m * format.f15219n <= MediaCodecUtil.m25166b();
                if (!b) {
                    Log.d(f20571s, "FalseCheck [legacyFrameSize, " + format.f15218m + "x" + format.f15219n + "] [" + C2855ab.f20364e + "]");
                }
            }
        }
        int i3 = a.f17415f ? 16 : 8;
        if (a.f17416g) {
            i = 32;
        }
        return (b ? 4 : 3) | i3 | i;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.BaseRenderer
    /* renamed from: a */
    public void mo22651a(boolean z) throws ExoPlaybackException {
        super.mo22651a(z);
        this.f20611ah = m26344r().f20696b;
        this.f20610ag = this.f20611ah != 0;
        this.f20581D.m22607a(this.f17388q);
        this.f20580C.m22629a();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.BaseRenderer
    /* renamed from: a */
    public void mo22649a(Format[] formatArr, long j) throws ExoPlaybackException {
        if (this.f20613aj == C2423C.f15137b) {
            this.f20613aj = j;
        } else {
            int i = this.f20614ak;
            if (i == this.f20585H.length) {
                Log.w(f20571s, "Too many stream changes, so dropping offset: " + this.f20585H[this.f20614ak - 1]);
            } else {
                this.f20614ak = i + 1;
            }
            long[] jArr = this.f20585H;
            int i2 = this.f20614ak;
            jArr[i2 - 1] = j;
            this.f20586I[i2 - 1] = this.f20612ai;
        }
        super.mo22649a(formatArr, j);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.BaseRenderer
    /* renamed from: a */
    public void mo22669a(long j, boolean z) throws ExoPlaybackException {
        super.mo22669a(j, z);
        m22677D();
        this.f20593P = C2423C.f15137b;
        this.f20597T = 0;
        this.f20612ai = C2423C.f15137b;
        int i = this.f20614ak;
        if (i != 0) {
            this.f20613aj = this.f20585H[i - 1];
            this.f20614ak = 0;
        }
        if (z) {
            m22678C();
        } else {
            this.f20594Q = C2423C.f15137b;
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.Renderer
    /* renamed from: n */
    public boolean mo22633n() {
        Surface surface;
        if (super.mo22633n() && (this.f20592O || (((surface = this.f20590M) != null && this.f20589L == surface) || m25178x() == null || this.f20610ag))) {
            this.f20594Q = C2423C.f15137b;
            return true;
        } else if (this.f20594Q == C2423C.f15137b) {
            return false;
        } else {
            if (SystemClock.elapsedRealtime() < this.f20594Q) {
                return true;
            }
            this.f20594Q = C2423C.f15137b;
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.BaseRenderer
    /* renamed from: e_ */
    public void mo22635e_() {
        super.mo22635e_();
        this.f20596S = 0;
        this.f20595R = SystemClock.elapsedRealtime();
        this.f20599V = SystemClock.elapsedRealtime() * 1000;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.BaseRenderer
    /* renamed from: f_ */
    public void mo22634f_() {
        this.f20594Q = C2423C.f15137b;
        m22672I();
        super.mo22634f_();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.BaseRenderer
    /* renamed from: p */
    public void mo22632p() {
        this.f20602Y = -1;
        this.f20603Z = -1;
        this.f20605ab = -1.0f;
        this.f20601X = -1.0f;
        this.f20613aj = C2423C.f15137b;
        this.f20612ai = C2423C.f15137b;
        this.f20614ak = 0;
        m22675F();
        m22677D();
        this.f20580C.m22624b();
        this.f20615r = null;
        this.f20610ag = false;
        try {
            super.mo22632p();
        } finally {
            this.f17388q.m25983a();
            this.f20581D.m22604b(this.f17388q);
        }
    }

    @Override // com.google.android.exoplayer2.BaseRenderer, com.google.android.exoplayer2.PlayerMessage.AbstractC2883b
    /* renamed from: a */
    public void mo22583a(int i, Object obj) throws ExoPlaybackException {
        if (i == 1) {
            m22662a((Surface) obj);
        } else if (i == 4) {
            this.f20591N = ((Integer) obj).intValue();
            MediaCodec x = m25178x();
            if (x != null) {
                x.setVideoScalingMode(this.f20591N);
            }
        } else {
            super.mo22583a(i, obj);
        }
    }

    /* renamed from: a */
    private void m22662a(Surface surface) throws ExoPlaybackException {
        if (surface == null) {
            Surface surface2 = this.f20590M;
            if (surface2 != null) {
                surface = surface2;
            } else {
                MediaCodecInfo y = m25177y();
                if (y != null && m22643b(y)) {
                    this.f20590M = DummySurface.m22688a(this.f20579B, y.f17417h);
                    surface = this.f20590M;
                }
            }
        }
        if (this.f20589L != surface) {
            this.f20589L = surface;
            int g_ = mo24845g_();
            if (g_ == 1 || g_ == 2) {
                MediaCodec x = m25178x();
                if (C2855ab.f20360a < 23 || x == null || surface == null || this.f20588K) {
                    mo22630z();
                    m25179w();
                } else {
                    m22665a(x, surface);
                }
            }
            if (surface == null || surface == this.f20590M) {
                m22675F();
                m22677D();
                return;
            }
            m22673H();
            m22677D();
            if (g_ == 2) {
                m22678C();
            }
        } else if (surface != null && surface != this.f20590M) {
            m22673H();
            m22676E();
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /* renamed from: a */
    protected boolean mo22659a(MediaCodecInfo aVar) {
        return this.f20589L != null || m22643b(aVar);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /* renamed from: a */
    protected void mo22658a(MediaCodecInfo aVar, MediaCodec mediaCodec, Format format, MediaCrypto mediaCrypto) throws MediaCodecUtil.DecoderQueryException {
        this.f20587J = m22656a(aVar, format, m26345q());
        MediaFormat a = m22661a(format, this.f20587J, this.f20584G, this.f20611ah);
        if (this.f20589L == null) {
            Assertions.m22985b(m22643b(aVar));
            if (this.f20590M == null) {
                this.f20590M = DummySurface.m22688a(this.f20579B, aVar.f17417h);
            }
            this.f20589L = this.f20590M;
        }
        mediaCodec.configure(a, this.f20589L, mediaCrypto, 0);
        if (C2855ab.f20360a >= 23 && this.f20610ag) {
            this.f20615r = new C2871b(mediaCodec);
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /* renamed from: a */
    protected int mo22664a(MediaCodec mediaCodec, MediaCodecInfo aVar, Format format, Format format2) {
        if (!m22650a(aVar.f17415f, format, format2) || format2.f15218m > this.f20587J.f20616a || format2.f15219n > this.f20587J.f20617b || m22642b(aVar, format2) > this.f20587J.f20618c) {
            return 0;
        }
        return format.m26354b(format2) ? 1 : 3;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    @CallSuper
    /* renamed from: z */
    public void mo22630z() {
        try {
            super.mo22630z();
        } finally {
            this.f20598U = 0;
            Surface surface = this.f20590M;
            if (surface != null) {
                if (this.f20589L == surface) {
                    this.f20589L = null;
                }
                this.f20590M.release();
                this.f20590M = null;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    @CallSuper
    /* renamed from: A */
    public void mo22679A() throws ExoPlaybackException {
        super.mo22679A();
        this.f20598U = 0;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /* renamed from: a */
    protected void mo22652a(String str, long j, long j2) {
        this.f20581D.m22605a(str, j, j2);
        this.f20588K = m22653a(str);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /* renamed from: b */
    public void mo22644b(Format format) throws ExoPlaybackException {
        super.mo22644b(format);
        this.f20581D.m22608a(format);
        this.f20601X = format.f15222q;
        this.f20600W = format.f15221p;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    @CallSuper
    /* renamed from: a */
    protected void mo22660a(DecoderInputBuffer decoderInputBuffer) {
        this.f20598U++;
        this.f20612ai = Math.max(decoderInputBuffer.f15696f, this.f20612ai);
        if (C2855ab.f20360a < 23 && this.f20610ag) {
            m22631u();
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /* renamed from: a */
    protected void mo22666a(MediaCodec mediaCodec, MediaFormat mediaFormat) {
        int i;
        int i2;
        boolean z = mediaFormat.containsKey(f20573u) && mediaFormat.containsKey(f20572t) && mediaFormat.containsKey(f20574v) && mediaFormat.containsKey(f20575w);
        if (z) {
            i = (mediaFormat.getInteger(f20573u) - mediaFormat.getInteger(f20572t)) + 1;
        } else {
            i = mediaFormat.getInteger("width");
        }
        this.f20602Y = i;
        if (z) {
            i2 = (mediaFormat.getInteger(f20574v) - mediaFormat.getInteger(f20575w)) + 1;
        } else {
            i2 = mediaFormat.getInteger("height");
        }
        this.f20603Z = i2;
        this.f20605ab = this.f20601X;
        if (C2855ab.f20360a >= 21) {
            int i3 = this.f20600W;
            if (i3 == 90 || i3 == 270) {
                int i4 = this.f20602Y;
                this.f20602Y = this.f20603Z;
                this.f20603Z = i4;
                this.f20605ab = 1.0f / this.f20605ab;
            }
        } else {
            this.f20604aa = this.f20600W;
        }
        mediaCodec.setVideoScalingMode(this.f20591N);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /* renamed from: a */
    protected boolean mo22670a(long j, long j2, MediaCodec mediaCodec, ByteBuffer byteBuffer, int i, int i2, long j3, boolean z) throws ExoPlaybackException {
        if (this.f20593P == C2423C.f15137b) {
            this.f20593P = j;
        }
        long j4 = j3 - this.f20613aj;
        if (z) {
            m22668a(mediaCodec, i, j4);
            return true;
        }
        long j5 = j3 - j;
        if (this.f20589L != this.f20590M) {
            long elapsedRealtime = SystemClock.elapsedRealtime() * 1000;
            boolean z2 = mo24845g_() == 2;
            if (!this.f20592O || (z2 && m22637d(j5, elapsedRealtime - this.f20599V))) {
                if (C2855ab.f20360a >= 21) {
                    m22645b(mediaCodec, i, j4, System.nanoTime());
                    return true;
                }
                m22639c(mediaCodec, i, j4);
                return true;
            } else if (!z2 || j == this.f20593P) {
                return false;
            } else {
                long nanoTime = System.nanoTime();
                long a = this.f20580C.m22628a(j3, ((j5 - (elapsedRealtime - j2)) * 1000) + nanoTime);
                long j6 = (a - nanoTime) / 1000;
                if (m22640c(j6, j2) && m22667a(mediaCodec, i, j4, j)) {
                    return false;
                }
                if (m22647b(j6, j2)) {
                    m22646b(mediaCodec, i, j4);
                    return true;
                }
                if (C2855ab.f20360a >= 21) {
                    if (j6 < 50000) {
                        m22645b(mediaCodec, i, j4, a);
                        return true;
                    }
                } else if (j6 < 30000) {
                    if (j6 > 11000) {
                        try {
                            Thread.sleep((j6 - WorkRequest.f10064e) / 1000);
                        } catch (InterruptedException unused) {
                            Thread.currentThread().interrupt();
                            return false;
                        }
                    }
                    m22639c(mediaCodec, i, j4);
                    return true;
                }
                return false;
            }
        } else if (!m22638d(j5)) {
            return false;
        } else {
            m22668a(mediaCodec, i, j4);
            return true;
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    @CallSuper
    /* renamed from: c */
    protected void mo22641c(long j) {
        this.f20598U--;
        while (true) {
            int i = this.f20614ak;
            if (i != 0 && j >= this.f20586I[0]) {
                long[] jArr = this.f20585H;
                this.f20613aj = jArr[0];
                this.f20614ak = i - 1;
                System.arraycopy(jArr, 1, jArr, 0, this.f20614ak);
                long[] jArr2 = this.f20586I;
                System.arraycopy(jArr2, 1, jArr2, 0, this.f20614ak);
            } else {
                return;
            }
        }
    }

    /* renamed from: b */
    protected boolean m22647b(long j, long j2) {
        return m22638d(j);
    }

    /* renamed from: c */
    protected boolean m22640c(long j, long j2) {
        return m22636e(j);
    }

    /* renamed from: d */
    protected boolean m22637d(long j, long j2) {
        return m22638d(j) && j2 > 100000;
    }

    /* renamed from: a */
    protected void m22668a(MediaCodec mediaCodec, int i, long j) {
        TraceUtil.m22696a("skipVideoBuffer");
        mediaCodec.releaseOutputBuffer(i, false);
        TraceUtil.m22697a();
        this.f17388q.f15716f++;
    }

    /* renamed from: b */
    protected void m22646b(MediaCodec mediaCodec, int i, long j) {
        TraceUtil.m22696a("dropVideoBuffer");
        mediaCodec.releaseOutputBuffer(i, false);
        TraceUtil.m22697a();
        m22648b(1);
    }

    /* renamed from: a */
    protected boolean m22667a(MediaCodec mediaCodec, int i, long j, long j2) throws ExoPlaybackException {
        int b = m26346b(j2);
        if (b == 0) {
            return false;
        }
        this.f17388q.f15719i++;
        m22648b(this.f20598U + b);
        mo22679A();
        return true;
    }

    /* renamed from: b */
    protected void m22648b(int i) {
        this.f17388q.f15717g += i;
        this.f20596S += i;
        this.f20597T += i;
        this.f17388q.f15718h = Math.max(this.f20597T, this.f17388q.f15718h);
        if (this.f20596S >= this.f20583F) {
            m22672I();
        }
    }

    /* renamed from: c */
    protected void m22639c(MediaCodec mediaCodec, int i, long j) {
        m22674G();
        TraceUtil.m22696a("releaseOutputBuffer");
        mediaCodec.releaseOutputBuffer(i, true);
        TraceUtil.m22697a();
        this.f20599V = SystemClock.elapsedRealtime() * 1000;
        this.f17388q.f15715e++;
        this.f20597T = 0;
        m22631u();
    }

    @TargetApi(21)
    /* renamed from: b */
    protected void m22645b(MediaCodec mediaCodec, int i, long j, long j2) {
        m22674G();
        TraceUtil.m22696a("releaseOutputBuffer");
        mediaCodec.releaseOutputBuffer(i, j2);
        TraceUtil.m22697a();
        this.f20599V = SystemClock.elapsedRealtime() * 1000;
        this.f17388q.f15715e++;
        this.f20597T = 0;
        m22631u();
    }

    /* renamed from: b */
    private boolean m22643b(MediaCodecInfo aVar) {
        return C2855ab.f20360a >= 23 && !this.f20610ag && !m22653a(aVar.f17412c) && (!aVar.f17417h || DummySurface.m22689a(this.f20579B));
    }

    /* renamed from: C */
    private void m22678C() {
        this.f20594Q = this.f20582E > 0 ? SystemClock.elapsedRealtime() + this.f20582E : C2423C.f15137b;
    }

    /* renamed from: D */
    private void m22677D() {
        MediaCodec x;
        this.f20592O = false;
        if (C2855ab.f20360a >= 23 && this.f20610ag && (x = m25178x()) != null) {
            this.f20615r = new C2871b(x);
        }
    }

    /* renamed from: u */
    void m22631u() {
        if (!this.f20592O) {
            this.f20592O = true;
            this.f20581D.m22609a(this.f20589L);
        }
    }

    /* renamed from: E */
    private void m22676E() {
        if (this.f20592O) {
            this.f20581D.m22609a(this.f20589L);
        }
    }

    /* renamed from: F */
    private void m22675F() {
        this.f20606ac = -1;
        this.f20607ad = -1;
        this.f20609af = -1.0f;
        this.f20608ae = -1;
    }

    /* renamed from: G */
    private void m22674G() {
        if (this.f20602Y != -1 || this.f20603Z != -1) {
            if (this.f20606ac != this.f20602Y || this.f20607ad != this.f20603Z || this.f20608ae != this.f20604aa || this.f20609af != this.f20605ab) {
                this.f20581D.m22611a(this.f20602Y, this.f20603Z, this.f20604aa, this.f20605ab);
                this.f20606ac = this.f20602Y;
                this.f20607ad = this.f20603Z;
                this.f20608ae = this.f20604aa;
                this.f20609af = this.f20605ab;
            }
        }
    }

    /* renamed from: H */
    private void m22673H() {
        if (this.f20606ac != -1 || this.f20607ad != -1) {
            this.f20581D.m22611a(this.f20606ac, this.f20607ad, this.f20608ae, this.f20609af);
        }
    }

    /* renamed from: I */
    private void m22672I() {
        if (this.f20596S > 0) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            this.f20581D.m22610a(this.f20596S, elapsedRealtime - this.f20595R);
            this.f20596S = 0;
            this.f20595R = elapsedRealtime;
        }
    }

    @TargetApi(23)
    /* renamed from: a */
    private static void m22665a(MediaCodec mediaCodec, Surface surface) {
        mediaCodec.setOutputSurface(surface);
    }

    @TargetApi(21)
    /* renamed from: a */
    private static void m22663a(MediaFormat mediaFormat, int i) {
        mediaFormat.setFeatureEnabled("tunneled-playback", true);
        mediaFormat.setInteger("audio-session-id", i);
    }

    @SuppressLint({"InlinedApi"})
    /* renamed from: a */
    protected MediaFormat m22661a(Format format, C2870a aVar, boolean z, int i) {
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString(IMediaFormat.f37817a, format.f15213h);
        mediaFormat.setInteger("width", format.f15218m);
        mediaFormat.setInteger("height", format.f15219n);
        MediaFormatUtil.m25128a(mediaFormat, format.f15215j);
        MediaFormatUtil.m25132a(mediaFormat, "frame-rate", format.f15220o);
        MediaFormatUtil.m25131a(mediaFormat, "rotation-degrees", format.f15221p);
        MediaFormatUtil.m25133a(mediaFormat, format.f15225t);
        mediaFormat.setInteger("max-width", aVar.f20616a);
        mediaFormat.setInteger("max-height", aVar.f20617b);
        MediaFormatUtil.m25131a(mediaFormat, "max-input-size", aVar.f20618c);
        if (C2855ab.f20360a >= 23) {
            mediaFormat.setInteger(Progress.PRIORITY, 0);
        }
        if (z) {
            mediaFormat.setInteger("auto-frc", 0);
        }
        if (i != 0) {
            m22663a(mediaFormat, i);
        }
        return mediaFormat;
    }

    /* renamed from: a */
    protected C2870a m22656a(MediaCodecInfo aVar, Format format, Format[] formatArr) throws MediaCodecUtil.DecoderQueryException {
        int i = format.f15218m;
        int i2 = format.f15219n;
        int b = m22642b(aVar, format);
        if (formatArr.length == 1) {
            return new C2870a(i, i2, b);
        }
        int i3 = i2;
        int i4 = b;
        boolean z = false;
        int i5 = i;
        for (Format format2 : formatArr) {
            if (m22650a(aVar.f17415f, format, format2)) {
                z |= format2.f15218m == -1 || format2.f15219n == -1;
                i5 = Math.max(i5, format2.f15218m);
                i3 = Math.max(i3, format2.f15219n);
                i4 = Math.max(i4, m22642b(aVar, format2));
            }
        }
        if (z) {
            Log.w(f20571s, "Resolutions unknown. Codec max resolution: " + i5 + "x" + i3);
            Point a = m22657a(aVar, format);
            if (a != null) {
                i5 = Math.max(i5, a.x);
                i3 = Math.max(i3, a.y);
                i4 = Math.max(i4, m22655a(aVar, format.f15213h, i5, i3));
                Log.w(f20571s, "Codec max resolution adjusted to: " + i5 + "x" + i3);
            }
        }
        return new C2870a(i5, i3, i4);
    }

    /* renamed from: a */
    private static Point m22657a(MediaCodecInfo aVar, Format format) throws MediaCodecUtil.DecoderQueryException {
        int[] iArr;
        boolean z = format.f15219n > format.f15218m;
        int i = z ? format.f15219n : format.f15218m;
        int i2 = z ? format.f15218m : format.f15219n;
        float f = i2 / i;
        for (int i3 : f20576x) {
            int i4 = (int) (i3 * f);
            if (i3 <= i || i4 <= i2) {
                return null;
            }
            if (C2855ab.f20360a >= 21) {
                int i5 = z ? i4 : i3;
                if (!z) {
                    i3 = i4;
                }
                Point a = aVar.m25154a(i5, i3);
                if (aVar.m25153a(a.x, a.y, format.f15220o)) {
                    return a;
                }
            } else {
                int a2 = C2855ab.m22975a(i3, 16) * 16;
                int a3 = C2855ab.m22975a(i4, 16) * 16;
                if (a2 * a3 <= MediaCodecUtil.m25166b()) {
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
    private static int m22642b(MediaCodecInfo aVar, Format format) {
        if (format.f15214i == -1) {
            return m22655a(aVar, format.f15213h, format.f15218m, format.f15219n);
        }
        int size = format.f15215j.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += format.f15215j.get(i2).length;
        }
        return format.f15214i + i;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: a */
    private static int m22655a(MediaCodecInfo aVar, String str, int i, int i2) {
        char c;
        int i3;
        if (i == -1 || i2 == -1) {
            return -1;
        }
        int i4 = 4;
        switch (str.hashCode()) {
            case -1664118616:
                if (str.equals(MimeTypes.f20459g)) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case -1662541442:
                if (str.equals(MimeTypes.f20461i)) {
                    c = 4;
                    break;
                }
                c = 65535;
                break;
            case 1187890754:
                if (str.equals(MimeTypes.f20464l)) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case 1331836730:
                if (str.equals(MimeTypes.f20460h)) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case 1599127256:
                if (str.equals(MimeTypes.f20462j)) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            case 1599127257:
                if (str.equals(MimeTypes.f20463k)) {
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
                if (!"BRAVIA 4K 2015".equals(C2855ab.f20363d) && (!"Amazon".equals(C2855ab.f20362c) || (!"KFSOWI".equals(C2855ab.f20363d) && (!"AFTS".equals(C2855ab.f20363d) || !aVar.f17417h)))) {
                    i3 = C2855ab.m22975a(i, 16) * C2855ab.m22975a(i2, 16) * 16 * 16;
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
    private static boolean m22650a(boolean z, Format format, Format format2) {
        return format.f15213h.equals(format2.f15213h) && format.f15221p == format2.f15221p && (z || (format.f15218m == format2.f15218m && format.f15219n == format2.f15219n)) && C2855ab.m22955a(format.f15225t, format2.f15225t);
    }

    /* renamed from: J */
    private static boolean m22671J() {
        return C2855ab.f20360a <= 22 && "foster".equals(C2855ab.f20361b) && "NVIDIA".equals(C2855ab.f20362c);
    }

    /* JADX WARN: Removed duplicated region for block: B:384:0x05c9  */
    /* JADX WARN: Removed duplicated region for block: B:385:0x05ca A[Catch: all -> 0x05d2, TryCatch #0 {, blocks: (B:8:0x0014, B:10:0x0018, B:11:0x0020, B:13:0x0025, B:16:0x0031, B:19:0x003d, B:22:0x0049, B:25:0x0055, B:28:0x0061, B:31:0x006d, B:34:0x0079, B:37:0x0085, B:40:0x0091, B:43:0x009d, B:46:0x00a9, B:49:0x00b5, B:52:0x00bf, B:55:0x00cb, B:58:0x00d7, B:61:0x00e3, B:64:0x00ef, B:67:0x00fb, B:70:0x0106, B:73:0x0112, B:76:0x011e, B:79:0x012a, B:82:0x0136, B:85:0x0142, B:88:0x014e, B:91:0x015a, B:94:0x0166, B:97:0x0172, B:100:0x017e, B:103:0x018a, B:106:0x0196, B:109:0x01a2, B:112:0x01ae, B:115:0x01ba, B:118:0x01c5, B:121:0x01d1, B:124:0x01dd, B:127:0x01e9, B:130:0x01f5, B:133:0x0201, B:136:0x020d, B:139:0x0219, B:142:0x0225, B:145:0x0231, B:148:0x023d, B:151:0x0249, B:154:0x0255, B:157:0x0261, B:160:0x026d, B:163:0x0278, B:166:0x0284, B:169:0x0290, B:172:0x029c, B:175:0x02a8, B:178:0x02b4, B:181:0x02c0, B:184:0x02cc, B:187:0x02d8, B:190:0x02e3, B:193:0x02ee, B:196:0x02f9, B:199:0x0305, B:202:0x0311, B:205:0x031d, B:208:0x0329, B:211:0x0335, B:214:0x0341, B:217:0x034d, B:220:0x0359, B:223:0x0365, B:226:0x0371, B:229:0x037d, B:232:0x0389, B:235:0x0395, B:238:0x03a1, B:241:0x03ad, B:244:0x03b9, B:247:0x03c5, B:250:0x03d1, B:253:0x03dd, B:256:0x03e9, B:259:0x03f5, B:262:0x0401, B:265:0x040d, B:268:0x0419, B:271:0x0425, B:274:0x0431, B:277:0x043d, B:280:0x0449, B:283:0x0454, B:286:0x0460, B:289:0x046c, B:292:0x0478, B:295:0x0484, B:298:0x048f, B:301:0x049b, B:304:0x04a7, B:307:0x04b3, B:310:0x04bf, B:313:0x04cb, B:316:0x04d7, B:319:0x04e3, B:322:0x04ef, B:325:0x04fb, B:328:0x0507, B:331:0x0513, B:334:0x051f, B:337:0x052b, B:340:0x0537, B:343:0x0542, B:346:0x054d, B:349:0x0558, B:352:0x0563, B:355:0x056e, B:358:0x0579, B:361:0x0584, B:364:0x058f, B:368:0x059b, B:370:0x059f, B:371:0x05a1, B:376:0x05b2, B:379:0x05bc, B:383:0x05c6, B:385:0x05ca, B:386:0x05cc, B:387:0x05ce), top: B:394:0x0014 }] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected boolean m22653a(java.lang.String r7) {
        /*
            Method dump skipped, instructions count: 2216
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.video.MediaCodecVideoRenderer.m22653a(java.lang.String):boolean");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* compiled from: MediaCodecVideoRenderer.java */
    /* renamed from: com.google.android.exoplayer2.video.c$a */
    /* loaded from: classes.dex */
    public static final class C2870a {

        /* renamed from: a */
        public final int f20616a;

        /* renamed from: b */
        public final int f20617b;

        /* renamed from: c */
        public final int f20618c;

        public C2870a(int i, int i2, int i3) {
            this.f20616a = i;
            this.f20617b = i2;
            this.f20618c = i3;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: MediaCodecVideoRenderer.java */
    @TargetApi(23)
    /* renamed from: com.google.android.exoplayer2.video.c$b */
    /* loaded from: classes.dex */
    public final class C2871b implements MediaCodec.OnFrameRenderedListener {
        private C2871b(MediaCodec mediaCodec) {
            mediaCodec.setOnFrameRenderedListener(this, new Handler());
        }

        @Override // android.media.MediaCodec.OnFrameRenderedListener
        public void onFrameRendered(@NonNull MediaCodec mediaCodec, long j, long j2) {
            if (this == MediaCodecVideoRenderer.this.f20615r) {
                MediaCodecVideoRenderer.this.m22631u();
            }
        }
    }
}
