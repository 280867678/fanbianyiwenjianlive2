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
import com.google.android.exoplayer2.util.C2493ab;
import com.google.android.exoplayer2.util.MediaClock;
import com.google.android.exoplayer2.util.MimeTypes;
import com.lzy.okgo.model.Progress;
import java.nio.ByteBuffer;
import tv.danmaku.ijk.media.player.p332a.IMediaFormat;

@TargetApi(16)
/* renamed from: com.google.android.exoplayer2.audio.j */
/* loaded from: classes.dex */
public class MediaCodecAudioRenderer extends MediaCodecRenderer implements MediaClock {

    /* renamed from: A */
    private int f13517A;

    /* renamed from: B */
    private int f13518B;

    /* renamed from: C */
    private long f13519C;

    /* renamed from: D */
    private boolean f13520D;

    /* renamed from: E */
    private boolean f13521E;

    /* renamed from: r */
    private final Context f13522r;

    /* renamed from: s */
    private final AudioRendererEventListener.C2094a f13523s;

    /* renamed from: t */
    private final AudioSink f13524t;

    /* renamed from: u */
    private int f13525u;

    /* renamed from: v */
    private boolean f13526v;

    /* renamed from: w */
    private boolean f13527w;

    /* renamed from: x */
    private MediaFormat f13528x;

    /* renamed from: y */
    private int f13529y;

    /* renamed from: z */
    private int f13530z;

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /* renamed from: a */
    protected int mo20079a(MediaCodec mediaCodec, MediaCodecInfo aVar, Format format, Format format2) {
        return 0;
    }

    /* renamed from: a */
    protected void m23500a(int i, long j, long j2) {
    }

    /* renamed from: b */
    protected void m23492b(int i) {
    }

    @Override // com.google.android.exoplayer2.BaseRenderer, com.google.android.exoplayer2.Renderer
    /* renamed from: c */
    public MediaClock mo22263c() {
        return this;
    }

    /* renamed from: u */
    protected void m23490u() {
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
        this.f13522r = context.getApplicationContext();
        this.f13524t = audioSink;
        this.f13523s = new AudioRendererEventListener.C2094a(handler, dVar2);
        audioSink.mo23614a(new C2104a());
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /* renamed from: a */
    protected int mo20069a(MediaCodecSelector bVar, DrmSessionManager<FrameworkMediaCrypto> dVar, Format format) throws MediaCodecUtil.DecoderQueryException {
        boolean z;
        String str = format.f13187h;
        boolean z2 = false;
        if (!MimeTypes.m20248a(str)) {
            return 0;
        }
        int i = C2493ab.f18334a >= 21 ? 32 : 0;
        boolean a = m23763a(dVar, format.f13190k);
        int i2 = 4;
        if (a && m23493a(str) && bVar.mo22550a() != null) {
            return i | 8 | 4;
        }
        if ((MimeTypes.f18449w.equals(str) && !this.f13524t.mo23621a(format.f13202w)) || !this.f13524t.mo23621a(2)) {
            return 1;
        }
        DrmInitData drmInitData = format.f13190k;
        if (drmInitData != null) {
            z = false;
            for (int i3 = 0; i3 < drmInitData.f13735b; i3++) {
                z |= drmInitData.m23367a(i3).f13741d;
            }
        } else {
            z = false;
        }
        MediaCodecInfo a2 = bVar.mo22549a(str, z);
        if (a2 == null) {
            return (!z || bVar.mo22549a(str, false) == null) ? 1 : 2;
        }
        if (!a) {
            return 2;
        }
        if (C2493ab.f18334a < 21 || ((format.f13201v == -1 || a2.m22570a(format.f13201v)) && (format.f13200u == -1 || a2.m22560b(format.f13200u)))) {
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
    public MediaCodecInfo mo22609a(MediaCodecSelector bVar, Format format, boolean z) throws MediaCodecUtil.DecoderQueryException {
        MediaCodecInfo a;
        return (!m23493a(format.f13187h) || (a = bVar.mo22550a()) == null) ? super.mo22609a(bVar, format, z) : a;
    }

    /* renamed from: a */
    protected boolean m23493a(String str) {
        int i = MimeTypes.m20239i(str);
        return i != 0 && this.f13524t.mo23621a(i);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /* renamed from: a */
    protected void mo20073a(MediaCodecInfo aVar, MediaCodec mediaCodec, Format format, MediaCrypto mediaCrypto) {
        this.f13525u = m23494a(aVar, format, m23760q());
        this.f13527w = m23491b(aVar.f15386c);
        this.f13526v = aVar.f15392i;
        MediaFormat a = m23498a(format, aVar.f15387d == null ? MimeTypes.f18449w : aVar.f15387d, this.f13525u);
        mediaCodec.configure(a, (Surface) null, mediaCrypto, 0);
        if (this.f13526v) {
            this.f13528x = a;
            this.f13528x.setString(IMediaFormat.f34299a, format.f13187h);
            return;
        }
        this.f13528x = null;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /* renamed from: a */
    protected void mo20067a(String str, long j, long j2) {
        this.f13523s.m23548a(str, j, j2);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /* renamed from: b */
    public void mo20059b(Format format) throws ExoPlaybackException {
        super.mo20059b(format);
        this.f13523s.m23551a(format);
        this.f13529y = MimeTypes.f18449w.equals(format.f13187h) ? format.f13202w : 2;
        this.f13530z = format.f13200u;
        this.f13517A = format.f13203x;
        this.f13518B = format.f13204y;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /* renamed from: a */
    protected void mo20081a(MediaCodec mediaCodec, MediaFormat mediaFormat) throws ExoPlaybackException {
        int i;
        int[] iArr;
        int i2;
        MediaFormat mediaFormat2 = this.f13528x;
        if (mediaFormat2 != null) {
            i = MimeTypes.m20239i(mediaFormat2.getString(IMediaFormat.f34299a));
            mediaFormat = this.f13528x;
        } else {
            i = this.f13529y;
        }
        int integer = mediaFormat.getInteger("channel-count");
        int integer2 = mediaFormat.getInteger("sample-rate");
        if (!this.f13527w || integer != 6 || (i2 = this.f13530z) >= 6) {
            iArr = null;
        } else {
            int[] iArr2 = new int[i2];
            for (int i3 = 0; i3 < this.f13530z; i3++) {
                iArr2[i3] = i3;
            }
            iArr = iArr2;
        }
        try {
            this.f13524t.mo23620a(i, integer, integer2, 0, iArr, this.f13517A, this.f13518B);
        } catch (AudioSink.ConfigurationException e) {
            throw ExoPlaybackException.createForRenderer(e, m23758s());
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.BaseRenderer
    /* renamed from: a */
    public void mo20066a(boolean z) throws ExoPlaybackException {
        super.mo20066a(z);
        this.f13523s.m23549a(this.f15362q);
        int i = m23759r().f18670b;
        if (i != 0) {
            this.f13524t.mo23601c(i);
        } else {
            this.f13524t.mo23589g();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.BaseRenderer
    /* renamed from: a */
    public void mo20084a(long j, boolean z) throws ExoPlaybackException {
        super.mo20084a(j, z);
        this.f13524t.mo23587i();
        this.f13519C = j;
        this.f13520D = true;
        this.f13521E = true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.BaseRenderer
    /* renamed from: f_ */
    public void mo20050f_() {
        super.mo20050f_();
        this.f13524t.mo23623a();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.BaseRenderer
    /* renamed from: g_ */
    public void mo20049g_() {
        m23501C();
        this.f13524t.mo23588h();
        super.mo20049g_();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.BaseRenderer
    /* renamed from: p */
    public void mo20047p() {
        try {
            this.f13524t.mo23586j();
            try {
                super.mo20047p();
            } finally {
            }
        } catch (Throwable th) {
            try {
                super.mo20047p();
                throw th;
            } finally {
            }
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.Renderer
    /* renamed from: o */
    public boolean mo21170o() {
        return super.mo21170o() && this.f13524t.mo23598d();
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.Renderer
    /* renamed from: n */
    public boolean mo20048n() {
        return this.f13524t.mo23594e() || super.mo20048n();
    }

    @Override // com.google.android.exoplayer2.util.MediaClock
    /* renamed from: d */
    public long mo20139d() {
        if (mo22259h_() == 2) {
            m23501C();
        }
        return this.f13519C;
    }

    @Override // com.google.android.exoplayer2.util.MediaClock
    /* renamed from: a */
    public PlaybackParameters mo20141a(PlaybackParameters uVar) {
        return this.f13524t.mo23611a(uVar);
    }

    @Override // com.google.android.exoplayer2.util.MediaClock
    /* renamed from: e */
    public PlaybackParameters mo20138e() {
        return this.f13524t.mo23591f();
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /* renamed from: a */
    protected void mo20075a(DecoderInputBuffer decoderInputBuffer) {
        if (this.f13520D && !decoderInputBuffer.m23405k_()) {
            if (Math.abs(decoderInputBuffer.f13670f - this.f13519C) > 500000) {
                this.f13519C = decoderInputBuffer.f13670f;
            }
            this.f13520D = false;
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /* renamed from: a */
    protected boolean mo20085a(long j, long j2, MediaCodec mediaCodec, ByteBuffer byteBuffer, int i, int i2, long j3, boolean z) throws ExoPlaybackException {
        if (this.f13526v && (i2 & 2) != 0) {
            mediaCodec.releaseOutputBuffer(i, false);
            return true;
        } else if (z) {
            mediaCodec.releaseOutputBuffer(i, false);
            this.f15362q.f13690f++;
            this.f13524t.mo23608b();
            return true;
        } else {
            try {
                if (!this.f13524t.mo23610a(byteBuffer, j3)) {
                    return false;
                }
                mediaCodec.releaseOutputBuffer(i, false);
                this.f15362q.f13689e++;
                return true;
            } catch (AudioSink.InitializationException | AudioSink.WriteException e) {
                throw ExoPlaybackException.createForRenderer(e, m23758s());
            }
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /* renamed from: v */
    protected void mo22595v() throws ExoPlaybackException {
        try {
            this.f13524t.mo23602c();
        } catch (AudioSink.WriteException e) {
            throw ExoPlaybackException.createForRenderer(e, m23758s());
        }
    }

    @Override // com.google.android.exoplayer2.BaseRenderer, com.google.android.exoplayer2.PlayerMessage.AbstractC2520b
    /* renamed from: a */
    public void mo19998a(int i, Object obj) throws ExoPlaybackException {
        switch (i) {
            case 2:
                this.f13524t.mo23622a(((Float) obj).floatValue());
                return;
            case 3:
                this.f13524t.mo23612a((AudioAttributes) obj);
                return;
            default:
                super.mo19998a(i, obj);
                return;
        }
    }

    /* renamed from: a */
    protected int m23494a(MediaCodecInfo aVar, Format format, Format[] formatArr) {
        return m23495a(aVar, format);
    }

    /* renamed from: a */
    private int m23495a(MediaCodecInfo aVar, Format format) {
        PackageManager packageManager;
        if (C2493ab.f18334a < 24 && "OMX.google.raw.decoder".equals(aVar.f15386c)) {
            boolean z = true;
            if (C2493ab.f18334a == 23 && (packageManager = this.f13522r.getPackageManager()) != null && packageManager.hasSystemFeature("android.software.leanback")) {
                z = false;
            }
            if (z) {
                return -1;
            }
        }
        return format.f13188i;
    }

    @SuppressLint({"InlinedApi"})
    /* renamed from: a */
    protected MediaFormat m23498a(Format format, String str, int i) {
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString(IMediaFormat.f34299a, str);
        mediaFormat.setInteger("channel-count", format.f13200u);
        mediaFormat.setInteger("sample-rate", format.f13201v);
        MediaFormatUtil.m22543a(mediaFormat, format.f13189j);
        MediaFormatUtil.m22546a(mediaFormat, "max-input-size", i);
        if (C2493ab.f18334a >= 23) {
            mediaFormat.setInteger(Progress.PRIORITY, 0);
        }
        return mediaFormat;
    }

    /* renamed from: C */
    private void m23501C() {
        long a = this.f13524t.mo23609a(mo21170o());
        if (a != Long.MIN_VALUE) {
            if (!this.f13521E) {
                a = Math.max(this.f13519C, a);
            }
            this.f13519C = a;
            this.f13521E = false;
        }
    }

    /* renamed from: a */
    private static boolean m23499a(Format format, Format format2) {
        return format.f13187h.equals(format2.f13187h) && format.f13200u == format2.f13200u && format.f13201v == format2.f13201v && format.f13203x == 0 && format.f13204y == 0 && format2.f13203x == 0 && format2.f13204y == 0 && format.m23769b(format2);
    }

    /* renamed from: b */
    private static boolean m23491b(String str) {
        return C2493ab.f18334a < 24 && "OMX.SEC.aac.dec".equals(str) && "samsung".equals(C2493ab.f18336c) && (C2493ab.f18335b.startsWith("zeroflte") || C2493ab.f18335b.startsWith("herolte") || C2493ab.f18335b.startsWith("heroqlte"));
    }

    /* compiled from: MediaCodecAudioRenderer.java */
    /* renamed from: com.google.android.exoplayer2.audio.j$a */
    /* loaded from: classes.dex */
    private final class C2104a implements AudioSink.AbstractC2082a {
        private C2104a() {
        }

        @Override // com.google.android.exoplayer2.audio.AudioSink.AbstractC2082a
        /* renamed from: a */
        public void mo23457a(int i) {
            MediaCodecAudioRenderer.this.f13523s.m23553a(i);
            MediaCodecAudioRenderer.this.m23492b(i);
        }

        @Override // com.google.android.exoplayer2.audio.AudioSink.AbstractC2082a
        /* renamed from: a */
        public void mo23458a() {
            MediaCodecAudioRenderer.this.m23490u();
            MediaCodecAudioRenderer.this.f13521E = true;
        }

        @Override // com.google.android.exoplayer2.audio.AudioSink.AbstractC2082a
        /* renamed from: a */
        public void mo23456a(int i, long j, long j2) {
            MediaCodecAudioRenderer.this.f13523s.m23552a(i, j, j2);
            MediaCodecAudioRenderer.this.m23500a(i, j, j2);
        }
    }
}
