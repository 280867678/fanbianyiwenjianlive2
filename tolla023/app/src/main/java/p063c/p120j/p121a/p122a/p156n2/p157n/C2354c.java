package p063c.p120j.p121a.p122a.p156n2.p157n;

import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import com.arialyy.aria.core.listener.ISchedulers;
import com.p385uc.crashsdk.export.CrashStatKey;
import com.umeng.analytics.pro.C6879cb;
import com.umeng.analytics.pro.C6922o;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p063c.p120j.p121a.p122a.p156n2.AbstractC2343f;
import p063c.p120j.p121a.p122a.p156n2.AbstractC2349k;
import p063c.p120j.p121a.p122a.p156n2.C2338c;
import p063c.p120j.p121a.p122a.p156n2.C2348j;
import p063c.p120j.p121a.p122a.p167p2.C2461b0;
import p063c.p120j.p121a.p122a.p167p2.C2469f;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;
import p063c.p120j.p121a.p122a.p167p2.C2509u;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: c.j.a.a.n2.n.c */
/* loaded from: classes.dex */
public final class C2354c extends AbstractC2361e {

    /* renamed from: g */
    private static final int[] f9895g = {11, 1, 3, 12, 14, 5, 7, 9};

    /* renamed from: h */
    private static final int[] f9896h = {0, 4, 8, 12, 16, 20, 24, 28};

    /* renamed from: i */
    private static final int[] f9897i = {-1, -16711936, -16776961, -16711681, -65536, -256, -65281};

    /* renamed from: j */
    private static final int[] f9898j = {32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 225, 43, 44, 45, 46, 47, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, 62, 63, 64, 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 91, 233, 93, 237, 243, 250, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 231, 247, ISchedulers.IS_SUB_TASK, 241, 9632};

    /* renamed from: k */
    private static final int[] f9899k = {174, 176, 189, 191, 8482, 162, ISchedulers.SUB_STOP, 9834, 224, 32, 232, 226, 234, 238, IjkMediaMeta.f32097x603ddd05, 251};

    /* renamed from: l */
    private static final int[] f9900l = {193, CrashStatKey.LOG_UPLOAD_ENCRYPT_COUNT, 211, 218, 220, 252, 8216, 161, 42, 39, C6922o.C6924a.f27507B, 169, 8480, 8226, 8220, 8221, 192, 194, 199, 200, 202, 203, 235, 206, 207, 239, 212, 217, 249, 219, 171, 187};

    /* renamed from: m */
    private static final int[] f9901m = {195, 227, 205, 204, 236, ISchedulers.IS_M3U8_PEER, 242, 213, 245, 123, 125, 92, 94, 95, 124, 126, 196, 228, 214, 246, 223, ISchedulers.SUB_FAIL, ISchedulers.SUB_CANCEL, 9474, 197, 229, 216, 248, 9484, 9488, 9492, 9496};

    /* renamed from: n */
    private static final boolean[] f9902n = {false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false};

    /* renamed from: A */
    private boolean f9903A;

    /* renamed from: B */
    private byte f9904B;

    /* renamed from: C */
    private byte f9905C;

    /* renamed from: E */
    private boolean f9907E;

    /* renamed from: F */
    private long f9908F;

    /* renamed from: p */
    private final int f9910p;

    /* renamed from: q */
    private final int f9911q;

    /* renamed from: r */
    private final int f9912r;

    /* renamed from: s */
    private final long f9913s;

    /* renamed from: v */
    private List<C2338c> f9916v;

    /* renamed from: w */
    private List<C2338c> f9917w;

    /* renamed from: x */
    private int f9918x;

    /* renamed from: y */
    private int f9919y;

    /* renamed from: z */
    private boolean f9920z;

    /* renamed from: o */
    private final C2461b0 f9909o = new C2461b0();

    /* renamed from: t */
    private final ArrayList<C2355a> f9914t = new ArrayList<>();

    /* renamed from: u */
    private C2355a f9915u = new C2355a(0, 4);

    /* renamed from: D */
    private int f9906D = 0;

    /* renamed from: c.j.a.a.n2.n.c$a */
    /* loaded from: classes.dex */
    public static final class C2355a {

        /* renamed from: a */
        private final List<C2356a> f9921a = new ArrayList();

        /* renamed from: b */
        private final List<SpannableString> f9922b = new ArrayList();

        /* renamed from: c */
        private final StringBuilder f9923c = new StringBuilder();

        /* renamed from: d */
        private int f9924d;

        /* renamed from: e */
        private int f9925e;

        /* renamed from: f */
        private int f9926f;

        /* renamed from: g */
        private int f9927g;

        /* renamed from: h */
        private int f9928h;

        /* renamed from: c.j.a.a.n2.n.c$a$a */
        /* loaded from: classes.dex */
        public static class C2356a {

            /* renamed from: a */
            public final int f9929a;

            /* renamed from: b */
            public final boolean f9930b;

            /* renamed from: c */
            public int f9931c;

            public C2356a(int i, boolean z, int i2) {
                this.f9929a = i;
                this.f9930b = z;
                this.f9931c = i2;
            }
        }

        public C2355a(int i, int i2) {
            m19071j(i);
            this.f9928h = i2;
        }

        /* renamed from: h */
        private SpannableString m19073h() {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.f9923c);
            int length = spannableStringBuilder.length();
            int i = 0;
            int i2 = -1;
            int i3 = -1;
            int i4 = 0;
            int i5 = -1;
            int i6 = -1;
            boolean z = false;
            while (i < this.f9921a.size()) {
                C2356a c2356a = this.f9921a.get(i);
                boolean z2 = c2356a.f9930b;
                int i7 = c2356a.f9929a;
                if (i7 != 8) {
                    boolean z3 = i7 == 7;
                    if (i7 != 7) {
                        i6 = C2354c.f9897i[i7];
                    }
                    z = z3;
                }
                int i8 = c2356a.f9931c;
                i++;
                if (i8 != (i < this.f9921a.size() ? this.f9921a.get(i).f9931c : length)) {
                    if (i2 != -1 && !z2) {
                        m19064q(spannableStringBuilder, i2, i8);
                        i2 = -1;
                    } else if (i2 == -1 && z2) {
                        i2 = i8;
                    }
                    if (i3 != -1 && !z) {
                        m19066o(spannableStringBuilder, i3, i8);
                        i3 = -1;
                    } else if (i3 == -1 && z) {
                        i3 = i8;
                    }
                    if (i6 != i5) {
                        m19067n(spannableStringBuilder, i4, i8, i5);
                        i5 = i6;
                        i4 = i8;
                    }
                }
            }
            if (i2 != -1 && i2 != length) {
                m19064q(spannableStringBuilder, i2, length);
            }
            if (i3 != -1 && i3 != length) {
                m19066o(spannableStringBuilder, i3, length);
            }
            if (i4 != length) {
                m19067n(spannableStringBuilder, i4, length, i5);
            }
            return new SpannableString(spannableStringBuilder);
        }

        /* renamed from: n */
        private static void m19067n(SpannableStringBuilder spannableStringBuilder, int i, int i2, int i3) {
            if (i3 == -1) {
                return;
            }
            spannableStringBuilder.setSpan(new ForegroundColorSpan(i3), i, i2, 33);
        }

        /* renamed from: o */
        private static void m19066o(SpannableStringBuilder spannableStringBuilder, int i, int i2) {
            spannableStringBuilder.setSpan(new StyleSpan(2), i, i2, 33);
        }

        /* renamed from: q */
        private static void m19064q(SpannableStringBuilder spannableStringBuilder, int i, int i2) {
            spannableStringBuilder.setSpan(new UnderlineSpan(), i, i2, 33);
        }

        /* renamed from: e */
        public void m19076e(char c) {
            if (this.f9923c.length() < 32) {
                this.f9923c.append(c);
            }
        }

        /* renamed from: f */
        public void m19075f() {
            int length = this.f9923c.length();
            if (length > 0) {
                this.f9923c.delete(length - 1, length);
                for (int size = this.f9921a.size() - 1; size >= 0; size--) {
                    C2356a c2356a = this.f9921a.get(size);
                    int i = c2356a.f9931c;
                    if (i != length) {
                        return;
                    }
                    c2356a.f9931c = i - 1;
                }
            }
        }

        /* renamed from: g */
        public C2338c m19074g(int i) {
            float f;
            int i2 = this.f9925e + this.f9926f;
            int i3 = 32 - i2;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            for (int i4 = 0; i4 < this.f9922b.size(); i4++) {
                spannableStringBuilder.append(C2500p0.m18415X0(this.f9922b.get(i4), i3));
                spannableStringBuilder.append('\n');
            }
            spannableStringBuilder.append(C2500p0.m18415X0(m19073h(), i3));
            if (spannableStringBuilder.length() == 0) {
                return null;
            }
            int length = i3 - spannableStringBuilder.length();
            int i5 = i2 - length;
            if (i == Integer.MIN_VALUE) {
                i = (this.f9927g != 2 || (Math.abs(i5) >= 3 && length >= 0)) ? (this.f9927g != 2 || i5 <= 0) ? 0 : 2 : 1;
            }
            if (i != 1) {
                if (i == 2) {
                    i2 = 32 - length;
                }
                f = ((i2 / 32.0f) * 0.8f) + 0.1f;
            } else {
                f = 0.5f;
            }
            int i6 = this.f9924d;
            if (i6 > 7) {
                i6 = (i6 - 15) - 2;
            } else if (this.f9927g == 1) {
                i6 -= this.f9928h - 1;
            }
            return new C2338c.C2340b().m19136m(spannableStringBuilder).m19135n(Layout.Alignment.ALIGN_NORMAL).m19141h(i6, 1).m19139j(f).m19138k(i).m19148a();
        }

        /* renamed from: i */
        public boolean m19072i() {
            return this.f9921a.isEmpty() && this.f9922b.isEmpty() && this.f9923c.length() == 0;
        }

        /* renamed from: j */
        public void m19071j(int i) {
            this.f9927g = i;
            this.f9921a.clear();
            this.f9922b.clear();
            this.f9923c.setLength(0);
            this.f9924d = 15;
            this.f9925e = 0;
            this.f9926f = 0;
        }

        /* renamed from: k */
        public void m19070k() {
            this.f9922b.add(m19073h());
            this.f9923c.setLength(0);
            this.f9921a.clear();
            int min = Math.min(this.f9928h, this.f9924d);
            while (this.f9922b.size() >= min) {
                this.f9922b.remove(0);
            }
        }

        /* renamed from: l */
        public void m19069l(int i) {
            this.f9927g = i;
        }

        /* renamed from: m */
        public void m19068m(int i) {
            this.f9928h = i;
        }

        /* renamed from: p */
        public void m19065p(int i, boolean z) {
            this.f9921a.add(new C2356a(i, z, this.f9923c.length()));
        }
    }

    public C2354c(String str, int i, long j) {
        this.f9913s = j > 0 ? j * 1000 : -9223372036854775807L;
        this.f9910p = "application/x-mp4-cea-608".equals(str) ? 2 : 3;
        if (i != 1) {
            if (i == 2) {
                this.f9912r = 1;
                this.f9911q = 0;
                m19096M(0);
                m19097L();
                this.f9907E = true;
                this.f9908F = -9223372036854775807L;
            }
            if (i == 3) {
                this.f9912r = 0;
            } else if (i != 4) {
                C2509u.m18303h("Cea608Decoder", "Invalid channel. Defaulting to CC1.");
            } else {
                this.f9912r = 1;
            }
            this.f9911q = 1;
            m19096M(0);
            m19097L();
            this.f9907E = true;
            this.f9908F = -9223372036854775807L;
        }
        this.f9912r = 0;
        this.f9911q = 0;
        m19096M(0);
        m19097L();
        this.f9907E = true;
        this.f9908F = -9223372036854775807L;
    }

    /* renamed from: A */
    private static boolean m19108A(byte b, byte b2) {
        return (b & 246) == 18 && (b2 & 224) == 32;
    }

    /* renamed from: B */
    private static boolean m19107B(byte b, byte b2) {
        return (b & 247) == 17 && (b2 & 240) == 32;
    }

    /* renamed from: C */
    private static boolean m19106C(byte b, byte b2) {
        return (b & 246) == 20 && (b2 & 240) == 32;
    }

    /* renamed from: D */
    private static boolean m19105D(byte b, byte b2) {
        return (b & 240) == 16 && (b2 & 192) == 64;
    }

    /* renamed from: E */
    private static boolean m19104E(byte b) {
        return (b & 240) == 16;
    }

    /* renamed from: F */
    private boolean m19103F(boolean z, byte b, byte b2) {
        if (!z || !m19104E(b)) {
            this.f9903A = false;
        } else if (this.f9903A && this.f9904B == b && this.f9905C == b2) {
            this.f9903A = false;
            return true;
        } else {
            this.f9903A = true;
            this.f9904B = b;
            this.f9905C = b2;
        }
        return false;
    }

    /* renamed from: G */
    private static boolean m19102G(byte b) {
        return (b & 247) == 20;
    }

    /* renamed from: H */
    private static boolean m19101H(byte b, byte b2) {
        return (b & 247) == 17 && (b2 & 240) == 48;
    }

    /* renamed from: I */
    private static boolean m19100I(byte b, byte b2) {
        return (b & 247) == 23 && b2 >= 33 && b2 <= 35;
    }

    /* renamed from: J */
    private static boolean m19099J(byte b) {
        return 1 <= b && b <= 15;
    }

    /* renamed from: K */
    private void m19098K(byte b, byte b2) {
        if (!m19099J(b)) {
            if (!m19102G(b)) {
                return;
            }
            if (b2 != 32 && b2 != 47) {
                switch (b2) {
                    case 37:
                    case 38:
                    case 39:
                        break;
                    default:
                        switch (b2) {
                            case 41:
                                break;
                            case 42:
                            case 43:
                                break;
                            default:
                                return;
                        }
                }
            }
            this.f9907E = true;
            return;
        }
        this.f9907E = false;
    }

    /* renamed from: L */
    private void m19097L() {
        this.f9915u.m19071j(this.f9918x);
        this.f9914t.clear();
        this.f9914t.add(this.f9915u);
    }

    /* renamed from: M */
    private void m19096M(int i) {
        int i2 = this.f9918x;
        if (i2 == i) {
            return;
        }
        this.f9918x = i;
        if (i == 3) {
            for (int i3 = 0; i3 < this.f9914t.size(); i3++) {
                this.f9914t.get(i3).m19069l(i);
            }
            return;
        }
        m19097L();
        if (i2 != 3 && i != 1 && i != 0) {
            return;
        }
        this.f9916v = Collections.emptyList();
    }

    /* renamed from: N */
    private void m19095N(int i) {
        this.f9919y = i;
        this.f9915u.m19068m(i);
    }

    /* renamed from: O */
    private boolean m19094O() {
        return (this.f9913s == -9223372036854775807L || this.f9908F == -9223372036854775807L || m19019j() - this.f9908F < this.f9913s) ? false : true;
    }

    /* renamed from: P */
    private boolean m19093P(byte b) {
        if (m19081z(b)) {
            this.f9906D = m19090q(b);
        }
        return this.f9906D == this.f9912r;
    }

    /* renamed from: p */
    private static char m19091p(byte b) {
        return (char) f9898j[(b & Byte.MAX_VALUE) - 32];
    }

    /* renamed from: q */
    private static int m19090q(byte b) {
        return (b >> 3) & 1;
    }

    /* renamed from: r */
    private List<C2338c> m19089r() {
        int size = this.f9914t.size();
        ArrayList arrayList = new ArrayList(size);
        int i = 2;
        for (int i2 = 0; i2 < size; i2++) {
            C2338c m19074g = this.f9914t.get(i2).m19074g(Integer.MIN_VALUE);
            arrayList.add(m19074g);
            if (m19074g != null) {
                i = Math.min(i, m19074g.f9850i);
            }
        }
        ArrayList arrayList2 = new ArrayList(size);
        for (int i3 = 0; i3 < size; i3++) {
            C2338c c2338c = (C2338c) arrayList.get(i3);
            if (c2338c != null) {
                if (c2338c.f9850i != i) {
                    c2338c = (C2338c) C2469f.m18567e(this.f9914t.get(i3).m19074g(i));
                }
                arrayList2.add(c2338c);
            }
        }
        return arrayList2;
    }

    /* renamed from: s */
    private static char m19088s(byte b) {
        return (char) f9900l[b & 31];
    }

    /* renamed from: t */
    private static char m19087t(byte b) {
        return (char) f9901m[b & 31];
    }

    /* renamed from: u */
    private static char m19086u(byte b, byte b2) {
        return (b & 1) == 0 ? m19088s(b2) : m19087t(b2);
    }

    /* renamed from: v */
    private static char m19085v(byte b) {
        return (char) f9899k[b & C6879cb.f27188m];
    }

    /* renamed from: w */
    private void m19084w(byte b) {
        this.f9915u.m19076e(' ');
        this.f9915u.m19065p((b >> 1) & 7, (b & 1) == 1);
    }

    /* renamed from: x */
    private void m19083x(byte b) {
        if (b == 32) {
            m19096M(2);
        } else if (b == 41) {
            m19096M(3);
        } else {
            switch (b) {
                case 37:
                    m19096M(1);
                    m19095N(2);
                    return;
                case 38:
                    m19096M(1);
                    m19095N(3);
                    return;
                case 39:
                    m19096M(1);
                    m19095N(4);
                    return;
                default:
                    int i = this.f9918x;
                    if (i == 0) {
                        return;
                    }
                    if (b == 33) {
                        this.f9915u.m19075f();
                        return;
                    }
                    switch (b) {
                        case 44:
                            this.f9916v = Collections.emptyList();
                            int i2 = this.f9918x;
                            if (i2 != 1 && i2 != 3) {
                                return;
                            }
                            break;
                        case 45:
                            if (i != 1 || this.f9915u.m19072i()) {
                                return;
                            }
                            this.f9915u.m19070k();
                            return;
                        case 46:
                            break;
                        case 47:
                            this.f9916v = m19089r();
                            break;
                        default:
                            return;
                    }
                    m19097L();
                    return;
            }
        }
    }

    /* renamed from: y */
    private void m19082y(byte b, byte b2) {
        int i = f9895g[b & 7];
        boolean z = false;
        if ((b2 & 32) != 0) {
            i++;
        }
        if (i != this.f9915u.f9924d) {
            if (this.f9918x != 1 && !this.f9915u.m19072i()) {
                C2355a c2355a = new C2355a(this.f9918x, this.f9919y);
                this.f9915u = c2355a;
                this.f9914t.add(c2355a);
            }
            this.f9915u.f9924d = i;
        }
        boolean z2 = (b2 & C6879cb.f27189n) == 16;
        if ((b2 & 1) == 1) {
            z = true;
        }
        int i2 = (b2 >> 1) & 7;
        this.f9915u.m19065p(z2 ? 8 : i2, z);
        if (z2) {
            this.f9915u.f9925e = f9896h[i2];
        }
    }

    /* renamed from: z */
    private static boolean m19081z(byte b) {
        return (b & 224) == 0;
    }

    @Override // p063c.p120j.p121a.p122a.p156n2.p157n.AbstractC2361e, p063c.p120j.p121a.p122a.p156n2.AbstractC2344g
    /* renamed from: a */
    public /* bridge */ /* synthetic */ void mo19028a(long j) {
        super.mo19028a(j);
    }

    @Override // p063c.p120j.p121a.p122a.p156n2.p157n.AbstractC2361e
    /* renamed from: e */
    protected AbstractC2343f mo19024e() {
        List<C2338c> list = this.f9916v;
        this.f9917w = list;
        return new C2365f((List) C2469f.m18567e(list));
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x006e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0018 A[SYNTHETIC] */
    @Override // p063c.p120j.p121a.p122a.p156n2.p157n.AbstractC2361e
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected void mo19023f(C2348j c2348j) {
        boolean z;
        C2355a c2355a;
        char m19091p;
        ByteBuffer byteBuffer = (ByteBuffer) C2469f.m18567e(c2348j.f7757c);
        this.f9909o.m18618N(byteBuffer.array(), byteBuffer.limit());
        boolean z2 = false;
        while (true) {
            int m18614a = this.f9909o.m18614a();
            int i = this.f9910p;
            if (m18614a < i) {
                break;
            }
            byte m18628D = i == 2 ? (byte) -4 : (byte) this.f9909o.m18628D();
            int m18628D2 = this.f9909o.m18628D();
            int m18628D3 = this.f9909o.m18628D();
            if ((m18628D & 2) == 0 && (m18628D & 1) == this.f9911q) {
                byte b = (byte) (m18628D2 & 127);
                byte b2 = (byte) (m18628D3 & 127);
                if (b != 0 || b2 != 0) {
                    boolean z3 = this.f9920z;
                    if ((m18628D & 4) == 4) {
                        boolean[] zArr = f9902n;
                        if (zArr[m18628D2] && zArr[m18628D3]) {
                            z = true;
                            this.f9920z = z;
                            if (!m19103F(z, b, b2)) {
                                if (this.f9920z) {
                                    m19098K(b, b2);
                                    if (this.f9907E && m19093P(b)) {
                                        if (m19081z(b)) {
                                            if (m19101H(b, b2)) {
                                                c2355a = this.f9915u;
                                                m19091p = m19085v(b2);
                                            } else if (m19108A(b, b2)) {
                                                this.f9915u.m19075f();
                                                c2355a = this.f9915u;
                                                m19091p = m19086u(b, b2);
                                            } else {
                                                if (m19107B(b, b2)) {
                                                    m19084w(b2);
                                                } else if (m19105D(b, b2)) {
                                                    m19082y(b, b2);
                                                } else if (m19100I(b, b2)) {
                                                    this.f9915u.f9926f = b2 - 32;
                                                } else if (m19106C(b, b2)) {
                                                    m19083x(b2);
                                                }
                                                z2 = true;
                                            }
                                            c2355a.m19076e(m19091p);
                                            z2 = true;
                                        } else {
                                            this.f9915u.m19076e(m19091p(b));
                                            if ((b2 & 224) != 0) {
                                                c2355a = this.f9915u;
                                                m19091p = m19091p(b2);
                                                c2355a.m19076e(m19091p);
                                            }
                                            z2 = true;
                                        }
                                    }
                                } else if (z3) {
                                    m19097L();
                                    z2 = true;
                                }
                            }
                        }
                    }
                    z = false;
                    this.f9920z = z;
                    if (!m19103F(z, b, b2)) {
                    }
                }
            }
        }
        if (z2) {
            int i2 = this.f9918x;
            if (i2 != 1 && i2 != 3) {
                return;
            }
            this.f9916v = m19089r();
            this.f9908F = m19019j();
        }
    }

    @Override // p063c.p120j.p121a.p122a.p156n2.p157n.AbstractC2361e, p063c.p120j.p121a.p122a.p126e2.AbstractC1787c
    public void flush() {
        super.flush();
        this.f9916v = null;
        this.f9917w = null;
        m19096M(0);
        m19095N(4);
        m19097L();
        this.f9920z = false;
        this.f9903A = false;
        this.f9904B = (byte) 0;
        this.f9905C = (byte) 0;
        this.f9906D = 0;
        this.f9907E = true;
        this.f9908F = -9223372036854775807L;
    }

    @Override // p063c.p120j.p121a.p122a.p156n2.p157n.AbstractC2361e
    /* renamed from: g */
    public /* bridge */ /* synthetic */ C2348j mo19022g() {
        return super.mo19026c();
    }

    @Override // p063c.p120j.p121a.p122a.p156n2.p157n.AbstractC2361e, p063c.p120j.p121a.p122a.p126e2.AbstractC1787c
    /* renamed from: h */
    public AbstractC2349k mo19027b() {
        AbstractC2349k m19020i;
        AbstractC2349k mo19027b = super.mo19027b();
        if (mo19027b != null) {
            return mo19027b;
        }
        if (!m19094O() || (m19020i = m19020i()) == null) {
            return null;
        }
        this.f9916v = Collections.emptyList();
        this.f9908F = -9223372036854775807L;
        m19020i.m19119o(m19019j(), mo19024e(), Long.MAX_VALUE);
        return m19020i;
    }

    @Override // p063c.p120j.p121a.p122a.p156n2.p157n.AbstractC2361e
    /* renamed from: k */
    protected boolean mo19018k() {
        return this.f9916v != this.f9917w;
    }

    @Override // p063c.p120j.p121a.p122a.p156n2.p157n.AbstractC2361e
    /* renamed from: l */
    public /* bridge */ /* synthetic */ void mo19017l(C2348j c2348j) {
        super.mo19025d(c2348j);
    }

    @Override // p063c.p120j.p121a.p122a.p156n2.p157n.AbstractC2361e, p063c.p120j.p121a.p122a.p126e2.AbstractC1787c
    public void release() {
    }
}
