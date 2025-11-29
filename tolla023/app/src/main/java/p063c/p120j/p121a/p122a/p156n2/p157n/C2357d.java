package p063c.p120j.p121a.p122a.p156n2.p157n;

import android.graphics.Color;
import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import com.taobao.sophix.PatchStatus;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;
import p063c.p120j.p121a.p122a.p156n2.AbstractC2343f;
import p063c.p120j.p121a.p122a.p156n2.AbstractC2349k;
import p063c.p120j.p121a.p122a.p156n2.C2338c;
import p063c.p120j.p121a.p122a.p156n2.C2348j;
import p063c.p120j.p121a.p122a.p167p2.C2459a0;
import p063c.p120j.p121a.p122a.p167p2.C2461b0;
import p063c.p120j.p121a.p122a.p167p2.C2469f;
import p063c.p120j.p121a.p122a.p167p2.C2482i;
import p063c.p120j.p121a.p122a.p167p2.C2509u;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: c.j.a.a.n2.n.d */
/* loaded from: classes.dex */
public final class C2357d extends AbstractC2361e {

    /* renamed from: g */
    private final C2461b0 f9932g = new C2461b0();

    /* renamed from: h */
    private final C2459a0 f9933h = new C2459a0();

    /* renamed from: i */
    private int f9934i = -1;

    /* renamed from: j */
    private final boolean f9935j;

    /* renamed from: k */
    private final int f9936k;

    /* renamed from: l */
    private final C2359b[] f9937l;

    /* renamed from: m */
    private C2359b f9938m;

    /* renamed from: n */
    private List<C2338c> f9939n;

    /* renamed from: o */
    private List<C2338c> f9940o;

    /* renamed from: p */
    private C2360c f9941p;

    /* renamed from: q */
    private int f9942q;

    /* renamed from: c.j.a.a.n2.n.d$a */
    /* loaded from: classes.dex */
    public static final class C2358a {

        /* renamed from: a */
        public final C2338c f9943a;

        /* renamed from: b */
        public final int f9944b;

        public C2358a(CharSequence charSequence, Layout.Alignment alignment, float f, int i, int i2, float f2, int i3, float f3, boolean z, int i4, int i5) {
            C2338c.C2340b m19137l = new C2338c.C2340b().m19136m(charSequence).m19135n(alignment).m19141h(f, i).m19140i(i2).m19139j(f2).m19138k(i3).m19137l(f3);
            if (z) {
                m19137l.m19132q(i4);
            }
            this.f9943a = m19137l.m19148a();
            this.f9944b = i5;
        }
    }

    /* renamed from: c.j.a.a.n2.n.d$b */
    /* loaded from: classes.dex */
    public static final class C2359b {

        /* renamed from: b */
        public static final int f9946b;

        /* renamed from: c */
        public static final int f9947c;

        /* renamed from: h */
        private static final int[] f9952h;

        /* renamed from: k */
        private static final int[] f9955k;

        /* renamed from: A */
        private int f9956A;

        /* renamed from: B */
        private int f9957B;

        /* renamed from: C */
        private int f9958C;

        /* renamed from: D */
        private int f9959D;

        /* renamed from: E */
        private int f9960E;

        /* renamed from: F */
        private int f9961F;

        /* renamed from: G */
        private int f9962G;

        /* renamed from: l */
        private final List<SpannableString> f9963l = new ArrayList();

        /* renamed from: m */
        private final SpannableStringBuilder f9964m = new SpannableStringBuilder();

        /* renamed from: n */
        private boolean f9965n;

        /* renamed from: o */
        private boolean f9966o;

        /* renamed from: p */
        private int f9967p;

        /* renamed from: q */
        private boolean f9968q;

        /* renamed from: r */
        private int f9969r;

        /* renamed from: s */
        private int f9970s;

        /* renamed from: t */
        private int f9971t;

        /* renamed from: u */
        private int f9972u;

        /* renamed from: v */
        private boolean f9973v;

        /* renamed from: w */
        private int f9974w;

        /* renamed from: x */
        private int f9975x;

        /* renamed from: y */
        private int f9976y;

        /* renamed from: z */
        private int f9977z;

        /* renamed from: a */
        public static final int f9945a = m19038h(2, 2, 2, 0);

        /* renamed from: d */
        private static final int[] f9948d = {0, 0, 0, 0, 0, 2, 0};

        /* renamed from: e */
        private static final int[] f9949e = {0, 0, 0, 0, 0, 0, 2};

        /* renamed from: f */
        private static final int[] f9950f = {3, 3, 3, 3, 3, 3, 1};

        /* renamed from: g */
        private static final boolean[] f9951g = {false, false, false, true, true, true, false};

        /* renamed from: i */
        private static final int[] f9953i = {0, 1, 2, 3, 4, 3, 4};

        /* renamed from: j */
        private static final int[] f9954j = {0, 0, 0, 0, 0, 3, 3};

        static {
            int m19038h = m19038h(0, 0, 0, 0);
            f9946b = m19038h;
            int m19038h2 = m19038h(0, 0, 0, 3);
            f9947c = m19038h2;
            f9952h = new int[]{m19038h, m19038h2, m19038h, m19038h, m19038h2, m19038h, m19038h};
            f9955k = new int[]{m19038h, m19038h, m19038h, m19038h, m19038h, m19038h2, m19038h2};
        }

        public C2359b() {
            m19034l();
        }

        /* renamed from: g */
        public static int m19039g(int i, int i2, int i3) {
            return m19038h(i, i2, i3, 0);
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
        /* JADX WARN: Removed duplicated region for block: B:12:0x002b  */
        /* JADX WARN: Removed duplicated region for block: B:14:0x0031  */
        /* JADX WARN: Removed duplicated region for block: B:18:0x002e  */
        /* JADX WARN: Removed duplicated region for block: B:19:0x0028  */
        /* renamed from: h */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public static int m19038h(int i, int i2, int i3, int i4) {
            int i5;
            int i6 = 0;
            C2469f.m18569c(i, 0, 4);
            C2469f.m18569c(i2, 0, 4);
            C2469f.m18569c(i3, 0, 4);
            C2469f.m18569c(i4, 0, 4);
            if (i4 != 0 && i4 != 1) {
                if (i4 == 2) {
                    i5 = 127;
                } else if (i4 == 3) {
                    i5 = 0;
                }
                int i7 = i <= 1 ? 255 : 0;
                int i8 = i2 <= 1 ? 255 : 0;
                if (i3 > 1) {
                    i6 = 255;
                }
                return Color.argb(i5, i7, i8, i6);
            }
            i5 = 255;
            if (i <= 1) {
            }
            if (i2 <= 1) {
            }
            if (i3 > 1) {
            }
            return Color.argb(i5, i7, i8, i6);
        }

        /* renamed from: a */
        public void m19045a(char c) {
            if (c != '\n') {
                this.f9964m.append(c);
                return;
            }
            this.f9963l.add(m19042d());
            this.f9964m.clear();
            if (this.f9956A != -1) {
                this.f9956A = 0;
            }
            if (this.f9957B != -1) {
                this.f9957B = 0;
            }
            if (this.f9958C != -1) {
                this.f9958C = 0;
            }
            if (this.f9960E != -1) {
                this.f9960E = 0;
            }
            while (true) {
                if ((!this.f9973v || this.f9963l.size() < this.f9972u) && this.f9963l.size() < 15) {
                    return;
                }
                this.f9963l.remove(0);
            }
        }

        /* renamed from: b */
        public void m19044b() {
            int length = this.f9964m.length();
            if (length > 0) {
                this.f9964m.delete(length - 1, length);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:20:0x0067  */
        /* JADX WARN: Removed duplicated region for block: B:23:0x0093  */
        /* JADX WARN: Removed duplicated region for block: B:26:0x00a0  */
        /* JADX WARN: Removed duplicated region for block: B:29:0x00ae  */
        /* JADX WARN: Removed duplicated region for block: B:32:0x00a2  */
        /* JADX WARN: Removed duplicated region for block: B:36:0x0095  */
        /* JADX WARN: Removed duplicated region for block: B:40:0x0072  */
        /* renamed from: c */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public C2358a m19043c() {
            Layout.Alignment alignment;
            float f;
            float f2;
            int i;
            if (m19036j()) {
                return null;
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            boolean z = false;
            for (int i2 = 0; i2 < this.f9963l.size(); i2++) {
                spannableStringBuilder.append((CharSequence) this.f9963l.get(i2));
                spannableStringBuilder.append('\n');
            }
            spannableStringBuilder.append((CharSequence) m19042d());
            int i3 = this.f9974w;
            if (i3 != 0) {
                if (i3 == 1) {
                    alignment = Layout.Alignment.ALIGN_OPPOSITE;
                } else if (i3 == 2) {
                    alignment = Layout.Alignment.ALIGN_CENTER;
                } else if (i3 != 3) {
                    int i4 = this.f9974w;
                    StringBuilder sb = new StringBuilder(43);
                    sb.append("Unexpected justification value: ");
                    sb.append(i4);
                    throw new IllegalArgumentException(sb.toString());
                }
                Layout.Alignment alignment2 = alignment;
                if (!this.f9968q) {
                    f = this.f9970s / 99.0f;
                    f2 = this.f9969r / 99.0f;
                } else {
                    f = this.f9970s / 209.0f;
                    f2 = this.f9969r / 74.0f;
                }
                float f3 = (f * 0.9f) + 0.05f;
                float f4 = (f2 * 0.9f) + 0.05f;
                int i5 = this.f9971t;
                int i6 = i5 / 3 != 0 ? 0 : i5 / 3 == 1 ? 1 : 2;
                int i7 = i5 % 3 != 0 ? 0 : i5 % 3 == 1 ? 1 : 2;
                i = this.f9977z;
                if (i != f9946b) {
                    z = true;
                }
                return new C2358a(spannableStringBuilder, alignment2, f4, 0, i6, f3, i7, -3.4028235E38f, z, i, this.f9967p);
            }
            alignment = Layout.Alignment.ALIGN_NORMAL;
            Layout.Alignment alignment22 = alignment;
            if (!this.f9968q) {
            }
            float f32 = (f * 0.9f) + 0.05f;
            float f42 = (f2 * 0.9f) + 0.05f;
            int i52 = this.f9971t;
            if (i52 / 3 != 0) {
            }
            if (i52 % 3 != 0) {
            }
            i = this.f9977z;
            if (i != f9946b) {
            }
            return new C2358a(spannableStringBuilder, alignment22, f42, 0, i6, f32, i7, -3.4028235E38f, z, i, this.f9967p);
        }

        /* renamed from: d */
        public SpannableString m19042d() {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.f9964m);
            int length = spannableStringBuilder.length();
            if (length > 0) {
                if (this.f9956A != -1) {
                    spannableStringBuilder.setSpan(new StyleSpan(2), this.f9956A, length, 33);
                }
                if (this.f9957B != -1) {
                    spannableStringBuilder.setSpan(new UnderlineSpan(), this.f9957B, length, 33);
                }
                if (this.f9958C != -1) {
                    spannableStringBuilder.setSpan(new ForegroundColorSpan(this.f9959D), this.f9958C, length, 33);
                }
                if (this.f9960E != -1) {
                    spannableStringBuilder.setSpan(new BackgroundColorSpan(this.f9961F), this.f9960E, length, 33);
                }
            }
            return new SpannableString(spannableStringBuilder);
        }

        /* renamed from: e */
        public void m19041e() {
            this.f9963l.clear();
            this.f9964m.clear();
            this.f9956A = -1;
            this.f9957B = -1;
            this.f9958C = -1;
            this.f9960E = -1;
            this.f9962G = 0;
        }

        /* renamed from: f */
        public void m19040f(boolean z, boolean z2, boolean z3, int i, boolean z4, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            this.f9965n = true;
            this.f9966o = z;
            this.f9973v = z2;
            this.f9967p = i;
            this.f9968q = z4;
            this.f9969r = i2;
            this.f9970s = i3;
            this.f9971t = i6;
            int i9 = i4 + 1;
            if (this.f9972u != i9) {
                this.f9972u = i9;
                while (true) {
                    if ((!z2 || this.f9963l.size() < this.f9972u) && this.f9963l.size() < 15) {
                        break;
                    }
                    this.f9963l.remove(0);
                }
            }
            if (i7 != 0 && this.f9975x != i7) {
                this.f9975x = i7;
                int i10 = i7 - 1;
                m19029q(f9952h[i10], f9947c, f9951g[i10], 0, f9949e[i10], f9950f[i10], f9948d[i10]);
            }
            if (i8 == 0 || this.f9976y == i8) {
                return;
            }
            this.f9976y = i8;
            int i11 = i8 - 1;
            m19033m(0, 1, 1, false, false, f9954j[i11], f9953i[i11]);
            m19032n(f9945a, f9955k[i11], f9946b);
        }

        /* renamed from: i */
        public boolean m19037i() {
            return this.f9965n;
        }

        /* renamed from: j */
        public boolean m19036j() {
            return !m19037i() || (this.f9963l.isEmpty() && this.f9964m.length() == 0);
        }

        /* renamed from: k */
        public boolean m19035k() {
            return this.f9966o;
        }

        /* renamed from: l */
        public void m19034l() {
            m19041e();
            this.f9965n = false;
            this.f9966o = false;
            this.f9967p = 4;
            this.f9968q = false;
            this.f9969r = 0;
            this.f9970s = 0;
            this.f9971t = 0;
            this.f9972u = 15;
            this.f9973v = true;
            this.f9974w = 0;
            this.f9975x = 0;
            this.f9976y = 0;
            int i = f9946b;
            this.f9977z = i;
            this.f9959D = f9945a;
            this.f9961F = i;
        }

        /* renamed from: m */
        public void m19033m(int i, int i2, int i3, boolean z, boolean z2, int i4, int i5) {
            if (this.f9956A != -1) {
                if (!z) {
                    this.f9964m.setSpan(new StyleSpan(2), this.f9956A, this.f9964m.length(), 33);
                    this.f9956A = -1;
                }
            } else if (z) {
                this.f9956A = this.f9964m.length();
            }
            if (this.f9957B == -1) {
                if (!z2) {
                    return;
                }
                this.f9957B = this.f9964m.length();
            } else if (z2) {
            } else {
                this.f9964m.setSpan(new UnderlineSpan(), this.f9957B, this.f9964m.length(), 33);
                this.f9957B = -1;
            }
        }

        /* renamed from: n */
        public void m19032n(int i, int i2, int i3) {
            if (this.f9958C != -1 && this.f9959D != i) {
                this.f9964m.setSpan(new ForegroundColorSpan(this.f9959D), this.f9958C, this.f9964m.length(), 33);
            }
            if (i != f9945a) {
                this.f9958C = this.f9964m.length();
                this.f9959D = i;
            }
            if (this.f9960E != -1 && this.f9961F != i2) {
                this.f9964m.setSpan(new BackgroundColorSpan(this.f9961F), this.f9960E, this.f9964m.length(), 33);
            }
            if (i2 != f9946b) {
                this.f9960E = this.f9964m.length();
                this.f9961F = i2;
            }
        }

        /* renamed from: o */
        public void m19031o(int i, int i2) {
            if (this.f9962G != i) {
                m19045a('\n');
            }
            this.f9962G = i;
        }

        /* renamed from: p */
        public void m19030p(boolean z) {
            this.f9966o = z;
        }

        /* renamed from: q */
        public void m19029q(int i, int i2, boolean z, int i3, int i4, int i5, int i6) {
            this.f9977z = i;
            this.f9974w = i6;
        }
    }

    /* renamed from: c.j.a.a.n2.n.d$c */
    /* loaded from: classes.dex */
    public static final class C2360c {

        /* renamed from: a */
        public final int f9978a;

        /* renamed from: b */
        public final int f9979b;

        /* renamed from: c */
        public final byte[] f9980c;

        /* renamed from: d */
        int f9981d = 0;

        public C2360c(int i, int i2) {
            this.f9978a = i;
            this.f9979b = i2;
            this.f9980c = new byte[(i2 * 2) - 1];
        }
    }

    public C2357d(int i, List<byte[]> list) {
        boolean z = true;
        this.f9936k = i == -1 ? 1 : i;
        this.f9935j = (list == null || !C2482i.m18526h(list)) ? false : z;
        this.f9937l = new C2359b[8];
        for (int i2 = 0; i2 < 8; i2++) {
            this.f9937l[i2] = new C2359b();
        }
        this.f9938m = this.f9937l[0];
    }

    /* renamed from: A */
    private void m19063A() {
        int m19038h = C2359b.m19038h(this.f9933h.m18643h(2), this.f9933h.m18643h(2), this.f9933h.m18643h(2), this.f9933h.m18643h(2));
        int m19038h2 = C2359b.m19038h(this.f9933h.m18643h(2), this.f9933h.m18643h(2), this.f9933h.m18643h(2), this.f9933h.m18643h(2));
        this.f9933h.m18633r(2);
        this.f9938m.m19032n(m19038h, m19038h2, C2359b.m19039g(this.f9933h.m18643h(2), this.f9933h.m18643h(2), this.f9933h.m18643h(2)));
    }

    /* renamed from: B */
    private void m19062B() {
        this.f9933h.m18633r(4);
        int m18643h = this.f9933h.m18643h(4);
        this.f9933h.m18633r(2);
        this.f9938m.m19031o(m18643h, this.f9933h.m18643h(6));
    }

    /* renamed from: C */
    private void m19061C() {
        int m19038h = C2359b.m19038h(this.f9933h.m18643h(2), this.f9933h.m18643h(2), this.f9933h.m18643h(2), this.f9933h.m18643h(2));
        int m18643h = this.f9933h.m18643h(2);
        int m19039g = C2359b.m19039g(this.f9933h.m18643h(2), this.f9933h.m18643h(2), this.f9933h.m18643h(2));
        if (this.f9933h.m18644g()) {
            m18643h |= 4;
        }
        boolean m18644g = this.f9933h.m18644g();
        int m18643h2 = this.f9933h.m18643h(2);
        int m18643h3 = this.f9933h.m18643h(2);
        int m18643h4 = this.f9933h.m18643h(2);
        this.f9933h.m18633r(8);
        this.f9938m.m19029q(m19038h, m19039g, m18644g, m18643h, m18643h2, m18643h3, m18643h4);
    }

    @RequiresNonNull({"currentDtvCcPacket"})
    /* renamed from: E */
    private void m19059E() {
        StringBuilder sb;
        String str;
        C2360c c2360c = this.f9941p;
        int i = c2360c.f9981d;
        int i2 = c2360c.f9979b;
        if (i != (i2 * 2) - 1) {
            int i3 = c2360c.f9978a;
            StringBuilder sb2 = new StringBuilder(115);
            sb2.append("DtvCcPacket ended prematurely; size is ");
            sb2.append((i2 * 2) - 1);
            sb2.append(", but current index is ");
            sb2.append(i);
            sb2.append(" (sequence number ");
            sb2.append(i3);
            sb2.append(");");
            C2509u.m18309b("Cea708Decoder", sb2.toString());
        }
        C2459a0 c2459a0 = this.f9933h;
        C2360c c2360c2 = this.f9941p;
        c2459a0.m18636o(c2360c2.f9980c, c2360c2.f9981d);
        int m18643h = this.f9933h.m18643h(3);
        int m18643h2 = this.f9933h.m18643h(5);
        if (m18643h == 7) {
            this.f9933h.m18633r(2);
            m18643h = this.f9933h.m18643h(6);
            if (m18643h < 7) {
                StringBuilder sb3 = new StringBuilder(44);
                sb3.append("Invalid extended service number: ");
                sb3.append(m18643h);
                C2509u.m18303h("Cea708Decoder", sb3.toString());
            }
        }
        if (m18643h2 == 0) {
            if (m18643h == 0) {
                return;
            }
            StringBuilder sb4 = new StringBuilder(59);
            sb4.append("serviceNumber is non-zero (");
            sb4.append(m18643h);
            sb4.append(") when blockSize is 0");
            C2509u.m18303h("Cea708Decoder", sb4.toString());
        } else if (m18643h != this.f9936k) {
        } else {
            boolean z = false;
            while (this.f9933h.m18649b() > 0) {
                int m18643h3 = this.f9933h.m18643h(8);
                if (m18643h3 == 16) {
                    m18643h3 = this.f9933h.m18643h(8);
                    if (m18643h3 <= 31) {
                        m19053s(m18643h3);
                    } else {
                        if (m18643h3 <= 127) {
                            m19048x(m18643h3);
                        } else if (m18643h3 <= 159) {
                            m19052t(m18643h3);
                        } else if (m18643h3 <= 255) {
                            m19047y(m18643h3);
                        } else {
                            sb = new StringBuilder(37);
                            str = "Invalid extended command: ";
                            sb.append(str);
                            sb.append(m18643h3);
                            C2509u.m18303h("Cea708Decoder", sb.toString());
                        }
                        z = true;
                    }
                } else if (m18643h3 <= 31) {
                    m19055q(m18643h3);
                } else {
                    if (m18643h3 <= 127) {
                        m19050v(m18643h3);
                    } else if (m18643h3 <= 159) {
                        m19054r(m18643h3);
                    } else if (m18643h3 <= 255) {
                        m19049w(m18643h3);
                    } else {
                        sb = new StringBuilder(33);
                        str = "Invalid base command: ";
                        sb.append(str);
                        sb.append(m18643h3);
                        C2509u.m18303h("Cea708Decoder", sb.toString());
                    }
                    z = true;
                }
            }
            if (!z) {
                return;
            }
            this.f9939n = m19056p();
        }
    }

    /* renamed from: F */
    private void m19058F() {
        for (int i = 0; i < 8; i++) {
            this.f9937l[i].m19034l();
        }
    }

    /* renamed from: o */
    private void m19057o() {
        if (this.f9941p == null) {
            return;
        }
        m19059E();
        this.f9941p = null;
    }

    /* renamed from: p */
    private List<C2338c> m19056p() {
        C2358a m19043c;
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < 8; i++) {
            if (!this.f9937l[i].m19036j() && this.f9937l[i].m19035k() && (m19043c = this.f9937l[i].m19043c()) != null) {
                arrayList.add(m19043c);
            }
        }
        Collections.sort(arrayList, C2352a.f9893a);
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            arrayList2.add(((C2358a) arrayList.get(i2)).f9943a);
        }
        return Collections.unmodifiableList(arrayList2);
    }

    /* renamed from: q */
    private void m19055q(int i) {
        C2459a0 c2459a0;
        if (i != 0) {
            if (i == 3) {
                this.f9939n = m19056p();
                return;
            }
            int i2 = 8;
            if (i == 8) {
                this.f9938m.m19044b();
                return;
            }
            switch (i) {
                case 12:
                    m19058F();
                    return;
                case 13:
                    this.f9938m.m19045a('\n');
                    return;
                case 14:
                    return;
                default:
                    if (i >= 17 && i <= 23) {
                        StringBuilder sb = new StringBuilder(55);
                        sb.append("Currently unsupported COMMAND_EXT1 Command: ");
                        sb.append(i);
                        C2509u.m18303h("Cea708Decoder", sb.toString());
                        c2459a0 = this.f9933h;
                    } else if (i < 24 || i > 31) {
                        StringBuilder sb2 = new StringBuilder(31);
                        sb2.append("Invalid C0 command: ");
                        sb2.append(i);
                        C2509u.m18303h("Cea708Decoder", sb2.toString());
                        return;
                    } else {
                        StringBuilder sb3 = new StringBuilder(54);
                        sb3.append("Currently unsupported COMMAND_P16 Command: ");
                        sb3.append(i);
                        C2509u.m18303h("Cea708Decoder", sb3.toString());
                        c2459a0 = this.f9933h;
                        i2 = 16;
                    }
                    c2459a0.m18633r(i2);
                    return;
            }
        }
    }

    /* renamed from: r */
    private void m19054r(int i) {
        C2359b c2359b;
        C2359b c2359b2;
        C2459a0 c2459a0;
        int i2 = 16;
        int i3 = 1;
        switch (i) {
            case 128:
            case 129:
            case 130:
            case PatchStatus.CODE_LOAD_LIB_UNDEFINED /* 131 */:
            case PatchStatus.CODE_LOAD_LIB_CPUABIS /* 132 */:
            case PatchStatus.CODE_LOAD_LIB_JSON /* 133 */:
            case PatchStatus.CODE_LOAD_LIB_LOST /* 134 */:
            case PatchStatus.CODE_LOAD_LIB_UNZIP /* 135 */:
                int i4 = i - 128;
                if (this.f9942q == i4) {
                    return;
                }
                this.f9942q = i4;
                c2359b = this.f9937l[i4];
                this.f9938m = c2359b;
                return;
            case PatchStatus.CODE_LOAD_LIB_INJECT /* 136 */:
                while (i3 <= 8) {
                    if (this.f9933h.m18644g()) {
                        this.f9937l[8 - i3].m19041e();
                    }
                    i3++;
                }
                return;
            case PatchStatus.CODE_LOAD_LIB_NS /* 137 */:
                for (int i5 = 1; i5 <= 8; i5++) {
                    if (this.f9933h.m18644g()) {
                        this.f9937l[8 - i5].m19030p(true);
                    }
                }
                return;
            case 138:
                while (i3 <= 8) {
                    if (this.f9933h.m18644g()) {
                        this.f9937l[8 - i3].m19030p(false);
                    }
                    i3++;
                }
                return;
            case 139:
                for (int i6 = 1; i6 <= 8; i6++) {
                    if (this.f9933h.m18644g()) {
                        this.f9937l[8 - i6].m19030p(!c2359b2.m19035k());
                    }
                }
                return;
            case 140:
                while (i3 <= 8) {
                    if (this.f9933h.m18644g()) {
                        this.f9937l[8 - i3].m19034l();
                    }
                    i3++;
                }
                return;
            case 141:
                this.f9933h.m18633r(8);
                return;
            case 142:
                return;
            case 143:
                m19058F();
                return;
            case IjkMediaMeta.FF_PROFILE_H264_HIGH_444 /* 144 */:
                if (this.f9938m.m19037i()) {
                    m19046z();
                    return;
                }
                c2459a0 = this.f9933h;
                c2459a0.m18633r(i2);
                return;
            case 145:
                if (this.f9938m.m19037i()) {
                    m19063A();
                    return;
                }
                c2459a0 = this.f9933h;
                i2 = 24;
                c2459a0.m18633r(i2);
                return;
            case 146:
                if (this.f9938m.m19037i()) {
                    m19062B();
                    return;
                }
                c2459a0 = this.f9933h;
                c2459a0.m18633r(i2);
                return;
            case 147:
            case 148:
            case 149:
            case 150:
            default:
                StringBuilder sb = new StringBuilder(31);
                sb.append("Invalid C1 command: ");
                sb.append(i);
                C2509u.m18303h("Cea708Decoder", sb.toString());
                return;
            case 151:
                if (this.f9938m.m19037i()) {
                    m19061C();
                    return;
                }
                c2459a0 = this.f9933h;
                i2 = 32;
                c2459a0.m18633r(i2);
                return;
            case 152:
            case 153:
            case 154:
            case 155:
            case 156:
            case 157:
            case 158:
            case 159:
                int i7 = i - 152;
                m19051u(i7);
                if (this.f9942q == i7) {
                    return;
                }
                this.f9942q = i7;
                c2359b = this.f9937l[i7];
                this.f9938m = c2359b;
                return;
        }
    }

    /* renamed from: s */
    private void m19053s(int i) {
        C2459a0 c2459a0;
        int i2;
        if (i <= 7) {
            return;
        }
        if (i <= 15) {
            c2459a0 = this.f9933h;
            i2 = 8;
        } else if (i <= 23) {
            c2459a0 = this.f9933h;
            i2 = 16;
        } else if (i > 31) {
            return;
        } else {
            c2459a0 = this.f9933h;
            i2 = 24;
        }
        c2459a0.m18633r(i2);
    }

    /* renamed from: t */
    private void m19052t(int i) {
        C2459a0 c2459a0;
        int i2;
        if (i <= 135) {
            c2459a0 = this.f9933h;
            i2 = 32;
        } else if (i > 143) {
            if (i > 159) {
                return;
            }
            this.f9933h.m18633r(2);
            this.f9933h.m18633r(this.f9933h.m18643h(6) * 8);
            return;
        } else {
            c2459a0 = this.f9933h;
            i2 = 40;
        }
        c2459a0.m18633r(i2);
    }

    /* renamed from: u */
    private void m19051u(int i) {
        C2359b c2359b = this.f9937l[i];
        this.f9933h.m18633r(2);
        boolean m18644g = this.f9933h.m18644g();
        boolean m18644g2 = this.f9933h.m18644g();
        boolean m18644g3 = this.f9933h.m18644g();
        int m18643h = this.f9933h.m18643h(3);
        boolean m18644g4 = this.f9933h.m18644g();
        int m18643h2 = this.f9933h.m18643h(7);
        int m18643h3 = this.f9933h.m18643h(8);
        int m18643h4 = this.f9933h.m18643h(4);
        int m18643h5 = this.f9933h.m18643h(4);
        this.f9933h.m18633r(2);
        int m18643h6 = this.f9933h.m18643h(6);
        this.f9933h.m18633r(2);
        c2359b.m19040f(m18644g, m18644g2, m18644g3, m18643h, m18644g4, m18643h2, m18643h3, m18643h5, m18643h6, m18643h4, this.f9933h.m18643h(3), this.f9933h.m18643h(3));
    }

    /* renamed from: v */
    private void m19050v(int i) {
        if (i == 127) {
            this.f9938m.m19045a((char) 9835);
        } else {
            this.f9938m.m19045a((char) (i & 255));
        }
    }

    /* renamed from: w */
    private void m19049w(int i) {
        this.f9938m.m19045a((char) (i & 255));
    }

    /* renamed from: x */
    private void m19048x(int i) {
        C2359b c2359b;
        char c = ' ';
        if (i == 32) {
            c2359b = this.f9938m;
        } else if (i == 33) {
            c2359b = this.f9938m;
            c = 160;
        } else if (i == 37) {
            c2359b = this.f9938m;
            c = 8230;
        } else if (i == 42) {
            c2359b = this.f9938m;
            c = 352;
        } else if (i == 44) {
            c2359b = this.f9938m;
            c = 338;
        } else if (i == 63) {
            c2359b = this.f9938m;
            c = 376;
        } else if (i == 57) {
            c2359b = this.f9938m;
            c = 8482;
        } else if (i == 58) {
            c2359b = this.f9938m;
            c = 353;
        } else if (i == 60) {
            c2359b = this.f9938m;
            c = 339;
        } else if (i != 61) {
            switch (i) {
                case 48:
                    c2359b = this.f9938m;
                    c = 9608;
                    break;
                case 49:
                    c2359b = this.f9938m;
                    c = 8216;
                    break;
                case 50:
                    c2359b = this.f9938m;
                    c = 8217;
                    break;
                case 51:
                    c2359b = this.f9938m;
                    c = 8220;
                    break;
                case 52:
                    c2359b = this.f9938m;
                    c = 8221;
                    break;
                case 53:
                    c2359b = this.f9938m;
                    c = 8226;
                    break;
                default:
                    switch (i) {
                        case 118:
                            c2359b = this.f9938m;
                            c = 8539;
                            break;
                        case 119:
                            c2359b = this.f9938m;
                            c = 8540;
                            break;
                        case 120:
                            c2359b = this.f9938m;
                            c = 8541;
                            break;
                        case 121:
                            c2359b = this.f9938m;
                            c = 8542;
                            break;
                        case 122:
                            c2359b = this.f9938m;
                            c = 9474;
                            break;
                        case 123:
                            c2359b = this.f9938m;
                            c = 9488;
                            break;
                        case 124:
                            c2359b = this.f9938m;
                            c = 9492;
                            break;
                        case 125:
                            c2359b = this.f9938m;
                            c = 9472;
                            break;
                        case 126:
                            c2359b = this.f9938m;
                            c = 9496;
                            break;
                        case 127:
                            c2359b = this.f9938m;
                            c = 9484;
                            break;
                        default:
                            StringBuilder sb = new StringBuilder(33);
                            sb.append("Invalid G2 character: ");
                            sb.append(i);
                            C2509u.m18303h("Cea708Decoder", sb.toString());
                            return;
                    }
            }
        } else {
            c2359b = this.f9938m;
            c = 8480;
        }
        c2359b.m19045a(c);
    }

    /* renamed from: y */
    private void m19047y(int i) {
        C2359b c2359b;
        char c;
        if (i == 160) {
            c2359b = this.f9938m;
            c = 13252;
        } else {
            StringBuilder sb = new StringBuilder(33);
            sb.append("Invalid G3 character: ");
            sb.append(i);
            C2509u.m18303h("Cea708Decoder", sb.toString());
            c2359b = this.f9938m;
            c = '_';
        }
        c2359b.m19045a(c);
    }

    /* renamed from: z */
    private void m19046z() {
        this.f9938m.m19033m(this.f9933h.m18643h(4), this.f9933h.m18643h(2), this.f9933h.m18643h(2), this.f9933h.m18644g(), this.f9933h.m18644g(), this.f9933h.m18643h(3), this.f9933h.m18643h(3));
    }

    @Override // p063c.p120j.p121a.p122a.p156n2.p157n.AbstractC2361e, p063c.p120j.p121a.p122a.p156n2.AbstractC2344g
    /* renamed from: a */
    public /* bridge */ /* synthetic */ void mo19028a(long j) {
        super.mo19028a(j);
    }

    @Override // p063c.p120j.p121a.p122a.p156n2.p157n.AbstractC2361e
    /* renamed from: e */
    protected AbstractC2343f mo19024e() {
        List<C2338c> list = this.f9939n;
        this.f9940o = list;
        return new C2365f((List) C2469f.m18567e(list));
    }

    @Override // p063c.p120j.p121a.p122a.p156n2.p157n.AbstractC2361e
    /* renamed from: f */
    protected void mo19023f(C2348j c2348j) {
        ByteBuffer byteBuffer = (ByteBuffer) C2469f.m18567e(c2348j.f7757c);
        this.f9932g.m18618N(byteBuffer.array(), byteBuffer.limit());
        while (this.f9932g.m18614a() >= 3) {
            int m18628D = this.f9932g.m18628D() & 7;
            int i = m18628D & 3;
            boolean z = false;
            boolean z2 = (m18628D & 4) == 4;
            byte m18628D2 = (byte) this.f9932g.m18628D();
            byte m18628D3 = (byte) this.f9932g.m18628D();
            if (i == 2 || i == 3) {
                if (z2) {
                    if (i == 3) {
                        m19057o();
                        int i2 = (m18628D2 & 192) >> 6;
                        int i3 = this.f9934i;
                        if (i3 != -1 && i2 != (i3 + 1) % 4) {
                            m19058F();
                            int i4 = this.f9934i;
                            StringBuilder sb = new StringBuilder(71);
                            sb.append("Sequence number discontinuity. previous=");
                            sb.append(i4);
                            sb.append(" current=");
                            sb.append(i2);
                            C2509u.m18303h("Cea708Decoder", sb.toString());
                        }
                        this.f9934i = i2;
                        int i5 = m18628D2 & 63;
                        if (i5 == 0) {
                            i5 = 64;
                        }
                        C2360c c2360c = new C2360c(i2, i5);
                        this.f9941p = c2360c;
                        byte[] bArr = c2360c.f9980c;
                        int i6 = c2360c.f9981d;
                        c2360c.f9981d = i6 + 1;
                        bArr[i6] = m18628D3;
                    } else {
                        if (i == 2) {
                            z = true;
                        }
                        C2469f.m18571a(z);
                        C2360c c2360c2 = this.f9941p;
                        if (c2360c2 == null) {
                            C2509u.m18308c("Cea708Decoder", "Encountered DTVCC_PACKET_DATA before DTVCC_PACKET_START");
                        } else {
                            byte[] bArr2 = c2360c2.f9980c;
                            int i7 = c2360c2.f9981d;
                            int i8 = i7 + 1;
                            c2360c2.f9981d = i8;
                            bArr2[i7] = m18628D2;
                            c2360c2.f9981d = i8 + 1;
                            bArr2[i8] = m18628D3;
                        }
                    }
                    C2360c c2360c3 = this.f9941p;
                    if (c2360c3.f9981d == (c2360c3.f9979b * 2) - 1) {
                        m19057o();
                    }
                }
            }
        }
    }

    @Override // p063c.p120j.p121a.p122a.p156n2.p157n.AbstractC2361e, p063c.p120j.p121a.p122a.p126e2.AbstractC1787c
    public void flush() {
        super.flush();
        this.f9939n = null;
        this.f9940o = null;
        this.f9942q = 0;
        this.f9938m = this.f9937l[0];
        m19058F();
        this.f9941p = null;
    }

    @Override // p063c.p120j.p121a.p122a.p156n2.p157n.AbstractC2361e
    /* renamed from: g */
    public /* bridge */ /* synthetic */ C2348j mo19022g() {
        return super.mo19026c();
    }

    @Override // p063c.p120j.p121a.p122a.p156n2.p157n.AbstractC2361e
    /* renamed from: h */
    public /* bridge */ /* synthetic */ AbstractC2349k mo19021h() {
        return super.mo19027b();
    }

    @Override // p063c.p120j.p121a.p122a.p156n2.p157n.AbstractC2361e
    /* renamed from: k */
    protected boolean mo19018k() {
        return this.f9939n != this.f9940o;
    }

    @Override // p063c.p120j.p121a.p122a.p156n2.p157n.AbstractC2361e
    /* renamed from: l */
    public /* bridge */ /* synthetic */ void mo19017l(C2348j c2348j) {
        super.mo19025d(c2348j);
    }

    @Override // p063c.p120j.p121a.p122a.p156n2.p157n.AbstractC2361e, p063c.p120j.p121a.p122a.p126e2.AbstractC1787c
    public /* bridge */ /* synthetic */ void release() {
        super.release();
    }
}
