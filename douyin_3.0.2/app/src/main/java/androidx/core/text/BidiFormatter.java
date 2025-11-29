package androidx.core.text;

import android.text.SpannableStringBuilder;
import java.util.Locale;
import kotlin.text.Typography;

/* renamed from: androidx.core.text.a */
/* loaded from: classes.dex */
public final class BidiFormatter {

    /* renamed from: d */
    private static final char f3651d = 8234;

    /* renamed from: e */
    private static final char f3652e = 8235;

    /* renamed from: f */
    private static final char f3653f = 8236;

    /* renamed from: k */
    private static final String f3658k = "";

    /* renamed from: l */
    private static final int f3659l = 2;

    /* renamed from: m */
    private static final int f3660m = 2;

    /* renamed from: q */
    private static final int f3661q = -1;

    /* renamed from: r */
    private static final int f3662r = 0;

    /* renamed from: s */
    private static final int f3663s = 1;

    /* renamed from: n */
    private final boolean f3664n;

    /* renamed from: o */
    private final int f3665o;

    /* renamed from: p */
    private final TextDirectionHeuristicCompat f3666p;

    /* renamed from: a */
    static final TextDirectionHeuristicCompat f3648a = TextDirectionHeuristicsCompat.f3711c;

    /* renamed from: g */
    private static final char f3654g = 8206;

    /* renamed from: i */
    private static final String f3656i = Character.toString(f3654g);

    /* renamed from: h */
    private static final char f3655h = 8207;

    /* renamed from: j */
    private static final String f3657j = Character.toString(f3655h);

    /* renamed from: b */
    static final BidiFormatter f3649b = new BidiFormatter(false, 2, f3648a);

    /* renamed from: c */
    static final BidiFormatter f3650c = new BidiFormatter(true, 2, f3648a);

    /* compiled from: BidiFormatter.java */
    /* renamed from: androidx.core.text.a$a */
    /* loaded from: classes.dex */
    public static final class C0444a {

        /* renamed from: a */
        private boolean f3667a;

        /* renamed from: b */
        private int f3668b;

        /* renamed from: c */
        private TextDirectionHeuristicCompat f3669c;

        public C0444a() {
            m35420b(BidiFormatter.m35428b(Locale.getDefault()));
        }

        public C0444a(boolean z) {
            m35420b(z);
        }

        public C0444a(Locale locale) {
            m35420b(BidiFormatter.m35428b(locale));
        }

        /* renamed from: b */
        private void m35420b(boolean z) {
            this.f3667a = z;
            this.f3669c = BidiFormatter.f3648a;
            this.f3668b = 2;
        }

        /* renamed from: a */
        public C0444a m35421a(boolean z) {
            if (z) {
                this.f3668b |= 2;
            } else {
                this.f3668b &= -3;
            }
            return this;
        }

        /* renamed from: a */
        public C0444a m35422a(TextDirectionHeuristicCompat eVar) {
            this.f3669c = eVar;
            return this;
        }

        /* renamed from: c */
        private static BidiFormatter m35419c(boolean z) {
            return z ? BidiFormatter.f3650c : BidiFormatter.f3649b;
        }

        /* renamed from: a */
        public BidiFormatter m35423a() {
            if (this.f3668b == 2 && this.f3669c == BidiFormatter.f3648a) {
                return m35419c(this.f3667a);
            }
            return new BidiFormatter(this.f3667a, this.f3668b, this.f3669c);
        }
    }

    /* renamed from: a */
    public static BidiFormatter m35443a() {
        return new C0444a().m35423a();
    }

    /* renamed from: a */
    public static BidiFormatter m35433a(boolean z) {
        return new C0444a(z).m35423a();
    }

    /* renamed from: a */
    public static BidiFormatter m35434a(Locale locale) {
        return new C0444a(locale).m35423a();
    }

    BidiFormatter(boolean z, int i, TextDirectionHeuristicCompat eVar) {
        this.f3664n = z;
        this.f3665o = i;
        this.f3666p = eVar;
    }

    /* renamed from: b */
    public boolean m35432b() {
        return this.f3664n;
    }

    /* renamed from: c */
    public boolean m35427c() {
        return (this.f3665o & 2) != 0;
    }

    /* renamed from: b */
    private String m35430b(CharSequence charSequence, TextDirectionHeuristicCompat eVar) {
        boolean a = eVar.mo35383a(charSequence, 0, charSequence.length());
        if (this.f3664n || (!a && m35426c(charSequence) != 1)) {
            return this.f3664n ? (!a || m35426c(charSequence) == -1) ? f3657j : "" : "";
        }
        return f3656i;
    }

    /* renamed from: c */
    private String m35425c(CharSequence charSequence, TextDirectionHeuristicCompat eVar) {
        boolean a = eVar.mo35383a(charSequence, 0, charSequence.length());
        if (this.f3664n || (!a && m35424d(charSequence) != 1)) {
            return this.f3664n ? (!a || m35424d(charSequence) == -1) ? f3657j : "" : "";
        }
        return f3656i;
    }

    /* renamed from: a */
    public boolean m35438a(String str) {
        return m35442a((CharSequence) str);
    }

    /* renamed from: a */
    public boolean m35442a(CharSequence charSequence) {
        return this.f3666p.mo35383a(charSequence, 0, charSequence.length());
    }

    /* renamed from: a */
    public String m35436a(String str, TextDirectionHeuristicCompat eVar, boolean z) {
        if (str == null) {
            return null;
        }
        return m35440a((CharSequence) str, eVar, z).toString();
    }

    /* renamed from: a */
    public CharSequence m35440a(CharSequence charSequence, TextDirectionHeuristicCompat eVar, boolean z) {
        if (charSequence == null) {
            return null;
        }
        boolean a = eVar.mo35383a(charSequence, 0, charSequence.length());
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (m35427c() && z) {
            spannableStringBuilder.append((CharSequence) m35425c(charSequence, a ? TextDirectionHeuristicsCompat.f3710b : TextDirectionHeuristicsCompat.f3709a));
        }
        if (a != this.f3664n) {
            spannableStringBuilder.append(a ? f3652e : f3651d);
            spannableStringBuilder.append(charSequence);
            spannableStringBuilder.append(f3653f);
        } else {
            spannableStringBuilder.append(charSequence);
        }
        if (z) {
            spannableStringBuilder.append((CharSequence) m35430b(charSequence, a ? TextDirectionHeuristicsCompat.f3710b : TextDirectionHeuristicsCompat.f3709a));
        }
        return spannableStringBuilder;
    }

    /* renamed from: a */
    public String m35437a(String str, TextDirectionHeuristicCompat eVar) {
        return m35436a(str, eVar, true);
    }

    /* renamed from: a */
    public CharSequence m35441a(CharSequence charSequence, TextDirectionHeuristicCompat eVar) {
        return m35440a(charSequence, eVar, true);
    }

    /* renamed from: a */
    public String m35435a(String str, boolean z) {
        return m35436a(str, this.f3666p, z);
    }

    /* renamed from: a */
    public CharSequence m35439a(CharSequence charSequence, boolean z) {
        return m35440a(charSequence, this.f3666p, z);
    }

    /* renamed from: b */
    public String m35429b(String str) {
        return m35436a(str, this.f3666p, true);
    }

    /* renamed from: b */
    public CharSequence m35431b(CharSequence charSequence) {
        return m35440a(charSequence, this.f3666p, true);
    }

    /* renamed from: b */
    static boolean m35428b(Locale locale) {
        return TextUtilsCompat.m35378a(locale) == 1;
    }

    /* renamed from: c */
    private static int m35426c(CharSequence charSequence) {
        return new C0445b(charSequence, false).m35416b();
    }

    /* renamed from: d */
    private static int m35424d(CharSequence charSequence) {
        return new C0445b(charSequence, false).m35418a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: BidiFormatter.java */
    /* renamed from: androidx.core.text.a$b */
    /* loaded from: classes.dex */
    public static class C0445b {

        /* renamed from: a */
        private static final int f3670a = 1792;

        /* renamed from: b */
        private static final byte[] f3671b = new byte[f3670a];

        /* renamed from: c */
        private final CharSequence f3672c;

        /* renamed from: d */
        private final boolean f3673d;

        /* renamed from: e */
        private final int f3674e;

        /* renamed from: f */
        private int f3675f;

        /* renamed from: g */
        private char f3676g;

        static {
            for (int i = 0; i < f3670a; i++) {
                f3671b[i] = Character.getDirectionality(i);
            }
        }

        C0445b(CharSequence charSequence, boolean z) {
            this.f3672c = charSequence;
            this.f3673d = z;
            this.f3674e = charSequence.length();
        }

        /* renamed from: a */
        int m35418a() {
            this.f3675f = 0;
            int i = 0;
            int i2 = 0;
            int i3 = 0;
            while (this.f3675f < this.f3674e && i == 0) {
                byte c = m35415c();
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
            while (this.f3675f > 0) {
                switch (m35414d()) {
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
        int m35416b() {
            this.f3675f = this.f3674e;
            int i = 0;
            int i2 = 0;
            while (this.f3675f > 0) {
                byte d = m35414d();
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
        private static byte m35417a(char c) {
            return c < f3670a ? f3671b[c] : Character.getDirectionality(c);
        }

        /* renamed from: c */
        byte m35415c() {
            this.f3676g = this.f3672c.charAt(this.f3675f);
            if (Character.isHighSurrogate(this.f3676g)) {
                int codePointAt = Character.codePointAt(this.f3672c, this.f3675f);
                this.f3675f += Character.charCount(codePointAt);
                return Character.getDirectionality(codePointAt);
            }
            this.f3675f++;
            byte a = m35417a(this.f3676g);
            if (!this.f3673d) {
                return a;
            }
            char c = this.f3676g;
            if (c == '<') {
                return m35413e();
            }
            return c == '&' ? m35411g() : a;
        }

        /* renamed from: d */
        byte m35414d() {
            this.f3676g = this.f3672c.charAt(this.f3675f - 1);
            if (Character.isLowSurrogate(this.f3676g)) {
                int codePointBefore = Character.codePointBefore(this.f3672c, this.f3675f);
                this.f3675f -= Character.charCount(codePointBefore);
                return Character.getDirectionality(codePointBefore);
            }
            this.f3675f--;
            byte a = m35417a(this.f3676g);
            if (!this.f3673d) {
                return a;
            }
            char c = this.f3676g;
            if (c == '>') {
                return m35412f();
            }
            return c == ';' ? m35410h() : a;
        }

        /* renamed from: e */
        private byte m35413e() {
            char charAt;
            int i = this.f3675f;
            while (true) {
                int i2 = this.f3675f;
                if (i2 < this.f3674e) {
                    CharSequence charSequence = this.f3672c;
                    this.f3675f = i2 + 1;
                    this.f3676g = charSequence.charAt(i2);
                    char c = this.f3676g;
                    if (c == '>') {
                        return (byte) 12;
                    }
                    if (c == '\"' || c == '\'') {
                        char c2 = this.f3676g;
                        do {
                            int i3 = this.f3675f;
                            if (i3 < this.f3674e) {
                                CharSequence charSequence2 = this.f3672c;
                                this.f3675f = i3 + 1;
                                charAt = charSequence2.charAt(i3);
                                this.f3676g = charAt;
                            }
                        } while (charAt != c2);
                    }
                } else {
                    this.f3675f = i;
                    this.f3676g = Typography.less;
                    return (byte) 13;
                }
            }
        }

        /* renamed from: f */
        private byte m35412f() {
            char charAt;
            int i = this.f3675f;
            while (true) {
                int i2 = this.f3675f;
                if (i2 <= 0) {
                    break;
                }
                CharSequence charSequence = this.f3672c;
                int i3 = i2 - 1;
                this.f3675f = i3;
                this.f3676g = charSequence.charAt(i3);
                char c = this.f3676g;
                if (c == '<') {
                    return (byte) 12;
                }
                if (c == '>') {
                    break;
                } else if (c == '\"' || c == '\'') {
                    char c2 = this.f3676g;
                    do {
                        int i4 = this.f3675f;
                        if (i4 > 0) {
                            CharSequence charSequence2 = this.f3672c;
                            int i5 = i4 - 1;
                            this.f3675f = i5;
                            charAt = charSequence2.charAt(i5);
                            this.f3676g = charAt;
                        }
                    } while (charAt != c2);
                }
            }
            this.f3675f = i;
            this.f3676g = Typography.greater;
            return (byte) 13;
        }

        /* renamed from: g */
        private byte m35411g() {
            char charAt;
            do {
                int i = this.f3675f;
                if (i >= this.f3674e) {
                    return (byte) 12;
                }
                CharSequence charSequence = this.f3672c;
                this.f3675f = i + 1;
                charAt = charSequence.charAt(i);
                this.f3676g = charAt;
            } while (charAt != ';');
            return (byte) 12;
        }

        /* renamed from: h */
        private byte m35410h() {
            char c;
            int i = this.f3675f;
            do {
                int i2 = this.f3675f;
                if (i2 <= 0) {
                    break;
                }
                CharSequence charSequence = this.f3672c;
                int i3 = i2 - 1;
                this.f3675f = i3;
                this.f3676g = charSequence.charAt(i3);
                c = this.f3676g;
                if (c == '&') {
                    return (byte) 12;
                }
            } while (c != ';');
            this.f3675f = i;
            this.f3676g = ';';
            return (byte) 13;
        }
    }
}
