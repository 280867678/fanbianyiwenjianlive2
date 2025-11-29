package com.google.android.exoplayer2.mediacodec;

import android.annotation.TargetApi;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Looper;
import android.os.SystemClock;
import android.support.annotation.AbstractC0209ag;
import android.util.Log;
import com.google.android.exoplayer2.AbstractC5943a;
import com.google.android.exoplayer2.C6011c;
import com.google.android.exoplayer2.C6300n;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.drm.AbstractC6065d;
import com.google.android.exoplayer2.drm.C6077h;
import com.google.android.exoplayer2.drm.DrmSession;
import com.google.android.exoplayer2.mediacodec.MediaCodecUtil;
import com.google.android.exoplayer2.p194c.C6032d;
import com.google.android.exoplayer2.p194c.C6033e;
import com.google.android.exoplayer2.util.C6808a;
import com.google.android.exoplayer2.util.C6810ab;
import com.google.android.exoplayer2.util.C6812ad;
import com.google.android.exoplayer2.util.C6830o;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

@TargetApi(16)
/* loaded from: classes4.dex */
public abstract class MediaCodecRenderer extends AbstractC5943a {

    /* renamed from: A */
    private static final int f19461A = 1;

    /* renamed from: B */
    private static final int f19462B = 2;

    /* renamed from: C */
    private static final byte[] f19463C = C6812ad.m47728i("0000016742C00BDA259000000168CE0F13200000016588840DCE7118A0002FBF1C31C3275D78");

    /* renamed from: D */
    private static final int f19464D = 32;

    /* renamed from: n */
    protected static final int f19465n = 0;

    /* renamed from: o */
    protected static final int f19466o = 1;

    /* renamed from: p */
    protected static final int f19467p = 3;

    /* renamed from: r */
    private static final String f19468r = "MediaCodecRenderer";

    /* renamed from: s */
    private static final long f19469s = 1000;

    /* renamed from: t */
    private static final int f19470t = 0;

    /* renamed from: u */
    private static final int f19471u = 1;

    /* renamed from: v */
    private static final int f19472v = 2;

    /* renamed from: w */
    private static final int f19473w = 0;

    /* renamed from: x */
    private static final int f19474x = 1;

    /* renamed from: y */
    private static final int f19475y = 2;

    /* renamed from: z */
    private static final int f19476z = 0;

    /* renamed from: E */
    private final AbstractC6263b f19477E;
    @AbstractC0209ag

    /* renamed from: F */
    private final AbstractC6065d<C6077h> f19478F;

    /* renamed from: G */
    private final boolean f19479G;

    /* renamed from: H */
    private final C6033e f19480H;

    /* renamed from: I */
    private final C6033e f19481I;

    /* renamed from: J */
    private final C6300n f19482J;

    /* renamed from: K */
    private final List<Long> f19483K;

    /* renamed from: L */
    private final MediaCodec.BufferInfo f19484L;

    /* renamed from: M */
    private Format f19485M;

    /* renamed from: N */
    private DrmSession<C6077h> f19486N;

    /* renamed from: O */
    private DrmSession<C6077h> f19487O;

    /* renamed from: P */
    private MediaCodec f19488P;

    /* renamed from: Q */
    private C6262a f19489Q;

    /* renamed from: R */
    private int f19490R;

    /* renamed from: S */
    private boolean f19491S;

    /* renamed from: T */
    private boolean f19492T;

    /* renamed from: U */
    private boolean f19493U;

    /* renamed from: V */
    private boolean f19494V;

    /* renamed from: W */
    private boolean f19495W;

    /* renamed from: X */
    private boolean f19496X;

    /* renamed from: Y */
    private boolean f19497Y;

    /* renamed from: Z */
    private boolean f19498Z;

    /* renamed from: aa */
    private ByteBuffer[] f19499aa;

    /* renamed from: ab */
    private ByteBuffer[] f19500ab;

    /* renamed from: ac */
    private long f19501ac;

    /* renamed from: ad */
    private int f19502ad;

    /* renamed from: ae */
    private int f19503ae;

    /* renamed from: af */
    private ByteBuffer f19504af;

    /* renamed from: ag */
    private boolean f19505ag;

    /* renamed from: ah */
    private boolean f19506ah;

    /* renamed from: ai */
    private int f19507ai;

    /* renamed from: aj */
    private int f19508aj;

    /* renamed from: ak */
    private boolean f19509ak;

    /* renamed from: al */
    private boolean f19510al;

    /* renamed from: am */
    private boolean f19511am;

    /* renamed from: an */
    private boolean f19512an;

    /* renamed from: ao */
    private boolean f19513ao;

    /* renamed from: ap */
    private boolean f19514ap;

    /* renamed from: q */
    protected C6032d f19515q;

    /* renamed from: B */
    protected long m50022B() {
        return 0L;
    }

    /* renamed from: a */
    protected int mo47497a(MediaCodec mediaCodec, C6262a aVar, Format format, Format format2) {
        return 0;
    }

    /* renamed from: a */
    protected abstract int mo47487a(AbstractC6263b bVar, AbstractC6065d<C6077h> dVar, Format format) throws MediaCodecUtil.DecoderQueryException;

    /* renamed from: a */
    protected void mo47499a(MediaCodec mediaCodec, MediaFormat mediaFormat) throws ExoPlaybackException {
    }

    /* renamed from: a */
    protected void mo47493a(C6033e eVar) {
    }

    /* renamed from: a */
    protected abstract void mo47491a(C6262a aVar, MediaCodec mediaCodec, Format format, MediaCrypto mediaCrypto) throws MediaCodecUtil.DecoderQueryException;

    /* renamed from: a */
    protected void mo47485a(String str, long j, long j2) {
    }

    /* renamed from: a */
    protected abstract boolean mo47503a(long j, long j2, MediaCodec mediaCodec, ByteBuffer byteBuffer, int i, int i2, long j3, boolean z) throws ExoPlaybackException;

    /* renamed from: a */
    protected boolean mo47492a(C6262a aVar) {
        return true;
    }

    /* renamed from: c */
    protected void mo47474c(long j) {
    }

    @Override // com.google.android.exoplayer2.AbstractC5943a, com.google.android.exoplayer2.AbstractC5951aa
    /* renamed from: m */
    public final int mo48754m() {
        return 8;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.AbstractC5943a
    /* renamed from: s_ */
    public void mo47467s_() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.AbstractC5943a
    /* renamed from: t_ */
    public void mo47466t_() {
    }

    /* renamed from: v */
    protected void mo49996v() throws ExoPlaybackException {
    }

    /* loaded from: classes4.dex */
    public static class DecoderInitializationException extends Exception {

        /* renamed from: a */
        private static final int f19516a = -50000;

        /* renamed from: b */
        private static final int f19517b = -49999;

        /* renamed from: c */
        private static final int f19518c = -49998;
        public final String decoderName;
        public final String diagnosticInfo;
        public final String mimeType;
        public final boolean secureDecoderRequired;

        public DecoderInitializationException(Format format, Throwable th, boolean z, int i) {
            super("Decoder init failed: [" + i + "], " + format, th);
            this.mimeType = format.f17199h;
            this.secureDecoderRequired = z;
            this.decoderName = null;
            this.diagnosticInfo = m49992a(i);
        }

        public DecoderInitializationException(Format format, Throwable th, boolean z, String str) {
            super("Decoder init failed: " + str + ", " + format, th);
            this.mimeType = format.f17199h;
            this.secureDecoderRequired = z;
            this.decoderName = str;
            this.diagnosticInfo = C6812ad.f22479a >= 21 ? m49991a(th) : null;
        }

        @TargetApi(21)
        /* renamed from: a */
        private static String m49991a(Throwable th) {
            if (th instanceof MediaCodec.CodecException) {
                return ((MediaCodec.CodecException) th).getDiagnosticInfo();
            }
            return null;
        }

        /* renamed from: a */
        private static String m49992a(int i) {
            String str = i < 0 ? "neg_" : "";
            return "com.google.android.exoplayer.MediaCodecTrackRenderer_" + str + Math.abs(i);
        }
    }

    public MediaCodecRenderer(int i, AbstractC6263b bVar, @AbstractC0209ag AbstractC6065d<C6077h> dVar, boolean z) {
        super(i);
        C6808a.m47822b(C6812ad.f22479a >= 16);
        this.f19477E = (AbstractC6263b) C6808a.m47828a(bVar);
        this.f19478F = dVar;
        this.f19479G = z;
        this.f19480H = new C6033e(0);
        this.f19481I = C6033e.m50765e();
        this.f19482J = new C6300n();
        this.f19483K = new ArrayList();
        this.f19484L = new MediaCodec.BufferInfo();
        this.f19507ai = 0;
        this.f19508aj = 0;
    }

    @Override // com.google.android.exoplayer2.AbstractC5951aa
    /* renamed from: a */
    public final int mo48449a(Format format) throws ExoPlaybackException {
        try {
            return mo47487a(this.f19477E, this.f19478F, format);
        } catch (MediaCodecUtil.DecoderQueryException e) {
            throw ExoPlaybackException.createForRenderer(e, m51109s());
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public C6262a mo50010a(AbstractC6263b bVar, Format format, boolean z) throws MediaCodecUtil.DecoderQueryException {
        return bVar.mo49950a(format.f17199h, z);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: w */
    public final void m49995w() throws ExoPlaybackException {
        Format format;
        MediaCrypto mediaCrypto;
        boolean z;
        if (this.f19488P == null && (format = this.f19485M) != null) {
            this.f19486N = this.f19487O;
            String str = format.f17199h;
            DrmSession<C6077h> drmSession = this.f19486N;
            if (drmSession != null) {
                C6077h g = drmSession.mo50673g();
                if (g != null) {
                    mediaCrypto = g.m50662a();
                    z = g.mo50661a(str);
                } else if (this.f19486N.mo50674f() != null) {
                    mediaCrypto = null;
                    z = false;
                } else {
                    return;
                }
                if (m50013K()) {
                    int e = this.f19486N.mo50675e();
                    if (e == 1) {
                        throw ExoPlaybackException.createForRenderer(this.f19486N.mo50674f(), m51109s());
                    } else if (e != 4) {
                        return;
                    }
                }
            } else {
                mediaCrypto = null;
                z = false;
            }
            if (this.f19489Q == null) {
                try {
                    this.f19489Q = mo50010a(this.f19477E, this.f19485M, z);
                    if (this.f19489Q == null && z) {
                        this.f19489Q = mo50010a(this.f19477E, this.f19485M, false);
                        if (this.f19489Q != null) {
                            Log.w(f19468r, "Drm session requires secure decoder for " + str + ", but no secure decoder available. Trying to proceed with " + this.f19489Q.f19539c + ".");
                        }
                    }
                } catch (MediaCodecUtil.DecoderQueryException e2) {
                    m50011a(new DecoderInitializationException(this.f19485M, e2, z, -49998));
                }
                if (this.f19489Q == null) {
                    m50011a(new DecoderInitializationException(this.f19485M, (Throwable) null, z, -49999));
                }
            }
            if (mo47492a(this.f19489Q)) {
                String str2 = this.f19489Q.f19539c;
                this.f19490R = m50004b(str2);
                this.f19491S = m50008a(str2, this.f19485M);
                this.f19492T = m50009a(str2);
                this.f19493U = m50005b(this.f19489Q);
                this.f19494V = m50000c(str2);
                this.f19495W = m49998d(str2);
                this.f19496X = m50003b(str2, this.f19485M);
                try {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    C6810ab.m47809a("createCodec:" + str2);
                    this.f19488P = MediaCodec.createByCodecName(str2);
                    C6810ab.m47810a();
                    C6810ab.m47809a("configureCodec");
                    mo47491a(this.f19489Q, this.f19488P, this.f19485M, mediaCrypto);
                    C6810ab.m47810a();
                    C6810ab.m47809a("startCodec");
                    this.f19488P.start();
                    C6810ab.m47810a();
                    long elapsedRealtime2 = SystemClock.elapsedRealtime();
                    mo47485a(str2, elapsedRealtime2, elapsedRealtime2 - elapsedRealtime);
                    m50021C();
                } catch (Exception e3) {
                    m50011a(new DecoderInitializationException(this.f19485M, e3, z, str2));
                }
                this.f19501ac = mo47341u_() == 2 ? SystemClock.elapsedRealtime() + 1000 : C6011c.f17743b;
                m50018F();
                m50017G();
                this.f19514ap = true;
                this.f19515q.f17812a++;
            }
        }
    }

    /* renamed from: a */
    private void m50011a(DecoderInitializationException decoderInitializationException) throws ExoPlaybackException {
        throw ExoPlaybackException.createForRenderer(decoderInitializationException, m51109s());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: x */
    public final MediaCodec m49994x() {
        return this.f19488P;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: y */
    public final C6262a m49993y() {
        return this.f19489Q;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.AbstractC5943a
    /* renamed from: a */
    public void mo47484a(boolean z) throws ExoPlaybackException {
        this.f19515q = new C6032d();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.AbstractC5943a
    /* renamed from: a */
    public void mo47502a(long j, boolean z) throws ExoPlaybackException {
        this.f19511am = false;
        this.f19512an = false;
        if (this.f19488P != null) {
            mo47512A();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.AbstractC5943a
    /* renamed from: p */
    public void mo47468p() {
        this.f19485M = null;
        try {
            mo47464z();
            try {
                if (this.f19486N != null) {
                    this.f19478F.mo50676a(this.f19486N);
                }
                try {
                    if (!(this.f19487O == null || this.f19487O == this.f19486N)) {
                        this.f19478F.mo50676a(this.f19487O);
                    }
                } finally {
                }
            } catch (Throwable th) {
                try {
                    if (!(this.f19487O == null || this.f19487O == this.f19486N)) {
                        this.f19478F.mo50676a(this.f19487O);
                    }
                    throw th;
                } finally {
                }
            }
        } catch (Throwable th2) {
            try {
                if (this.f19486N != null) {
                    this.f19478F.mo50676a(this.f19486N);
                }
                try {
                    if (!(this.f19487O == null || this.f19487O == this.f19486N)) {
                        this.f19478F.mo50676a(this.f19487O);
                    }
                    throw th2;
                } finally {
                }
            } catch (Throwable th3) {
                try {
                    if (!(this.f19487O == null || this.f19487O == this.f19486N)) {
                        this.f19478F.mo50676a(this.f19487O);
                    }
                    throw th3;
                } finally {
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: z */
    public void mo47464z() {
        this.f19501ac = C6011c.f17743b;
        m50018F();
        m50017G();
        this.f19513ao = false;
        this.f19505ag = false;
        this.f19483K.clear();
        m50020D();
        this.f19489Q = null;
        this.f19506ah = false;
        this.f19509ak = false;
        this.f19491S = false;
        this.f19492T = false;
        this.f19490R = 0;
        this.f19493U = false;
        this.f19494V = false;
        this.f19496X = false;
        this.f19497Y = false;
        this.f19498Z = false;
        this.f19510al = false;
        this.f19507ai = 0;
        this.f19508aj = 0;
        if (this.f19488P != null) {
            this.f19515q.f17813b++;
            try {
                this.f19488P.stop();
                try {
                    this.f19488P.release();
                    this.f19488P = null;
                    DrmSession<C6077h> drmSession = this.f19486N;
                    if (drmSession != null && this.f19487O != drmSession) {
                        try {
                            this.f19478F.mo50676a(drmSession);
                        } finally {
                        }
                    }
                } catch (Throwable th) {
                    this.f19488P = null;
                    DrmSession<C6077h> drmSession2 = this.f19486N;
                    if (!(drmSession2 == null || this.f19487O == drmSession2)) {
                        try {
                            this.f19478F.mo50676a(drmSession2);
                        } finally {
                        }
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                try {
                    this.f19488P.release();
                    this.f19488P = null;
                    DrmSession<C6077h> drmSession3 = this.f19486N;
                    if (!(drmSession3 == null || this.f19487O == drmSession3)) {
                        try {
                            this.f19478F.mo50676a(drmSession3);
                        } finally {
                        }
                    }
                    throw th2;
                } catch (Throwable th3) {
                    this.f19488P = null;
                    DrmSession<C6077h> drmSession4 = this.f19486N;
                    if (!(drmSession4 == null || this.f19487O == drmSession4)) {
                        try {
                            this.f19478F.mo50676a(drmSession4);
                        } finally {
                        }
                    }
                    throw th3;
                }
            }
        }
    }

    @Override // com.google.android.exoplayer2.AbstractC6884z
    /* renamed from: a */
    public void mo47355a(long j, long j2) throws ExoPlaybackException {
        if (this.f19512an) {
            mo49996v();
            return;
        }
        if (this.f19485M == null) {
            this.f19481I.mo48456a();
            int a = m51113a(this.f19482J, this.f19481I, true);
            if (a == -5) {
                mo47477b(this.f19482J.f19675a);
            } else if (a == -4) {
                C6808a.m47822b(this.f19481I.m50779c());
                this.f19511am = true;
                m50014J();
                return;
            } else {
                return;
            }
        }
        m49995w();
        if (this.f19488P != null) {
            C6810ab.m47809a("drainAndFeed");
            do {
            } while (m50006b(j, j2));
            do {
            } while (m49997u());
            C6810ab.m47810a();
        } else {
            this.f19515q.f17815d += m51112b(j);
            this.f19481I.mo48456a();
            int a2 = m51113a(this.f19482J, this.f19481I, false);
            if (a2 == -5) {
                mo47477b(this.f19482J.f19675a);
            } else if (a2 == -4) {
                C6808a.m47822b(this.f19481I.m50779c());
                this.f19511am = true;
                m50014J();
            }
        }
        this.f19515q.m50767a();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: A */
    public void mo47512A() throws ExoPlaybackException {
        this.f19501ac = C6011c.f17743b;
        m50018F();
        m50017G();
        this.f19514ap = true;
        this.f19513ao = false;
        this.f19505ag = false;
        this.f19483K.clear();
        this.f19497Y = false;
        this.f19498Z = false;
        if (this.f19492T || (this.f19494V && this.f19510al)) {
            mo47464z();
            m49995w();
        } else if (this.f19508aj != 0) {
            mo47464z();
            m49995w();
        } else {
            this.f19488P.flush();
            this.f19509ak = false;
        }
        if (this.f19506ah && this.f19485M != null) {
            this.f19507ai = 1;
        }
    }

    /* renamed from: u */
    private boolean m49997u() throws ExoPlaybackException {
        int i;
        int i2;
        MediaCodec mediaCodec = this.f19488P;
        if (mediaCodec == null || this.f19508aj == 2 || this.f19511am) {
            return false;
        }
        if (this.f19502ad < 0) {
            this.f19502ad = mediaCodec.dequeueInputBuffer(0L);
            int i3 = this.f19502ad;
            if (i3 < 0) {
                return false;
            }
            this.f19480H.f17825e = m50007b(i3);
            this.f19480H.mo48456a();
        }
        if (this.f19508aj == 1) {
            if (!this.f19493U) {
                this.f19510al = true;
                this.f19488P.queueInputBuffer(this.f19502ad, 0, 0, 0L, 4);
                m50018F();
            }
            this.f19508aj = 2;
            return false;
        } else if (this.f19497Y) {
            this.f19497Y = false;
            this.f19480H.f17825e.put(f19463C);
            this.f19488P.queueInputBuffer(this.f19502ad, 0, f19463C.length, 0L, 0);
            m50018F();
            this.f19509ak = true;
            return true;
        } else {
            if (this.f19513ao) {
                i2 = -4;
                i = 0;
            } else {
                if (this.f19507ai == 1) {
                    for (int i4 = 0; i4 < this.f19485M.f17201j.size(); i4++) {
                        this.f19480H.f17825e.put(this.f19485M.f17201j.get(i4));
                    }
                    this.f19507ai = 2;
                }
                i = this.f19480H.f17825e.position();
                i2 = m51113a(this.f19482J, this.f19480H, false);
            }
            if (i2 == -3) {
                return false;
            }
            if (i2 == -5) {
                if (this.f19507ai == 2) {
                    this.f19480H.mo48456a();
                    this.f19507ai = 1;
                }
                mo47477b(this.f19482J.f19675a);
                return true;
            } else if (this.f19480H.m50779c()) {
                if (this.f19507ai == 2) {
                    this.f19480H.mo48456a();
                    this.f19507ai = 1;
                }
                this.f19511am = true;
                if (!this.f19509ak) {
                    m50014J();
                    return false;
                }
                try {
                    if (!this.f19493U) {
                        this.f19510al = true;
                        this.f19488P.queueInputBuffer(this.f19502ad, 0, 0, 0L, 4);
                        m50018F();
                    }
                    return false;
                } catch (MediaCodec.CryptoException e) {
                    throw ExoPlaybackException.createForRenderer(e, m51109s());
                }
            } else if (!this.f19514ap || this.f19480H.m50777d()) {
                this.f19514ap = false;
                boolean g = this.f19480H.m50761g();
                this.f19513ao = m50002b(g);
                if (this.f19513ao) {
                    return false;
                }
                if (this.f19491S && !g) {
                    C6830o.m47640a(this.f19480H.f17825e);
                    if (this.f19480H.f17825e.position() == 0) {
                        return true;
                    }
                    this.f19491S = false;
                }
                try {
                    long j = this.f19480H.f17826f;
                    if (this.f19480H.m50774x_()) {
                        this.f19483K.add(Long.valueOf(j));
                    }
                    this.f19480H.m50760h();
                    mo47493a(this.f19480H);
                    if (g) {
                        this.f19488P.queueSecureInputBuffer(this.f19502ad, 0, m50012a(this.f19480H, i), j, 0);
                    } else {
                        this.f19488P.queueInputBuffer(this.f19502ad, 0, this.f19480H.f17825e.limit(), j, 0);
                    }
                    m50018F();
                    this.f19509ak = true;
                    this.f19507ai = 0;
                    this.f19515q.f17814c++;
                    return true;
                } catch (MediaCodec.CryptoException e2) {
                    throw ExoPlaybackException.createForRenderer(e2, m51109s());
                }
            } else {
                this.f19480H.mo48456a();
                if (this.f19507ai == 2) {
                    this.f19507ai = 1;
                }
                return true;
            }
        }
    }

    /* renamed from: C */
    private void m50021C() {
        if (C6812ad.f22479a < 21) {
            this.f19499aa = this.f19488P.getInputBuffers();
            this.f19500ab = this.f19488P.getOutputBuffers();
        }
    }

    /* renamed from: D */
    private void m50020D() {
        if (C6812ad.f22479a < 21) {
            this.f19499aa = null;
            this.f19500ab = null;
        }
    }

    /* renamed from: b */
    private ByteBuffer m50007b(int i) {
        if (C6812ad.f22479a >= 21) {
            return this.f19488P.getInputBuffer(i);
        }
        return this.f19499aa[i];
    }

    /* renamed from: c */
    private ByteBuffer m50001c(int i) {
        if (C6812ad.f22479a >= 21) {
            return this.f19488P.getOutputBuffer(i);
        }
        return this.f19500ab[i];
    }

    /* renamed from: E */
    private boolean m50019E() {
        return this.f19503ae >= 0;
    }

    /* renamed from: F */
    private void m50018F() {
        this.f19502ad = -1;
        this.f19480H.f17825e = null;
    }

    /* renamed from: G */
    private void m50017G() {
        this.f19503ae = -1;
        this.f19504af = null;
    }

    /* renamed from: a */
    private static MediaCodec.CryptoInfo m50012a(C6033e eVar, int i) {
        MediaCodec.CryptoInfo a = eVar.f17824d.m50773a();
        if (i == 0) {
            return a;
        }
        if (a.numBytesOfClearData == null) {
            a.numBytesOfClearData = new int[1];
        }
        int[] iArr = a.numBytesOfClearData;
        iArr[0] = iArr[0] + i;
        return a;
    }

    /* renamed from: b */
    private boolean m50002b(boolean z) throws ExoPlaybackException {
        if (this.f19486N == null || (!z && this.f19479G)) {
            return false;
        }
        int e = this.f19486N.mo50675e();
        if (e != 1) {
            return e != 4;
        }
        throw ExoPlaybackException.createForRenderer(this.f19486N.mo50674f(), m51109s());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public void mo47477b(Format format) throws ExoPlaybackException {
        MediaCodec mediaCodec;
        int a;
        Format format2 = this.f19485M;
        this.f19485M = format;
        if (!C6812ad.m47778a(this.f19485M.f17202k, format2 == null ? null : format2.f17202k)) {
            if (this.f19485M.f17202k != null) {
                AbstractC6065d<C6077h> dVar = this.f19478F;
                if (dVar != null) {
                    this.f19487O = dVar.mo50678a(Looper.myLooper(), this.f19485M.f17202k);
                    DrmSession<C6077h> drmSession = this.f19487O;
                    if (drmSession == this.f19486N) {
                        this.f19478F.mo50676a(drmSession);
                    }
                } else {
                    throw ExoPlaybackException.createForRenderer(new IllegalStateException("Media requires a DrmSessionManager"), m51109s());
                }
            } else {
                this.f19487O = null;
            }
        }
        boolean z = false;
        if (!(this.f19487O != this.f19486N || (mediaCodec = this.f19488P) == null || (a = mo47497a(mediaCodec, this.f19489Q, format2, this.f19485M)) == 0)) {
            if (a != 1) {
                if (a == 3) {
                    this.f19506ah = true;
                    this.f19507ai = 1;
                    int i = this.f19490R;
                    if (i == 2 || (i == 1 && this.f19485M.f17204m == format2.f17204m && this.f19485M.f17205n == format2.f17205n)) {
                        z = true;
                    }
                    this.f19497Y = z;
                } else {
                    throw new IllegalStateException();
                }
            }
            z = true;
        }
        if (z) {
            return;
        }
        if (this.f19509ak) {
            this.f19508aj = 1;
            return;
        }
        mo47464z();
        m49995w();
    }

    /* renamed from: o */
    public boolean mo47342o() {
        return this.f19512an;
    }

    /* renamed from: n */
    public boolean mo47343n() {
        return this.f19485M != null && !this.f19513ao && (m51108t() || m50019E() || (this.f19501ac != C6011c.f17743b && SystemClock.elapsedRealtime() < this.f19501ac));
    }

    /* renamed from: b */
    private boolean m50006b(long j, long j2) throws ExoPlaybackException {
        boolean z;
        int i;
        if (!m50019E()) {
            if (!this.f19495W || !this.f19510al) {
                i = this.f19488P.dequeueOutputBuffer(this.f19484L, m50022B());
            } else {
                try {
                    i = this.f19488P.dequeueOutputBuffer(this.f19484L, m50022B());
                } catch (IllegalStateException unused) {
                    m50014J();
                    if (this.f19512an) {
                        mo47464z();
                    }
                    return false;
                }
            }
            if (i >= 0) {
                if (this.f19498Z) {
                    this.f19498Z = false;
                    this.f19488P.releaseOutputBuffer(i, false);
                    return true;
                } else if (this.f19484L.size != 0 || (this.f19484L.flags & 4) == 0) {
                    this.f19503ae = i;
                    this.f19504af = m50001c(i);
                    ByteBuffer byteBuffer = this.f19504af;
                    if (byteBuffer != null) {
                        byteBuffer.position(this.f19484L.offset);
                        this.f19504af.limit(this.f19484L.offset + this.f19484L.size);
                    }
                    this.f19505ag = m49999d(this.f19484L.presentationTimeUs);
                } else {
                    m50014J();
                    return false;
                }
            } else if (i == -2) {
                m50016H();
                return true;
            } else if (i == -3) {
                m50015I();
                return true;
            } else {
                if (this.f19493U && (this.f19511am || this.f19508aj == 2)) {
                    m50014J();
                }
                return false;
            }
        }
        if (!this.f19495W || !this.f19510al) {
            z = mo47503a(j, j2, this.f19488P, this.f19504af, this.f19503ae, this.f19484L.flags, this.f19484L.presentationTimeUs, this.f19505ag);
        } else {
            try {
                z = mo47503a(j, j2, this.f19488P, this.f19504af, this.f19503ae, this.f19484L.flags, this.f19484L.presentationTimeUs, this.f19505ag);
            } catch (IllegalStateException unused2) {
                m50014J();
                if (this.f19512an) {
                    mo47464z();
                }
                return false;
            }
        }
        if (z) {
            mo47474c(this.f19484L.presentationTimeUs);
            boolean z2 = (this.f19484L.flags & 4) != 0;
            m50017G();
            if (!z2) {
                return true;
            }
            m50014J();
        }
        return false;
    }

    /* renamed from: H */
    private void m50016H() throws ExoPlaybackException {
        MediaFormat outputFormat = this.f19488P.getOutputFormat();
        if (this.f19490R != 0 && outputFormat.getInteger("width") == 32 && outputFormat.getInteger("height") == 32) {
            this.f19498Z = true;
            return;
        }
        if (this.f19496X) {
            outputFormat.setInteger("channel-count", 1);
        }
        mo47499a(this.f19488P, outputFormat);
    }

    /* renamed from: I */
    private void m50015I() {
        if (C6812ad.f22479a < 21) {
            this.f19500ab = this.f19488P.getOutputBuffers();
        }
    }

    /* renamed from: J */
    private void m50014J() throws ExoPlaybackException {
        if (this.f19508aj == 2) {
            mo47464z();
            m49995w();
            return;
        }
        this.f19512an = true;
        mo49996v();
    }

    /* renamed from: d */
    private boolean m49999d(long j) {
        int size = this.f19483K.size();
        for (int i = 0; i < size; i++) {
            if (this.f19483K.get(i).longValue() == j) {
                this.f19483K.remove(i);
                return true;
            }
        }
        return false;
    }

    /* renamed from: K */
    private boolean m50013K() {
        return "Amazon".equals(C6812ad.f22481c) && ("AFTM".equals(C6812ad.f22482d) || "AFTB".equals(C6812ad.f22482d));
    }

    /* renamed from: a */
    private static boolean m50009a(String str) {
        return C6812ad.f22479a < 18 || (C6812ad.f22479a == 18 && ("OMX.SEC.avc.dec".equals(str) || "OMX.SEC.avc.dec.secure".equals(str))) || (C6812ad.f22479a == 19 && C6812ad.f22482d.startsWith("SM-G800") && ("OMX.Exynos.avc.dec".equals(str) || "OMX.Exynos.avc.dec.secure".equals(str)));
    }

    /* renamed from: b */
    private int m50004b(String str) {
        if (C6812ad.f22479a <= 25 && "OMX.Exynos.avc.dec.secure".equals(str) && (C6812ad.f22482d.startsWith("SM-T585") || C6812ad.f22482d.startsWith("SM-A510") || C6812ad.f22482d.startsWith("SM-A520") || C6812ad.f22482d.startsWith("SM-J700"))) {
            return 2;
        }
        if (C6812ad.f22479a >= 24) {
            return 0;
        }
        if ("OMX.Nvidia.h264.decode".equals(str) || "OMX.Nvidia.h264.decode.secure".equals(str)) {
            return ("flounder".equals(C6812ad.f22480b) || "flounder_lte".equals(C6812ad.f22480b) || "grouper".equals(C6812ad.f22480b) || "tilapia".equals(C6812ad.f22480b)) ? 1 : 0;
        }
        return 0;
    }

    /* renamed from: a */
    private static boolean m50008a(String str, Format format) {
        return C6812ad.f22479a < 21 && format.f17201j.isEmpty() && "OMX.MTK.VIDEO.DECODER.AVC".equals(str);
    }

    /* renamed from: b */
    private static boolean m50005b(C6262a aVar) {
        String str = aVar.f19539c;
        return (C6812ad.f22479a <= 17 && ("OMX.rk.video_decoder.avc".equals(str) || "OMX.allwinner.video.decoder.avc".equals(str))) || ("Amazon".equals(C6812ad.f22481c) && "AFTS".equals(C6812ad.f22482d) && aVar.f19544h);
    }

    /* renamed from: c */
    private static boolean m50000c(String str) {
        return (C6812ad.f22479a <= 23 && "OMX.google.vorbis.decoder".equals(str)) || (C6812ad.f22479a <= 19 && "hb2000".equals(C6812ad.f22480b) && ("OMX.amlogic.avc.decoder.awesome".equals(str) || "OMX.amlogic.avc.decoder.awesome.secure".equals(str)));
    }

    /* renamed from: d */
    private static boolean m49998d(String str) {
        return C6812ad.f22479a == 21 && "OMX.google.aac.decoder".equals(str);
    }

    /* renamed from: b */
    private static boolean m50003b(String str, Format format) {
        return C6812ad.f22479a <= 18 && format.f17212u == 1 && "OMX.MTK.AUDIO.DECODER.MP3".equals(str);
    }
}
