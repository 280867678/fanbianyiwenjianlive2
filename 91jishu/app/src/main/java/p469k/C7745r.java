package p469k;

import java.util.regex.Pattern;
import javax.annotation.Nullable;
import p446h.AbstractC7313d0;
import p446h.C7308c0;
import p446h.C7542t;
import p446h.C7550v;
import p446h.C7553w;
import p446h.C7560y;
import p446h.C7562z;
import p460i.AbstractC7587g;
import p460i.C7584f;

/* renamed from: k.r */
/* loaded from: classes2.dex */
public final class C7745r {

    /* renamed from: a */
    private static final char[] f30544a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* renamed from: b */
    private static final Pattern f30545b = Pattern.compile("(.*/)?(\\.|%2e|%2E){1,2}(/.*)?");

    /* renamed from: c */
    private final String f30546c;

    /* renamed from: d */
    private final C7553w f30547d;
    @Nullable

    /* renamed from: e */
    private String f30548e;
    @Nullable

    /* renamed from: f */
    private C7553w.C7554a f30549f;

    /* renamed from: g */
    private final C7308c0.C7309a f30550g = new C7308c0.C7309a();

    /* renamed from: h */
    private final C7550v.C7551a f30551h;
    @Nullable

    /* renamed from: i */
    private C7560y f30552i;

    /* renamed from: j */
    private final boolean f30553j;
    @Nullable

    /* renamed from: k */
    private C7562z.C7563a f30554k;
    @Nullable

    /* renamed from: l */
    private C7542t.C7543a f30555l;
    @Nullable

    /* renamed from: m */
    private AbstractC7313d0 f30556m;

    /* renamed from: k.r$a */
    /* loaded from: classes2.dex */
    public static class C7746a extends AbstractC7313d0 {

        /* renamed from: b */
        private final AbstractC7313d0 f30557b;

        /* renamed from: c */
        private final C7560y f30558c;

        C7746a(AbstractC7313d0 abstractC7313d0, C7560y c7560y) {
            this.f30557b = abstractC7313d0;
            this.f30558c = c7560y;
        }

        @Override // p446h.AbstractC7313d0
        /* renamed from: a */
        public long mo285a() {
            return this.f30557b.mo285a();
        }

        @Override // p446h.AbstractC7313d0
        /* renamed from: b */
        public C7560y mo284b() {
            return this.f30558c;
        }

        @Override // p446h.AbstractC7313d0
        /* renamed from: h */
        public void mo283h(AbstractC7587g abstractC7587g) {
            this.f30557b.mo283h(abstractC7587g);
        }
    }

    public C7745r(String str, C7553w c7553w, @Nullable String str2, @Nullable C7550v c7550v, @Nullable C7560y c7560y, boolean z, boolean z2, boolean z3) {
        this.f30546c = str;
        this.f30547d = c7553w;
        this.f30548e = str2;
        this.f30552i = c7560y;
        this.f30553j = z;
        this.f30551h = c7550v != null ? c7550v.m799d() : new C7550v.C7551a();
        if (z2) {
            this.f30555l = new C7542t.C7543a();
        } else if (!z3) {
        } else {
            C7562z.C7563a c7563a = new C7562z.C7563a();
            this.f30554k = c7563a;
            c7563a.m696d(C7562z.f30211f);
        }
    }

    /* renamed from: i */
    private static String m290i(String str, boolean z) {
        int length = str.length();
        int i = 0;
        while (i < length) {
            int codePointAt = str.codePointAt(i);
            if (codePointAt < 32 || codePointAt >= 127 || " \"<>^`{}|\\?#".indexOf(codePointAt) != -1 || (!z && (codePointAt == 47 || codePointAt == 37))) {
                C7584f c7584f = new C7584f();
                c7584f.m609m0(str, 0, i);
                m289j(c7584f, str, i, length, z);
                return c7584f.m629P();
            }
            i += Character.charCount(codePointAt);
        }
        return str;
    }

    /* renamed from: j */
    private static void m289j(C7584f c7584f, String str, int i, int i2, boolean z) {
        C7584f c7584f2 = null;
        while (i < i2) {
            int codePointAt = str.codePointAt(i);
            if (!z || (codePointAt != 9 && codePointAt != 10 && codePointAt != 12 && codePointAt != 13)) {
                if (codePointAt < 32 || codePointAt >= 127 || " \"<>^`{}|\\?#".indexOf(codePointAt) != -1 || (!z && (codePointAt == 47 || codePointAt == 37))) {
                    if (c7584f2 == null) {
                        c7584f2 = new C7584f();
                    }
                    c7584f2.m608n0(codePointAt);
                    while (!c7584f2.mo520h()) {
                        int readByte = c7584f2.readByte() & 255;
                        c7584f.writeByte(37);
                        char[] cArr = f30544a;
                        c7584f.writeByte(cArr[(readByte >> 4) & 15]);
                        c7584f.writeByte(cArr[readByte & 15]);
                    }
                } else {
                    c7584f.m608n0(codePointAt);
                }
            }
            i += Character.charCount(codePointAt);
        }
    }

    /* renamed from: a */
    public void m298a(String str, String str2, boolean z) {
        if (z) {
            this.f30555l.m815b(str, str2);
        } else {
            this.f30555l.m816a(str, str2);
        }
    }

    /* renamed from: b */
    public void m297b(String str, String str2) {
        if (!"Content-Type".equalsIgnoreCase(str)) {
            this.f30551h.m795a(str, str2);
            return;
        }
        try {
            this.f30552i = C7560y.m707e(str2);
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Malformed content type: " + str2, e);
        }
    }

    /* renamed from: c */
    public void m296c(C7550v c7550v) {
        this.f30551h.m794b(c7550v);
    }

    /* renamed from: d */
    public void m295d(C7550v c7550v, AbstractC7313d0 abstractC7313d0) {
        this.f30554k.m699a(c7550v, abstractC7313d0);
    }

    /* renamed from: e */
    public void m294e(C7562z.C7565c c7565c) {
        this.f30554k.m698b(c7565c);
    }

    /* renamed from: f */
    public void m293f(String str, String str2, boolean z) {
        if (this.f30548e != null) {
            String m290i = m290i(str2, z);
            String str3 = this.f30548e;
            String replace = str3.replace("{" + str + "}", m290i);
            if (!f30545b.matcher(replace).matches()) {
                this.f30548e = replace;
                return;
            }
            throw new IllegalArgumentException("@Path parameters shouldn't perform path traversal ('.' or '..'): " + str2);
        }
        throw new AssertionError();
    }

    /* renamed from: g */
    public void m292g(String str, @Nullable String str2, boolean z) {
        String str3 = this.f30548e;
        if (str3 != null) {
            C7553w.C7554a m767l = this.f30547d.m767l(str3);
            this.f30549f = m767l;
            if (m767l == null) {
                throw new IllegalArgumentException("Malformed URL. Base: " + this.f30547d + ", Relative: " + this.f30548e);
            }
            this.f30548e = null;
        }
        if (z) {
            this.f30549f.m758a(str, str2);
        } else {
            this.f30549f.m757b(str, str2);
        }
    }

    /* renamed from: h */
    public <T> void m291h(Class<T> cls, @Nullable T t) {
        this.f30550g.m1655h(cls, t);
    }

    /* renamed from: k */
    public C7308c0.C7309a m288k() {
        C7553w m762q;
        C7553w.C7554a c7554a = this.f30549f;
        if (c7554a != null) {
            m762q = c7554a.m756c();
        } else {
            m762q = this.f30547d.m762q(this.f30548e);
            if (m762q == null) {
                throw new IllegalArgumentException("Malformed URL. Base: " + this.f30547d + ", Relative: " + this.f30548e);
            }
        }
        C7746a c7746a = this.f30556m;
        if (c7746a == null) {
            C7542t.C7543a c7543a = this.f30555l;
            if (c7543a != null) {
                c7746a = c7543a.m814c();
            } else {
                C7562z.C7563a c7563a = this.f30554k;
                if (c7563a != null) {
                    c7746a = c7563a.m697c();
                } else if (this.f30553j) {
                    c7746a = AbstractC7313d0.m1634e(null, new byte[0]);
                }
            }
        }
        C7560y c7560y = this.f30552i;
        if (c7560y != null) {
            if (c7746a != null) {
                c7746a = new C7746a(c7746a, c7560y);
            } else {
                this.f30551h.m795a("Content-Type", c7560y.toString());
            }
        }
        return this.f30550g.m1653j(m762q).m1659d(this.f30551h.m790f()).m1658e(this.f30546c, c7746a);
    }

    /* renamed from: l */
    public void m287l(AbstractC7313d0 abstractC7313d0) {
        this.f30556m = abstractC7313d0;
    }

    /* renamed from: m */
    public void m286m(Object obj) {
        this.f30548e = obj.toString();
    }
}
