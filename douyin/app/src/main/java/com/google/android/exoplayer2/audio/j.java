package com.google.android.exoplayer2.audio;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.pm.PackageManager;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Handler;
import android.view.Surface;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.audio.AudioSink;
import com.google.android.exoplayer2.audio.d;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.drm.h;
import com.google.android.exoplayer2.mediacodec.MediaCodecRenderer;
import com.google.android.exoplayer2.mediacodec.MediaCodecUtil;
import com.google.android.exoplayer2.mediacodec.c;
import com.google.android.exoplayer2.s;
import com.google.android.exoplayer2.util.b0;
import com.google.android.exoplayer2.util.m;
import com.google.android.exoplayer2.util.n;
import com.lzy.okgo.model.Progress;
import java.nio.ByteBuffer;
import tv.danmaku.ijk.media.player.n.e;

/* compiled from: MediaCodecAudioRenderer.java */
@TargetApi(16)
/* loaded from: classes.dex */
public class j extends MediaCodecRenderer implements m {
    private final Context A1;
    private final d.a B1;
    private final AudioSink C1;
    private int D1;
    private boolean E1;
    private boolean F1;
    private MediaFormat G1;
    private int H1;
    private int I1;
    private int J1;
    private int K1;
    private long L1;
    private boolean M1;
    private boolean N1;

    public j(Context context, com.google.android.exoplayer2.mediacodec.b bVar) {
        this(context, bVar, (com.google.android.exoplayer2.drm.d<h>) null, false);
    }

    private void C() {
        long a2 = this.C1.a(b());
        if (a2 != Long.MIN_VALUE) {
            if (!this.N1) {
                a2 = Math.max(this.L1, a2);
            }
            this.L1 = a2;
            this.N1 = false;
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    protected void A() throws ExoPlaybackException {
        try {
            this.C1.d();
        } catch (AudioSink.WriteException e) {
            throw ExoPlaybackException.createForRenderer(e, o());
        }
    }

    protected void B() {
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    protected int a(MediaCodec mediaCodec, com.google.android.exoplayer2.mediacodec.a aVar, Format format, Format format2) {
        return 0;
    }

    protected void a(int i, long j, long j2) {
    }

    protected void b(int i) {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    public void b(Format format) throws ExoPlaybackException {
        super.b(format);
        this.B1.a(format);
        this.H1 = n.w.equals(format.t0) ? format.I0 : 2;
        this.I1 = format.G0;
        this.J1 = format.J0;
        this.K1 = format.K0;
    }

    @Override // com.google.android.exoplayer2.util.m
    public s c() {
        return this.C1.c();
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.Renderer
    public boolean isReady() {
        return this.C1.e() || super.isReady();
    }

    @Override // com.google.android.exoplayer2.a, com.google.android.exoplayer2.Renderer
    public m l() {
        return this;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.a
    public void r() {
        try {
            this.C1.release();
            try {
                super.r();
            } finally {
            }
        } catch (Throwable th) {
            try {
                super.r();
                throw th;
            } finally {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.a
    public void s() {
        super.s();
        this.C1.play();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.a
    public void t() {
        C();
        this.C1.pause();
        super.t();
    }

    /* compiled from: MediaCodecAudioRenderer.java */
    /* loaded from: classes.dex */
    private final class b implements AudioSink.a {
        private b() {
        }

        @Override // com.google.android.exoplayer2.audio.AudioSink.a
        public void a(int i) {
            j.this.B1.a(i);
            j.this.b(i);
        }

        @Override // com.google.android.exoplayer2.audio.AudioSink.a
        public void a() {
            j.this.B();
            j.this.N1 = true;
        }

        @Override // com.google.android.exoplayer2.audio.AudioSink.a
        public void a(int i, long j, long j2) {
            j.this.B1.a(i, j, j2);
            j.this.a(i, j, j2);
        }
    }

    public j(Context context, com.google.android.exoplayer2.mediacodec.b bVar, @Nullable com.google.android.exoplayer2.drm.d<h> dVar, boolean z) {
        this(context, bVar, dVar, z, null, null);
    }

    public j(Context context, com.google.android.exoplayer2.mediacodec.b bVar, @Nullable Handler handler, @Nullable d dVar) {
        this(context, bVar, null, false, handler, dVar);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    protected int a(com.google.android.exoplayer2.mediacodec.b bVar, com.google.android.exoplayer2.drm.d<h> dVar, Format format) throws MediaCodecUtil.DecoderQueryException {
        boolean z;
        int i;
        int i2;
        String str = format.t0;
        boolean z2 = false;
        if (!n.k(str)) {
            return 0;
        }
        int i3 = b0.f5637a >= 21 ? 32 : 0;
        boolean a2 = com.google.android.exoplayer2.a.a(dVar, format.w0);
        int i4 = 4;
        if (a2 && a(str) && bVar.a() != null) {
            return i3 | 8 | 4;
        }
        if ((n.w.equals(str) && !this.C1.c(format.I0)) || !this.C1.c(2)) {
            return 1;
        }
        DrmInitData drmInitData = format.w0;
        if (drmInitData != null) {
            z = false;
            for (int i5 = 0; i5 < drmInitData.r0; i5++) {
                z |= drmInitData.a(i5).t0;
            }
        } else {
            z = false;
        }
        com.google.android.exoplayer2.mediacodec.a a3 = bVar.a(str, z);
        if (a3 == null) {
            return (!z || bVar.a(str, false) == null) ? 1 : 2;
        }
        if (!a2) {
            return 2;
        }
        if (b0.f5637a < 21 || (((i = format.H0) == -1 || a3.b(i)) && ((i2 = format.G0) == -1 || a3.a(i2)))) {
            z2 = true;
        }
        if (!z2) {
            i4 = 3;
        }
        return i3 | 8 | i4;
    }

    public j(Context context, com.google.android.exoplayer2.mediacodec.b bVar, @Nullable com.google.android.exoplayer2.drm.d<h> dVar, boolean z, @Nullable Handler handler, @Nullable d dVar2) {
        this(context, bVar, dVar, z, handler, dVar2, null, new AudioProcessor[0]);
    }

    public j(Context context, com.google.android.exoplayer2.mediacodec.b bVar, @Nullable com.google.android.exoplayer2.drm.d<h> dVar, boolean z, @Nullable Handler handler, @Nullable d dVar2, @Nullable com.google.android.exoplayer2.audio.b bVar2, AudioProcessor... audioProcessorArr) {
        this(context, bVar, dVar, z, handler, dVar2, new DefaultAudioSink(bVar2, audioProcessorArr));
    }

    public j(Context context, com.google.android.exoplayer2.mediacodec.b bVar, @Nullable com.google.android.exoplayer2.drm.d<h> dVar, boolean z, @Nullable Handler handler, @Nullable d dVar2, AudioSink audioSink) {
        super(1, bVar, dVar, z);
        this.A1 = context.getApplicationContext();
        this.C1 = audioSink;
        this.B1 = new d.a(handler, dVar2);
        audioSink.a(new b());
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.Renderer
    public boolean b() {
        return super.b() && this.C1.b();
    }

    private static boolean b(String str) {
        return b0.f5637a < 24 && "OMX.SEC.aac.dec".equals(str) && "samsung".equals(b0.f5639c) && (b0.f5638b.startsWith("zeroflte") || b0.f5638b.startsWith("herolte") || b0.f5638b.startsWith("heroqlte"));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    public com.google.android.exoplayer2.mediacodec.a a(com.google.android.exoplayer2.mediacodec.b bVar, Format format, boolean z) throws MediaCodecUtil.DecoderQueryException {
        com.google.android.exoplayer2.mediacodec.a a2;
        return (!a(format.t0) || (a2 = bVar.a()) == null) ? super.a(bVar, format, z) : a2;
    }

    protected boolean a(String str) {
        int c2 = n.c(str);
        return c2 != 0 && this.C1.c(c2);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    protected void a(com.google.android.exoplayer2.mediacodec.a aVar, MediaCodec mediaCodec, Format format, MediaCrypto mediaCrypto) {
        this.D1 = a(aVar, format, p());
        this.F1 = b(aVar.f4956a);
        this.E1 = aVar.g;
        String str = aVar.f4957b;
        if (str == null) {
            str = n.w;
        }
        MediaFormat a2 = a(format, str, this.D1);
        mediaCodec.configure(a2, (Surface) null, mediaCrypto, 0);
        if (this.E1) {
            this.G1 = a2;
            this.G1.setString(e.f10710a, format.t0);
            return;
        }
        this.G1 = null;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    protected void a(String str, long j, long j2) {
        this.B1.a(str, j, j2);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    protected void a(MediaCodec mediaCodec, MediaFormat mediaFormat) throws ExoPlaybackException {
        int i;
        int[] iArr;
        int i2;
        MediaFormat mediaFormat2 = this.G1;
        if (mediaFormat2 != null) {
            i = n.c(mediaFormat2.getString(e.f10710a));
            mediaFormat = this.G1;
        } else {
            i = this.H1;
        }
        int integer = mediaFormat.getInteger("channel-count");
        int integer2 = mediaFormat.getInteger("sample-rate");
        if (!this.F1 || integer != 6 || (i2 = this.I1) >= 6) {
            iArr = null;
        } else {
            iArr = new int[i2];
            for (int i3 = 0; i3 < this.I1; i3++) {
                iArr[i3] = i3;
            }
        }
        try {
            this.C1.a(i, integer, integer2, 0, iArr, this.J1, this.K1);
        } catch (AudioSink.ConfigurationException e) {
            throw ExoPlaybackException.createForRenderer(e, o());
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.a
    public void a(boolean z) throws ExoPlaybackException {
        super.a(z);
        this.B1.b(this.j1);
        int i = n().f5721a;
        if (i != 0) {
            this.C1.b(i);
        } else {
            this.C1.f();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.a
    public void a(long j, boolean z) throws ExoPlaybackException {
        super.a(j, z);
        this.C1.a();
        this.L1 = j;
        this.M1 = true;
        this.N1 = true;
    }

    @Override // com.google.android.exoplayer2.util.m
    public long a() {
        if (getState() == 2) {
            C();
        }
        return this.L1;
    }

    @Override // com.google.android.exoplayer2.util.m
    public s a(s sVar) {
        return this.C1.a(sVar);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    protected void a(DecoderInputBuffer decoderInputBuffer) {
        if (this.M1 && !decoderInputBuffer.f()) {
            if (Math.abs(decoderInputBuffer.r0 - this.L1) > 500000) {
                this.L1 = decoderInputBuffer.r0;
            }
            this.M1 = false;
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    protected boolean a(long j, long j2, MediaCodec mediaCodec, ByteBuffer byteBuffer, int i, int i2, long j3, boolean z) throws ExoPlaybackException {
        if (this.E1 && (i2 & 2) != 0) {
            mediaCodec.releaseOutputBuffer(i, false);
            return true;
        } else if (z) {
            mediaCodec.releaseOutputBuffer(i, false);
            this.j1.f++;
            this.C1.g();
            return true;
        } else {
            try {
                if (!this.C1.a(byteBuffer, j3)) {
                    return false;
                }
                mediaCodec.releaseOutputBuffer(i, false);
                this.j1.e++;
                return true;
            } catch (AudioSink.InitializationException | AudioSink.WriteException e) {
                throw ExoPlaybackException.createForRenderer(e, o());
            }
        }
    }

    @Override // com.google.android.exoplayer2.a, com.google.android.exoplayer2.u.b
    public void a(int i, Object obj) throws ExoPlaybackException {
        if (i == 2) {
            this.C1.a(((Float) obj).floatValue());
        } else if (i != 3) {
            super.a(i, obj);
        } else {
            this.C1.a((com.google.android.exoplayer2.audio.a) obj);
        }
    }

    protected int a(com.google.android.exoplayer2.mediacodec.a aVar, Format format, Format[] formatArr) {
        return a(aVar, format);
    }

    private int a(com.google.android.exoplayer2.mediacodec.a aVar, Format format) {
        PackageManager packageManager;
        if (b0.f5637a < 24 && "OMX.google.raw.decoder".equals(aVar.f4956a)) {
            boolean z = true;
            if (b0.f5637a == 23 && (packageManager = this.A1.getPackageManager()) != null && packageManager.hasSystemFeature("android.software.leanback")) {
                z = false;
            }
            if (z) {
                return -1;
            }
        }
        return format.u0;
    }

    @SuppressLint({"InlinedApi"})
    protected MediaFormat a(Format format, String str, int i) {
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString(e.f10710a, str);
        mediaFormat.setInteger("channel-count", format.G0);
        mediaFormat.setInteger("sample-rate", format.H0);
        c.a(mediaFormat, format.v0);
        c.a(mediaFormat, "max-input-size", i);
        if (b0.f5637a >= 23) {
            mediaFormat.setInteger(Progress.PRIORITY, 0);
        }
        return mediaFormat;
    }

    private static boolean a(Format format, Format format2) {
        return format.t0.equals(format2.t0) && format.G0 == format2.G0 && format.H0 == format2.H0 && format.J0 == 0 && format.K0 == 0 && format2.J0 == 0 && format2.K0 == 0 && format.b(format2);
    }
}
