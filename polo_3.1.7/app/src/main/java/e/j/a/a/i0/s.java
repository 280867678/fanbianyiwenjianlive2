package e.j.a.a.i0;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.pm.PackageManager;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Handler;
import android.support.annotation.CallSuper;
import android.support.annotation.Nullable;
import android.view.Surface;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.audio.AudioProcessor;
import com.google.android.exoplayer2.audio.AudioSink;
import com.google.android.exoplayer2.audio.DefaultAudioSink;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.mediacodec.MediaCodecRenderer;
import com.google.android.exoplayer2.mediacodec.MediaCodecUtil;
import com.lzy.okgo.model.Progress;
import e.j.a.a.c;
import e.j.a.a.i0.l;
import e.j.a.a.j0.e;
import e.j.a.a.k0.j;
import e.j.a.a.k0.n;
import e.j.a.a.u;
import e.j.a.a.w0.i0;
import e.j.a.a.w0.o;
import e.j.a.a.w0.q;
import e.j.a.a.w0.r;
import java.util.Collections;
import java.util.List;

/* compiled from: MediaCodecAudioRenderer.java */
@TargetApi(16)
/* loaded from: classes.dex */
public class s extends MediaCodecRenderer implements q {
    public final Context i0;
    public final l.a j0;
    public final AudioSink k0;
    public final long[] l0;
    public int m0;
    public boolean n0;
    public boolean o0;
    public boolean p0;
    public MediaFormat q0;
    public int r0;
    public int s0;
    public int t0;
    public int u0;
    public long v0;
    public boolean w0;
    public boolean x0;
    public long y0;
    public int z0;

    public s(Context context, e.j.a.a.n0.b bVar, @Nullable j<n> jVar, boolean z, @Nullable Handler handler, @Nullable l lVar, @Nullable i iVar, AudioProcessor... audioProcessorArr) {
        this(context, bVar, jVar, z, handler, lVar, new DefaultAudioSink(iVar, audioProcessorArr));
    }

    public static boolean f(String str) {
        return i0.f10860a < 24 && "OMX.SEC.aac.dec".equals(str) && "samsung".equals(i0.f10862c) && (i0.f10861b.startsWith("zeroflte") || i0.f10861b.startsWith("herolte") || i0.f10861b.startsWith("heroqlte"));
    }

    public static boolean g(String str) {
        return i0.f10860a < 21 && "OMX.SEC.mp3.dec".equals(str) && "samsung".equals(i0.f10862c) && (i0.f10861b.startsWith("baffin") || i0.f10861b.startsWith("grand") || i0.f10861b.startsWith("fortuna") || i0.f10861b.startsWith("gprimelte") || i0.f10861b.startsWith("j2y18lte") || i0.f10861b.startsWith("ms01"));
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    public void H() throws ExoPlaybackException {
        try {
            this.k0.c();
        } catch (AudioSink.WriteException e2) {
            throw ExoPlaybackException.createForRenderer(e2, n());
        }
    }

    public void M() {
    }

    public final void N() {
        long a2 = this.k0.a(a());
        if (a2 != Long.MIN_VALUE) {
            if (!this.x0) {
                a2 = Math.max(this.v0, a2);
            }
            this.v0 = a2;
            this.x0 = false;
        }
    }

    public void a(int i2, long j, long j2) {
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    public void b(Format format) throws ExoPlaybackException {
        super.b(format);
        this.j0.a(format);
        this.r0 = "audio/raw".equals(format.f2379h) ? format.w : 2;
        this.s0 = format.u;
        this.t0 = format.x;
        this.u0 = format.y;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    @CallSuper
    public void c(long j) {
        while (this.z0 != 0 && j >= this.l0[0]) {
            this.k0.f();
            this.z0--;
            long[] jArr = this.l0;
            System.arraycopy(jArr, 1, jArr, 0, this.z0);
        }
    }

    @Override // e.j.a.a.w0.q
    public long d() {
        if (getState() == 2) {
            N();
        }
        return this.v0;
    }

    public void d(int i2) {
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, e.j.a.a.a0
    public boolean isReady() {
        return this.k0.d() || super.isReady();
    }

    @Override // e.j.a.a.c, e.j.a.a.a0
    public q k() {
        return this;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, e.j.a.a.c
    public void q() {
        try {
            this.y0 = -9223372036854775807L;
            this.z0 = 0;
            this.k0.release();
            try {
                super.q();
            } finally {
            }
        } catch (Throwable th) {
            try {
                super.q();
                throw th;
            } finally {
            }
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, e.j.a.a.c
    public void r() {
        super.r();
        this.k0.play();
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, e.j.a.a.c
    public void s() {
        N();
        this.k0.pause();
        super.s();
    }

    /* compiled from: MediaCodecAudioRenderer.java */
    /* loaded from: classes.dex */
    public final class b implements AudioSink.a {
        public b() {
        }

        @Override // com.google.android.exoplayer2.audio.AudioSink.a
        public void a() {
            s.this.M();
            s.this.x0 = true;
        }

        @Override // com.google.android.exoplayer2.audio.AudioSink.a
        public void onAudioSessionId(int i2) {
            s.this.j0.a(i2);
            s.this.d(i2);
        }

        @Override // com.google.android.exoplayer2.audio.AudioSink.a
        public void a(int i2, long j, long j2) {
            s.this.j0.a(i2, j, j2);
            s.this.a(i2, j, j2);
        }
    }

    public s(Context context, e.j.a.a.n0.b bVar, @Nullable j<n> jVar, boolean z, @Nullable Handler handler, @Nullable l lVar, AudioSink audioSink) {
        super(1, bVar, jVar, z, 44100.0f);
        this.i0 = context.getApplicationContext();
        this.k0 = audioSink;
        this.y0 = -9223372036854775807L;
        this.l0 = new long[10];
        this.j0 = new l.a(handler, lVar);
        audioSink.a(new b());
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    public int a(e.j.a.a.n0.b bVar, j<n> jVar, Format format) throws MediaCodecUtil.DecoderQueryException {
        boolean z;
        String str = format.f2379h;
        if (!r.j(str)) {
            return 0;
        }
        int i2 = i0.f10860a >= 21 ? 32 : 0;
        boolean a2 = c.a(jVar, format.k);
        int i3 = 4;
        int i4 = 8;
        if (a2 && a(format.u, str) && bVar.a() != null) {
            return i2 | 8 | 4;
        }
        if (("audio/raw".equals(str) && !this.k0.a(format.u, format.w)) || !this.k0.a(format.u, 2)) {
            return 1;
        }
        DrmInitData drmInitData = format.k;
        if (drmInitData != null) {
            z = false;
            for (int i5 = 0; i5 < drmInitData.f2414e; i5++) {
                z |= drmInitData.a(i5).f2420g;
            }
        } else {
            z = false;
        }
        List<e.j.a.a.n0.a> a3 = bVar.a(format.f2379h, z);
        if (a3.isEmpty()) {
            return (!z || bVar.a(format.f2379h, false).isEmpty()) ? 1 : 2;
        }
        if (!a2) {
            return 2;
        }
        e.j.a.a.n0.a aVar = a3.get(0);
        boolean a4 = aVar.a(format);
        if (a4 && aVar.b(format)) {
            i4 = 16;
        }
        if (!a4) {
            i3 = 3;
        }
        return i4 | i2 | i3;
    }

    @Override // e.j.a.a.w0.q
    public u b() {
        return this.k0.b();
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    public List<e.j.a.a.n0.a> a(e.j.a.a.n0.b bVar, Format format, boolean z) throws MediaCodecUtil.DecoderQueryException {
        e.j.a.a.n0.a a2;
        if (!a(format.u, format.f2379h) || (a2 = bVar.a()) == null) {
            return super.a(bVar, format, z);
        }
        return Collections.singletonList(a2);
    }

    public boolean a(int i2, String str) {
        return this.k0.a(i2, r.c(str));
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    public void a(e.j.a.a.n0.a aVar, MediaCodec mediaCodec, Format format, MediaCrypto mediaCrypto, float f2) {
        this.m0 = a(aVar, format, o());
        this.o0 = f(aVar.f9788a);
        this.p0 = g(aVar.f9788a);
        this.n0 = aVar.f9794g;
        String str = aVar.f9789b;
        if (str == null) {
            str = "audio/raw";
        }
        MediaFormat a2 = a(format, str, this.m0, f2);
        mediaCodec.configure(a2, (Surface) null, mediaCrypto, 0);
        if (this.n0) {
            this.q0 = a2;
            this.q0.setString("mime", format.f2379h);
            return;
        }
        this.q0 = null;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    public int a(MediaCodec mediaCodec, e.j.a.a.n0.a aVar, Format format, Format format2) {
        return (a(aVar, format2) <= this.m0 && aVar.a(format, format2, true) && format.x == 0 && format.y == 0 && format2.x == 0 && format2.y == 0) ? 1 : 0;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    public float a(float f2, Format format, Format[] formatArr) {
        int i2 = -1;
        for (Format format2 : formatArr) {
            int i3 = format2.v;
            if (i3 != -1) {
                i2 = Math.max(i2, i3);
            }
        }
        if (i2 == -1) {
            return -1.0f;
        }
        return f2 * i2;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    public void a(String str, long j, long j2) {
        this.j0.a(str, j, j2);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    public void a(MediaCodec mediaCodec, MediaFormat mediaFormat) throws ExoPlaybackException {
        int i2;
        int[] iArr;
        int i3;
        MediaFormat mediaFormat2 = this.q0;
        if (mediaFormat2 != null) {
            i2 = r.c(mediaFormat2.getString("mime"));
            mediaFormat = this.q0;
        } else {
            i2 = this.r0;
        }
        int integer = mediaFormat.getInteger("channel-count");
        int integer2 = mediaFormat.getInteger("sample-rate");
        if (!this.o0 || integer != 6 || (i3 = this.s0) >= 6) {
            iArr = null;
        } else {
            iArr = new int[i3];
            for (int i4 = 0; i4 < this.s0; i4++) {
                iArr[i4] = i4;
            }
        }
        try {
            this.k0.a(i2, integer, integer2, 0, iArr, this.t0, this.u0);
        } catch (AudioSink.ConfigurationException e2) {
            throw ExoPlaybackException.createForRenderer(e2, n());
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, e.j.a.a.c
    public void a(boolean z) throws ExoPlaybackException {
        super.a(z);
        this.j0.b(this.g0);
        int i2 = m().f8877a;
        if (i2 != 0) {
            this.k0.a(i2);
        } else {
            this.k0.e();
        }
    }

    @Override // e.j.a.a.c
    public void a(Format[] formatArr, long j) throws ExoPlaybackException {
        super.a(formatArr, j);
        if (this.y0 != -9223372036854775807L) {
            int i2 = this.z0;
            if (i2 == this.l0.length) {
                o.d("MediaCodecAudioRenderer", "Too many stream changes, so dropping change at " + this.l0[this.z0 - 1]);
            } else {
                this.z0 = i2 + 1;
            }
            this.l0[this.z0 - 1] = this.y0;
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, e.j.a.a.c
    public void a(long j, boolean z) throws ExoPlaybackException {
        super.a(j, z);
        this.k0.reset();
        this.v0 = j;
        this.w0 = true;
        this.x0 = true;
        this.y0 = -9223372036854775807L;
        this.z0 = 0;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, e.j.a.a.a0
    public boolean a() {
        return super.a() && this.k0.a();
    }

    @Override // e.j.a.a.w0.q
    public u a(u uVar) {
        return this.k0.a(uVar);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    public void a(e eVar) {
        if (this.w0 && !eVar.c()) {
            if (Math.abs(eVar.f9097e - this.v0) > 500000) {
                this.v0 = eVar.f9097e;
            }
            this.w0 = false;
        }
        this.y0 = Math.max(eVar.f9097e, this.y0);
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0017, code lost:
        if (r1 != (-9223372036854775807L)) goto L_0x001b;
     */
    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean a(long r1, long r3, android.media.MediaCodec r5, java.nio.ByteBuffer r6, int r7, int r8, long r9, boolean r11, com.google.android.exoplayer2.Format r12) throws com.google.android.exoplayer2.ExoPlaybackException {
        /*
            r0 = this;
            boolean r1 = r0.p0
            if (r1 == 0) goto L_0x001a
            r1 = 0
            int r3 = (r9 > r1 ? 1 : (r9 == r1 ? 0 : -1))
            if (r3 != 0) goto L_0x001a
            r1 = r8 & 4
            if (r1 == 0) goto L_0x001a
            long r1 = r0.y0
            r3 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r12 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r12 == 0) goto L_0x001a
            goto L_0x001b
        L_0x001a:
            r1 = r9
        L_0x001b:
            boolean r3 = r0.n0
            r4 = 0
            r9 = 1
            if (r3 == 0) goto L_0x0029
            r3 = r8 & 2
            if (r3 == 0) goto L_0x0029
            r5.releaseOutputBuffer(r7, r4)
            return r9
        L_0x0029:
            if (r11 == 0) goto L_0x003b
            r5.releaseOutputBuffer(r7, r4)
            e.j.a.a.j0.d r1 = r0.g0
            int r2 = r1.f9091f
            int r2 = r2 + r9
            r1.f9091f = r2
            com.google.android.exoplayer2.audio.AudioSink r1 = r0.k0
            r1.f()
            return r9
        L_0x003b:
            com.google.android.exoplayer2.audio.AudioSink r3 = r0.k0     // Catch: WriteException -> 0x004f, InitializationException -> 0x0051
            boolean r1 = r3.a(r6, r1)     // Catch: WriteException -> 0x004f, InitializationException -> 0x0051
            if (r1 == 0) goto L_0x004e
            r5.releaseOutputBuffer(r7, r4)     // Catch: WriteException -> 0x004f, InitializationException -> 0x0051
            e.j.a.a.j0.d r1 = r0.g0     // Catch: WriteException -> 0x004f, InitializationException -> 0x0051
            int r2 = r1.f9090e     // Catch: WriteException -> 0x004f, InitializationException -> 0x0051
            int r2 = r2 + r9
            r1.f9090e = r2     // Catch: WriteException -> 0x004f, InitializationException -> 0x0051
            return r9
        L_0x004e:
            return r4
        L_0x004f:
            r1 = move-exception
            goto L_0x0052
        L_0x0051:
            r1 = move-exception
        L_0x0052:
            int r2 = r0.n()
            com.google.android.exoplayer2.ExoPlaybackException r1 = com.google.android.exoplayer2.ExoPlaybackException.createForRenderer(r1, r2)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: e.j.a.a.i0.s.a(long, long, android.media.MediaCodec, java.nio.ByteBuffer, int, int, long, boolean, com.google.android.exoplayer2.Format):boolean");
    }

    @Override // e.j.a.a.c, e.j.a.a.y.b
    public void a(int i2, @Nullable Object obj) throws ExoPlaybackException {
        if (i2 == 2) {
            this.k0.a(((Float) obj).floatValue());
        } else if (i2 == 3) {
            this.k0.a((h) obj);
        } else if (i2 != 5) {
            super.a(i2, obj);
        } else {
            this.k0.a((o) obj);
        }
    }

    public int a(e.j.a.a.n0.a aVar, Format format, Format[] formatArr) {
        int a2 = a(aVar, format);
        if (formatArr.length == 1) {
            return a2;
        }
        int i2 = a2;
        for (Format format2 : formatArr) {
            if (aVar.a(format, format2, false)) {
                i2 = Math.max(i2, a(aVar, format2));
            }
        }
        return i2;
    }

    public final int a(e.j.a.a.n0.a aVar, Format format) {
        PackageManager packageManager;
        if (i0.f10860a < 24 && "OMX.google.raw.decoder".equals(aVar.f9788a)) {
            boolean z = true;
            if (i0.f10860a == 23 && (packageManager = this.i0.getPackageManager()) != null && packageManager.hasSystemFeature("android.software.leanback")) {
                z = false;
            }
            if (z) {
                return -1;
            }
        }
        return format.f2380i;
    }

    @SuppressLint({"InlinedApi"})
    public MediaFormat a(Format format, String str, int i2, float f2) {
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", str);
        mediaFormat.setInteger("channel-count", format.u);
        mediaFormat.setInteger("sample-rate", format.v);
        e.j.a.a.n0.c.a(mediaFormat, format.j);
        e.j.a.a.n0.c.a(mediaFormat, "max-input-size", i2);
        if (i0.f10860a >= 23) {
            mediaFormat.setInteger(Progress.PRIORITY, 0);
            if (f2 != -1.0f) {
                mediaFormat.setFloat("operating-rate", f2);
            }
        }
        return mediaFormat;
    }
}
