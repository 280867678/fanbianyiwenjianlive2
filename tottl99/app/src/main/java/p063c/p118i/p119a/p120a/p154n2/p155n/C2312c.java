package p063c.p118i.p119a.p120a.p154n2.p155n;

import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import com.arialyy.aria.core.listener.ISchedulers;
import com.p381uc.crashsdk.export.CrashStatKey;
import com.umeng.analytics.pro.C6510cb;
import com.umeng.analytics.pro.C6553o;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p063c.p118i.p119a.p120a.p154n2.AbstractC2301f;
import p063c.p118i.p119a.p120a.p154n2.AbstractC2307k;
import p063c.p118i.p119a.p120a.p154n2.C2296c;
import p063c.p118i.p119a.p120a.p154n2.C2306j;
import p063c.p118i.p119a.p120a.p165p2.C2419b0;
import p063c.p118i.p119a.p120a.p165p2.C2427f;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;
import p063c.p118i.p119a.p120a.p165p2.C2467u;
import p485tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: c.i.a.a.n2.n.c */
/* loaded from: classes.dex */
public final class C2312c extends AbstractC2319e {

    /* renamed from: g */
    private static final int[] f9861g = {11, 1, 3, 12, 14, 5, 7, 9};

    /* renamed from: h */
    private static final int[] f9862h = {0, 4, 8, 12, 16, 20, 24, 28};

    /* renamed from: i */
    private static final int[] f9863i = {-1, -16711936, -16776961, -16711681, -65536, -256, -65281};

    /* renamed from: j */
    private static final int[] f9864j = {32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 225, 43, 44, 45, 46, 47, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, 62, 63, 64, 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 91, 233, 93, 237, 243, 250, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 231, 247, ISchedulers.IS_SUB_TASK, 241, 9632};

    /* renamed from: k */
    private static final int[] f9865k = {174, 176, 189, 191, 8482, 162, ISchedulers.SUB_STOP, 9834, 224, 32, 232, 226, 234, 238, IjkMediaMeta.f31227x603ddd05, 251};

    /* renamed from: l */
    private static final int[] f9866l = {193, CrashStatKey.LOG_UPLOAD_ENCRYPT_COUNT, 211, 218, 220, 252, 8216, 161, 42, 39, C6553o.C6555a.f24588B, 169, 8480, 8226, 8220, 8221, 192, 194, 199, 200, 202, 203, 235, 206, 207, 239, 212, 217, 249, 219, 171, 187};

    /* renamed from: m */
    private static final int[] f9867m = {195, 227, 205, 204, 236, ISchedulers.IS_M3U8_PEER, 242, 213, 245, 123, 125, 92, 94, 95, 124, 126, 196, 228, 214, 246, 223, ISchedulers.SUB_FAIL, ISchedulers.SUB_CANCEL, 9474, 197, 229, 216, 248, 9484, 9488, 9492, 9496};

    /* renamed from: n */
    private static final boolean[] f9868n = {false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false};

    /* renamed from: A */
    private boolean f9869A;

    /* renamed from: B */
    private byte f9870B;

    /* renamed from: C */
    private byte f9871C;

    /* renamed from: E */
    private boolean f9873E;

    /* renamed from: F */
    private long f9874F;

    /* renamed from: p */
    private final int f9876p;

    /* renamed from: q */
    private final int f9877q;

    /* renamed from: r */
    private final int f9878r;

    /* renamed from: s */
    private final long f9879s;

    /* renamed from: v */
    private List<C2296c> f9882v;

    /* renamed from: w */
    private List<C2296c> f9883w;

    /* renamed from: x */
    private int f9884x;

    /* renamed from: y */
    private int f9885y;

    /* renamed from: z */
    private boolean f9886z;

    /* renamed from: o */
    private final C2419b0 f9875o = new C2419b0();

    /* renamed from: t */
    private final ArrayList<C2313a> f9880t = new ArrayList<>();

    /* renamed from: u */
    private C2313a f9881u = new C2313a(0, 4);

    /* renamed from: D */
    private int f9872D = 0;

    /* renamed from: c.i.a.a.n2.n.c$a */
    /* loaded from: classes.dex */
    public static final class C2313a {

        /* renamed from: a */
        private final List<C2314a> f9887a = new ArrayList();

        /* renamed from: b */
        private final List<SpannableString> f9888b = new ArrayList();

        /* renamed from: c */
        private final StringBuilder f9889c = new StringBuilder();

        /* renamed from: d */
        private int f9890d;

        /* renamed from: e */
        private int f9891e;

        /* renamed from: f */
        private int f9892f;

        /* renamed from: g */
        private int f9893g;

        /* renamed from: h */
        private int f9894h;

        /* renamed from: c.i.a.a.n2.n.c$a$a */
        /* loaded from: classes.dex */
        public static class C2314a {

            /* renamed from: a */
            public final int f9895a;

            /* renamed from: b */
            public final boolean f9896b;

            /* renamed from: c */
            public int f9897c;

            public C2314a(int i, boolean z, int i2) {
                this.f9895a = i;
                this.f9896b = z;
                this.f9897c = i2;
            }
        }

        public C2313a(int i, int i2) {
            mo8613j(i);
            this.f9894h = i2;
        }

        /* renamed from: h */
        private SpannableString m11166h() {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.f9889c);
            int length = spannableStringBuilder.length();
            int i = 0;
            int i2 = -1;
            int i3 = -1;
            int i4 = 0;
            int i5 = -1;
            int i6 = -1;
            boolean z = false;
            while (i < this.f9887a.size()) {
                C2314a c2314a = this.f9887a.get(i);
                boolean z2 = c2314a.f9896b;
                int i7 = c2314a.f9895a;
                if (i7 != 8) {
                    boolean z3 = i7 == 7;
                    if (i7 != 7) {
                        i6 = C2312c.f9863i[i7];
                    }
                    z = z3;
                }
                int i8 = c2314a.f9897c;
                i++;
                if (i8 != (i < this.f9887a.size() ? this.f9887a.get(i).f9897c : length)) {
                    if (i2 != -1 && !z2) {
                        m11169q(spannableStringBuilder, i2, i8);
                        i2 = -1;
                    } else if (i2 == -1 && z2) {
                        i2 = i8;
                    }
                    if (i3 != -1 && !z) {
                        m11168o(spannableStringBuilder, i3, i8);
                        i3 = -1;
                    } else if (i3 == -1 && z) {
                        i3 = i8;
                    }
                    if (i6 != i5) {
                        m11167n(spannableStringBuilder, i4, i8, i5);
                        i5 = i6;
                        i4 = i8;
                    }
                }
            }
            if (i2 != -1 && i2 != length) {
                m11169q(spannableStringBuilder, i2, length);
            }
            if (i3 != -1 && i3 != length) {
                m11168o(spannableStringBuilder, i3, length);
            }
            if (i4 != length) {
                m11167n(spannableStringBuilder, i4, length, i5);
            }
            return new SpannableString(spannableStringBuilder);
        }

        /* renamed from: n */
        private static void m11167n(SpannableStringBuilder spannableStringBuilder, int i, int i2, int i3) {
            if (i3 == -1) {
                return;
            }
            spannableStringBuilder.setSpan(new ForegroundColorSpan(i3), i, i2, 33);
        }

        /* renamed from: o */
        private static void m11168o(SpannableStringBuilder spannableStringBuilder, int i, int i2) {
            spannableStringBuilder.setSpan(new StyleSpan(2), i, i2, 33);
        }

        /* renamed from: q */
        private static void m11169q(SpannableStringBuilder spannableStringBuilder, int i, int i2) {
            spannableStringBuilder.setSpan(new UnderlineSpan(), i, i2, 33);
        }

        /* renamed from: e */
        public void mo8609e(char c) {
            if (this.f9889c.length() < 32) {
                this.f9889c.append(c);
            }
        }

        /* renamed from: f */
        public void mo8610f() {
            int length = this.f9889c.length();
            if (length > 0) {
                this.f9889c.delete(length - 1, length);
                for (int size = this.f9887a.size() - 1; size >= 0; size--) {
                    C2314a c2314a = this.f9887a.get(size);
                    int i = c2314a.f9897c;
                    if (i != length) {
                        return;
                    }
                    c2314a.f9897c = i - 1;
                }
            }
        }

        /* renamed from: g */
        public C2296c mo8611g(int i) {
            float f;
            int i2 = this.f9891e + this.f9892f;
            int i3 = 32 - i2;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            for (int i4 = 0; i4 < this.f9888b.size(); i4++) {
                spannableStringBuilder.append(C2458p0.m11941X0(this.f9888b.get(i4), i3));
                spannableStringBuilder.append('\n');
            }
            spannableStringBuilder.append(C2458p0.m11941X0(m11166h(), i3));
            if (spannableStringBuilder.length() == 0) {
                return null;
            }
            int length = i3 - spannableStringBuilder.length();
            int i5 = i2 - length;
            if (i == Integer.MIN_VALUE) {
                i = (this.f9893g != 2 || (Math.abs(i5) >= 3 && length >= 0)) ? (this.f9893g != 2 || i5 <= 0) ? 0 : 2 : 1;
            }
            if (i != 1) {
                if (i == 2) {
                    i2 = 32 - length;
                }
                f = ((i2 / 32.0f) * 0.8f) + 0.1f;
            } else {
                f = 0.5f;
            }
            int i6 = this.f9890d;
            if (i6 > 7) {
                i6 = (i6 - 15) - 2;
            } else if (this.f9893g == 1) {
                i6 -= this.f9894h - 1;
            }
            return new C2296c.C2298b().mo8582m(spannableStringBuilder).mo8583n(Layout.Alignment.ALIGN_NORMAL).mo8577h(i6, 1).mo8579j(f).mo8580k(i).mo8570a();
        }

        /* renamed from: i */
        public boolean mo8612i() {
            return this.f9887a.isEmpty() && this.f9888b.isEmpty() && this.f9889c.length() == 0;
        }

        /* renamed from: j */
        public void mo8613j(int i) {
            this.f9893g = i;
            this.f9887a.clear();
            this.f9888b.clear();
            this.f9889c.setLength(0);
            this.f9890d = 15;
            this.f9891e = 0;
            this.f9892f = 0;
        }

        /* renamed from: k */
        public void mo8614k() {
            this.f9888b.add(m11166h());
            this.f9889c.setLength(0);
            this.f9887a.clear();
            int min = Math.min(this.f9894h, this.f9890d);
            while (this.f9888b.size() >= min) {
                this.f9888b.remove(0);
            }
        }

        /* renamed from: l */
        public void mo8615l(int i) {
            this.f9893g = i;
        }

        /* renamed from: m */
        public void mo8616m(int i) {
            this.f9894h = i;
        }

        /* renamed from: p */
        public void mo8617p(int i, boolean z) {
            this.f9887a.add(new C2314a(i, z, this.f9889c.length()));
        }
    }

    public C2312c(String str, int i, long j) {
        this.f9879s = j > 0 ? j * 1000 : -9223372036854775807L;
        this.f9876p = "application/x-mp4-cea-608".equals(str) ? 2 : 3;
        if (i != 1) {
            if (i == 2) {
                this.f9878r = 1;
                this.f9877q = 0;
                m11138M(0);
                m11137L();
                this.f9873E = true;
                this.f9874F = -9223372036854775807L;
            }
            if (i == 3) {
                this.f9878r = 0;
            } else if (i != 4) {
                C2467u.m12054h("Cea608Decoder", "Invalid channel. Defaulting to CC1.");
            } else {
                this.f9878r = 1;
            }
            this.f9877q = 1;
            m11138M(0);
            m11137L();
            this.f9873E = true;
            this.f9874F = -9223372036854775807L;
        }
        this.f9878r = 0;
        this.f9877q = 0;
        m11138M(0);
        m11137L();
        this.f9873E = true;
        this.f9874F = -9223372036854775807L;
    }

    /* renamed from: A */
    private static boolean m11126A(byte b, byte b2) {
        return (b & 246) == 18 && (b2 & 224) == 32;
    }

    /* renamed from: B */
    private static boolean m11127B(byte b, byte b2) {
        return (b & 247) == 17 && (b2 & 240) == 32;
    }

    /* renamed from: C */
    private static boolean m11128C(byte b, byte b2) {
        return (b & 246) == 20 && (b2 & 240) == 32;
    }

    /* renamed from: D */
    private static boolean m11129D(byte b, byte b2) {
        return (b & 240) == 16 && (b2 & 192) == 64;
    }

    /* renamed from: E */
    private static boolean m11130E(byte b) {
        return (b & 240) == 16;
    }

    /* renamed from: F */
    private boolean m11131F(boolean z, byte b, byte b2) {
        if (!z || !m11130E(b)) {
            this.f9869A = false;
        } else if (this.f9869A && this.f9870B == b && this.f9871C == b2) {
            this.f9869A = false;
            return true;
        } else {
            this.f9869A = true;
            this.f9870B = b;
            this.f9871C = b2;
        }
        return false;
    }

    /* renamed from: G */
    private static boolean m11132G(byte b) {
        return (b & 247) == 20;
    }

    /* renamed from: H */
    private static boolean m11133H(byte b, byte b2) {
        return (b & 247) == 17 && (b2 & 240) == 48;
    }

    /* renamed from: I */
    private static boolean m11134I(byte b, byte b2) {
        return (b & 247) == 23 && b2 >= 33 && b2 <= 35;
    }

    /* renamed from: J */
    private static boolean m11135J(byte b) {
        return 1 <= b && b <= 15;
    }

    /* renamed from: K */
    private void m11136K(byte b, byte b2) {
        if (!m11135J(b)) {
            if (!m11132G(b)) {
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
            this.f9873E = true;
            return;
        }
        this.f9873E = false;
    }

    /* renamed from: L */
    private void m11137L() {
        this.f9881u.mo8613j(this.f9884x);
        this.f9880t.clear();
        this.f9880t.add(this.f9881u);
    }

    /* renamed from: M */
    private void m11138M(int i) {
        int i2 = this.f9884x;
        if (i2 == i) {
            return;
        }
        this.f9884x = i;
        if (i == 3) {
            for (int i3 = 0; i3 < this.f9880t.size(); i3++) {
                this.f9880t.get(i3).mo8615l(i);
            }
            return;
        }
        m11137L();
        if (i2 != 3 && i != 1 && i != 0) {
            return;
        }
        this.f9882v = Collections.emptyList();
    }

    /* renamed from: N */
    private void m11139N(int i) {
        this.f9885y = i;
        this.f9881u.mo8616m(i);
    }

    /* renamed from: O */
    private boolean m11140O() {
        return (this.f9879s == -9223372036854775807L || this.f9874F == -9223372036854775807L || mo8634j() - this.f9874F < this.f9879s) ? false : true;
    }

    /* renamed from: P */
    private boolean m11141P(byte b) {
        if (m11153z(b)) {
            this.f9872D = m11144q(b);
        }
        return this.f9872D == this.f9878r;
    }

    /* renamed from: p */
    private static char m11143p(byte b) {
        return (char) f9864j[(b & Byte.MAX_VALUE) - 32];
    }

    /* renamed from: q */
    private static int m11144q(byte b) {
        return (b >> 3) & 1;
    }

    /* renamed from: r */
    private List<C2296c> m11145r() {
        int size = this.f9880t.size();
        ArrayList arrayList = new ArrayList(size);
        int i = 2;
        for (int i2 = 0; i2 < size; i2++) {
            C2296c mo8611g = this.f9880t.get(i2).mo8611g(Integer.MIN_VALUE);
            arrayList.add(mo8611g);
            if (mo8611g != null) {
                i = Math.min(i, mo8611g.f9816i);
            }
        }
        ArrayList arrayList2 = new ArrayList(size);
        for (int i3 = 0; i3 < size; i3++) {
            C2296c c2296c = (C2296c) arrayList.get(i3);
            if (c2296c != null) {
                if (c2296c.f9816i != i) {
                    c2296c = (C2296c) C2427f.m11766e(this.f9880t.get(i3).mo8611g(i));
                }
                arrayList2.add(c2296c);
            }
        }
        return arrayList2;
    }

    /* renamed from: s */
    private static char m11146s(byte b) {
        return (char) f9866l[b & 31];
    }

    /* renamed from: t */
    private static char m11147t(byte b) {
        return (char) f9867m[b & 31];
    }

    /* renamed from: u */
    private static char m11148u(byte b, byte b2) {
        return (b & 1) == 0 ? m11146s(b2) : m11147t(b2);
    }

    /* renamed from: v */
    private static char m11149v(byte b) {
        return (char) f9865k[b & C6510cb.f24269m];
    }

    /* renamed from: w */
    private void m11150w(byte b) {
        this.f9881u.mo8609e(' ');
        this.f9881u.mo8617p((b >> 1) & 7, (b & 1) == 1);
    }

    /* renamed from: x */
    private void m11151x(byte b) {
        if (b == 32) {
            m11138M(2);
        } else if (b == 41) {
            m11138M(3);
        } else {
            switch (b) {
                case 37:
                    m11138M(1);
                    m11139N(2);
                    return;
                case 38:
                    m11138M(1);
                    m11139N(3);
                    return;
                case 39:
                    m11138M(1);
                    m11139N(4);
                    return;
                default:
                    int i = this.f9884x;
                    if (i == 0) {
                        return;
                    }
                    if (b == 33) {
                        this.f9881u.mo8610f();
                        return;
                    }
                    switch (b) {
                        case 44:
                            this.f9882v = Collections.emptyList();
                            int i2 = this.f9884x;
                            if (i2 != 1 && i2 != 3) {
                                return;
                            }
                            break;
                        case 45:
                            if (i != 1 || this.f9881u.mo8612i()) {
                                return;
                            }
                            this.f9881u.mo8614k();
                            return;
                        case 46:
                            break;
                        case 47:
                            this.f9882v = m11145r();
                            break;
                        default:
                            return;
                    }
                    m11137L();
                    return;
            }
        }
    }

    /* renamed from: y */
    private void m11152y(byte b, byte b2) {
        int i = f9861g[b & 7];
        boolean z = false;
        if ((b2 & 32) != 0) {
            i++;
        }
        if (i != this.f9881u.f9890d) {
            if (this.f9884x != 1 && !this.f9881u.mo8612i()) {
                C2313a c2313a = new C2313a(this.f9884x, this.f9885y);
                this.f9881u = c2313a;
                this.f9880t.add(c2313a);
            }
            this.f9881u.f9890d = i;
        }
        boolean z2 = (b2 & C6510cb.f24270n) == 16;
        if ((b2 & 1) == 1) {
            z = true;
        }
        int i2 = (b2 >> 1) & 7;
        this.f9881u.mo8617p(z2 ? 8 : i2, z);
        if (z2) {
            this.f9881u.f9891e = f9862h[i2];
        }
    }

    /* renamed from: z */
    private static boolean m11153z(byte b) {
        return (b & 224) == 0;
    }

    @Override // p063c.p118i.p119a.p120a.p154n2.p155n.AbstractC2319e, p063c.p118i.p119a.p120a.p154n2.AbstractC2302g
    /* renamed from: a */
    public /* bridge */ /* synthetic */ void mo8587a(long j) {
        super.mo8587a(j);
    }

    @Override // p063c.p118i.p119a.p120a.p154n2.p155n.AbstractC2319e
    /* renamed from: e */
    protected AbstractC2301f mo8603e() {
        List<C2296c> list = this.f9882v;
        this.f9883w = list;
        return new C2323f((List) C2427f.m11766e(list));
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x006e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0018 A[SYNTHETIC] */
    @Override // p063c.p118i.p119a.p120a.p154n2.p155n.AbstractC2319e
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected void mo8604f(C2306j c2306j) {
        boolean z;
        C2313a c2313a;
        char m11143p;
        ByteBuffer byteBuffer = (ByteBuffer) C2427f.m11766e(c2306j.f7723c);
        this.f9875o.mo8863N(byteBuffer.array(), byteBuffer.limit());
        boolean z2 = false;
        while (true) {
            int mo8867a = this.f9875o.mo8867a();
            int i = this.f9876p;
            if (mo8867a < i) {
                break;
            }
            byte mo8853D = i == 2 ? (byte) -4 : (byte) this.f9875o.mo8853D();
            int mo8853D2 = this.f9875o.mo8853D();
            int mo8853D3 = this.f9875o.mo8853D();
            if ((mo8853D & 2) == 0 && (mo8853D & 1) == this.f9877q) {
                byte b = (byte) (mo8853D2 & 127);
                byte b2 = (byte) (mo8853D3 & 127);
                if (b != 0 || b2 != 0) {
                    boolean z3 = this.f9886z;
                    if ((mo8853D & 4) == 4) {
                        boolean[] zArr = f9868n;
                        if (zArr[mo8853D2] && zArr[mo8853D3]) {
                            z = true;
                            this.f9886z = z;
                            if (!m11131F(z, b, b2)) {
                                if (this.f9886z) {
                                    m11136K(b, b2);
                                    if (this.f9873E && m11141P(b)) {
                                        if (m11153z(b)) {
                                            if (m11133H(b, b2)) {
                                                c2313a = this.f9881u;
                                                m11143p = m11149v(b2);
                                            } else if (m11126A(b, b2)) {
                                                this.f9881u.mo8610f();
                                                c2313a = this.f9881u;
                                                m11143p = m11148u(b, b2);
                                            } else {
                                                if (m11127B(b, b2)) {
                                                    m11150w(b2);
                                                } else if (m11129D(b, b2)) {
                                                    m11152y(b, b2);
                                                } else if (m11134I(b, b2)) {
                                                    this.f9881u.f9892f = b2 - 32;
                                                } else if (m11128C(b, b2)) {
                                                    m11151x(b2);
                                                }
                                                z2 = true;
                                            }
                                            c2313a.mo8609e(m11143p);
                                            z2 = true;
                                        } else {
                                            this.f9881u.mo8609e(m11143p(b));
                                            if ((b2 & 224) != 0) {
                                                c2313a = this.f9881u;
                                                m11143p = m11143p(b2);
                                                c2313a.mo8609e(m11143p);
                                            }
                                            z2 = true;
                                        }
                                    }
                                } else if (z3) {
                                    m11137L();
                                    z2 = true;
                                }
                            }
                        }
                    }
                    z = false;
                    this.f9886z = z;
                    if (!m11131F(z, b, b2)) {
                    }
                }
            }
        }
        if (z2) {
            int i2 = this.f9884x;
            if (i2 != 1 && i2 != 3) {
                return;
            }
            this.f9882v = m11145r();
            this.f9874F = mo8634j();
        }
    }

    @Override // p063c.p118i.p119a.p120a.p154n2.p155n.AbstractC2319e, p063c.p118i.p119a.p120a.p124e2.AbstractC1745c
    public void flush() {
        super.flush();
        this.f9882v = null;
        this.f9883w = null;
        m11138M(0);
        m11139N(4);
        m11137L();
        this.f9886z = false;
        this.f9869A = false;
        this.f9870B = (byte) 0;
        this.f9871C = (byte) 0;
        this.f9872D = 0;
        this.f9873E = true;
        this.f9874F = -9223372036854775807L;
    }

    @Override // p063c.p118i.p119a.p120a.p154n2.p155n.AbstractC2319e
    /* renamed from: g */
    public /* bridge */ /* synthetic */ C2306j mo8605g() {
        return super.mo7389c();
    }

    @Override // p063c.p118i.p119a.p120a.p154n2.p155n.AbstractC2319e, p063c.p118i.p119a.p120a.p124e2.AbstractC1745c
    /* renamed from: h */
    public AbstractC2307k mo7388b() {
        AbstractC2307k mo8633i;
        AbstractC2307k mo7388b = super.mo7388b();
        if (mo7388b != null) {
            return mo7388b;
        }
        if (!m11140O() || (mo8633i = mo8633i()) == null) {
            return null;
        }
        this.f9882v = Collections.emptyList();
        this.f9874F = -9223372036854775807L;
        mo8633i.mo8599o(mo8634j(), mo8603e(), Long.MAX_VALUE);
        return mo8633i;
    }

    @Override // p063c.p118i.p119a.p120a.p154n2.p155n.AbstractC2319e
    /* renamed from: k */
    protected boolean mo8607k() {
        return this.f9882v != this.f9883w;
    }

    @Override // p063c.p118i.p119a.p120a.p154n2.p155n.AbstractC2319e
    /* renamed from: l */
    public /* bridge */ /* synthetic */ void mo8608l(C2306j c2306j) {
        super.mo7390d(c2306j);
    }

    @Override // p063c.p118i.p119a.p120a.p154n2.p155n.AbstractC2319e, p063c.p118i.p119a.p120a.p124e2.AbstractC1745c
    public void release() {
    }
}
