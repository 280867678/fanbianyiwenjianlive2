package com.google.android.exoplayer2.video;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Point;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Handler;
import android.os.SystemClock;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.support.annotation.AbstractC0235i;
import android.util.Log;
import android.view.Surface;
import com.google.android.exoplayer2.C6011c;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.drm.AbstractC6065d;
import com.google.android.exoplayer2.drm.C6077h;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.mediacodec.AbstractC6263b;
import com.google.android.exoplayer2.mediacodec.C6262a;
import com.google.android.exoplayer2.mediacodec.C6265c;
import com.google.android.exoplayer2.mediacodec.MediaCodecRenderer;
import com.google.android.exoplayer2.mediacodec.MediaCodecUtil;
import com.google.android.exoplayer2.p194c.C6033e;
import com.google.android.exoplayer2.util.C6808a;
import com.google.android.exoplayer2.util.C6810ab;
import com.google.android.exoplayer2.util.C6812ad;
import com.google.android.exoplayer2.util.C6828n;
import com.google.android.exoplayer2.video.AbstractC6863f;
import com.one.cucumber.utils.C10678bc;
import java.nio.ByteBuffer;

@TargetApi(16)
/* renamed from: com.google.android.exoplayer2.video.c */
/* loaded from: classes4.dex */
public class C6855c extends MediaCodecRenderer {

    /* renamed from: A */
    private static boolean f22698A = false;

    /* renamed from: s */
    private static final String f22699s = "MediaCodecVideoRenderer";

    /* renamed from: t */
    private static final String f22700t = "crop-left";

    /* renamed from: u */
    private static final String f22701u = "crop-right";

    /* renamed from: v */
    private static final String f22702v = "crop-bottom";

    /* renamed from: w */
    private static final String f22703w = "crop-top";

    /* renamed from: x */
    private static final int[] f22704x = {1920, 1600, 1440, C10678bc.f36266a, 960, 854, 640, 540, 480};

    /* renamed from: y */
    private static final int f22705y = 10;

    /* renamed from: z */
    private static boolean f22706z;

    /* renamed from: B */
    private final Context f22707B;

    /* renamed from: C */
    private final C6859d f22708C;

    /* renamed from: D */
    private final AbstractC6863f.C6864a f22709D;

    /* renamed from: E */
    private final long f22710E;

    /* renamed from: F */
    private final int f22711F;

    /* renamed from: G */
    private final boolean f22712G;

    /* renamed from: H */
    private final long[] f22713H;

    /* renamed from: I */
    private final long[] f22714I;

    /* renamed from: J */
    private C6857a f22715J;

    /* renamed from: K */
    private boolean f22716K;

    /* renamed from: L */
    private Surface f22717L;

    /* renamed from: M */
    private Surface f22718M;

    /* renamed from: N */
    private int f22719N;

    /* renamed from: O */
    private boolean f22720O;

    /* renamed from: P */
    private long f22721P;

    /* renamed from: Q */
    private long f22722Q;

    /* renamed from: R */
    private long f22723R;

    /* renamed from: S */
    private int f22724S;

    /* renamed from: T */
    private int f22725T;

    /* renamed from: U */
    private int f22726U;

    /* renamed from: V */
    private long f22727V;

    /* renamed from: W */
    private int f22728W;

    /* renamed from: X */
    private float f22729X;

    /* renamed from: Y */
    private int f22730Y;

    /* renamed from: Z */
    private int f22731Z;

    /* renamed from: aa */
    private int f22732aa;

    /* renamed from: ab */
    private float f22733ab;

    /* renamed from: ac */
    private int f22734ac;

    /* renamed from: ad */
    private int f22735ad;

    /* renamed from: ae */
    private int f22736ae;

    /* renamed from: af */
    private float f22737af;

    /* renamed from: ag */
    private boolean f22738ag;

    /* renamed from: ah */
    private int f22739ah;

    /* renamed from: ai */
    private long f22740ai;

    /* renamed from: aj */
    private long f22741aj;

    /* renamed from: ak */
    private int f22742ak;

    /* renamed from: r */
    C6858b f22743r;

    /* renamed from: d */
    private static boolean m47471d(long j) {
        return j < -30000;
    }

    /* renamed from: e */
    private static boolean m47469e(long j) {
        return j < -500000;
    }

    public C6855c(Context context, AbstractC6263b bVar) {
        this(context, bVar, 0L);
    }

    public C6855c(Context context, AbstractC6263b bVar, long j) {
        this(context, bVar, j, null, null, -1);
    }

    public C6855c(Context context, AbstractC6263b bVar, long j, @AbstractC0209ag Handler handler, @AbstractC0209ag AbstractC6863f fVar, int i) {
        this(context, bVar, j, null, false, handler, fVar, i);
    }

    public C6855c(Context context, AbstractC6263b bVar, long j, @AbstractC0209ag AbstractC6065d<C6077h> dVar, boolean z, @AbstractC0209ag Handler handler, @AbstractC0209ag AbstractC6863f fVar, int i) {
        super(2, bVar, dVar, z);
        this.f22710E = j;
        this.f22711F = i;
        this.f22707B = context.getApplicationContext();
        this.f22708C = new C6859d(this.f22707B);
        this.f22709D = new AbstractC6863f.C6864a(handler, fVar);
        this.f22712G = m47504J();
        this.f22713H = new long[10];
        this.f22714I = new long[10];
        this.f22741aj = C6011c.f17743b;
        this.f22740ai = C6011c.f17743b;
        this.f22722Q = C6011c.f17743b;
        this.f22730Y = -1;
        this.f22731Z = -1;
        this.f22733ab = -1.0f;
        this.f22729X = -1.0f;
        this.f22719N = 1;
        m47508F();
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /* renamed from: a */
    protected int mo47487a(AbstractC6263b bVar, AbstractC6065d<C6077h> dVar, Format format) throws MediaCodecUtil.DecoderQueryException {
        boolean z;
        String str = format.f17199h;
        int i = 0;
        if (!C6828n.m47654b(str)) {
            return 0;
        }
        DrmInitData drmInitData = format.f17202k;
        if (drmInitData != null) {
            z = false;
            for (int i2 = 0; i2 < drmInitData.f17879b; i2++) {
                z |= drmInitData.m50730a(i2).f17885d;
            }
        } else {
            z = false;
        }
        C6262a a = bVar.mo49950a(str, z);
        if (a == null) {
            return (!z || bVar.mo49950a(str, false) == null) ? 1 : 2;
        }
        if (!m51114a(dVar, drmInitData)) {
            return 2;
        }
        boolean b = a.m49959b(format.f17196e);
        if (b && format.f17204m > 0 && format.f17205n > 0) {
            if (C6812ad.f22479a >= 21) {
                b = a.m49969a(format.f17204m, format.f17205n, format.f17206o);
            } else {
                b = format.f17204m * format.f17205n <= MediaCodecUtil.m49982b();
                if (!b) {
                    Log.d(f22699s, "FalseCheck [legacyFrameSize, " + format.f17204m + "x" + format.f17205n + "] [" + C6812ad.f22483e + "]");
                }
            }
        }
        int i3 = a.f19542f ? 16 : 8;
        if (a.f19543g) {
            i = 32;
        }
        return (b ? 4 : 3) | i3 | i;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.AbstractC5943a
    /* renamed from: a */
    public void mo47484a(boolean z) throws ExoPlaybackException {
        super.mo47484a(z);
        this.f22739ah = m51110r().f17261b;
        this.f22738ag = this.f22739ah != 0;
        this.f22709D.m47443a(this.f19515q);
        this.f22708C.m47463a();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.AbstractC5943a
    /* renamed from: a */
    public void mo47482a(Format[] formatArr, long j) throws ExoPlaybackException {
        if (this.f22741aj == C6011c.f17743b) {
            this.f22741aj = j;
        } else {
            int i = this.f22742ak;
            if (i == this.f22713H.length) {
                Log.w(f22699s, "Too many stream changes, so dropping offset: " + this.f22713H[this.f22742ak - 1]);
            } else {
                this.f22742ak = i + 1;
            }
            long[] jArr = this.f22713H;
            int i2 = this.f22742ak;
            jArr[i2 - 1] = j;
            this.f22714I[i2 - 1] = this.f22740ai;
        }
        super.mo47482a(formatArr, j);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.AbstractC5943a
    /* renamed from: a */
    public void mo47502a(long j, boolean z) throws ExoPlaybackException {
        super.mo47502a(j, z);
        m47510D();
        this.f22721P = C6011c.f17743b;
        this.f22725T = 0;
        this.f22740ai = C6011c.f17743b;
        int i = this.f22742ak;
        if (i != 0) {
            this.f22741aj = this.f22713H[i - 1];
            this.f22742ak = 0;
        }
        if (z) {
            m47511C();
        } else {
            this.f22722Q = C6011c.f17743b;
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.AbstractC6884z
    /* renamed from: n */
    public boolean mo47343n() {
        Surface surface;
        if (super.mo47343n() && (this.f22720O || (((surface = this.f22718M) != null && this.f22717L == surface) || m49994x() == null || this.f22738ag))) {
            this.f22722Q = C6011c.f17743b;
            return true;
        } else if (this.f22722Q == C6011c.f17743b) {
            return false;
        } else {
            if (SystemClock.elapsedRealtime() < this.f22722Q) {
                return true;
            }
            this.f22722Q = C6011c.f17743b;
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.AbstractC5943a
    /* renamed from: s_ */
    public void mo47467s_() {
        super.mo47467s_();
        this.f22724S = 0;
        this.f22723R = SystemClock.elapsedRealtime();
        this.f22727V = SystemClock.elapsedRealtime() * 1000;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.AbstractC5943a
    /* renamed from: t_ */
    public void mo47466t_() {
        this.f22722Q = C6011c.f17743b;
        m47505I();
        super.mo47466t_();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.AbstractC5943a
    /* renamed from: p */
    public void mo47468p() {
        this.f22730Y = -1;
        this.f22731Z = -1;
        this.f22733ab = -1.0f;
        this.f22729X = -1.0f;
        this.f22741aj = C6011c.f17743b;
        this.f22740ai = C6011c.f17743b;
        this.f22742ak = 0;
        m47508F();
        m47510D();
        this.f22708C.m47458b();
        this.f22743r = null;
        this.f22738ag = false;
        try {
            super.mo47468p();
        } finally {
            this.f19515q.m50767a();
            this.f22709D.m47440b(this.f19515q);
        }
    }

    @Override // com.google.android.exoplayer2.AbstractC5943a, com.google.android.exoplayer2.C6881y.AbstractC6883b
    /* renamed from: a */
    public void mo47359a(int i, Object obj) throws ExoPlaybackException {
        if (i == 1) {
            m47495a((Surface) obj);
        } else if (i == 4) {
            this.f22719N = ((Integer) obj).intValue();
            MediaCodec x = m49994x();
            if (x != null) {
                x.setVideoScalingMode(this.f22719N);
            }
        } else {
            super.mo47359a(i, obj);
        }
    }

    /* renamed from: a */
    private void m47495a(Surface surface) throws ExoPlaybackException {
        if (surface == null) {
            Surface surface2 = this.f22718M;
            if (surface2 != null) {
                surface = surface2;
            } else {
                C6262a y = m49993y();
                if (y != null && m47476b(y)) {
                    this.f22718M = DummySurface.m47521a(this.f22707B, y.f19544h);
                    surface = this.f22718M;
                }
            }
        }
        if (this.f22717L != surface) {
            this.f22717L = surface;
            int u_ = mo47341u_();
            if (u_ == 1 || u_ == 2) {
                MediaCodec x = m49994x();
                if (C6812ad.f22479a < 23 || x == null || surface == null || this.f22716K) {
                    mo47464z();
                    m49995w();
                } else {
                    m47498a(x, surface);
                }
            }
            if (surface == null || surface == this.f22718M) {
                m47508F();
                m47510D();
                return;
            }
            m47506H();
            m47510D();
            if (u_ == 2) {
                m47511C();
            }
        } else if (surface != null && surface != this.f22718M) {
            m47506H();
            m47509E();
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /* renamed from: a */
    protected boolean mo47492a(C6262a aVar) {
        return this.f22717L != null || m47476b(aVar);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /* renamed from: a */
    protected void mo47491a(C6262a aVar, MediaCodec mediaCodec, Format format, MediaCrypto mediaCrypto) throws MediaCodecUtil.DecoderQueryException {
        this.f22715J = m47489a(aVar, format, m51111q());
        MediaFormat a = m47494a(format, this.f22715J, this.f22712G, this.f22739ah);
        if (this.f22717L == null) {
            C6808a.m47822b(m47476b(aVar));
            if (this.f22718M == null) {
                this.f22718M = DummySurface.m47521a(this.f22707B, aVar.f19544h);
            }
            this.f22717L = this.f22718M;
        }
        mediaCodec.configure(a, this.f22717L, mediaCrypto, 0);
        if (C6812ad.f22479a >= 23 && this.f22738ag) {
            this.f22743r = new C6858b(mediaCodec);
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /* renamed from: a */
    protected int mo47497a(MediaCodec mediaCodec, C6262a aVar, Format format, Format format2) {
        if (!m47483a(aVar.f19542f, format, format2) || format2.f17204m > this.f22715J.f22744a || format2.f17205n > this.f22715J.f22745b || m47475b(aVar, format2) > this.f22715J.f22746c) {
            return 0;
        }
        return format.m51119b(format2) ? 1 : 3;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    @AbstractC0235i
    /* renamed from: z */
    public void mo47464z() {
        try {
            super.mo47464z();
        } finally {
            this.f22726U = 0;
            Surface surface = this.f22718M;
            if (surface != null) {
                if (this.f22717L == surface) {
                    this.f22717L = null;
                }
                this.f22718M.release();
                this.f22718M = null;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    @AbstractC0235i
    /* renamed from: A */
    public void mo47512A() throws ExoPlaybackException {
        super.mo47512A();
        this.f22726U = 0;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /* renamed from: a */
    protected void mo47485a(String str, long j, long j2) {
        this.f22709D.m47441a(str, j, j2);
        this.f22716K = m47486a(str);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /* renamed from: b */
    public void mo47477b(Format format) throws ExoPlaybackException {
        super.mo47477b(format);
        this.f22709D.m47444a(format);
        this.f22729X = format.f17208q;
        this.f22728W = format.f17207p;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    @AbstractC0235i
    /* renamed from: a */
    protected void mo47493a(C6033e eVar) {
        this.f22726U++;
        this.f22740ai = Math.max(eVar.f17826f, this.f22740ai);
        if (C6812ad.f22479a < 23 && this.f22738ag) {
            m47465u();
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /* renamed from: a */
    protected void mo47499a(MediaCodec mediaCodec, MediaFormat mediaFormat) {
        int i;
        int i2;
        boolean z = mediaFormat.containsKey(f22701u) && mediaFormat.containsKey(f22700t) && mediaFormat.containsKey(f22702v) && mediaFormat.containsKey(f22703w);
        if (z) {
            i = (mediaFormat.getInteger(f22701u) - mediaFormat.getInteger(f22700t)) + 1;
        } else {
            i = mediaFormat.getInteger("width");
        }
        this.f22730Y = i;
        if (z) {
            i2 = (mediaFormat.getInteger(f22702v) - mediaFormat.getInteger(f22703w)) + 1;
        } else {
            i2 = mediaFormat.getInteger("height");
        }
        this.f22731Z = i2;
        this.f22733ab = this.f22729X;
        if (C6812ad.f22479a >= 21) {
            int i3 = this.f22728W;
            if (i3 == 90 || i3 == 270) {
                int i4 = this.f22730Y;
                this.f22730Y = this.f22731Z;
                this.f22731Z = i4;
                this.f22733ab = 1.0f / this.f22733ab;
            }
        } else {
            this.f22732aa = this.f22728W;
        }
        mediaCodec.setVideoScalingMode(this.f22719N);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /* renamed from: a */
    protected boolean mo47503a(long j, long j2, MediaCodec mediaCodec, ByteBuffer byteBuffer, int i, int i2, long j3, boolean z) throws ExoPlaybackException {
        if (this.f22721P == C6011c.f17743b) {
            this.f22721P = j;
        }
        long j4 = j3 - this.f22741aj;
        if (z) {
            m47501a(mediaCodec, i, j4);
            return true;
        }
        long j5 = j3 - j;
        if (this.f22717L != this.f22718M) {
            long elapsedRealtime = SystemClock.elapsedRealtime() * 1000;
            boolean z2 = mo47341u_() == 2;
            if (this.f22720O && (!z2 || !m47470d(j5, elapsedRealtime - this.f22727V))) {
                if (z2 && j != this.f22721P) {
                    long nanoTime = System.nanoTime();
                    long a = this.f22708C.m47462a(j3, ((j5 - (elapsedRealtime - j2)) * 1000) + nanoTime);
                    long j6 = (a - nanoTime) / 1000;
                    if (m47473c(j6, j2) && m47500a(mediaCodec, i, j4, j)) {
                        return false;
                    }
                    if (m47480b(j6, j2)) {
                        m47479b(mediaCodec, i, j4);
                        return true;
                    } else if (C6812ad.f22479a >= 21) {
                        if (j6 < 50000) {
                            m47478b(mediaCodec, i, j4, a);
                            return true;
                        }
                    } else if (j6 < 30000) {
                        if (j6 > 11000) {
                            try {
                                Thread.sleep((j6 - 10000) / 1000);
                            } catch (InterruptedException unused) {
                                Thread.currentThread().interrupt();
                                return false;
                            }
                        }
                        m47472c(mediaCodec, i, j4);
                        return true;
                    }
                }
                return false;
            } else if (C6812ad.f22479a >= 21) {
                m47478b(mediaCodec, i, j4, System.nanoTime());
                return true;
            } else {
                m47472c(mediaCodec, i, j4);
                return true;
            }
        } else if (!m47471d(j5)) {
            return false;
        } else {
            m47501a(mediaCodec, i, j4);
            return true;
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    @AbstractC0235i
    /* renamed from: c */
    protected void mo47474c(long j) {
        this.f22726U--;
        while (true) {
            int i = this.f22742ak;
            if (i != 0 && j >= this.f22714I[0]) {
                long[] jArr = this.f22713H;
                this.f22741aj = jArr[0];
                this.f22742ak = i - 1;
                System.arraycopy(jArr, 1, jArr, 0, this.f22742ak);
                long[] jArr2 = this.f22714I;
                System.arraycopy(jArr2, 1, jArr2, 0, this.f22742ak);
            } else {
                return;
            }
        }
    }

    /* renamed from: b */
    protected boolean m47480b(long j, long j2) {
        return m47471d(j);
    }

    /* renamed from: c */
    protected boolean m47473c(long j, long j2) {
        return m47469e(j);
    }

    /* renamed from: d */
    protected boolean m47470d(long j, long j2) {
        return m47471d(j) && j2 > 100000;
    }

    /* renamed from: a */
    protected void m47501a(MediaCodec mediaCodec, int i, long j) {
        C6810ab.m47809a("skipVideoBuffer");
        mediaCodec.releaseOutputBuffer(i, false);
        C6810ab.m47810a();
        this.f19515q.f17817f++;
    }

    /* renamed from: b */
    protected void m47479b(MediaCodec mediaCodec, int i, long j) {
        C6810ab.m47809a("dropVideoBuffer");
        mediaCodec.releaseOutputBuffer(i, false);
        C6810ab.m47810a();
        m47481b(1);
    }

    /* renamed from: a */
    protected boolean m47500a(MediaCodec mediaCodec, int i, long j, long j2) throws ExoPlaybackException {
        int b = m51112b(j2);
        if (b == 0) {
            return false;
        }
        this.f19515q.f17820i++;
        m47481b(this.f22726U + b);
        mo47512A();
        return true;
    }

    /* renamed from: b */
    protected void m47481b(int i) {
        this.f19515q.f17818g += i;
        this.f22724S += i;
        this.f22725T += i;
        this.f19515q.f17819h = Math.max(this.f22725T, this.f19515q.f17819h);
        if (this.f22724S >= this.f22711F) {
            m47505I();
        }
    }

    /* renamed from: c */
    protected void m47472c(MediaCodec mediaCodec, int i, long j) {
        m47507G();
        C6810ab.m47809a("releaseOutputBuffer");
        mediaCodec.releaseOutputBuffer(i, true);
        C6810ab.m47810a();
        this.f22727V = SystemClock.elapsedRealtime() * 1000;
        this.f19515q.f17816e++;
        this.f22725T = 0;
        m47465u();
    }

    @TargetApi(21)
    /* renamed from: b */
    protected void m47478b(MediaCodec mediaCodec, int i, long j, long j2) {
        m47507G();
        C6810ab.m47809a("releaseOutputBuffer");
        mediaCodec.releaseOutputBuffer(i, j2);
        C6810ab.m47810a();
        this.f22727V = SystemClock.elapsedRealtime() * 1000;
        this.f19515q.f17816e++;
        this.f22725T = 0;
        m47465u();
    }

    /* renamed from: b */
    private boolean m47476b(C6262a aVar) {
        return C6812ad.f22479a >= 23 && !this.f22738ag && !m47486a(aVar.f19539c) && (!aVar.f19544h || DummySurface.m47522a(this.f22707B));
    }

    /* renamed from: C */
    private void m47511C() {
        this.f22722Q = this.f22710E > 0 ? SystemClock.elapsedRealtime() + this.f22710E : C6011c.f17743b;
    }

    /* renamed from: D */
    private void m47510D() {
        MediaCodec x;
        this.f22720O = false;
        if (C6812ad.f22479a >= 23 && this.f22738ag && (x = m49994x()) != null) {
            this.f22743r = new C6858b(x);
        }
    }

    /* renamed from: u */
    void m47465u() {
        if (!this.f22720O) {
            this.f22720O = true;
            this.f22709D.m47445a(this.f22717L);
        }
    }

    /* renamed from: E */
    private void m47509E() {
        if (this.f22720O) {
            this.f22709D.m47445a(this.f22717L);
        }
    }

    /* renamed from: F */
    private void m47508F() {
        this.f22734ac = -1;
        this.f22735ad = -1;
        this.f22737af = -1.0f;
        this.f22736ae = -1;
    }

    /* renamed from: G */
    private void m47507G() {
        if (this.f22730Y != -1 || this.f22731Z != -1) {
            if (this.f22734ac != this.f22730Y || this.f22735ad != this.f22731Z || this.f22736ae != this.f22732aa || this.f22737af != this.f22733ab) {
                this.f22709D.m47447a(this.f22730Y, this.f22731Z, this.f22732aa, this.f22733ab);
                this.f22734ac = this.f22730Y;
                this.f22735ad = this.f22731Z;
                this.f22736ae = this.f22732aa;
                this.f22737af = this.f22733ab;
            }
        }
    }

    /* renamed from: H */
    private void m47506H() {
        if (this.f22734ac != -1 || this.f22735ad != -1) {
            this.f22709D.m47447a(this.f22734ac, this.f22735ad, this.f22736ae, this.f22737af);
        }
    }

    /* renamed from: I */
    private void m47505I() {
        if (this.f22724S > 0) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            this.f22709D.m47446a(this.f22724S, elapsedRealtime - this.f22723R);
            this.f22724S = 0;
            this.f22723R = elapsedRealtime;
        }
    }

    @TargetApi(23)
    /* renamed from: a */
    private static void m47498a(MediaCodec mediaCodec, Surface surface) {
        mediaCodec.setOutputSurface(surface);
    }

    @TargetApi(21)
    /* renamed from: a */
    private static void m47496a(MediaFormat mediaFormat, int i) {
        mediaFormat.setFeatureEnabled("tunneled-playback", true);
        mediaFormat.setInteger("audio-session-id", i);
    }

    @SuppressLint({"InlinedApi"})
    /* renamed from: a */
    protected MediaFormat m47494a(Format format, C6857a aVar, boolean z, int i) {
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", format.f17199h);
        mediaFormat.setInteger("width", format.f17204m);
        mediaFormat.setInteger("height", format.f17205n);
        C6265c.m49944a(mediaFormat, format.f17201j);
        C6265c.m49948a(mediaFormat, "frame-rate", format.f17206o);
        C6265c.m49947a(mediaFormat, "rotation-degrees", format.f17207p);
        C6265c.m49949a(mediaFormat, format.f17211t);
        mediaFormat.setInteger("max-width", aVar.f22744a);
        mediaFormat.setInteger("max-height", aVar.f22745b);
        C6265c.m49947a(mediaFormat, "max-input-size", aVar.f22746c);
        if (C6812ad.f22479a >= 23) {
            mediaFormat.setInteger("priority", 0);
        }
        if (z) {
            mediaFormat.setInteger("auto-frc", 0);
        }
        if (i != 0) {
            m47496a(mediaFormat, i);
        }
        return mediaFormat;
    }

    /* renamed from: a */
    protected C6857a m47489a(C6262a aVar, Format format, Format[] formatArr) throws MediaCodecUtil.DecoderQueryException {
        int i = format.f17204m;
        int i2 = format.f17205n;
        int b = m47475b(aVar, format);
        if (formatArr.length == 1) {
            return new C6857a(i, i2, b);
        }
        int i3 = i2;
        int i4 = b;
        boolean z = false;
        int i5 = i;
        for (Format format2 : formatArr) {
            if (m47483a(aVar.f19542f, format, format2)) {
                z |= format2.f17204m == -1 || format2.f17205n == -1;
                i5 = Math.max(i5, format2.f17204m);
                i3 = Math.max(i3, format2.f17205n);
                i4 = Math.max(i4, m47475b(aVar, format2));
            }
        }
        if (z) {
            Log.w(f22699s, "Resolutions unknown. Codec max resolution: " + i5 + "x" + i3);
            Point a = m47490a(aVar, format);
            if (a != null) {
                i5 = Math.max(i5, a.x);
                i3 = Math.max(i3, a.y);
                i4 = Math.max(i4, m47488a(aVar, format.f17199h, i5, i3));
                Log.w(f22699s, "Codec max resolution adjusted to: " + i5 + "x" + i3);
            }
        }
        return new C6857a(i5, i3, i4);
    }

    /* renamed from: a */
    private static Point m47490a(C6262a aVar, Format format) throws MediaCodecUtil.DecoderQueryException {
        int[] iArr;
        boolean z = format.f17205n > format.f17204m;
        int i = z ? format.f17205n : format.f17204m;
        int i2 = z ? format.f17204m : format.f17205n;
        float f = i2 / i;
        for (int i3 : f22704x) {
            int i4 = (int) (i3 * f);
            if (i3 <= i || i4 <= i2) {
                break;
            }
            if (C6812ad.f22479a >= 21) {
                int i5 = z ? i4 : i3;
                if (!z) {
                    i3 = i4;
                }
                Point a = aVar.m49970a(i5, i3);
                if (aVar.m49969a(a.x, a.y, format.f17206o)) {
                    return a;
                }
            } else {
                int a2 = C6812ad.m47798a(i3, 16) * 16;
                int a3 = C6812ad.m47798a(i4, 16) * 16;
                if (a2 * a3 <= MediaCodecUtil.m49982b()) {
                    int i6 = z ? a3 : a2;
                    if (z) {
                        a3 = a2;
                    }
                    return new Point(i6, a3);
                }
            }
        }
        return null;
    }

    /* renamed from: b */
    private static int m47475b(C6262a aVar, Format format) {
        if (format.f17200i == -1) {
            return m47488a(aVar, format.f17199h, format.f17204m, format.f17205n);
        }
        int size = format.f17201j.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += format.f17201j.get(i2).length;
        }
        return format.f17200i + i;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: a */
    private static int m47488a(C6262a aVar, String str, int i, int i2) {
        char c;
        int i3;
        if (i == -1 || i2 == -1) {
            return -1;
        }
        int i4 = 4;
        switch (str.hashCode()) {
            case -1664118616:
                if (str.equals("video/3gpp")) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case -1662541442:
                if (str.equals(C6828n.f22580i)) {
                    c = 4;
                    break;
                }
                c = 65535;
                break;
            case 1187890754:
                if (str.equals(C6828n.f22583l)) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case 1331836730:
                if (str.equals("video/avc")) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case 1599127256:
                if (str.equals(C6828n.f22581j)) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            case 1599127257:
                if (str.equals(C6828n.f22582k)) {
                    c = 5;
                    break;
                }
                c = 65535;
                break;
            default:
                c = 65535;
                break;
        }
        if (!(c == 0 || c == 1)) {
            if (c != 2) {
                if (c != 3) {
                    if (c != 4 && c != 5) {
                        return -1;
                    }
                    i3 = i * i2;
                    return (i3 * 3) / (i4 * 2);
                }
            } else if ("BRAVIA 4K 2015".equals(C6812ad.f22482d) || ("Amazon".equals(C6812ad.f22481c) && ("KFSOWI".equals(C6812ad.f22482d) || ("AFTS".equals(C6812ad.f22482d) && aVar.f19544h)))) {
                return -1;
            } else {
                i3 = C6812ad.m47798a(i, 16) * C6812ad.m47798a(i2, 16) * 16 * 16;
                i4 = 2;
                return (i3 * 3) / (i4 * 2);
            }
        }
        i3 = i * i2;
        i4 = 2;
        return (i3 * 3) / (i4 * 2);
    }

    /* renamed from: a */
    private static boolean m47483a(boolean z, Format format, Format format2) {
        return format.f17199h.equals(format2.f17199h) && format.f17207p == format2.f17207p && (z || (format.f17204m == format2.f17204m && format.f17205n == format2.f17205n)) && C6812ad.m47778a(format.f17211t, format2.f17211t);
    }

    /* renamed from: J */
    private static boolean m47504J() {
        return C6812ad.f22479a <= 22 && "foster".equals(C6812ad.f22480b) && "NVIDIA".equals(C6812ad.f22481c);
    }

    /* JADX WARN: Removed duplicated region for block: B:384:0x05c8 A[ADDED_TO_REGION] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected boolean m47486a(java.lang.String r7) {
        /*
            Method dump skipped, instructions count: 2210
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.video.C6855c.m47486a(java.lang.String):boolean");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: com.google.android.exoplayer2.video.c$a */
    /* loaded from: classes4.dex */
    public static final class C6857a {

        /* renamed from: a */
        public final int f22744a;

        /* renamed from: b */
        public final int f22745b;

        /* renamed from: c */
        public final int f22746c;

        public C6857a(int i, int i2, int i3) {
            this.f22744a = i;
            this.f22745b = i2;
            this.f22746c = i3;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @TargetApi(23)
    /* renamed from: com.google.android.exoplayer2.video.c$b */
    /* loaded from: classes4.dex */
    public final class C6858b implements MediaCodec.OnFrameRenderedListener {
        private C6858b(MediaCodec mediaCodec) {
            mediaCodec.setOnFrameRenderedListener(this, new Handler());
        }

        @Override // android.media.MediaCodec.OnFrameRenderedListener
        public void onFrameRendered(@AbstractC0208af MediaCodec mediaCodec, long j, long j2) {
            if (this == C6855c.this.f22743r) {
                C6855c.this.m47465u();
            }
        }
    }
}
