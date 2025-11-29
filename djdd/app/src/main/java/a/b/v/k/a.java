package a.b.v.k;

import android.text.SpannableStringBuilder;
import java.util.Locale;

/* compiled from: BidiFormatter.java */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: e  reason: collision with root package name */
    private static final char f503e = 8234;

    /* renamed from: f  reason: collision with root package name */
    private static final char f504f = 8235;

    /* renamed from: g  reason: collision with root package name */
    private static final char f505g = 8236;
    private static final String l = "";
    private static final int m = 2;
    private static final int n = 2;
    private static final int q = -1;
    private static final int r = 0;
    private static final int s = 1;

    /* renamed from: a  reason: collision with root package name */
    private final boolean f510a;

    /* renamed from: b  reason: collision with root package name */
    private final int f511b;

    /* renamed from: c  reason: collision with root package name */
    private final e f512c;

    /* renamed from: d  reason: collision with root package name */
    static final e f502d = f.FIRSTSTRONG_LTR;

    /* renamed from: h  reason: collision with root package name */
    private static final char f506h = 8206;

    /* renamed from: j  reason: collision with root package name */
    private static final String f508j = Character.toString(f506h);

    /* renamed from: i  reason: collision with root package name */
    private static final char f507i = 8207;

    /* renamed from: k  reason: collision with root package name */
    private static final String f509k = Character.toString(f507i);
    static final a o = new a(false, 2, f502d);
    static final a p = new a(true, 2, f502d);

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: BidiFormatter.java */
    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: f  reason: collision with root package name */
        private static final int f516f = 1792;

        /* renamed from: g  reason: collision with root package name */
        private static final byte[] f517g = new byte[f516f];

        /* renamed from: a  reason: collision with root package name */
        private final CharSequence f518a;

        /* renamed from: b  reason: collision with root package name */
        private final boolean f519b;

        /* renamed from: c  reason: collision with root package name */
        private final int f520c;

        /* renamed from: d  reason: collision with root package name */
        private int f521d;

        /* renamed from: e  reason: collision with root package name */
        private char f522e;

        static {
            for (int i2 = 0; i2 < f516f; i2++) {
                f517g[i2] = Character.getDirectionality(i2);
            }
        }

        b(CharSequence charSequence, boolean z) {
            this.f518a = charSequence;
            this.f519b = z;
            this.f520c = charSequence.length();
        }

        private static byte a(char c2) {
            return c2 < f516f ? f517g[c2] : Character.getDirectionality(c2);
        }

        private byte e() {
            char c2;
            int i2 = this.f521d;
            do {
                int i3 = this.f521d;
                if (i3 <= 0) {
                    break;
                }
                CharSequence charSequence = this.f518a;
                int i4 = i3 - 1;
                this.f521d = i4;
                this.f522e = charSequence.charAt(i4);
                c2 = this.f522e;
                if (c2 == '&') {
                    return (byte) 12;
                }
            } while (c2 != ';');
            this.f521d = i2;
            this.f522e = ';';
            return (byte) 13;
        }

        private byte f() {
            char charAt;
            do {
                int i2 = this.f521d;
                if (i2 >= this.f520c) {
                    return (byte) 12;
                }
                CharSequence charSequence = this.f518a;
                this.f521d = i2 + 1;
                charAt = charSequence.charAt(i2);
                this.f522e = charAt;
            } while (charAt != ';');
            return (byte) 12;
        }

        private byte g() {
            char charAt;
            int i2 = this.f521d;
            while (true) {
                int i3 = this.f521d;
                if (i3 <= 0) {
                    break;
                }
                CharSequence charSequence = this.f518a;
                int i4 = i3 - 1;
                this.f521d = i4;
                this.f522e = charSequence.charAt(i4);
                char c2 = this.f522e;
                if (c2 == '<') {
                    return (byte) 12;
                }
                if (c2 == '>') {
                    break;
                } else if (c2 == '\"' || c2 == '\'') {
                    char c3 = this.f522e;
                    do {
                        int i5 = this.f521d;
                        if (i5 > 0) {
                            CharSequence charSequence2 = this.f518a;
                            int i6 = i5 - 1;
                            this.f521d = i6;
                            charAt = charSequence2.charAt(i6);
                            this.f522e = charAt;
                        }
                    } while (charAt != c3);
                }
            }
            this.f521d = i2;
            this.f522e = '>';
            return (byte) 13;
        }

        private byte h() {
            char charAt;
            int i2 = this.f521d;
            while (true) {
                int i3 = this.f521d;
                if (i3 < this.f520c) {
                    CharSequence charSequence = this.f518a;
                    this.f521d = i3 + 1;
                    this.f522e = charSequence.charAt(i3);
                    char c2 = this.f522e;
                    if (c2 == '>') {
                        return (byte) 12;
                    }
                    if (c2 == '\"' || c2 == '\'') {
                        char c3 = this.f522e;
                        do {
                            int i4 = this.f521d;
                            if (i4 < this.f520c) {
                                CharSequence charSequence2 = this.f518a;
                                this.f521d = i4 + 1;
                                charAt = charSequence2.charAt(i4);
                                this.f522e = charAt;
                            }
                        } while (charAt != c3);
                    }
                } else {
                    this.f521d = i2;
                    this.f522e = '<';
                    return (byte) 13;
                }
            }
        }

        byte b() {
            this.f522e = this.f518a.charAt(this.f521d);
            if (Character.isHighSurrogate(this.f522e)) {
                int codePointAt = Character.codePointAt(this.f518a, this.f521d);
                this.f521d += Character.charCount(codePointAt);
                return Character.getDirectionality(codePointAt);
            }
            this.f521d++;
            byte a2 = a(this.f522e);
            if (!this.f519b) {
                return a2;
            }
            char c2 = this.f522e;
            if (c2 == '<') {
                return h();
            }
            return c2 == '&' ? f() : a2;
        }

        int c() {
            this.f521d = 0;
            int i2 = 0;
            int i3 = 0;
            int i4 = 0;
            while (this.f521d < this.f520c && i2 == 0) {
                byte b2 = b();
                if (b2 != 0) {
                    if (b2 == 1 || b2 == 2) {
                        if (i4 == 0) {
                            return 1;
                        }
                    } else if (b2 != 9) {
                        switch (b2) {
                            case 14:
                            case 15:
                                i4++;
                                i3 = -1;
                                break;
                            case 16:
                            case 17:
                                i4++;
                                i3 = 1;
                                break;
                            case 18:
                                i4--;
                                i3 = 0;
                                break;
                        }
                    }
                } else if (i4 == 0) {
                    return -1;
                }
                i2 = i4;
            }
            if (i2 == 0) {
                return 0;
            }
            if (i3 != 0) {
                return i3;
            }
            while (this.f521d > 0) {
                switch (a()) {
                    case 14:
                    case 15:
                        if (i2 == i4) {
                            return -1;
                        }
                        break;
                    case 16:
                    case 17:
                        if (i2 == i4) {
                            return 1;
                        }
                        break;
                    case 18:
                        i4++;
                        continue;
                }
                i4--;
            }
            return 0;
        }

        int d() {
            this.f521d = this.f520c;
            int i2 = 0;
            int i3 = 0;
            while (this.f521d > 0) {
                byte a2 = a();
                if (a2 != 0) {
                    if (a2 == 1 || a2 == 2) {
                        if (i3 == 0) {
                            return 1;
                        }
                        if (i2 == 0) {
                            i2 = i3;
                        }
                    } else if (a2 != 9) {
                        switch (a2) {
                            case 14:
                            case 15:
                                if (i2 == i3) {
                                    return -1;
                                }
                                i3--;
                                break;
                            case 16:
                            case 17:
                                if (i2 == i3) {
                                    return 1;
                                }
                                i3--;
                                break;
                            case 18:
                                i3++;
                                break;
                            default:
                                if (i2 != 0) {
                                    break;
                                } else {
                                    i2 = i3;
                                    break;
                                }
                        }
                    } else {
                        continue;
                    }
                } else if (i3 == 0) {
                    return -1;
                } else {
                    if (i2 == 0) {
                        i2 = i3;
                    }
                }
            }
            return 0;
        }

        byte a() {
            this.f522e = this.f518a.charAt(this.f521d - 1);
            if (Character.isLowSurrogate(this.f522e)) {
                int codePointBefore = Character.codePointBefore(this.f518a, this.f521d);
                this.f521d -= Character.charCount(codePointBefore);
                return Character.getDirectionality(codePointBefore);
            }
            this.f521d--;
            byte a2 = a(this.f522e);
            if (!this.f519b) {
                return a2;
            }
            char c2 = this.f522e;
            if (c2 == '>') {
                return g();
            }
            return c2 == ';' ? e() : a2;
        }
    }

    a(boolean z, int i2, e eVar) {
        this.f510a = z;
        this.f511b = i2;
        this.f512c = eVar;
    }

    public static a a(boolean z) {
        return new C0029a(z).a();
    }

    public static a c() {
        return new C0029a().a();
    }

    private static int d(CharSequence charSequence) {
        return new b(charSequence, false).d();
    }

    public boolean b() {
        return this.f510a;
    }

    /* compiled from: BidiFormatter.java */
    /* renamed from: a.b.v.k.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0029a {

        /* renamed from: a  reason: collision with root package name */
        private boolean f513a;

        /* renamed from: b  reason: collision with root package name */
        private int f514b;

        /* renamed from: c  reason: collision with root package name */
        private e f515c;

        public C0029a() {
            c(a.b(Locale.getDefault()));
        }

        private static a b(boolean z) {
            return z ? a.p : a.o;
        }

        private void c(boolean z) {
            this.f513a = z;
            this.f515c = a.f502d;
            this.f514b = 2;
        }

        public C0029a a(boolean z) {
            if (z) {
                this.f514b |= 2;
            } else {
                this.f514b &= -3;
            }
            return this;
        }

        public C0029a(boolean z) {
            c(z);
        }

        public C0029a a(e eVar) {
            this.f515c = eVar;
            return this;
        }

        public a a() {
            if (this.f514b == 2 && this.f515c == a.f502d) {
                return b(this.f513a);
            }
            return new a(this.f513a, this.f514b, this.f515c);
        }

        public C0029a(Locale locale) {
            c(a.b(locale));
        }
    }

    public static a a(Locale locale) {
        return new C0029a(locale).a();
    }

    private String b(CharSequence charSequence, e eVar) {
        boolean a2 = eVar.a(charSequence, 0, charSequence.length());
        if (this.f510a || (!a2 && d(charSequence) != 1)) {
            return this.f510a ? (!a2 || d(charSequence) == -1) ? f509k : "" : "";
        }
        return f508j;
    }

    private String c(CharSequence charSequence, e eVar) {
        boolean a2 = eVar.a(charSequence, 0, charSequence.length());
        if (this.f510a || (!a2 && c(charSequence) != 1)) {
            return this.f510a ? (!a2 || c(charSequence) == -1) ? f509k : "" : "";
        }
        return f508j;
    }

    public boolean a() {
        return (this.f511b & 2) != 0;
    }

    public boolean a(String str) {
        return a((CharSequence) str);
    }

    public boolean a(CharSequence charSequence) {
        return this.f512c.a(charSequence, 0, charSequence.length());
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
            spannableStringBuilder.append((CharSequence) c(charSequence, a2 ? f.RTL : f.LTR));
        }
        if (a2 != this.f510a) {
            spannableStringBuilder.append(a2 ? f504f : f503e);
            spannableStringBuilder.append(charSequence);
            spannableStringBuilder.append(f505g);
        } else {
            spannableStringBuilder.append(charSequence);
        }
        if (z) {
            spannableStringBuilder.append((CharSequence) b(charSequence, a2 ? f.RTL : f.LTR));
        }
        return spannableStringBuilder;
    }

    public String b(String str) {
        return a(str, this.f512c, true);
    }

    public CharSequence b(CharSequence charSequence) {
        return a(charSequence, this.f512c, true);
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
        return a(str, this.f512c, z);
    }

    public CharSequence a(CharSequence charSequence, boolean z) {
        return a(charSequence, this.f512c, z);
    }
}
