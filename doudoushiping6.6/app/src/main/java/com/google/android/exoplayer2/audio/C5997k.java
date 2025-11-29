package com.google.android.exoplayer2.audio;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.pm.PackageManager;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Handler;
import android.support.annotation.AbstractC0209ag;
import android.view.Surface;
import com.google.android.exoplayer2.C6849v;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.audio.AbstractC5982e;
import com.google.android.exoplayer2.audio.AudioSink;
import com.google.android.exoplayer2.drm.AbstractC6065d;
import com.google.android.exoplayer2.drm.C6077h;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.mediacodec.AbstractC6263b;
import com.google.android.exoplayer2.mediacodec.C6262a;
import com.google.android.exoplayer2.mediacodec.C6265c;
import com.google.android.exoplayer2.mediacodec.MediaCodecRenderer;
import com.google.android.exoplayer2.mediacodec.MediaCodecUtil;
import com.google.android.exoplayer2.p194c.C6033e;
import com.google.android.exoplayer2.util.AbstractC6827m;
import com.google.android.exoplayer2.util.C6812ad;
import com.google.android.exoplayer2.util.C6828n;
import java.nio.ByteBuffer;

@TargetApi(16)
/* renamed from: com.google.android.exoplayer2.audio.k */
/* loaded from: classes4.dex */
public class C5997k extends MediaCodecRenderer implements AbstractC6827m {

    /* renamed from: A */
    private int f17526A;

    /* renamed from: B */
    private int f17527B;

    /* renamed from: C */
    private long f17528C;

    /* renamed from: D */
    private boolean f17529D;

    /* renamed from: E */
    private boolean f17530E;

    /* renamed from: r */
    private final Context f17531r;

    /* renamed from: s */
    private final AbstractC5982e.C5983a f17532s;

    /* renamed from: t */
    private final AudioSink f17533t;

    /* renamed from: u */
    private int f17534u;

    /* renamed from: v */
    private boolean f17535v;

    /* renamed from: w */
    private boolean f17536w;

    /* renamed from: x */
    private MediaFormat f17537x;

    /* renamed from: y */
    private int f17538y;

    /* renamed from: z */
    private int f17539z;

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /* renamed from: a */
    protected int mo47497a(MediaCodec mediaCodec, C6262a aVar, Format format, Format format2) {
        return 0;
    }

    /* renamed from: a */
    protected void m50866a(int i, long j, long j2) {
    }

    /* renamed from: b */
    protected void m50858b(int i) {
    }

    @Override // com.google.android.exoplayer2.AbstractC5943a, com.google.android.exoplayer2.AbstractC6884z
    /* renamed from: c */
    public AbstractC6827m mo47351c() {
        return this;
    }

    /* renamed from: u */
    protected void m50856u() {
    }

    public C5997k(Context context, AbstractC6263b bVar) {
        this(context, bVar, (AbstractC6065d<C6077h>) null, false);
    }

    public C5997k(Context context, AbstractC6263b bVar, @AbstractC0209ag AbstractC6065d<C6077h> dVar, boolean z) {
        this(context, bVar, dVar, z, null, null);
    }

    public C5997k(Context context, AbstractC6263b bVar, @AbstractC0209ag Handler handler, @AbstractC0209ag AbstractC5982e eVar) {
        this(context, bVar, null, false, handler, eVar);
    }

    public C5997k(Context context, AbstractC6263b bVar, @AbstractC0209ag AbstractC6065d<C6077h> dVar, boolean z, @AbstractC0209ag Handler handler, @AbstractC0209ag AbstractC5982e eVar) {
        this(context, bVar, dVar, z, handler, eVar, null, new AudioProcessor[0]);
    }

    public C5997k(Context context, AbstractC6263b bVar, @AbstractC0209ag AbstractC6065d<C6077h> dVar, boolean z, @AbstractC0209ag Handler handler, @AbstractC0209ag AbstractC5982e eVar, @AbstractC0209ag C5977c cVar, AudioProcessor... audioProcessorArr) {
        this(context, bVar, dVar, z, handler, eVar, new DefaultAudioSink(cVar, audioProcessorArr));
    }

    public C5997k(Context context, AbstractC6263b bVar, @AbstractC0209ag AbstractC6065d<C6077h> dVar, boolean z, @AbstractC0209ag Handler handler, @AbstractC0209ag AbstractC5982e eVar, AudioSink audioSink) {
        super(1, bVar, dVar, z);
        this.f17531r = context.getApplicationContext();
        this.f17533t = audioSink;
        this.f17532s = new AbstractC5982e.C5983a(handler, eVar);
        audioSink.mo50990a(new C5999a());
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /* renamed from: a */
    protected int mo47487a(AbstractC6263b bVar, AbstractC6065d<C6077h> dVar, Format format) throws MediaCodecUtil.DecoderQueryException {
        boolean z;
        String str = format.f17199h;
        boolean z2 = false;
        if (!C6828n.m47656a(str)) {
            return 0;
        }
        int i = C6812ad.f22479a >= 21 ? 32 : 0;
        boolean a = m51114a(dVar, format.f17202k);
        int i2 = 4;
        if (a && m50859a(str) && bVar.mo49951a() != null) {
            return i | 8 | 4;
        }
        if ((C6828n.f22594w.equals(str) && !this.f17533t.mo50997a(format.f17214w)) || !this.f17533t.mo50997a(2)) {
            return 1;
        }
        DrmInitData drmInitData = format.f17202k;
        if (drmInitData != null) {
            z = false;
            for (int i3 = 0; i3 < drmInitData.f17879b; i3++) {
                z |= drmInitData.m50730a(i3).f17885d;
            }
        } else {
            z = false;
        }
        C6262a a2 = bVar.mo49950a(str, z);
        if (a2 == null) {
            return (!z || bVar.mo49950a(str, false) == null) ? 1 : 2;
        }
        if (!a) {
            return 2;
        }
        if (C6812ad.f22479a < 21 || ((format.f17213v == -1 || a2.m49971a(format.f17213v)) && (format.f17212u == -1 || a2.m49961b(format.f17212u)))) {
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
    public C6262a mo50010a(AbstractC6263b bVar, Format format, boolean z) throws MediaCodecUtil.DecoderQueryException {
        C6262a a;
        return (!m50859a(format.f17199h) || (a = bVar.mo49951a()) == null) ? super.mo50010a(bVar, format, z) : a;
    }

    /* renamed from: a */
    protected boolean m50859a(String str) {
        int i = C6828n.m47647i(str);
        return i != 0 && this.f17533t.mo50997a(i);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /* renamed from: a */
    protected void mo47491a(C6262a aVar, MediaCodec mediaCodec, Format format, MediaCrypto mediaCrypto) {
        this.f17534u = m50860a(aVar, format, m51111q());
        this.f17536w = m50857b(aVar.f19539c);
        this.f17535v = aVar.f19545i;
        MediaFormat a = m50864a(format, aVar.f19540d == null ? C6828n.f22594w : aVar.f19540d, this.f17534u);
        mediaCodec.configure(a, (Surface) null, mediaCrypto, 0);
        if (this.f17535v) {
            this.f17537x = a;
            this.f17537x.setString("mime", format.f17199h);
            return;
        }
        this.f17537x = null;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /* renamed from: a */
    protected void mo47485a(String str, long j, long j2) {
        this.f17532s.m50914a(str, j, j2);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /* renamed from: b */
    public void mo47477b(Format format) throws ExoPlaybackException {
        super.mo47477b(format);
        this.f17532s.m50917a(format);
        this.f17538y = C6828n.f22594w.equals(format.f17199h) ? format.f17214w : 2;
        this.f17539z = format.f17212u;
        this.f17526A = format.f17215x;
        this.f17527B = format.f17216y;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /* renamed from: a */
    protected void mo47499a(MediaCodec mediaCodec, MediaFormat mediaFormat) throws ExoPlaybackException {
        int i;
        int[] iArr;
        int i2;
        MediaFormat mediaFormat2 = this.f17537x;
        if (mediaFormat2 != null) {
            i = C6828n.m47647i(mediaFormat2.getString("mime"));
            mediaFormat = this.f17537x;
        } else {
            i = this.f17538y;
        }
        int i3 = i;
        int integer = mediaFormat.getInteger("channel-count");
        int integer2 = mediaFormat.getInteger("sample-rate");
        if (!this.f17536w || integer != 6 || (i2 = this.f17539z) >= 6) {
            iArr = null;
        } else {
            iArr = new int[i2];
            for (int i4 = 0; i4 < this.f17539z; i4++) {
                iArr[i4] = i4;
            }
        }
        try {
            this.f17533t.mo50996a(i3, integer, integer2, 0, iArr, this.f17526A, this.f17527B);
        } catch (AudioSink.ConfigurationException e) {
            throw ExoPlaybackException.createForRenderer(e, m51109s());
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.AbstractC5943a
    /* renamed from: a */
    public void mo47484a(boolean z) throws ExoPlaybackException {
        super.mo47484a(z);
        this.f17532s.m50915a(this.f19515q);
        int i = m51110r().f17261b;
        if (i != 0) {
            this.f17533t.mo50977c(i);
        } else {
            this.f17533t.mo50965g();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.AbstractC5943a
    /* renamed from: a */
    public void mo47502a(long j, boolean z) throws ExoPlaybackException {
        super.mo47502a(j, z);
        this.f17533t.mo50963i();
        this.f17528C = j;
        this.f17529D = true;
        this.f17530E = true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.AbstractC5943a
    /* renamed from: s_ */
    public void mo47467s_() {
        super.mo47467s_();
        this.f17533t.mo50999a();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.AbstractC5943a
    /* renamed from: t_ */
    public void mo47466t_() {
        m50867C();
        this.f17533t.mo50964h();
        super.mo47466t_();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.AbstractC5943a
    /* renamed from: p */
    public void mo47468p() {
        try {
            this.f17533t.mo50962j();
            try {
                super.mo47468p();
            } finally {
            }
        } catch (Throwable th) {
            try {
                super.mo47468p();
                throw th;
            } finally {
            }
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.AbstractC6884z
    /* renamed from: o */
    public boolean mo47342o() {
        return super.mo47342o() && this.f17533t.mo50974d();
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.AbstractC6884z
    /* renamed from: n */
    public boolean mo47343n() {
        return this.f17533t.mo50970e() || super.mo47343n();
    }

    @Override // com.google.android.exoplayer2.util.AbstractC6827m
    /* renamed from: d */
    public long mo47543d() {
        if (mo47341u_() == 2) {
            m50867C();
        }
        return this.f17528C;
    }

    @Override // com.google.android.exoplayer2.util.AbstractC6827m
    /* renamed from: a */
    public C6849v mo47545a(C6849v vVar) {
        return this.f17533t.mo50987a(vVar);
    }

    @Override // com.google.android.exoplayer2.util.AbstractC6827m
    /* renamed from: e */
    public C6849v mo47542e() {
        return this.f17533t.mo50967f();
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /* renamed from: a */
    protected void mo47493a(C6033e eVar) {
        if (this.f17529D && !eVar.m50774x_()) {
            if (Math.abs(eVar.f17826f - this.f17528C) > 500000) {
                this.f17528C = eVar.f17826f;
            }
            this.f17529D = false;
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /* renamed from: a */
    protected boolean mo47503a(long j, long j2, MediaCodec mediaCodec, ByteBuffer byteBuffer, int i, int i2, long j3, boolean z) throws ExoPlaybackException {
        if (this.f17535v && (i2 & 2) != 0) {
            mediaCodec.releaseOutputBuffer(i, false);
            return true;
        } else if (z) {
            mediaCodec.releaseOutputBuffer(i, false);
            this.f19515q.f17817f++;
            this.f17533t.mo50984b();
            return true;
        } else {
            try {
                if (!this.f17533t.mo50986a(byteBuffer, j3)) {
                    return false;
                }
                mediaCodec.releaseOutputBuffer(i, false);
                this.f19515q.f17816e++;
                return true;
            } catch (AudioSink.InitializationException | AudioSink.WriteException e) {
                throw ExoPlaybackException.createForRenderer(e, m51109s());
            }
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /* renamed from: v */
    protected void mo49996v() throws ExoPlaybackException {
        try {
            this.f17533t.mo50978c();
        } catch (AudioSink.WriteException e) {
            throw ExoPlaybackException.createForRenderer(e, m51109s());
        }
    }

    @Override // com.google.android.exoplayer2.AbstractC5943a, com.google.android.exoplayer2.C6881y.AbstractC6883b
    /* renamed from: a */
    public void mo47359a(int i, Object obj) throws ExoPlaybackException {
        if (i == 2) {
            this.f17533t.mo50998a(((Float) obj).floatValue());
        } else if (i != 3) {
            super.mo47359a(i, obj);
        } else {
            this.f17533t.mo50988a((C5974b) obj);
        }
    }

    /* renamed from: a */
    protected int m50860a(C6262a aVar, Format format, Format[] formatArr) {
        return m50861a(aVar, format);
    }

    /* renamed from: a */
    private int m50861a(C6262a aVar, Format format) {
        PackageManager packageManager;
        if (C6812ad.f22479a < 24 && "OMX.google.raw.decoder".equals(aVar.f19539c)) {
            boolean z = true;
            if (C6812ad.f22479a == 23 && (packageManager = this.f17531r.getPackageManager()) != null && packageManager.hasSystemFeature("android.software.leanback")) {
                z = false;
            }
            if (z) {
                return -1;
            }
        }
        return format.f17200i;
    }

    @SuppressLint({"InlinedApi"})
    /* renamed from: a */
    protected MediaFormat m50864a(Format format, String str, int i) {
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", str);
        mediaFormat.setInteger("channel-count", format.f17212u);
        mediaFormat.setInteger("sample-rate", format.f17213v);
        C6265c.m49944a(mediaFormat, format.f17201j);
        C6265c.m49947a(mediaFormat, "max-input-size", i);
        if (C6812ad.f22479a >= 23) {
            mediaFormat.setInteger("priority", 0);
        }
        return mediaFormat;
    }

    /* renamed from: C */
    private void m50867C() {
        long a = this.f17533t.mo50985a(mo47342o());
        if (a != Long.MIN_VALUE) {
            if (!this.f17530E) {
                a = Math.max(this.f17528C, a);
            }
            this.f17528C = a;
            this.f17530E = false;
        }
    }

    /* renamed from: a */
    private static boolean m50865a(Format format, Format format2) {
        return format.f17199h.equals(format2.f17199h) && format.f17212u == format2.f17212u && format.f17213v == format2.f17213v && format.f17215x == 0 && format.f17216y == 0 && format2.f17215x == 0 && format2.f17216y == 0 && format.m51119b(format2);
    }

    /* renamed from: b */
    private static boolean m50857b(String str) {
        return C6812ad.f22479a < 24 && "OMX.SEC.aac.dec".equals(str) && "samsung".equals(C6812ad.f22481c) && (C6812ad.f22480b.startsWith("zeroflte") || C6812ad.f22480b.startsWith("herolte") || C6812ad.f22480b.startsWith("heroqlte"));
    }

    /* renamed from: com.google.android.exoplayer2.audio.k$a */
    /* loaded from: classes4.dex */
    private final class C5999a implements AudioSink.AbstractC5963a {
        private C5999a() {
        }

        @Override // com.google.android.exoplayer2.audio.AudioSink.AbstractC5963a
        /* renamed from: a */
        public void mo50823a(int i) {
            C5997k.this.f17532s.m50919a(i);
            C5997k.this.m50858b(i);
        }

        @Override // com.google.android.exoplayer2.audio.AudioSink.AbstractC5963a
        /* renamed from: a */
        public void mo50824a() {
            C5997k.this.m50856u();
            C5997k.this.f17530E = true;
        }

        @Override // com.google.android.exoplayer2.audio.AudioSink.AbstractC5963a
        /* renamed from: a */
        public void mo50822a(int i, long j, long j2) {
            C5997k.this.f17532s.m50918a(i, j, j2);
            C5997k.this.m50866a(i, j, j2);
        }
    }
}
