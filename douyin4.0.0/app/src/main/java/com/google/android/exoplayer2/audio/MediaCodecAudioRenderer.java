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
import com.google.android.exoplayer2.PlaybackParameters;
import com.google.android.exoplayer2.audio.AudioRendererEventListener;
import com.google.android.exoplayer2.audio.AudioSink;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.drm.DrmSessionManager;
import com.google.android.exoplayer2.drm.FrameworkMediaCrypto;
import com.google.android.exoplayer2.mediacodec.MediaCodecInfo;
import com.google.android.exoplayer2.mediacodec.MediaCodecRenderer;
import com.google.android.exoplayer2.mediacodec.MediaCodecSelector;
import com.google.android.exoplayer2.mediacodec.MediaCodecUtil;
import com.google.android.exoplayer2.mediacodec.MediaFormatUtil;
import com.google.android.exoplayer2.util.C2855ab;
import com.google.android.exoplayer2.util.MediaClock;
import com.google.android.exoplayer2.util.MimeTypes;
import com.lzy.okgo.model.Progress;
import java.nio.ByteBuffer;
import tv.danmaku.ijk.media.player.p359a.IMediaFormat;

@TargetApi(16)
/* renamed from: com.google.android.exoplayer2.audio.j */
/* loaded from: classes.dex */
public class MediaCodecAudioRenderer extends MediaCodecRenderer implements MediaClock {

    /* renamed from: A */
    private int f15543A;

    /* renamed from: B */
    private int f15544B;

    /* renamed from: C */
    private long f15545C;

    /* renamed from: D */
    private boolean f15546D;

    /* renamed from: E */
    private boolean f15547E;

    /* renamed from: r */
    private final Context f15548r;

    /* renamed from: s */
    private final AudioRendererEventListener.C2456a f15549s;

    /* renamed from: t */
    private final AudioSink f15550t;

    /* renamed from: u */
    private int f15551u;

    /* renamed from: v */
    private boolean f15552v;

    /* renamed from: w */
    private boolean f15553w;

    /* renamed from: x */
    private MediaFormat f15554x;

    /* renamed from: y */
    private int f15555y;

    /* renamed from: z */
    private int f15556z;

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /* renamed from: a */
    protected int mo22664a(MediaCodec mediaCodec, MediaCodecInfo aVar, Format format, Format format2) {
        return 0;
    }

    /* renamed from: a */
    protected void m26085a(int i, long j, long j2) {
    }

    /* renamed from: b */
    protected void m26077b(int i) {
    }

    @Override // com.google.android.exoplayer2.BaseRenderer, com.google.android.exoplayer2.Renderer
    /* renamed from: c */
    public MediaClock mo24848c() {
        return this;
    }

    /* renamed from: u */
    protected void m26075u() {
    }

    public MediaCodecAudioRenderer(Context context, MediaCodecSelector bVar) {
        this(context, bVar, (DrmSessionManager<FrameworkMediaCrypto>) null, false);
    }

    public MediaCodecAudioRenderer(Context context, MediaCodecSelector bVar, @Nullable DrmSessionManager<FrameworkMediaCrypto> dVar, boolean z) {
        this(context, bVar, dVar, z, null, null);
    }

    public MediaCodecAudioRenderer(Context context, MediaCodecSelector bVar, @Nullable Handler handler, @Nullable AudioRendererEventListener dVar) {
        this(context, bVar, null, false, handler, dVar);
    }

    public MediaCodecAudioRenderer(Context context, MediaCodecSelector bVar, @Nullable DrmSessionManager<FrameworkMediaCrypto> dVar, boolean z, @Nullable Handler handler, @Nullable AudioRendererEventListener dVar2) {
        this(context, bVar, dVar, z, handler, dVar2, null, new AudioProcessor[0]);
    }

    public MediaCodecAudioRenderer(Context context, MediaCodecSelector bVar, @Nullable DrmSessionManager<FrameworkMediaCrypto> dVar, boolean z, @Nullable Handler handler, @Nullable AudioRendererEventListener dVar2, @Nullable AudioCapabilities bVar2, AudioProcessor... audioProcessorArr) {
        this(context, bVar, dVar, z, handler, dVar2, new DefaultAudioSink(bVar2, audioProcessorArr));
    }

    public MediaCodecAudioRenderer(Context context, MediaCodecSelector bVar, @Nullable DrmSessionManager<FrameworkMediaCrypto> dVar, boolean z, @Nullable Handler handler, @Nullable AudioRendererEventListener dVar2, AudioSink audioSink) {
        super(1, bVar, dVar, z);
        this.f15548r = context.getApplicationContext();
        this.f15550t = audioSink;
        this.f15549s = new AudioRendererEventListener.C2456a(handler, dVar2);
        audioSink.mo26199a(new C2466a());
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /* renamed from: a */
    protected int mo22654a(MediaCodecSelector bVar, DrmSessionManager<FrameworkMediaCrypto> dVar, Format format) throws MediaCodecUtil.DecoderQueryException {
        boolean z;
        String str = format.f15213h;
        boolean z2 = false;
        if (!MimeTypes.m22833a(str)) {
            return 0;
        }
        int i = C2855ab.f20360a >= 21 ? 32 : 0;
        boolean a = m26348a(dVar, format.f15216k);
        int i2 = 4;
        if (a && m26078a(str) && bVar.mo25135a() != null) {
            return i | 8 | 4;
        }
        if ((MimeTypes.f20475w.equals(str) && !this.f15550t.mo26206a(format.f15228w)) || !this.f15550t.mo26206a(2)) {
            return 1;
        }
        DrmInitData drmInitData = format.f15216k;
        if (drmInitData != null) {
            z = false;
            for (int i3 = 0; i3 < drmInitData.f15761b; i3++) {
                z |= drmInitData.m25952a(i3).f15767d;
            }
        } else {
            z = false;
        }
        MediaCodecInfo a2 = bVar.mo25134a(str, z);
        if (a2 == null) {
            return (!z || bVar.mo25134a(str, false) == null) ? 1 : 2;
        }
        if (!a) {
            return 2;
        }
        if (C2855ab.f20360a < 21 || ((format.f15227v == -1 || a2.m25155a(format.f15227v)) && (format.f15226u == -1 || a2.m25145b(format.f15226u)))) {
            z2 = true;
        }
        if (!z2) {
            i2 = 3;
        }
        return i | 8 | i2;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /* renamed from: a */
    public MediaCodecInfo mo25194a(MediaCodecSelector bVar, Format format, boolean z) throws MediaCodecUtil.DecoderQueryException {
        MediaCodecInfo a;
        return (!m26078a(format.f15213h) || (a = bVar.mo25135a()) == null) ? super.mo25194a(bVar, format, z) : a;
    }

    /* renamed from: a */
    protected boolean m26078a(String str) {
        int i = MimeTypes.m22824i(str);
        return i != 0 && this.f15550t.mo26206a(i);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /* renamed from: a */
    protected void mo22658a(MediaCodecInfo aVar, MediaCodec mediaCodec, Format format, MediaCrypto mediaCrypto) {
        this.f15551u = m26079a(aVar, format, m26345q());
        this.f15553w = m26076b(aVar.f17412c);
        this.f15552v = aVar.f17418i;
        MediaFormat a = m26083a(format, aVar.f17413d == null ? MimeTypes.f20475w : aVar.f17413d, this.f15551u);
        mediaCodec.configure(a, (Surface) null, mediaCrypto, 0);
        if (this.f15552v) {
            this.f15554x = a;
            this.f15554x.setString(IMediaFormat.f37817a, format.f15213h);
            return;
        }
        this.f15554x = null;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /* renamed from: a */
    protected void mo22652a(String str, long j, long j2) {
        this.f15549s.m26133a(str, j, j2);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /* renamed from: b */
    public void mo22644b(Format format) throws ExoPlaybackException {
        super.mo22644b(format);
        this.f15549s.m26136a(format);
        this.f15555y = MimeTypes.f20475w.equals(format.f15213h) ? format.f15228w : 2;
        this.f15556z = format.f15226u;
        this.f15543A = format.f15229x;
        this.f15544B = format.f15230y;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /* renamed from: a */
    protected void mo22666a(MediaCodec mediaCodec, MediaFormat mediaFormat) throws ExoPlaybackException {
        int i;
        int[] iArr;
        int i2;
        MediaFormat mediaFormat2 = this.f15554x;
        if (mediaFormat2 != null) {
            i = MimeTypes.m22824i(mediaFormat2.getString(IMediaFormat.f37817a));
            mediaFormat = this.f15554x;
        } else {
            i = this.f15555y;
        }
        int integer = mediaFormat.getInteger("channel-count");
        int integer2 = mediaFormat.getInteger("sample-rate");
        if (!this.f15553w || integer != 6 || (i2 = this.f15556z) >= 6) {
            iArr = null;
        } else {
            int[] iArr2 = new int[i2];
            for (int i3 = 0; i3 < this.f15556z; i3++) {
                iArr2[i3] = i3;
            }
            iArr = iArr2;
        }
        try {
            this.f15550t.mo26205a(i, integer, integer2, 0, iArr, this.f15543A, this.f15544B);
        } catch (AudioSink.ConfigurationException e) {
            throw ExoPlaybackException.createForRenderer(e, m26343s());
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.BaseRenderer
    /* renamed from: a */
    public void mo22651a(boolean z) throws ExoPlaybackException {
        super.mo22651a(z);
        this.f15549s.m26134a(this.f17388q);
        int i = m26344r().f20696b;
        if (i != 0) {
            this.f15550t.mo26186c(i);
        } else {
            this.f15550t.mo26174g();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.BaseRenderer
    /* renamed from: a */
    public void mo22669a(long j, boolean z) throws ExoPlaybackException {
        super.mo22669a(j, z);
        this.f15550t.mo26172i();
        this.f15545C = j;
        this.f15546D = true;
        this.f15547E = true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.BaseRenderer
    /* renamed from: e_ */
    public void mo22635e_() {
        super.mo22635e_();
        this.f15550t.mo26208a();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.BaseRenderer
    /* renamed from: f_ */
    public void mo22634f_() {
        m26086C();
        this.f15550t.mo26173h();
        super.mo22634f_();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.BaseRenderer
    /* renamed from: p */
    public void mo22632p() {
        try {
            this.f15550t.mo26171j();
            try {
                super.mo22632p();
            } finally {
            }
        } catch (Throwable th) {
            try {
                super.mo22632p();
                throw th;
            } finally {
            }
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.Renderer
    /* renamed from: o */
    public boolean mo23755o() {
        return super.mo23755o() && this.f15550t.mo26183d();
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.Renderer
    /* renamed from: n */
    public boolean mo22633n() {
        return this.f15550t.mo26179e() || super.mo22633n();
    }

    @Override // com.google.android.exoplayer2.util.MediaClock
    /* renamed from: d */
    public long mo22724d() {
        if (mo24845g_() == 2) {
            m26086C();
        }
        return this.f15545C;
    }

    @Override // com.google.android.exoplayer2.util.MediaClock
    /* renamed from: a */
    public PlaybackParameters mo22726a(PlaybackParameters uVar) {
        return this.f15550t.mo26196a(uVar);
    }

    @Override // com.google.android.exoplayer2.util.MediaClock
    /* renamed from: e */
    public PlaybackParameters mo22723e() {
        return this.f15550t.mo26176f();
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /* renamed from: a */
    protected void mo22660a(DecoderInputBuffer decoderInputBuffer) {
        if (this.f15546D && !decoderInputBuffer.m25990j_()) {
            if (Math.abs(decoderInputBuffer.f15696f - this.f15545C) > 500000) {
                this.f15545C = decoderInputBuffer.f15696f;
            }
            this.f15546D = false;
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /* renamed from: a */
    protected boolean mo22670a(long j, long j2, MediaCodec mediaCodec, ByteBuffer byteBuffer, int i, int i2, long j3, boolean z) throws ExoPlaybackException {
        if (this.f15552v && (i2 & 2) != 0) {
            mediaCodec.releaseOutputBuffer(i, false);
            return true;
        } else if (z) {
            mediaCodec.releaseOutputBuffer(i, false);
            this.f17388q.f15716f++;
            this.f15550t.mo26193b();
            return true;
        } else {
            try {
                if (!this.f15550t.mo26195a(byteBuffer, j3)) {
                    return false;
                }
                mediaCodec.releaseOutputBuffer(i, false);
                this.f17388q.f15715e++;
                return true;
            } catch (AudioSink.InitializationException | AudioSink.WriteException e) {
                throw ExoPlaybackException.createForRenderer(e, m26343s());
            }
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /* renamed from: v */
    protected void mo25180v() throws ExoPlaybackException {
        try {
            this.f15550t.mo26187c();
        } catch (AudioSink.WriteException e) {
            throw ExoPlaybackException.createForRenderer(e, m26343s());
        }
    }

    @Override // com.google.android.exoplayer2.BaseRenderer, com.google.android.exoplayer2.PlayerMessage.AbstractC2883b
    /* renamed from: a */
    public void mo22583a(int i, Object obj) throws ExoPlaybackException {
        switch (i) {
            case 2:
                this.f15550t.mo26207a(((Float) obj).floatValue());
                return;
            case 3:
                this.f15550t.mo26197a((AudioAttributes) obj);
                return;
            default:
                super.mo22583a(i, obj);
                return;
        }
    }

    /* renamed from: a */
    protected int m26079a(MediaCodecInfo aVar, Format format, Format[] formatArr) {
        return m26080a(aVar, format);
    }

    /* renamed from: a */
    private int m26080a(MediaCodecInfo aVar, Format format) {
        PackageManager packageManager;
        if (C2855ab.f20360a < 24 && "OMX.google.raw.decoder".equals(aVar.f17412c)) {
            boolean z = true;
            if (C2855ab.f20360a == 23 && (packageManager = this.f15548r.getPackageManager()) != null && packageManager.hasSystemFeature("android.software.leanback")) {
                z = false;
            }
            if (z) {
                return -1;
            }
        }
        return format.f15214i;
    }

    @SuppressLint({"InlinedApi"})
    /* renamed from: a */
    protected MediaFormat m26083a(Format format, String str, int i) {
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString(IMediaFormat.f37817a, str);
        mediaFormat.setInteger("channel-count", format.f15226u);
        mediaFormat.setInteger("sample-rate", format.f15227v);
        MediaFormatUtil.m25128a(mediaFormat, format.f15215j);
        MediaFormatUtil.m25131a(mediaFormat, "max-input-size", i);
        if (C2855ab.f20360a >= 23) {
            mediaFormat.setInteger(Progress.PRIORITY, 0);
        }
        return mediaFormat;
    }

    /* renamed from: C */
    private void m26086C() {
        long a = this.f15550t.mo26194a(mo23755o());
        if (a != Long.MIN_VALUE) {
            if (!this.f15547E) {
                a = Math.max(this.f15545C, a);
            }
            this.f15545C = a;
            this.f15547E = false;
        }
    }

    /* renamed from: a */
    private static boolean m26084a(Format format, Format format2) {
        return format.f15213h.equals(format2.f15213h) && format.f15226u == format2.f15226u && format.f15227v == format2.f15227v && format.f15229x == 0 && format.f15230y == 0 && format2.f15229x == 0 && format2.f15230y == 0 && format.m26354b(format2);
    }

    /* renamed from: b */
    private static boolean m26076b(String str) {
        return C2855ab.f20360a < 24 && "OMX.SEC.aac.dec".equals(str) && "samsung".equals(C2855ab.f20362c) && (C2855ab.f20361b.startsWith("zeroflte") || C2855ab.f20361b.startsWith("herolte") || C2855ab.f20361b.startsWith("heroqlte"));
    }

    /* compiled from: MediaCodecAudioRenderer.java */
    /* renamed from: com.google.android.exoplayer2.audio.j$a */
    /* loaded from: classes.dex */
    private final class C2466a implements AudioSink.AbstractC2444a {
        private C2466a() {
        }

        @Override // com.google.android.exoplayer2.audio.AudioSink.AbstractC2444a
        /* renamed from: a */
        public void mo26042a(int i) {
            MediaCodecAudioRenderer.this.f15549s.m26138a(i);
            MediaCodecAudioRenderer.this.m26077b(i);
        }

        @Override // com.google.android.exoplayer2.audio.AudioSink.AbstractC2444a
        /* renamed from: a */
        public void mo26043a() {
            MediaCodecAudioRenderer.this.m26075u();
            MediaCodecAudioRenderer.this.f15547E = true;
        }

        @Override // com.google.android.exoplayer2.audio.AudioSink.AbstractC2444a
        /* renamed from: a */
        public void mo26041a(int i, long j, long j2) {
            MediaCodecAudioRenderer.this.f15549s.m26137a(i, j, j2);
            MediaCodecAudioRenderer.this.m26085a(i, j, j2);
        }
    }
}
