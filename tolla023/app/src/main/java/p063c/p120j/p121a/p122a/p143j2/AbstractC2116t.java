package p063c.p120j.p121a.p122a.p143j2;

import android.annotation.TargetApi;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaCryptoException;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.SystemClock;
import com.umeng.analytics.pro.C6879cb;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import p063c.p120j.p121a.p122a.AbstractC1875h0;
import p063c.p120j.p121a.p122a.C1880i0;
import p063c.p120j.p121a.p122a.C2456p0;
import p063c.p120j.p121a.p122a.C2545v0;
import p063c.p120j.p121a.p122a.C2550w0;
import p063c.p120j.p121a.p122a.p126e2.C1788d;
import p063c.p120j.p121a.p122a.p126e2.C1790f;
import p063c.p120j.p121a.p122a.p126e2.C1792g;
import p063c.p120j.p121a.p122a.p128g2.AbstractC1816c0;
import p063c.p120j.p121a.p122a.p128g2.AbstractC1865v;
import p063c.p120j.p121a.p122a.p128g2.C1824e0;
import p063c.p120j.p121a.p122a.p128g2.C1864u;
import p063c.p120j.p121a.p122a.p143j2.AbstractC2111q;
import p063c.p120j.p121a.p122a.p143j2.C2102l;
import p063c.p120j.p121a.p122a.p143j2.C2119v;
import p063c.p120j.p121a.p122a.p167p2.C2469f;
import p063c.p120j.p121a.p122a.p167p2.C2489l0;
import p063c.p120j.p121a.p122a.p167p2.C2496n0;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;
import p063c.p120j.p121a.p122a.p167p2.C2509u;
import p063c.p120j.p121a.p122a.p167p2.C2516z;

/* renamed from: c.j.a.a.j2.t */
/* loaded from: classes.dex */
public abstract class AbstractC2116t extends AbstractC1875h0 {

    /* renamed from: m */
    private static final byte[] f9141m = {0, 0, 1, 103, 66, -64, 11, -38, 37, -112, 0, 0, 1, 104, -50, C6879cb.f27188m, 19, 32, 0, 0, 1, 101, -120, -124, C6879cb.f27186k, -50, 113, 24, -96, 0, 47, -65, 28, 49, -61, 39, 93, 120};

    /* renamed from: A0 */
    private boolean f9143A0;

    /* renamed from: B */
    private C2545v0 f9144B;

    /* renamed from: B0 */
    private boolean f9145B0;

    /* renamed from: C */
    private C2545v0 f9146C;

    /* renamed from: C0 */
    private boolean f9147C0;

    /* renamed from: D */
    private AbstractC1865v f9148D;

    /* renamed from: D0 */
    private boolean f9149D0;

    /* renamed from: E0 */
    private boolean f9150E0;

    /* renamed from: F0 */
    private C2456p0 f9151F0;

    /* renamed from: G */
    private AbstractC1865v f9152G;

    /* renamed from: G0 */
    protected C1788d f9153G0;

    /* renamed from: H */
    private MediaCrypto f9154H;

    /* renamed from: I */
    private boolean f9156I;

    /* renamed from: J0 */
    private int f9159J0;

    /* renamed from: M */
    private AbstractC2111q f9162M;

    /* renamed from: N */
    private C2545v0 f9163N;

    /* renamed from: O */
    private MediaFormat f9164O;

    /* renamed from: P */
    private boolean f9165P;

    /* renamed from: Q */
    private float f9166Q;

    /* renamed from: R */
    private ArrayDeque<C2115s> f9167R;

    /* renamed from: S */
    private C2117a f9168S;

    /* renamed from: T */
    private C2115s f9169T;

    /* renamed from: U */
    private int f9170U;

    /* renamed from: V */
    private boolean f9171V;

    /* renamed from: W */
    private boolean f9172W;

    /* renamed from: X */
    private boolean f9173X;

    /* renamed from: Y */
    private boolean f9174Y;

    /* renamed from: Z */
    private boolean f9175Z;

    /* renamed from: a0 */
    private boolean f9176a0;

    /* renamed from: b0 */
    private boolean f9177b0;

    /* renamed from: c0 */
    private boolean f9178c0;

    /* renamed from: d0 */
    private boolean f9179d0;

    /* renamed from: e0 */
    private boolean f9180e0;

    /* renamed from: f0 */
    private C2110p f9181f0;

    /* renamed from: g0 */
    private long f9182g0;

    /* renamed from: h0 */
    private int f9183h0;

    /* renamed from: i0 */
    private int f9184i0;

    /* renamed from: j0 */
    private ByteBuffer f9185j0;

    /* renamed from: k0 */
    private boolean f9186k0;

    /* renamed from: l0 */
    private boolean f9187l0;

    /* renamed from: m0 */
    private boolean f9188m0;

    /* renamed from: n */
    private final AbstractC2111q.AbstractC2112a f9189n;

    /* renamed from: n0 */
    private boolean f9190n0;

    /* renamed from: o */
    private final AbstractC2118u f9191o;

    /* renamed from: o0 */
    private boolean f9192o0;

    /* renamed from: p */
    private final boolean f9193p;

    /* renamed from: p0 */
    private boolean f9194p0;

    /* renamed from: q */
    private final float f9195q;

    /* renamed from: q0 */
    private int f9196q0;

    /* renamed from: r0 */
    private int f9198r0;

    /* renamed from: s0 */
    private int f9200s0;

    /* renamed from: t0 */
    private boolean f9202t0;

    /* renamed from: u */
    private final C2109o f9203u;

    /* renamed from: u0 */
    private boolean f9204u0;

    /* renamed from: v0 */
    private boolean f9206v0;

    /* renamed from: w0 */
    private long f9208w0;

    /* renamed from: x0 */
    private long f9210x0;

    /* renamed from: y0 */
    private boolean f9212y0;

    /* renamed from: z0 */
    private boolean f9214z0;

    /* renamed from: r */
    private final C1790f f9197r = C1790f.m20834s();

    /* renamed from: s */
    private final C1790f f9199s = new C1790f(0);

    /* renamed from: t */
    private final C1790f f9201t = new C1790f(2);

    /* renamed from: v */
    private final C2489l0<C2545v0> f9205v = new C2489l0<>();

    /* renamed from: w */
    private final ArrayList<Long> f9207w = new ArrayList<>();

    /* renamed from: x */
    private final MediaCodec.BufferInfo f9209x = new MediaCodec.BufferInfo();

    /* renamed from: K */
    private float f9160K = 1.0f;

    /* renamed from: L */
    private float f9161L = 1.0f;

    /* renamed from: J */
    private long f9158J = -9223372036854775807L;

    /* renamed from: y */
    private final long[] f9211y = new long[10];

    /* renamed from: z */
    private final long[] f9213z = new long[10];

    /* renamed from: A */
    private final long[] f9142A = new long[10];

    /* renamed from: H0 */
    private long f9155H0 = -9223372036854775807L;

    /* renamed from: I0 */
    private long f9157I0 = -9223372036854775807L;

    /* renamed from: c.j.a.a.j2.t$a */
    /* loaded from: classes.dex */
    public static class C2117a extends Exception {

        /* renamed from: a */
        public final String f9215a;

        /* renamed from: b */
        public final boolean f9216b;

        /* renamed from: c */
        public final C2115s f9217c;

        /* renamed from: d */
        public final String f9218d;

        /* renamed from: e */
        public final C2117a f9219e;

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public C2117a(C2545v0 c2545v0, Throwable th, boolean z, int i) {
            this(r2.toString(), th, c2545v0.f10696l, z, null, m19737b(i), null);
            String valueOf = String.valueOf(c2545v0);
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
        public C2117a(C2545v0 c2545v0, Throwable th, boolean z, C2115s c2115s) {
            this(r3.toString(), th, c2545v0.f10696l, z, c2115s, C2500p0.f10500a >= 21 ? m19735d(th) : null, null);
            String str = c2115s.f9130a;
            String valueOf = String.valueOf(c2545v0);
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 23 + valueOf.length());
            sb.append("Decoder init failed: ");
            sb.append(str);
            sb.append(", ");
            sb.append(valueOf);
        }

        private C2117a(String str, Throwable th, String str2, boolean z, C2115s c2115s, String str3, C2117a c2117a) {
            super(str, th);
            this.f9215a = str2;
            this.f9216b = z;
            this.f9217c = c2115s;
            this.f9218d = str3;
            this.f9219e = c2117a;
        }

        /* renamed from: b */
        private static String m19737b(int i) {
            String str = i < 0 ? "neg_" : "";
            int abs = Math.abs(i);
            StringBuilder sb = new StringBuilder(str.length() + 71);
            sb.append("com.google.android.exoplayer2.mediacodec.MediaCodecRenderer_");
            sb.append(str);
            sb.append(abs);
            return sb.toString();
        }

        /* renamed from: c */
        public C2117a m19736c(C2117a c2117a) {
            return new C2117a(getMessage(), getCause(), this.f9215a, this.f9216b, this.f9217c, this.f9218d, c2117a);
        }

        /* renamed from: d */
        private static String m19735d(Throwable th) {
            if (th instanceof MediaCodec.CodecException) {
                return ((MediaCodec.CodecException) th).getDiagnosticInfo();
            }
            return null;
        }
    }

    public AbstractC2116t(int i, AbstractC2111q.AbstractC2112a abstractC2112a, AbstractC2118u abstractC2118u, boolean z, float f) {
        super(i);
        this.f9189n = abstractC2112a;
        this.f9191o = (AbstractC2118u) C2469f.m18567e(abstractC2118u);
        this.f9193p = z;
        this.f9195q = f;
        C2109o c2109o = new C2109o();
        this.f9203u = c2109o;
        c2109o.m20838o(0);
        c2109o.f7757c.order(ByteOrder.nativeOrder());
        m19773X0();
    }

    /* renamed from: A0 */
    private void m19798A0(C2115s c2115s, MediaCrypto mediaCrypto) {
        long elapsedRealtime;
        AbstractC2111q mo19666a;
        String str = c2115s.f9130a;
        int i = C2500p0.f10500a;
        float mo11748r0 = i < 23 ? -1.0f : mo11748r0(this.f9161L, this.f9144B, m20617B());
        float f = mo11748r0 <= this.f9195q ? -1.0f : mo11748r0;
        AbstractC2111q abstractC2111q = null;
        try {
            elapsedRealtime = SystemClock.elapsedRealtime();
            String valueOf = String.valueOf(str);
            C2496n0.m18474a(valueOf.length() != 0 ? "createCodec:".concat(valueOf) : new String("createCodec:"));
            MediaCodec createByCodecName = MediaCodec.createByCodecName(str);
            mo19666a = (!this.f9147C0 || i < 23) ? this.f9189n.mo19666a(createByCodecName) : new C2102l.C2104b(getTrackType(), this.f9149D0, this.f9150E0).mo19666a(createByCodecName);
        } catch (Exception e) {
            e = e;
        }
        try {
            C2496n0.m18472c();
            C2496n0.m18474a("configureCodec");
            mo11762Y(c2115s, mo19666a, this.f9144B, mediaCrypto, f);
            C2496n0.m18472c();
            C2496n0.m18474a("startCodec");
            mo19666a.start();
            C2496n0.m18472c();
            long elapsedRealtime2 = SystemClock.elapsedRealtime();
            this.f9162M = mo19666a;
            this.f9169T = c2115s;
            this.f9166Q = f;
            this.f9163N = this.f9144B;
            this.f9170U = m19788P(str);
            this.f9171V = m19786Q(str, this.f9163N);
            this.f9172W = m19777V(str);
            this.f9173X = m19774X(str);
            this.f9174Y = m19783S(str);
            this.f9175Z = m19781T(str);
            this.f9176a0 = m19785R(str);
            this.f9177b0 = m19775W(str, this.f9163N);
            this.f9180e0 = m19779U(c2115s) || mo11750q0();
            if ("c2.android.mp3.decoder".equals(c2115s.f9130a)) {
                this.f9181f0 = new C2110p();
            }
            if (getState() == 2) {
                this.f9182g0 = SystemClock.elapsedRealtime() + 1000;
            }
            this.f9153G0.f7745a++;
            mo11788I0(str, elapsedRealtime2, elapsedRealtime2 - elapsedRealtime);
        } catch (Exception e2) {
            e = e2;
            abstractC2111q = mo19666a;
            if (abstractC2111q != null) {
                abstractC2111q.release();
            }
            throw e;
        }
    }

    /* renamed from: B0 */
    private boolean m19797B0(long j) {
        int size = this.f9207w.size();
        for (int i = 0; i < size; i++) {
            if (this.f9207w.get(i).longValue() == j) {
                this.f9207w.remove(i);
                return true;
            }
        }
        return false;
    }

    /* renamed from: C0 */
    private static boolean m19796C0(IllegalStateException illegalStateException) {
        if (C2500p0.f10500a < 21 || !m19795D0(illegalStateException)) {
            StackTraceElement[] stackTrace = illegalStateException.getStackTrace();
            return stackTrace.length > 0 && stackTrace[0].getClassName().equals("android.media.MediaCodec");
        }
        return true;
    }

    /* renamed from: D0 */
    private static boolean m19795D0(IllegalStateException illegalStateException) {
        return illegalStateException instanceof MediaCodec.CodecException;
    }

    /* renamed from: G0 */
    private void m19792G0(MediaCrypto mediaCrypto, boolean z) {
        if (this.f9167R == null) {
            try {
                List<C2115s> m19747n0 = m19747n0(z);
                ArrayDeque<C2115s> arrayDeque = new ArrayDeque<>();
                this.f9167R = arrayDeque;
                if (this.f9193p) {
                    arrayDeque.addAll(m19747n0);
                } else if (!m19747n0.isEmpty()) {
                    this.f9167R.add(m19747n0.get(0));
                }
                this.f9168S = null;
            } catch (C2119v.C2122c e) {
                throw new C2117a(this.f9144B, e, z, -49998);
            }
        }
        if (!this.f9167R.isEmpty()) {
            while (this.f9162M == null) {
                C2115s peekFirst = this.f9167R.peekFirst();
                if (!mo11758f1(peekFirst)) {
                    return;
                }
                try {
                    m19798A0(peekFirst, mediaCrypto);
                } catch (Exception e2) {
                    String valueOf = String.valueOf(peekFirst);
                    StringBuilder sb = new StringBuilder(valueOf.length() + 30);
                    sb.append("Failed to initialize decoder: ");
                    sb.append(valueOf);
                    C2509u.m18302i("MediaCodecRenderer", sb.toString(), e2);
                    this.f9167R.removeFirst();
                    C2117a c2117a = new C2117a(this.f9144B, e2, z, peekFirst);
                    if (this.f9168S == null) {
                        this.f9168S = c2117a;
                    } else {
                        this.f9168S = this.f9168S.m19736c(c2117a);
                    }
                    if (this.f9167R.isEmpty()) {
                        throw this.f9168S;
                    }
                }
            }
            this.f9167R = null;
            return;
        }
        throw new C2117a(this.f9144B, (Throwable) null, z, -49999);
    }

    /* renamed from: H0 */
    private boolean m19791H0(C1824e0 c1824e0, C2545v0 c2545v0) {
        if (c1824e0.f7842d) {
            return false;
        }
        try {
            MediaCrypto mediaCrypto = new MediaCrypto(c1824e0.f7840b, c1824e0.f7841c);
            try {
                return mediaCrypto.requiresSecureDecoderComponent(c2545v0.f10696l);
            } finally {
                mediaCrypto.release();
            }
        } catch (MediaCryptoException unused) {
            return true;
        }
    }

    /* renamed from: M */
    private void m19790M() {
        C2469f.m18566f(!this.f9212y0);
        C2550w0 m20610z = m20610z();
        this.f9201t.mo19120f();
        do {
            this.f9201t.mo19120f();
            int m20615K = m20615K(m20610z, this.f9201t, false);
            if (m20615K == -5) {
                mo11784K0(m20610z);
                return;
            } else if (m20615K != -4) {
                if (m20615K != -3) {
                    throw new IllegalStateException();
                }
                return;
            } else if (this.f9201t.m20850k()) {
                this.f9212y0 = true;
                return;
            } else {
                if (this.f9143A0) {
                    C2545v0 c2545v0 = (C2545v0) C2469f.m18567e(this.f9144B);
                    this.f9146C = c2545v0;
                    mo11782L0(c2545v0, null);
                    this.f9143A0 = false;
                }
                this.f9201t.m20837p();
            }
        } while (this.f9203u.m19835u(this.f9201t));
        this.f9190n0 = true;
    }

    /* renamed from: N */
    private boolean m19789N(long j, long j2) {
        C2469f.m18566f(!this.f9214z0);
        if (this.f9203u.m19830z()) {
            C2109o c2109o = this.f9203u;
            if (!mo11772Q0(j, j2, null, c2109o.f7757c, this.f9184i0, 0, c2109o.m19831y(), this.f9203u.m19833w(), this.f9203u.m20851j(), this.f9203u.m20850k(), this.f9146C)) {
                return false;
            }
            mo11780M0(this.f9203u.m19832x());
            this.f9203u.mo19120f();
        }
        if (this.f9212y0) {
            this.f9214z0 = true;
            return false;
        }
        if (this.f9190n0) {
            C2469f.m18566f(this.f9203u.m19835u(this.f9201t));
            this.f9190n0 = false;
        }
        if (this.f9192o0) {
            if (this.f9203u.m19830z()) {
                return true;
            }
            m19770a0();
            this.f9192o0 = false;
            m19793F0();
            if (!this.f9188m0) {
                return false;
            }
        }
        m19790M();
        if (this.f9203u.m19830z()) {
            this.f9203u.m20837p();
        }
        return this.f9203u.m19830z() || this.f9212y0 || this.f9192o0;
    }

    /* renamed from: P */
    private int m19788P(String str) {
        int i = C2500p0.f10500a;
        if (i <= 25 && "OMX.Exynos.avc.dec.secure".equals(str)) {
            String str2 = C2500p0.f10503d;
            if (str2.startsWith("SM-T585") || str2.startsWith("SM-A510") || str2.startsWith("SM-A520") || str2.startsWith("SM-J700")) {
                return 2;
            }
        }
        if (i < 24) {
            if (!"OMX.Nvidia.h264.decode".equals(str) && !"OMX.Nvidia.h264.decode.secure".equals(str)) {
                return 0;
            }
            String str3 = C2500p0.f10501b;
            return ("flounder".equals(str3) || "flounder_lte".equals(str3) || "grouper".equals(str3) || "tilapia".equals(str3)) ? 1 : 0;
        }
        return 0;
    }

    @TargetApi(23)
    /* renamed from: P0 */
    private void m19787P0() {
        int i = this.f9200s0;
        if (i == 1) {
            m19752k0();
        } else if (i == 2) {
            m19752k0();
            m19751k1();
        } else if (i == 3) {
            m19780T0();
        } else {
            this.f9214z0 = true;
            mo19776V0();
        }
    }

    /* renamed from: Q */
    private static boolean m19786Q(String str, C2545v0 c2545v0) {
        return C2500p0.f10500a < 21 && c2545v0.f10698n.isEmpty() && "OMX.MTK.VIDEO.DECODER.AVC".equals(str);
    }

    /* renamed from: R */
    private static boolean m19785R(String str) {
        if (C2500p0.f10500a < 21 && "OMX.SEC.mp3.dec".equals(str) && "samsung".equals(C2500p0.f10502c)) {
            String str2 = C2500p0.f10501b;
            if (str2.startsWith("baffin") || str2.startsWith("grand") || str2.startsWith("fortuna") || str2.startsWith("gprimelte") || str2.startsWith("j2y18lte") || str2.startsWith("ms01")) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: R0 */
    private void m19784R0() {
        this.f9206v0 = true;
        MediaFormat mo19680c = this.f9162M.mo19680c();
        if (this.f9170U != 0 && mo19680c.getInteger("width") == 32 && mo19680c.getInteger("height") == 32) {
            this.f9179d0 = true;
            return;
        }
        if (this.f9177b0) {
            mo19680c.setInteger("channel-count", 1);
        }
        this.f9164O = mo19680c;
        this.f9165P = true;
    }

    /* renamed from: S */
    private static boolean m19783S(String str) {
        int i = C2500p0.f10500a;
        if (i > 23 || !"OMX.google.vorbis.decoder".equals(str)) {
            if (i <= 19) {
                String str2 = C2500p0.f10501b;
                if (("hb2000".equals(str2) || "stvm8".equals(str2)) && ("OMX.amlogic.avc.decoder.awesome".equals(str) || "OMX.amlogic.avc.decoder.awesome.secure".equals(str))) {
                }
            }
            return false;
        }
        return true;
    }

    /* renamed from: S0 */
    private boolean m19782S0(boolean z) {
        C2550w0 m20610z = m20610z();
        this.f9197r.mo19120f();
        int m20615K = m20615K(m20610z, this.f9197r, z);
        if (m20615K == -5) {
            mo11784K0(m20610z);
            return true;
        } else if (m20615K != -4 || !this.f9197r.m20850k()) {
            return false;
        } else {
            this.f9212y0 = true;
            m19787P0();
            return false;
        }
    }

    /* renamed from: T */
    private static boolean m19781T(String str) {
        return C2500p0.f10500a == 21 && "OMX.google.aac.decoder".equals(str);
    }

    /* renamed from: T0 */
    private void m19780T0() {
        m19778U0();
        m19793F0();
    }

    /* renamed from: U */
    private static boolean m19779U(C2115s c2115s) {
        String str = c2115s.f9130a;
        int i = C2500p0.f10500a;
        return (i <= 25 && "OMX.rk.video_decoder.avc".equals(str)) || (i <= 17 && "OMX.allwinner.video.decoder.avc".equals(str)) || ((i <= 29 && ("OMX.broadcom.video_decoder.tunnel".equals(str) || "OMX.broadcom.video_decoder.tunnel.secure".equals(str))) || ("Amazon".equals(C2500p0.f10502c) && "AFTS".equals(C2500p0.f10503d) && c2115s.f9136g));
    }

    /* renamed from: V */
    private static boolean m19777V(String str) {
        int i = C2500p0.f10500a;
        return i < 18 || (i == 18 && ("OMX.SEC.avc.dec".equals(str) || "OMX.SEC.avc.dec.secure".equals(str))) || (i == 19 && C2500p0.f10503d.startsWith("SM-G800") && ("OMX.Exynos.avc.dec".equals(str) || "OMX.Exynos.avc.dec.secure".equals(str)));
    }

    /* renamed from: W */
    private static boolean m19775W(String str, C2545v0 c2545v0) {
        return C2500p0.f10500a <= 18 && c2545v0.f10709y == 1 && "OMX.MTK.AUDIO.DECODER.MP3".equals(str);
    }

    /* renamed from: X */
    private static boolean m19774X(String str) {
        return C2500p0.f10500a == 29 && "c2.android.aac.decoder".equals(str);
    }

    /* renamed from: Y0 */
    private void m19772Y0() {
        this.f9183h0 = -1;
        this.f9199s.f7757c = null;
    }

    /* renamed from: Z0 */
    private void m19771Z0() {
        this.f9184i0 = -1;
        this.f9185j0 = null;
    }

    /* renamed from: a0 */
    private void m19770a0() {
        this.f9192o0 = false;
        this.f9203u.mo19120f();
        this.f9201t.mo19120f();
        this.f9190n0 = false;
        this.f9188m0 = false;
    }

    /* renamed from: a1 */
    private void m19769a1(AbstractC1865v abstractC1865v) {
        C1864u.m20652a(this.f9148D, abstractC1865v);
        this.f9148D = abstractC1865v;
    }

    /* renamed from: b0 */
    private boolean m19768b0() {
        if (this.f9202t0) {
            this.f9198r0 = 1;
            if (this.f9172W || this.f9174Y) {
                this.f9200s0 = 3;
                return false;
            }
            this.f9200s0 = 1;
        }
        return true;
    }

    /* renamed from: c0 */
    private void m19766c0() {
        if (!this.f9202t0) {
            m19780T0();
            return;
        }
        this.f9198r0 = 1;
        this.f9200s0 = 3;
    }

    @TargetApi(23)
    /* renamed from: d0 */
    private boolean m19764d0() {
        if (this.f9202t0) {
            this.f9198r0 = 1;
            if (this.f9172W || this.f9174Y) {
                this.f9200s0 = 3;
                return false;
            }
            this.f9200s0 = 2;
        } else {
            m19751k1();
        }
        return true;
    }

    /* renamed from: d1 */
    private void m19763d1(AbstractC1865v abstractC1865v) {
        C1864u.m20652a(this.f9152G, abstractC1865v);
        this.f9152G = abstractC1865v;
    }

    /* renamed from: e0 */
    private boolean m19762e0(long j, long j2) {
        boolean z;
        boolean mo11772Q0;
        int mo19676g;
        if (!m19740y0()) {
            if (!this.f9175Z || !this.f9204u0) {
                mo19676g = this.f9162M.mo19676g(this.f9209x);
            } else {
                try {
                    mo19676g = this.f9162M.mo19676g(this.f9209x);
                } catch (IllegalStateException unused) {
                    m19787P0();
                    if (this.f9214z0) {
                        m19778U0();
                    }
                    return false;
                }
            }
            if (mo19676g < 0) {
                if (mo19676g == -2) {
                    m19784R0();
                    return true;
                }
                if (this.f9180e0 && (this.f9212y0 || this.f9198r0 == 2)) {
                    m19787P0();
                }
                return false;
            } else if (this.f9179d0) {
                this.f9179d0 = false;
                this.f9162M.mo19674i(mo19676g, false);
                return true;
            } else {
                MediaCodec.BufferInfo bufferInfo = this.f9209x;
                if (bufferInfo.size == 0 && (bufferInfo.flags & 4) != 0) {
                    m19787P0();
                    return false;
                }
                this.f9184i0 = mo19676g;
                ByteBuffer mo19669n = this.f9162M.mo19669n(mo19676g);
                this.f9185j0 = mo19669n;
                if (mo19669n != null) {
                    mo19669n.position(this.f9209x.offset);
                    ByteBuffer byteBuffer = this.f9185j0;
                    MediaCodec.BufferInfo bufferInfo2 = this.f9209x;
                    byteBuffer.limit(bufferInfo2.offset + bufferInfo2.size);
                }
                if (this.f9176a0) {
                    MediaCodec.BufferInfo bufferInfo3 = this.f9209x;
                    if (bufferInfo3.presentationTimeUs == 0 && (bufferInfo3.flags & 4) != 0) {
                        long j3 = this.f9208w0;
                        if (j3 != -9223372036854775807L) {
                            bufferInfo3.presentationTimeUs = j3;
                        }
                    }
                }
                this.f9186k0 = m19797B0(this.f9209x.presentationTimeUs);
                long j4 = this.f9210x0;
                long j5 = this.f9209x.presentationTimeUs;
                this.f9187l0 = j4 == j5;
                m19749l1(j5);
            }
        }
        if (!this.f9175Z || !this.f9204u0) {
            z = false;
            AbstractC2111q abstractC2111q = this.f9162M;
            ByteBuffer byteBuffer2 = this.f9185j0;
            int i = this.f9184i0;
            MediaCodec.BufferInfo bufferInfo4 = this.f9209x;
            mo11772Q0 = mo11772Q0(j, j2, abstractC2111q, byteBuffer2, i, bufferInfo4.flags, 1, bufferInfo4.presentationTimeUs, this.f9186k0, this.f9187l0, this.f9146C);
        } else {
            try {
                AbstractC2111q abstractC2111q2 = this.f9162M;
                ByteBuffer byteBuffer3 = this.f9185j0;
                int i2 = this.f9184i0;
                MediaCodec.BufferInfo bufferInfo5 = this.f9209x;
                z = false;
                try {
                    mo11772Q0 = mo11772Q0(j, j2, abstractC2111q2, byteBuffer3, i2, bufferInfo5.flags, 1, bufferInfo5.presentationTimeUs, this.f9186k0, this.f9187l0, this.f9146C);
                } catch (IllegalStateException unused2) {
                    m19787P0();
                    if (this.f9214z0) {
                        m19778U0();
                    }
                    return z;
                }
            } catch (IllegalStateException unused3) {
                z = false;
            }
        }
        if (mo11772Q0) {
            mo11780M0(this.f9209x.presentationTimeUs);
            boolean z2 = (this.f9209x.flags & 4) != 0;
            m19771Z0();
            if (!z2) {
                return true;
            }
            m19787P0();
        }
        return z;
    }

    /* renamed from: e1 */
    private boolean m19761e1(long j) {
        return this.f9158J == -9223372036854775807L || SystemClock.elapsedRealtime() - j < this.f9158J;
    }

    /* renamed from: f0 */
    private boolean m19760f0(C2115s c2115s, C2545v0 c2545v0, AbstractC1865v abstractC1865v, AbstractC1865v abstractC1865v2) {
        C1824e0 m19743u0;
        if (abstractC1865v == abstractC1865v2) {
            return false;
        }
        if (abstractC1865v2 == null || abstractC1865v == null || C2500p0.f10500a < 23) {
            return true;
        }
        UUID uuid = C1880i0.f7981e;
        if (uuid.equals(abstractC1865v.mo20649c()) || uuid.equals(abstractC1865v2.mo20649c()) || (m19743u0 = m19743u0(abstractC1865v2)) == null) {
            return true;
        }
        return !c2115s.f9136g && m19791H0(m19743u0, c2545v0);
    }

    /* renamed from: i1 */
    public static boolean m19755i1(C2545v0 c2545v0) {
        Class<? extends AbstractC1816c0> cls = c2545v0.f10683G;
        return cls == null || C1824e0.class.equals(cls);
    }

    /* renamed from: j0 */
    private boolean m19754j0() {
        AbstractC2111q abstractC2111q = this.f9162M;
        if (abstractC2111q == null || this.f9198r0 == 2 || this.f9212y0) {
            return false;
        }
        if (this.f9183h0 < 0) {
            int mo19677f = abstractC2111q.mo19677f();
            this.f9183h0 = mo19677f;
            if (mo19677f < 0) {
                return false;
            }
            this.f9199s.f7757c = this.f9162M.mo19672k(mo19677f);
            this.f9199s.mo19120f();
        }
        if (this.f9198r0 == 1) {
            if (!this.f9180e0) {
                this.f9204u0 = true;
                this.f9162M.mo19670m(this.f9183h0, 0, 0, 0L, 4);
                m19772Y0();
            }
            this.f9198r0 = 2;
            return false;
        } else if (this.f9178c0) {
            this.f9178c0 = false;
            ByteBuffer byteBuffer = this.f9199s.f7757c;
            byte[] bArr = f9141m;
            byteBuffer.put(bArr);
            this.f9162M.mo19670m(this.f9183h0, 0, bArr.length, 0L, 0);
            m19772Y0();
            this.f9202t0 = true;
            return true;
        } else {
            if (this.f9196q0 == 1) {
                for (int i = 0; i < this.f9163N.f10698n.size(); i++) {
                    this.f9199s.f7757c.put(this.f9163N.f10698n.get(i));
                }
                this.f9196q0 = 2;
            }
            int position = this.f9199s.f7757c.position();
            C2550w0 m20610z = m20610z();
            int m20615K = m20615K(m20610z, this.f9199s, false);
            if (mo18257f()) {
                this.f9210x0 = this.f9208w0;
            }
            if (m20615K == -3) {
                return false;
            }
            if (m20615K == -5) {
                if (this.f9196q0 == 2) {
                    this.f9199s.mo19120f();
                    this.f9196q0 = 1;
                }
                mo11784K0(m20610z);
                return true;
            } else if (this.f9199s.m20850k()) {
                if (this.f9196q0 == 2) {
                    this.f9199s.mo19120f();
                    this.f9196q0 = 1;
                }
                this.f9212y0 = true;
                if (!this.f9202t0) {
                    m19787P0();
                    return false;
                }
                try {
                    if (!this.f9180e0) {
                        this.f9204u0 = true;
                        this.f9162M.mo19670m(this.f9183h0, 0, 0, 0L, 4);
                        m19772Y0();
                    }
                    return false;
                } catch (MediaCodec.CryptoException e) {
                    throw m20613w(e, this.f9144B);
                }
            } else if (!this.f9202t0 && !this.f9199s.m20849l()) {
                this.f9199s.mo19120f();
                if (this.f9196q0 == 2) {
                    this.f9196q0 = 1;
                }
                return true;
            } else {
                boolean m20836q = this.f9199s.m20836q();
                if (m20836q) {
                    this.f9199s.f7756b.m20846b(position);
                }
                if (this.f9171V && !m20836q) {
                    C2516z.m18268b(this.f9199s.f7757c);
                    if (this.f9199s.f7757c.position() == 0) {
                        return true;
                    }
                    this.f9171V = false;
                }
                C1790f c1790f = this.f9199s;
                long j = c1790f.f7759e;
                C2110p c2110p = this.f9181f0;
                if (c2110p != null) {
                    j = c2110p.m19827c(this.f9144B, c1790f);
                }
                long j2 = j;
                if (this.f9199s.m20851j()) {
                    this.f9207w.add(Long.valueOf(j2));
                }
                if (this.f9143A0) {
                    this.f9205v.m18510a(j2, this.f9144B);
                    this.f9143A0 = false;
                }
                C2110p c2110p2 = this.f9181f0;
                long j3 = this.f9208w0;
                this.f9208w0 = c2110p2 != null ? Math.max(j3, this.f9199s.f7759e) : Math.max(j3, j2);
                this.f9199s.m20837p();
                if (this.f9199s.m20852i()) {
                    mo11740x0(this.f9199s);
                }
                mo11775O0(this.f9199s);
                try {
                    if (m20836q) {
                        this.f9162M.mo19681b(this.f9183h0, 0, this.f9199s.f7756b, j2, 0);
                    } else {
                        this.f9162M.mo19670m(this.f9183h0, 0, this.f9199s.f7757c.limit(), j2, 0);
                    }
                    m19772Y0();
                    this.f9202t0 = true;
                    this.f9196q0 = 0;
                    this.f9153G0.f7747c++;
                    return true;
                } catch (MediaCodec.CryptoException e2) {
                    throw m20613w(e2, this.f9144B);
                }
            }
        }
    }

    /* renamed from: j1 */
    private boolean m19753j1(C2545v0 c2545v0) {
        if (C2500p0.f10500a < 23) {
            return true;
        }
        float mo11748r0 = mo11748r0(this.f9161L, c2545v0, m20617B());
        float f = this.f9166Q;
        if (f == mo11748r0) {
            return true;
        }
        if (mo11748r0 == -1.0f) {
            m19766c0();
            return false;
        } else if (f == -1.0f && mo11748r0 <= this.f9195q) {
            return true;
        } else {
            Bundle bundle = new Bundle();
            bundle.putFloat("operating-rate", mo11748r0);
            this.f9162M.mo19679d(bundle);
            this.f9166Q = mo11748r0;
            return true;
        }
    }

    /* renamed from: k0 */
    private void m19752k0() {
        try {
            this.f9162M.flush();
        } finally {
            mo11765W0();
        }
    }

    /* renamed from: k1 */
    private void m19751k1() {
        try {
            this.f9154H.setMediaDrmSession(m19743u0(this.f9152G).f7841c);
            m19769a1(this.f9152G);
            this.f9198r0 = 0;
            this.f9200s0 = 0;
        } catch (MediaCryptoException e) {
            throw m20613w(e, this.f9144B);
        }
    }

    /* renamed from: n0 */
    private List<C2115s> m19747n0(boolean z) {
        List<C2115s> mo11745t0 = mo11745t0(this.f9191o, this.f9144B, z);
        if (mo11745t0.isEmpty() && z) {
            mo11745t0 = mo11745t0(this.f9191o, this.f9144B, false);
            if (!mo11745t0.isEmpty()) {
                String str = this.f9144B.f10696l;
                String valueOf = String.valueOf(mo11745t0);
                StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 99 + valueOf.length());
                sb.append("Drm session requires secure decoder for ");
                sb.append(str);
                sb.append(", but no secure decoder available. Trying to proceed with ");
                sb.append(valueOf);
                sb.append(".");
                C2509u.m18303h("MediaCodecRenderer", sb.toString());
            }
        }
        return mo11745t0;
    }

    /* renamed from: u0 */
    private C1824e0 m19743u0(AbstractC1865v abstractC1865v) {
        AbstractC1816c0 mo20646f = abstractC1865v.mo20646f();
        if (mo20646f == null || (mo20646f instanceof C1824e0)) {
            return (C1824e0) mo20646f;
        }
        String valueOf = String.valueOf(mo20646f);
        StringBuilder sb = new StringBuilder(valueOf.length() + 42);
        sb.append("Expecting FrameworkMediaCrypto but found: ");
        sb.append(valueOf);
        throw m20613w(new IllegalArgumentException(sb.toString()), this.f9144B);
    }

    /* renamed from: y0 */
    private boolean m19740y0() {
        return this.f9184i0 >= 0;
    }

    /* renamed from: z0 */
    private void m19739z0(C2545v0 c2545v0) {
        m19770a0();
        String str = c2545v0.f10696l;
        if ("audio/mp4a-latm".equals(str) || "audio/mpeg".equals(str) || "audio/opus".equals(str)) {
            this.f9203u.m19836A(32);
        } else {
            this.f9203u.m19836A(1);
        }
        this.f9188m0 = true;
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC1875h0
    /* renamed from: D */
    public void mo11799D() {
        this.f9144B = null;
        this.f9155H0 = -9223372036854775807L;
        this.f9157I0 = -9223372036854775807L;
        this.f9159J0 = 0;
        if (this.f9152G == null && this.f9148D == null) {
            m19748m0();
        } else {
            mo11793G();
        }
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC1875h0
    /* renamed from: E */
    public void mo11797E(boolean z, boolean z2) {
        this.f9153G0 = new C1788d();
    }

    /* renamed from: E0 */
    protected boolean m19794E0() {
        return false;
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC1875h0
    /* renamed from: F */
    public void mo11795F(long j, boolean z) {
        this.f9212y0 = false;
        this.f9214z0 = false;
        this.f9145B0 = false;
        if (this.f9188m0) {
            this.f9203u.mo19120f();
            this.f9201t.mo19120f();
            this.f9190n0 = false;
        } else {
            m19750l0();
        }
        if (this.f9205v.m18499l() > 0) {
            this.f9143A0 = true;
        }
        this.f9205v.m18508c();
        int i = this.f9159J0;
        if (i != 0) {
            this.f9157I0 = this.f9213z[i - 1];
            this.f9155H0 = this.f9211y[i - 1];
            this.f9159J0 = 0;
        }
    }

    /* renamed from: F0 */
    public final void m19793F0() {
        C2545v0 c2545v0;
        if (this.f9162M != null || this.f9188m0 || (c2545v0 = this.f9144B) == null) {
            return;
        }
        if (this.f9152G == null && mo19758g1(c2545v0)) {
            m19739z0(this.f9144B);
            return;
        }
        m19769a1(this.f9152G);
        String str = this.f9144B.f10696l;
        AbstractC1865v abstractC1865v = this.f9148D;
        if (abstractC1865v != null) {
            if (this.f9154H == null) {
                C1824e0 m19743u0 = m19743u0(abstractC1865v);
                if (m19743u0 != null) {
                    try {
                        MediaCrypto mediaCrypto = new MediaCrypto(m19743u0.f7840b, m19743u0.f7841c);
                        this.f9154H = mediaCrypto;
                        this.f9156I = !m19743u0.f7842d && mediaCrypto.requiresSecureDecoderComponent(str);
                    } catch (MediaCryptoException e) {
                        throw m20613w(e, this.f9144B);
                    }
                } else if (this.f9148D.mo20645g() == null) {
                    return;
                }
            }
            if (C1824e0.f7839a) {
                int state = this.f9148D.getState();
                if (state == 1) {
                    throw m20613w(this.f9148D.mo20645g(), this.f9144B);
                }
                if (state != 4) {
                    return;
                }
            }
        }
        try {
            m19792G0(this.f9154H, this.f9156I);
        } catch (C2117a e2) {
            throw m20613w(e2, this.f9144B);
        }
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC1875h0
    /* renamed from: G */
    public void mo11793G() {
        try {
            m19770a0();
            m19778U0();
        } finally {
            m19763d1(null);
        }
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC1875h0
    /* renamed from: H */
    public void mo11791H() {
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC1875h0
    /* renamed from: I */
    public void mo11789I() {
    }

    /* renamed from: I0 */
    protected abstract void mo11788I0(String str, long j, long j2);

    @Override // p063c.p120j.p121a.p122a.AbstractC1875h0
    /* renamed from: J */
    protected void mo11852J(C2545v0[] c2545v0Arr, long j, long j2) {
        boolean z = true;
        if (this.f9157I0 == -9223372036854775807L) {
            if (this.f9155H0 != -9223372036854775807L) {
                z = false;
            }
            C2469f.m18566f(z);
            this.f9155H0 = j;
            this.f9157I0 = j2;
            return;
        }
        int i = this.f9159J0;
        long[] jArr = this.f9213z;
        if (i == jArr.length) {
            long j3 = jArr[i - 1];
            StringBuilder sb = new StringBuilder(65);
            sb.append("Too many stream changes, so dropping offset: ");
            sb.append(j3);
            C2509u.m18303h("MediaCodecRenderer", sb.toString());
        } else {
            this.f9159J0 = i + 1;
        }
        long[] jArr2 = this.f9211y;
        int i2 = this.f9159J0;
        jArr2[i2 - 1] = j;
        this.f9213z[i2 - 1] = j2;
        this.f9142A[i2 - 1] = this.f9208w0;
    }

    /* renamed from: J0 */
    protected abstract void mo11786J0(String str);

    /* JADX WARN: Code restructure failed: missing block: B:36:0x0086, code lost:
        if (m19764d0() == false) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00d5, code lost:
        r7 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00b8, code lost:
        if (m19764d0() == false) goto L37;
     */
    /* renamed from: K0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1792g mo11784K0(C2550w0 c2550w0) {
        int i;
        boolean z = true;
        this.f9143A0 = true;
        C2545v0 c2545v0 = (C2545v0) C2469f.m18567e(c2550w0.f10750b);
        if (c2545v0.f10696l != null) {
            m19763d1(c2550w0.f10749a);
            this.f9144B = c2545v0;
            if (this.f9188m0) {
                this.f9192o0 = true;
                return null;
            }
            AbstractC2111q abstractC2111q = this.f9162M;
            if (abstractC2111q == null) {
                if (!m19794E0()) {
                    this.f9167R = null;
                }
                m19793F0();
                return null;
            }
            C2115s c2115s = this.f9169T;
            C2545v0 c2545v02 = this.f9163N;
            if (m19760f0(c2115s, c2545v0, this.f9148D, this.f9152G)) {
                m19766c0();
                return new C1792g(c2115s.f9130a, c2545v02, c2545v0, 0, 128);
            }
            boolean z2 = this.f9152G != this.f9148D;
            C2469f.m18566f(!z2 || C2500p0.f10500a >= 23);
            C1792g mo11776O = mo11776O(c2115s, c2545v02, c2545v0);
            int i2 = mo11776O.f7768d;
            if (i2 != 0) {
                if (i2 == 1) {
                    if (m19753j1(c2545v0)) {
                        this.f9163N = c2545v0;
                        if (!z2) {
                        }
                    }
                    i = 16;
                } else if (i2 == 2) {
                    if (m19753j1(c2545v0)) {
                        this.f9194p0 = true;
                        this.f9196q0 = 1;
                        int i3 = this.f9170U;
                        if (i3 != 2 && (i3 != 1 || c2545v0.f10701q != c2545v02.f10701q || c2545v0.f10702r != c2545v02.f10702r)) {
                            z = false;
                        }
                        this.f9178c0 = z;
                        this.f9163N = c2545v0;
                        if (z2) {
                        }
                    }
                    i = 16;
                } else if (i2 != 3) {
                    throw new IllegalStateException();
                } else {
                    if (m19753j1(c2545v0)) {
                        this.f9163N = c2545v0;
                        if (z2) {
                        }
                    }
                    i = 16;
                }
                return (mo11776O.f7768d != 0 || (this.f9162M == abstractC2111q && this.f9200s0 != 3)) ? mo11776O : new C1792g(c2115s.f9130a, c2545v02, c2545v0, 0, i);
            }
            m19766c0();
            i = 0;
            if (mo11776O.f7768d != 0) {
            }
        }
        throw m20613w(new IllegalArgumentException(), c2545v0);
    }

    /* renamed from: L0 */
    protected abstract void mo11782L0(C2545v0 c2545v0, MediaFormat mediaFormat);

    /* renamed from: M0 */
    public void mo11780M0(long j) {
        while (true) {
            int i = this.f9159J0;
            if (i == 0 || j < this.f9142A[0]) {
                return;
            }
            long[] jArr = this.f9211y;
            this.f9155H0 = jArr[0];
            this.f9157I0 = this.f9213z[0];
            int i2 = i - 1;
            this.f9159J0 = i2;
            System.arraycopy(jArr, 1, jArr, 0, i2);
            long[] jArr2 = this.f9213z;
            System.arraycopy(jArr2, 1, jArr2, 0, this.f9159J0);
            long[] jArr3 = this.f9142A;
            System.arraycopy(jArr3, 1, jArr3, 0, this.f9159J0);
            mo11778N0();
        }
    }

    /* renamed from: N0 */
    public void mo11778N0() {
    }

    /* renamed from: O */
    protected abstract C1792g mo11776O(C2115s c2115s, C2545v0 c2545v0, C2545v0 c2545v02);

    /* renamed from: O0 */
    protected abstract void mo11775O0(C1790f c1790f);

    /* renamed from: Q0 */
    protected abstract boolean mo11772Q0(long j, long j2, AbstractC2111q abstractC2111q, ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, C2545v0 c2545v0);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [c.j.a.a.g2.v, android.media.MediaCrypto] */
    /* renamed from: U0 */
    public void m19778U0() {
        try {
            AbstractC2111q abstractC2111q = this.f9162M;
            if (abstractC2111q != null) {
                abstractC2111q.release();
                this.f9153G0.f7746b++;
                mo11786J0(this.f9169T.f9130a);
            }
            this.f9162M = null;
            try {
                MediaCrypto mediaCrypto = this.f9154H;
                if (mediaCrypto != null) {
                    mediaCrypto.release();
                }
            } finally {
            }
        } catch (Throwable th) {
            this.f9162M = null;
            try {
                MediaCrypto mediaCrypto2 = this.f9154H;
                if (mediaCrypto2 != null) {
                    mediaCrypto2.release();
                }
                throw th;
            } finally {
            }
        }
    }

    /* renamed from: V0 */
    protected void mo19776V0() {
    }

    /* renamed from: W0 */
    public void mo11765W0() {
        m19772Y0();
        m19771Z0();
        this.f9182g0 = -9223372036854775807L;
        this.f9204u0 = false;
        this.f9202t0 = false;
        this.f9178c0 = false;
        this.f9179d0 = false;
        this.f9186k0 = false;
        this.f9187l0 = false;
        this.f9207w.clear();
        this.f9208w0 = -9223372036854775807L;
        this.f9210x0 = -9223372036854775807L;
        C2110p c2110p = this.f9181f0;
        if (c2110p != null) {
            c2110p.m19828b();
        }
        this.f9198r0 = 0;
        this.f9200s0 = 0;
        this.f9196q0 = this.f9194p0 ? 1 : 0;
    }

    /* renamed from: X0 */
    protected void m19773X0() {
        mo11765W0();
        this.f9151F0 = null;
        this.f9181f0 = null;
        this.f9167R = null;
        this.f9169T = null;
        this.f9163N = null;
        this.f9164O = null;
        this.f9165P = false;
        this.f9206v0 = false;
        this.f9166Q = -1.0f;
        this.f9170U = 0;
        this.f9171V = false;
        this.f9172W = false;
        this.f9173X = false;
        this.f9174Y = false;
        this.f9175Z = false;
        this.f9176a0 = false;
        this.f9177b0 = false;
        this.f9180e0 = false;
        this.f9194p0 = false;
        this.f9196q0 = 0;
        this.f9156I = false;
    }

    /* renamed from: Y */
    protected abstract void mo11762Y(C2115s c2115s, AbstractC2111q abstractC2111q, C2545v0 c2545v0, MediaCrypto mediaCrypto, float f);

    /* renamed from: Z */
    protected C2114r mo11760Z(Throwable th, C2115s c2115s) {
        return new C2114r(th, c2115s);
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2537s1
    /* renamed from: a */
    public final int mo11849a(C2545v0 c2545v0) {
        try {
            return mo11757h1(this.f9191o, c2545v0);
        } catch (C2119v.C2122c e) {
            throw m20613w(e, c2545v0);
        }
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2521q1
    /* renamed from: b */
    public boolean mo11848b() {
        return this.f9214z0;
    }

    /* renamed from: b1 */
    public final void m19767b1() {
        this.f9145B0 = true;
    }

    /* renamed from: c1 */
    public final void m19765c1(C2456p0 c2456p0) {
        this.f9151F0 = c2456p0;
    }

    /* renamed from: f1 */
    protected boolean mo11758f1(C2115s c2115s) {
        return true;
    }

    /* renamed from: g0 */
    public void m19759g0(boolean z) {
        this.f9147C0 = z;
    }

    /* renamed from: g1 */
    protected boolean mo19758g1(C2545v0 c2545v0) {
        return false;
    }

    /* renamed from: h0 */
    public void m19757h0(boolean z) {
        this.f9149D0 = z;
    }

    /* renamed from: h1 */
    protected abstract int mo11757h1(AbstractC2118u abstractC2118u, C2545v0 c2545v0);

    /* renamed from: i0 */
    public void m19756i0(boolean z) {
        this.f9150E0 = z;
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2521q1
    public boolean isReady() {
        return this.f9144B != null && (m20616C() || m19740y0() || (this.f9182g0 != -9223372036854775807L && SystemClock.elapsedRealtime() < this.f9182g0));
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC1875h0, p063c.p120j.p121a.p122a.AbstractC2521q1
    /* renamed from: k */
    public void mo11756k(float f, float f2) {
        this.f9160K = f;
        this.f9161L = f2;
        if (this.f9162M == null || this.f9200s0 == 3 || getState() == 0) {
            return;
        }
        m19753j1(this.f9163N);
    }

    /* renamed from: l0 */
    public final boolean m19750l0() {
        boolean m19748m0 = m19748m0();
        if (m19748m0) {
            m19793F0();
        }
        return m19748m0;
    }

    /* renamed from: l1 */
    public final void m19749l1(long j) {
        boolean z;
        C2545v0 m18501j = this.f9205v.m18501j(j);
        if (m18501j == null && this.f9165P) {
            m18501j = this.f9205v.m18502i();
        }
        if (m18501j != null) {
            this.f9146C = m18501j;
            z = true;
        } else {
            z = false;
        }
        if (z || (this.f9165P && this.f9146C != null)) {
            mo11782L0(this.f9146C, this.f9164O);
            this.f9165P = false;
        }
    }

    /* renamed from: m0 */
    protected boolean m19748m0() {
        if (this.f9162M == null) {
            return false;
        }
        if (this.f9200s0 == 3 || this.f9172W || ((this.f9173X && !this.f9206v0) || (this.f9174Y && this.f9204u0))) {
            m19778U0();
            return true;
        }
        m19752k0();
        return false;
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC1875h0, p063c.p120j.p121a.p122a.AbstractC2537s1
    /* renamed from: n */
    public final int mo18062n() {
        return 8;
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2521q1
    /* renamed from: o */
    public void mo11847o(long j, long j2) {
        if (this.f9145B0) {
            this.f9145B0 = false;
            m19787P0();
        }
        C2456p0 c2456p0 = this.f9151F0;
        if (c2456p0 != null) {
            this.f9151F0 = null;
            throw c2456p0;
        }
        try {
            if (this.f9214z0) {
                mo19776V0();
            } else if (this.f9144B == null && !m19782S0(true)) {
            } else {
                m19793F0();
                if (this.f9188m0) {
                    C2496n0.m18474a("bypassRender");
                    while (m19789N(j, j2)) {
                    }
                } else if (this.f9162M == null) {
                    this.f9153G0.f7748d += m20614L(j);
                    m19782S0(false);
                    this.f9153G0.m20840c();
                } else {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    C2496n0.m18474a("drainAndFeed");
                    while (m19762e0(j, j2) && m19761e1(elapsedRealtime)) {
                    }
                    while (m19754j0() && m19761e1(elapsedRealtime)) {
                    }
                }
                C2496n0.m18472c();
                this.f9153G0.m20840c();
            }
        } catch (IllegalStateException e) {
            if (!m19796C0(e)) {
                throw e;
            }
            throw m20613w(mo11760Z(e, m19745p0()), this.f9144B);
        }
    }

    /* renamed from: o0 */
    public final AbstractC2111q m19746o0() {
        return this.f9162M;
    }

    /* renamed from: p0 */
    public final C2115s m19745p0() {
        return this.f9169T;
    }

    /* renamed from: q0 */
    protected boolean mo11750q0() {
        return false;
    }

    /* renamed from: r0 */
    protected abstract float mo11748r0(float f, C2545v0 c2545v0, C2545v0[] c2545v0Arr);

    /* renamed from: s0 */
    public final MediaFormat m19744s0() {
        return this.f9164O;
    }

    /* renamed from: t0 */
    protected abstract List<C2115s> mo11745t0(AbstractC2118u abstractC2118u, C2545v0 c2545v0, boolean z);

    /* renamed from: v0 */
    public final long m19742v0() {
        return this.f9157I0;
    }

    /* renamed from: w0 */
    public float m19741w0() {
        return this.f9160K;
    }

    /* renamed from: x0 */
    protected void mo11740x0(C1790f c1790f) {
    }
}
