package com.google.android.exoplayer2.video;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Point;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.util.Pair;
import android.view.Surface;
import androidx.annotation.CallSuper;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.FormatHolder;
import com.google.android.exoplayer2.decoder.DecoderCounters;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.decoder.DecoderReuseEvaluation;
import com.google.android.exoplayer2.mediacodec.MediaCodecAdapter;
import com.google.android.exoplayer2.mediacodec.MediaCodecDecoderException;
import com.google.android.exoplayer2.mediacodec.MediaCodecInfo;
import com.google.android.exoplayer2.mediacodec.MediaCodecRenderer;
import com.google.android.exoplayer2.mediacodec.MediaCodecSelector;
import com.google.android.exoplayer2.mediacodec.MediaCodecUtil;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.MediaFormatUtil;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.TraceUtil;
import com.google.android.exoplayer2.util.Util;
import com.google.android.exoplayer2.video.VideoRendererEventListener;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;
import p013c.p017b.p018a.p019a.RendererCapabilities;
import tv.danmaku.ijk.media.player.misc.IMediaFormat;

/* loaded from: classes.dex */
public class MediaCodecVideoRenderer extends MediaCodecRenderer {

    /* renamed from: Ja */
    public static final int[] f19670Ja = {1920, 1600, 1440, 1280, 960, 854, 640, 540, 480};

    /* renamed from: Ka */
    public static boolean f19671Ka;

    /* renamed from: La */
    public static boolean f19672La;

    /* renamed from: Ma */
    public final Context f19673Ma;

    /* renamed from: Na */
    public final VideoFrameReleaseHelper f19674Na;

    /* renamed from: Oa */
    public final VideoRendererEventListener.EventDispatcher f19675Oa;

    /* renamed from: Pa */
    public final long f19676Pa;

    /* renamed from: Qa */
    public final int f19677Qa;

    /* renamed from: Ra */
    public final boolean f19678Ra;

    /* renamed from: Sa */
    public CodecMaxValues f19679Sa;

    /* renamed from: Ta */
    public boolean f19680Ta;

    /* renamed from: Ua */
    public boolean f19681Ua;
    @Nullable

    /* renamed from: Va */
    public Surface f19682Va;
    @Nullable

    /* renamed from: Wa */
    public DummySurface f19683Wa;

    /* renamed from: Xa */
    public boolean f19684Xa;

    /* renamed from: Ya */
    public int f19685Ya;

    /* renamed from: Za */
    public boolean f19686Za;

    /* renamed from: _a */
    public boolean f19687_a;

    /* renamed from: ab */
    public boolean f19688ab;

    /* renamed from: bb */
    public long f19689bb;

    /* renamed from: cb */
    public long f19690cb;

    /* renamed from: db */
    public long f19691db;

    /* renamed from: eb */
    public int f19692eb;

    /* renamed from: fb */
    public int f19693fb;

    /* renamed from: gb */
    public int f19694gb;

    /* renamed from: hb */
    public long f19695hb;

    /* renamed from: ib */
    public long f19696ib;

    /* renamed from: jb */
    public long f19697jb;

    /* renamed from: kb */
    public int f19698kb;

    /* renamed from: lb */
    public int f19699lb;

    /* renamed from: mb */
    public int f19700mb;

    /* renamed from: nb */
    public int f19701nb;

    /* renamed from: ob */
    public float f19702ob;
    @Nullable

    /* renamed from: pb */
    public VideoSize f19703pb;

    /* renamed from: qb */
    public boolean f19704qb;

    /* renamed from: rb */
    public int f19705rb;
    @Nullable

    /* renamed from: sb */
    public OnFrameRenderedListenerV23 f19706sb;
    @Nullable

    /* renamed from: tb */
    public VideoFrameMetadataListener f19707tb;

    /* JADX INFO: Access modifiers changed from: protected */
    /* loaded from: classes.dex */
    public static final class CodecMaxValues {

        /* renamed from: a */
        public final int f19708a;

        /* renamed from: b */
        public final int f19709b;

        /* renamed from: c */
        public final int f19710c;

        public CodecMaxValues(int i, int i2, int i3) {
            this.f19708a = i;
            this.f19709b = i2;
            this.f19710c = i3;
        }
    }

    public MediaCodecVideoRenderer(Context context, MediaCodecSelector mediaCodecSelector, long j, boolean z, @Nullable Handler handler, @Nullable VideoRendererEventListener videoRendererEventListener, int i) {
        this(context, MediaCodecAdapter.Factory.f16091a, mediaCodecSelector, j, z, handler, videoRendererEventListener, i);
    }

    /* renamed from: da */
    public static boolean m25145da() {
        return "NVIDIA".equals(Util.f19579c);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:214:0x0343, code lost:
        if (r0.equals("602LV") != false) goto L459;
     */
    /* renamed from: ea */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean m25144ea() {
        /*
            Method dump skipped, instructions count: 2756
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.video.MediaCodecVideoRenderer.m25144ea():boolean");
    }

    /* renamed from: g */
    public static boolean m25142g(long j) {
        return j < -30000;
    }

    /* renamed from: h */
    public static boolean m25139h(long j) {
        return j < -500000;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /* renamed from: I */
    public boolean mo25190I() {
        return this.f19704qb && Util.f19577a < 23;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /* renamed from: P */
    public void mo25189P() {
        super.mo25189P();
        m25151ba();
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    @CallSuper
    /* renamed from: V */
    public void mo25188V() {
        super.mo25188V();
        this.f19694gb = 0;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.Renderer
    /* renamed from: b */
    public boolean mo25064b() {
        DummySurface dummySurface;
        if (super.mo25064b() && (this.f19686Za || (((dummySurface = this.f19683Wa) != null && this.f19682Va == dummySurface) || m28626G() == null || this.f19704qb))) {
            this.f19690cb = -9223372036854775807L;
            return true;
        } else if (this.f19690cb == -9223372036854775807L) {
            return false;
        } else {
            if (SystemClock.elapsedRealtime() < this.f19690cb) {
                return true;
            }
            this.f19690cb = -9223372036854775807L;
            return false;
        }
    }

    /* renamed from: ba */
    public final void m25151ba() {
        MediaCodecAdapter G;
        this.f19686Za = false;
        if (Util.f19577a >= 23 && this.f19704qb && (G = m28626G()) != null) {
            this.f19706sb = new OnFrameRenderedListenerV23(G);
        }
    }

    /* renamed from: c */
    public void m25150c(MediaCodecAdapter mediaCodecAdapter, int i, long j) {
        TraceUtil.m25372a("skipVideoBuffer");
        mediaCodecAdapter.mo28514a(i, false);
        TraceUtil.m25373a();
        this.f16117Fa.f14844f++;
    }

    /* renamed from: ca */
    public final void m25148ca() {
        this.f19703pb = null;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    @CallSuper
    /* renamed from: d */
    public void mo25147d(long j) {
        super.mo25147d(j);
        if (!this.f19704qb) {
            this.f19694gb--;
        }
    }

    /* renamed from: fa */
    public final void m25143fa() {
        if (this.f19692eb > 0) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            this.f19675Oa.m25090a(this.f19692eb, elapsedRealtime - this.f19691db);
            this.f19692eb = 0;
            this.f19691db = elapsedRealtime;
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /* renamed from: g */
    public void mo25141g(String str) {
        this.f19675Oa.m25082a(str);
    }

    /* renamed from: ga */
    public void m25140ga() {
        this.f19688ab = true;
        if (!this.f19686Za) {
            this.f19686Za = true;
            this.f19675Oa.m25084a(this.f19682Va);
            this.f19684Xa = true;
        }
    }

    @Override // com.google.android.exoplayer2.Renderer, com.google.android.exoplayer2.RendererCapabilities
    public String getName() {
        return "MediaCodecVideoRenderer";
    }

    /* renamed from: h */
    public boolean m25138h(String str) {
        if (str.startsWith("OMX.google")) {
            return false;
        }
        synchronized (MediaCodecVideoRenderer.class) {
            if (!f19671Ka) {
                f19672La = m25144ea();
                f19671Ka = true;
            }
        }
        return f19672La;
    }

    /* renamed from: ha */
    public final void m25137ha() {
        int i = this.f19698kb;
        if (i != 0) {
            this.f19675Oa.m25079b(this.f19697jb, i);
            this.f19697jb = 0L;
            this.f19698kb = 0;
        }
    }

    /* renamed from: i */
    public void m25136i(long j) throws ExoPlaybackException {
        m28576f(j);
        m25135ia();
        this.f16117Fa.f14843e++;
        m25140ga();
        mo25147d(j);
    }

    /* renamed from: ia */
    public final void m25135ia() {
        if (this.f19699lb != -1 || this.f19700mb != -1) {
            VideoSize videoSize = this.f19703pb;
            if (videoSize == null || videoSize.f19765c != this.f19699lb || videoSize.f19766d != this.f19700mb || videoSize.f19767e != this.f19701nb || videoSize.f19768f != this.f19702ob) {
                this.f19703pb = new VideoSize(this.f19699lb, this.f19700mb, this.f19701nb, this.f19702ob);
                this.f19675Oa.m25076b(this.f19703pb);
            }
        }
    }

    /* renamed from: j */
    public void m25134j(long j) {
        this.f16117Fa.m29585a(j);
        this.f19697jb += j;
        this.f19698kb++;
    }

    /* renamed from: ja */
    public final void m25133ja() {
        if (this.f19684Xa) {
            this.f19675Oa.m25084a(this.f19682Va);
        }
    }

    /* renamed from: ka */
    public final void m25132ka() {
        VideoSize videoSize = this.f19703pb;
        if (videoSize != null) {
            this.f19675Oa.m25076b(videoSize);
        }
    }

    /* renamed from: la */
    public final void m25131la() {
        m28610Z();
    }

    /* renamed from: ma */
    public final void m25130ma() {
        this.f19690cb = this.f19676Pa > 0 ? SystemClock.elapsedRealtime() + this.f19676Pa : -9223372036854775807L;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.BaseRenderer
    /* renamed from: t */
    public void mo25062t() {
        m25148ca();
        m25151ba();
        this.f19684Xa = false;
        this.f19674Na.m25111b();
        this.f19706sb = null;
        try {
            super.mo25062t();
        } finally {
            this.f19675Oa.m25087a(this.f16117Fa);
        }
    }

    /* JADX WARN: Finally extract failed */
    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.BaseRenderer
    @TargetApi(17)
    /* renamed from: u */
    public void mo25129u() {
        try {
            super.mo25129u();
            DummySurface dummySurface = this.f19683Wa;
            if (dummySurface != null) {
                if (this.f19682Va == dummySurface) {
                    this.f19682Va = null;
                }
                this.f19683Wa.release();
                this.f19683Wa = null;
            }
        } catch (Throwable th) {
            DummySurface dummySurface2 = this.f19683Wa;
            if (dummySurface2 != null) {
                if (this.f19682Va == dummySurface2) {
                    this.f19682Va = null;
                }
                this.f19683Wa.release();
                this.f19683Wa = null;
            }
            throw th;
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.BaseRenderer
    /* renamed from: v */
    public void mo25128v() {
        super.mo25128v();
        this.f19692eb = 0;
        this.f19691db = SystemClock.elapsedRealtime();
        this.f19696ib = SystemClock.elapsedRealtime() * 1000;
        this.f19697jb = 0L;
        this.f19698kb = 0;
        this.f19674Na.m25106e();
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.BaseRenderer
    /* renamed from: w */
    public void mo25127w() {
        this.f19690cb = -9223372036854775807L;
        m25143fa();
        m25137ha();
        this.f19674Na.m25105f();
        super.mo25127w();
    }

    public MediaCodecVideoRenderer(Context context, MediaCodecAdapter.Factory factory, MediaCodecSelector mediaCodecSelector, long j, boolean z, @Nullable Handler handler, @Nullable VideoRendererEventListener videoRendererEventListener, int i) {
        super(2, factory, mediaCodecSelector, z, 30.0f);
        this.f19676Pa = j;
        this.f19677Qa = i;
        this.f19673Ma = context.getApplicationContext();
        this.f19674Na = new VideoFrameReleaseHelper(this.f19673Ma);
        this.f19675Oa = new VideoRendererEventListener.EventDispatcher(handler, videoRendererEventListener);
        this.f19678Ra = m25145da();
        this.f19690cb = -9223372036854775807L;
        this.f19699lb = -1;
        this.f19700mb = -1;
        this.f19702ob = -1.0f;
        this.f19685Ya = 1;
        this.f19705rb = 0;
        m25148ca();
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /* renamed from: a */
    public int mo25168a(MediaCodecSelector mediaCodecSelector, Format format) throws MediaCodecUtil.DecoderQueryException {
        int i = 0;
        if (!MimeTypes.m25564n(format.f13932l)) {
            return RendererCapabilities.m36055a(0);
        }
        boolean z = format.f13935o != null;
        List<MediaCodecInfo> a = m25166a(mediaCodecSelector, format, z, false);
        if (z && a.isEmpty()) {
            a = m25166a(mediaCodecSelector, format, false, false);
        }
        if (a.isEmpty()) {
            return RendererCapabilities.m36055a(1);
        }
        if (!MediaCodecRenderer.m28582d(format)) {
            return RendererCapabilities.m36055a(2);
        }
        MediaCodecInfo mediaCodecInfo = a.get(0);
        boolean b = mediaCodecInfo.m28644b(format);
        int i2 = mediaCodecInfo.m28641c(format) ? 16 : 8;
        if (b) {
            List<MediaCodecInfo> a2 = m25166a(mediaCodecSelector, format, z, true);
            if (!a2.isEmpty()) {
                MediaCodecInfo mediaCodecInfo2 = a2.get(0);
                if (mediaCodecInfo2.m28644b(format) && mediaCodecInfo2.m28641c(format)) {
                    i = 32;
                }
            }
        }
        return RendererCapabilities.m36054a(b ? 4 : 3, i2, i);
    }

    /* renamed from: d */
    public boolean m25146d(long j, long j2) {
        return m25142g(j) && j2 > 100000;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public final class OnFrameRenderedListenerV23 implements MediaCodecAdapter.OnFrameRenderedListener, Handler.Callback {

        /* renamed from: a */
        public final Handler f19711a = Util.m25348a((Handler.Callback) this);

        public OnFrameRenderedListenerV23(MediaCodecAdapter mediaCodecAdapter) {
            mediaCodecAdapter.mo28509a(this, this.f19711a);
        }

        @Override // com.google.android.exoplayer2.mediacodec.MediaCodecAdapter.OnFrameRenderedListener
        /* renamed from: a */
        public void mo25125a(MediaCodecAdapter mediaCodecAdapter, long j, long j2) {
            if (Util.f19577a < 30) {
                this.f19711a.sendMessageAtFrontOfQueue(Message.obtain(this.f19711a, 0, (int) (j >> 32), (int) j));
                return;
            }
            m25126a(j);
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what != 0) {
                return false;
            }
            m25126a(Util.m25283c(message.arg1, message.arg2));
            return true;
        }

        /* renamed from: a */
        public final void m25126a(long j) {
            MediaCodecVideoRenderer mediaCodecVideoRenderer = MediaCodecVideoRenderer.this;
            if (this == mediaCodecVideoRenderer.f19706sb) {
                if (j == Long.MAX_VALUE) {
                    mediaCodecVideoRenderer.m25131la();
                    return;
                }
                try {
                    mediaCodecVideoRenderer.m25136i(j);
                } catch (ExoPlaybackException e) {
                    MediaCodecVideoRenderer.this.m28607a(e);
                }
            }
        }
    }

    /* renamed from: c */
    public final boolean m25149c(MediaCodecInfo mediaCodecInfo) {
        return Util.f19577a >= 23 && !this.f19704qb && !m25138h(mediaCodecInfo.f16094a) && (!mediaCodecInfo.f16100g || DummySurface.m25210d(this.f19673Ma));
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /* renamed from: b */
    public boolean mo25153b(MediaCodecInfo mediaCodecInfo) {
        return this.f19682Va != null || m25149c(mediaCodecInfo);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    @CallSuper
    /* renamed from: b */
    public void mo25155b(DecoderInputBuffer decoderInputBuffer) throws ExoPlaybackException {
        if (!this.f19704qb) {
            this.f19694gb++;
        }
        if (Util.f19577a < 23 && this.f19704qb) {
            m25136i(decoderInputBuffer.f14853e);
        }
    }

    /* renamed from: b */
    public boolean m25157b(long j, long j2, boolean z) {
        return m25142g(j) && !z;
    }

    /* renamed from: b */
    public boolean m25156b(long j, boolean z) throws ExoPlaybackException {
        int b = m30782b(j);
        if (b == 0) {
            return false;
        }
        DecoderCounters decoderCounters = this.f16117Fa;
        decoderCounters.f14847i++;
        int i = this.f19694gb + b;
        if (z) {
            decoderCounters.f14844f += i;
        } else {
            m25158b(i);
        }
        m28628E();
        return true;
    }

    /* renamed from: b */
    public void m25158b(int i) {
        DecoderCounters decoderCounters = this.f16117Fa;
        decoderCounters.f14845g += i;
        this.f19692eb += i;
        this.f19693fb += i;
        decoderCounters.f14846h = Math.max(this.f19693fb, decoderCounters.f14846h);
        int i2 = this.f19677Qa;
        if (i2 > 0 && this.f19692eb >= i2) {
            m25143fa();
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /* renamed from: a */
    public List<MediaCodecInfo> mo25167a(MediaCodecSelector mediaCodecSelector, Format format, boolean z) throws MediaCodecUtil.DecoderQueryException {
        return m25166a(mediaCodecSelector, format, z, this.f19704qb);
    }

    /* renamed from: a */
    public static List<MediaCodecInfo> m25166a(MediaCodecSelector mediaCodecSelector, Format format, boolean z, boolean z2) throws MediaCodecUtil.DecoderQueryException {
        Pair<Integer, Integer> a;
        String str = format.f13932l;
        if (str == null) {
            return Collections.emptyList();
        }
        List<MediaCodecInfo> a2 = MediaCodecUtil.m28550a(mediaCodecSelector.mo28566a(str, z, z2), format);
        if ("video/dolby-vision".equals(str) && (a = MediaCodecUtil.m28560a(format)) != null) {
            int intValue = ((Integer) a.first).intValue();
            if (intValue == 16 || intValue == 256) {
                a2.addAll(mediaCodecSelector.mo28566a("video/hevc", z, z2));
            } else if (intValue == 512) {
                a2.addAll(mediaCodecSelector.mo28566a("video/avc", z, z2));
            }
        }
        return Collections.unmodifiableList(a2);
    }

    /* renamed from: b */
    public void m25154b(MediaCodecAdapter mediaCodecAdapter, int i, long j) {
        m25135ia();
        TraceUtil.m25372a("releaseOutputBuffer");
        mediaCodecAdapter.mo28514a(i, true);
        TraceUtil.m25373a();
        this.f19696ib = SystemClock.elapsedRealtime() * 1000;
        this.f16117Fa.f14843e++;
        this.f19693fb = 0;
        m25140ga();
    }

    /* renamed from: b */
    public static int m25152b(MediaCodecInfo mediaCodecInfo, Format format) {
        if (format.f13933m == -1) {
            return m25169a(mediaCodecInfo, format.f13932l, format.f13937q, format.f13938r);
        }
        int size = format.f13934n.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += format.f13934n.get(i2).length;
        }
        return format.f13933m + i;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.BaseRenderer
    /* renamed from: a */
    public void mo25159a(boolean z, boolean z2) throws ExoPlaybackException {
        super.mo25159a(z, z2);
        boolean z3 = m30781o().f14230b;
        Assertions.m25710b(!z3 || this.f19705rb != 0);
        if (this.f19704qb != z3) {
            this.f19704qb = z3;
            m28615T();
        }
        this.f19675Oa.m25077b(this.f16117Fa);
        this.f19674Na.m25108c();
        this.f19687_a = z2;
        this.f19688ab = false;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.BaseRenderer
    /* renamed from: a */
    public void mo25068a(long j, boolean z) throws ExoPlaybackException {
        super.mo25068a(j, z);
        m25151ba();
        this.f19674Na.m25107d();
        this.f19695hb = -9223372036854775807L;
        this.f19689bb = -9223372036854775807L;
        this.f19693fb = 0;
        if (z) {
            m25130ma();
        } else {
            this.f19690cb = -9223372036854775807L;
        }
    }

    @Override // com.google.android.exoplayer2.BaseRenderer, com.google.android.exoplayer2.PlayerMessage.Target
    /* renamed from: a */
    public void mo25070a(int i, @Nullable Object obj) throws ExoPlaybackException {
        if (i == 1) {
            m25162a(obj);
        } else if (i == 4) {
            this.f19685Ya = ((Integer) obj).intValue();
            MediaCodecAdapter G = m28626G();
            if (G != null) {
                G.mo28518a(this.f19685Ya);
            }
        } else if (i == 6) {
            this.f19707tb = (VideoFrameMetadataListener) obj;
        } else if (i != 102) {
            super.mo25070a(i, obj);
        } else {
            int intValue = ((Integer) obj).intValue();
            if (this.f19705rb != intValue) {
                this.f19705rb = intValue;
                if (this.f19704qb) {
                    m28615T();
                }
            }
        }
    }

    /* renamed from: a */
    public final void m25162a(@Nullable Object obj) throws ExoPlaybackException {
        DummySurface dummySurface = obj instanceof Surface ? (Surface) obj : null;
        if (dummySurface == null) {
            DummySurface dummySurface2 = this.f19683Wa;
            if (dummySurface2 != null) {
                dummySurface = dummySurface2;
            } else {
                MediaCodecInfo H = m28625H();
                if (H != null && m25149c(H)) {
                    this.f19683Wa = DummySurface.m25212a(this.f19673Ma, H.f16100g);
                    dummySurface = this.f19683Wa;
                }
            }
        }
        if (this.f19682Va != dummySurface) {
            this.f19682Va = dummySurface;
            this.f19674Na.m25114a(dummySurface);
            this.f19684Xa = false;
            int state = getState();
            MediaCodecAdapter G = m28626G();
            if (G != null) {
                if (Util.f19577a < 23 || dummySurface == null || this.f19680Ta) {
                    m28615T();
                    m28619O();
                } else {
                    m25175a(G, dummySurface);
                }
            }
            if (dummySurface == null || dummySurface == this.f19683Wa) {
                m25148ca();
                m25151ba();
                return;
            }
            m25132ka();
            m25151ba();
            if (state == 2) {
                m25130ma();
            }
        } else if (dummySurface != null && dummySurface != this.f19683Wa) {
            m25132ka();
            m25133ja();
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    @TargetApi(17)
    /* renamed from: a */
    public MediaCodecAdapter.Configuration mo25172a(MediaCodecInfo mediaCodecInfo, Format format, @Nullable MediaCrypto mediaCrypto, float f) {
        DummySurface dummySurface = this.f19683Wa;
        if (!(dummySurface == null || dummySurface.f19643c == mediaCodecInfo.f16100g)) {
            dummySurface.release();
            this.f19683Wa = null;
        }
        String str = mediaCodecInfo.f16096c;
        this.f19679Sa = m25170a(mediaCodecInfo, format, m30778r());
        MediaFormat a = m25180a(format, str, this.f19679Sa, f, this.f19678Ra, this.f19704qb ? this.f19705rb : 0);
        if (this.f19682Va == null) {
            if (m25149c(mediaCodecInfo)) {
                if (this.f19683Wa == null) {
                    this.f19683Wa = DummySurface.m25212a(this.f19673Ma, mediaCodecInfo.f16100g);
                }
                this.f19682Va = this.f19683Wa;
            } else {
                throw new IllegalStateException();
            }
        }
        return new MediaCodecAdapter.Configuration(mediaCodecInfo, a, format, this.f19682Va, mediaCrypto, 0);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /* renamed from: a */
    public DecoderReuseEvaluation mo25171a(MediaCodecInfo mediaCodecInfo, Format format, Format format2) {
        DecoderReuseEvaluation a = mediaCodecInfo.m28651a(format, format2);
        int i = a.f14863e;
        int i2 = format2.f13937q;
        CodecMaxValues codecMaxValues = this.f19679Sa;
        if (i2 > codecMaxValues.f19708a || format2.f13938r > codecMaxValues.f19709b) {
            i |= 256;
        }
        if (m25152b(mediaCodecInfo, format2) > this.f19679Sa.f19710c) {
            i |= 64;
        }
        int i3 = i;
        return new DecoderReuseEvaluation(mediaCodecInfo.f16094a, format, format2, i3 != 0 ? 0 : a.f14862d, i3);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.BaseRenderer, com.google.android.exoplayer2.Renderer
    /* renamed from: a */
    public void mo25187a(float f, float f2) throws ExoPlaybackException {
        super.mo25187a(f, f2);
        this.f19674Na.m25110b(f);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /* renamed from: a */
    public float mo25186a(float f, Format format, Format[] formatArr) {
        float f2 = -1.0f;
        for (Format format2 : formatArr) {
            float f3 = format2.f13939s;
            if (f3 != -1.0f) {
                f2 = Math.max(f2, f3);
            }
        }
        if (f2 == -1.0f) {
            return -1.0f;
        }
        return f2 * f;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /* renamed from: a */
    public void mo25161a(String str, long j, long j2) {
        this.f19675Oa.m25081a(str, j, j2);
        this.f19680Ta = m25138h(str);
        MediaCodecInfo H = m28625H();
        Assertions.m25717a(H);
        this.f19681Ua = H.m28647b();
        if (Util.f19577a >= 23 && this.f19704qb) {
            MediaCodecAdapter G = m28626G();
            Assertions.m25717a(G);
            this.f19706sb = new OnFrameRenderedListenerV23(G);
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /* renamed from: a */
    public void mo25163a(Exception exc) {
        Log.m25599a("MediaCodecVideoRenderer", "Video codec error", exc);
        this.f19675Oa.m25075b(exc);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    @Nullable
    /* renamed from: a */
    public DecoderReuseEvaluation mo25179a(FormatHolder formatHolder) throws ExoPlaybackException {
        DecoderReuseEvaluation a = super.mo25179a(formatHolder);
        this.f19675Oa.m25088a(formatHolder.f13978b, a);
        return a;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /* renamed from: a */
    public void mo25181a(Format format, @Nullable MediaFormat mediaFormat) {
        int i;
        int i2;
        MediaCodecAdapter G = m28626G();
        if (G != null) {
            G.mo28518a(this.f19685Ya);
        }
        if (this.f19704qb) {
            this.f19699lb = format.f13937q;
            this.f19700mb = format.f13938r;
        } else {
            Assertions.m25717a(mediaFormat);
            boolean z = mediaFormat.containsKey("crop-right") && mediaFormat.containsKey("crop-left") && mediaFormat.containsKey("crop-bottom") && mediaFormat.containsKey("crop-top");
            if (z) {
                i = (mediaFormat.getInteger("crop-right") - mediaFormat.getInteger("crop-left")) + 1;
            } else {
                i = mediaFormat.getInteger("width");
            }
            this.f19699lb = i;
            if (z) {
                i2 = (mediaFormat.getInteger("crop-bottom") - mediaFormat.getInteger("crop-top")) + 1;
            } else {
                i2 = mediaFormat.getInteger("height");
            }
            this.f19700mb = i2;
        }
        this.f19702ob = format.f13941u;
        if (Util.f19577a >= 21) {
            int i3 = format.f13940t;
            if (i3 == 90 || i3 == 270) {
                int i4 = this.f19699lb;
                this.f19699lb = this.f19700mb;
                this.f19700mb = i4;
                this.f19702ob = 1.0f / this.f19702ob;
            }
        } else {
            this.f19701nb = format.f13940t;
        }
        this.f19674Na.m25120a(format.f13939s);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    @TargetApi(29)
    /* renamed from: a */
    public void mo25178a(DecoderInputBuffer decoderInputBuffer) throws ExoPlaybackException {
        if (this.f19681Ua) {
            ByteBuffer byteBuffer = decoderInputBuffer.f14854f;
            Assertions.m25717a(byteBuffer);
            ByteBuffer byteBuffer2 = byteBuffer;
            if (byteBuffer2.remaining() >= 7) {
                byte b = byteBuffer2.get();
                short s = byteBuffer2.getShort();
                short s2 = byteBuffer2.getShort();
                byte b2 = byteBuffer2.get();
                byte b3 = byteBuffer2.get();
                byteBuffer2.position(0);
                if (b == -75 && s == 60 && s2 == 1 && b2 == 4 && b3 == 0) {
                    byte[] bArr = new byte[byteBuffer2.remaining()];
                    byteBuffer2.get(bArr);
                    byteBuffer2.position(0);
                    m25174a(m28626G(), bArr);
                }
            }
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /* renamed from: a */
    public boolean mo25184a(long j, long j2, @Nullable MediaCodecAdapter mediaCodecAdapter, @Nullable ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, Format format) throws ExoPlaybackException {
        long j4;
        boolean z3;
        Assertions.m25717a(mediaCodecAdapter);
        if (this.f19689bb == -9223372036854775807L) {
            this.f19689bb = j;
        }
        if (j3 != this.f19695hb) {
            this.f19674Na.m25109b(j3);
            this.f19695hb = j3;
        }
        long K = m28623K();
        long j5 = j3 - K;
        if (!z || z2) {
            double L = m28622L();
            boolean z4 = getState() == 2;
            long elapsedRealtime = SystemClock.elapsedRealtime() * 1000;
            long j6 = (long) ((j3 - j) / L);
            if (z4) {
                j6 -= elapsedRealtime - j2;
            }
            if (this.f19682Va != this.f19683Wa) {
                long j7 = elapsedRealtime - this.f19696ib;
                if (this.f19688ab ? this.f19686Za : !z4 && !this.f19687_a) {
                    j4 = j7;
                    z3 = false;
                } else {
                    j4 = j7;
                    z3 = true;
                }
                if (this.f19690cb == -9223372036854775807L && j >= K && (z3 || (z4 && m25146d(j6, j4)))) {
                    long nanoTime = System.nanoTime();
                    m25185a(j5, nanoTime, format);
                    if (Util.f19577a >= 21) {
                        m25176a(mediaCodecAdapter, i, j5, nanoTime);
                    } else {
                        m25154b(mediaCodecAdapter, i, j5);
                    }
                    m25134j(j6);
                    return true;
                }
                if (z4 && j != this.f19689bb) {
                    long nanoTime2 = System.nanoTime();
                    long a = this.f19674Na.m25119a((j6 * 1000) + nanoTime2);
                    long j8 = (a - nanoTime2) / 1000;
                    boolean z5 = this.f19690cb != -9223372036854775807L;
                    if (m25183a(j8, j2, z2) && m25156b(j, z5)) {
                        return false;
                    }
                    if (m25157b(j8, j2, z2)) {
                        if (z5) {
                            m25150c(mediaCodecAdapter, i, j5);
                        } else {
                            m25177a(mediaCodecAdapter, i, j5);
                        }
                        m25134j(j8);
                        return true;
                    } else if (Util.f19577a >= 21) {
                        if (j8 < 50000) {
                            m25185a(j5, a, format);
                            m25176a(mediaCodecAdapter, i, j5, a);
                            m25134j(j8);
                            return true;
                        }
                    } else if (j8 < 30000) {
                        if (j8 > 11000) {
                            try {
                                Thread.sleep((j8 - 10000) / 1000);
                            } catch (InterruptedException unused) {
                                Thread.currentThread().interrupt();
                                return false;
                            }
                        }
                        m25185a(j5, a, format);
                        m25154b(mediaCodecAdapter, i, j5);
                        m25134j(j8);
                        return true;
                    }
                }
                return false;
            } else if (!m25142g(j6)) {
                return false;
            } else {
                m25150c(mediaCodecAdapter, i, j5);
                m25134j(j6);
                return true;
            }
        } else {
            m25150c(mediaCodecAdapter, i, j5);
            return true;
        }
    }

    /* renamed from: a */
    public final void m25185a(long j, long j2, Format format) {
        VideoFrameMetadataListener videoFrameMetadataListener = this.f19707tb;
        if (videoFrameMetadataListener != null) {
            videoFrameMetadataListener.mo25028a(j, j2, format, m28624J());
        }
    }

    /* renamed from: a */
    public boolean m25183a(long j, long j2, boolean z) {
        return m25139h(j) && !z;
    }

    /* renamed from: a */
    public void m25177a(MediaCodecAdapter mediaCodecAdapter, int i, long j) {
        TraceUtil.m25372a("dropVideoBuffer");
        mediaCodecAdapter.mo28514a(i, false);
        TraceUtil.m25373a();
        m25158b(1);
    }

    /* renamed from: a */
    public void m25176a(MediaCodecAdapter mediaCodecAdapter, int i, long j, long j2) {
        m25135ia();
        TraceUtil.m25372a("releaseOutputBuffer");
        mediaCodecAdapter.mo28515a(i, j2);
        TraceUtil.m25373a();
        this.f19696ib = SystemClock.elapsedRealtime() * 1000;
        this.f16117Fa.f14843e++;
        this.f19693fb = 0;
        m25140ga();
    }

    /* renamed from: a */
    public static void m25174a(MediaCodecAdapter mediaCodecAdapter, byte[] bArr) {
        Bundle bundle = new Bundle();
        bundle.putByteArray("hdr10-plus-info", bArr);
        mediaCodecAdapter.mo28512a(bundle);
    }

    /* renamed from: a */
    public void m25175a(MediaCodecAdapter mediaCodecAdapter, Surface surface) {
        mediaCodecAdapter.mo28511a(surface);
    }

    /* renamed from: a */
    public static void m25182a(MediaFormat mediaFormat, int i) {
        mediaFormat.setFeatureEnabled("tunneled-playback", true);
        mediaFormat.setInteger("audio-session-id", i);
    }

    @SuppressLint({"InlinedApi"})
    @TargetApi(21)
    /* renamed from: a */
    public MediaFormat m25180a(Format format, String str, CodecMaxValues codecMaxValues, float f, boolean z, int i) {
        Pair<Integer, Integer> a;
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString(IMediaFormat.KEY_MIME, str);
        mediaFormat.setInteger("width", format.f13937q);
        mediaFormat.setInteger("height", format.f13938r);
        MediaFormatUtil.m25583a(mediaFormat, format.f13934n);
        MediaFormatUtil.m25586a(mediaFormat, "frame-rate", format.f13939s);
        MediaFormatUtil.m25585a(mediaFormat, "rotation-degrees", format.f13940t);
        MediaFormatUtil.m25587a(mediaFormat, format.f13944x);
        if ("video/dolby-vision".equals(format.f13932l) && (a = MediaCodecUtil.m28560a(format)) != null) {
            MediaFormatUtil.m25585a(mediaFormat, "profile", ((Integer) a.first).intValue());
        }
        mediaFormat.setInteger("max-width", codecMaxValues.f19708a);
        mediaFormat.setInteger("max-height", codecMaxValues.f19709b);
        MediaFormatUtil.m25585a(mediaFormat, "max-input-size", codecMaxValues.f19710c);
        if (Util.f19577a >= 23) {
            mediaFormat.setInteger("priority", 0);
            if (f != -1.0f) {
                mediaFormat.setFloat("operating-rate", f);
            }
        }
        if (z) {
            mediaFormat.setInteger("no-post-process", 1);
            mediaFormat.setInteger("auto-frc", 0);
        }
        if (i != 0) {
            m25182a(mediaFormat, i);
        }
        return mediaFormat;
    }

    /* renamed from: a */
    public CodecMaxValues m25170a(MediaCodecInfo mediaCodecInfo, Format format, Format[] formatArr) {
        int a;
        int i = format.f13937q;
        int i2 = format.f13938r;
        int b = m25152b(mediaCodecInfo, format);
        if (formatArr.length == 1) {
            if (!(b == -1 || (a = m25169a(mediaCodecInfo, format.f13932l, format.f13937q, format.f13938r)) == -1)) {
                b = Math.min((int) (b * 1.5f), a);
            }
            return new CodecMaxValues(i, i2, b);
        }
        int length = formatArr.length;
        int i3 = i2;
        int i4 = b;
        boolean z = false;
        int i5 = i;
        for (int i6 = 0; i6 < length; i6++) {
            Format format2 = formatArr[i6];
            if (format.f13944x != null && format2.f13944x == null) {
                format2 = format2.m30541a().m30524a(format.f13944x).m30531a();
            }
            if (mediaCodecInfo.m28651a(format, format2).f14862d != 0) {
                z |= format2.f13937q == -1 || format2.f13938r == -1;
                i5 = Math.max(i5, format2.f13937q);
                i3 = Math.max(i3, format2.f13938r);
                i4 = Math.max(i4, m25152b(mediaCodecInfo, format2));
            }
        }
        if (z) {
            StringBuilder sb = new StringBuilder(66);
            sb.append("Resolutions unknown. Codec max resolution: ");
            sb.append(i5);
            sb.append("x");
            sb.append(i3);
            Log.m25592d("MediaCodecVideoRenderer", sb.toString());
            Point a2 = m25173a(mediaCodecInfo, format);
            if (a2 != null) {
                i5 = Math.max(i5, a2.x);
                i3 = Math.max(i3, a2.y);
                i4 = Math.max(i4, m25169a(mediaCodecInfo, format.f13932l, i5, i3));
                StringBuilder sb2 = new StringBuilder(57);
                sb2.append("Codec max resolution adjusted to: ");
                sb2.append(i5);
                sb2.append("x");
                sb2.append(i3);
                Log.m25592d("MediaCodecVideoRenderer", sb2.toString());
            }
        }
        return new CodecMaxValues(i5, i3, i4);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /* renamed from: a */
    public MediaCodecDecoderException mo25160a(Throwable th, @Nullable MediaCodecInfo mediaCodecInfo) {
        return new MediaCodecVideoDecoderException(th, mediaCodecInfo, this.f19682Va);
    }

    /* renamed from: a */
    public static Point m25173a(MediaCodecInfo mediaCodecInfo, Format format) {
        int[] iArr;
        boolean z = format.f13938r > format.f13937q;
        int i = z ? format.f13938r : format.f13937q;
        int i2 = z ? format.f13937q : format.f13938r;
        float f = i2 / i;
        for (int i3 : f19670Ja) {
            int i4 = (int) (i3 * f);
            if (i3 <= i || i4 <= i2) {
                break;
            }
            if (Util.f19577a >= 21) {
                int i5 = z ? i4 : i3;
                if (!z) {
                    i3 = i4;
                }
                Point a = mediaCodecInfo.m28657a(i5, i3);
                if (mediaCodecInfo.m28656a(a.x, a.y, format.f13939s)) {
                    return a;
                }
            } else {
                try {
                    int a2 = Util.m25362a(i3, 16) * 16;
                    int a3 = Util.m25362a(i4, 16) * 16;
                    if (a2 * a3 <= MediaCodecUtil.m28548b()) {
                        int i6 = z ? a3 : a2;
                        if (!z) {
                            a2 = a3;
                        }
                        return new Point(i6, a2);
                    }
                } catch (MediaCodecUtil.DecoderQueryException unused) {
                }
            }
        }
        return null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: a */
    public static int m25169a(MediaCodecInfo mediaCodecInfo, String str, int i, int i2) {
        char c;
        int i3;
        if (i == -1 || i2 == -1) {
            return -1;
        }
        int i4 = 4;
        switch (str.hashCode()) {
            case -1851077871:
                if (str.equals("video/dolby-vision")) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case -1664118616:
                if (str.equals("video/3gpp")) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case -1662541442:
                if (str.equals("video/hevc")) {
                    c = 5;
                    break;
                }
                c = 65535;
                break;
            case 1187890754:
                if (str.equals("video/mp4v-es")) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case 1331836730:
                if (str.equals("video/avc")) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            case 1599127256:
                if (str.equals("video/x-vnd.on2.vp8")) {
                    c = 4;
                    break;
                }
                c = 65535;
                break;
            case 1599127257:
                if (str.equals("video/x-vnd.on2.vp9")) {
                    c = 6;
                    break;
                }
                c = 65535;
                break;
            default:
                c = 65535;
                break;
        }
        switch (c) {
            case 0:
            case 1:
            case 4:
                i3 = i * i2;
                i4 = 2;
                break;
            case 2:
            case 3:
                if (!"BRAVIA 4K 2015".equals(Util.f19580d) && (!"Amazon".equals(Util.f19579c) || (!"KFSOWI".equals(Util.f19580d) && (!"AFTS".equals(Util.f19580d) || !mediaCodecInfo.f16100g)))) {
                    i3 = Util.m25362a(i, 16) * Util.m25362a(i2, 16) * 16 * 16;
                    i4 = 2;
                    break;
                } else {
                    return -1;
                }
            case 5:
            case 6:
                i3 = i * i2;
                break;
            default:
                return -1;
        }
        return (i3 * 3) / (i4 * 2);
    }
}
