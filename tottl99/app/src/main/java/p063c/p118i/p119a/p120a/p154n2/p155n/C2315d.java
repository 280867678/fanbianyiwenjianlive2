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
import p063c.p118i.p119a.p120a.p154n2.AbstractC2301f;
import p063c.p118i.p119a.p120a.p154n2.AbstractC2307k;
import p063c.p118i.p119a.p120a.p154n2.C2296c;
import p063c.p118i.p119a.p120a.p154n2.C2306j;
import p063c.p118i.p119a.p120a.p165p2.C2417a0;
import p063c.p118i.p119a.p120a.p165p2.C2419b0;
import p063c.p118i.p119a.p120a.p165p2.C2427f;
import p063c.p118i.p119a.p120a.p165p2.C2440i;
import p063c.p118i.p119a.p120a.p165p2.C2467u;
import p485tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: c.i.a.a.n2.n.d */
/* loaded from: classes.dex */
public final class C2315d extends AbstractC2319e {

    /* renamed from: g */
    private final C2419b0 f9898g = new C2419b0();

    /* renamed from: h */
    private final C2417a0 f9899h = new C2417a0();

    /* renamed from: i */
    private int f9900i = -1;

    /* renamed from: j */
    private final boolean f9901j;

    /* renamed from: k */
    private final int f9902k;

    /* renamed from: l */
    private final C2317b[] f9903l;

    /* renamed from: m */
    private C2317b f9904m;

    /* renamed from: n */
    private List<C2296c> f9905n;

    /* renamed from: o */
    private List<C2296c> f9906o;

    /* renamed from: p */
    private C2318c f9907p;

    /* renamed from: q */
    private int f9908q;

    /* renamed from: c.i.a.a.n2.n.d$a */
    /* loaded from: classes.dex */
    public static final class C2316a {

        /* renamed from: a */
        public final C2296c f9909a;

        /* renamed from: b */
        public final int f9910b;

        public C2316a(CharSequence charSequence, Layout.Alignment alignment, float f, int i, int i2, float f2, int i3, float f3, boolean z, int i4, int i5) {
            C2296c.C2298b mo8581l = new C2296c.C2298b().mo8582m(charSequence).mo8583n(alignment).mo8577h(f, i).mo8578i(i2).mo8579j(f2).mo8580k(i3).mo8581l(f3);
            if (z) {
                mo8581l.mo8586q(i4);
            }
            this.f9909a = mo8581l.mo8570a();
            this.f9910b = i5;
        }
    }

    /* renamed from: c.i.a.a.n2.n.d$b */
    /* loaded from: classes.dex */
    public static final class C2317b {

        /* renamed from: b */
        public static final int f9912b;

        /* renamed from: c */
        public static final int f9913c;

        /* renamed from: h */
        private static final int[] f9918h;

        /* renamed from: k */
        private static final int[] f9921k;

        /* renamed from: A */
        private int f9922A;

        /* renamed from: B */
        private int f9923B;

        /* renamed from: C */
        private int f9924C;

        /* renamed from: D */
        private int f9925D;

        /* renamed from: E */
        private int f9926E;

        /* renamed from: F */
        private int f9927F;

        /* renamed from: G */
        private int f9928G;

        /* renamed from: l */
        private final List<SpannableString> f9929l = new ArrayList();

        /* renamed from: m */
        private final SpannableStringBuilder f9930m = new SpannableStringBuilder();

        /* renamed from: n */
        private boolean f9931n;

        /* renamed from: o */
        private boolean f9932o;

        /* renamed from: p */
        private int f9933p;

        /* renamed from: q */
        private boolean f9934q;

        /* renamed from: r */
        private int f9935r;

        /* renamed from: s */
        private int f9936s;

        /* renamed from: t */
        private int f9937t;

        /* renamed from: u */
        private int f9938u;

        /* renamed from: v */
        private boolean f9939v;

        /* renamed from: w */
        private int f9940w;

        /* renamed from: x */
        private int f9941x;

        /* renamed from: y */
        private int f9942y;

        /* renamed from: z */
        private int f9943z;

        /* renamed from: a */
        public static final int f9911a = m11205h(2, 2, 2, 0);

        /* renamed from: d */
        private static final int[] f9914d = {0, 0, 0, 0, 0, 2, 0};

        /* renamed from: e */
        private static final int[] f9915e = {0, 0, 0, 0, 0, 0, 2};

        /* renamed from: f */
        private static final int[] f9916f = {3, 3, 3, 3, 3, 3, 1};

        /* renamed from: g */
        private static final boolean[] f9917g = {false, false, false, true, true, true, false};

        /* renamed from: i */
        private static final int[] f9919i = {0, 1, 2, 3, 4, 3, 4};

        /* renamed from: j */
        private static final int[] f9920j = {0, 0, 0, 0, 0, 3, 3};

        static {
            int m11205h = m11205h(0, 0, 0, 0);
            f9912b = m11205h;
            int m11205h2 = m11205h(0, 0, 0, 3);
            f9913c = m11205h2;
            f9918h = new int[]{m11205h, m11205h2, m11205h, m11205h, m11205h2, m11205h, m11205h};
            f9921k = new int[]{m11205h, m11205h, m11205h, m11205h, m11205h, m11205h2, m11205h2};
        }

        public C2317b() {
            mo8627l();
        }

        /* renamed from: g */
        public static int m11204g(int i, int i2, int i3) {
            return m11205h(i, i2, i3, 0);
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
        public static int m11205h(int i, int i2, int i3, int i4) {
            int i5;
            int i6 = 0;
            C2427f.m11764c(i, 0, 4);
            C2427f.m11764c(i2, 0, 4);
            C2427f.m11764c(i3, 0, 4);
            C2427f.m11764c(i4, 0, 4);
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
        public void mo8618a(char c) {
            if (c != '\n') {
                this.f9930m.append(c);
                return;
            }
            this.f9929l.add(mo8621d());
            this.f9930m.clear();
            if (this.f9922A != -1) {
                this.f9922A = 0;
            }
            if (this.f9923B != -1) {
                this.f9923B = 0;
            }
            if (this.f9924C != -1) {
                this.f9924C = 0;
            }
            if (this.f9926E != -1) {
                this.f9926E = 0;
            }
            while (true) {
                if ((!this.f9939v || this.f9929l.size() < this.f9938u) && this.f9929l.size() < 15) {
                    return;
                }
                this.f9929l.remove(0);
            }
        }

        /* renamed from: b */
        public void mo8619b() {
            int length = this.f9930m.length();
            if (length > 0) {
                this.f9930m.delete(length - 1, length);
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
        public C2316a mo8620c() {
            Layout.Alignment alignment;
            float f;
            float f2;
            int i;
            if (mo8625j()) {
                return null;
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            boolean z = false;
            for (int i2 = 0; i2 < this.f9929l.size(); i2++) {
                spannableStringBuilder.append((CharSequence) this.f9929l.get(i2));
                spannableStringBuilder.append('\n');
            }
            spannableStringBuilder.append((CharSequence) mo8621d());
            int i3 = this.f9940w;
            if (i3 != 0) {
                if (i3 == 1) {
                    alignment = Layout.Alignment.ALIGN_OPPOSITE;
                } else if (i3 == 2) {
                    alignment = Layout.Alignment.ALIGN_CENTER;
                } else if (i3 != 3) {
                    int i4 = this.f9940w;
                    StringBuilder sb = new StringBuilder(43);
                    sb.append("Unexpected justification value: ");
                    sb.append(i4);
                    throw new IllegalArgumentException(sb.toString());
                }
                Layout.Alignment alignment2 = alignment;
                if (!this.f9934q) {
                    f = this.f9936s / 99.0f;
                    f2 = this.f9935r / 99.0f;
                } else {
                    f = this.f9936s / 209.0f;
                    f2 = this.f9935r / 74.0f;
                }
                float f3 = (f * 0.9f) + 0.05f;
                float f4 = (f2 * 0.9f) + 0.05f;
                int i5 = this.f9937t;
                int i6 = i5 / 3 != 0 ? 0 : i5 / 3 == 1 ? 1 : 2;
                int i7 = i5 % 3 != 0 ? 0 : i5 % 3 == 1 ? 1 : 2;
                i = this.f9943z;
                if (i != f9912b) {
                    z = true;
                }
                return new C2316a(spannableStringBuilder, alignment2, f4, 0, i6, f3, i7, -3.4028235E38f, z, i, this.f9933p);
            }
            alignment = Layout.Alignment.ALIGN_NORMAL;
            Layout.Alignment alignment22 = alignment;
            if (!this.f9934q) {
            }
            float f32 = (f * 0.9f) + 0.05f;
            float f42 = (f2 * 0.9f) + 0.05f;
            int i52 = this.f9937t;
            if (i52 / 3 != 0) {
            }
            if (i52 % 3 != 0) {
            }
            i = this.f9943z;
            if (i != f9912b) {
            }
            return new C2316a(spannableStringBuilder, alignment22, f42, 0, i6, f32, i7, -3.4028235E38f, z, i, this.f9933p);
        }

        /* renamed from: d */
        public SpannableString mo8621d() {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.f9930m);
            int length = spannableStringBuilder.length();
            if (length > 0) {
                if (this.f9922A != -1) {
                    spannableStringBuilder.setSpan(new StyleSpan(2), this.f9922A, length, 33);
                }
                if (this.f9923B != -1) {
                    spannableStringBuilder.setSpan(new UnderlineSpan(), this.f9923B, length, 33);
                }
                if (this.f9924C != -1) {
                    spannableStringBuilder.setSpan(new ForegroundColorSpan(this.f9925D), this.f9924C, length, 33);
                }
                if (this.f9926E != -1) {
                    spannableStringBuilder.setSpan(new BackgroundColorSpan(this.f9927F), this.f9926E, length, 33);
                }
            }
            return new SpannableString(spannableStringBuilder);
        }

        /* renamed from: e */
        public void mo8622e() {
            this.f9929l.clear();
            this.f9930m.clear();
            this.f9922A = -1;
            this.f9923B = -1;
            this.f9924C = -1;
            this.f9926E = -1;
            this.f9928G = 0;
        }

        /* renamed from: f */
        public void mo8623f(boolean z, boolean z2, boolean z3, int i, boolean z4, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            this.f9931n = true;
            this.f9932o = z;
            this.f9939v = z2;
            this.f9933p = i;
            this.f9934q = z4;
            this.f9935r = i2;
            this.f9936s = i3;
            this.f9937t = i6;
            int i9 = i4 + 1;
            if (this.f9938u != i9) {
                this.f9938u = i9;
                while (true) {
                    if ((!z2 || this.f9929l.size() < this.f9938u) && this.f9929l.size() < 15) {
                        break;
                    }
                    this.f9929l.remove(0);
                }
            }
            if (i7 != 0 && this.f9941x != i7) {
                this.f9941x = i7;
                int i10 = i7 - 1;
                mo8632q(f9918h[i10], f9913c, f9917g[i10], 0, f9915e[i10], f9916f[i10], f9914d[i10]);
            }
            if (i8 == 0 || this.f9942y == i8) {
                return;
            }
            this.f9942y = i8;
            int i11 = i8 - 1;
            mo8628m(0, 1, 1, false, false, f9920j[i11], f9919i[i11]);
            mo8629n(f9911a, f9921k[i11], f9912b);
        }

        /* renamed from: i */
        public boolean mo8624i() {
            return this.f9931n;
        }

        /* renamed from: j */
        public boolean mo8625j() {
            return !mo8624i() || (this.f9929l.isEmpty() && this.f9930m.length() == 0);
        }

        /* renamed from: k */
        public boolean mo8626k() {
            return this.f9932o;
        }

        /* renamed from: l */
        public void mo8627l() {
            mo8622e();
            this.f9931n = false;
            this.f9932o = false;
            this.f9933p = 4;
            this.f9934q = false;
            this.f9935r = 0;
            this.f9936s = 0;
            this.f9937t = 0;
            this.f9938u = 15;
            this.f9939v = true;
            this.f9940w = 0;
            this.f9941x = 0;
            this.f9942y = 0;
            int i = f9912b;
            this.f9943z = i;
            this.f9925D = f9911a;
            this.f9927F = i;
        }

        /* renamed from: m */
        public void mo8628m(int i, int i2, int i3, boolean z, boolean z2, int i4, int i5) {
            if (this.f9922A != -1) {
                if (!z) {
                    this.f9930m.setSpan(new StyleSpan(2), this.f9922A, this.f9930m.length(), 33);
                    this.f9922A = -1;
                }
            } else if (z) {
                this.f9922A = this.f9930m.length();
            }
            if (this.f9923B == -1) {
                if (!z2) {
                    return;
                }
                this.f9923B = this.f9930m.length();
            } else if (z2) {
            } else {
                this.f9930m.setSpan(new UnderlineSpan(), this.f9923B, this.f9930m.length(), 33);
                this.f9923B = -1;
            }
        }

        /* renamed from: n */
        public void mo8629n(int i, int i2, int i3) {
            if (this.f9924C != -1 && this.f9925D != i) {
                this.f9930m.setSpan(new ForegroundColorSpan(this.f9925D), this.f9924C, this.f9930m.length(), 33);
            }
            if (i != f9911a) {
                this.f9924C = this.f9930m.length();
                this.f9925D = i;
            }
            if (this.f9926E != -1 && this.f9927F != i2) {
                this.f9930m.setSpan(new BackgroundColorSpan(this.f9927F), this.f9926E, this.f9930m.length(), 33);
            }
            if (i2 != f9912b) {
                this.f9926E = this.f9930m.length();
                this.f9927F = i2;
            }
        }

        /* renamed from: o */
        public void mo8630o(int i, int i2) {
            if (this.f9928G != i) {
                mo8618a('\n');
            }
            this.f9928G = i;
        }

        /* renamed from: p */
        public void mo8631p(boolean z) {
            this.f9932o = z;
        }

        /* renamed from: q */
        public void mo8632q(int i, int i2, boolean z, int i3, int i4, int i5, int i6) {
            this.f9943z = i;
            this.f9940w = i6;
        }
    }

    /* renamed from: c.i.a.a.n2.n.d$c */
    /* loaded from: classes.dex */
    public static final class C2318c {

        /* renamed from: a */
        public final int f9944a;

        /* renamed from: b */
        public final int f9945b;

        /* renamed from: c */
        public final byte[] f9946c;

        /* renamed from: d */
        int f9947d = 0;

        public C2318c(int i, int i2) {
            this.f9944a = i;
            this.f9945b = i2;
            this.f9946c = new byte[(i2 * 2) - 1];
        }
    }

    public C2315d(int i, List<byte[]> list) {
        boolean z = true;
        this.f9902k = i == -1 ? 1 : i;
        this.f9901j = (list == null || !C2440i.m11817h(list)) ? false : z;
        this.f9903l = new C2317b[8];
        for (int i2 = 0; i2 < 8; i2++) {
            this.f9903l[i2] = new C2317b();
        }
        this.f9904m = this.f9903l[0];
    }

    /* renamed from: A */
    private void m11179A() {
        int m11205h = C2317b.m11205h(this.f9899h.mo8837h(2), this.f9899h.mo8837h(2), this.f9899h.mo8837h(2), this.f9899h.mo8837h(2));
        int m11205h2 = C2317b.m11205h(this.f9899h.mo8837h(2), this.f9899h.mo8837h(2), this.f9899h.mo8837h(2), this.f9899h.mo8837h(2));
        this.f9899h.mo8847r(2);
        this.f9904m.mo8629n(m11205h, m11205h2, C2317b.m11204g(this.f9899h.mo8837h(2), this.f9899h.mo8837h(2), this.f9899h.mo8837h(2)));
    }

    /* renamed from: B */
    private void m11180B() {
        this.f9899h.mo8847r(4);
        int mo8837h = this.f9899h.mo8837h(4);
        this.f9899h.mo8847r(2);
        this.f9904m.mo8630o(mo8837h, this.f9899h.mo8837h(6));
    }

    /* renamed from: C */
    private void m11181C() {
        int m11205h = C2317b.m11205h(this.f9899h.mo8837h(2), this.f9899h.mo8837h(2), this.f9899h.mo8837h(2), this.f9899h.mo8837h(2));
        int mo8837h = this.f9899h.mo8837h(2);
        int m11204g = C2317b.m11204g(this.f9899h.mo8837h(2), this.f9899h.mo8837h(2), this.f9899h.mo8837h(2));
        if (this.f9899h.mo8836g()) {
            mo8837h |= 4;
        }
        boolean mo8836g = this.f9899h.mo8836g();
        int mo8837h2 = this.f9899h.mo8837h(2);
        int mo8837h3 = this.f9899h.mo8837h(2);
        int mo8837h4 = this.f9899h.mo8837h(2);
        this.f9899h.mo8847r(8);
        this.f9904m.mo8632q(m11205h, m11204g, mo8836g, mo8837h, mo8837h2, mo8837h3, mo8837h4);
    }

    @RequiresNonNull({"currentDtvCcPacket"})
    /* renamed from: E */
    private void m11183E() {
        StringBuilder sb;
        String str;
        C2318c c2318c = this.f9907p;
        int i = c2318c.f9947d;
        int i2 = c2318c.f9945b;
        if (i != (i2 * 2) - 1) {
            int i3 = c2318c.f9944a;
            StringBuilder sb2 = new StringBuilder(115);
            sb2.append("DtvCcPacket ended prematurely; size is ");
            sb2.append((i2 * 2) - 1);
            sb2.append(", but current index is ");
            sb2.append(i);
            sb2.append(" (sequence number ");
            sb2.append(i3);
            sb2.append(");");
            C2467u.m12048b("Cea708Decoder", sb2.toString());
        }
        C2417a0 c2417a0 = this.f9899h;
        C2318c c2318c2 = this.f9907p;
        c2417a0.mo8844o(c2318c2.f9946c, c2318c2.f9947d);
        int mo8837h = this.f9899h.mo8837h(3);
        int mo8837h2 = this.f9899h.mo8837h(5);
        if (mo8837h == 7) {
            this.f9899h.mo8847r(2);
            mo8837h = this.f9899h.mo8837h(6);
            if (mo8837h < 7) {
                StringBuilder sb3 = new StringBuilder(44);
                sb3.append("Invalid extended service number: ");
                sb3.append(mo8837h);
                C2467u.m12054h("Cea708Decoder", sb3.toString());
            }
        }
        if (mo8837h2 == 0) {
            if (mo8837h == 0) {
                return;
            }
            StringBuilder sb4 = new StringBuilder(59);
            sb4.append("serviceNumber is non-zero (");
            sb4.append(mo8837h);
            sb4.append(") when blockSize is 0");
            C2467u.m12054h("Cea708Decoder", sb4.toString());
        } else if (mo8837h != this.f9902k) {
        } else {
            boolean z = false;
            while (this.f9899h.mo8831b() > 0) {
                int mo8837h3 = this.f9899h.mo8837h(8);
                if (mo8837h3 == 16) {
                    mo8837h3 = this.f9899h.mo8837h(8);
                    if (mo8837h3 <= 31) {
                        m11189s(mo8837h3);
                    } else {
                        if (mo8837h3 <= 127) {
                            m11194x(mo8837h3);
                        } else if (mo8837h3 <= 159) {
                            m11190t(mo8837h3);
                        } else if (mo8837h3 <= 255) {
                            m11195y(mo8837h3);
                        } else {
                            sb = new StringBuilder(37);
                            str = "Invalid extended command: ";
                            sb.append(str);
                            sb.append(mo8837h3);
                            C2467u.m12054h("Cea708Decoder", sb.toString());
                        }
                        z = true;
                    }
                } else if (mo8837h3 <= 31) {
                    m11187q(mo8837h3);
                } else {
                    if (mo8837h3 <= 127) {
                        m11192v(mo8837h3);
                    } else if (mo8837h3 <= 159) {
                        m11188r(mo8837h3);
                    } else if (mo8837h3 <= 255) {
                        m11193w(mo8837h3);
                    } else {
                        sb = new StringBuilder(33);
                        str = "Invalid base command: ";
                        sb.append(str);
                        sb.append(mo8837h3);
                        C2467u.m12054h("Cea708Decoder", sb.toString());
                    }
                    z = true;
                }
            }
            if (!z) {
                return;
            }
            this.f9905n = m11186p();
        }
    }

    /* renamed from: F */
    private void m11184F() {
        for (int i = 0; i < 8; i++) {
            this.f9903l[i].mo8627l();
        }
    }

    /* renamed from: o */
    private void m11185o() {
        if (this.f9907p == null) {
            return;
        }
        m11183E();
        this.f9907p = null;
    }

    /* renamed from: p */
    private List<C2296c> m11186p() {
        C2316a mo8620c;
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < 8; i++) {
            if (!this.f9903l[i].mo8625j() && this.f9903l[i].mo8626k() && (mo8620c = this.f9903l[i].mo8620c()) != null) {
                arrayList.add(mo8620c);
            }
        }
        Collections.sort(arrayList, C2310a.f9859a);
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            arrayList2.add(((C2316a) arrayList.get(i2)).f9909a);
        }
        return Collections.unmodifiableList(arrayList2);
    }

    /* renamed from: q */
    private void m11187q(int i) {
        C2417a0 c2417a0;
        if (i != 0) {
            if (i == 3) {
                this.f9905n = m11186p();
                return;
            }
            int i2 = 8;
            if (i == 8) {
                this.f9904m.mo8619b();
                return;
            }
            switch (i) {
                case 12:
                    m11184F();
                    return;
                case 13:
                    this.f9904m.mo8618a('\n');
                    return;
                case 14:
                    return;
                default:
                    if (i >= 17 && i <= 23) {
                        StringBuilder sb = new StringBuilder(55);
                        sb.append("Currently unsupported COMMAND_EXT1 Command: ");
                        sb.append(i);
                        C2467u.m12054h("Cea708Decoder", sb.toString());
                        c2417a0 = this.f9899h;
                    } else if (i < 24 || i > 31) {
                        StringBuilder sb2 = new StringBuilder(31);
                        sb2.append("Invalid C0 command: ");
                        sb2.append(i);
                        C2467u.m12054h("Cea708Decoder", sb2.toString());
                        return;
                    } else {
                        StringBuilder sb3 = new StringBuilder(54);
                        sb3.append("Currently unsupported COMMAND_P16 Command: ");
                        sb3.append(i);
                        C2467u.m12054h("Cea708Decoder", sb3.toString());
                        c2417a0 = this.f9899h;
                        i2 = 16;
                    }
                    c2417a0.mo8847r(i2);
                    return;
            }
        }
    }

    /* renamed from: r */
    private void m11188r(int i) {
        C2317b c2317b;
        C2317b c2317b2;
        C2417a0 c2417a0;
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
                if (this.f9908q == i4) {
                    return;
                }
                this.f9908q = i4;
                c2317b = this.f9903l[i4];
                this.f9904m = c2317b;
                return;
            case PatchStatus.CODE_LOAD_LIB_INJECT /* 136 */:
                while (i3 <= 8) {
                    if (this.f9899h.mo8836g()) {
                        this.f9903l[8 - i3].mo8622e();
                    }
                    i3++;
                }
                return;
            case PatchStatus.CODE_LOAD_LIB_NS /* 137 */:
                for (int i5 = 1; i5 <= 8; i5++) {
                    if (this.f9899h.mo8836g()) {
                        this.f9903l[8 - i5].mo8631p(true);
                    }
                }
                return;
            case 138:
                while (i3 <= 8) {
                    if (this.f9899h.mo8836g()) {
                        this.f9903l[8 - i3].mo8631p(false);
                    }
                    i3++;
                }
                return;
            case 139:
                for (int i6 = 1; i6 <= 8; i6++) {
                    if (this.f9899h.mo8836g()) {
                        this.f9903l[8 - i6].mo8631p(!c2317b2.mo8626k());
                    }
                }
                return;
            case 140:
                while (i3 <= 8) {
                    if (this.f9899h.mo8836g()) {
                        this.f9903l[8 - i3].mo8627l();
                    }
                    i3++;
                }
                return;
            case 141:
                this.f9899h.mo8847r(8);
                return;
            case 142:
                return;
            case 143:
                m11184F();
                return;
            case IjkMediaMeta.FF_PROFILE_H264_HIGH_444 /* 144 */:
                if (this.f9904m.mo8624i()) {
                    m11196z();
                    return;
                }
                c2417a0 = this.f9899h;
                c2417a0.mo8847r(i2);
                return;
            case 145:
                if (this.f9904m.mo8624i()) {
                    m11179A();
                    return;
                }
                c2417a0 = this.f9899h;
                i2 = 24;
                c2417a0.mo8847r(i2);
                return;
            case 146:
                if (this.f9904m.mo8624i()) {
                    m11180B();
                    return;
                }
                c2417a0 = this.f9899h;
                c2417a0.mo8847r(i2);
                return;
            case 147:
            case 148:
            case 149:
            case 150:
            default:
                StringBuilder sb = new StringBuilder(31);
                sb.append("Invalid C1 command: ");
                sb.append(i);
                C2467u.m12054h("Cea708Decoder", sb.toString());
                return;
            case 151:
                if (this.f9904m.mo8624i()) {
                    m11181C();
                    return;
                }
                c2417a0 = this.f9899h;
                i2 = 32;
                c2417a0.mo8847r(i2);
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
                m11191u(i7);
                if (this.f9908q == i7) {
                    return;
                }
                this.f9908q = i7;
                c2317b = this.f9903l[i7];
                this.f9904m = c2317b;
                return;
        }
    }

    /* renamed from: s */
    private void m11189s(int i) {
        C2417a0 c2417a0;
        int i2;
        if (i <= 7) {
            return;
        }
        if (i <= 15) {
            c2417a0 = this.f9899h;
            i2 = 8;
        } else if (i <= 23) {
            c2417a0 = this.f9899h;
            i2 = 16;
        } else if (i > 31) {
            return;
        } else {
            c2417a0 = this.f9899h;
            i2 = 24;
        }
        c2417a0.mo8847r(i2);
    }

    /* renamed from: t */
    private void m11190t(int i) {
        C2417a0 c2417a0;
        int i2;
        if (i <= 135) {
            c2417a0 = this.f9899h;
            i2 = 32;
        } else if (i > 143) {
            if (i > 159) {
                return;
            }
            this.f9899h.mo8847r(2);
            this.f9899h.mo8847r(this.f9899h.mo8837h(6) * 8);
            return;
        } else {
            c2417a0 = this.f9899h;
            i2 = 40;
        }
        c2417a0.mo8847r(i2);
    }

    /* renamed from: u */
    private void m11191u(int i) {
        C2317b c2317b = this.f9903l[i];
        this.f9899h.mo8847r(2);
        boolean mo8836g = this.f9899h.mo8836g();
        boolean mo8836g2 = this.f9899h.mo8836g();
        boolean mo8836g3 = this.f9899h.mo8836g();
        int mo8837h = this.f9899h.mo8837h(3);
        boolean mo8836g4 = this.f9899h.mo8836g();
        int mo8837h2 = this.f9899h.mo8837h(7);
        int mo8837h3 = this.f9899h.mo8837h(8);
        int mo8837h4 = this.f9899h.mo8837h(4);
        int mo8837h5 = this.f9899h.mo8837h(4);
        this.f9899h.mo8847r(2);
        int mo8837h6 = this.f9899h.mo8837h(6);
        this.f9899h.mo8847r(2);
        c2317b.mo8623f(mo8836g, mo8836g2, mo8836g3, mo8837h, mo8836g4, mo8837h2, mo8837h3, mo8837h5, mo8837h6, mo8837h4, this.f9899h.mo8837h(3), this.f9899h.mo8837h(3));
    }

    /* renamed from: v */
    private void m11192v(int i) {
        if (i == 127) {
            this.f9904m.mo8618a((char) 9835);
        } else {
            this.f9904m.mo8618a((char) (i & 255));
        }
    }

    /* renamed from: w */
    private void m11193w(int i) {
        this.f9904m.mo8618a((char) (i & 255));
    }

    /* renamed from: x */
    private void m11194x(int i) {
        C2317b c2317b;
        char c = ' ';
        if (i == 32) {
            c2317b = this.f9904m;
        } else if (i == 33) {
            c2317b = this.f9904m;
            c = 160;
        } else if (i == 37) {
            c2317b = this.f9904m;
            c = 8230;
        } else if (i == 42) {
            c2317b = this.f9904m;
            c = 352;
        } else if (i == 44) {
            c2317b = this.f9904m;
            c = 338;
        } else if (i == 63) {
            c2317b = this.f9904m;
            c = 376;
        } else if (i == 57) {
            c2317b = this.f9904m;
            c = 8482;
        } else if (i == 58) {
            c2317b = this.f9904m;
            c = 353;
        } else if (i == 60) {
            c2317b = this.f9904m;
            c = 339;
        } else if (i != 61) {
            switch (i) {
                case 48:
                    c2317b = this.f9904m;
                    c = 9608;
                    break;
                case 49:
                    c2317b = this.f9904m;
                    c = 8216;
                    break;
                case 50:
                    c2317b = this.f9904m;
                    c = 8217;
                    break;
                case 51:
                    c2317b = this.f9904m;
                    c = 8220;
                    break;
                case 52:
                    c2317b = this.f9904m;
                    c = 8221;
                    break;
                case 53:
                    c2317b = this.f9904m;
                    c = 8226;
                    break;
                default:
                    switch (i) {
                        case 118:
                            c2317b = this.f9904m;
                            c = 8539;
                            break;
                        case 119:
                            c2317b = this.f9904m;
                            c = 8540;
                            break;
                        case 120:
                            c2317b = this.f9904m;
                            c = 8541;
                            break;
                        case 121:
                            c2317b = this.f9904m;
                            c = 8542;
                            break;
                        case 122:
                            c2317b = this.f9904m;
                            c = 9474;
                            break;
                        case 123:
                            c2317b = this.f9904m;
                            c = 9488;
                            break;
                        case 124:
                            c2317b = this.f9904m;
                            c = 9492;
                            break;
                        case 125:
                            c2317b = this.f9904m;
                            c = 9472;
                            break;
                        case 126:
                            c2317b = this.f9904m;
                            c = 9496;
                            break;
                        case 127:
                            c2317b = this.f9904m;
                            c = 9484;
                            break;
                        default:
                            StringBuilder sb = new StringBuilder(33);
                            sb.append("Invalid G2 character: ");
                            sb.append(i);
                            C2467u.m12054h("Cea708Decoder", sb.toString());
                            return;
                    }
            }
        } else {
            c2317b = this.f9904m;
            c = 8480;
        }
        c2317b.mo8618a(c);
    }

    /* renamed from: y */
    private void m11195y(int i) {
        C2317b c2317b;
        char c;
        if (i == 160) {
            c2317b = this.f9904m;
            c = 13252;
        } else {
            StringBuilder sb = new StringBuilder(33);
            sb.append("Invalid G3 character: ");
            sb.append(i);
            C2467u.m12054h("Cea708Decoder", sb.toString());
            c2317b = this.f9904m;
            c = '_';
        }
        c2317b.mo8618a(c);
    }

    /* renamed from: z */
    private void m11196z() {
        this.f9904m.mo8628m(this.f9899h.mo8837h(4), this.f9899h.mo8837h(2), this.f9899h.mo8837h(2), this.f9899h.mo8836g(), this.f9899h.mo8836g(), this.f9899h.mo8837h(3), this.f9899h.mo8837h(3));
    }

    @Override // p063c.p118i.p119a.p120a.p154n2.p155n.AbstractC2319e, p063c.p118i.p119a.p120a.p154n2.AbstractC2302g
    /* renamed from: a */
    public /* bridge */ /* synthetic */ void mo8587a(long j) {
        super.mo8587a(j);
    }

    @Override // p063c.p118i.p119a.p120a.p154n2.p155n.AbstractC2319e
    /* renamed from: e */
    protected AbstractC2301f mo8603e() {
        List<C2296c> list = this.f9905n;
        this.f9906o = list;
        return new C2323f((List) C2427f.m11766e(list));
    }

    @Override // p063c.p118i.p119a.p120a.p154n2.p155n.AbstractC2319e
    /* renamed from: f */
    protected void mo8604f(C2306j c2306j) {
        ByteBuffer byteBuffer = (ByteBuffer) C2427f.m11766e(c2306j.f7723c);
        this.f9898g.mo8863N(byteBuffer.array(), byteBuffer.limit());
        while (this.f9898g.mo8867a() >= 3) {
            int mo8853D = this.f9898g.mo8853D() & 7;
            int i = mo8853D & 3;
            boolean z = false;
            boolean z2 = (mo8853D & 4) == 4;
            byte mo8853D2 = (byte) this.f9898g.mo8853D();
            byte mo8853D3 = (byte) this.f9898g.mo8853D();
            if (i == 2 || i == 3) {
                if (z2) {
                    if (i == 3) {
                        m11185o();
                        int i2 = (mo8853D2 & 192) >> 6;
                        int i3 = this.f9900i;
                        if (i3 != -1 && i2 != (i3 + 1) % 4) {
                            m11184F();
                            int i4 = this.f9900i;
                            StringBuilder sb = new StringBuilder(71);
                            sb.append("Sequence number discontinuity. previous=");
                            sb.append(i4);
                            sb.append(" current=");
                            sb.append(i2);
                            C2467u.m12054h("Cea708Decoder", sb.toString());
                        }
                        this.f9900i = i2;
                        int i5 = mo8853D2 & 63;
                        if (i5 == 0) {
                            i5 = 64;
                        }
                        C2318c c2318c = new C2318c(i2, i5);
                        this.f9907p = c2318c;
                        byte[] bArr = c2318c.f9946c;
                        int i6 = c2318c.f9947d;
                        c2318c.f9947d = i6 + 1;
                        bArr[i6] = mo8853D3;
                    } else {
                        if (i == 2) {
                            z = true;
                        }
                        C2427f.m11762a(z);
                        C2318c c2318c2 = this.f9907p;
                        if (c2318c2 == null) {
                            C2467u.m12049c("Cea708Decoder", "Encountered DTVCC_PACKET_DATA before DTVCC_PACKET_START");
                        } else {
                            byte[] bArr2 = c2318c2.f9946c;
                            int i7 = c2318c2.f9947d;
                            int i8 = i7 + 1;
                            c2318c2.f9947d = i8;
                            bArr2[i7] = mo8853D2;
                            c2318c2.f9947d = i8 + 1;
                            bArr2[i8] = mo8853D3;
                        }
                    }
                    C2318c c2318c3 = this.f9907p;
                    if (c2318c3.f9947d == (c2318c3.f9945b * 2) - 1) {
                        m11185o();
                    }
                }
            }
        }
    }

    @Override // p063c.p118i.p119a.p120a.p154n2.p155n.AbstractC2319e, p063c.p118i.p119a.p120a.p124e2.AbstractC1745c
    public void flush() {
        super.flush();
        this.f9905n = null;
        this.f9906o = null;
        this.f9908q = 0;
        this.f9904m = this.f9903l[0];
        m11184F();
        this.f9907p = null;
    }

    @Override // p063c.p118i.p119a.p120a.p154n2.p155n.AbstractC2319e
    /* renamed from: g */
    public /* bridge */ /* synthetic */ C2306j mo8605g() {
        return super.mo7389c();
    }

    @Override // p063c.p118i.p119a.p120a.p154n2.p155n.AbstractC2319e
    /* renamed from: h */
    public /* bridge */ /* synthetic */ AbstractC2307k mo8606h() {
        return super.mo7388b();
    }

    @Override // p063c.p118i.p119a.p120a.p154n2.p155n.AbstractC2319e
    /* renamed from: k */
    protected boolean mo8607k() {
        return this.f9905n != this.f9906o;
    }

    @Override // p063c.p118i.p119a.p120a.p154n2.p155n.AbstractC2319e
    /* renamed from: l */
    public /* bridge */ /* synthetic */ void mo8608l(C2306j c2306j) {
        super.mo7390d(c2306j);
    }

    @Override // p063c.p118i.p119a.p120a.p154n2.p155n.AbstractC2319e, p063c.p118i.p119a.p120a.p124e2.AbstractC1745c
    public /* bridge */ /* synthetic */ void release() {
        super.release();
    }
}
