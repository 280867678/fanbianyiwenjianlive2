package com.google.android.exoplayer2.mediacodec;

import android.annotation.TargetApi;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.SystemClock;
import android.util.Log;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.a;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.decoder.d;
import com.google.android.exoplayer2.drm.DrmSession;
import com.google.android.exoplayer2.drm.h;
import com.google.android.exoplayer2.l;
import com.google.android.exoplayer2.mediacodec.MediaCodecUtil;
import com.google.android.exoplayer2.util.b0;
import com.google.android.exoplayer2.util.o;
import com.google.android.exoplayer2.util.z;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

@TargetApi(16)
/* loaded from: classes.dex */
public abstract class MediaCodecRenderer extends a {
    private static final String k1 = "MediaCodecRenderer";
    private static final long l1 = 1000;
    protected static final int m1 = 0;
    protected static final int n1 = 1;
    protected static final int o1 = 3;
    private static final int p1 = 0;
    private static final int q1 = 1;
    private static final int r1 = 2;
    private static final int s1 = 0;
    private static final int t1 = 1;
    private static final int u1 = 2;
    private static final int v1 = 0;
    private static final int w1 = 1;
    private static final int x1 = 2;
    private static final byte[] y1 = b0.b("0000016742C00BDA259000000168CE0F13200000016588840DCE7118A0002FBF1C31C3275D78");
    private static final int z1 = 32;
    private final DecoderInputBuffer A0;
    private final DecoderInputBuffer B0;
    private final l C0;
    private final List<Long> D0;
    private final MediaCodec.BufferInfo E0;
    private Format F0;
    private DrmSession<h> G0;
    private DrmSession<h> H0;
    private MediaCodec I0;
    private a J0;
    private int K0;
    private boolean L0;
    private boolean M0;
    private boolean N0;
    private boolean O0;
    private boolean P0;
    private boolean Q0;
    private boolean R0;
    private boolean S0;
    private ByteBuffer[] T0;
    private ByteBuffer[] U0;
    private long V0;
    private int W0;
    private int X0;
    private ByteBuffer Y0;
    private boolean Z0;
    private boolean a1;
    private int b1;
    private int c1;
    private boolean d1;
    private boolean e1;
    private boolean f1;
    private boolean g1;
    private boolean h1;
    private boolean i1;
    protected d j1;
    private final b x0;
    @Nullable
    private final com.google.android.exoplayer2.drm.d<h> y0;
    private final boolean z0;

    public MediaCodecRenderer(int i, b bVar, @Nullable com.google.android.exoplayer2.drm.d<h> dVar, boolean z) {
        super(i);
        com.google.android.exoplayer2.util.a.b(b0.f5637a >= 16);
        this.x0 = (b) com.google.android.exoplayer2.util.a.a(bVar);
        this.y0 = dVar;
        this.z0 = z;
        this.A0 = new DecoderInputBuffer(0);
        this.B0 = DecoderInputBuffer.l();
        this.C0 = new l();
        this.D0 = new ArrayList();
        this.E0 = new MediaCodec.BufferInfo();
        this.b1 = 0;
        this.c1 = 0;
    }

    private boolean B() {
        return "Amazon".equals(b0.f5639c) && ("AFTM".equals(b0.f5640d) || "AFTB".equals(b0.f5640d));
    }

    private boolean C() throws ExoPlaybackException {
        int i;
        int i2;
        MediaCodec mediaCodec = this.I0;
        if (mediaCodec == null || this.c1 == 2 || this.f1) {
            return false;
        }
        if (this.W0 < 0) {
            this.W0 = mediaCodec.dequeueInputBuffer(0L);
            int i3 = this.W0;
            if (i3 < 0) {
                return false;
            }
            this.A0.q0 = b(i3);
            this.A0.b();
        }
        if (this.c1 == 1) {
            if (!this.N0) {
                this.e1 = true;
                this.I0.queueInputBuffer(this.W0, 0, 0, 0L, 4);
                J();
            }
            this.c1 = 2;
            return false;
        } else if (this.R0) {
            this.R0 = false;
            this.A0.q0.put(y1);
            this.I0.queueInputBuffer(this.W0, 0, y1.length, 0L, 0);
            J();
            this.d1 = true;
            return true;
        } else {
            if (this.h1) {
                i2 = -4;
                i = 0;
            } else {
                if (this.b1 == 1) {
                    for (int i4 = 0; i4 < this.F0.v0.size(); i4++) {
                        this.A0.q0.put(this.F0.v0.get(i4));
                    }
                    this.b1 = 2;
                }
                i = this.A0.q0.position();
                i2 = a(this.C0, this.A0, false);
            }
            if (i2 == -3) {
                return false;
            }
            if (i2 == -5) {
                if (this.b1 == 2) {
                    this.A0.b();
                    this.b1 = 1;
                }
                b(this.C0.f4947a);
                return true;
            } else if (this.A0.g()) {
                if (this.b1 == 2) {
                    this.A0.b();
                    this.b1 = 1;
                }
                this.f1 = true;
                if (!this.d1) {
                    F();
                    return false;
                }
                try {
                    if (!this.N0) {
                        this.e1 = true;
                        this.I0.queueInputBuffer(this.W0, 0, 0, 0L, 4);
                        J();
                    }
                    return false;
                } catch (MediaCodec.CryptoException e) {
                    throw ExoPlaybackException.createForRenderer(e, o());
                }
            } else if (!this.i1 || this.A0.h()) {
                this.i1 = false;
                boolean j = this.A0.j();
                this.h1 = b(j);
                if (this.h1) {
                    return false;
                }
                if (this.L0 && !j) {
                    o.a(this.A0.q0);
                    if (this.A0.q0.position() == 0) {
                        return true;
                    }
                    this.L0 = false;
                }
                try {
                    long j2 = this.A0.r0;
                    if (this.A0.f()) {
                        this.D0.add(Long.valueOf(j2));
                    }
                    this.A0.i();
                    a(this.A0);
                    if (j) {
                        this.I0.queueSecureInputBuffer(this.W0, 0, a(this.A0, i), j2, 0);
                    } else {
                        this.I0.queueInputBuffer(this.W0, 0, this.A0.q0.limit(), j2, 0);
                    }
                    J();
                    this.d1 = true;
                    this.b1 = 0;
                    this.j1.f4563c++;
                    return true;
                } catch (MediaCodec.CryptoException e2) {
                    throw ExoPlaybackException.createForRenderer(e2, o());
                }
            } else {
                this.A0.b();
                if (this.b1 == 2) {
                    this.b1 = 1;
                }
                return true;
            }
        }
    }

    private void D() {
        if (b0.f5637a < 21) {
            this.T0 = this.I0.getInputBuffers();
            this.U0 = this.I0.getOutputBuffers();
        }
    }

    private boolean E() {
        return this.X0 >= 0;
    }

    private void F() throws ExoPlaybackException {
        if (this.c1 == 2) {
            z();
            y();
            return;
        }
        this.g1 = true;
        A();
    }

    private void G() {
        if (b0.f5637a < 21) {
            this.U0 = this.I0.getOutputBuffers();
        }
    }

    private void H() throws ExoPlaybackException {
        MediaFormat outputFormat = this.I0.getOutputFormat();
        if (this.K0 != 0 && outputFormat.getInteger("width") == 32 && outputFormat.getInteger("height") == 32) {
            this.S0 = true;
            return;
        }
        if (this.Q0) {
            outputFormat.setInteger("channel-count", 1);
        }
        a(this.I0, outputFormat);
    }

    private void I() {
        if (b0.f5637a < 21) {
            this.T0 = null;
            this.U0 = null;
        }
    }

    private void J() {
        this.W0 = -1;
        this.A0.q0 = null;
    }

    private void K() {
        this.X0 = -1;
        this.Y0 = null;
    }

    private ByteBuffer b(int i) {
        if (b0.f5637a >= 21) {
            return this.I0.getInputBuffer(i);
        }
        return this.T0[i];
    }

    private ByteBuffer c(int i) {
        if (b0.f5637a >= 21) {
            return this.I0.getOutputBuffer(i);
        }
        return this.U0[i];
    }

    private boolean d(long j) {
        int size = this.D0.size();
        for (int i = 0; i < size; i++) {
            if (this.D0.get(i).longValue() == j) {
                this.D0.remove(i);
                return true;
            }
        }
        return false;
    }

    protected void A() throws ExoPlaybackException {
    }

    protected int a(MediaCodec mediaCodec, a aVar, Format format, Format format2) {
        return 0;
    }

    @Override // com.google.android.exoplayer2.v
    public final int a(Format format) throws ExoPlaybackException {
        try {
            return a(this.x0, this.y0, format);
        } catch (MediaCodecUtil.DecoderQueryException e) {
            throw ExoPlaybackException.createForRenderer(e, o());
        }
    }

    protected abstract int a(b bVar, com.google.android.exoplayer2.drm.d<h> dVar, Format format) throws MediaCodecUtil.DecoderQueryException;

    protected void a(MediaCodec mediaCodec, MediaFormat mediaFormat) throws ExoPlaybackException {
    }

    protected void a(DecoderInputBuffer decoderInputBuffer) {
    }

    protected abstract void a(a aVar, MediaCodec mediaCodec, Format format, MediaCrypto mediaCrypto) throws MediaCodecUtil.DecoderQueryException;

    protected void a(String str, long j, long j2) {
    }

    protected abstract boolean a(long j, long j2, MediaCodec mediaCodec, ByteBuffer byteBuffer, int i, int i2, long j3, boolean z) throws ExoPlaybackException;

    protected boolean a(a aVar) {
        return true;
    }

    protected void c(long j) {
    }

    @Override // com.google.android.exoplayer2.Renderer
    public boolean isReady() {
        return this.F0 != null && !this.h1 && (q() || E() || (this.V0 != C.f4435b && SystemClock.elapsedRealtime() < this.V0));
    }

    @Override // com.google.android.exoplayer2.a, com.google.android.exoplayer2.v
    public final int m() {
        return 8;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.a
    public void r() {
        this.F0 = null;
        try {
            z();
            try {
                if (this.G0 != null) {
                    this.y0.a(this.G0);
                }
                try {
                    if (!(this.H0 == null || this.H0 == this.G0)) {
                        this.y0.a(this.H0);
                    }
                } finally {
                }
            } catch (Throwable th) {
                try {
                    if (!(this.H0 == null || this.H0 == this.G0)) {
                        this.y0.a(this.H0);
                    }
                    throw th;
                } finally {
                }
            }
        } catch (Throwable th2) {
            try {
                if (this.G0 != null) {
                    this.y0.a(this.G0);
                }
                try {
                    if (!(this.H0 == null || this.H0 == this.G0)) {
                        this.y0.a(this.H0);
                    }
                    throw th2;
                } finally {
                }
            } catch (Throwable th3) {
                try {
                    if (!(this.H0 == null || this.H0 == this.G0)) {
                        this.y0.a(this.H0);
                    }
                    throw th3;
                } finally {
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.a
    public void s() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.a
    public void t() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void u() throws ExoPlaybackException {
        this.V0 = C.f4435b;
        J();
        K();
        this.i1 = true;
        this.h1 = false;
        this.Z0 = false;
        this.D0.clear();
        this.R0 = false;
        this.S0 = false;
        if (this.M0 || (this.O0 && this.e1)) {
            z();
            y();
        } else if (this.c1 != 0) {
            z();
            y();
        } else {
            this.I0.flush();
            this.d1 = false;
        }
        if (this.a1 && this.F0 != null) {
            this.b1 = 1;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final MediaCodec v() {
        return this.I0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final a w() {
        return this.J0;
    }

    protected long x() {
        return 0L;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void y() throws ExoPlaybackException {
        Format format;
        MediaCrypto mediaCrypto;
        boolean z;
        if (this.I0 == null && (format = this.F0) != null) {
            this.G0 = this.H0;
            String str = format.t0;
            DrmSession<h> drmSession = this.G0;
            if (drmSession != null) {
                h b2 = drmSession.b();
                if (b2 != null) {
                    mediaCrypto = b2.a();
                    z = b2.a(str);
                } else if (this.G0.d() != null) {
                    mediaCrypto = null;
                    z = false;
                } else {
                    return;
                }
                if (B()) {
                    int state = this.G0.getState();
                    if (state == 1) {
                        throw ExoPlaybackException.createForRenderer(this.G0.d(), o());
                    } else if (state != 4) {
                        return;
                    }
                }
            } else {
                mediaCrypto = null;
                z = false;
            }
            if (this.J0 == null) {
                try {
                    this.J0 = a(this.x0, this.F0, z);
                    if (this.J0 == null && z) {
                        this.J0 = a(this.x0, this.F0, false);
                        if (this.J0 != null) {
                            Log.w(k1, "Drm session requires secure decoder for " + str + ", but no secure decoder available. Trying to proceed with " + this.J0.f4956a + ".");
                        }
                    }
                } catch (MediaCodecUtil.DecoderQueryException e) {
                    a(new DecoderInitializationException(this.F0, e, z, -49998));
                }
                if (this.J0 == null) {
                    a(new DecoderInitializationException(this.F0, (Throwable) null, z, -49999));
                }
            }
            if (a(this.J0)) {
                String str2 = this.J0.f4956a;
                this.K0 = a(str2);
                this.L0 = a(str2, this.F0);
                this.M0 = d(str2);
                this.N0 = b(this.J0);
                this.O0 = b(str2);
                this.P0 = c(str2);
                this.Q0 = b(str2, this.F0);
                try {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    z.a("createCodec:" + str2);
                    this.I0 = MediaCodec.createByCodecName(str2);
                    z.a();
                    z.a("configureCodec");
                    a(this.J0, this.I0, this.F0, mediaCrypto);
                    z.a();
                    z.a("startCodec");
                    this.I0.start();
                    z.a();
                    long elapsedRealtime2 = SystemClock.elapsedRealtime();
                    a(str2, elapsedRealtime2, elapsedRealtime2 - elapsedRealtime);
                    D();
                } catch (Exception e2) {
                    a(new DecoderInitializationException(this.F0, e2, z, str2));
                }
                this.V0 = getState() == 2 ? SystemClock.elapsedRealtime() + 1000 : C.f4435b;
                J();
                K();
                this.i1 = true;
                this.j1.f4561a++;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void z() {
        this.V0 = C.f4435b;
        J();
        K();
        this.h1 = false;
        this.Z0 = false;
        this.D0.clear();
        I();
        this.J0 = null;
        this.a1 = false;
        this.d1 = false;
        this.L0 = false;
        this.M0 = false;
        this.K0 = 0;
        this.N0 = false;
        this.O0 = false;
        this.Q0 = false;
        this.R0 = false;
        this.S0 = false;
        this.e1 = false;
        this.b1 = 0;
        this.c1 = 0;
        MediaCodec mediaCodec = this.I0;
        if (mediaCodec != null) {
            this.j1.f4562b++;
            try {
                mediaCodec.stop();
                try {
                    this.I0.release();
                    this.I0 = null;
                    DrmSession<h> drmSession = this.G0;
                    if (drmSession != null && this.H0 != drmSession) {
                        try {
                            this.y0.a(drmSession);
                        } finally {
                        }
                    }
                } catch (Throwable th) {
                    this.I0 = null;
                    DrmSession<h> drmSession2 = this.G0;
                    if (!(drmSession2 == null || this.H0 == drmSession2)) {
                        try {
                            this.y0.a(drmSession2);
                        } finally {
                        }
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                try {
                    this.I0.release();
                    this.I0 = null;
                    DrmSession<h> drmSession3 = this.G0;
                    if (!(drmSession3 == null || this.H0 == drmSession3)) {
                        try {
                            this.y0.a(drmSession3);
                        } finally {
                        }
                    }
                    throw th2;
                } catch (Throwable th3) {
                    this.I0 = null;
                    DrmSession<h> drmSession4 = this.G0;
                    if (!(drmSession4 == null || this.H0 == drmSession4)) {
                        try {
                            this.y0.a(drmSession4);
                        } finally {
                        }
                    }
                    throw th3;
                }
            }
        }
    }

    /* loaded from: classes.dex */
    public static class DecoderInitializationException extends Exception {
        private static final int o0 = -50000;
        private static final int p0 = -49999;
        private static final int q0 = -49998;
        public final String decoderName;
        public final String diagnosticInfo;
        public final String mimeType;
        public final boolean secureDecoderRequired;

        public DecoderInitializationException(Format format, Throwable th, boolean z, int i) {
            super("Decoder init failed: [" + i + "], " + format, th);
            this.mimeType = format.t0;
            this.secureDecoderRequired = z;
            this.decoderName = null;
            this.diagnosticInfo = a(i);
        }

        @TargetApi(21)
        private static String a(Throwable th) {
            if (th instanceof MediaCodec.CodecException) {
                return ((MediaCodec.CodecException) th).getDiagnosticInfo();
            }
            return null;
        }

        private static String a(int i) {
            String str = i < 0 ? "neg_" : "";
            return "com.google.android.exoplayer.MediaCodecTrackRenderer_" + str + Math.abs(i);
        }

        public DecoderInitializationException(Format format, Throwable th, boolean z, String str) {
            super("Decoder init failed: " + str + ", " + format, th);
            this.mimeType = format.t0;
            this.secureDecoderRequired = z;
            this.decoderName = str;
            this.diagnosticInfo = b0.f5637a >= 21 ? a(th) : null;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public a a(b bVar, Format format, boolean z) throws MediaCodecUtil.DecoderQueryException {
        return bVar.a(format.t0, z);
    }

    private void a(DecoderInitializationException decoderInitializationException) throws ExoPlaybackException {
        throw ExoPlaybackException.createForRenderer(decoderInitializationException, o());
    }

    private boolean b(boolean z) throws ExoPlaybackException {
        if (this.G0 == null || (!z && this.z0)) {
            return false;
        }
        int state = this.G0.getState();
        if (state != 1) {
            return state != 4;
        }
        throw ExoPlaybackException.createForRenderer(this.G0.d(), o());
    }

    private static boolean c(String str) {
        return b0.f5637a == 21 && "OMX.google.aac.decoder".equals(str);
    }

    private static boolean d(String str) {
        int i = b0.f5637a;
        return i < 18 || (i == 18 && ("OMX.SEC.avc.dec".equals(str) || "OMX.SEC.avc.dec.secure".equals(str))) || (b0.f5637a == 19 && b0.f5640d.startsWith("SM-G800") && ("OMX.Exynos.avc.dec".equals(str) || "OMX.Exynos.avc.dec.secure".equals(str)));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.a
    public void a(boolean z) throws ExoPlaybackException {
        this.j1 = new d();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.a
    public void a(long j, boolean z) throws ExoPlaybackException {
        this.f1 = false;
        this.g1 = false;
        if (this.I0 != null) {
            u();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x007e, code lost:
        if (r6.z0 == r0.z0) goto L_0x0080;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void b(com.google.android.exoplayer2.Format r6) throws com.google.android.exoplayer2.ExoPlaybackException {
        /*
            r5 = this;
            com.google.android.exoplayer2.Format r0 = r5.F0
            r5.F0 = r6
            com.google.android.exoplayer2.Format r6 = r5.F0
            com.google.android.exoplayer2.drm.DrmInitData r6 = r6.w0
            r1 = 0
            if (r0 != 0) goto L_0x000d
            r2 = r1
            goto L_0x000f
        L_0x000d:
            com.google.android.exoplayer2.drm.DrmInitData r2 = r0.w0
        L_0x000f:
            boolean r6 = com.google.android.exoplayer2.util.b0.a(r6, r2)
            r2 = 1
            r6 = r6 ^ r2
            if (r6 == 0) goto L_0x004d
            com.google.android.exoplayer2.Format r6 = r5.F0
            com.google.android.exoplayer2.drm.DrmInitData r6 = r6.w0
            if (r6 == 0) goto L_0x004b
            com.google.android.exoplayer2.drm.d<com.google.android.exoplayer2.drm.h> r6 = r5.y0
            if (r6 == 0) goto L_0x003b
            android.os.Looper r1 = android.os.Looper.myLooper()
            com.google.android.exoplayer2.Format r3 = r5.F0
            com.google.android.exoplayer2.drm.DrmInitData r3 = r3.w0
            com.google.android.exoplayer2.drm.DrmSession r6 = r6.a(r1, r3)
            r5.H0 = r6
            com.google.android.exoplayer2.drm.DrmSession<com.google.android.exoplayer2.drm.h> r6 = r5.H0
            com.google.android.exoplayer2.drm.DrmSession<com.google.android.exoplayer2.drm.h> r1 = r5.G0
            if (r6 != r1) goto L_0x004d
            com.google.android.exoplayer2.drm.d<com.google.android.exoplayer2.drm.h> r1 = r5.y0
            r1.a(r6)
            goto L_0x004d
        L_0x003b:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "Media requires a DrmSessionManager"
            r6.<init>(r0)
            int r0 = r5.o()
            com.google.android.exoplayer2.ExoPlaybackException r6 = com.google.android.exoplayer2.ExoPlaybackException.createForRenderer(r6, r0)
            throw r6
        L_0x004b:
            r5.H0 = r1
        L_0x004d:
            com.google.android.exoplayer2.drm.DrmSession<com.google.android.exoplayer2.drm.h> r6 = r5.H0
            com.google.android.exoplayer2.drm.DrmSession<com.google.android.exoplayer2.drm.h> r1 = r5.G0
            r3 = 0
            if (r6 != r1) goto L_0x008b
            android.media.MediaCodec r6 = r5.I0
            if (r6 == 0) goto L_0x008b
            com.google.android.exoplayer2.mediacodec.a r1 = r5.J0
            com.google.android.exoplayer2.Format r4 = r5.F0
            int r6 = r5.a(r6, r1, r0, r4)
            if (r6 == 0) goto L_0x008b
            if (r6 == r2) goto L_0x008a
            r1 = 3
            if (r6 != r1) goto L_0x0084
            r5.a1 = r2
            r5.b1 = r2
            int r6 = r5.K0
            r1 = 2
            if (r6 == r1) goto L_0x0080
            if (r6 != r2) goto L_0x0081
            com.google.android.exoplayer2.Format r6 = r5.F0
            int r1 = r6.y0
            int r4 = r0.y0
            if (r1 != r4) goto L_0x0081
            int r6 = r6.z0
            int r0 = r0.z0
            if (r6 != r0) goto L_0x0081
        L_0x0080:
            r3 = 1
        L_0x0081:
            r5.R0 = r3
            goto L_0x008a
        L_0x0084:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            r6.<init>()
            throw r6
        L_0x008a:
            r3 = 1
        L_0x008b:
            if (r3 != 0) goto L_0x009a
            boolean r6 = r5.d1
            if (r6 == 0) goto L_0x0094
            r5.c1 = r2
            goto L_0x009a
        L_0x0094:
            r5.z()
            r5.y()
        L_0x009a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.mediacodec.MediaCodecRenderer.b(com.google.android.exoplayer2.Format):void");
    }

    @Override // com.google.android.exoplayer2.Renderer
    public void a(long j, long j2) throws ExoPlaybackException {
        if (this.g1) {
            A();
            return;
        }
        if (this.F0 == null) {
            this.B0.b();
            int a2 = a(this.C0, this.B0, true);
            if (a2 == -5) {
                b(this.C0.f4947a);
            } else if (a2 == -4) {
                com.google.android.exoplayer2.util.a.b(this.B0.g());
                this.f1 = true;
                F();
                return;
            } else {
                return;
            }
        }
        y();
        if (this.I0 != null) {
            z.a("drainAndFeed");
            do {
            } while (b(j, j2));
            do {
            } while (C());
            z.a();
        } else {
            this.j1.f4564d += b(j);
            this.B0.b();
            int a3 = a(this.C0, this.B0, false);
            if (a3 == -5) {
                b(this.C0.f4947a);
            } else if (a3 == -4) {
                com.google.android.exoplayer2.util.a.b(this.B0.g());
                this.f1 = true;
                F();
            }
        }
        this.j1.a();
    }

    @Override // com.google.android.exoplayer2.Renderer
    public boolean b() {
        return this.g1;
    }

    private boolean b(long j, long j2) throws ExoPlaybackException {
        boolean z;
        int i;
        if (!E()) {
            if (!this.P0 || !this.e1) {
                i = this.I0.dequeueOutputBuffer(this.E0, x());
            } else {
                try {
                    i = this.I0.dequeueOutputBuffer(this.E0, x());
                } catch (IllegalStateException unused) {
                    F();
                    if (this.g1) {
                        z();
                    }
                    return false;
                }
            }
            if (i >= 0) {
                if (this.S0) {
                    this.S0 = false;
                    this.I0.releaseOutputBuffer(i, false);
                    return true;
                }
                MediaCodec.BufferInfo bufferInfo = this.E0;
                if (bufferInfo.size != 0 || (bufferInfo.flags & 4) == 0) {
                    this.X0 = i;
                    this.Y0 = c(i);
                    ByteBuffer byteBuffer = this.Y0;
                    if (byteBuffer != null) {
                        byteBuffer.position(this.E0.offset);
                        ByteBuffer byteBuffer2 = this.Y0;
                        MediaCodec.BufferInfo bufferInfo2 = this.E0;
                        byteBuffer2.limit(bufferInfo2.offset + bufferInfo2.size);
                    }
                    this.Z0 = d(this.E0.presentationTimeUs);
                } else {
                    F();
                    return false;
                }
            } else if (i == -2) {
                H();
                return true;
            } else if (i == -3) {
                G();
                return true;
            } else {
                if (this.N0 && (this.f1 || this.c1 == 2)) {
                    F();
                }
                return false;
            }
        }
        if (!this.P0 || !this.e1) {
            MediaCodec mediaCodec = this.I0;
            ByteBuffer byteBuffer3 = this.Y0;
            int i2 = this.X0;
            MediaCodec.BufferInfo bufferInfo3 = this.E0;
            z = a(j, j2, mediaCodec, byteBuffer3, i2, bufferInfo3.flags, bufferInfo3.presentationTimeUs, this.Z0);
        } else {
            try {
                z = a(j, j2, this.I0, this.Y0, this.X0, this.E0.flags, this.E0.presentationTimeUs, this.Z0);
            } catch (IllegalStateException unused2) {
                F();
                if (this.g1) {
                    z();
                }
                return false;
            }
        }
        if (z) {
            c(this.E0.presentationTimeUs);
            boolean z2 = (this.E0.flags & 4) != 0;
            K();
            if (!z2) {
                return true;
            }
            F();
        }
        return false;
    }

    private static MediaCodec.CryptoInfo a(DecoderInputBuffer decoderInputBuffer, int i) {
        MediaCodec.CryptoInfo a2 = decoderInputBuffer.p0.a();
        if (i == 0) {
            return a2;
        }
        if (a2.numBytesOfClearData == null) {
            a2.numBytesOfClearData = new int[1];
        }
        int[] iArr = a2.numBytesOfClearData;
        iArr[0] = iArr[0] + i;
        return a2;
    }

    private int a(String str) {
        if (b0.f5637a <= 25 && "OMX.Exynos.avc.dec.secure".equals(str) && (b0.f5640d.startsWith("SM-T585") || b0.f5640d.startsWith("SM-A510") || b0.f5640d.startsWith("SM-A520") || b0.f5640d.startsWith("SM-J700"))) {
            return 2;
        }
        if (b0.f5637a >= 24) {
            return 0;
        }
        if ("OMX.Nvidia.h264.decode".equals(str) || "OMX.Nvidia.h264.decode.secure".equals(str)) {
            return ("flounder".equals(b0.f5638b) || "flounder_lte".equals(b0.f5638b) || "grouper".equals(b0.f5638b) || "tilapia".equals(b0.f5638b)) ? 1 : 0;
        }
        return 0;
    }

    private static boolean a(String str, Format format) {
        return b0.f5637a < 21 && format.v0.isEmpty() && "OMX.MTK.VIDEO.DECODER.AVC".equals(str);
    }

    private static boolean b(a aVar) {
        String str = aVar.f4956a;
        return (b0.f5637a <= 17 && ("OMX.rk.video_decoder.avc".equals(str) || "OMX.allwinner.video.decoder.avc".equals(str))) || ("Amazon".equals(b0.f5639c) && "AFTS".equals(b0.f5640d) && aVar.f);
    }

    private static boolean b(String str) {
        return (b0.f5637a <= 23 && "OMX.google.vorbis.decoder".equals(str)) || (b0.f5637a <= 19 && "hb2000".equals(b0.f5638b) && ("OMX.amlogic.avc.decoder.awesome".equals(str) || "OMX.amlogic.avc.decoder.awesome.secure".equals(str)));
    }

    private static boolean b(String str, Format format) {
        return b0.f5637a <= 18 && format.G0 == 1 && "OMX.MTK.AUDIO.DECODER.MP3".equals(str);
    }
}
