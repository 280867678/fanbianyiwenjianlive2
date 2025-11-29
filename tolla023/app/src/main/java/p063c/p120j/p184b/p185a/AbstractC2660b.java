package p063c.p120j.p184b.p185a;

/* renamed from: c.j.b.a.b */
/* loaded from: classes.dex */
public abstract class AbstractC2660b implements AbstractC2670h<Character> {

    /* renamed from: c.j.b.a.b$a */
    /* loaded from: classes.dex */
    static abstract class AbstractC2661a extends AbstractC2660b {
        AbstractC2661a() {
        }

        @Override // p063c.p120j.p184b.p185a.AbstractC2670h
        @Deprecated
        public /* bridge */ /* synthetic */ boolean apply(Character ch) {
            return super.m17409b(ch);
        }
    }

    /* renamed from: c.j.b.a.b$b */
    /* loaded from: classes.dex */
    private static final class C2662b extends AbstractC2661a {

        /* renamed from: a */
        private final char f12011a;

        C2662b(char c) {
            this.f12011a = c;
        }

        @Override // p063c.p120j.p184b.p185a.AbstractC2660b
        /* renamed from: e */
        public boolean mo17404e(char c) {
            return c == this.f12011a;
        }

        public String toString() {
            return "CharMatcher.is('" + AbstractC2660b.m17406g(this.f12011a) + "')";
        }
    }

    /* renamed from: c.j.b.a.b$c */
    /* loaded from: classes.dex */
    static abstract class AbstractC2663c extends AbstractC2661a {

        /* renamed from: a */
        private final String f12012a;

        AbstractC2663c(String str) {
            this.f12012a = (String) C2669g.m17393i(str);
        }

        public final String toString() {
            return this.f12012a;
        }
    }

    /* renamed from: c.j.b.a.b$d */
    /* loaded from: classes.dex */
    private static final class C2664d extends AbstractC2663c {

        /* renamed from: b */
        static final C2664d f12013b = new C2664d();

        private C2664d() {
            super("CharMatcher.none()");
        }

        @Override // p063c.p120j.p184b.p185a.AbstractC2660b
        /* renamed from: c */
        public int mo17405c(CharSequence charSequence, int i) {
            C2669g.m17392j(i, charSequence.length());
            return -1;
        }

        @Override // p063c.p120j.p184b.p185a.AbstractC2660b
        /* renamed from: e */
        public boolean mo17404e(char c) {
            return false;
        }
    }

    protected AbstractC2660b() {
    }

    /* renamed from: d */
    public static AbstractC2660b m17408d(char c) {
        return new C2662b(c);
    }

    /* renamed from: f */
    public static AbstractC2660b m17407f() {
        return C2664d.f12013b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public static String m17406g(char c) {
        char[] cArr = {'\\', 'u', 0, 0, 0, 0};
        for (int i = 0; i < 4; i++) {
            cArr[5 - i] = "0123456789ABCDEF".charAt(c & 15);
            c = (char) (c >> 4);
        }
        return String.copyValueOf(cArr);
    }

    @Deprecated
    /* renamed from: b */
    public boolean m17409b(Character ch) {
        return mo17404e(ch.charValue());
    }

    /* renamed from: c */
    public int mo17405c(CharSequence charSequence, int i) {
        int length = charSequence.length();
        C2669g.m17392j(i, length);
        while (i < length) {
            if (mo17404e(charSequence.charAt(i))) {
                return i;
            }
            i++;
        }
        return -1;
    }

    /* renamed from: e */
    public abstract boolean mo17404e(char c);
}
