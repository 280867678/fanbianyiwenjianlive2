package androidx.core.text;

import android.text.SpannableStringBuilder;
import java.util.Locale;
import kotlin.text.Typography;

/* renamed from: androidx.core.text.a */
/* loaded from: classes.dex */
public final class BidiFormatter {

    /* renamed from: d */
    private static final char f5031d = 8234;

    /* renamed from: e */
    private static final char f5032e = 8235;

    /* renamed from: f */
    private static final char f5033f = 8236;

    /* renamed from: k */
    private static final String f5038k = "";

    /* renamed from: l */
    private static final int f5039l = 2;

    /* renamed from: m */
    private static final int f5040m = 2;

    /* renamed from: q */
    private static final int f5041q = -1;

    /* renamed from: r */
    private static final int f5042r = 0;

    /* renamed from: s */
    private static final int f5043s = 1;

    /* renamed from: n */
    private final boolean f5044n;

    /* renamed from: o */
    private final int f5045o;

    /* renamed from: p */
    private final TextDirectionHeuristicCompat f5046p;

    /* renamed from: a */
    static final TextDirectionHeuristicCompat f5028a = TextDirectionHeuristicsCompat.f5091c;

    /* renamed from: g */
    private static final char f5034g = 8206;

    /* renamed from: i */
    private static final String f5036i = Character.toString(f5034g);

    /* renamed from: h */
    private static final char f5035h = 8207;

    /* renamed from: j */
    private static final String f5037j = Character.toString(f5035h);

    /* renamed from: b */
    static final BidiFormatter f5029b = new BidiFormatter(false, 2, f5028a);

    /* renamed from: c */
    static final BidiFormatter f5030c = new BidiFormatter(true, 2, f5028a);

    /* compiled from: BidiFormatter.java */
    /* renamed from: androidx.core.text.a$a */
    /* loaded from: classes.dex */
    public static final class C0564a {

        /* renamed from: a */
        private boolean f5047a;

        /* renamed from: b */
        private int f5048b;

        /* renamed from: c */
        private TextDirectionHeuristicCompat f5049c;

        public C0564a() {
            m39188b(BidiFormatter.m39196b(Locale.getDefault()));
        }

        public C0564a(boolean z) {
            m39188b(z);
        }

        public C0564a(Locale locale) {
            m39188b(BidiFormatter.m39196b(locale));
        }

        /* renamed from: b */
        private void m39188b(boolean z) {
            this.f5047a = z;
            this.f5049c = BidiFormatter.f5028a;
            this.f5048b = 2;
        }

        /* renamed from: a */
        public C0564a m39189a(boolean z) {
            if (z) {
                this.f5048b |= 2;
            } else {
                this.f5048b &= -3;
            }
            return this;
        }

        /* renamed from: a */
        public C0564a m39190a(TextDirectionHeuristicCompat eVar) {
            this.f5049c = eVar;
            return this;
        }

        /* renamed from: c */
        private static BidiFormatter m39187c(boolean z) {
            return z ? BidiFormatter.f5030c : BidiFormatter.f5029b;
        }

        /* renamed from: a */
        public BidiFormatter m39191a() {
            if (this.f5048b == 2 && this.f5049c == BidiFormatter.f5028a) {
                return m39187c(this.f5047a);
            }
            return new BidiFormatter(this.f5047a, this.f5048b, this.f5049c);
        }
    }

    /* renamed from: a */
    public static BidiFormatter m39211a() {
        return new C0564a().m39191a();
    }

    /* renamed from: a */
    public static BidiFormatter m39201a(boolean z) {
        return new C0564a(z).m39191a();
    }

    /* renamed from: a */
    public static BidiFormatter m39202a(Locale locale) {
        return new C0564a(locale).m39191a();
    }

    BidiFormatter(boolean z, int i, TextDirectionHeuristicCompat eVar) {
        this.f5044n = z;
        this.f5045o = i;
        this.f5046p = eVar;
    }

    /* renamed from: b */
    public boolean m39200b() {
        return this.f5044n;
    }

    /* renamed from: c */
    public boolean m39195c() {
        return (this.f5045o & 2) != 0;
    }

    /* renamed from: b */
    private String m39198b(CharSequence charSequence, TextDirectionHeuristicCompat eVar) {
        boolean a = eVar.mo39151a(charSequence, 0, charSequence.length());
        if (this.f5044n || (!a && m39194c(charSequence) != 1)) {
            return this.f5044n ? (!a || m39194c(charSequence) == -1) ? f5037j : "" : "";
        }
        return f5036i;
    }

    /* renamed from: c */
    private String m39193c(CharSequence charSequence, TextDirectionHeuristicCompat eVar) {
        boolean a = eVar.mo39151a(charSequence, 0, charSequence.length());
        if (this.f5044n || (!a && m39192d(charSequence) != 1)) {
            return this.f5044n ? (!a || m39192d(charSequence) == -1) ? f5037j : "" : "";
        }
        return f5036i;
    }

    /* renamed from: a */
    public boolean m39206a(String str) {
        return m39210a((CharSequence) str);
    }

    /* renamed from: a */
    public boolean m39210a(CharSequence charSequence) {
        return this.f5046p.mo39151a(charSequence, 0, charSequence.length());
    }

    /* renamed from: a */
    public String m39204a(String str, TextDirectionHeuristicCompat eVar, boolean z) {
        if (str == null) {
            return null;
        }
        return m39208a((CharSequence) str, eVar, z).toString();
    }

    /* renamed from: a */
    public CharSequence m39208a(CharSequence charSequence, TextDirectionHeuristicCompat eVar, boolean z) {
        if (charSequence == null) {
            return null;
        }
        boolean a = eVar.mo39151a(charSequence, 0, charSequence.length());
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (m39195c() && z) {
            spannableStringBuilder.append((CharSequence) m39193c(charSequence, a ? TextDirectionHeuristicsCompat.f5090b : TextDirectionHeuristicsCompat.f5089a));
        }
        if (a != this.f5044n) {
            spannableStringBuilder.append(a ? f5032e : f5031d);
            spannableStringBuilder.append(charSequence);
            spannableStringBuilder.append(f5033f);
        } else {
            spannableStringBuilder.append(charSequence);
        }
        if (z) {
            spannableStringBuilder.append((CharSequence) m39198b(charSequence, a ? TextDirectionHeuristicsCompat.f5090b : TextDirectionHeuristicsCompat.f5089a));
        }
        return spannableStringBuilder;
    }

    /* renamed from: a */
    public String m39205a(String str, TextDirectionHeuristicCompat eVar) {
        return m39204a(str, eVar, true);
    }

    /* renamed from: a */
    public CharSequence m39209a(CharSequence charSequence, TextDirectionHeuristicCompat eVar) {
        return m39208a(charSequence, eVar, true);
    }

    /* renamed from: a */
    public String m39203a(String str, boolean z) {
        return m39204a(str, this.f5046p, z);
    }

    /* renamed from: a */
    public CharSequence m39207a(CharSequence charSequence, boolean z) {
        return m39208a(charSequence, this.f5046p, z);
    }

    /* renamed from: b */
    public String m39197b(String str) {
        return m39204a(str, this.f5046p, true);
    }

    /* renamed from: b */
    public CharSequence m39199b(CharSequence charSequence) {
        return m39208a(charSequence, this.f5046p, true);
    }

    /* renamed from: b */
    static boolean m39196b(Locale locale) {
        return TextUtilsCompat.m39146a(locale) == 1;
    }

    /* renamed from: c */
    private static int m39194c(CharSequence charSequence) {
        return new C0565b(charSequence, false).m39184b();
    }

    /* renamed from: d */
    private static int m39192d(CharSequence charSequence) {
        return new C0565b(charSequence, false).m39186a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: BidiFormatter.java */
    /* renamed from: androidx.core.text.a$b */
    /* loaded from: classes.dex */
    public static class C0565b {

        /* renamed from: a */
        private static final int f5050a = 1792;

        /* renamed from: b */
        private static final byte[] f5051b = new byte[f5050a];

        /* renamed from: c */
        private final CharSequence f5052c;

        /* renamed from: d */
        private final boolean f5053d;

        /* renamed from: e */
        private final int f5054e;

        /* renamed from: f */
        private int f5055f;

        /* renamed from: g */
        private char f5056g;

        static {
            for (int i = 0; i < f5050a; i++) {
                f5051b[i] = Character.getDirectionality(i);
            }
        }

        C0565b(CharSequence charSequence, boolean z) {
            this.f5052c = charSequence;
            this.f5053d = z;
            this.f5054e = charSequence.length();
        }

        /* renamed from: a */
        int m39186a() {
            this.f5055f = 0;
            int i = 0;
            int i2 = 0;
            int i3 = 0;
            while (this.f5055f < this.f5054e && i == 0) {
                byte c = m39183c();
                if (c != 9) {
                    switch (c) {
                        case 0:
                            if (i3 == 0) {
                                return -1;
                            }
                            i = i3;
                            break;
                        case 1:
                        case 2:
                            if (i3 == 0) {
                                return 1;
                            }
                            i = i3;
                            break;
                        default:
                            switch (c) {
                                case 14:
                                case 15:
                                    i3++;
                                    i2 = -1;
                                    break;
                                case 16:
                                case 17:
                                    i3++;
                                    i2 = 1;
                                    break;
                                case 18:
                                    i3--;
                                    i2 = 0;
                                    break;
                                default:
                                    i = i3;
                                    break;
                            }
                    }
                }
            }
            if (i == 0) {
                return 0;
            }
            if (i2 != 0) {
                return i2;
            }
            while (this.f5055f > 0) {
                switch (m39182d()) {
                    case 14:
                    case 15:
                        if (i != i3) {
                            i3--;
                            break;
                        } else {
                            return -1;
                        }
                    case 16:
                    case 17:
                        if (i != i3) {
                            i3--;
                            break;
                        } else {
                            return 1;
                        }
                    case 18:
                        i3++;
                        break;
                }
            }
            return 0;
        }

        /* renamed from: b */
        int m39184b() {
            this.f5055f = this.f5054e;
            int i = 0;
            int i2 = 0;
            while (this.f5055f > 0) {
                byte d = m39182d();
                if (d != 9) {
                    switch (d) {
                        case 0:
                            if (i2 != 0) {
                                if (i != 0) {
                                    break;
                                } else {
                                    i = i2;
                                    break;
                                }
                            } else {
                                return -1;
                            }
                        case 1:
                        case 2:
                            if (i2 != 0) {
                                if (i != 0) {
                                    break;
                                } else {
                                    i = i2;
                                    break;
                                }
                            } else {
                                return 1;
                            }
                        default:
                            switch (d) {
                                case 14:
                                case 15:
                                    if (i != i2) {
                                        i2--;
                                        break;
                                    } else {
                                        return -1;
                                    }
                                case 16:
                                case 17:
                                    if (i != i2) {
                                        i2--;
                                        break;
                                    } else {
                                        return 1;
                                    }
                                case 18:
                                    i2++;
                                    break;
                                default:
                                    if (i != 0) {
                                        break;
                                    } else {
                                        i = i2;
                                        break;
                                    }
                            }
                    }
                }
            }
            return 0;
        }

        /* renamed from: a */
        private static byte m39185a(char c) {
            return c < f5050a ? f5051b[c] : Character.getDirectionality(c);
        }

        /* renamed from: c */
        byte m39183c() {
            this.f5056g = this.f5052c.charAt(this.f5055f);
            if (Character.isHighSurrogate(this.f5056g)) {
                int codePointAt = Character.codePointAt(this.f5052c, this.f5055f);
                this.f5055f += Character.charCount(codePointAt);
                return Character.getDirectionality(codePointAt);
            }
            this.f5055f++;
            byte a = m39185a(this.f5056g);
            if (!this.f5053d) {
                return a;
            }
            char c = this.f5056g;
            if (c == '<') {
                return m39181e();
            }
            return c == '&' ? m39179g() : a;
        }

        /* renamed from: d */
        byte m39182d() {
            this.f5056g = this.f5052c.charAt(this.f5055f - 1);
            if (Character.isLowSurrogate(this.f5056g)) {
                int codePointBefore = Character.codePointBefore(this.f5052c, this.f5055f);
                this.f5055f -= Character.charCount(codePointBefore);
                return Character.getDirectionality(codePointBefore);
            }
            this.f5055f--;
            byte a = m39185a(this.f5056g);
            if (!this.f5053d) {
                return a;
            }
            char c = this.f5056g;
            if (c == '>') {
                return m39180f();
            }
            return c == ';' ? m39178h() : a;
        }

        /* renamed from: e */
        private byte m39181e() {
            char charAt;
            int i = this.f5055f;
            while (true) {
                int i2 = this.f5055f;
                if (i2 < this.f5054e) {
                    CharSequence charSequence = this.f5052c;
                    this.f5055f = i2 + 1;
                    this.f5056g = charSequence.charAt(i2);
                    char c = this.f5056g;
                    if (c == '>') {
                        return (byte) 12;
                    }
                    if (c == '\"' || c == '\'') {
                        char c2 = this.f5056g;
                        do {
                            int i3 = this.f5055f;
                            if (i3 < this.f5054e) {
                                CharSequence charSequence2 = this.f5052c;
                                this.f5055f = i3 + 1;
                                charAt = charSequence2.charAt(i3);
                                this.f5056g = charAt;
                            }
                        } while (charAt != c2);
                    }
                } else {
                    this.f5055f = i;
                    this.f5056g = Typography.less;
                    return (byte) 13;
                }
            }
        }

        /* renamed from: f */
        private byte m39180f() {
            char charAt;
            int i = this.f5055f;
            while (true) {
                int i2 = this.f5055f;
                if (i2 <= 0) {
                    break;
                }
                CharSequence charSequence = this.f5052c;
                int i3 = i2 - 1;
                this.f5055f = i3;
                this.f5056g = charSequence.charAt(i3);
                char c = this.f5056g;
                if (c == '<') {
                    return (byte) 12;
                }
                if (c == '>') {
                    break;
                } else if (c == '\"' || c == '\'') {
                    char c2 = this.f5056g;
                    do {
                        int i4 = this.f5055f;
                        if (i4 > 0) {
                            CharSequence charSequence2 = this.f5052c;
                            int i5 = i4 - 1;
                            this.f5055f = i5;
                            charAt = charSequence2.charAt(i5);
                            this.f5056g = charAt;
                        }
                    } while (charAt != c2);
                }
            }
            this.f5055f = i;
            this.f5056g = Typography.greater;
            return (byte) 13;
        }

        /* renamed from: g */
        private byte m39179g() {
            char charAt;
            do {
                int i = this.f5055f;
                if (i >= this.f5054e) {
                    return (byte) 12;
                }
                CharSequence charSequence = this.f5052c;
                this.f5055f = i + 1;
                charAt = charSequence.charAt(i);
                this.f5056g = charAt;
            } while (charAt != ';');
            return (byte) 12;
        }

        /* renamed from: h */
        private byte m39178h() {
            char c;
            int i = this.f5055f;
            do {
                int i2 = this.f5055f;
                if (i2 <= 0) {
                    break;
                }
                CharSequence charSequence = this.f5052c;
                int i3 = i2 - 1;
                this.f5055f = i3;
                this.f5056g = charSequence.charAt(i3);
                c = this.f5056g;
                if (c == '&') {
                    return (byte) 12;
                }
            } while (c != ';');
            this.f5055f = i;
            this.f5056g = ';';
            return (byte) 13;
        }
    }
}
