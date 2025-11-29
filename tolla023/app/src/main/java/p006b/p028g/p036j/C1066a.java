package p006b.p028g.p036j;

import android.text.SpannableStringBuilder;
import com.umeng.analytics.pro.C6879cb;
import java.util.Locale;

/* renamed from: b.g.j.a */
/* loaded from: classes.dex */
public final class C1066a {

    /* renamed from: a */
    static final AbstractC1073d f5578a;

    /* renamed from: b */
    private static final String f5579b = Character.toString(8206);

    /* renamed from: c */
    private static final String f5580c = Character.toString(8207);

    /* renamed from: d */
    static final C1066a f5581d;

    /* renamed from: e */
    static final C1066a f5582e;

    /* renamed from: f */
    private final boolean f5583f;

    /* renamed from: g */
    private final int f5584g;

    /* renamed from: h */
    private final AbstractC1073d f5585h;

    /* renamed from: b.g.j.a$a */
    /* loaded from: classes.dex */
    public static final class C1067a {

        /* renamed from: a */
        private boolean f5586a;

        /* renamed from: b */
        private int f5587b;

        /* renamed from: c */
        private AbstractC1073d f5588c;

        public C1067a() {
            m22935c(C1066a.m22944e(Locale.getDefault()));
        }

        /* renamed from: b */
        private static C1066a m22936b(boolean z) {
            return z ? C1066a.f5582e : C1066a.f5581d;
        }

        /* renamed from: c */
        private void m22935c(boolean z) {
            this.f5586a = z;
            this.f5588c = C1066a.f5578a;
            this.f5587b = 2;
        }

        /* renamed from: a */
        public C1066a m22937a() {
            return (this.f5587b == 2 && this.f5588c == C1066a.f5578a) ? m22936b(this.f5586a) : new C1066a(this.f5586a, this.f5587b, this.f5588c);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b.g.j.a$b */
    /* loaded from: classes.dex */
    public static class C1068b {

        /* renamed from: a */
        private static final byte[] f5589a = new byte[1792];

        /* renamed from: b */
        private final CharSequence f5590b;

        /* renamed from: c */
        private final boolean f5591c;

        /* renamed from: d */
        private final int f5592d;

        /* renamed from: e */
        private int f5593e;

        /* renamed from: f */
        private char f5594f;

        static {
            for (int i = 0; i < 1792; i++) {
                f5589a[i] = Character.getDirectionality(i);
            }
        }

        C1068b(CharSequence charSequence, boolean z) {
            this.f5590b = charSequence;
            this.f5591c = z;
            this.f5592d = charSequence.length();
        }

        /* renamed from: c */
        private static byte m22932c(char c) {
            return c < 1792 ? f5589a[c] : Character.getDirectionality(c);
        }

        /* renamed from: f */
        private byte m22929f() {
            char charAt;
            int i = this.f5593e;
            do {
                int i2 = this.f5593e;
                if (i2 <= 0) {
                    break;
                }
                CharSequence charSequence = this.f5590b;
                int i3 = i2 - 1;
                this.f5593e = i3;
                charAt = charSequence.charAt(i3);
                this.f5594f = charAt;
                if (charAt == '&') {
                    return (byte) 12;
                }
            } while (charAt != ';');
            this.f5593e = i;
            this.f5594f = ';';
            return C6879cb.f27186k;
        }

        /* renamed from: g */
        private byte m22928g() {
            char charAt;
            do {
                int i = this.f5593e;
                if (i >= this.f5592d) {
                    return (byte) 12;
                }
                CharSequence charSequence = this.f5590b;
                this.f5593e = i + 1;
                charAt = charSequence.charAt(i);
                this.f5594f = charAt;
            } while (charAt != ';');
            return (byte) 12;
        }

        /* renamed from: h */
        private byte m22927h() {
            char charAt;
            int i = this.f5593e;
            while (true) {
                int i2 = this.f5593e;
                if (i2 <= 0) {
                    break;
                }
                CharSequence charSequence = this.f5590b;
                int i3 = i2 - 1;
                this.f5593e = i3;
                char charAt2 = charSequence.charAt(i3);
                this.f5594f = charAt2;
                if (charAt2 == '<') {
                    return (byte) 12;
                }
                if (charAt2 == '>') {
                    break;
                } else if (charAt2 == '\"' || charAt2 == '\'') {
                    do {
                        int i4 = this.f5593e;
                        if (i4 > 0) {
                            CharSequence charSequence2 = this.f5590b;
                            int i5 = i4 - 1;
                            this.f5593e = i5;
                            charAt = charSequence2.charAt(i5);
                            this.f5594f = charAt;
                        }
                    } while (charAt != charAt2);
                }
            }
            this.f5593e = i;
            this.f5594f = '>';
            return C6879cb.f27186k;
        }

        /* renamed from: i */
        private byte m22926i() {
            char charAt;
            int i = this.f5593e;
            while (true) {
                int i2 = this.f5593e;
                if (i2 >= this.f5592d) {
                    this.f5593e = i;
                    this.f5594f = '<';
                    return C6879cb.f27186k;
                }
                CharSequence charSequence = this.f5590b;
                this.f5593e = i2 + 1;
                char charAt2 = charSequence.charAt(i2);
                this.f5594f = charAt2;
                if (charAt2 == '>') {
                    return (byte) 12;
                }
                if (charAt2 == '\"' || charAt2 == '\'') {
                    do {
                        int i3 = this.f5593e;
                        if (i3 < this.f5592d) {
                            CharSequence charSequence2 = this.f5590b;
                            this.f5593e = i3 + 1;
                            charAt = charSequence2.charAt(i3);
                            this.f5594f = charAt;
                        }
                    } while (charAt != charAt2);
                }
            }
        }

        /* renamed from: a */
        byte m22934a() {
            char charAt = this.f5590b.charAt(this.f5593e - 1);
            this.f5594f = charAt;
            if (Character.isLowSurrogate(charAt)) {
                int codePointBefore = Character.codePointBefore(this.f5590b, this.f5593e);
                this.f5593e -= Character.charCount(codePointBefore);
                return Character.getDirectionality(codePointBefore);
            }
            this.f5593e--;
            byte m22932c = m22932c(this.f5594f);
            if (!this.f5591c) {
                return m22932c;
            }
            char c = this.f5594f;
            return c == '>' ? m22927h() : c == ';' ? m22929f() : m22932c;
        }

        /* renamed from: b */
        byte m22933b() {
            char charAt = this.f5590b.charAt(this.f5593e);
            this.f5594f = charAt;
            if (Character.isHighSurrogate(charAt)) {
                int codePointAt = Character.codePointAt(this.f5590b, this.f5593e);
                this.f5593e += Character.charCount(codePointAt);
                return Character.getDirectionality(codePointAt);
            }
            this.f5593e++;
            byte m22932c = m22932c(this.f5594f);
            if (!this.f5591c) {
                return m22932c;
            }
            char c = this.f5594f;
            return c == '<' ? m22926i() : c == '&' ? m22928g() : m22932c;
        }

        /* renamed from: d */
        int m22931d() {
            this.f5593e = 0;
            int i = 0;
            int i2 = 0;
            int i3 = 0;
            while (this.f5593e < this.f5592d && i == 0) {
                byte m22933b = m22933b();
                if (m22933b != 0) {
                    if (m22933b == 1 || m22933b == 2) {
                        if (i3 == 0) {
                            return 1;
                        }
                    } else if (m22933b != 9) {
                        switch (m22933b) {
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
            while (this.f5593e > 0) {
                switch (m22934a()) {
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
        int m22930e() {
            this.f5593e = this.f5592d;
            int i = 0;
            int i2 = 0;
            while (this.f5593e > 0) {
                byte m22934a = m22934a();
                if (m22934a != 0) {
                    if (m22934a == 1 || m22934a == 2) {
                        if (i == 0) {
                            return 1;
                        }
                        if (i2 == 0) {
                            i2 = i;
                        }
                    } else if (m22934a != 9) {
                        switch (m22934a) {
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
        AbstractC1073d abstractC1073d = C1074e.f5612c;
        f5578a = abstractC1073d;
        f5581d = new C1066a(false, 2, abstractC1073d);
        f5582e = new C1066a(true, 2, abstractC1073d);
    }

    C1066a(boolean z, int i, AbstractC1073d abstractC1073d) {
        this.f5583f = z;
        this.f5584g = i;
        this.f5585h = abstractC1073d;
    }

    /* renamed from: a */
    private static int m22948a(CharSequence charSequence) {
        return new C1068b(charSequence, false).m22931d();
    }

    /* renamed from: b */
    private static int m22947b(CharSequence charSequence) {
        return new C1068b(charSequence, false).m22930e();
    }

    /* renamed from: c */
    public static C1066a m22946c() {
        return new C1067a().m22937a();
    }

    /* renamed from: e */
    static boolean m22944e(Locale locale) {
        return C1081f.m22904b(locale) == 1;
    }

    /* renamed from: f */
    private String m22943f(CharSequence charSequence, AbstractC1073d abstractC1073d) {
        boolean mo22908a = abstractC1073d.mo22908a(charSequence, 0, charSequence.length());
        return (this.f5583f || (!mo22908a && m22947b(charSequence) != 1)) ? this.f5583f ? (!mo22908a || m22947b(charSequence) == -1) ? f5580c : "" : "" : f5579b;
    }

    /* renamed from: g */
    private String m22942g(CharSequence charSequence, AbstractC1073d abstractC1073d) {
        boolean mo22908a = abstractC1073d.mo22908a(charSequence, 0, charSequence.length());
        return (this.f5583f || (!mo22908a && m22948a(charSequence) != 1)) ? this.f5583f ? (!mo22908a || m22948a(charSequence) == -1) ? f5580c : "" : "" : f5579b;
    }

    /* renamed from: d */
    public boolean m22945d() {
        return (this.f5584g & 2) != 0;
    }

    /* renamed from: h */
    public CharSequence m22941h(CharSequence charSequence) {
        return m22940i(charSequence, this.f5585h, true);
    }

    /* renamed from: i */
    public CharSequence m22940i(CharSequence charSequence, AbstractC1073d abstractC1073d, boolean z) {
        if (charSequence == null) {
            return null;
        }
        boolean mo22908a = abstractC1073d.mo22908a(charSequence, 0, charSequence.length());
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (m22945d() && z) {
            spannableStringBuilder.append((CharSequence) m22942g(charSequence, mo22908a ? C1074e.f5611b : C1074e.f5610a));
        }
        if (mo22908a != this.f5583f) {
            spannableStringBuilder.append(mo22908a ? (char) 8235 : (char) 8234);
            spannableStringBuilder.append(charSequence);
            spannableStringBuilder.append((char) 8236);
        } else {
            spannableStringBuilder.append(charSequence);
        }
        if (z) {
            spannableStringBuilder.append((CharSequence) m22943f(charSequence, mo22908a ? C1074e.f5611b : C1074e.f5610a));
        }
        return spannableStringBuilder;
    }

    /* renamed from: j */
    public String m22939j(String str) {
        return m22938k(str, this.f5585h, true);
    }

    /* renamed from: k */
    public String m22938k(String str, AbstractC1073d abstractC1073d, boolean z) {
        if (str == null) {
            return null;
        }
        return m22940i(str, abstractC1073d, z).toString();
    }
}
