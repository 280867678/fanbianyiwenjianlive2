package p472k;

import java.util.regex.Pattern;
import javax.annotation.Nullable;
import p448h.AbstractC7286d0;
import p448h.C7281c0;
import p448h.C7515t;
import p448h.C7523v;
import p448h.C7526w;
import p448h.C7533y;
import p448h.C7535z;
import p462i.AbstractC7560g;
import p462i.C7557f;

/* renamed from: k.r */
/* loaded from: classes2.dex */
public final class C7718r {

    /* renamed from: a */
    private static final char[] f27695a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* renamed from: b */
    private static final Pattern f27696b = Pattern.compile("(.*/)?(\\.|%2e|%2E){1,2}(/.*)?");

    /* renamed from: c */
    private final String f27697c;

    /* renamed from: d */
    private final C7526w f27698d;
    @Nullable

    /* renamed from: e */
    private String f27699e;
    @Nullable

    /* renamed from: f */
    private C7526w.C7527a f27700f;

    /* renamed from: g */
    private final C7281c0.C7282a f27701g = new C7281c0.C7282a();

    /* renamed from: h */
    private final C7523v.C7524a f27702h;
    @Nullable

    /* renamed from: i */
    private C7533y f27703i;

    /* renamed from: j */
    private final boolean f27704j;
    @Nullable

    /* renamed from: k */
    private C7535z.C7536a f27705k;
    @Nullable

    /* renamed from: l */
    private C7515t.C7516a f27706l;
    @Nullable

    /* renamed from: m */
    private AbstractC7286d0 f27707m;

    /* renamed from: k.r$a */
    /* loaded from: classes2.dex */
    public static class C7719a extends AbstractC7286d0 {

        /* renamed from: b */
        private final AbstractC7286d0 f27708b;

        /* renamed from: c */
        private final C7533y f27709c;

        C7719a(AbstractC7286d0 abstractC7286d0, C7533y c7533y) {
            this.f27708b = abstractC7286d0;
            this.f27709c = c7533y;
        }

        @Override // p448h.AbstractC7286d0
        /* renamed from: a */
        public long mo25220a() {
            return this.f27708b.mo25220a();
        }

        @Override // p448h.AbstractC7286d0
        /* renamed from: b */
        public C7533y mo25221b() {
            return this.f27709c;
        }

        @Override // p448h.AbstractC7286d0
        /* renamed from: h */
        public void mo25224h(AbstractC7560g abstractC7560g) {
            this.f27708b.mo25224h(abstractC7560g);
        }
    }

    public C7718r(String str, C7526w c7526w, @Nullable String str2, @Nullable C7523v c7523v, @Nullable C7533y c7533y, boolean z, boolean z2, boolean z3) {
        this.f27697c = str;
        this.f27698d = c7526w;
        this.f27699e = str2;
        this.f27703i = c7533y;
        this.f27704j = z;
        this.f27702h = c7523v != null ? c7523v.mo25866d() : new C7523v.C7524a();
        if (z2) {
            this.f27706l = new C7515t.C7516a();
        } else if (!z3) {
        } else {
            C7535z.C7536a c7536a = new C7535z.C7536a();
            this.f27705k = c7536a;
            c7536a.mo25944d(C7535z.f27362f);
        }
    }

    /* renamed from: i */
    private static String m32554i(String str, boolean z) {
        int length = str.length();
        int i = 0;
        while (i < length) {
            int codePointAt = str.codePointAt(i);
            if (codePointAt < 32 || codePointAt >= 127 || " \"<>^`{}|\\?#".indexOf(codePointAt) != -1 || (!z && (codePointAt == 47 || codePointAt == 37))) {
                C7557f c7557f = new C7557f();
                c7557f.mo26016m0(str, 0, i);
                m32555j(c7557f, str, i, length, z);
                return c7557f.mo25984P();
            }
            i += Character.charCount(codePointAt);
        }
        return str;
    }

    /* renamed from: j */
    private static void m32555j(C7557f c7557f, String str, int i, int i2, boolean z) {
        C7557f c7557f2 = null;
        while (i < i2) {
            int codePointAt = str.codePointAt(i);
            if (!z || (codePointAt != 9 && codePointAt != 10 && codePointAt != 12 && codePointAt != 13)) {
                if (codePointAt < 32 || codePointAt >= 127 || " \"<>^`{}|\\?#".indexOf(codePointAt) != -1 || (!z && (codePointAt == 47 || codePointAt == 37))) {
                    if (c7557f2 == null) {
                        c7557f2 = new C7557f();
                    }
                    c7557f2.mo26018n0(codePointAt);
                    while (!c7557f2.mo26004h()) {
                        int readByte = c7557f2.readByte() & 255;
                        c7557f.writeByte(37);
                        char[] cArr = f27695a;
                        c7557f.writeByte(cArr[(readByte >> 4) & 15]);
                        c7557f.writeByte(cArr[readByte & 15]);
                    }
                } else {
                    c7557f.mo26018n0(codePointAt);
                }
            }
            i += Character.charCount(codePointAt);
        }
    }

    /* renamed from: a */
    public void mo26333a(String str, String str2, boolean z) {
        if (z) {
            this.f27706l.mo25850b(str, str2);
        } else {
            this.f27706l.mo25849a(str, str2);
        }
    }

    /* renamed from: b */
    public void mo26334b(String str, String str2) {
        if (!"Content-Type".equalsIgnoreCase(str)) {
            this.f27702h.mo25874a(str, str2);
            return;
        }
        try {
            this.f27703i = C7533y.m31965e(str2);
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Malformed content type: " + str2, e);
        }
    }

    /* renamed from: c */
    public void mo26335c(C7523v c7523v) {
        this.f27702h.mo25875b(c7523v);
    }

    /* renamed from: d */
    public void mo26336d(C7523v c7523v, AbstractC7286d0 abstractC7286d0) {
        this.f27705k.mo25941a(c7523v, abstractC7286d0);
    }

    /* renamed from: e */
    public void mo26337e(C7535z.C7538c c7538c) {
        this.f27705k.mo25942b(c7538c);
    }

    /* renamed from: f */
    public void mo26338f(String str, String str2, boolean z) {
        if (this.f27699e != null) {
            String m32554i = m32554i(str2, z);
            String str3 = this.f27699e;
            String replace = str3.replace("{" + str + "}", m32554i);
            if (!f27696b.matcher(replace).matches()) {
                this.f27699e = replace;
                return;
            }
            throw new IllegalArgumentException("@Path parameters shouldn't perform path traversal ('.' or '..'): " + str2);
        }
        throw new AssertionError();
    }

    /* renamed from: g */
    public void mo26339g(String str, @Nullable String str2, boolean z) {
        String str3 = this.f27699e;
        if (str3 != null) {
            C7526w.C7527a mo25896l = this.f27698d.mo25896l(str3);
            this.f27700f = mo25896l;
            if (mo25896l == null) {
                throw new IllegalArgumentException("Malformed URL. Base: " + this.f27698d + ", Relative: " + this.f27699e);
            }
            this.f27699e = null;
        }
        if (z) {
            this.f27700f.mo25906a(str, str2);
        } else {
            this.f27700f.mo25907b(str, str2);
        }
    }

    /* renamed from: h */
    public <T> void mo26340h(Class<T> cls, @Nullable T t) {
        this.f27701g.mo25202h(cls, t);
    }

    /* renamed from: k */
    public C7281c0.C7282a mo26341k() {
        C7526w mo25901q;
        C7526w.C7527a c7527a = this.f27700f;
        if (c7527a != null) {
            mo25901q = c7527a.mo25908c();
        } else {
            mo25901q = this.f27698d.mo25901q(this.f27699e);
            if (mo25901q == null) {
                throw new IllegalArgumentException("Malformed URL. Base: " + this.f27698d + ", Relative: " + this.f27699e);
            }
        }
        C7719a c7719a = this.f27707m;
        if (c7719a == null) {
            C7515t.C7516a c7516a = this.f27706l;
            if (c7516a != null) {
                c7719a = c7516a.mo25851c();
            } else {
                C7535z.C7536a c7536a = this.f27705k;
                if (c7536a != null) {
                    c7719a = c7536a.mo25943c();
                } else if (this.f27704j) {
                    c7719a = AbstractC7286d0.m30861e(null, new byte[0]);
                }
            }
        }
        C7533y c7533y = this.f27703i;
        if (c7533y != null) {
            if (c7719a != null) {
                c7719a = new C7719a(c7719a, c7533y);
            } else {
                this.f27702h.mo25874a("Content-Type", c7533y.toString());
            }
        }
        return this.f27701g.mo25204j(mo25901q).mo25198d(this.f27702h.mo25879f()).mo25199e(this.f27697c, c7719a);
    }

    /* renamed from: l */
    public void mo26342l(AbstractC7286d0 abstractC7286d0) {
        this.f27707m = abstractC7286d0;
    }

    /* renamed from: m */
    public void mo26343m(Object obj) {
        this.f27699e = obj.toString();
    }
}
