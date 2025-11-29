package p006b.p028g.p036j;

import android.text.SpannableStringBuilder;
import com.umeng.analytics.pro.C6510cb;
import java.util.Locale;

/* renamed from: b.g.j.a */
/* loaded from: classes.dex */
public final class C1040a {

    /* renamed from: a */
    static final AbstractC1047d f5587a;

    /* renamed from: b */
    private static final String f5588b = Character.toString(8206);

    /* renamed from: c */
    private static final String f5589c = Character.toString(8207);

    /* renamed from: d */
    static final C1040a f5590d;

    /* renamed from: e */
    static final C1040a f5591e;

    /* renamed from: f */
    private final boolean f5592f;

    /* renamed from: g */
    private final int f5593g;

    /* renamed from: h */
    private final AbstractC1047d f5594h;

    /* renamed from: b.g.j.a$a */
    /* loaded from: classes.dex */
    public static final class C1041a {

        /* renamed from: a */
        private boolean f5595a;

        /* renamed from: b */
        private int f5596b;

        /* renamed from: c */
        private AbstractC1047d f5597c;

        public C1041a() {
            m5914c(C1040a.m5905e(Locale.getDefault()));
        }

        /* renamed from: b */
        private static C1040a m5913b(boolean z) {
            return z ? C1040a.f5591e : C1040a.f5590d;
        }

        /* renamed from: c */
        private void m5914c(boolean z) {
            this.f5595a = z;
            this.f5597c = C1040a.f5587a;
            this.f5596b = 2;
        }

        /* renamed from: a */
        public C1040a mo5875a() {
            return (this.f5596b == 2 && this.f5597c == C1040a.f5587a) ? m5913b(this.f5595a) : new C1040a(this.f5595a, this.f5596b, this.f5597c);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b.g.j.a$b */
    /* loaded from: classes.dex */
    public static class C1042b {

        /* renamed from: a */
        private static final byte[] f5598a = new byte[1792];

        /* renamed from: b */
        private final CharSequence f5599b;

        /* renamed from: c */
        private final boolean f5600c;

        /* renamed from: d */
        private final int f5601d;

        /* renamed from: e */
        private int f5602e;

        /* renamed from: f */
        private char f5603f;

        static {
            for (int i = 0; i < 1792; i++) {
                f5598a[i] = Character.getDirectionality(i);
            }
        }

        C1042b(CharSequence charSequence, boolean z) {
            this.f5599b = charSequence;
            this.f5600c = z;
            this.f5601d = charSequence.length();
        }

        /* renamed from: c */
        private static byte m5916c(char c) {
            return c < 1792 ? f5598a[c] : Character.getDirectionality(c);
        }

        /* renamed from: f */
        private byte m5917f() {
            char charAt;
            int i = this.f5602e;
            do {
                int i2 = this.f5602e;
                if (i2 <= 0) {
                    break;
                }
                CharSequence charSequence = this.f5599b;
                int i3 = i2 - 1;
                this.f5602e = i3;
                charAt = charSequence.charAt(i3);
                this.f5603f = charAt;
                if (charAt == '&') {
                    return (byte) 12;
                }
            } while (charAt != ';');
            this.f5602e = i;
            this.f5603f = ';';
            return C6510cb.f24267k;
        }

        /* renamed from: g */
        private byte m5918g() {
            char charAt;
            do {
                int i = this.f5602e;
                if (i >= this.f5601d) {
                    return (byte) 12;
                }
                CharSequence charSequence = this.f5599b;
                this.f5602e = i + 1;
                charAt = charSequence.charAt(i);
                this.f5603f = charAt;
            } while (charAt != ';');
            return (byte) 12;
        }

        /* renamed from: h */
        private byte m5919h() {
            char charAt;
            int i = this.f5602e;
            while (true) {
                int i2 = this.f5602e;
                if (i2 <= 0) {
                    break;
                }
                CharSequence charSequence = this.f5599b;
                int i3 = i2 - 1;
                this.f5602e = i3;
                char charAt2 = charSequence.charAt(i3);
                this.f5603f = charAt2;
                if (charAt2 == '<') {
                    return (byte) 12;
                }
                if (charAt2 == '>') {
                    break;
                } else if (charAt2 == '\"' || charAt2 == '\'') {
                    do {
                        int i4 = this.f5602e;
                        if (i4 > 0) {
                            CharSequence charSequence2 = this.f5599b;
                            int i5 = i4 - 1;
                            this.f5602e = i5;
                            charAt = charSequence2.charAt(i5);
                            this.f5603f = charAt;
                        }
                    } while (charAt != charAt2);
                }
            }
            this.f5602e = i;
            this.f5603f = '>';
            return C6510cb.f24267k;
        }

        /* renamed from: i */
        private byte m5920i() {
            char charAt;
            int i = this.f5602e;
            while (true) {
                int i2 = this.f5602e;
                if (i2 >= this.f5601d) {
                    this.f5602e = i;
                    this.f5603f = '<';
                    return C6510cb.f24267k;
                }
                CharSequence charSequence = this.f5599b;
                this.f5602e = i2 + 1;
                char charAt2 = charSequence.charAt(i2);
                this.f5603f = charAt2;
                if (charAt2 == '>') {
                    return (byte) 12;
                }
                if (charAt2 == '\"' || charAt2 == '\'') {
                    do {
                        int i3 = this.f5602e;
                        if (i3 < this.f5601d) {
                            CharSequence charSequence2 = this.f5599b;
                            this.f5602e = i3 + 1;
                            charAt = charSequence2.charAt(i3);
                            this.f5603f = charAt;
                        }
                    } while (charAt != charAt2);
                }
            }
        }

        /* renamed from: a */
        byte mo5876a() {
            char charAt = this.f5599b.charAt(this.f5602e - 1);
            this.f5603f = charAt;
            if (Character.isLowSurrogate(charAt)) {
                int codePointBefore = Character.codePointBefore(this.f5599b, this.f5602e);
                this.f5602e -= Character.charCount(codePointBefore);
                return Character.getDirectionality(codePointBefore);
            }
            this.f5602e--;
            byte m5916c = m5916c(this.f5603f);
            if (!this.f5600c) {
                return m5916c;
            }
            char c = this.f5603f;
            return c == '>' ? m5919h() : c == ';' ? m5917f() : m5916c;
        }

        /* renamed from: b */
        byte mo5877b() {
            char charAt = this.f5599b.charAt(this.f5602e);
            this.f5603f = charAt;
            if (Character.isHighSurrogate(charAt)) {
                int codePointAt = Character.codePointAt(this.f5599b, this.f5602e);
                this.f5602e += Character.charCount(codePointAt);
                return Character.getDirectionality(codePointAt);
            }
            this.f5602e++;
            byte m5916c = m5916c(this.f5603f);
            if (!this.f5600c) {
                return m5916c;
            }
            char c = this.f5603f;
            return c == '<' ? m5920i() : c == '&' ? m5918g() : m5916c;
        }

        /* renamed from: d */
        int mo5878d() {
            this.f5602e = 0;
            int i = 0;
            int i2 = 0;
            int i3 = 0;
            while (this.f5602e < this.f5601d && i == 0) {
                byte mo5877b = mo5877b();
                if (mo5877b != 0) {
                    if (mo5877b == 1 || mo5877b == 2) {
                        if (i3 == 0) {
                            return 1;
                        }
                    } else if (mo5877b != 9) {
                        switch (mo5877b) {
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
                        }
                    }
                } else if (i3 == 0) {
                    return -1;
                }
                i = i3;
            }
            if (i == 0) {
                return 0;
            }
            if (i2 != 0) {
                return i2;
            }
            while (this.f5602e > 0) {
                switch (mo5876a()) {
                    case 14:
                    case 15:
                        if (i == i3) {
                            return -1;
                        }
                        break;
                    case 16:
                    case 17:
                        if (i == i3) {
                            return 1;
                        }
                        break;
                    case 18:
                        i3++;
                        continue;
                }
                i3--;
            }
            return 0;
        }

        /* renamed from: e */
        int mo5879e() {
            this.f5602e = this.f5601d;
            int i = 0;
            int i2 = 0;
            while (this.f5602e > 0) {
                byte mo5876a = mo5876a();
                if (mo5876a != 0) {
                    if (mo5876a == 1 || mo5876a == 2) {
                        if (i == 0) {
                            return 1;
                        }
                        if (i2 == 0) {
                            i2 = i;
                        }
                    } else if (mo5876a != 9) {
                        switch (mo5876a) {
                            case 14:
                            case 15:
                                if (i2 == i) {
                                    return -1;
                                }
                                i--;
                                break;
                            case 16:
                            case 17:
                                if (i2 == i) {
                                    return 1;
                                }
                                i--;
                                break;
                            case 18:
                                i++;
                                break;
                            default:
                                if (i2 != 0) {
                                    break;
                                } else {
                                    i2 = i;
                                    break;
                                }
                        }
                    } else {
                        continue;
                    }
                } else if (i == 0) {
                    return -1;
                } else {
                    if (i2 == 0) {
                        i2 = i;
                    }
                }
            }
            return 0;
        }
    }

    static {
        AbstractC1047d abstractC1047d = C1048e.f5621c;
        f5587a = abstractC1047d;
        f5590d = new C1040a(false, 2, abstractC1047d);
        f5591e = new C1040a(true, 2, abstractC1047d);
    }

    C1040a(boolean z, int i, AbstractC1047d abstractC1047d) {
        this.f5592f = z;
        this.f5593g = i;
        this.f5594h = abstractC1047d;
    }

    /* renamed from: a */
    private static int m5902a(CharSequence charSequence) {
        return new C1042b(charSequence, false).mo5878d();
    }

    /* renamed from: b */
    private static int m5903b(CharSequence charSequence) {
        return new C1042b(charSequence, false).mo5879e();
    }

    /* renamed from: c */
    public static C1040a m5904c() {
        return new C1041a().mo5875a();
    }

    /* renamed from: e */
    static boolean m5905e(Locale locale) {
        return C1055f.m5951b(locale) == 1;
    }

    /* renamed from: f */
    private String m5906f(CharSequence charSequence, AbstractC1047d abstractC1047d) {
        boolean mo5905a = abstractC1047d.mo5905a(charSequence, 0, charSequence.length());
        return (this.f5592f || (!mo5905a && m5903b(charSequence) != 1)) ? this.f5592f ? (!mo5905a || m5903b(charSequence) == -1) ? f5589c : "" : "" : f5588b;
    }

    /* renamed from: g */
    private String m5907g(CharSequence charSequence, AbstractC1047d abstractC1047d) {
        boolean mo5905a = abstractC1047d.mo5905a(charSequence, 0, charSequence.length());
        return (this.f5592f || (!mo5905a && m5902a(charSequence) != 1)) ? this.f5592f ? (!mo5905a || m5902a(charSequence) == -1) ? f5589c : "" : "" : f5588b;
    }

    /* renamed from: d */
    public boolean mo5870d() {
        return (this.f5593g & 2) != 0;
    }

    /* renamed from: h */
    public CharSequence mo5871h(CharSequence charSequence) {
        return mo5872i(charSequence, this.f5594h, true);
    }

    /* renamed from: i */
    public CharSequence mo5872i(CharSequence charSequence, AbstractC1047d abstractC1047d, boolean z) {
        if (charSequence == null) {
            return null;
        }
        boolean mo5905a = abstractC1047d.mo5905a(charSequence, 0, charSequence.length());
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (mo5870d() && z) {
            spannableStringBuilder.append((CharSequence) m5907g(charSequence, mo5905a ? C1048e.f5620b : C1048e.f5619a));
        }
        if (mo5905a != this.f5592f) {
            spannableStringBuilder.append(mo5905a ? (char) 8235 : (char) 8234);
            spannableStringBuilder.append(charSequence);
            spannableStringBuilder.append((char) 8236);
        } else {
            spannableStringBuilder.append(charSequence);
        }
        if (z) {
            spannableStringBuilder.append((CharSequence) m5906f(charSequence, mo5905a ? C1048e.f5620b : C1048e.f5619a));
        }
        return spannableStringBuilder;
    }

    /* renamed from: j */
    public String mo5873j(String str) {
        return mo5874k(str, this.f5594h, true);
    }

    /* renamed from: k */
    public String mo5874k(String str, AbstractC1047d abstractC1047d, boolean z) {
        if (str == null) {
            return null;
        }
        return mo5872i(str, abstractC1047d, z).toString();
    }
}
