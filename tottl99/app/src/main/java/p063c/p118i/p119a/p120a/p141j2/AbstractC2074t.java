package p063c.p118i.p119a.p120a.p141j2;

import android.annotation.TargetApi;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaCryptoException;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.SystemClock;
import com.umeng.analytics.pro.C6510cb;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import p063c.p118i.p119a.p120a.AbstractC1833h0;
import p063c.p118i.p119a.p120a.C1838i0;
import p063c.p118i.p119a.p120a.C2414p0;
import p063c.p118i.p119a.p120a.C2503v0;
import p063c.p118i.p119a.p120a.C2508w0;
import p063c.p118i.p119a.p120a.p124e2.C1746d;
import p063c.p118i.p119a.p120a.p124e2.C1748f;
import p063c.p118i.p119a.p120a.p124e2.C1750g;
import p063c.p118i.p119a.p120a.p126g2.AbstractC1774c0;
import p063c.p118i.p119a.p120a.p126g2.AbstractC1823v;
import p063c.p118i.p119a.p120a.p126g2.C1782e0;
import p063c.p118i.p119a.p120a.p126g2.C1822u;
import p063c.p118i.p119a.p120a.p141j2.AbstractC2069q;
import p063c.p118i.p119a.p120a.p141j2.C2060l;
import p063c.p118i.p119a.p120a.p141j2.C2077v;
import p063c.p118i.p119a.p120a.p165p2.C2427f;
import p063c.p118i.p119a.p120a.p165p2.C2447l0;
import p063c.p118i.p119a.p120a.p165p2.C2454n0;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;
import p063c.p118i.p119a.p120a.p165p2.C2467u;
import p063c.p118i.p119a.p120a.p165p2.C2474z;

/* renamed from: c.i.a.a.j2.t */
/* loaded from: classes.dex */
public abstract class AbstractC2074t extends AbstractC1833h0 {

    /* renamed from: m */
    private static final byte[] f9107m = {0, 0, 1, 103, 66, -64, 11, -38, 37, -112, 0, 0, 1, 104, -50, C6510cb.f24269m, 19, 32, 0, 0, 1, 101, -120, -124, C6510cb.f24267k, -50, 113, 24, -96, 0, 47, -65, 28, 49, -61, 39, 93, 120};

    /* renamed from: A0 */
    private boolean f9109A0;

    /* renamed from: B */
    private C2503v0 f9110B;

    /* renamed from: B0 */
    private boolean f9111B0;

    /* renamed from: C */
    private C2503v0 f9112C;

    /* renamed from: C0 */
    private boolean f9113C0;

    /* renamed from: D */
    private AbstractC1823v f9114D;

    /* renamed from: D0 */
    private boolean f9115D0;

    /* renamed from: E0 */
    private boolean f9116E0;

    /* renamed from: F0 */
    private C2414p0 f9117F0;

    /* renamed from: G */
    private AbstractC1823v f9118G;

    /* renamed from: G0 */
    protected C1746d f9119G0;

    /* renamed from: H */
    private MediaCrypto f9120H;

    /* renamed from: I */
    private boolean f9122I;

    /* renamed from: J0 */
    private int f9125J0;

    /* renamed from: M */
    private AbstractC2069q f9128M;

    /* renamed from: N */
    private C2503v0 f9129N;

    /* renamed from: O */
    private MediaFormat f9130O;

    /* renamed from: P */
    private boolean f9131P;

    /* renamed from: Q */
    private float f9132Q;

    /* renamed from: R */
    private ArrayDeque<C2073s> f9133R;

    /* renamed from: S */
    private C2075a f9134S;

    /* renamed from: T */
    private C2073s f9135T;

    /* renamed from: U */
    private int f9136U;

    /* renamed from: V */
    private boolean f9137V;

    /* renamed from: W */
    private boolean f9138W;

    /* renamed from: X */
    private boolean f9139X;

    /* renamed from: Y */
    private boolean f9140Y;

    /* renamed from: Z */
    private boolean f9141Z;

    /* renamed from: a0 */
    private boolean f9142a0;

    /* renamed from: b0 */
    private boolean f9143b0;

    /* renamed from: c0 */
    private boolean f9144c0;

    /* renamed from: d0 */
    private boolean f9145d0;

    /* renamed from: e0 */
    private boolean f9146e0;

    /* renamed from: f0 */
    private C2068p f9147f0;

    /* renamed from: g0 */
    private long f9148g0;

    /* renamed from: h0 */
    private int f9149h0;

    /* renamed from: i0 */
    private int f9150i0;

    /* renamed from: j0 */
    private ByteBuffer f9151j0;

    /* renamed from: k0 */
    private boolean f9152k0;

    /* renamed from: l0 */
    private boolean f9153l0;

    /* renamed from: m0 */
    private boolean f9154m0;

    /* renamed from: n */
    private final AbstractC2069q.AbstractC2070a f9155n;

    /* renamed from: n0 */
    private boolean f9156n0;

    /* renamed from: o */
    private final AbstractC2076u f9157o;

    /* renamed from: o0 */
    private boolean f9158o0;

    /* renamed from: p */
    private final boolean f9159p;

    /* renamed from: p0 */
    private boolean f9160p0;

    /* renamed from: q */
    private final float f9161q;

    /* renamed from: q0 */
    private int f9162q0;

    /* renamed from: r0 */
    private int f9164r0;

    /* renamed from: s0 */
    private int f9166s0;

    /* renamed from: t0 */
    private boolean f9168t0;

    /* renamed from: u */
    private final C2067o f9169u;

    /* renamed from: u0 */
    private boolean f9170u0;

    /* renamed from: v0 */
    private boolean f9172v0;

    /* renamed from: w0 */
    private long f9174w0;

    /* renamed from: x0 */
    private long f9176x0;

    /* renamed from: y0 */
    private boolean f9178y0;

    /* renamed from: z0 */
    private boolean f9180z0;

    /* renamed from: r */
    private final C1748f f9163r = C1748f.m8466s();

    /* renamed from: s */
    private final C1748f f9165s = new C1748f(0);

    /* renamed from: t */
    private final C1748f f9167t = new C1748f(2);

    /* renamed from: v */
    private final C2447l0<C2503v0> f9171v = new C2447l0<>();

    /* renamed from: w */
    private final ArrayList<Long> f9173w = new ArrayList<>();

    /* renamed from: x */
    private final MediaCodec.BufferInfo f9175x = new MediaCodec.BufferInfo();

    /* renamed from: K */
    private float f9126K = 1.0f;

    /* renamed from: L */
    private float f9127L = 1.0f;

    /* renamed from: J */
    private long f9124J = -9223372036854775807L;

    /* renamed from: y */
    private final long[] f9177y = new long[10];

    /* renamed from: z */
    private final long[] f9179z = new long[10];

    /* renamed from: A */
    private final long[] f9108A = new long[10];

    /* renamed from: H0 */
    private long f9121H0 = -9223372036854775807L;

    /* renamed from: I0 */
    private long f9123I0 = -9223372036854775807L;

    /* renamed from: c.i.a.a.j2.t$a */
    /* loaded from: classes.dex */
    public static class C2075a extends Exception {

        /* renamed from: a */
        public final String f9181a;

        /* renamed from: b */
        public final boolean f9182b;

        /* renamed from: c */
        public final C2073s f9183c;

        /* renamed from: d */
        public final String f9184d;

        /* renamed from: e */
        public final C2075a f9185e;

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public C2075a(C2503v0 c2503v0, Throwable th, boolean z, int i) {
            this(r2.toString(), th, c2503v0.f10662l, z, null, m10094b(i), null);
            String valueOf = String.valueOf(c2503v0);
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
        public C2075a(C2503v0 c2503v0, Throwable th, boolean z, C2073s c2073s) {
            this(r3.toString(), th, c2503v0.f10662l, z, c2073s, C2458p0.f10466a >= 21 ? m10096d(th) : null, null);
            String str = c2073s.f9096a;
            String valueOf = String.valueOf(c2503v0);
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 23 + valueOf.length());
            sb.append("Decoder init failed: ");
            sb.append(str);
            sb.append(", ");
            sb.append(valueOf);
        }

        private C2075a(String str, Throwable th, String str2, boolean z, C2073s c2073s, String str3, C2075a c2075a) {
            super(str, th);
            this.f9181a = str2;
            this.f9182b = z;
            this.f9183c = c2073s;
            this.f9184d = str3;
            this.f9185e = c2075a;
        }

        /* renamed from: b */
        private static String m10094b(int i) {
            String str = i < 0 ? "neg_" : "";
            int abs = Math.abs(i);
            StringBuilder sb = new StringBuilder(str.length() + 71);
            sb.append("com.google.android.exoplayer2.mediacodec.MediaCodecRenderer_");
            sb.append(str);
            sb.append(abs);
            return sb.toString();
        }

        /* renamed from: c */
        public C2075a m10095c(C2075a c2075a) {
            return new C2075a(getMessage(), getCause(), this.f9181a, this.f9182b, this.f9183c, this.f9184d, c2075a);
        }

        /* renamed from: d */
        private static String m10096d(Throwable th) {
            if (th instanceof MediaCodec.CodecException) {
                return ((MediaCodec.CodecException) th).getDiagnosticInfo();
            }
            return null;
        }
    }

    public AbstractC2074t(int i, AbstractC2069q.AbstractC2070a abstractC2070a, AbstractC2076u abstractC2076u, boolean z, float f) {
        super(i);
        this.f9155n = abstractC2070a;
        this.f9157o = (AbstractC2076u) C2427f.m11766e(abstractC2076u);
        this.f9159p = z;
        this.f9161q = f;
        C2067o c2067o = new C2067o();
        this.f9169u = c2067o;
        c2067o.mo7395o(0);
        c2067o.f7723c.order(ByteOrder.nativeOrder());
        mo7935X0();
    }

    /* renamed from: A0 */
    private void m10003A0(C2073s c2073s, MediaCrypto mediaCrypto) {
        long elapsedRealtime;
        AbstractC2069q mo7888a;
        String str = c2073s.f9096a;
        int i = C2458p0.f10466a;
        float mo7181r0 = i < 23 ? -1.0f : mo7181r0(this.f9127L, this.f9110B, mo7560B());
        float f = mo7181r0 <= this.f9161q ? -1.0f : mo7181r0;
        AbstractC2069q abstractC2069q = null;
        try {
            elapsedRealtime = SystemClock.elapsedRealtime();
            String valueOf = String.valueOf(str);
            C2454n0.m11882a(valueOf.length() != 0 ? "createCodec:".concat(valueOf) : new String("createCodec:"));
            MediaCodec createByCodecName = MediaCodec.createByCodecName(str);
            mo7888a = (!this.f9113C0 || i < 23) ? this.f9155n.mo7888a(createByCodecName) : new C2060l.C2062b(getTrackType(), this.f9115D0, this.f9116E0).mo7888a(createByCodecName);
        } catch (Exception e) {
            e = e;
        }
        try {
            C2454n0.m11884c();
            C2454n0.m11882a("configureCodec");
            mo7171Y(c2073s, mo7888a, this.f9110B, mediaCrypto, f);
            C2454n0.m11884c();
            C2454n0.m11882a("startCodec");
            mo7888a.start();
            C2454n0.m11884c();
            long elapsedRealtime2 = SystemClock.elapsedRealtime();
            this.f9128M = mo7888a;
            this.f9135T = c2073s;
            this.f9132Q = f;
            this.f9129N = this.f9110B;
            this.f9136U = m10011P(str);
            this.f9137V = m10013Q(str, this.f9129N);
            this.f9138W = m10021V(str);
            this.f9139X = m10023X(str);
            this.f9140Y = m10016S(str);
            this.f9141Z = m10018T(str);
            this.f9142a0 = m10014R(str);
            this.f9143b0 = m10022W(str, this.f9129N);
            this.f9146e0 = m10020U(c2073s) || mo7950q0();
            if ("c2.android.mp3.decoder".equals(c2073s.f9096a)) {
                this.f9147f0 = new C2068p();
            }
            if (getState() == 2) {
                this.f9148g0 = SystemClock.elapsedRealtime() + 1000;
            }
            this.f9119G0.f7711a++;
            mo7162I0(str, elapsedRealtime2, elapsedRealtime2 - elapsedRealtime);
        } catch (Exception e2) {
            e = e2;
            abstractC2069q = mo7888a;
            if (abstractC2069q != null) {
                abstractC2069q.release();
            }
            throw e;
        }
    }

    /* renamed from: B0 */
    private boolean m10004B0(long j) {
        int size = this.f9173w.size();
        for (int i = 0; i < size; i++) {
            if (this.f9173w.get(i).longValue() == j) {
                this.f9173w.remove(i);
                return true;
            }
        }
        return false;
    }

    /* renamed from: C0 */
    private static boolean m10005C0(IllegalStateException illegalStateException) {
        if (C2458p0.f10466a < 21 || !m10006D0(illegalStateException)) {
            StackTraceElement[] stackTrace = illegalStateException.getStackTrace();
            return stackTrace.length > 0 && stackTrace[0].getClassName().equals("android.media.MediaCodec");
        }
        return true;
    }

    /* renamed from: D0 */
    private static boolean m10006D0(IllegalStateException illegalStateException) {
        return illegalStateException instanceof MediaCodec.CodecException;
    }

    /* renamed from: G0 */
    private void m10007G0(MediaCrypto mediaCrypto, boolean z) {
        if (this.f9133R == null) {
            try {
                List<C2073s> m10040n0 = m10040n0(z);
                ArrayDeque<C2073s> arrayDeque = new ArrayDeque<>();
                this.f9133R = arrayDeque;
                if (this.f9159p) {
                    arrayDeque.addAll(m10040n0);
                } else if (!m10040n0.isEmpty()) {
                    this.f9133R.add(m10040n0.get(0));
                }
                this.f9134S = null;
            } catch (C2077v.C2080c e) {
                throw new C2075a(this.f9110B, e, z, -49998);
            }
        }
        if (!this.f9133R.isEmpty()) {
            while (this.f9128M == null) {
                C2073s peekFirst = this.f9133R.peekFirst();
                if (!mo7940f1(peekFirst)) {
                    return;
                }
                try {
                    m10003A0(peekFirst, mediaCrypto);
                } catch (Exception e2) {
                    String valueOf = String.valueOf(peekFirst);
                    StringBuilder sb = new StringBuilder(valueOf.length() + 30);
                    sb.append("Failed to initialize decoder: ");
                    sb.append(valueOf);
                    C2467u.m12055i("MediaCodecRenderer", sb.toString(), e2);
                    this.f9133R.removeFirst();
                    C2075a c2075a = new C2075a(this.f9110B, e2, z, peekFirst);
                    if (this.f9134S == null) {
                        this.f9134S = c2075a;
                    } else {
                        this.f9134S = this.f9134S.m10095c(c2075a);
                    }
                    if (this.f9133R.isEmpty()) {
                        throw this.f9134S;
                    }
                }
            }
            this.f9133R = null;
            return;
        }
        throw new C2075a(this.f9110B, (Throwable) null, z, -49999);
    }

    /* renamed from: H0 */
    private boolean m10008H0(C1782e0 c1782e0, C2503v0 c2503v0) {
        if (c1782e0.f7808d) {
            return false;
        }
        try {
            MediaCrypto mediaCrypto = new MediaCrypto(c1782e0.f7806b, c1782e0.f7807c);
            try {
                return mediaCrypto.requiresSecureDecoderComponent(c2503v0.f10662l);
            } finally {
                mediaCrypto.release();
            }
        } catch (MediaCryptoException unused) {
            return true;
        }
    }

    /* renamed from: M */
    private void m10009M() {
        C2427f.m11767f(!this.f9178y0);
        C2508w0 mo7587z = mo7587z();
        this.f9167t.mo7377f();
        do {
            this.f9167t.mo7377f();
            int mo7563K = mo7563K(mo7587z, this.f9167t, false);
            if (mo7563K == -5) {
                mo7164K0(mo7587z);
                return;
            } else if (mo7563K != -4) {
                if (mo7563K != -3) {
                    throw new IllegalStateException();
                }
                return;
            } else if (this.f9167t.mo7382k()) {
                this.f9178y0 = true;
                return;
            } else {
                if (this.f9109A0) {
                    C2503v0 c2503v0 = (C2503v0) C2427f.m11766e(this.f9110B);
                    this.f9112C = c2503v0;
                    mo7165L0(c2503v0, null);
                    this.f9109A0 = false;
                }
                this.f9167t.mo7396p();
            }
        } while (this.f9169u.mo7911u(this.f9167t));
        this.f9156n0 = true;
    }

    /* renamed from: N */
    private boolean m10010N(long j, long j2) {
        C2427f.m11767f(!this.f9180z0);
        if (this.f9169u.mo7915z()) {
            C2067o c2067o = this.f9169u;
            if (!mo7169Q0(j, j2, null, c2067o.f7723c, this.f9150i0, 0, c2067o.mo7914y(), this.f9169u.mo7912w(), this.f9169u.mo7381j(), this.f9169u.mo7382k(), this.f9112C)) {
                return false;
            }
            mo7932M0(this.f9169u.mo7913x());
            this.f9169u.mo7377f();
        }
        if (this.f9178y0) {
            this.f9180z0 = true;
            return false;
        }
        if (this.f9156n0) {
            C2427f.m11767f(this.f9169u.mo7911u(this.f9167t));
            this.f9156n0 = false;
        }
        if (this.f9158o0) {
            if (this.f9169u.mo7915z()) {
                return true;
            }
            m10026a0();
            this.f9158o0 = false;
            mo7931F0();
            if (!this.f9154m0) {
                return false;
            }
        }
        m10009M();
        if (this.f9169u.mo7915z()) {
            this.f9169u.mo7396p();
        }
        return this.f9169u.mo7915z() || this.f9178y0 || this.f9158o0;
    }

    /* renamed from: P */
    private int m10011P(String str) {
        int i = C2458p0.f10466a;
        if (i <= 25 && "OMX.Exynos.avc.dec.secure".equals(str)) {
            String str2 = C2458p0.f10469d;
            if (str2.startsWith("SM-T585") || str2.startsWith("SM-A510") || str2.startsWith("SM-A520") || str2.startsWith("SM-J700")) {
                return 2;
            }
        }
        if (i < 24) {
            if (!"OMX.Nvidia.h264.decode".equals(str) && !"OMX.Nvidia.h264.decode.secure".equals(str)) {
                return 0;
            }
            String str3 = C2458p0.f10467b;
            return ("flounder".equals(str3) || "flounder_lte".equals(str3) || "grouper".equals(str3) || "tilapia".equals(str3)) ? 1 : 0;
        }
        return 0;
    }

    @TargetApi(23)
    /* renamed from: P0 */
    private void m10012P0() {
        int i = this.f9166s0;
        if (i == 1) {
            m10038k0();
        } else if (i == 2) {
            m10038k0();
            m10039k1();
        } else if (i == 3) {
            m10019T0();
        } else {
            this.f9180z0 = true;
            mo7170V0();
        }
    }

    /* renamed from: Q */
    private static boolean m10013Q(String str, C2503v0 c2503v0) {
        return C2458p0.f10466a < 21 && c2503v0.f10664n.isEmpty() && "OMX.MTK.VIDEO.DECODER.AVC".equals(str);
    }

    /* renamed from: R */
    private static boolean m10014R(String str) {
        if (C2458p0.f10466a < 21 && "OMX.SEC.mp3.dec".equals(str) && "samsung".equals(C2458p0.f10468c)) {
            String str2 = C2458p0.f10467b;
            if (str2.startsWith("baffin") || str2.startsWith("grand") || str2.startsWith("fortuna") || str2.startsWith("gprimelte") || str2.startsWith("j2y18lte") || str2.startsWith("ms01")) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: R0 */
    private void m10015R0() {
        this.f9172v0 = true;
        MediaFormat mo7872c = this.f9128M.mo7872c();
        if (this.f9136U != 0 && mo7872c.getInteger("width") == 32 && mo7872c.getInteger("height") == 32) {
            this.f9145d0 = true;
            return;
        }
        if (this.f9143b0) {
            mo7872c.setInteger("channel-count", 1);
        }
        this.f9130O = mo7872c;
        this.f9131P = true;
    }

    /* renamed from: S */
    private static boolean m10016S(String str) {
        int i = C2458p0.f10466a;
        if (i > 23 || !"OMX.google.vorbis.decoder".equals(str)) {
            if (i <= 19) {
                String str2 = C2458p0.f10467b;
                if (("hb2000".equals(str2) || "stvm8".equals(str2)) && ("OMX.amlogic.avc.decoder.awesome".equals(str) || "OMX.amlogic.avc.decoder.awesome.secure".equals(str))) {
                }
            }
            return false;
        }
        return true;
    }

    /* renamed from: S0 */
    private boolean m10017S0(boolean z) {
        C2508w0 mo7587z = mo7587z();
        this.f9163r.mo7377f();
        int mo7563K = mo7563K(mo7587z, this.f9163r, z);
        if (mo7563K == -5) {
            mo7164K0(mo7587z);
            return true;
        } else if (mo7563K != -4 || !this.f9163r.mo7382k()) {
            return false;
        } else {
            this.f9178y0 = true;
            m10012P0();
            return false;
        }
    }

    /* renamed from: T */
    private static boolean m10018T(String str) {
        return C2458p0.f10466a == 21 && "OMX.google.aac.decoder".equals(str);
    }

    /* renamed from: T0 */
    private void m10019T0() {
        mo7933U0();
        mo7931F0();
    }

    /* renamed from: U */
    private static boolean m10020U(C2073s c2073s) {
        String str = c2073s.f9096a;
        int i = C2458p0.f10466a;
        return (i <= 25 && "OMX.rk.video_decoder.avc".equals(str)) || (i <= 17 && "OMX.allwinner.video.decoder.avc".equals(str)) || ((i <= 29 && ("OMX.broadcom.video_decoder.tunnel".equals(str) || "OMX.broadcom.video_decoder.tunnel.secure".equals(str))) || ("Amazon".equals(C2458p0.f10468c) && "AFTS".equals(C2458p0.f10469d) && c2073s.f9102g));
    }

    /* renamed from: V */
    private static boolean m10021V(String str) {
        int i = C2458p0.f10466a;
        return i < 18 || (i == 18 && ("OMX.SEC.avc.dec".equals(str) || "OMX.SEC.avc.dec.secure".equals(str))) || (i == 19 && C2458p0.f10469d.startsWith("SM-G800") && ("OMX.Exynos.avc.dec".equals(str) || "OMX.Exynos.avc.dec.secure".equals(str)));
    }

    /* renamed from: W */
    private static boolean m10022W(String str, C2503v0 c2503v0) {
        return C2458p0.f10466a <= 18 && c2503v0.f10675y == 1 && "OMX.MTK.AUDIO.DECODER.MP3".equals(str);
    }

    /* renamed from: X */
    private static boolean m10023X(String str) {
        return C2458p0.f10466a == 29 && "c2.android.aac.decoder".equals(str);
    }

    /* renamed from: Y0 */
    private void m10024Y0() {
        this.f9149h0 = -1;
        this.f9165s.f7723c = null;
    }

    /* renamed from: Z0 */
    private void m10025Z0() {
        this.f9150i0 = -1;
        this.f9151j0 = null;
    }

    /* renamed from: a0 */
    private void m10026a0() {
        this.f9158o0 = false;
        this.f9169u.mo7377f();
        this.f9167t.mo7377f();
        this.f9156n0 = false;
        this.f9154m0 = false;
    }

    /* renamed from: a1 */
    private void m10027a1(AbstractC1823v abstractC1823v) {
        C1822u.m8735a(this.f9114D, abstractC1823v);
        this.f9114D = abstractC1823v;
    }

    /* renamed from: b0 */
    private boolean m10028b0() {
        if (this.f9168t0) {
            this.f9164r0 = 1;
            if (this.f9138W || this.f9140Y) {
                this.f9166s0 = 3;
                return false;
            }
            this.f9166s0 = 1;
        }
        return true;
    }

    /* renamed from: c0 */
    private void m10029c0() {
        if (!this.f9168t0) {
            m10019T0();
            return;
        }
        this.f9164r0 = 1;
        this.f9166s0 = 3;
    }

    @TargetApi(23)
    /* renamed from: d0 */
    private boolean m10030d0() {
        if (this.f9168t0) {
            this.f9164r0 = 1;
            if (this.f9138W || this.f9140Y) {
                this.f9166s0 = 3;
                return false;
            }
            this.f9166s0 = 2;
        } else {
            m10039k1();
        }
        return true;
    }

    /* renamed from: d1 */
    private void m10031d1(AbstractC1823v abstractC1823v) {
        C1822u.m8735a(this.f9118G, abstractC1823v);
        this.f9118G = abstractC1823v;
    }

    /* renamed from: e0 */
    private boolean m10032e0(long j, long j2) {
        boolean z;
        boolean mo7169Q0;
        int mo7877g;
        if (!m10042y0()) {
            if (!this.f9141Z || !this.f9170u0) {
                mo7877g = this.f9128M.mo7877g(this.f9175x);
            } else {
                try {
                    mo7877g = this.f9128M.mo7877g(this.f9175x);
                } catch (IllegalStateException unused) {
                    m10012P0();
                    if (this.f9180z0) {
                        mo7933U0();
                    }
                    return false;
                }
            }
            if (mo7877g < 0) {
                if (mo7877g == -2) {
                    m10015R0();
                    return true;
                }
                if (this.f9146e0 && (this.f9178y0 || this.f9164r0 == 2)) {
                    m10012P0();
                }
                return false;
            } else if (this.f9145d0) {
                this.f9145d0 = false;
                this.f9128M.mo7879i(mo7877g, false);
                return true;
            } else {
                MediaCodec.BufferInfo bufferInfo = this.f9175x;
                if (bufferInfo.size == 0 && (bufferInfo.flags & 4) != 0) {
                    m10012P0();
                    return false;
                }
                this.f9150i0 = mo7877g;
                ByteBuffer mo7884n = this.f9128M.mo7884n(mo7877g);
                this.f9151j0 = mo7884n;
                if (mo7884n != null) {
                    mo7884n.position(this.f9175x.offset);
                    ByteBuffer byteBuffer = this.f9151j0;
                    MediaCodec.BufferInfo bufferInfo2 = this.f9175x;
                    byteBuffer.limit(bufferInfo2.offset + bufferInfo2.size);
                }
                if (this.f9142a0) {
                    MediaCodec.BufferInfo bufferInfo3 = this.f9175x;
                    if (bufferInfo3.presentationTimeUs == 0 && (bufferInfo3.flags & 4) != 0) {
                        long j3 = this.f9174w0;
                        if (j3 != -9223372036854775807L) {
                            bufferInfo3.presentationTimeUs = j3;
                        }
                    }
                }
                this.f9152k0 = m10004B0(this.f9175x.presentationTimeUs);
                long j4 = this.f9176x0;
                long j5 = this.f9175x.presentationTimeUs;
                this.f9153l0 = j4 == j5;
                mo7945l1(j5);
            }
        }
        if (!this.f9141Z || !this.f9170u0) {
            z = false;
            AbstractC2069q abstractC2069q = this.f9128M;
            ByteBuffer byteBuffer2 = this.f9151j0;
            int i = this.f9150i0;
            MediaCodec.BufferInfo bufferInfo4 = this.f9175x;
            mo7169Q0 = mo7169Q0(j, j2, abstractC2069q, byteBuffer2, i, bufferInfo4.flags, 1, bufferInfo4.presentationTimeUs, this.f9152k0, this.f9153l0, this.f9112C);
        } else {
            try {
                AbstractC2069q abstractC2069q2 = this.f9128M;
                ByteBuffer byteBuffer3 = this.f9151j0;
                int i2 = this.f9150i0;
                MediaCodec.BufferInfo bufferInfo5 = this.f9175x;
                z = false;
                try {
                    mo7169Q0 = mo7169Q0(j, j2, abstractC2069q2, byteBuffer3, i2, bufferInfo5.flags, 1, bufferInfo5.presentationTimeUs, this.f9152k0, this.f9153l0, this.f9112C);
                } catch (IllegalStateException unused2) {
                    m10012P0();
                    if (this.f9180z0) {
                        mo7933U0();
                    }
                    return z;
                }
            } catch (IllegalStateException unused3) {
                z = false;
            }
        }
        if (mo7169Q0) {
            mo7932M0(this.f9175x.presentationTimeUs);
            boolean z2 = (this.f9175x.flags & 4) != 0;
            m10025Z0();
            if (!z2) {
                return true;
            }
            m10012P0();
        }
        return z;
    }

    /* renamed from: e1 */
    private boolean m10033e1(long j) {
        return this.f9124J == -9223372036854775807L || SystemClock.elapsedRealtime() - j < this.f9124J;
    }

    /* renamed from: f0 */
    private boolean m10034f0(C2073s c2073s, C2503v0 c2503v0, AbstractC1823v abstractC1823v, AbstractC1823v abstractC1823v2) {
        C1782e0 m10041u0;
        if (abstractC1823v == abstractC1823v2) {
            return false;
        }
        if (abstractC1823v2 == null || abstractC1823v == null || C2458p0.f10466a < 23) {
            return true;
        }
        UUID uuid = C1838i0.f7947e;
        if (uuid.equals(abstractC1823v.mo7468c()) || uuid.equals(abstractC1823v2.mo7468c()) || (m10041u0 = m10041u0(abstractC1823v2)) == null) {
            return true;
        }
        return !c2073s.f9102g && m10008H0(m10041u0, c2503v0);
    }

    /* renamed from: i1 */
    public static boolean m10035i1(C2503v0 c2503v0) {
        Class<? extends AbstractC1774c0> cls = c2503v0.f10649G;
        return cls == null || C1782e0.class.equals(cls);
    }

    /* renamed from: j0 */
    private boolean m10036j0() {
        AbstractC2069q abstractC2069q = this.f9128M;
        if (abstractC2069q == null || this.f9164r0 == 2 || this.f9178y0) {
            return false;
        }
        if (this.f9149h0 < 0) {
            int mo7875f = abstractC2069q.mo7875f();
            this.f9149h0 = mo7875f;
            if (mo7875f < 0) {
                return false;
            }
            this.f9165s.f7723c = this.f9128M.mo7881k(mo7875f);
            this.f9165s.mo7377f();
        }
        if (this.f9164r0 == 1) {
            if (!this.f9146e0) {
                this.f9170u0 = true;
                this.f9128M.mo7883m(this.f9149h0, 0, 0, 0L, 4);
                m10024Y0();
            }
            this.f9164r0 = 2;
            return false;
        } else if (this.f9144c0) {
            this.f9144c0 = false;
            ByteBuffer byteBuffer = this.f9165s.f7723c;
            byte[] bArr = f9107m;
            byteBuffer.put(bArr);
            this.f9128M.mo7883m(this.f9149h0, 0, bArr.length, 0L, 0);
            m10024Y0();
            this.f9168t0 = true;
            return true;
        } else {
            if (this.f9162q0 == 1) {
                for (int i = 0; i < this.f9129N.f10664n.size(); i++) {
                    this.f9165s.f7723c.put(this.f9129N.f10664n.get(i));
                }
                this.f9162q0 = 2;
            }
            int position = this.f9165s.f7723c.position();
            C2508w0 mo7587z = mo7587z();
            int mo7563K = mo7563K(mo7587z, this.f9165s, false);
            if (mo7566f()) {
                this.f9176x0 = this.f9174w0;
            }
            if (mo7563K == -3) {
                return false;
            }
            if (mo7563K == -5) {
                if (this.f9162q0 == 2) {
                    this.f9165s.mo7377f();
                    this.f9162q0 = 1;
                }
                mo7164K0(mo7587z);
                return true;
            } else if (this.f9165s.mo7382k()) {
                if (this.f9162q0 == 2) {
                    this.f9165s.mo7377f();
                    this.f9162q0 = 1;
                }
                this.f9178y0 = true;
                if (!this.f9168t0) {
                    m10012P0();
                    return false;
                }
                try {
                    if (!this.f9146e0) {
                        this.f9170u0 = true;
                        this.f9128M.mo7883m(this.f9149h0, 0, 0, 0L, 4);
                        m10024Y0();
                    }
                    return false;
                } catch (MediaCodec.CryptoException e) {
                    throw mo7584w(e, this.f9110B);
                }
            } else if (!this.f9168t0 && !this.f9165s.mo7383l()) {
                this.f9165s.mo7377f();
                if (this.f9162q0 == 2) {
                    this.f9162q0 = 1;
                }
                return true;
            } else {
                boolean mo7397q = this.f9165s.mo7397q();
                if (mo7397q) {
                    this.f9165s.f7722b.mo7386b(position);
                }
                if (this.f9137V && !mo7397q) {
                    C2474z.m12089b(this.f9165s.f7723c);
                    if (this.f9165s.f7723c.position() == 0) {
                        return true;
                    }
                    this.f9137V = false;
                }
                C1748f c1748f = this.f9165s;
                long j = c1748f.f7725e;
                C2068p c2068p = this.f9147f0;
                if (c2068p != null) {
                    j = c2068p.mo7917c(this.f9110B, c1748f);
                }
                long j2 = j;
                if (this.f9165s.mo7381j()) {
                    this.f9173w.add(Long.valueOf(j2));
                }
                if (this.f9109A0) {
                    this.f9171v.mo8945a(j2, this.f9110B);
                    this.f9109A0 = false;
                }
                C2068p c2068p2 = this.f9147f0;
                long j3 = this.f9174w0;
                this.f9174w0 = c2068p2 != null ? Math.max(j3, this.f9165s.f7725e) : Math.max(j3, j2);
                this.f9165s.mo7396p();
                if (this.f9165s.mo7380i()) {
                    mo7954x0(this.f9165s);
                }
                mo7168O0(this.f9165s);
                try {
                    if (mo7397q) {
                        this.f9128M.mo7871b(this.f9149h0, 0, this.f9165s.f7722b, j2, 0);
                    } else {
                        this.f9128M.mo7883m(this.f9149h0, 0, this.f9165s.f7723c.limit(), j2, 0);
                    }
                    m10024Y0();
                    this.f9168t0 = true;
                    this.f9162q0 = 0;
                    this.f9119G0.f7713c++;
                    return true;
                } catch (MediaCodec.CryptoException e2) {
                    throw mo7584w(e2, this.f9110B);
                }
            }
        }
    }

    /* renamed from: j1 */
    private boolean m10037j1(C2503v0 c2503v0) {
        if (C2458p0.f10466a < 23) {
            return true;
        }
        float mo7181r0 = mo7181r0(this.f9127L, c2503v0, mo7560B());
        float f = this.f9132Q;
        if (f == mo7181r0) {
            return true;
        }
        if (mo7181r0 == -1.0f) {
            m10029c0();
            return false;
        } else if (f == -1.0f && mo7181r0 <= this.f9161q) {
            return true;
        } else {
            Bundle bundle = new Bundle();
            bundle.putFloat("operating-rate", mo7181r0);
            this.f9128M.mo7873d(bundle);
            this.f9132Q = mo7181r0;
            return true;
        }
    }

    /* renamed from: k0 */
    private void m10038k0() {
        try {
            this.f9128M.flush();
        } finally {
            mo7934W0();
        }
    }

    /* renamed from: k1 */
    private void m10039k1() {
        try {
            this.f9120H.setMediaDrmSession(m10041u0(this.f9118G).f7807c);
            m10027a1(this.f9118G);
            this.f9164r0 = 0;
            this.f9166s0 = 0;
        } catch (MediaCryptoException e) {
            throw mo7584w(e, this.f9110B);
        }
    }

    /* renamed from: n0 */
    private List<C2073s> m10040n0(boolean z) {
        List<C2073s> mo7184t0 = mo7184t0(this.f9157o, this.f9110B, z);
        if (mo7184t0.isEmpty() && z) {
            mo7184t0 = mo7184t0(this.f9157o, this.f9110B, false);
            if (!mo7184t0.isEmpty()) {
                String str = this.f9110B.f10662l;
                String valueOf = String.valueOf(mo7184t0);
                StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 99 + valueOf.length());
                sb.append("Drm session requires secure decoder for ");
                sb.append(str);
                sb.append(", but no secure decoder available. Trying to proceed with ");
                sb.append(valueOf);
                sb.append(".");
                C2467u.m12054h("MediaCodecRenderer", sb.toString());
            }
        }
        return mo7184t0;
    }

    /* renamed from: u0 */
    private C1782e0 m10041u0(AbstractC1823v abstractC1823v) {
        AbstractC1774c0 mo7471f = abstractC1823v.mo7471f();
        if (mo7471f == null || (mo7471f instanceof C1782e0)) {
            return (C1782e0) mo7471f;
        }
        String valueOf = String.valueOf(mo7471f);
        StringBuilder sb = new StringBuilder(valueOf.length() + 42);
        sb.append("Expecting FrameworkMediaCrypto but found: ");
        sb.append(valueOf);
        throw mo7584w(new IllegalArgumentException(sb.toString()), this.f9110B);
    }

    /* renamed from: y0 */
    private boolean m10042y0() {
        return this.f9150i0 >= 0;
    }

    /* renamed from: z0 */
    private void m10043z0(C2503v0 c2503v0) {
        m10026a0();
        String str = c2503v0.f10662l;
        if ("audio/mp4a-latm".equals(str) || "audio/mpeg".equals(str) || "audio/opus".equals(str)) {
            this.f9169u.mo7910A(32);
        } else {
            this.f9169u.mo7910A(1);
        }
        this.f9154m0 = true;
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC1833h0
    /* renamed from: D */
    public void mo7156D() {
        this.f9110B = null;
        this.f9121H0 = -9223372036854775807L;
        this.f9123I0 = -9223372036854775807L;
        this.f9125J0 = 0;
        if (this.f9118G == null && this.f9114D == null) {
            mo7946m0();
        } else {
            mo7159G();
        }
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC1833h0
    /* renamed from: E */
    public void mo7157E(boolean z, boolean z2) {
        this.f9119G0 = new C1746d();
    }

    /* renamed from: E0 */
    protected boolean mo7930E0() {
        return false;
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC1833h0
    /* renamed from: F */
    public void mo7158F(long j, boolean z) {
        this.f9178y0 = false;
        this.f9180z0 = false;
        this.f9111B0 = false;
        if (this.f9154m0) {
            this.f9169u.mo7377f();
            this.f9167t.mo7377f();
            this.f9156n0 = false;
        } else {
            mo7944l0();
        }
        if (this.f9171v.mo8950l() > 0) {
            this.f9109A0 = true;
        }
        this.f9171v.mo8946c();
        int i = this.f9125J0;
        if (i != 0) {
            this.f9123I0 = this.f9179z[i - 1];
            this.f9121H0 = this.f9177y[i - 1];
            this.f9125J0 = 0;
        }
    }

    /* renamed from: F0 */
    public final void mo7931F0() {
        C2503v0 c2503v0;
        if (this.f9128M != null || this.f9154m0 || (c2503v0 = this.f9110B) == null) {
            return;
        }
        if (this.f9118G == null && mo7175g1(c2503v0)) {
            m10043z0(this.f9110B);
            return;
        }
        m10027a1(this.f9118G);
        String str = this.f9110B.f10662l;
        AbstractC1823v abstractC1823v = this.f9114D;
        if (abstractC1823v != null) {
            if (this.f9120H == null) {
                C1782e0 m10041u0 = m10041u0(abstractC1823v);
                if (m10041u0 != null) {
                    try {
                        MediaCrypto mediaCrypto = new MediaCrypto(m10041u0.f7806b, m10041u0.f7807c);
                        this.f9120H = mediaCrypto;
                        this.f9122I = !m10041u0.f7808d && mediaCrypto.requiresSecureDecoderComponent(str);
                    } catch (MediaCryptoException e) {
                        throw mo7584w(e, this.f9110B);
                    }
                } else if (this.f9114D.mo7472g() == null) {
                    return;
                }
            }
            if (C1782e0.f7805a) {
                int state = this.f9114D.getState();
                if (state == 1) {
                    throw mo7584w(this.f9114D.mo7472g(), this.f9110B);
                }
                if (state != 4) {
                    return;
                }
            }
        }
        try {
            m10007G0(this.f9120H, this.f9122I);
        } catch (C2075a e2) {
            throw mo7584w(e2, this.f9110B);
        }
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC1833h0
    /* renamed from: G */
    public void mo7159G() {
        try {
            m10026a0();
            mo7933U0();
        } finally {
            m10031d1(null);
        }
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC1833h0
    /* renamed from: H */
    public void mo7160H() {
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC1833h0
    /* renamed from: I */
    public void mo7161I() {
    }

    /* renamed from: I0 */
    protected abstract void mo7162I0(String str, long j, long j2);

    @Override // p063c.p118i.p119a.p120a.AbstractC1833h0
    /* renamed from: J */
    protected void mo7562J(C2503v0[] c2503v0Arr, long j, long j2) {
        boolean z = true;
        if (this.f9123I0 == -9223372036854775807L) {
            if (this.f9121H0 != -9223372036854775807L) {
                z = false;
            }
            C2427f.m11767f(z);
            this.f9121H0 = j;
            this.f9123I0 = j2;
            return;
        }
        int i = this.f9125J0;
        long[] jArr = this.f9179z;
        if (i == jArr.length) {
            long j3 = jArr[i - 1];
            StringBuilder sb = new StringBuilder(65);
            sb.append("Too many stream changes, so dropping offset: ");
            sb.append(j3);
            C2467u.m12054h("MediaCodecRenderer", sb.toString());
        } else {
            this.f9125J0 = i + 1;
        }
        long[] jArr2 = this.f9177y;
        int i2 = this.f9125J0;
        jArr2[i2 - 1] = j;
        this.f9179z[i2 - 1] = j2;
        this.f9108A[i2 - 1] = this.f9174w0;
    }

    /* renamed from: J0 */
    protected abstract void mo7163J0(String str);

    /* JADX WARN: Code restructure failed: missing block: B:36:0x0086, code lost:
        if (m10030d0() == false) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00d5, code lost:
        r7 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00b8, code lost:
        if (m10030d0() == false) goto L37;
     */
    /* renamed from: K0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1750g mo7164K0(C2508w0 c2508w0) {
        int i;
        boolean z = true;
        this.f9109A0 = true;
        C2503v0 c2503v0 = (C2503v0) C2427f.m11766e(c2508w0.f10716b);
        if (c2503v0.f10662l != null) {
            m10031d1(c2508w0.f10715a);
            this.f9110B = c2503v0;
            if (this.f9154m0) {
                this.f9158o0 = true;
                return null;
            }
            AbstractC2069q abstractC2069q = this.f9128M;
            if (abstractC2069q == null) {
                if (!mo7930E0()) {
                    this.f9133R = null;
                }
                mo7931F0();
                return null;
            }
            C2073s c2073s = this.f9135T;
            C2503v0 c2503v02 = this.f9129N;
            if (m10034f0(c2073s, c2503v0, this.f9114D, this.f9118G)) {
                m10029c0();
                return new C1750g(c2073s.f9096a, c2503v02, c2503v0, 0, 128);
            }
            boolean z2 = this.f9118G != this.f9114D;
            C2427f.m11767f(!z2 || C2458p0.f10466a >= 23);
            C1750g mo7167O = mo7167O(c2073s, c2503v02, c2503v0);
            int i2 = mo7167O.f7734d;
            if (i2 != 0) {
                if (i2 == 1) {
                    if (m10037j1(c2503v0)) {
                        this.f9129N = c2503v0;
                        if (!z2) {
                        }
                    }
                    i = 16;
                } else if (i2 == 2) {
                    if (m10037j1(c2503v0)) {
                        this.f9160p0 = true;
                        this.f9162q0 = 1;
                        int i3 = this.f9136U;
                        if (i3 != 2 && (i3 != 1 || c2503v0.f10667q != c2503v02.f10667q || c2503v0.f10668r != c2503v02.f10668r)) {
                            z = false;
                        }
                        this.f9144c0 = z;
                        this.f9129N = c2503v0;
                        if (z2) {
                        }
                    }
                    i = 16;
                } else if (i2 != 3) {
                    throw new IllegalStateException();
                } else {
                    if (m10037j1(c2503v0)) {
                        this.f9129N = c2503v0;
                        if (z2) {
                        }
                    }
                    i = 16;
                }
                return (mo7167O.f7734d != 0 || (this.f9128M == abstractC2069q && this.f9166s0 != 3)) ? mo7167O : new C1750g(c2073s.f9096a, c2503v02, c2503v0, 0, i);
            }
            m10029c0();
            i = 0;
            if (mo7167O.f7734d != 0) {
            }
        }
        throw mo7584w(new IllegalArgumentException(), c2503v0);
    }

    /* renamed from: L0 */
    protected abstract void mo7165L0(C2503v0 c2503v0, MediaFormat mediaFormat);

    /* renamed from: M0 */
    public void mo7932M0(long j) {
        while (true) {
            int i = this.f9125J0;
            if (i == 0 || j < this.f9108A[0]) {
                return;
            }
            long[] jArr = this.f9177y;
            this.f9121H0 = jArr[0];
            this.f9123I0 = this.f9179z[0];
            int i2 = i - 1;
            this.f9125J0 = i2;
            System.arraycopy(jArr, 1, jArr, 0, i2);
            long[] jArr2 = this.f9179z;
            System.arraycopy(jArr2, 1, jArr2, 0, this.f9125J0);
            long[] jArr3 = this.f9108A;
            System.arraycopy(jArr3, 1, jArr3, 0, this.f9125J0);
            mo7166N0();
        }
    }

    /* renamed from: N0 */
    public void mo7166N0() {
    }

    /* renamed from: O */
    protected abstract C1750g mo7167O(C2073s c2073s, C2503v0 c2503v0, C2503v0 c2503v02);

    /* renamed from: O0 */
    protected abstract void mo7168O0(C1748f c1748f);

    /* renamed from: Q0 */
    protected abstract boolean mo7169Q0(long j, long j2, AbstractC2069q abstractC2069q, ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, C2503v0 c2503v0);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [c.i.a.a.g2.v, android.media.MediaCrypto] */
    /* renamed from: U0 */
    public void mo7933U0() {
        try {
            AbstractC2069q abstractC2069q = this.f9128M;
            if (abstractC2069q != null) {
                abstractC2069q.release();
                this.f9119G0.f7712b++;
                mo7163J0(this.f9135T.f9096a);
            }
            this.f9128M = null;
            try {
                MediaCrypto mediaCrypto = this.f9120H;
                if (mediaCrypto != null) {
                    mediaCrypto.release();
                }
            } finally {
            }
        } catch (Throwable th) {
            this.f9128M = null;
            try {
                MediaCrypto mediaCrypto2 = this.f9120H;
                if (mediaCrypto2 != null) {
                    mediaCrypto2.release();
                }
                throw th;
            } finally {
            }
        }
    }

    /* renamed from: V0 */
    protected void mo7170V0() {
    }

    /* renamed from: W0 */
    public void mo7934W0() {
        m10024Y0();
        m10025Z0();
        this.f9148g0 = -9223372036854775807L;
        this.f9170u0 = false;
        this.f9168t0 = false;
        this.f9144c0 = false;
        this.f9145d0 = false;
        this.f9152k0 = false;
        this.f9153l0 = false;
        this.f9173w.clear();
        this.f9174w0 = -9223372036854775807L;
        this.f9176x0 = -9223372036854775807L;
        C2068p c2068p = this.f9147f0;
        if (c2068p != null) {
            c2068p.mo7916b();
        }
        this.f9164r0 = 0;
        this.f9166s0 = 0;
        this.f9162q0 = this.f9160p0 ? 1 : 0;
    }

    /* renamed from: X0 */
    protected void mo7935X0() {
        mo7934W0();
        this.f9117F0 = null;
        this.f9147f0 = null;
        this.f9133R = null;
        this.f9135T = null;
        this.f9129N = null;
        this.f9130O = null;
        this.f9131P = false;
        this.f9172v0 = false;
        this.f9132Q = -1.0f;
        this.f9136U = 0;
        this.f9137V = false;
        this.f9138W = false;
        this.f9139X = false;
        this.f9140Y = false;
        this.f9141Z = false;
        this.f9142a0 = false;
        this.f9143b0 = false;
        this.f9146e0 = false;
        this.f9160p0 = false;
        this.f9162q0 = 0;
        this.f9122I = false;
    }

    /* renamed from: Y */
    protected abstract void mo7171Y(C2073s c2073s, AbstractC2069q abstractC2069q, C2503v0 c2503v0, MediaCrypto mediaCrypto, float f);

    /* renamed from: Z */
    protected C2072r mo7936Z(Throwable th, C2073s c2073s) {
        return new C2072r(th, c2073s);
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2495s1
    /* renamed from: a */
    public final int mo7937a(C2503v0 c2503v0) {
        try {
            return mo7177h1(this.f9157o, c2503v0);
        } catch (C2077v.C2080c e) {
            throw mo7584w(e, c2503v0);
        }
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2479q1
    /* renamed from: b */
    public boolean mo7172b() {
        return this.f9180z0;
    }

    /* renamed from: b1 */
    public final void mo7938b1() {
        this.f9111B0 = true;
    }

    /* renamed from: c1 */
    public final void mo7939c1(C2414p0 c2414p0) {
        this.f9117F0 = c2414p0;
    }

    /* renamed from: f1 */
    protected boolean mo7940f1(C2073s c2073s) {
        return true;
    }

    /* renamed from: g0 */
    public void mo7941g0(boolean z) {
        this.f9113C0 = z;
    }

    /* renamed from: g1 */
    protected boolean mo7175g1(C2503v0 c2503v0) {
        return false;
    }

    /* renamed from: h0 */
    public void mo7942h0(boolean z) {
        this.f9115D0 = z;
    }

    /* renamed from: h1 */
    protected abstract int mo7177h1(AbstractC2076u abstractC2076u, C2503v0 c2503v0);

    /* renamed from: i0 */
    public void mo7943i0(boolean z) {
        this.f9116E0 = z;
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2479q1
    public boolean isReady() {
        return this.f9110B != null && (mo7561C() || m10042y0() || (this.f9148g0 != -9223372036854775807L && SystemClock.elapsedRealtime() < this.f9148g0));
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC1833h0, p063c.p118i.p119a.p120a.AbstractC2479q1
    /* renamed from: k */
    public void mo7572k(float f, float f2) {
        this.f9126K = f;
        this.f9127L = f2;
        if (this.f9128M == null || this.f9166s0 == 3 || getState() == 0) {
            return;
        }
        m10037j1(this.f9129N);
    }

    /* renamed from: l0 */
    public final boolean mo7944l0() {
        boolean mo7946m0 = mo7946m0();
        if (mo7946m0) {
            mo7931F0();
        }
        return mo7946m0;
    }

    /* renamed from: l1 */
    public final void mo7945l1(long j) {
        boolean z;
        C2503v0 mo8949j = this.f9171v.mo8949j(j);
        if (mo8949j == null && this.f9131P) {
            mo8949j = this.f9171v.mo8948i();
        }
        if (mo8949j != null) {
            this.f9112C = mo8949j;
            z = true;
        } else {
            z = false;
        }
        if (z || (this.f9131P && this.f9112C != null)) {
            mo7165L0(this.f9112C, this.f9130O);
            this.f9131P = false;
        }
    }

    /* renamed from: m0 */
    protected boolean mo7946m0() {
        if (this.f9128M == null) {
            return false;
        }
        if (this.f9166s0 == 3 || this.f9138W || ((this.f9139X && !this.f9172v0) || (this.f9140Y && this.f9170u0))) {
            mo7933U0();
            return true;
        }
        m10038k0();
        return false;
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC1833h0, p063c.p118i.p119a.p120a.AbstractC2495s1
    /* renamed from: n */
    public final int mo7575n() {
        return 8;
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2479q1
    /* renamed from: o */
    public void mo7947o(long j, long j2) {
        if (this.f9111B0) {
            this.f9111B0 = false;
            m10012P0();
        }
        C2414p0 c2414p0 = this.f9117F0;
        if (c2414p0 != null) {
            this.f9117F0 = null;
            throw c2414p0;
        }
        try {
            if (this.f9180z0) {
                mo7170V0();
            } else if (this.f9110B == null && !m10017S0(true)) {
            } else {
                mo7931F0();
                if (this.f9154m0) {
                    C2454n0.m11882a("bypassRender");
                    while (m10010N(j, j2)) {
                    }
                } else if (this.f9128M == null) {
                    this.f9119G0.f7714d += mo7564L(j);
                    m10017S0(false);
                    this.f9119G0.mo7394c();
                } else {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    C2454n0.m11882a("drainAndFeed");
                    while (m10032e0(j, j2) && m10033e1(elapsedRealtime)) {
                    }
                    while (m10036j0() && m10033e1(elapsedRealtime)) {
                    }
                }
                C2454n0.m11884c();
                this.f9119G0.mo7394c();
            }
        } catch (IllegalStateException e) {
            if (!m10005C0(e)) {
                throw e;
            }
            throw mo7584w(mo7936Z(e, mo7949p0()), this.f9110B);
        }
    }

    /* renamed from: o0 */
    public final AbstractC2069q mo7948o0() {
        return this.f9128M;
    }

    /* renamed from: p0 */
    public final C2073s mo7949p0() {
        return this.f9135T;
    }

    /* renamed from: q0 */
    protected boolean mo7950q0() {
        return false;
    }

    /* renamed from: r0 */
    protected abstract float mo7181r0(float f, C2503v0 c2503v0, C2503v0[] c2503v0Arr);

    /* renamed from: s0 */
    public final MediaFormat mo7951s0() {
        return this.f9130O;
    }

    /* renamed from: t0 */
    protected abstract List<C2073s> mo7184t0(AbstractC2076u abstractC2076u, C2503v0 c2503v0, boolean z);

    /* renamed from: v0 */
    public final long mo7952v0() {
        return this.f9123I0;
    }

    /* renamed from: w0 */
    public float mo7953w0() {
        return this.f9126K;
    }

    /* renamed from: x0 */
    protected void mo7954x0(C1748f c1748f) {
    }
}
