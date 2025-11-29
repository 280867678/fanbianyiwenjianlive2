package com.google.android.exoplayer2.mediacodec;

import android.annotation.TargetApi;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaCryptoException;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.SystemClock;
import androidx.annotation.CallSuper;
import androidx.annotation.CheckResult;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.BaseRenderer;
import com.google.android.exoplayer2.C2980C;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.FormatHolder;
import com.google.android.exoplayer2.decoder.DecoderCounters;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.decoder.DecoderReuseEvaluation;
import com.google.android.exoplayer2.drm.DrmSession;
import com.google.android.exoplayer2.drm.ExoMediaCrypto;
import com.google.android.exoplayer2.drm.FrameworkMediaCrypto;
import com.google.android.exoplayer2.mediacodec.AsynchronousMediaCodecAdapter;
import com.google.android.exoplayer2.mediacodec.MediaCodecAdapter;
import com.google.android.exoplayer2.mediacodec.MediaCodecUtil;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.NalUnitUtil;
import com.google.android.exoplayer2.util.TimedValueQueue;
import com.google.android.exoplayer2.util.TraceUtil;
import com.google.android.exoplayer2.util.Util;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public abstract class MediaCodecRenderer extends BaseRenderer {

    /* renamed from: m */
    public static final byte[] f16105m = {0, 0, 1, 103, 66, -64, 11, -38, 37, -112, 0, 0, 1, 104, -50, 15, 19, 32, 0, 0, 1, 101, -120, -124, 13, -50, 113, 24, -96, 0, 47, -65, 28, 49, -61, 39, 93, 120};

    /* renamed from: Aa */
    public boolean f16107Aa;
    @Nullable

    /* renamed from: B */
    public Format f16108B;

    /* renamed from: Ba */
    public boolean f16109Ba;
    @Nullable

    /* renamed from: C */
    public Format f16110C;

    /* renamed from: Ca */
    public boolean f16111Ca;
    @Nullable

    /* renamed from: D */
    public DrmSession f16112D;

    /* renamed from: Da */
    public boolean f16113Da;
    @Nullable

    /* renamed from: E */
    public DrmSession f16114E;
    @Nullable

    /* renamed from: Ea */
    public ExoPlaybackException f16115Ea;
    @Nullable

    /* renamed from: F */
    public MediaCrypto f16116F;

    /* renamed from: Fa */
    public DecoderCounters f16117Fa;

    /* renamed from: G */
    public boolean f16118G;

    /* renamed from: Ia */
    public int f16123Ia;
    @Nullable

    /* renamed from: K */
    public MediaCodecAdapter f16125K;
    @Nullable

    /* renamed from: L */
    public Format f16126L;
    @Nullable

    /* renamed from: M */
    public MediaFormat f16127M;

    /* renamed from: N */
    public boolean f16128N;
    @Nullable

    /* renamed from: P */
    public ArrayDeque<MediaCodecInfo> f16130P;
    @Nullable

    /* renamed from: Q */
    public DecoderInitializationException f16131Q;
    @Nullable

    /* renamed from: R */
    public MediaCodecInfo f16132R;

    /* renamed from: T */
    public boolean f16134T;

    /* renamed from: U */
    public boolean f16135U;

    /* renamed from: V */
    public boolean f16136V;

    /* renamed from: W */
    public boolean f16137W;

    /* renamed from: X */
    public boolean f16138X;

    /* renamed from: Y */
    public boolean f16139Y;

    /* renamed from: Z */
    public boolean f16140Z;

    /* renamed from: aa */
    public boolean f16141aa;

    /* renamed from: ba */
    public boolean f16142ba;

    /* renamed from: ca */
    public boolean f16143ca;
    @Nullable

    /* renamed from: da */
    public C2Mp3TimestampTracker f16144da;
    @Nullable

    /* renamed from: ha */
    public ByteBuffer f16148ha;

    /* renamed from: ia */
    public boolean f16149ia;

    /* renamed from: ja */
    public boolean f16150ja;

    /* renamed from: ka */
    public boolean f16151ka;

    /* renamed from: la */
    public boolean f16152la;

    /* renamed from: ma */
    public boolean f16153ma;

    /* renamed from: n */
    public final MediaCodecAdapter.Factory f16154n;

    /* renamed from: na */
    public boolean f16155na;

    /* renamed from: o */
    public final MediaCodecSelector f16156o;

    /* renamed from: p */
    public final boolean f16158p;

    /* renamed from: q */
    public final float f16160q;

    /* renamed from: ra */
    public boolean f16163ra;

    /* renamed from: sa */
    public boolean f16165sa;

    /* renamed from: ta */
    public boolean f16167ta;

    /* renamed from: wa */
    public boolean f16173wa;

    /* renamed from: xa */
    public boolean f16175xa;

    /* renamed from: ya */
    public boolean f16177ya;

    /* renamed from: za */
    public boolean f16179za;

    /* renamed from: r */
    public final DecoderInputBuffer f16162r = DecoderInputBuffer.m29578j();

    /* renamed from: s */
    public final DecoderInputBuffer f16164s = new DecoderInputBuffer(0);

    /* renamed from: t */
    public final DecoderInputBuffer f16166t = new DecoderInputBuffer(2);

    /* renamed from: u */
    public final BatchBuffer f16168u = new BatchBuffer();

    /* renamed from: v */
    public final TimedValueQueue<Format> f16170v = new TimedValueQueue<>();

    /* renamed from: w */
    public final ArrayList<Long> f16172w = new ArrayList<>();

    /* renamed from: x */
    public final MediaCodec.BufferInfo f16174x = new MediaCodec.BufferInfo();

    /* renamed from: I */
    public float f16122I = 1.0f;

    /* renamed from: J */
    public float f16124J = 1.0f;

    /* renamed from: H */
    public long f16120H = -9223372036854775807L;

    /* renamed from: y */
    public final long[] f16176y = new long[10];

    /* renamed from: z */
    public final long[] f16178z = new long[10];

    /* renamed from: A */
    public final long[] f16106A = new long[10];

    /* renamed from: Ga */
    public long f16119Ga = -9223372036854775807L;

    /* renamed from: Ha */
    public long f16121Ha = -9223372036854775807L;

    /* renamed from: O */
    public float f16129O = -1.0f;

    /* renamed from: S */
    public int f16133S = 0;

    /* renamed from: oa */
    public int f16157oa = 0;

    /* renamed from: fa */
    public int f16146fa = -1;

    /* renamed from: ga */
    public int f16147ga = -1;

    /* renamed from: ea */
    public long f16145ea = -9223372036854775807L;

    /* renamed from: ua */
    public long f16169ua = -9223372036854775807L;

    /* renamed from: va */
    public long f16171va = -9223372036854775807L;

    /* renamed from: pa */
    public int f16159pa = 0;

    /* renamed from: qa */
    public int f16161qa = 0;

    /* loaded from: classes.dex */
    public static class DecoderInitializationException extends Exception {

        /* renamed from: a */
        public final String f16180a;

        /* renamed from: b */
        public final boolean f16181b;
        @Nullable

        /* renamed from: c */
        public final MediaCodecInfo f16182c;
        @Nullable

        /* renamed from: d */
        public final String f16183d;
        @Nullable

        /* renamed from: e */
        public final DecoderInitializationException f16184e;

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public DecoderInitializationException(com.google.android.exoplayer2.Format r12, @androidx.annotation.Nullable java.lang.Throwable r13, boolean r14, int r15) {
            /*
                r11 = this;
                java.lang.String r0 = java.lang.String.valueOf(r12)
                java.lang.String r1 = java.lang.String.valueOf(r0)
                int r1 = r1.length()
                int r1 = r1 + 36
                java.lang.StringBuilder r2 = new java.lang.StringBuilder
                r2.<init>(r1)
                java.lang.String r1 = "Decoder init failed: ["
                r2.append(r1)
                r2.append(r15)
                java.lang.String r1 = "], "
                r2.append(r1)
                r2.append(r0)
                java.lang.String r4 = r2.toString()
                java.lang.String r6 = r12.f13932l
                java.lang.String r9 = m28570a(r15)
                r8 = 0
                r10 = 0
                r3 = r11
                r5 = r13
                r7 = r14
                r3.<init>(r4, r5, r6, r7, r8, r9, r10)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.mediacodec.MediaCodecRenderer.DecoderInitializationException.<init>(com.google.android.exoplayer2.Format, java.lang.Throwable, boolean, int):void");
        }

        @CheckResult
        /* renamed from: a */
        public final DecoderInitializationException m28569a(DecoderInitializationException decoderInitializationException) {
            return new DecoderInitializationException(getMessage(), getCause(), this.f16180a, this.f16181b, this.f16182c, this.f16183d, decoderInitializationException);
        }

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public DecoderInitializationException(com.google.android.exoplayer2.Format r9, @androidx.annotation.Nullable java.lang.Throwable r10, boolean r11, com.google.android.exoplayer2.mediacodec.MediaCodecInfo r12) {
            /*
                r8 = this;
                java.lang.String r0 = r12.f16094a
                java.lang.String r1 = java.lang.String.valueOf(r9)
                java.lang.String r2 = java.lang.String.valueOf(r0)
                int r2 = r2.length()
                int r2 = r2 + 23
                java.lang.String r3 = java.lang.String.valueOf(r1)
                int r3 = r3.length()
                int r2 = r2 + r3
                java.lang.StringBuilder r3 = new java.lang.StringBuilder
                r3.<init>(r2)
                java.lang.String r2 = "Decoder init failed: "
                r3.append(r2)
                r3.append(r0)
                java.lang.String r0 = ", "
                r3.append(r0)
                r3.append(r1)
                java.lang.String r1 = r3.toString()
                java.lang.String r3 = r9.f13932l
                int r0 = com.google.android.exoplayer2.util.Util.f19577a
                r2 = 21
                if (r0 < r2) goto L3f
                java.lang.String r0 = m28567a(r10)
                goto L40
            L3f:
                r0 = 0
            L40:
                r6 = r0
                r7 = 0
                r0 = r8
                r2 = r10
                r4 = r11
                r5 = r12
                r0.<init>(r1, r2, r3, r4, r5, r6, r7)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.mediacodec.MediaCodecRenderer.DecoderInitializationException.<init>(com.google.android.exoplayer2.Format, java.lang.Throwable, boolean, com.google.android.exoplayer2.mediacodec.MediaCodecInfo):void");
        }

        @Nullable
        /* renamed from: a */
        public static String m28567a(@Nullable Throwable th) {
            if (th instanceof MediaCodec.CodecException) {
                return ((MediaCodec.CodecException) th).getDiagnosticInfo();
            }
            return null;
        }

        public DecoderInitializationException(String str, @Nullable Throwable th, String str2, boolean z, @Nullable MediaCodecInfo mediaCodecInfo, @Nullable String str3, @Nullable DecoderInitializationException decoderInitializationException) {
            super(str, th);
            this.f16180a = str2;
            this.f16181b = z;
            this.f16182c = mediaCodecInfo;
            this.f16183d = str3;
            this.f16184e = decoderInitializationException;
        }

        /* renamed from: a */
        public static String m28570a(int i) {
            String str = i < 0 ? "neg_" : "";
            int abs = Math.abs(i);
            StringBuilder sb = new StringBuilder(str.length() + 71);
            sb.append("com.google.android.exoplayer2.mediacodec.MediaCodecRenderer_");
            sb.append(str);
            sb.append(abs);
            return sb.toString();
        }
    }

    public MediaCodecRenderer(int i, MediaCodecAdapter.Factory factory, MediaCodecSelector mediaCodecSelector, boolean z, float f) {
        super(i);
        this.f16154n = factory;
        Assertions.m25717a(mediaCodecSelector);
        this.f16156o = mediaCodecSelector;
        this.f16158p = z;
        this.f16160q = f;
        this.f16168u.m29582g(0);
        this.f16168u.f14851c.order(ByteOrder.nativeOrder());
    }

    /* renamed from: A */
    public final void m28632A() throws ExoPlaybackException {
        if (this.f16163ra) {
            this.f16159pa = 1;
            this.f16161qa = 3;
            return;
        }
        m28616S();
    }

    @TargetApi(23)
    /* renamed from: B */
    public final boolean m28631B() throws ExoPlaybackException {
        if (this.f16163ra) {
            this.f16159pa = 1;
            if (this.f16135U || this.f16137W) {
                this.f16161qa = 3;
                return false;
            }
            this.f16161qa = 2;
        } else {
            m28597aa();
        }
        return true;
    }

    /* renamed from: C */
    public final boolean m28630C() throws ExoPlaybackException {
        MediaCodecAdapter mediaCodecAdapter = this.f16125K;
        if (mediaCodecAdapter == null || this.f16159pa == 2 || this.f16173wa) {
            return false;
        }
        if (this.f16146fa < 0) {
            this.f16146fa = mediaCodecAdapter.mo28508b();
            int i = this.f16146fa;
            if (i < 0) {
                return false;
            }
            this.f16164s.f14851c = this.f16125K.mo28507b(i);
            this.f16164s.mo26949c();
        }
        if (this.f16159pa == 1) {
            if (!this.f16143ca) {
                this.f16165sa = true;
                this.f16125K.mo28517a(this.f16146fa, 0, 0, 0L, 4);
                m28612X();
            }
            this.f16159pa = 2;
            return false;
        } else if (this.f16141aa) {
            this.f16141aa = false;
            this.f16164s.f14851c.put(f16105m);
            this.f16125K.mo28517a(this.f16146fa, 0, f16105m.length, 0L, 0);
            m28612X();
            this.f16163ra = true;
            return true;
        } else {
            if (this.f16157oa == 1) {
                for (int i2 = 0; i2 < this.f16126L.f13934n.size(); i2++) {
                    this.f16164s.f14851c.put(this.f16126L.f13934n.get(i2));
                }
                this.f16157oa = 2;
            }
            int position = this.f16164s.f14851c.position();
            FormatHolder p = m30780p();
            try {
                int a = m30785a(p, this.f16164s, 0);
                if (mo30248f()) {
                    this.f16171va = this.f16169ua;
                }
                if (a == -3) {
                    return false;
                }
                if (a == -5) {
                    if (this.f16157oa == 2) {
                        this.f16164s.mo26949c();
                        this.f16157oa = 1;
                    }
                    mo25179a(p);
                    return true;
                } else if (this.f16164s.m29593f()) {
                    if (this.f16157oa == 2) {
                        this.f16164s.mo26949c();
                        this.f16157oa = 1;
                    }
                    this.f16173wa = true;
                    if (!this.f16163ra) {
                        m28618Q();
                        return false;
                    }
                    try {
                        if (!this.f16143ca) {
                            this.f16165sa = true;
                            this.f16125K.mo28517a(this.f16146fa, 0, 0, 0L, 4);
                            m28612X();
                        }
                        return false;
                    } catch (MediaCodec.CryptoException e) {
                        throw m30784a(e, this.f16108B);
                    }
                } else if (this.f16163ra || this.f16164s.m29592g()) {
                    boolean i3 = this.f16164s.m29579i();
                    if (i3) {
                        this.f16164s.f14850b.m29590a(position);
                    }
                    if (this.f16134T && !i3) {
                        NalUnitUtil.m25560a(this.f16164s.f14851c);
                        if (this.f16164s.f14851c.position() == 0) {
                            return true;
                        }
                        this.f16134T = false;
                    }
                    DecoderInputBuffer decoderInputBuffer = this.f16164s;
                    long j = decoderInputBuffer.f14853e;
                    C2Mp3TimestampTracker c2Mp3TimestampTracker = this.f16144da;
                    if (c2Mp3TimestampTracker != null) {
                        j = c2Mp3TimestampTracker.m28661a(this.f16108B, decoderInputBuffer);
                    }
                    long j2 = j;
                    if (this.f16164s.m29595e()) {
                        this.f16172w.add(Long.valueOf(j2));
                    }
                    if (this.f16177ya) {
                        this.f16170v.m25392a(j2, (long) this.f16108B);
                        this.f16177ya = false;
                    }
                    if (this.f16144da != null) {
                        this.f16169ua = Math.max(this.f16169ua, this.f16164s.f14853e);
                    } else {
                        this.f16169ua = Math.max(this.f16169ua, j2);
                    }
                    this.f16164s.m29581h();
                    if (this.f16164s.m29597d()) {
                        mo25178a(this.f16164s);
                    }
                    mo25155b(this.f16164s);
                    try {
                        if (i3) {
                            this.f16125K.mo28516a(this.f16146fa, 0, this.f16164s.f14850b, j2, 0);
                        } else {
                            this.f16125K.mo28517a(this.f16146fa, 0, this.f16164s.f14851c.limit(), j2, 0);
                        }
                        m28612X();
                        this.f16163ra = true;
                        this.f16157oa = 0;
                        this.f16117Fa.f14841c++;
                        return true;
                    } catch (MediaCodec.CryptoException e2) {
                        throw m30784a(e2, this.f16108B);
                    }
                } else {
                    this.f16164s.mo26949c();
                    if (this.f16157oa == 2) {
                        this.f16157oa = 1;
                    }
                    return true;
                }
            } catch (DecoderInputBuffer.InsufficientCapacityException e3) {
                mo25163a(e3);
                if (this.f16113Da) {
                    m28609a(0);
                    m28629D();
                    return true;
                }
                throw m30783a((Throwable) mo25160a(e3, m28625H()), this.f16108B, false);
            }
        }
    }

    /* renamed from: D */
    public final void m28629D() {
        try {
            this.f16125K.flush();
        } finally {
            mo25188V();
        }
    }

    /* renamed from: E */
    public final boolean m28628E() throws ExoPlaybackException {
        boolean F = m28627F();
        if (F) {
            m28619O();
        }
        return F;
    }

    /* renamed from: F */
    public boolean m28627F() {
        if (this.f16125K == null) {
            return false;
        }
        if (this.f16161qa == 3 || this.f16135U || ((this.f16136V && !this.f16167ta) || (this.f16137W && this.f16165sa))) {
            m28615T();
            return true;
        }
        m28629D();
        return false;
    }

    @Nullable
    /* renamed from: G */
    public final MediaCodecAdapter m28626G() {
        return this.f16125K;
    }

    @Nullable
    /* renamed from: H */
    public final MediaCodecInfo m28625H() {
        return this.f16132R;
    }

    /* renamed from: I */
    public boolean mo25190I() {
        return false;
    }

    @Nullable
    /* renamed from: J */
    public final MediaFormat m28624J() {
        return this.f16127M;
    }

    /* renamed from: K */
    public final long m28623K() {
        return this.f16121Ha;
    }

    /* renamed from: L */
    public float m28622L() {
        return this.f16122I;
    }

    /* renamed from: M */
    public final boolean m28621M() {
        return this.f16147ga >= 0;
    }

    /* renamed from: N */
    public boolean m28620N() {
        return false;
    }

    /* renamed from: O */
    public final void m28619O() throws ExoPlaybackException {
        Format format;
        if (this.f16125K == null && !this.f16151ka && (format = this.f16108B) != null) {
            if (this.f16114E != null || !mo28587c(format)) {
                m28594b(this.f16114E);
                String str = this.f16108B.f13932l;
                DrmSession drmSession = this.f16112D;
                if (drmSession != null) {
                    if (this.f16116F == null) {
                        FrameworkMediaCrypto a = m28606a(drmSession);
                        if (a != null) {
                            try {
                                this.f16116F = new MediaCrypto(a.f14981b, a.f14982c);
                                this.f16118G = !a.f14983d && this.f16116F.requiresSecureDecoderComponent(str);
                            } catch (MediaCryptoException e) {
                                throw m30784a(e, this.f16108B);
                            }
                        } else if (this.f16112D.mo29459d() == null) {
                            return;
                        }
                    }
                    if (FrameworkMediaCrypto.f14980a) {
                        int state = this.f16112D.getState();
                        if (state == 1) {
                            throw m30784a(this.f16112D.mo29459d(), this.f16108B);
                        } else if (state != 4) {
                            return;
                        }
                    }
                }
                try {
                    m28608a(this.f16116F, this.f16118G);
                } catch (DecoderInitializationException e2) {
                    throw m30784a(e2, this.f16108B);
                }
            } else {
                m28595b(this.f16108B);
            }
        }
    }

    /* renamed from: P */
    public void mo25189P() {
    }

    @TargetApi(23)
    /* renamed from: Q */
    public final void m28618Q() throws ExoPlaybackException {
        int i = this.f16161qa;
        if (i == 1) {
            m28629D();
        } else if (i == 2) {
            m28629D();
            m28597aa();
        } else if (i != 3) {
            this.f16175xa = true;
            mo28614U();
        } else {
            m28616S();
        }
    }

    /* renamed from: R */
    public final void m28617R() {
        this.f16167ta = true;
        MediaFormat a = this.f16125K.mo28519a();
        if (this.f16133S != 0 && a.getInteger("width") == 32 && a.getInteger("height") == 32) {
            this.f16142ba = true;
            return;
        }
        if (this.f16140Z) {
            a.setInteger("channel-count", 1);
        }
        this.f16127M = a;
        this.f16128N = true;
    }

    /* renamed from: S */
    public final void m28616S() throws ExoPlaybackException {
        m28615T();
        m28619O();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [com.google.android.exoplayer2.drm.DrmSession, android.media.MediaCrypto] */
    /* renamed from: T */
    public void m28615T() {
        try {
            if (this.f16125K != null) {
                this.f16125K.release();
                this.f16117Fa.f14840b++;
                mo25141g(this.f16132R.f16094a);
            }
            this.f16125K = null;
            try {
                if (this.f16116F != null) {
                    this.f16116F.release();
                }
            } finally {
            }
        } catch (Throwable th) {
            this.f16125K = null;
            try {
                if (this.f16116F != null) {
                    this.f16116F.release();
                }
                throw th;
            } finally {
            }
        }
    }

    /* renamed from: U */
    public void mo28614U() throws ExoPlaybackException {
    }

    @CallSuper
    /* renamed from: V */
    public void mo25188V() {
        m28612X();
        m28611Y();
        this.f16145ea = -9223372036854775807L;
        this.f16165sa = false;
        this.f16163ra = false;
        this.f16141aa = false;
        this.f16142ba = false;
        this.f16149ia = false;
        this.f16150ja = false;
        this.f16172w.clear();
        this.f16169ua = -9223372036854775807L;
        this.f16171va = -9223372036854775807L;
        C2Mp3TimestampTracker c2Mp3TimestampTracker = this.f16144da;
        if (c2Mp3TimestampTracker != null) {
            c2Mp3TimestampTracker.m28663a();
        }
        this.f16159pa = 0;
        this.f16161qa = 0;
        this.f16157oa = this.f16155na ? 1 : 0;
    }

    @CallSuper
    /* renamed from: W */
    public void m28613W() {
        mo25188V();
        this.f16115Ea = null;
        this.f16144da = null;
        this.f16130P = null;
        this.f16132R = null;
        this.f16126L = null;
        this.f16127M = null;
        this.f16128N = false;
        this.f16167ta = false;
        this.f16129O = -1.0f;
        this.f16133S = 0;
        this.f16134T = false;
        this.f16135U = false;
        this.f16136V = false;
        this.f16137W = false;
        this.f16138X = false;
        this.f16139Y = false;
        this.f16140Z = false;
        this.f16143ca = false;
        this.f16155na = false;
        this.f16157oa = 0;
        this.f16118G = false;
    }

    /* renamed from: X */
    public final void m28612X() {
        this.f16146fa = -1;
        this.f16164s.f14851c = null;
    }

    /* renamed from: Y */
    public final void m28611Y() {
        this.f16147ga = -1;
        this.f16148ha = null;
    }

    /* renamed from: Z */
    public final void m28610Z() {
        this.f16179za = true;
    }

    /* renamed from: a */
    public float mo25186a(float f, Format format, Format[] formatArr) {
        return -1.0f;
    }

    /* renamed from: a */
    public abstract int mo25168a(MediaCodecSelector mediaCodecSelector, Format format) throws MediaCodecUtil.DecoderQueryException;

    @Nullable
    /* renamed from: a */
    public abstract MediaCodecAdapter.Configuration mo25172a(MediaCodecInfo mediaCodecInfo, Format format, @Nullable MediaCrypto mediaCrypto, float f);

    /* renamed from: a */
    public abstract List<MediaCodecInfo> mo25167a(MediaCodecSelector mediaCodecSelector, Format format, boolean z) throws MediaCodecUtil.DecoderQueryException;

    /* renamed from: a */
    public void mo25181a(Format format, @Nullable MediaFormat mediaFormat) throws ExoPlaybackException {
    }

    /* renamed from: a */
    public void mo25178a(DecoderInputBuffer decoderInputBuffer) throws ExoPlaybackException {
    }

    /* renamed from: a */
    public void mo25163a(Exception exc) {
    }

    /* renamed from: a */
    public void mo25161a(String str, long j, long j2) {
    }

    /* renamed from: a */
    public void m28598a(boolean z) {
        this.f16107Aa = z;
    }

    /* renamed from: a */
    public abstract boolean mo25184a(long j, long j2, @Nullable MediaCodecAdapter mediaCodecAdapter, @Nullable ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, Format format) throws ExoPlaybackException;

    /* renamed from: aa */
    public final void m28597aa() throws ExoPlaybackException {
        try {
            this.f16116F.setMediaDrmSession(m28606a(this.f16114E).f14982c);
            m28594b(this.f16114E);
            this.f16159pa = 0;
            this.f16161qa = 0;
        } catch (MediaCryptoException e) {
            throw m30784a(e, this.f16108B);
        }
    }

    /* renamed from: b */
    public void mo25155b(DecoderInputBuffer decoderInputBuffer) throws ExoPlaybackException {
    }

    /* renamed from: b */
    public void m28590b(boolean z) {
        this.f16109Ba = z;
    }

    /* renamed from: b */
    public boolean mo25153b(MediaCodecInfo mediaCodecInfo) {
        return true;
    }

    /* renamed from: c */
    public void m28583c(boolean z) {
        this.f16111Ca = z;
    }

    /* renamed from: c */
    public boolean mo28587c(Format format) {
        return false;
    }

    /* renamed from: d */
    public final List<MediaCodecInfo> m28580d(boolean z) throws MediaCodecUtil.DecoderQueryException {
        List<MediaCodecInfo> a = mo25167a(this.f16156o, this.f16108B, z);
        if (a.isEmpty() && z) {
            a = mo25167a(this.f16156o, this.f16108B, false);
            if (!a.isEmpty()) {
                String str = this.f16108B.f13932l;
                String valueOf = String.valueOf(a);
                StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 99 + String.valueOf(valueOf).length());
                sb.append("Drm session requires secure decoder for ");
                sb.append(str);
                sb.append(", but no secure decoder available. Trying to proceed with ");
                sb.append(valueOf);
                sb.append(".");
                Log.m25592d("MediaCodecRenderer", sb.toString());
            }
        }
        return a;
    }

    /* renamed from: e */
    public final boolean m28579e(long j) {
        return this.f16120H == -9223372036854775807L || SystemClock.elapsedRealtime() - j < this.f16120H;
    }

    /* renamed from: f */
    public final void m28576f(long j) throws ExoPlaybackException {
        boolean z;
        Format c = this.f16170v.m25386c(j);
        if (c == null && this.f16128N) {
            c = this.f16170v.m25387c();
        }
        if (c != null) {
            this.f16110C = c;
            z = true;
        } else {
            z = false;
        }
        if (z || (this.f16128N && this.f16110C != null)) {
            mo25181a(this.f16110C, this.f16127M);
            this.f16128N = false;
        }
    }

    /* renamed from: g */
    public void mo25141g(String str) {
    }

    @Override // com.google.android.exoplayer2.BaseRenderer, com.google.android.exoplayer2.RendererCapabilities
    /* renamed from: n */
    public final int mo28574n() {
        return 8;
    }

    @Override // com.google.android.exoplayer2.BaseRenderer
    /* renamed from: t */
    public void mo25062t() {
        this.f16108B = null;
        this.f16119Ga = -9223372036854775807L;
        this.f16121Ha = -9223372036854775807L;
        this.f16123Ia = 0;
        m28627F();
    }

    @Override // com.google.android.exoplayer2.BaseRenderer
    /* renamed from: u */
    public void mo25129u() {
        try {
            m28572y();
            m28615T();
        } finally {
            m28586c((DrmSession) null);
        }
    }

    @Override // com.google.android.exoplayer2.BaseRenderer
    /* renamed from: v */
    public void mo25128v() {
    }

    @Override // com.google.android.exoplayer2.BaseRenderer
    /* renamed from: w */
    public void mo25127w() {
    }

    /* renamed from: x */
    public final void m28573x() throws ExoPlaybackException {
        Assertions.m25710b(!this.f16173wa);
        FormatHolder p = m30780p();
        this.f16166t.mo26949c();
        do {
            this.f16166t.mo26949c();
            int a = m30785a(p, this.f16166t, 0);
            if (a == -5) {
                mo25179a(p);
                return;
            } else if (a != -4) {
                if (a != -3) {
                    throw new IllegalStateException();
                }
                return;
            } else if (this.f16166t.m29593f()) {
                this.f16173wa = true;
                return;
            } else {
                if (this.f16177ya) {
                    Format format = this.f16108B;
                    Assertions.m25717a(format);
                    this.f16110C = format;
                    mo25181a(this.f16110C, (MediaFormat) null);
                    this.f16177ya = false;
                }
                this.f16166t.m29581h();
            }
        } while (this.f16168u.m28670a(this.f16166t));
        this.f16152la = true;
    }

    /* renamed from: y */
    public final void m28572y() {
        this.f16153ma = false;
        this.f16168u.mo26949c();
        this.f16166t.mo26949c();
        this.f16152la = false;
        this.f16151ka = false;
    }

    /* renamed from: z */
    public final boolean m28571z() {
        if (this.f16163ra) {
            this.f16159pa = 1;
            if (this.f16135U || this.f16137W) {
                this.f16161qa = 3;
                return false;
            }
            this.f16161qa = 1;
        }
        return true;
    }

    @Override // com.google.android.exoplayer2.RendererCapabilities
    /* renamed from: a */
    public final int mo25067a(Format format) throws ExoPlaybackException {
        try {
            return mo25168a(this.f16156o, format);
        } catch (MediaCodecUtil.DecoderQueryException e) {
            throw m30784a(e, format);
        }
    }

    /* renamed from: b */
    public final void m28595b(Format format) {
        m28572y();
        String str = format.f13932l;
        if ("audio/mp4a-latm".equals(str) || "audio/mpeg".equals(str) || "audio/opus".equals(str)) {
            this.f16168u.m28668i(32);
        } else {
            this.f16168u.m28668i(1);
        }
        this.f16151ka = true;
    }

    /* renamed from: c */
    public final void m28586c(@Nullable DrmSession drmSession) {
        p013c.p017b.p018a.p019a.p023d.DrmSession.m35969a(this.f16114E, drmSession);
        this.f16114E = drmSession;
    }

    /* renamed from: e */
    public final boolean m28578e(Format format) throws ExoPlaybackException {
        if (!(Util.f19577a < 23 || this.f16125K == null || this.f16161qa == 3 || getState() == 0)) {
            float a = mo25186a(this.f16124J, format, m30778r());
            float f = this.f16129O;
            if (f == a) {
                return true;
            }
            if (a == -1.0f) {
                m28632A();
                return false;
            } else if (f == -1.0f && a <= this.f16160q) {
                return true;
            } else {
                Bundle bundle = new Bundle();
                bundle.putFloat("operating-rate", a);
                this.f16125K.mo28512a(bundle);
                this.f16129O = a;
            }
        }
        return true;
    }

    /* renamed from: a */
    public final void m28607a(ExoPlaybackException exoPlaybackException) {
        this.f16115Ea = exoPlaybackException;
    }

    @Override // com.google.android.exoplayer2.Renderer
    /* renamed from: c */
    public boolean mo25063c() {
        return this.f16175xa;
    }

    @Override // com.google.android.exoplayer2.BaseRenderer
    /* renamed from: a */
    public void mo25159a(boolean z, boolean z2) throws ExoPlaybackException {
        this.f16117Fa = new DecoderCounters();
    }

    /* renamed from: c */
    public final boolean m28588c(long j, long j2) throws ExoPlaybackException {
        boolean z;
        boolean z2;
        int i;
        if (!m28621M()) {
            if (!this.f16138X || !this.f16165sa) {
                i = this.f16125K.mo28513a(this.f16174x);
            } else {
                try {
                    i = this.f16125K.mo28513a(this.f16174x);
                } catch (IllegalStateException unused) {
                    m28618Q();
                    if (this.f16175xa) {
                        m28615T();
                    }
                    return false;
                }
            }
            if (i < 0) {
                if (i == -2) {
                    m28617R();
                    return true;
                }
                if (this.f16143ca && (this.f16173wa || this.f16159pa == 2)) {
                    m28618Q();
                }
                return false;
            } else if (this.f16142ba) {
                this.f16142ba = false;
                this.f16125K.mo28514a(i, false);
                return true;
            } else {
                MediaCodec.BufferInfo bufferInfo = this.f16174x;
                if (bufferInfo.size != 0 || (bufferInfo.flags & 4) == 0) {
                    this.f16147ga = i;
                    this.f16148ha = this.f16125K.mo28506c(i);
                    ByteBuffer byteBuffer = this.f16148ha;
                    if (byteBuffer != null) {
                        byteBuffer.position(this.f16174x.offset);
                        ByteBuffer byteBuffer2 = this.f16148ha;
                        MediaCodec.BufferInfo bufferInfo2 = this.f16174x;
                        byteBuffer2.limit(bufferInfo2.offset + bufferInfo2.size);
                    }
                    if (this.f16139Y) {
                        MediaCodec.BufferInfo bufferInfo3 = this.f16174x;
                        if (bufferInfo3.presentationTimeUs == 0 && (bufferInfo3.flags & 4) != 0) {
                            long j3 = this.f16169ua;
                            if (j3 != -9223372036854775807L) {
                                bufferInfo3.presentationTimeUs = j3;
                            }
                        }
                    }
                    this.f16149ia = m28589c(this.f16174x.presentationTimeUs);
                    this.f16150ja = this.f16171va == this.f16174x.presentationTimeUs;
                    m28576f(this.f16174x.presentationTimeUs);
                } else {
                    m28618Q();
                    return false;
                }
            }
        }
        if (!this.f16138X || !this.f16165sa) {
            z = false;
            MediaCodecAdapter mediaCodecAdapter = this.f16125K;
            ByteBuffer byteBuffer3 = this.f16148ha;
            int i2 = this.f16147ga;
            MediaCodec.BufferInfo bufferInfo4 = this.f16174x;
            z2 = mo25184a(j, j2, mediaCodecAdapter, byteBuffer3, i2, bufferInfo4.flags, 1, bufferInfo4.presentationTimeUs, this.f16149ia, this.f16150ja, this.f16110C);
        } else {
            try {
                z = false;
                try {
                    z2 = mo25184a(j, j2, this.f16125K, this.f16148ha, this.f16147ga, this.f16174x.flags, 1, this.f16174x.presentationTimeUs, this.f16149ia, this.f16150ja, this.f16110C);
                } catch (IllegalStateException unused2) {
                    m28618Q();
                    if (this.f16175xa) {
                        m28615T();
                    }
                    return z;
                }
            } catch (IllegalStateException unused3) {
                z = false;
            }
        }
        if (z2) {
            mo25147d(this.f16174x.presentationTimeUs);
            boolean z3 = (this.f16174x.flags & 4) != 0;
            m28611Y();
            if (!z3) {
                return true;
            }
            m28618Q();
        }
        return z;
    }

    @Override // com.google.android.exoplayer2.BaseRenderer
    /* renamed from: a */
    public void mo25065a(Format[] formatArr, long j, long j2) throws ExoPlaybackException {
        boolean z = true;
        if (this.f16121Ha == -9223372036854775807L) {
            if (this.f16119Ga != -9223372036854775807L) {
                z = false;
            }
            Assertions.m25710b(z);
            this.f16119Ga = j;
            this.f16121Ha = j2;
            return;
        }
        int i = this.f16123Ia;
        long[] jArr = this.f16178z;
        if (i == jArr.length) {
            long j3 = jArr[i - 1];
            StringBuilder sb = new StringBuilder(65);
            sb.append("Too many stream changes, so dropping offset: ");
            sb.append(j3);
            Log.m25592d("MediaCodecRenderer", sb.toString());
        } else {
            this.f16123Ia = i + 1;
        }
        long[] jArr2 = this.f16176y;
        int i2 = this.f16123Ia;
        jArr2[i2 - 1] = j;
        this.f16178z[i2 - 1] = j2;
        this.f16106A[i2 - 1] = this.f16169ua;
    }

    /* renamed from: f */
    public static boolean m28575f(String str) {
        return Util.f19577a == 29 && "c2.android.aac.decoder".equals(str);
    }

    @CallSuper
    /* renamed from: d */
    public void mo25147d(long j) {
        while (true) {
            int i = this.f16123Ia;
            if (i != 0 && j >= this.f16106A[0]) {
                long[] jArr = this.f16176y;
                this.f16119Ga = jArr[0];
                this.f16121Ha = this.f16178z[0];
                this.f16123Ia = i - 1;
                System.arraycopy(jArr, 1, jArr, 0, this.f16123Ia);
                long[] jArr2 = this.f16178z;
                System.arraycopy(jArr2, 1, jArr2, 0, this.f16123Ia);
                long[] jArr3 = this.f16106A;
                System.arraycopy(jArr3, 1, jArr3, 0, this.f16123Ia);
                mo25189P();
            } else {
                return;
            }
        }
    }

    /* renamed from: b */
    public final void m28594b(@Nullable DrmSession drmSession) {
        p013c.p017b.p018a.p019a.p023d.DrmSession.m35969a(this.f16112D, drmSession);
        this.f16112D = drmSession;
    }

    @Override // com.google.android.exoplayer2.Renderer
    /* renamed from: b */
    public boolean mo25064b() {
        return this.f16108B != null && (m30777s() || m28621M() || (this.f16145ea != -9223372036854775807L && SystemClock.elapsedRealtime() < this.f16145ea));
    }

    /* renamed from: e */
    public static boolean m28577e(String str) {
        int i = Util.f19577a;
        return i < 18 || (i == 18 && ("OMX.SEC.avc.dec".equals(str) || "OMX.SEC.avc.dec.secure".equals(str))) || (Util.f19577a == 19 && Util.f19580d.startsWith("SM-G800") && ("OMX.Exynos.avc.dec".equals(str) || "OMX.Exynos.avc.dec.secure".equals(str)));
    }

    /* renamed from: d */
    public static boolean m28582d(Format format) {
        Class<? extends ExoMediaCrypto> cls = format.f13919E;
        return cls == null || FrameworkMediaCrypto.class.equals(cls);
    }

    @Override // com.google.android.exoplayer2.BaseRenderer
    /* renamed from: a */
    public void mo25068a(long j, boolean z) throws ExoPlaybackException {
        this.f16173wa = false;
        this.f16175xa = false;
        this.f16179za = false;
        if (this.f16151ka) {
            this.f16168u.mo26949c();
            this.f16166t.mo26949c();
            this.f16152la = false;
        } else {
            m28628E();
        }
        if (this.f16170v.m25384e() > 0) {
            this.f16177ya = true;
        }
        this.f16170v.m25395a();
        int i = this.f16123Ia;
        if (i != 0) {
            this.f16121Ha = this.f16178z[i - 1];
            this.f16119Ga = this.f16176y[i - 1];
            this.f16123Ia = 0;
        }
    }

    /* renamed from: b */
    public final boolean m28596b(long j, long j2) throws ExoPlaybackException {
        Assertions.m25710b(!this.f16175xa);
        if (this.f16168u.m28664r()) {
            BatchBuffer batchBuffer = this.f16168u;
            if (!mo25184a(j, j2, null, batchBuffer.f14851c, this.f16147ga, 0, batchBuffer.m28665q(), this.f16168u.m28667k(), this.f16168u.m29595e(), this.f16168u.m29593f(), this.f16110C)) {
                return false;
            }
            mo25147d(this.f16168u.m28666p());
            this.f16168u.mo26949c();
        }
        if (this.f16173wa) {
            this.f16175xa = true;
            return false;
        }
        if (this.f16152la) {
            Assertions.m25710b(this.f16168u.m28670a(this.f16166t));
            this.f16152la = false;
        }
        if (this.f16153ma) {
            if (this.f16168u.m28664r()) {
                return true;
            }
            m28572y();
            this.f16153ma = false;
            m28619O();
            if (!this.f16151ka) {
                return false;
            }
        }
        m28573x();
        if (this.f16168u.m28664r()) {
            this.f16168u.m29581h();
        }
        return this.f16168u.m28664r() || this.f16173wa || this.f16153ma;
    }

    /* renamed from: d */
    public static boolean m28581d(String str) {
        return Util.f19577a == 21 && "OMX.google.aac.decoder".equals(str);
    }

    @Override // com.google.android.exoplayer2.BaseRenderer, com.google.android.exoplayer2.Renderer
    /* renamed from: a */
    public void mo25187a(float f, float f2) throws ExoPlaybackException {
        this.f16122I = f;
        this.f16124J = f2;
        m28578e(this.f16126L);
    }

    @Override // com.google.android.exoplayer2.Renderer
    /* renamed from: a */
    public void mo25069a(long j, long j2) throws ExoPlaybackException {
        if (this.f16179za) {
            this.f16179za = false;
            m28618Q();
        }
        ExoPlaybackException exoPlaybackException = this.f16115Ea;
        if (exoPlaybackException == null) {
            boolean z = true;
            try {
                if (this.f16175xa) {
                    mo28614U();
                } else if (this.f16108B != null || m28609a(2)) {
                    m28619O();
                    if (this.f16151ka) {
                        TraceUtil.m25372a("bypassRender");
                        while (m28596b(j, j2)) {
                        }
                        TraceUtil.m25373a();
                    } else if (this.f16125K != null) {
                        long elapsedRealtime = SystemClock.elapsedRealtime();
                        TraceUtil.m25372a("drainAndFeed");
                        while (m28588c(j, j2) && m28579e(elapsedRealtime)) {
                        }
                        while (m28630C() && m28579e(elapsedRealtime)) {
                        }
                        TraceUtil.m25373a();
                    } else {
                        this.f16117Fa.f14842d += m30782b(j);
                        m28609a(1);
                    }
                    this.f16117Fa.m29586a();
                }
            } catch (IllegalStateException e) {
                if (m28601a(e)) {
                    mo25163a((Exception) e);
                    if (Util.f19577a < 21 || !m28585c(e)) {
                        z = false;
                    }
                    if (z) {
                        m28615T();
                    }
                    throw m30783a(mo25160a(e, m28625H()), this.f16108B, z);
                }
                throw e;
            }
        } else {
            this.f16115Ea = null;
            throw exoPlaybackException;
        }
    }

    /* renamed from: b */
    public static boolean m28593b(IllegalStateException illegalStateException) {
        return illegalStateException instanceof MediaCodec.CodecException;
    }

    /* renamed from: b */
    public static boolean m28592b(String str) {
        return Util.f19577a < 21 && "OMX.SEC.mp3.dec".equals(str) && "samsung".equals(Util.f19579c) && (Util.f19578b.startsWith("baffin") || Util.f19578b.startsWith("grand") || Util.f19578b.startsWith("fortuna") || Util.f19578b.startsWith("gprimelte") || Util.f19578b.startsWith("j2y18lte") || Util.f19578b.startsWith("ms01"));
    }

    /* renamed from: c */
    public final boolean m28589c(long j) {
        int size = this.f16172w.size();
        for (int i = 0; i < size; i++) {
            if (this.f16172w.get(i).longValue() == j) {
                this.f16172w.remove(i);
                return true;
            }
        }
        return false;
    }

    /* renamed from: c */
    public static boolean m28585c(IllegalStateException illegalStateException) {
        if (illegalStateException instanceof MediaCodec.CodecException) {
            return ((MediaCodec.CodecException) illegalStateException).isRecoverable();
        }
        return false;
    }

    /* renamed from: c */
    public static boolean m28584c(String str) {
        return (Util.f19577a <= 23 && "OMX.google.vorbis.decoder".equals(str)) || (Util.f19577a <= 19 && (("hb2000".equals(Util.f19578b) || "stvm8".equals(Util.f19578b)) && ("OMX.amlogic.avc.decoder.awesome".equals(str) || "OMX.amlogic.avc.decoder.awesome.secure".equals(str))));
    }

    /* renamed from: b */
    public static boolean m28591b(String str, Format format) {
        return Util.f19577a <= 18 && format.f13945y == 1 && "OMX.MTK.AUDIO.DECODER.MP3".equals(str);
    }

    /* renamed from: a */
    public MediaCodecDecoderException mo25160a(Throwable th, @Nullable MediaCodecInfo mediaCodecInfo) {
        return new MediaCodecDecoderException(th, mediaCodecInfo);
    }

    /* renamed from: a */
    public final boolean m28609a(int i) throws ExoPlaybackException {
        FormatHolder p = m30780p();
        this.f16162r.mo26949c();
        int a = m30785a(p, this.f16162r, i | 4);
        if (a == -5) {
            mo25179a(p);
            return true;
        } else if (a != -4 || !this.f16162r.m29593f()) {
            return false;
        } else {
            this.f16173wa = true;
            m28618Q();
            return false;
        }
    }

    /* renamed from: a */
    public final void m28608a(MediaCrypto mediaCrypto, boolean z) throws DecoderInitializationException {
        if (this.f16130P == null) {
            try {
                List<MediaCodecInfo> d = m28580d(z);
                this.f16130P = new ArrayDeque<>();
                if (this.f16158p) {
                    this.f16130P.addAll(d);
                } else if (!d.isEmpty()) {
                    this.f16130P.add(d.get(0));
                }
                this.f16131Q = null;
            } catch (MediaCodecUtil.DecoderQueryException e) {
                throw new DecoderInitializationException(this.f16108B, e, z, -49998);
            }
        }
        if (!this.f16130P.isEmpty()) {
            while (this.f16125K == null) {
                MediaCodecInfo peekFirst = this.f16130P.peekFirst();
                if (mo25153b(peekFirst)) {
                    try {
                        m28603a(peekFirst, mediaCrypto);
                    } catch (Exception e2) {
                        String valueOf = String.valueOf(peekFirst);
                        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 30);
                        sb.append("Failed to initialize decoder: ");
                        sb.append(valueOf);
                        Log.m25595b("MediaCodecRenderer", sb.toString(), e2);
                        this.f16130P.removeFirst();
                        DecoderInitializationException decoderInitializationException = new DecoderInitializationException(this.f16108B, e2, z, peekFirst);
                        DecoderInitializationException decoderInitializationException2 = this.f16131Q;
                        if (decoderInitializationException2 == null) {
                            this.f16131Q = decoderInitializationException;
                        } else {
                            this.f16131Q = decoderInitializationException2.m28569a(decoderInitializationException);
                        }
                        if (this.f16130P.isEmpty()) {
                            throw this.f16131Q;
                        }
                    }
                } else {
                    return;
                }
            }
            this.f16130P = null;
            return;
        }
        throw new DecoderInitializationException(this.f16108B, (Throwable) null, z, -49999);
    }

    /* renamed from: a */
    public final void m28603a(MediaCodecInfo mediaCodecInfo, MediaCrypto mediaCrypto) throws Exception {
        MediaCodecAdapter mediaCodecAdapter;
        String str = mediaCodecInfo.f16094a;
        float a = Util.f19577a < 23 ? -1.0f : mo25186a(this.f16124J, this.f16108B, m30778r());
        if (a <= this.f16160q) {
            a = -1.0f;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        String valueOf = String.valueOf(str);
        TraceUtil.m25372a(valueOf.length() != 0 ? "createCodec:".concat(valueOf) : new String("createCodec:"));
        MediaCodecAdapter.Configuration a2 = mo25172a(mediaCodecInfo, this.f16108B, mediaCrypto, a);
        if (!this.f16107Aa || Util.f19577a < 23) {
            mediaCodecAdapter = this.f16154n.mo28505a(a2);
        } else {
            mediaCodecAdapter = new AsynchronousMediaCodecAdapter.Factory(getTrackType(), this.f16109Ba, this.f16111Ca).mo28505a(a2);
        }
        long elapsedRealtime2 = SystemClock.elapsedRealtime();
        this.f16125K = mediaCodecAdapter;
        this.f16132R = mediaCodecInfo;
        this.f16129O = a;
        this.f16126L = this.f16108B;
        this.f16133S = m28600a(str);
        this.f16134T = m28599a(str, this.f16126L);
        this.f16135U = m28577e(str);
        this.f16136V = m28575f(str);
        this.f16137W = m28584c(str);
        this.f16138X = m28581d(str);
        this.f16139Y = m28592b(str);
        this.f16140Z = m28591b(str, this.f16126L);
        this.f16143ca = m28604a(mediaCodecInfo) || mo25190I();
        if ("c2.android.mp3.decoder".equals(mediaCodecInfo.f16094a)) {
            this.f16144da = new C2Mp3TimestampTracker();
        }
        if (getState() == 2) {
            this.f16145ea = SystemClock.elapsedRealtime() + 1000;
        }
        this.f16117Fa.f14839a++;
        mo25161a(str, elapsedRealtime2, elapsedRealtime2 - elapsedRealtime);
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x0085, code lost:
        if (m28631B() == false) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00b7, code lost:
        if (m28631B() == false) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00d4, code lost:
        r7 = 2;
     */
    @androidx.annotation.Nullable
    @androidx.annotation.CallSuper
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.google.android.exoplayer2.decoder.DecoderReuseEvaluation mo25179a(com.google.android.exoplayer2.FormatHolder r12) throws com.google.android.exoplayer2.ExoPlaybackException {
        /*
            Method dump skipped, instructions count: 251
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.mediacodec.MediaCodecRenderer.mo25179a(com.google.android.exoplayer2.FormatHolder):com.google.android.exoplayer2.decoder.DecoderReuseEvaluation");
    }

    /* renamed from: a */
    public DecoderReuseEvaluation mo25171a(MediaCodecInfo mediaCodecInfo, Format format, Format format2) {
        return new DecoderReuseEvaluation(mediaCodecInfo.f16094a, format, format2, 0, 1);
    }

    /* renamed from: a */
    public final boolean m28602a(MediaCodecInfo mediaCodecInfo, Format format, @Nullable DrmSession drmSession, @Nullable DrmSession drmSession2) throws ExoPlaybackException {
        FrameworkMediaCrypto a;
        if (drmSession == drmSession2) {
            return false;
        }
        if (drmSession2 == null || drmSession == null || Util.f19577a < 23 || C2980C.f13732e.equals(drmSession.mo29464a()) || C2980C.f13732e.equals(drmSession2.mo29464a()) || (a = m28606a(drmSession2)) == null) {
            return true;
        }
        return !mediaCodecInfo.f16100g && m28605a(a, format);
    }

    /* renamed from: a */
    public final boolean m28605a(FrameworkMediaCrypto frameworkMediaCrypto, Format format) {
        if (frameworkMediaCrypto.f14983d) {
            return false;
        }
        try {
            MediaCrypto mediaCrypto = new MediaCrypto(frameworkMediaCrypto.f14981b, frameworkMediaCrypto.f14982c);
            try {
                return mediaCrypto.requiresSecureDecoderComponent(format.f13932l);
            } finally {
                mediaCrypto.release();
            }
        } catch (MediaCryptoException unused) {
            return true;
        }
    }

    @Nullable
    /* renamed from: a */
    public final FrameworkMediaCrypto m28606a(DrmSession drmSession) throws ExoPlaybackException {
        ExoMediaCrypto c = drmSession.mo29460c();
        if (c == null || (c instanceof FrameworkMediaCrypto)) {
            return (FrameworkMediaCrypto) c;
        }
        String valueOf = String.valueOf(c);
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 42);
        sb.append("Expecting FrameworkMediaCrypto but found: ");
        sb.append(valueOf);
        throw m30784a(new IllegalArgumentException(sb.toString()), this.f16108B);
    }

    /* renamed from: a */
    public static boolean m28601a(IllegalStateException illegalStateException) {
        if (Util.f19577a >= 21 && m28593b(illegalStateException)) {
            return true;
        }
        StackTraceElement[] stackTrace = illegalStateException.getStackTrace();
        return stackTrace.length > 0 && stackTrace[0].getClassName().equals("android.media.MediaCodec");
    }

    /* renamed from: a */
    public final int m28600a(String str) {
        if (Util.f19577a <= 25 && "OMX.Exynos.avc.dec.secure".equals(str) && (Util.f19580d.startsWith("SM-T585") || Util.f19580d.startsWith("SM-A510") || Util.f19580d.startsWith("SM-A520") || Util.f19580d.startsWith("SM-J700"))) {
            return 2;
        }
        if (Util.f19577a >= 24) {
            return 0;
        }
        if ("OMX.Nvidia.h264.decode".equals(str) || "OMX.Nvidia.h264.decode.secure".equals(str)) {
            return ("flounder".equals(Util.f19578b) || "flounder_lte".equals(Util.f19578b) || "grouper".equals(Util.f19578b) || "tilapia".equals(Util.f19578b)) ? 1 : 0;
        }
        return 0;
    }

    /* renamed from: a */
    public static boolean m28599a(String str, Format format) {
        return Util.f19577a < 21 && format.f13934n.isEmpty() && "OMX.MTK.VIDEO.DECODER.AVC".equals(str);
    }

    /* renamed from: a */
    public static boolean m28604a(MediaCodecInfo mediaCodecInfo) {
        String str = mediaCodecInfo.f16094a;
        return (Util.f19577a <= 25 && "OMX.rk.video_decoder.avc".equals(str)) || (Util.f19577a <= 17 && "OMX.allwinner.video.decoder.avc".equals(str)) || ((Util.f19577a <= 29 && ("OMX.broadcom.video_decoder.tunnel".equals(str) || "OMX.broadcom.video_decoder.tunnel.secure".equals(str))) || ("Amazon".equals(Util.f19579c) && "AFTS".equals(Util.f19580d) && mediaCodecInfo.f16100g));
    }
}
