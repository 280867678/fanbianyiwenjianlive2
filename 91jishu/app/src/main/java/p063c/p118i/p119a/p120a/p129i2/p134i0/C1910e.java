package p063c.p118i.p119a.p120a.p129i2.p134i0;

import android.util.Pair;
import android.util.SparseArray;
import com.arialyy.aria.core.command.NormalCmdFactory;
import com.arialyy.aria.core.listener.ISchedulers;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import com.google.android.exoplayer2.video.C4612j;
import com.google.android.exoplayer2.video.C4613k;
import com.google.android.exoplayer2.video.C4615l;
import com.google.android.exoplayer2.video.C4621o;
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
import p063c.p118i.p119a.p120a.C1852h1;
import p063c.p118i.p119a.p120a.C1856i0;
import p063c.p118i.p119a.p120a.C2521v0;
import p063c.p118i.p119a.p120a.p122c2.C1704k;
import p063c.p118i.p119a.p120a.p122c2.C1708l;
import p063c.p118i.p119a.p120a.p126g2.C1836t;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1867b0;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1917j;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1928k;
import p063c.p118i.p119a.p120a.p129i2.AbstractC1962l;
import p063c.p118i.p119a.p120a.p129i2.AbstractC2038o;
import p063c.p118i.p119a.p120a.p129i2.AbstractC2060y;
import p063c.p118i.p119a.p120a.p129i2.C1877e;
import p063c.p118i.p119a.p120a.p129i2.C2059x;
import p063c.p118i.p119a.p120a.p165p2.C2437b0;
import p063c.p118i.p119a.p120a.p165p2.C2445f;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;
import p063c.p118i.p119a.p120a.p165p2.C2485u;
import p063c.p118i.p119a.p120a.p165p2.C2486v;
import p063c.p118i.p119a.p120a.p165p2.C2488x;
import p063c.p118i.p119a.p120a.p165p2.C2492z;
import p063c.p118i.p182b.p184b.AbstractC2734q;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* renamed from: c.i.a.a.i2.i0.e */
/* loaded from: classes.dex */
public class C1910e implements AbstractC1917j {

    /* renamed from: a */
    public static final AbstractC2038o f8168a = C1904a.f8158b;

    /* renamed from: b */
    private static final byte[] f8169b = {49, 10, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 10};

    /* renamed from: c */
    private static final byte[] f8170c = C2476p0.m17384j0("Format: Start, End, ReadOrder, Layer, Style, Name, MarginL, MarginR, MarginV, Effect, Text");

    /* renamed from: d */
    private static final byte[] f8171d = {68, 105, 97, 108, 111, 103, 117, 101, 58, 32, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44};

    /* renamed from: e */
    private static final UUID f8172e = new UUID(72057594037932032L, -9223371306706625679L);

    /* renamed from: f */
    private static final Map<String, Integer> f8173f;

    /* renamed from: A */
    private C1913c f8174A;

    /* renamed from: B */
    private boolean f8175B;

    /* renamed from: C */
    private int f8176C;

    /* renamed from: D */
    private long f8177D;

    /* renamed from: E */
    private boolean f8178E;

    /* renamed from: F */
    private long f8179F;

    /* renamed from: G */
    private long f8180G;

    /* renamed from: H */
    private long f8181H;

    /* renamed from: I */
    private C2486v f8182I;

    /* renamed from: J */
    private C2486v f8183J;

    /* renamed from: K */
    private boolean f8184K;

    /* renamed from: L */
    private boolean f8185L;

    /* renamed from: M */
    private int f8186M;

    /* renamed from: N */
    private long f8187N;

    /* renamed from: O */
    private long f8188O;

    /* renamed from: P */
    private int f8189P;

    /* renamed from: Q */
    private int f8190Q;

    /* renamed from: R */
    private int[] f8191R;

    /* renamed from: S */
    private int f8192S;

    /* renamed from: T */
    private int f8193T;

    /* renamed from: U */
    private int f8194U;

    /* renamed from: V */
    private int f8195V;

    /* renamed from: W */
    private boolean f8196W;

    /* renamed from: X */
    private int f8197X;

    /* renamed from: Y */
    private int f8198Y;

    /* renamed from: Z */
    private int f8199Z;

    /* renamed from: a0 */
    private boolean f8200a0;

    /* renamed from: b0 */
    private boolean f8201b0;

    /* renamed from: c0 */
    private boolean f8202c0;

    /* renamed from: d0 */
    private int f8203d0;

    /* renamed from: e0 */
    private byte f8204e0;

    /* renamed from: f0 */
    private boolean f8205f0;

    /* renamed from: g */
    private final AbstractC1909d f8206g;

    /* renamed from: g0 */
    private AbstractC1962l f8207g0;

    /* renamed from: h */
    private final C1916g f8208h;

    /* renamed from: i */
    private final SparseArray<C1913c> f8209i;

    /* renamed from: j */
    private final boolean f8210j;

    /* renamed from: k */
    private final C2437b0 f8211k;

    /* renamed from: l */
    private final C2437b0 f8212l;

    /* renamed from: m */
    private final C2437b0 f8213m;

    /* renamed from: n */
    private final C2437b0 f8214n;

    /* renamed from: o */
    private final C2437b0 f8215o;

    /* renamed from: p */
    private final C2437b0 f8216p;

    /* renamed from: q */
    private final C2437b0 f8217q;

    /* renamed from: r */
    private final C2437b0 f8218r;

    /* renamed from: s */
    private final C2437b0 f8219s;

    /* renamed from: t */
    private final C2437b0 f8220t;

    /* renamed from: u */
    private ByteBuffer f8221u;

    /* renamed from: v */
    private long f8222v;

    /* renamed from: w */
    private long f8223w;

    /* renamed from: x */
    private long f8224x;

    /* renamed from: y */
    private long f8225y;

    /* renamed from: z */
    private long f8226z;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c.i.a.a.i2.i0.e$b */
    /* loaded from: classes.dex */
    public final class C1912b implements AbstractC1908c {
        private C1912b() {
            C1910e.this = r1;
        }

        @Override // p063c.p118i.p119a.p120a.p129i2.p134i0.AbstractC1908c
        /* renamed from: a */
        public void mo19407a(int i) {
            C1910e.this.m19420n(i);
        }

        @Override // p063c.p118i.p119a.p120a.p129i2.p134i0.AbstractC1908c
        /* renamed from: b */
        public int mo19406b(int i) {
            return C1910e.this.m19414t(i);
        }

        @Override // p063c.p118i.p119a.p120a.p129i2.p134i0.AbstractC1908c
        /* renamed from: c */
        public boolean mo19405c(int i) {
            return C1910e.this.m19409y(i);
        }

        @Override // p063c.p118i.p119a.p120a.p129i2.p134i0.AbstractC1908c
        /* renamed from: d */
        public void mo19404d(int i, int i2, AbstractC1928k abstractC1928k) {
            C1910e.this.m19423k(i, i2, abstractC1928k);
        }

        @Override // p063c.p118i.p119a.p120a.p129i2.p134i0.AbstractC1908c
        /* renamed from: e */
        public void mo19403e(int i, String str) {
            C1910e.this.m19434G(i, str);
        }

        @Override // p063c.p118i.p119a.p120a.p129i2.p134i0.AbstractC1908c
        /* renamed from: f */
        public void mo19402f(int i, double d) {
            C1910e.this.m19417q(i, d);
        }

        @Override // p063c.p118i.p119a.p120a.p129i2.p134i0.AbstractC1908c
        /* renamed from: g */
        public void mo19401g(int i, long j, long j2) {
            C1910e.this.m19435F(i, j, j2);
        }

        @Override // p063c.p118i.p119a.p120a.p129i2.p134i0.AbstractC1908c
        /* renamed from: h */
        public void mo19400h(int i, long j) {
            C1910e.this.m19411w(i, j);
        }
    }

    /* renamed from: c.i.a.a.i2.i0.e$c */
    /* loaded from: classes.dex */
    public static final class C1913c {

        /* renamed from: A */
        public int f8228A;

        /* renamed from: B */
        public int f8229B;

        /* renamed from: C */
        public int f8230C;

        /* renamed from: D */
        public float f8231D;

        /* renamed from: E */
        public float f8232E;

        /* renamed from: F */
        public float f8233F;

        /* renamed from: G */
        public float f8234G;

        /* renamed from: H */
        public float f8235H;

        /* renamed from: I */
        public float f8236I;

        /* renamed from: J */
        public float f8237J;

        /* renamed from: K */
        public float f8238K;

        /* renamed from: L */
        public float f8239L;

        /* renamed from: M */
        public float f8240M;

        /* renamed from: N */
        public byte[] f8241N;

        /* renamed from: O */
        public int f8242O;

        /* renamed from: P */
        public int f8243P;

        /* renamed from: Q */
        public int f8244Q;

        /* renamed from: R */
        public long f8245R;

        /* renamed from: S */
        public long f8246S;

        /* renamed from: T */
        public C1914d f8247T;

        /* renamed from: U */
        public boolean f8248U;

        /* renamed from: V */
        public boolean f8249V;

        /* renamed from: W */
        private String f8250W;

        /* renamed from: X */
        public AbstractC1867b0 f8251X;

        /* renamed from: Y */
        public int f8252Y;

        /* renamed from: a */
        public String f8253a;

        /* renamed from: b */
        public String f8254b;

        /* renamed from: c */
        public int f8255c;

        /* renamed from: d */
        public int f8256d;

        /* renamed from: e */
        public int f8257e;

        /* renamed from: f */
        public int f8258f;

        /* renamed from: g */
        private int f8259g;

        /* renamed from: h */
        public boolean f8260h;

        /* renamed from: i */
        public byte[] f8261i;

        /* renamed from: j */
        public AbstractC1867b0.C1868a f8262j;

        /* renamed from: k */
        public byte[] f8263k;

        /* renamed from: l */
        public C1836t f8264l;

        /* renamed from: m */
        public int f8265m;

        /* renamed from: n */
        public int f8266n;

        /* renamed from: o */
        public int f8267o;

        /* renamed from: p */
        public int f8268p;

        /* renamed from: q */
        public int f8269q;

        /* renamed from: r */
        public int f8270r;

        /* renamed from: s */
        public float f8271s;

        /* renamed from: t */
        public float f8272t;

        /* renamed from: u */
        public float f8273u;

        /* renamed from: v */
        public byte[] f8274v;

        /* renamed from: w */
        public int f8275w;

        /* renamed from: x */
        public boolean f8276x;

        /* renamed from: y */
        public int f8277y;

        /* renamed from: z */
        public int f8278z;

        private C1913c() {
            this.f8265m = -1;
            this.f8266n = -1;
            this.f8267o = -1;
            this.f8268p = -1;
            this.f8269q = 0;
            this.f8270r = -1;
            this.f8271s = 0.0f;
            this.f8272t = 0.0f;
            this.f8273u = 0.0f;
            this.f8274v = null;
            this.f8275w = -1;
            this.f8276x = false;
            this.f8277y = -1;
            this.f8278z = -1;
            this.f8228A = -1;
            this.f8229B = IjkMediaCodecInfo.RANK_MAX;
            this.f8230C = 200;
            this.f8231D = -1.0f;
            this.f8232E = -1.0f;
            this.f8233F = -1.0f;
            this.f8234G = -1.0f;
            this.f8235H = -1.0f;
            this.f8236I = -1.0f;
            this.f8237J = -1.0f;
            this.f8238K = -1.0f;
            this.f8239L = -1.0f;
            this.f8240M = -1.0f;
            this.f8242O = 1;
            this.f8243P = -1;
            this.f8244Q = WebIndicator.MAX_UNIFORM_SPEED_DURATION;
            this.f8245R = 0L;
            this.f8246S = 0L;
            this.f8249V = true;
            this.f8250W = "eng";
        }

        @EnsuresNonNull({"output"})
        /* renamed from: e */
        public void m19395e() {
            C2445f.m17560e(this.f8251X);
        }

        @EnsuresNonNull({"codecPrivate"})
        /* renamed from: f */
        private byte[] m19394f(String str) {
            byte[] bArr = this.f8263k;
            if (bArr == null) {
                String valueOf = String.valueOf(str);
                throw new C1852h1(valueOf.length() != 0 ? "Missing CodecPrivate for codec ".concat(valueOf) : new String("Missing CodecPrivate for codec "));
            }
            return bArr;
        }

        /* renamed from: g */
        private byte[] m19393g() {
            if (this.f8231D == -1.0f || this.f8232E == -1.0f || this.f8233F == -1.0f || this.f8234G == -1.0f || this.f8235H == -1.0f || this.f8236I == -1.0f || this.f8237J == -1.0f || this.f8238K == -1.0f || this.f8239L == -1.0f || this.f8240M == -1.0f) {
                return null;
            }
            byte[] bArr = new byte[25];
            ByteBuffer order = ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN);
            order.put((byte) 0);
            order.putShort((short) ((this.f8231D * 50000.0f) + 0.5f));
            order.putShort((short) ((this.f8232E * 50000.0f) + 0.5f));
            order.putShort((short) ((this.f8233F * 50000.0f) + 0.5f));
            order.putShort((short) ((this.f8234G * 50000.0f) + 0.5f));
            order.putShort((short) ((this.f8235H * 50000.0f) + 0.5f));
            order.putShort((short) ((this.f8236I * 50000.0f) + 0.5f));
            order.putShort((short) ((this.f8237J * 50000.0f) + 0.5f));
            order.putShort((short) ((this.f8238K * 50000.0f) + 0.5f));
            order.putShort((short) (this.f8239L + 0.5f));
            order.putShort((short) (this.f8240M + 0.5f));
            order.putShort((short) this.f8229B);
            order.putShort((short) this.f8230C);
            return bArr;
        }

        /* renamed from: j */
        private static Pair<String, List<byte[]>> m19390j(C2437b0 c2437b0) {
            try {
                c2437b0.m17608Q(16);
                long m17588t = c2437b0.m17588t();
                if (m17588t == 1482049860) {
                    return new Pair<>("video/divx", null);
                }
                if (m17588t == 859189832) {
                    return new Pair<>("video/3gpp", null);
                }
                if (m17588t != 826496599) {
                    C2485u.m17296h("MatroskaExtractor", "Unknown FourCC. Setting mimeType to video/x-unknown");
                    return new Pair<>("video/x-unknown", null);
                }
                byte[] m17604d = c2437b0.m17604d();
                for (int m17603e = c2437b0.m17603e() + 20; m17603e < m17604d.length - 4; m17603e++) {
                    if (m17604d[m17603e] == 0 && m17604d[m17603e + 1] == 0 && m17604d[m17603e + 2] == 1 && m17604d[m17603e + 3] == 15) {
                        return new Pair<>("video/wvc1", Collections.singletonList(Arrays.copyOfRange(m17604d, m17603e, m17604d.length)));
                    }
                }
                throw new C1852h1("Failed to find FourCC VC1 initialization data");
            } catch (ArrayIndexOutOfBoundsException unused) {
                throw new C1852h1("Error parsing FourCC private data");
            }
        }

        /* renamed from: k */
        private static boolean m19389k(C2437b0 c2437b0) {
            try {
                int m17586v = c2437b0.m17586v();
                if (m17586v == 1) {
                    return true;
                }
                if (m17586v != 65534) {
                    return false;
                }
                c2437b0.m17609P(24);
                if (c2437b0.m17585w() == C1910e.f8172e.getMostSignificantBits()) {
                    if (c2437b0.m17585w() == C1910e.f8172e.getLeastSignificantBits()) {
                        return true;
                    }
                }
                return false;
            } catch (ArrayIndexOutOfBoundsException unused) {
                throw new C1852h1("Error parsing MS/ACM codec private");
            }
        }

        /* renamed from: l */
        private static List<byte[]> m19388l(byte[] bArr) {
            try {
                if (bArr[0] != 2) {
                    throw new C1852h1("Error parsing vorbis codec private");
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
                    throw new C1852h1("Error parsing vorbis codec private");
                }
                byte[] bArr2 = new byte[i4];
                System.arraycopy(bArr, i6, bArr2, 0, i4);
                int i8 = i6 + i4;
                if (bArr[i8] != 3) {
                    throw new C1852h1("Error parsing vorbis codec private");
                }
                int i9 = i8 + i7;
                if (bArr[i9] != 5) {
                    throw new C1852h1("Error parsing vorbis codec private");
                }
                byte[] bArr3 = new byte[bArr.length - i9];
                System.arraycopy(bArr, i9, bArr3, 0, bArr.length - i9);
                ArrayList arrayList = new ArrayList(2);
                arrayList.add(bArr2);
                arrayList.add(bArr3);
                return arrayList;
            } catch (ArrayIndexOutOfBoundsException unused) {
                throw new C1852h1("Error parsing vorbis codec private");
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
        public void m19392h(AbstractC1962l abstractC1962l, int i) {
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
            C2521v0.C2523b c2523b;
            int i4;
            int i5;
            int i6;
            C4615l m10915a;
            String str6 = this.f8254b;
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
                    byte[] bArr2 = this.f8263k;
                    singletonList = bArr2 == null ? null : Collections.singletonList(bArr2);
                    str7 = "video/mp4v-es";
                    str3 = null;
                    i7 = -1;
                    i3 = -1;
                    bArr = this.f8241N;
                    if (bArr != null && (m10915a = C4615l.m10915a(new C2437b0(bArr))) != null) {
                        str3 = m10915a.f17705c;
                        str7 = "video/dolby-vision";
                    }
                    str5 = str7;
                    int i10 = (this.f8249V ? 1 : 0) | 0 | (this.f8248U ? 2 : 0);
                    c2523b = new C2521v0.C2523b();
                    if (C2488x.m17272p(str5)) {
                        c2523b.m17035H(this.f8242O).m17005f0(this.f8244Q).m17018Y(i7);
                        i8 = 1;
                    } else if (C2488x.m17269s(str5)) {
                        if (this.f8269q == 0) {
                            int i11 = this.f8267o;
                            i4 = -1;
                            if (i11 == -1) {
                                i11 = this.f8265m;
                            }
                            this.f8267o = i11;
                            int i12 = this.f8268p;
                            if (i12 == -1) {
                                i12 = this.f8266n;
                            }
                            this.f8268p = i12;
                        } else {
                            i4 = -1;
                        }
                        float f = -1.0f;
                        if (this.f8267o != i4 && (i6 = this.f8268p) != i4) {
                            f = (this.f8266n * i5) / (this.f8265m * i6);
                        }
                        C4613k c4613k = this.f8276x ? new C4613k(this.f8277y, this.f8228A, this.f8278z, m19393g()) : null;
                        if (this.f8253a != null && C1910e.f8173f.containsKey(this.f8253a)) {
                            i4 = ((Integer) C1910e.f8173f.get(this.f8253a)).intValue();
                        }
                        if (this.f8270r == 0 && Float.compare(this.f8271s, 0.0f) == 0 && Float.compare(this.f8272t, 0.0f) == 0) {
                            if (Float.compare(this.f8273u, 0.0f) != 0) {
                                if (Float.compare(this.f8272t, 90.0f) == 0) {
                                    i9 = 90;
                                } else if (Float.compare(this.f8272t, -180.0f) == 0 || Float.compare(this.f8272t, 180.0f) == 0) {
                                    i9 = 180;
                                } else if (Float.compare(this.f8272t, -90.0f) == 0) {
                                    i9 = SubsamplingScaleImageView.ORIENTATION_270;
                                }
                            }
                            c2523b.m16997j0(this.f8265m).m17026Q(this.f8266n).m17015a0(f).m17009d0(i9).m17013b0(this.f8274v).m17001h0(this.f8275w).m17033J(c4613k);
                            i8 = 2;
                        }
                        i9 = i4;
                        c2523b.m16997j0(this.f8265m).m17026Q(this.f8266n).m17015a0(f).m17009d0(i9).m17013b0(this.f8274v).m17001h0(this.f8275w).m17033J(c4613k);
                        i8 = 2;
                    } else if (!"application/x-subrip".equals(str5) && !"text/x-ssa".equals(str5) && !"application/vobsub".equals(str5) && !str.equals(str5) && !"application/dvbsubs".equals(str5)) {
                        throw new C1852h1("Unexpected MIME type.");
                    }
                    if (this.f8253a != null && !C1910e.f8173f.containsKey(this.f8253a)) {
                        c2523b.m17022U(this.f8253a);
                    }
                    C2521v0 m17038E = c2523b.m17025R(i).m17007e0(str5).m17020W(i3).m17021V(this.f8250W).m17003g0(i10).m17023T(singletonList).m17034I(str3).m17031L(this.f8264l).m17038E();
                    AbstractC1867b0 mo11906f = abstractC1962l.mo11906f(this.f8255c, i8);
                    this.f8251X = mo11906f;
                    mo11906f.mo11880e(m17038E);
                    return;
                case 2:
                    str = "application/pgs";
                    if (!m19389k(new C2437b0(m19394f(this.f8254b)))) {
                        concat = "audio/x-unknown".length() != 0 ? "Non-PCM MS/ACM is unsupported. Setting mimeType to ".concat("audio/x-unknown") : new String("Non-PCM MS/ACM is unsupported. Setting mimeType to ");
                        C2485u.m17296h("MatroskaExtractor", concat);
                        str7 = "audio/x-unknown";
                        singletonList = null;
                        str3 = null;
                        i7 = -1;
                        i3 = -1;
                        bArr = this.f8241N;
                        if (bArr != null) {
                        }
                        str5 = str7;
                        int i102 = (this.f8249V ? 1 : 0) | 0 | (this.f8248U ? 2 : 0);
                        c2523b = new C2521v0.C2523b();
                        if (C2488x.m17272p(str5)) {
                        }
                        if (this.f8253a != null) {
                        }
                        C2521v0 m17038E2 = c2523b.m17025R(i).m17007e0(str5).m17020W(i3).m17021V(this.f8250W).m17003g0(i102).m17023T(singletonList).m17034I(str3).m17031L(this.f8264l).m17038E();
                        AbstractC1867b0 mo11906f2 = abstractC1962l.mo11906f(this.f8255c, i8);
                        this.f8251X = mo11906f2;
                        mo11906f2.mo11880e(m17038E2);
                        return;
                    }
                    i7 = C2476p0.m17407Y(this.f8243P);
                    if (i7 == 0) {
                        i2 = this.f8243P;
                        sb = new StringBuilder("audio/x-unknown".length() + 60);
                        str2 = "Unsupported PCM bit depth: ";
                        sb.append(str2);
                        sb.append(i2);
                        sb.append(". Setting mimeType to ");
                        sb.append("audio/x-unknown");
                        concat = sb.toString();
                        C2485u.m17296h("MatroskaExtractor", concat);
                        str7 = "audio/x-unknown";
                        singletonList = null;
                        str3 = null;
                        i7 = -1;
                        i3 = -1;
                        bArr = this.f8241N;
                        if (bArr != null) {
                            str3 = m10915a.f17705c;
                            str7 = "video/dolby-vision";
                            break;
                        }
                        str5 = str7;
                        int i1022 = (this.f8249V ? 1 : 0) | 0 | (this.f8248U ? 2 : 0);
                        c2523b = new C2521v0.C2523b();
                        if (C2488x.m17272p(str5)) {
                        }
                        if (this.f8253a != null) {
                            c2523b.m17022U(this.f8253a);
                            break;
                        }
                        C2521v0 m17038E22 = c2523b.m17025R(i).m17007e0(str5).m17020W(i3).m17021V(this.f8250W).m17003g0(i1022).m17023T(singletonList).m17034I(str3).m17031L(this.f8264l).m17038E();
                        AbstractC1867b0 mo11906f22 = abstractC1962l.mo11906f(this.f8255c, i8);
                        this.f8251X = mo11906f22;
                        mo11906f22.mo11880e(m17038E22);
                        return;
                    }
                    singletonList = null;
                    str3 = null;
                    i3 = -1;
                    bArr = this.f8241N;
                    if (bArr != null) {
                    }
                    str5 = str7;
                    int i10222 = (this.f8249V ? 1 : 0) | 0 | (this.f8248U ? 2 : 0);
                    c2523b = new C2521v0.C2523b();
                    if (C2488x.m17272p(str5)) {
                    }
                    if (this.f8253a != null) {
                    }
                    C2521v0 m17038E222 = c2523b.m17025R(i).m17007e0(str5).m17020W(i3).m17021V(this.f8250W).m17003g0(i10222).m17023T(singletonList).m17034I(str3).m17031L(this.f8264l).m17038E();
                    AbstractC1867b0 mo11906f222 = abstractC1962l.mo11906f(this.f8255c, i8);
                    this.f8251X = mo11906f222;
                    mo11906f222.mo11880e(m17038E222);
                    return;
                case 3:
                    str = "application/pgs";
                    this.f8247T = new C1914d();
                    str7 = "audio/true-hd";
                    singletonList = null;
                    str3 = null;
                    i7 = -1;
                    i3 = -1;
                    bArr = this.f8241N;
                    if (bArr != null) {
                    }
                    str5 = str7;
                    int i102222 = (this.f8249V ? 1 : 0) | 0 | (this.f8248U ? 2 : 0);
                    c2523b = new C2521v0.C2523b();
                    if (C2488x.m17272p(str5)) {
                    }
                    if (this.f8253a != null) {
                    }
                    C2521v0 m17038E2222 = c2523b.m17025R(i).m17007e0(str5).m17020W(i3).m17021V(this.f8250W).m17003g0(i102222).m17023T(singletonList).m17034I(str3).m17031L(this.f8264l).m17038E();
                    AbstractC1867b0 mo11906f2222 = abstractC1962l.mo11906f(this.f8255c, i8);
                    this.f8251X = mo11906f2222;
                    mo11906f2222.mo11880e(m17038E2222);
                    return;
                case 4:
                    str = "application/pgs";
                    i3 = 8192;
                    singletonList = m19388l(m19394f(this.f8254b));
                    str7 = "audio/vorbis";
                    str3 = null;
                    i7 = -1;
                    bArr = this.f8241N;
                    if (bArr != null) {
                    }
                    str5 = str7;
                    int i1022222 = (this.f8249V ? 1 : 0) | 0 | (this.f8248U ? 2 : 0);
                    c2523b = new C2521v0.C2523b();
                    if (C2488x.m17272p(str5)) {
                    }
                    if (this.f8253a != null) {
                    }
                    C2521v0 m17038E22222 = c2523b.m17025R(i).m17007e0(str5).m17020W(i3).m17021V(this.f8250W).m17003g0(i1022222).m17023T(singletonList).m17034I(str3).m17031L(this.f8264l).m17038E();
                    AbstractC1867b0 mo11906f22222 = abstractC1962l.mo11906f(this.f8255c, i8);
                    this.f8251X = mo11906f22222;
                    mo11906f22222.mo11880e(m17038E22222);
                    return;
                case 5:
                    str = "application/pgs";
                    str7 = "audio/mpeg-L2";
                    singletonList = null;
                    str3 = null;
                    i7 = -1;
                    i3 = 4096;
                    bArr = this.f8241N;
                    if (bArr != null) {
                    }
                    str5 = str7;
                    int i10222222 = (this.f8249V ? 1 : 0) | 0 | (this.f8248U ? 2 : 0);
                    c2523b = new C2521v0.C2523b();
                    if (C2488x.m17272p(str5)) {
                    }
                    if (this.f8253a != null) {
                    }
                    C2521v0 m17038E222222 = c2523b.m17025R(i).m17007e0(str5).m17020W(i3).m17021V(this.f8250W).m17003g0(i10222222).m17023T(singletonList).m17034I(str3).m17031L(this.f8264l).m17038E();
                    AbstractC1867b0 mo11906f222222 = abstractC1962l.mo11906f(this.f8255c, i8);
                    this.f8251X = mo11906f222222;
                    mo11906f222222.mo11880e(m17038E222222);
                    return;
                case 6:
                    str = "application/pgs";
                    str7 = "audio/mpeg";
                    singletonList = null;
                    str3 = null;
                    i7 = -1;
                    i3 = 4096;
                    bArr = this.f8241N;
                    if (bArr != null) {
                    }
                    str5 = str7;
                    int i102222222 = (this.f8249V ? 1 : 0) | 0 | (this.f8248U ? 2 : 0);
                    c2523b = new C2521v0.C2523b();
                    if (C2488x.m17272p(str5)) {
                    }
                    if (this.f8253a != null) {
                    }
                    C2521v0 m17038E2222222 = c2523b.m17025R(i).m17007e0(str5).m17020W(i3).m17021V(this.f8250W).m17003g0(i102222222).m17023T(singletonList).m17034I(str3).m17031L(this.f8264l).m17038E();
                    AbstractC1867b0 mo11906f2222222 = abstractC1962l.mo11906f(this.f8255c, i8);
                    this.f8251X = mo11906f2222222;
                    mo11906f2222222.mo11880e(m17038E2222222);
                    return;
                case 7:
                    str = "application/pgs";
                    Pair<String, List<byte[]>> m19390j = m19390j(new C2437b0(m19394f(this.f8254b)));
                    str7 = (String) m19390j.first;
                    singletonList = (List) m19390j.second;
                    str3 = null;
                    i7 = -1;
                    i3 = -1;
                    bArr = this.f8241N;
                    if (bArr != null) {
                    }
                    str5 = str7;
                    int i1022222222 = (this.f8249V ? 1 : 0) | 0 | (this.f8248U ? 2 : 0);
                    c2523b = new C2521v0.C2523b();
                    if (C2488x.m17272p(str5)) {
                    }
                    if (this.f8253a != null) {
                    }
                    C2521v0 m17038E22222222 = c2523b.m17025R(i).m17007e0(str5).m17020W(i3).m17021V(this.f8250W).m17003g0(i1022222222).m17023T(singletonList).m17034I(str3).m17031L(this.f8264l).m17038E();
                    AbstractC1867b0 mo11906f22222222 = abstractC1962l.mo11906f(this.f8255c, i8);
                    this.f8251X = mo11906f22222222;
                    mo11906f22222222.mo11880e(m17038E22222222);
                    return;
                case '\b':
                    str = "application/pgs";
                    byte[] bArr3 = new byte[4];
                    System.arraycopy(m19394f(this.f8254b), 0, bArr3, 0, 4);
                    singletonList = AbstractC2734q.m16198q(bArr3);
                    str7 = "application/dvbsubs";
                    str3 = null;
                    i7 = -1;
                    i3 = -1;
                    bArr = this.f8241N;
                    if (bArr != null) {
                    }
                    str5 = str7;
                    int i10222222222 = (this.f8249V ? 1 : 0) | 0 | (this.f8248U ? 2 : 0);
                    c2523b = new C2521v0.C2523b();
                    if (C2488x.m17272p(str5)) {
                    }
                    if (this.f8253a != null) {
                    }
                    C2521v0 m17038E222222222 = c2523b.m17025R(i).m17007e0(str5).m17020W(i3).m17021V(this.f8250W).m17003g0(i10222222222).m17023T(singletonList).m17034I(str3).m17031L(this.f8264l).m17038E();
                    AbstractC1867b0 mo11906f222222222 = abstractC1962l.mo11906f(this.f8255c, i8);
                    this.f8251X = mo11906f222222222;
                    mo11906f222222222.mo11880e(m17038E222222222);
                    return;
                case '\n':
                    str = "application/pgs";
                    C4612j m10918b = C4612j.m10918b(new C2437b0(m19394f(this.f8254b)));
                    list = m10918b.f17692a;
                    this.f8252Y = m10918b.f17693b;
                    str4 = m10918b.f17697f;
                    str7 = "video/avc";
                    i7 = -1;
                    i3 = -1;
                    List<byte[]> list2 = list;
                    str3 = str4;
                    singletonList = list2;
                    bArr = this.f8241N;
                    if (bArr != null) {
                    }
                    str5 = str7;
                    int i102222222222 = (this.f8249V ? 1 : 0) | 0 | (this.f8248U ? 2 : 0);
                    c2523b = new C2521v0.C2523b();
                    if (C2488x.m17272p(str5)) {
                    }
                    if (this.f8253a != null) {
                    }
                    C2521v0 m17038E2222222222 = c2523b.m17025R(i).m17007e0(str5).m17020W(i3).m17021V(this.f8250W).m17003g0(i102222222222).m17023T(singletonList).m17034I(str3).m17031L(this.f8264l).m17038E();
                    AbstractC1867b0 mo11906f2222222222 = abstractC1962l.mo11906f(this.f8255c, i8);
                    this.f8251X = mo11906f2222222222;
                    mo11906f2222222222.mo11880e(m17038E2222222222);
                    return;
                case 11:
                    str = "application/pgs";
                    singletonList = AbstractC2734q.m16198q(m19394f(this.f8254b));
                    str7 = "application/vobsub";
                    str3 = null;
                    i7 = -1;
                    i3 = -1;
                    bArr = this.f8241N;
                    if (bArr != null) {
                    }
                    str5 = str7;
                    int i1022222222222 = (this.f8249V ? 1 : 0) | 0 | (this.f8248U ? 2 : 0);
                    c2523b = new C2521v0.C2523b();
                    if (C2488x.m17272p(str5)) {
                    }
                    if (this.f8253a != null) {
                    }
                    C2521v0 m17038E22222222222 = c2523b.m17025R(i).m17007e0(str5).m17020W(i3).m17021V(this.f8250W).m17003g0(i1022222222222).m17023T(singletonList).m17034I(str3).m17031L(this.f8264l).m17038E();
                    AbstractC1867b0 mo11906f22222222222 = abstractC1962l.mo11906f(this.f8255c, i8);
                    this.f8251X = mo11906f22222222222;
                    mo11906f22222222222.mo11880e(m17038E22222222222);
                    return;
                case '\f':
                    str = "application/pgs";
                    str7 = "audio/vnd.dts.hd";
                    singletonList = null;
                    str3 = null;
                    i7 = -1;
                    i3 = -1;
                    bArr = this.f8241N;
                    if (bArr != null) {
                    }
                    str5 = str7;
                    int i10222222222222 = (this.f8249V ? 1 : 0) | 0 | (this.f8248U ? 2 : 0);
                    c2523b = new C2521v0.C2523b();
                    if (C2488x.m17272p(str5)) {
                    }
                    if (this.f8253a != null) {
                    }
                    C2521v0 m17038E222222222222 = c2523b.m17025R(i).m17007e0(str5).m17020W(i3).m17021V(this.f8250W).m17003g0(i10222222222222).m17023T(singletonList).m17034I(str3).m17031L(this.f8264l).m17038E();
                    AbstractC1867b0 mo11906f222222222222 = abstractC1962l.mo11906f(this.f8255c, i8);
                    this.f8251X = mo11906f222222222222;
                    mo11906f222222222222.mo11880e(m17038E222222222222);
                    return;
                case '\r':
                    str = "application/pgs";
                    singletonList = Collections.singletonList(m19394f(this.f8254b));
                    C1704k.C1706b m20106g = C1704k.m20106g(this.f8263k);
                    this.f8244Q = m20106g.f7488a;
                    this.f8242O = m20106g.f7489b;
                    str3 = m20106g.f7490c;
                    str7 = "audio/mp4a-latm";
                    i7 = -1;
                    i3 = -1;
                    bArr = this.f8241N;
                    if (bArr != null) {
                    }
                    str5 = str7;
                    int i102222222222222 = (this.f8249V ? 1 : 0) | 0 | (this.f8248U ? 2 : 0);
                    c2523b = new C2521v0.C2523b();
                    if (C2488x.m17272p(str5)) {
                    }
                    if (this.f8253a != null) {
                    }
                    C2521v0 m17038E2222222222222 = c2523b.m17025R(i).m17007e0(str5).m17020W(i3).m17021V(this.f8250W).m17003g0(i102222222222222).m17023T(singletonList).m17034I(str3).m17031L(this.f8264l).m17038E();
                    AbstractC1867b0 mo11906f2222222222222 = abstractC1962l.mo11906f(this.f8255c, i8);
                    this.f8251X = mo11906f2222222222222;
                    mo11906f2222222222222.mo11880e(m17038E2222222222222);
                    return;
                case 14:
                    str = "application/pgs";
                    str7 = "audio/ac3";
                    singletonList = null;
                    str3 = null;
                    i7 = -1;
                    i3 = -1;
                    bArr = this.f8241N;
                    if (bArr != null) {
                    }
                    str5 = str7;
                    int i1022222222222222 = (this.f8249V ? 1 : 0) | 0 | (this.f8248U ? 2 : 0);
                    c2523b = new C2521v0.C2523b();
                    if (C2488x.m17272p(str5)) {
                    }
                    if (this.f8253a != null) {
                    }
                    C2521v0 m17038E22222222222222 = c2523b.m17025R(i).m17007e0(str5).m17020W(i3).m17021V(this.f8250W).m17003g0(i1022222222222222).m17023T(singletonList).m17034I(str3).m17031L(this.f8264l).m17038E();
                    AbstractC1867b0 mo11906f22222222222222 = abstractC1962l.mo11906f(this.f8255c, i8);
                    this.f8251X = mo11906f22222222222222;
                    mo11906f22222222222222.mo11880e(m17038E22222222222222);
                    return;
                case 15:
                case 21:
                    str = "application/pgs";
                    str7 = "audio/vnd.dts";
                    singletonList = null;
                    str3 = null;
                    i7 = -1;
                    i3 = -1;
                    bArr = this.f8241N;
                    if (bArr != null) {
                    }
                    str5 = str7;
                    int i10222222222222222 = (this.f8249V ? 1 : 0) | 0 | (this.f8248U ? 2 : 0);
                    c2523b = new C2521v0.C2523b();
                    if (C2488x.m17272p(str5)) {
                    }
                    if (this.f8253a != null) {
                    }
                    C2521v0 m17038E222222222222222 = c2523b.m17025R(i).m17007e0(str5).m17020W(i3).m17021V(this.f8250W).m17003g0(i10222222222222222).m17023T(singletonList).m17034I(str3).m17031L(this.f8264l).m17038E();
                    AbstractC1867b0 mo11906f222222222222222 = abstractC1962l.mo11906f(this.f8255c, i8);
                    this.f8251X = mo11906f222222222222222;
                    mo11906f222222222222222.mo11880e(m17038E222222222222222);
                    return;
                case 16:
                    str = "application/pgs";
                    str7 = "video/av01";
                    singletonList = null;
                    str3 = null;
                    i7 = -1;
                    i3 = -1;
                    bArr = this.f8241N;
                    if (bArr != null) {
                    }
                    str5 = str7;
                    int i102222222222222222 = (this.f8249V ? 1 : 0) | 0 | (this.f8248U ? 2 : 0);
                    c2523b = new C2521v0.C2523b();
                    if (C2488x.m17272p(str5)) {
                    }
                    if (this.f8253a != null) {
                    }
                    C2521v0 m17038E2222222222222222 = c2523b.m17025R(i).m17007e0(str5).m17020W(i3).m17021V(this.f8250W).m17003g0(i102222222222222222).m17023T(singletonList).m17034I(str3).m17031L(this.f8264l).m17038E();
                    AbstractC1867b0 mo11906f2222222222222222 = abstractC1962l.mo11906f(this.f8255c, i8);
                    this.f8251X = mo11906f2222222222222222;
                    mo11906f2222222222222222.mo11880e(m17038E2222222222222222);
                    return;
                case 17:
                    str = "application/pgs";
                    str7 = "video/x-vnd.on2.vp8";
                    singletonList = null;
                    str3 = null;
                    i7 = -1;
                    i3 = -1;
                    bArr = this.f8241N;
                    if (bArr != null) {
                    }
                    str5 = str7;
                    int i1022222222222222222 = (this.f8249V ? 1 : 0) | 0 | (this.f8248U ? 2 : 0);
                    c2523b = new C2521v0.C2523b();
                    if (C2488x.m17272p(str5)) {
                    }
                    if (this.f8253a != null) {
                    }
                    C2521v0 m17038E22222222222222222 = c2523b.m17025R(i).m17007e0(str5).m17020W(i3).m17021V(this.f8250W).m17003g0(i1022222222222222222).m17023T(singletonList).m17034I(str3).m17031L(this.f8264l).m17038E();
                    AbstractC1867b0 mo11906f22222222222222222 = abstractC1962l.mo11906f(this.f8255c, i8);
                    this.f8251X = mo11906f22222222222222222;
                    mo11906f22222222222222222.mo11880e(m17038E22222222222222222);
                    return;
                case 18:
                    str = "application/pgs";
                    str7 = "video/x-vnd.on2.vp9";
                    singletonList = null;
                    str3 = null;
                    i7 = -1;
                    i3 = -1;
                    bArr = this.f8241N;
                    if (bArr != null) {
                    }
                    str5 = str7;
                    int i10222222222222222222 = (this.f8249V ? 1 : 0) | 0 | (this.f8248U ? 2 : 0);
                    c2523b = new C2521v0.C2523b();
                    if (C2488x.m17272p(str5)) {
                    }
                    if (this.f8253a != null) {
                    }
                    C2521v0 m17038E222222222222222222 = c2523b.m17025R(i).m17007e0(str5).m17020W(i3).m17021V(this.f8250W).m17003g0(i10222222222222222222).m17023T(singletonList).m17034I(str3).m17031L(this.f8264l).m17038E();
                    AbstractC1867b0 mo11906f222222222222222222 = abstractC1962l.mo11906f(this.f8255c, i8);
                    this.f8251X = mo11906f222222222222222222;
                    mo11906f222222222222222222.mo11880e(m17038E222222222222222222);
                    return;
                case 19:
                    str = "application/pgs";
                    singletonList = null;
                    str3 = null;
                    str7 = str;
                    i7 = -1;
                    i3 = -1;
                    bArr = this.f8241N;
                    if (bArr != null) {
                    }
                    str5 = str7;
                    int i102222222222222222222 = (this.f8249V ? 1 : 0) | 0 | (this.f8248U ? 2 : 0);
                    c2523b = new C2521v0.C2523b();
                    if (C2488x.m17272p(str5)) {
                    }
                    if (this.f8253a != null) {
                    }
                    C2521v0 m17038E2222222222222222222 = c2523b.m17025R(i).m17007e0(str5).m17020W(i3).m17021V(this.f8250W).m17003g0(i102222222222222222222).m17023T(singletonList).m17034I(str3).m17031L(this.f8264l).m17038E();
                    AbstractC1867b0 mo11906f2222222222222222222 = abstractC1962l.mo11906f(this.f8255c, i8);
                    this.f8251X = mo11906f2222222222222222222;
                    mo11906f2222222222222222222.mo11880e(m17038E2222222222222222222);
                    return;
                case 20:
                    str = "application/pgs";
                    str7 = "video/x-unknown";
                    singletonList = null;
                    str3 = null;
                    i7 = -1;
                    i3 = -1;
                    bArr = this.f8241N;
                    if (bArr != null) {
                    }
                    str5 = str7;
                    int i1022222222222222222222 = (this.f8249V ? 1 : 0) | 0 | (this.f8248U ? 2 : 0);
                    c2523b = new C2521v0.C2523b();
                    if (C2488x.m17272p(str5)) {
                    }
                    if (this.f8253a != null) {
                    }
                    C2521v0 m17038E22222222222222222222 = c2523b.m17025R(i).m17007e0(str5).m17020W(i3).m17021V(this.f8250W).m17003g0(i1022222222222222222222).m17023T(singletonList).m17034I(str3).m17031L(this.f8264l).m17038E();
                    AbstractC1867b0 mo11906f22222222222222222222 = abstractC1962l.mo11906f(this.f8255c, i8);
                    this.f8251X = mo11906f22222222222222222222;
                    mo11906f22222222222222222222.mo11880e(m17038E22222222222222222222);
                    return;
                case 22:
                    str = "application/pgs";
                    i2 = this.f8243P;
                    if (i2 != 32) {
                        sb = new StringBuilder("audio/x-unknown".length() + 75);
                        str2 = "Unsupported floating point PCM bit depth: ";
                        sb.append(str2);
                        sb.append(i2);
                        sb.append(". Setting mimeType to ");
                        sb.append("audio/x-unknown");
                        concat = sb.toString();
                        C2485u.m17296h("MatroskaExtractor", concat);
                        str7 = "audio/x-unknown";
                        singletonList = null;
                        str3 = null;
                        i7 = -1;
                        i3 = -1;
                        bArr = this.f8241N;
                        if (bArr != null) {
                        }
                        str5 = str7;
                        int i10222222222222222222222 = (this.f8249V ? 1 : 0) | 0 | (this.f8248U ? 2 : 0);
                        c2523b = new C2521v0.C2523b();
                        if (C2488x.m17272p(str5)) {
                        }
                        if (this.f8253a != null) {
                        }
                        C2521v0 m17038E222222222222222222222 = c2523b.m17025R(i).m17007e0(str5).m17020W(i3).m17021V(this.f8250W).m17003g0(i10222222222222222222222).m17023T(singletonList).m17034I(str3).m17031L(this.f8264l).m17038E();
                        AbstractC1867b0 mo11906f222222222222222222222 = abstractC1962l.mo11906f(this.f8255c, i8);
                        this.f8251X = mo11906f222222222222222222222;
                        mo11906f222222222222222222222.mo11880e(m17038E222222222222222222222);
                        return;
                    }
                    singletonList = null;
                    str3 = null;
                    i3 = -1;
                    bArr = this.f8241N;
                    if (bArr != null) {
                    }
                    str5 = str7;
                    int i102222222222222222222222 = (this.f8249V ? 1 : 0) | 0 | (this.f8248U ? 2 : 0);
                    c2523b = new C2521v0.C2523b();
                    if (C2488x.m17272p(str5)) {
                    }
                    if (this.f8253a != null) {
                    }
                    C2521v0 m17038E2222222222222222222222 = c2523b.m17025R(i).m17007e0(str5).m17020W(i3).m17021V(this.f8250W).m17003g0(i102222222222222222222222).m17023T(singletonList).m17034I(str3).m17031L(this.f8264l).m17038E();
                    AbstractC1867b0 mo11906f2222222222222222222222 = abstractC1962l.mo11906f(this.f8255c, i8);
                    this.f8251X = mo11906f2222222222222222222222;
                    mo11906f2222222222222222222222.mo11880e(m17038E2222222222222222222222);
                    return;
                case 23:
                    str = "application/pgs";
                    i2 = this.f8243P;
                    if (i2 == 8) {
                        singletonList = null;
                        str3 = null;
                        i7 = 3;
                        i3 = -1;
                        bArr = this.f8241N;
                        if (bArr != null) {
                        }
                        str5 = str7;
                        int i1022222222222222222222222 = (this.f8249V ? 1 : 0) | 0 | (this.f8248U ? 2 : 0);
                        c2523b = new C2521v0.C2523b();
                        if (C2488x.m17272p(str5)) {
                        }
                        if (this.f8253a != null) {
                        }
                        C2521v0 m17038E22222222222222222222222 = c2523b.m17025R(i).m17007e0(str5).m17020W(i3).m17021V(this.f8250W).m17003g0(i1022222222222222222222222).m17023T(singletonList).m17034I(str3).m17031L(this.f8264l).m17038E();
                        AbstractC1867b0 mo11906f22222222222222222222222 = abstractC1962l.mo11906f(this.f8255c, i8);
                        this.f8251X = mo11906f22222222222222222222222;
                        mo11906f22222222222222222222222.mo11880e(m17038E22222222222222222222222);
                        return;
                    } else if (i2 == 16) {
                        i7 = 268435456;
                        singletonList = null;
                        str3 = null;
                        i3 = -1;
                        bArr = this.f8241N;
                        if (bArr != null) {
                        }
                        str5 = str7;
                        int i10222222222222222222222222 = (this.f8249V ? 1 : 0) | 0 | (this.f8248U ? 2 : 0);
                        c2523b = new C2521v0.C2523b();
                        if (C2488x.m17272p(str5)) {
                        }
                        if (this.f8253a != null) {
                        }
                        C2521v0 m17038E222222222222222222222222 = c2523b.m17025R(i).m17007e0(str5).m17020W(i3).m17021V(this.f8250W).m17003g0(i10222222222222222222222222).m17023T(singletonList).m17034I(str3).m17031L(this.f8264l).m17038E();
                        AbstractC1867b0 mo11906f222222222222222222222222 = abstractC1962l.mo11906f(this.f8255c, i8);
                        this.f8251X = mo11906f222222222222222222222222;
                        mo11906f222222222222222222222222.mo11880e(m17038E222222222222222222222222);
                        return;
                    } else {
                        sb = new StringBuilder("audio/x-unknown".length() + 71);
                        str2 = "Unsupported big endian PCM bit depth: ";
                        sb.append(str2);
                        sb.append(i2);
                        sb.append(". Setting mimeType to ");
                        sb.append("audio/x-unknown");
                        concat = sb.toString();
                        C2485u.m17296h("MatroskaExtractor", concat);
                        str7 = "audio/x-unknown";
                        singletonList = null;
                        str3 = null;
                        i7 = -1;
                        i3 = -1;
                        bArr = this.f8241N;
                        if (bArr != null) {
                        }
                        str5 = str7;
                        int i102222222222222222222222222 = (this.f8249V ? 1 : 0) | 0 | (this.f8248U ? 2 : 0);
                        c2523b = new C2521v0.C2523b();
                        if (C2488x.m17272p(str5)) {
                        }
                        if (this.f8253a != null) {
                        }
                        C2521v0 m17038E2222222222222222222222222 = c2523b.m17025R(i).m17007e0(str5).m17020W(i3).m17021V(this.f8250W).m17003g0(i102222222222222222222222222).m17023T(singletonList).m17034I(str3).m17031L(this.f8264l).m17038E();
                        AbstractC1867b0 mo11906f2222222222222222222222222 = abstractC1962l.mo11906f(this.f8255c, i8);
                        this.f8251X = mo11906f2222222222222222222222222;
                        mo11906f2222222222222222222222222.mo11880e(m17038E2222222222222222222222222);
                        return;
                    }
                case 24:
                    str = "application/pgs";
                    i7 = C2476p0.m17407Y(this.f8243P);
                    if (i7 == 0) {
                        i2 = this.f8243P;
                        sb = new StringBuilder("audio/x-unknown".length() + 74);
                        str2 = "Unsupported little endian PCM bit depth: ";
                        sb.append(str2);
                        sb.append(i2);
                        sb.append(". Setting mimeType to ");
                        sb.append("audio/x-unknown");
                        concat = sb.toString();
                        C2485u.m17296h("MatroskaExtractor", concat);
                        str7 = "audio/x-unknown";
                        singletonList = null;
                        str3 = null;
                        i7 = -1;
                        i3 = -1;
                        bArr = this.f8241N;
                        if (bArr != null) {
                        }
                        str5 = str7;
                        int i1022222222222222222222222222 = (this.f8249V ? 1 : 0) | 0 | (this.f8248U ? 2 : 0);
                        c2523b = new C2521v0.C2523b();
                        if (C2488x.m17272p(str5)) {
                        }
                        if (this.f8253a != null) {
                        }
                        C2521v0 m17038E22222222222222222222222222 = c2523b.m17025R(i).m17007e0(str5).m17020W(i3).m17021V(this.f8250W).m17003g0(i1022222222222222222222222222).m17023T(singletonList).m17034I(str3).m17031L(this.f8264l).m17038E();
                        AbstractC1867b0 mo11906f22222222222222222222222222 = abstractC1962l.mo11906f(this.f8255c, i8);
                        this.f8251X = mo11906f22222222222222222222222222;
                        mo11906f22222222222222222222222222.mo11880e(m17038E22222222222222222222222222);
                        return;
                    }
                    singletonList = null;
                    str3 = null;
                    i3 = -1;
                    bArr = this.f8241N;
                    if (bArr != null) {
                    }
                    str5 = str7;
                    int i10222222222222222222222222222 = (this.f8249V ? 1 : 0) | 0 | (this.f8248U ? 2 : 0);
                    c2523b = new C2521v0.C2523b();
                    if (C2488x.m17272p(str5)) {
                    }
                    if (this.f8253a != null) {
                    }
                    C2521v0 m17038E222222222222222222222222222 = c2523b.m17025R(i).m17007e0(str5).m17020W(i3).m17021V(this.f8250W).m17003g0(i10222222222222222222222222222).m17023T(singletonList).m17034I(str3).m17031L(this.f8264l).m17038E();
                    AbstractC1867b0 mo11906f222222222222222222222222222 = abstractC1962l.mo11906f(this.f8255c, i8);
                    this.f8251X = mo11906f222222222222222222222222222;
                    mo11906f222222222222222222222222222.mo11880e(m17038E222222222222222222222222222);
                    return;
                case 25:
                    str = "application/pgs";
                    singletonList = AbstractC2734q.m16197r(C1910e.f8170c, m19394f(this.f8254b));
                    str7 = "text/x-ssa";
                    str3 = null;
                    i7 = -1;
                    i3 = -1;
                    bArr = this.f8241N;
                    if (bArr != null) {
                    }
                    str5 = str7;
                    int i102222222222222222222222222222 = (this.f8249V ? 1 : 0) | 0 | (this.f8248U ? 2 : 0);
                    c2523b = new C2521v0.C2523b();
                    if (C2488x.m17272p(str5)) {
                    }
                    if (this.f8253a != null) {
                    }
                    C2521v0 m17038E2222222222222222222222222222 = c2523b.m17025R(i).m17007e0(str5).m17020W(i3).m17021V(this.f8250W).m17003g0(i102222222222222222222222222222).m17023T(singletonList).m17034I(str3).m17031L(this.f8264l).m17038E();
                    AbstractC1867b0 mo11906f2222222222222222222222222222 = abstractC1962l.mo11906f(this.f8255c, i8);
                    this.f8251X = mo11906f2222222222222222222222222222;
                    mo11906f2222222222222222222222222222.mo11880e(m17038E2222222222222222222222222222);
                    return;
                case 26:
                    str = "application/pgs";
                    C4621o m10893a = C4621o.m10893a(new C2437b0(m19394f(this.f8254b)));
                    list = m10893a.f17730a;
                    this.f8252Y = m10893a.f17731b;
                    str4 = m10893a.f17732c;
                    str7 = "video/hevc";
                    i7 = -1;
                    i3 = -1;
                    List<byte[]> list22 = list;
                    str3 = str4;
                    singletonList = list22;
                    bArr = this.f8241N;
                    if (bArr != null) {
                    }
                    str5 = str7;
                    int i1022222222222222222222222222222 = (this.f8249V ? 1 : 0) | 0 | (this.f8248U ? 2 : 0);
                    c2523b = new C2521v0.C2523b();
                    if (C2488x.m17272p(str5)) {
                    }
                    if (this.f8253a != null) {
                    }
                    C2521v0 m17038E22222222222222222222222222222 = c2523b.m17025R(i).m17007e0(str5).m17020W(i3).m17021V(this.f8250W).m17003g0(i1022222222222222222222222222222).m17023T(singletonList).m17034I(str3).m17031L(this.f8264l).m17038E();
                    AbstractC1867b0 mo11906f22222222222222222222222222222 = abstractC1962l.mo11906f(this.f8255c, i8);
                    this.f8251X = mo11906f22222222222222222222222222222;
                    mo11906f22222222222222222222222222222.mo11880e(m17038E22222222222222222222222222222);
                    return;
                case 27:
                    str = "application/pgs";
                    str7 = "application/x-subrip";
                    singletonList = null;
                    str3 = null;
                    i7 = -1;
                    i3 = -1;
                    bArr = this.f8241N;
                    if (bArr != null) {
                    }
                    str5 = str7;
                    int i10222222222222222222222222222222 = (this.f8249V ? 1 : 0) | 0 | (this.f8248U ? 2 : 0);
                    c2523b = new C2521v0.C2523b();
                    if (C2488x.m17272p(str5)) {
                    }
                    if (this.f8253a != null) {
                    }
                    C2521v0 m17038E222222222222222222222222222222 = c2523b.m17025R(i).m17007e0(str5).m17020W(i3).m17021V(this.f8250W).m17003g0(i10222222222222222222222222222222).m17023T(singletonList).m17034I(str3).m17031L(this.f8264l).m17038E();
                    AbstractC1867b0 mo11906f222222222222222222222222222222 = abstractC1962l.mo11906f(this.f8255c, i8);
                    this.f8251X = mo11906f222222222222222222222222222222;
                    mo11906f222222222222222222222222222222.mo11880e(m17038E222222222222222222222222222222);
                    return;
                case 28:
                    str = "application/pgs";
                    str7 = "video/mpeg2";
                    singletonList = null;
                    str3 = null;
                    i7 = -1;
                    i3 = -1;
                    bArr = this.f8241N;
                    if (bArr != null) {
                    }
                    str5 = str7;
                    int i102222222222222222222222222222222 = (this.f8249V ? 1 : 0) | 0 | (this.f8248U ? 2 : 0);
                    c2523b = new C2521v0.C2523b();
                    if (C2488x.m17272p(str5)) {
                    }
                    if (this.f8253a != null) {
                    }
                    C2521v0 m17038E2222222222222222222222222222222 = c2523b.m17025R(i).m17007e0(str5).m17020W(i3).m17021V(this.f8250W).m17003g0(i102222222222222222222222222222222).m17023T(singletonList).m17034I(str3).m17031L(this.f8264l).m17038E();
                    AbstractC1867b0 mo11906f2222222222222222222222222222222 = abstractC1962l.mo11906f(this.f8255c, i8);
                    this.f8251X = mo11906f2222222222222222222222222222222;
                    mo11906f2222222222222222222222222222222.mo11880e(m17038E2222222222222222222222222222222);
                    return;
                case 29:
                    str = "application/pgs";
                    str7 = "audio/eac3";
                    singletonList = null;
                    str3 = null;
                    i7 = -1;
                    i3 = -1;
                    bArr = this.f8241N;
                    if (bArr != null) {
                    }
                    str5 = str7;
                    int i1022222222222222222222222222222222 = (this.f8249V ? 1 : 0) | 0 | (this.f8248U ? 2 : 0);
                    c2523b = new C2521v0.C2523b();
                    if (C2488x.m17272p(str5)) {
                    }
                    if (this.f8253a != null) {
                    }
                    C2521v0 m17038E22222222222222222222222222222222 = c2523b.m17025R(i).m17007e0(str5).m17020W(i3).m17021V(this.f8250W).m17003g0(i1022222222222222222222222222222222).m17023T(singletonList).m17034I(str3).m17031L(this.f8264l).m17038E();
                    AbstractC1867b0 mo11906f22222222222222222222222222222222 = abstractC1962l.mo11906f(this.f8255c, i8);
                    this.f8251X = mo11906f22222222222222222222222222222222;
                    mo11906f22222222222222222222222222222222.mo11880e(m17038E22222222222222222222222222222222);
                    return;
                case 30:
                    str = "application/pgs";
                    singletonList = Collections.singletonList(m19394f(this.f8254b));
                    str7 = "audio/flac";
                    str3 = null;
                    i7 = -1;
                    i3 = -1;
                    bArr = this.f8241N;
                    if (bArr != null) {
                    }
                    str5 = str7;
                    int i10222222222222222222222222222222222 = (this.f8249V ? 1 : 0) | 0 | (this.f8248U ? 2 : 0);
                    c2523b = new C2521v0.C2523b();
                    if (C2488x.m17272p(str5)) {
                    }
                    if (this.f8253a != null) {
                    }
                    C2521v0 m17038E222222222222222222222222222222222 = c2523b.m17025R(i).m17007e0(str5).m17020W(i3).m17021V(this.f8250W).m17003g0(i10222222222222222222222222222222222).m17023T(singletonList).m17034I(str3).m17031L(this.f8264l).m17038E();
                    AbstractC1867b0 mo11906f222222222222222222222222222222222 = abstractC1962l.mo11906f(this.f8255c, i8);
                    this.f8251X = mo11906f222222222222222222222222222222222;
                    mo11906f222222222222222222222222222222222.mo11880e(m17038E222222222222222222222222222222222);
                    return;
                case 31:
                    i3 = 5760;
                    singletonList = new ArrayList<>(3);
                    singletonList.add(m19394f(this.f8254b));
                    ByteBuffer allocate = ByteBuffer.allocate(8);
                    ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
                    str = "application/pgs";
                    singletonList.add(allocate.order(byteOrder).putLong(this.f8245R).array());
                    singletonList.add(ByteBuffer.allocate(8).order(byteOrder).putLong(this.f8246S).array());
                    str7 = "audio/opus";
                    str3 = null;
                    i7 = -1;
                    bArr = this.f8241N;
                    if (bArr != null) {
                    }
                    str5 = str7;
                    int i102222222222222222222222222222222222 = (this.f8249V ? 1 : 0) | 0 | (this.f8248U ? 2 : 0);
                    c2523b = new C2521v0.C2523b();
                    if (C2488x.m17272p(str5)) {
                    }
                    if (this.f8253a != null) {
                    }
                    C2521v0 m17038E2222222222222222222222222222222222 = c2523b.m17025R(i).m17007e0(str5).m17020W(i3).m17021V(this.f8250W).m17003g0(i102222222222222222222222222222222222).m17023T(singletonList).m17034I(str3).m17031L(this.f8264l).m17038E();
                    AbstractC1867b0 mo11906f2222222222222222222222222222222222 = abstractC1962l.mo11906f(this.f8255c, i8);
                    this.f8251X = mo11906f2222222222222222222222222222222222;
                    mo11906f2222222222222222222222222222222222.mo11880e(m17038E2222222222222222222222222222222222);
                    return;
                default:
                    throw new C1852h1("Unrecognized codec identifier.");
            }
        }

        @RequiresNonNull({"output"})
        /* renamed from: i */
        public void m19391i() {
            C1914d c1914d = this.f8247T;
            if (c1914d != null) {
                c1914d.m19386a(this);
            }
        }

        /* renamed from: m */
        public void m19387m() {
            C1914d c1914d = this.f8247T;
            if (c1914d != null) {
                c1914d.m19385b();
            }
        }
    }

    /* renamed from: c.i.a.a.i2.i0.e$d */
    /* loaded from: classes.dex */
    public static final class C1914d {

        /* renamed from: a */
        private final byte[] f8279a = new byte[10];

        /* renamed from: b */
        private boolean f8280b;

        /* renamed from: c */
        private int f8281c;

        /* renamed from: d */
        private long f8282d;

        /* renamed from: e */
        private int f8283e;

        /* renamed from: f */
        private int f8284f;

        /* renamed from: g */
        private int f8285g;

        @RequiresNonNull({"#1.output"})
        /* renamed from: a */
        public void m19386a(C1913c c1913c) {
            if (this.f8281c > 0) {
                c1913c.f8251X.mo11875d(this.f8282d, this.f8283e, this.f8284f, this.f8285g, c1913c.f8262j);
                this.f8281c = 0;
            }
        }

        /* renamed from: b */
        public void m19385b() {
            this.f8280b = false;
            this.f8281c = 0;
        }

        @RequiresNonNull({"#1.output"})
        /* renamed from: c */
        public void m19384c(C1913c c1913c, long j, int i, int i2, int i3) {
            if (!this.f8280b) {
                return;
            }
            int i4 = this.f8281c;
            int i5 = i4 + 1;
            this.f8281c = i5;
            if (i4 == 0) {
                this.f8282d = j;
                this.f8283e = i;
                this.f8284f = 0;
            }
            this.f8284f += i2;
            this.f8285g = i3;
            if (i5 < 16) {
                return;
            }
            m19386a(c1913c);
        }

        /* renamed from: d */
        public void m19383d(AbstractC1928k abstractC1928k) {
            if (this.f8280b) {
                return;
            }
            abstractC1928k.mo18889o(this.f8279a, 0, 10);
            abstractC1928k.mo18892k();
            if (C1708l.m20095i(this.f8279a) == 0) {
                return;
            }
            this.f8280b = true;
        }
    }

    static {
        HashMap hashMap = new HashMap();
        hashMap.put("htc_video_rotA-000", 0);
        hashMap.put("htc_video_rotA-090", 90);
        hashMap.put("htc_video_rotA-180", 180);
        hashMap.put("htc_video_rotA-270", Integer.valueOf((int) SubsamplingScaleImageView.ORIENTATION_270));
        f8173f = Collections.unmodifiableMap(hashMap);
    }

    public C1910e() {
        this(0);
    }

    public C1910e(int i) {
        this(new C1905b(), i);
    }

    C1910e(AbstractC1909d abstractC1909d, int i) {
        this.f8223w = -1L;
        this.f8224x = -9223372036854775807L;
        this.f8225y = -9223372036854775807L;
        this.f8226z = -9223372036854775807L;
        this.f8179F = -1L;
        this.f8180G = -1L;
        this.f8181H = -9223372036854775807L;
        this.f8206g = abstractC1909d;
        abstractC1909d.mo19441b(new C1912b());
        this.f8210j = (i & 1) == 0;
        this.f8208h = new C1916g();
        this.f8209i = new SparseArray<>();
        this.f8213m = new C2437b0(4);
        this.f8214n = new C2437b0(ByteBuffer.allocate(4).putInt(-1).array());
        this.f8215o = new C2437b0(4);
        this.f8211k = new C2437b0(C2492z.f10516a);
        this.f8212l = new C2437b0(4);
        this.f8216p = new C2437b0();
        this.f8217q = new C2437b0();
        this.f8218r = new C2437b0(8);
        this.f8219s = new C2437b0();
        this.f8220t = new C2437b0();
        this.f8191R = new int[1];
    }

    /* renamed from: A */
    private boolean m19440A(C2059x c2059x, long j) {
        if (this.f8178E) {
            this.f8180G = j;
            c2059x.f9027a = this.f8179F;
            this.f8178E = false;
            return true;
        }
        if (this.f8175B) {
            long j2 = this.f8180G;
            if (j2 != -1) {
                c2059x.f9027a = j2;
                this.f8180G = -1L;
                return true;
            }
        }
        return false;
    }

    /* renamed from: B */
    private void m19439B(AbstractC1928k abstractC1928k, int i) {
        if (this.f8213m.m17602f() >= i) {
            return;
        }
        if (this.f8213m.m17606b() < i) {
            C2437b0 c2437b0 = this.f8213m;
            c2437b0.m17605c(Math.max(c2437b0.m17606b() * 2, i));
        }
        abstractC1928k.readFully(this.f8213m.m17604d(), this.f8213m.m17602f(), i - this.f8213m.m17602f());
        this.f8213m.m17610O(i);
    }

    /* renamed from: C */
    private void m19438C() {
        this.f8197X = 0;
        this.f8198Y = 0;
        this.f8199Z = 0;
        this.f8200a0 = false;
        this.f8201b0 = false;
        this.f8202c0 = false;
        this.f8203d0 = 0;
        this.f8204e0 = (byte) 0;
        this.f8205f0 = false;
        this.f8216p.m17613L(0);
    }

    /* renamed from: D */
    private long m19437D(long j) {
        long j2 = this.f8224x;
        if (j2 != -9223372036854775807L) {
            return C2476p0.m17438I0(j, j2, 1000L);
        }
        throw new C1852h1("Can't scale timecode prior to timecodeScale being set.");
    }

    /* renamed from: E */
    private static void m19436E(String str, long j, byte[] bArr) {
        byte[] m19416r;
        int i;
        str.hashCode();
        if (str.equals("S_TEXT/ASS")) {
            m19416r = m19416r(j, "%01d:%02d:%02d:%02d", 10000L);
            i = 21;
        } else if (!str.equals("S_TEXT/UTF8")) {
            throw new IllegalArgumentException();
        } else {
            m19416r = m19416r(j, "%02d:%02d:%02d,%03d", 1000L);
            i = 19;
        }
        System.arraycopy(m19416r, 0, bArr, i, m19416r.length);
    }

    @RequiresNonNull({"#2.output"})
    /* renamed from: H */
    private int m19433H(AbstractC1928k abstractC1928k, C1913c c1913c, int i) {
        int i2;
        if ("S_TEXT/UTF8".equals(c1913c.f8254b)) {
            m19432I(abstractC1928k, f8169b, i);
        } else if (!"S_TEXT/ASS".equals(c1913c.f8254b)) {
            AbstractC1867b0 abstractC1867b0 = c1913c.f8251X;
            boolean z = true;
            if (!this.f8200a0) {
                if (c1913c.f8260h) {
                    this.f8194U &= -1073741825;
                    int i3 = 128;
                    if (!this.f8201b0) {
                        abstractC1928k.readFully(this.f8213m.m17604d(), 0, 1);
                        this.f8197X++;
                        if ((this.f8213m.m17604d()[0] & 128) == 128) {
                            throw new C1852h1("Extension bit is set in signal byte");
                        }
                        this.f8204e0 = this.f8213m.m17604d()[0];
                        this.f8201b0 = true;
                    }
                    byte b = this.f8204e0;
                    if ((b & 1) == 1) {
                        boolean z2 = (b & 2) == 2;
                        this.f8194U |= 1073741824;
                        if (!this.f8205f0) {
                            abstractC1928k.readFully(this.f8218r.m17604d(), 0, 8);
                            this.f8197X += 8;
                            this.f8205f0 = true;
                            byte[] m17604d = this.f8213m.m17604d();
                            if (!z2) {
                                i3 = 0;
                            }
                            m17604d[0] = (byte) (i3 | 8);
                            this.f8213m.m17609P(0);
                            abstractC1867b0.mo11879f(this.f8213m, 1, 1);
                            this.f8198Y++;
                            this.f8218r.m17609P(0);
                            abstractC1867b0.mo11879f(this.f8218r, 8, 1);
                            this.f8198Y += 8;
                        }
                        if (z2) {
                            if (!this.f8202c0) {
                                abstractC1928k.readFully(this.f8213m.m17604d(), 0, 1);
                                this.f8197X++;
                                this.f8213m.m17609P(0);
                                this.f8203d0 = this.f8213m.m17621D();
                                this.f8202c0 = true;
                            }
                            int i4 = this.f8203d0 * 4;
                            this.f8213m.m17613L(i4);
                            abstractC1928k.readFully(this.f8213m.m17604d(), 0, i4);
                            this.f8197X += i4;
                            short s = (short) ((this.f8203d0 / 2) + 1);
                            int i5 = (s * 6) + 2;
                            ByteBuffer byteBuffer = this.f8221u;
                            if (byteBuffer == null || byteBuffer.capacity() < i5) {
                                this.f8221u = ByteBuffer.allocate(i5);
                            }
                            this.f8221u.position(0);
                            this.f8221u.putShort(s);
                            int i6 = 0;
                            int i7 = 0;
                            while (true) {
                                i2 = this.f8203d0;
                                if (i6 >= i2) {
                                    break;
                                }
                                int m17617H = this.f8213m.m17617H();
                                if (i6 % 2 == 0) {
                                    this.f8221u.putShort((short) (m17617H - i7));
                                } else {
                                    this.f8221u.putInt(m17617H - i7);
                                }
                                i6++;
                                i7 = m17617H;
                            }
                            int i8 = (i - this.f8197X) - i7;
                            int i9 = i2 % 2;
                            ByteBuffer byteBuffer2 = this.f8221u;
                            if (i9 == 1) {
                                byteBuffer2.putInt(i8);
                            } else {
                                byteBuffer2.putShort((short) i8);
                                this.f8221u.putInt(0);
                            }
                            this.f8219s.m17611N(this.f8221u.array(), i5);
                            abstractC1867b0.mo11879f(this.f8219s, i5, 1);
                            this.f8198Y += i5;
                        }
                    }
                } else {
                    byte[] bArr = c1913c.f8261i;
                    if (bArr != null) {
                        this.f8216p.m17611N(bArr, bArr.length);
                    }
                }
                if (c1913c.f8258f > 0) {
                    this.f8194U |= 268435456;
                    this.f8220t.m17613L(0);
                    this.f8213m.m17613L(4);
                    this.f8213m.m17604d()[0] = (byte) ((i >> 24) & 255);
                    this.f8213m.m17604d()[1] = (byte) ((i >> 16) & 255);
                    this.f8213m.m17604d()[2] = (byte) ((i >> 8) & 255);
                    this.f8213m.m17604d()[3] = (byte) (i & 255);
                    abstractC1867b0.mo11879f(this.f8213m, 4, 2);
                    this.f8198Y += 4;
                }
                this.f8200a0 = true;
            }
            int m17602f = i + this.f8216p.m17602f();
            if (!"V_MPEG4/ISO/AVC".equals(c1913c.f8254b) && !"V_MPEGH/ISO/HEVC".equals(c1913c.f8254b)) {
                if (c1913c.f8247T != null) {
                    if (this.f8216p.m17602f() != 0) {
                        z = false;
                    }
                    C2445f.m17559f(z);
                    c1913c.f8247T.m19383d(abstractC1928k);
                }
                while (true) {
                    int i10 = this.f8197X;
                    if (i10 >= m17602f) {
                        break;
                    }
                    int m19431J = m19431J(abstractC1928k, abstractC1867b0, m17602f - i10);
                    this.f8197X += m19431J;
                    this.f8198Y += m19431J;
                }
            } else {
                byte[] m17604d2 = this.f8212l.m17604d();
                m17604d2[0] = 0;
                m17604d2[1] = 0;
                m17604d2[2] = 0;
                int i11 = c1913c.f8252Y;
                int i12 = 4 - i11;
                while (this.f8197X < m17602f) {
                    int i13 = this.f8199Z;
                    if (i13 == 0) {
                        m19430K(abstractC1928k, m17604d2, i12, i11);
                        this.f8197X += i11;
                        this.f8212l.m17609P(0);
                        this.f8199Z = this.f8212l.m17617H();
                        this.f8211k.m17609P(0);
                        abstractC1867b0.mo11881c(this.f8211k, 4);
                        this.f8198Y += 4;
                    } else {
                        int m19431J2 = m19431J(abstractC1928k, abstractC1867b0, i13);
                        this.f8197X += m19431J2;
                        this.f8198Y += m19431J2;
                        this.f8199Z -= m19431J2;
                    }
                }
            }
            if ("A_VORBIS".equals(c1913c.f8254b)) {
                this.f8214n.m17609P(0);
                abstractC1867b0.mo11881c(this.f8214n, 4);
                this.f8198Y += 4;
            }
            return m19418p();
        } else {
            m19432I(abstractC1928k, f8171d, i);
        }
        return m19418p();
    }

    /* renamed from: I */
    private void m19432I(AbstractC1928k abstractC1928k, byte[] bArr, int i) {
        int length = bArr.length + i;
        if (this.f8217q.m17606b() < length) {
            this.f8217q.m17612M(Arrays.copyOf(bArr, length + i));
        } else {
            System.arraycopy(bArr, 0, this.f8217q.m17604d(), 0, bArr.length);
        }
        abstractC1928k.readFully(this.f8217q.m17604d(), bArr.length, i);
        this.f8217q.m17609P(0);
        this.f8217q.m17610O(length);
    }

    /* renamed from: J */
    private int m19431J(AbstractC1928k abstractC1928k, AbstractC1867b0 abstractC1867b0, int i) {
        int m17607a = this.f8216p.m17607a();
        if (m17607a > 0) {
            int min = Math.min(i, m17607a);
            abstractC1867b0.mo11881c(this.f8216p, min);
            return min;
        }
        return abstractC1867b0.mo11882b(abstractC1928k, i, false);
    }

    /* renamed from: K */
    private void m19430K(AbstractC1928k abstractC1928k, byte[] bArr, int i, int i2) {
        int min = Math.min(i2, this.f8216p.m17607a());
        abstractC1928k.readFully(bArr, i + min, i2 - min);
        if (min > 0) {
            this.f8216p.m17598j(bArr, i, min);
        }
    }

    @EnsuresNonNull({"cueTimesUs", "cueClusterPositions"})
    /* renamed from: h */
    private void m19426h(int i) {
        if (this.f8182I == null || this.f8183J == null) {
            StringBuilder sb = new StringBuilder(37);
            sb.append("Element ");
            sb.append(i);
            sb.append(" must be in a Cues");
            throw new C1852h1(sb.toString());
        }
    }

    @EnsuresNonNull({"currentTrack"})
    /* renamed from: i */
    private void m19425i(int i) {
        if (this.f8174A != null) {
            return;
        }
        StringBuilder sb = new StringBuilder(43);
        sb.append("Element ");
        sb.append(i);
        sb.append(" must be in a TrackEntry");
        throw new C1852h1(sb.toString());
    }

    @EnsuresNonNull({"extractorOutput"})
    /* renamed from: j */
    private void m19424j() {
        C2445f.m17557h(this.f8207g0);
    }

    /* renamed from: l */
    private AbstractC2060y m19422l(C2486v c2486v, C2486v c2486v2) {
        int i;
        if (this.f8223w == -1 || this.f8226z == -9223372036854775807L || c2486v == null || c2486v.m17292c() == 0 || c2486v2 == null || c2486v2.m17292c() != c2486v.m17292c()) {
            return new AbstractC2060y.C2062b(this.f8226z);
        }
        int m17292c = c2486v.m17292c();
        int[] iArr = new int[m17292c];
        long[] jArr = new long[m17292c];
        long[] jArr2 = new long[m17292c];
        long[] jArr3 = new long[m17292c];
        int i2 = 0;
        for (int i3 = 0; i3 < m17292c; i3++) {
            jArr3[i3] = c2486v.m17293b(i3);
            jArr[i3] = this.f8223w + c2486v2.m17293b(i3);
        }
        while (true) {
            i = m17292c - 1;
            if (i2 >= i) {
                break;
            }
            int i4 = i2 + 1;
            iArr[i2] = (int) (jArr[i4] - jArr[i2]);
            jArr2[i2] = jArr3[i4] - jArr3[i2];
            i2 = i4;
        }
        iArr[i] = (int) ((this.f8223w + this.f8222v) - jArr[i]);
        jArr2[i] = this.f8226z - jArr3[i];
        long j = jArr2[i];
        if (j <= 0) {
            StringBuilder sb = new StringBuilder(72);
            sb.append("Discarding last cue point with unexpected duration: ");
            sb.append(j);
            C2485u.m17296h("MatroskaExtractor", sb.toString());
            iArr = Arrays.copyOf(iArr, i);
            jArr = Arrays.copyOf(jArr, i);
            jArr2 = Arrays.copyOf(jArr2, i);
            jArr3 = Arrays.copyOf(jArr3, i);
        }
        return new C1877e(iArr, jArr, jArr2, jArr3);
    }

    @RequiresNonNull({"#1.output"})
    /* renamed from: m */
    private void m19421m(C1913c c1913c, long j, int i, int i2, int i3) {
        String str;
        C1914d c1914d = c1913c.f8247T;
        if (c1914d != null) {
            c1914d.m19384c(c1913c, j, i, i2, i3);
        } else {
            if ("S_TEXT/UTF8".equals(c1913c.f8254b) || "S_TEXT/ASS".equals(c1913c.f8254b)) {
                if (this.f8190Q > 1) {
                    str = "Skipping subtitle sample in laced block.";
                } else {
                    long j2 = this.f8188O;
                    if (j2 == -9223372036854775807L) {
                        str = "Skipping subtitle sample with no duration.";
                    } else {
                        m19436E(c1913c.f8254b, j2, this.f8217q.m17604d());
                        int m17603e = this.f8217q.m17603e();
                        while (true) {
                            if (m17603e >= this.f8217q.m17602f()) {
                                break;
                            } else if (this.f8217q.m17604d()[m17603e] == 0) {
                                this.f8217q.m17610O(m17603e);
                                break;
                            } else {
                                m17603e++;
                            }
                        }
                        AbstractC1867b0 abstractC1867b0 = c1913c.f8251X;
                        C2437b0 c2437b0 = this.f8217q;
                        abstractC1867b0.mo11881c(c2437b0, c2437b0.m17602f());
                        i2 += this.f8217q.m17602f();
                    }
                }
                C2485u.m17296h("MatroskaExtractor", str);
            }
            if ((268435456 & i) != 0) {
                if (this.f8190Q > 1) {
                    i &= -268435457;
                } else {
                    int m17602f = this.f8220t.m17602f();
                    c1913c.f8251X.mo11879f(this.f8220t, m17602f, 2);
                    i2 += m17602f;
                }
            }
            c1913c.f8251X.mo11875d(j, i, i2, i3, c1913c.f8262j);
        }
        this.f8185L = true;
    }

    /* renamed from: o */
    private static int[] m19419o(int[] iArr, int i) {
        return iArr == null ? new int[i] : iArr.length >= i ? iArr : new int[Math.max(iArr.length * 2, i)];
    }

    /* renamed from: p */
    private int m19418p() {
        int i = this.f8198Y;
        m19438C();
        return i;
    }

    /* renamed from: r */
    private static byte[] m19416r(long j, String str, long j2) {
        C2445f.m17564a(j != -9223372036854775807L);
        int i = (int) (j / 3600000000L);
        long j3 = j - ((i * 3600) * 1000000);
        int i2 = (int) (j3 / 60000000);
        long j4 = j3 - ((i2 * 60) * 1000000);
        int i3 = (int) (j4 / 1000000);
        return C2476p0.m17384j0(String.format(Locale.US, str, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf((int) ((j4 - (i3 * 1000000)) / j2))));
    }

    /* renamed from: s */
    private C1913c m19415s(int i) {
        m19425i(i);
        return this.f8174A;
    }

    /* renamed from: x */
    private static boolean m19410x(String str) {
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
    public static /* synthetic */ AbstractC1917j[] m19408z() {
        return new AbstractC1917j[]{new C1910e()};
    }

    /* renamed from: F */
    protected void m19435F(int i, long j, long j2) {
        m19424j();
        if (i == 160) {
            this.f8196W = false;
        } else if (i == 174) {
            this.f8174A = new C1913c();
        } else if (i == 187) {
            this.f8184K = false;
        } else if (i == 19899) {
            this.f8176C = -1;
            this.f8177D = -1L;
        } else if (i == 20533) {
            m19415s(i).f8260h = true;
        } else if (i == 21968) {
            m19415s(i).f8276x = true;
        } else if (i == 408125543) {
            long j3 = this.f8223w;
            if (j3 != -1 && j3 != j) {
                throw new C1852h1("Multiple Segment elements not supported");
            }
            this.f8223w = j;
            this.f8222v = j2;
        } else if (i == 475249515) {
            this.f8182I = new C2486v();
            this.f8183J = new C2486v();
        } else if (i != 524531317 || this.f8175B) {
        } else {
            if (this.f8210j && this.f8179F != -1) {
                this.f8178E = true;
                return;
            }
            this.f8207g0.mo11902i(new AbstractC2060y.C2062b(this.f8226z));
            this.f8175B = true;
        }
    }

    /* renamed from: G */
    protected void m19434G(int i, String str) {
        if (i == 134) {
            m19415s(i).f8254b = str;
        } else if (i != 17026) {
            if (i == 21358) {
                m19415s(i).f8253a = str;
            } else if (i != 2274716) {
            } else {
                m19415s(i).f8250W = str;
            }
        } else if ("webm".equals(str) || "matroska".equals(str)) {
        } else {
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 22);
            sb.append("DocType ");
            sb.append(str);
            sb.append(" not supported");
            throw new C1852h1(sb.toString());
        }
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1917j
    /* renamed from: b */
    public final void mo11861b(AbstractC1962l abstractC1962l) {
        this.f8207g0 = abstractC1962l;
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1917j
    /* renamed from: c */
    public void mo11860c(long j, long j2) {
        this.f8181H = -9223372036854775807L;
        this.f8186M = 0;
        this.f8206g.reset();
        this.f8208h.m19376e();
        m19438C();
        for (int i = 0; i < this.f8209i.size(); i++) {
            this.f8209i.valueAt(i).m19387m();
        }
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1917j
    /* renamed from: e */
    public final boolean mo11858e(AbstractC1928k abstractC1928k) {
        return new C1915f().m19381b(abstractC1928k);
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1917j
    /* renamed from: g */
    public final int mo11857g(AbstractC1928k abstractC1928k, C2059x c2059x) {
        this.f8185L = false;
        boolean z = true;
        while (z && !this.f8185L) {
            z = this.f8206g.mo19442a(abstractC1928k);
            if (z && m19440A(c2059x, abstractC1928k.getPosition())) {
                return 1;
            }
        }
        if (!z) {
            for (int i = 0; i < this.f8209i.size(); i++) {
                C1913c valueAt = this.f8209i.valueAt(i);
                valueAt.m19395e();
                valueAt.m19391i();
            }
            return -1;
        }
        return 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:104:0x0231, code lost:
        throw new p063c.p118i.p119a.p120a.C1852h1("EBML lacing sample size out of range.");
     */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected void m19423k(int i, int i2, AbstractC1928k abstractC1928k) {
        int i3;
        int i4;
        int[] iArr;
        if (i != 161 && i != 163) {
            if (i == 165) {
                if (this.f8186M != 2) {
                    return;
                }
                m19412v(this.f8209i.get(this.f8192S), this.f8195V, abstractC1928k, i2);
                return;
            } else if (i == 16877) {
                m19413u(m19415s(i), abstractC1928k, i2);
                return;
            } else if (i == 16981) {
                m19425i(i);
                byte[] bArr = new byte[i2];
                this.f8174A.f8261i = bArr;
                abstractC1928k.readFully(bArr, 0, i2);
                return;
            } else if (i == 18402) {
                byte[] bArr2 = new byte[i2];
                abstractC1928k.readFully(bArr2, 0, i2);
                m19415s(i).f8262j = new AbstractC1867b0.C1868a(1, bArr2, 0, 0);
                return;
            } else if (i == 21419) {
                Arrays.fill(this.f8215o.m17604d(), (byte) 0);
                abstractC1928k.readFully(this.f8215o.m17604d(), 4 - i2, i2);
                this.f8215o.m17609P(0);
                this.f8176C = (int) this.f8215o.m17619F();
                return;
            } else if (i == 25506) {
                m19425i(i);
                byte[] bArr3 = new byte[i2];
                this.f8174A.f8263k = bArr3;
                abstractC1928k.readFully(bArr3, 0, i2);
                return;
            } else if (i != 30322) {
                StringBuilder sb = new StringBuilder(26);
                sb.append("Unexpected id: ");
                sb.append(i);
                throw new C1852h1(sb.toString());
            } else {
                m19425i(i);
                byte[] bArr4 = new byte[i2];
                this.f8174A.f8274v = bArr4;
                abstractC1928k.readFully(bArr4, 0, i2);
                return;
            }
        }
        if (this.f8186M == 0) {
            this.f8192S = (int) this.f8208h.m19377d(abstractC1928k, false, true, 8);
            this.f8193T = this.f8208h.m19379b();
            this.f8188O = -9223372036854775807L;
            this.f8186M = 1;
            this.f8213m.m17613L(0);
        }
        C1913c c1913c = this.f8209i.get(this.f8192S);
        if (c1913c == null) {
            abstractC1928k.mo18891l(i2 - this.f8193T);
            this.f8186M = 0;
            return;
        }
        c1913c.m19395e();
        if (this.f8186M == 1) {
            m19439B(abstractC1928k, 3);
            int i5 = (this.f8213m.m17604d()[2] & 6) >> 1;
            if (i5 == 0) {
                this.f8190Q = 1;
                int[] m19419o = m19419o(this.f8191R, 1);
                this.f8191R = m19419o;
                m19419o[0] = (i2 - this.f8193T) - 3;
            } else {
                int i6 = 4;
                m19439B(abstractC1928k, 4);
                int i7 = (this.f8213m.m17604d()[3] & 255) + 1;
                this.f8190Q = i7;
                int[] m19419o2 = m19419o(this.f8191R, i7);
                this.f8191R = m19419o2;
                if (i5 == 2) {
                    int i8 = this.f8190Q;
                    Arrays.fill(m19419o2, 0, i8, ((i2 - this.f8193T) - 4) / i8);
                } else if (i5 == 1) {
                    int i9 = 0;
                    int i10 = 0;
                    while (true) {
                        i3 = this.f8190Q;
                        if (i9 >= i3 - 1) {
                            break;
                        }
                        this.f8191R[i9] = 0;
                        do {
                            i6++;
                            m19439B(abstractC1928k, i6);
                            i4 = this.f8213m.m17604d()[i6 - 1] & 255;
                            iArr = this.f8191R;
                            iArr[i9] = iArr[i9] + i4;
                        } while (i4 == 255);
                        i10 += iArr[i9];
                        i9++;
                    }
                    this.f8191R[i3 - 1] = ((i2 - this.f8193T) - i6) - i10;
                } else if (i5 != 3) {
                    StringBuilder sb2 = new StringBuilder(36);
                    sb2.append("Unexpected lacing value: ");
                    sb2.append(i5);
                    throw new C1852h1(sb2.toString());
                } else {
                    int i11 = 0;
                    int i12 = 0;
                    while (true) {
                        int i13 = this.f8190Q;
                        if (i11 >= i13 - 1) {
                            this.f8191R[i13 - 1] = ((i2 - this.f8193T) - i6) - i12;
                            break;
                        }
                        this.f8191R[i11] = 0;
                        i6++;
                        m19439B(abstractC1928k, i6);
                        int i14 = i6 - 1;
                        if (this.f8213m.m17604d()[i14] == 0) {
                            throw new C1852h1("No valid varint length mask found");
                        }
                        long j = 0;
                        int i15 = 0;
                        while (true) {
                            if (i15 >= 8) {
                                break;
                            }
                            int i16 = 1 << (7 - i15);
                            if ((this.f8213m.m17604d()[i14] & i16) != 0) {
                                i6 += i15;
                                m19439B(abstractC1928k, i6);
                                long j2 = (~i16) & this.f8213m.m17604d()[i14] & 255;
                                int i17 = i14 + 1;
                                while (true) {
                                    j = j2;
                                    if (i17 >= i6) {
                                        break;
                                    }
                                    j2 = (this.f8213m.m17604d()[i17] & 255) | (j << 8);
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
                        int[] iArr2 = this.f8191R;
                        if (i11 != 0) {
                            i18 += iArr2[i11 - 1];
                        }
                        iArr2[i11] = i18;
                        i12 += iArr2[i11];
                        i11++;
                    }
                }
            }
            this.f8187N = this.f8181H + m19437D((this.f8213m.m17604d()[0] << 8) | (this.f8213m.m17604d()[1] & 255));
            this.f8194U = (c1913c.f8256d == 2 || (i == 163 && (this.f8213m.m17604d()[2] & 128) == 128)) ? 1 : 0;
            this.f8186M = 2;
            this.f8189P = 0;
        }
        if (i == 163) {
            while (true) {
                int i19 = this.f8189P;
                if (i19 >= this.f8190Q) {
                    this.f8186M = 0;
                    return;
                } else {
                    m19421m(c1913c, ((this.f8189P * c1913c.f8257e) / IjkMediaCodecInfo.RANK_MAX) + this.f8187N, this.f8194U, m19433H(abstractC1928k, c1913c, this.f8191R[i19]), 0);
                    this.f8189P++;
                }
            }
        } else {
            while (true) {
                int i20 = this.f8189P;
                if (i20 >= this.f8190Q) {
                    return;
                }
                int[] iArr3 = this.f8191R;
                iArr3[i20] = m19433H(abstractC1928k, c1913c, iArr3[i20]);
                this.f8189P++;
            }
        }
    }

    /* renamed from: n */
    protected void m19420n(int i) {
        m19424j();
        if (i == 160) {
            if (this.f8186M != 2) {
                return;
            }
            int i2 = 0;
            for (int i3 = 0; i3 < this.f8190Q; i3++) {
                i2 += this.f8191R[i3];
            }
            C1913c c1913c = this.f8209i.get(this.f8192S);
            c1913c.m19395e();
            for (int i4 = 0; i4 < this.f8190Q; i4++) {
                long j = ((c1913c.f8257e * i4) / IjkMediaCodecInfo.RANK_MAX) + this.f8187N;
                int i5 = this.f8194U;
                if (i4 == 0 && !this.f8196W) {
                    i5 |= 1;
                }
                int i6 = this.f8191R[i4];
                i2 -= i6;
                m19421m(c1913c, j, i5, i6, i2);
            }
            this.f8186M = 0;
        } else if (i == 174) {
            C1913c c1913c2 = (C1913c) C2445f.m17557h(this.f8174A);
            String str = c1913c2.f8254b;
            if (str == null) {
                throw new C1852h1("CodecId is missing in TrackEntry element");
            }
            if (m19410x(str)) {
                c1913c2.m19392h(this.f8207g0, c1913c2.f8255c);
                this.f8209i.put(c1913c2.f8255c, c1913c2);
            }
            this.f8174A = null;
        } else if (i == 19899) {
            int i7 = this.f8176C;
            if (i7 != -1) {
                long j2 = this.f8177D;
                if (j2 != -1) {
                    if (i7 != 475249515) {
                        return;
                    }
                    this.f8179F = j2;
                    return;
                }
            }
            throw new C1852h1("Mandatory element SeekID or SeekPosition not found");
        } else if (i == 25152) {
            m19425i(i);
            C1913c c1913c3 = this.f8174A;
            if (!c1913c3.f8260h) {
                return;
            }
            if (c1913c3.f8262j == null) {
                throw new C1852h1("Encrypted Track found but ContentEncKeyID was not found");
            }
            c1913c3.f8264l = new C1836t(new C1836t.C1838b(C1856i0.f7949a, "video/webm", this.f8174A.f8262j.f7998b));
        } else if (i == 28032) {
            m19425i(i);
            C1913c c1913c4 = this.f8174A;
            if (c1913c4.f8260h && c1913c4.f8261i != null) {
                throw new C1852h1("Combining encryption and compression is not supported");
            }
        } else if (i == 357149030) {
            if (this.f8224x == -9223372036854775807L) {
                this.f8224x = 1000000L;
            }
            long j3 = this.f8225y;
            if (j3 == -9223372036854775807L) {
                return;
            }
            this.f8226z = m19437D(j3);
        } else if (i == 374648427) {
            if (this.f8209i.size() == 0) {
                throw new C1852h1("No valid tracks were found");
            }
            this.f8207g0.mo11894o();
        } else if (i == 475249515) {
            if (!this.f8175B) {
                this.f8207g0.mo11902i(m19422l(this.f8182I, this.f8183J));
                this.f8175B = true;
            }
            this.f8182I = null;
            this.f8183J = null;
        }
    }

    /* renamed from: q */
    protected void m19417q(int i, double d) {
        if (i == 181) {
            m19415s(i).f8244Q = (int) d;
        } else if (i == 17545) {
            this.f8225y = (long) d;
        } else {
            switch (i) {
                case 21969:
                    m19415s(i).f8231D = (float) d;
                    return;
                case 21970:
                    m19415s(i).f8232E = (float) d;
                    return;
                case 21971:
                    m19415s(i).f8233F = (float) d;
                    return;
                case 21972:
                    m19415s(i).f8234G = (float) d;
                    return;
                case 21973:
                    m19415s(i).f8235H = (float) d;
                    return;
                case 21974:
                    m19415s(i).f8236I = (float) d;
                    return;
                case 21975:
                    m19415s(i).f8237J = (float) d;
                    return;
                case 21976:
                    m19415s(i).f8238K = (float) d;
                    return;
                case 21977:
                    m19415s(i).f8239L = (float) d;
                    return;
                case 21978:
                    m19415s(i).f8240M = (float) d;
                    return;
                default:
                    switch (i) {
                        case 30323:
                            m19415s(i).f8271s = (float) d;
                            return;
                        case 30324:
                            m19415s(i).f8272t = (float) d;
                            return;
                        case 30325:
                            m19415s(i).f8273u = (float) d;
                            return;
                        default:
                            return;
                    }
            }
        }
    }

    @Override // p063c.p118i.p119a.p120a.p129i2.AbstractC1917j
    public final void release() {
    }

    /* renamed from: t */
    protected int m19414t(int i) {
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
    protected void m19413u(C1913c c1913c, AbstractC1928k abstractC1928k, int i) {
        if (c1913c.f8259g != 1685485123 && c1913c.f8259g != 1685480259) {
            abstractC1928k.mo18891l(i);
            return;
        }
        byte[] bArr = new byte[i];
        c1913c.f8241N = bArr;
        abstractC1928k.readFully(bArr, 0, i);
    }

    /* renamed from: v */
    protected void m19412v(C1913c c1913c, int i, AbstractC1928k abstractC1928k, int i2) {
        if (i != 4 || !"V_VP9".equals(c1913c.f8254b)) {
            abstractC1928k.mo18891l(i2);
            return;
        }
        this.f8220t.m17613L(i2);
        abstractC1928k.readFully(this.f8220t.m17604d(), 0, i2);
    }

    /* renamed from: w */
    protected void m19411w(int i, long j) {
        if (i == 20529) {
            if (j == 0) {
                return;
            }
            StringBuilder sb = new StringBuilder(55);
            sb.append("ContentEncodingOrder ");
            sb.append(j);
            sb.append(" not supported");
            throw new C1852h1(sb.toString());
        } else if (i == 20530) {
            if (j == 1) {
                return;
            }
            StringBuilder sb2 = new StringBuilder(55);
            sb2.append("ContentEncodingScope ");
            sb2.append(j);
            sb2.append(" not supported");
            throw new C1852h1(sb2.toString());
        } else {
            boolean z = false;
            switch (i) {
                case PatchStatus.CODE_LOAD_LIB_UNDEFINED /* 131 */:
                    m19415s(i).f8256d = (int) j;
                    return;
                case PatchStatus.CODE_LOAD_LIB_INJECT /* 136 */:
                    C1913c m19415s = m19415s(i);
                    if (j == 1) {
                        z = true;
                    }
                    m19415s.f8249V = z;
                    return;
                case 155:
                    this.f8188O = m19437D(j);
                    return;
                case 159:
                    m19415s(i).f8242O = (int) j;
                    return;
                case 176:
                    m19415s(i).f8265m = (int) j;
                    return;
                case 179:
                    m19426h(i);
                    this.f8182I.m17294a(m19437D(j));
                    return;
                case NormalCmdFactory.TASK_RESTART /* 186 */:
                    m19415s(i).f8266n = (int) j;
                    return;
                case 215:
                    m19415s(i).f8255c = (int) j;
                    return;
                case 231:
                    this.f8181H = m19437D(j);
                    return;
                case 238:
                    this.f8195V = (int) j;
                    return;
                case 241:
                    if (this.f8184K) {
                        return;
                    }
                    m19426h(i);
                    this.f8183J.m17294a(j);
                    this.f8184K = true;
                    return;
                case 251:
                    this.f8196W = true;
                    return;
                case 16871:
                    m19415s(i).f8259g = (int) j;
                    return;
                case 16980:
                    if (j == 3) {
                        return;
                    }
                    StringBuilder sb3 = new StringBuilder(50);
                    sb3.append("ContentCompAlgo ");
                    sb3.append(j);
                    sb3.append(" not supported");
                    throw new C1852h1(sb3.toString());
                case 17029:
                    if (j >= 1 && j <= 2) {
                        return;
                    }
                    StringBuilder sb4 = new StringBuilder(53);
                    sb4.append("DocTypeReadVersion ");
                    sb4.append(j);
                    sb4.append(" not supported");
                    throw new C1852h1(sb4.toString());
                case 17143:
                    if (j == 1) {
                        return;
                    }
                    StringBuilder sb5 = new StringBuilder(50);
                    sb5.append("EBMLReadVersion ");
                    sb5.append(j);
                    sb5.append(" not supported");
                    throw new C1852h1(sb5.toString());
                case 18401:
                    if (j == 5) {
                        return;
                    }
                    StringBuilder sb6 = new StringBuilder(49);
                    sb6.append("ContentEncAlgo ");
                    sb6.append(j);
                    sb6.append(" not supported");
                    throw new C1852h1(sb6.toString());
                case 18408:
                    if (j == 1) {
                        return;
                    }
                    StringBuilder sb7 = new StringBuilder(56);
                    sb7.append("AESSettingsCipherMode ");
                    sb7.append(j);
                    sb7.append(" not supported");
                    throw new C1852h1(sb7.toString());
                case 21420:
                    this.f8177D = j + this.f8223w;
                    return;
                case 21432:
                    int i2 = (int) j;
                    m19425i(i);
                    if (i2 == 0) {
                        this.f8174A.f8275w = 0;
                        return;
                    } else if (i2 == 1) {
                        this.f8174A.f8275w = 2;
                        return;
                    } else if (i2 == 3) {
                        this.f8174A.f8275w = 1;
                        return;
                    } else if (i2 != 15) {
                        return;
                    } else {
                        this.f8174A.f8275w = 3;
                        return;
                    }
                case 21680:
                    m19415s(i).f8267o = (int) j;
                    return;
                case 21682:
                    m19415s(i).f8269q = (int) j;
                    return;
                case 21690:
                    m19415s(i).f8268p = (int) j;
                    return;
                case 21930:
                    C1913c m19415s2 = m19415s(i);
                    if (j == 1) {
                        z = true;
                    }
                    m19415s2.f8248U = z;
                    return;
                case 21998:
                    m19415s(i).f8258f = (int) j;
                    return;
                case 22186:
                    m19415s(i).f8245R = j;
                    return;
                case 22203:
                    m19415s(i).f8246S = j;
                    return;
                case 25188:
                    m19415s(i).f8243P = (int) j;
                    return;
                case 30321:
                    m19425i(i);
                    int i3 = (int) j;
                    if (i3 == 0) {
                        this.f8174A.f8270r = 0;
                        return;
                    } else if (i3 == 1) {
                        this.f8174A.f8270r = 1;
                        return;
                    } else if (i3 == 2) {
                        this.f8174A.f8270r = 2;
                        return;
                    } else if (i3 != 3) {
                        return;
                    } else {
                        this.f8174A.f8270r = 3;
                        return;
                    }
                case 2352003:
                    m19415s(i).f8257e = (int) j;
                    return;
                case 2807729:
                    this.f8224x = j;
                    return;
                default:
                    switch (i) {
                        case 21945:
                            m19425i(i);
                            int i4 = (int) j;
                            if (i4 == 1) {
                                this.f8174A.f8228A = 2;
                                return;
                            } else if (i4 != 2) {
                                return;
                            } else {
                                this.f8174A.f8228A = 1;
                                return;
                            }
                        case 21946:
                            m19425i(i);
                            int i5 = (int) j;
                            if (i5 != 1) {
                                if (i5 == 16) {
                                    this.f8174A.f8278z = 6;
                                    return;
                                } else if (i5 == 18) {
                                    this.f8174A.f8278z = 7;
                                    return;
                                } else if (i5 != 6 && i5 != 7) {
                                    return;
                                }
                            }
                            this.f8174A.f8278z = 3;
                            return;
                        case 21947:
                            m19425i(i);
                            C1913c c1913c = this.f8174A;
                            c1913c.f8276x = true;
                            int i6 = (int) j;
                            if (i6 == 1) {
                                c1913c.f8277y = 1;
                                return;
                            } else if (i6 == 9) {
                                c1913c.f8277y = 6;
                                return;
                            } else if (i6 != 4 && i6 != 5 && i6 != 6 && i6 != 7) {
                                return;
                            } else {
                                c1913c.f8277y = 2;
                                return;
                            }
                        case 21948:
                            m19415s(i).f8229B = (int) j;
                            return;
                        case 21949:
                            m19415s(i).f8230C = (int) j;
                            return;
                        default:
                            return;
                    }
            }
        }
    }

    /* renamed from: y */
    protected boolean m19409y(int i) {
        return i == 357149030 || i == 524531317 || i == 475249515 || i == 374648427;
    }
}
