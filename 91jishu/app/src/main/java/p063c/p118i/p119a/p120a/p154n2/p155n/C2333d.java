package p063c.p118i.p119a.p120a.p154n2.p155n;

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
import p063c.p118i.p119a.p120a.p154n2.AbstractC2319f;
import p063c.p118i.p119a.p120a.p154n2.AbstractC2325k;
import p063c.p118i.p119a.p120a.p154n2.C2314c;
import p063c.p118i.p119a.p120a.p154n2.C2324j;
import p063c.p118i.p119a.p120a.p165p2.C2435a0;
import p063c.p118i.p119a.p120a.p165p2.C2437b0;
import p063c.p118i.p119a.p120a.p165p2.C2445f;
import p063c.p118i.p119a.p120a.p165p2.C2458i;
import p063c.p118i.p119a.p120a.p165p2.C2485u;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: c.i.a.a.n2.n.d */
/* loaded from: classes.dex */
public final class C2333d extends AbstractC2337e {

    /* renamed from: g */
    private final C2437b0 f9904g = new C2437b0();

    /* renamed from: h */
    private final C2435a0 f9905h = new C2435a0();

    /* renamed from: i */
    private int f9906i = -1;

    /* renamed from: j */
    private final boolean f9907j;

    /* renamed from: k */
    private final int f9908k;

    /* renamed from: l */
    private final C2335b[] f9909l;

    /* renamed from: m */
    private C2335b f9910m;

    /* renamed from: n */
    private List<C2314c> f9911n;

    /* renamed from: o */
    private List<C2314c> f9912o;

    /* renamed from: p */
    private C2336c f9913p;

    /* renamed from: q */
    private int f9914q;

    /* renamed from: c.i.a.a.n2.n.d$a */
    /* loaded from: classes.dex */
    public static final class C2334a {

        /* renamed from: a */
        public final C2314c f9915a;

        /* renamed from: b */
        public final int f9916b;

        public C2334a(CharSequence charSequence, Layout.Alignment alignment, float f, int i, int i2, float f2, int i3, float f3, boolean z, int i4, int i5) {
            C2314c.C2316b m18130l = new C2314c.C2316b().m18129m(charSequence).m18128n(alignment).m18134h(f, i).m18133i(i2).m18132j(f2).m18131k(i3).m18130l(f3);
            if (z) {
                m18130l.m18125q(i4);
            }
            this.f9915a = m18130l.m18141a();
            this.f9916b = i5;
        }
    }

    /* renamed from: c.i.a.a.n2.n.d$b */
    /* loaded from: classes.dex */
    public static final class C2335b {

        /* renamed from: b */
        public static final int f9918b;

        /* renamed from: c */
        public static final int f9919c;

        /* renamed from: h */
        private static final int[] f9924h;

        /* renamed from: k */
        private static final int[] f9927k;

        /* renamed from: A */
        private int f9928A;

        /* renamed from: B */
        private int f9929B;

        /* renamed from: C */
        private int f9930C;

        /* renamed from: D */
        private int f9931D;

        /* renamed from: E */
        private int f9932E;

        /* renamed from: F */
        private int f9933F;

        /* renamed from: G */
        private int f9934G;

        /* renamed from: l */
        private final List<SpannableString> f9935l = new ArrayList();

        /* renamed from: m */
        private final SpannableStringBuilder f9936m = new SpannableStringBuilder();

        /* renamed from: n */
        private boolean f9937n;

        /* renamed from: o */
        private boolean f9938o;

        /* renamed from: p */
        private int f9939p;

        /* renamed from: q */
        private boolean f9940q;

        /* renamed from: r */
        private int f9941r;

        /* renamed from: s */
        private int f9942s;

        /* renamed from: t */
        private int f9943t;

        /* renamed from: u */
        private int f9944u;

        /* renamed from: v */
        private boolean f9945v;

        /* renamed from: w */
        private int f9946w;

        /* renamed from: x */
        private int f9947x;

        /* renamed from: y */
        private int f9948y;

        /* renamed from: z */
        private int f9949z;

        /* renamed from: a */
        public static final int f9917a = m18031h(2, 2, 2, 0);

        /* renamed from: d */
        private static final int[] f9920d = {0, 0, 0, 0, 0, 2, 0};

        /* renamed from: e */
        private static final int[] f9921e = {0, 0, 0, 0, 0, 0, 2};

        /* renamed from: f */
        private static final int[] f9922f = {3, 3, 3, 3, 3, 3, 1};

        /* renamed from: g */
        private static final boolean[] f9923g = {false, false, false, true, true, true, false};

        /* renamed from: i */
        private static final int[] f9925i = {0, 1, 2, 3, 4, 3, 4};

        /* renamed from: j */
        private static final int[] f9926j = {0, 0, 0, 0, 0, 3, 3};

        static {
            int m18031h = m18031h(0, 0, 0, 0);
            f9918b = m18031h;
            int m18031h2 = m18031h(0, 0, 0, 3);
            f9919c = m18031h2;
            f9924h = new int[]{m18031h, m18031h2, m18031h, m18031h, m18031h2, m18031h, m18031h};
            f9927k = new int[]{m18031h, m18031h, m18031h, m18031h, m18031h, m18031h2, m18031h2};
        }

        public C2335b() {
            m18027l();
        }

        /* renamed from: g */
        public static int m18032g(int i, int i2, int i3) {
            return m18031h(i, i2, i3, 0);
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
        public static int m18031h(int i, int i2, int i3, int i4) {
            int i5;
            int i6 = 0;
            C2445f.m17562c(i, 0, 4);
            C2445f.m17562c(i2, 0, 4);
            C2445f.m17562c(i3, 0, 4);
            C2445f.m17562c(i4, 0, 4);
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
        public void m18038a(char c) {
            if (c != '\n') {
                this.f9936m.append(c);
                return;
            }
            this.f9935l.add(m18035d());
            this.f9936m.clear();
            if (this.f9928A != -1) {
                this.f9928A = 0;
            }
            if (this.f9929B != -1) {
                this.f9929B = 0;
            }
            if (this.f9930C != -1) {
                this.f9930C = 0;
            }
            if (this.f9932E != -1) {
                this.f9932E = 0;
            }
            while (true) {
                if ((!this.f9945v || this.f9935l.size() < this.f9944u) && this.f9935l.size() < 15) {
                    return;
                }
                this.f9935l.remove(0);
            }
        }

        /* renamed from: b */
        public void m18037b() {
            int length = this.f9936m.length();
            if (length > 0) {
                this.f9936m.delete(length - 1, length);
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
        public C2334a m18036c() {
            Layout.Alignment alignment;
            float f;
            float f2;
            int i;
            if (m18029j()) {
                return null;
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            boolean z = false;
            for (int i2 = 0; i2 < this.f9935l.size(); i2++) {
                spannableStringBuilder.append((CharSequence) this.f9935l.get(i2));
                spannableStringBuilder.append('\n');
            }
            spannableStringBuilder.append((CharSequence) m18035d());
            int i3 = this.f9946w;
            if (i3 != 0) {
                if (i3 == 1) {
                    alignment = Layout.Alignment.ALIGN_OPPOSITE;
                } else if (i3 == 2) {
                    alignment = Layout.Alignment.ALIGN_CENTER;
                } else if (i3 != 3) {
                    int i4 = this.f9946w;
                    StringBuilder sb = new StringBuilder(43);
                    sb.append("Unexpected justification value: ");
                    sb.append(i4);
                    throw new IllegalArgumentException(sb.toString());
                }
                Layout.Alignment alignment2 = alignment;
                if (!this.f9940q) {
                    f = this.f9942s / 99.0f;
                    f2 = this.f9941r / 99.0f;
                } else {
                    f = this.f9942s / 209.0f;
                    f2 = this.f9941r / 74.0f;
                }
                float f3 = (f * 0.9f) + 0.05f;
                float f4 = (f2 * 0.9f) + 0.05f;
                int i5 = this.f9943t;
                int i6 = i5 / 3 != 0 ? 0 : i5 / 3 == 1 ? 1 : 2;
                int i7 = i5 % 3 != 0 ? 0 : i5 % 3 == 1 ? 1 : 2;
                i = this.f9949z;
                if (i != f9918b) {
                    z = true;
                }
                return new C2334a(spannableStringBuilder, alignment2, f4, 0, i6, f3, i7, -3.4028235E38f, z, i, this.f9939p);
            }
            alignment = Layout.Alignment.ALIGN_NORMAL;
            Layout.Alignment alignment22 = alignment;
            if (!this.f9940q) {
            }
            float f32 = (f * 0.9f) + 0.05f;
            float f42 = (f2 * 0.9f) + 0.05f;
            int i52 = this.f9943t;
            if (i52 / 3 != 0) {
            }
            if (i52 % 3 != 0) {
            }
            i = this.f9949z;
            if (i != f9918b) {
            }
            return new C2334a(spannableStringBuilder, alignment22, f42, 0, i6, f32, i7, -3.4028235E38f, z, i, this.f9939p);
        }

        /* renamed from: d */
        public SpannableString m18035d() {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.f9936m);
            int length = spannableStringBuilder.length();
            if (length > 0) {
                if (this.f9928A != -1) {
                    spannableStringBuilder.setSpan(new StyleSpan(2), this.f9928A, length, 33);
                }
                if (this.f9929B != -1) {
                    spannableStringBuilder.setSpan(new UnderlineSpan(), this.f9929B, length, 33);
                }
                if (this.f9930C != -1) {
                    spannableStringBuilder.setSpan(new ForegroundColorSpan(this.f9931D), this.f9930C, length, 33);
                }
                if (this.f9932E != -1) {
                    spannableStringBuilder.setSpan(new BackgroundColorSpan(this.f9933F), this.f9932E, length, 33);
                }
            }
            return new SpannableString(spannableStringBuilder);
        }

        /* renamed from: e */
        public void m18034e() {
            this.f9935l.clear();
            this.f9936m.clear();
            this.f9928A = -1;
            this.f9929B = -1;
            this.f9930C = -1;
            this.f9932E = -1;
            this.f9934G = 0;
        }

        /* renamed from: f */
        public void m18033f(boolean z, boolean z2, boolean z3, int i, boolean z4, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            this.f9937n = true;
            this.f9938o = z;
            this.f9945v = z2;
            this.f9939p = i;
            this.f9940q = z4;
            this.f9941r = i2;
            this.f9942s = i3;
            this.f9943t = i6;
            int i9 = i4 + 1;
            if (this.f9944u != i9) {
                this.f9944u = i9;
                while (true) {
                    if ((!z2 || this.f9935l.size() < this.f9944u) && this.f9935l.size() < 15) {
                        break;
                    }
                    this.f9935l.remove(0);
                }
            }
            if (i7 != 0 && this.f9947x != i7) {
                this.f9947x = i7;
                int i10 = i7 - 1;
                m18022q(f9924h[i10], f9919c, f9923g[i10], 0, f9921e[i10], f9922f[i10], f9920d[i10]);
            }
            if (i8 == 0 || this.f9948y == i8) {
                return;
            }
            this.f9948y = i8;
            int i11 = i8 - 1;
            m18026m(0, 1, 1, false, false, f9926j[i11], f9925i[i11]);
            m18025n(f9917a, f9927k[i11], f9918b);
        }

        /* renamed from: i */
        public boolean m18030i() {
            return this.f9937n;
        }

        /* renamed from: j */
        public boolean m18029j() {
            return !m18030i() || (this.f9935l.isEmpty() && this.f9936m.length() == 0);
        }

        /* renamed from: k */
        public boolean m18028k() {
            return this.f9938o;
        }

        /* renamed from: l */
        public void m18027l() {
            m18034e();
            this.f9937n = false;
            this.f9938o = false;
            this.f9939p = 4;
            this.f9940q = false;
            this.f9941r = 0;
            this.f9942s = 0;
            this.f9943t = 0;
            this.f9944u = 15;
            this.f9945v = true;
            this.f9946w = 0;
            this.f9947x = 0;
            this.f9948y = 0;
            int i = f9918b;
            this.f9949z = i;
            this.f9931D = f9917a;
            this.f9933F = i;
        }

        /* renamed from: m */
        public void m18026m(int i, int i2, int i3, boolean z, boolean z2, int i4, int i5) {
            if (this.f9928A != -1) {
                if (!z) {
                    this.f9936m.setSpan(new StyleSpan(2), this.f9928A, this.f9936m.length(), 33);
                    this.f9928A = -1;
                }
            } else if (z) {
                this.f9928A = this.f9936m.length();
            }
            if (this.f9929B == -1) {
                if (!z2) {
                    return;
                }
                this.f9929B = this.f9936m.length();
            } else if (z2) {
            } else {
                this.f9936m.setSpan(new UnderlineSpan(), this.f9929B, this.f9936m.length(), 33);
                this.f9929B = -1;
            }
        }

        /* renamed from: n */
        public void m18025n(int i, int i2, int i3) {
            if (this.f9930C != -1 && this.f9931D != i) {
                this.f9936m.setSpan(new ForegroundColorSpan(this.f9931D), this.f9930C, this.f9936m.length(), 33);
            }
            if (i != f9917a) {
                this.f9930C = this.f9936m.length();
                this.f9931D = i;
            }
            if (this.f9932E != -1 && this.f9933F != i2) {
                this.f9936m.setSpan(new BackgroundColorSpan(this.f9933F), this.f9932E, this.f9936m.length(), 33);
            }
            if (i2 != f9918b) {
                this.f9932E = this.f9936m.length();
                this.f9933F = i2;
            }
        }

        /* renamed from: o */
        public void m18024o(int i, int i2) {
            if (this.f9934G != i) {
                m18038a('\n');
            }
            this.f9934G = i;
        }

        /* renamed from: p */
        public void m18023p(boolean z) {
            this.f9938o = z;
        }

        /* renamed from: q */
        public void m18022q(int i, int i2, boolean z, int i3, int i4, int i5, int i6) {
            this.f9949z = i;
            this.f9946w = i6;
        }
    }

    /* renamed from: c.i.a.a.n2.n.d$c */
    /* loaded from: classes.dex */
    public static final class C2336c {

        /* renamed from: a */
        public final int f9950a;

        /* renamed from: b */
        public final int f9951b;

        /* renamed from: c */
        public final byte[] f9952c;

        /* renamed from: d */
        int f9953d = 0;

        public C2336c(int i, int i2) {
            this.f9950a = i;
            this.f9951b = i2;
            this.f9952c = new byte[(i2 * 2) - 1];
        }
    }

    public C2333d(int i, List<byte[]> list) {
        boolean z = true;
        this.f9908k = i == -1 ? 1 : i;
        this.f9907j = (list == null || !C2458i.m17519h(list)) ? false : z;
        this.f9909l = new C2335b[8];
        for (int i2 = 0; i2 < 8; i2++) {
            this.f9909l[i2] = new C2335b();
        }
        this.f9910m = this.f9909l[0];
    }

    /* renamed from: A */
    private void m18056A() {
        int m18031h = C2335b.m18031h(this.f9905h.m17636h(2), this.f9905h.m17636h(2), this.f9905h.m17636h(2), this.f9905h.m17636h(2));
        int m18031h2 = C2335b.m18031h(this.f9905h.m17636h(2), this.f9905h.m17636h(2), this.f9905h.m17636h(2), this.f9905h.m17636h(2));
        this.f9905h.m17626r(2);
        this.f9910m.m18025n(m18031h, m18031h2, C2335b.m18032g(this.f9905h.m17636h(2), this.f9905h.m17636h(2), this.f9905h.m17636h(2)));
    }

    /* renamed from: B */
    private void m18055B() {
        this.f9905h.m17626r(4);
        int m17636h = this.f9905h.m17636h(4);
        this.f9905h.m17626r(2);
        this.f9910m.m18024o(m17636h, this.f9905h.m17636h(6));
    }

    /* renamed from: C */
    private void m18054C() {
        int m18031h = C2335b.m18031h(this.f9905h.m17636h(2), this.f9905h.m17636h(2), this.f9905h.m17636h(2), this.f9905h.m17636h(2));
        int m17636h = this.f9905h.m17636h(2);
        int m18032g = C2335b.m18032g(this.f9905h.m17636h(2), this.f9905h.m17636h(2), this.f9905h.m17636h(2));
        if (this.f9905h.m17637g()) {
            m17636h |= 4;
        }
        boolean m17637g = this.f9905h.m17637g();
        int m17636h2 = this.f9905h.m17636h(2);
        int m17636h3 = this.f9905h.m17636h(2);
        int m17636h4 = this.f9905h.m17636h(2);
        this.f9905h.m17626r(8);
        this.f9910m.m18022q(m18031h, m18032g, m17637g, m17636h, m17636h2, m17636h3, m17636h4);
    }

    @RequiresNonNull({"currentDtvCcPacket"})
    /* renamed from: E */
    private void m18052E() {
        StringBuilder sb;
        String str;
        C2336c c2336c = this.f9913p;
        int i = c2336c.f9953d;
        int i2 = c2336c.f9951b;
        if (i != (i2 * 2) - 1) {
            int i3 = c2336c.f9950a;
            StringBuilder sb2 = new StringBuilder(115);
            sb2.append("DtvCcPacket ended prematurely; size is ");
            sb2.append((i2 * 2) - 1);
            sb2.append(", but current index is ");
            sb2.append(i);
            sb2.append(" (sequence number ");
            sb2.append(i3);
            sb2.append(");");
            C2485u.m17302b("Cea708Decoder", sb2.toString());
        }
        C2435a0 c2435a0 = this.f9905h;
        C2336c c2336c2 = this.f9913p;
        c2435a0.m17629o(c2336c2.f9952c, c2336c2.f9953d);
        int m17636h = this.f9905h.m17636h(3);
        int m17636h2 = this.f9905h.m17636h(5);
        if (m17636h == 7) {
            this.f9905h.m17626r(2);
            m17636h = this.f9905h.m17636h(6);
            if (m17636h < 7) {
                StringBuilder sb3 = new StringBuilder(44);
                sb3.append("Invalid extended service number: ");
                sb3.append(m17636h);
                C2485u.m17296h("Cea708Decoder", sb3.toString());
            }
        }
        if (m17636h2 == 0) {
            if (m17636h == 0) {
                return;
            }
            StringBuilder sb4 = new StringBuilder(59);
            sb4.append("serviceNumber is non-zero (");
            sb4.append(m17636h);
            sb4.append(") when blockSize is 0");
            C2485u.m17296h("Cea708Decoder", sb4.toString());
        } else if (m17636h != this.f9908k) {
        } else {
            boolean z = false;
            while (this.f9905h.m17642b() > 0) {
                int m17636h3 = this.f9905h.m17636h(8);
                if (m17636h3 == 16) {
                    m17636h3 = this.f9905h.m17636h(8);
                    if (m17636h3 <= 31) {
                        m18046s(m17636h3);
                    } else {
                        if (m17636h3 <= 127) {
                            m18041x(m17636h3);
                        } else if (m17636h3 <= 159) {
                            m18045t(m17636h3);
                        } else if (m17636h3 <= 255) {
                            m18040y(m17636h3);
                        } else {
                            sb = new StringBuilder(37);
                            str = "Invalid extended command: ";
                            sb.append(str);
                            sb.append(m17636h3);
                            C2485u.m17296h("Cea708Decoder", sb.toString());
                        }
                        z = true;
                    }
                } else if (m17636h3 <= 31) {
                    m18048q(m17636h3);
                } else {
                    if (m17636h3 <= 127) {
                        m18043v(m17636h3);
                    } else if (m17636h3 <= 159) {
                        m18047r(m17636h3);
                    } else if (m17636h3 <= 255) {
                        m18042w(m17636h3);
                    } else {
                        sb = new StringBuilder(33);
                        str = "Invalid base command: ";
                        sb.append(str);
                        sb.append(m17636h3);
                        C2485u.m17296h("Cea708Decoder", sb.toString());
                    }
                    z = true;
                }
            }
            if (!z) {
                return;
            }
            this.f9911n = m18049p();
        }
    }

    /* renamed from: F */
    private void m18051F() {
        for (int i = 0; i < 8; i++) {
            this.f9909l[i].m18027l();
        }
    }

    /* renamed from: o */
    private void m18050o() {
        if (this.f9913p == null) {
            return;
        }
        m18052E();
        this.f9913p = null;
    }

    /* renamed from: p */
    private List<C2314c> m18049p() {
        C2334a m18036c;
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < 8; i++) {
            if (!this.f9909l[i].m18029j() && this.f9909l[i].m18028k() && (m18036c = this.f9909l[i].m18036c()) != null) {
                arrayList.add(m18036c);
            }
        }
        Collections.sort(arrayList, C2328a.f9865a);
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            arrayList2.add(((C2334a) arrayList.get(i2)).f9915a);
        }
        return Collections.unmodifiableList(arrayList2);
    }

    /* renamed from: q */
    private void m18048q(int i) {
        C2435a0 c2435a0;
        if (i != 0) {
            if (i == 3) {
                this.f9911n = m18049p();
                return;
            }
            int i2 = 8;
            if (i == 8) {
                this.f9910m.m18037b();
                return;
            }
            switch (i) {
                case 12:
                    m18051F();
                    return;
                case 13:
                    this.f9910m.m18038a('\n');
                    return;
                case 14:
                    return;
                default:
                    if (i >= 17 && i <= 23) {
                        StringBuilder sb = new StringBuilder(55);
                        sb.append("Currently unsupported COMMAND_EXT1 Command: ");
                        sb.append(i);
                        C2485u.m17296h("Cea708Decoder", sb.toString());
                        c2435a0 = this.f9905h;
                    } else if (i < 24 || i > 31) {
                        StringBuilder sb2 = new StringBuilder(31);
                        sb2.append("Invalid C0 command: ");
                        sb2.append(i);
                        C2485u.m17296h("Cea708Decoder", sb2.toString());
                        return;
                    } else {
                        StringBuilder sb3 = new StringBuilder(54);
                        sb3.append("Currently unsupported COMMAND_P16 Command: ");
                        sb3.append(i);
                        C2485u.m17296h("Cea708Decoder", sb3.toString());
                        c2435a0 = this.f9905h;
                        i2 = 16;
                    }
                    c2435a0.m17626r(i2);
                    return;
            }
        }
    }

    /* renamed from: r */
    private void m18047r(int i) {
        C2335b c2335b;
        C2335b c2335b2;
        C2435a0 c2435a0;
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
                if (this.f9914q == i4) {
                    return;
                }
                this.f9914q = i4;
                c2335b = this.f9909l[i4];
                this.f9910m = c2335b;
                return;
            case PatchStatus.CODE_LOAD_LIB_INJECT /* 136 */:
                while (i3 <= 8) {
                    if (this.f9905h.m17637g()) {
                        this.f9909l[8 - i3].m18034e();
                    }
                    i3++;
                }
                return;
            case PatchStatus.CODE_LOAD_LIB_NS /* 137 */:
                for (int i5 = 1; i5 <= 8; i5++) {
                    if (this.f9905h.m17637g()) {
                        this.f9909l[8 - i5].m18023p(true);
                    }
                }
                return;
            case 138:
                while (i3 <= 8) {
                    if (this.f9905h.m17637g()) {
                        this.f9909l[8 - i3].m18023p(false);
                    }
                    i3++;
                }
                return;
            case 139:
                for (int i6 = 1; i6 <= 8; i6++) {
                    if (this.f9905h.m17637g()) {
                        this.f9909l[8 - i6].m18023p(!c2335b2.m18028k());
                    }
                }
                return;
            case 140:
                while (i3 <= 8) {
                    if (this.f9905h.m17637g()) {
                        this.f9909l[8 - i3].m18027l();
                    }
                    i3++;
                }
                return;
            case 141:
                this.f9905h.m17626r(8);
                return;
            case 142:
                return;
            case 143:
                m18051F();
                return;
            case IjkMediaMeta.FF_PROFILE_H264_HIGH_444 /* 144 */:
                if (this.f9910m.m18030i()) {
                    m18039z();
                    return;
                }
                c2435a0 = this.f9905h;
                c2435a0.m17626r(i2);
                return;
            case 145:
                if (this.f9910m.m18030i()) {
                    m18056A();
                    return;
                }
                c2435a0 = this.f9905h;
                i2 = 24;
                c2435a0.m17626r(i2);
                return;
            case 146:
                if (this.f9910m.m18030i()) {
                    m18055B();
                    return;
                }
                c2435a0 = this.f9905h;
                c2435a0.m17626r(i2);
                return;
            case 147:
            case 148:
            case 149:
            case 150:
            default:
                StringBuilder sb = new StringBuilder(31);
                sb.append("Invalid C1 command: ");
                sb.append(i);
                C2485u.m17296h("Cea708Decoder", sb.toString());
                return;
            case 151:
                if (this.f9910m.m18030i()) {
                    m18054C();
                    return;
                }
                c2435a0 = this.f9905h;
                i2 = 32;
                c2435a0.m17626r(i2);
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
                m18044u(i7);
                if (this.f9914q == i7) {
                    return;
                }
                this.f9914q = i7;
                c2335b = this.f9909l[i7];
                this.f9910m = c2335b;
                return;
        }
    }

    /* renamed from: s */
    private void m18046s(int i) {
        C2435a0 c2435a0;
        int i2;
        if (i <= 7) {
            return;
        }
        if (i <= 15) {
            c2435a0 = this.f9905h;
            i2 = 8;
        } else if (i <= 23) {
            c2435a0 = this.f9905h;
            i2 = 16;
        } else if (i > 31) {
            return;
        } else {
            c2435a0 = this.f9905h;
            i2 = 24;
        }
        c2435a0.m17626r(i2);
    }

    /* renamed from: t */
    private void m18045t(int i) {
        C2435a0 c2435a0;
        int i2;
        if (i <= 135) {
            c2435a0 = this.f9905h;
            i2 = 32;
        } else if (i > 143) {
            if (i > 159) {
                return;
            }
            this.f9905h.m17626r(2);
            this.f9905h.m17626r(this.f9905h.m17636h(6) * 8);
            return;
        } else {
            c2435a0 = this.f9905h;
            i2 = 40;
        }
        c2435a0.m17626r(i2);
    }

    /* renamed from: u */
    private void m18044u(int i) {
        C2335b c2335b = this.f9909l[i];
        this.f9905h.m17626r(2);
        boolean m17637g = this.f9905h.m17637g();
        boolean m17637g2 = this.f9905h.m17637g();
        boolean m17637g3 = this.f9905h.m17637g();
        int m17636h = this.f9905h.m17636h(3);
        boolean m17637g4 = this.f9905h.m17637g();
        int m17636h2 = this.f9905h.m17636h(7);
        int m17636h3 = this.f9905h.m17636h(8);
        int m17636h4 = this.f9905h.m17636h(4);
        int m17636h5 = this.f9905h.m17636h(4);
        this.f9905h.m17626r(2);
        int m17636h6 = this.f9905h.m17636h(6);
        this.f9905h.m17626r(2);
        c2335b.m18033f(m17637g, m17637g2, m17637g3, m17636h, m17637g4, m17636h2, m17636h3, m17636h5, m17636h6, m17636h4, this.f9905h.m17636h(3), this.f9905h.m17636h(3));
    }

    /* renamed from: v */
    private void m18043v(int i) {
        if (i == 127) {
            this.f9910m.m18038a((char) 9835);
        } else {
            this.f9910m.m18038a((char) (i & 255));
        }
    }

    /* renamed from: w */
    private void m18042w(int i) {
        this.f9910m.m18038a((char) (i & 255));
    }

    /* renamed from: x */
    private void m18041x(int i) {
        C2335b c2335b;
        char c = ' ';
        if (i == 32) {
            c2335b = this.f9910m;
        } else if (i == 33) {
            c2335b = this.f9910m;
            c = 160;
        } else if (i == 37) {
            c2335b = this.f9910m;
            c = 8230;
        } else if (i == 42) {
            c2335b = this.f9910m;
            c = 352;
        } else if (i == 44) {
            c2335b = this.f9910m;
            c = 338;
        } else if (i == 63) {
            c2335b = this.f9910m;
            c = 376;
        } else if (i == 57) {
            c2335b = this.f9910m;
            c = 8482;
        } else if (i == 58) {
            c2335b = this.f9910m;
            c = 353;
        } else if (i == 60) {
            c2335b = this.f9910m;
            c = 339;
        } else if (i != 61) {
            switch (i) {
                case 48:
                    c2335b = this.f9910m;
                    c = 9608;
                    break;
                case 49:
                    c2335b = this.f9910m;
                    c = 8216;
                    break;
                case 50:
                    c2335b = this.f9910m;
                    c = 8217;
                    break;
                case 51:
                    c2335b = this.f9910m;
                    c = 8220;
                    break;
                case 52:
                    c2335b = this.f9910m;
                    c = 8221;
                    break;
                case 53:
                    c2335b = this.f9910m;
                    c = 8226;
                    break;
                default:
                    switch (i) {
                        case 118:
                            c2335b = this.f9910m;
                            c = 8539;
                            break;
                        case 119:
                            c2335b = this.f9910m;
                            c = 8540;
                            break;
                        case 120:
                            c2335b = this.f9910m;
                            c = 8541;
                            break;
                        case 121:
                            c2335b = this.f9910m;
                            c = 8542;
                            break;
                        case 122:
                            c2335b = this.f9910m;
                            c = 9474;
                            break;
                        case 123:
                            c2335b = this.f9910m;
                            c = 9488;
                            break;
                        case 124:
                            c2335b = this.f9910m;
                            c = 9492;
                            break;
                        case 125:
                            c2335b = this.f9910m;
                            c = 9472;
                            break;
                        case 126:
                            c2335b = this.f9910m;
                            c = 9496;
                            break;
                        case 127:
                            c2335b = this.f9910m;
                            c = 9484;
                            break;
                        default:
                            StringBuilder sb = new StringBuilder(33);
                            sb.append("Invalid G2 character: ");
                            sb.append(i);
                            C2485u.m17296h("Cea708Decoder", sb.toString());
                            return;
                    }
            }
        } else {
            c2335b = this.f9910m;
            c = 8480;
        }
        c2335b.m18038a(c);
    }

    /* renamed from: y */
    private void m18040y(int i) {
        C2335b c2335b;
        char c;
        if (i == 160) {
            c2335b = this.f9910m;
            c = 13252;
        } else {
            StringBuilder sb = new StringBuilder(33);
            sb.append("Invalid G3 character: ");
            sb.append(i);
            C2485u.m17296h("Cea708Decoder", sb.toString());
            c2335b = this.f9910m;
            c = '_';
        }
        c2335b.m18038a(c);
    }

    /* renamed from: z */
    private void m18039z() {
        this.f9910m.m18026m(this.f9905h.m17636h(4), this.f9905h.m17636h(2), this.f9905h.m17636h(2), this.f9905h.m17637g(), this.f9905h.m17637g(), this.f9905h.m17636h(3), this.f9905h.m17636h(3));
    }

    @Override // p063c.p118i.p119a.p120a.p154n2.p155n.AbstractC2337e, p063c.p118i.p119a.p120a.p154n2.AbstractC2320g
    /* renamed from: a */
    public /* bridge */ /* synthetic */ void mo18021a(long j) {
        super.mo18021a(j);
    }

    @Override // p063c.p118i.p119a.p120a.p154n2.p155n.AbstractC2337e
    /* renamed from: e */
    protected AbstractC2319f mo18017e() {
        List<C2314c> list = this.f9911n;
        this.f9912o = list;
        return new C2341f((List) C2445f.m17560e(list));
    }

    @Override // p063c.p118i.p119a.p120a.p154n2.p155n.AbstractC2337e
    /* renamed from: f */
    protected void mo18016f(C2324j c2324j) {
        ByteBuffer byteBuffer = (ByteBuffer) C2445f.m17560e(c2324j.f7729c);
        this.f9904g.m17611N(byteBuffer.array(), byteBuffer.limit());
        while (this.f9904g.m17607a() >= 3) {
            int m17621D = this.f9904g.m17621D() & 7;
            int i = m17621D & 3;
            boolean z = false;
            boolean z2 = (m17621D & 4) == 4;
            byte m17621D2 = (byte) this.f9904g.m17621D();
            byte m17621D3 = (byte) this.f9904g.m17621D();
            if (i == 2 || i == 3) {
                if (z2) {
                    if (i == 3) {
                        m18050o();
                        int i2 = (m17621D2 & 192) >> 6;
                        int i3 = this.f9906i;
                        if (i3 != -1 && i2 != (i3 + 1) % 4) {
                            m18051F();
                            int i4 = this.f9906i;
                            StringBuilder sb = new StringBuilder(71);
                            sb.append("Sequence number discontinuity. previous=");
                            sb.append(i4);
                            sb.append(" current=");
                            sb.append(i2);
                            C2485u.m17296h("Cea708Decoder", sb.toString());
                        }
                        this.f9906i = i2;
                        int i5 = m17621D2 & 63;
                        if (i5 == 0) {
                            i5 = 64;
                        }
                        C2336c c2336c = new C2336c(i2, i5);
                        this.f9913p = c2336c;
                        byte[] bArr = c2336c.f9952c;
                        int i6 = c2336c.f9953d;
                        c2336c.f9953d = i6 + 1;
                        bArr[i6] = m17621D3;
                    } else {
                        if (i == 2) {
                            z = true;
                        }
                        C2445f.m17564a(z);
                        C2336c c2336c2 = this.f9913p;
                        if (c2336c2 == null) {
                            C2485u.m17301c("Cea708Decoder", "Encountered DTVCC_PACKET_DATA before DTVCC_PACKET_START");
                        } else {
                            byte[] bArr2 = c2336c2.f9952c;
                            int i7 = c2336c2.f9953d;
                            int i8 = i7 + 1;
                            c2336c2.f9953d = i8;
                            bArr2[i7] = m17621D2;
                            c2336c2.f9953d = i8 + 1;
                            bArr2[i8] = m17621D3;
                        }
                    }
                    C2336c c2336c3 = this.f9913p;
                    if (c2336c3.f9953d == (c2336c3.f9951b * 2) - 1) {
                        m18050o();
                    }
                }
            }
        }
    }

    @Override // p063c.p118i.p119a.p120a.p154n2.p155n.AbstractC2337e, p063c.p118i.p119a.p120a.p124e2.AbstractC1763c
    public void flush() {
        super.flush();
        this.f9911n = null;
        this.f9912o = null;
        this.f9914q = 0;
        this.f9910m = this.f9909l[0];
        m18051F();
        this.f9913p = null;
    }

    @Override // p063c.p118i.p119a.p120a.p154n2.p155n.AbstractC2337e
    /* renamed from: g */
    public /* bridge */ /* synthetic */ C2324j mo18015g() {
        return super.mo18019c();
    }

    @Override // p063c.p118i.p119a.p120a.p154n2.p155n.AbstractC2337e
    /* renamed from: h */
    public /* bridge */ /* synthetic */ AbstractC2325k mo18014h() {
        return super.mo18020b();
    }

    @Override // p063c.p118i.p119a.p120a.p154n2.p155n.AbstractC2337e
    /* renamed from: k */
    protected boolean mo18011k() {
        return this.f9911n != this.f9912o;
    }

    @Override // p063c.p118i.p119a.p120a.p154n2.p155n.AbstractC2337e
    /* renamed from: l */
    public /* bridge */ /* synthetic */ void mo18010l(C2324j c2324j) {
        super.mo18018d(c2324j);
    }

    @Override // p063c.p118i.p119a.p120a.p154n2.p155n.AbstractC2337e, p063c.p118i.p119a.p120a.p124e2.AbstractC1763c
    public /* bridge */ /* synthetic */ void release() {
        super.release();
    }
}
