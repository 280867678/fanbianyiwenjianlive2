package p006b.p028g.p036j;

import android.text.SpannableStringBuilder;
import com.umeng.analytics.pro.C6537cb;
import java.util.Locale;

/* renamed from: b.g.j.a */
/* loaded from: classes.dex */
public final class C1058a {

    /* renamed from: a */
    static final AbstractC1065d f5593a;

    /* renamed from: b */
    private static final String f5594b = Character.toString(8206);

    /* renamed from: c */
    private static final String f5595c = Character.toString(8207);

    /* renamed from: d */
    static final C1058a f5596d;

    /* renamed from: e */
    static final C1058a f5597e;

    /* renamed from: f */
    private final boolean f5598f;

    /* renamed from: g */
    private final int f5599g;

    /* renamed from: h */
    private final AbstractC1065d f5600h;

    /* renamed from: b.g.j.a$a */
    /* loaded from: classes.dex */
    public static final class C1059a {

        /* renamed from: a */
        private boolean f5601a;

        /* renamed from: b */
        private int f5602b;

        /* renamed from: c */
        private AbstractC1065d f5603c;

        public C1059a() {
            m21890c(C1058a.m21899e(Locale.getDefault()));
        }

        /* renamed from: b */
        private static C1058a m21891b(boolean z) {
            return z ? C1058a.f5597e : C1058a.f5596d;
        }

        /* renamed from: c */
        private void m21890c(boolean z) {
            this.f5601a = z;
            this.f5603c = C1058a.f5593a;
            this.f5602b = 2;
        }

        /* renamed from: a */
        public C1058a m21892a() {
            return (this.f5602b == 2 && this.f5603c == C1058a.f5593a) ? m21891b(this.f5601a) : new C1058a(this.f5601a, this.f5602b, this.f5603c);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b.g.j.a$b */
    /* loaded from: classes.dex */
    public static class C1060b {

        /* renamed from: a */
        private static final byte[] f5604a = new byte[1792];

        /* renamed from: b */
        private final CharSequence f5605b;

        /* renamed from: c */
        private final boolean f5606c;

        /* renamed from: d */
        private final int f5607d;

        /* renamed from: e */
        private int f5608e;

        /* renamed from: f */
        private char f5609f;

        static {
            for (int i = 0; i < 1792; i++) {
                f5604a[i] = Character.getDirectionality(i);
            }
        }

        C1060b(CharSequence charSequence, boolean z) {
            this.f5605b = charSequence;
            this.f5606c = z;
            this.f5607d = charSequence.length();
        }

        /* renamed from: c */
        private static byte m21887c(char c) {
            return c < 1792 ? f5604a[c] : Character.getDirectionality(c);
        }

        /* renamed from: f */
        private byte m21884f() {
            char charAt;
            int i = this.f5608e;
            do {
                int i2 = this.f5608e;
                if (i2 <= 0) {
                    break;
                }
                CharSequence charSequence = this.f5605b;
                int i3 = i2 - 1;
                this.f5608e = i3;
                charAt = charSequence.charAt(i3);
                this.f5609f = charAt;
                if (charAt == '&') {
                    return (byte) 12;
                }
            } while (charAt != ';');
            this.f5608e = i;
            this.f5609f = ';';
            return C6537cb.f26428k;
        }

        /* renamed from: g */
        private byte m21883g() {
            char charAt;
            do {
                int i = this.f5608e;
                if (i >= this.f5607d) {
                    return (byte) 12;
                }
                CharSequence charSequence = this.f5605b;
                this.f5608e = i + 1;
                charAt = charSequence.charAt(i);
                this.f5609f = charAt;
            } while (charAt != ';');
            return (byte) 12;
        }

        /* renamed from: h */
        private byte m21882h() {
            char charAt;
            int i = this.f5608e;
            while (true) {
                int i2 = this.f5608e;
                if (i2 <= 0) {
                    break;
                }
                CharSequence charSequence = this.f5605b;
                int i3 = i2 - 1;
                this.f5608e = i3;
                char charAt2 = charSequence.charAt(i3);
                this.f5609f = charAt2;
                if (charAt2 == '<') {
                    return (byte) 12;
                }
                if (charAt2 == '>') {
                    break;
                } else if (charAt2 == '\"' || charAt2 == '\'') {
                    do {
                        int i4 = this.f5608e;
                        if (i4 > 0) {
                            CharSequence charSequence2 = this.f5605b;
                            int i5 = i4 - 1;
                            this.f5608e = i5;
                            charAt = charSequence2.charAt(i5);
                            this.f5609f = charAt;
                        }
                    } while (charAt != charAt2);
                }
            }
            this.f5608e = i;
            this.f5609f = '>';
            return C6537cb.f26428k;
        }

        /* renamed from: i */
        private byte m21881i() {
            char charAt;
            int i = this.f5608e;
            while (true) {
                int i2 = this.f5608e;
                if (i2 >= this.f5607d) {
                    this.f5608e = i;
                    this.f5609f = '<';
                    return C6537cb.f26428k;
                }
                CharSequence charSequence = this.f5605b;
                this.f5608e = i2 + 1;
                char charAt2 = charSequence.charAt(i2);
                this.f5609f = charAt2;
                if (charAt2 == '>') {
                    return (byte) 12;
                }
                if (charAt2 == '\"' || charAt2 == '\'') {
                    do {
                        int i3 = this.f5608e;
                        if (i3 < this.f5607d) {
                            CharSequence charSequence2 = this.f5605b;
                            this.f5608e = i3 + 1;
                            charAt = charSequence2.charAt(i3);
                            this.f5609f = charAt;
                        }
                    } while (charAt != charAt2);
                }
            }
        }

        /* renamed from: a */
        byte m21889a() {
            char charAt = this.f5605b.charAt(this.f5608e - 1);
            this.f5609f = charAt;
            if (Character.isLowSurrogate(charAt)) {
                int codePointBefore = Character.codePointBefore(this.f5605b, this.f5608e);
                this.f5608e -= Character.charCount(codePointBefore);
                return Character.getDirectionality(codePointBefore);
            }
            this.f5608e--;
            byte m21887c = m21887c(this.f5609f);
            if (!this.f5606c) {
                return m21887c;
            }
            char c = this.f5609f;
            return c == '>' ? m21882h() : c == ';' ? m21884f() : m21887c;
        }

        /* renamed from: b */
        byte m21888b() {
            char charAt = this.f5605b.charAt(this.f5608e);
            this.f5609f = charAt;
            if (Character.isHighSurrogate(charAt)) {
                int codePointAt = Character.codePointAt(this.f5605b, this.f5608e);
                this.f5608e += Character.charCount(codePointAt);
                return Character.getDirectionality(codePointAt);
            }
            this.f5608e++;
            byte m21887c = m21887c(this.f5609f);
            if (!this.f5606c) {
                return m21887c;
            }
            char c = this.f5609f;
            return c == '<' ? m21881i() : c == '&' ? m21883g() : m21887c;
        }

        /* renamed from: d */
        int m21886d() {
            this.f5608e = 0;
            int i = 0;
            int i2 = 0;
            int i3 = 0;
            while (this.f5608e < this.f5607d && i == 0) {
                byte m21888b = m21888b();
                if (m21888b != 0) {
                    if (m21888b == 1 || m21888b == 2) {
                        if (i3 == 0) {
                            return 1;
                        }
                    } else if (m21888b != 9) {
                        switch (m21888b) {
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
            while (this.f5608e > 0) {
                switch (m21889a()) {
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
        int m21885e() {
            this.f5608e = this.f5607d;
            int i = 0;
            int i2 = 0;
            while (this.f5608e > 0) {
                byte m21889a = m21889a();
                if (m21889a != 0) {
                    if (m21889a == 1 || m21889a == 2) {
                        if (i == 0) {
                            return 1;
                        }
                        if (i2 == 0) {
                            i2 = i;
                        }
                    } else if (m21889a != 9) {
                        switch (m21889a) {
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
        AbstractC1065d abstractC1065d = C1066e.f5627c;
        f5593a = abstractC1065d;
        f5596d = new C1058a(false, 2, abstractC1065d);
        f5597e = new C1058a(true, 2, abstractC1065d);
    }

    C1058a(boolean z, int i, AbstractC1065d abstractC1065d) {
        this.f5598f = z;
        this.f5599g = i;
        this.f5600h = abstractC1065d;
    }

    /* renamed from: a */
    private static int m21903a(CharSequence charSequence) {
        return new C1060b(charSequence, false).m21886d();
    }

    /* renamed from: b */
    private static int m21902b(CharSequence charSequence) {
        return new C1060b(charSequence, false).m21885e();
    }

    /* renamed from: c */
    public static C1058a m21901c() {
        return new C1059a().m21892a();
    }

    /* renamed from: e */
    static boolean m21899e(Locale locale) {
        return C1073f.m21859b(locale) == 1;
    }

    /* renamed from: f */
    private String m21898f(CharSequence charSequence, AbstractC1065d abstractC1065d) {
        boolean mo21863a = abstractC1065d.mo21863a(charSequence, 0, charSequence.length());
        return (this.f5598f || (!mo21863a && m21902b(charSequence) != 1)) ? this.f5598f ? (!mo21863a || m21902b(charSequence) == -1) ? f5595c : "" : "" : f5594b;
    }

    /* renamed from: g */
    private String m21897g(CharSequence charSequence, AbstractC1065d abstractC1065d) {
        boolean mo21863a = abstractC1065d.mo21863a(charSequence, 0, charSequence.length());
        return (this.f5598f || (!mo21863a && m21903a(charSequence) != 1)) ? this.f5598f ? (!mo21863a || m21903a(charSequence) == -1) ? f5595c : "" : "" : f5594b;
    }

    /* renamed from: d */
    public boolean m21900d() {
        return (this.f5599g & 2) != 0;
    }

    /* renamed from: h */
    public CharSequence m21896h(CharSequence charSequence) {
        return m21895i(charSequence, this.f5600h, true);
    }

    /* renamed from: i */
    public CharSequence m21895i(CharSequence charSequence, AbstractC1065d abstractC1065d, boolean z) {
        if (charSequence == null) {
            return null;
        }
        boolean mo21863a = abstractC1065d.mo21863a(charSequence, 0, charSequence.length());
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (m21900d() && z) {
            spannableStringBuilder.append((CharSequence) m21897g(charSequence, mo21863a ? C1066e.f5626b : C1066e.f5625a));
        }
        if (mo21863a != this.f5598f) {
            spannableStringBuilder.append(mo21863a ? (char) 8235 : (char) 8234);
            spannableStringBuilder.append(charSequence);
            spannableStringBuilder.append((char) 8236);
        } else {
            spannableStringBuilder.append(charSequence);
        }
        if (z) {
            spannableStringBuilder.append((CharSequence) m21898f(charSequence, mo21863a ? C1066e.f5626b : C1066e.f5625a));
        }
        return spannableStringBuilder;
    }

    /* renamed from: j */
    public String m21894j(String str) {
        return m21893k(str, this.f5600h, true);
    }

    /* renamed from: k */
    public String m21893k(String str, AbstractC1065d abstractC1065d, boolean z) {
        if (str == null) {
            return null;
        }
        return m21895i(str, abstractC1065d, z).toString();
    }
}
