package p063c.p118i.p119a.p120a.p141j2;

import android.annotation.TargetApi;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaCryptoException;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.SystemClock;
import com.umeng.analytics.pro.C6537cb;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import p063c.p118i.p119a.p120a.AbstractC1851h0;
import p063c.p118i.p119a.p120a.C1856i0;
import p063c.p118i.p119a.p120a.C2432p0;
import p063c.p118i.p119a.p120a.C2521v0;
import p063c.p118i.p119a.p120a.C2526w0;
import p063c.p118i.p119a.p120a.p124e2.C1764d;
import p063c.p118i.p119a.p120a.p124e2.C1766f;
import p063c.p118i.p119a.p120a.p124e2.C1768g;
import p063c.p118i.p119a.p120a.p126g2.AbstractC1792c0;
import p063c.p118i.p119a.p120a.p126g2.AbstractC1841v;
import p063c.p118i.p119a.p120a.p126g2.C1800e0;
import p063c.p118i.p119a.p120a.p126g2.C1840u;
import p063c.p118i.p119a.p120a.p141j2.AbstractC2087q;
import p063c.p118i.p119a.p120a.p141j2.C2078l;
import p063c.p118i.p119a.p120a.p141j2.C2095v;
import p063c.p118i.p119a.p120a.p165p2.C2445f;
import p063c.p118i.p119a.p120a.p165p2.C2465l0;
import p063c.p118i.p119a.p120a.p165p2.C2472n0;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;
import p063c.p118i.p119a.p120a.p165p2.C2485u;
import p063c.p118i.p119a.p120a.p165p2.C2492z;

/* renamed from: c.i.a.a.j2.t */
/* loaded from: classes.dex */
public abstract class AbstractC2092t extends AbstractC1851h0 {

    /* renamed from: m */
    private static final byte[] f9113m = {0, 0, 1, 103, 66, -64, 11, -38, 37, -112, 0, 0, 1, 104, -50, C6537cb.f26430m, 19, 32, 0, 0, 1, 101, -120, -124, C6537cb.f26428k, -50, 113, 24, -96, 0, 47, -65, 28, 49, -61, 39, 93, 120};

    /* renamed from: A0 */
    private boolean f9115A0;

    /* renamed from: B */
    private C2521v0 f9116B;

    /* renamed from: B0 */
    private boolean f9117B0;

    /* renamed from: C */
    private C2521v0 f9118C;

    /* renamed from: C0 */
    private boolean f9119C0;

    /* renamed from: D */
    private AbstractC1841v f9120D;

    /* renamed from: D0 */
    private boolean f9121D0;

    /* renamed from: E0 */
    private boolean f9122E0;

    /* renamed from: F0 */
    private C2432p0 f9123F0;

    /* renamed from: G */
    private AbstractC1841v f9124G;

    /* renamed from: G0 */
    protected C1764d f9125G0;

    /* renamed from: H */
    private MediaCrypto f9126H;

    /* renamed from: I */
    private boolean f9128I;

    /* renamed from: J0 */
    private int f9131J0;

    /* renamed from: M */
    private AbstractC2087q f9134M;

    /* renamed from: N */
    private C2521v0 f9135N;

    /* renamed from: O */
    private MediaFormat f9136O;

    /* renamed from: P */
    private boolean f9137P;

    /* renamed from: Q */
    private float f9138Q;

    /* renamed from: R */
    private ArrayDeque<C2091s> f9139R;

    /* renamed from: S */
    private C2093a f9140S;

    /* renamed from: T */
    private C2091s f9141T;

    /* renamed from: U */
    private int f9142U;

    /* renamed from: V */
    private boolean f9143V;

    /* renamed from: W */
    private boolean f9144W;

    /* renamed from: X */
    private boolean f9145X;

    /* renamed from: Y */
    private boolean f9146Y;

    /* renamed from: Z */
    private boolean f9147Z;

    /* renamed from: a0 */
    private boolean f9148a0;

    /* renamed from: b0 */
    private boolean f9149b0;

    /* renamed from: c0 */
    private boolean f9150c0;

    /* renamed from: d0 */
    private boolean f9151d0;

    /* renamed from: e0 */
    private boolean f9152e0;

    /* renamed from: f0 */
    private C2086p f9153f0;

    /* renamed from: g0 */
    private long f9154g0;

    /* renamed from: h0 */
    private int f9155h0;

    /* renamed from: i0 */
    private int f9156i0;

    /* renamed from: j0 */
    private ByteBuffer f9157j0;

    /* renamed from: k0 */
    private boolean f9158k0;

    /* renamed from: l0 */
    private boolean f9159l0;

    /* renamed from: m0 */
    private boolean f9160m0;

    /* renamed from: n */
    private final AbstractC2087q.AbstractC2088a f9161n;

    /* renamed from: n0 */
    private boolean f9162n0;

    /* renamed from: o */
    private final AbstractC2094u f9163o;

    /* renamed from: o0 */
    private boolean f9164o0;

    /* renamed from: p */
    private final boolean f9165p;

    /* renamed from: p0 */
    private boolean f9166p0;

    /* renamed from: q */
    private final float f9167q;

    /* renamed from: q0 */
    private int f9168q0;

    /* renamed from: r0 */
    private int f9170r0;

    /* renamed from: s0 */
    private int f9172s0;

    /* renamed from: t0 */
    private boolean f9174t0;

    /* renamed from: u */
    private final C2085o f9175u;

    /* renamed from: u0 */
    private boolean f9176u0;

    /* renamed from: v0 */
    private boolean f9178v0;

    /* renamed from: w0 */
    private long f9180w0;

    /* renamed from: x0 */
    private long f9182x0;

    /* renamed from: y0 */
    private boolean f9184y0;

    /* renamed from: z0 */
    private boolean f9186z0;

    /* renamed from: r */
    private final C1766f f9169r = C1766f.m19827s();

    /* renamed from: s */
    private final C1766f f9171s = new C1766f(0);

    /* renamed from: t */
    private final C1766f f9173t = new C1766f(2);

    /* renamed from: v */
    private final C2465l0<C2521v0> f9177v = new C2465l0<>();

    /* renamed from: w */
    private final ArrayList<Long> f9179w = new ArrayList<>();

    /* renamed from: x */
    private final MediaCodec.BufferInfo f9181x = new MediaCodec.BufferInfo();

    /* renamed from: K */
    private float f9132K = 1.0f;

    /* renamed from: L */
    private float f9133L = 1.0f;

    /* renamed from: J */
    private long f9130J = -9223372036854775807L;

    /* renamed from: y */
    private final long[] f9183y = new long[10];

    /* renamed from: z */
    private final long[] f9185z = new long[10];

    /* renamed from: A */
    private final long[] f9114A = new long[10];

    /* renamed from: H0 */
    private long f9127H0 = -9223372036854775807L;

    /* renamed from: I0 */
    private long f9129I0 = -9223372036854775807L;

    /* renamed from: c.i.a.a.j2.t$a */
    /* loaded from: classes.dex */
    public static class C2093a extends Exception {

        /* renamed from: a */
        public final String f9187a;

        /* renamed from: b */
        public final boolean f9188b;

        /* renamed from: c */
        public final C2091s f9189c;

        /* renamed from: d */
        public final String f9190d;

        /* renamed from: e */
        public final C2093a f9191e;

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public C2093a(C2521v0 c2521v0, Throwable th, boolean z, int i) {
            this(r2.toString(), th, c2521v0.f10668l, z, null, m18730b(i), null);
            String valueOf = String.valueOf(c2521v0);
            StringBuilder sb = new StringBuilder(valueOf.length() + 36);
            sb.append("Decoder init failed: [");
            sb.append(i);
            sb.append("], ");
            sb.append(valueOf);
        }

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public C2093a(C2521v0 c2521v0, Throwable th, boolean z, C2091s c2091s) {
            this(r3.toString(), th, c2521v0.f10668l, z, c2091s, C2476p0.f10472a >= 21 ? m18728d(th) : null, null);
            String str = c2091s.f9102a;
            String valueOf = String.valueOf(c2521v0);
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 23 + valueOf.length());
            sb.append("Decoder init failed: ");
            sb.append(str);
            sb.append(", ");
            sb.append(valueOf);
        }

        private C2093a(String str, Throwable th, String str2, boolean z, C2091s c2091s, String str3, C2093a c2093a) {
            super(str, th);
            this.f9187a = str2;
            this.f9188b = z;
            this.f9189c = c2091s;
            this.f9190d = str3;
            this.f9191e = c2093a;
        }

        /* renamed from: b */
        private static String m18730b(int i) {
            String str = i < 0 ? "neg_" : "";
            int abs = Math.abs(i);
            StringBuilder sb = new StringBuilder(str.length() + 71);
            sb.append("com.google.android.exoplayer2.mediacodec.MediaCodecRenderer_");
            sb.append(str);
            sb.append(abs);
            return sb.toString();
        }

        /* renamed from: c */
        public C2093a m18729c(C2093a c2093a) {
            return new C2093a(getMessage(), getCause(), this.f9187a, this.f9188b, this.f9189c, this.f9190d, c2093a);
        }

        /* renamed from: d */
        private static String m18728d(Throwable th) {
            if (th instanceof MediaCodec.CodecException) {
                return ((MediaCodec.CodecException) th).getDiagnosticInfo();
            }
            return null;
        }
    }

    public AbstractC2092t(int i, AbstractC2087q.AbstractC2088a abstractC2088a, AbstractC2094u abstractC2094u, boolean z, float f) {
        super(i);
        this.f9161n = abstractC2088a;
        this.f9163o = (AbstractC2094u) C2445f.m17560e(abstractC2094u);
        this.f9165p = z;
        this.f9167q = f;
        C2085o c2085o = new C2085o();
        this.f9175u = c2085o;
        c2085o.m19831o(0);
        c2085o.f7729c.order(ByteOrder.nativeOrder());
        m18766X0();
    }

    /* renamed from: A0 */
    private void m18791A0(C2091s c2091s, MediaCrypto mediaCrypto) {
        long elapsedRealtime;
        AbstractC2087q mo18659a;
        String str = c2091s.f9102a;
        int i = C2476p0.f10472a;
        float mo10838r0 = i < 23 ? -1.0f : mo10838r0(this.f9133L, this.f9116B, m19610B());
        float f = mo10838r0 <= this.f9167q ? -1.0f : mo10838r0;
        AbstractC2087q abstractC2087q = null;
        try {
            elapsedRealtime = SystemClock.elapsedRealtime();
            String valueOf = String.valueOf(str);
            C2472n0.m17467a(valueOf.length() != 0 ? "createCodec:".concat(valueOf) : new String("createCodec:"));
            MediaCodec createByCodecName = MediaCodec.createByCodecName(str);
            mo18659a = (!this.f9119C0 || i < 23) ? this.f9161n.mo18659a(createByCodecName) : new C2078l.C2080b(getTrackType(), this.f9121D0, this.f9122E0).mo18659a(createByCodecName);
        } catch (Exception e) {
            e = e;
        }
        try {
            C2472n0.m17465c();
            C2472n0.m17467a("configureCodec");
            mo10852Y(c2091s, mo18659a, this.f9116B, mediaCrypto, f);
            C2472n0.m17465c();
            C2472n0.m17467a("startCodec");
            mo18659a.start();
            C2472n0.m17465c();
            long elapsedRealtime2 = SystemClock.elapsedRealtime();
            this.f9134M = mo18659a;
            this.f9141T = c2091s;
            this.f9138Q = f;
            this.f9135N = this.f9116B;
            this.f9142U = m18781P(str);
            this.f9143V = m18779Q(str, this.f9135N);
            this.f9144W = m18770V(str);
            this.f9145X = m18767X(str);
            this.f9146Y = m18776S(str);
            this.f9147Z = m18774T(str);
            this.f9148a0 = m18778R(str);
            this.f9149b0 = m18768W(str, this.f9135N);
            this.f9152e0 = m18772U(c2091s) || mo10840q0();
            if ("c2.android.mp3.decoder".equals(c2091s.f9102a)) {
                this.f9153f0 = new C2086p();
            }
            if (getState() == 2) {
                this.f9154g0 = SystemClock.elapsedRealtime() + 1000;
            }
            this.f9125G0.f7717a++;
            mo10878I0(str, elapsedRealtime2, elapsedRealtime2 - elapsedRealtime);
        } catch (Exception e2) {
            e = e2;
            abstractC2087q = mo18659a;
            if (abstractC2087q != null) {
                abstractC2087q.release();
            }
            throw e;
        }
    }

    /* renamed from: B0 */
    private boolean m18790B0(long j) {
        int size = this.f9179w.size();
        for (int i = 0; i < size; i++) {
            if (this.f9179w.get(i).longValue() == j) {
                this.f9179w.remove(i);
                return true;
            }
        }
        return false;
    }

    /* renamed from: C0 */
    private static boolean m18789C0(IllegalStateException illegalStateException) {
        if (C2476p0.f10472a < 21 || !m18788D0(illegalStateException)) {
            StackTraceElement[] stackTrace = illegalStateException.getStackTrace();
            return stackTrace.length > 0 && stackTrace[0].getClassName().equals("android.media.MediaCodec");
        }
        return true;
    }

    /* renamed from: D0 */
    private static boolean m18788D0(IllegalStateException illegalStateException) {
        return illegalStateException instanceof MediaCodec.CodecException;
    }

    /* renamed from: G0 */
    private void m18785G0(MediaCrypto mediaCrypto, boolean z) {
        if (this.f9139R == null) {
            try {
                List<C2091s> m18740n0 = m18740n0(z);
                ArrayDeque<C2091s> arrayDeque = new ArrayDeque<>();
                this.f9139R = arrayDeque;
                if (this.f9165p) {
                    arrayDeque.addAll(m18740n0);
                } else if (!m18740n0.isEmpty()) {
                    this.f9139R.add(m18740n0.get(0));
                }
                this.f9140S = null;
            } catch (C2095v.C2098c e) {
                throw new C2093a(this.f9116B, e, z, -49998);
            }
        }
        if (!this.f9139R.isEmpty()) {
            while (this.f9134M == null) {
                C2091s peekFirst = this.f9139R.peekFirst();
                if (!mo10848f1(peekFirst)) {
                    return;
                }
                try {
                    m18791A0(peekFirst, mediaCrypto);
                } catch (Exception e2) {
                    String valueOf = String.valueOf(peekFirst);
                    StringBuilder sb = new StringBuilder(valueOf.length() + 30);
                    sb.append("Failed to initialize decoder: ");
                    sb.append(valueOf);
                    C2485u.m17295i("MediaCodecRenderer", sb.toString(), e2);
                    this.f9139R.removeFirst();
                    C2093a c2093a = new C2093a(this.f9116B, e2, z, peekFirst);
                    if (this.f9140S == null) {
                        this.f9140S = c2093a;
                    } else {
                        this.f9140S = this.f9140S.m18729c(c2093a);
                    }
                    if (this.f9139R.isEmpty()) {
                        throw this.f9140S;
                    }
                }
            }
            this.f9139R = null;
            return;
        }
        throw new C2093a(this.f9116B, (Throwable) null, z, -49999);
    }

    /* renamed from: H0 */
    private boolean m18784H0(C1800e0 c1800e0, C2521v0 c2521v0) {
        if (c1800e0.f7814d) {
            return false;
        }
        try {
            MediaCrypto mediaCrypto = new MediaCrypto(c1800e0.f7812b, c1800e0.f7813c);
            try {
                return mediaCrypto.requiresSecureDecoderComponent(c2521v0.f10668l);
            } finally {
                mediaCrypto.release();
            }
        } catch (MediaCryptoException unused) {
            return true;
        }
    }

    /* renamed from: M */
    private void m18783M() {
        C2445f.m17559f(!this.f9184y0);
        C2526w0 m19603z = m19603z();
        this.f9173t.mo18113f();
        do {
            this.f9173t.mo18113f();
            int m19608K = m19608K(m19603z, this.f9173t, false);
            if (m19608K == -5) {
                mo10874K0(m19603z);
                return;
            } else if (m19608K != -4) {
                if (m19608K != -3) {
                    throw new IllegalStateException();
                }
                return;
            } else if (this.f9173t.m19843k()) {
                this.f9184y0 = true;
                return;
            } else {
                if (this.f9115A0) {
                    C2521v0 c2521v0 = (C2521v0) C2445f.m17560e(this.f9116B);
                    this.f9118C = c2521v0;
                    mo10872L0(c2521v0, null);
                    this.f9115A0 = false;
                }
                this.f9173t.m19830p();
            }
        } while (this.f9175u.m18828u(this.f9173t));
        this.f9162n0 = true;
    }

    /* renamed from: N */
    private boolean m18782N(long j, long j2) {
        C2445f.m17559f(!this.f9186z0);
        if (this.f9175u.m18823z()) {
            C2085o c2085o = this.f9175u;
            if (!mo10862Q0(j, j2, null, c2085o.f7729c, this.f9156i0, 0, c2085o.m18824y(), this.f9175u.m18826w(), this.f9175u.m19844j(), this.f9175u.m19843k(), this.f9118C)) {
                return false;
            }
            mo10870M0(this.f9175u.m18825x());
            this.f9175u.mo18113f();
        }
        if (this.f9184y0) {
            this.f9186z0 = true;
            return false;
        }
        if (this.f9162n0) {
            C2445f.m17559f(this.f9175u.m18828u(this.f9173t));
            this.f9162n0 = false;
        }
        if (this.f9164o0) {
            if (this.f9175u.m18823z()) {
                return true;
            }
            m18763a0();
            this.f9164o0 = false;
            m18786F0();
            if (!this.f9160m0) {
                return false;
            }
        }
        m18783M();
        if (this.f9175u.m18823z()) {
            this.f9175u.m19830p();
        }
        return this.f9175u.m18823z() || this.f9184y0 || this.f9164o0;
    }

    /* renamed from: P */
    private int m18781P(String str) {
        int i = C2476p0.f10472a;
        if (i <= 25 && "OMX.Exynos.avc.dec.secure".equals(str)) {
            String str2 = C2476p0.f10475d;
            if (str2.startsWith("SM-T585") || str2.startsWith("SM-A510") || str2.startsWith("SM-A520") || str2.startsWith("SM-J700")) {
                return 2;
            }
        }
        if (i < 24) {
            if (!"OMX.Nvidia.h264.decode".equals(str) && !"OMX.Nvidia.h264.decode.secure".equals(str)) {
                return 0;
            }
            String str3 = C2476p0.f10473b;
            return ("flounder".equals(str3) || "flounder_lte".equals(str3) || "grouper".equals(str3) || "tilapia".equals(str3)) ? 1 : 0;
        }
        return 0;
    }

    @TargetApi(23)
    /* renamed from: P0 */
    private void m18780P0() {
        int i = this.f9172s0;
        if (i == 1) {
            m18745k0();
        } else if (i == 2) {
            m18745k0();
            m18744k1();
        } else if (i == 3) {
            m18773T0();
        } else {
            this.f9186z0 = true;
            mo18769V0();
        }
    }

    /* renamed from: Q */
    private static boolean m18779Q(String str, C2521v0 c2521v0) {
        return C2476p0.f10472a < 21 && c2521v0.f10670n.isEmpty() && "OMX.MTK.VIDEO.DECODER.AVC".equals(str);
    }

    /* renamed from: R */
    private static boolean m18778R(String str) {
        if (C2476p0.f10472a < 21 && "OMX.SEC.mp3.dec".equals(str) && "samsung".equals(C2476p0.f10474c)) {
            String str2 = C2476p0.f10473b;
            if (str2.startsWith("baffin") || str2.startsWith("grand") || str2.startsWith("fortuna") || str2.startsWith("gprimelte") || str2.startsWith("j2y18lte") || str2.startsWith("ms01")) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: R0 */
    private void m18777R0() {
        this.f9178v0 = true;
        MediaFormat mo18673c = this.f9134M.mo18673c();
        if (this.f9142U != 0 && mo18673c.getInteger("width") == 32 && mo18673c.getInteger("height") == 32) {
            this.f9151d0 = true;
            return;
        }
        if (this.f9149b0) {
            mo18673c.setInteger("channel-count", 1);
        }
        this.f9136O = mo18673c;
        this.f9137P = true;
    }

    /* renamed from: S */
    private static boolean m18776S(String str) {
        int i = C2476p0.f10472a;
        if (i > 23 || !"OMX.google.vorbis.decoder".equals(str)) {
            if (i <= 19) {
                String str2 = C2476p0.f10473b;
                if (("hb2000".equals(str2) || "stvm8".equals(str2)) && ("OMX.amlogic.avc.decoder.awesome".equals(str) || "OMX.amlogic.avc.decoder.awesome.secure".equals(str))) {
                }
            }
            return false;
        }
        return true;
    }

    /* renamed from: S0 */
    private boolean m18775S0(boolean z) {
        C2526w0 m19603z = m19603z();
        this.f9169r.mo18113f();
        int m19608K = m19608K(m19603z, this.f9169r, z);
        if (m19608K == -5) {
            mo10874K0(m19603z);
            return true;
        } else if (m19608K != -4 || !this.f9169r.m19843k()) {
            return false;
        } else {
            this.f9184y0 = true;
            m18780P0();
            return false;
        }
    }

    /* renamed from: T */
    private static boolean m18774T(String str) {
        return C2476p0.f10472a == 21 && "OMX.google.aac.decoder".equals(str);
    }

    /* renamed from: T0 */
    private void m18773T0() {
        m18771U0();
        m18786F0();
    }

    /* renamed from: U */
    private static boolean m18772U(C2091s c2091s) {
        String str = c2091s.f9102a;
        int i = C2476p0.f10472a;
        return (i <= 25 && "OMX.rk.video_decoder.avc".equals(str)) || (i <= 17 && "OMX.allwinner.video.decoder.avc".equals(str)) || ((i <= 29 && ("OMX.broadcom.video_decoder.tunnel".equals(str) || "OMX.broadcom.video_decoder.tunnel.secure".equals(str))) || ("Amazon".equals(C2476p0.f10474c) && "AFTS".equals(C2476p0.f10475d) && c2091s.f9108g));
    }

    /* renamed from: V */
    private static boolean m18770V(String str) {
        int i = C2476p0.f10472a;
        return i < 18 || (i == 18 && ("OMX.SEC.avc.dec".equals(str) || "OMX.SEC.avc.dec.secure".equals(str))) || (i == 19 && C2476p0.f10475d.startsWith("SM-G800") && ("OMX.Exynos.avc.dec".equals(str) || "OMX.Exynos.avc.dec.secure".equals(str)));
    }

    /* renamed from: W */
    private static boolean m18768W(String str, C2521v0 c2521v0) {
        return C2476p0.f10472a <= 18 && c2521v0.f10681y == 1 && "OMX.MTK.AUDIO.DECODER.MP3".equals(str);
    }

    /* renamed from: X */
    private static boolean m18767X(String str) {
        return C2476p0.f10472a == 29 && "c2.android.aac.decoder".equals(str);
    }

    /* renamed from: Y0 */
    private void m18765Y0() {
        this.f9155h0 = -1;
        this.f9171s.f7729c = null;
    }

    /* renamed from: Z0 */
    private void m18764Z0() {
        this.f9156i0 = -1;
        this.f9157j0 = null;
    }

    /* renamed from: a0 */
    private void m18763a0() {
        this.f9164o0 = false;
        this.f9175u.mo18113f();
        this.f9173t.mo18113f();
        this.f9162n0 = false;
        this.f9160m0 = false;
    }

    /* renamed from: a1 */
    private void m18762a1(AbstractC1841v abstractC1841v) {
        C1840u.m19645a(this.f9120D, abstractC1841v);
        this.f9120D = abstractC1841v;
    }

    /* renamed from: b0 */
    private boolean m18761b0() {
        if (this.f9174t0) {
            this.f9170r0 = 1;
            if (this.f9144W || this.f9146Y) {
                this.f9172s0 = 3;
                return false;
            }
            this.f9172s0 = 1;
        }
        return true;
    }

    /* renamed from: c0 */
    private void m18759c0() {
        if (!this.f9174t0) {
            m18773T0();
            return;
        }
        this.f9170r0 = 1;
        this.f9172s0 = 3;
    }

    @TargetApi(23)
    /* renamed from: d0 */
    private boolean m18757d0() {
        if (this.f9174t0) {
            this.f9170r0 = 1;
            if (this.f9144W || this.f9146Y) {
                this.f9172s0 = 3;
                return false;
            }
            this.f9172s0 = 2;
        } else {
            m18744k1();
        }
        return true;
    }

    /* renamed from: d1 */
    private void m18756d1(AbstractC1841v abstractC1841v) {
        C1840u.m19645a(this.f9124G, abstractC1841v);
        this.f9124G = abstractC1841v;
    }

    /* renamed from: e0 */
    private boolean m18755e0(long j, long j2) {
        boolean z;
        boolean mo10862Q0;
        int mo18669g;
        if (!m18733y0()) {
            if (!this.f9147Z || !this.f9176u0) {
                mo18669g = this.f9134M.mo18669g(this.f9181x);
            } else {
                try {
                    mo18669g = this.f9134M.mo18669g(this.f9181x);
                } catch (IllegalStateException unused) {
                    m18780P0();
                    if (this.f9186z0) {
                        m18771U0();
                    }
                    return false;
                }
            }
            if (mo18669g < 0) {
                if (mo18669g == -2) {
                    m18777R0();
                    return true;
                }
                if (this.f9152e0 && (this.f9184y0 || this.f9170r0 == 2)) {
                    m18780P0();
                }
                return false;
            } else if (this.f9151d0) {
                this.f9151d0 = false;
                this.f9134M.mo18667i(mo18669g, false);
                return true;
            } else {
                MediaCodec.BufferInfo bufferInfo = this.f9181x;
                if (bufferInfo.size == 0 && (bufferInfo.flags & 4) != 0) {
                    m18780P0();
                    return false;
                }
                this.f9156i0 = mo18669g;
                ByteBuffer mo18662n = this.f9134M.mo18662n(mo18669g);
                this.f9157j0 = mo18662n;
                if (mo18662n != null) {
                    mo18662n.position(this.f9181x.offset);
                    ByteBuffer byteBuffer = this.f9157j0;
                    MediaCodec.BufferInfo bufferInfo2 = this.f9181x;
                    byteBuffer.limit(bufferInfo2.offset + bufferInfo2.size);
                }
                if (this.f9148a0) {
                    MediaCodec.BufferInfo bufferInfo3 = this.f9181x;
                    if (bufferInfo3.presentationTimeUs == 0 && (bufferInfo3.flags & 4) != 0) {
                        long j3 = this.f9180w0;
                        if (j3 != -9223372036854775807L) {
                            bufferInfo3.presentationTimeUs = j3;
                        }
                    }
                }
                this.f9158k0 = m18790B0(this.f9181x.presentationTimeUs);
                long j4 = this.f9182x0;
                long j5 = this.f9181x.presentationTimeUs;
                this.f9159l0 = j4 == j5;
                m18742l1(j5);
            }
        }
        if (!this.f9147Z || !this.f9176u0) {
            z = false;
            AbstractC2087q abstractC2087q = this.f9134M;
            ByteBuffer byteBuffer2 = this.f9157j0;
            int i = this.f9156i0;
            MediaCodec.BufferInfo bufferInfo4 = this.f9181x;
            mo10862Q0 = mo10862Q0(j, j2, abstractC2087q, byteBuffer2, i, bufferInfo4.flags, 1, bufferInfo4.presentationTimeUs, this.f9158k0, this.f9159l0, this.f9118C);
        } else {
            try {
                AbstractC2087q abstractC2087q2 = this.f9134M;
                ByteBuffer byteBuffer3 = this.f9157j0;
                int i2 = this.f9156i0;
                MediaCodec.BufferInfo bufferInfo5 = this.f9181x;
                z = false;
                try {
                    mo10862Q0 = mo10862Q0(j, j2, abstractC2087q2, byteBuffer3, i2, bufferInfo5.flags, 1, bufferInfo5.presentationTimeUs, this.f9158k0, this.f9159l0, this.f9118C);
                } catch (IllegalStateException unused2) {
                    m18780P0();
                    if (this.f9186z0) {
                        m18771U0();
                    }
                    return z;
                }
            } catch (IllegalStateException unused3) {
                z = false;
            }
        }
        if (mo10862Q0) {
            mo10870M0(this.f9181x.presentationTimeUs);
            boolean z2 = (this.f9181x.flags & 4) != 0;
            m18764Z0();
            if (!z2) {
                return true;
            }
            m18780P0();
        }
        return z;
    }

    /* renamed from: e1 */
    private boolean m18754e1(long j) {
        return this.f9130J == -9223372036854775807L || SystemClock.elapsedRealtime() - j < this.f9130J;
    }

    /* renamed from: f0 */
    private boolean m18753f0(C2091s c2091s, C2521v0 c2521v0, AbstractC1841v abstractC1841v, AbstractC1841v abstractC1841v2) {
        C1800e0 m18736u0;
        if (abstractC1841v == abstractC1841v2) {
            return false;
        }
        if (abstractC1841v2 == null || abstractC1841v == null || C2476p0.f10472a < 23) {
            return true;
        }
        UUID uuid = C1856i0.f7953e;
        if (uuid.equals(abstractC1841v.mo19642c()) || uuid.equals(abstractC1841v2.mo19642c()) || (m18736u0 = m18736u0(abstractC1841v2)) == null) {
            return true;
        }
        return !c2091s.f9108g && m18784H0(m18736u0, c2521v0);
    }

    /* renamed from: i1 */
    public static boolean m18748i1(C2521v0 c2521v0) {
        Class<? extends AbstractC1792c0> cls = c2521v0.f10655G;
        return cls == null || C1800e0.class.equals(cls);
    }

    /* renamed from: j0 */
    private boolean m18747j0() {
        AbstractC2087q abstractC2087q = this.f9134M;
        if (abstractC2087q == null || this.f9170r0 == 2 || this.f9184y0) {
            return false;
        }
        if (this.f9155h0 < 0) {
            int mo18670f = abstractC2087q.mo18670f();
            this.f9155h0 = mo18670f;
            if (mo18670f < 0) {
                return false;
            }
            this.f9171s.f7729c = this.f9134M.mo18665k(mo18670f);
            this.f9171s.mo18113f();
        }
        if (this.f9170r0 == 1) {
            if (!this.f9152e0) {
                this.f9176u0 = true;
                this.f9134M.mo18663m(this.f9155h0, 0, 0, 0L, 4);
                m18765Y0();
            }
            this.f9170r0 = 2;
            return false;
        } else if (this.f9150c0) {
            this.f9150c0 = false;
            ByteBuffer byteBuffer = this.f9171s.f7729c;
            byte[] bArr = f9113m;
            byteBuffer.put(bArr);
            this.f9134M.mo18663m(this.f9155h0, 0, bArr.length, 0L, 0);
            m18765Y0();
            this.f9174t0 = true;
            return true;
        } else {
            if (this.f9168q0 == 1) {
                for (int i = 0; i < this.f9135N.f10670n.size(); i++) {
                    this.f9171s.f7729c.put(this.f9135N.f10670n.get(i));
                }
                this.f9168q0 = 2;
            }
            int position = this.f9171s.f7729c.position();
            C2526w0 m19603z = m19603z();
            int m19608K = m19608K(m19603z, this.f9171s, false);
            if (mo17250f()) {
                this.f9182x0 = this.f9180w0;
            }
            if (m19608K == -3) {
                return false;
            }
            if (m19608K == -5) {
                if (this.f9168q0 == 2) {
                    this.f9171s.mo18113f();
                    this.f9168q0 = 1;
                }
                mo10874K0(m19603z);
                return true;
            } else if (this.f9171s.m19843k()) {
                if (this.f9168q0 == 2) {
                    this.f9171s.mo18113f();
                    this.f9168q0 = 1;
                }
                this.f9184y0 = true;
                if (!this.f9174t0) {
                    m18780P0();
                    return false;
                }
                try {
                    if (!this.f9152e0) {
                        this.f9176u0 = true;
                        this.f9134M.mo18663m(this.f9155h0, 0, 0, 0L, 4);
                        m18765Y0();
                    }
                    return false;
                } catch (MediaCodec.CryptoException e) {
                    throw m19606w(e, this.f9116B);
                }
            } else if (!this.f9174t0 && !this.f9171s.m19842l()) {
                this.f9171s.mo18113f();
                if (this.f9168q0 == 2) {
                    this.f9168q0 = 1;
                }
                return true;
            } else {
                boolean m19829q = this.f9171s.m19829q();
                if (m19829q) {
                    this.f9171s.f7728b.m19839b(position);
                }
                if (this.f9143V && !m19829q) {
                    C2492z.m17261b(this.f9171s.f7729c);
                    if (this.f9171s.f7729c.position() == 0) {
                        return true;
                    }
                    this.f9143V = false;
                }
                C1766f c1766f = this.f9171s;
                long j = c1766f.f7731e;
                C2086p c2086p = this.f9153f0;
                if (c2086p != null) {
                    j = c2086p.m18820c(this.f9116B, c1766f);
                }
                long j2 = j;
                if (this.f9171s.m19844j()) {
                    this.f9179w.add(Long.valueOf(j2));
                }
                if (this.f9115A0) {
                    this.f9177v.m17503a(j2, this.f9116B);
                    this.f9115A0 = false;
                }
                C2086p c2086p2 = this.f9153f0;
                long j3 = this.f9180w0;
                this.f9180w0 = c2086p2 != null ? Math.max(j3, this.f9171s.f7731e) : Math.max(j3, j2);
                this.f9171s.m19830p();
                if (this.f9171s.m19845i()) {
                    mo10830x0(this.f9171s);
                }
                mo10865O0(this.f9171s);
                try {
                    if (m19829q) {
                        this.f9134M.mo18674b(this.f9155h0, 0, this.f9171s.f7728b, j2, 0);
                    } else {
                        this.f9134M.mo18663m(this.f9155h0, 0, this.f9171s.f7729c.limit(), j2, 0);
                    }
                    m18765Y0();
                    this.f9174t0 = true;
                    this.f9168q0 = 0;
                    this.f9125G0.f7719c++;
                    return true;
                } catch (MediaCodec.CryptoException e2) {
                    throw m19606w(e2, this.f9116B);
                }
            }
        }
    }

    /* renamed from: j1 */
    private boolean m18746j1(C2521v0 c2521v0) {
        if (C2476p0.f10472a < 23) {
            return true;
        }
        float mo10838r0 = mo10838r0(this.f9133L, c2521v0, m19610B());
        float f = this.f9138Q;
        if (f == mo10838r0) {
            return true;
        }
        if (mo10838r0 == -1.0f) {
            m18759c0();
            return false;
        } else if (f == -1.0f && mo10838r0 <= this.f9167q) {
            return true;
        } else {
            Bundle bundle = new Bundle();
            bundle.putFloat("operating-rate", mo10838r0);
            this.f9134M.mo18672d(bundle);
            this.f9138Q = mo10838r0;
            return true;
        }
    }

    /* renamed from: k0 */
    private void m18745k0() {
        try {
            this.f9134M.flush();
        } finally {
            mo10855W0();
        }
    }

    /* renamed from: k1 */
    private void m18744k1() {
        try {
            this.f9126H.setMediaDrmSession(m18736u0(this.f9124G).f7813c);
            m18762a1(this.f9124G);
            this.f9170r0 = 0;
            this.f9172s0 = 0;
        } catch (MediaCryptoException e) {
            throw m19606w(e, this.f9116B);
        }
    }

    /* renamed from: n0 */
    private List<C2091s> m18740n0(boolean z) {
        List<C2091s> mo10835t0 = mo10835t0(this.f9163o, this.f9116B, z);
        if (mo10835t0.isEmpty() && z) {
            mo10835t0 = mo10835t0(this.f9163o, this.f9116B, false);
            if (!mo10835t0.isEmpty()) {
                String str = this.f9116B.f10668l;
                String valueOf = String.valueOf(mo10835t0);
                StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 99 + valueOf.length());
                sb.append("Drm session requires secure decoder for ");
                sb.append(str);
                sb.append(", but no secure decoder available. Trying to proceed with ");
                sb.append(valueOf);
                sb.append(".");
                C2485u.m17296h("MediaCodecRenderer", sb.toString());
            }
        }
        return mo10835t0;
    }

    /* renamed from: u0 */
    private C1800e0 m18736u0(AbstractC1841v abstractC1841v) {
        AbstractC1792c0 mo19639f = abstractC1841v.mo19639f();
        if (mo19639f == null || (mo19639f instanceof C1800e0)) {
            return (C1800e0) mo19639f;
        }
        String valueOf = String.valueOf(mo19639f);
        StringBuilder sb = new StringBuilder(valueOf.length() + 42);
        sb.append("Expecting FrameworkMediaCrypto but found: ");
        sb.append(valueOf);
        throw m19606w(new IllegalArgumentException(sb.toString()), this.f9116B);
    }

    /* renamed from: y0 */
    private boolean m18733y0() {
        return this.f9156i0 >= 0;
    }

    /* renamed from: z0 */
    private void m18732z0(C2521v0 c2521v0) {
        m18763a0();
        String str = c2521v0.f10668l;
        if ("audio/mp4a-latm".equals(str) || "audio/mpeg".equals(str) || "audio/opus".equals(str)) {
            this.f9175u.m18829A(32);
        } else {
            this.f9175u.m18829A(1);
        }
        this.f9160m0 = true;
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC1851h0
    /* renamed from: D */
    public void mo10889D() {
        this.f9116B = null;
        this.f9127H0 = -9223372036854775807L;
        this.f9129I0 = -9223372036854775807L;
        this.f9131J0 = 0;
        if (this.f9124G == null && this.f9120D == null) {
            m18741m0();
        } else {
            mo10883G();
        }
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC1851h0
    /* renamed from: E */
    public void mo10887E(boolean z, boolean z2) {
        this.f9125G0 = new C1764d();
    }

    /* renamed from: E0 */
    protected boolean m18787E0() {
        return false;
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC1851h0
    /* renamed from: F */
    public void mo10885F(long j, boolean z) {
        this.f9184y0 = false;
        this.f9186z0 = false;
        this.f9117B0 = false;
        if (this.f9160m0) {
            this.f9175u.mo18113f();
            this.f9173t.mo18113f();
            this.f9162n0 = false;
        } else {
            m18743l0();
        }
        if (this.f9177v.m17492l() > 0) {
            this.f9115A0 = true;
        }
        this.f9177v.m17501c();
        int i = this.f9131J0;
        if (i != 0) {
            this.f9129I0 = this.f9185z[i - 1];
            this.f9127H0 = this.f9183y[i - 1];
            this.f9131J0 = 0;
        }
    }

    /* renamed from: F0 */
    public final void m18786F0() {
        C2521v0 c2521v0;
        if (this.f9134M != null || this.f9160m0 || (c2521v0 = this.f9116B) == null) {
            return;
        }
        if (this.f9124G == null && mo18751g1(c2521v0)) {
            m18732z0(this.f9116B);
            return;
        }
        m18762a1(this.f9124G);
        String str = this.f9116B.f10668l;
        AbstractC1841v abstractC1841v = this.f9120D;
        if (abstractC1841v != null) {
            if (this.f9126H == null) {
                C1800e0 m18736u0 = m18736u0(abstractC1841v);
                if (m18736u0 != null) {
                    try {
                        MediaCrypto mediaCrypto = new MediaCrypto(m18736u0.f7812b, m18736u0.f7813c);
                        this.f9126H = mediaCrypto;
                        this.f9128I = !m18736u0.f7814d && mediaCrypto.requiresSecureDecoderComponent(str);
                    } catch (MediaCryptoException e) {
                        throw m19606w(e, this.f9116B);
                    }
                } else if (this.f9120D.mo19638g() == null) {
                    return;
                }
            }
            if (C1800e0.f7811a) {
                int state = this.f9120D.getState();
                if (state == 1) {
                    throw m19606w(this.f9120D.mo19638g(), this.f9116B);
                }
                if (state != 4) {
                    return;
                }
            }
        }
        try {
            m18785G0(this.f9126H, this.f9128I);
        } catch (C2093a e2) {
            throw m19606w(e2, this.f9116B);
        }
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC1851h0
    /* renamed from: G */
    public void mo10883G() {
        try {
            m18763a0();
            m18771U0();
        } finally {
            m18756d1(null);
        }
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC1851h0
    /* renamed from: H */
    public void mo10881H() {
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC1851h0
    /* renamed from: I */
    public void mo10879I() {
    }

    /* renamed from: I0 */
    protected abstract void mo10878I0(String str, long j, long j2);

    @Override // p063c.p118i.p119a.p120a.AbstractC1851h0
    /* renamed from: J */
    protected void mo10942J(C2521v0[] c2521v0Arr, long j, long j2) {
        boolean z = true;
        if (this.f9129I0 == -9223372036854775807L) {
            if (this.f9127H0 != -9223372036854775807L) {
                z = false;
            }
            C2445f.m17559f(z);
            this.f9127H0 = j;
            this.f9129I0 = j2;
            return;
        }
        int i = this.f9131J0;
        long[] jArr = this.f9185z;
        if (i == jArr.length) {
            long j3 = jArr[i - 1];
            StringBuilder sb = new StringBuilder(65);
            sb.append("Too many stream changes, so dropping offset: ");
            sb.append(j3);
            C2485u.m17296h("MediaCodecRenderer", sb.toString());
        } else {
            this.f9131J0 = i + 1;
        }
        long[] jArr2 = this.f9183y;
        int i2 = this.f9131J0;
        jArr2[i2 - 1] = j;
        this.f9185z[i2 - 1] = j2;
        this.f9114A[i2 - 1] = this.f9180w0;
    }

    /* renamed from: J0 */
    protected abstract void mo10876J0(String str);

    /* JADX WARN: Code restructure failed: missing block: B:36:0x0086, code lost:
        if (m18757d0() == false) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00d5, code lost:
        r7 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00b8, code lost:
        if (m18757d0() == false) goto L37;
     */
    /* renamed from: K0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1768g mo10874K0(C2526w0 c2526w0) {
        int i;
        boolean z = true;
        this.f9115A0 = true;
        C2521v0 c2521v0 = (C2521v0) C2445f.m17560e(c2526w0.f10722b);
        if (c2521v0.f10668l != null) {
            m18756d1(c2526w0.f10721a);
            this.f9116B = c2521v0;
            if (this.f9160m0) {
                this.f9164o0 = true;
                return null;
            }
            AbstractC2087q abstractC2087q = this.f9134M;
            if (abstractC2087q == null) {
                if (!m18787E0()) {
                    this.f9139R = null;
                }
                m18786F0();
                return null;
            }
            C2091s c2091s = this.f9141T;
            C2521v0 c2521v02 = this.f9135N;
            if (m18753f0(c2091s, c2521v0, this.f9120D, this.f9124G)) {
                m18759c0();
                return new C1768g(c2091s.f9102a, c2521v02, c2521v0, 0, 128);
            }
            boolean z2 = this.f9124G != this.f9120D;
            C2445f.m17559f(!z2 || C2476p0.f10472a >= 23);
            C1768g mo10866O = mo10866O(c2091s, c2521v02, c2521v0);
            int i2 = mo10866O.f7740d;
            if (i2 != 0) {
                if (i2 == 1) {
                    if (m18746j1(c2521v0)) {
                        this.f9135N = c2521v0;
                        if (!z2) {
                        }
                    }
                    i = 16;
                } else if (i2 == 2) {
                    if (m18746j1(c2521v0)) {
                        this.f9166p0 = true;
                        this.f9168q0 = 1;
                        int i3 = this.f9142U;
                        if (i3 != 2 && (i3 != 1 || c2521v0.f10673q != c2521v02.f10673q || c2521v0.f10674r != c2521v02.f10674r)) {
                            z = false;
                        }
                        this.f9150c0 = z;
                        this.f9135N = c2521v0;
                        if (z2) {
                        }
                    }
                    i = 16;
                } else if (i2 != 3) {
                    throw new IllegalStateException();
                } else {
                    if (m18746j1(c2521v0)) {
                        this.f9135N = c2521v0;
                        if (z2) {
                        }
                    }
                    i = 16;
                }
                return (mo10866O.f7740d != 0 || (this.f9134M == abstractC2087q && this.f9172s0 != 3)) ? mo10866O : new C1768g(c2091s.f9102a, c2521v02, c2521v0, 0, i);
            }
            m18759c0();
            i = 0;
            if (mo10866O.f7740d != 0) {
            }
        }
        throw m19606w(new IllegalArgumentException(), c2521v0);
    }

    /* renamed from: L0 */
    protected abstract void mo10872L0(C2521v0 c2521v0, MediaFormat mediaFormat);

    /* renamed from: M0 */
    public void mo10870M0(long j) {
        while (true) {
            int i = this.f9131J0;
            if (i == 0 || j < this.f9114A[0]) {
                return;
            }
            long[] jArr = this.f9183y;
            this.f9127H0 = jArr[0];
            this.f9129I0 = this.f9185z[0];
            int i2 = i - 1;
            this.f9131J0 = i2;
            System.arraycopy(jArr, 1, jArr, 0, i2);
            long[] jArr2 = this.f9185z;
            System.arraycopy(jArr2, 1, jArr2, 0, this.f9131J0);
            long[] jArr3 = this.f9114A;
            System.arraycopy(jArr3, 1, jArr3, 0, this.f9131J0);
            mo10868N0();
        }
    }

    /* renamed from: N0 */
    public void mo10868N0() {
    }

    /* renamed from: O */
    protected abstract C1768g mo10866O(C2091s c2091s, C2521v0 c2521v0, C2521v0 c2521v02);

    /* renamed from: O0 */
    protected abstract void mo10865O0(C1766f c1766f);

    /* renamed from: Q0 */
    protected abstract boolean mo10862Q0(long j, long j2, AbstractC2087q abstractC2087q, ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, C2521v0 c2521v0);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [c.i.a.a.g2.v, android.media.MediaCrypto] */
    /* renamed from: U0 */
    public void m18771U0() {
        try {
            AbstractC2087q abstractC2087q = this.f9134M;
            if (abstractC2087q != null) {
                abstractC2087q.release();
                this.f9125G0.f7718b++;
                mo10876J0(this.f9141T.f9102a);
            }
            this.f9134M = null;
            try {
                MediaCrypto mediaCrypto = this.f9126H;
                if (mediaCrypto != null) {
                    mediaCrypto.release();
                }
            } finally {
            }
        } catch (Throwable th) {
            this.f9134M = null;
            try {
                MediaCrypto mediaCrypto2 = this.f9126H;
                if (mediaCrypto2 != null) {
                    mediaCrypto2.release();
                }
                throw th;
            } finally {
            }
        }
    }

    /* renamed from: V0 */
    protected void mo18769V0() {
    }

    /* renamed from: W0 */
    public void mo10855W0() {
        m18765Y0();
        m18764Z0();
        this.f9154g0 = -9223372036854775807L;
        this.f9176u0 = false;
        this.f9174t0 = false;
        this.f9150c0 = false;
        this.f9151d0 = false;
        this.f9158k0 = false;
        this.f9159l0 = false;
        this.f9179w.clear();
        this.f9180w0 = -9223372036854775807L;
        this.f9182x0 = -9223372036854775807L;
        C2086p c2086p = this.f9153f0;
        if (c2086p != null) {
            c2086p.m18821b();
        }
        this.f9170r0 = 0;
        this.f9172s0 = 0;
        this.f9168q0 = this.f9166p0 ? 1 : 0;
    }

    /* renamed from: X0 */
    protected void m18766X0() {
        mo10855W0();
        this.f9123F0 = null;
        this.f9153f0 = null;
        this.f9139R = null;
        this.f9141T = null;
        this.f9135N = null;
        this.f9136O = null;
        this.f9137P = false;
        this.f9178v0 = false;
        this.f9138Q = -1.0f;
        this.f9142U = 0;
        this.f9143V = false;
        this.f9144W = false;
        this.f9145X = false;
        this.f9146Y = false;
        this.f9147Z = false;
        this.f9148a0 = false;
        this.f9149b0 = false;
        this.f9152e0 = false;
        this.f9166p0 = false;
        this.f9168q0 = 0;
        this.f9128I = false;
    }

    /* renamed from: Y */
    protected abstract void mo10852Y(C2091s c2091s, AbstractC2087q abstractC2087q, C2521v0 c2521v0, MediaCrypto mediaCrypto, float f);

    /* renamed from: Z */
    protected C2090r mo10850Z(Throwable th, C2091s c2091s) {
        return new C2090r(th, c2091s);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2513s1
    /* renamed from: a */
    public final int mo10939a(C2521v0 c2521v0) {
        try {
            return mo10847h1(this.f9163o, c2521v0);
        } catch (C2095v.C2098c e) {
            throw m19606w(e, c2521v0);
        }
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2497q1
    /* renamed from: b */
    public boolean mo10938b() {
        return this.f9186z0;
    }

    /* renamed from: b1 */
    public final void m18760b1() {
        this.f9117B0 = true;
    }

    /* renamed from: c1 */
    public final void m18758c1(C2432p0 c2432p0) {
        this.f9123F0 = c2432p0;
    }

    /* renamed from: f1 */
    protected boolean mo10848f1(C2091s c2091s) {
        return true;
    }

    /* renamed from: g0 */
    public void m18752g0(boolean z) {
        this.f9119C0 = z;
    }

    /* renamed from: g1 */
    protected boolean mo18751g1(C2521v0 c2521v0) {
        return false;
    }

    /* renamed from: h0 */
    public void m18750h0(boolean z) {
        this.f9121D0 = z;
    }

    /* renamed from: h1 */
    protected abstract int mo10847h1(AbstractC2094u abstractC2094u, C2521v0 c2521v0);

    /* renamed from: i0 */
    public void m18749i0(boolean z) {
        this.f9122E0 = z;
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2497q1
    public boolean isReady() {
        return this.f9116B != null && (m19609C() || m18733y0() || (this.f9154g0 != -9223372036854775807L && SystemClock.elapsedRealtime() < this.f9154g0));
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC1851h0, p063c.p118i.p119a.p120a.AbstractC2497q1
    /* renamed from: k */
    public void mo10846k(float f, float f2) {
        this.f9132K = f;
        this.f9133L = f2;
        if (this.f9134M == null || this.f9172s0 == 3 || getState() == 0) {
            return;
        }
        m18746j1(this.f9135N);
    }

    /* renamed from: l0 */
    public final boolean m18743l0() {
        boolean m18741m0 = m18741m0();
        if (m18741m0) {
            m18786F0();
        }
        return m18741m0;
    }

    /* renamed from: l1 */
    public final void m18742l1(long j) {
        boolean z;
        C2521v0 m17494j = this.f9177v.m17494j(j);
        if (m17494j == null && this.f9137P) {
            m17494j = this.f9177v.m17495i();
        }
        if (m17494j != null) {
            this.f9118C = m17494j;
            z = true;
        } else {
            z = false;
        }
        if (z || (this.f9137P && this.f9118C != null)) {
            mo10872L0(this.f9118C, this.f9136O);
            this.f9137P = false;
        }
    }

    /* renamed from: m0 */
    protected boolean m18741m0() {
        if (this.f9134M == null) {
            return false;
        }
        if (this.f9172s0 == 3 || this.f9144W || ((this.f9145X && !this.f9178v0) || (this.f9146Y && this.f9176u0))) {
            m18771U0();
            return true;
        }
        m18745k0();
        return false;
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC1851h0, p063c.p118i.p119a.p120a.AbstractC2513s1
    /* renamed from: n */
    public final int mo17055n() {
        return 8;
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2497q1
    /* renamed from: o */
    public void mo10937o(long j, long j2) {
        if (this.f9117B0) {
            this.f9117B0 = false;
            m18780P0();
        }
        C2432p0 c2432p0 = this.f9123F0;
        if (c2432p0 != null) {
            this.f9123F0 = null;
            throw c2432p0;
        }
        try {
            if (this.f9186z0) {
                mo18769V0();
            } else if (this.f9116B == null && !m18775S0(true)) {
            } else {
                m18786F0();
                if (this.f9160m0) {
                    C2472n0.m17467a("bypassRender");
                    while (m18782N(j, j2)) {
                    }
                } else if (this.f9134M == null) {
                    this.f9125G0.f7720d += m19607L(j);
                    m18775S0(false);
                    this.f9125G0.m19833c();
                } else {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    C2472n0.m17467a("drainAndFeed");
                    while (m18755e0(j, j2) && m18754e1(elapsedRealtime)) {
                    }
                    while (m18747j0() && m18754e1(elapsedRealtime)) {
                    }
                }
                C2472n0.m17465c();
                this.f9125G0.m19833c();
            }
        } catch (IllegalStateException e) {
            if (!m18789C0(e)) {
                throw e;
            }
            throw m19606w(mo10850Z(e, m18738p0()), this.f9116B);
        }
    }

    /* renamed from: o0 */
    public final AbstractC2087q m18739o0() {
        return this.f9134M;
    }

    /* renamed from: p0 */
    public final C2091s m18738p0() {
        return this.f9141T;
    }

    /* renamed from: q0 */
    protected boolean mo10840q0() {
        return false;
    }

    /* renamed from: r0 */
    protected abstract float mo10838r0(float f, C2521v0 c2521v0, C2521v0[] c2521v0Arr);

    /* renamed from: s0 */
    public final MediaFormat m18737s0() {
        return this.f9136O;
    }

    /* renamed from: t0 */
    protected abstract List<C2091s> mo10835t0(AbstractC2094u abstractC2094u, C2521v0 c2521v0, boolean z);

    /* renamed from: v0 */
    public final long m18735v0() {
        return this.f9129I0;
    }

    /* renamed from: w0 */
    public float m18734w0() {
        return this.f9132K;
    }

    /* renamed from: x0 */
    protected void mo10830x0(C1766f c1766f) {
    }
}
