package e;

import d.j.b.c;
import d.j.b.d;
import d.m.e;
import java.net.URI;
import java.net.URISyntaxException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public final class x {

    /* renamed from: a  reason: collision with root package name */
    public final boolean f3406a;

    /* renamed from: b  reason: collision with root package name */
    public final String f3407b;

    /* renamed from: c  reason: collision with root package name */
    public final String f3408c;

    /* renamed from: d  reason: collision with root package name */
    public final String f3409d;

    /* renamed from: e  reason: collision with root package name */
    public final String f3410e;

    /* renamed from: f  reason: collision with root package name */
    public final int f3411f;

    /* renamed from: g  reason: collision with root package name */
    public final List<String> f3412g;
    public final String h;
    public final String i;
    public static final b k = new b(null);
    public static final char[] j = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* loaded from: classes.dex */
    public static final class a {
        public static final C0070a i = new C0070a(null);

        /* renamed from: a  reason: collision with root package name */
        public String f3413a;

        /* renamed from: d  reason: collision with root package name */
        public String f3416d;

        /* renamed from: f  reason: collision with root package name */
        public final List<String> f3418f;

        /* renamed from: g  reason: collision with root package name */
        public List<String> f3419g;
        public String h;

        /* renamed from: b  reason: collision with root package name */
        public String f3414b = "";

        /* renamed from: c  reason: collision with root package name */
        public String f3415c = "";

        /* renamed from: e  reason: collision with root package name */
        public int f3417e = -1;

        /* renamed from: e.x$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public static final class C0070a {
            public C0070a(c cVar) {
            }
        }

        public a() {
            ArrayList arrayList = new ArrayList();
            this.f3418f = arrayList;
            arrayList.add("");
        }

        public final x a() {
            ArrayList arrayList;
            ArrayList arrayList2;
            String str;
            b bVar = x.k;
            String str2 = this.f3413a;
            if (str2 != null) {
                String d2 = b.d(bVar, this.f3414b, 0, 0, false, 7);
                String d3 = b.d(bVar, this.f3415c, 0, 0, false, 7);
                String str3 = this.f3416d;
                if (str3 != null) {
                    int b2 = b();
                    List<String> list = this.f3418f;
                    ArrayList arrayList3 = new ArrayList(b.b.a.a.a.l(list, 10));
                    for (String str4 : list) {
                        arrayList3.add(b.d(bVar, str4, 0, 0, false, 7));
                    }
                    List<String> list2 = this.f3419g;
                    if (list2 != null) {
                        ArrayList arrayList4 = new ArrayList(b.b.a.a.a.l(list2, 10));
                        for (String str5 : list2) {
                            if (str5 != null) {
                                arrayList2 = arrayList4;
                                str = b.d(bVar, str5, 0, 0, true, 3);
                            } else {
                                arrayList2 = arrayList4;
                                str = null;
                            }
                            arrayList2.add(str);
                            arrayList4 = arrayList2;
                        }
                        arrayList = arrayList4;
                    } else {
                        arrayList = null;
                    }
                    String str6 = this.h;
                    return new x(str2, d2, d3, str3, b2, arrayList3, arrayList, str6 != null ? b.d(bVar, str6, 0, 0, false, 7) : null, toString());
                }
                throw new IllegalStateException("host == null");
            }
            throw new IllegalStateException("scheme == null");
        }

        public final int b() {
            int i2 = this.f3417e;
            if (i2 != -1) {
                return i2;
            }
            String str = this.f3413a;
            d.b(str);
            d.d(str, "scheme");
            int hashCode = str.hashCode();
            if (hashCode != 3213448) {
                if (hashCode == 99617003 && str.equals("https")) {
                    return 443;
                }
            } else if (str.equals("http")) {
                return 80;
            }
            return -1;
        }

        public final a c(String str) {
            List<String> list;
            if (str != null) {
                b bVar = x.k;
                list = bVar.e(b.a(bVar, str, 0, 0, " \"'<>#", true, false, true, false, null, 211));
            } else {
                list = null;
            }
            this.f3419g = list;
            return this;
        }

        /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
            jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:109:0x026a
            	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:90)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:52)
            	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:44)
            */
        public final e.x.a d(e.x r27, java.lang.String r28) {
            /*
                Method dump skipped, instructions count: 1173
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: e.x.a.d(e.x, java.lang.String):e.x$a");
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x0030, code lost:
            if ((r9.f3415c.length() > 0) != false) goto L_0x0032;
         */
        /* JADX WARN: Code restructure failed: missing block: B:45:0x00b0, code lost:
            if (r1 != r5) goto L_0x00b2;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public java.lang.String toString() {
            /*
                Method dump skipped, instructions count: 329
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: e.x.a.toString():java.lang.String");
        }
    }

    /* loaded from: classes.dex */
    public static final class b {
        public b(c cVar) {
        }

        public static String a(b bVar, String str, int i, int i2, String str2, boolean z, boolean z2, boolean z3, boolean z4, Charset charset, int i3) {
            String str3;
            if ((i3 & 1) != 0) {
                i = 0;
            }
            if ((i3 & 2) != 0) {
                i2 = str.length();
            }
            if ((i3 & 8) != 0) {
                z = false;
            }
            if ((i3 & 16) != 0) {
                z2 = false;
            }
            if ((i3 & 32) != 0) {
                z3 = false;
            }
            if ((i3 & 64) != 0) {
                z4 = false;
            }
            int i4 = 128;
            d.d(str, "$this$canonicalize");
            d.d(str2, "encodeSet");
            int i5 = i;
            while (i5 < i2) {
                int codePointAt = str.codePointAt(i5);
                int i6 = 127;
                int i7 = 2;
                if (codePointAt < 32 || codePointAt == 127 || ((codePointAt >= i4 && !z4) || e.a(str2, (char) codePointAt, false, 2) || ((codePointAt == 37 && (!z || (z2 && !bVar.c(str, i5, i2)))) || (codePointAt == 43 && z3)))) {
                    f.e eVar = new f.e();
                    eVar.S(str, i, i5);
                    f.e eVar2 = null;
                    while (i5 < i2) {
                        int codePointAt2 = str.codePointAt(i5);
                        if (!z || !(codePointAt2 == 9 || codePointAt2 == 10 || codePointAt2 == 12 || codePointAt2 == 13)) {
                            if (!(codePointAt2 == 32 && str2 == " !\"#$&'()+,/:;<=>?@[\\]^`{|}~")) {
                                if (codePointAt2 != 43 || !z3) {
                                    if (codePointAt2 < 32 || codePointAt2 == i6 || ((codePointAt2 >= 128 && !z4) || e.a(str2, (char) codePointAt2, false, i7) || (codePointAt2 == 37 && (!z || (z2 && !bVar.c(str, i5, i2)))))) {
                                        if (eVar2 == null) {
                                            eVar2 = new f.e();
                                        }
                                        eVar2.T(codePointAt2);
                                        while (!eVar2.r()) {
                                            int w = eVar2.w() & 255;
                                            eVar.N(37);
                                            char[] cArr = x.j;
                                            eVar.N(cArr[(w >> 4) & 15]);
                                            eVar.N(cArr[w & 15]);
                                        }
                                    } else {
                                        eVar.T(codePointAt2);
                                    }
                                } else if (!z) {
                                    str3 = "%2B";
                                    eVar.R(str3);
                                }
                            }
                            str3 = "+";
                            eVar.R(str3);
                        }
                        i5 += Character.charCount(codePointAt2);
                        i7 = 2;
                        i6 = 127;
                    }
                    return eVar.F();
                }
                i5 += Character.charCount(codePointAt);
                i4 = 128;
            }
            String substring = str.substring(i, i2);
            d.c(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            return substring;
        }

        public static String d(b bVar, String str, int i, int i2, boolean z, int i3) {
            int i4;
            if ((i3 & 1) != 0) {
                i = 0;
            }
            if ((i3 & 2) != 0) {
                i2 = str.length();
            }
            if ((i3 & 4) != 0) {
                z = false;
            }
            d.d(str, "$this$percentDecode");
            int i5 = i;
            while (i5 < i2) {
                char charAt = str.charAt(i5);
                if (charAt == '%' || (charAt == '+' && z)) {
                    f.e eVar = new f.e();
                    eVar.S(str, i, i5);
                    while (i5 < i2) {
                        int codePointAt = str.codePointAt(i5);
                        if (codePointAt != 37 || (i4 = i5 + 2) >= i2) {
                            if (codePointAt == 43 && z) {
                                eVar.N(32);
                                i5++;
                            }
                            eVar.T(codePointAt);
                            i5 += Character.charCount(codePointAt);
                        } else {
                            int p = e.j0.c.p(str.charAt(i5 + 1));
                            int p2 = e.j0.c.p(str.charAt(i4));
                            if (!(p == -1 || p2 == -1)) {
                                eVar.N((p << 4) + p2);
                                i5 = Character.charCount(codePointAt) + i4;
                            }
                            eVar.T(codePointAt);
                            i5 += Character.charCount(codePointAt);
                        }
                    }
                    return eVar.F();
                }
                i5++;
            }
            String substring = str.substring(i, i2);
            d.c(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            return substring;
        }

        public final int b(String str) {
            d.d(str, "scheme");
            int hashCode = str.hashCode();
            if (hashCode != 3213448) {
                if (hashCode == 99617003 && str.equals("https")) {
                    return 443;
                }
            } else if (str.equals("http")) {
                return 80;
            }
            return -1;
        }

        public final boolean c(String str, int i, int i2) {
            int i3 = i + 2;
            return i3 < i2 && str.charAt(i) == '%' && e.j0.c.p(str.charAt(i + 1)) != -1 && e.j0.c.p(str.charAt(i3)) != -1;
        }

        public final List<String> e(String str) {
            String str2;
            d.d(str, "$this$toQueryNamesAndValues");
            ArrayList arrayList = new ArrayList();
            int i = 0;
            while (i <= str.length()) {
                int i2 = e.i(str, '&', i, false, 4);
                if (i2 == -1) {
                    i2 = str.length();
                }
                int i3 = e.i(str, '=', i, false, 4);
                if (i3 == -1 || i3 > i2) {
                    String substring = str.substring(i, i2);
                    d.c(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                    arrayList.add(substring);
                    str2 = null;
                } else {
                    String substring2 = str.substring(i, i3);
                    d.c(substring2, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                    arrayList.add(substring2);
                    str2 = str.substring(i3 + 1, i2);
                    d.c(str2, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                }
                arrayList.add(str2);
                i = i2 + 1;
            }
            return arrayList;
        }
    }

    public x(String str, String str2, String str3, String str4, int i, List<String> list, List<String> list2, String str5, String str6) {
        d.d(str, "scheme");
        d.d(str2, "username");
        d.d(str3, "password");
        d.d(str4, "host");
        d.d(list, "pathSegments");
        d.d(str6, "url");
        this.f3407b = str;
        this.f3408c = str2;
        this.f3409d = str3;
        this.f3410e = str4;
        this.f3411f = i;
        this.f3412g = list2;
        this.h = str5;
        this.i = str6;
        this.f3406a = d.a(str, "https");
    }

    public final String a() {
        if (this.f3409d.length() == 0) {
            return "";
        }
        int i = e.i(this.i, ':', this.f3407b.length() + 3, false, 4) + 1;
        int i2 = e.i(this.i, '@', 0, false, 6);
        String str = this.i;
        if (str != null) {
            String substring = str.substring(i, i2);
            d.c(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            return substring;
        }
        throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
    }

    public final String b() {
        int i = e.i(this.i, '/', this.f3407b.length() + 3, false, 4);
        String str = this.i;
        int f2 = e.j0.c.f(str, "?#", i, str.length());
        String str2 = this.i;
        if (str2 != null) {
            String substring = str2.substring(i, f2);
            d.c(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            return substring;
        }
        throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
    }

    public final List<String> c() {
        int i = e.i(this.i, '/', this.f3407b.length() + 3, false, 4);
        String str = this.i;
        int f2 = e.j0.c.f(str, "?#", i, str.length());
        ArrayList arrayList = new ArrayList();
        while (i < f2) {
            int i2 = i + 1;
            int e2 = e.j0.c.e(this.i, '/', i2, f2);
            String str2 = this.i;
            if (str2 != null) {
                String substring = str2.substring(i2, e2);
                d.c(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                arrayList.add(substring);
                i = e2;
            } else {
                throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
            }
        }
        return arrayList;
    }

    public final String d() {
        if (this.f3412g == null) {
            return null;
        }
        int i = e.i(this.i, '?', 0, false, 6) + 1;
        String str = this.i;
        int e2 = e.j0.c.e(str, '#', i, str.length());
        String str2 = this.i;
        if (str2 != null) {
            String substring = str2.substring(i, e2);
            d.c(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            return substring;
        }
        throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
    }

    public final String e() {
        if (this.f3408c.length() == 0) {
            return "";
        }
        int length = this.f3407b.length() + 3;
        String str = this.i;
        int f2 = e.j0.c.f(str, ":@", length, str.length());
        String str2 = this.i;
        if (str2 != null) {
            String substring = str2.substring(length, f2);
            d.c(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            return substring;
        }
        throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
    }

    public boolean equals(Object obj) {
        return (obj instanceof x) && d.a(((x) obj).i, this.i);
    }

    public final String f() {
        a aVar;
        d.d("/...", "link");
        try {
            aVar = new a();
            aVar.d(this, "/...");
        } catch (IllegalArgumentException unused) {
            aVar = null;
        }
        d.b(aVar);
        d.d("", "username");
        b bVar = k;
        aVar.f3414b = b.a(bVar, "", 0, 0, " \"':;<=>@[]^`{}|/\\?#", false, false, false, false, null, 251);
        d.d("", "password");
        aVar.f3415c = b.a(bVar, "", 0, 0, " \"':;<=>@[]^`{}|/\\?#", false, false, false, false, null, 251);
        return aVar.a().i;
    }

    public final URI g() {
        int i;
        String str;
        String str2;
        String str3;
        int i2;
        a aVar = new a();
        aVar.f3413a = this.f3407b;
        String e2 = e();
        d.d(e2, "<set-?>");
        aVar.f3414b = e2;
        String a2 = a();
        d.d(a2, "<set-?>");
        aVar.f3415c = a2;
        aVar.f3416d = this.f3410e;
        int i3 = this.f3411f;
        String str4 = this.f3407b;
        d.d(str4, "scheme");
        int hashCode = str4.hashCode();
        int i4 = -1;
        if (hashCode != 3213448) {
            if (hashCode == 99617003 && str4.equals("https")) {
                i = 443;
            }
            i = -1;
        } else {
            if (str4.equals("http")) {
                i = 80;
            }
            i = -1;
        }
        if (i3 != i) {
            i4 = this.f3411f;
        }
        aVar.f3417e = i4;
        aVar.f3418f.clear();
        aVar.f3418f.addAll(c());
        aVar.c(d());
        if (this.h == null) {
            str = null;
        } else {
            int i5 = e.i(this.i, '#', 0, false, 6) + 1;
            String str5 = this.i;
            if (str5 != null) {
                str = str5.substring(i5);
                d.c(str, "(this as java.lang.String).substring(startIndex)");
            } else {
                throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
            }
        }
        aVar.h = str;
        b bVar = k;
        String str6 = aVar.f3416d;
        String str7 = "nativePattern.matcher(in…).replaceAll(replacement)";
        String str8 = "replacement";
        String str9 = "input";
        String str10 = "";
        String str11 = "nativePattern";
        String str12 = "Pattern.compile(pattern)";
        String str13 = "pattern";
        if (str6 != null) {
            d.d("[\"<>^`{|}]", str13);
            Pattern compile = Pattern.compile("[\"<>^`{|}]");
            d.c(compile, str12);
            d.d(compile, str11);
            d.d(str6, str9);
            d.d(str10, str8);
            str2 = compile.matcher(str6).replaceAll(str10);
            d.c(str2, str7);
        } else {
            str2 = null;
        }
        aVar.f3416d = str2;
        int size = aVar.f3418f.size();
        int i6 = 0;
        while (i6 < size) {
            List<String> list = aVar.f3418f;
            list.set(i6, b.a(bVar, list.get(i6), 0, 0, "[]", true, true, false, false, null, 227));
            i6++;
            str7 = str7;
            size = size;
            str13 = str13;
            str12 = str12;
            str11 = str11;
            str10 = str10;
            str9 = str9;
            str8 = str8;
        }
        List<String> list2 = aVar.f3419g;
        if (list2 != null) {
            int size2 = list2.size();
            int i7 = 0;
            while (i7 < size2) {
                String str14 = list2.get(i7);
                if (str14 != null) {
                    size2 = size2;
                    i2 = i7;
                    str3 = b.a(bVar, str14, 0, 0, "\\^`{|}", true, true, true, false, null, 195);
                } else {
                    size2 = size2;
                    i2 = i7;
                    str3 = null;
                }
                list2.set(i2, str3);
                i7 = i2 + 1;
            }
        }
        String str15 = aVar.h;
        aVar.h = str15 != null ? b.a(bVar, str15, 0, 0, " \"#<>\\^`{|}", true, true, false, true, null, 163) : null;
        String aVar2 = aVar.toString();
        try {
            return new URI(aVar2);
        } catch (URISyntaxException e3) {
            try {
                d.d("[\\u0000-\\u001F\\u007F-\\u009F\\p{javaWhitespace}]", str13);
                Pattern compile2 = Pattern.compile("[\\u0000-\\u001F\\u007F-\\u009F\\p{javaWhitespace}]");
                d.c(compile2, str12);
                d.d(compile2, str11);
                d.d(aVar2, str9);
                d.d(str10, str8);
                String replaceAll = compile2.matcher(aVar2).replaceAll(str10);
                d.c(replaceAll, str7);
                URI create = URI.create(replaceAll);
                d.c(create, "try {\n        val stripp…e) // Unexpected!\n      }");
                return create;
            } catch (Exception unused) {
                throw new RuntimeException(e3);
            }
        }
    }

    public int hashCode() {
        return this.i.hashCode();
    }

    public String toString() {
        return this.i;
    }
}
