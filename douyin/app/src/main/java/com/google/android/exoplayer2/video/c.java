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
import androidx.work.s;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.drm.d;
import com.google.android.exoplayer2.drm.h;
import com.google.android.exoplayer2.mediacodec.MediaCodecRenderer;
import com.google.android.exoplayer2.mediacodec.MediaCodecUtil;
import com.google.android.exoplayer2.util.b0;
import com.google.android.exoplayer2.util.n;
import com.google.android.exoplayer2.util.z;
import com.google.android.exoplayer2.video.f;
import com.lzy.okgo.model.Progress;
import java.nio.ByteBuffer;
import tv.danmaku.ijk.media.player.n.e;

/* compiled from: MediaCodecVideoRenderer.java */
@TargetApi(16)
/* loaded from: classes.dex */
public class c extends MediaCodecRenderer {
    private static final String l2 = "MediaCodecVideoRenderer";
    private static final String m2 = "crop-left";
    private static final String n2 = "crop-right";
    private static final String o2 = "crop-bottom";
    private static final String p2 = "crop-top";
    private static final int[] q2 = {1920, 1600, 1440, 1280, 960, 854, 640, 540, 480};
    private static final int r2 = 10;
    private static boolean s2;
    private static boolean t2;
    private final Context A1;
    private final d B1;
    private final f.a C1;
    private final long D1;
    private final int E1;
    private final boolean F1;
    private final long[] G1;
    private final long[] H1;
    private b I1;
    private boolean J1;
    private Surface K1;
    private Surface L1;
    private int M1;
    private boolean N1;
    private long O1;
    private long P1;
    private long Q1;
    private int R1;
    private int S1;
    private int T1;
    private long U1;
    private int V1;
    private float W1;
    private int X1;
    private int Y1;
    private int Z1;
    private float a2;
    private int b2;
    private int c2;
    private int d2;
    private float e2;
    private boolean f2;
    private int g2;
    C0210c h2;
    private long i2;
    private long j2;
    private int k2;

    /* JADX INFO: Access modifiers changed from: protected */
    /* compiled from: MediaCodecVideoRenderer.java */
    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        public final int f5708a;

        /* renamed from: b  reason: collision with root package name */
        public final int f5709b;

        /* renamed from: c  reason: collision with root package name */
        public final int f5710c;

        public b(int i, int i2, int i3) {
            this.f5708a = i;
            this.f5709b = i2;
            this.f5710c = i3;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: MediaCodecVideoRenderer.java */
    @TargetApi(23)
    /* renamed from: com.google.android.exoplayer2.video.c$c  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public final class C0210c implements MediaCodec.OnFrameRenderedListener {
        @Override // android.media.MediaCodec.OnFrameRenderedListener
        public void onFrameRendered(@NonNull MediaCodec mediaCodec, long j, long j2) {
            c cVar = c.this;
            if (this == cVar.h2) {
                cVar.B();
            }
        }

        private C0210c(MediaCodec mediaCodec) {
            mediaCodec.setOnFrameRenderedListener(this, new Handler());
        }
    }

    public c(Context context, com.google.android.exoplayer2.mediacodec.b bVar) {
        this(context, bVar, 0L);
    }

    private void C() {
        MediaCodec v;
        this.N1 = false;
        if (b0.f5637a >= 23 && this.f2 && (v = v()) != null) {
            this.h2 = new C0210c(v);
        }
    }

    private void D() {
        this.b2 = -1;
        this.c2 = -1;
        this.e2 = -1.0f;
        this.d2 = -1;
    }

    private static boolean E() {
        return b0.f5637a <= 22 && "foster".equals(b0.f5638b) && "NVIDIA".equals(b0.f5639c);
    }

    private void F() {
        if (this.R1 > 0) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            this.C1.a(this.R1, elapsedRealtime - this.Q1);
            this.R1 = 0;
            this.Q1 = elapsedRealtime;
        }
    }

    private void G() {
        if (this.X1 != -1 || this.Y1 != -1) {
            if (this.b2 != this.X1 || this.c2 != this.Y1 || this.d2 != this.Z1 || this.e2 != this.a2) {
                this.C1.a(this.X1, this.Y1, this.Z1, this.a2);
                this.b2 = this.X1;
                this.c2 = this.Y1;
                this.d2 = this.Z1;
                this.e2 = this.a2;
            }
        }
    }

    private void H() {
        if (this.N1) {
            this.C1.a(this.K1);
        }
    }

    private void I() {
        if (this.b2 != -1 || this.c2 != -1) {
            this.C1.a(this.b2, this.c2, this.d2, this.e2);
        }
    }

    private void J() {
        this.P1 = this.D1 > 0 ? SystemClock.elapsedRealtime() + this.D1 : C.f4435b;
    }

    private static boolean d(long j) {
        return j < -30000;
    }

    private static boolean e(long j) {
        return j < -500000;
    }

    void B() {
        if (!this.N1) {
            this.N1 = true;
            this.C1.a(this.K1);
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    protected int a(com.google.android.exoplayer2.mediacodec.b bVar, d<h> dVar, Format format) throws MediaCodecUtil.DecoderQueryException {
        boolean z;
        int i;
        int i2;
        String str = format.t0;
        int i3 = 0;
        if (!n.m(str)) {
            return 0;
        }
        DrmInitData drmInitData = format.w0;
        if (drmInitData != null) {
            z = false;
            for (int i4 = 0; i4 < drmInitData.r0; i4++) {
                z |= drmInitData.a(i4).t0;
            }
        } else {
            z = false;
        }
        com.google.android.exoplayer2.mediacodec.a a2 = bVar.a(str, z);
        if (a2 == null) {
            return (!z || bVar.a(str, false) == null) ? 1 : 2;
        }
        if (!com.google.android.exoplayer2.a.a(dVar, drmInitData)) {
            return 2;
        }
        boolean a3 = a2.a(format.q0);
        if (a3 && (i = format.y0) > 0 && (i2 = format.z0) > 0) {
            if (b0.f5637a >= 21) {
                a3 = a2.a(i, i2, format.A0);
            } else {
                a3 = i * i2 <= MediaCodecUtil.b();
                if (!a3) {
                    Log.d(l2, "FalseCheck [legacyFrameSize, " + format.y0 + "x" + format.z0 + "] [" + b0.e + "]");
                }
            }
        }
        int i5 = a2.f4959d ? 16 : 8;
        if (a2.e) {
            i3 = 32;
        }
        return (a3 ? 4 : 3) | i5 | i3;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    public void b(Format format) throws ExoPlaybackException {
        super.b(format);
        this.C1.a(format);
        this.W1 = format.C0;
        this.V1 = format.B0;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    @CallSuper
    protected void c(long j) {
        this.T1--;
        while (true) {
            int i = this.k2;
            if (i != 0 && j >= this.H1[0]) {
                long[] jArr = this.G1;
                this.j2 = jArr[0];
                this.k2 = i - 1;
                System.arraycopy(jArr, 1, jArr, 0, this.k2);
                long[] jArr2 = this.H1;
                System.arraycopy(jArr2, 1, jArr2, 0, this.k2);
            } else {
                return;
            }
        }
    }

    protected boolean d(long j, long j2) {
        return d(j) && j2 > 100000;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.Renderer
    public boolean isReady() {
        Surface surface;
        if (super.isReady() && (this.N1 || (((surface = this.L1) != null && this.K1 == surface) || v() == null || this.f2))) {
            this.P1 = C.f4435b;
            return true;
        } else if (this.P1 == C.f4435b) {
            return false;
        } else {
            if (SystemClock.elapsedRealtime() < this.P1) {
                return true;
            }
            this.P1 = C.f4435b;
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.a
    public void r() {
        this.X1 = -1;
        this.Y1 = -1;
        this.a2 = -1.0f;
        this.W1 = -1.0f;
        this.j2 = C.f4435b;
        this.i2 = C.f4435b;
        this.k2 = 0;
        D();
        C();
        this.B1.a();
        this.h2 = null;
        this.f2 = false;
        try {
            super.r();
        } finally {
            this.j1.a();
            this.C1.a(this.j1);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.a
    public void s() {
        super.s();
        this.R1 = 0;
        this.Q1 = SystemClock.elapsedRealtime();
        this.U1 = SystemClock.elapsedRealtime() * 1000;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.a
    public void t() {
        this.P1 = C.f4435b;
        F();
        super.t();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    @CallSuper
    public void u() throws ExoPlaybackException {
        super.u();
        this.T1 = 0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    @CallSuper
    public void z() {
        try {
            super.z();
        } finally {
            this.T1 = 0;
            Surface surface = this.L1;
            if (surface != null) {
                if (this.K1 == surface) {
                    this.K1 = null;
                }
                this.L1.release();
                this.L1 = null;
            }
        }
    }

    public c(Context context, com.google.android.exoplayer2.mediacodec.b bVar, long j) {
        this(context, bVar, j, null, null, -1);
    }

    public c(Context context, com.google.android.exoplayer2.mediacodec.b bVar, long j, @Nullable Handler handler, @Nullable f fVar, int i) {
        this(context, bVar, j, null, false, handler, fVar, i);
    }

    public c(Context context, com.google.android.exoplayer2.mediacodec.b bVar, long j, @Nullable d<h> dVar, boolean z, @Nullable Handler handler, @Nullable f fVar, int i) {
        super(2, bVar, dVar, z);
        this.D1 = j;
        this.E1 = i;
        this.A1 = context.getApplicationContext();
        this.B1 = new d(this.A1);
        this.C1 = new f.a(handler, fVar);
        this.F1 = E();
        this.G1 = new long[10];
        this.H1 = new long[10];
        this.j2 = C.f4435b;
        this.i2 = C.f4435b;
        this.P1 = C.f4435b;
        this.X1 = -1;
        this.Y1 = -1;
        this.a2 = -1.0f;
        this.W1 = -1.0f;
        this.M1 = 1;
        D();
    }

    protected boolean b(long j, long j2) {
        return e(j);
    }

    protected void b(int i) {
        com.google.android.exoplayer2.decoder.d dVar = this.j1;
        dVar.g += i;
        this.R1 += i;
        this.S1 += i;
        dVar.h = Math.max(this.S1, dVar.h);
        if (this.R1 >= this.E1) {
            F();
        }
    }

    protected boolean c(long j, long j2) {
        return d(j);
    }

    protected void c(MediaCodec mediaCodec, int i, long j) {
        z.a("skipVideoBuffer");
        mediaCodec.releaseOutputBuffer(i, false);
        z.a();
        this.j1.f++;
    }

    protected void b(MediaCodec mediaCodec, int i, long j) {
        G();
        z.a("releaseOutputBuffer");
        mediaCodec.releaseOutputBuffer(i, true);
        z.a();
        this.U1 = SystemClock.elapsedRealtime() * 1000;
        this.j1.e++;
        this.S1 = 0;
        B();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.a
    public void a(boolean z) throws ExoPlaybackException {
        super.a(z);
        this.g2 = n().f5721a;
        this.f2 = this.g2 != 0;
        this.C1.b(this.j1);
        this.B1.b();
    }

    @TargetApi(21)
    protected void b(MediaCodec mediaCodec, int i, long j, long j2) {
        G();
        z.a("releaseOutputBuffer");
        mediaCodec.releaseOutputBuffer(i, j2);
        z.a();
        this.U1 = SystemClock.elapsedRealtime() * 1000;
        this.j1.e++;
        this.S1 = 0;
        B();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.a
    public void a(Format[] formatArr, long j) throws ExoPlaybackException {
        if (this.j2 == C.f4435b) {
            this.j2 = j;
        } else {
            int i = this.k2;
            if (i == this.G1.length) {
                Log.w(l2, "Too many stream changes, so dropping offset: " + this.G1[this.k2 - 1]);
            } else {
                this.k2 = i + 1;
            }
            long[] jArr = this.G1;
            int i2 = this.k2;
            jArr[i2 - 1] = j;
            this.H1[i2 - 1] = this.i2;
        }
        super.a(formatArr, j);
    }

    private boolean b(com.google.android.exoplayer2.mediacodec.a aVar) {
        return b0.f5637a >= 23 && !this.f2 && !a(aVar.f4956a) && (!aVar.f || DummySurface.b(this.A1));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.a
    public void a(long j, boolean z) throws ExoPlaybackException {
        super.a(j, z);
        C();
        this.O1 = C.f4435b;
        this.S1 = 0;
        this.i2 = C.f4435b;
        int i = this.k2;
        if (i != 0) {
            this.j2 = this.G1[i - 1];
            this.k2 = 0;
        }
        if (z) {
            J();
        } else {
            this.P1 = C.f4435b;
        }
    }

    private static int b(com.google.android.exoplayer2.mediacodec.a aVar, Format format) {
        if (format.u0 == -1) {
            return a(aVar, format.t0, format.y0, format.z0);
        }
        int size = format.v0.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += format.v0.get(i2).length;
        }
        return format.u0 + i;
    }

    @Override // com.google.android.exoplayer2.a, com.google.android.exoplayer2.u.b
    public void a(int i, Object obj) throws ExoPlaybackException {
        if (i == 1) {
            a((Surface) obj);
        } else if (i == 4) {
            this.M1 = ((Integer) obj).intValue();
            MediaCodec v = v();
            if (v != null) {
                v.setVideoScalingMode(this.M1);
            }
        } else {
            super.a(i, obj);
        }
    }

    private void a(Surface surface) throws ExoPlaybackException {
        if (surface == null) {
            Surface surface2 = this.L1;
            if (surface2 != null) {
                surface = surface2;
            } else {
                com.google.android.exoplayer2.mediacodec.a w = w();
                if (w != null && b(w)) {
                    this.L1 = DummySurface.a(this.A1, w.f);
                    surface = this.L1;
                }
            }
        }
        if (this.K1 != surface) {
            this.K1 = surface;
            int state = getState();
            if (state == 1 || state == 2) {
                MediaCodec v = v();
                if (b0.f5637a < 23 || v == null || surface == null || this.J1) {
                    z();
                    y();
                } else {
                    a(v, surface);
                }
            }
            if (surface == null || surface == this.L1) {
                D();
                C();
                return;
            }
            I();
            C();
            if (state == 2) {
                J();
            }
        } else if (surface != null && surface != this.L1) {
            I();
            H();
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    protected boolean a(com.google.android.exoplayer2.mediacodec.a aVar) {
        return this.K1 != null || b(aVar);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    protected void a(com.google.android.exoplayer2.mediacodec.a aVar, MediaCodec mediaCodec, Format format, MediaCrypto mediaCrypto) throws MediaCodecUtil.DecoderQueryException {
        this.I1 = a(aVar, format, p());
        MediaFormat a2 = a(format, this.I1, this.F1, this.g2);
        if (this.K1 == null) {
            com.google.android.exoplayer2.util.a.b(b(aVar));
            if (this.L1 == null) {
                this.L1 = DummySurface.a(this.A1, aVar.f);
            }
            this.K1 = this.L1;
        }
        mediaCodec.configure(a2, this.K1, mediaCrypto, 0);
        if (b0.f5637a >= 23 && this.f2) {
            this.h2 = new C0210c(mediaCodec);
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    protected int a(MediaCodec mediaCodec, com.google.android.exoplayer2.mediacodec.a aVar, Format format, Format format2) {
        if (!a(aVar.f4959d, format, format2)) {
            return 0;
        }
        int i = format2.y0;
        b bVar = this.I1;
        if (i > bVar.f5708a || format2.z0 > bVar.f5709b || b(aVar, format2) > this.I1.f5710c) {
            return 0;
        }
        return format.b(format2) ? 1 : 3;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    protected void a(String str, long j, long j2) {
        this.C1.a(str, j, j2);
        this.J1 = a(str);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    @CallSuper
    protected void a(DecoderInputBuffer decoderInputBuffer) {
        this.T1++;
        this.i2 = Math.max(decoderInputBuffer.r0, this.i2);
        if (b0.f5637a < 23 && this.f2) {
            B();
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    protected void a(MediaCodec mediaCodec, MediaFormat mediaFormat) {
        int i;
        int i2;
        boolean z = mediaFormat.containsKey(n2) && mediaFormat.containsKey(m2) && mediaFormat.containsKey(o2) && mediaFormat.containsKey(p2);
        if (z) {
            i = (mediaFormat.getInteger(n2) - mediaFormat.getInteger(m2)) + 1;
        } else {
            i = mediaFormat.getInteger("width");
        }
        this.X1 = i;
        if (z) {
            i2 = (mediaFormat.getInteger(o2) - mediaFormat.getInteger(p2)) + 1;
        } else {
            i2 = mediaFormat.getInteger("height");
        }
        this.Y1 = i2;
        this.a2 = this.W1;
        if (b0.f5637a >= 21) {
            int i3 = this.V1;
            if (i3 == 90 || i3 == 270) {
                int i4 = this.X1;
                this.X1 = this.Y1;
                this.Y1 = i4;
                this.a2 = 1.0f / this.a2;
            }
        } else {
            this.Z1 = this.V1;
        }
        mediaCodec.setVideoScalingMode(this.M1);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    protected boolean a(long j, long j2, MediaCodec mediaCodec, ByteBuffer byteBuffer, int i, int i2, long j3, boolean z) throws ExoPlaybackException {
        if (this.O1 == C.f4435b) {
            this.O1 = j;
        }
        long j4 = j3 - this.j2;
        if (z) {
            c(mediaCodec, i, j4);
            return true;
        }
        long j5 = j3 - j;
        if (this.K1 != this.L1) {
            long elapsedRealtime = SystemClock.elapsedRealtime() * 1000;
            boolean z2 = getState() == 2;
            if (this.N1 && (!z2 || !d(j5, elapsedRealtime - this.U1))) {
                if (z2 && j != this.O1) {
                    long nanoTime = System.nanoTime();
                    long a2 = this.B1.a(j3, ((j5 - (elapsedRealtime - j2)) * 1000) + nanoTime);
                    long j6 = (a2 - nanoTime) / 1000;
                    if (b(j6, j2) && a(mediaCodec, i, j4, j)) {
                        return false;
                    }
                    if (c(j6, j2)) {
                        a(mediaCodec, i, j4);
                        return true;
                    } else if (b0.f5637a >= 21) {
                        if (j6 < 50000) {
                            b(mediaCodec, i, j4, a2);
                            return true;
                        }
                    } else if (j6 < 30000) {
                        if (j6 > 11000) {
                            try {
                                Thread.sleep((j6 - s.f) / 1000);
                            } catch (InterruptedException unused) {
                                Thread.currentThread().interrupt();
                                return false;
                            }
                        }
                        b(mediaCodec, i, j4);
                        return true;
                    }
                }
                return false;
            } else if (b0.f5637a >= 21) {
                b(mediaCodec, i, j4, System.nanoTime());
                return true;
            } else {
                b(mediaCodec, i, j4);
                return true;
            }
        } else if (!d(j5)) {
            return false;
        } else {
            c(mediaCodec, i, j4);
            return true;
        }
    }

    protected void a(MediaCodec mediaCodec, int i, long j) {
        z.a("dropVideoBuffer");
        mediaCodec.releaseOutputBuffer(i, false);
        z.a();
        b(1);
    }

    protected boolean a(MediaCodec mediaCodec, int i, long j, long j2) throws ExoPlaybackException {
        int b2 = b(j2);
        if (b2 == 0) {
            return false;
        }
        this.j1.i++;
        b(this.T1 + b2);
        u();
        return true;
    }

    @TargetApi(23)
    private static void a(MediaCodec mediaCodec, Surface surface) {
        mediaCodec.setOutputSurface(surface);
    }

    @TargetApi(21)
    private static void a(MediaFormat mediaFormat, int i) {
        mediaFormat.setFeatureEnabled("tunneled-playback", true);
        mediaFormat.setInteger("audio-session-id", i);
    }

    @SuppressLint({"InlinedApi"})
    protected MediaFormat a(Format format, b bVar, boolean z, int i) {
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString(e.f10710a, format.t0);
        mediaFormat.setInteger("width", format.y0);
        mediaFormat.setInteger("height", format.z0);
        com.google.android.exoplayer2.mediacodec.c.a(mediaFormat, format.v0);
        com.google.android.exoplayer2.mediacodec.c.a(mediaFormat, "frame-rate", format.A0);
        com.google.android.exoplayer2.mediacodec.c.a(mediaFormat, "rotation-degrees", format.B0);
        com.google.android.exoplayer2.mediacodec.c.a(mediaFormat, format.F0);
        mediaFormat.setInteger("max-width", bVar.f5708a);
        mediaFormat.setInteger("max-height", bVar.f5709b);
        com.google.android.exoplayer2.mediacodec.c.a(mediaFormat, "max-input-size", bVar.f5710c);
        if (b0.f5637a >= 23) {
            mediaFormat.setInteger(Progress.PRIORITY, 0);
        }
        if (z) {
            mediaFormat.setInteger("auto-frc", 0);
        }
        if (i != 0) {
            a(mediaFormat, i);
        }
        return mediaFormat;
    }

    protected b a(com.google.android.exoplayer2.mediacodec.a aVar, Format format, Format[] formatArr) throws MediaCodecUtil.DecoderQueryException {
        int i = format.y0;
        int i2 = format.z0;
        int b2 = b(aVar, format);
        if (formatArr.length == 1) {
            return new b(i, i2, b2);
        }
        int i3 = i2;
        int i4 = b2;
        boolean z = false;
        int i5 = i;
        for (Format format2 : formatArr) {
            if (a(aVar.f4959d, format, format2)) {
                z |= format2.y0 == -1 || format2.z0 == -1;
                i5 = Math.max(i5, format2.y0);
                i3 = Math.max(i3, format2.z0);
                i4 = Math.max(i4, b(aVar, format2));
            }
        }
        if (z) {
            Log.w(l2, "Resolutions unknown. Codec max resolution: " + i5 + "x" + i3);
            Point a2 = a(aVar, format);
            if (a2 != null) {
                i5 = Math.max(i5, a2.x);
                i3 = Math.max(i3, a2.y);
                i4 = Math.max(i4, a(aVar, format.t0, i5, i3));
                Log.w(l2, "Codec max resolution adjusted to: " + i5 + "x" + i3);
            }
        }
        return new b(i5, i3, i4);
    }

    private static Point a(com.google.android.exoplayer2.mediacodec.a aVar, Format format) throws MediaCodecUtil.DecoderQueryException {
        int[] iArr;
        boolean z = format.z0 > format.y0;
        int i = z ? format.z0 : format.y0;
        int i2 = z ? format.y0 : format.z0;
        float f = i2 / i;
        for (int i3 : q2) {
            int i4 = (int) (i3 * f);
            if (i3 <= i || i4 <= i2) {
                break;
            }
            if (b0.f5637a >= 21) {
                int i5 = z ? i4 : i3;
                if (!z) {
                    i3 = i4;
                }
                Point a2 = aVar.a(i5, i3);
                if (aVar.a(a2.x, a2.y, format.A0)) {
                    return a2;
                }
            } else {
                int a3 = b0.a(i3, 16) * 16;
                int a4 = b0.a(i4, 16) * 16;
                if (a3 * a4 <= MediaCodecUtil.b()) {
                    int i6 = z ? a4 : a3;
                    if (z) {
                        a4 = a3;
                    }
                    return new Point(i6, a4);
                }
            }
        }
        return null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private static int a(com.google.android.exoplayer2.mediacodec.a aVar, String str, int i, int i2) {
        char c2;
        int i3;
        if (i == -1 || i2 == -1) {
            return -1;
        }
        int i4 = 4;
        switch (str.hashCode()) {
            case -1664118616:
                if (str.equals(n.g)) {
                    c2 = 0;
                    break;
                }
                c2 = 65535;
                break;
            case -1662541442:
                if (str.equals(n.i)) {
                    c2 = 4;
                    break;
                }
                c2 = 65535;
                break;
            case 1187890754:
                if (str.equals(n.l)) {
                    c2 = 1;
                    break;
                }
                c2 = 65535;
                break;
            case 1331836730:
                if (str.equals(n.h)) {
                    c2 = 2;
                    break;
                }
                c2 = 65535;
                break;
            case 1599127256:
                if (str.equals(n.j)) {
                    c2 = 3;
                    break;
                }
                c2 = 65535;
                break;
            case 1599127257:
                if (str.equals(n.k)) {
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
                    i3 = i * i2;
                    return (i3 * 3) / (i4 * 2);
                }
            } else if ("BRAVIA 4K 2015".equals(b0.f5640d) || ("Amazon".equals(b0.f5639c) && ("KFSOWI".equals(b0.f5640d) || ("AFTS".equals(b0.f5640d) && aVar.f)))) {
                return -1;
            } else {
                i3 = b0.a(i, 16) * b0.a(i2, 16) * 16 * 16;
                i4 = 2;
                return (i3 * 3) / (i4 * 2);
            }
        }
        i3 = i * i2;
        i4 = 2;
        return (i3 * 3) / (i4 * 2);
    }

    private static boolean a(boolean z, Format format, Format format2) {
        return format.t0.equals(format2.t0) && format.B0 == format2.B0 && (z || (format.y0 == format2.y0 && format.z0 == format2.z0)) && b0.a(format.F0, format2.F0);
    }

    /* JADX WARN: Removed duplicated region for block: B:384:0x05c8 A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected boolean a(java.lang.String r7) {
        /*
            Method dump skipped, instructions count: 2210
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.video.c.a(java.lang.String):boolean");
    }
}
