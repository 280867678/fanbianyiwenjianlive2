package com.google.android.exoplayer2.audio;

import android.annotation.SuppressLint;
import android.content.Context;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Handler;
import androidx.annotation.CallSuper;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.FormatHolder;
import com.google.android.exoplayer2.PlaybackParameters;
import com.google.android.exoplayer2.Renderer;
import com.google.android.exoplayer2.audio.AudioRendererEventListener;
import com.google.android.exoplayer2.audio.AudioSink;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.decoder.DecoderReuseEvaluation;
import com.google.android.exoplayer2.mediacodec.MediaCodecAdapter;
import com.google.android.exoplayer2.mediacodec.MediaCodecInfo;
import com.google.android.exoplayer2.mediacodec.MediaCodecRenderer;
import com.google.android.exoplayer2.mediacodec.MediaCodecSelector;
import com.google.android.exoplayer2.mediacodec.MediaCodecUtil;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.MediaClock;
import com.google.android.exoplayer2.util.MediaFormatUtil;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.Util;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p013c.p017b.p018a.p019a.RendererCapabilities;
import tv.danmaku.ijk.media.player.misc.IMediaFormat;

/* loaded from: classes.dex */
public class MediaCodecAudioRenderer extends MediaCodecRenderer implements MediaClock {

    /* renamed from: Ja */
    public final Context f14733Ja;

    /* renamed from: Ka */
    public final AudioRendererEventListener.EventDispatcher f14734Ka;

    /* renamed from: La */
    public final AudioSink f14735La;

    /* renamed from: Ma */
    public int f14736Ma;

    /* renamed from: Na */
    public boolean f14737Na;
    @Nullable

    /* renamed from: Oa */
    public Format f14738Oa;

    /* renamed from: Pa */
    public long f14739Pa;

    /* renamed from: Qa */
    public boolean f14740Qa;

    /* renamed from: Ra */
    public boolean f14741Ra;

    /* renamed from: Sa */
    public boolean f14742Sa;

    /* renamed from: Ta */
    public boolean f14743Ta;
    @Nullable

    /* renamed from: Ua */
    public Renderer.WakeupListener f14744Ua;

    /* loaded from: classes.dex */
    private final class AudioSinkListener implements AudioSink.Listener {
        public AudioSinkListener() {
        }

        @Override // com.google.android.exoplayer2.audio.AudioSink.Listener
        /* renamed from: a */
        public void mo29688a() {
            MediaCodecAudioRenderer.this.m29691ca();
        }

        @Override // com.google.android.exoplayer2.audio.AudioSink.Listener
        /* renamed from: b */
        public void mo29684b() {
            if (MediaCodecAudioRenderer.this.f14744Ua != null) {
                MediaCodecAudioRenderer.this.f14744Ua.mo30242a();
            }
        }

        @Override // com.google.android.exoplayer2.audio.AudioSink.Listener
        public void onSkipSilenceEnabledChanged(boolean z) {
            MediaCodecAudioRenderer.this.f14734Ka.m29861b(z);
        }

        @Override // com.google.android.exoplayer2.audio.AudioSink.Listener
        /* renamed from: a */
        public void mo29686a(long j) {
            MediaCodecAudioRenderer.this.f14734Ka.m29867b(j);
        }

        @Override // com.google.android.exoplayer2.audio.AudioSink.Listener
        /* renamed from: a */
        public void mo29687a(int i, long j, long j2) {
            MediaCodecAudioRenderer.this.f14734Ka.m29868b(i, j, j2);
        }

        @Override // com.google.android.exoplayer2.audio.AudioSink.Listener
        /* renamed from: b */
        public void mo29683b(long j) {
            if (MediaCodecAudioRenderer.this.f14744Ua != null) {
                MediaCodecAudioRenderer.this.f14744Ua.mo30241a(j);
            }
        }

        @Override // com.google.android.exoplayer2.audio.AudioSink.Listener
        /* renamed from: a */
        public void mo29685a(Exception exc) {
            Log.m25599a("MediaCodecAudioRenderer", "Audio sink error", exc);
            MediaCodecAudioRenderer.this.f14734Ka.m29864b(exc);
        }
    }

    public MediaCodecAudioRenderer(Context context, MediaCodecSelector mediaCodecSelector, boolean z, @Nullable Handler handler, @Nullable AudioRendererEventListener audioRendererEventListener, AudioSink audioSink) {
        this(context, MediaCodecAdapter.Factory.f16091a, mediaCodecSelector, z, handler, audioRendererEventListener, audioSink);
    }

    /* renamed from: ba */
    public static boolean m29692ba() {
        return Util.f19577a == 23 && ("ZTE B2017G".equals(Util.f19580d) || "AXON 7 mini".equals(Util.f19580d));
    }

    /* renamed from: h */
    public static boolean m29689h(String str) {
        return Util.f19577a < 24 && "OMX.SEC.aac.dec".equals(str) && "samsung".equals(Util.f19579c) && (Util.f19578b.startsWith("zeroflte") || Util.f19578b.startsWith("herolte") || Util.f19578b.startsWith("heroqlte"));
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /* renamed from: P */
    public void mo25189P() {
        super.mo25189P();
        this.f14735La.mo29699g();
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /* renamed from: U */
    public void mo28614U() throws ExoPlaybackException {
        try {
            this.f14735La.mo29700f();
        } catch (AudioSink.WriteException e) {
            throw m30783a(e, e.f14577c, e.f14576b);
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /* renamed from: c */
    public boolean mo28587c(Format format) {
        return this.f14735La.mo29714a(format);
    }

    @CallSuper
    /* renamed from: ca */
    public void m29691ca() {
        this.f14741Ra = true;
    }

    /* renamed from: da */
    public final void m29690da() {
        long a = this.f14735La.mo29707a(mo25063c());
        if (a != Long.MIN_VALUE) {
            if (!this.f14741Ra) {
                a = Math.max(this.f14739Pa, a);
            }
            this.f14739Pa = a;
            this.f14741Ra = false;
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /* renamed from: g */
    public void mo25141g(String str) {
        this.f14734Ka.m29871a(str);
    }

    @Override // com.google.android.exoplayer2.Renderer, com.google.android.exoplayer2.RendererCapabilities
    public String getName() {
        return "MediaCodecAudioRenderer";
    }

    @Override // com.google.android.exoplayer2.util.MediaClock
    /* renamed from: k */
    public long mo25419k() {
        if (getState() == 2) {
            m29690da();
        }
        return this.f14739Pa;
    }

    @Override // com.google.android.exoplayer2.BaseRenderer, com.google.android.exoplayer2.Renderer
    @Nullable
    /* renamed from: m */
    public MediaClock mo26427m() {
        return this;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.BaseRenderer
    /* renamed from: t */
    public void mo25062t() {
        this.f14742Sa = true;
        try {
            this.f14735La.flush();
            try {
                super.mo25062t();
            } finally {
            }
        } catch (Throwable th) {
            try {
                super.mo25062t();
                throw th;
            } finally {
            }
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.BaseRenderer
    /* renamed from: u */
    public void mo25129u() {
        try {
            super.mo25129u();
        } finally {
            if (this.f14742Sa) {
                this.f14742Sa = false;
                this.f14735La.reset();
            }
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.BaseRenderer
    /* renamed from: v */
    public void mo25128v() {
        super.mo25128v();
        this.f14735La.play();
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.BaseRenderer
    /* renamed from: w */
    public void mo25127w() {
        m29690da();
        this.f14735La.pause();
        super.mo25127w();
    }

    public MediaCodecAudioRenderer(Context context, MediaCodecAdapter.Factory factory, MediaCodecSelector mediaCodecSelector, boolean z, @Nullable Handler handler, @Nullable AudioRendererEventListener audioRendererEventListener, AudioSink audioSink) {
        super(1, factory, mediaCodecSelector, z, 44100.0f);
        this.f14733Ja = context.getApplicationContext();
        this.f14735La = audioSink;
        this.f14734Ka = new AudioRendererEventListener.EventDispatcher(handler, audioRendererEventListener);
        audioSink.mo29710a(new AudioSinkListener());
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /* renamed from: a */
    public int mo25168a(MediaCodecSelector mediaCodecSelector, Format format) throws MediaCodecUtil.DecoderQueryException {
        if (!MimeTypes.m25567k(format.f13932l)) {
            return RendererCapabilities.m36055a(0);
        }
        int i = Util.f19577a >= 21 ? 32 : 0;
        boolean z = format.f13919E != null;
        boolean d = MediaCodecRenderer.m28582d(format);
        int i2 = 8;
        int i3 = 4;
        if (d && this.f14735La.mo29714a(format) && (!z || MediaCodecUtil.m28565a() != null)) {
            return RendererCapabilities.m36054a(4, 8, i);
        }
        if ("audio/raw".equals(format.f13932l) && !this.f14735La.mo29714a(format)) {
            return RendererCapabilities.m36055a(1);
        }
        if (!this.f14735La.mo29714a(Util.m25305b(2, format.f13945y, format.f13946z))) {
            return RendererCapabilities.m36055a(1);
        }
        List<MediaCodecInfo> a = mo25167a(mediaCodecSelector, format, false);
        if (a.isEmpty()) {
            return RendererCapabilities.m36055a(1);
        }
        if (!d) {
            return RendererCapabilities.m36055a(2);
        }
        MediaCodecInfo mediaCodecInfo = a.get(0);
        boolean b = mediaCodecInfo.m28644b(format);
        if (b && mediaCodecInfo.m28641c(format)) {
            i2 = 16;
        }
        if (!b) {
            i3 = 3;
        }
        return RendererCapabilities.m36054a(i3, i2, i);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.Renderer
    /* renamed from: b */
    public boolean mo25064b() {
        return this.f14735La.mo29706b() || super.mo25064b();
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.Renderer
    /* renamed from: c */
    public boolean mo25063c() {
        return super.mo25063c() && this.f14735La.mo29703c();
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /* renamed from: b */
    public void mo25155b(DecoderInputBuffer decoderInputBuffer) {
        if (this.f14740Qa && !decoderInputBuffer.m29595e()) {
            if (Math.abs(decoderInputBuffer.f14853e - this.f14739Pa) > 500000) {
                this.f14739Pa = decoderInputBuffer.f14853e;
            }
            this.f14740Qa = false;
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /* renamed from: a */
    public List<MediaCodecInfo> mo25167a(MediaCodecSelector mediaCodecSelector, Format format, boolean z) throws MediaCodecUtil.DecoderQueryException {
        MediaCodecInfo a;
        String str = format.f13932l;
        if (str == null) {
            return Collections.emptyList();
        }
        if (this.f14735La.mo29714a(format) && (a = MediaCodecUtil.m28565a()) != null) {
            return Collections.singletonList(a);
        }
        List<MediaCodecInfo> a2 = MediaCodecUtil.m28550a(mediaCodecSelector.mo28566a(str, z, false), format);
        if ("audio/eac3-joc".equals(str)) {
            ArrayList arrayList = new ArrayList(a2);
            arrayList.addAll(mediaCodecSelector.mo28566a("audio/eac3", z, false));
            a2 = arrayList;
        }
        return Collections.unmodifiableList(a2);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /* renamed from: a */
    public MediaCodecAdapter.Configuration mo25172a(MediaCodecInfo mediaCodecInfo, Format format, @Nullable MediaCrypto mediaCrypto, float f) {
        this.f14736Ma = m29694a(mediaCodecInfo, format, m30778r());
        this.f14737Na = m29689h(mediaCodecInfo.f16094a);
        MediaFormat a = m29697a(format, mediaCodecInfo.f16096c, this.f14736Ma, f);
        this.f14738Oa = "audio/raw".equals(mediaCodecInfo.f16095b) && !"audio/raw".equals(format.f13932l) ? format : null;
        return new MediaCodecAdapter.Configuration(mediaCodecInfo, a, format, null, mediaCrypto, 0);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /* renamed from: a */
    public DecoderReuseEvaluation mo25171a(MediaCodecInfo mediaCodecInfo, Format format, Format format2) {
        DecoderReuseEvaluation a = mediaCodecInfo.m28651a(format, format2);
        int i = a.f14863e;
        if (m29695a(mediaCodecInfo, format2) > this.f14736Ma) {
            i |= 64;
        }
        int i2 = i;
        return new DecoderReuseEvaluation(mediaCodecInfo.f16094a, format, format2, i2 != 0 ? 0 : a.f14862d, i2);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /* renamed from: a */
    public float mo25186a(float f, Format format, Format[] formatArr) {
        int i = -1;
        for (Format format2 : formatArr) {
            int i2 = format2.f13946z;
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
    public void mo25161a(String str, long j, long j2) {
        this.f14734Ka.m29870a(str, j, j2);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /* renamed from: a */
    public void mo25163a(Exception exc) {
        Log.m25599a("MediaCodecAudioRenderer", "Audio codec error", exc);
        this.f14734Ka.m29872a(exc);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    @Nullable
    /* renamed from: a */
    public DecoderReuseEvaluation mo25179a(FormatHolder formatHolder) throws ExoPlaybackException {
        DecoderReuseEvaluation a = super.mo25179a(formatHolder);
        this.f14734Ka.m29874a(formatHolder.f13978b, a);
        return a;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /* renamed from: a */
    public void mo25181a(Format format, @Nullable MediaFormat mediaFormat) throws ExoPlaybackException {
        Format format2;
        int i;
        int i2;
        Format format3 = this.f14738Oa;
        int[] iArr = null;
        if (format3 != null) {
            format2 = format3;
        } else if (m28626G() == null) {
            format2 = format;
        } else {
            if ("audio/raw".equals(format.f13932l)) {
                i = format.f13915A;
            } else if (Util.f19577a >= 24 && mediaFormat.containsKey("pcm-encoding")) {
                i = mediaFormat.getInteger("pcm-encoding");
            } else if (mediaFormat.containsKey("v-bits-per-sample")) {
                i = Util.m25307b(mediaFormat.getInteger("v-bits-per-sample"));
            } else {
                i = "audio/raw".equals(format.f13932l) ? format.f13915A : 2;
            }
            format2 = new Format.Builder().m30504f("audio/raw").m30499i(i).m30512d(format.f13916B).m30509e(format.f13917C).m30515c(mediaFormat.getInteger("channel-count")).m30491m(mediaFormat.getInteger("sample-rate")).m30531a();
            if (this.f14737Na && format2.f13945y == 6 && (i2 = format.f13945y) < 6) {
                iArr = new int[i2];
                for (int i3 = 0; i3 < format.f13945y; i3++) {
                    iArr[i3] = i3;
                }
            }
        }
        try {
            this.f14735La.mo29713a(format2, 0, iArr);
        } catch (AudioSink.ConfigurationException e) {
            throw m30784a(e, e.f14569a);
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.BaseRenderer
    /* renamed from: a */
    public void mo25159a(boolean z, boolean z2) throws ExoPlaybackException {
        super.mo25159a(z, z2);
        this.f14734Ka.m29865b(this.f16117Fa);
        if (m30781o().f14230b) {
            this.f14735La.mo29698h();
        } else {
            this.f14735La.mo29702d();
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.BaseRenderer
    /* renamed from: a */
    public void mo25068a(long j, boolean z) throws ExoPlaybackException {
        super.mo25068a(j, z);
        if (this.f14743Ta) {
            this.f14735La.mo29701e();
        } else {
            this.f14735La.flush();
        }
        this.f14739Pa = j;
        this.f14740Qa = true;
        this.f14741Ra = true;
    }

    @Override // com.google.android.exoplayer2.util.MediaClock
    /* renamed from: a */
    public void mo25422a(PlaybackParameters playbackParameters) {
        this.f14735La.mo29712a(playbackParameters);
    }

    @Override // com.google.android.exoplayer2.util.MediaClock
    /* renamed from: a */
    public PlaybackParameters mo25424a() {
        return this.f14735La.mo29717a();
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /* renamed from: a */
    public boolean mo25184a(long j, long j2, @Nullable MediaCodecAdapter mediaCodecAdapter, @Nullable ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, Format format) throws ExoPlaybackException {
        Assertions.m25717a(byteBuffer);
        if (this.f14738Oa != null && (i2 & 2) != 0) {
            Assertions.m25717a(mediaCodecAdapter);
            mediaCodecAdapter.mo28514a(i, false);
            return true;
        } else if (z) {
            if (mediaCodecAdapter != null) {
                mediaCodecAdapter.mo28514a(i, false);
            }
            this.f16117Fa.f14844f += i3;
            this.f14735La.mo29699g();
            return true;
        } else {
            try {
                if (!this.f14735La.mo29708a(byteBuffer, j3, i3)) {
                    return false;
                }
                if (mediaCodecAdapter != null) {
                    mediaCodecAdapter.mo28514a(i, false);
                }
                this.f16117Fa.f14843e += i3;
                return true;
            } catch (AudioSink.InitializationException e) {
                throw m30783a(e, e.f14572c, e.f14571b);
            } catch (AudioSink.WriteException e2) {
                throw m30783a(e2, format, e2.f14576b);
            }
        }
    }

    @Override // com.google.android.exoplayer2.BaseRenderer, com.google.android.exoplayer2.PlayerMessage.Target
    /* renamed from: a */
    public void mo25070a(int i, @Nullable Object obj) throws ExoPlaybackException {
        if (i == 2) {
            this.f14735La.mo29716a(((Float) obj).floatValue());
        } else if (i == 3) {
            this.f14735La.mo29711a((AudioAttributes) obj);
        } else if (i != 5) {
            switch (i) {
                case 101:
                    this.f14735La.mo29704b(((Boolean) obj).booleanValue());
                    return;
                case 102:
                    this.f14735La.mo29715a(((Integer) obj).intValue());
                    return;
                case 103:
                    this.f14744Ua = (Renderer.WakeupListener) obj;
                    return;
                default:
                    super.mo25070a(i, obj);
                    return;
            }
        } else {
            this.f14735La.mo29709a((AuxEffectInfo) obj);
        }
    }

    /* renamed from: a */
    public int m29694a(MediaCodecInfo mediaCodecInfo, Format format, Format[] formatArr) {
        int a = m29695a(mediaCodecInfo, format);
        if (formatArr.length == 1) {
            return a;
        }
        for (Format format2 : formatArr) {
            if (mediaCodecInfo.m28651a(format, format2).f14862d != 0) {
                a = Math.max(a, m29695a(mediaCodecInfo, format2));
            }
        }
        return a;
    }

    /* renamed from: a */
    public final int m29695a(MediaCodecInfo mediaCodecInfo, Format format) {
        int i;
        if (!"OMX.google.raw.decoder".equals(mediaCodecInfo.f16094a) || (i = Util.f19577a) >= 24 || (i == 23 && Util.m25281c(this.f14733Ja))) {
            return format.f13933m;
        }
        return -1;
    }

    @SuppressLint({"InlinedApi"})
    /* renamed from: a */
    public MediaFormat m29697a(Format format, String str, int i, float f) {
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString(IMediaFormat.KEY_MIME, str);
        mediaFormat.setInteger("channel-count", format.f13945y);
        mediaFormat.setInteger("sample-rate", format.f13946z);
        MediaFormatUtil.m25583a(mediaFormat, format.f13934n);
        MediaFormatUtil.m25585a(mediaFormat, "max-input-size", i);
        if (Util.f19577a >= 23) {
            mediaFormat.setInteger("priority", 0);
            if (f != -1.0f && !m29692ba()) {
                mediaFormat.setFloat("operating-rate", f);
            }
        }
        if (Util.f19577a <= 28 && "audio/ac4".equals(format.f13932l)) {
            mediaFormat.setInteger("ac4-is-sync", 1);
        }
        if (Util.f19577a >= 24 && this.f14735La.mo29705b(Util.m25305b(4, format.f13945y, format.f13946z)) == 2) {
            mediaFormat.setInteger("pcm-encoding", 4);
        }
        return mediaFormat;
    }
}
