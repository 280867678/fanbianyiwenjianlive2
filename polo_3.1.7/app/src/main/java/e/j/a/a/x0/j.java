package e.j.a.a.x0;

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
import e.j.a.a.j0.d;
import e.j.a.a.k0.n;
import e.j.a.a.w0.e;
import e.j.a.a.w0.g0;
import e.j.a.a.w0.i0;
import e.j.a.a.w0.r;
import e.j.a.a.x0.o;
import java.nio.ByteBuffer;
import java.util.List;

/* compiled from: MediaCodecVideoRenderer.java */
@TargetApi(16)
/* loaded from: classes.dex */
public class j extends MediaCodecRenderer {
    public static final int[] U0 = {1920, 1600, 1440, 1280, 960, 854, 640, 540, 480};
    public static boolean V0;
    public static boolean W0;
    public int A0;
    public int B0;
    public long C0;
    public int D0;
    public int H0;
    public int J0;
    public int K0;
    public int L0;
    public float M0;
    public boolean N0;
    public int O0;
    public c P0;
    public int S0;
    @Nullable
    public k T0;
    public final Context i0;
    public final l j0;
    public final o.a k0;
    public final long l0;
    public final int m0;
    public b q0;
    public boolean r0;
    public Surface s0;
    public Surface t0;
    public boolean v0;
    public long w0;
    public long y0;
    public int z0;
    public final boolean n0 = U();
    public final long[] o0 = new long[10];
    public final long[] p0 = new long[10];
    public long R0 = -9223372036854775807L;
    public long Q0 = -9223372036854775807L;
    public long x0 = -9223372036854775807L;
    public int F0 = -1;
    public int G0 = -1;
    public float I0 = -1.0f;
    public float E0 = -1.0f;
    public int u0 = 1;

    /* compiled from: MediaCodecVideoRenderer.java */
    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        public final int f10941a;

        /* renamed from: b  reason: collision with root package name */
        public final int f10942b;

        /* renamed from: c  reason: collision with root package name */
        public final int f10943c;

        public b(int i2, int i3, int i4) {
            this.f10941a = i2;
            this.f10942b = i3;
            this.f10943c = i4;
        }
    }

    /* compiled from: MediaCodecVideoRenderer.java */
    @TargetApi(23)
    /* loaded from: classes.dex */
    public final class c implements MediaCodec.OnFrameRenderedListener {
        @Override // android.media.MediaCodec.OnFrameRenderedListener
        public void onFrameRendered(@NonNull MediaCodec mediaCodec, long j, long j2) {
            j jVar = j.this;
            if (this == jVar.P0) {
                jVar.f(j);
            }
        }

        public c(MediaCodec mediaCodec) {
            mediaCodec.setOnFrameRenderedListener(this, new Handler());
        }
    }

    public j(Context context, e.j.a.a.n0.b bVar, long j, @Nullable e.j.a.a.k0.j<n> jVar, boolean z, @Nullable Handler handler, @Nullable o oVar, int i2) {
        super(2, bVar, jVar, z, 30.0f);
        this.l0 = j;
        this.m0 = i2;
        this.i0 = context.getApplicationContext();
        this.j0 = new l(this.i0);
        this.k0 = new o.a(handler, oVar);
        N();
    }

    public static boolean U() {
        return "NVIDIA".equals(i0.f10862c);
    }

    public static boolean g(long j) {
        return j < -30000;
    }

    public static boolean h(long j) {
        return j < -500000;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    @CallSuper
    public void G() {
        try {
            super.G();
        } finally {
            this.B0 = 0;
            Surface surface = this.t0;
            if (surface != null) {
                if (this.s0 == surface) {
                    this.s0 = null;
                }
                this.t0.release();
                this.t0 = null;
            }
        }
    }

    public final void M() {
        MediaCodec w;
        this.v0 = false;
        if (i0.f10860a >= 23 && this.N0 && (w = w()) != null) {
            this.P0 = new c(w);
        }
    }

    public final void N() {
        this.J0 = -1;
        this.K0 = -1;
        this.M0 = -1.0f;
        this.L0 = -1;
    }

    public final void O() {
        if (this.z0 > 0) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            this.k0.a(this.z0, elapsedRealtime - this.y0);
            this.z0 = 0;
            this.y0 = elapsedRealtime;
        }
    }

    public void P() {
        if (!this.v0) {
            this.v0 = true;
            this.k0.b(this.s0);
        }
    }

    public final void Q() {
        if (this.F0 != -1 || this.G0 != -1) {
            if (this.J0 != this.F0 || this.K0 != this.G0 || this.L0 != this.H0 || this.M0 != this.I0) {
                this.k0.b(this.F0, this.G0, this.H0, this.I0);
                this.J0 = this.F0;
                this.K0 = this.G0;
                this.L0 = this.H0;
                this.M0 = this.I0;
            }
        }
    }

    public final void R() {
        if (this.v0) {
            this.k0.b(this.s0);
        }
    }

    public final void S() {
        if (this.J0 != -1 || this.K0 != -1) {
            this.k0.b(this.J0, this.K0, this.L0, this.M0);
        }
    }

    public final void T() {
        this.x0 = this.l0 > 0 ? SystemClock.elapsedRealtime() + this.l0 : -9223372036854775807L;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    public int a(e.j.a.a.n0.b bVar, e.j.a.a.k0.j<n> jVar, Format format) throws MediaCodecUtil.DecoderQueryException {
        boolean z;
        int i2 = 0;
        if (!r.l(format.f2379h)) {
            return 0;
        }
        DrmInitData drmInitData = format.k;
        if (drmInitData != null) {
            z = false;
            for (int i3 = 0; i3 < drmInitData.f2414e; i3++) {
                z |= drmInitData.a(i3).f2420g;
            }
        } else {
            z = false;
        }
        List<e.j.a.a.n0.a> a2 = bVar.a(format.f2379h, z);
        if (a2.isEmpty()) {
            return (!z || bVar.a(format.f2379h, false).isEmpty()) ? 1 : 2;
        }
        if (!e.j.a.a.c.a(jVar, drmInitData)) {
            return 2;
        }
        e.j.a.a.n0.a aVar = a2.get(0);
        boolean a3 = aVar.a(format);
        int i4 = aVar.b(format) ? 16 : 8;
        if (aVar.f9792e) {
            i2 = 32;
        }
        return (a3 ? 4 : 3) | i4 | i2;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    public void b(Format format) throws ExoPlaybackException {
        super.b(format);
        this.k0.a(format);
        this.E0 = format.q;
        this.D0 = format.p;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    @CallSuper
    public void c(long j) {
        this.B0--;
        while (true) {
            int i2 = this.S0;
            if (i2 != 0 && j >= this.p0[0]) {
                long[] jArr = this.o0;
                this.R0 = jArr[0];
                this.S0 = i2 - 1;
                System.arraycopy(jArr, 1, jArr, 0, this.S0);
                long[] jArr2 = this.p0;
                System.arraycopy(jArr2, 1, jArr2, 0, this.S0);
            } else {
                return;
            }
        }
    }

    public boolean d(long j, long j2) {
        return g(j);
    }

    public boolean e(long j, long j2) {
        return g(j) && j2 > 100000;
    }

    public void f(long j) {
        Format e2 = e(j);
        if (e2 != null) {
            a(w(), e2.m, e2.n);
        }
        Q();
        P();
        c(j);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, e.j.a.a.a0
    public boolean isReady() {
        Surface surface;
        if (super.isReady() && (this.v0 || (((surface = this.t0) != null && this.s0 == surface) || w() == null || this.N0))) {
            this.x0 = -9223372036854775807L;
            return true;
        } else if (this.x0 == -9223372036854775807L) {
            return false;
        } else {
            if (SystemClock.elapsedRealtime() < this.x0) {
                return true;
            }
            this.x0 = -9223372036854775807L;
            return false;
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, e.j.a.a.c
    public void q() {
        this.F0 = -1;
        this.G0 = -1;
        this.I0 = -1.0f;
        this.E0 = -1.0f;
        this.R0 = -9223372036854775807L;
        this.Q0 = -9223372036854775807L;
        this.S0 = 0;
        N();
        M();
        this.j0.a();
        this.P0 = null;
        this.N0 = false;
        try {
            super.q();
        } finally {
            this.g0.a();
            this.k0.a(this.g0);
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, e.j.a.a.c
    public void r() {
        super.r();
        this.z0 = 0;
        this.y0 = SystemClock.elapsedRealtime();
        this.C0 = SystemClock.elapsedRealtime() * 1000;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, e.j.a.a.c
    public void s() {
        this.x0 = -9223372036854775807L;
        O();
        super.s();
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    @CallSuper
    public void v() throws ExoPlaybackException {
        super.v();
        this.B0 = 0;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    public boolean y() {
        return this.N0;
    }

    public void d(int i2) {
        d dVar = this.g0;
        dVar.f9092g += i2;
        this.z0 += i2;
        this.A0 += i2;
        dVar.f9093h = Math.max(this.A0, dVar.f9093h);
        int i3 = this.m0;
        if (i3 > 0 && this.z0 >= i3) {
            O();
        }
    }

    public void b(MediaCodec mediaCodec, int i2, long j) {
        Q();
        g0.a("releaseOutputBuffer");
        mediaCodec.releaseOutputBuffer(i2, true);
        g0.a();
        this.C0 = SystemClock.elapsedRealtime() * 1000;
        this.g0.f9090e++;
        this.A0 = 0;
        P();
    }

    /* JADX WARN: Removed duplicated region for block: B:406:0x0619 A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean f(java.lang.String r7) {
        /*
            Method dump skipped, instructions count: 2320
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: e.j.a.a.x0.j.f(java.lang.String):boolean");
    }

    public boolean c(long j, long j2) {
        return h(j);
    }

    public void c(MediaCodec mediaCodec, int i2, long j) {
        g0.a("skipVideoBuffer");
        mediaCodec.releaseOutputBuffer(i2, false);
        g0.a();
        this.g0.f9091f++;
    }

    public final boolean c(e.j.a.a.n0.a aVar) {
        return i0.f10860a >= 23 && !this.N0 && !f(aVar.f9788a) && (!aVar.f9793f || DummySurface.b(this.i0));
    }

    @TargetApi(21)
    public void b(MediaCodec mediaCodec, int i2, long j, long j2) {
        Q();
        g0.a("releaseOutputBuffer");
        mediaCodec.releaseOutputBuffer(i2, j2);
        g0.a();
        this.C0 = SystemClock.elapsedRealtime() * 1000;
        this.g0.f9090e++;
        this.A0 = 0;
        P();
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, e.j.a.a.c
    public void a(boolean z) throws ExoPlaybackException {
        super.a(z);
        this.O0 = m().f8877a;
        this.N0 = this.O0 != 0;
        this.k0.b(this.g0);
        this.j0.b();
    }

    public static int b(e.j.a.a.n0.a aVar, Format format) {
        if (format.f2380i == -1) {
            return a(aVar, format.f2379h, format.m, format.n);
        }
        int size = format.j.size();
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            i2 += format.j.get(i3).length;
        }
        return format.f2380i + i2;
    }

    @Override // e.j.a.a.c
    public void a(Format[] formatArr, long j) throws ExoPlaybackException {
        if (this.R0 == -9223372036854775807L) {
            this.R0 = j;
        } else {
            int i2 = this.S0;
            if (i2 == this.o0.length) {
                e.j.a.a.w0.o.d("MediaCodecVideoRenderer", "Too many stream changes, so dropping offset: " + this.o0[this.S0 - 1]);
            } else {
                this.S0 = i2 + 1;
            }
            long[] jArr = this.o0;
            int i3 = this.S0;
            jArr[i3 - 1] = j;
            this.p0[i3 - 1] = this.Q0;
        }
        super.a(formatArr, j);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, e.j.a.a.c
    public void a(long j, boolean z) throws ExoPlaybackException {
        super.a(j, z);
        M();
        this.w0 = -9223372036854775807L;
        this.A0 = 0;
        this.Q0 = -9223372036854775807L;
        int i2 = this.S0;
        if (i2 != 0) {
            this.R0 = this.o0[i2 - 1];
            this.S0 = 0;
        }
        if (z) {
            T();
        } else {
            this.x0 = -9223372036854775807L;
        }
    }

    @Override // e.j.a.a.c, e.j.a.a.y.b
    public void a(int i2, @Nullable Object obj) throws ExoPlaybackException {
        if (i2 == 1) {
            a((Surface) obj);
        } else if (i2 == 4) {
            this.u0 = ((Integer) obj).intValue();
            MediaCodec w = w();
            if (w != null) {
                w.setVideoScalingMode(this.u0);
            }
        } else if (i2 == 6) {
            this.T0 = (k) obj;
        } else {
            super.a(i2, obj);
        }
    }

    public final void a(Surface surface) throws ExoPlaybackException {
        if (surface == null) {
            Surface surface2 = this.t0;
            if (surface2 != null) {
                surface = surface2;
            } else {
                e.j.a.a.n0.a x = x();
                if (x != null && c(x)) {
                    this.t0 = DummySurface.a(this.i0, x.f9793f);
                    surface = this.t0;
                }
            }
        }
        if (this.s0 != surface) {
            this.s0 = surface;
            int state = getState();
            if (state == 1 || state == 2) {
                MediaCodec w = w();
                if (i0.f10860a < 23 || w == null || surface == null || this.r0) {
                    G();
                    B();
                } else {
                    a(w, surface);
                }
            }
            if (surface == null || surface == this.t0) {
                N();
                M();
                return;
            }
            S();
            M();
            if (state == 2) {
                T();
            }
        } else if (surface != null && surface != this.t0) {
            S();
            R();
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    public boolean a(e.j.a.a.n0.a aVar) {
        return this.s0 != null || c(aVar);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    public void a(e.j.a.a.n0.a aVar, MediaCodec mediaCodec, Format format, MediaCrypto mediaCrypto, float f2) throws MediaCodecUtil.DecoderQueryException {
        this.q0 = a(aVar, format, o());
        MediaFormat a2 = a(format, this.q0, f2, this.n0, this.O0);
        if (this.s0 == null) {
            e.b(c(aVar));
            if (this.t0 == null) {
                this.t0 = DummySurface.a(this.i0, aVar.f9793f);
            }
            this.s0 = this.t0;
        }
        mediaCodec.configure(a2, this.s0, mediaCrypto, 0);
        if (i0.f10860a >= 23 && this.N0) {
            this.P0 = new c(mediaCodec);
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    public int a(MediaCodec mediaCodec, e.j.a.a.n0.a aVar, Format format, Format format2) {
        if (!aVar.a(format, format2, true)) {
            return 0;
        }
        int i2 = format2.m;
        b bVar = this.q0;
        if (i2 > bVar.f10941a || format2.n > bVar.f10942b || b(aVar, format2) > this.q0.f10943c) {
            return 0;
        }
        return format.b(format2) ? 1 : 3;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    public float a(float f2, Format format, Format[] formatArr) {
        float f3 = -1.0f;
        for (Format format2 : formatArr) {
            float f4 = format2.o;
            if (f4 != -1.0f) {
                f3 = Math.max(f3, f4);
            }
        }
        if (f3 == -1.0f) {
            return -1.0f;
        }
        return f3 * f2;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    public void a(String str, long j, long j2) {
        this.k0.a(str, j, j2);
        this.r0 = f(str);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    @CallSuper
    public void a(e.j.a.a.j0.e eVar) {
        this.B0++;
        this.Q0 = Math.max(eVar.f9097e, this.Q0);
        if (i0.f10860a < 23 && this.N0) {
            f(eVar.f9097e);
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    public void a(MediaCodec mediaCodec, MediaFormat mediaFormat) {
        int i2;
        int i3;
        boolean z = mediaFormat.containsKey("crop-right") && mediaFormat.containsKey("crop-left") && mediaFormat.containsKey("crop-bottom") && mediaFormat.containsKey("crop-top");
        if (z) {
            i2 = (mediaFormat.getInteger("crop-right") - mediaFormat.getInteger("crop-left")) + 1;
        } else {
            i2 = mediaFormat.getInteger("width");
        }
        if (z) {
            i3 = (mediaFormat.getInteger("crop-bottom") - mediaFormat.getInteger("crop-top")) + 1;
        } else {
            i3 = mediaFormat.getInteger("height");
        }
        a(mediaCodec, i2, i3);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    public boolean a(long j, long j2, MediaCodec mediaCodec, ByteBuffer byteBuffer, int i2, int i3, long j3, boolean z, Format format) throws ExoPlaybackException {
        if (this.w0 == -9223372036854775807L) {
            this.w0 = j;
        }
        long j4 = j3 - this.R0;
        if (z) {
            c(mediaCodec, i2, j4);
            return true;
        }
        long j5 = j3 - j;
        if (this.s0 != this.t0) {
            long elapsedRealtime = SystemClock.elapsedRealtime() * 1000;
            boolean z2 = getState() == 2;
            if (!this.v0 || (z2 && e(j5, elapsedRealtime - this.C0))) {
                long nanoTime = System.nanoTime();
                a(j4, nanoTime, format);
                if (i0.f10860a >= 21) {
                    b(mediaCodec, i2, j4, nanoTime);
                    return true;
                }
                b(mediaCodec, i2, j4);
                return true;
            }
            if (z2 && j != this.w0) {
                long nanoTime2 = System.nanoTime();
                long a2 = this.j0.a(j3, ((j5 - (elapsedRealtime - j2)) * 1000) + nanoTime2);
                long j6 = (a2 - nanoTime2) / 1000;
                if (c(j6, j2) && a(mediaCodec, i2, j4, j)) {
                    return false;
                }
                if (d(j6, j2)) {
                    a(mediaCodec, i2, j4);
                    return true;
                } else if (i0.f10860a >= 21) {
                    if (j6 < 50000) {
                        a(j4, a2, format);
                        b(mediaCodec, i2, j4, a2);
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
                    a(j4, a2, format);
                    b(mediaCodec, i2, j4);
                    return true;
                }
            }
            return false;
        } else if (!g(j5)) {
            return false;
        } else {
            c(mediaCodec, i2, j4);
            return true;
        }
    }

    public final void a(MediaCodec mediaCodec, int i2, int i3) {
        this.F0 = i2;
        this.G0 = i3;
        this.I0 = this.E0;
        if (i0.f10860a >= 21) {
            int i4 = this.D0;
            if (i4 == 90 || i4 == 270) {
                int i5 = this.F0;
                this.F0 = this.G0;
                this.G0 = i5;
                this.I0 = 1.0f / this.I0;
            }
        } else {
            this.H0 = this.D0;
        }
        mediaCodec.setVideoScalingMode(this.u0);
    }

    public final void a(long j, long j2, Format format) {
        k kVar = this.T0;
        if (kVar != null) {
            kVar.a(j, j2, format);
        }
    }

    public void a(MediaCodec mediaCodec, int i2, long j) {
        g0.a("dropVideoBuffer");
        mediaCodec.releaseOutputBuffer(i2, false);
        g0.a();
        d(1);
    }

    public boolean a(MediaCodec mediaCodec, int i2, long j, long j2) throws ExoPlaybackException {
        int b2 = b(j2);
        if (b2 == 0) {
            return false;
        }
        this.g0.f9094i++;
        d(this.B0 + b2);
        v();
        return true;
    }

    @TargetApi(23)
    public static void a(MediaCodec mediaCodec, Surface surface) {
        mediaCodec.setOutputSurface(surface);
    }

    @TargetApi(21)
    public static void a(MediaFormat mediaFormat, int i2) {
        mediaFormat.setFeatureEnabled("tunneled-playback", true);
        mediaFormat.setInteger("audio-session-id", i2);
    }

    @SuppressLint({"InlinedApi"})
    public MediaFormat a(Format format, b bVar, float f2, boolean z, int i2) {
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", format.f2379h);
        mediaFormat.setInteger("width", format.m);
        mediaFormat.setInteger("height", format.n);
        e.j.a.a.n0.c.a(mediaFormat, format.j);
        e.j.a.a.n0.c.a(mediaFormat, "frame-rate", format.o);
        e.j.a.a.n0.c.a(mediaFormat, "rotation-degrees", format.p);
        e.j.a.a.n0.c.a(mediaFormat, format.t);
        mediaFormat.setInteger("max-width", bVar.f10941a);
        mediaFormat.setInteger("max-height", bVar.f10942b);
        e.j.a.a.n0.c.a(mediaFormat, "max-input-size", bVar.f10943c);
        if (i0.f10860a >= 23) {
            mediaFormat.setInteger(Progress.PRIORITY, 0);
            if (f2 != -1.0f) {
                mediaFormat.setFloat("operating-rate", f2);
            }
        }
        if (z) {
            mediaFormat.setInteger("no-post-process", 1);
            mediaFormat.setInteger("auto-frc", 0);
        }
        if (i2 != 0) {
            a(mediaFormat, i2);
        }
        return mediaFormat;
    }

    public b a(e.j.a.a.n0.a aVar, Format format, Format[] formatArr) throws MediaCodecUtil.DecoderQueryException {
        int a2;
        int i2 = format.m;
        int i3 = format.n;
        int b2 = b(aVar, format);
        if (formatArr.length == 1) {
            if (!(b2 == -1 || (a2 = a(aVar, format.f2379h, format.m, format.n)) == -1)) {
                b2 = Math.min((int) (b2 * 1.5f), a2);
            }
            return new b(i2, i3, b2);
        }
        int i4 = i3;
        int i5 = b2;
        boolean z = false;
        int i6 = i2;
        for (Format format2 : formatArr) {
            if (aVar.a(format, format2, false)) {
                z |= format2.m == -1 || format2.n == -1;
                i6 = Math.max(i6, format2.m);
                i4 = Math.max(i4, format2.n);
                i5 = Math.max(i5, b(aVar, format2));
            }
        }
        if (z) {
            e.j.a.a.w0.o.d("MediaCodecVideoRenderer", "Resolutions unknown. Codec max resolution: " + i6 + "x" + i4);
            Point a3 = a(aVar, format);
            if (a3 != null) {
                i6 = Math.max(i6, a3.x);
                i4 = Math.max(i4, a3.y);
                i5 = Math.max(i5, a(aVar, format.f2379h, i6, i4));
                e.j.a.a.w0.o.d("MediaCodecVideoRenderer", "Codec max resolution adjusted to: " + i6 + "x" + i4);
            }
        }
        return new b(i6, i4, i5);
    }

    public static Point a(e.j.a.a.n0.a aVar, Format format) throws MediaCodecUtil.DecoderQueryException {
        int[] iArr;
        boolean z = format.n > format.m;
        int i2 = z ? format.n : format.m;
        int i3 = z ? format.m : format.n;
        float f2 = i3 / i2;
        for (int i4 : U0) {
            int i5 = (int) (i4 * f2);
            if (i4 <= i2 || i5 <= i3) {
                break;
            }
            if (i0.f10860a >= 21) {
                int i6 = z ? i5 : i4;
                if (!z) {
                    i4 = i5;
                }
                Point a2 = aVar.a(i6, i4);
                if (aVar.a(a2.x, a2.y, format.o)) {
                    return a2;
                }
            } else {
                int a3 = i0.a(i4, 16) * 16;
                int a4 = i0.a(i5, 16) * 16;
                if (a3 * a4 <= MediaCodecUtil.b()) {
                    int i7 = z ? a4 : a3;
                    if (z) {
                        a4 = a3;
                    }
                    return new Point(i7, a4);
                }
            }
        }
        return null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static int a(e.j.a.a.n0.a aVar, String str, int i2, int i3) {
        char c2;
        int i4;
        if (i2 == -1 || i3 == -1) {
            return -1;
        }
        int i5 = 4;
        switch (str.hashCode()) {
            case -1664118616:
                if (str.equals("video/3gpp")) {
                    c2 = 0;
                    break;
                }
                c2 = 65535;
                break;
            case -1662541442:
                if (str.equals("video/hevc")) {
                    c2 = 4;
                    break;
                }
                c2 = 65535;
                break;
            case 1187890754:
                if (str.equals("video/mp4v-es")) {
                    c2 = 1;
                    break;
                }
                c2 = 65535;
                break;
            case 1331836730:
                if (str.equals("video/avc")) {
                    c2 = 2;
                    break;
                }
                c2 = 65535;
                break;
            case 1599127256:
                if (str.equals("video/x-vnd.on2.vp8")) {
                    c2 = 3;
                    break;
                }
                c2 = 65535;
                break;
            case 1599127257:
                if (str.equals("video/x-vnd.on2.vp9")) {
                    c2 = 5;
                    break;
                }
                c2 = 65535;
                break;
            default:
                c2 = 65535;
                break;
        }
        if (!(c2 == 0 || c2 == 1)) {
            if (c2 != 2) {
                if (c2 != 3) {
                    if (c2 != 4 && c2 != 5) {
                        return -1;
                    }
                    i4 = i2 * i3;
                    return (i4 * 3) / (i5 * 2);
                }
            } else if ("BRAVIA 4K 2015".equals(i0.f10863d) || ("Amazon".equals(i0.f10862c) && ("KFSOWI".equals(i0.f10863d) || ("AFTS".equals(i0.f10863d) && aVar.f9793f)))) {
                return -1;
            } else {
                i4 = i0.a(i2, 16) * i0.a(i3, 16) * 16 * 16;
                i5 = 2;
                return (i4 * 3) / (i5 * 2);
            }
        }
        i4 = i2 * i3;
        i5 = 2;
        return (i4 * 3) / (i5 * 2);
    }
}
