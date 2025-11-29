package p475k;

import java.util.regex.Pattern;
import javax.annotation.Nullable;
import p451h.AbstractC7656d0;
import p451h.C7651c0;
import p451h.C7906t;
import p451h.C7914v;
import p451h.C7917w;
import p451h.C7924y;
import p451h.C7926z;
import p466i.AbstractC7953g;
import p466i.C7949f;

/* renamed from: k.r */
/* loaded from: classes2.dex */
public final class C8111r {

    /* renamed from: a */
    private static final char[] f31416a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* renamed from: b */
    private static final Pattern f31417b = Pattern.compile("(.*/)?(\\.|%2e|%2E){1,2}(/.*)?");

    /* renamed from: c */
    private final String f31418c;

    /* renamed from: d */
    private final C7917w f31419d;
    @Nullable

    /* renamed from: e */
    private String f31420e;
    @Nullable

    /* renamed from: f */
    private C7917w.C7918a f31421f;

    /* renamed from: g */
    private final C7651c0.C7652a f31422g = new C7651c0.C7652a();

    /* renamed from: h */
    private final C7914v.C7915a f31423h;
    @Nullable

    /* renamed from: i */
    private C7924y f31424i;

    /* renamed from: j */
    private final boolean f31425j;
    @Nullable

    /* renamed from: k */
    private C7926z.C7927a f31426k;
    @Nullable

    /* renamed from: l */
    private C7906t.C7907a f31427l;
    @Nullable

    /* renamed from: m */
    private AbstractC7656d0 f31428m;

    /* renamed from: k.r$a */
    /* loaded from: classes2.dex */
    public static class C8112a extends AbstractC7656d0 {

        /* renamed from: b */
        private final AbstractC7656d0 f31429b;

        /* renamed from: c */
        private final C7924y f31430c;

        C8112a(AbstractC7656d0 abstractC7656d0, C7924y c7924y) {
            this.f31429b = abstractC7656d0;
            this.f31430c = c7924y;
        }

        @Override // p451h.AbstractC7656d0
        /* renamed from: a */
        public long mo317a() {
            return this.f31429b.mo317a();
        }

        @Override // p451h.AbstractC7656d0
        /* renamed from: b */
        public C7924y mo316b() {
            return this.f31430c;
        }

        @Override // p451h.AbstractC7656d0
        /* renamed from: i */
        public void mo315i(AbstractC7953g abstractC7953g) {
            this.f31429b.mo315i(abstractC7953g);
        }
    }

    public C8111r(String str, C7917w c7917w, @Nullable String str2, @Nullable C7914v c7914v, @Nullable C7924y c7924y, boolean z, boolean z2, boolean z3) {
        this.f31418c = str;
        this.f31419d = c7917w;
        this.f31420e = str2;
        this.f31424i = c7924y;
        this.f31425j = z;
        this.f31423h = c7914v != null ? c7914v.m847d() : new C7914v.C7915a();
        if (z2) {
            this.f31427l = new C7906t.C7907a();
        } else if (!z3) {
        } else {
            C7926z.C7927a c7927a = new C7926z.C7927a();
            this.f31426k = c7927a;
            c7927a.m744d(C7926z.f31073f);
        }
    }

    /* renamed from: i */
    private static String m322i(String str, boolean z) {
        int length = str.length();
        int i = 0;
        while (i < length) {
            int codePointAt = str.codePointAt(i);
            if (codePointAt < 32 || codePointAt >= 127 || " \"<>^`{}|\\?#".indexOf(codePointAt) != -1 || (!z && (codePointAt == 47 || codePointAt == 37))) {
                C7949f c7949f = new C7949f();
                c7949f.m650t0(str, 0, i);
                m321j(c7949f, str, i, length, z);
                return c7949f.m671a0();
            }
            i += Character.charCount(codePointAt);
        }
        return str;
    }

    /* renamed from: j */
    private static void m321j(C7949f c7949f, String str, int i, int i2, boolean z) {
        C7949f c7949f2 = null;
        while (i < i2) {
            int codePointAt = str.codePointAt(i);
            if (!z || (codePointAt != 9 && codePointAt != 10 && codePointAt != 12 && codePointAt != 13)) {
                if (codePointAt < 32 || codePointAt >= 127 || " \"<>^`{}|\\?#".indexOf(codePointAt) != -1 || (!z && (codePointAt == 47 || codePointAt == 37))) {
                    if (c7949f2 == null) {
                        c7949f2 = new C7949f();
                    }
                    c7949f2.m649u0(codePointAt);
                    while (!c7949f2.mo550i()) {
                        int readByte = c7949f2.readByte() & 255;
                        c7949f.writeByte(37);
                        char[] cArr = f31416a;
                        c7949f.writeByte(cArr[(readByte >> 4) & 15]);
                        c7949f.writeByte(cArr[readByte & 15]);
                    }
                } else {
                    c7949f.m649u0(codePointAt);
                }
            }
            i += Character.charCount(codePointAt);
        }
    }

    /* renamed from: a */
    public void m330a(String str, String str2, boolean z) {
        if (z) {
            this.f31427l.m863b(str, str2);
        } else {
            this.f31427l.m864a(str, str2);
        }
    }

    /* renamed from: b */
    public void m329b(String str, String str2) {
        if (!"Content-Type".equalsIgnoreCase(str)) {
            this.f31423h.m843a(str, str2);
            return;
        }
        try {
            this.f31424i = C7924y.m755e(str2);
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Malformed content type: " + str2, e);
        }
    }

    /* renamed from: c */
    public void m328c(C7914v c7914v) {
        this.f31423h.m842b(c7914v);
    }

    /* renamed from: d */
    public void m327d(C7914v c7914v, AbstractC7656d0 abstractC7656d0) {
        this.f31426k.m747a(c7914v, abstractC7656d0);
    }

    /* renamed from: e */
    public void m326e(C7926z.C7929c c7929c) {
        this.f31426k.m746b(c7929c);
    }

    /* renamed from: f */
    public void m325f(String str, String str2, boolean z) {
        if (this.f31420e != null) {
            String m322i = m322i(str2, z);
            String str3 = this.f31420e;
            String replace = str3.replace("{" + str + "}", m322i);
            if (!f31417b.matcher(replace).matches()) {
                this.f31420e = replace;
                return;
            }
            throw new IllegalArgumentException("@Path parameters shouldn't perform path traversal ('.' or '..'): " + str2);
        }
        throw new AssertionError();
    }

    /* renamed from: g */
    public void m324g(String str, @Nullable String str2, boolean z) {
        String str3 = this.f31420e;
        if (str3 != null) {
            C7917w.C7918a m815l = this.f31419d.m815l(str3);
            this.f31421f = m815l;
            if (m815l == null) {
                throw new IllegalArgumentException("Malformed URL. Base: " + this.f31419d + ", Relative: " + this.f31420e);
            }
            this.f31420e = null;
        }
        if (z) {
            this.f31421f.m806a(str, str2);
        } else {
            this.f31421f.m805b(str, str2);
        }
    }

    /* renamed from: h */
    public <T> void m323h(Class<T> cls, @Nullable T t) {
        this.f31422g.m1769h(cls, t);
    }

    /* renamed from: k */
    public C7651c0.C7652a m320k() {
        C7917w m810q;
        C7917w.C7918a c7918a = this.f31421f;
        if (c7918a != null) {
            m810q = c7918a.m804c();
        } else {
            m810q = this.f31419d.m810q(this.f31420e);
            if (m810q == null) {
                throw new IllegalArgumentException("Malformed URL. Base: " + this.f31419d + ", Relative: " + this.f31420e);
            }
        }
        C8112a c8112a = this.f31428m;
        if (c8112a == null) {
            C7906t.C7907a c7907a = this.f31427l;
            if (c7907a != null) {
                c8112a = c7907a.m862c();
            } else {
                C7926z.C7927a c7927a = this.f31426k;
                if (c7927a != null) {
                    c8112a = c7927a.m745c();
                } else if (this.f31425j) {
                    c8112a = AbstractC7656d0.m1747f(null, new byte[0]);
                }
            }
        }
        C7924y c7924y = this.f31424i;
        if (c7924y != null) {
            if (c8112a != null) {
                c8112a = new C8112a(c8112a, c7924y);
            } else {
                this.f31423h.m843a("Content-Type", c7924y.toString());
            }
        }
        return this.f31422g.m1767j(m810q).m1773d(this.f31423h.m838f()).m1772e(this.f31418c, c8112a);
    }

    /* renamed from: l */
    public void m319l(AbstractC7656d0 abstractC7656d0) {
        this.f31428m = abstractC7656d0;
    }

    /* renamed from: m */
    public void m318m(Object obj) {
        this.f31420e = obj.toString();
    }
}
