package p063c.p118i.p119a.p120a.p154n2.p155n;

import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import com.arialyy.aria.core.listener.ISchedulers;
import com.p380uc.crashsdk.export.CrashStatKey;
import com.umeng.analytics.pro.C6537cb;
import com.umeng.analytics.pro.C6580o;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p063c.p118i.p119a.p120a.p154n2.AbstractC2319f;
import p063c.p118i.p119a.p120a.p154n2.AbstractC2325k;
import p063c.p118i.p119a.p120a.p154n2.C2314c;
import p063c.p118i.p119a.p120a.p154n2.C2324j;
import p063c.p118i.p119a.p120a.p165p2.C2437b0;
import p063c.p118i.p119a.p120a.p165p2.C2445f;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;
import p063c.p118i.p119a.p120a.p165p2.C2485u;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: c.i.a.a.n2.n.c */
/* loaded from: classes.dex */
public final class C2330c extends AbstractC2337e {

    /* renamed from: g */
    private static final int[] f9867g = {11, 1, 3, 12, 14, 5, 7, 9};

    /* renamed from: h */
    private static final int[] f9868h = {0, 4, 8, 12, 16, 20, 24, 28};

    /* renamed from: i */
    private static final int[] f9869i = {-1, -16711936, -16776961, -16711681, -65536, -256, -65281};

    /* renamed from: j */
    private static final int[] f9870j = {32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 225, 43, 44, 45, 46, 47, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, 62, 63, 64, 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 91, 233, 93, 237, 243, 250, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 231, 247, ISchedulers.IS_SUB_TASK, 241, 9632};

    /* renamed from: k */
    private static final int[] f9871k = {174, 176, 189, 191, 8482, 162, ISchedulers.SUB_STOP, 9834, 224, 32, 232, 226, 234, 238, IjkMediaMeta.f31199x603ddd05, 251};

    /* renamed from: l */
    private static final int[] f9872l = {193, CrashStatKey.LOG_UPLOAD_ENCRYPT_COUNT, 211, 218, 220, 252, 8216, 161, 42, 39, C6580o.C6582a.f26749B, 169, 8480, 8226, 8220, 8221, 192, 194, 199, 200, 202, 203, 235, 206, 207, 239, 212, 217, 249, 219, 171, 187};

    /* renamed from: m */
    private static final int[] f9873m = {195, 227, 205, 204, 236, ISchedulers.IS_M3U8_PEER, 242, 213, 245, 123, 125, 92, 94, 95, 124, 126, 196, 228, 214, 246, 223, ISchedulers.SUB_FAIL, ISchedulers.SUB_CANCEL, 9474, 197, 229, 216, 248, 9484, 9488, 9492, 9496};

    /* renamed from: n */
    private static final boolean[] f9874n = {false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false};

    /* renamed from: A */
    private boolean f9875A;

    /* renamed from: B */
    private byte f9876B;

    /* renamed from: C */
    private byte f9877C;

    /* renamed from: E */
    private boolean f9879E;

    /* renamed from: F */
    private long f9880F;

    /* renamed from: p */
    private final int f9882p;

    /* renamed from: q */
    private final int f9883q;

    /* renamed from: r */
    private final int f9884r;

    /* renamed from: s */
    private final long f9885s;

    /* renamed from: v */
    private List<C2314c> f9888v;

    /* renamed from: w */
    private List<C2314c> f9889w;

    /* renamed from: x */
    private int f9890x;

    /* renamed from: y */
    private int f9891y;

    /* renamed from: z */
    private boolean f9892z;

    /* renamed from: o */
    private final C2437b0 f9881o = new C2437b0();

    /* renamed from: t */
    private final ArrayList<C2331a> f9886t = new ArrayList<>();

    /* renamed from: u */
    private C2331a f9887u = new C2331a(0, 4);

    /* renamed from: D */
    private int f9878D = 0;

    /* renamed from: c.i.a.a.n2.n.c$a */
    /* loaded from: classes.dex */
    public static final class C2331a {

        /* renamed from: a */
        private final List<C2332a> f9893a = new ArrayList();

        /* renamed from: b */
        private final List<SpannableString> f9894b = new ArrayList();

        /* renamed from: c */
        private final StringBuilder f9895c = new StringBuilder();

        /* renamed from: d */
        private int f9896d;

        /* renamed from: e */
        private int f9897e;

        /* renamed from: f */
        private int f9898f;

        /* renamed from: g */
        private int f9899g;

        /* renamed from: h */
        private int f9900h;

        /* renamed from: c.i.a.a.n2.n.c$a$a */
        /* loaded from: classes.dex */
        public static class C2332a {

            /* renamed from: a */
            public final int f9901a;

            /* renamed from: b */
            public final boolean f9902b;

            /* renamed from: c */
            public int f9903c;

            public C2332a(int i, boolean z, int i2) {
                this.f9901a = i;
                this.f9902b = z;
                this.f9903c = i2;
            }
        }

        public C2331a(int i, int i2) {
            m18064j(i);
            this.f9900h = i2;
        }

        /* renamed from: h */
        private SpannableString m18066h() {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.f9895c);
            int length = spannableStringBuilder.length();
            int i = 0;
            int i2 = -1;
            int i3 = -1;
            int i4 = 0;
            int i5 = -1;
            int i6 = -1;
            boolean z = false;
            while (i < this.f9893a.size()) {
                C2332a c2332a = this.f9893a.get(i);
                boolean z2 = c2332a.f9902b;
                int i7 = c2332a.f9901a;
                if (i7 != 8) {
                    boolean z3 = i7 == 7;
                    if (i7 != 7) {
                        i6 = C2330c.f9869i[i7];
                    }
                    z = z3;
                }
                int i8 = c2332a.f9903c;
                i++;
                if (i8 != (i < this.f9893a.size() ? this.f9893a.get(i).f9903c : length)) {
                    if (i2 != -1 && !z2) {
                        m18057q(spannableStringBuilder, i2, i8);
                        i2 = -1;
                    } else if (i2 == -1 && z2) {
                        i2 = i8;
                    }
                    if (i3 != -1 && !z) {
                        m18059o(spannableStringBuilder, i3, i8);
                        i3 = -1;
                    } else if (i3 == -1 && z) {
                        i3 = i8;
                    }
                    if (i6 != i5) {
                        m18060n(spannableStringBuilder, i4, i8, i5);
                        i5 = i6;
                        i4 = i8;
                    }
                }
            }
            if (i2 != -1 && i2 != length) {
                m18057q(spannableStringBuilder, i2, length);
            }
            if (i3 != -1 && i3 != length) {
                m18059o(spannableStringBuilder, i3, length);
            }
            if (i4 != length) {
                m18060n(spannableStringBuilder, i4, length, i5);
            }
            return new SpannableString(spannableStringBuilder);
        }

        /* renamed from: n */
        private static void m18060n(SpannableStringBuilder spannableStringBuilder, int i, int i2, int i3) {
            if (i3 == -1) {
                return;
            }
            spannableStringBuilder.setSpan(new ForegroundColorSpan(i3), i, i2, 33);
        }

        /* renamed from: o */
        private static void m18059o(SpannableStringBuilder spannableStringBuilder, int i, int i2) {
            spannableStringBuilder.setSpan(new StyleSpan(2), i, i2, 33);
        }

        /* renamed from: q */
        private static void m18057q(SpannableStringBuilder spannableStringBuilder, int i, int i2) {
            spannableStringBuilder.setSpan(new UnderlineSpan(), i, i2, 33);
        }

        /* renamed from: e */
        public void m18069e(char c) {
            if (this.f9895c.length() < 32) {
                this.f9895c.append(c);
            }
        }

        /* renamed from: f */
        public void m18068f() {
            int length = this.f9895c.length();
            if (length > 0) {
                this.f9895c.delete(length - 1, length);
                for (int size = this.f9893a.size() - 1; size >= 0; size--) {
                    C2332a c2332a = this.f9893a.get(size);
                    int i = c2332a.f9903c;
                    if (i != length) {
                        return;
                    }
                    c2332a.f9903c = i - 1;
                }
            }
        }

        /* renamed from: g */
        public C2314c m18067g(int i) {
            float f;
            int i2 = this.f9897e + this.f9898f;
            int i3 = 32 - i2;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            for (int i4 = 0; i4 < this.f9894b.size(); i4++) {
                spannableStringBuilder.append(C2476p0.m17408X0(this.f9894b.get(i4), i3));
                spannableStringBuilder.append('\n');
            }
            spannableStringBuilder.append(C2476p0.m17408X0(m18066h(), i3));
            if (spannableStringBuilder.length() == 0) {
                return null;
            }
            int length = i3 - spannableStringBuilder.length();
            int i5 = i2 - length;
            if (i == Integer.MIN_VALUE) {
                i = (this.f9899g != 2 || (Math.abs(i5) >= 3 && length >= 0)) ? (this.f9899g != 2 || i5 <= 0) ? 0 : 2 : 1;
            }
            if (i != 1) {
                if (i == 2) {
                    i2 = 32 - length;
                }
                f = ((i2 / 32.0f) * 0.8f) + 0.1f;
            } else {
                f = 0.5f;
            }
            int i6 = this.f9896d;
            if (i6 > 7) {
                i6 = (i6 - 15) - 2;
            } else if (this.f9899g == 1) {
                i6 -= this.f9900h - 1;
            }
            return new C2314c.C2316b().m18129m(spannableStringBuilder).m18128n(Layout.Alignment.ALIGN_NORMAL).m18134h(i6, 1).m18132j(f).m18131k(i).m18141a();
        }

        /* renamed from: i */
        public boolean m18065i() {
            return this.f9893a.isEmpty() && this.f9894b.isEmpty() && this.f9895c.length() == 0;
        }

        /* renamed from: j */
        public void m18064j(int i) {
            this.f9899g = i;
            this.f9893a.clear();
            this.f9894b.clear();
            this.f9895c.setLength(0);
            this.f9896d = 15;
            this.f9897e = 0;
            this.f9898f = 0;
        }

        /* renamed from: k */
        public void m18063k() {
            this.f9894b.add(m18066h());
            this.f9895c.setLength(0);
            this.f9893a.clear();
            int min = Math.min(this.f9900h, this.f9896d);
            while (this.f9894b.size() >= min) {
                this.f9894b.remove(0);
            }
        }

        /* renamed from: l */
        public void m18062l(int i) {
            this.f9899g = i;
        }

        /* renamed from: m */
        public void m18061m(int i) {
            this.f9900h = i;
        }

        /* renamed from: p */
        public void m18058p(int i, boolean z) {
            this.f9893a.add(new C2332a(i, z, this.f9895c.length()));
        }
    }

    public C2330c(String str, int i, long j) {
        this.f9885s = j > 0 ? j * 1000 : -9223372036854775807L;
        this.f9882p = "application/x-mp4-cea-608".equals(str) ? 2 : 3;
        if (i != 1) {
            if (i == 2) {
                this.f9884r = 1;
                this.f9883q = 0;
                m18089M(0);
                m18090L();
                this.f9879E = true;
                this.f9880F = -9223372036854775807L;
            }
            if (i == 3) {
                this.f9884r = 0;
            } else if (i != 4) {
                C2485u.m17296h("Cea608Decoder", "Invalid channel. Defaulting to CC1.");
            } else {
                this.f9884r = 1;
            }
            this.f9883q = 1;
            m18089M(0);
            m18090L();
            this.f9879E = true;
            this.f9880F = -9223372036854775807L;
        }
        this.f9884r = 0;
        this.f9883q = 0;
        m18089M(0);
        m18090L();
        this.f9879E = true;
        this.f9880F = -9223372036854775807L;
    }

    /* renamed from: A */
    private static boolean m18101A(byte b, byte b2) {
        return (b & 246) == 18 && (b2 & 224) == 32;
    }

    /* renamed from: B */
    private static boolean m18100B(byte b, byte b2) {
        return (b & 247) == 17 && (b2 & 240) == 32;
    }

    /* renamed from: C */
    private static boolean m18099C(byte b, byte b2) {
        return (b & 246) == 20 && (b2 & 240) == 32;
    }

    /* renamed from: D */
    private static boolean m18098D(byte b, byte b2) {
        return (b & 240) == 16 && (b2 & 192) == 64;
    }

    /* renamed from: E */
    private static boolean m18097E(byte b) {
        return (b & 240) == 16;
    }

    /* renamed from: F */
    private boolean m18096F(boolean z, byte b, byte b2) {
        if (!z || !m18097E(b)) {
            this.f9875A = false;
        } else if (this.f9875A && this.f9876B == b && this.f9877C == b2) {
            this.f9875A = false;
            return true;
        } else {
            this.f9875A = true;
            this.f9876B = b;
            this.f9877C = b2;
        }
        return false;
    }

    /* renamed from: G */
    private static boolean m18095G(byte b) {
        return (b & 247) == 20;
    }

    /* renamed from: H */
    private static boolean m18094H(byte b, byte b2) {
        return (b & 247) == 17 && (b2 & 240) == 48;
    }

    /* renamed from: I */
    private static boolean m18093I(byte b, byte b2) {
        return (b & 247) == 23 && b2 >= 33 && b2 <= 35;
    }

    /* renamed from: J */
    private static boolean m18092J(byte b) {
        return 1 <= b && b <= 15;
    }

    /* renamed from: K */
    private void m18091K(byte b, byte b2) {
        if (!m18092J(b)) {
            if (!m18095G(b)) {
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
            this.f9879E = true;
            return;
        }
        this.f9879E = false;
    }

    /* renamed from: L */
    private void m18090L() {
        this.f9887u.m18064j(this.f9890x);
        this.f9886t.clear();
        this.f9886t.add(this.f9887u);
    }

    /* renamed from: M */
    private void m18089M(int i) {
        int i2 = this.f9890x;
        if (i2 == i) {
            return;
        }
        this.f9890x = i;
        if (i == 3) {
            for (int i3 = 0; i3 < this.f9886t.size(); i3++) {
                this.f9886t.get(i3).m18062l(i);
            }
            return;
        }
        m18090L();
        if (i2 != 3 && i != 1 && i != 0) {
            return;
        }
        this.f9888v = Collections.emptyList();
    }

    /* renamed from: N */
    private void m18088N(int i) {
        this.f9891y = i;
        this.f9887u.m18061m(i);
    }

    /* renamed from: O */
    private boolean m18087O() {
        return (this.f9885s == -9223372036854775807L || this.f9880F == -9223372036854775807L || m18012j() - this.f9880F < this.f9885s) ? false : true;
    }

    /* renamed from: P */
    private boolean m18086P(byte b) {
        if (m18074z(b)) {
            this.f9878D = m18083q(b);
        }
        return this.f9878D == this.f9884r;
    }

    /* renamed from: p */
    private static char m18084p(byte b) {
        return (char) f9870j[(b & Byte.MAX_VALUE) - 32];
    }

    /* renamed from: q */
    private static int m18083q(byte b) {
        return (b >> 3) & 1;
    }

    /* renamed from: r */
    private List<C2314c> m18082r() {
        int size = this.f9886t.size();
        ArrayList arrayList = new ArrayList(size);
        int i = 2;
        for (int i2 = 0; i2 < size; i2++) {
            C2314c m18067g = this.f9886t.get(i2).m18067g(Integer.MIN_VALUE);
            arrayList.add(m18067g);
            if (m18067g != null) {
                i = Math.min(i, m18067g.f9822i);
            }
        }
        ArrayList arrayList2 = new ArrayList(size);
        for (int i3 = 0; i3 < size; i3++) {
            C2314c c2314c = (C2314c) arrayList.get(i3);
            if (c2314c != null) {
                if (c2314c.f9822i != i) {
                    c2314c = (C2314c) C2445f.m17560e(this.f9886t.get(i3).m18067g(i));
                }
                arrayList2.add(c2314c);
            }
        }
        return arrayList2;
    }

    /* renamed from: s */
    private static char m18081s(byte b) {
        return (char) f9872l[b & 31];
    }

    /* renamed from: t */
    private static char m18080t(byte b) {
        return (char) f9873m[b & 31];
    }

    /* renamed from: u */
    private static char m18079u(byte b, byte b2) {
        return (b & 1) == 0 ? m18081s(b2) : m18080t(b2);
    }

    /* renamed from: v */
    private static char m18078v(byte b) {
        return (char) f9871k[b & C6537cb.f26430m];
    }

    /* renamed from: w */
    private void m18077w(byte b) {
        this.f9887u.m18069e(' ');
        this.f9887u.m18058p((b >> 1) & 7, (b & 1) == 1);
    }

    /* renamed from: x */
    private void m18076x(byte b) {
        if (b == 32) {
            m18089M(2);
        } else if (b == 41) {
            m18089M(3);
        } else {
            switch (b) {
                case 37:
                    m18089M(1);
                    m18088N(2);
                    return;
                case 38:
                    m18089M(1);
                    m18088N(3);
                    return;
                case 39:
                    m18089M(1);
                    m18088N(4);
                    return;
                default:
                    int i = this.f9890x;
                    if (i == 0) {
                        return;
                    }
                    if (b == 33) {
                        this.f9887u.m18068f();
                        return;
                    }
                    switch (b) {
                        case 44:
                            this.f9888v = Collections.emptyList();
                            int i2 = this.f9890x;
                            if (i2 != 1 && i2 != 3) {
                                return;
                            }
                            break;
                        case 45:
                            if (i != 1 || this.f9887u.m18065i()) {
                                return;
                            }
                            this.f9887u.m18063k();
                            return;
                        case 46:
                            break;
                        case 47:
                            this.f9888v = m18082r();
                            break;
                        default:
                            return;
                    }
                    m18090L();
                    return;
            }
        }
    }

    /* renamed from: y */
    private void m18075y(byte b, byte b2) {
        int i = f9867g[b & 7];
        boolean z = false;
        if ((b2 & 32) != 0) {
            i++;
        }
        if (i != this.f9887u.f9896d) {
            if (this.f9890x != 1 && !this.f9887u.m18065i()) {
                C2331a c2331a = new C2331a(this.f9890x, this.f9891y);
                this.f9887u = c2331a;
                this.f9886t.add(c2331a);
            }
            this.f9887u.f9896d = i;
        }
        boolean z2 = (b2 & C6537cb.f26431n) == 16;
        if ((b2 & 1) == 1) {
            z = true;
        }
        int i2 = (b2 >> 1) & 7;
        this.f9887u.m18058p(z2 ? 8 : i2, z);
        if (z2) {
            this.f9887u.f9897e = f9868h[i2];
        }
    }

    /* renamed from: z */
    private static boolean m18074z(byte b) {
        return (b & 224) == 0;
    }

    @Override // p063c.p118i.p119a.p120a.p154n2.p155n.AbstractC2337e, p063c.p118i.p119a.p120a.p154n2.AbstractC2320g
    /* renamed from: a */
    public /* bridge */ /* synthetic */ void mo18021a(long j) {
        super.mo18021a(j);
    }

    @Override // p063c.p118i.p119a.p120a.p154n2.p155n.AbstractC2337e
    /* renamed from: e */
    protected AbstractC2319f mo18017e() {
        List<C2314c> list = this.f9888v;
        this.f9889w = list;
        return new C2341f((List) C2445f.m17560e(list));
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x006e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0018 A[SYNTHETIC] */
    @Override // p063c.p118i.p119a.p120a.p154n2.p155n.AbstractC2337e
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected void mo18016f(C2324j c2324j) {
        boolean z;
        C2331a c2331a;
        char m18084p;
        ByteBuffer byteBuffer = (ByteBuffer) C2445f.m17560e(c2324j.f7729c);
        this.f9881o.m17611N(byteBuffer.array(), byteBuffer.limit());
        boolean z2 = false;
        while (true) {
            int m17607a = this.f9881o.m17607a();
            int i = this.f9882p;
            if (m17607a < i) {
                break;
            }
            byte m17621D = i == 2 ? (byte) -4 : (byte) this.f9881o.m17621D();
            int m17621D2 = this.f9881o.m17621D();
            int m17621D3 = this.f9881o.m17621D();
            if ((m17621D & 2) == 0 && (m17621D & 1) == this.f9883q) {
                byte b = (byte) (m17621D2 & 127);
                byte b2 = (byte) (m17621D3 & 127);
                if (b != 0 || b2 != 0) {
                    boolean z3 = this.f9892z;
                    if ((m17621D & 4) == 4) {
                        boolean[] zArr = f9874n;
                        if (zArr[m17621D2] && zArr[m17621D3]) {
                            z = true;
                            this.f9892z = z;
                            if (!m18096F(z, b, b2)) {
                                if (this.f9892z) {
                                    m18091K(b, b2);
                                    if (this.f9879E && m18086P(b)) {
                                        if (m18074z(b)) {
                                            if (m18094H(b, b2)) {
                                                c2331a = this.f9887u;
                                                m18084p = m18078v(b2);
                                            } else if (m18101A(b, b2)) {
                                                this.f9887u.m18068f();
                                                c2331a = this.f9887u;
                                                m18084p = m18079u(b, b2);
                                            } else {
                                                if (m18100B(b, b2)) {
                                                    m18077w(b2);
                                                } else if (m18098D(b, b2)) {
                                                    m18075y(b, b2);
                                                } else if (m18093I(b, b2)) {
                                                    this.f9887u.f9898f = b2 - 32;
                                                } else if (m18099C(b, b2)) {
                                                    m18076x(b2);
                                                }
                                                z2 = true;
                                            }
                                            c2331a.m18069e(m18084p);
                                            z2 = true;
                                        } else {
                                            this.f9887u.m18069e(m18084p(b));
                                            if ((b2 & 224) != 0) {
                                                c2331a = this.f9887u;
                                                m18084p = m18084p(b2);
                                                c2331a.m18069e(m18084p);
                                            }
                                            z2 = true;
                                        }
                                    }
                                } else if (z3) {
                                    m18090L();
                                    z2 = true;
                                }
                            }
                        }
                    }
                    z = false;
                    this.f9892z = z;
                    if (!m18096F(z, b, b2)) {
                    }
                }
            }
        }
        if (z2) {
            int i2 = this.f9890x;
            if (i2 != 1 && i2 != 3) {
                return;
            }
            this.f9888v = m18082r();
            this.f9880F = m18012j();
        }
    }

    @Override // p063c.p118i.p119a.p120a.p154n2.p155n.AbstractC2337e, p063c.p118i.p119a.p120a.p124e2.AbstractC1763c
    public void flush() {
        super.flush();
        this.f9888v = null;
        this.f9889w = null;
        m18089M(0);
        m18088N(4);
        m18090L();
        this.f9892z = false;
        this.f9875A = false;
        this.f9876B = (byte) 0;
        this.f9877C = (byte) 0;
        this.f9878D = 0;
        this.f9879E = true;
        this.f9880F = -9223372036854775807L;
    }

    @Override // p063c.p118i.p119a.p120a.p154n2.p155n.AbstractC2337e
    /* renamed from: g */
    public /* bridge */ /* synthetic */ C2324j mo18015g() {
        return super.mo18019c();
    }

    @Override // p063c.p118i.p119a.p120a.p154n2.p155n.AbstractC2337e, p063c.p118i.p119a.p120a.p124e2.AbstractC1763c
    /* renamed from: h */
    public AbstractC2325k mo18020b() {
        AbstractC2325k m18013i;
        AbstractC2325k mo18020b = super.mo18020b();
        if (mo18020b != null) {
            return mo18020b;
        }
        if (!m18087O() || (m18013i = m18013i()) == null) {
            return null;
        }
        this.f9888v = Collections.emptyList();
        this.f9880F = -9223372036854775807L;
        m18013i.m18112o(m18012j(), mo18017e(), Long.MAX_VALUE);
        return m18013i;
    }

    @Override // p063c.p118i.p119a.p120a.p154n2.p155n.AbstractC2337e
    /* renamed from: k */
    protected boolean mo18011k() {
        return this.f9888v != this.f9889w;
    }

    @Override // p063c.p118i.p119a.p120a.p154n2.p155n.AbstractC2337e
    /* renamed from: l */
    public /* bridge */ /* synthetic */ void mo18010l(C2324j c2324j) {
        super.mo18018d(c2324j);
    }

    @Override // p063c.p118i.p119a.p120a.p154n2.p155n.AbstractC2337e, p063c.p118i.p119a.p120a.p124e2.AbstractC1763c
    public void release() {
    }
}
