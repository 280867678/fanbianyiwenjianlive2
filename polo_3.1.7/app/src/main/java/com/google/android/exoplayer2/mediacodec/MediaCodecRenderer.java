package com.google.android.exoplayer2.mediacodec;

import android.annotation.TargetApi;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.SystemClock;
import android.support.annotation.CheckResult;
import android.support.annotation.Nullable;
import com.amazonaws.services.s3.model.InstructionFileId;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.drm.DrmSession;
import com.google.android.exoplayer2.mediacodec.MediaCodecUtil;
import e.j.a.a.c;
import e.j.a.a.j0.d;
import e.j.a.a.j0.e;
import e.j.a.a.k0.j;
import e.j.a.a.k0.n;
import e.j.a.a.n0.a;
import e.j.a.a.n0.b;
import e.j.a.a.o;
import e.j.a.a.w0.e0;
import e.j.a.a.w0.g0;
import e.j.a.a.w0.i0;
import e.j.a.a.w0.s;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;

@TargetApi(16)
/* loaded from: classes.dex */
public abstract class MediaCodecRenderer extends c {
    public static final byte[] h0 = i0.a("0000016742C00BDA259000000168CE0F13200000016588840DCE7118A0002FBF1C31C3275D78");
    public float A;
    public float B;
    public boolean C;
    @Nullable
    public ArrayDeque<a> D;
    @Nullable
    public DecoderInitializationException E;
    @Nullable
    public a F;
    public int G;
    public boolean H;
    public boolean I;
    public boolean J;
    public boolean K;
    public boolean L;
    public boolean M;
    public boolean N;
    public boolean O;
    public boolean P;
    public ByteBuffer[] Q;
    public ByteBuffer[] R;
    public long S;
    public int T;
    public int U;
    public ByteBuffer V;
    public boolean W;
    public boolean X;
    public int Y;
    public int Z;
    public boolean a0;
    public boolean b0;
    public boolean c0;
    public boolean d0;
    public boolean e0;
    public boolean f0;
    public d g0;
    public final b k;
    @Nullable
    public final j<n> l;
    public final boolean m;
    public final float n;
    public final e o;
    public final e p;
    public final o q;
    public final e0<Format> r;
    public final List<Long> s;
    public final MediaCodec.BufferInfo t;
    public Format u;
    public Format v;
    public Format w;
    public DrmSession<n> x;
    public DrmSession<n> y;
    public MediaCodec z;

    public MediaCodecRenderer(int i2, b bVar, @Nullable j<n> jVar, boolean z, float f2) {
        super(i2);
        e.j.a.a.w0.e.b(i0.f10860a >= 16);
        e.j.a.a.w0.e.a(bVar);
        this.k = bVar;
        this.l = jVar;
        this.m = z;
        this.n = f2;
        this.o = new e(0);
        this.p = e.i();
        this.q = new o();
        this.r = new e0<>();
        this.s = new ArrayList();
        this.t = new MediaCodec.BufferInfo();
        this.Y = 0;
        this.Z = 0;
        this.B = -1.0f;
        this.A = 1.0f;
    }

    public final boolean A() {
        return this.U >= 0;
    }

    public final void B() throws ExoPlaybackException {
        Format format;
        boolean z;
        if (this.z == null && (format = this.u) != null) {
            this.x = this.y;
            String str = format.f2379h;
            MediaCrypto mediaCrypto = null;
            DrmSession<n> drmSession = this.x;
            boolean z2 = false;
            if (drmSession != null) {
                n b2 = drmSession.b();
                if (b2 != null) {
                    mediaCrypto = b2.a();
                    z = b2.a(str);
                } else if (this.x.c() != null) {
                    z = false;
                } else {
                    return;
                }
                if (t()) {
                    int state = this.x.getState();
                    if (state == 1) {
                        throw ExoPlaybackException.createForRenderer(this.x.c(), n());
                    } else if (state != 4) {
                        return;
                    }
                }
            } else {
                z = false;
            }
            try {
                if (a(mediaCrypto, z)) {
                    String str2 = this.F.f9788a;
                    this.G = a(str2);
                    this.H = e(str2);
                    this.I = a(str2, this.u);
                    this.J = d(str2);
                    this.K = b(str2);
                    this.L = c(str2);
                    this.M = b(str2, this.u);
                    if (b(this.F) || y()) {
                        z2 = true;
                    }
                    this.P = z2;
                    this.S = getState() == 2 ? SystemClock.elapsedRealtime() + 1000 : -9223372036854775807L;
                    J();
                    K();
                    this.f0 = true;
                    this.g0.f9086a++;
                }
            } catch (DecoderInitializationException e2) {
                throw ExoPlaybackException.createForRenderer(e2, n());
            }
        }
    }

    public final void C() throws ExoPlaybackException {
        if (this.Z == 2) {
            G();
            B();
            return;
        }
        this.d0 = true;
        H();
    }

    public final void D() {
        if (i0.f10860a < 21) {
            this.R = this.z.getOutputBuffers();
        }
    }

    public final void E() throws ExoPlaybackException {
        MediaFormat outputFormat = this.z.getOutputFormat();
        if (this.G != 0 && outputFormat.getInteger("width") == 32 && outputFormat.getInteger("height") == 32) {
            this.O = true;
            return;
        }
        if (this.M) {
            outputFormat.setInteger("channel-count", 1);
        }
        a(this.z, outputFormat);
    }

    public final void F() throws ExoPlaybackException {
        this.D = null;
        if (this.a0) {
            this.Z = 1;
            return;
        }
        G();
        B();
    }

    public void G() {
        this.S = -9223372036854775807L;
        J();
        K();
        this.e0 = false;
        this.W = false;
        this.s.clear();
        I();
        this.F = null;
        this.X = false;
        this.a0 = false;
        this.I = false;
        this.J = false;
        this.G = 0;
        this.H = false;
        this.K = false;
        this.M = false;
        this.N = false;
        this.O = false;
        this.P = false;
        this.b0 = false;
        this.Y = 0;
        this.Z = 0;
        this.C = false;
        MediaCodec mediaCodec = this.z;
        if (mediaCodec != null) {
            this.g0.f9087b++;
            try {
                mediaCodec.stop();
                try {
                    this.z.release();
                    this.z = null;
                    DrmSession<n> drmSession = this.x;
                    if (drmSession != null && this.y != drmSession) {
                        try {
                            this.l.a(drmSession);
                        } finally {
                        }
                    }
                } catch (Throwable th) {
                    this.z = null;
                    DrmSession<n> drmSession2 = this.x;
                    if (!(drmSession2 == null || this.y == drmSession2)) {
                        try {
                            this.l.a(drmSession2);
                        } finally {
                        }
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                try {
                    this.z.release();
                    this.z = null;
                    DrmSession<n> drmSession3 = this.x;
                    if (!(drmSession3 == null || this.y == drmSession3)) {
                        try {
                            this.l.a(drmSession3);
                        } finally {
                        }
                    }
                    throw th2;
                } catch (Throwable th3) {
                    this.z = null;
                    DrmSession<n> drmSession4 = this.x;
                    if (!(drmSession4 == null || this.y == drmSession4)) {
                        try {
                            this.l.a(drmSession4);
                        } finally {
                        }
                    }
                    throw th3;
                }
            }
        }
    }

    public void H() throws ExoPlaybackException {
    }

    public final void I() {
        if (i0.f10860a < 21) {
            this.Q = null;
            this.R = null;
        }
    }

    public final void J() {
        this.T = -1;
        this.o.f9096d = null;
    }

    public final void K() {
        this.U = -1;
        this.V = null;
    }

    public final void L() throws ExoPlaybackException {
        Format format = this.u;
        if (format != null && i0.f10860a >= 23) {
            float a2 = a(this.A, format, o());
            if (this.B != a2) {
                this.B = a2;
                if (this.z != null && this.Z == 0) {
                    if (a2 == -1.0f && this.C) {
                        F();
                    } else if (a2 == -1.0f) {
                    } else {
                        if (this.C || a2 > this.n) {
                            Bundle bundle = new Bundle();
                            bundle.putFloat("operating-rate", a2);
                            this.z.setParameters(bundle);
                            this.C = true;
                        }
                    }
                }
            }
        }
    }

    public abstract float a(float f2, Format format, Format[] formatArr);

    public abstract int a(MediaCodec mediaCodec, a aVar, Format format, Format format2);

    @Override // e.j.a.a.b0
    public final int a(Format format) throws ExoPlaybackException {
        try {
            return a(this.k, this.l, format);
        } catch (MediaCodecUtil.DecoderQueryException e2) {
            throw ExoPlaybackException.createForRenderer(e2, n());
        }
    }

    public abstract int a(b bVar, j<n> jVar, Format format) throws MediaCodecUtil.DecoderQueryException;

    public abstract void a(MediaCodec mediaCodec, MediaFormat mediaFormat) throws ExoPlaybackException;

    public abstract void a(e eVar);

    public abstract void a(a aVar, MediaCodec mediaCodec, Format format, MediaCrypto mediaCrypto, float f2) throws MediaCodecUtil.DecoderQueryException;

    public abstract void a(String str, long j, long j2);

    public abstract boolean a(long j, long j2, MediaCodec mediaCodec, ByteBuffer byteBuffer, int i2, int i3, long j3, boolean z, Format format) throws ExoPlaybackException;

    public boolean a(a aVar) {
        return true;
    }

    public final List<a> b(boolean z) throws MediaCodecUtil.DecoderQueryException {
        List<a> a2 = a(this.k, this.u, z);
        if (a2.isEmpty() && z) {
            a2 = a(this.k, this.u, false);
            if (!a2.isEmpty()) {
                e.j.a.a.w0.o.d("MediaCodecRenderer", "Drm session requires secure decoder for " + this.u.f2379h + ", but no secure decoder available. Trying to proceed with " + a2 + InstructionFileId.DOT);
            }
        }
        return a2;
    }

    public final ByteBuffer c(int i2) {
        if (i0.f10860a >= 21) {
            return this.z.getOutputBuffer(i2);
        }
        return this.R[i2];
    }

    public abstract void c(long j);

    public final boolean d(long j) {
        int size = this.s.size();
        for (int i2 = 0; i2 < size; i2++) {
            if (this.s.get(i2).longValue() == j) {
                this.s.remove(i2);
                return true;
            }
        }
        return false;
    }

    @Nullable
    public final Format e(long j) {
        Format c2 = this.r.c(j);
        if (c2 != null) {
            this.w = c2;
        }
        return c2;
    }

    @Override // e.j.a.a.a0
    public boolean isReady() {
        return this.u != null && !this.e0 && (p() || A() || (this.S != -9223372036854775807L && SystemClock.elapsedRealtime() < this.S));
    }

    @Override // e.j.a.a.c, e.j.a.a.b0
    public final int l() {
        return 8;
    }

    @Override // e.j.a.a.c
    public void q() {
        this.u = null;
        this.D = null;
        try {
            G();
            try {
                if (this.x != null) {
                    this.l.a(this.x);
                }
                try {
                    if (!(this.y == null || this.y == this.x)) {
                        this.l.a(this.y);
                    }
                } finally {
                }
            } catch (Throwable th) {
                try {
                    if (!(this.y == null || this.y == this.x)) {
                        this.l.a(this.y);
                    }
                    throw th;
                } finally {
                }
            }
        } catch (Throwable th2) {
            try {
                if (this.x != null) {
                    this.l.a(this.x);
                }
                try {
                    if (!(this.y == null || this.y == this.x)) {
                        this.l.a(this.y);
                    }
                    throw th2;
                } finally {
                }
            } catch (Throwable th3) {
                try {
                    if (!(this.y == null || this.y == this.x)) {
                        this.l.a(this.y);
                    }
                    throw th3;
                } finally {
                }
            }
        }
    }

    @Override // e.j.a.a.c
    public void r() {
    }

    @Override // e.j.a.a.c
    public void s() {
    }

    public final boolean t() {
        return "Amazon".equals(i0.f10862c) && ("AFTM".equals(i0.f10863d) || "AFTB".equals(i0.f10863d));
    }

    public final boolean u() throws ExoPlaybackException {
        int i2;
        int i3;
        MediaCodec mediaCodec = this.z;
        if (mediaCodec == null || this.Z == 2 || this.c0) {
            return false;
        }
        if (this.T < 0) {
            this.T = mediaCodec.dequeueInputBuffer(0L);
            int i4 = this.T;
            if (i4 < 0) {
                return false;
            }
            this.o.f9096d = b(i4);
            this.o.b();
        }
        if (this.Z == 1) {
            if (!this.P) {
                this.b0 = true;
                this.z.queueInputBuffer(this.T, 0, 0, 0L, 4);
                J();
            }
            this.Z = 2;
            return false;
        } else if (this.N) {
            this.N = false;
            this.o.f9096d.put(h0);
            this.z.queueInputBuffer(this.T, 0, h0.length, 0L, 0);
            J();
            this.a0 = true;
            return true;
        } else {
            if (this.e0) {
                i3 = -4;
                i2 = 0;
            } else {
                if (this.Y == 1) {
                    for (int i5 = 0; i5 < this.u.j.size(); i5++) {
                        this.o.f9096d.put(this.u.j.get(i5));
                    }
                    this.Y = 2;
                }
                i2 = this.o.f9096d.position();
                i3 = a(this.q, this.o, false);
            }
            if (i3 == -3) {
                return false;
            }
            if (i3 == -5) {
                if (this.Y == 2) {
                    this.o.b();
                    this.Y = 1;
                }
                b(this.q.f9797a);
                return true;
            } else if (this.o.d()) {
                if (this.Y == 2) {
                    this.o.b();
                    this.Y = 1;
                }
                this.c0 = true;
                if (!this.a0) {
                    C();
                    return false;
                }
                try {
                    if (!this.P) {
                        this.b0 = true;
                        this.z.queueInputBuffer(this.T, 0, 0, 0L, 4);
                        J();
                    }
                    return false;
                } catch (MediaCodec.CryptoException e2) {
                    throw ExoPlaybackException.createForRenderer(e2, n());
                }
            } else if (!this.f0 || this.o.e()) {
                this.f0 = false;
                boolean g2 = this.o.g();
                this.e0 = c(g2);
                if (this.e0) {
                    return false;
                }
                if (this.I && !g2) {
                    s.a(this.o.f9096d);
                    if (this.o.f9096d.position() == 0) {
                        return true;
                    }
                    this.I = false;
                }
                try {
                    long j = this.o.f9097e;
                    if (this.o.c()) {
                        this.s.add(Long.valueOf(j));
                    }
                    if (this.v != null) {
                        this.r.a(j, (long) this.v);
                        this.v = null;
                    }
                    this.o.f();
                    a(this.o);
                    if (g2) {
                        this.z.queueSecureInputBuffer(this.T, 0, a(this.o, i2), j, 0);
                    } else {
                        this.z.queueInputBuffer(this.T, 0, this.o.f9096d.limit(), j, 0);
                    }
                    J();
                    this.a0 = true;
                    this.Y = 0;
                    this.g0.f9088c++;
                    return true;
                } catch (MediaCodec.CryptoException e3) {
                    throw ExoPlaybackException.createForRenderer(e3, n());
                }
            } else {
                this.o.b();
                if (this.Y == 2) {
                    this.Y = 1;
                }
                return true;
            }
        }
    }

    public void v() throws ExoPlaybackException {
        this.S = -9223372036854775807L;
        J();
        K();
        this.f0 = true;
        this.e0 = false;
        this.W = false;
        this.s.clear();
        this.N = false;
        this.O = false;
        if (this.J || (this.K && this.b0)) {
            G();
            B();
        } else if (this.Z != 0) {
            G();
            B();
        } else {
            this.z.flush();
            this.a0 = false;
        }
        if (this.X && this.u != null) {
            this.Y = 1;
        }
    }

    public final MediaCodec w() {
        return this.z;
    }

    @Nullable
    public final a x() {
        return this.F;
    }

    public boolean y() {
        return false;
    }

    public long z() {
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

        public DecoderInitializationException(Format format, Throwable th, boolean z, int i2) {
            this("Decoder init failed: [" + i2 + "], " + format, th, format.f2379h, z, null, buildCustomDiagnosticInfo(i2), null);
        }

        public static String buildCustomDiagnosticInfo(int i2) {
            String str = i2 < 0 ? "neg_" : "";
            return "com.google.android.exoplayer.MediaCodecTrackRenderer_" + str + Math.abs(i2);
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
            this("Decoder init failed: " + str + ", " + format, th, format.f2379h, z, str, i0.f10860a >= 21 ? getDiagnosticInfoV21(th) : null, null);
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

    public static boolean e(String str) {
        return i0.f10863d.startsWith("SM-T230") && "OMX.MARVELL.VIDEO.HW.CODA7542DECODER".equals(str);
    }

    public List<a> a(b bVar, Format format, boolean z) throws MediaCodecUtil.DecoderQueryException {
        return bVar.a(format.f2379h, z);
    }

    public static boolean d(String str) {
        int i2 = i0.f10860a;
        return i2 < 18 || (i2 == 18 && ("OMX.SEC.avc.dec".equals(str) || "OMX.SEC.avc.dec.secure".equals(str))) || (i0.f10860a == 19 && i0.f10863d.startsWith("SM-G800") && ("OMX.Exynos.avc.dec".equals(str) || "OMX.Exynos.avc.dec.secure".equals(str)));
    }

    @Override // e.j.a.a.c
    public void a(boolean z) throws ExoPlaybackException {
        this.g0 = new d();
    }

    public final boolean c(boolean z) throws ExoPlaybackException {
        if (this.x == null || (!z && this.m)) {
            return false;
        }
        int state = this.x.getState();
        if (state != 1) {
            return state != 4;
        }
        throw ExoPlaybackException.createForRenderer(this.x.c(), n());
    }

    @Override // e.j.a.a.c
    public void a(long j, boolean z) throws ExoPlaybackException {
        this.c0 = false;
        this.d0 = false;
        if (this.z != null) {
            v();
        }
        this.r.a();
    }

    public static boolean c(String str) {
        return i0.f10860a == 21 && "OMX.google.aac.decoder".equals(str);
    }

    public final ByteBuffer b(int i2) {
        if (i0.f10860a >= 21) {
            return this.z.getInputBuffer(i2);
        }
        return this.Q[i2];
    }

    @Override // e.j.a.a.c, e.j.a.a.a0
    public final void a(float f2) throws ExoPlaybackException {
        this.A = f2;
        L();
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x0084, code lost:
        if (r6.n == r0.n) goto L_0x0086;
     */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0097  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void b(com.google.android.exoplayer2.Format r6) throws com.google.android.exoplayer2.ExoPlaybackException {
        /*
            r5 = this;
            com.google.android.exoplayer2.Format r0 = r5.u
            r5.u = r6
            r5.v = r6
            com.google.android.exoplayer2.Format r6 = r5.u
            com.google.android.exoplayer2.drm.DrmInitData r6 = r6.k
            r1 = 0
            if (r0 != 0) goto L_0x000f
            r2 = r1
            goto L_0x0011
        L_0x000f:
            com.google.android.exoplayer2.drm.DrmInitData r2 = r0.k
        L_0x0011:
            boolean r6 = e.j.a.a.w0.i0.a(r6, r2)
            r2 = 1
            r6 = r6 ^ r2
            if (r6 == 0) goto L_0x004f
            com.google.android.exoplayer2.Format r6 = r5.u
            com.google.android.exoplayer2.drm.DrmInitData r6 = r6.k
            if (r6 == 0) goto L_0x004d
            e.j.a.a.k0.j<e.j.a.a.k0.n> r6 = r5.l
            if (r6 == 0) goto L_0x003d
            android.os.Looper r1 = android.os.Looper.myLooper()
            com.google.android.exoplayer2.Format r3 = r5.u
            com.google.android.exoplayer2.drm.DrmInitData r3 = r3.k
            com.google.android.exoplayer2.drm.DrmSession r6 = r6.a(r1, r3)
            r5.y = r6
            com.google.android.exoplayer2.drm.DrmSession<e.j.a.a.k0.n> r6 = r5.y
            com.google.android.exoplayer2.drm.DrmSession<e.j.a.a.k0.n> r1 = r5.x
            if (r6 != r1) goto L_0x004f
            e.j.a.a.k0.j<e.j.a.a.k0.n> r1 = r5.l
            r1.a(r6)
            goto L_0x004f
        L_0x003d:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "Media requires a DrmSessionManager"
            r6.<init>(r0)
            int r0 = r5.n()
            com.google.android.exoplayer2.ExoPlaybackException r6 = com.google.android.exoplayer2.ExoPlaybackException.createForRenderer(r6, r0)
            throw r6
        L_0x004d:
            r5.y = r1
        L_0x004f:
            com.google.android.exoplayer2.drm.DrmSession<e.j.a.a.k0.n> r6 = r5.y
            com.google.android.exoplayer2.drm.DrmSession<e.j.a.a.k0.n> r1 = r5.x
            r3 = 0
            if (r6 != r1) goto L_0x0090
            android.media.MediaCodec r6 = r5.z
            if (r6 == 0) goto L_0x0090
            e.j.a.a.n0.a r1 = r5.F
            com.google.android.exoplayer2.Format r4 = r5.u
            int r6 = r5.a(r6, r1, r0, r4)
            if (r6 == 0) goto L_0x0090
            if (r6 == r2) goto L_0x0091
            r1 = 3
            if (r6 != r1) goto L_0x008a
            boolean r6 = r5.H
            if (r6 != 0) goto L_0x0090
            r5.X = r2
            r5.Y = r2
            int r6 = r5.G
            r1 = 2
            if (r6 == r1) goto L_0x0086
            if (r6 != r2) goto L_0x0087
            com.google.android.exoplayer2.Format r6 = r5.u
            int r1 = r6.m
            int r4 = r0.m
            if (r1 != r4) goto L_0x0087
            int r6 = r6.n
            int r0 = r0.n
            if (r6 != r0) goto L_0x0087
        L_0x0086:
            r3 = 1
        L_0x0087:
            r5.N = r3
            goto L_0x0091
        L_0x008a:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            r6.<init>()
            throw r6
        L_0x0090:
            r2 = 0
        L_0x0091:
            if (r2 != 0) goto L_0x0097
            r5.F()
            goto L_0x009a
        L_0x0097:
            r5.L()
        L_0x009a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.mediacodec.MediaCodecRenderer.b(com.google.android.exoplayer2.Format):void");
    }

    @Override // e.j.a.a.a0
    public void a(long j, long j2) throws ExoPlaybackException {
        if (this.d0) {
            H();
            return;
        }
        if (this.u == null) {
            this.p.b();
            int a2 = a(this.q, this.p, true);
            if (a2 == -5) {
                b(this.q.f9797a);
            } else if (a2 == -4) {
                e.j.a.a.w0.e.b(this.p.d());
                this.c0 = true;
                C();
                return;
            } else {
                return;
            }
        }
        B();
        if (this.z != null) {
            g0.a("drainAndFeed");
            do {
            } while (b(j, j2));
            do {
            } while (u());
            g0.a();
        } else {
            this.g0.f9089d += b(j);
            this.p.b();
            int a3 = a(this.q, this.p, false);
            if (a3 == -5) {
                b(this.q.f9797a);
            } else if (a3 == -4) {
                e.j.a.a.w0.e.b(this.p.d());
                this.c0 = true;
                C();
            }
        }
        this.g0.a();
    }

    public final boolean b(long j, long j2) throws ExoPlaybackException {
        boolean z;
        int i2;
        if (!A()) {
            if (!this.L || !this.b0) {
                i2 = this.z.dequeueOutputBuffer(this.t, z());
            } else {
                try {
                    i2 = this.z.dequeueOutputBuffer(this.t, z());
                } catch (IllegalStateException unused) {
                    C();
                    if (this.d0) {
                        G();
                    }
                    return false;
                }
            }
            if (i2 < 0) {
                if (i2 == -2) {
                    E();
                    return true;
                } else if (i2 == -3) {
                    D();
                    return true;
                } else {
                    if (this.P && (this.c0 || this.Z == 2)) {
                        C();
                    }
                    return false;
                }
            } else if (this.O) {
                this.O = false;
                this.z.releaseOutputBuffer(i2, false);
                return true;
            } else {
                MediaCodec.BufferInfo bufferInfo = this.t;
                if (bufferInfo.size != 0 || (bufferInfo.flags & 4) == 0) {
                    this.U = i2;
                    this.V = c(i2);
                    ByteBuffer byteBuffer = this.V;
                    if (byteBuffer != null) {
                        byteBuffer.position(this.t.offset);
                        ByteBuffer byteBuffer2 = this.V;
                        MediaCodec.BufferInfo bufferInfo2 = this.t;
                        byteBuffer2.limit(bufferInfo2.offset + bufferInfo2.size);
                    }
                    this.W = d(this.t.presentationTimeUs);
                    e(this.t.presentationTimeUs);
                } else {
                    C();
                    return false;
                }
            }
        }
        if (!this.L || !this.b0) {
            MediaCodec mediaCodec = this.z;
            ByteBuffer byteBuffer3 = this.V;
            int i3 = this.U;
            MediaCodec.BufferInfo bufferInfo3 = this.t;
            z = a(j, j2, mediaCodec, byteBuffer3, i3, bufferInfo3.flags, bufferInfo3.presentationTimeUs, this.W, this.w);
        } else {
            try {
                z = a(j, j2, this.z, this.V, this.U, this.t.flags, this.t.presentationTimeUs, this.W, this.w);
            } catch (IllegalStateException unused2) {
                C();
                if (this.d0) {
                    G();
                }
                return false;
            }
        }
        if (z) {
            c(this.t.presentationTimeUs);
            boolean z2 = (this.t.flags & 4) != 0;
            K();
            if (!z2) {
                return true;
            }
            C();
        }
        return false;
    }

    public final boolean a(MediaCrypto mediaCrypto, boolean z) throws DecoderInitializationException {
        if (this.D == null) {
            try {
                this.D = new ArrayDeque<>(b(z));
                this.E = null;
            } catch (MediaCodecUtil.DecoderQueryException e2) {
                throw new DecoderInitializationException(this.u, e2, z, (int) DecoderInitializationException.DECODER_QUERY_ERROR);
            }
        }
        if (!this.D.isEmpty()) {
            do {
                a peekFirst = this.D.peekFirst();
                if (!a(peekFirst)) {
                    return false;
                }
                try {
                    a(peekFirst, mediaCrypto);
                    return true;
                } catch (Exception e3) {
                    e.j.a.a.w0.o.b("MediaCodecRenderer", "Failed to initialize decoder: " + peekFirst, e3);
                    this.D.removeFirst();
                    DecoderInitializationException decoderInitializationException = new DecoderInitializationException(this.u, e3, z, peekFirst.f9788a);
                    DecoderInitializationException decoderInitializationException2 = this.E;
                    if (decoderInitializationException2 == null) {
                        this.E = decoderInitializationException;
                    } else {
                        this.E = decoderInitializationException2.copyWithFallbackException(decoderInitializationException);
                    }
                    if (this.D.isEmpty()) {
                        throw this.E;
                    }
                }
            } while (this.D.isEmpty());
            throw this.E;
        }
        throw new DecoderInitializationException(this.u, (Throwable) null, z, (int) DecoderInitializationException.NO_SUITABLE_DECODER_ERROR);
    }

    public final void a(a aVar, MediaCrypto mediaCrypto) throws Exception {
        String str = aVar.f9788a;
        L();
        boolean z = this.B > this.n;
        MediaCodec mediaCodec = null;
        try {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            g0.a("createCodec:" + str);
            mediaCodec = MediaCodec.createByCodecName(str);
            g0.a();
            g0.a("configureCodec");
            a(aVar, mediaCodec, this.u, mediaCrypto, z ? this.B : -1.0f);
            this.C = z;
            g0.a();
            g0.a("startCodec");
            mediaCodec.start();
            g0.a();
            long elapsedRealtime2 = SystemClock.elapsedRealtime();
            a(mediaCodec);
            this.z = mediaCodec;
            this.F = aVar;
            a(str, elapsedRealtime2, elapsedRealtime2 - elapsedRealtime);
        } catch (Exception e2) {
            if (mediaCodec != null) {
                I();
                mediaCodec.release();
            }
            throw e2;
        }
    }

    public static boolean b(a aVar) {
        String str = aVar.f9788a;
        return (i0.f10860a <= 17 && ("OMX.rk.video_decoder.avc".equals(str) || "OMX.allwinner.video.decoder.avc".equals(str))) || ("Amazon".equals(i0.f10862c) && "AFTS".equals(i0.f10863d) && aVar.f9793f);
    }

    public static boolean b(String str) {
        return (i0.f10860a <= 23 && "OMX.google.vorbis.decoder".equals(str)) || (i0.f10860a <= 19 && (("hb2000".equals(i0.f10861b) || "stvm8".equals(i0.f10861b)) && ("OMX.amlogic.avc.decoder.awesome".equals(str) || "OMX.amlogic.avc.decoder.awesome.secure".equals(str))));
    }

    public final void a(MediaCodec mediaCodec) {
        if (i0.f10860a < 21) {
            this.Q = mediaCodec.getInputBuffers();
            this.R = mediaCodec.getOutputBuffers();
        }
    }

    @Override // e.j.a.a.a0
    public boolean a() {
        return this.d0;
    }

    public static MediaCodec.CryptoInfo a(e eVar, int i2) {
        MediaCodec.CryptoInfo a2 = eVar.f9095c.a();
        if (i2 == 0) {
            return a2;
        }
        if (a2.numBytesOfClearData == null) {
            a2.numBytesOfClearData = new int[1];
        }
        int[] iArr = a2.numBytesOfClearData;
        iArr[0] = iArr[0] + i2;
        return a2;
    }

    public static boolean b(String str, Format format) {
        return i0.f10860a <= 18 && format.u == 1 && "OMX.MTK.AUDIO.DECODER.MP3".equals(str);
    }

    public final int a(String str) {
        if (i0.f10860a <= 25 && "OMX.Exynos.avc.dec.secure".equals(str) && (i0.f10863d.startsWith("SM-T585") || i0.f10863d.startsWith("SM-A510") || i0.f10863d.startsWith("SM-A520") || i0.f10863d.startsWith("SM-J700"))) {
            return 2;
        }
        if (i0.f10860a >= 24) {
            return 0;
        }
        if ("OMX.Nvidia.h264.decode".equals(str) || "OMX.Nvidia.h264.decode.secure".equals(str)) {
            return ("flounder".equals(i0.f10861b) || "flounder_lte".equals(i0.f10861b) || "grouper".equals(i0.f10861b) || "tilapia".equals(i0.f10861b)) ? 1 : 0;
        }
        return 0;
    }

    public static boolean a(String str, Format format) {
        return i0.f10860a < 21 && format.j.isEmpty() && "OMX.MTK.VIDEO.DECODER.AVC".equals(str);
    }
}
