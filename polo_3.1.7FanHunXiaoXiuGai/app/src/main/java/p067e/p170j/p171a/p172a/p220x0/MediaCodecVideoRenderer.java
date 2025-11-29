package p067e.p170j.p171a.p172a.p220x0;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Point;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Handler;
import android.os.SystemClock;
import android.support.annotation.CallSuper;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.view.Surface;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.mediacodec.MediaCodecRenderer;
import com.google.android.exoplayer2.mediacodec.MediaCodecUtil;
import com.google.android.exoplayer2.video.DummySurface;
import com.lzy.okgo.model.Progress;
import java.nio.ByteBuffer;
import java.util.List;
import p067e.p170j.p171a.p172a.BaseRenderer;
import p067e.p170j.p171a.p172a.p175j0.DecoderCounters;
import p067e.p170j.p171a.p172a.p175j0.DecoderInputBuffer;
import p067e.p170j.p171a.p172a.p176k0.DrmSessionManager;
import p067e.p170j.p171a.p172a.p176k0.FrameworkMediaCrypto;
import p067e.p170j.p171a.p172a.p189n0.MediaCodecInfo;
import p067e.p170j.p171a.p172a.p189n0.MediaCodecSelector;
import p067e.p170j.p171a.p172a.p189n0.MediaFormatUtil;
import p067e.p170j.p171a.p172a.p219w0.Assertions;
import p067e.p170j.p171a.p172a.p219w0.C4643i0;
import p067e.p170j.p171a.p172a.p219w0.C4646o;
import p067e.p170j.p171a.p172a.p219w0.MimeTypes;
import p067e.p170j.p171a.p172a.p219w0.TraceUtil;
import p067e.p170j.p171a.p172a.p220x0.VideoRendererEventListener;

@TargetApi(16)
/* renamed from: e.j.a.a.x0.j */
/* loaded from: classes.dex */
public class MediaCodecVideoRenderer extends MediaCodecRenderer {

    /* renamed from: U0 */
    public static final int[] f16509U0 = {1920, 1600, 1440, 1280, 960, 854, 640, 540, 480};

    /* renamed from: V0 */
    public static boolean f16510V0;

    /* renamed from: W0 */
    public static boolean f16511W0;

    /* renamed from: A0 */
    public int f16512A0;

    /* renamed from: B0 */
    public int f16513B0;

    /* renamed from: C0 */
    public long f16514C0;

    /* renamed from: D0 */
    public int f16515D0;

    /* renamed from: H0 */
    public int f16519H0;

    /* renamed from: J0 */
    public int f16521J0;

    /* renamed from: K0 */
    public int f16522K0;

    /* renamed from: L0 */
    public int f16523L0;

    /* renamed from: M0 */
    public float f16524M0;

    /* renamed from: N0 */
    public boolean f16525N0;

    /* renamed from: O0 */
    public int f16526O0;

    /* renamed from: P0 */
    public C4660c f16527P0;

    /* renamed from: S0 */
    public int f16530S0;
    @Nullable

    /* renamed from: T0 */
    public VideoFrameMetadataListener f16531T0;

    /* renamed from: i0 */
    public final Context f16532i0;

    /* renamed from: j0 */
    public final VideoFrameReleaseTimeHelper f16533j0;

    /* renamed from: k0 */
    public final VideoRendererEventListener.C4664a f16534k0;

    /* renamed from: l0 */
    public final long f16535l0;

    /* renamed from: m0 */
    public final int f16536m0;

    /* renamed from: q0 */
    public C4659b f16540q0;

    /* renamed from: r0 */
    public boolean f16541r0;

    /* renamed from: s0 */
    public Surface f16542s0;

    /* renamed from: t0 */
    public Surface f16543t0;

    /* renamed from: v0 */
    public boolean f16545v0;

    /* renamed from: w0 */
    public long f16546w0;

    /* renamed from: y0 */
    public long f16548y0;

    /* renamed from: z0 */
    public int f16549z0;

    /* renamed from: n0 */
    public final boolean f16537n0 = m6056U();

    /* renamed from: o0 */
    public final long[] f16538o0 = new long[10];

    /* renamed from: p0 */
    public final long[] f16539p0 = new long[10];

    /* renamed from: R0 */
    public long f16529R0 = -9223372036854775807L;

    /* renamed from: Q0 */
    public long f16528Q0 = -9223372036854775807L;

    /* renamed from: x0 */
    public long f16547x0 = -9223372036854775807L;

    /* renamed from: F0 */
    public int f16517F0 = -1;

    /* renamed from: G0 */
    public int f16518G0 = -1;

    /* renamed from: I0 */
    public float f16520I0 = -1.0f;

    /* renamed from: E0 */
    public float f16516E0 = -1.0f;

    /* renamed from: u0 */
    public int f16544u0 = 1;

    /* compiled from: MediaCodecVideoRenderer.java */
    /* renamed from: e.j.a.a.x0.j$b */
    /* loaded from: classes.dex */
    public static final class C4659b {

        /* renamed from: a */
        public final int f16550a;

        /* renamed from: b */
        public final int f16551b;

        /* renamed from: c */
        public final int f16552c;

        public C4659b(int i, int i2, int i3) {
            this.f16550a = i;
            this.f16551b = i2;
            this.f16552c = i3;
        }
    }

    /* compiled from: MediaCodecVideoRenderer.java */
    @TargetApi(23)
    /* renamed from: e.j.a.a.x0.j$c */
    /* loaded from: classes.dex */
    public final class C4660c implements MediaCodec.OnFrameRenderedListener {
        @Override // android.media.MediaCodec.OnFrameRenderedListener
        public void onFrameRendered(@NonNull MediaCodec mediaCodec, long j, long j2) {
            MediaCodecVideoRenderer jVar = MediaCodecVideoRenderer.this;
            if (this == jVar.f16527P0) {
                jVar.m6023f(j);
            }
        }

        public C4660c(MediaCodec mediaCodec) {
            mediaCodec.setOnFrameRenderedListener(this, new Handler());
        }
    }

    public MediaCodecVideoRenderer(Context context, MediaCodecSelector bVar, long j, @Nullable DrmSessionManager<FrameworkMediaCrypto> jVar, boolean z, @Nullable Handler handler, @Nullable VideoRendererEventListener oVar, int i) {
        super(2, bVar, jVar, z, 30.0f);
        this.f16535l0 = j;
        this.f16536m0 = i;
        this.f16532i0 = context.getApplicationContext();
        this.f16533j0 = new VideoFrameReleaseTimeHelper(this.f16532i0);
        this.f16534k0 = new VideoRendererEventListener.C4664a(handler, oVar);
        m6063N();
    }

    /* renamed from: U */
    public static boolean m6056U() {
        return "NVIDIA".equals(C4643i0.f16425c);
    }

    /* renamed from: g */
    public static boolean m6021g(long j) {
        return j < -30000;
    }

    /* renamed from: h */
    public static boolean m6020h(long j) {
        return j < -500000;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    @CallSuper
    /* renamed from: G */
    public void mo6065G() {
        try {
            super.mo6065G();
        } finally {
            this.f16513B0 = 0;
            Surface surface = this.f16543t0;
            if (surface != null) {
                if (this.f16542s0 == surface) {
                    this.f16542s0 = null;
                }
                this.f16543t0.release();
                this.f16543t0 = null;
            }
        }
    }

    /* renamed from: M */
    public final void m6064M() {
        MediaCodec w;
        this.f16545v0 = false;
        if (C4643i0.f16423a >= 23 && this.f16525N0 && (w = m19145w()) != null) {
            this.f16527P0 = new C4660c(w);
        }
    }

    /* renamed from: N */
    public final void m6063N() {
        this.f16521J0 = -1;
        this.f16522K0 = -1;
        this.f16524M0 = -1.0f;
        this.f16523L0 = -1;
    }

    /* renamed from: O */
    public final void m6062O() {
        if (this.f16549z0 > 0) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            this.f16534k0.m5994a(this.f16549z0, elapsedRealtime - this.f16548y0);
            this.f16549z0 = 0;
            this.f16548y0 = elapsedRealtime;
        }
    }

    /* renamed from: P */
    public void m6061P() {
        if (!this.f16545v0) {
            this.f16545v0 = true;
            this.f16534k0.m5987b(this.f16542s0);
        }
    }

    /* renamed from: Q */
    public final void m6060Q() {
        if (this.f16517F0 != -1 || this.f16518G0 != -1) {
            if (this.f16521J0 != this.f16517F0 || this.f16522K0 != this.f16518G0 || this.f16523L0 != this.f16519H0 || this.f16524M0 != this.f16520I0) {
                this.f16534k0.m5989b(this.f16517F0, this.f16518G0, this.f16519H0, this.f16520I0);
                this.f16521J0 = this.f16517F0;
                this.f16522K0 = this.f16518G0;
                this.f16523L0 = this.f16519H0;
                this.f16524M0 = this.f16520I0;
            }
        }
    }

    /* renamed from: R */
    public final void m6059R() {
        if (this.f16545v0) {
            this.f16534k0.m5987b(this.f16542s0);
        }
    }

    /* renamed from: S */
    public final void m6058S() {
        if (this.f16521J0 != -1 || this.f16522K0 != -1) {
            this.f16534k0.m5989b(this.f16521J0, this.f16522K0, this.f16523L0, this.f16524M0);
        }
    }

    /* renamed from: T */
    public final void m6057T() {
        this.f16547x0 = this.f16535l0 > 0 ? SystemClock.elapsedRealtime() + this.f16535l0 : -9223372036854775807L;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /* renamed from: a */
    public int mo6037a(MediaCodecSelector bVar, DrmSessionManager<FrameworkMediaCrypto> jVar, Format format) throws MediaCodecUtil.DecoderQueryException {
        boolean z;
        int i = 0;
        if (!MimeTypes.m6162l(format.f3250h)) {
            return 0;
        }
        DrmInitData drmInitData = format.f3253k;
        if (drmInitData != null) {
            z = false;
            for (int i2 = 0; i2 < drmInitData.f3351e; i2++) {
                z |= drmInitData.m19187a(i2).f3357g;
            }
        } else {
            z = false;
        }
        List<MediaCodecInfo> a = bVar.mo7765a(format.f3250h, z);
        if (a.isEmpty()) {
            return (!z || bVar.mo7765a(format.f3250h, false).isEmpty()) ? 1 : 2;
        }
        if (!BaseRenderer.m8823a(jVar, drmInitData)) {
            return 2;
        }
        MediaCodecInfo aVar = a.get(0);
        boolean a2 = aVar.m7781a(format);
        int i3 = aVar.m7774b(format) ? 16 : 8;
        if (aVar.f14812e) {
            i = 32;
        }
        return (a2 ? 4 : 3) | i3 | i;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /* renamed from: b */
    public void mo6032b(Format format) throws ExoPlaybackException {
        super.mo6032b(format);
        this.f16534k0.m5992a(format);
        this.f16516E0 = format.f3259q;
        this.f16515D0 = format.f3258p;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    @CallSuper
    /* renamed from: c */
    public void mo6030c(long j) {
        this.f16513B0--;
        while (true) {
            int i = this.f16530S0;
            if (i != 0 && j >= this.f16539p0[0]) {
                long[] jArr = this.f16538o0;
                this.f16529R0 = jArr[0];
                this.f16530S0 = i - 1;
                System.arraycopy(jArr, 1, jArr, 0, this.f16530S0);
                long[] jArr2 = this.f16539p0;
                System.arraycopy(jArr2, 1, jArr2, 0, this.f16530S0);
            } else {
                return;
            }
        }
    }

    /* renamed from: d */
    public boolean m6025d(long j, long j2) {
        return m6021g(j);
    }

    /* renamed from: e */
    public boolean m6024e(long j, long j2) {
        return m6021g(j) && j2 > 100000;
    }

    /* renamed from: f */
    public void m6023f(long j) {
        Format e = m19149e(j);
        if (e != null) {
            m6052a(m19145w(), e.f3255m, e.f3256n);
        }
        m6060Q();
        m6061P();
        mo6030c(j);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, p067e.p170j.p171a.p172a.Renderer
    public boolean isReady() {
        Surface surface;
        if (super.isReady() && (this.f16545v0 || (((surface = this.f16543t0) != null && this.f16542s0 == surface) || m19145w() == null || this.f16525N0))) {
            this.f16547x0 = -9223372036854775807L;
            return true;
        } else if (this.f16547x0 == -9223372036854775807L) {
            return false;
        } else {
            if (SystemClock.elapsedRealtime() < this.f16547x0) {
                return true;
            }
            this.f16547x0 = -9223372036854775807L;
            return false;
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, p067e.p170j.p171a.p172a.BaseRenderer
    /* renamed from: q */
    public void mo5973q() {
        this.f16517F0 = -1;
        this.f16518G0 = -1;
        this.f16520I0 = -1.0f;
        this.f16516E0 = -1.0f;
        this.f16529R0 = -9223372036854775807L;
        this.f16528Q0 = -9223372036854775807L;
        this.f16530S0 = 0;
        m6063N();
        m6064M();
        this.f16533j0.m6014a();
        this.f16527P0 = null;
        this.f16525N0 = false;
        try {
            super.mo5973q();
        } finally {
            this.f3392g0.m8511a();
            this.f16534k0.m5991a(this.f3392g0);
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, p067e.p170j.p171a.p172a.BaseRenderer
    /* renamed from: r */
    public void mo6019r() {
        super.mo6019r();
        this.f16549z0 = 0;
        this.f16548y0 = SystemClock.elapsedRealtime();
        this.f16514C0 = SystemClock.elapsedRealtime() * 1000;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, p067e.p170j.p171a.p172a.BaseRenderer
    /* renamed from: s */
    public void mo6018s() {
        this.f16547x0 = -9223372036854775807L;
        m6062O();
        super.mo6018s();
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    @CallSuper
    /* renamed from: v */
    public void mo6017v() throws ExoPlaybackException {
        super.mo6017v();
        this.f16513B0 = 0;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /* renamed from: y */
    public boolean mo6016y() {
        return this.f16525N0;
    }

    /* renamed from: d */
    public void m6026d(int i) {
        DecoderCounters dVar = this.f3392g0;
        dVar.f13664g += i;
        this.f16549z0 += i;
        this.f16512A0 += i;
        dVar.f13665h = Math.max(this.f16512A0, dVar.f13665h);
        int i2 = this.f16536m0;
        if (i2 > 0 && this.f16549z0 >= i2) {
            m6062O();
        }
    }

    /* renamed from: b */
    public void m6034b(MediaCodec mediaCodec, int i, long j) {
        m6060Q();
        TraceUtil.m6311a("releaseOutputBuffer");
        mediaCodec.releaseOutputBuffer(i, true);
        TraceUtil.m6312a();
        this.f16514C0 = SystemClock.elapsedRealtime() * 1000;
        this.f3392g0.f13662e++;
        this.f16512A0 = 0;
        m6061P();
    }

    /* JADX WARN: Removed duplicated region for block: B:406:0x0619 A[ADDED_TO_REGION] */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean m6022f(java.lang.String r7) {
        /*
            Method dump skipped, instructions count: 2320
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p067e.p170j.p171a.p172a.p220x0.MediaCodecVideoRenderer.m6022f(java.lang.String):boolean");
    }

    /* renamed from: c */
    public boolean m6029c(long j, long j2) {
        return m6020h(j);
    }

    /* renamed from: c */
    public void m6028c(MediaCodec mediaCodec, int i, long j) {
        TraceUtil.m6311a("skipVideoBuffer");
        mediaCodec.releaseOutputBuffer(i, false);
        TraceUtil.m6312a();
        this.f3392g0.f13663f++;
    }

    /* renamed from: c */
    public final boolean m6027c(MediaCodecInfo aVar) {
        return C4643i0.f16423a >= 23 && !this.f16525N0 && !m6022f(aVar.f14808a) && (!aVar.f14813f || DummySurface.m18861b(this.f16532i0));
    }

    @TargetApi(21)
    /* renamed from: b */
    public void m6033b(MediaCodec mediaCodec, int i, long j, long j2) {
        m6060Q();
        TraceUtil.m6311a("releaseOutputBuffer");
        mediaCodec.releaseOutputBuffer(i, j2);
        TraceUtil.m6312a();
        this.f16514C0 = SystemClock.elapsedRealtime() * 1000;
        this.f3392g0.f13662e++;
        this.f16512A0 = 0;
        m6061P();
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, p067e.p170j.p171a.p172a.BaseRenderer
    /* renamed from: a */
    public void mo6035a(boolean z) throws ExoPlaybackException {
        super.mo6035a(z);
        this.f16526O0 = m8811m().f13359a;
        this.f16525N0 = this.f16526O0 != 0;
        this.f16534k0.m5985b(this.f3392g0);
        this.f16533j0.m6009b();
    }

    /* renamed from: b */
    public static int m6031b(MediaCodecInfo aVar, Format format) {
        if (format.f3251i == -1) {
            return m6038a(aVar, format.f3250h, format.f3255m, format.f3256n);
        }
        int size = format.f3252j.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += format.f3252j.get(i2).length;
        }
        return format.f3251i + i;
    }

    @Override // p067e.p170j.p171a.p172a.BaseRenderer
    /* renamed from: a */
    public void mo5974a(Format[] formatArr, long j) throws ExoPlaybackException {
        if (this.f16529R0 == -9223372036854775807L) {
            this.f16529R0 = j;
        } else {
            int i = this.f16530S0;
            if (i == this.f16538o0.length) {
                C4646o.m6182d("MediaCodecVideoRenderer", "Too many stream changes, so dropping offset: " + this.f16538o0[this.f16530S0 - 1]);
            } else {
                this.f16530S0 = i + 1;
            }
            long[] jArr = this.f16538o0;
            int i2 = this.f16530S0;
            jArr[i2 - 1] = j;
            this.f16539p0[i2 - 1] = this.f16528Q0;
        }
        super.mo5974a(formatArr, j);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, p067e.p170j.p171a.p172a.BaseRenderer
    /* renamed from: a */
    public void mo5977a(long j, boolean z) throws ExoPlaybackException {
        super.mo5977a(j, z);
        m6064M();
        this.f16546w0 = -9223372036854775807L;
        this.f16512A0 = 0;
        this.f16528Q0 = -9223372036854775807L;
        int i = this.f16530S0;
        if (i != 0) {
            this.f16529R0 = this.f16538o0[i - 1];
            this.f16530S0 = 0;
        }
        if (z) {
            m6057T();
        } else {
            this.f16547x0 = -9223372036854775807L;
        }
    }

    @Override // p067e.p170j.p171a.p172a.BaseRenderer, p067e.p170j.p171a.p172a.PlayerMessage.AbstractC4668b
    /* renamed from: a */
    public void mo5939a(int i, @Nullable Object obj) throws ExoPlaybackException {
        if (i == 1) {
            m6045a((Surface) obj);
        } else if (i == 4) {
            this.f16544u0 = ((Integer) obj).intValue();
            MediaCodec w = m19145w();
            if (w != null) {
                w.setVideoScalingMode(this.f16544u0);
            }
        } else if (i == 6) {
            this.f16531T0 = (VideoFrameMetadataListener) obj;
        } else {
            super.mo5939a(i, obj);
        }
    }

    /* renamed from: a */
    public final void m6045a(Surface surface) throws ExoPlaybackException {
        if (surface == null) {
            Surface surface2 = this.f16543t0;
            if (surface2 != null) {
                surface = surface2;
            } else {
                MediaCodecInfo x = m19144x();
                if (x != null && m6027c(x)) {
                    this.f16543t0 = DummySurface.m18862a(this.f16532i0, x.f14813f);
                    surface = this.f16543t0;
                }
            }
        }
        if (this.f16542s0 != surface) {
            this.f16542s0 = surface;
            int state = getState();
            if (state == 1 || state == 2) {
                MediaCodec w = m19145w();
                if (C4643i0.f16423a < 23 || w == null || surface == null || this.f16541r0) {
                    mo6065G();
                    m19175B();
                } else {
                    m6048a(w, surface);
                }
            }
            if (surface == null || surface == this.f16543t0) {
                m6063N();
                m6064M();
                return;
            }
            m6058S();
            m6064M();
            if (state == 2) {
                m6057T();
            }
        } else if (surface != null && surface != this.f16543t0) {
            m6058S();
            m6059R();
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /* renamed from: a */
    public boolean mo6042a(MediaCodecInfo aVar) {
        return this.f16542s0 != null || m6027c(aVar);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /* renamed from: a */
    public void mo6041a(MediaCodecInfo aVar, MediaCodec mediaCodec, Format format, MediaCrypto mediaCrypto, float f) throws MediaCodecUtil.DecoderQueryException {
        this.f16540q0 = m6039a(aVar, format, m8809o());
        MediaFormat a = m6044a(format, this.f16540q0, f, this.f16537n0, this.f16526O0);
        if (this.f16542s0 == null) {
            Assertions.m6341b(m6027c(aVar));
            if (this.f16543t0 == null) {
                this.f16543t0 = DummySurface.m18862a(this.f16532i0, aVar.f14813f);
            }
            this.f16542s0 = this.f16543t0;
        }
        mediaCodec.configure(a, this.f16542s0, mediaCrypto, 0);
        if (C4643i0.f16423a >= 23 && this.f16525N0) {
            this.f16527P0 = new C4660c(mediaCodec);
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /* renamed from: a */
    public int mo6047a(MediaCodec mediaCodec, MediaCodecInfo aVar, Format format, Format format2) {
        if (!aVar.m7780a(format, format2, true)) {
            return 0;
        }
        int i = format2.f3255m;
        C4659b bVar = this.f16540q0;
        if (i > bVar.f16550a || format2.f3256n > bVar.f16551b || m6031b(aVar, format2) > this.f16540q0.f16552c) {
            return 0;
        }
        return format.m19251b(format2) ? 1 : 3;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /* renamed from: a */
    public float mo6055a(float f, Format format, Format[] formatArr) {
        float f2 = -1.0f;
        for (Format format2 : formatArr) {
            float f3 = format2.f3257o;
            if (f3 != -1.0f) {
                f2 = Math.max(f2, f3);
            }
        }
        if (f2 == -1.0f) {
            return -1.0f;
        }
        return f2 * f;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /* renamed from: a */
    public void mo6036a(String str, long j, long j2) {
        this.f16534k0.m5990a(str, j, j2);
        this.f16541r0 = m6022f(str);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    @CallSuper
    /* renamed from: a */
    public void mo6043a(DecoderInputBuffer eVar) {
        this.f16513B0++;
        this.f16528Q0 = Math.max(eVar.f13669e, this.f16528Q0);
        if (C4643i0.f16423a < 23 && this.f16525N0) {
            m6023f(eVar.f13669e);
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /* renamed from: a */
    public void mo6049a(MediaCodec mediaCodec, MediaFormat mediaFormat) {
        int i;
        int i2;
        boolean z = mediaFormat.containsKey("crop-right") && mediaFormat.containsKey("crop-left") && mediaFormat.containsKey("crop-bottom") && mediaFormat.containsKey("crop-top");
        if (z) {
            i = (mediaFormat.getInteger("crop-right") - mediaFormat.getInteger("crop-left")) + 1;
        } else {
            i = mediaFormat.getInteger("width");
        }
        if (z) {
            i2 = (mediaFormat.getInteger("crop-bottom") - mediaFormat.getInteger("crop-top")) + 1;
        } else {
            i2 = mediaFormat.getInteger("height");
        }
        m6052a(mediaCodec, i, i2);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /* renamed from: a */
    public boolean mo6054a(long j, long j2, MediaCodec mediaCodec, ByteBuffer byteBuffer, int i, int i2, long j3, boolean z, Format format) throws ExoPlaybackException {
        if (this.f16546w0 == -9223372036854775807L) {
            this.f16546w0 = j;
        }
        long j4 = j3 - this.f16529R0;
        if (z) {
            m6028c(mediaCodec, i, j4);
            return true;
        }
        long j5 = j3 - j;
        if (this.f16542s0 != this.f16543t0) {
            long elapsedRealtime = SystemClock.elapsedRealtime() * 1000;
            boolean z2 = getState() == 2;
            if (!this.f16545v0 || (z2 && m6024e(j5, elapsedRealtime - this.f16514C0))) {
                long nanoTime = System.nanoTime();
                m6053a(j4, nanoTime, format);
                if (C4643i0.f16423a >= 21) {
                    m6033b(mediaCodec, i, j4, nanoTime);
                    return true;
                }
                m6034b(mediaCodec, i, j4);
                return true;
            }
            if (z2 && j != this.f16546w0) {
                long nanoTime2 = System.nanoTime();
                long a = this.f16533j0.m6013a(j3, ((j5 - (elapsedRealtime - j2)) * 1000) + nanoTime2);
                long j6 = (a - nanoTime2) / 1000;
                if (m6029c(j6, j2) && m6050a(mediaCodec, i, j4, j)) {
                    return false;
                }
                if (m6025d(j6, j2)) {
                    m6051a(mediaCodec, i, j4);
                    return true;
                } else if (C4643i0.f16423a >= 21) {
                    if (j6 < 50000) {
                        m6053a(j4, a, format);
                        m6033b(mediaCodec, i, j4, a);
                        return true;
                    }
                } else if (j6 < 30000) {
                    if (j6 > 11000) {
                        try {
                            Thread.sleep((j6 - 10000) / 1000);
                        } catch (InterruptedException unused) {
                            Thread.currentThread().interrupt();
                            return false;
                        }
                    }
                    m6053a(j4, a, format);
                    m6034b(mediaCodec, i, j4);
                    return true;
                }
            }
            return false;
        } else if (!m6021g(j5)) {
            return false;
        } else {
            m6028c(mediaCodec, i, j4);
            return true;
        }
    }

    /* renamed from: a */
    public final void m6052a(MediaCodec mediaCodec, int i, int i2) {
        this.f16517F0 = i;
        this.f16518G0 = i2;
        this.f16520I0 = this.f16516E0;
        if (C4643i0.f16423a >= 21) {
            int i3 = this.f16515D0;
            if (i3 == 90 || i3 == 270) {
                int i4 = this.f16517F0;
                this.f16517F0 = this.f16518G0;
                this.f16518G0 = i4;
                this.f16520I0 = 1.0f / this.f16520I0;
            }
        } else {
            this.f16519H0 = this.f16515D0;
        }
        mediaCodec.setVideoScalingMode(this.f16544u0);
    }

    /* renamed from: a */
    public final void m6053a(long j, long j2, Format format) {
        VideoFrameMetadataListener kVar = this.f16531T0;
        if (kVar != null) {
            kVar.mo6015a(j, j2, format);
        }
    }

    /* renamed from: a */
    public void m6051a(MediaCodec mediaCodec, int i, long j) {
        TraceUtil.m6311a("dropVideoBuffer");
        mediaCodec.releaseOutputBuffer(i, false);
        TraceUtil.m6312a();
        m6026d(1);
    }

    /* renamed from: a */
    public boolean m6050a(MediaCodec mediaCodec, int i, long j, long j2) throws ExoPlaybackException {
        int b = m8820b(j2);
        if (b == 0) {
            return false;
        }
        this.f3392g0.f13666i++;
        m6026d(this.f16513B0 + b);
        mo6017v();
        return true;
    }

    @TargetApi(23)
    /* renamed from: a */
    public static void m6048a(MediaCodec mediaCodec, Surface surface) {
        mediaCodec.setOutputSurface(surface);
    }

    @TargetApi(21)
    /* renamed from: a */
    public static void m6046a(MediaFormat mediaFormat, int i) {
        mediaFormat.setFeatureEnabled("tunneled-playback", true);
        mediaFormat.setInteger("audio-session-id", i);
    }

    @SuppressLint({"InlinedApi"})
    /* renamed from: a */
    public MediaFormat m6044a(Format format, C4659b bVar, float f, boolean z, int i) {
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", format.f3250h);
        mediaFormat.setInteger("width", format.f3255m);
        mediaFormat.setInteger("height", format.f3256n);
        MediaFormatUtil.m7760a(mediaFormat, format.f3252j);
        MediaFormatUtil.m7763a(mediaFormat, "frame-rate", format.f3257o);
        MediaFormatUtil.m7762a(mediaFormat, "rotation-degrees", format.f3258p);
        MediaFormatUtil.m7764a(mediaFormat, format.f3262t);
        mediaFormat.setInteger("max-width", bVar.f16550a);
        mediaFormat.setInteger("max-height", bVar.f16551b);
        MediaFormatUtil.m7762a(mediaFormat, "max-input-size", bVar.f16552c);
        if (C4643i0.f16423a >= 23) {
            mediaFormat.setInteger(Progress.PRIORITY, 0);
            if (f != -1.0f) {
                mediaFormat.setFloat("operating-rate", f);
            }
        }
        if (z) {
            mediaFormat.setInteger("no-post-process", 1);
            mediaFormat.setInteger("auto-frc", 0);
        }
        if (i != 0) {
            m6046a(mediaFormat, i);
        }
        return mediaFormat;
    }

    /* renamed from: a */
    public C4659b m6039a(MediaCodecInfo aVar, Format format, Format[] formatArr) throws MediaCodecUtil.DecoderQueryException {
        int a;
        int i = format.f3255m;
        int i2 = format.f3256n;
        int b = m6031b(aVar, format);
        if (formatArr.length == 1) {
            if (!(b == -1 || (a = m6038a(aVar, format.f3250h, format.f3255m, format.f3256n)) == -1)) {
                b = Math.min((int) (b * 1.5f), a);
            }
            return new C4659b(i, i2, b);
        }
        int i3 = i2;
        int i4 = b;
        boolean z = false;
        int i5 = i;
        for (Format format2 : formatArr) {
            if (aVar.m7780a(format, format2, false)) {
                z |= format2.f3255m == -1 || format2.f3256n == -1;
                i5 = Math.max(i5, format2.f3255m);
                i3 = Math.max(i3, format2.f3256n);
                i4 = Math.max(i4, m6031b(aVar, format2));
            }
        }
        if (z) {
            C4646o.m6182d("MediaCodecVideoRenderer", "Resolutions unknown. Codec max resolution: " + i5 + "x" + i3);
            Point a2 = m6040a(aVar, format);
            if (a2 != null) {
                i5 = Math.max(i5, a2.x);
                i3 = Math.max(i3, a2.y);
                i4 = Math.max(i4, m6038a(aVar, format.f3250h, i5, i3));
                C4646o.m6182d("MediaCodecVideoRenderer", "Codec max resolution adjusted to: " + i5 + "x" + i3);
            }
        }
        return new C4659b(i5, i3, i4);
    }

    /* renamed from: a */
    public static Point m6040a(MediaCodecInfo aVar, Format format) throws MediaCodecUtil.DecoderQueryException {
        int[] iArr;
        boolean z = format.f3256n > format.f3255m;
        int i = z ? format.f3256n : format.f3255m;
        int i2 = z ? format.f3255m : format.f3256n;
        float f = i2 / i;
        for (int i3 : f16509U0) {
            int i4 = (int) (i3 * f);
            if (i3 <= i || i4 <= i2) {
                break;
            }
            if (C4643i0.f16423a >= 21) {
                int i5 = z ? i4 : i3;
                if (!z) {
                    i3 = i4;
                }
                Point a = aVar.m7785a(i5, i3);
                if (aVar.m7784a(a.x, a.y, format.f3257o)) {
                    return a;
                }
            } else {
                int a2 = C4643i0.m6284a(i3, 16) * 16;
                int a3 = C4643i0.m6284a(i4, 16) * 16;
                if (a2 * a3 <= MediaCodecUtil.m19134b()) {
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

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: a */
    public static int m6038a(MediaCodecInfo aVar, String str, int i, int i2) {
        char c;
        int i3;
        if (i == -1 || i2 == -1) {
            return -1;
        }
        int i4 = 4;
        switch (str.hashCode()) {
            case -1664118616:
                if (str.equals("video/3gpp")) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case -1662541442:
                if (str.equals("video/hevc")) {
                    c = 4;
                    break;
                }
                c = 65535;
                break;
            case 1187890754:
                if (str.equals("video/mp4v-es")) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case 1331836730:
                if (str.equals("video/avc")) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case 1599127256:
                if (str.equals("video/x-vnd.on2.vp8")) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            case 1599127257:
                if (str.equals("video/x-vnd.on2.vp9")) {
                    c = 5;
                    break;
                }
                c = 65535;
                break;
            default:
                c = 65535;
                break;
        }
        if (!(c == 0 || c == 1)) {
            if (c != 2) {
                if (c != 3) {
                    if (c != 4 && c != 5) {
                        return -1;
                    }
                    i3 = i * i2;
                    return (i3 * 3) / (i4 * 2);
                }
            } else if ("BRAVIA 4K 2015".equals(C4643i0.f16426d) || ("Amazon".equals(C4643i0.f16425c) && ("KFSOWI".equals(C4643i0.f16426d) || ("AFTS".equals(C4643i0.f16426d) && aVar.f14813f)))) {
                return -1;
            } else {
                i3 = C4643i0.m6284a(i, 16) * C4643i0.m6284a(i2, 16) * 16 * 16;
                i4 = 2;
                return (i3 * 3) / (i4 * 2);
            }
        }
        i3 = i * i2;
        i4 = 2;
        return (i3 * 3) / (i4 * 2);
    }
}
