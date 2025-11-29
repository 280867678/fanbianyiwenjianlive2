package p063c.p120j.p121a.p122a.p131i2.p136i0;

import android.util.Pair;
import android.util.SparseArray;
import com.arialyy.aria.core.command.NormalCmdFactory;
import com.arialyy.aria.core.listener.ISchedulers;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import com.google.android.exoplayer2.video.C4685j;
import com.google.android.exoplayer2.video.C4686k;
import com.google.android.exoplayer2.video.C4688l;
import com.google.android.exoplayer2.video.C4694o;
import com.just.agentweb.WebIndicator;
import com.taobao.sophix.PatchStatus;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;
import p063c.p120j.p121a.p122a.C1876h1;
import p063c.p120j.p121a.p122a.C1880i0;
import p063c.p120j.p121a.p122a.C2545v0;
import p063c.p120j.p121a.p122a.p124c2.C1728k;
import p063c.p120j.p121a.p122a.p124c2.C1732l;
import p063c.p120j.p121a.p122a.p128g2.C1860t;
import p063c.p120j.p121a.p122a.p131i2.AbstractC1891b0;
import p063c.p120j.p121a.p122a.p131i2.AbstractC1941j;
import p063c.p120j.p121a.p122a.p131i2.AbstractC1952k;
import p063c.p120j.p121a.p122a.p131i2.AbstractC1986l;
import p063c.p120j.p121a.p122a.p131i2.AbstractC2062o;
import p063c.p120j.p121a.p122a.p131i2.AbstractC2084y;
import p063c.p120j.p121a.p122a.p131i2.C1901e;
import p063c.p120j.p121a.p122a.p131i2.C2083x;
import p063c.p120j.p121a.p122a.p167p2.C2461b0;
import p063c.p120j.p121a.p122a.p167p2.C2469f;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;
import p063c.p120j.p121a.p122a.p167p2.C2509u;
import p063c.p120j.p121a.p122a.p167p2.C2510v;
import p063c.p120j.p121a.p122a.p167p2.C2512x;
import p063c.p120j.p121a.p122a.p167p2.C2516z;
import p063c.p120j.p184b.p186b.AbstractC2758q;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* renamed from: c.j.a.a.i2.i0.e */
/* loaded from: classes.dex */
public class C1934e implements AbstractC1941j {

    /* renamed from: a */
    public static final AbstractC2062o f8196a = C1928a.f8186b;

    /* renamed from: b */
    private static final byte[] f8197b = {49, 10, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 10};

    /* renamed from: c */
    private static final byte[] f8198c = C2500p0.m18391j0("Format: Start, End, ReadOrder, Layer, Style, Name, MarginL, MarginR, MarginV, Effect, Text");

    /* renamed from: d */
    private static final byte[] f8199d = {68, 105, 97, 108, 111, 103, 117, 101, 58, 32, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44};

    /* renamed from: e */
    private static final UUID f8200e = new UUID(72057594037932032L, -9223371306706625679L);

    /* renamed from: f */
    private static final Map<String, Integer> f8201f;

    /* renamed from: A */
    private C1937c f8202A;

    /* renamed from: B */
    private boolean f8203B;

    /* renamed from: C */
    private int f8204C;

    /* renamed from: D */
    private long f8205D;

    /* renamed from: E */
    private boolean f8206E;

    /* renamed from: F */
    private long f8207F;

    /* renamed from: G */
    private long f8208G;

    /* renamed from: H */
    private long f8209H;

    /* renamed from: I */
    private C2510v f8210I;

    /* renamed from: J */
    private C2510v f8211J;

    /* renamed from: K */
    private boolean f8212K;

    /* renamed from: L */
    private boolean f8213L;

    /* renamed from: M */
    private int f8214M;

    /* renamed from: N */
    private long f8215N;

    /* renamed from: O */
    private long f8216O;

    /* renamed from: P */
    private int f8217P;

    /* renamed from: Q */
    private int f8218Q;

    /* renamed from: R */
    private int[] f8219R;

    /* renamed from: S */
    private int f8220S;

    /* renamed from: T */
    private int f8221T;

    /* renamed from: U */
    private int f8222U;

    /* renamed from: V */
    private int f8223V;

    /* renamed from: W */
    private boolean f8224W;

    /* renamed from: X */
    private int f8225X;

    /* renamed from: Y */
    private int f8226Y;

    /* renamed from: Z */
    private int f8227Z;

    /* renamed from: a0 */
    private boolean f8228a0;

    /* renamed from: b0 */
    private boolean f8229b0;

    /* renamed from: c0 */
    private boolean f8230c0;

    /* renamed from: d0 */
    private int f8231d0;

    /* renamed from: e0 */
    private byte f8232e0;

    /* renamed from: f0 */
    private boolean f8233f0;

    /* renamed from: g */
    private final AbstractC1933d f8234g;

    /* renamed from: g0 */
    private AbstractC1986l f8235g0;

    /* renamed from: h */
    private final C1940g f8236h;

    /* renamed from: i */
    private final SparseArray<C1937c> f8237i;

    /* renamed from: j */
    private final boolean f8238j;

    /* renamed from: k */
    private final C2461b0 f8239k;

    /* renamed from: l */
    private final C2461b0 f8240l;

    /* renamed from: m */
    private final C2461b0 f8241m;

    /* renamed from: n */
    private final C2461b0 f8242n;

    /* renamed from: o */
    private final C2461b0 f8243o;

    /* renamed from: p */
    private final C2461b0 f8244p;

    /* renamed from: q */
    private final C2461b0 f8245q;

    /* renamed from: r */
    private final C2461b0 f8246r;

    /* renamed from: s */
    private final C2461b0 f8247s;

    /* renamed from: t */
    private final C2461b0 f8248t;

    /* renamed from: u */
    private ByteBuffer f8249u;

    /* renamed from: v */
    private long f8250v;

    /* renamed from: w */
    private long f8251w;

    /* renamed from: x */
    private long f8252x;

    /* renamed from: y */
    private long f8253y;

    /* renamed from: z */
    private long f8254z;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.j.a.a.i2.i0.e$b */
    /* loaded from: classes.dex */
    public final class C1936b implements AbstractC1932c {
        private C1936b() {
            C1934e.this = r1;
        }

        @Override // p063c.p120j.p121a.p122a.p131i2.p136i0.AbstractC1932c
        /* renamed from: a */
        public void mo20414a(int i) {
            C1934e.this.m20427n(i);
        }

        @Override // p063c.p120j.p121a.p122a.p131i2.p136i0.AbstractC1932c
        /* renamed from: b */
        public int mo20413b(int i) {
            return C1934e.this.m20421t(i);
        }

        @Override // p063c.p120j.p121a.p122a.p131i2.p136i0.AbstractC1932c
        /* renamed from: c */
        public boolean mo20412c(int i) {
            return C1934e.this.m20416y(i);
        }

        @Override // p063c.p120j.p121a.p122a.p131i2.p136i0.AbstractC1932c
        /* renamed from: d */
        public void mo20411d(int i, int i2, AbstractC1952k abstractC1952k) {
            C1934e.this.m20430k(i, i2, abstractC1952k);
        }

        @Override // p063c.p120j.p121a.p122a.p131i2.p136i0.AbstractC1932c
        /* renamed from: e */
        public void mo20410e(int i, String str) {
            C1934e.this.m20441G(i, str);
        }

        @Override // p063c.p120j.p121a.p122a.p131i2.p136i0.AbstractC1932c
        /* renamed from: f */
        public void mo20409f(int i, double d) {
            C1934e.this.m20424q(i, d);
        }

        @Override // p063c.p120j.p121a.p122a.p131i2.p136i0.AbstractC1932c
        /* renamed from: g */
        public void mo20408g(int i, long j, long j2) {
            C1934e.this.m20442F(i, j, j2);
        }

        @Override // p063c.p120j.p121a.p122a.p131i2.p136i0.AbstractC1932c
        /* renamed from: h */
        public void mo20407h(int i, long j) {
            C1934e.this.m20418w(i, j);
        }
    }

    /* renamed from: c.j.a.a.i2.i0.e$c */
    /* loaded from: classes.dex */
    public static final class C1937c {

        /* renamed from: A */
        public int f8256A;

        /* renamed from: B */
        public int f8257B;

        /* renamed from: C */
        public int f8258C;

        /* renamed from: D */
        public float f8259D;

        /* renamed from: E */
        public float f8260E;

        /* renamed from: F */
        public float f8261F;

        /* renamed from: G */
        public float f8262G;

        /* renamed from: H */
        public float f8263H;

        /* renamed from: I */
        public float f8264I;

        /* renamed from: J */
        public float f8265J;

        /* renamed from: K */
        public float f8266K;

        /* renamed from: L */
        public float f8267L;

        /* renamed from: M */
        public float f8268M;

        /* renamed from: N */
        public byte[] f8269N;

        /* renamed from: O */
        public int f8270O;

        /* renamed from: P */
        public int f8271P;

        /* renamed from: Q */
        public int f8272Q;

        /* renamed from: R */
        public long f8273R;

        /* renamed from: S */
        public long f8274S;

        /* renamed from: T */
        public C1938d f8275T;

        /* renamed from: U */
        public boolean f8276U;

        /* renamed from: V */
        public boolean f8277V;

        /* renamed from: W */
        private String f8278W;

        /* renamed from: X */
        public AbstractC1891b0 f8279X;

        /* renamed from: Y */
        public int f8280Y;

        /* renamed from: a */
        public String f8281a;

        /* renamed from: b */
        public String f8282b;

        /* renamed from: c */
        public int f8283c;

        /* renamed from: d */
        public int f8284d;

        /* renamed from: e */
        public int f8285e;

        /* renamed from: f */
        public int f8286f;

        /* renamed from: g */
        private int f8287g;

        /* renamed from: h */
        public boolean f8288h;

        /* renamed from: i */
        public byte[] f8289i;

        /* renamed from: j */
        public AbstractC1891b0.C1892a f8290j;

        /* renamed from: k */
        public byte[] f8291k;

        /* renamed from: l */
        public C1860t f8292l;

        /* renamed from: m */
        public int f8293m;

        /* renamed from: n */
        public int f8294n;

        /* renamed from: o */
        public int f8295o;

        /* renamed from: p */
        public int f8296p;

        /* renamed from: q */
        public int f8297q;

        /* renamed from: r */
        public int f8298r;

        /* renamed from: s */
        public float f8299s;

        /* renamed from: t */
        public float f8300t;

        /* renamed from: u */
        public float f8301u;

        /* renamed from: v */
        public byte[] f8302v;

        /* renamed from: w */
        public int f8303w;

        /* renamed from: x */
        public boolean f8304x;

        /* renamed from: y */
        public int f8305y;

        /* renamed from: z */
        public int f8306z;

        private C1937c() {
            this.f8293m = -1;
            this.f8294n = -1;
            this.f8295o = -1;
            this.f8296p = -1;
            this.f8297q = 0;
            this.f8298r = -1;
            this.f8299s = 0.0f;
            this.f8300t = 0.0f;
            this.f8301u = 0.0f;
            this.f8302v = null;
            this.f8303w = -1;
            this.f8304x = false;
            this.f8305y = -1;
            this.f8306z = -1;
            this.f8256A = -1;
            this.f8257B = IjkMediaCodecInfo.RANK_MAX;
            this.f8258C = 200;
            this.f8259D = -1.0f;
            this.f8260E = -1.0f;
            this.f8261F = -1.0f;
            this.f8262G = -1.0f;
            this.f8263H = -1.0f;
            this.f8264I = -1.0f;
            this.f8265J = -1.0f;
            this.f8266K = -1.0f;
            this.f8267L = -1.0f;
            this.f8268M = -1.0f;
            this.f8270O = 1;
            this.f8271P = -1;
            this.f8272Q = WebIndicator.MAX_UNIFORM_SPEED_DURATION;
            this.f8273R = 0L;
            this.f8274S = 0L;
            this.f8277V = true;
            this.f8278W = "eng";
        }

        @EnsuresNonNull({"output"})
        /* renamed from: e */
        public void m20402e() {
            C2469f.m18567e(this.f8279X);
        }

        @EnsuresNonNull({"codecPrivate"})
        /* renamed from: f */
        private byte[] m20401f(String str) {
            byte[] bArr = this.f8291k;
            if (bArr == null) {
                String valueOf = String.valueOf(str);
                throw new C1876h1(valueOf.length() != 0 ? "Missing CodecPrivate for codec ".concat(valueOf) : new String("Missing CodecPrivate for codec "));
            }
            return bArr;
        }

        /* renamed from: g */
        private byte[] m20400g() {
            if (this.f8259D == -1.0f || this.f8260E == -1.0f || this.f8261F == -1.0f || this.f8262G == -1.0f || this.f8263H == -1.0f || this.f8264I == -1.0f || this.f8265J == -1.0f || this.f8266K == -1.0f || this.f8267L == -1.0f || this.f8268M == -1.0f) {
                return null;
            }
            byte[] bArr = new byte[25];
            ByteBuffer order = ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN);
            order.put((byte) 0);
            order.putShort((short) ((this.f8259D * 50000.0f) + 0.5f));
            order.putShort((short) ((this.f8260E * 50000.0f) + 0.5f));
            order.putShort((short) ((this.f8261F * 50000.0f) + 0.5f));
            order.putShort((short) ((this.f8262G * 50000.0f) + 0.5f));
            order.putShort((short) ((this.f8263H * 50000.0f) + 0.5f));
            order.putShort((short) ((this.f8264I * 50000.0f) + 0.5f));
            order.putShort((short) ((this.f8265J * 50000.0f) + 0.5f));
            order.putShort((short) ((this.f8266K * 50000.0f) + 0.5f));
            order.putShort((short) (this.f8267L + 0.5f));
            order.putShort((short) (this.f8268M + 0.5f));
            order.putShort((short) this.f8257B);
            order.putShort((short) this.f8258C);
            return bArr;
        }

        /* renamed from: j */
        private static Pair<String, List<byte[]>> m20397j(C2461b0 c2461b0) {
            try {
                c2461b0.m18615Q(16);
                long m18595t = c2461b0.m18595t();
                if (m18595t == 1482049860) {
                    return new Pair<>("video/divx", null);
                }
                if (m18595t == 859189832) {
                    return new Pair<>("video/3gpp", null);
                }
                if (m18595t != 826496599) {
                    C2509u.m18303h("MatroskaExtractor", "Unknown FourCC. Setting mimeType to video/x-unknown");
                    return new Pair<>("video/x-unknown", null);
                }
                byte[] m18611d = c2461b0.m18611d();
                for (int m18610e = c2461b0.m18610e() + 20; m18610e < m18611d.length - 4; m18610e++) {
                    if (m18611d[m18610e] == 0 && m18611d[m18610e + 1] == 0 && m18611d[m18610e + 2] == 1 && m18611d[m18610e + 3] == 15) {
                        return new Pair<>("video/wvc1", Collections.singletonList(Arrays.copyOfRange(m18611d, m18610e, m18611d.length)));
                    }
                }
                throw new C1876h1("Failed to find FourCC VC1 initialization data");
            } catch (ArrayIndexOutOfBoundsException unused) {
                throw new C1876h1("Error parsing FourCC private data");
            }
        }

        /* renamed from: k */
        private static boolean m20396k(C2461b0 c2461b0) {
            try {
                int m18593v = c2461b0.m18593v();
                if (m18593v == 1) {
                    return true;
                }
                if (m18593v != 65534) {
                    return false;
                }
                c2461b0.m18616P(24);
                if (c2461b0.m18592w() == C1934e.f8200e.getMostSignificantBits()) {
                    if (c2461b0.m18592w() == C1934e.f8200e.getLeastSignificantBits()) {
                        return true;
                    }
                }
                return false;
            } catch (ArrayIndexOutOfBoundsException unused) {
                throw new C1876h1("Error parsing MS/ACM codec private");
            }
        }

        /* renamed from: l */
        private static List<byte[]> m20395l(byte[] bArr) {
            try {
                if (bArr[0] != 2) {
                    throw new C1876h1("Error parsing vorbis codec private");
                }
                int i = 1;
                int i2 = 0;
                while ((bArr[i] & 255) == 255) {
                    i2 += 255;
                    i++;
                }
                int i3 = i + 1;
                int i4 = i2 + (bArr[i] & 255);
                int i5 = 0;
                while ((bArr[i3] & 255) == 255) {
                    i5 += 255;
                    i3++;
                }
                int i6 = i3 + 1;
                int i7 = i5 + (bArr[i3] & 255);
                if (bArr[i6] != 1) {
                    throw new C1876h1("Error parsing vorbis codec private");
                }
                byte[] bArr2 = new byte[i4];
                System.arraycopy(bArr, i6, bArr2, 0, i4);
                int i8 = i6 + i4;
                if (bArr[i8] != 3) {
                    throw new C1876h1("Error parsing vorbis codec private");
                }
                int i9 = i8 + i7;
                if (bArr[i9] != 5) {
                    throw new C1876h1("Error parsing vorbis codec private");
                }
                byte[] bArr3 = new byte[bArr.length - i9];
                System.arraycopy(bArr, i9, bArr3, 0, bArr.length - i9);
                ArrayList arrayList = new ArrayList(2);
                arrayList.add(bArr2);
                arrayList.add(bArr3);
                return arrayList;
            } catch (ArrayIndexOutOfBoundsException unused) {
                throw new C1876h1("Error parsing vorbis codec private");
            }
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:13:0x0419  */
        /* JADX WARN: Removed duplicated region for block: B:18:0x0431  */
        /* JADX WARN: Removed duplicated region for block: B:21:0x0440  */
        /* JADX WARN: Removed duplicated region for block: B:24:0x055d  */
        /* JADX WARN: Removed duplicated region for block: B:29:0x0452  */
        /* JADX WARN: Removed duplicated region for block: B:88:0x0433  */
        @EnsuresNonNull({"this.output"})
        @RequiresNonNull({"codecId"})
        /* renamed from: h */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void m20399h(AbstractC1986l abstractC1986l, int i) {
            char c;
            String str;
            List<byte[]> singletonList;
            String concat;
            int i2;
            StringBuilder sb;
            String str2;
            int i3;
            String str3;
            List<byte[]> list;
            String str4;
            byte[] bArr;
            String str5;
            C2545v0.C2547b c2547b;
            int i4;
            int i5;
            int i6;
            C4688l m11825a;
            String str6 = this.f8282b;
            str6.hashCode();
            int i7 = 4;
            int i8 = 3;
            int i9 = 0;
            switch (str6.hashCode()) {
                case -2095576542:
                    if (str6.equals("V_MPEG4/ISO/AP")) {
                        c = 0;
                        break;
                    }
                    c = 65535;
                    break;
                case -2095575984:
                    if (str6.equals("V_MPEG4/ISO/SP")) {
                        c = 1;
                        break;
                    }
                    c = 65535;
                    break;
                case -1985379776:
                    if (str6.equals("A_MS/ACM")) {
                        c = 2;
                        break;
                    }
                    c = 65535;
                    break;
                case -1784763192:
                    if (str6.equals("A_TRUEHD")) {
                        c = 3;
                        break;
                    }
                    c = 65535;
                    break;
                case -1730367663:
                    if (str6.equals("A_VORBIS")) {
                        c = 4;
                        break;
                    }
                    c = 65535;
                    break;
                case -1482641358:
                    if (str6.equals("A_MPEG/L2")) {
                        c = 5;
                        break;
                    }
                    c = 65535;
                    break;
                case -1482641357:
                    if (str6.equals("A_MPEG/L3")) {
                        c = 6;
                        break;
                    }
                    c = 65535;
                    break;
                case -1373388978:
                    if (str6.equals("V_MS/VFW/FOURCC")) {
                        c = 7;
                        break;
                    }
                    c = 65535;
                    break;
                case -933872740:
                    if (str6.equals("S_DVBSUB")) {
                        c = '\b';
                        break;
                    }
                    c = 65535;
                    break;
                case -538363189:
                    if (str6.equals("V_MPEG4/ISO/ASP")) {
                        c = '\t';
                        break;
                    }
                    c = 65535;
                    break;
                case -538363109:
                    if (str6.equals("V_MPEG4/ISO/AVC")) {
                        c = '\n';
                        break;
                    }
                    c = 65535;
                    break;
                case -425012669:
                    if (str6.equals("S_VOBSUB")) {
                        c = 11;
                        break;
                    }
                    c = 65535;
                    break;
                case -356037306:
                    if (str6.equals("A_DTS/LOSSLESS")) {
                        c = '\f';
                        break;
                    }
                    c = 65535;
                    break;
                case 62923557:
                    if (str6.equals("A_AAC")) {
                        c = '\r';
                        break;
                    }
                    c = 65535;
                    break;
                case 62923603:
                    if (str6.equals("A_AC3")) {
                        c = 14;
                        break;
                    }
                    c = 65535;
                    break;
                case 62927045:
                    if (str6.equals("A_DTS")) {
                        c = 15;
                        break;
                    }
                    c = 65535;
                    break;
                case 82318131:
                    if (str6.equals("V_AV1")) {
                        c = 16;
                        break;
                    }
                    c = 65535;
                    break;
                case 82338133:
                    if (str6.equals("V_VP8")) {
                        c = 17;
                        break;
                    }
                    c = 65535;
                    break;
                case 82338134:
                    if (str6.equals("V_VP9")) {
                        c = 18;
                        break;
                    }
                    c = 65535;
                    break;
                case 99146302:
                    if (str6.equals("S_HDMV/PGS")) {
                        c = 19;
                        break;
                    }
                    c = 65535;
                    break;
                case 444813526:
                    if (str6.equals("V_THEORA")) {
                        c = 20;
                        break;
                    }
                    c = 65535;
                    break;
                case 542569478:
                    if (str6.equals("A_DTS/EXPRESS")) {
                        c = 21;
                        break;
                    }
                    c = 65535;
                    break;
                case 635596514:
                    if (str6.equals("A_PCM/FLOAT/IEEE")) {
                        c = 22;
                        break;
                    }
                    c = 65535;
                    break;
                case 725948237:
                    if (str6.equals("A_PCM/INT/BIG")) {
                        c = 23;
                        break;
                    }
                    c = 65535;
                    break;
                case 725957860:
                    if (str6.equals("A_PCM/INT/LIT")) {
                        c = 24;
                        break;
                    }
                    c = 65535;
                    break;
                case 738597099:
                    if (str6.equals("S_TEXT/ASS")) {
                        c = 25;
                        break;
                    }
                    c = 65535;
                    break;
                case 855502857:
                    if (str6.equals("V_MPEGH/ISO/HEVC")) {
                        c = 26;
                        break;
                    }
                    c = 65535;
                    break;
                case 1422270023:
                    if (str6.equals("S_TEXT/UTF8")) {
                        c = 27;
                        break;
                    }
                    c = 65535;
                    break;
                case 1809237540:
                    if (str6.equals("V_MPEG2")) {
                        c = 28;
                        break;
                    }
                    c = 65535;
                    break;
                case 1950749482:
                    if (str6.equals("A_EAC3")) {
                        c = 29;
                        break;
                    }
                    c = 65535;
                    break;
                case 1950789798:
                    if (str6.equals("A_FLAC")) {
                        c = 30;
                        break;
                    }
                    c = 65535;
                    break;
                case 1951062397:
                    if (str6.equals("A_OPUS")) {
                        c = 31;
                        break;
                    }
                    c = 65535;
                    break;
                default:
                    c = 65535;
                    break;
            }
            String str7 = "audio/raw";
            switch (c) {
                case 0:
                case 1:
                case '\t':
                    str = "application/pgs";
                    byte[] bArr2 = this.f8291k;
                    singletonList = bArr2 == null ? null : Collections.singletonList(bArr2);
                    str7 = "video/mp4v-es";
                    str3 = null;
                    i7 = -1;
                    i3 = -1;
                    bArr = this.f8269N;
                    if (bArr != null && (m11825a = C4688l.m11825a(new C2461b0(bArr))) != null) {
                        str3 = m11825a.f17878c;
                        str7 = "video/dolby-vision";
                    }
                    str5 = str7;
                    int i10 = (this.f8277V ? 1 : 0) | 0 | (this.f8276U ? 2 : 0);
                    c2547b = new C2545v0.C2547b();
                    if (C2512x.m18279p(str5)) {
                        c2547b.m18042H(this.f8270O).m18012f0(this.f8272Q).m18025Y(i7);
                        i8 = 1;
                    } else if (C2512x.m18276s(str5)) {
                        if (this.f8297q == 0) {
                            int i11 = this.f8295o;
                            i4 = -1;
                            if (i11 == -1) {
                                i11 = this.f8293m;
                            }
                            this.f8295o = i11;
                            int i12 = this.f8296p;
                            if (i12 == -1) {
                                i12 = this.f8294n;
                            }
                            this.f8296p = i12;
                        } else {
                            i4 = -1;
                        }
                        float f = -1.0f;
                        if (this.f8295o != i4 && (i6 = this.f8296p) != i4) {
                            f = (this.f8294n * i5) / (this.f8293m * i6);
                        }
                        C4686k c4686k = this.f8304x ? new C4686k(this.f8305y, this.f8256A, this.f8306z, m20400g()) : null;
                        if (this.f8281a != null && C1934e.f8201f.containsKey(this.f8281a)) {
                            i4 = ((Integer) C1934e.f8201f.get(this.f8281a)).intValue();
                        }
                        if (this.f8298r == 0 && Float.compare(this.f8299s, 0.0f) == 0 && Float.compare(this.f8300t, 0.0f) == 0) {
                            if (Float.compare(this.f8301u, 0.0f) != 0) {
                                if (Float.compare(this.f8300t, 90.0f) == 0) {
                                    i9 = 90;
                                } else if (Float.compare(this.f8300t, -180.0f) == 0 || Float.compare(this.f8300t, 180.0f) == 0) {
                                    i9 = 180;
                                } else if (Float.compare(this.f8300t, -90.0f) == 0) {
                                    i9 = SubsamplingScaleImageView.ORIENTATION_270;
                                }
                            }
                            c2547b.m18004j0(this.f8293m).m18033Q(this.f8294n).m18022a0(f).m18016d0(i9).m18020b0(this.f8302v).m18008h0(this.f8303w).m18040J(c4686k);
                            i8 = 2;
                        }
                        i9 = i4;
                        c2547b.m18004j0(this.f8293m).m18033Q(this.f8294n).m18022a0(f).m18016d0(i9).m18020b0(this.f8302v).m18008h0(this.f8303w).m18040J(c4686k);
                        i8 = 2;
                    } else if (!"application/x-subrip".equals(str5) && !"text/x-ssa".equals(str5) && !"application/vobsub".equals(str5) && !str.equals(str5) && !"application/dvbsubs".equals(str5)) {
                        throw new C1876h1("Unexpected MIME type.");
                    }
                    if (this.f8281a != null && !C1934e.f8201f.containsKey(this.f8281a)) {
                        c2547b.m18029U(this.f8281a);
                    }
                    C2545v0 m18045E = c2547b.m18032R(i).m18014e0(str5).m18027W(i3).m18028V(this.f8278W).m18010g0(i10).m18030T(singletonList).m18041I(str3).m18038L(this.f8292l).m18045E();
                    AbstractC1891b0 mo12816f = abstractC1986l.mo12816f(this.f8283c, i8);
                    this.f8279X = mo12816f;
                    mo12816f.mo12790e(m18045E);
                    return;
                case 2:
                    str = "application/pgs";
                    if (!m20396k(new C2461b0(m20401f(this.f8282b)))) {
                        concat = "audio/x-unknown".length() != 0 ? "Non-PCM MS/ACM is unsupported. Setting mimeType to ".concat("audio/x-unknown") : new String("Non-PCM MS/ACM is unsupported. Setting mimeType to ");
                        C2509u.m18303h("MatroskaExtractor", concat);
                        str7 = "audio/x-unknown";
                        singletonList = null;
                        str3 = null;
                        i7 = -1;
                        i3 = -1;
                        bArr = this.f8269N;
                        if (bArr != null) {
                        }
                        str5 = str7;
                        int i102 = (this.f8277V ? 1 : 0) | 0 | (this.f8276U ? 2 : 0);
                        c2547b = new C2545v0.C2547b();
                        if (C2512x.m18279p(str5)) {
                        }
                        if (this.f8281a != null) {
                        }
                        C2545v0 m18045E2 = c2547b.m18032R(i).m18014e0(str5).m18027W(i3).m18028V(this.f8278W).m18010g0(i102).m18030T(singletonList).m18041I(str3).m18038L(this.f8292l).m18045E();
                        AbstractC1891b0 mo12816f2 = abstractC1986l.mo12816f(this.f8283c, i8);
                        this.f8279X = mo12816f2;
                        mo12816f2.mo12790e(m18045E2);
                        return;
                    }
                    i7 = C2500p0.m18414Y(this.f8271P);
                    if (i7 == 0) {
                        i2 = this.f8271P;
                        sb = new StringBuilder("audio/x-unknown".length() + 60);
                        str2 = "Unsupported PCM bit depth: ";
                        sb.append(str2);
                        sb.append(i2);
                        sb.append(". Setting mimeType to ");
                        sb.append("audio/x-unknown");
                        concat = sb.toString();
                        C2509u.m18303h("MatroskaExtractor", concat);
                        str7 = "audio/x-unknown";
                        singletonList = null;
                        str3 = null;
                        i7 = -1;
                        i3 = -1;
                        bArr = this.f8269N;
                        if (bArr != null) {
                            str3 = m11825a.f17878c;
                            str7 = "video/dolby-vision";
                            break;
                        }
                        str5 = str7;
                        int i1022 = (this.f8277V ? 1 : 0) | 0 | (this.f8276U ? 2 : 0);
                        c2547b = new C2545v0.C2547b();
                        if (C2512x.m18279p(str5)) {
                        }
                        if (this.f8281a != null) {
                            c2547b.m18029U(this.f8281a);
                            break;
                        }
                        C2545v0 m18045E22 = c2547b.m18032R(i).m18014e0(str5).m18027W(i3).m18028V(this.f8278W).m18010g0(i1022).m18030T(singletonList).m18041I(str3).m18038L(this.f8292l).m18045E();
                        AbstractC1891b0 mo12816f22 = abstractC1986l.mo12816f(this.f8283c, i8);
                        this.f8279X = mo12816f22;
                        mo12816f22.mo12790e(m18045E22);
                        return;
                    }
                    singletonList = null;
                    str3 = null;
                    i3 = -1;
                    bArr = this.f8269N;
                    if (bArr != null) {
                    }
                    str5 = str7;
                    int i10222 = (this.f8277V ? 1 : 0) | 0 | (this.f8276U ? 2 : 0);
                    c2547b = new C2545v0.C2547b();
                    if (C2512x.m18279p(str5)) {
                    }
                    if (this.f8281a != null) {
                    }
                    C2545v0 m18045E222 = c2547b.m18032R(i).m18014e0(str5).m18027W(i3).m18028V(this.f8278W).m18010g0(i10222).m18030T(singletonList).m18041I(str3).m18038L(this.f8292l).m18045E();
                    AbstractC1891b0 mo12816f222 = abstractC1986l.mo12816f(this.f8283c, i8);
                    this.f8279X = mo12816f222;
                    mo12816f222.mo12790e(m18045E222);
                    return;
                case 3:
                    str = "application/pgs";
                    this.f8275T = new C1938d();
                    str7 = "audio/true-hd";
                    singletonList = null;
                    str3 = null;
                    i7 = -1;
                    i3 = -1;
                    bArr = this.f8269N;
                    if (bArr != null) {
                    }
                    str5 = str7;
                    int i102222 = (this.f8277V ? 1 : 0) | 0 | (this.f8276U ? 2 : 0);
                    c2547b = new C2545v0.C2547b();
                    if (C2512x.m18279p(str5)) {
                    }
                    if (this.f8281a != null) {
                    }
                    C2545v0 m18045E2222 = c2547b.m18032R(i).m18014e0(str5).m18027W(i3).m18028V(this.f8278W).m18010g0(i102222).m18030T(singletonList).m18041I(str3).m18038L(this.f8292l).m18045E();
                    AbstractC1891b0 mo12816f2222 = abstractC1986l.mo12816f(this.f8283c, i8);
                    this.f8279X = mo12816f2222;
                    mo12816f2222.mo12790e(m18045E2222);
                    return;
                case 4:
                    str = "application/pgs";
                    i3 = 8192;
                    singletonList = m20395l(m20401f(this.f8282b));
                    str7 = "audio/vorbis";
                    str3 = null;
                    i7 = -1;
                    bArr = this.f8269N;
                    if (bArr != null) {
                    }
                    str5 = str7;
                    int i1022222 = (this.f8277V ? 1 : 0) | 0 | (this.f8276U ? 2 : 0);
                    c2547b = new C2545v0.C2547b();
                    if (C2512x.m18279p(str5)) {
                    }
                    if (this.f8281a != null) {
                    }
                    C2545v0 m18045E22222 = c2547b.m18032R(i).m18014e0(str5).m18027W(i3).m18028V(this.f8278W).m18010g0(i1022222).m18030T(singletonList).m18041I(str3).m18038L(this.f8292l).m18045E();
                    AbstractC1891b0 mo12816f22222 = abstractC1986l.mo12816f(this.f8283c, i8);
                    this.f8279X = mo12816f22222;
                    mo12816f22222.mo12790e(m18045E22222);
                    return;
                case 5:
                    str = "application/pgs";
                    str7 = "audio/mpeg-L2";
                    singletonList = null;
                    str3 = null;
                    i7 = -1;
                    i3 = 4096;
                    bArr = this.f8269N;
                    if (bArr != null) {
                    }
                    str5 = str7;
                    int i10222222 = (this.f8277V ? 1 : 0) | 0 | (this.f8276U ? 2 : 0);
                    c2547b = new C2545v0.C2547b();
                    if (C2512x.m18279p(str5)) {
                    }
                    if (this.f8281a != null) {
                    }
                    C2545v0 m18045E222222 = c2547b.m18032R(i).m18014e0(str5).m18027W(i3).m18028V(this.f8278W).m18010g0(i10222222).m18030T(singletonList).m18041I(str3).m18038L(this.f8292l).m18045E();
                    AbstractC1891b0 mo12816f222222 = abstractC1986l.mo12816f(this.f8283c, i8);
                    this.f8279X = mo12816f222222;
                    mo12816f222222.mo12790e(m18045E222222);
                    return;
                case 6:
                    str = "application/pgs";
                    str7 = "audio/mpeg";
                    singletonList = null;
                    str3 = null;
                    i7 = -1;
                    i3 = 4096;
                    bArr = this.f8269N;
                    if (bArr != null) {
                    }
                    str5 = str7;
                    int i102222222 = (this.f8277V ? 1 : 0) | 0 | (this.f8276U ? 2 : 0);
                    c2547b = new C2545v0.C2547b();
                    if (C2512x.m18279p(str5)) {
                    }
                    if (this.f8281a != null) {
                    }
                    C2545v0 m18045E2222222 = c2547b.m18032R(i).m18014e0(str5).m18027W(i3).m18028V(this.f8278W).m18010g0(i102222222).m18030T(singletonList).m18041I(str3).m18038L(this.f8292l).m18045E();
                    AbstractC1891b0 mo12816f2222222 = abstractC1986l.mo12816f(this.f8283c, i8);
                    this.f8279X = mo12816f2222222;
                    mo12816f2222222.mo12790e(m18045E2222222);
                    return;
                case 7:
                    str = "application/pgs";
                    Pair<String, List<byte[]>> m20397j = m20397j(new C2461b0(m20401f(this.f8282b)));
                    str7 = (String) m20397j.first;
                    singletonList = (List) m20397j.second;
                    str3 = null;
                    i7 = -1;
                    i3 = -1;
                    bArr = this.f8269N;
                    if (bArr != null) {
                    }
                    str5 = str7;
                    int i1022222222 = (this.f8277V ? 1 : 0) | 0 | (this.f8276U ? 2 : 0);
                    c2547b = new C2545v0.C2547b();
                    if (C2512x.m18279p(str5)) {
                    }
                    if (this.f8281a != null) {
                    }
                    C2545v0 m18045E22222222 = c2547b.m18032R(i).m18014e0(str5).m18027W(i3).m18028V(this.f8278W).m18010g0(i1022222222).m18030T(singletonList).m18041I(str3).m18038L(this.f8292l).m18045E();
                    AbstractC1891b0 mo12816f22222222 = abstractC1986l.mo12816f(this.f8283c, i8);
                    this.f8279X = mo12816f22222222;
                    mo12816f22222222.mo12790e(m18045E22222222);
                    return;
                case '\b':
                    str = "application/pgs";
                    byte[] bArr3 = new byte[4];
                    System.arraycopy(m20401f(this.f8282b), 0, bArr3, 0, 4);
                    singletonList = AbstractC2758q.m17205q(bArr3);
                    str7 = "application/dvbsubs";
                    str3 = null;
                    i7 = -1;
                    i3 = -1;
                    bArr = this.f8269N;
                    if (bArr != null) {
                    }
                    str5 = str7;
                    int i10222222222 = (this.f8277V ? 1 : 0) | 0 | (this.f8276U ? 2 : 0);
                    c2547b = new C2545v0.C2547b();
                    if (C2512x.m18279p(str5)) {
                    }
                    if (this.f8281a != null) {
                    }
                    C2545v0 m18045E222222222 = c2547b.m18032R(i).m18014e0(str5).m18027W(i3).m18028V(this.f8278W).m18010g0(i10222222222).m18030T(singletonList).m18041I(str3).m18038L(this.f8292l).m18045E();
                    AbstractC1891b0 mo12816f222222222 = abstractC1986l.mo12816f(this.f8283c, i8);
                    this.f8279X = mo12816f222222222;
                    mo12816f222222222.mo12790e(m18045E222222222);
                    return;
                case '\n':
                    str = "application/pgs";
                    C4685j m11828b = C4685j.m11828b(new C2461b0(m20401f(this.f8282b)));
                    list = m11828b.f17865a;
                    this.f8280Y = m11828b.f17866b;
                    str4 = m11828b.f17870f;
                    str7 = "video/avc";
                    i7 = -1;
                    i3 = -1;
                    List<byte[]> list2 = list;
                    str3 = str4;
                    singletonList = list2;
                    bArr = this.f8269N;
                    if (bArr != null) {
                    }
                    str5 = str7;
                    int i102222222222 = (this.f8277V ? 1 : 0) | 0 | (this.f8276U ? 2 : 0);
                    c2547b = new C2545v0.C2547b();
                    if (C2512x.m18279p(str5)) {
                    }
                    if (this.f8281a != null) {
                    }
                    C2545v0 m18045E2222222222 = c2547b.m18032R(i).m18014e0(str5).m18027W(i3).m18028V(this.f8278W).m18010g0(i102222222222).m18030T(singletonList).m18041I(str3).m18038L(this.f8292l).m18045E();
                    AbstractC1891b0 mo12816f2222222222 = abstractC1986l.mo12816f(this.f8283c, i8);
                    this.f8279X = mo12816f2222222222;
                    mo12816f2222222222.mo12790e(m18045E2222222222);
                    return;
                case 11:
                    str = "application/pgs";
                    singletonList = AbstractC2758q.m17205q(m20401f(this.f8282b));
                    str7 = "application/vobsub";
                    str3 = null;
                    i7 = -1;
                    i3 = -1;
                    bArr = this.f8269N;
                    if (bArr != null) {
                    }
                    str5 = str7;
                    int i1022222222222 = (this.f8277V ? 1 : 0) | 0 | (this.f8276U ? 2 : 0);
                    c2547b = new C2545v0.C2547b();
                    if (C2512x.m18279p(str5)) {
                    }
                    if (this.f8281a != null) {
                    }
                    C2545v0 m18045E22222222222 = c2547b.m18032R(i).m18014e0(str5).m18027W(i3).m18028V(this.f8278W).m18010g0(i1022222222222).m18030T(singletonList).m18041I(str3).m18038L(this.f8292l).m18045E();
                    AbstractC1891b0 mo12816f22222222222 = abstractC1986l.mo12816f(this.f8283c, i8);
                    this.f8279X = mo12816f22222222222;
                    mo12816f22222222222.mo12790e(m18045E22222222222);
                    return;
                case '\f':
                    str = "application/pgs";
                    str7 = "audio/vnd.dts.hd";
                    singletonList = null;
                    str3 = null;
                    i7 = -1;
                    i3 = -1;
                    bArr = this.f8269N;
                    if (bArr != null) {
                    }
                    str5 = str7;
                    int i10222222222222 = (this.f8277V ? 1 : 0) | 0 | (this.f8276U ? 2 : 0);
                    c2547b = new C2545v0.C2547b();
                    if (C2512x.m18279p(str5)) {
                    }
                    if (this.f8281a != null) {
                    }
                    C2545v0 m18045E222222222222 = c2547b.m18032R(i).m18014e0(str5).m18027W(i3).m18028V(this.f8278W).m18010g0(i10222222222222).m18030T(singletonList).m18041I(str3).m18038L(this.f8292l).m18045E();
                    AbstractC1891b0 mo12816f222222222222 = abstractC1986l.mo12816f(this.f8283c, i8);
                    this.f8279X = mo12816f222222222222;
                    mo12816f222222222222.mo12790e(m18045E222222222222);
                    return;
                case '\r':
                    str = "application/pgs";
                    singletonList = Collections.singletonList(m20401f(this.f8282b));
                    C1728k.C1730b m21113g = C1728k.m21113g(this.f8291k);
                    this.f8272Q = m21113g.f7516a;
                    this.f8270O = m21113g.f7517b;
                    str3 = m21113g.f7518c;
                    str7 = "audio/mp4a-latm";
                    i7 = -1;
                    i3 = -1;
                    bArr = this.f8269N;
                    if (bArr != null) {
                    }
                    str5 = str7;
                    int i102222222222222 = (this.f8277V ? 1 : 0) | 0 | (this.f8276U ? 2 : 0);
                    c2547b = new C2545v0.C2547b();
                    if (C2512x.m18279p(str5)) {
                    }
                    if (this.f8281a != null) {
                    }
                    C2545v0 m18045E2222222222222 = c2547b.m18032R(i).m18014e0(str5).m18027W(i3).m18028V(this.f8278W).m18010g0(i102222222222222).m18030T(singletonList).m18041I(str3).m18038L(this.f8292l).m18045E();
                    AbstractC1891b0 mo12816f2222222222222 = abstractC1986l.mo12816f(this.f8283c, i8);
                    this.f8279X = mo12816f2222222222222;
                    mo12816f2222222222222.mo12790e(m18045E2222222222222);
                    return;
                case 14:
                    str = "application/pgs";
                    str7 = "audio/ac3";
                    singletonList = null;
                    str3 = null;
                    i7 = -1;
                    i3 = -1;
                    bArr = this.f8269N;
                    if (bArr != null) {
                    }
                    str5 = str7;
                    int i1022222222222222 = (this.f8277V ? 1 : 0) | 0 | (this.f8276U ? 2 : 0);
                    c2547b = new C2545v0.C2547b();
                    if (C2512x.m18279p(str5)) {
                    }
                    if (this.f8281a != null) {
                    }
                    C2545v0 m18045E22222222222222 = c2547b.m18032R(i).m18014e0(str5).m18027W(i3).m18028V(this.f8278W).m18010g0(i1022222222222222).m18030T(singletonList).m18041I(str3).m18038L(this.f8292l).m18045E();
                    AbstractC1891b0 mo12816f22222222222222 = abstractC1986l.mo12816f(this.f8283c, i8);
                    this.f8279X = mo12816f22222222222222;
                    mo12816f22222222222222.mo12790e(m18045E22222222222222);
                    return;
                case 15:
                case 21:
                    str = "application/pgs";
                    str7 = "audio/vnd.dts";
                    singletonList = null;
                    str3 = null;
                    i7 = -1;
                    i3 = -1;
                    bArr = this.f8269N;
                    if (bArr != null) {
                    }
                    str5 = str7;
                    int i10222222222222222 = (this.f8277V ? 1 : 0) | 0 | (this.f8276U ? 2 : 0);
                    c2547b = new C2545v0.C2547b();
                    if (C2512x.m18279p(str5)) {
                    }
                    if (this.f8281a != null) {
                    }
                    C2545v0 m18045E222222222222222 = c2547b.m18032R(i).m18014e0(str5).m18027W(i3).m18028V(this.f8278W).m18010g0(i10222222222222222).m18030T(singletonList).m18041I(str3).m18038L(this.f8292l).m18045E();
                    AbstractC1891b0 mo12816f222222222222222 = abstractC1986l.mo12816f(this.f8283c, i8);
                    this.f8279X = mo12816f222222222222222;
                    mo12816f222222222222222.mo12790e(m18045E222222222222222);
                    return;
                case 16:
                    str = "application/pgs";
                    str7 = "video/av01";
                    singletonList = null;
                    str3 = null;
                    i7 = -1;
                    i3 = -1;
                    bArr = this.f8269N;
                    if (bArr != null) {
                    }
                    str5 = str7;
                    int i102222222222222222 = (this.f8277V ? 1 : 0) | 0 | (this.f8276U ? 2 : 0);
                    c2547b = new C2545v0.C2547b();
                    if (C2512x.m18279p(str5)) {
                    }
                    if (this.f8281a != null) {
                    }
                    C2545v0 m18045E2222222222222222 = c2547b.m18032R(i).m18014e0(str5).m18027W(i3).m18028V(this.f8278W).m18010g0(i102222222222222222).m18030T(singletonList).m18041I(str3).m18038L(this.f8292l).m18045E();
                    AbstractC1891b0 mo12816f2222222222222222 = abstractC1986l.mo12816f(this.f8283c, i8);
                    this.f8279X = mo12816f2222222222222222;
                    mo12816f2222222222222222.mo12790e(m18045E2222222222222222);
                    return;
                case 17:
                    str = "application/pgs";
                    str7 = "video/x-vnd.on2.vp8";
                    singletonList = null;
                    str3 = null;
                    i7 = -1;
                    i3 = -1;
                    bArr = this.f8269N;
                    if (bArr != null) {
                    }
                    str5 = str7;
                    int i1022222222222222222 = (this.f8277V ? 1 : 0) | 0 | (this.f8276U ? 2 : 0);
                    c2547b = new C2545v0.C2547b();
                    if (C2512x.m18279p(str5)) {
                    }
                    if (this.f8281a != null) {
                    }
                    C2545v0 m18045E22222222222222222 = c2547b.m18032R(i).m18014e0(str5).m18027W(i3).m18028V(this.f8278W).m18010g0(i1022222222222222222).m18030T(singletonList).m18041I(str3).m18038L(this.f8292l).m18045E();
                    AbstractC1891b0 mo12816f22222222222222222 = abstractC1986l.mo12816f(this.f8283c, i8);
                    this.f8279X = mo12816f22222222222222222;
                    mo12816f22222222222222222.mo12790e(m18045E22222222222222222);
                    return;
                case 18:
                    str = "application/pgs";
                    str7 = "video/x-vnd.on2.vp9";
                    singletonList = null;
                    str3 = null;
                    i7 = -1;
                    i3 = -1;
                    bArr = this.f8269N;
                    if (bArr != null) {
                    }
                    str5 = str7;
                    int i10222222222222222222 = (this.f8277V ? 1 : 0) | 0 | (this.f8276U ? 2 : 0);
                    c2547b = new C2545v0.C2547b();
                    if (C2512x.m18279p(str5)) {
                    }
                    if (this.f8281a != null) {
                    }
                    C2545v0 m18045E222222222222222222 = c2547b.m18032R(i).m18014e0(str5).m18027W(i3).m18028V(this.f8278W).m18010g0(i10222222222222222222).m18030T(singletonList).m18041I(str3).m18038L(this.f8292l).m18045E();
                    AbstractC1891b0 mo12816f222222222222222222 = abstractC1986l.mo12816f(this.f8283c, i8);
                    this.f8279X = mo12816f222222222222222222;
                    mo12816f222222222222222222.mo12790e(m18045E222222222222222222);
                    return;
                case 19:
                    str = "application/pgs";
                    singletonList = null;
                    str3 = null;
                    str7 = str;
                    i7 = -1;
                    i3 = -1;
                    bArr = this.f8269N;
                    if (bArr != null) {
                    }
                    str5 = str7;
                    int i102222222222222222222 = (this.f8277V ? 1 : 0) | 0 | (this.f8276U ? 2 : 0);
                    c2547b = new C2545v0.C2547b();
                    if (C2512x.m18279p(str5)) {
                    }
                    if (this.f8281a != null) {
                    }
                    C2545v0 m18045E2222222222222222222 = c2547b.m18032R(i).m18014e0(str5).m18027W(i3).m18028V(this.f8278W).m18010g0(i102222222222222222222).m18030T(singletonList).m18041I(str3).m18038L(this.f8292l).m18045E();
                    AbstractC1891b0 mo12816f2222222222222222222 = abstractC1986l.mo12816f(this.f8283c, i8);
                    this.f8279X = mo12816f2222222222222222222;
                    mo12816f2222222222222222222.mo12790e(m18045E2222222222222222222);
                    return;
                case 20:
                    str = "application/pgs";
                    str7 = "video/x-unknown";
                    singletonList = null;
                    str3 = null;
                    i7 = -1;
                    i3 = -1;
                    bArr = this.f8269N;
                    if (bArr != null) {
                    }
                    str5 = str7;
                    int i1022222222222222222222 = (this.f8277V ? 1 : 0) | 0 | (this.f8276U ? 2 : 0);
                    c2547b = new C2545v0.C2547b();
                    if (C2512x.m18279p(str5)) {
                    }
                    if (this.f8281a != null) {
                    }
                    C2545v0 m18045E22222222222222222222 = c2547b.m18032R(i).m18014e0(str5).m18027W(i3).m18028V(this.f8278W).m18010g0(i1022222222222222222222).m18030T(singletonList).m18041I(str3).m18038L(this.f8292l).m18045E();
                    AbstractC1891b0 mo12816f22222222222222222222 = abstractC1986l.mo12816f(this.f8283c, i8);
                    this.f8279X = mo12816f22222222222222222222;
                    mo12816f22222222222222222222.mo12790e(m18045E22222222222222222222);
                    return;
                case 22:
                    str = "application/pgs";
                    i2 = this.f8271P;
                    if (i2 != 32) {
                        sb = new StringBuilder("audio/x-unknown".length() + 75);
                        str2 = "Unsupported floating point PCM bit depth: ";
                        sb.append(str2);
                        sb.append(i2);
                        sb.append(". Setting mimeType to ");
                        sb.append("audio/x-unknown");
                        concat = sb.toString();
                        C2509u.m18303h("MatroskaExtractor", concat);
                        str7 = "audio/x-unknown";
                        singletonList = null;
                        str3 = null;
                        i7 = -1;
                        i3 = -1;
                        bArr = this.f8269N;
                        if (bArr != null) {
                        }
                        str5 = str7;
                        int i10222222222222222222222 = (this.f8277V ? 1 : 0) | 0 | (this.f8276U ? 2 : 0);
                        c2547b = new C2545v0.C2547b();
                        if (C2512x.m18279p(str5)) {
                        }
                        if (this.f8281a != null) {
                        }
                        C2545v0 m18045E222222222222222222222 = c2547b.m18032R(i).m18014e0(str5).m18027W(i3).m18028V(this.f8278W).m18010g0(i10222222222222222222222).m18030T(singletonList).m18041I(str3).m18038L(this.f8292l).m18045E();
                        AbstractC1891b0 mo12816f222222222222222222222 = abstractC1986l.mo12816f(this.f8283c, i8);
                        this.f8279X = mo12816f222222222222222222222;
                        mo12816f222222222222222222222.mo12790e(m18045E222222222222222222222);
                        return;
                    }
                    singletonList = null;
                    str3 = null;
                    i3 = -1;
                    bArr = this.f8269N;
                    if (bArr != null) {
                    }
                    str5 = str7;
                    int i102222222222222222222222 = (this.f8277V ? 1 : 0) | 0 | (this.f8276U ? 2 : 0);
                    c2547b = new C2545v0.C2547b();
                    if (C2512x.m18279p(str5)) {
                    }
                    if (this.f8281a != null) {
                    }
                    C2545v0 m18045E2222222222222222222222 = c2547b.m18032R(i).m18014e0(str5).m18027W(i3).m18028V(this.f8278W).m18010g0(i102222222222222222222222).m18030T(singletonList).m18041I(str3).m18038L(this.f8292l).m18045E();
                    AbstractC1891b0 mo12816f2222222222222222222222 = abstractC1986l.mo12816f(this.f8283c, i8);
                    this.f8279X = mo12816f2222222222222222222222;
                    mo12816f2222222222222222222222.mo12790e(m18045E2222222222222222222222);
                    return;
                case 23:
                    str = "application/pgs";
                    i2 = this.f8271P;
                    if (i2 == 8) {
                        singletonList = null;
                        str3 = null;
                        i7 = 3;
                        i3 = -1;
                        bArr = this.f8269N;
                        if (bArr != null) {
                        }
                        str5 = str7;
                        int i1022222222222222222222222 = (this.f8277V ? 1 : 0) | 0 | (this.f8276U ? 2 : 0);
                        c2547b = new C2545v0.C2547b();
                        if (C2512x.m18279p(str5)) {
                        }
                        if (this.f8281a != null) {
                        }
                        C2545v0 m18045E22222222222222222222222 = c2547b.m18032R(i).m18014e0(str5).m18027W(i3).m18028V(this.f8278W).m18010g0(i1022222222222222222222222).m18030T(singletonList).m18041I(str3).m18038L(this.f8292l).m18045E();
                        AbstractC1891b0 mo12816f22222222222222222222222 = abstractC1986l.mo12816f(this.f8283c, i8);
                        this.f8279X = mo12816f22222222222222222222222;
                        mo12816f22222222222222222222222.mo12790e(m18045E22222222222222222222222);
                        return;
                    } else if (i2 == 16) {
                        i7 = 268435456;
                        singletonList = null;
                        str3 = null;
                        i3 = -1;
                        bArr = this.f8269N;
                        if (bArr != null) {
                        }
                        str5 = str7;
                        int i10222222222222222222222222 = (this.f8277V ? 1 : 0) | 0 | (this.f8276U ? 2 : 0);
                        c2547b = new C2545v0.C2547b();
                        if (C2512x.m18279p(str5)) {
                        }
                        if (this.f8281a != null) {
                        }
                        C2545v0 m18045E222222222222222222222222 = c2547b.m18032R(i).m18014e0(str5).m18027W(i3).m18028V(this.f8278W).m18010g0(i10222222222222222222222222).m18030T(singletonList).m18041I(str3).m18038L(this.f8292l).m18045E();
                        AbstractC1891b0 mo12816f222222222222222222222222 = abstractC1986l.mo12816f(this.f8283c, i8);
                        this.f8279X = mo12816f222222222222222222222222;
                        mo12816f222222222222222222222222.mo12790e(m18045E222222222222222222222222);
                        return;
                    } else {
                        sb = new StringBuilder("audio/x-unknown".length() + 71);
                        str2 = "Unsupported big endian PCM bit depth: ";
                        sb.append(str2);
                        sb.append(i2);
                        sb.append(". Setting mimeType to ");
                        sb.append("audio/x-unknown");
                        concat = sb.toString();
                        C2509u.m18303h("MatroskaExtractor", concat);
                        str7 = "audio/x-unknown";
                        singletonList = null;
                        str3 = null;
                        i7 = -1;
                        i3 = -1;
                        bArr = this.f8269N;
                        if (bArr != null) {
                        }
                        str5 = str7;
                        int i102222222222222222222222222 = (this.f8277V ? 1 : 0) | 0 | (this.f8276U ? 2 : 0);
                        c2547b = new C2545v0.C2547b();
                        if (C2512x.m18279p(str5)) {
                        }
                        if (this.f8281a != null) {
                        }
                        C2545v0 m18045E2222222222222222222222222 = c2547b.m18032R(i).m18014e0(str5).m18027W(i3).m18028V(this.f8278W).m18010g0(i102222222222222222222222222).m18030T(singletonList).m18041I(str3).m18038L(this.f8292l).m18045E();
                        AbstractC1891b0 mo12816f2222222222222222222222222 = abstractC1986l.mo12816f(this.f8283c, i8);
                        this.f8279X = mo12816f2222222222222222222222222;
                        mo12816f2222222222222222222222222.mo12790e(m18045E2222222222222222222222222);
                        return;
                    }
                case 24:
                    str = "application/pgs";
                    i7 = C2500p0.m18414Y(this.f8271P);
                    if (i7 == 0) {
                        i2 = this.f8271P;
                        sb = new StringBuilder("audio/x-unknown".length() + 74);
                        str2 = "Unsupported little endian PCM bit depth: ";
                        sb.append(str2);
                        sb.append(i2);
                        sb.append(". Setting mimeType to ");
                        sb.append("audio/x-unknown");
                        concat = sb.toString();
                        C2509u.m18303h("MatroskaExtractor", concat);
                        str7 = "audio/x-unknown";
                        singletonList = null;
                        str3 = null;
                        i7 = -1;
                        i3 = -1;
                        bArr = this.f8269N;
                        if (bArr != null) {
                        }
                        str5 = str7;
                        int i1022222222222222222222222222 = (this.f8277V ? 1 : 0) | 0 | (this.f8276U ? 2 : 0);
                        c2547b = new C2545v0.C2547b();
                        if (C2512x.m18279p(str5)) {
                        }
                        if (this.f8281a != null) {
                        }
                        C2545v0 m18045E22222222222222222222222222 = c2547b.m18032R(i).m18014e0(str5).m18027W(i3).m18028V(this.f8278W).m18010g0(i1022222222222222222222222222).m18030T(singletonList).m18041I(str3).m18038L(this.f8292l).m18045E();
                        AbstractC1891b0 mo12816f22222222222222222222222222 = abstractC1986l.mo12816f(this.f8283c, i8);
                        this.f8279X = mo12816f22222222222222222222222222;
                        mo12816f22222222222222222222222222.mo12790e(m18045E22222222222222222222222222);
                        return;
                    }
                    singletonList = null;
                    str3 = null;
                    i3 = -1;
                    bArr = this.f8269N;
                    if (bArr != null) {
                    }
                    str5 = str7;
                    int i10222222222222222222222222222 = (this.f8277V ? 1 : 0) | 0 | (this.f8276U ? 2 : 0);
                    c2547b = new C2545v0.C2547b();
                    if (C2512x.m18279p(str5)) {
                    }
                    if (this.f8281a != null) {
                    }
                    C2545v0 m18045E222222222222222222222222222 = c2547b.m18032R(i).m18014e0(str5).m18027W(i3).m18028V(this.f8278W).m18010g0(i10222222222222222222222222222).m18030T(singletonList).m18041I(str3).m18038L(this.f8292l).m18045E();
                    AbstractC1891b0 mo12816f222222222222222222222222222 = abstractC1986l.mo12816f(this.f8283c, i8);
                    this.f8279X = mo12816f222222222222222222222222222;
                    mo12816f222222222222222222222222222.mo12790e(m18045E222222222222222222222222222);
                    return;
                case 25:
                    str = "application/pgs";
                    singletonList = AbstractC2758q.m17204r(C1934e.f8198c, m20401f(this.f8282b));
                    str7 = "text/x-ssa";
                    str3 = null;
                    i7 = -1;
                    i3 = -1;
                    bArr = this.f8269N;
                    if (bArr != null) {
                    }
                    str5 = str7;
                    int i102222222222222222222222222222 = (this.f8277V ? 1 : 0) | 0 | (this.f8276U ? 2 : 0);
                    c2547b = new C2545v0.C2547b();
                    if (C2512x.m18279p(str5)) {
                    }
                    if (this.f8281a != null) {
                    }
                    C2545v0 m18045E2222222222222222222222222222 = c2547b.m18032R(i).m18014e0(str5).m18027W(i3).m18028V(this.f8278W).m18010g0(i102222222222222222222222222222).m18030T(singletonList).m18041I(str3).m18038L(this.f8292l).m18045E();
                    AbstractC1891b0 mo12816f2222222222222222222222222222 = abstractC1986l.mo12816f(this.f8283c, i8);
                    this.f8279X = mo12816f2222222222222222222222222222;
                    mo12816f2222222222222222222222222222.mo12790e(m18045E2222222222222222222222222222);
                    return;
                case 26:
                    str = "application/pgs";
                    C4694o m11803a = C4694o.m11803a(new C2461b0(m20401f(this.f8282b)));
                    list = m11803a.f17903a;
                    this.f8280Y = m11803a.f17904b;
                    str4 = m11803a.f17905c;
                    str7 = "video/hevc";
                    i7 = -1;
                    i3 = -1;
                    List<byte[]> list22 = list;
                    str3 = str4;
                    singletonList = list22;
                    bArr = this.f8269N;
                    if (bArr != null) {
                    }
                    str5 = str7;
                    int i1022222222222222222222222222222 = (this.f8277V ? 1 : 0) | 0 | (this.f8276U ? 2 : 0);
                    c2547b = new C2545v0.C2547b();
                    if (C2512x.m18279p(str5)) {
                    }
                    if (this.f8281a != null) {
                    }
                    C2545v0 m18045E22222222222222222222222222222 = c2547b.m18032R(i).m18014e0(str5).m18027W(i3).m18028V(this.f8278W).m18010g0(i1022222222222222222222222222222).m18030T(singletonList).m18041I(str3).m18038L(this.f8292l).m18045E();
                    AbstractC1891b0 mo12816f22222222222222222222222222222 = abstractC1986l.mo12816f(this.f8283c, i8);
                    this.f8279X = mo12816f22222222222222222222222222222;
                    mo12816f22222222222222222222222222222.mo12790e(m18045E22222222222222222222222222222);
                    return;
                case 27:
                    str = "application/pgs";
                    str7 = "application/x-subrip";
                    singletonList = null;
                    str3 = null;
                    i7 = -1;
                    i3 = -1;
                    bArr = this.f8269N;
                    if (bArr != null) {
                    }
                    str5 = str7;
                    int i10222222222222222222222222222222 = (this.f8277V ? 1 : 0) | 0 | (this.f8276U ? 2 : 0);
                    c2547b = new C2545v0.C2547b();
                    if (C2512x.m18279p(str5)) {
                    }
                    if (this.f8281a != null) {
                    }
                    C2545v0 m18045E222222222222222222222222222222 = c2547b.m18032R(i).m18014e0(str5).m18027W(i3).m18028V(this.f8278W).m18010g0(i10222222222222222222222222222222).m18030T(singletonList).m18041I(str3).m18038L(this.f8292l).m18045E();
                    AbstractC1891b0 mo12816f222222222222222222222222222222 = abstractC1986l.mo12816f(this.f8283c, i8);
                    this.f8279X = mo12816f222222222222222222222222222222;
                    mo12816f222222222222222222222222222222.mo12790e(m18045E222222222222222222222222222222);
                    return;
                case 28:
                    str = "application/pgs";
                    str7 = "video/mpeg2";
                    singletonList = null;
                    str3 = null;
                    i7 = -1;
                    i3 = -1;
                    bArr = this.f8269N;
                    if (bArr != null) {
                    }
                    str5 = str7;
                    int i102222222222222222222222222222222 = (this.f8277V ? 1 : 0) | 0 | (this.f8276U ? 2 : 0);
                    c2547b = new C2545v0.C2547b();
                    if (C2512x.m18279p(str5)) {
                    }
                    if (this.f8281a != null) {
                    }
                    C2545v0 m18045E2222222222222222222222222222222 = c2547b.m18032R(i).m18014e0(str5).m18027W(i3).m18028V(this.f8278W).m18010g0(i102222222222222222222222222222222).m18030T(singletonList).m18041I(str3).m18038L(this.f8292l).m18045E();
                    AbstractC1891b0 mo12816f2222222222222222222222222222222 = abstractC1986l.mo12816f(this.f8283c, i8);
                    this.f8279X = mo12816f2222222222222222222222222222222;
                    mo12816f2222222222222222222222222222222.mo12790e(m18045E2222222222222222222222222222222);
                    return;
                case 29:
                    str = "application/pgs";
                    str7 = "audio/eac3";
                    singletonList = null;
                    str3 = null;
                    i7 = -1;
                    i3 = -1;
                    bArr = this.f8269N;
                    if (bArr != null) {
                    }
                    str5 = str7;
                    int i1022222222222222222222222222222222 = (this.f8277V ? 1 : 0) | 0 | (this.f8276U ? 2 : 0);
                    c2547b = new C2545v0.C2547b();
                    if (C2512x.m18279p(str5)) {
                    }
                    if (this.f8281a != null) {
                    }
                    C2545v0 m18045E22222222222222222222222222222222 = c2547b.m18032R(i).m18014e0(str5).m18027W(i3).m18028V(this.f8278W).m18010g0(i1022222222222222222222222222222222).m18030T(singletonList).m18041I(str3).m18038L(this.f8292l).m18045E();
                    AbstractC1891b0 mo12816f22222222222222222222222222222222 = abstractC1986l.mo12816f(this.f8283c, i8);
                    this.f8279X = mo12816f22222222222222222222222222222222;
                    mo12816f22222222222222222222222222222222.mo12790e(m18045E22222222222222222222222222222222);
                    return;
                case 30:
                    str = "application/pgs";
                    singletonList = Collections.singletonList(m20401f(this.f8282b));
                    str7 = "audio/flac";
                    str3 = null;
                    i7 = -1;
                    i3 = -1;
                    bArr = this.f8269N;
                    if (bArr != null) {
                    }
                    str5 = str7;
                    int i10222222222222222222222222222222222 = (this.f8277V ? 1 : 0) | 0 | (this.f8276U ? 2 : 0);
                    c2547b = new C2545v0.C2547b();
                    if (C2512x.m18279p(str5)) {
                    }
                    if (this.f8281a != null) {
                    }
                    C2545v0 m18045E222222222222222222222222222222222 = c2547b.m18032R(i).m18014e0(str5).m18027W(i3).m18028V(this.f8278W).m18010g0(i10222222222222222222222222222222222).m18030T(singletonList).m18041I(str3).m18038L(this.f8292l).m18045E();
                    AbstractC1891b0 mo12816f222222222222222222222222222222222 = abstractC1986l.mo12816f(this.f8283c, i8);
                    this.f8279X = mo12816f222222222222222222222222222222222;
                    mo12816f222222222222222222222222222222222.mo12790e(m18045E222222222222222222222222222222222);
                    return;
                case 31:
                    i3 = 5760;
                    singletonList = new ArrayList<>(3);
                    singletonList.add(m20401f(this.f8282b));
                    ByteBuffer allocate = ByteBuffer.allocate(8);
                    ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
                    str = "application/pgs";
                    singletonList.add(allocate.order(byteOrder).putLong(this.f8273R).array());
                    singletonList.add(ByteBuffer.allocate(8).order(byteOrder).putLong(this.f8274S).array());
                    str7 = "audio/opus";
                    str3 = null;
                    i7 = -1;
                    bArr = this.f8269N;
                    if (bArr != null) {
                    }
                    str5 = str7;
                    int i102222222222222222222222222222222222 = (this.f8277V ? 1 : 0) | 0 | (this.f8276U ? 2 : 0);
                    c2547b = new C2545v0.C2547b();
                    if (C2512x.m18279p(str5)) {
                    }
                    if (this.f8281a != null) {
                    }
                    C2545v0 m18045E2222222222222222222222222222222222 = c2547b.m18032R(i).m18014e0(str5).m18027W(i3).m18028V(this.f8278W).m18010g0(i102222222222222222222222222222222222).m18030T(singletonList).m18041I(str3).m18038L(this.f8292l).m18045E();
                    AbstractC1891b0 mo12816f2222222222222222222222222222222222 = abstractC1986l.mo12816f(this.f8283c, i8);
                    this.f8279X = mo12816f2222222222222222222222222222222222;
                    mo12816f2222222222222222222222222222222222.mo12790e(m18045E2222222222222222222222222222222222);
                    return;
                default:
                    throw new C1876h1("Unrecognized codec identifier.");
            }
        }

        @RequiresNonNull({"output"})
        /* renamed from: i */
        public void m20398i() {
            C1938d c1938d = this.f8275T;
            if (c1938d != null) {
                c1938d.m20393a(this);
            }
        }

        /* renamed from: m */
        public void m20394m() {
            C1938d c1938d = this.f8275T;
            if (c1938d != null) {
                c1938d.m20392b();
            }
        }
    }

    /* renamed from: c.j.a.a.i2.i0.e$d */
    /* loaded from: classes.dex */
    public static final class C1938d {

        /* renamed from: a */
        private final byte[] f8307a = new byte[10];

        /* renamed from: b */
        private boolean f8308b;

        /* renamed from: c */
        private int f8309c;

        /* renamed from: d */
        private long f8310d;

        /* renamed from: e */
        private int f8311e;

        /* renamed from: f */
        private int f8312f;

        /* renamed from: g */
        private int f8313g;

        @RequiresNonNull({"#1.output"})
        /* renamed from: a */
        public void m20393a(C1937c c1937c) {
            if (this.f8309c > 0) {
                c1937c.f8279X.mo12785d(this.f8310d, this.f8311e, this.f8312f, this.f8313g, c1937c.f8290j);
                this.f8309c = 0;
            }
        }

        /* renamed from: b */
        public void m20392b() {
            this.f8308b = false;
            this.f8309c = 0;
        }

        @RequiresNonNull({"#1.output"})
        /* renamed from: c */
        public void m20391c(C1937c c1937c, long j, int i, int i2, int i3) {
            if (!this.f8308b) {
                return;
            }
            int i4 = this.f8309c;
            int i5 = i4 + 1;
            this.f8309c = i5;
            if (i4 == 0) {
                this.f8310d = j;
                this.f8311e = i;
                this.f8312f = 0;
            }
            this.f8312f += i2;
            this.f8313g = i3;
            if (i5 < 16) {
                return;
            }
            m20393a(c1937c);
        }

        /* renamed from: d */
        public void m20390d(AbstractC1952k abstractC1952k) {
            if (this.f8308b) {
                return;
            }
            abstractC1952k.mo19896o(this.f8307a, 0, 10);
            abstractC1952k.mo19899k();
            if (C1732l.m21102i(this.f8307a) == 0) {
                return;
            }
            this.f8308b = true;
        }
    }

    static {
        HashMap hashMap = new HashMap();
        hashMap.put("htc_video_rotA-000", 0);
        hashMap.put("htc_video_rotA-090", 90);
        hashMap.put("htc_video_rotA-180", 180);
        hashMap.put("htc_video_rotA-270", Integer.valueOf((int) SubsamplingScaleImageView.ORIENTATION_270));
        f8201f = Collections.unmodifiableMap(hashMap);
    }

    public C1934e() {
        this(0);
    }

    public C1934e(int i) {
        this(new C1929b(), i);
    }

    C1934e(AbstractC1933d abstractC1933d, int i) {
        this.f8251w = -1L;
        this.f8252x = -9223372036854775807L;
        this.f8253y = -9223372036854775807L;
        this.f8254z = -9223372036854775807L;
        this.f8207F = -1L;
        this.f8208G = -1L;
        this.f8209H = -9223372036854775807L;
        this.f8234g = abstractC1933d;
        abstractC1933d.mo20448b(new C1936b());
        this.f8238j = (i & 1) == 0;
        this.f8236h = new C1940g();
        this.f8237i = new SparseArray<>();
        this.f8241m = new C2461b0(4);
        this.f8242n = new C2461b0(ByteBuffer.allocate(4).putInt(-1).array());
        this.f8243o = new C2461b0(4);
        this.f8239k = new C2461b0(C2516z.f10544a);
        this.f8240l = new C2461b0(4);
        this.f8244p = new C2461b0();
        this.f8245q = new C2461b0();
        this.f8246r = new C2461b0(8);
        this.f8247s = new C2461b0();
        this.f8248t = new C2461b0();
        this.f8219R = new int[1];
    }

    /* renamed from: A */
    private boolean m20447A(C2083x c2083x, long j) {
        if (this.f8206E) {
            this.f8208G = j;
            c2083x.f9055a = this.f8207F;
            this.f8206E = false;
            return true;
        }
        if (this.f8203B) {
            long j2 = this.f8208G;
            if (j2 != -1) {
                c2083x.f9055a = j2;
                this.f8208G = -1L;
                return true;
            }
        }
        return false;
    }

    /* renamed from: B */
    private void m20446B(AbstractC1952k abstractC1952k, int i) {
        if (this.f8241m.m18609f() >= i) {
            return;
        }
        if (this.f8241m.m18613b() < i) {
            C2461b0 c2461b0 = this.f8241m;
            c2461b0.m18612c(Math.max(c2461b0.m18613b() * 2, i));
        }
        abstractC1952k.readFully(this.f8241m.m18611d(), this.f8241m.m18609f(), i - this.f8241m.m18609f());
        this.f8241m.m18617O(i);
    }

    /* renamed from: C */
    private void m20445C() {
        this.f8225X = 0;
        this.f8226Y = 0;
        this.f8227Z = 0;
        this.f8228a0 = false;
        this.f8229b0 = false;
        this.f8230c0 = false;
        this.f8231d0 = 0;
        this.f8232e0 = (byte) 0;
        this.f8233f0 = false;
        this.f8244p.m18620L(0);
    }

    /* renamed from: D */
    private long m20444D(long j) {
        long j2 = this.f8252x;
        if (j2 != -9223372036854775807L) {
            return C2500p0.m18445I0(j, j2, 1000L);
        }
        throw new C1876h1("Can't scale timecode prior to timecodeScale being set.");
    }

    /* renamed from: E */
    private static void m20443E(String str, long j, byte[] bArr) {
        byte[] m20423r;
        int i;
        str.hashCode();
        if (str.equals("S_TEXT/ASS")) {
            m20423r = m20423r(j, "%01d:%02d:%02d:%02d", 10000L);
            i = 21;
        } else if (!str.equals("S_TEXT/UTF8")) {
            throw new IllegalArgumentException();
        } else {
            m20423r = m20423r(j, "%02d:%02d:%02d,%03d", 1000L);
            i = 19;
        }
        System.arraycopy(m20423r, 0, bArr, i, m20423r.length);
    }

    @RequiresNonNull({"#2.output"})
    /* renamed from: H */
    private int m20440H(AbstractC1952k abstractC1952k, C1937c c1937c, int i) {
        int i2;
        if ("S_TEXT/UTF8".equals(c1937c.f8282b)) {
            m20439I(abstractC1952k, f8197b, i);
        } else if (!"S_TEXT/ASS".equals(c1937c.f8282b)) {
            AbstractC1891b0 abstractC1891b0 = c1937c.f8279X;
            boolean z = true;
            if (!this.f8228a0) {
                if (c1937c.f8288h) {
                    this.f8222U &= -1073741825;
                    int i3 = 128;
                    if (!this.f8229b0) {
                        abstractC1952k.readFully(this.f8241m.m18611d(), 0, 1);
                        this.f8225X++;
                        if ((this.f8241m.m18611d()[0] & 128) == 128) {
                            throw new C1876h1("Extension bit is set in signal byte");
                        }
                        this.f8232e0 = this.f8241m.m18611d()[0];
                        this.f8229b0 = true;
                    }
                    byte b = this.f8232e0;
                    if ((b & 1) == 1) {
                        boolean z2 = (b & 2) == 2;
                        this.f8222U |= 1073741824;
                        if (!this.f8233f0) {
                            abstractC1952k.readFully(this.f8246r.m18611d(), 0, 8);
                            this.f8225X += 8;
                            this.f8233f0 = true;
                            byte[] m18611d = this.f8241m.m18611d();
                            if (!z2) {
                                i3 = 0;
                            }
                            m18611d[0] = (byte) (i3 | 8);
                            this.f8241m.m18616P(0);
                            abstractC1891b0.mo12789f(this.f8241m, 1, 1);
                            this.f8226Y++;
                            this.f8246r.m18616P(0);
                            abstractC1891b0.mo12789f(this.f8246r, 8, 1);
                            this.f8226Y += 8;
                        }
                        if (z2) {
                            if (!this.f8230c0) {
                                abstractC1952k.readFully(this.f8241m.m18611d(), 0, 1);
                                this.f8225X++;
                                this.f8241m.m18616P(0);
                                this.f8231d0 = this.f8241m.m18628D();
                                this.f8230c0 = true;
                            }
                            int i4 = this.f8231d0 * 4;
                            this.f8241m.m18620L(i4);
                            abstractC1952k.readFully(this.f8241m.m18611d(), 0, i4);
                            this.f8225X += i4;
                            short s = (short) ((this.f8231d0 / 2) + 1);
                            int i5 = (s * 6) + 2;
                            ByteBuffer byteBuffer = this.f8249u;
                            if (byteBuffer == null || byteBuffer.capacity() < i5) {
                                this.f8249u = ByteBuffer.allocate(i5);
                            }
                            this.f8249u.position(0);
                            this.f8249u.putShort(s);
                            int i6 = 0;
                            int i7 = 0;
                            while (true) {
                                i2 = this.f8231d0;
                                if (i6 >= i2) {
                                    break;
                                }
                                int m18624H = this.f8241m.m18624H();
                                if (i6 % 2 == 0) {
                                    this.f8249u.putShort((short) (m18624H - i7));
                                } else {
                                    this.f8249u.putInt(m18624H - i7);
                                }
                                i6++;
                                i7 = m18624H;
                            }
                            int i8 = (i - this.f8225X) - i7;
                            int i9 = i2 % 2;
                            ByteBuffer byteBuffer2 = this.f8249u;
                            if (i9 == 1) {
                                byteBuffer2.putInt(i8);
                            } else {
                                byteBuffer2.putShort((short) i8);
                                this.f8249u.putInt(0);
                            }
                            this.f8247s.m18618N(this.f8249u.array(), i5);
                            abstractC1891b0.mo12789f(this.f8247s, i5, 1);
                            this.f8226Y += i5;
                        }
                    }
                } else {
                    byte[] bArr = c1937c.f8289i;
                    if (bArr != null) {
                        this.f8244p.m18618N(bArr, bArr.length);
                    }
                }
                if (c1937c.f8286f > 0) {
                    this.f8222U |= 268435456;
                    this.f8248t.m18620L(0);
                    this.f8241m.m18620L(4);
                    this.f8241m.m18611d()[0] = (byte) ((i >> 24) & 255);
                    this.f8241m.m18611d()[1] = (byte) ((i >> 16) & 255);
                    this.f8241m.m18611d()[2] = (byte) ((i >> 8) & 255);
                    this.f8241m.m18611d()[3] = (byte) (i & 255);
                    abstractC1891b0.mo12789f(this.f8241m, 4, 2);
                    this.f8226Y += 4;
                }
                this.f8228a0 = true;
            }
            int m18609f = i + this.f8244p.m18609f();
            if (!"V_MPEG4/ISO/AVC".equals(c1937c.f8282b) && !"V_MPEGH/ISO/HEVC".equals(c1937c.f8282b)) {
                if (c1937c.f8275T != null) {
                    if (this.f8244p.m18609f() != 0) {
                        z = false;
                    }
                    C2469f.m18566f(z);
                    c1937c.f8275T.m20390d(abstractC1952k);
                }
                while (true) {
                    int i10 = this.f8225X;
                    if (i10 >= m18609f) {
                        break;
                    }
                    int m20438J = m20438J(abstractC1952k, abstractC1891b0, m18609f - i10);
                    this.f8225X += m20438J;
                    this.f8226Y += m20438J;
                }
            } else {
                byte[] m18611d2 = this.f8240l.m18611d();
                m18611d2[0] = 0;
                m18611d2[1] = 0;
                m18611d2[2] = 0;
                int i11 = c1937c.f8280Y;
                int i12 = 4 - i11;
                while (this.f8225X < m18609f) {
                    int i13 = this.f8227Z;
                    if (i13 == 0) {
                        m20437K(abstractC1952k, m18611d2, i12, i11);
                        this.f8225X += i11;
                        this.f8240l.m18616P(0);
                        this.f8227Z = this.f8240l.m18624H();
                        this.f8239k.m18616P(0);
                        abstractC1891b0.mo12791c(this.f8239k, 4);
                        this.f8226Y += 4;
                    } else {
                        int m20438J2 = m20438J(abstractC1952k, abstractC1891b0, i13);
                        this.f8225X += m20438J2;
                        this.f8226Y += m20438J2;
                        this.f8227Z -= m20438J2;
                    }
                }
            }
            if ("A_VORBIS".equals(c1937c.f8282b)) {
                this.f8242n.m18616P(0);
                abstractC1891b0.mo12791c(this.f8242n, 4);
                this.f8226Y += 4;
            }
            return m20425p();
        } else {
            m20439I(abstractC1952k, f8199d, i);
        }
        return m20425p();
    }

    /* renamed from: I */
    private void m20439I(AbstractC1952k abstractC1952k, byte[] bArr, int i) {
        int length = bArr.length + i;
        if (this.f8245q.m18613b() < length) {
            this.f8245q.m18619M(Arrays.copyOf(bArr, length + i));
        } else {
            System.arraycopy(bArr, 0, this.f8245q.m18611d(), 0, bArr.length);
        }
        abstractC1952k.readFully(this.f8245q.m18611d(), bArr.length, i);
        this.f8245q.m18616P(0);
        this.f8245q.m18617O(length);
    }

    /* renamed from: J */
    private int m20438J(AbstractC1952k abstractC1952k, AbstractC1891b0 abstractC1891b0, int i) {
        int m18614a = this.f8244p.m18614a();
        if (m18614a > 0) {
            int min = Math.min(i, m18614a);
            abstractC1891b0.mo12791c(this.f8244p, min);
            return min;
        }
        return abstractC1891b0.mo12792b(abstractC1952k, i, false);
    }

    /* renamed from: K */
    private void m20437K(AbstractC1952k abstractC1952k, byte[] bArr, int i, int i2) {
        int min = Math.min(i2, this.f8244p.m18614a());
        abstractC1952k.readFully(bArr, i + min, i2 - min);
        if (min > 0) {
            this.f8244p.m18605j(bArr, i, min);
        }
    }

    @EnsuresNonNull({"cueTimesUs", "cueClusterPositions"})
    /* renamed from: h */
    private void m20433h(int i) {
        if (this.f8210I == null || this.f8211J == null) {
            StringBuilder sb = new StringBuilder(37);
            sb.append("Element ");
            sb.append(i);
            sb.append(" must be in a Cues");
            throw new C1876h1(sb.toString());
        }
    }

    @EnsuresNonNull({"currentTrack"})
    /* renamed from: i */
    private void m20432i(int i) {
        if (this.f8202A != null) {
            return;
        }
        StringBuilder sb = new StringBuilder(43);
        sb.append("Element ");
        sb.append(i);
        sb.append(" must be in a TrackEntry");
        throw new C1876h1(sb.toString());
    }

    @EnsuresNonNull({"extractorOutput"})
    /* renamed from: j */
    private void m20431j() {
        C2469f.m18564h(this.f8235g0);
    }

    /* renamed from: l */
    private AbstractC2084y m20429l(C2510v c2510v, C2510v c2510v2) {
        int i;
        if (this.f8251w == -1 || this.f8254z == -9223372036854775807L || c2510v == null || c2510v.m18299c() == 0 || c2510v2 == null || c2510v2.m18299c() != c2510v.m18299c()) {
            return new AbstractC2084y.C2086b(this.f8254z);
        }
        int m18299c = c2510v.m18299c();
        int[] iArr = new int[m18299c];
        long[] jArr = new long[m18299c];
        long[] jArr2 = new long[m18299c];
        long[] jArr3 = new long[m18299c];
        int i2 = 0;
        for (int i3 = 0; i3 < m18299c; i3++) {
            jArr3[i3] = c2510v.m18300b(i3);
            jArr[i3] = this.f8251w + c2510v2.m18300b(i3);
        }
        while (true) {
            i = m18299c - 1;
            if (i2 >= i) {
                break;
            }
            int i4 = i2 + 1;
            iArr[i2] = (int) (jArr[i4] - jArr[i2]);
            jArr2[i2] = jArr3[i4] - jArr3[i2];
            i2 = i4;
        }
        iArr[i] = (int) ((this.f8251w + this.f8250v) - jArr[i]);
        jArr2[i] = this.f8254z - jArr3[i];
        long j = jArr2[i];
        if (j <= 0) {
            StringBuilder sb = new StringBuilder(72);
            sb.append("Discarding last cue point with unexpected duration: ");
            sb.append(j);
            C2509u.m18303h("MatroskaExtractor", sb.toString());
            iArr = Arrays.copyOf(iArr, i);
            jArr = Arrays.copyOf(jArr, i);
            jArr2 = Arrays.copyOf(jArr2, i);
            jArr3 = Arrays.copyOf(jArr3, i);
        }
        return new C1901e(iArr, jArr, jArr2, jArr3);
    }

    @RequiresNonNull({"#1.output"})
    /* renamed from: m */
    private void m20428m(C1937c c1937c, long j, int i, int i2, int i3) {
        String str;
        C1938d c1938d = c1937c.f8275T;
        if (c1938d != null) {
            c1938d.m20391c(c1937c, j, i, i2, i3);
        } else {
            if ("S_TEXT/UTF8".equals(c1937c.f8282b) || "S_TEXT/ASS".equals(c1937c.f8282b)) {
                if (this.f8218Q > 1) {
                    str = "Skipping subtitle sample in laced block.";
                } else {
                    long j2 = this.f8216O;
                    if (j2 == -9223372036854775807L) {
                        str = "Skipping subtitle sample with no duration.";
                    } else {
                        m20443E(c1937c.f8282b, j2, this.f8245q.m18611d());
                        int m18610e = this.f8245q.m18610e();
                        while (true) {
                            if (m18610e >= this.f8245q.m18609f()) {
                                break;
                            } else if (this.f8245q.m18611d()[m18610e] == 0) {
                                this.f8245q.m18617O(m18610e);
                                break;
                            } else {
                                m18610e++;
                            }
                        }
                        AbstractC1891b0 abstractC1891b0 = c1937c.f8279X;
                        C2461b0 c2461b0 = this.f8245q;
                        abstractC1891b0.mo12791c(c2461b0, c2461b0.m18609f());
                        i2 += this.f8245q.m18609f();
                    }
                }
                C2509u.m18303h("MatroskaExtractor", str);
            }
            if ((268435456 & i) != 0) {
                if (this.f8218Q > 1) {
                    i &= -268435457;
                } else {
                    int m18609f = this.f8248t.m18609f();
                    c1937c.f8279X.mo12789f(this.f8248t, m18609f, 2);
                    i2 += m18609f;
                }
            }
            c1937c.f8279X.mo12785d(j, i, i2, i3, c1937c.f8290j);
        }
        this.f8213L = true;
    }

    /* renamed from: o */
    private static int[] m20426o(int[] iArr, int i) {
        return iArr == null ? new int[i] : iArr.length >= i ? iArr : new int[Math.max(iArr.length * 2, i)];
    }

    /* renamed from: p */
    private int m20425p() {
        int i = this.f8226Y;
        m20445C();
        return i;
    }

    /* renamed from: r */
    private static byte[] m20423r(long j, String str, long j2) {
        C2469f.m18571a(j != -9223372036854775807L);
        int i = (int) (j / 3600000000L);
        long j3 = j - ((i * 3600) * 1000000);
        int i2 = (int) (j3 / 60000000);
        long j4 = j3 - ((i2 * 60) * 1000000);
        int i3 = (int) (j4 / 1000000);
        return C2500p0.m18391j0(String.format(Locale.US, str, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf((int) ((j4 - (i3 * 1000000)) / j2))));
    }

    /* renamed from: s */
    private C1937c m20422s(int i) {
        m20432i(i);
        return this.f8202A;
    }

    /* renamed from: x */
    private static boolean m20417x(String str) {
        str.hashCode();
        char c = 65535;
        switch (str.hashCode()) {
            case -2095576542:
                if (str.equals("V_MPEG4/ISO/AP")) {
                    c = 0;
                    break;
                }
                break;
            case -2095575984:
                if (str.equals("V_MPEG4/ISO/SP")) {
                    c = 1;
                    break;
                }
                break;
            case -1985379776:
                if (str.equals("A_MS/ACM")) {
                    c = 2;
                    break;
                }
                break;
            case -1784763192:
                if (str.equals("A_TRUEHD")) {
                    c = 3;
                    break;
                }
                break;
            case -1730367663:
                if (str.equals("A_VORBIS")) {
                    c = 4;
                    break;
                }
                break;
            case -1482641358:
                if (str.equals("A_MPEG/L2")) {
                    c = 5;
                    break;
                }
                break;
            case -1482641357:
                if (str.equals("A_MPEG/L3")) {
                    c = 6;
                    break;
                }
                break;
            case -1373388978:
                if (str.equals("V_MS/VFW/FOURCC")) {
                    c = 7;
                    break;
                }
                break;
            case -933872740:
                if (str.equals("S_DVBSUB")) {
                    c = '\b';
                    break;
                }
                break;
            case -538363189:
                if (str.equals("V_MPEG4/ISO/ASP")) {
                    c = '\t';
                    break;
                }
                break;
            case -538363109:
                if (str.equals("V_MPEG4/ISO/AVC")) {
                    c = '\n';
                    break;
                }
                break;
            case -425012669:
                if (str.equals("S_VOBSUB")) {
                    c = 11;
                    break;
                }
                break;
            case -356037306:
                if (str.equals("A_DTS/LOSSLESS")) {
                    c = '\f';
                    break;
                }
                break;
            case 62923557:
                if (str.equals("A_AAC")) {
                    c = '\r';
                    break;
                }
                break;
            case 62923603:
                if (str.equals("A_AC3")) {
                    c = 14;
                    break;
                }
                break;
            case 62927045:
                if (str.equals("A_DTS")) {
                    c = 15;
                    break;
                }
                break;
            case 82318131:
                if (str.equals("V_AV1")) {
                    c = 16;
                    break;
                }
                break;
            case 82338133:
                if (str.equals("V_VP8")) {
                    c = 17;
                    break;
                }
                break;
            case 82338134:
                if (str.equals("V_VP9")) {
                    c = 18;
                    break;
                }
                break;
            case 99146302:
                if (str.equals("S_HDMV/PGS")) {
                    c = 19;
                    break;
                }
                break;
            case 444813526:
                if (str.equals("V_THEORA")) {
                    c = 20;
                    break;
                }
                break;
            case 542569478:
                if (str.equals("A_DTS/EXPRESS")) {
                    c = 21;
                    break;
                }
                break;
            case 635596514:
                if (str.equals("A_PCM/FLOAT/IEEE")) {
                    c = 22;
                    break;
                }
                break;
            case 725948237:
                if (str.equals("A_PCM/INT/BIG")) {
                    c = 23;
                    break;
                }
                break;
            case 725957860:
                if (str.equals("A_PCM/INT/LIT")) {
                    c = 24;
                    break;
                }
                break;
            case 738597099:
                if (str.equals("S_TEXT/ASS")) {
                    c = 25;
                    break;
                }
                break;
            case 855502857:
                if (str.equals("V_MPEGH/ISO/HEVC")) {
                    c = 26;
                    break;
                }
                break;
            case 1422270023:
                if (str.equals("S_TEXT/UTF8")) {
                    c = 27;
                    break;
                }
                break;
            case 1809237540:
                if (str.equals("V_MPEG2")) {
                    c = 28;
                    break;
                }
                break;
            case 1950749482:
                if (str.equals("A_EAC3")) {
                    c = 29;
                    break;
                }
                break;
            case 1950789798:
                if (str.equals("A_FLAC")) {
                    c = 30;
                    break;
                }
                break;
            case 1951062397:
                if (str.equals("A_OPUS")) {
                    c = 31;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case '\b':
            case '\t':
            case '\n':
            case 11:
            case '\f':
            case '\r':
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
                return true;
            default:
                return false;
        }
    }

    /* renamed from: z */
    public static /* synthetic */ AbstractC1941j[] m20415z() {
        return new AbstractC1941j[]{new C1934e()};
    }

    /* renamed from: F */
    protected void m20442F(int i, long j, long j2) {
        m20431j();
        if (i == 160) {
            this.f8224W = false;
        } else if (i == 174) {
            this.f8202A = new C1937c();
        } else if (i == 187) {
            this.f8212K = false;
        } else if (i == 19899) {
            this.f8204C = -1;
            this.f8205D = -1L;
        } else if (i == 20533) {
            m20422s(i).f8288h = true;
        } else if (i == 21968) {
            m20422s(i).f8304x = true;
        } else if (i == 408125543) {
            long j3 = this.f8251w;
            if (j3 != -1 && j3 != j) {
                throw new C1876h1("Multiple Segment elements not supported");
            }
            this.f8251w = j;
            this.f8250v = j2;
        } else if (i == 475249515) {
            this.f8210I = new C2510v();
            this.f8211J = new C2510v();
        } else if (i != 524531317 || this.f8203B) {
        } else {
            if (this.f8238j && this.f8207F != -1) {
                this.f8206E = true;
                return;
            }
            this.f8235g0.mo12812i(new AbstractC2084y.C2086b(this.f8254z));
            this.f8203B = true;
        }
    }

    /* renamed from: G */
    protected void m20441G(int i, String str) {
        if (i == 134) {
            m20422s(i).f8282b = str;
        } else if (i != 17026) {
            if (i == 21358) {
                m20422s(i).f8281a = str;
            } else if (i != 2274716) {
            } else {
                m20422s(i).f8278W = str;
            }
        } else if ("webm".equals(str) || "matroska".equals(str)) {
        } else {
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 22);
            sb.append("DocType ");
            sb.append(str);
            sb.append(" not supported");
            throw new C1876h1(sb.toString());
        }
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC1941j
    /* renamed from: b */
    public final void mo12771b(AbstractC1986l abstractC1986l) {
        this.f8235g0 = abstractC1986l;
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC1941j
    /* renamed from: c */
    public void mo12770c(long j, long j2) {
        this.f8209H = -9223372036854775807L;
        this.f8214M = 0;
        this.f8234g.reset();
        this.f8236h.m20383e();
        m20445C();
        for (int i = 0; i < this.f8237i.size(); i++) {
            this.f8237i.valueAt(i).m20394m();
        }
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC1941j
    /* renamed from: e */
    public final boolean mo12768e(AbstractC1952k abstractC1952k) {
        return new C1939f().m20388b(abstractC1952k);
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC1941j
    /* renamed from: g */
    public final int mo12767g(AbstractC1952k abstractC1952k, C2083x c2083x) {
        this.f8213L = false;
        boolean z = true;
        while (z && !this.f8213L) {
            z = this.f8234g.mo20449a(abstractC1952k);
            if (z && m20447A(c2083x, abstractC1952k.getPosition())) {
                return 1;
            }
        }
        if (!z) {
            for (int i = 0; i < this.f8237i.size(); i++) {
                C1937c valueAt = this.f8237i.valueAt(i);
                valueAt.m20402e();
                valueAt.m20398i();
            }
            return -1;
        }
        return 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:104:0x0231, code lost:
        throw new p063c.p120j.p121a.p122a.C1876h1("EBML lacing sample size out of range.");
     */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected void m20430k(int i, int i2, AbstractC1952k abstractC1952k) {
        int i3;
        int i4;
        int[] iArr;
        if (i != 161 && i != 163) {
            if (i == 165) {
                if (this.f8214M != 2) {
                    return;
                }
                m20419v(this.f8237i.get(this.f8220S), this.f8223V, abstractC1952k, i2);
                return;
            } else if (i == 16877) {
                m20420u(m20422s(i), abstractC1952k, i2);
                return;
            } else if (i == 16981) {
                m20432i(i);
                byte[] bArr = new byte[i2];
                this.f8202A.f8289i = bArr;
                abstractC1952k.readFully(bArr, 0, i2);
                return;
            } else if (i == 18402) {
                byte[] bArr2 = new byte[i2];
                abstractC1952k.readFully(bArr2, 0, i2);
                m20422s(i).f8290j = new AbstractC1891b0.C1892a(1, bArr2, 0, 0);
                return;
            } else if (i == 21419) {
                Arrays.fill(this.f8243o.m18611d(), (byte) 0);
                abstractC1952k.readFully(this.f8243o.m18611d(), 4 - i2, i2);
                this.f8243o.m18616P(0);
                this.f8204C = (int) this.f8243o.m18626F();
                return;
            } else if (i == 25506) {
                m20432i(i);
                byte[] bArr3 = new byte[i2];
                this.f8202A.f8291k = bArr3;
                abstractC1952k.readFully(bArr3, 0, i2);
                return;
            } else if (i != 30322) {
                StringBuilder sb = new StringBuilder(26);
                sb.append("Unexpected id: ");
                sb.append(i);
                throw new C1876h1(sb.toString());
            } else {
                m20432i(i);
                byte[] bArr4 = new byte[i2];
                this.f8202A.f8302v = bArr4;
                abstractC1952k.readFully(bArr4, 0, i2);
                return;
            }
        }
        if (this.f8214M == 0) {
            this.f8220S = (int) this.f8236h.m20384d(abstractC1952k, false, true, 8);
            this.f8221T = this.f8236h.m20386b();
            this.f8216O = -9223372036854775807L;
            this.f8214M = 1;
            this.f8241m.m18620L(0);
        }
        C1937c c1937c = this.f8237i.get(this.f8220S);
        if (c1937c == null) {
            abstractC1952k.mo19898l(i2 - this.f8221T);
            this.f8214M = 0;
            return;
        }
        c1937c.m20402e();
        if (this.f8214M == 1) {
            m20446B(abstractC1952k, 3);
            int i5 = (this.f8241m.m18611d()[2] & 6) >> 1;
            if (i5 == 0) {
                this.f8218Q = 1;
                int[] m20426o = m20426o(this.f8219R, 1);
                this.f8219R = m20426o;
                m20426o[0] = (i2 - this.f8221T) - 3;
            } else {
                int i6 = 4;
                m20446B(abstractC1952k, 4);
                int i7 = (this.f8241m.m18611d()[3] & 255) + 1;
                this.f8218Q = i7;
                int[] m20426o2 = m20426o(this.f8219R, i7);
                this.f8219R = m20426o2;
                if (i5 == 2) {
                    int i8 = this.f8218Q;
                    Arrays.fill(m20426o2, 0, i8, ((i2 - this.f8221T) - 4) / i8);
                } else if (i5 == 1) {
                    int i9 = 0;
                    int i10 = 0;
                    while (true) {
                        i3 = this.f8218Q;
                        if (i9 >= i3 - 1) {
                            break;
                        }
                        this.f8219R[i9] = 0;
                        do {
                            i6++;
                            m20446B(abstractC1952k, i6);
                            i4 = this.f8241m.m18611d()[i6 - 1] & 255;
                            iArr = this.f8219R;
                            iArr[i9] = iArr[i9] + i4;
                        } while (i4 == 255);
                        i10 += iArr[i9];
                        i9++;
                    }
                    this.f8219R[i3 - 1] = ((i2 - this.f8221T) - i6) - i10;
                } else if (i5 != 3) {
                    StringBuilder sb2 = new StringBuilder(36);
                    sb2.append("Unexpected lacing value: ");
                    sb2.append(i5);
                    throw new C1876h1(sb2.toString());
                } else {
                    int i11 = 0;
                    int i12 = 0;
                    while (true) {
                        int i13 = this.f8218Q;
                        if (i11 >= i13 - 1) {
                            this.f8219R[i13 - 1] = ((i2 - this.f8221T) - i6) - i12;
                            break;
                        }
                        this.f8219R[i11] = 0;
                        i6++;
                        m20446B(abstractC1952k, i6);
                        int i14 = i6 - 1;
                        if (this.f8241m.m18611d()[i14] == 0) {
                            throw new C1876h1("No valid varint length mask found");
                        }
                        long j = 0;
                        int i15 = 0;
                        while (true) {
                            if (i15 >= 8) {
                                break;
                            }
                            int i16 = 1 << (7 - i15);
                            if ((this.f8241m.m18611d()[i14] & i16) != 0) {
                                i6 += i15;
                                m20446B(abstractC1952k, i6);
                                long j2 = (~i16) & this.f8241m.m18611d()[i14] & 255;
                                int i17 = i14 + 1;
                                while (true) {
                                    j = j2;
                                    if (i17 >= i6) {
                                        break;
                                    }
                                    j2 = (this.f8241m.m18611d()[i17] & 255) | (j << 8);
                                    i17++;
                                }
                                if (i11 > 0) {
                                    j -= (1 << ((i15 * 7) + 6)) - 1;
                                }
                            } else {
                                i15++;
                            }
                        }
                        long j3 = j;
                        if (j3 < -2147483648L || j3 > 2147483647L) {
                            break;
                        }
                        int i18 = (int) j3;
                        int[] iArr2 = this.f8219R;
                        if (i11 != 0) {
                            i18 += iArr2[i11 - 1];
                        }
                        iArr2[i11] = i18;
                        i12 += iArr2[i11];
                        i11++;
                    }
                }
            }
            this.f8215N = this.f8209H + m20444D((this.f8241m.m18611d()[0] << 8) | (this.f8241m.m18611d()[1] & 255));
            this.f8222U = (c1937c.f8284d == 2 || (i == 163 && (this.f8241m.m18611d()[2] & 128) == 128)) ? 1 : 0;
            this.f8214M = 2;
            this.f8217P = 0;
        }
        if (i == 163) {
            while (true) {
                int i19 = this.f8217P;
                if (i19 >= this.f8218Q) {
                    this.f8214M = 0;
                    return;
                } else {
                    m20428m(c1937c, ((this.f8217P * c1937c.f8285e) / IjkMediaCodecInfo.RANK_MAX) + this.f8215N, this.f8222U, m20440H(abstractC1952k, c1937c, this.f8219R[i19]), 0);
                    this.f8217P++;
                }
            }
        } else {
            while (true) {
                int i20 = this.f8217P;
                if (i20 >= this.f8218Q) {
                    return;
                }
                int[] iArr3 = this.f8219R;
                iArr3[i20] = m20440H(abstractC1952k, c1937c, iArr3[i20]);
                this.f8217P++;
            }
        }
    }

    /* renamed from: n */
    protected void m20427n(int i) {
        m20431j();
        if (i == 160) {
            if (this.f8214M != 2) {
                return;
            }
            int i2 = 0;
            for (int i3 = 0; i3 < this.f8218Q; i3++) {
                i2 += this.f8219R[i3];
            }
            C1937c c1937c = this.f8237i.get(this.f8220S);
            c1937c.m20402e();
            for (int i4 = 0; i4 < this.f8218Q; i4++) {
                long j = ((c1937c.f8285e * i4) / IjkMediaCodecInfo.RANK_MAX) + this.f8215N;
                int i5 = this.f8222U;
                if (i4 == 0 && !this.f8224W) {
                    i5 |= 1;
                }
                int i6 = this.f8219R[i4];
                i2 -= i6;
                m20428m(c1937c, j, i5, i6, i2);
            }
            this.f8214M = 0;
        } else if (i == 174) {
            C1937c c1937c2 = (C1937c) C2469f.m18564h(this.f8202A);
            String str = c1937c2.f8282b;
            if (str == null) {
                throw new C1876h1("CodecId is missing in TrackEntry element");
            }
            if (m20417x(str)) {
                c1937c2.m20399h(this.f8235g0, c1937c2.f8283c);
                this.f8237i.put(c1937c2.f8283c, c1937c2);
            }
            this.f8202A = null;
        } else if (i == 19899) {
            int i7 = this.f8204C;
            if (i7 != -1) {
                long j2 = this.f8205D;
                if (j2 != -1) {
                    if (i7 != 475249515) {
                        return;
                    }
                    this.f8207F = j2;
                    return;
                }
            }
            throw new C1876h1("Mandatory element SeekID or SeekPosition not found");
        } else if (i == 25152) {
            m20432i(i);
            C1937c c1937c3 = this.f8202A;
            if (!c1937c3.f8288h) {
                return;
            }
            if (c1937c3.f8290j == null) {
                throw new C1876h1("Encrypted Track found but ContentEncKeyID was not found");
            }
            c1937c3.f8292l = new C1860t(new C1860t.C1862b(C1880i0.f7977a, "video/webm", this.f8202A.f8290j.f8026b));
        } else if (i == 28032) {
            m20432i(i);
            C1937c c1937c4 = this.f8202A;
            if (c1937c4.f8288h && c1937c4.f8289i != null) {
                throw new C1876h1("Combining encryption and compression is not supported");
            }
        } else if (i == 357149030) {
            if (this.f8252x == -9223372036854775807L) {
                this.f8252x = 1000000L;
            }
            long j3 = this.f8253y;
            if (j3 == -9223372036854775807L) {
                return;
            }
            this.f8254z = m20444D(j3);
        } else if (i == 374648427) {
            if (this.f8237i.size() == 0) {
                throw new C1876h1("No valid tracks were found");
            }
            this.f8235g0.mo12804o();
        } else if (i == 475249515) {
            if (!this.f8203B) {
                this.f8235g0.mo12812i(m20429l(this.f8210I, this.f8211J));
                this.f8203B = true;
            }
            this.f8210I = null;
            this.f8211J = null;
        }
    }

    /* renamed from: q */
    protected void m20424q(int i, double d) {
        if (i == 181) {
            m20422s(i).f8272Q = (int) d;
        } else if (i == 17545) {
            this.f8253y = (long) d;
        } else {
            switch (i) {
                case 21969:
                    m20422s(i).f8259D = (float) d;
                    return;
                case 21970:
                    m20422s(i).f8260E = (float) d;
                    return;
                case 21971:
                    m20422s(i).f8261F = (float) d;
                    return;
                case 21972:
                    m20422s(i).f8262G = (float) d;
                    return;
                case 21973:
                    m20422s(i).f8263H = (float) d;
                    return;
                case 21974:
                    m20422s(i).f8264I = (float) d;
                    return;
                case 21975:
                    m20422s(i).f8265J = (float) d;
                    return;
                case 21976:
                    m20422s(i).f8266K = (float) d;
                    return;
                case 21977:
                    m20422s(i).f8267L = (float) d;
                    return;
                case 21978:
                    m20422s(i).f8268M = (float) d;
                    return;
                default:
                    switch (i) {
                        case 30323:
                            m20422s(i).f8299s = (float) d;
                            return;
                        case 30324:
                            m20422s(i).f8300t = (float) d;
                            return;
                        case 30325:
                            m20422s(i).f8301u = (float) d;
                            return;
                        default:
                            return;
                    }
            }
        }
    }

    @Override // p063c.p120j.p121a.p122a.p131i2.AbstractC1941j
    public final void release() {
    }

    /* renamed from: t */
    protected int m20421t(int i) {
        switch (i) {
            case PatchStatus.CODE_LOAD_LIB_UNDEFINED /* 131 */:
            case PatchStatus.CODE_LOAD_LIB_INJECT /* 136 */:
            case 155:
            case 159:
            case 176:
            case 179:
            case NormalCmdFactory.TASK_RESTART /* 186 */:
            case 215:
            case 231:
            case 238:
            case 241:
            case 251:
            case 16871:
            case 16980:
            case 17029:
            case 17143:
            case 18401:
            case 18408:
            case 20529:
            case 20530:
            case 21420:
            case 21432:
            case 21680:
            case 21682:
            case 21690:
            case 21930:
            case 21945:
            case 21946:
            case 21947:
            case 21948:
            case 21949:
            case 21998:
            case 22186:
            case 22203:
            case 25188:
            case 30321:
            case 2352003:
            case 2807729:
                return 2;
            case PatchStatus.CODE_LOAD_LIB_LOST /* 134 */:
            case 17026:
            case 21358:
            case 2274716:
                return 3;
            case 160:
            case ISchedulers.SUB_RUNNING /* 166 */:
            case 174:
            case NormalCmdFactory.TASK_STOP_ALL /* 183 */:
            case 187:
            case 224:
            case 225:
            case 16868:
            case 18407:
            case 19899:
            case 20532:
            case 20533:
            case 21936:
            case 21968:
            case 25152:
            case 28032:
            case 30113:
            case 30320:
            case 290298740:
            case 357149030:
            case 374648427:
            case 408125543:
            case 440786851:
            case 475249515:
            case 524531317:
                return 1;
            case 161:
            case ISchedulers.SUB_STOP /* 163 */:
            case ISchedulers.SUB_FAIL /* 165 */:
            case 16877:
            case 16981:
            case 18402:
            case 21419:
            case 25506:
            case 30322:
                return 4;
            case NormalCmdFactory.TASK_STOP /* 181 */:
            case 17545:
            case 21969:
            case 21970:
            case 21971:
            case 21972:
            case 21973:
            case 21974:
            case 21975:
            case 21976:
            case 21977:
            case 21978:
            case 30323:
            case 30324:
            case 30325:
                return 5;
            default:
                return 0;
        }
    }

    /* renamed from: u */
    protected void m20420u(C1937c c1937c, AbstractC1952k abstractC1952k, int i) {
        if (c1937c.f8287g != 1685485123 && c1937c.f8287g != 1685480259) {
            abstractC1952k.mo19898l(i);
            return;
        }
        byte[] bArr = new byte[i];
        c1937c.f8269N = bArr;
        abstractC1952k.readFully(bArr, 0, i);
    }

    /* renamed from: v */
    protected void m20419v(C1937c c1937c, int i, AbstractC1952k abstractC1952k, int i2) {
        if (i != 4 || !"V_VP9".equals(c1937c.f8282b)) {
            abstractC1952k.mo19898l(i2);
            return;
        }
        this.f8248t.m18620L(i2);
        abstractC1952k.readFully(this.f8248t.m18611d(), 0, i2);
    }

    /* renamed from: w */
    protected void m20418w(int i, long j) {
        if (i == 20529) {
            if (j == 0) {
                return;
            }
            StringBuilder sb = new StringBuilder(55);
            sb.append("ContentEncodingOrder ");
            sb.append(j);
            sb.append(" not supported");
            throw new C1876h1(sb.toString());
        } else if (i == 20530) {
            if (j == 1) {
                return;
            }
            StringBuilder sb2 = new StringBuilder(55);
            sb2.append("ContentEncodingScope ");
            sb2.append(j);
            sb2.append(" not supported");
            throw new C1876h1(sb2.toString());
        } else {
            boolean z = false;
            switch (i) {
                case PatchStatus.CODE_LOAD_LIB_UNDEFINED /* 131 */:
                    m20422s(i).f8284d = (int) j;
                    return;
                case PatchStatus.CODE_LOAD_LIB_INJECT /* 136 */:
                    C1937c m20422s = m20422s(i);
                    if (j == 1) {
                        z = true;
                    }
                    m20422s.f8277V = z;
                    return;
                case 155:
                    this.f8216O = m20444D(j);
                    return;
                case 159:
                    m20422s(i).f8270O = (int) j;
                    return;
                case 176:
                    m20422s(i).f8293m = (int) j;
                    return;
                case 179:
                    m20433h(i);
                    this.f8210I.m18301a(m20444D(j));
                    return;
                case NormalCmdFactory.TASK_RESTART /* 186 */:
                    m20422s(i).f8294n = (int) j;
                    return;
                case 215:
                    m20422s(i).f8283c = (int) j;
                    return;
                case 231:
                    this.f8209H = m20444D(j);
                    return;
                case 238:
                    this.f8223V = (int) j;
                    return;
                case 241:
                    if (this.f8212K) {
                        return;
                    }
                    m20433h(i);
                    this.f8211J.m18301a(j);
                    this.f8212K = true;
                    return;
                case 251:
                    this.f8224W = true;
                    return;
                case 16871:
                    m20422s(i).f8287g = (int) j;
                    return;
                case 16980:
                    if (j == 3) {
                        return;
                    }
                    StringBuilder sb3 = new StringBuilder(50);
                    sb3.append("ContentCompAlgo ");
                    sb3.append(j);
                    sb3.append(" not supported");
                    throw new C1876h1(sb3.toString());
                case 17029:
                    if (j >= 1 && j <= 2) {
                        return;
                    }
                    StringBuilder sb4 = new StringBuilder(53);
                    sb4.append("DocTypeReadVersion ");
                    sb4.append(j);
                    sb4.append(" not supported");
                    throw new C1876h1(sb4.toString());
                case 17143:
                    if (j == 1) {
                        return;
                    }
                    StringBuilder sb5 = new StringBuilder(50);
                    sb5.append("EBMLReadVersion ");
                    sb5.append(j);
                    sb5.append(" not supported");
                    throw new C1876h1(sb5.toString());
                case 18401:
                    if (j == 5) {
                        return;
                    }
                    StringBuilder sb6 = new StringBuilder(49);
                    sb6.append("ContentEncAlgo ");
                    sb6.append(j);
                    sb6.append(" not supported");
                    throw new C1876h1(sb6.toString());
                case 18408:
                    if (j == 1) {
                        return;
                    }
                    StringBuilder sb7 = new StringBuilder(56);
                    sb7.append("AESSettingsCipherMode ");
                    sb7.append(j);
                    sb7.append(" not supported");
                    throw new C1876h1(sb7.toString());
                case 21420:
                    this.f8205D = j + this.f8251w;
                    return;
                case 21432:
                    int i2 = (int) j;
                    m20432i(i);
                    if (i2 == 0) {
                        this.f8202A.f8303w = 0;
                        return;
                    } else if (i2 == 1) {
                        this.f8202A.f8303w = 2;
                        return;
                    } else if (i2 == 3) {
                        this.f8202A.f8303w = 1;
                        return;
                    } else if (i2 != 15) {
                        return;
                    } else {
                        this.f8202A.f8303w = 3;
                        return;
                    }
                case 21680:
                    m20422s(i).f8295o = (int) j;
                    return;
                case 21682:
                    m20422s(i).f8297q = (int) j;
                    return;
                case 21690:
                    m20422s(i).f8296p = (int) j;
                    return;
                case 21930:
                    C1937c m20422s2 = m20422s(i);
                    if (j == 1) {
                        z = true;
                    }
                    m20422s2.f8276U = z;
                    return;
                case 21998:
                    m20422s(i).f8286f = (int) j;
                    return;
                case 22186:
                    m20422s(i).f8273R = j;
                    return;
                case 22203:
                    m20422s(i).f8274S = j;
                    return;
                case 25188:
                    m20422s(i).f8271P = (int) j;
                    return;
                case 30321:
                    m20432i(i);
                    int i3 = (int) j;
                    if (i3 == 0) {
                        this.f8202A.f8298r = 0;
                        return;
                    } else if (i3 == 1) {
                        this.f8202A.f8298r = 1;
                        return;
                    } else if (i3 == 2) {
                        this.f8202A.f8298r = 2;
                        return;
                    } else if (i3 != 3) {
                        return;
                    } else {
                        this.f8202A.f8298r = 3;
                        return;
                    }
                case 2352003:
                    m20422s(i).f8285e = (int) j;
                    return;
                case 2807729:
                    this.f8252x = j;
                    return;
                default:
                    switch (i) {
                        case 21945:
                            m20432i(i);
                            int i4 = (int) j;
                            if (i4 == 1) {
                                this.f8202A.f8256A = 2;
                                return;
                            } else if (i4 != 2) {
                                return;
                            } else {
                                this.f8202A.f8256A = 1;
                                return;
                            }
                        case 21946:
                            m20432i(i);
                            int i5 = (int) j;
                            if (i5 != 1) {
                                if (i5 == 16) {
                                    this.f8202A.f8306z = 6;
                                    return;
                                } else if (i5 == 18) {
                                    this.f8202A.f8306z = 7;
                                    return;
                                } else if (i5 != 6 && i5 != 7) {
                                    return;
                                }
                            }
                            this.f8202A.f8306z = 3;
                            return;
                        case 21947:
                            m20432i(i);
                            C1937c c1937c = this.f8202A;
                            c1937c.f8304x = true;
                            int i6 = (int) j;
                            if (i6 == 1) {
                                c1937c.f8305y = 1;
                                return;
                            } else if (i6 == 9) {
                                c1937c.f8305y = 6;
                                return;
                            } else if (i6 != 4 && i6 != 5 && i6 != 6 && i6 != 7) {
                                return;
                            } else {
                                c1937c.f8305y = 2;
                                return;
                            }
                        case 21948:
                            m20422s(i).f8257B = (int) j;
                            return;
                        case 21949:
                            m20422s(i).f8258C = (int) j;
                            return;
                        default:
                            return;
                    }
            }
        }
    }

    /* renamed from: y */
    protected boolean m20416y(int i) {
        return i == 357149030 || i == 524531317 || i == 475249515 || i == 374648427;
    }
}
