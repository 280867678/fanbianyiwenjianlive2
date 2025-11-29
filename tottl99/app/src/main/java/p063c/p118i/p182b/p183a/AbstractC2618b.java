package p063c.p118i.p182b.p183a;

/* renamed from: c.i.b.a.b */
/* loaded from: classes.dex */
public abstract class AbstractC2618b implements AbstractC2628h<Character> {

    /* renamed from: c.i.b.a.b$a */
    /* loaded from: classes.dex */
    static abstract class AbstractC2619a extends AbstractC2618b {
        AbstractC2619a() {
        }

        @Override // p063c.p118i.p182b.p183a.AbstractC2628h
        @Deprecated
        public /* bridge */ /* synthetic */ boolean apply(Character ch) {
            return super.mo9412b(ch);
        }
    }

    /* renamed from: c.i.b.a.b$b */
    /* loaded from: classes.dex */
    private static final class C2620b extends AbstractC2619a {

        /* renamed from: a */
        private final char f11977a;

        C2620b(char c) {
            this.f11977a = c;
        }

        @Override // p063c.p118i.p182b.p183a.AbstractC2618b
        /* renamed from: e */
        public boolean mo9414e(char c) {
            return c == this.f11977a;
        }

        public String toString() {
            return "CharMatcher.is('" + AbstractC2618b.m13045g(this.f11977a) + "')";
        }
    }

    /* renamed from: c.i.b.a.b$c */
    /* loaded from: classes.dex */
    static abstract class AbstractC2621c extends AbstractC2619a {

        /* renamed from: a */
        private final String f11978a;

        AbstractC2621c(String str) {
            this.f11978a = (String) C2627g.m13062i(str);
        }

        public final String toString() {
            return this.f11978a;
        }
    }

    /* renamed from: c.i.b.a.b$d */
    /* loaded from: classes.dex */
    private static final class C2622d extends AbstractC2621c {

        /* renamed from: b */
        static final C2622d f11979b = new C2622d();

        private C2622d() {
            super("CharMatcher.none()");
        }

        @Override // p063c.p118i.p182b.p183a.AbstractC2618b
        /* renamed from: c */
        public int mo9413c(CharSequence charSequence, int i) {
            C2627g.m13063j(i, charSequence.length());
            return -1;
        }

        @Override // p063c.p118i.p182b.p183a.AbstractC2618b
        /* renamed from: e */
        public boolean mo9414e(char c) {
            return false;
        }
    }

    protected AbstractC2618b() {
    }

    /* renamed from: d */
    public static AbstractC2618b m13043d(char c) {
        return new C2620b(c);
    }

    /* renamed from: f */
    public static AbstractC2618b m13044f() {
        return C2622d.f11979b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public static String m13045g(char c) {
        char[] cArr = {'\\', 'u', 0, 0, 0, 0};
        for (int i = 0; i < 4; i++) {
            cArr[5 - i] = "0123456789ABCDEF".charAt(c & 15);
            c = (char) (c >> 4);
        }
        return String.copyValueOf(cArr);
    }

    @Deprecated
    /* renamed from: b */
    public boolean mo9412b(Character ch) {
        return mo9414e(ch.charValue());
    }

    /* renamed from: c */
    public int mo9413c(CharSequence charSequence, int i) {
        int length = charSequence.length();
        C2627g.m13063j(i, length);
        while (i < length) {
            if (mo9414e(charSequence.charAt(i))) {
                return i;
            }
            i++;
        }
        return -1;
    }

    /* renamed from: e */
    public abstract boolean mo9414e(char c);
}
