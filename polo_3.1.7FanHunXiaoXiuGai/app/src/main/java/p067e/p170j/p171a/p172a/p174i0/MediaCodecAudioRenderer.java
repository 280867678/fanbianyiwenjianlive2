package p067e.p170j.p171a.p172a.p174i0;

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
import java.util.Collections;
import java.util.List;
import p067e.p170j.p171a.p172a.BaseRenderer;
import p067e.p170j.p171a.p172a.PlaybackParameters;
import p067e.p170j.p171a.p172a.p174i0.AudioRendererEventListener;
import p067e.p170j.p171a.p172a.p175j0.DecoderInputBuffer;
import p067e.p170j.p171a.p172a.p176k0.DrmSessionManager;
import p067e.p170j.p171a.p172a.p176k0.FrameworkMediaCrypto;
import p067e.p170j.p171a.p172a.p189n0.MediaCodecInfo;
import p067e.p170j.p171a.p172a.p189n0.MediaCodecSelector;
import p067e.p170j.p171a.p172a.p189n0.MediaFormatUtil;
import p067e.p170j.p171a.p172a.p219w0.C4643i0;
import p067e.p170j.p171a.p172a.p219w0.C4646o;
import p067e.p170j.p171a.p172a.p219w0.MediaClock;
import p067e.p170j.p171a.p172a.p219w0.MimeTypes;

@TargetApi(16)
/* renamed from: e.j.a.a.i0.s */
/* loaded from: classes.dex */
public class MediaCodecAudioRenderer extends MediaCodecRenderer implements MediaClock {

    /* renamed from: i0 */
    public final Context f13554i0;

    /* renamed from: j0 */
    public final AudioRendererEventListener.C4373a f13555j0;

    /* renamed from: k0 */
    public final AudioSink f13556k0;

    /* renamed from: l0 */
    public final long[] f13557l0;

    /* renamed from: m0 */
    public int f13558m0;

    /* renamed from: n0 */
    public boolean f13559n0;

    /* renamed from: o0 */
    public boolean f13560o0;

    /* renamed from: p0 */
    public boolean f13561p0;

    /* renamed from: q0 */
    public MediaFormat f13562q0;

    /* renamed from: r0 */
    public int f13563r0;

    /* renamed from: s0 */
    public int f13564s0;

    /* renamed from: t0 */
    public int f13565t0;

    /* renamed from: u0 */
    public int f13566u0;

    /* renamed from: v0 */
    public long f13567v0;

    /* renamed from: w0 */
    public boolean f13568w0;

    /* renamed from: x0 */
    public boolean f13569x0;

    /* renamed from: y0 */
    public long f13570y0;

    /* renamed from: z0 */
    public int f13571z0;

    public MediaCodecAudioRenderer(Context context, MediaCodecSelector bVar, @Nullable DrmSessionManager<FrameworkMediaCrypto> jVar, boolean z, @Nullable Handler handler, @Nullable AudioRendererEventListener lVar, @Nullable AudioCapabilities iVar, AudioProcessor... audioProcessorArr) {
        this(context, bVar, jVar, z, handler, lVar, new DefaultAudioSink(iVar, audioProcessorArr));
    }

    /* renamed from: f */
    public static boolean m8578f(String str) {
        return C4643i0.f16423a < 24 && "OMX.SEC.aac.dec".equals(str) && "samsung".equals(C4643i0.f16425c) && (C4643i0.f16424b.startsWith("zeroflte") || C4643i0.f16424b.startsWith("herolte") || C4643i0.f16424b.startsWith("heroqlte"));
    }

    /* renamed from: g */
    public static boolean m8577g(String str) {
        return C4643i0.f16423a < 21 && "OMX.SEC.mp3.dec".equals(str) && "samsung".equals(C4643i0.f16425c) && (C4643i0.f16424b.startsWith("baffin") || C4643i0.f16424b.startsWith("grand") || C4643i0.f16424b.startsWith("fortuna") || C4643i0.f16424b.startsWith("gprimelte") || C4643i0.f16424b.startsWith("j2y18lte") || C4643i0.f16424b.startsWith("ms01"));
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /* renamed from: H */
    public void mo8590H() throws ExoPlaybackException {
        try {
            this.f13556k0.mo19223c();
        } catch (AudioSink.WriteException e) {
            throw ExoPlaybackException.createForRenderer(e, m8810n());
        }
    }

    /* renamed from: M */
    public void m8589M() {
    }

    /* renamed from: N */
    public final void m8588N() {
        long a = this.f13556k0.mo19230a(mo5979a());
        if (a != Long.MIN_VALUE) {
            if (!this.f13569x0) {
                a = Math.max(this.f13567v0, a);
            }
            this.f13567v0 = a;
            this.f13569x0 = false;
        }
    }

    /* renamed from: a */
    public void m8587a(int i, long j, long j2) {
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /* renamed from: b */
    public void mo6032b(Format format) throws ExoPlaybackException {
        super.mo6032b(format);
        this.f13555j0.m8645a(format);
        this.f13563r0 = "audio/raw".equals(format.f3250h) ? format.f3265w : 2;
        this.f13564s0 = format.f3263u;
        this.f13565t0 = format.f3266x;
        this.f13566u0 = format.f3267y;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    @CallSuper
    /* renamed from: c */
    public void mo6030c(long j) {
        while (this.f13571z0 != 0 && j >= this.f13557l0[0]) {
            this.f13556k0.mo19213f();
            this.f13571z0--;
            long[] jArr = this.f13557l0;
            System.arraycopy(jArr, 1, jArr, 0, this.f13571z0);
        }
    }

    @Override // p067e.p170j.p171a.p172a.p219w0.MediaClock
    /* renamed from: d */
    public long mo6175d() {
        if (getState() == 2) {
            m8588N();
        }
        return this.f13567v0;
    }

    /* renamed from: d */
    public void m8579d(int i) {
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, p067e.p170j.p171a.p172a.Renderer
    public boolean isReady() {
        return this.f13556k0.mo19219d() || super.isReady();
    }

    @Override // p067e.p170j.p171a.p172a.BaseRenderer, p067e.p170j.p171a.p172a.Renderer
    /* renamed from: k */
    public MediaClock mo8576k() {
        return this;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, p067e.p170j.p171a.p172a.BaseRenderer
    /* renamed from: q */
    public void mo5973q() {
        try {
            this.f13570y0 = -9223372036854775807L;
            this.f13571z0 = 0;
            this.f13556k0.release();
            try {
                super.mo5973q();
            } finally {
            }
        } catch (Throwable th) {
            try {
                super.mo5973q();
                throw th;
            } finally {
            }
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, p067e.p170j.p171a.p172a.BaseRenderer
    /* renamed from: r */
    public void mo6019r() {
        super.mo6019r();
        this.f13556k0.play();
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, p067e.p170j.p171a.p172a.BaseRenderer
    /* renamed from: s */
    public void mo6018s() {
        m8588N();
        this.f13556k0.pause();
        super.mo6018s();
    }

    /* compiled from: MediaCodecAudioRenderer.java */
    /* renamed from: e.j.a.a.i0.s$b */
    /* loaded from: classes.dex */
    public final class C4377b implements AudioSink.AbstractC1434a {
        public C4377b() {
        }

        @Override // com.google.android.exoplayer2.audio.AudioSink.AbstractC1434a
        /* renamed from: a */
        public void mo8575a() {
            MediaCodecAudioRenderer.this.m8589M();
            MediaCodecAudioRenderer.this.f13569x0 = true;
        }

        @Override // com.google.android.exoplayer2.audio.AudioSink.AbstractC1434a
        public void onAudioSessionId(int i) {
            MediaCodecAudioRenderer.this.f13555j0.m8647a(i);
            MediaCodecAudioRenderer.this.m8579d(i);
        }

        @Override // com.google.android.exoplayer2.audio.AudioSink.AbstractC1434a
        /* renamed from: a */
        public void mo8574a(int i, long j, long j2) {
            MediaCodecAudioRenderer.this.f13555j0.m8646a(i, j, j2);
            MediaCodecAudioRenderer.this.m8587a(i, j, j2);
        }
    }

    public MediaCodecAudioRenderer(Context context, MediaCodecSelector bVar, @Nullable DrmSessionManager<FrameworkMediaCrypto> jVar, boolean z, @Nullable Handler handler, @Nullable AudioRendererEventListener lVar, AudioSink audioSink) {
        super(1, bVar, jVar, z, 44100.0f);
        this.f13554i0 = context.getApplicationContext();
        this.f13556k0 = audioSink;
        this.f13570y0 = -9223372036854775807L;
        this.f13557l0 = new long[10];
        this.f13555j0 = new AudioRendererEventListener.C4373a(handler, lVar);
        audioSink.mo19236a(new C4377b());
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /* renamed from: a */
    public int mo6037a(MediaCodecSelector bVar, DrmSessionManager<FrameworkMediaCrypto> jVar, Format format) throws MediaCodecUtil.DecoderQueryException {
        boolean z;
        String str = format.f3250h;
        if (!MimeTypes.m6164j(str)) {
            return 0;
        }
        int i = C4643i0.f16423a >= 21 ? 32 : 0;
        boolean a = BaseRenderer.m8823a(jVar, format.f3253k);
        int i2 = 4;
        int i3 = 8;
        if (a && m8586a(format.f3263u, str) && bVar.mo7766a() != null) {
            return i | 8 | 4;
        }
        if (("audio/raw".equals(str) && !this.f13556k0.mo19244a(format.f3263u, format.f3265w)) || !this.f13556k0.mo19244a(format.f3263u, 2)) {
            return 1;
        }
        DrmInitData drmInitData = format.f3253k;
        if (drmInitData != null) {
            z = false;
            for (int i4 = 0; i4 < drmInitData.f3351e; i4++) {
                z |= drmInitData.m19187a(i4).f3357g;
            }
        } else {
            z = false;
        }
        List<MediaCodecInfo> a2 = bVar.mo7765a(format.f3250h, z);
        if (a2.isEmpty()) {
            return (!z || bVar.mo7765a(format.f3250h, false).isEmpty()) ? 1 : 2;
        }
        if (!a) {
            return 2;
        }
        MediaCodecInfo aVar = a2.get(0);
        boolean a3 = aVar.m7781a(format);
        if (a3 && aVar.m7774b(format)) {
            i3 = 16;
        }
        if (!a3) {
            i2 = 3;
        }
        return i3 | i | i2;
    }

    @Override // p067e.p170j.p171a.p172a.p219w0.MediaClock
    /* renamed from: b */
    public PlaybackParameters mo6176b() {
        return this.f13556k0.mo19229b();
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /* renamed from: a */
    public List<MediaCodecInfo> mo8580a(MediaCodecSelector bVar, Format format, boolean z) throws MediaCodecUtil.DecoderQueryException {
        MediaCodecInfo a;
        if (!m8586a(format.f3263u, format.f3250h) || (a = bVar.mo7766a()) == null) {
            return super.mo8580a(bVar, format, z);
        }
        return Collections.singletonList(a);
    }

    /* renamed from: a */
    public boolean m8586a(int i, String str) {
        return this.f13556k0.mo19244a(i, MimeTypes.m6171c(str));
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /* renamed from: a */
    public void mo6041a(MediaCodecInfo aVar, MediaCodec mediaCodec, Format format, MediaCrypto mediaCrypto, float f) {
        this.f13558m0 = m8581a(aVar, format, m8809o());
        this.f13560o0 = m8578f(aVar.f14808a);
        this.f13561p0 = m8577g(aVar.f14808a);
        this.f13559n0 = aVar.f14814g;
        String str = aVar.f14809b;
        if (str == null) {
            str = "audio/raw";
        }
        MediaFormat a = m8585a(format, str, this.f13558m0, f);
        mediaCodec.configure(a, (Surface) null, mediaCrypto, 0);
        if (this.f13559n0) {
            this.f13562q0 = a;
            this.f13562q0.setString("mime", format.f3250h);
            return;
        }
        this.f13562q0 = null;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /* renamed from: a */
    public int mo6047a(MediaCodec mediaCodec, MediaCodecInfo aVar, Format format, Format format2) {
        return (m8582a(aVar, format2) <= this.f13558m0 && aVar.m7780a(format, format2, true) && format.f3266x == 0 && format.f3267y == 0 && format2.f3266x == 0 && format2.f3267y == 0) ? 1 : 0;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /* renamed from: a */
    public float mo6055a(float f, Format format, Format[] formatArr) {
        int i = -1;
        for (Format format2 : formatArr) {
            int i2 = format2.f3264v;
            if (i2 != -1) {
                i = Math.max(i, i2);
            }
        }
        if (i == -1) {
            return -1.0f;
        }
        return f * i;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /* renamed from: a */
    public void mo6036a(String str, long j, long j2) {
        this.f13555j0.m8643a(str, j, j2);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /* renamed from: a */
    public void mo6049a(MediaCodec mediaCodec, MediaFormat mediaFormat) throws ExoPlaybackException {
        int i;
        int[] iArr;
        int i2;
        MediaFormat mediaFormat2 = this.f13562q0;
        if (mediaFormat2 != null) {
            i = MimeTypes.m6171c(mediaFormat2.getString("mime"));
            mediaFormat = this.f13562q0;
        } else {
            i = this.f13563r0;
        }
        int integer = mediaFormat.getInteger("channel-count");
        int integer2 = mediaFormat.getInteger("sample-rate");
        if (!this.f13560o0 || integer != 6 || (i2 = this.f13564s0) >= 6) {
            iArr = null;
        } else {
            iArr = new int[i2];
            for (int i3 = 0; i3 < this.f13564s0; i3++) {
                iArr[i3] = i3;
            }
        }
        try {
            this.f13556k0.mo19243a(i, integer, integer2, 0, iArr, this.f13565t0, this.f13566u0);
        } catch (AudioSink.ConfigurationException e) {
            throw ExoPlaybackException.createForRenderer(e, m8810n());
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, p067e.p170j.p171a.p172a.BaseRenderer
    /* renamed from: a */
    public void mo6035a(boolean z) throws ExoPlaybackException {
        super.mo6035a(z);
        this.f13555j0.m8639b(this.f3392g0);
        int i = m8811m().f13359a;
        if (i != 0) {
            this.f13556k0.mo19245a(i);
        } else {
            this.f13556k0.mo19216e();
        }
    }

    @Override // p067e.p170j.p171a.p172a.BaseRenderer
    /* renamed from: a */
    public void mo5974a(Format[] formatArr, long j) throws ExoPlaybackException {
        super.mo5974a(formatArr, j);
        if (this.f13570y0 != -9223372036854775807L) {
            int i = this.f13571z0;
            if (i == this.f13557l0.length) {
                C4646o.m6182d("MediaCodecAudioRenderer", "Too many stream changes, so dropping change at " + this.f13557l0[this.f13571z0 - 1]);
            } else {
                this.f13571z0 = i + 1;
            }
            this.f13557l0[this.f13571z0 - 1] = this.f13570y0;
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, p067e.p170j.p171a.p172a.BaseRenderer
    /* renamed from: a */
    public void mo5977a(long j, boolean z) throws ExoPlaybackException {
        super.mo5977a(j, z);
        this.f13556k0.reset();
        this.f13567v0 = j;
        this.f13568w0 = true;
        this.f13569x0 = true;
        this.f13570y0 = -9223372036854775807L;
        this.f13571z0 = 0;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, p067e.p170j.p171a.p172a.Renderer
    /* renamed from: a */
    public boolean mo5979a() {
        return super.mo5979a() && this.f13556k0.mo19247a();
    }

    @Override // p067e.p170j.p171a.p172a.p219w0.MediaClock
    /* renamed from: a */
    public PlaybackParameters mo6177a(PlaybackParameters uVar) {
        return this.f13556k0.mo19232a(uVar);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /* renamed from: a */
    public void mo6043a(DecoderInputBuffer eVar) {
        if (this.f13568w0 && !eVar.m8523c()) {
            if (Math.abs(eVar.f13669e - this.f13567v0) > 500000) {
                this.f13567v0 = eVar.f13669e;
            }
            this.f13568w0 = false;
        }
        this.f13570y0 = Math.max(eVar.f13669e, this.f13570y0);
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0017, code lost:
        if (r1 != (-9223372036854775807L)) goto L_0x001b;
     */
    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean mo6054a(long r1, long r3, android.media.MediaCodec r5, java.nio.ByteBuffer r6, int r7, int r8, long r9, boolean r11, com.google.android.exoplayer2.Format r12) throws com.google.android.exoplayer2.ExoPlaybackException {
        /*
            r0 = this;
            boolean r1 = r0.f13561p0
            if (r1 == 0) goto L_0x001a
            r1 = 0
            int r3 = (r9 > r1 ? 1 : (r9 == r1 ? 0 : -1))
            if (r3 != 0) goto L_0x001a
            r1 = r8 & 4
            if (r1 == 0) goto L_0x001a
            long r1 = r0.f13570y0
            r3 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r12 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r12 == 0) goto L_0x001a
            goto L_0x001b
        L_0x001a:
            r1 = r9
        L_0x001b:
            boolean r3 = r0.f13559n0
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
            e.j.a.a.j0.d r1 = r0.f3392g0
            int r2 = r1.f13663f
            int r2 = r2 + r9
            r1.f13663f = r2
            com.google.android.exoplayer2.audio.AudioSink r1 = r0.f13556k0
            r1.mo19213f()
            return r9
        L_0x003b:
            com.google.android.exoplayer2.audio.AudioSink r3 = r0.f13556k0     // Catch: WriteException -> 0x004f, InitializationException -> 0x0051
            boolean r1 = r3.mo19231a(r6, r1)     // Catch: WriteException -> 0x004f, InitializationException -> 0x0051
            if (r1 == 0) goto L_0x004e
            r5.releaseOutputBuffer(r7, r4)     // Catch: WriteException -> 0x004f, InitializationException -> 0x0051
            e.j.a.a.j0.d r1 = r0.f3392g0     // Catch: WriteException -> 0x004f, InitializationException -> 0x0051
            int r2 = r1.f13662e     // Catch: WriteException -> 0x004f, InitializationException -> 0x0051
            int r2 = r2 + r9
            r1.f13662e = r2     // Catch: WriteException -> 0x004f, InitializationException -> 0x0051
            return r9
        L_0x004e:
            return r4
        L_0x004f:
            r1 = move-exception
            goto L_0x0052
        L_0x0051:
            r1 = move-exception
        L_0x0052:
            int r2 = r0.m8810n()
            com.google.android.exoplayer2.ExoPlaybackException r1 = com.google.android.exoplayer2.ExoPlaybackException.createForRenderer(r1, r2)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: p067e.p170j.p171a.p172a.p174i0.MediaCodecAudioRenderer.mo6054a(long, long, android.media.MediaCodec, java.nio.ByteBuffer, int, int, long, boolean, com.google.android.exoplayer2.Format):boolean");
    }

    @Override // p067e.p170j.p171a.p172a.BaseRenderer, p067e.p170j.p171a.p172a.PlayerMessage.AbstractC4668b
    /* renamed from: a */
    public void mo5939a(int i, @Nullable Object obj) throws ExoPlaybackException {
        if (i == 2) {
            this.f13556k0.mo19246a(((Float) obj).floatValue());
        } else if (i == 3) {
            this.f13556k0.mo19234a((AudioAttributes) obj);
        } else if (i != 5) {
            super.mo5939a(i, obj);
        } else {
            this.f13556k0.mo19233a((AuxEffectInfo) obj);
        }
    }

    /* renamed from: a */
    public int m8581a(MediaCodecInfo aVar, Format format, Format[] formatArr) {
        int a = m8582a(aVar, format);
        if (formatArr.length == 1) {
            return a;
        }
        int i = a;
        for (Format format2 : formatArr) {
            if (aVar.m7780a(format, format2, false)) {
                i = Math.max(i, m8582a(aVar, format2));
            }
        }
        return i;
    }

    /* renamed from: a */
    public final int m8582a(MediaCodecInfo aVar, Format format) {
        PackageManager packageManager;
        if (C4643i0.f16423a < 24 && "OMX.google.raw.decoder".equals(aVar.f14808a)) {
            boolean z = true;
            if (C4643i0.f16423a == 23 && (packageManager = this.f13554i0.getPackageManager()) != null && packageManager.hasSystemFeature("android.software.leanback")) {
                z = false;
            }
            if (z) {
                return -1;
            }
        }
        return format.f3251i;
    }

    @SuppressLint({"InlinedApi"})
    /* renamed from: a */
    public MediaFormat m8585a(Format format, String str, int i, float f) {
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", str);
        mediaFormat.setInteger("channel-count", format.f3263u);
        mediaFormat.setInteger("sample-rate", format.f3264v);
        MediaFormatUtil.m7760a(mediaFormat, format.f3252j);
        MediaFormatUtil.m7762a(mediaFormat, "max-input-size", i);
        if (C4643i0.f16423a >= 23) {
            mediaFormat.setInteger(Progress.PRIORITY, 0);
            if (f != -1.0f) {
                mediaFormat.setFloat("operating-rate", f);
            }
        }
        return mediaFormat;
    }
}
