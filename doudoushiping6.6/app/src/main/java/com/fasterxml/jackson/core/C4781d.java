package com.fasterxml.jackson.core;

import com.fasterxml.jackson.core.p168io.C4819f;

/* renamed from: com.fasterxml.jackson.core.d */
/* loaded from: classes3.dex */
public class C4781d {

    /* renamed from: a */
    public static final char f14060a = '/';

    /* renamed from: b */
    protected static final C4781d f14061b = new C4781d();

    /* renamed from: c */
    protected final C4781d f14062c;

    /* renamed from: d */
    protected volatile C4781d f14063d;

    /* renamed from: e */
    protected final String f14064e;

    /* renamed from: f */
    protected final String f14065f;

    /* renamed from: g */
    protected final int f14066g;

    protected C4781d() {
        this.f14062c = null;
        this.f14065f = "";
        this.f14066g = -1;
        this.f14064e = "";
    }

    protected C4781d(String str, String str2, C4781d dVar) {
        this.f14064e = str;
        this.f14062c = dVar;
        this.f14065f = str2;
        this.f14066g = m54651f(str2);
    }

    protected C4781d(String str, String str2, int i, C4781d dVar) {
        this.f14064e = str;
        this.f14062c = dVar;
        this.f14065f = str2;
        this.f14066g = i;
    }

    /* renamed from: a */
    public static C4781d m54665a(String str) throws IllegalArgumentException {
        if (str == null || str.length() == 0) {
            return f14061b;
        }
        if (str.charAt(0) == '/') {
            return m54653e(str);
        }
        throw new IllegalArgumentException("Invalid input: JSON Pointer expression must start with '/': \"" + str + "\"");
    }

    /* renamed from: b */
    public static C4781d m54659b(String str) {
        return m54665a(str);
    }

    /* renamed from: a */
    public static C4781d m54666a(AbstractC4795e eVar, boolean z) {
        if (eVar == null) {
            return f14061b;
        }
        if (!eVar.m54235j() && (!z || !eVar.m54242c() || !eVar.m54236i())) {
            eVar = eVar.mo52526a();
        }
        C4781d dVar = null;
        while (eVar != null) {
            if (eVar.m54241d()) {
                String k = eVar.mo52522k();
                if (k == null) {
                    k = "";
                }
                dVar = new C4781d(m54667a(dVar, k), k, dVar);
            } else if (eVar.m54244b() || z) {
                int h = eVar.m54237h();
                String valueOf = String.valueOf(h);
                dVar = new C4781d(m54667a(dVar, valueOf), valueOf, h, dVar);
            }
            eVar = eVar.mo52526a();
        }
        return dVar == null ? f14061b : dVar;
    }

    /* renamed from: a */
    private static String m54667a(C4781d dVar, String str) {
        if (dVar == null) {
            StringBuilder sb = new StringBuilder(str.length() + 1);
            sb.append(f14060a);
            m54662a(sb, str);
            return sb.toString();
        }
        String str2 = dVar.f14064e;
        StringBuilder sb2 = new StringBuilder(str.length() + 1 + str2.length());
        sb2.append(f14060a);
        m54662a(sb2, str);
        sb2.append(str2);
        return sb2.toString();
    }

    /* renamed from: a */
    private static void m54662a(StringBuilder sb, String str) {
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char charAt = str.charAt(i);
            if (charAt == '/') {
                sb.append("~1");
            } else if (charAt == '~') {
                sb.append("~0");
            } else {
                sb.append(charAt);
            }
        }
    }

    /* renamed from: a */
    public boolean m54671a() {
        return this.f14062c == null;
    }

    /* renamed from: b */
    public String m54661b() {
        return this.f14065f;
    }

    /* renamed from: c */
    public int m54658c() {
        return this.f14066g;
    }

    /* renamed from: d */
    public boolean m54656d() {
        return this.f14065f != null;
    }

    /* renamed from: e */
    public boolean m54654e() {
        return this.f14066g >= 0;
    }

    /* renamed from: f */
    public C4781d m54652f() {
        if (this == f14061b) {
            return null;
        }
        C4781d dVar = this;
        while (true) {
            C4781d dVar2 = dVar.f14062c;
            if (dVar2 == f14061b) {
                return dVar;
            }
            dVar = dVar2;
        }
    }

    /* renamed from: a */
    public C4781d m54668a(C4781d dVar) {
        C4781d dVar2 = f14061b;
        if (this == dVar2) {
            return dVar;
        }
        if (dVar == dVar2) {
            return this;
        }
        String str = this.f14064e;
        if (str.endsWith("/")) {
            str = str.substring(0, str.length() - 1);
        }
        return m54665a(str + dVar.f14064e);
    }

    /* renamed from: c */
    public boolean m54657c(String str) {
        return this.f14062c != null && this.f14065f.equals(str);
    }

    /* renamed from: d */
    public C4781d m54655d(String str) {
        if (this.f14062c == null || !this.f14065f.equals(str)) {
            return null;
        }
        return this.f14062c;
    }

    /* renamed from: a */
    public boolean m54670a(int i) {
        return i == this.f14066g && i >= 0;
    }

    /* renamed from: b */
    public C4781d m54660b(int i) {
        if (i != this.f14066g || i < 0) {
            return null;
        }
        return this.f14062c;
    }

    /* renamed from: g */
    public C4781d m54650g() {
        return this.f14062c;
    }

    /* renamed from: h */
    public C4781d m54649h() {
        C4781d dVar = this.f14063d;
        if (dVar == null) {
            if (this != f14061b) {
                dVar = m54648i();
            }
            this.f14063d = dVar;
        }
        return dVar;
    }

    public String toString() {
        return this.f14064e;
    }

    public int hashCode() {
        return this.f14064e.hashCode();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof C4781d)) {
            return this.f14064e.equals(((C4781d) obj).f14064e);
        }
        return false;
    }

    /* renamed from: f */
    private static final int m54651f(String str) {
        int length = str.length();
        if (length == 0 || length > 10) {
            return -1;
        }
        char charAt = str.charAt(0);
        if (charAt <= '0') {
            return (length == 1 && charAt == '0') ? 0 : -1;
        }
        if (charAt > '9') {
            return -1;
        }
        for (int i = 1; i < length; i++) {
            char charAt2 = str.charAt(i);
            if (charAt2 > '9' || charAt2 < '0') {
                return -1;
            }
        }
        if (length != 10 || C4819f.m54074b(str) <= 2147483647L) {
            return C4819f.m54082a(str);
        }
        return -1;
    }

    /* renamed from: e */
    protected static C4781d m54653e(String str) {
        int length = str.length();
        int i = 1;
        while (i < length) {
            char charAt = str.charAt(i);
            if (charAt == '/') {
                return new C4781d(str, str.substring(1, i), m54653e(str.substring(i)));
            }
            i++;
            if (charAt == '~' && i < length) {
                return m54664a(str, i);
            }
        }
        return new C4781d(str, str.substring(1), f14061b);
    }

    /* renamed from: a */
    protected static C4781d m54664a(String str, int i) {
        int length = str.length();
        StringBuilder sb = new StringBuilder(Math.max(16, length));
        if (i > 2) {
            sb.append((CharSequence) str, 1, i - 1);
        }
        int i2 = i + 1;
        m54663a(sb, str.charAt(i));
        while (i2 < length) {
            char charAt = str.charAt(i2);
            if (charAt == '/') {
                return new C4781d(str, sb.toString(), m54653e(str.substring(i2)));
            }
            i2++;
            if (charAt != '~' || i2 >= length) {
                sb.append(charAt);
            } else {
                i2++;
                m54663a(sb, str.charAt(i2));
            }
        }
        return new C4781d(str, sb.toString(), f14061b);
    }

    /* renamed from: i */
    protected C4781d m54648i() {
        C4781d f = m54652f();
        if (f == this) {
            return f14061b;
        }
        int length = f.f14064e.length();
        C4781d dVar = this.f14062c;
        String str = this.f14064e;
        return new C4781d(str.substring(0, str.length() - length), this.f14065f, this.f14066g, dVar.m54669a(length, f));
    }

    /* renamed from: a */
    protected C4781d m54669a(int i, C4781d dVar) {
        if (this == dVar) {
            return f14061b;
        }
        C4781d dVar2 = this.f14062c;
        String str = this.f14064e;
        return new C4781d(str.substring(0, str.length() - i), this.f14065f, this.f14066g, dVar2.m54669a(i, dVar));
    }

    /* renamed from: a */
    private static void m54663a(StringBuilder sb, char c) {
        if (c == '0') {
            c = '~';
        } else if (c == '1') {
            c = f14060a;
        } else {
            sb.append('~');
        }
        sb.append(c);
    }
}
