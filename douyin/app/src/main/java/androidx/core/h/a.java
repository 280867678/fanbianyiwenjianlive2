package androidx.core.h;

import android.text.SpannableStringBuilder;
import java.util.Locale;
import kotlin.text.Typography;

/* compiled from: BidiFormatter.java */
/* loaded from: classes.dex */
public final class a {
    private static final char e = 8234;
    private static final char f = 8235;
    private static final char g = 8236;
    private static final String l = "";
    private static final int m = 2;
    private static final int n = 2;
    private static final int q = -1;
    private static final int r = 0;
    private static final int s = 1;

    /* renamed from: a  reason: collision with root package name */
    private final boolean f930a;

    /* renamed from: b  reason: collision with root package name */
    private final int f931b;

    /* renamed from: c  reason: collision with root package name */
    private final e f932c;

    /* renamed from: d  reason: collision with root package name */
    static final e f929d = f.f959c;
    private static final char h = 8206;
    private static final String j = Character.toString(h);
    private static final char i = 8207;
    private static final String k = Character.toString(i);
    static final a o = new a(false, 2, f929d);
    static final a p = new a(true, 2, f929d);

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: BidiFormatter.java */
    /* loaded from: classes.dex */
    public static class b {
        private static final int f = 1792;
        private static final byte[] g = new byte[f];

        /* renamed from: a  reason: collision with root package name */
        private final CharSequence f936a;

        /* renamed from: b  reason: collision with root package name */
        private final boolean f937b;

        /* renamed from: c  reason: collision with root package name */
        private final int f938c;

        /* renamed from: d  reason: collision with root package name */
        private int f939d;
        private char e;

        static {
            for (int i = 0; i < f; i++) {
                g[i] = Character.getDirectionality(i);
            }
        }

        b(CharSequence charSequence, boolean z) {
            this.f936a = charSequence;
            this.f937b = z;
            this.f938c = charSequence.length();
        }

        private static byte a(char c2) {
            return c2 < f ? g[c2] : Character.getDirectionality(c2);
        }

        private byte e() {
            char c2;
            int i = this.f939d;
            do {
                int i2 = this.f939d;
                if (i2 <= 0) {
                    break;
                }
                CharSequence charSequence = this.f936a;
                int i3 = i2 - 1;
                this.f939d = i3;
                this.e = charSequence.charAt(i3);
                c2 = this.e;
                if (c2 == '&') {
                    return (byte) 12;
                }
            } while (c2 != ';');
            this.f939d = i;
            this.e = ';';
            return (byte) 13;
        }

        private byte f() {
            char charAt;
            do {
                int i = this.f939d;
                if (i >= this.f938c) {
                    return (byte) 12;
                }
                CharSequence charSequence = this.f936a;
                this.f939d = i + 1;
                charAt = charSequence.charAt(i);
                this.e = charAt;
            } while (charAt != ';');
            return (byte) 12;
        }

        private byte g() {
            char charAt;
            int i = this.f939d;
            while (true) {
                int i2 = this.f939d;
                if (i2 <= 0) {
                    break;
                }
                CharSequence charSequence = this.f936a;
                int i3 = i2 - 1;
                this.f939d = i3;
                this.e = charSequence.charAt(i3);
                char c2 = this.e;
                if (c2 == '<') {
                    return (byte) 12;
                }
                if (c2 == '>') {
                    break;
                } else if (c2 == '\"' || c2 == '\'') {
                    char c3 = this.e;
                    do {
                        int i4 = this.f939d;
                        if (i4 > 0) {
                            CharSequence charSequence2 = this.f936a;
                            int i5 = i4 - 1;
                            this.f939d = i5;
                            charAt = charSequence2.charAt(i5);
                            this.e = charAt;
                        }
                    } while (charAt != c3);
                }
            }
            this.f939d = i;
            this.e = Typography.greater;
            return (byte) 13;
        }

        private byte h() {
            char charAt;
            int i = this.f939d;
            while (true) {
                int i2 = this.f939d;
                if (i2 < this.f938c) {
                    CharSequence charSequence = this.f936a;
                    this.f939d = i2 + 1;
                    this.e = charSequence.charAt(i2);
                    char c2 = this.e;
                    if (c2 == '>') {
                        return (byte) 12;
                    }
                    if (c2 == '\"' || c2 == '\'') {
                        char c3 = this.e;
                        do {
                            int i3 = this.f939d;
                            if (i3 < this.f938c) {
                                CharSequence charSequence2 = this.f936a;
                                this.f939d = i3 + 1;
                                charAt = charSequence2.charAt(i3);
                                this.e = charAt;
                            }
                        } while (charAt != c3);
                    }
                } else {
                    this.f939d = i;
                    this.e = Typography.less;
                    return (byte) 13;
                }
            }
        }

        byte b() {
            this.e = this.f936a.charAt(this.f939d);
            if (Character.isHighSurrogate(this.e)) {
                int codePointAt = Character.codePointAt(this.f936a, this.f939d);
                this.f939d += Character.charCount(codePointAt);
                return Character.getDirectionality(codePointAt);
            }
            this.f939d++;
            byte a2 = a(this.e);
            if (!this.f937b) {
                return a2;
            }
            char c2 = this.e;
            if (c2 == '<') {
                return h();
            }
            return c2 == '&' ? f() : a2;
        }

        int c() {
            this.f939d = 0;
            int i = 0;
            int i2 = 0;
            int i3 = 0;
            while (this.f939d < this.f938c && i == 0) {
                byte b2 = b();
                if (b2 != 0) {
                    if (b2 == 1 || b2 == 2) {
                        if (i3 == 0) {
                            return 1;
                        }
                    } else if (b2 != 9) {
                        switch (b2) {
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
            while (this.f939d > 0) {
                switch (a()) {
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

        int d() {
            this.f939d = this.f938c;
            int i = 0;
            int i2 = 0;
            while (this.f939d > 0) {
                byte a2 = a();
                if (a2 != 0) {
                    if (a2 == 1 || a2 == 2) {
                        if (i2 == 0) {
                            return 1;
                        }
                        if (i == 0) {
                            i = i2;
                        }
                    } else if (a2 != 9) {
                        switch (a2) {
                            case 14:
                            case 15:
                                if (i == i2) {
                                    return -1;
                                }
                                i2--;
                                break;
                            case 16:
                            case 17:
                                if (i == i2) {
                                    return 1;
                                }
                                i2--;
                                break;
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
                    } else {
                        continue;
                    }
                } else if (i2 == 0) {
                    return -1;
                } else {
                    if (i == 0) {
                        i = i2;
                    }
                }
            }
            return 0;
        }

        byte a() {
            this.e = this.f936a.charAt(this.f939d - 1);
            if (Character.isLowSurrogate(this.e)) {
                int codePointBefore = Character.codePointBefore(this.f936a, this.f939d);
                this.f939d -= Character.charCount(codePointBefore);
                return Character.getDirectionality(codePointBefore);
            }
            this.f939d--;
            byte a2 = a(this.e);
            if (!this.f937b) {
                return a2;
            }
            char c2 = this.e;
            if (c2 == '>') {
                return g();
            }
            return c2 == ';' ? e() : a2;
        }
    }

    a(boolean z, int i2, e eVar) {
        this.f930a = z;
        this.f931b = i2;
        this.f932c = eVar;
    }

    public static a a(boolean z) {
        return new C0022a(z).a();
    }

    public static a c() {
        return new C0022a().a();
    }

    private static int d(CharSequence charSequence) {
        return new b(charSequence, false).d();
    }

    public boolean b() {
        return this.f930a;
    }

    /* compiled from: BidiFormatter.java */
    /* renamed from: androidx.core.h.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0022a {

        /* renamed from: a  reason: collision with root package name */
        private boolean f933a;

        /* renamed from: b  reason: collision with root package name */
        private int f934b;

        /* renamed from: c  reason: collision with root package name */
        private e f935c;

        public C0022a() {
            c(a.b(Locale.getDefault()));
        }

        private static a b(boolean z) {
            return z ? a.p : a.o;
        }

        private void c(boolean z) {
            this.f933a = z;
            this.f935c = a.f929d;
            this.f934b = 2;
        }

        public C0022a a(boolean z) {
            if (z) {
                this.f934b |= 2;
            } else {
                this.f934b &= -3;
            }
            return this;
        }

        public C0022a(boolean z) {
            c(z);
        }

        public C0022a a(e eVar) {
            this.f935c = eVar;
            return this;
        }

        public a a() {
            if (this.f934b == 2 && this.f935c == a.f929d) {
                return b(this.f933a);
            }
            return new a(this.f933a, this.f934b, this.f935c);
        }

        public C0022a(Locale locale) {
            c(a.b(locale));
        }
    }

    public static a a(Locale locale) {
        return new C0022a(locale).a();
    }

    private String b(CharSequence charSequence, e eVar) {
        boolean a2 = eVar.a(charSequence, 0, charSequence.length());
        if (this.f930a || (!a2 && d(charSequence) != 1)) {
            return this.f930a ? (!a2 || d(charSequence) == -1) ? k : "" : "";
        }
        return j;
    }

    private String c(CharSequence charSequence, e eVar) {
        boolean a2 = eVar.a(charSequence, 0, charSequence.length());
        if (this.f930a || (!a2 && c(charSequence) != 1)) {
            return this.f930a ? (!a2 || c(charSequence) == -1) ? k : "" : "";
        }
        return j;
    }

    public boolean a() {
        return (this.f931b & 2) != 0;
    }

    public boolean a(String str) {
        return a((CharSequence) str);
    }

    public boolean a(CharSequence charSequence) {
        return this.f932c.a(charSequence, 0, charSequence.length());
    }

    public String a(String str, e eVar, boolean z) {
        if (str == null) {
            return null;
        }
        return a((CharSequence) str, eVar, z).toString();
    }

    private static int c(CharSequence charSequence) {
        return new b(charSequence, false).c();
    }

    public CharSequence a(CharSequence charSequence, e eVar, boolean z) {
        if (charSequence == null) {
            return null;
        }
        boolean a2 = eVar.a(charSequence, 0, charSequence.length());
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (a() && z) {
            spannableStringBuilder.append((CharSequence) c(charSequence, a2 ? f.f958b : f.f957a));
        }
        if (a2 != this.f930a) {
            spannableStringBuilder.append(a2 ? f : e);
            spannableStringBuilder.append(charSequence);
            spannableStringBuilder.append(g);
        } else {
            spannableStringBuilder.append(charSequence);
        }
        if (z) {
            spannableStringBuilder.append((CharSequence) b(charSequence, a2 ? f.f958b : f.f957a));
        }
        return spannableStringBuilder;
    }

    public String b(String str) {
        return a(str, this.f932c, true);
    }

    public CharSequence b(CharSequence charSequence) {
        return a(charSequence, this.f932c, true);
    }

    static boolean b(Locale locale) {
        return g.b(locale) == 1;
    }

    public String a(String str, e eVar) {
        return a(str, eVar, true);
    }

    public CharSequence a(CharSequence charSequence, e eVar) {
        return a(charSequence, eVar, true);
    }

    public String a(String str, boolean z) {
        return a(str, this.f932c, z);
    }

    public CharSequence a(CharSequence charSequence, boolean z) {
        return a(charSequence, this.f932c, z);
    }
}
